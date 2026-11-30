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
            throw new BusinessError("\u4efb\u52a1\u4e0d\u5b58\u5728\uff01");
        }
        monitorVo.setExamInfoTask(examInfoTask);
        ExamBatch examBatch = this.examBatchService.getBatchByNum(taskId, batchNum);
        if (Objects.isNull(examBatch)) {
            throw new BusinessError("\u573a\u6b21\u4e0d\u5b58\u5728\uff01");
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
            throw new BusinessError("\u573a\u6b21\u4fe1\u606f\u4e0d\u5b58\u5728\uff01");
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
            ExamineeInfo enabledExaminee = allExaminee.stream().filter(e -> Constants.Enabled.ALLOWED.equals(e.getEnabled())).findFirst().orElseThrow(() -> new BusinessError("\u65e0\u53ef\u7528\u8003\u751f\u4fe1\u606f\uff01"));
            if (!(paramExaminee.getBatchNum().equals(enabledExaminee.getBatchNum()) || Constants.ExamState.DEFAULT.equals(enabledExaminee.getExamState()) && paramExaminee.getBatchNum().equals(enabledExaminee.getChangedBatch()))) {
                throw new BusinessError("\u8003\u751f" + paramExaminee.getExamineeId() + "\u7981\u6b62\u64cd\u4f5c\u7b2c" + paramExaminee.getBatchNum() + "\u6279\u6b21\u4fe1\u606f\uff01");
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
            ExamineeInfo currentExaminee = allExaminee.stream().filter(e -> paramExaminee.getBatchNum().equals(e.getBatchNum())).findFirst().orElseThrow(() -> new BusinessError("\u8003\u751f\u4fe1\u606f\u4e0d\u5b58\u5728"));
            ExamineeInfo enabledExaminee = allExaminee.stream().filter(e -> Constants.Enabled.ALLOWED.equals(e.getEnabled())).findFirst().get();
            if (!(paramExaminee.getBatchNum().equals(enabledExaminee.getBatchNum()) || Constants.ExamState.DEFAULT.equals(enabledExaminee.getExamState()) && paramExaminee.getBatchNum().equals(enabledExaminee.getChangedBatch()))) {
                throw new BusinessError("\u8003\u751f" + paramExaminee.getExamineeId() + "\u7981\u6b62\u64cd\u4f5c\u7b2c" + paramExaminee.getBatchNum() + "\u6279\u6b21\u4fe1\u606f\uff01");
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
                throw new BusinessError("\u4e0a\u4f20\u7b54\u6848\u5931\u8d25!");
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
            throw new BusinessError("\u6587\u4ef6\u635f\u574f\uff01");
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
            LOGGER.warn("[uploadResumeAnswer]\u5ea7\u4f4d\u53f7\u4e0d\u5339\u914d\uff0c\u62d2\u7edd\u4e0a\u4f20\u3002taskId={}, examineeId={}, \u767b\u5f55\u5ea7\u4f4d\u53f7={}, \u4e0a\u9001\u5ea7\u4f4d\u53f7={}", examineeDto.getTaskId(), examineeDto.getExamineeId(), examineeInfo.getSeatCode(), examineeDto.getEcpId());
            throw new BusinessError("\u5ea7\u4f4d\u53f7\u4e0d\u5339\u914d\uff0c\u7981\u6b62\u4e0a\u4f20\u6587\u4ef6");
        }
        String lockKey = this.answerLockKey(examineeDto.getTaskId(), String.valueOf(examineeDto.getBatchNum()), examineeDto.getExamineeId());
        CountedLock lockRef = MonitorServiceImpl.acquireAnswerLock(lockKey);
        boolean locked = false;
        try {
            locked = lockRef.lock.tryLock(3L, TimeUnit.SECONDS);
            if (!locked) {
                LOGGER.warn("[uploadResumeAnswer]\u7b49\u5f85\u7b54\u5377\u76ee\u5f55\u9501\u8d85\u65f6{}s\u3002lockKey={}, answerName={}", 3L, lockKey, examineeDto.getAnswerName());
                throw new BusinessError("\u4e0a\u4f20\u7b54\u6848\u8d85\u65f6!");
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
                LOGGER.error("[uploadResumeAnswer]\u6587\u4ef6\u6821\u9a8c\u4e0d\u901a\u8fc7\uff0c\u5df2\u5220\u9664\u843d\u76d8\u6587\u4ef6\u3002lockKey={}, file={}, \u671f\u671bMD5={}, \u5b9e\u9645MD5={}", lockKey, targetFile, examineeDto.getChecksum(), fileMd5Code);
                throw new BusinessError("\u6587\u4ef6\u635f\u574f\uff01");
            }
            if (fileMd5Code != null) {
                MonitorServiceImpl.markAnswerVerified(targetFile.toFile(), fileMd5Code);
            }
            serializable = Boolean.valueOf(true);
            return serializable;
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            LOGGER.warn("[uploadResumeAnswer]\u7b49\u5f85\u7b54\u5377\u76ee\u5f55\u9501\u88ab\u4e2d\u65ad\u3002lockKey={}", (Object)lockKey);
            throw new BusinessError("\u4e0a\u4f20\u7b54\u6848\u88ab\u4e2d\u65ad");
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
                throw new BusinessError("\u7b54\u5377\u6587\u4ef6\u6e05\u5355\u4e3a\u7a7a");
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
                    LOGGER.warn("[verifyAnswer]\u7b49\u5f85\u7b54\u5377\u76ee\u5f55\u9501\u8d85\u65f6{}s\u3002lockKey={}", (Object)3L, (Object)lockKey);
                    throw new BusinessError("\u4e0a\u4f20\u7b54\u6848\u8d85\u65f6!");
                }
                File answerTempPath = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, verifyAnswerDto.getTaskId(), "Resume", verifyAnswerDto.getBatchNum(), verifyAnswerDto.getExamineeId()).toFile();
                if (!answerTempPath.exists()) {
                    LOGGER.warn("[verifyAnswer]\u7b54\u5377\u4e34\u65f6\u76ee\u5f55\u4e0d\u5b58\u5728\u3002lockKey={}, path={}", (Object)lockKey, (Object)answerTempPath);
                    throw new BusinessError("\u7b54\u5377\u5305\u4e0d\u5b58\u5728");
                }
                for (VerifyInfoDto verifyInfo : answerFiles) {
                    File answerFile = this.resolveInside(answerTempPath.toPath(), verifyInfo.getFile()).toFile();
                    if (!answerFile.exists()) {
                        LOGGER.warn("[verifyAnswer]\u7b54\u5377\u6587\u4ef6\u7f3a\u5931\u3002lockKey={}, file={}", (Object)lockKey, (Object)answerFile);
                        throw new BusinessError("\u7b54\u5377\u5305\u4e0d\u5b8c\u6574");
                    }
                    if (!StringUtils.isNoneEmpty(verifyInfo.getCrc())) {
                        LOGGER.warn("[verifyAnswer]\u5ba2\u6237\u7aef\u672a\u4e0a\u9001CRC\uff0c\u8df3\u8fc7\u8be5\u6587\u4ef6\u5b8c\u6574\u6027\u6821\u9a8c\u3002lockKey={}, file={}", (Object)lockKey, (Object)verifyInfo.getFile());
                        continue;
                    }
                    if (MonitorServiceImpl.isAnswerVerified(answerFile, verifyInfo.getCrc())) {
                        ++fastVerified;
                        continue;
                    }
                    String actualCrc = MD5Helper.getMD5(answerFile);
                    if (actualCrc == null) {
                        LOGGER.error("[verifyAnswer]\u7b54\u5377\u6587\u4ef6MD5\u65e0\u6cd5\u8ba1\u7b97\u3002lockKey={}, file={}", (Object)lockKey, (Object)answerFile);
                        throw new BusinessError(String.format("\u6587\u4ef6%s\u6821\u9a8c\u503c\u65e0\u6cd5\u8ba1\u7b97", verifyInfo.getFile()));
                    }
                    if (!actualCrc.equalsIgnoreCase(verifyInfo.getCrc())) {
                        LOGGER.error("[verifyAnswer]\u91cd\u7b97MD5\u540e\u4ecd\u4e0d\u4e00\u81f4\uff0c\u5224\u5b9a\u7b54\u5377\u635f\u574f\u3002lockKey={}, file={}, \u671f\u671bMD5={}, \u5b9e\u9645MD5={}", lockKey, answerFile, verifyInfo.getCrc(), actualCrc);
                        throw new BusinessError(String.format("\u6587\u4ef6%s\u635f\u574f", verifyInfo.getFile()));
                    }
                    MonitorServiceImpl.markAnswerVerified(answerFile, actualCrc);
                    ++fullVerified;
                }
                File answerPath = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, verifyAnswerDto.getTaskId(), "Examinees", verifyAnswerDto.getBatchNum()).toFile();
                Files.createDirectories(answerPath.toPath(), new FileAttribute[0]);
                File oefFile = Paths.get(answerPath.getPath(), verifyAnswerDto.getExamineeId() + ".oef").toFile();
                Files.deleteIfExists(oefFile.toPath());
                if (!KernelUtil.encryptFiles(answerTempPath + File.separator + "*.*", this.oecPassword, oefFile.toString())) {
                    LOGGER.error("[verifyAnswer]\u7b54\u5377\u5305\u751f\u6210\u5931\u8d25\u3002lockKey={}, src={}, oef={}", lockKey, answerTempPath, oefFile);
                    throw new BusinessError("\u7b54\u5377\u5305\u751f\u6210\u5931\u8d25");
                }
                String md5 = MD5Helper.getMD5(oefFile);
                if (md5 == null) {
                    LOGGER.error("[verifyAnswer]\u7b54\u5377\u5305MD5\u65e0\u6cd5\u8ba1\u7b97\uff0c\u62d2\u7edd\u5199\u5165\u6821\u9a8c\u503c\u3002lockKey={}, oef={}", (Object)lockKey, (Object)oefFile);
                    throw new BusinessError("\u7b54\u5377\u5305\u6821\u9a8c\u503c\u65e0\u6cd5\u8ba1\u7b97");
                }
                ArrayList<ExamineeInfo> examineeInfos = Lists.newArrayList();
                ExamineeInfo examineeInfo = new ExamineeInfo();
                examineeInfo.setExamineeId(verifyAnswerDto.getExamineeId());
                examineeInfo.setBatchNum(Integer.valueOf(verifyAnswerDto.getBatchNum()));
                examineeInfo.setCrcCode(md5);
                examineeInfos.add(examineeInfo);
                if (!this.examineeDao.uploadAnswer(examineeInfos, verifyAnswerDto.getTaskId()).booleanValue()) {
                    LOGGER.error("[verifyAnswer]\u66f4\u65b0\u8003\u751f\u7b54\u5377\u4e0a\u4f20\u72b6\u6001\u5931\u8d25\u3002lockKey={}, oef={}", (Object)lockKey, (Object)oefFile);
                    throw new BusinessError("\u4e0a\u4f20\u7b54\u6848\u5931\u8d25!");
                }
                success = true;
                bl = true;
                if (!locked) break block19;
                lockRef.lock.unlock();
            }
            catch (InterruptedException e) {
                try {
                    Thread.currentThread().interrupt();
                    LOGGER.warn("[verifyAnswer]\u7b49\u5f85\u7b54\u5377\u76ee\u5f55\u9501\u88ab\u4e2d\u65ad\u3002lockKey={}", (Object)lockKey);
                    throw new BusinessError("\u4e0a\u4f20\u7b54\u6848\u88ab\u4e2d\u65ad");
                }
                catch (Throwable throwable) {
                    if (locked) {
                        lockRef.lock.unlock();
                    }
                    MonitorServiceImpl.releaseAnswerLock(lockKey);
                    if (success) {
                        LOGGER.info("[verifyAnswer]\u5b8c\u6210\u3002lockKey={}, \u6587\u4ef6\u6570={}, \u5feb\u901f\u6821\u9a8c={}, \u5168\u91cf\u6821\u9a8c={}, \u8017\u65f6={}ms", lockKey, answerFiles.size(), fastVerified, fullVerified, System.currentTimeMillis() - start);
                    }
                    throw throwable;
                }
            }
        }
        MonitorServiceImpl.releaseAnswerLock(lockKey);
        if (success) {
            LOGGER.info("[verifyAnswer]\u5b8c\u6210\u3002lockKey={}, \u6587\u4ef6\u6570={}, \u5feb\u901f\u6821\u9a8c={}, \u5168\u91cf\u6821\u9a8c={}, \u8017\u65f6={}ms", lockKey, answerFiles.size(), fastVerified, fullVerified, System.currentTimeMillis() - start);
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
            LOGGER.warn("[\u7b54\u5377\u9501]batchNum \u4e0d\u662f\u6570\u5b57\uff0c\u4e0a\u4f20\u4e0e\u6253\u5305\u53ef\u80fd\u843d\u5230\u4e0d\u540c\u7684\u9501\u4e0a\u3002batchNum={}", (Object)batchNum);
            return trimmed.toUpperCase(Locale.ROOT);
        }
    }

    private Path resolveInside(Path baseDir, String fileName) {
        if (StringUtils.isBlank(fileName)) {
            throw new BusinessError("\u6587\u4ef6\u540d\u4e3a\u7a7a");
        }
        Path base = baseDir.toAbsolutePath().normalize();
        Path resolved = base.resolve(fileName).normalize();
        if (!resolved.startsWith(base)) {
            LOGGER.error("[\u7b54\u5377\u8def\u5f84]\u6587\u4ef6\u540d\u8d8a\u754c\uff0c\u5df2\u62d2\u7edd\u3002baseDir={}, fileName={}", (Object)base, (Object)fileName);
            throw new BusinessError("\u6587\u4ef6\u540d\u975e\u6cd5");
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
            LOGGER.info("\u5411\u8003\u8bd5\u7aef\u53d1\u9001\u7b54\u5377\u56de\u6536\u547d\u4ee4 ecpRoomCode:{}, ecpKey:{}, examineeId:{}, taskId:{}", client.getEcpRoomCode(), client.getEcpKey(), examineeInfo.getExamineeId(), taskId);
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
            examineeByBatchAndId.setFlagMessage("\u7b54\u5377\u5305\u4e0d\u5b58\u5728");
            LOGGER.error("\u5f85\u56de\u6536\u7b54\u5377\u5305\u4e0d\u5b58\u5728");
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
                    examineeByBatchAndId.setFlagMessage("\u56de\u6536\u6210\u529f");
                    File desOefFile = new File(Constants.ResourceContants.RESOURCE_KDXF + File.separator + examineeDto.getTaskId() + File.separator + "Examinees" + File.separator + examineeDto.getBatchNum() + File.separator + String.format("%s%s", examineeDto.getExamineeId(), ".oef"));
                    FileUtils.copyFile(answerFile, desOefFile);
                    this.examineeDao.uploadCrcCode(examineeDto.getTaskId(), examineeDto.getExamineeId(), examineeDto.getBatchNum(), code);
                    LOGGER.info("\u7b54\u5377\u5305\u56de\u6536\u6210\u529f");
                } else if ("1".equals(examState)) {
                    examineeByBatchAndId.setReserve1("1");
                    examineeByBatchAndId.setExamState(Constants.ExamState.AUDIO_ABNORMAL);
                    examineeByBatchAndId.setCrcCode(code);
                    examineeByBatchAndId.setFlagMessage("\u8bed\u97f3\u5f02\u5e38");
                    File desOefFile = new File(Constants.ResourceContants.RESOURCE_KDXF + File.separator + examineeDto.getTaskId() + File.separator + "Examinees" + File.separator + examineeDto.getBatchNum() + File.separator + String.format("%s%s", examineeDto.getExamineeId(), ".oef"));
                    FileUtils.copyFile(answerFile, desOefFile);
                    this.examineeDao.uploadCrcCode(examineeDto.getTaskId(), examineeDto.getExamineeId(), examineeDto.getBatchNum(), code);
                } else {
                    examineeByBatchAndId.setReserve1("2");
                    examineeByBatchAndId.setExamState(Constants.ExamState.EXAM_FAIL);
                    examineeByBatchAndId.setFlagMessage("\u7b54\u5377\u5305\u635f\u574f");
                    LOGGER.error("\u5f85\u56de\u6536\u7b54\u5377\u5305\u5df2\u635f\u574f");
                }
            } else {
                examineeByBatchAndId.setReserve1("2");
                examineeByBatchAndId.setExamState(Constants.ExamState.EXAM_FAIL);
                examineeByBatchAndId.setFlagMessage("\u7b54\u5377\u5305\u4f20\u8f93\u8fc7\u7a0b\u53d1\u751f\u635f\u574f");
                LOGGER.error("\u5f85\u56de\u6536\u7b54\u5377\u5305\u4f20\u8f93\u8fc7\u7a0b\u53d1\u751f\u635f\u574f");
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
                throw new BusinessError("\u6587\u4ef6\u7c7b\u578b\u4e0d\u6b63\u786e\uff01");
            }
            String examineeId = file.getOriginalFilename().replace(".oef", "");
            Examinee examineeInfoById = recoverList.stream().filter(s -> examineeId.equals(s.getExamineeId())).findFirst().orElse(null);
            if (ObjectUtils.isEmpty(examineeInfoById)) {
                LOGGER.error("\u5f85\u56de\u6536\u5217\u8868\u4e2d\u4e0d\u5b58\u5728\u6b64\u8003\u751f\uff1a{}", (Object)examineeId);
                throw new BusinessError("\u5f85\u56de\u6536\u5217\u8868\u4e2d\u65e0\u6cd5\u627e\u5230\u8003\u751f\u53f7\u4e3a" + examineeId + "\u7684\u8003\u751f\u4fe1\u606f\uff01");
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
                    examineeInfoById.setFlagMessage("\u56de\u6536\u6210\u529f");
                    this.examineeDao.uploadCrcCode(taskId, examineeInfoById.getExamineeId(), examineeInfoById.getBatchNum(), crcCode);
                } else if ("1".equals(examState)) {
                    examineeInfoById.setReserve1("1");
                    examineeInfoById.setExamState(Constants.ExamState.AUDIO_ABNORMAL);
                    examineeInfoById.setCrcCode(crcCode);
                    examineeInfoById.setFlagMessage("\u8bed\u97f3\u5f02\u5e38");
                    this.examineeDao.uploadCrcCode(taskId, examineeInfoById.getExamineeId(), examineeInfoById.getBatchNum(), crcCode);
                } else {
                    examineeInfoById.setReserve1("2");
                    examineeInfoById.setExamState(Constants.ExamState.EXAM_FAIL);
                    examineeInfoById.setFlagMessage("\u7b54\u5377\u5305\u635f\u574f");
                }
            }
            catch (Exception ex) {
                LOGGER.error("\u8003\u751f{}\u79bb\u7ebf\u5bfc\u5165\u56de\u6536\u5931\u8d25\uff1a{}", (Object)examineeId, (Object)ex.getMessage());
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
                throw new BusinessError("\u89e3\u538b\u5931\u8d25\uff01");
            }
            catch (IOException e) {
                LOGGER.error(e.getMessage());
                throw new BusinessError("\u89e3\u538b\u5931\u8d25\uff01");
            }
            catch (DocumentException e) {
                LOGGER.error(e.getMessage(), e);
                throw new BusinessError("\u89e3\u6790\u5931\u8d25\uff01");
            }
        }
        finally {
            FileUtils.deleteQuietly(answer);
        }
    }

    private boolean getZipFile(String taskId, Integer batchNum, String examineeId, String fileFilter, Integer tempType) throws IOException {
        File answerFile = tempType == 1 ? Paths.get(Constants.ResourceContants.RESOURCES_RECOVER_ANSWER, taskId, batchNum.toString(), examineeId + ".oef").toFile() : Paths.get(Constants.ResourceContants.RESOURCE_KDXF, taskId, "Examinees", batchNum.toString(), examineeId + ".oef").toFile();
        if (!answerFile.exists() || answerFile.isDirectory()) {
            throw new BusinessError("\u8003\u751f\u8bed\u97f3\u4e0d\u5b58\u5728!");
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
            if (!result || !answer.exists()) throw new BusinessError("\u89e3\u538b\u5931\u8d25\uff01");
            boolean converter = SndConverterUtil.wov2wav(answer.getAbsolutePath(), wavPath);
            if (converter && wavFile.exists()) {
                byte[] byArray = FileUtils.readFileToByteArray(wavFile);
                return byArray;
            }
            try {
                throw new BusinessError("\u8bed\u97f3\u8f6c\u6362\u9519\u8bef\uff01");
            }
            catch (IOException e) {
                LOGGER.error(e.getMessage(), e);
                throw new BusinessError("\u89e3\u538b\u5931\u8d25\uff01");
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
                throw new BusinessError("\u7eed\u6d4b\u6d4b\u8bd5\u673a\u672a\u6ce8\u518c\uff01");
            }
            throw new BusinessError("\u7eed\u8003\u8003\u8bd5\u673a\u672a\u6ce8\u518c\uff01");
        }
        RMap ecpState = this.redissonClient.getMap("ecpState");
        EcpStateVo newEcp = (EcpStateVo)ecpState.get(client.getEcpKey());
        Iterable<String> keysByPattern = this.redissonClient.getKeys().getKeysByPattern("*_Connection");
        ArrayList list = Lists.newArrayList();
        keysByPattern.forEach(list::add);
        if (Objects.isNull(newEcp) || !list.contains(client.getEcpKey() + "_Connection")) {
            if (MkConfig.periodType.equals("1")) {
                throw new BusinessError("\u7eed\u6d4b\u5b66\u8bd5\u673a\u672a\u8fde\u63a5\uff01");
            }
            throw new BusinessError("\u7eed\u8003\u8003\u8bd5\u673a\u672a\u8fde\u63a5\uff01");
        }
        RMap examstate = this.redissonClient.getMap("examState");
        ExamStateVo examStateVo = (ExamStateVo)examstate.get(client.getEcpKey());
        if (!Objects.isNull(examStateVo) && StringUtils.isNotBlank(examStateVo.getExamineeId())) {
            if (MkConfig.periodType.equals("1")) {
                throw new BusinessError("\u7eed\u6d4b\u5b66\u8bd5\u673a\u975e\u7a7a\u95f2\u673a\u5668");
            }
            throw new BusinessError("\u7eed\u8003\u8003\u8bd5\u673a\u975e\u7a7a\u95f2\u673a\u5668");
        }
        if (examStateVo.getMessage().equals("\u7eed\u8003\u786e\u8ba4")) {
            if (MkConfig.periodType.equals("1")) {
                throw new BusinessError("\u7eed\u6d4b\u5b66\u8bd5\u673a\u672a\u80fd\u7eed\u6d4b\u6210\u529f\u3002");
            }
            throw new BusinessError("\u7eed\u8003\u8003\u8bd5\u673a\u672a\u80fd\u7eed\u8003\u6210\u529f\u3002");
        }
        for (String key : examstate.keySet()) {
            ExamStateVo stateVo = (ExamStateVo)examstate.get(key);
            if (!examineeId.equals(stateVo.getExamineeId()) || oldMac.equals(key)) continue;
            if (MkConfig.periodType.equals("1")) {
                throw new BusinessError("\u5b66\u751f\u5df2\u5728\u5176\u4ed6\u673a\u5668\u767b\u5f55\u6d4b\u8bd5");
            }
            throw new BusinessError("\u8003\u751f\u5df2\u5728\u5176\u4ed6\u673a\u5668\u767b\u5f55\u8003\u8bd5");
        }
        ExamineeInfo resumeExaminee = this.examineeDao.getEnabledExamineeByExamineeId(taskId, examineeId.toUpperCase());
        if (Objects.isNull(resumeExaminee)) {
            if (MkConfig.periodType.equals("1")) {
                throw new BusinessError("\u5b66\u751f\u4fe1\u606f\u4e0d\u5b58\u5728\uff01");
            }
            throw new BusinessError("\u8003\u751f\u4fe1\u606f\u4e0d\u5b58\u5728\uff01");
        }
        File resumeAnswerDir = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, taskId, "Resume", String.valueOf(batchNum), resumeExaminee.getExamineeId()).toFile();
        if (!this.hasResumeAnswer(resumeAnswerDir)) {
            LOGGER.warn("[resumeExam]\u7eed\u8003\u6570\u636e\u6e90\u7f3a\u5931\uff0ctaskId={},cardId={},examineeId={},batchNum={},path={}", taskId, examineeId, resumeExaminee.getExamineeId(), batchNum, resumeAnswerDir);
            if (MkConfig.periodType.equals("1")) {
                throw new BusinessError("\u8be5\u5b66\u751f\u65e0\u53ef\u6062\u590d\u7684\u4f5c\u7b54\u8bb0\u5f55\uff0c\u8bf7\u6309\u91cd\u6d4b\u5904\u7406\uff01");
            }
            throw new BusinessError("\u8be5\u8003\u751f\u65e0\u53ef\u6062\u590d\u7684\u4f5c\u7b54\u8bb0\u5f55\uff0c\u8bf7\u6309\u91cd\u8003\u5904\u7406\uff01");
        }
        this.examineeDao.saveResumePaperCode(taskId, examineeId, batchNum, paperCode, authFlag);
        WebsocketMsg<String> msg = new WebsocketMsg<String>(SocketCommand.CLIENT_RECOVER);
        msg.setData(examineeId);
        if (!this.messageEventHandler.handlerSingleton(msg, client.getEcpRoomCode(), client.getEcpKey(), "client")) {
            if (MkConfig.periodType.equals("1")) {
                throw new BusinessError("\u901a\u77e5\u5b66\u751f\u673a\u7eed\u6d4b\u5931\u8d25\uff01");
            }
            throw new BusinessError("\u901a\u77e5\u8003\u8bd5\u673a\u7eed\u8003\u5931\u8d25\uff01");
        }
        if (!oldMac.equals(client.getEcpKey()) && !this.messageEventHandler.handlerSingleton(webMsg = new WebsocketMsg(SocketCommand.END_EXAM), client.getEcpRoomCode(), oldMac, "client")) {
            if (MkConfig.periodType.equals("1")) {
                throw new BusinessError("\u901a\u77e5\u5b66\u751f\u673a\u7aef\u91cd\u542f\u5931\u8d25\uff01");
            }
            throw new BusinessError("\u901a\u77e5\u8003\u8bd5\u673a\u7aef\u91cd\u542f\u5931\u8d25\uff01");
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
                throw new BusinessError("\u4fee\u6539app.json\u6587\u4ef6\u65f6\u53d1\u751f\u9519\u8bef");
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
                throw new BusinessError("bat\u6587\u4ef6\u751f\u6210\u9519\u8bef\uff01");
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
            throw new BusinessError("\u8003\u751f" + paramExaminee.getExamineeId() + "\u8f6c\u5165\u573a\u6b21\u4e0d\u5b58\u5728\uff01");
        }
        if (!Constants.BatchState.DEFAULT.equals(toExamBatch.getBatchState())) {
            throw new BusinessError("\u6279\u6b21:" + paramExaminee.getChangedBatch() + "\u5df2\u7ecf\u5f00\u8003\uff0c\u4e0d\u5141\u8bb8\u7f16\u6392\uff01");
        }
        List<ExamBatch> batchListByExamineeId = this.examBatchDao.getBatchListByExamineeId(taskId, paramExaminee.getExamineeId());
        for (ExamBatch usedBatch : batchListByExamineeId) {
            if (Constants.BatchState.DEFAULT.equals(usedBatch.getBatchState()) || usedBatch.getBatchPeriod() != toExamBatch.getBatchPeriod()) continue;
            throw new BusinessError("\u8bf7\u8de8\u65f6\u6bb5\u5b89\u6392\u91cd\u8003\uff01");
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
            unAudioDto.setState("\u8bed\u97f3\u5f02\u5e38");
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
                return "\u672a\u8003";
            }
            case 1: {
                return "\u7f3a\u8003";
            }
            case 2: {
                return (MkConfig.periodType.equals("1") ? "\u6d4b\u8bd5" : "\u8003\u8bd5") + "\u6210\u529f";
            }
            case 3: {
                return (MkConfig.periodType.equals("1") ? "\u6d4b\u8bd5" : "\u8003\u8bd5") + "\u5931\u8d25";
            }
            case 4: {
                return "\u5f85\u56de\u6536";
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
                return "\u5f03\u8003";
            }
            case 2: {
                return "\u91cd\u8003";
            }
            case 3: {
                return "\u5f85\u56de\u6536";
            }
            case 4: {
                return (MkConfig.periodType.equals("1") ? "\u6d4b\u8bd5" : "\u8003\u8bd5") + "\u5b8c\u6210";
            }
            case 5: {
                return "\u786e\u8ba4\u97f3\u8d28\u6b63\u5e38";
            }
            case 6: {
                return "\u8f6c\u573a";
            }
        }
        return null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private String checkAnswer(File answerFile, String examineeId, String taskId, String batchNum) throws IOException {
        LOGGER.info("checkAnswer\u68c0\u6d4b\u8003\u751f{}\u7b54\u5377\u5305", (Object)examineeId);
        if (!KernelUtil.verifyFileDamage(answerFile.getAbsolutePath(), this.examineeService.getExamineeAnswerPassword(examineeId))) {
            LOGGER.error("checkAnswer\u56de\u6536\u5931\u8d25\uff1a\u8003\u751f{}\u7b54\u5377\u5305\u635f\u574f", (Object)examineeId);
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
                LOGGER.error("checkAnswer\uff1a\u8003\u751f{}\u7b54\u9898xml\u6587\u4ef6\u7f3a\u5931", (Object)examineeId);
            } else {
                LOGGER.error("checkAnswer\uff1a\u8003\u751f{}\u7b54\u9898\u5305\u89e3\u538b\u5931\u8d25", (Object)examineeId);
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
                            LOGGER.info("checkAnswer \u8003\u751f{}\u7b54\u5377\u5305\u4e0d\u5b8c\u6574", (Object)examineeId);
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
                        LOGGER.info("checkAnswer\u8003\u751f{}\u7b54\u5377\u5305\u4e0d\u5b8c\u6574", (Object)examineeId);
                        String string = "-1";
                        return string;
                    }
                    LOGGER.error("checkAnswer\u56de\u6536\u5931\u8d25\uff1a\u8003\u751f{}\u7b54\u5377\u5305\u4efb\u52a1\u548c\u573a\u6b21\u4e0d\u5339\u914d", (Object)examineeId);
                    String statusNode = "-1";
                    return statusNode;
                }
                Node taskIdNode = document.selectSingleNode("/examination/examinee/taskid");
                Node batchCodeNode = document.selectSingleNode("/examination/examinee/batchCode");
                Node statusNode = document.selectSingleNode("/examination/examinfo/status");
                if (taskIdNode == null || batchCodeNode == null || statusNode == null || !taskId.equals(taskIdNode.getText()) || !batchNum.equals(batchCodeNode.getText())) {
                    LOGGER.error("checkAnswer \u56de\u6536\u5931\u8d25\uff1a\u8003\u751f{}\u7b54\u5377\u5305\u4efb\u52a1\u548c\u573a\u6b21\u4e0d\u5339\u914d", (Object)examineeId);
                    String string = "-1";
                    return string;
                }
                String string = statusNode.getText();
                return string;
            }
            catch (IOException e) {
                LOGGER.error(e.getMessage(), e);
                throw new BusinessError("\u89e3\u6790\u6587\u4ef6\u5f02\u5e38\uff01");
            }
        }
        catch (DocumentException e) {
            LOGGER.error("checkAnswer\uff1a\u8003\u751f{}\u89e3\u6790\u7b54\u9898xml\u6587\u4ef6\u5931\u8d25", (Object)examineeId);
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
                    questionAudio.setAudioName(String.format("\u7b2c%d\u5c0f\u9898\uff1a\u95ee\u9898%d", itemIndex + 1, questionIndex + 1));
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
                    LOGGER.warn("parseCode\uff1a\u4efb\u52a1{}\u672a\u914d\u7f6e\u8bd5\u5377\u6a21\u677f\u5e8f\u5217\u53f7\u6620\u5c04\u5173\u7cfb", (Object)taskId);
                    throw new BusinessError("\u8bd5\u5377\u6a21\u677f\u5e8f\u53f7\u914d\u7f6e\u5f02\u5e38\uff0c\u65e0\u6cd5\u89e3\u6790\u8003\u751f\u7b54\u6848\uff01");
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
                        LOGGER.warn("parseCode\uff1a\u4efb\u52a1{} \u9898\u76ee{} \u5e8f\u5217\u53f7\u683c\u5f0f\u5f02\u5e38 serialNum={}\uff0c\u6309\u9ed8\u8ba4\u5e8f\u53f7\u5904\u7406", taskId, id, serialNum);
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
                    questionAudio.setAudioName(String.format("\u7b2c%d\u5c0f\u9898\uff1a\u95ee\u9898%d", itemIndex, questionIndex));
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
            throw new BusinessError("\u89e3\u6790\u6587\u4ef6\u5f02\u5e38\uff01");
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
            throw new BusinessError("\u5220\u9664oee\u5305\u5931\u8d25\uff01");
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
                    LOGGER.info("\u5df2\u5220\u9664\u8fc7\u671f\u6587\u4ef6\u5939\uff1a{}", (Object)logFolder.getName());
                }
            }
            if ((files = new File(backupPath = Constants.ResourceContants.ROOT_PATH + File.separator + "~History").listFiles()) != null) {
                for (File backupFolder : files) {
                    SimpleDateFormat sdf;
                    Date fileDate;
                    if (!backupFolder.isDirectory() || !(fileDate = (sdf = new SimpleDateFormat("yyyyMMdd")).parse(backupFolder.getName().substring(0, 8))).before(threeMonthsAgo)) continue;
                    FileUtils.deleteFolderOrFile(backupFolder);
                    LOGGER.info("\u5df2\u5220\u9664\u8fc7\u671f\u6587\u4ef6\u5939\uff1a{}", (Object)backupFolder.getName());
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
                    LOGGER.info("\u5df2\u5220\u9664\u8fc7\u671f\u6587\u4ef6\u5939\uff1a{}", (Object)taskFolder.getName());
                }
            }
            return true;
        }
        catch (Exception ex) {
            LOGGER.error("\u5220\u9664\u5386\u53f2\u6570\u636e\u5f02\u5e38\uff1a{}", (Object)ex.getMessage());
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

