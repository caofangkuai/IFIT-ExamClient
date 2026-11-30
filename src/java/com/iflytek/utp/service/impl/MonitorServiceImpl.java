/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.TypeReference;
import com.corundumstudio.socketio.AckCallback;
import com.google.common.cache.Cache;
import com.google.common.cache.CacheBuilder;
import com.google.common.collect.Maps;
import com.iflytek.utp.commons.annotation.TaskTransaction;
import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.common.WebsocketMsg;
import com.iflytek.utp.commons.config.MkConfig;
import com.iflytek.utp.commons.enums.SocketCommand;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.DbHelper;
import com.iflytek.utp.commons.util.FileUtils;
import com.iflytek.utp.commons.util.JsonUtil;
import com.iflytek.utp.commons.util.MD5Helper;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.commons.util.kernel.KernelUtil;
import com.iflytek.utp.commons.util.kernel.SndConverterUtil;
import com.iflytek.utp.dao.ConfigDao;
import com.iflytek.utp.dao.ExamBatchDao;
import com.iflytek.utp.dao.ExamClientsDao;
import com.iflytek.utp.dao.ExamInfoDao;
import com.iflytek.utp.dao.ExamineeDao;
import com.iflytek.utp.dao.PaperDao;
import com.iflytek.utp.dao.dto.AbsentDto;
import com.iflytek.utp.dao.dto.ExamineeDto;
import com.iflytek.utp.dao.dto.FailDto;
import com.iflytek.utp.dao.dto.OnSiteDto;
import com.iflytek.utp.dao.dto.RecoverDto;
import com.iflytek.utp.dao.dto.SelectExamineeDto;
import com.iflytek.utp.dao.dto.UnAudioDto;
import com.iflytek.utp.dao.dto.VerifyAnswerDto;
import com.iflytek.utp.dao.dto.VerifyInfoDto;
import com.iflytek.utp.dao.pojo.Client;
import com.iflytek.utp.dao.pojo.DBParam;
import com.iflytek.utp.dao.pojo.ExamBatch;
import com.iflytek.utp.dao.pojo.ExamInfoTask;
import com.iflytek.utp.dao.pojo.Examinee;
import com.iflytek.utp.dao.pojo.ExamineeInfo;
import com.iflytek.utp.dao.pojo.PaperGroup;
import com.iflytek.utp.dao.pojo.QuestionAudio;
import com.iflytek.utp.dao.pojo.Section;
import com.iflytek.utp.dao.pojo.TaskDetailParams;
import com.iflytek.utp.dao.vo.AnswerProgressVo;
import com.iflytek.utp.dao.vo.BatchAndExamineeVo;
import com.iflytek.utp.dao.vo.BatchDetailVo;
import com.iflytek.utp.dao.vo.BatchReportInfoVo;
import com.iflytek.utp.dao.vo.BatchReportPdfVo;
import com.iflytek.utp.dao.vo.EcpStateVo;
import com.iflytek.utp.dao.vo.ExamStateVo;
import com.iflytek.utp.dao.vo.MonitorVo;
import com.iflytek.utp.dao.vo.RecommendatoryBatch;
import com.iflytek.utp.dao.vo.TaskInfoByConfigVo;
import com.iflytek.utp.service.ExamBatchService;
import com.iflytek.utp.service.ExamClientRestartGuard;
import com.iflytek.utp.service.ExamineeService;
import com.iflytek.utp.service.MonitorService;
import com.iflytek.utp.service.socketIo.MessageEventHandler;
import io.netty.util.internal.StringUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.collections4.MapUtils;
import org.apache.commons.compress.utils.Lists;
import org.apache.commons.lang3.ObjectUtils;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Node;
import org.dom4j.io.SAXReader;
import org.dom4j.tree.DefaultElement;
import org.redisson.api.RBucket;
import org.redisson.api.RList;
import org.redisson.api.RMap;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class MonitorServiceImpl
implements MonitorService {
    private static final Logger LOGGER = LoggerFactory.getLogger(MonitorServiceImpl.class);
    private static final ConcurrentMap<String, CountedLock> ANSWER_LOCKS = new ConcurrentHashMap<String, CountedLock>();
    private static final long ANSWER_LOCK_WAIT_SECONDS = 3L;
    private static final Cache<String, String> VERIFIED_ANSWER_FILES = CacheBuilder.newBuilder().maximumSize(20000L).expireAfterWrite(12L, TimeUnit.HOURS).build();
    @Value(value="${task.password}")
    private String taskPassword;
    @Value(value="${examInfo.password}")
    private String examInfoPassword;
    @Value(value="${oec.password}")
    private String oecPassword;
    @Value(value="${redis.port:6380}")
    private String redisPort;
    @Value(value="${exam.broadcast.batch-size:20}")
    private int examBroadcastBatchSize;
    @Value(value="${exam.broadcast.batch-interval-millis:1000}")
    private long examBroadcastBatchIntervalMillis;
    @Autowired
    private ExamInfoDao examInfoDao;
    @Autowired
    private PaperDao paperDao;
    @Autowired
    private ExamBatchDao examBatchDao;
    @Autowired
    private ExamineeDao examineeDao;
    @Autowired
    private ConfigDao configDao;
    @Autowired
    private ExamClientsDao examClientsDao;
    @Autowired
    private RedissonClient redissonClient;
    @Autowired
    private ExamClientRestartGuard examClientRestartGuard;
    @Autowired
    private MessageEventHandler messageEventHandler;
    @Autowired
    private ExamBatchService examBatchService;
    @Autowired
    private ExamineeService examineeService;

    @Override
    public MonitorVo monitorExamInfo(String taskId, Integer batchNum) {
        MonitorVo monitorVo = new MonitorVo();
        ExamInfoTask examInfoTask = this.examInfoDao.getTask(taskId);
        if (examInfoTask == null) {
            throw new BusinessError("任务不存在！");
        }
        monitorVo.setExamInfoTask(examInfoTask);
        ExamBatch examBatch = this.examBatchService.getBatchByNum(taskId, batchNum);
        if (Objects.isNull(examBatch)) {
            throw new BusinessError("场次不存在！");
        }
        monitorVo.setExamBatch(examBatch);
        PaperGroup paperGroup = this.paperDao.getPaperGroupByCode(taskId, examBatch.getPaperGroupCode());
        monitorVo.setPaperGroup(paperGroup);
        monitorVo.setPaperCount(paperGroup.getPapers().size());
        TaskDetailParams taskDetailParams = new TaskDetailParams();
        taskDetailParams.setTaskId(taskId);
        monitorVo.setAllExamCount(this.examineeDao.getValidExamineesByBatchNum(taskId, batchNum).size());
        return monitorVo;
    }

    @Override
    public BatchReportInfoVo batchReport(String taskId, Integer batchNum) {
        BatchReportInfoVo batchReportInfoVo = new BatchReportInfoVo();
        String path = PackagePathUtil.getTaskPath(taskId);
        if (batchNum == null) {
            batchNum = Integer.valueOf(this.configDao.getConfigByKey(this.taskPassword, path, "CurExamBatch"));
        }
        BatchDetailVo vo = new BatchDetailVo();
        List<ExamineeInfo> examineeInfoList = this.examineeDao.getExamineeDetailsByBatchNum(taskId, batchNum);
        for (ExamineeInfo ex : examineeInfoList) {
            if (ex.getEnabled() == 0) {
                List<ExamineeInfo> tranExaminee = this.examineeDao.getExamineeById(taskId, ex.getExamineeId());
                for (ExamineeInfo ex2 : tranExaminee) {
                    if (!ex.getBatchNum().equals(ex2.getChangedBatch())) continue;
                    ex.setChangingBatch(ex2.getBatchNum());
                    ex.setChangingBatchName(ex2.getBatchName());
                }
            }
            if (ex.getChangingBatch() != null) continue;
            ex.setChangingBatch(-1);
        }
        ExamBatch examBatch = this.examBatchDao.getBatchByBatchNum(taskId, batchNum);
        if (Objects.isNull(examBatch)) {
            throw new BusinessError("场次信息不存在！");
        }
        vo.setExamBatch(examBatch);
        vo.setExamineeCounts(examineeInfoList.size());
        Map<String, Object> countStateMap = this.countState(examineeInfoList, examBatch);
        vo.setExamSuccCounts((Integer)countStateMap.get("successCount"));
        vo.setExamFailedCounts((Integer)countStateMap.get("failCount"));
        vo.setAbsentCount((Integer)countStateMap.get("absentCount"));
        vo.setRecoverCount((Integer)countStateMap.get("recoverCount"));
        batchReportInfoVo.setBatchStatusCount(vo);
        batchReportInfoVo.setFailExamList((List)countStateMap.get("failExamList"));
        batchReportInfoVo.setAbsentExamList((List)countStateMap.get("absentExamList"));
        batchReportInfoVo.setRecoverExamList((List)countStateMap.get("recoverExamList"));
        batchReportInfoVo.setAudioAbnormalList((List)countStateMap.get("audioAbnormalList"));
        batchReportInfoVo.setOnSiteList((List)countStateMap.get("onSiteList"));
        return batchReportInfoVo;
    }

    @Override
    public boolean updateStatus(List<ExamineeInfo> list, String taskId) {
        return this.examineeDao.updateStatus(list, taskId);
    }

    @Override
    public boolean setDefaultPage(String taskId, String pageValue) {
        String path = PackagePathUtil.getExamInfoPath();
        HashMap<String, String> configMap = new HashMap<String, String>();
        configMap.put("TaskId", taskId);
        configMap.put("DefaultPage", pageValue);
        return this.configDao.setConfiguration(configMap, path, this.examInfoPassword);
    }

    @Override
    public TaskInfoByConfigVo getDefaultPage() {
        String path = PackagePathUtil.getExamInfoPath();
        TaskInfoByConfigVo taskInfoByConfigVo = new TaskInfoByConfigVo();
        String taskId = this.configDao.getConfigByKey(this.examInfoPassword, path, "TaskId");
        String url = this.configDao.getConfigByKey(this.examInfoPassword, path, "DefaultPage");
        taskInfoByConfigVo.setUrl(url);
        if (taskId != null) {
            taskInfoByConfigVo.setExamInfoTask(this.examInfoDao.getTaskByTaskIdNoExc(taskId));
            return taskInfoByConfigVo;
        }
        taskInfoByConfigVo.setExamInfoTask(null);
        return taskInfoByConfigVo;
    }

    @Override
    public BatchAndExamineeVo getExamineeListAndBatchList(SelectExamineeDto selectExamineeDto) throws IllegalAccessException {
        BatchAndExamineeVo batchAndExamineeVo = new BatchAndExamineeVo();
        batchAndExamineeVo.setExamBatches(this.examBatchService.getAllBatchList(selectExamineeDto.getTaskId()));
        batchAndExamineeVo.setExamineeInfos(this.examineeService.getExamineeList(selectExamineeDto));
        return batchAndExamineeVo;
    }

    @Override
    @TaskTransaction(value="taskId")
    public void handlerExamState(List<ExamineeInfo> examinees, String taskId, Integer type) throws IOException {
        try {
            if (0 == type) {
                this.endExamHandler(examinees, taskId);
            } else {
                this.modifyExamState(examinees, taskId, type);
            }
        }
        catch (Throwable t) {
            LOGGER.error(t.getMessage(), t);
            throw t;
        }
    }

    private void endExamHandler(List<ExamineeInfo> examinees, String taskId) {
        String arrangeCategory = this.configDao.getConfigByKey(this.taskPassword, PackagePathUtil.getTaskPath(taskId), "ArrangeCategory");
        String updateSql = "update Examinees set PaperCode=?,SeatCode=?,LoginIP=?,ExamState=?,FlowState=?,ResultFlag=?,FlagMessage=?,SpeechLevel=? ,Enabled = ? where ExamineeId = ? And BatchNum = ?";
        String insertSql = "insert into Examinees (ExamineeId,ExamineeName,Photograph,BatchNum,ArrangedCode,Gender,Birthday,SchoolName,CardId,ChangedBatch,Password,Origin,Enabled) values (?,?,?,?,?,?,?,?,?,?,?,?,1)";
        ArrayList<DBParam> updateParams = Lists.newArrayList();
        ArrayList<DBParam> insertParms = Lists.newArrayList();
        for (ExamineeInfo paramExaminee : examinees) {
            List<ExamineeInfo> allExaminee = this.examineeDao.getExamineeById(taskId, paramExaminee.getExamineeId());
            ExamineeInfo enabledExaminee = allExaminee.stream().filter(e -> Constants.Enabled.ALLOWED.equals(e.getEnabled())).findFirst().orElseThrow(() -> new BusinessError("无可用考生信息！"));
            if (!(paramExaminee.getBatchNum().equals(enabledExaminee.getBatchNum()) || Constants.ExamState.DEFAULT.equals(enabledExaminee.getExamState()) && paramExaminee.getBatchNum().equals(enabledExaminee.getChangedBatch()))) {
                throw new BusinessError("考生" + paramExaminee.getExamineeId() + "禁止操作第" + paramExaminee.getBatchNum() + "批次信息！");
            }
            DBParam updateParam = new DBParam();
            updateParam.addParam(paramExaminee.getPaperCode());
            updateParam.addParam(paramExaminee.getSeatCode());
            updateParam.addParam(paramExaminee.getLoginIp());
            updateParam.addParam(paramExaminee.getExamState());
            updateParam.addParam(paramExaminee.getFlowState());
            updateParam.addParam(paramExaminee.getResultFlag());
            updateParam.addParam(paramExaminee.getFlagMessage());
            updateParam.addParam(paramExaminee.getSpeechLevel() == null ? 0 : paramExaminee.getSpeechLevel());
            if (Constants.ExamResultFlag.RE_EXAMINE.equals(paramExaminee.getResultFlag()) && "2".equals(arrangeCategory)) {
                this.checkBatch(taskId, paramExaminee);
                updateParam.addParam(Constants.Enabled.DISALLOWED);
                DBParam insertParam = new DBParam();
                insertParam.addParam(enabledExaminee.getExamineeId());
                insertParam.addParam(enabledExaminee.getExamineeName());
                insertParam.addParam(enabledExaminee.getPhotograph());
                insertParam.addParam(paramExaminee.getChangedBatch());
                insertParam.addParam(enabledExaminee.getArrangedCode());
                insertParam.addParam(enabledExaminee.getGender());
                insertParam.addParam(enabledExaminee.getBirthday());
                insertParam.addParam(enabledExaminee.getSchoolName());
                insertParam.addParam(enabledExaminee.getCardId());
                insertParam.addParam(paramExaminee.getBatchNum());
                insertParam.addParam(enabledExaminee.getPassword());
                insertParam.addParam(enabledExaminee.getOrigin());
                insertParms.add(insertParam);
            } else {
                updateParam.addParam(Constants.Enabled.ALLOWED);
            }
            updateParam.addParam(paramExaminee.getExamineeId());
            updateParam.addParam(paramExaminee.getBatchNum());
            updateParams.add(updateParam);
        }
        if (CollectionUtils.isNotEmpty(updateParams)) {
            DbHelper.batchInsert(updateSql, updateParams);
        }
        if (CollectionUtils.isNotEmpty(insertParms)) {
            DbHelper.batchInsert(insertSql, insertParms);
        }
    }

    private void modifyExamState(List<ExamineeInfo> examinees, String taskId, Integer type) throws IOException {
        String updateSql = "update Examinees set ResultFlag = ?,Enabled=? where ExamineeId = ? and BatchNum = ?";
        String updateSql2 = "update Examinees set BatchNum = ? where ID= ?";
        String updateSq3 = "update Examinees set ResultFlag = ?,Enabled=?, ExamState=? where ExamineeId = ? and BatchNum = ?";
        String insertSql = "insert into Examinees (ExamineeId,ExamineeName,Photograph,BatchNum,ArrangedCode,Gender,Birthday,SchoolName,CardId,ChangedBatch,Password,Origin,Enabled) values (?,?,?,?,?,?,?,?,?,?,?,?,1)";
        String deleteSql = "delete from Examinees where ID = ?";
        ArrayList<DBParam> updateParams = Lists.newArrayList();
        ArrayList<DBParam> updateParams2 = Lists.newArrayList();
        ArrayList<DBParam> updateExistedParams = Lists.newArrayList();
        ArrayList<DBParam> insertParams = Lists.newArrayList();
        ArrayList<DBParam> deleteParams = Lists.newArrayList();
        String arrangeCategory = this.configDao.getConfigByKey(this.taskPassword, PackagePathUtil.getTaskPath(taskId), "ArrangeCategory");
        for (ExamineeInfo paramExaminee : examinees) {
            List<ExamineeInfo> allExaminee = this.examineeDao.getExamineeById(taskId, paramExaminee.getExamineeId());
            ExamineeInfo currentExaminee = allExaminee.stream().filter(e -> paramExaminee.getBatchNum().equals(e.getBatchNum())).findFirst().orElseThrow(() -> new BusinessError("考生信息不存在"));
            ExamineeInfo enabledExaminee = allExaminee.stream().filter(e -> Constants.Enabled.ALLOWED.equals(e.getEnabled())).findFirst().get();
            if (!(paramExaminee.getBatchNum().equals(enabledExaminee.getBatchNum()) || Constants.ExamState.DEFAULT.equals(enabledExaminee.getExamState()) && paramExaminee.getBatchNum().equals(enabledExaminee.getChangedBatch()))) {
                throw new BusinessError("考生" + paramExaminee.getExamineeId() + "禁止操作第" + paramExaminee.getBatchNum() + "批次信息！");
            }
            if (Constants.ExamResultFlag.RE_EXAMINE.equals(paramExaminee.getResultFlag()) && "2".equals(arrangeCategory)) {
                this.checkBatch(taskId, paramExaminee);
                if (allExaminee.size() == 1 || (!Constants.ExamState.DEFAULT.equals(currentExaminee.getExamState()) || !Constants.ExamResultFlag.DEFAULT.equals(currentExaminee.getResultFlag())) && enabledExaminee.getBatchNum().equals(currentExaminee.getBatchNum())) {
                    this.reExaming(updateParams, insertParams, paramExaminee, currentExaminee, enabledExaminee, allExaminee, updateExistedParams, type);
                    continue;
                }
                if (enabledExaminee.getChangedBatch().equals(paramExaminee.getChangedBatch())) {
                    DBParam deleteParam = new DBParam();
                    deleteParam.addParam(enabledExaminee.getId());
                    deleteParams.add(deleteParam);
                    DBParam updateParam = new DBParam();
                    updateParam.addParam(Constants.ExamResultFlag.DEFAULT);
                    updateParam.addParam(Constants.Enabled.ALLOWED);
                    if (2 == type) {
                        updateParam.addParam(paramExaminee.getExamState());
                    }
                    updateParam.addParam(paramExaminee.getExamineeId());
                    updateParam.addParam(enabledExaminee.getChangedBatch());
                    updateParams.add(updateParam);
                    continue;
                }
                DBParam updateParam2 = new DBParam();
                updateParam2.addParam(paramExaminee.getChangedBatch());
                updateParam2.addParam(enabledExaminee.getId());
                updateParams2.add(updateParam2);
                continue;
            }
            if (Constants.ResultState.RECOVER_EXAM.equals(currentExaminee.getResultFlag()) && (Constants.ExamState.EXAM_SUCCESS.equals(paramExaminee.getExamState()) || Constants.ExamState.AUDIO_ABNORMAL.equals(paramExaminee.getExamState()))) {
                File tempAnswer = Paths.get(Constants.ResourceContants.RESOURCES_RECOVER_ANSWER, taskId, currentExaminee.getBatchNum().toString(), currentExaminee.getExamineeId() + ".oef").toFile();
                File answer = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, taskId, "Examinees", currentExaminee.getBatchNum().toString(), currentExaminee.getExamineeId() + ".oef").toFile();
                FileUtils.copyFile(tempAnswer, answer);
                FileUtils.deleteQuietly(tempAnswer);
            }
            if (enabledExaminee.getBatchNum().equals(currentExaminee.getBatchNum())) {
                DBParam updateParam = new DBParam();
                updateParam.addParam(paramExaminee.getResultFlag());
                updateParam.addParam(Constants.Enabled.ALLOWED);
                if (2 == type) {
                    updateParam.addParam(paramExaminee.getExamState());
                }
                updateParam.addParam(paramExaminee.getExamineeId());
                updateParam.addParam(paramExaminee.getBatchNum());
                updateParams.add(updateParam);
                continue;
            }
            this.cancelReExaming(updateParams, deleteParams, paramExaminee, enabledExaminee, type);
        }
        if (CollectionUtils.isNotEmpty(deleteParams)) {
            DbHelper.batchInsert(deleteSql, deleteParams);
        }
        if (CollectionUtils.isNotEmpty(updateParams)) {
            if (2 == type) {
                DbHelper.batchInsert(updateSq3, updateParams);
            } else {
                DbHelper.batchInsert(updateSql, updateParams);
            }
        }
        if (CollectionUtils.isNotEmpty(updateExistedParams)) {
            DbHelper.batchInsert(updateSql, updateExistedParams);
        }
        if (CollectionUtils.isNotEmpty(updateParams2)) {
            DbHelper.batchInsert(updateSql2, updateParams2);
        }
        if (CollectionUtils.isNotEmpty(insertParams)) {
            DbHelper.batchInsert(insertSql, insertParams);
        }
        this.redissonClient.getList("recoverExaminees").delete();
    }

    private void cancelReExaming(List<DBParam> updateParams, List<DBParam> deleteParams, ExamineeInfo paramExaminee, ExamineeInfo enabledExaminee, Integer type) {
        DBParam deleteParam = new DBParam();
        deleteParam.addParam(enabledExaminee.getId());
        deleteParams.add(deleteParam);
        DBParam updateParam = new DBParam();
        updateParam.addParam(paramExaminee.getResultFlag());
        updateParam.addParam(Constants.Enabled.ALLOWED);
        if (2 == type) {
            updateParam.addParam(paramExaminee.getExamState());
        }
        updateParam.addParam(paramExaminee.getExamineeId());
        updateParam.addParam(enabledExaminee.getChangedBatch());
        updateParams.add(updateParam);
    }

    private void reExaming(List<DBParam> updateParams, List<DBParam> insertParams, ExamineeInfo paramExaminee, ExamineeInfo currentExaminee, ExamineeInfo enabledExaminee, List<ExamineeInfo> allExaminee, List<DBParam> updateExistedParams, Integer type) {
        DBParam updateParam = new DBParam();
        updateParam.addParam(paramExaminee.getResultFlag());
        updateParam.addParam(Constants.Enabled.DISALLOWED);
        if (2 == type) {
            updateParam.addParam(paramExaminee.getExamState());
        }
        updateParam.addParam(paramExaminee.getExamineeId());
        updateParam.addParam(paramExaminee.getBatchNum());
        updateParams.add(updateParam);
        ExamineeInfo examineeInfo = allExaminee.stream().filter(s -> s.getBatchNum().equals(paramExaminee.getChangedBatch())).findFirst().orElse(null);
        if (Objects.isNull(examineeInfo)) {
            DBParam insertParam = this.setInsertParam(paramExaminee, currentExaminee, enabledExaminee);
            insertParams.add(insertParam);
        } else {
            DBParam updateExistedParam = new DBParam();
            updateExistedParam.addParam(Constants.ExamResultFlag.DEFAULT);
            updateExistedParam.addParam(Constants.Enabled.ALLOWED);
            updateExistedParam.addParam(paramExaminee.getExamineeId());
            updateExistedParam.addParam(paramExaminee.getChangedBatch());
            updateExistedParams.add(updateExistedParam);
        }
    }

    private DBParam setInsertParam(ExamineeInfo paramExaminee, ExamineeInfo currentExaminee, ExamineeInfo enabledExaminee) {
        DBParam insertParam = new DBParam();
        insertParam.addParam(currentExaminee.getExamineeId());
        insertParam.addParam(currentExaminee.getExamineeName());
        insertParam.addParam(currentExaminee.getPhotograph());
        insertParam.addParam(paramExaminee.getChangedBatch());
        insertParam.addParam(currentExaminee.getArrangedCode());
        insertParam.addParam(currentExaminee.getGender());
        insertParam.addParam(currentExaminee.getBirthday());
        insertParam.addParam(currentExaminee.getSchoolName());
        insertParam.addParam(currentExaminee.getCardId());
        insertParam.addParam(currentExaminee.getBatchNum());
        insertParam.addParam(currentExaminee.getPassword());
        insertParam.addParam(enabledExaminee.getOrigin());
        return insertParam;
    }

    @Override
    public Boolean prepareExam(String taskId, Integer batchNum) {
        this.examClientRestartGuard.clear();
        RBucket<String> batchIdentity = this.redissonClient.getBucket("batchIdentity");
        batchIdentity.set(UUID.randomUUID().toString());
        this.examBatchDao.updateBatchStateByNum(taskId, batchNum, Constants.BatchState.PREPARE);
        HashMap<String, String> config = Maps.newHashMap();
        config.put("CurExamBatch", batchNum.toString());
        this.configDao.setConfiguration(config, PackagePathUtil.getTaskPath(taskId), this.taskPassword);
        this.redissonClient.getBucket("isStartUp").set(Constants.StartupState.STARTUP);
        this.redissonClient.getBucket("task_examphase").set(Constants.BatchState.PREPARE);
        WebsocketMsg<String> websocketMsg = new WebsocketMsg<String>(SocketCommand.PREPARE_EXAM);
        websocketMsg.setData(batchNum.toString());
        this.messageEventHandler.handlerBroadcast(websocketMsg);
        return true;
    }

    @Override
    public Boolean startExam(String taskId, Integer batchNum) {
        this.examBatchDao.startExam(taskId, batchNum);
        this.examBatchDao.DisabledBeforeBatchState(taskId, batchNum);
        RMap allLoginedMap = this.redissonClient.getMap("taskExamineeLoginedList");
        if (allLoginedMap != null && !allLoginedMap.values().isEmpty()) {
            ArrayList<ExamineeInfo> examineeInfos = new ArrayList<ExamineeInfo>(allLoginedMap.values());
            this.examineeDao.batchUpdateLoginInfo(taskId, examineeInfos);
        }
        this.redissonClient.getBucket("task_examphase").set(Constants.BatchState.EXAMING);
        WebsocketMsg websocketMsg = new WebsocketMsg(SocketCommand.START_EXAM);
        this.messageEventHandler.handlerBroadcastInBatches(websocketMsg, this.examBroadcastBatchSize, this.examBroadcastBatchIntervalMillis);
        return true;
    }

    @Override
    public Boolean endExam(String taskId, Integer batchNum, Boolean needNext) {
        this.examClientRestartGuard.arm();
        ExamBatch examBatch = this.examBatchDao.currentBatch(taskId);
        if (!Objects.isNull(examBatch)) {
            if (needNext.booleanValue()) {
                this.examBatchDao.updateBatchStateByNum(taskId, batchNum, Constants.BatchState.EXAMED);
                HashMap<String, String> config = Maps.newHashMap();
                config.put("CurExamBatch", String.valueOf(batchNum + 1));
                this.configDao.setConfiguration(config, PackagePathUtil.getTaskPath(taskId), this.taskPassword);
            } else {
                batchNum = examBatch.getBatchNum();
                this.examineeService.clearSeatAndIP(taskId, batchNum);
                this.examBatchDao.updateBatchStateByNum(taskId, batchNum, Constants.BatchState.DEFAULT);
            }
        }
        this.cleanCache();
        this.redissonClient.getMap("batchIdentity").delete();
        this.redissonClient.getMap("taskExamineeLoginedList").delete();
        this.redissonClient.getBucket("task_examphase").set(Constants.BatchState.EXAMED);
        WebsocketMsg websocketMsg = new WebsocketMsg(SocketCommand.END_EXAM);
        this.messageEventHandler.handlerBroadcast(websocketMsg);
        return true;
    }

    @Override
    public void cleanCache() {
        this.redissonClient.getMap("ecpState").delete();
        this.redissonClient.getMap("examState").delete();
        this.redissonClient.getMap("examAnswerProgress").delete();
    }

    @Override
    public Boolean setBackupPath(String taskId, String backupPath) {
        HashMap<String, String> config = Maps.newHashMap();
        config.put("BackupPath", backupPath);
        RBucket<String> backup = this.redissonClient.getBucket("backupPath");
        backup.set(backupPath);
        boolean flag = this.configDao.setConfiguration(config, PackagePathUtil.getTaskPath(taskId), this.taskPassword);
        if (flag) {
            RMap<String, String> taskconfigs = this.redissonClient.getMap("task_configurations");
            taskconfigs.put("BackupPath", backupPath);
        }
        return flag;
    }

    @Override
    public Boolean uploadAnswer(ExamineeDto examineeDto) throws IOException {
        Path examineesDir = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, examineeDto.getTaskId(), "Examinees", examineeDto.getBatchNum().toString());
        Files.createDirectories(examineesDir, new FileAttribute[0]);
        String md5 = this.saveAnswer(examineeDto, examineesDir.toString());
        ArrayList<ExamineeInfo> examineeInfos = Lists.newArrayList();
        ExamineeInfo examineeInfo = new ExamineeInfo();
        examineeInfo.setExamineeId(examineeDto.getExamineeId());
        examineeInfo.setBatchNum(examineeDto.getBatchNum());
        examineeInfo.setCrcCode(md5);
        examineeInfos.add(examineeInfo);
        try {
            if (!this.examineeDao.uploadAnswer(examineeInfos, examineeDto.getTaskId()).booleanValue()) {
                throw new BusinessError("上传答案失败!");
            }
        }
        catch (Exception e) {
            LOGGER.error(e.getMessage(), e);
            throw e;
        }
        return true;
    }

    private String saveAnswer(ExamineeDto examineeDto, String savePath) throws IOException {
        String originalFilename = Optional.ofNullable(examineeDto.getAnswerName()).orElse(examineeDto.getExamineeId() + ".oef");
        Path targetFile = Paths.get(savePath, originalFilename);
        try (InputStream in = examineeDto.getFile().getInputStream();){
            Files.copy(in, targetFile, StandardCopyOption.REPLACE_EXISTING);
        }
        String fileMd5Code = MD5Helper.getMD5(targetFile.toFile());
        if (!fileMd5Code.equalsIgnoreCase(examineeDto.getChecksum())) {
            Files.deleteIfExists(targetFile);
            throw new BusinessError("文件损坏！");
        }
        return fileMd5Code;
    }

    @Override
    public Integer getDealwithCount(String taskId) {
        Integer count = this.examineeDao.getToRevoverExaminees(taskId);
        return count;
    }

    @Override
    public Boolean uploadResumeAnswer(ExamineeDto examineeDto) throws IOException {
        RMap allLoginedMap = this.redissonClient.getMap("taskExamineeLoginedList");
        ExamineeInfo examineeInfo = (ExamineeInfo)allLoginedMap.get(examineeDto.getExamineeId());
        if (Objects.nonNull(examineeInfo) && !examineeInfo.getSeatCode().equals(examineeDto.getEcpId())) {
            LOGGER.warn("[uploadResumeAnswer]座位号不匹配，拒绝上传。taskId={}, examineeId={}, 登录座位号={}, 上送座位号={}", examineeDto.getTaskId(), examineeDto.getExamineeId(), examineeInfo.getSeatCode(), examineeDto.getEcpId());
            throw new BusinessError("座位号不匹配，禁止上传文件");
        }
        String lockKey = this.answerLockKey(examineeDto.getTaskId(), String.valueOf(examineeDto.getBatchNum()), examineeDto.getExamineeId());
        CountedLock lockRef = MonitorServiceImpl.acquireAnswerLock(lockKey);
        boolean locked = false;
        try {
            locked = lockRef.lock.tryLock(3L, TimeUnit.SECONDS);
            if (!locked) {
                LOGGER.warn("[uploadResumeAnswer]等待答卷目录锁超时{}s。lockKey={}, answerName={}", 3L, lockKey, examineeDto.getAnswerName());
                throw new BusinessError("上传答案超时!");
            }
            Path answerDir = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, examineeDto.getTaskId(), "Resume", examineeDto.getBatchNum().toString(), examineeDto.getExamineeId());
            Files.createDirectories(answerDir, new FileAttribute[0]);
            Path targetFile = this.resolveInside(answerDir, examineeDto.getAnswerName());
            Serializable serializable = null;
            try (InputStream in = examineeDto.getFile().getInputStream();){
                Files.copy(in, targetFile, StandardCopyOption.REPLACE_EXISTING);
            }
            catch (Throwable throwable) {
                serializable = throwable;
                throw throwable;
            }
            String fileMd5Code = MD5Helper.getMD5(targetFile.toFile());
            if (fileMd5Code != null && !fileMd5Code.equalsIgnoreCase(examineeDto.getChecksum())) {
                Files.deleteIfExists(targetFile);
                LOGGER.error("[uploadResumeAnswer]文件校验不通过，已删除落盘文件。lockKey={}, file={}, 期望MD5={}, 实际MD5={}", lockKey, targetFile, examineeDto.getChecksum(), fileMd5Code);
                throw new BusinessError("文件损坏！");
            }
            if (fileMd5Code != null) {
                MonitorServiceImpl.markAnswerVerified(targetFile.toFile(), fileMd5Code);
            }
            serializable = Boolean.valueOf(true);
            return serializable;
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            LOGGER.warn("[uploadResumeAnswer]等待答卷目录锁被中断。lockKey={}", (Object)lockKey);
            throw new BusinessError("上传答案被中断");
        }
        finally {
            if (locked) {
                lockRef.lock.unlock();
            }
            MonitorServiceImpl.releaseAnswerLock(lockKey);
        }
    }

    @Override
    public Boolean verifyAnswer(VerifyAnswerDto verifyAnswerDto) throws IOException {
        Boolean bl;
        String lockKey;
        int fullVerified;
        int fastVerified;
        boolean success;
        long start;
        List<VerifyInfoDto> answerFiles;
        block19: {
            answerFiles = verifyAnswerDto.getAnswerFiles();
            if (answerFiles == null) {
                throw new BusinessError("答卷文件清单为空");
            }
            start = System.currentTimeMillis();
            success = false;
            fastVerified = 0;
            fullVerified = 0;
            lockKey = this.answerLockKey(verifyAnswerDto.getTaskId(), verifyAnswerDto.getBatchNum(), verifyAnswerDto.getExamineeId());
            CountedLock lockRef = MonitorServiceImpl.acquireAnswerLock(lockKey);
            boolean locked = false;
            try {
                locked = lockRef.lock.tryLock(3L, TimeUnit.SECONDS);
                if (!locked) {
                    LOGGER.warn("[verifyAnswer]等待答卷目录锁超时{}s。lockKey={}", (Object)3L, (Object)lockKey);
                    throw new BusinessError("上传答案超时!");
                }
                File answerTempPath = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, verifyAnswerDto.getTaskId(), "Resume", verifyAnswerDto.getBatchNum(), verifyAnswerDto.getExamineeId()).toFile();
                if (!answerTempPath.exists()) {
                    LOGGER.warn("[verifyAnswer]答卷临时目录不存在。lockKey={}, path={}", (Object)lockKey, (Object)answerTempPath);
                    throw new BusinessError("答卷包不存在");
                }
                for (VerifyInfoDto verifyInfo : answerFiles) {
                    File answerFile = this.resolveInside(answerTempPath.toPath(), verifyInfo.getFile()).toFile();
                    if (!answerFile.exists()) {
                        LOGGER.warn("[verifyAnswer]答卷文件缺失。lockKey={}, file={}", (Object)lockKey, (Object)answerFile);
                        throw new BusinessError("答卷包不完整");
                    }
                    if (!StringUtils.isNoneEmpty(verifyInfo.getCrc())) {
                        LOGGER.warn("[verifyAnswer]客户端未上送CRC，跳过该文件完整性校验。lockKey={}, file={}", (Object)lockKey, (Object)verifyInfo.getFile());
                        continue;
                    }
                    if (MonitorServiceImpl.isAnswerVerified(answerFile, verifyInfo.getCrc())) {
                        ++fastVerified;
                        continue;
                    }
                    String actualCrc = MD5Helper.getMD5(answerFile);
                    if (actualCrc == null) {
                        LOGGER.error("[verifyAnswer]答卷文件MD5无法计算。lockKey={}, file={}", (Object)lockKey, (Object)answerFile);
                        throw new BusinessError(String.format("文件%s校验值无法计算", verifyInfo.getFile()));
                    }
                    if (!actualCrc.equalsIgnoreCase(verifyInfo.getCrc())) {
                        LOGGER.error("[verifyAnswer]重算MD5后仍不一致，判定答卷损坏。lockKey={}, file={}, 期望MD5={}, 实际MD5={}", lockKey, answerFile, verifyInfo.getCrc(), actualCrc);
                        throw new BusinessError(String.format("文件%s损坏", verifyInfo.getFile()));
                    }
                    MonitorServiceImpl.markAnswerVerified(answerFile, actualCrc);
                    ++fullVerified;
                }
                File answerPath = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, verifyAnswerDto.getTaskId(), "Examinees", verifyAnswerDto.getBatchNum()).toFile();
                Files.createDirectories(answerPath.toPath(), new FileAttribute[0]);
                File oefFile = Paths.get(answerPath.getPath(), verifyAnswerDto.getExamineeId() + ".oef").toFile();
                Files.deleteIfExists(oefFile.toPath());
                if (!KernelUtil.encryptFiles(answerTempPath + File.separator + "*.*", this.oecPassword, oefFile.toString())) {
                    LOGGER.error("[verifyAnswer]答卷包生成失败。lockKey={}, src={}, oef={}", lockKey, answerTempPath, oefFile);
                    throw new BusinessError("答卷包生成失败");
                }
                String md5 = MD5Helper.getMD5(oefFile);
                if (md5 == null) {
                    LOGGER.error("[verifyAnswer]答卷包MD5无法计算，拒绝写入校验值。lockKey={}, oef={}", (Object)lockKey, (Object)oefFile);
                    throw new BusinessError("答卷包校验值无法计算");
                }
                ArrayList<ExamineeInfo> examineeInfos = Lists.newArrayList();
                ExamineeInfo examineeInfo = new ExamineeInfo();
                examineeInfo.setExamineeId(verifyAnswerDto.getExamineeId());
                examineeInfo.setBatchNum(Integer.valueOf(verifyAnswerDto.getBatchNum()));
                examineeInfo.setCrcCode(md5);
                examineeInfos.add(examineeInfo);
                if (!this.examineeDao.uploadAnswer(examineeInfos, verifyAnswerDto.getTaskId()).booleanValue()) {
                    LOGGER.error("[verifyAnswer]更新考生答卷上传状态失败。lockKey={}, oef={}", (Object)lockKey, (Object)oefFile);
                    throw new BusinessError("上传答案失败!");
                }
                success = true;
                bl = true;
                if (!locked) break block19;
                lockRef.lock.unlock();
            }
            catch (InterruptedException e) {
                try {
                    Thread.currentThread().interrupt();
                    LOGGER.warn("[verifyAnswer]等待答卷目录锁被中断。lockKey={}", (Object)lockKey);
                    throw new BusinessError("上传答案被中断");
                }
                catch (Throwable throwable) {
                    if (locked) {
                        lockRef.lock.unlock();
                    }
                    MonitorServiceImpl.releaseAnswerLock(lockKey);
                    if (success) {
                        LOGGER.info("[verifyAnswer]完成。lockKey={}, 文件数={}, 快速校验={}, 全量校验={}, 耗时={}ms", lockKey, answerFiles.size(), fastVerified, fullVerified, System.currentTimeMillis() - start);
                    }
                    throw throwable;
                }
            }
        }
        MonitorServiceImpl.releaseAnswerLock(lockKey);
        if (success) {
            LOGGER.info("[verifyAnswer]完成。lockKey={}, 文件数={}, 快速校验={}, 全量校验={}, 耗时={}ms", lockKey, answerFiles.size(), fastVerified, fullVerified, System.currentTimeMillis() - start);
        }
        return bl;
    }

    private String answerLockKey(String taskId, String batchNum, String examineeId) {
        return String.format("answer:%s:%s:%s", this.normalizeKeyPart(taskId), this.normalizeBatchNum(batchNum), this.normalizeKeyPart(examineeId));
    }

    private String normalizeBatchNum(String batchNum) {
        String trimmed = batchNum == null ? "" : batchNum.trim();
        try {
            return String.valueOf(Integer.parseInt(trimmed));
        }
        catch (NumberFormatException e) {
            LOGGER.warn("[答卷锁]batchNum 不是数字，上传与打包可能落到不同的锁上。batchNum={}", (Object)batchNum);
            return trimmed.toUpperCase(Locale.ROOT);
        }
    }

    private Path resolveInside(Path baseDir, String fileName) {
        if (StringUtils.isBlank(fileName)) {
            throw new BusinessError("文件名为空");
        }
        Path base = baseDir.toAbsolutePath().normalize();
        Path resolved = base.resolve(fileName).normalize();
        if (!resolved.startsWith(base)) {
            LOGGER.error("[答卷路径]文件名越界，已拒绝。baseDir={}, fileName={}", (Object)base, (Object)fileName);
            throw new BusinessError("文件名非法");
        }
        return resolved;
    }

    private static CountedLock acquireAnswerLock(String lockKey) {
        return ANSWER_LOCKS.compute(lockKey, (k, existing) -> {
            CountedLock ref = existing == null ? new CountedLock() : existing;
            ref.refCount++;
            return ref;
        });
    }

    private static void releaseAnswerLock(String lockKey) {
        ANSWER_LOCKS.computeIfPresent(lockKey, (k, ref) -> {
            ((CountedLock)ref).refCount--;
            return ((CountedLock)ref).refCount <= 0 ? null : ref;
        });
    }

    private String normalizeKeyPart(String value) {
        return value == null ? "" : value.trim().toUpperCase(Locale.ROOT);
    }

    private static String answerFingerprint(File file, String crc) {
        return file.length() + ":" + file.lastModified() + ":" + (crc == null ? "" : crc.toLowerCase(Locale.ROOT));
    }

    private static void markAnswerVerified(File file, String crc) {
        VERIFIED_ANSWER_FILES.put(file.getAbsolutePath(), MonitorServiceImpl.answerFingerprint(file, crc));
    }

    private static boolean isAnswerVerified(File file, String expectedCrc) {
        String cached = VERIFIED_ANSWER_FILES.getIfPresent(file.getAbsolutePath());
        return cached != null && cached.equals(MonitorServiceImpl.answerFingerprint(file, expectedCrc));
    }

    @Override
    public Boolean uploadExamPhoto(ExamineeDto examineeDto) throws IOException {
        File examineePhotos = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, examineeDto.getTaskId(), "Photos", "Examing", examineeDto.getBatchNum().toString(), examineeDto.getExamineeId()).toFile();
        if (!examineePhotos.exists()) {
            examineePhotos.mkdirs();
        }
        MultipartFile answer = examineeDto.getFile();
        byte[] bytes = answer.getBytes();
        String originalFilename = examineeDto.getAnswerName();
        Long curTime = System.currentTimeMillis();
        File file = Paths.get(examineePhotos.getAbsolutePath(), curTime.toString() + "_" + originalFilename).toFile();
        if (file.exists()) {
            file.delete();
        }
        FileUtils.writeByteArrayToFile(file, bytes);
        return true;
    }

    @Override
    public Boolean clientCommand(SocketCommand closeClientProgram) {
        WebsocketMsg msg = new WebsocketMsg(closeClientProgram);
        return this.messageEventHandler.handlerBroadcast(msg);
    }

    @Override
    public Boolean clientCommand(SocketCommand closeClientProgram, EcpStateVo ecpStateVo) {
        WebsocketMsg msg = new WebsocketMsg(closeClientProgram);
        return this.messageEventHandler.handlerSingleton(msg, ecpStateVo.getEcpRoomCode(), ecpStateVo.getEcpKey(), "client");
    }

    @Override
    public void lockClient(Integer lockStatus) {
        RBucket<Integer> bucket = this.redissonClient.getBucket("isStartUp");
        if (lockStatus == 1) {
            this.examClientRestartGuard.clear();
            bucket.set(Constants.StartupState.STARTUP);
        } else {
            bucket.set(Constants.StartupState.DEFAULT);
            this.examClientRestartGuard.clear();
        }
    }

    @Override
    public Boolean examineeLogout(ExamineeDto examineeDto) {
        Integer count = this.examineeDao.examineeLogout(examineeDto.getExamineeId(), examineeDto.getTaskId());
        if (count != null && count == 1) {
            RMap allLoginedMap = this.redissonClient.getMap("taskExamineeLoginedList");
            allLoginedMap.remove(examineeDto.getExamineeId());
            WebsocketMsg msg = new WebsocketMsg(SocketCommand.LOGOUT);
            this.messageEventHandler.handlerSingleton(msg, examineeDto.getEcpRoomCode(), examineeDto.getEcpKey(), "client");
            this.redissonClient.getMap("examState").remove(examineeDto.getEcpKey());
            return true;
        }
        return false;
    }

    @Override
    public List<Examinee> getRecollectList(String taskId) {
        List<Examinee> recoverList = this.examineeDao.getRecollectList(taskId);
        RList cacheList = this.redissonClient.getList("recoverExaminees");
        cacheList.delete();
        cacheList.addAll(recoverList);
        return recoverList;
    }

    @Override
    public List<ExamineeInfo> recoverAnswer(String taskId, List<ExamineeInfo> recoverList) throws InterruptedException {
        List<Client> allClients = this.examClientsDao.getAllClients();
        final CountDownLatch recoverWatcher = new CountDownLatch(recoverList.size());
        for (ExamineeInfo examineeInfo : recoverList) {
            if (Objects.isNull(examineeInfo.getSeatCode())) {
                recoverWatcher.countDown();
                continue;
            }
            Client client = allClients.stream().filter(c -> examineeInfo.getSeatCode().equals(c.getEcpId())).findFirst().orElse(null);
            if (Objects.isNull(client)) {
                recoverWatcher.countDown();
                continue;
            }
            WebsocketMsg<HashMap<String, String>> msg = new WebsocketMsg<HashMap<String, String>>(SocketCommand.RECOVER_ANSWER);
            HashMap<String, String> data = Maps.newHashMap();
            data.put("examineeId", examineeInfo.getExamineeId());
            data.put("taskId", taskId);
            data.put("batchNum", examineeInfo.getBatchNum().toString());
            msg.setData(data);
            LOGGER.info("向考试端发送答卷回收命令 ecpRoomCode:{}, ecpKey:{}, examineeId:{}, taskId:{}", client.getEcpRoomCode(), client.getEcpKey(), examineeInfo.getExamineeId(), taskId);
            if (this.messageEventHandler.handlerSingleton(msg, client.getEcpRoomCode(), client.getEcpKey(), "agent", new AckCallback(Object.class, 10){

                public void onSuccess(Object result) {
                    recoverWatcher.countDown();
                }

                @Override
                public void onTimeout() {
                    recoverWatcher.countDown();
                }
            })) continue;
            recoverWatcher.countDown();
        }
        recoverWatcher.await(10L, TimeUnit.SECONDS);
        return null;
    }

    @Override
    public void uploadRecoverAnswer(ExamineeDto examineeDto) throws IOException {
        Examinee examineeByBatchAndId = this.examineeService.getExamineeByBatchAndId(examineeDto.getTaskId(), examineeDto.getBatchNum(), examineeDto.getExamineeId());
        if ("-1".equals(examineeDto.getChecksum()) || examineeDto.getFile() == null) {
            examineeByBatchAndId.setReserve1("2");
            examineeByBatchAndId.setExamState(Constants.ExamState.EXAM_FAIL);
            examineeByBatchAndId.setFlagMessage("答卷包不存在");
            LOGGER.error("待回收答卷包不存在");
        } else {
            File tempFloder = Paths.get(Constants.ResourceContants.RESOURCES_RECOVER_ANSWER, examineeDto.getTaskId(), examineeByBatchAndId.getBatchNum().toString()).toFile();
            File answerFile = Paths.get(tempFloder.getPath(), examineeDto.getFile().getOriginalFilename()).toFile();
            if (!tempFloder.exists()) {
                tempFloder.mkdirs();
            }
            FileUtils.writeByteArrayToFile(answerFile, examineeDto.getFile().getBytes());
            String code = DigestUtils.md5Hex(FileUtils.readFileToByteArray(answerFile));
            if (code.equalsIgnoreCase(examineeDto.getChecksum())) {
                String examState = this.checkAnswer(answerFile, examineeDto.getExamineeId(), examineeDto.getTaskId(), examineeByBatchAndId.getBatchNum().toString());
                if ("2".equals(examState)) {
                    examineeByBatchAndId.setReserve1("1");
                    examineeByBatchAndId.setExamState(Constants.ExamState.EXAM_SUCCESS);
                    examineeByBatchAndId.setCrcCode(code);
                    examineeByBatchAndId.setFlagMessage("回收成功");
                    File desOefFile = new File(Constants.ResourceContants.RESOURCE_KDXF + File.separator + examineeDto.getTaskId() + File.separator + "Examinees" + File.separator + examineeDto.getBatchNum() + File.separator + String.format("%s%s", examineeDto.getExamineeId(), ".oef"));
                    FileUtils.copyFile(answerFile, desOefFile);
                    this.examineeDao.uploadCrcCode(examineeDto.getTaskId(), examineeDto.getExamineeId(), examineeDto.getBatchNum(), code);
                    LOGGER.info("答卷包回收成功");
                } else if ("1".equals(examState)) {
                    examineeByBatchAndId.setReserve1("1");
                    examineeByBatchAndId.setExamState(Constants.ExamState.AUDIO_ABNORMAL);
                    examineeByBatchAndId.setCrcCode(code);
                    examineeByBatchAndId.setFlagMessage("语音异常");
                    File desOefFile = new File(Constants.ResourceContants.RESOURCE_KDXF + File.separator + examineeDto.getTaskId() + File.separator + "Examinees" + File.separator + examineeDto.getBatchNum() + File.separator + String.format("%s%s", examineeDto.getExamineeId(), ".oef"));
                    FileUtils.copyFile(answerFile, desOefFile);
                    this.examineeDao.uploadCrcCode(examineeDto.getTaskId(), examineeDto.getExamineeId(), examineeDto.getBatchNum(), code);
                } else {
                    examineeByBatchAndId.setReserve1("2");
                    examineeByBatchAndId.setExamState(Constants.ExamState.EXAM_FAIL);
                    examineeByBatchAndId.setFlagMessage("答卷包损坏");
                    LOGGER.error("待回收答卷包已损坏");
                }
            } else {
                examineeByBatchAndId.setReserve1("2");
                examineeByBatchAndId.setExamState(Constants.ExamState.EXAM_FAIL);
                examineeByBatchAndId.setFlagMessage("答卷包传输过程发生损坏");
                LOGGER.error("待回收答卷包传输过程发生损坏");
            }
        }
        RList list = this.redissonClient.getList("recoverExaminees");
        List cache = list.stream().filter(e -> e.getExamineeId().equals(examineeDto.getExamineeId())).collect(Collectors.toList());
        if (cache.size() > 0) {
            list.removeAll(cache);
        }
        list.add(examineeByBatchAndId);
    }

    @Override
    public List<Examinee> offlineUploadRecoverAnswer(String taskId, MultipartFile[] files) {
        RList<Examinee> recoverList = this.redissonClient.getList("recoverExaminees");
        for (MultipartFile file : files) {
            if (!Objects.requireNonNull(file.getOriginalFilename()).endsWith(".oef")) {
                throw new BusinessError("文件类型不正确！");
            }
            String examineeId = file.getOriginalFilename().replace(".oef", "");
            Examinee examineeInfoById = recoverList.stream().filter(s -> examineeId.equals(s.getExamineeId())).findFirst().orElse(null);
            if (ObjectUtils.isEmpty(examineeInfoById)) {
                LOGGER.error("待回收列表中不存在此考生：{}", (Object)examineeId);
                throw new BusinessError("待回收列表中无法找到考生号为" + examineeId + "的考生信息！");
            }
            File tempFloder = Paths.get(Constants.ResourceContants.RESOURCES_RECOVER_ANSWER, taskId, examineeInfoById.getBatchNum().toString()).toFile();
            File answerFile = Paths.get(tempFloder.getPath(), file.getOriginalFilename()).toFile();
            try {
                if (!tempFloder.exists()) {
                    tempFloder.mkdirs();
                }
                file.transferTo(answerFile);
                String examState = this.checkAnswer(answerFile, examineeId, taskId, examineeInfoById.getBatchNum().toString());
                String crcCode = MD5Helper.getMD5(answerFile);
                if ("2".equals(examState)) {
                    examineeInfoById.setReserve1("1");
                    examineeInfoById.setExamState(Constants.ExamState.EXAM_SUCCESS);
                    examineeInfoById.setCrcCode(crcCode);
                    examineeInfoById.setFlagMessage("回收成功");
                    this.examineeDao.uploadCrcCode(taskId, examineeInfoById.getExamineeId(), examineeInfoById.getBatchNum(), crcCode);
                } else if ("1".equals(examState)) {
                    examineeInfoById.setReserve1("1");
                    examineeInfoById.setExamState(Constants.ExamState.AUDIO_ABNORMAL);
                    examineeInfoById.setCrcCode(crcCode);
                    examineeInfoById.setFlagMessage("语音异常");
                    this.examineeDao.uploadCrcCode(taskId, examineeInfoById.getExamineeId(), examineeInfoById.getBatchNum(), crcCode);
                } else {
                    examineeInfoById.setReserve1("2");
                    examineeInfoById.setExamState(Constants.ExamState.EXAM_FAIL);
                    examineeInfoById.setFlagMessage("答卷包损坏");
                }
            }
            catch (Exception ex) {
                LOGGER.error("考生{}离线导入回收失败：{}", (Object)examineeId, (Object)ex.getMessage());
                throw new BusinessError(ex.getMessage());
            }
            List cache = recoverList.stream().filter(e -> e.getExamineeId().equals(examineeInfoById.getExamineeId())).collect(Collectors.toList());
            if (cache.size() > 0) {
                recoverList.removeAll(cache);
            }
            recoverList.add(examineeInfoById);
        }
        recoverList.sort(Comparator.comparingInt(Examinee::getId));
        return recoverList;
    }

    @Override
    public List<Section> getAudioList(String taskId, Integer batchNum, String examineeId, Integer tempType) {
        File answer = Paths.get(Constants.ResourceContants.RESOURCES_PLAY_BACK_ANSWER, taskId, batchNum.toString(), examineeId, examineeId + ".xml").toFile();
        try {
            boolean result = this.getZipFile(taskId, batchNum, examineeId, examineeId + ".xml", tempType);
            if (result && answer.exists()) {
                List<Section> list = this.parseCode(answer, taskId);
                return list;
            }
            try {
                throw new BusinessError("解压失败！");
            }
            catch (IOException e) {
                LOGGER.error(e.getMessage());
                throw new BusinessError("解压失败！");
            }
            catch (DocumentException e) {
                LOGGER.error(e.getMessage(), e);
                throw new BusinessError("解析失败！");
            }
        }
        finally {
            FileUtils.deleteQuietly(answer);
        }
    }

    private boolean getZipFile(String taskId, Integer batchNum, String examineeId, String fileFilter, Integer tempType) throws IOException {
        File answerFile = tempType == 1 ? Paths.get(Constants.ResourceContants.RESOURCES_RECOVER_ANSWER, taskId, batchNum.toString(), examineeId + ".oef").toFile() : Paths.get(Constants.ResourceContants.RESOURCE_KDXF, taskId, "Examinees", batchNum.toString(), examineeId + ".oef").toFile();
        if (!answerFile.exists() || answerFile.isDirectory()) {
            throw new BusinessError("考生语音不存在!");
        }
        File tempPath = Paths.get(Constants.ResourceContants.RESOURCES_PLAY_BACK_ANSWER, taskId, batchNum.toString(), examineeId).toFile();
        if (!tempPath.exists() || tempPath.isFile()) {
            tempPath.mkdirs();
        }
        return KernelUtil.decryptBlob(answerFile.getAbsolutePath(), tempPath.getAbsolutePath(), this.examineeService.getExamineeAnswerPassword(examineeId), fileFilter, false, false);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public byte[] audioPlayback(String taskId, String examineeId, String audioPath, Integer batchNum, Integer tempType) {
        File answer = Paths.get(Constants.ResourceContants.RESOURCES_PLAY_BACK_ANSWER, taskId, batchNum.toString(), examineeId, audioPath).toFile();
        String wavPath = answer.getAbsolutePath().replace(".wov", ".wav");
        File wavFile = new File(wavPath);
        try {
            boolean result = this.getZipFile(taskId, batchNum, examineeId, audioPath, tempType);
            if (!result || !answer.exists()) throw new BusinessError("解压失败！");
            boolean converter = SndConverterUtil.wov2wav(answer.getAbsolutePath(), wavPath);
            if (converter && wavFile.exists()) {
                byte[] byArray = FileUtils.readFileToByteArray(wavFile);
                return byArray;
            }
            try {
                throw new BusinessError("语音转换错误！");
            }
            catch (IOException e) {
                LOGGER.error(e.getMessage(), e);
                throw new BusinessError("解压失败！");
            }
        }
        finally {
            FileUtils.deleteQuietly(answer);
            FileUtils.deleteQuietly(wavFile);
        }
    }

    @Override
    public void createBatchReportPdf(String taskId, Integer batchNum, String savePath, BatchReportInfoVo batchReportInfo, HttpServletRequest request, HttpServletResponse response) {
    }

    @Override
    public RecommendatoryBatch getRecommendatoryBatch(String taskId) {
        RecommendatoryBatch recommendatoryBatch = new RecommendatoryBatch();
        String arrangeCategory = this.configDao.getConfigByKey(this.taskPassword, PackagePathUtil.getTaskPath(taskId), "ArrangeCategory");
        List<ExamBatch> batchList = this.examBatchService.getUnExaminedBatch(taskId);
        if (CollectionUtils.isEmpty(batchList)) {
            recommendatoryBatch.setUseableBatches(Lists.newArrayList());
            return recommendatoryBatch;
        }
        ExamBatch examBatch = "2".equals(arrangeCategory) ? batchList.stream().filter(e -> e.getCountExamineeByBatchNum() != null && e.getCountExamineeByBatchNum() > 0).findFirst().orElseGet(() -> (ExamBatch)batchList.get(0)) : batchList.get(0);
        recommendatoryBatch.setRecommendatoryBatch(examBatch);
        recommendatoryBatch.setUseableBatches(batchList);
        return recommendatoryBatch;
    }

    @Override
    public boolean resumeExam(String taskId, String examineeId, String oldMac, String newEcpId, String paperCode, Integer batchNum, Integer authFlag) {
        WebsocketMsg webMsg;
        Client client = this.examClientsDao.getClientByEcpId(newEcpId);
        if (Objects.isNull(client)) {
            if (MkConfig.periodType.equals("1")) {
                throw new BusinessError("续测测试机未注册！");
            }
            throw new BusinessError("续考考试机未注册！");
        }
        RMap ecpState = this.redissonClient.getMap("ecpState");
        EcpStateVo newEcp = (EcpStateVo)ecpState.get(client.getEcpKey());
        Iterable<String> keysByPattern = this.redissonClient.getKeys().getKeysByPattern("*_Connection");
        ArrayList list = Lists.newArrayList();
        keysByPattern.forEach(list::add);
        if (Objects.isNull(newEcp) || !list.contains(client.getEcpKey() + "_Connection")) {
            if (MkConfig.periodType.equals("1")) {
                throw new BusinessError("续测学试机未连接！");
            }
            throw new BusinessError("续考考试机未连接！");
        }
        RMap examstate = this.redissonClient.getMap("examState");
        ExamStateVo examStateVo = (ExamStateVo)examstate.get(client.getEcpKey());
        if (!Objects.isNull(examStateVo) && StringUtils.isNotBlank(examStateVo.getExamineeId())) {
            if (MkConfig.periodType.equals("1")) {
                throw new BusinessError("续测学试机非空闲机器");
            }
            throw new BusinessError("续考考试机非空闲机器");
        }
        if (examStateVo.getMessage().equals("续考确认")) {
            if (MkConfig.periodType.equals("1")) {
                throw new BusinessError("续测学试机未能续测成功。");
            }
            throw new BusinessError("续考考试机未能续考成功。");
        }
        for (String key : examstate.keySet()) {
            ExamStateVo stateVo = (ExamStateVo)examstate.get(key);
            if (!examineeId.equals(stateVo.getExamineeId()) || oldMac.equals(key)) continue;
            if (MkConfig.periodType.equals("1")) {
                throw new BusinessError("学生已在其他机器登录测试");
            }
            throw new BusinessError("考生已在其他机器登录考试");
        }
        ExamineeInfo resumeExaminee = this.examineeDao.getEnabledExamineeByExamineeId(taskId, examineeId.toUpperCase());
        if (Objects.isNull(resumeExaminee)) {
            if (MkConfig.periodType.equals("1")) {
                throw new BusinessError("学生信息不存在！");
            }
            throw new BusinessError("考生信息不存在！");
        }
        File resumeAnswerDir = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, taskId, "Resume", String.valueOf(batchNum), resumeExaminee.getExamineeId()).toFile();
        if (!this.hasResumeAnswer(resumeAnswerDir)) {
            LOGGER.warn("[resumeExam]续考数据源缺失，taskId={},cardId={},examineeId={},batchNum={},path={}", taskId, examineeId, resumeExaminee.getExamineeId(), batchNum, resumeAnswerDir);
            if (MkConfig.periodType.equals("1")) {
                throw new BusinessError("该学生无可恢复的作答记录，请按重测处理！");
            }
            throw new BusinessError("该考生无可恢复的作答记录，请按重考处理！");
        }
        this.examineeDao.saveResumePaperCode(taskId, examineeId, batchNum, paperCode, authFlag);
        WebsocketMsg<String> msg = new WebsocketMsg<String>(SocketCommand.CLIENT_RECOVER);
        msg.setData(examineeId);
        if (!this.messageEventHandler.handlerSingleton(msg, client.getEcpRoomCode(), client.getEcpKey(), "client")) {
            if (MkConfig.periodType.equals("1")) {
                throw new BusinessError("通知学生机续测失败！");
            }
            throw new BusinessError("通知考试机续考失败！");
        }
        if (!oldMac.equals(client.getEcpKey()) && !this.messageEventHandler.handlerSingleton(webMsg = new WebsocketMsg(SocketCommand.END_EXAM), client.getEcpRoomCode(), oldMac, "client")) {
            if (MkConfig.periodType.equals("1")) {
                throw new BusinessError("通知学生机端重启失败！");
            }
            throw new BusinessError("通知考试机端重启失败！");
        }
        this.redissonClient.getMap("examState").remove(oldMac);
        this.redissonClient.getMap("taskExamineeLoginedList").remove(examineeId);
        return true;
    }

    private boolean hasResumeAnswer(File resumeAnswerDir) {
        File[] answerFiles = resumeAnswerDir.listFiles(File::isFile);
        return answerFiles != null && answerFiles.length > 0;
    }

    private Map<String, Object> countState(List<ExamineeInfo> examineeInfos, ExamBatch examBatch) {
        HashMap<String, Object> countMap = new HashMap<String, Object>();
        int successCount = 0;
        int failCount = 0;
        int absentCount = 0;
        int recoverCount = 0;
        ArrayList<ExamineeInfo> failExamList = new ArrayList<ExamineeInfo>();
        ArrayList<ExamineeInfo> absentExamList = new ArrayList<ExamineeInfo>();
        ArrayList<ExamineeInfo> recoverExamList = new ArrayList<ExamineeInfo>();
        ArrayList<ExamineeInfo> audioAbnormalList = new ArrayList<ExamineeInfo>();
        ArrayList<ExamineeInfo> onSiteList = new ArrayList<ExamineeInfo>();
        for (ExamineeInfo examineeInfo : examineeInfos) {
            Integer resultFlag = examineeInfo.getResultFlag();
            Integer examState = examineeInfo.getExamState();
            Integer enabled = examineeInfo.getEnabled();
            if (resultFlag.equals(Constants.ExamResultFlag.SUCCEED_EXAM) && enabled == 1) {
                ++successCount;
            }
            if (examState.equals(Constants.ExamState.EXAM_FAIL) && !resultFlag.equals(Constants.ExamResultFlag.RECOVER_EXAM) || examState.equals(Constants.ExamState.AUDIO_ABNORMAL) && !resultFlag.equals(Constants.ExamResultFlag.SUCCEED_EXAM) || enabled == 0 && examState.equals(Constants.ExamState.EXAM_SUCCESS)) {
                ++failCount;
                failExamList.add(examineeInfo);
            }
            if (examState.equals(Constants.ExamState.DEFAULT)) {
                ++absentCount;
                absentExamList.add(examineeInfo);
            }
            if (resultFlag.equals(Constants.ExamResultFlag.RECOVER_EXAM) && enabled == 1) {
                ++recoverCount;
                recoverExamList.add(examineeInfo);
            }
            if (examState.equals(Constants.ExamState.AUDIO_ABNORMAL)) {
                audioAbnormalList.add(examineeInfo);
            }
            if (examineeInfo.getOrigin() != 1 || examineeInfo.getChangedBatch() != -1) continue;
            onSiteList.add(examineeInfo);
        }
        countMap.put("successCount", successCount);
        countMap.put("failCount", failCount);
        countMap.put("recoverCount", recoverCount);
        countMap.put("failExamList", failExamList);
        if (examBatch.getBatchState() == Constants.BatchState.EXAMED.intValue()) {
            countMap.put("absentCount", absentCount);
            countMap.put("absentExamList", absentExamList);
        } else {
            countMap.put("absentCount", 0);
            countMap.put("absentExamList", new ArrayList());
        }
        countMap.put("recoverExamList", recoverExamList);
        countMap.put("audioAbnormalList", audioAbnormalList);
        countMap.put("onSiteList", onSiteList);
        return countMap;
    }

    @Override
    public void setMonitorIp(String ip) {
        File configFile = new File(Constants.ResourceContants.APP_CONFIG_FILE);
        Map<String, String> mConfig = new HashMap<String, String>();
        if (configFile.exists()) {
            FileInputStream in = null;
            try {
                byte[] fileContent = new byte[(int)configFile.length()];
                in = new FileInputStream(configFile);
                in.read(fileContent);
                in.close();
                mConfig = JSON.parseObject(new String(fileContent, StandardCharsets.UTF_8));
            }
            catch (IOException e) {
                LOGGER.error(e.getMessage());
                throw new BusinessError("修改app.json文件时发生错误");
            }
            finally {
                if (in != null) {
                    try {
                        in.close();
                    }
                    catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        mConfig.put("ExamServerIP", ip);
        FileUtils.writeTxt(Constants.ResourceContants.APP_CONFIG_FILE, JSON.toJSONString(mConfig), "gbk");
        RMap map = this.redissonClient.getMap("appConfig");
        map.putAll(mConfig);
        if (Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
            String clientPath = Constants.ResourceContants.RESOURCES_CLIENT_SETUP;
            this.redissonClient.getBucket("examClientSilence").delete();
            String destPath = null;
            if (map.get("ExamInstallPath") != null) {
                destPath = (String)map.get("ExamInstallPath");
            }
            String periodType = null;
            if (map.get("PeriodType") != null) {
                periodType = (String)map.get("PeriodType");
            }
            FileUtils.writeConfig(clientPath + "config.txt", ip, destPath);
            String batName = "set.bat";
            boolean batFlag = FileUtils.writeBat(batName, Constants.ResourceContants.RESOURCES_UTINSTALLER, periodType);
            if (batFlag) {
                boolean runbat = FileUtils.runbat(batName, Constants.ResourceContants.RESOURCES_UTINSTALLER);
                if (runbat) {
                    this.redissonClient.getBucket("examClientSilence").set("ok");
                }
            } else {
                throw new BusinessError("bat文件生成错误！");
            }
        }
    }

    @Override
    public void setScreenResolution(Integer screenWidth, Integer screenHeigth, Integer scaleRatio) {
        HashMap<String, String> configMap = Maps.newHashMap();
        configMap.put("EcpPixel", String.format("%d*%d", screenWidth, screenHeigth));
        String path = PackagePathUtil.getExamInfoPath();
        this.configDao.setConfiguration(configMap, path, this.examInfoPassword);
        RBucket<String> rBucket = this.redissonClient.getBucket("EcpPixel");
        rBucket.delete();
        rBucket.set(String.format("%d*%d", screenWidth, screenHeigth));
        WebsocketMsg<String> msg = new WebsocketMsg<String>(SocketCommand.RESET_SCREEN);
        String data = Constants.SYSTEM_WIN.equals(Constants.SYSTEM) ? String.format("%d-%d", screenWidth, screenHeigth) : String.format("%dx%d", screenWidth, screenHeigth);
        msg.setData(data);
        this.messageEventHandler.handlerBroadcast(msg);
    }

    @Override
    public void syncAnswerProgress() {
        String path = PackagePathUtil.getExamInfoPath();
        Map<String, Object> maplist = this.configDao.getAllConfig(this.examInfoPassword, path);
        String url = MapUtils.getString(maplist, "DefaultPage");
        String taskId = MapUtils.getString(maplist, "TaskId");
        if ("/monitor/home".equals(url) && StringUtils.isNotBlank(taskId)) {
            RMap taskconfigs = this.redissonClient.getMap("task_configurations");
            RBucket examPhase = this.redissonClient.getBucket("task_examphase");
            if (MapUtils.isNotEmpty(taskconfigs) && "2".equals(MapUtils.getString(maplist, "SectionSyncPolicy")) && null != examPhase && Constants.BatchState.EXAMING.equals(examPhase.get())) {
                RMap examstate = this.redissonClient.getMap("examState");
                RMap answerProgress = this.redissonClient.getMap("examAnswerProgress");
                Iterable<String> keysByPattern = this.redissonClient.getKeys().getKeysByPattern("*_Connection");
                ArrayList list = Lists.newArrayList();
                keysByPattern.forEach(list::add);
                HashMap<Integer, Boolean> sectionStatus = Maps.newHashMap();
                HashMap ecpKeys = Maps.newHashMap();
                for (String key : answerProgress.keySet()) {
                    ExamStateVo examStateVo = (ExamStateVo)examstate.get(key);
                    if (!list.contains(key + "_Connection") || !StringUtils.isNotBlank(examStateVo.getExamineeId()) || !examStateVo.getStatus().equals(Constants.FlowState.ANSWERING)) continue;
                    AnswerProgressVo answerProgressVo = (AnswerProgressVo)answerProgress.get(key);
                    if (!ecpKeys.containsKey(answerProgressVo.getSectionIndex())) {
                        ecpKeys.put(answerProgressVo.getSectionIndex(), new ArrayList());
                    }
                    ((List)ecpKeys.get(answerProgressVo.getSectionIndex())).add(key);
                    if (!sectionStatus.containsKey(answerProgressVo.getSectionIndex())) {
                        sectionStatus.put(answerProgressVo.getSectionIndex(), true);
                    }
                    if (!answerProgressVo.getState().equals("0")) continue;
                    sectionStatus.put(answerProgressVo.getSectionIndex(), false);
                }
                for (Integer sectionIndex : sectionStatus.keySet()) {
                    if (!((Boolean)sectionStatus.get(sectionIndex)).booleanValue()) continue;
                    List keys = (List)ecpKeys.get(sectionIndex);
                    List<Client> allClient = this.examClientsDao.getAllClients();
                    allClient.stream().filter(c -> keys.contains(c.getEcpKey()));
                    for (Client client : allClient) {
                        WebsocketMsg<String> msg = new WebsocketMsg<String>(SocketCommand.CLIENT_SYNCANSWER);
                        msg.setData(String.format("%d", sectionIndex + 1));
                        this.messageEventHandler.handlerSingleton(msg, client.getEcpRoomCode(), client.getEcpKey(), "client");
                    }
                }
            }
        }
    }

    private void checkBatch(String taskId, ExamineeInfo paramExaminee) {
        ExamBatch toExamBatch = this.examBatchDao.getBatchByBatchNum(taskId, paramExaminee.getChangedBatch());
        if (Objects.isNull(toExamBatch)) {
            throw new BusinessError("考生" + paramExaminee.getExamineeId() + "转入场次不存在！");
        }
        if (!Constants.BatchState.DEFAULT.equals(toExamBatch.getBatchState())) {
            throw new BusinessError("批次:" + paramExaminee.getChangedBatch() + "已经开考，不允许编排！");
        }
        List<ExamBatch> batchListByExamineeId = this.examBatchDao.getBatchListByExamineeId(taskId, paramExaminee.getExamineeId());
        for (ExamBatch usedBatch : batchListByExamineeId) {
            if (Constants.BatchState.DEFAULT.equals(usedBatch.getBatchState()) || usedBatch.getBatchPeriod() != toExamBatch.getBatchPeriod()) continue;
            throw new BusinessError("请跨时段安排重考！");
        }
    }

    private BatchReportPdfVo setJasperData(BatchReportInfoVo batchReportInfo) {
        BatchReportPdfVo pdfVo = new BatchReportPdfVo();
        ArrayList<FailDto> failList = new ArrayList<FailDto>();
        ArrayList<AbsentDto> absentList = new ArrayList<AbsentDto>();
        ArrayList<RecoverDto> recoverList = new ArrayList<RecoverDto>();
        ArrayList<UnAudioDto> unAudioList = new ArrayList<UnAudioDto>();
        ArrayList<OnSiteDto> onSiteList = new ArrayList<OnSiteDto>();
        for (ExamineeInfo fail : batchReportInfo.getFailExamList()) {
            FailDto failDto = new FailDto();
            failDto.setId(fail.getExamineeId());
            failDto.setName(fail.getExamineeName());
            failDto.setSeat(fail.getSeatCode());
            failDto.setState(this.dealStuState(fail.getStuState()));
            failDto.setDeal(this.dealResultState(fail.getResultState()));
            failDto.setReExam(fail.getChangingBatchName());
            failList.add(failDto);
        }
        for (ExamineeInfo absent : batchReportInfo.getAbsentExamList()) {
            AbsentDto absentDto = new AbsentDto();
            absentDto.setId(absent.getExamineeId());
            absentDto.setName(absent.getExamineeName());
            absentDto.setSeat(absent.getSeatCode());
            absentDto.setState(this.dealStuState(absent.getStuState()));
            absentDto.setDeal(this.dealResultState(absent.getResultState()));
            absentDto.setReExam(absent.getChangingBatchName());
            absentList.add(absentDto);
            FailDto failDto2 = new FailDto();
            BeanUtils.copyProperties(absentDto, failDto2);
            failList.add(failDto2);
        }
        pdfVo.setAbsentList(absentList);
        for (ExamineeInfo recover : batchReportInfo.getRecoverExamList()) {
            RecoverDto recoverDto = new RecoverDto();
            recoverDto.setId(recover.getExamineeId());
            recoverDto.setName(recover.getExamineeName());
            recoverDto.setSeat(recover.getSeatCode());
            recoverDto.setState(this.dealStuState(recover.getStuState()));
            recoverDto.setDeal(this.dealResultState(recover.getResultState()));
            recoverDto.setReExam(recover.getChangingBatchName());
            recoverList.add(recoverDto);
            FailDto failDto3 = new FailDto();
            BeanUtils.copyProperties(recoverDto, failDto3);
            failList.add(failDto3);
        }
        pdfVo.setRecoverList(recoverList);
        for (ExamineeInfo unAudio : batchReportInfo.getAudioAbnormalList()) {
            UnAudioDto unAudioDto = new UnAudioDto();
            unAudioDto.setId(unAudio.getExamineeId());
            unAudioDto.setName(unAudio.getExamineeName());
            unAudioDto.setSeat(unAudio.getSeatCode());
            unAudioDto.setState("语音异常");
            unAudioDto.setDeal(this.dealResultState(unAudio.getResultState()));
            unAudioDto.setReExam(unAudio.getChangingBatchName());
            unAudioList.add(unAudioDto);
            FailDto failDto4 = new FailDto();
            BeanUtils.copyProperties(unAudioDto, failDto4);
            failList.add(failDto4);
        }
        pdfVo.setUnAudioList(unAudioList);
        for (ExamineeInfo onSite : batchReportInfo.getOnSiteList()) {
            OnSiteDto onSiteDto = new OnSiteDto();
            onSiteDto.setId(onSite.getExamineeId());
            onSiteDto.setName(onSite.getExamineeName());
            onSiteDto.setSeat(onSite.getSeatCode());
            onSiteDto.setCard(onSite.getCardId());
            onSiteDto.setSchool(onSite.getSchoolName());
            onSiteList.add(onSiteDto);
        }
        pdfVo.setFailList(failList);
        pdfVo.setOnSiteList(onSiteList);
        return pdfVo;
    }

    public String dealStuState(Integer stuState) {
        switch (stuState) {
            case 0: {
                return "未考";
            }
            case 1: {
                return "缺考";
            }
            case 2: {
                return (MkConfig.periodType.equals("1") ? "测试" : "考试") + "成功";
            }
            case 3: {
                return (MkConfig.periodType.equals("1") ? "测试" : "考试") + "失败";
            }
            case 4: {
                return "待回收";
            }
        }
        return null;
    }

    public String dealResultState(Integer resultState) {
        switch (resultState) {
            case 0: {
                return "--";
            }
            case 1: {
                return "弃考";
            }
            case 2: {
                return "重考";
            }
            case 3: {
                return "待回收";
            }
            case 4: {
                return (MkConfig.periodType.equals("1") ? "测试" : "考试") + "完成";
            }
            case 5: {
                return "确认音质正常";
            }
            case 6: {
                return "转场";
            }
        }
        return null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private String checkAnswer(File answerFile, String examineeId, String taskId, String batchNum) throws IOException {
        LOGGER.info("checkAnswer检测考生{}答卷包", (Object)examineeId);
        if (!KernelUtil.verifyFileDamage(answerFile.getAbsolutePath(), this.examineeService.getExamineeAnswerPassword(examineeId))) {
            LOGGER.error("checkAnswer回收失败：考生{}答卷包损坏", (Object)examineeId);
            return "";
        }
        String tempPath = Paths.get(answerFile.getParent(), examineeId).toString();
        try {
            if (KernelUtil.decryptBlob(answerFile.getAbsolutePath(), tempPath, this.examineeService.getExamineeAnswerPassword(examineeId), "", false, false)) {
                File stateFile = Paths.get(tempPath, examineeId + ".xml").toFile();
                if (stateFile.exists() && stateFile.isFile()) {
                    String string = this.checkAnswerXml(stateFile, examineeId, taskId, batchNum);
                    return string;
                }
                LOGGER.error("checkAnswer：考生{}答题xml文件缺失", (Object)examineeId);
            } else {
                LOGGER.error("checkAnswer：考生{}答题包解压失败", (Object)examineeId);
            }
        }
        finally {
            try {
                FileUtils.deleteDirectory(Paths.get(tempPath, new String[0]).toFile());
            }
            catch (IOException e) {
                LOGGER.error(e.getMessage(), e);
            }
        }
        return "";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private String checkAnswerXml(File stateFile, String examineeId, String taskId, String batchNum) {
        try {
            try (FileInputStream inputStream = FileUtils.openInputStream(stateFile);){
                SAXReader saxReader = new SAXReader();
                Document document = saxReader.read(inputStream);
                if (Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
                    Node taskIdNode = document.selectSingleNode("/examination/studentinfo/TaskId");
                    Node batchIdNode = document.selectSingleNode("/examination/studentinfo/BatchId");
                    if (taskIdNode != null && batchIdNode != null && taskId.equals(taskIdNode.getText()) && batchNum.equals(batchIdNode.getText())) {
                        Node statusNode = document.selectSingleNode("/examination/examinfo/status");
                        Node dataStatusNode = document.selectSingleNode("/examination/examinfo/datastatus");
                        Node speechLevelNode = document.selectSingleNode("/examination/examinfo/speechlevel");
                        if (statusNode == null || dataStatusNode == null) {
                            LOGGER.info("checkAnswer 考生{}答卷包不完整", (Object)examineeId);
                            String string = "-1";
                            return string;
                        }
                        String status = statusNode.getText();
                        String dataStatus = dataStatusNode.getText();
                        String speechlevel = speechLevelNode != null ? speechLevelNode.getText() : "0";
                        Integer speech = StringUtil.isNullOrEmpty(speechlevel) ? 0 : Integer.parseInt(speechlevel);
                        if (speech >= 8) {
                            String string = "1";
                            return string;
                        }
                        if ("0".equals(status) && "0".equals(dataStatus)) {
                            String string = "2";
                            return string;
                        }
                        LOGGER.info("checkAnswer考生{}答卷包不完整", (Object)examineeId);
                        String string = "-1";
                        return string;
                    }
                    LOGGER.error("checkAnswer回收失败：考生{}答卷包任务和场次不匹配", (Object)examineeId);
                    String statusNode = "-1";
                    return statusNode;
                }
                Node taskIdNode = document.selectSingleNode("/examination/examinee/taskid");
                Node batchCodeNode = document.selectSingleNode("/examination/examinee/batchCode");
                Node statusNode = document.selectSingleNode("/examination/examinfo/status");
                if (taskIdNode == null || batchCodeNode == null || statusNode == null || !taskId.equals(taskIdNode.getText()) || !batchNum.equals(batchCodeNode.getText())) {
                    LOGGER.error("checkAnswer 回收失败：考生{}答卷包任务和场次不匹配", (Object)examineeId);
                    String string = "-1";
                    return string;
                }
                String string = statusNode.getText();
                return string;
            }
            catch (IOException e) {
                LOGGER.error(e.getMessage(), e);
                throw new BusinessError("解析文件异常！");
            }
        }
        catch (DocumentException e) {
            LOGGER.error("checkAnswer：考生{}解析答题xml文件失败", (Object)examineeId);
            return "";
        }
    }

    /*
     * Enabled aggressive exception aggregation
     */
    private List<Section> parseCode(File stateFile, String taskId) throws DocumentException {
        ArrayList<Section> lists = Lists.newArrayList();
        try (FileInputStream inputStream = FileUtils.openInputStream(stateFile);){
            SAXReader saxReader = new SAXReader();
            Document document = saxReader.read(inputStream);
            if (Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
                List<Node> nodes = document.selectNodes("/examination/answersheet/evalinfo/question");
                for (Node node : nodes) {
                    QuestionAudio questionAudio = new QuestionAudio();
                    String wovName = node.getText().trim();
                    String id = ((DefaultElement)node).attribute("id").getValue();
                    String sectionName = ((DefaultElement)node).attribute("sectiontitle").getValue();
                    String tempIndex = ((DefaultElement)node).attribute("sectionindex").getValue();
                    Integer sectionIndex = StringUtil.isNullOrEmpty(tempIndex) ? 0 : Integer.valueOf(tempIndex);
                    tempIndex = ((DefaultElement)node).attribute("itemindex").getValue();
                    Integer itemIndex = StringUtil.isNullOrEmpty(tempIndex) ? 0 : Integer.valueOf(tempIndex);
                    tempIndex = ((DefaultElement)node).attribute("questionindex").getValue();
                    Integer questionIndex = StringUtil.isNullOrEmpty(tempIndex) ? 0 : Integer.valueOf(tempIndex);
                    String aqccode = ((DefaultElement)node).attribute("resultcode").getValue();
                    questionAudio.setId(id);
                    questionAudio.setFlag(true);
                    for (int i = 0; i < Constants.AUDIO_ABNORMAL.length; ++i) {
                        if (!aqccode.contains(Constants.AUDIO_ABNORMAL[i])) continue;
                        questionAudio.setFlag(false);
                        break;
                    }
                    questionAudio.setQuestionIndex(itemIndex * 10 + questionIndex);
                    questionAudio.setAudioName(String.format("第%d小题：问题%d", itemIndex + 1, questionIndex + 1));
                    questionAudio.setAudioPath(wovName);
                    Section section = lists.stream().filter(s -> sectionName.equals(s.getSectionName())).findFirst().orElse(new Section());
                    if (StringUtils.isBlank(section.getSectionName())) {
                        section.setSectionName(sectionName);
                    }
                    section.setSectionIndex(sectionIndex);
                    List<Object> questionAudioList = CollectionUtils.isEmpty(section.getQuestionAudioList()) ? Lists.newArrayList() : section.getQuestionAudioList();
                    questionAudioList.add(questionAudio);
                    section.setQuestionAudioList(questionAudioList);
                    if (lists.contains(section)) continue;
                    lists.add(section);
                }
            } else {
                String taskTemplateSerialNum = this.configDao.getConfigByKey(this.taskPassword, PackagePathUtil.getTaskPath(taskId), "TaskTemplateSerialNum");
                Map<Object, Object> serialNumMap = new LinkedHashMap();
                if (!StringUtils.isNotBlank(taskTemplateSerialNum)) {
                    LOGGER.warn("parseCode：任务{}未配置试卷模板序列号映射关系", (Object)taskId);
                    throw new BusinessError("试卷模板序号配置异常，无法解析考生答案！");
                }
                serialNumMap = JsonUtil.toObject(taskTemplateSerialNum, new TypeReference<Map<String, String>>(){});
                List<Node> nodes = document.selectNodes("/examination/answersheet/answers/question");
                for (Node node : nodes) {
                    String[] split;
                    String type = ((DefaultElement)node).attribute("type").getValue();
                    if (!"oral".equals(type)) continue;
                    QuestionAudio questionAudio = new QuestionAudio();
                    String wovName = node.getText().trim();
                    String id = ((DefaultElement)node).attribute("id").getValue();
                    String sectionName = ((DefaultElement)node).attribute("sectiontitle").getValue();
                    String aqccode = ((DefaultElement)node).attribute("aqccode").getValue();
                    String serialNum = (String)serialNumMap.get(id);
                    String[] stringArray = split = StringUtil.isNullOrEmpty(serialNum) ? new String[]{} : serialNum.split("-");
                    if (split.length < 3) {
                        LOGGER.warn("parseCode：任务{} 题目{} 序列号格式异常 serialNum={}，按默认序号处理", taskId, id, serialNum);
                    }
                    String sectionIndexStr = split.length > 0 ? split[0] : "0";
                    String itemIndexStr = split.length >= 2 ? split[split.length - 2] : "0";
                    String questionIndexStr = split.length >= 1 ? split[split.length - 1] : "0";
                    Integer sectionIndex = StringUtil.isNullOrEmpty(sectionIndexStr) ? 0 : Integer.valueOf(sectionIndexStr);
                    Integer itemIndex = StringUtil.isNullOrEmpty(itemIndexStr) ? 0 : Integer.valueOf(itemIndexStr);
                    Integer questionIndex = StringUtil.isNullOrEmpty(questionIndexStr) ? 0 : Integer.valueOf(questionIndexStr);
                    questionAudio.setId(id);
                    questionAudio.setFlag(true);
                    for (int i = 0; i < Constants.AUDIO_ABNORMAL.length; ++i) {
                        if (!aqccode.contains(Constants.AUDIO_ABNORMAL[i])) continue;
                        questionAudio.setFlag(false);
                        break;
                    }
                    questionAudio.setQuestionIndex(itemIndex * 10 + questionIndex);
                    questionAudio.setAudioName(String.format("第%d小题：问题%d", itemIndex, questionIndex));
                    questionAudio.setAudioPath(wovName);
                    Section section = lists.stream().filter(s -> sectionName.equals(s.getSectionName())).findFirst().orElse(new Section());
                    if (StringUtils.isBlank(section.getSectionName())) {
                        section.setSectionName(sectionName);
                    }
                    section.setSectionIndex(sectionIndex);
                    List<Object> questionAudioList = CollectionUtils.isEmpty(section.getQuestionAudioList()) ? Lists.newArrayList() : section.getQuestionAudioList();
                    questionAudioList.add(questionAudio);
                    section.setQuestionAudioList(questionAudioList);
                    if (lists.contains(section)) continue;
                    lists.add(section);
                }
            }
            ArrayList<Section> arrayList = lists;
            return arrayList;
        }
        catch (IOException e) {
            LOGGER.error(e.getMessage(), e);
            throw new BusinessError("解析文件异常！");
        }
    }

    @Override
    @TaskTransaction(value="taskId")
    public void saveRecollectStudent(String taskId, List<ExamineeInfo> stuList) {
        String updateSql = "update Examinees set ResultFlag = ?,FlowState=?,FlagMessage=?, ExamState=? where ExamineeId = ? and BatchNum = ?";
        ArrayList<DBParam> updateParams = Lists.newArrayList();
        for (ExamineeInfo paramExaminee : stuList) {
            DBParam updateParam = new DBParam();
            updateParam.addParam(paramExaminee.getResultFlag());
            updateParam.addParam(paramExaminee.getFlowState());
            updateParam.addParam(paramExaminee.getFlagMessage());
            updateParam.addParam(paramExaminee.getExamState());
            updateParam.addParam(paramExaminee.getExamineeId());
            updateParam.addParam(paramExaminee.getBatchNum());
            updateParams.add(updateParam);
        }
        DbHelper.batchInsert(updateSql, updateParams);
        stuList.forEach(currentExaminee -> {
            File tempAnswer = Paths.get(Constants.ResourceContants.RESOURCES_RECOVER_ANSWER, taskId, currentExaminee.getBatchNum().toString(), currentExaminee.getExamineeId() + ".oef").toFile();
            if (tempAnswer.exists()) {
                File answer = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, taskId, "Examinees", currentExaminee.getBatchNum().toString(), currentExaminee.getExamineeId() + ".oef").toFile();
                FileUtils.copyFile(tempAnswer, answer);
                FileUtils.deleteQuietly(tempAnswer);
            }
        });
        this.redissonClient.getList("recoverExaminees").delete();
    }

    @Override
    public void deleteCurTaskPaper() {
        try {
            File[] fileArray;
            String path = PackagePathUtil.getExamInfoPath();
            String taskId = this.configDao.getConfigByKey(this.examInfoPassword, path, "TaskId");
            String paperPath = Constants.ResourceContants.RESOURCE_KDXF + File.separator + taskId + File.separator + "Papers";
            File file = new File(paperPath);
            for (File name : fileArray = file.listFiles()) {
                String s = name.toString();
                if (!s.endsWith(".oee")) continue;
                FileUtils.deleteQuietly(new File(s));
            }
            File tempOee = new File(paperPath + File.separator + "tmp_oee");
            if (tempOee.exists()) {
                tempOee.delete();
            }
        }
        catch (Exception e) {
            LOGGER.error(e.getMessage(), e);
            throw new BusinessError("删除oee包失败！");
        }
    }

    @Override
    public boolean cleanHistory() {
        try {
            String taskPath;
            String backupPath;
            Calendar calendar = Calendar.getInstance();
            calendar.add(2, -3);
            Date threeMonthsAgo = calendar.getTime();
            String logsPath = Constants.ResourceContants.ROOT_PATH + File.separator + "Logs";
            File[] files = new File(logsPath).listFiles();
            if (files != null) {
                for (File logFolder : files) {
                    SimpleDateFormat sdf;
                    Date fileDate;
                    if (!logFolder.isDirectory() || !(fileDate = (sdf = new SimpleDateFormat("yyyyMMdd")).parse(logFolder.getName())).before(threeMonthsAgo)) continue;
                    FileUtils.deleteFolderOrFile(logFolder);
                    LOGGER.info("已删除过期文件夹：{}", (Object)logFolder.getName());
                }
            }
            if ((files = new File(backupPath = Constants.ResourceContants.ROOT_PATH + File.separator + "~History").listFiles()) != null) {
                for (File backupFolder : files) {
                    SimpleDateFormat sdf;
                    Date fileDate;
                    if (!backupFolder.isDirectory() || !(fileDate = (sdf = new SimpleDateFormat("yyyyMMdd")).parse(backupFolder.getName().substring(0, 8))).before(threeMonthsAgo)) continue;
                    FileUtils.deleteFolderOrFile(backupFolder);
                    LOGGER.info("已删除过期文件夹：{}", (Object)backupFolder.getName());
                }
            }
            if ((files = new File(taskPath = Constants.ResourceContants.ROOT_PATH + File.separator + "ExamData" + File.separator + "kdxf").listFiles()) != null) {
                for (File taskFolder : files) {
                    SimpleDateFormat sdf;
                    Date fileDate;
                    ExamInfoTask taskInfo = this.examInfoDao.getTask(taskFolder.getName());
                    if (taskInfo == null || !taskInfo.getStatus().equals(7) && !taskInfo.getStatus().equals(98) || !(fileDate = (sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss")).parse(taskInfo.getEndDate())).before(threeMonthsAgo)) continue;
                    String resumePath = taskFolder.getPath() + File.separator + "Resume";
                    FileUtils.deleteFolderOrFile(resumePath);
                    String examineePath = taskFolder.getPath() + File.separator + "Examinees";
                    FileUtils.deleteFolderOrFile(examineePath);
                    LOGGER.info("已删除过期文件夹：{}", (Object)taskFolder.getName());
                }
            }
            return true;
        }
        catch (Exception ex) {
            LOGGER.error("删除历史数据异常：{}", (Object)ex.getMessage());
            return false;
        }
    }

    private static final class CountedLock {
        private final ReentrantLock lock = new ReentrantLock();
        private int refCount;

        private CountedLock() {
        }
    }
}

