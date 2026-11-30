/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.google.common.collect.Maps;
import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.MD5Helper;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.commons.util.TokenUtil;
import com.iflytek.utp.commons.util.ZipUtils;
import com.iflytek.utp.commons.util.kernel.KernelUtil;
import com.iflytek.utp.dao.ConfigDao;
import com.iflytek.utp.dao.ExamBatchDao;
import com.iflytek.utp.dao.ExamInfoDao;
import com.iflytek.utp.dao.ExamineeDao;
import com.iflytek.utp.dao.LoginDao;
import com.iflytek.utp.dao.TaskDao;
import com.iflytek.utp.dao.dto.AbnormalAbsentDto;
import com.iflytek.utp.dao.dto.AbnormalFailDto;
import com.iflytek.utp.dao.dto.OnlineUploadAnsDto;
import com.iflytek.utp.dao.dto.ReExamAbsentListDto;
import com.iflytek.utp.dao.dto.ReExamFailDto;
import com.iflytek.utp.dao.dto.TaskOnSiteDto;
import com.iflytek.utp.dao.dto.TaskUnAudioDto;
import com.iflytek.utp.dao.pojo.ExamBatch;
import com.iflytek.utp.dao.pojo.ExamInfoTask;
import com.iflytek.utp.dao.pojo.ExamineeInfo;
import com.iflytek.utp.dao.pojo.ManagerCenters;
import com.iflytek.utp.dao.pojo.TaskDetailParams;
import com.iflytek.utp.dao.vo.BatchDetailVo;
import com.iflytek.utp.dao.vo.ExportAnsPackVo;
import com.iflytek.utp.dao.vo.ProgressVo;
import com.iflytek.utp.dao.vo.TaskDetailVo;
import com.iflytek.utp.dao.vo.TaskReportPdfVo;
import com.iflytek.utp.service.ResourcesImporter;
import com.iflytek.utp.service.TaskService;
import com.iflytek.utp.service.UtmWebService;
import com.iflytek.utp.service.impl.MonitorServiceImpl;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletResponse;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.io.FileUtils;
import org.redisson.api.RBucket;
import org.redisson.api.RMap;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.ObjectUtils;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

@Service
public class TaskServiceImpl
implements TaskService {
    private static final Logger LOGGER = LoggerFactory.getLogger(TaskServiceImpl.class);
    @Autowired
    private ResourcesImporter resourcesImporter;
    @Autowired
    private ExamInfoDao examInfoDao;
    @Autowired
    private ExamineeDao examineeDao;
    @Autowired
    private ExamBatchDao examBatchDao;
    @Autowired
    private TaskDao taskDao;
    @Autowired
    private LoginDao loginDao;
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private MonitorServiceImpl monitor;
    @Autowired
    private ConfigDao configDao;
    @Autowired
    private RedissonClient redissonClient;
    @Autowired
    private UtmWebService utmWebService;
    @Value(value="${task.password}")
    private String taskPassword;
    @Value(value="${resource.password}")
    private String resourePassword;

    @Override
    public List<ExamInfoTask> listTask(String token) {
        String venueCode = TokenUtil.getVenueCode(token);
        if (StringUtils.isBlank(venueCode)) {
            throw new BusinessError("\u7528\u6237\u4fe1\u606f\u6709\u8bef\uff01");
        }
        if ("-1".equals(venueCode)) {
            return this.examInfoDao.listTask(null);
        }
        return this.examInfoDao.listTaskByVenueCode(venueCode);
    }

    @Override
    public TaskDetailVo getTaskDetail(TaskDetailParams taskDetailParams) {
        ExamInfoTask examInfoTask = this.examInfoDao.getTaskByTaskId(taskDetailParams.getTaskId());
        LOGGER.info("\u83b7\u53d6\u4efb\u52a1{}\u7684\u8be6\u60c5", (Object)examInfoTask.getTaskName());
        if (examInfoTask != null) {
            TaskDetailVo taskDetailVo = new TaskDetailVo();
            taskDetailVo.setTaskId(examInfoTask.getTaskId());
            taskDetailVo.setExamRommName(examInfoTask.getExamRoomName());
            taskDetailVo.setVenueName(examInfoTask.getVenueName());
            taskDetailVo.setVeunueId(examInfoTask.getVenueCode());
            LinkedList<BatchDetailVo> voList = new LinkedList<BatchDetailVo>();
            List<ExamBatch> examBatchList = this.taskDao.getExamBatchList(taskDetailParams);
            for (ExamBatch e : examBatchList) {
                BatchDetailVo vo = new BatchDetailVo();
                vo.setExamBatch(e);
                Integer batchNum = e.getBatchNum();
                List<ExamineeInfo> examInfoTaskList = this.examineeDao.getExamineeDetailsByBatchNum(taskDetailParams.getTaskId(), batchNum);
                vo.setExamineeList(examInfoTaskList);
                vo.setExamineeCounts(examInfoTaskList.size());
                Map<String, Integer> countMap = this.countState(examInfoTaskList, e);
                vo.setExamSuccCounts(countMap.get("successCount"));
                vo.setExamFailedCounts(countMap.get("failCount"));
                vo.setAbsentCount(countMap.get("absentCount"));
                vo.setRecoverCount(countMap.get("recoverCount"));
                voList.add(vo);
            }
            taskDetailVo.setBatchDetailVoList(voList);
            return taskDetailVo;
        }
        throw new BusinessError("\u8be5\u4efb\u52a1\u4e0d\u5b58\u5728");
    }

    @Override
    public Integer insertTask(MultipartFile file) {
        this.resourcesImporter.importTask(file);
        return 1;
    }

    @Override
    @Transactional(rollbackFor={Exception.class})
    public boolean deleteTask(String taskId) {
        List<ExamInfoTask> examInfoTasks = this.examInfoDao.listTask(taskId);
        if (CollectionUtils.isEmpty(examInfoTasks)) {
            throw new BusinessError("\u672a\u627e\u5230\u8be5\u4efb\u52a1\uff01");
        }
        ExamInfoTask examInfoTask = examInfoTasks.get(0);
        if (examInfoTask.getStatus().equals(Constants.TaskStatus.EXAMING) || examInfoTask.getStatus().equals(Constants.TaskStatus.EXAMED)) {
            throw new BusinessError("\u8fdb\u884c\u4e2d\u6216\u5df2\u7ed3\u675f\u7684\u4efb\u52a1\u4e0d\u53ef\u5220\u9664\uff01");
        }
        if (this.examInfoDao.deleteTask(taskId)) {
            String taskDir = Constants.ResourceContants.RESOURCE_KDXF + File.separator + taskId;
            String historyDir = Constants.ResourceContants.RESOURCE_HISTORY + File.separator + taskId;
            if (!new File(historyDir).exists()) {
                new File(historyDir).mkdirs();
            }
            try {
                FileUtils.copyDirectory(new File(taskDir), new File(historyDir));
                boolean flag = com.iflytek.utp.commons.util.FileUtils.deleteQuietly(new File(taskDir));
                if (!flag) {
                    throw new BusinessError("\u4efb\u52a1\u8d44\u6e90\u88ab\u5360\u7528");
                }
            }
            catch (IOException e) {
                e.printStackTrace();
            }
            return true;
        }
        return false;
    }

    @Override
    public Integer endTask(String taskId) {
        this.examBatchDao.setCompleteBatchState(taskId);
        return this.examInfoDao.endTask(taskId) ? 1 : 0;
    }

    @Override
    public Map<String, Integer> checkEndTask(String taskId) {
        return this.examineeDao.checkRecoverOrUnexam(taskId);
    }

    private Map<String, Integer> countState(List<ExamineeInfo> examineeInfos, ExamBatch examBatch) {
        HashMap<String, Integer> countMap = new HashMap<String, Integer>();
        int successCount = 0;
        int failCount = 0;
        int absentCount = 0;
        int recoverCount = 0;
        for (ExamineeInfo examineeInfo : examineeInfos) {
            Integer resultFlag = examineeInfo.getResultFlag();
            Integer examState = examineeInfo.getExamState();
            Integer enabled = examineeInfo.getEnabled();
            if (resultFlag.equals(Constants.ExamResultFlag.SUCCEED_EXAM) && enabled == 1) {
                ++successCount;
            }
            if (examState.equals(Constants.ExamState.EXAM_FAIL) && !resultFlag.equals(Constants.ExamResultFlag.RECOVER_EXAM) || examState.equals(Constants.ExamState.AUDIO_ABNORMAL) && !resultFlag.equals(Constants.ExamResultFlag.SUCCEED_EXAM) || enabled == 0 && examState.equals(Constants.ExamState.EXAM_SUCCESS)) {
                ++failCount;
            }
            if (examState.equals(Constants.ExamState.DEFAULT)) {
                ++absentCount;
            }
            if (enabled != 1 || !resultFlag.equals(Constants.ExamResultFlag.RECOVER_EXAM)) continue;
            ++recoverCount;
        }
        countMap.put("successCount", successCount);
        countMap.put("failCount", failCount);
        countMap.put("recoverCount", recoverCount);
        if (examBatch.getBatchState() == Constants.BatchState.EXAMED.intValue()) {
            countMap.put("absentCount", absentCount);
        } else {
            countMap.put("absentCount", 0);
        }
        return countMap;
    }

    @Override
    public void exportAnswerPackage(String taskId, String answerPath, String savePath, HttpServletResponse response) {
        ExamInfoTask taskInfo = this.taskDao.getTaskInfoById(taskId);
        if (!new File(savePath = savePath + File.separator + taskInfo.getVenueName() + "_" + taskInfo.getExamRoomName() + "_\u7b54\u5377\u5305").exists()) {
            new File(savePath).mkdirs();
        }
        List examineeInfos = this.examineeDao.getAllExaminees(taskId).stream().filter(s -> s.getCrcCode() != null).collect(Collectors.toList());
        String zipFileName = taskInfo.getVenueName() + "_" + taskInfo.getExamRoomName() + ".zip";
        File examinees = new File(answerPath + File.separator + "Examinees");
        File taskDb = new File(answerPath + File.separator + "Task.db3");
        try {
            File examineesTempFile;
            String tempPath;
            if (!examinees.exists()) {
                examinees.mkdirs();
            }
            if (taskDb.exists()) {
                tempPath = Constants.ResourceContants.RESOURCES_TEMP + File.separator + "TempExaminees";
                String tempExamineesFolder = tempPath + File.separator + "Examinees";
                examineesTempFile = new File(tempExamineesFolder);
                if (examineesTempFile.exists()) {
                    com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(examineesTempFile);
                }
                com.iflytek.utp.commons.util.FileUtils.copyDir(examinees, examineesTempFile);
                for (ExamineeInfo examineeInfo : examineeInfos) {
                    byte[] bytes;
                    String code;
                    File ansFile = Paths.get(tempExamineesFolder, examineeInfo.getBatchNum().toString(), examineeInfo.getExamineeId() + ".oef").toFile();
                    if (!ansFile.exists() || !ansFile.isFile() || (code = DigestUtils.md5Hex(bytes = com.iflytek.utp.commons.util.FileUtils.getBytes(ansFile))).equals(examineeInfo.getCrcCode())) continue;
                    com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(ansFile);
                }
            } else {
                throw new BusinessError("\u4efb\u52a1\u6570\u636e\u5e93\u6587\u4ef6\u4e0d\u5b58\u5728");
            }
            this.createdExamPdf(taskId, savePath);
            com.iflytek.utp.commons.util.FileUtils.copyFileToDirectory(taskDb, new File(tempPath));
            String zipFilePath = savePath + File.separator + zipFileName;
            ArrayList<File> fileList = new ArrayList<File>();
            fileList.add(examineesTempFile);
            fileList.add(taskDb);
            ZipUtils.zip(fileList, zipFilePath);
            String md5 = MD5Helper.getMD5(new File(zipFilePath));
            String zipPathWithMd5 = savePath + File.separator + taskInfo.getVenueName() + "_" + taskInfo.getExamRoomName() + "_" + md5 + ".zip";
            FileUtils.copyFile(new File(zipFilePath), new File(zipPathWithMd5));
            FileUtils.deleteQuietly(new File(zipFilePath));
            com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(tempPath);
            if (!this.updateTaskStatus(taskId).booleanValue()) {
                throw new BusinessError("\u66f4\u65b0\u4efb\u52a1\u72b6\u6001\u5931\u8d25\uff01");
            }
        }
        catch (IOException e) {
            LOGGER.error(e.getMessage(), e);
            throw new BusinessError("\u5bfc\u51fa\u7b54\u5377\u5305\u5931\u8d25\uff01");
        }
    }

    private void createdExamPdf(String taskId, String savePath) {
    }

    private TaskReportPdfVo setJasperData(String taskId) {
        TaskReportPdfVo reportPdfVo = new TaskReportPdfVo();
        List<ExamineeInfo> examineeInfos = this.examineeDao.getAllExamineesWithDisable(taskId);
        ArrayList<AbnormalFailDto> abnormalFailList = new ArrayList<AbnormalFailDto>();
        ArrayList<AbnormalAbsentDto> abnormalAbsentList = new ArrayList<AbnormalAbsentDto>();
        ArrayList<ReExamFailDto> reExamFailList = new ArrayList<ReExamFailDto>();
        ArrayList<ReExamAbsentListDto> reExamAbsentListList = new ArrayList<ReExamAbsentListDto>();
        ArrayList<TaskUnAudioDto> unAudioList = new ArrayList<TaskUnAudioDto>();
        ArrayList<TaskOnSiteDto> onSiteList = new ArrayList<TaskOnSiteDto>();
        Integer successCount = 0;
        Integer failCount = 0;
        Integer absentCount = 0;
        Integer enableExamineeCount = 0;
        for (ExamineeInfo examinee : examineeInfos) {
            Integer n;
            Integer n2;
            if (Constants.Enabled.ALLOWED.equals(examinee.getEnabled())) {
                Integer n3 = enableExamineeCount;
                n2 = enableExamineeCount = Integer.valueOf(enableExamineeCount + 1);
                if (Constants.ExamResultFlag.SUCCEED_EXAM.equals(examinee.getResultFlag())) {
                    n3 = successCount;
                    n2 = successCount = Integer.valueOf(successCount + 1);
                }
            }
            if (Constants.Enabled.ALLOWED.equals(examinee.getEnabled()) && (Constants.ExamState.EXAM_FAIL.equals(examinee.getExamState()) && (Constants.ExamResultFlag.RE_EXAMINE.equals(examinee.getResultFlag()) || Constants.ExamResultFlag.ABANDON_EXAM.equals(examinee.getResultFlag())) || Constants.ExamState.AUDIO_ABNORMAL.equals(examinee.getExamState()) && (Constants.ExamResultFlag.RE_EXAMINE.equals(examinee.getResultFlag()) || Constants.ExamResultFlag.ABANDON_EXAM.equals(examinee.getResultFlag())))) {
                AbnormalFailDto abnormalFailDto = new AbnormalFailDto();
                abnormalFailDto.setId(examinee.getExamineeId());
                abnormalFailDto.setBatch(examinee.getBatchNum());
                abnormalFailDto.setName(examinee.getExamineeName());
                abnormalFailDto.setSeat(examinee.getSeatCode());
                abnormalFailDto.setState(this.monitor.dealStuState(examinee.getStuState()));
                abnormalFailDto.setDeal(this.monitor.dealResultState(examinee.getResultState()));
                abnormalFailList.add(abnormalFailDto);
                n2 = failCount;
                n = failCount = Integer.valueOf(failCount + 1);
            }
            if (Constants.Enabled.ALLOWED.equals(examinee.getEnabled()) && Constants.ExamState.DEFAULT.equals(examinee.getExamState())) {
                AbnormalAbsentDto abnormalAbsentDto = new AbnormalAbsentDto();
                abnormalAbsentDto.setId(examinee.getExamineeId());
                abnormalAbsentDto.setBatch(examinee.getBatchNum());
                abnormalAbsentDto.setName(examinee.getExamineeName());
                abnormalAbsentDto.setSeat(examinee.getSeatCode());
                abnormalAbsentDto.setState(this.monitor.dealStuState(examinee.getStuState()));
                abnormalAbsentDto.setDeal(this.monitor.dealResultState(examinee.getResultState()));
                abnormalAbsentList.add(abnormalAbsentDto);
                n2 = absentCount;
                n = absentCount = Integer.valueOf(absentCount + 1);
                AbnormalFailDto abnormalFailDto2 = new AbnormalFailDto();
                BeanUtils.copyProperties(abnormalAbsentDto, abnormalFailDto2);
                abnormalFailList.add(abnormalFailDto2);
            }
            if (Constants.Enabled.DISALLOWED.equals(examinee.getEnabled()) && (Constants.ExamState.EXAM_FAIL.equals(examinee.getExamState()) || Constants.ExamState.AUDIO_ABNORMAL.equals(examinee.getExamState())) && Constants.ExamResultFlag.RE_EXAMINE.equals(examinee.getResultFlag())) {
                ReExamFailDto reExamFailDto = new ReExamFailDto();
                reExamFailDto.setId(examinee.getExamineeId());
                reExamFailDto.setBatch(examinee.getBatchNum());
                reExamFailDto.setName(examinee.getExamineeName());
                reExamFailDto.setSeat(examinee.getSeatCode());
                reExamFailDto.setState(this.monitor.dealStuState(examinee.getStuState()));
                reExamFailDto.setDeal(this.monitor.dealResultState(examinee.getResultState()));
                reExamFailDto.setReExam(examinee.getChangingBatchName());
                reExamFailList.add(reExamFailDto);
                AbnormalFailDto abnormalFailDto3 = new AbnormalFailDto();
                BeanUtils.copyProperties(reExamFailDto, abnormalFailDto3);
                abnormalFailList.add(abnormalFailDto3);
            }
            if (Constants.Enabled.DISALLOWED.equals(examinee.getEnabled()) && Constants.ExamState.DEFAULT.equals(examinee.getExamState()) && Constants.ExamResultFlag.RE_EXAMINE.equals(examinee.getResultFlag())) {
                ReExamAbsentListDto reExamAbsentListDto = new ReExamAbsentListDto();
                reExamAbsentListDto.setId(examinee.getExamineeId());
                reExamAbsentListDto.setBatch(examinee.getBatchNum());
                reExamAbsentListDto.setName(examinee.getExamineeName());
                reExamAbsentListDto.setSeat(examinee.getSeatCode());
                reExamAbsentListDto.setState(this.monitor.dealStuState(examinee.getStuState()));
                reExamAbsentListDto.setDeal(this.monitor.dealResultState(examinee.getResultState()));
                reExamAbsentListDto.setReExam(examinee.getChangingBatchName());
                reExamAbsentListList.add(reExamAbsentListDto);
                AbnormalFailDto abnormalFailDto4 = new AbnormalFailDto();
                BeanUtils.copyProperties(reExamAbsentListDto, abnormalFailDto4);
                abnormalFailList.add(abnormalFailDto4);
            }
            if (Constants.ExamState.AUDIO_ABNORMAL.equals(examinee.getExamState())) {
                TaskUnAudioDto taskUnAudioDto = new TaskUnAudioDto();
                taskUnAudioDto.setId(examinee.getExamineeId());
                taskUnAudioDto.setBatch(examinee.getBatchNum());
                taskUnAudioDto.setName(examinee.getExamineeName());
                taskUnAudioDto.setSeat(examinee.getSeatCode());
                taskUnAudioDto.setState("\u8bed\u97f3\u5f02\u5e38");
                taskUnAudioDto.setDeal(this.monitor.dealResultState(examinee.getResultState()));
                taskUnAudioDto.setReExam(examinee.getChangingBatchName());
                unAudioList.add(taskUnAudioDto);
                AbnormalFailDto abnormalFailDto5 = new AbnormalFailDto();
                BeanUtils.copyProperties(taskUnAudioDto, abnormalFailDto5);
                abnormalFailList.add(abnormalFailDto5);
            }
            if (examinee.getChangedBatch() != -1 || examinee.getOrigin() != 1) continue;
            TaskOnSiteDto taskOnSiteDto = new TaskOnSiteDto();
            taskOnSiteDto.setId(examinee.getExamineeId());
            taskOnSiteDto.setBatch(examinee.getBatchNum());
            taskOnSiteDto.setName(examinee.getExamineeName());
            taskOnSiteDto.setSeat(examinee.getSeatCode());
            taskOnSiteDto.setCard(examinee.getCardId());
            taskOnSiteDto.setSchool(examinee.getSchoolName());
            onSiteList.add(taskOnSiteDto);
        }
        reportPdfVo.setAbsentList(abnormalAbsentList);
        reportPdfVo.setFailList(abnormalFailList);
        reportPdfVo.setReExamAbsentListList(reExamAbsentListList);
        reportPdfVo.setReExamFailList(reExamFailList);
        reportPdfVo.setUnAudioList(unAudioList);
        reportPdfVo.setOnSiteList(onSiteList);
        reportPdfVo.setSuccessCount(successCount);
        reportPdfVo.setFailCount(failCount);
        reportPdfVo.setAbsentCount(absentCount);
        reportPdfVo.setEnableExamineeCount(enableExamineeCount);
        return reportPdfVo;
    }

    @Override
    public Boolean updateTaskStatus(String taskId) {
        return this.taskDao.updateTaskStatus(taskId, Constants.TaskStatus.EXAM_RECOVERED);
    }

    @Override
    public void setTaskConfiguration(String taskId) {
        Map<String, Object> config = this.configDao.getAllConfig(this.taskPassword, PackagePathUtil.getTaskPath(taskId));
        config.putAll(this.configDao.getAllConfig(this.resourePassword, PackagePathUtil.getResourcePath(taskId)));
        RMap<String, Object> taskconfigs = this.redissonClient.getMap("task_configurations");
        for (String key : config.keySet()) {
            if (Objects.nonNull(config.get(key)) && !"null".equalsIgnoreCase(config.get(key).toString())) {
                taskconfigs.put(key, config.get(key));
                continue;
            }
            taskconfigs.put(key, "");
        }
    }

    @Override
    public String getTaskConfig(String taskId, String key) {
        if (taskId == null || taskId.isEmpty()) {
            return "";
        }
        RMap<String, String> taskconfigs = this.redissonClient.getMap("task_configurations");
        Object cached = taskconfigs.get(key);
        if (cached != null) {
            return cached.toString();
        }
        String value = this.taskDao.getTaskConfig(taskId, key);
        value = value == null ? "" : value;
        taskconfigs.put(key, value);
        return value;
    }

    @Override
    public ExportAnsPackVo checkExportAnsPack(String taskId) {
        ExportAnsPackVo exportAnsPackVo = new ExportAnsPackVo();
        List examineeInfos = this.examineeDao.getAllExaminees(taskId).stream().filter(s -> s.getCrcCode() != null).collect(Collectors.toList());
        exportAnsPackVo.setAllAnsPackCount(examineeInfos.size());
        int absentAnsPackCount = 0;
        int damagedAnsPackCount = 0;
        int checkedAnsPackCount = 0;
        ArrayList<ExamineeInfo> absentList = new ArrayList<ExamineeInfo>();
        ArrayList<ExamineeInfo> damagedList = new ArrayList<ExamineeInfo>();
        for (ExamineeInfo examineeInfo : examineeInfos) {
            File ansFile = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, taskId, "Examinees", examineeInfo.getBatchNum().toString(), examineeInfo.getExamineeId() + ".oef").toFile();
            if (!ansFile.exists()) {
                ++absentAnsPackCount;
                absentList.add(examineeInfo);
                continue;
            }
            byte[] bytes = com.iflytek.utp.commons.util.FileUtils.getBytes(ansFile);
            String code = DigestUtils.md5Hex(bytes);
            if (!code.equals(examineeInfo.getCrcCode())) {
                ++damagedAnsPackCount;
                damagedList.add(examineeInfo);
                continue;
            }
            ++checkedAnsPackCount;
        }
        exportAnsPackVo.setAbsentAnsPackCount(absentAnsPackCount);
        exportAnsPackVo.setDamagedAnsPackCount(damagedAnsPackCount);
        exportAnsPackVo.setCheckedAnsPackCount(checkedAnsPackCount);
        exportAnsPackVo.setAbsentList(absentList);
        exportAnsPackVo.setDamagedList(damagedList);
        exportAnsPackVo.setSuccess(checkedAnsPackCount == examineeInfos.size());
        return exportAnsPackVo;
    }

    @Override
    public ExportAnsPackVo onlineUploadAnswer(OnlineUploadAnsDto uploadAnsDto) {
        String taskId = uploadAnsDto.getTaskId();
        String planId = this.configDao.getConfigByKey(this.taskPassword, PackagePathUtil.getTaskPath(taskId), "PlanID");
        String examRoomId = this.configDao.getConfigByKey(this.taskPassword, PackagePathUtil.getTaskPath(taskId), "ExamRoomID");
        String examRoomName = this.configDao.getConfigByKey(this.taskPassword, PackagePathUtil.getTaskPath(taskId), "ExamRoomName");
        try {
            if (StringUtils.isAnyEmpty(planId, examRoomId, examRoomName)) {
                throw new BusinessError("task\u6570\u636e\u5e93\u4e2dPlanID\u3001ExamRoomID\u3001ExamRoomName\u4e0d\u80fd\u4e3a\u7a7a\uff01");
            }
            uploadAnsDto.setPlanId(Integer.valueOf(planId));
            uploadAnsDto.setExamRoomId(Integer.valueOf(examRoomId));
            uploadAnsDto.setExamRoomName(examRoomName);
        }
        catch (NumberFormatException e) {
            LOGGER.error(e.getMessage());
            throw new BusinessError("task\u6570\u636e\u5e93\u4e2dPlanID\u6216ExamRoomID\u7c7b\u578b\u9519\u8bef\uff01");
        }
        String answerPath = Constants.ResourceContants.RESOURCE_KDXF + File.separator + taskId;
        File examinees = new File(answerPath + File.separator + "Examinees");
        File taskDb = new File(answerPath + File.separator + "Task.db3");
        if (!examinees.exists()) {
            examinees.mkdirs();
        }
        if (taskDb.exists()) {
            String zipFilePath;
            String tempPath;
            String zipFileName = taskId + ".zip";
            try {
                tempPath = Constants.ResourceContants.RESOURCES_TEMP + File.separator + "TempExaminees";
                String tempExamineesFolder = tempPath + File.separator + "Examinees";
                File examineesTempFile = new File(tempExamineesFolder);
                com.iflytek.utp.commons.util.FileUtils.copyDir(examinees, examineesTempFile);
                com.iflytek.utp.commons.util.FileUtils.copyFileToDirectory(taskDb, new File(tempPath));
                zipFilePath = answerPath + File.separator + zipFileName;
                KernelUtil.compress(tempPath + File.separator + "*", zipFilePath, "", "7z");
            }
            catch (IOException e) {
                LOGGER.error(e.getMessage());
                throw new BusinessError("\u538b\u7f29\u6587\u4ef6\u5931\u8d25");
            }
            this.uploadAnsToUtm(uploadAnsDto, zipFilePath);
            this.taskDao.updateTaskStatus(taskId, Constants.TaskStatus.EXAM_RECOVERED);
            ExportAnsPackVo ansPackVo = this.checkExportAnsPack(taskId);
            com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(tempPath);
            return ansPackVo;
        }
        throw new BusinessError("\u4efb\u52a1\u6570\u636e\u5e93\u6587\u4ef6\u4e0d\u5b58\u5728");
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public ProgressVo getProgressFromUtm(OnlineUploadAnsDto taskInfoDto) {
        String address;
        RBucket utmUploadFlag = this.redissonClient.getBucket(taskInfoDto.getPlanId() + "_" + taskInfoDto.getTaskId() + "_" + taskInfoDto.getOrgId() + "_" + taskInfoDto.getExamRoomId() + "_utmUpload");
        File file = new File(taskInfoDto.getFilePath());
        if (!file.isFile() || !file.exists()) throw new BusinessError("\u6587\u4ef6\u4e0d\u5b58\u5728");
        NumberFormat nt = NumberFormat.getPercentInstance();
        nt.setMinimumFractionDigits(2);
        if (StringUtils.isNotEmpty((String)utmUploadFlag.get())) {
            ProgressVo result = new ProgressVo();
            result.setStatus(0);
            result.setBytesRead(Constants.TOTAL_LENGTH);
            result.setPercentProgress(nt.format((double)((float)result.getBytesRead() / (float)file.length()) * 0.18));
            LOGGER.info("\u4e0a\u4f20\u8fdb\u5ea6\uff1a{}", (Object)result.getPercentProgress());
            return result;
        }
        RBucket<String> utmAddress = this.redissonClient.getBucket(taskInfoDto.getPlanId() + "_" + taskInfoDto.getTaskId() + "_" + taskInfoDto.getOrgId() + "_" + taskInfoDto.getExamRoomId() + "_utmAddress");
        if (StringUtils.isEmpty((String)utmAddress.get())) {
            List<ManagerCenters> managerCentersList = this.loginDao.getCenterByType(PackagePathUtil.getExamInfoPath(), 0);
            if (CollectionUtils.isEmpty(managerCentersList)) {
                throw new BusinessError("\u8bf7\u914d\u7f6e\u7ba1\u7406\u4e2d\u5fc3\u5730\u5740\uff01");
            }
            address = managerCentersList.get(0).getAddress();
            if (StringUtils.isEmpty(address)) {
                throw new BusinessError("\u672a\u914d\u7f6e\u5728\u7ebf\u767b\u5f55\u5730\u5740\uff01");
            }
            utmAddress.set(address, 30L, TimeUnit.MINUTES);
        } else {
            address = (String)utmAddress.get();
        }
        String url = address + "/progress";
        ResponseEntity<String> response = null;
        try {
            OnlineUploadAnsDto param = new OnlineUploadAnsDto();
            param.setPlanId(taskInfoDto.getPlanId());
            param.setTaskId(taskInfoDto.getTaskId());
            param.setOrgId(taskInfoDto.getOrgId());
            param.setExamRoomId(taskInfoDto.getExamRoomId());
            response = this.restTemplate.postForEntity(url, (Object)param, String.class, new Object[0]);
        }
        catch (Exception e) {
            LOGGER.error(e.getMessage());
            throw new BusinessError("\u8bf7\u6c42UTM\u8003\u573a\u5217\u8868\u51fa\u9519\uff01");
        }
        Integer status = response.getStatusCodeValue();
        if (!status.equals(Constants.UtmValue.RESPONSE_SUCCESS_CODE)) throw new BusinessError("UTM\u7cfb\u7edf\u670d\u52a1\u51fa\u9519\uff0c\u72b6\u6001\u7801\u4e3a\uff1a" + status);
        String body = (String)response.getBody();
        JSONObject jsonObject = JSONObject.parseObject(body);
        if (!"1000".equals(jsonObject.getString("code"))) throw new BusinessError(jsonObject.getString("message"));
        ProgressVo result = JSONArray.parseObject(jsonObject.getString("data"), ProgressVo.class);
        if (ObjectUtils.isEmpty(result)) {
            result = new ProgressVo();
            LOGGER.info("\u4e0a\u4f20\u8fdb\u5ea6\uff1a{}", (Object)result.getPercentProgress());
            return result;
        }
        result.setContentLength(file.length());
        if (result.getStatus() == 3) {
            result.setPercentProgress("100.00%");
        } else if (result.getStatus() == 2) {
            result.setPercentProgress(nt.format((double)((float)result.getBytesRead() / (float)file.length()) * 0.38 + 0.6));
        } else {
            if (result.getStatus() != 1) throw new BusinessError("\u4e0a\u4f20\u6587\u4ef6\u5931\u8d25\uff01");
            result.setPercentProgress(nt.format((double)((float)result.getBytesRead() / (float)file.length()) * 0.38 + 0.2));
        }
        LOGGER.info("\u4e0a\u4f20\u8fdb\u5ea6\uff1a{}", (Object)result.getPercentProgress());
        return result;
    }

    @Override
    public boolean downloadTaskOnline(String taskId, String fileName) {
        try {
            this.utmWebService.downloadPlanTask(taskId, fileName);
        }
        catch (Exception ex) {
            LOGGER.error("[downloadTaskOnline]errmsg:{}; {}", (Object)ex.getMessage(), (Object)ex.getStackTrace());
            return false;
        }
        return true;
    }

    private void uploadAnsToUtm(OnlineUploadAnsDto uploadAnsDto, String zipFilePath) {
        List<ExamineeInfo> allExaminees = this.examineeDao.getAllExaminees(uploadAnsDto.getTaskId());
        List<ManagerCenters> managerCentersList = this.loginDao.getCenterByType(PackagePathUtil.getExamInfoPath(), 0);
        if (CollectionUtils.isEmpty(managerCentersList)) {
            throw new BusinessError("\u8bf7\u914d\u7f6e\u7ba1\u7406\u4e2d\u5fc3\u5730\u5740\uff01");
        }
        String address = managerCentersList.get(0).getAddress();
        if (StringUtils.isEmpty(address)) {
            throw new BusinessError("\u672a\u914d\u7f6e\u5728\u7ebf\u767b\u5f55\u5730\u5740\uff01");
        }
        HashMap<String, Object> params = Maps.newHashMap();
        params.put("planId", uploadAnsDto.getPlanId());
        params.put("orgId", uploadAnsDto.getOrgId());
        params.put("examRoomId", uploadAnsDto.getExamRoomId());
        params.put("examRoomName", uploadAnsDto.getExamRoomName());
        params.put("examineeStateList", allExaminees);
        FileSystemResource fileSystemResource = new FileSystemResource(zipFilePath);
        if (!fileSystemResource.exists()) {
            throw new BusinessError("\u538b\u7f29\u6587\u4ef6\u4e0d\u5b58\u5728\uff01");
        }
        String code = MD5Helper.getMD5(new File(zipFilePath));
        params.put("md5", code);
        MediaType type = MediaType.parseMediaType("multipart/form-data");
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(type);
        headers.set("planId", String.valueOf(uploadAnsDto.getPlanId()));
        headers.set("orgId", String.valueOf(uploadAnsDto.getOrgId()));
        headers.set("examRoomId", String.valueOf(uploadAnsDto.getExamRoomId()));
        headers.set("md5", code);
        LinkedMultiValueMap<String, Object> form = new LinkedMultiValueMap<String, Object>();
        form.add("file", fileSystemResource);
        form.add("examRoomAnswer", JSON.toJSONString(params));
        HttpEntity files = new HttpEntity(form, headers);
        ResponseEntity<String> responseEntity = null;
        try {
            responseEntity = this.restTemplate.postForEntity(address + "/task/answer/upload", files, String.class, new Object[0]);
        }
        catch (Exception e) {
            throw new BusinessError(e.getMessage());
        }
        String result = (String)responseEntity.getBody();
        JSONObject jsonObject = JSONObject.parseObject(result);
        if (!"1000".equals(jsonObject.getString("code"))) {
            throw new BusinessError(jsonObject.getString("message"));
        }
    }

    @Override
    public String getExaminfoConfig(String key) {
        return this.examInfoDao.getExaminfoConfig(key);
    }

    @Override
    public void getTaskModuleMD5(String taskId) {
        RMap map = this.redissonClient.getMap("cuurenttaskmodulesmd");
        File modules = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, taskId, "Papers", "Modules").toFile();
        if (modules.exists() && modules.isDirectory()) {
            File[] files = modules.listFiles((file, s) -> s.endsWith(".upk"));
            if (files == null || files.length == 0) {
                throw new BusinessError("\u6d41\u7a0b\u6587\u4ef6\u4e0d\u5b58\u5728");
            }
            Arrays.asList(files).forEach(file -> {
                try {
                    map.put(file.getName(), DigestUtils.md5Hex(FileUtils.readFileToByteArray(file)));
                }
                catch (IOException e) {
                    throw new BusinessError("\u8ba1\u7b97\u6d41\u7a0b\u6587\u4ef6\u7684MD5\u5931\u8d25");
                }
            });
        }
    }
}

