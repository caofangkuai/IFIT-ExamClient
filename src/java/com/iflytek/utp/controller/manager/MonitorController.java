/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.controller.manager;

import com.alibaba.fastjson.JSON;
import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.common.JsonResponseStatus;
import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.commons.config.IpConfig;
import com.iflytek.utp.commons.enums.SocketCommand;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.FileUtils;
import com.iflytek.utp.commons.util.NetworkUtil;
import com.iflytek.utp.dao.dto.ExamineeDto;
import com.iflytek.utp.dao.dto.ExamineeStateDto;
import com.iflytek.utp.dao.dto.SelectExamineeDto;
import com.iflytek.utp.dao.pojo.Examinee;
import com.iflytek.utp.dao.pojo.ExamineeInfo;
import com.iflytek.utp.dao.pojo.Section;
import com.iflytek.utp.dao.vo.BatchAndExamineeVo;
import com.iflytek.utp.dao.vo.BatchReportInfoVo;
import com.iflytek.utp.dao.vo.EcpStateVo;
import com.iflytek.utp.dao.vo.MonitorVo;
import com.iflytek.utp.dao.vo.RecommendatoryBatch;
import com.iflytek.utp.dao.vo.TaskInfoByConfigVo;
import com.iflytek.utp.service.BackUpService;
import com.iflytek.utp.service.ExamClientRestartGuard;
import com.iflytek.utp.service.MonitorService;
import com.iflytek.utp.service.TaskService;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.collections4.MapUtils;
import org.apache.commons.lang3.StringUtils;
import org.dom4j.DocumentException;
import org.redisson.api.RBucket;
import org.redisson.api.RMap;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping(value={"/monitor"})
public class MonitorController {
    private static final Logger log = LoggerFactory.getLogger(MonitorController.class);
    private static final Logger LOGGER = LoggerFactory.getLogger(MonitorController.class);
    @Autowired
    private RedissonClient redissonClient;
    @Autowired
    private MonitorService monitorService;
    @Autowired
    private ExamClientRestartGuard examClientRestartGuard;
    @Autowired
    private IpConfig ipConfig;
    @Autowired
    private BackUpService backUpService;
    @Autowired
    private TaskService taskService;

    @GetMapping(value={"/monitorExamInfo"})
    public JsonResult<MonitorVo> monitorExamInfo(String taskId, Integer batchNum) {
        MonitorVo monitorVo = this.monitorService.monitorExamInfo(taskId, batchNum);
        JsonResult<MonitorVo> result = new JsonResult<MonitorVo>();
        result.setSuccess(monitorVo);
        return result;
    }

    @GetMapping(value={"/dealwithCount"})
    public JsonResult<Integer> dealwithCount(String taskId) {
        Integer stuCount = this.monitorService.getDealwithCount(taskId);
        JsonResult<Integer> result = new JsonResult<Integer>();
        result.setSuccess(stuCount);
        return result;
    }

    @GetMapping(value={"/batchReport"})
    public JsonResult<BatchReportInfoVo> batchReport(String taskId, Integer batchNum) {
        BatchReportInfoVo batchReportInfo = this.monitorService.batchReport(taskId, batchNum);
        JsonResult<BatchReportInfoVo> result = new JsonResult<BatchReportInfoVo>();
        result.setSuccess(batchReportInfo);
        return result;
    }

    @GetMapping(value={"/exportBatchReportPdf"})
    public JsonResult exportBatchReportPdf(HttpServletRequest request, HttpServletResponse response, @RequestParam String taskId, @RequestParam Integer batchNum, String savePath) {
        if (Constants.SYSTEM_LINUX.equals(Constants.SYSTEM)) {
            savePath = FileUtils.getDesktopPath() + File.separator + "Desktop";
            log.info("----------\u684c\u9762\u76ee\u5f55\u4e3a\uff1a" + savePath);
        }
        if (StringUtils.isAnyBlank(savePath)) {
            throw new BusinessError("\u50a8\u5b58\u8def\u5f84\u4e0d\u80fd\u4e3a\u7a7a\uff01");
        }
        JsonResult jsonResult = new JsonResult();
        BatchReportInfoVo batchReportInfo = this.monitorService.batchReport(taskId, batchNum);
        this.monitorService.createBatchReportPdf(taskId, batchNum, savePath, batchReportInfo, request, response);
        jsonResult.setSuccess();
        return jsonResult;
    }

    @GetMapping(value={"/setDefaultPage"})
    public JsonResult setDefaultPage(String taskId, @RequestParam String url) {
        JsonResult jsonResult = new JsonResult();
        if (this.monitorService.setDefaultPage(taskId, url)) {
            jsonResult.setSuccess();
        } else {
            jsonResult.setFail(JsonResponseStatus.FAILURE);
        }
        return jsonResult;
    }

    @GetMapping(value={"/getDefaultPage"})
    public JsonResult<TaskInfoByConfigVo> getDefaultPage() {
        JsonResult<TaskInfoByConfigVo> result = new JsonResult<TaskInfoByConfigVo>();
        TaskInfoByConfigVo taskInfoByConfigVo = this.monitorService.getDefaultPage();
        result.setSuccess(taskInfoByConfigVo);
        return result;
    }

    @GetMapping(value={"/getServerTime"})
    public JsonResult<Long> getServerTime() {
        JsonResult<Long> jsonResult = new JsonResult<Long>();
        jsonResult.setSuccess(System.currentTimeMillis());
        return jsonResult;
    }

    @GetMapping(value={"/getExamineeListAndBatchList"})
    public JsonResult<BatchAndExamineeVo> getExamineeListAndBatchList(@Valid SelectExamineeDto selectExamineeDto) throws IllegalAccessException {
        JsonResult<BatchAndExamineeVo> jsonResult = new JsonResult<BatchAndExamineeVo>();
        if (selectExamineeDto.getBatchNum() == null) {
            jsonResult.setFail(JsonResponseStatus.BlankParamsError);
            return jsonResult;
        }
        jsonResult.setSuccess(this.monitorService.getExamineeListAndBatchList(selectExamineeDto));
        return jsonResult;
    }

    @PostMapping(value={"/recollectAnswer"})
    public JsonResult<Boolean> recollectAnswer() {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        LOGGER.info("recollectAnswer \u91cd\u6536\u7b54\u5377");
        this.monitorService.clientCommand(SocketCommand.COMPELLENT_RECOVER_ANSWER);
        result.setSuccess(true);
        return result;
    }

    @GetMapping(value={"/lockClient"})
    public JsonResult<Void> lockClient(int lockStatus) {
        JsonResult<Void> result = new JsonResult<Void>();
        this.monitorService.lockClient(lockStatus);
        result.setSuccess();
        return result;
    }

    @GetMapping(value={"/closeClient"})
    public JsonResult<String> closeClient() {
        JsonResult<String> result = new JsonResult<String>();
        RBucket<Integer> bucket = this.redissonClient.getBucket("isStartUp");
        bucket.set(Constants.StartupState.DEFAULT);
        this.examClientRestartGuard.clear();
        boolean delete = this.redissonClient.getMap("examState").delete();
        LOGGER.warn("closeClient clear examState:{}", (Object)delete);
        this.monitorService.clientCommand(SocketCommand.CLOSE_CLIENT_PROGRAM);
        result.setSuccess();
        return result;
    }

    @GetMapping(value={"/closeSystem"})
    public JsonResult<Boolean> closeSystem() {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        if (this.monitorService.clientCommand(SocketCommand.CLOSE_CLIENT_SYSTEM).booleanValue()) {
            result.setSuccess(true);
        } else {
            result.setFail(JsonResponseStatus.FAILURE);
        }
        return result;
    }

    @GetMapping(value={"/restartSystem"})
    public JsonResult<Boolean> restartSystem() {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        if (this.monitorService.clientCommand(SocketCommand.RESTART_CLIENT_SYSTEM).booleanValue()) {
            result.setSuccess(true);
        } else {
            result.setFail(JsonResponseStatus.FAILURE);
        }
        return result;
    }

    @GetMapping(value={"/lockWinKey"})
    public JsonResult<Boolean> lockWinKey() {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        if (this.monitorService.clientCommand(SocketCommand.LOCK_WIN_KEY).booleanValue()) {
            result.setSuccess(true);
        } else {
            result.setFail(JsonResponseStatus.FAILURE);
        }
        return result;
    }

    @GetMapping(value={"/releaseWinKey"})
    public JsonResult<Boolean> releaseWinKey() {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        if (this.monitorService.clientCommand(SocketCommand.RELEASE_WIN_KEY).booleanValue()) {
            result.setSuccess(true);
        } else {
            result.setFail(JsonResponseStatus.FAILURE);
        }
        return result;
    }

    @GetMapping(value={"/unlockExamClient4Linux"})
    public JsonResult<Boolean> unlockExamClient4Linux() {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        if (this.monitorService.clientCommand(SocketCommand.UNLOCK_EXAMCLIENT_LINUX).booleanValue()) {
            result.setSuccess(true);
        } else {
            result.setFail(JsonResponseStatus.FAILURE);
        }
        return result;
    }

    @GetMapping(value={"/prepareExam"})
    public JsonResult<Boolean> prepareExam(@RequestParam String taskId, @RequestParam Integer batchNum) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        jsonResult.setSuccess(this.monitorService.prepareExam(taskId, batchNum));
        return jsonResult;
    }

    @GetMapping(value={"/startExam"})
    public JsonResult<Boolean> startExam(@RequestParam String taskId, @RequestParam Integer batchNum) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        jsonResult.setSuccess(this.monitorService.startExam(taskId, batchNum));
        return jsonResult;
    }

    @GetMapping(value={"/endExam"})
    public JsonResult<Boolean> endExam(@RequestParam String taskId, @RequestParam Integer batchNum, @RequestParam Boolean needNext) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        jsonResult.setSuccess(this.monitorService.endExam(taskId, batchNum, needNext));
        return jsonResult;
    }

    @GetMapping(value={"/getRecommendatoryBatch"})
    public JsonResult<RecommendatoryBatch> getRecommendatoryBatch(String taskId) {
        JsonResult<RecommendatoryBatch> result = new JsonResult<RecommendatoryBatch>();
        if (StringUtils.isBlank(taskId)) {
            result.setFail(JsonResponseStatus.BlankParamsError);
            return result;
        }
        RecommendatoryBatch recommendatoryBatch = this.monitorService.getRecommendatoryBatch(taskId);
        if (Objects.nonNull(recommendatoryBatch)) {
            result.setSuccess(recommendatoryBatch);
            return result;
        }
        result.setFail(JsonResponseStatus.NoResult);
        return result;
    }

    @PostMapping(value={"/forceAudiotionSuccess"})
    public JsonResult<Boolean> forceAudiotionSuccess(@RequestBody EcpStateVo ecpStateVo) {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        if (this.monitorService.clientCommand(SocketCommand.COMPELLENT_AUDITION_COMPLATE, ecpStateVo).booleanValue()) {
            result.setSuccess(true);
        } else {
            result.setFail(JsonResponseStatus.FAILURE);
        }
        result.setSuccess();
        return result;
    }

    @PostMapping(value={"/toLicenceLogin"})
    public JsonResult<Boolean> toLicenceLogin(@RequestBody EcpStateVo ecpStateVo) {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        if (this.monitorService.clientCommand(SocketCommand.LICENCE_LOGIN, ecpStateVo).booleanValue()) {
            result.setSuccess(true);
        } else {
            result.setFail(JsonResponseStatus.FAILURE);
        }
        result.setSuccess();
        return result;
    }

    @PostMapping(value={"/handlerExamState"})
    public JsonResult<Integer> handlerExamState(@RequestBody ExamineeStateDto examinees) throws IOException {
        JsonResult<Integer> jsonResult = new JsonResult<Integer>();
        if (CollectionUtils.isEmpty(examinees.getExamineeInfos()) || StringUtils.isBlank(examinees.getTaskId()) || examinees.getType() == null) {
            jsonResult.setFail(JsonResponseStatus.BlankParamsError);
            return jsonResult;
        }
        this.monitorService.handlerExamState(examinees.getExamineeInfos(), examinees.getTaskId(), examinees.getType());
        jsonResult.setSuccess();
        return jsonResult;
    }

    @GetMapping(value={"/getAudioList"})
    public JsonResult<List<Section>> getAudioList(ExamineeDto examineeDto) {
        JsonResult<List<Section>> result = new JsonResult<List<Section>>();
        if (StringUtils.isAnyBlank(examineeDto.getTaskId(), examineeDto.getExamineeId()) || examineeDto.getBatchNum() == null) {
            result.setFail(JsonResponseStatus.BlankParamsError);
            return result;
        }
        List<Section> sectionList = this.monitorService.getAudioList(examineeDto.getTaskId(), examineeDto.getBatchNum(), examineeDto.getExamineeId(), examineeDto.getTempType());
        result.setSuccess(sectionList);
        return result;
    }

    @GetMapping(value={"/audioPlayback"})
    public void audioPlayback(String taskId, String examineeId, String audioPath, Integer batchNum, Integer tempType, HttpServletResponse response) {
        if (StringUtils.isAnyBlank(taskId, examineeId, audioPath) || batchNum == null) {
            throw new BusinessError("\u7a7a\u53c2\u6570\uff01");
        }
        byte[] result = this.monitorService.audioPlayback(taskId, examineeId, audioPath, batchNum, tempType);
        FileUtils.downloadFile(response, audioPath.replace(".wov", ".wav"), result);
    }

    @PostMapping(value={"/setBackupPath"})
    public JsonResult<Boolean> setBackupPath(@RequestBody Map<String, String> params) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        String backupPath = MapUtils.getString(params, "backupPath");
        String taskId = MapUtils.getString(params, "taskId");
        if (MapUtils.isEmpty(params) || StringUtils.isAnyBlank(backupPath, taskId)) {
            jsonResult.setFail(JsonResponseStatus.BlankParamsError);
            return jsonResult;
        }
        jsonResult.setSuccess(this.monitorService.setBackupPath(taskId, backupPath));
        return jsonResult;
    }

    @PostMapping(value={"/recoverAnswer"})
    public void recoverAnswer(@RequestBody Map<String, Object> params) throws InterruptedException {
        String strExamList = params.get("strExamList").toString();
        String taskId = params.get("taskId").toString();
        List<ExamineeInfo> recoverList = JSON.parseArray(strExamList, ExamineeInfo.class);
        this.monitorService.recoverAnswer(taskId, recoverList);
    }

    @PostMapping(value={"/uploadRecoverAnswer"})
    public JsonResult<Boolean> uploadRecoverAnswer(ExamineeDto examineeDto) throws IOException, DocumentException {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        if (StringUtils.isAnyBlank(examineeDto.getTaskId(), examineeDto.getExamineeId()) || examineeDto.getBatchNum() == null) {
            result.setFail(JsonResponseStatus.BlankParamsError);
            return result;
        }
        this.monitorService.uploadRecoverAnswer(examineeDto);
        result.setSuccess(true);
        return result;
    }

    @PostMapping(value={"/offlineUploadRecoverAnswer"})
    public JsonResult<List<Examinee>> offlineUploadRecoverAnswer(String taskId, MultipartFile[] files) {
        JsonResult<List<Examinee>> result = new JsonResult<List<Examinee>>();
        result.setSuccess(this.monitorService.offlineUploadRecoverAnswer(taskId, files));
        return result;
    }

    @GetMapping(value={"/getRecollectList"})
    public JsonResult<List<Examinee>> getRecollectList(String taskId) {
        JsonResult<List<Examinee>> result = new JsonResult<List<Examinee>>();
        result.setSuccess(this.monitorService.getRecollectList(taskId));
        return result;
    }

    @GetMapping(value={"/getCacheRecoverList"})
    public JsonResult<List<Examinee>> getRecoverList() {
        JsonResult<List<Examinee>> result = new JsonResult<List<Examinee>>();
        result.setSuccess(this.redissonClient.getList("recoverExaminees"));
        return result;
    }

    @GetMapping(value={"/enterMonitor"})
    public JsonResult<Boolean> beginMonitor(String taskId) throws IOException {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        this.examClientRestartGuard.clear();
        this.redissonClient.getMap("task_configurations").delete();
        RBucket<Integer> bucket = this.redissonClient.getBucket("isStartUp");
        bucket.set(Constants.StartupState.STARTUP);
        this.taskService.getTaskModuleMD5(taskId);
        result.setSuccess(true);
        return result;
    }

    @GetMapping(value={"/quitTask"})
    public JsonResult<Boolean> quitTask() {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        RBucket<Integer> bucket = this.redissonClient.getBucket("isStartUp");
        bucket.set(Constants.StartupState.DEFAULT);
        this.examClientRestartGuard.clear();
        this.redissonClient.getMap("ecpState").delete();
        this.redissonClient.getMap("task_configurations").delete();
        this.redissonClient.getBucket("backupPath").delete();
        this.redissonClient.getBucket("cuurenttaskmodulesmd").delete();
        result.setSuccess(true);
        return result;
    }

    @GetMapping(value={"/clearRedis"})
    public JsonResult<Boolean> clearRedis() {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        this.monitorService.cleanCache();
        result.setSuccess(true);
        return result;
    }

    @GetMapping(value={"/resumeExam"})
    public JsonResult<Boolean> resumeExam(String taskId, String examineeId, String oldMac, String newEcpId, String paperCode, Integer batchNum, Integer authFlag) {
        boolean resumeExamFlag;
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        if (StringUtils.isAnyBlank(taskId, oldMac, newEcpId)) {
            result.setFail(JsonResponseStatus.BlankParamsError);
        }
        if (resumeExamFlag = this.monitorService.resumeExam(taskId, examineeId, oldMac, newEcpId, paperCode, batchNum, authFlag)) {
            result.setSuccess(true);
        } else {
            result.setFail(JsonResponseStatus.FAILURE);
        }
        return result;
    }

    @GetMapping(value={"/getIpAndPort"})
    public JsonResult<Map> getIpAndPort() {
        JsonResult<Map> result = new JsonResult<Map>();
        HashMap ipAndPort = new HashMap();
        RMap map = this.redissonClient.getMap("appConfig");
        if (map.get("ExamServerIP") != null) {
            ipAndPort.put("ip", map.get("ExamServerIP"));
        } else {
            InetAddress address;
            try {
                address = InetAddress.getLocalHost();
            }
            catch (UnknownHostException e) {
                LOGGER.error(e.getMessage());
                return result;
            }
            String ip = address.getHostAddress();
            ipAndPort.put("ip", ip);
        }
        ipAndPort.put("port", this.ipConfig.getPort());
        result.setSuccess(ipAndPort);
        return result;
    }

    @GetMapping(value={"/getAllIpList"})
    public JsonResult<List> getAllIpList() {
        JsonResult<List> result = new JsonResult<List>();
        result.setSuccess(NetworkUtil.getNetworkAllAddress());
        return result;
    }

    @GetMapping(value={"/setMonitorIp"})
    public JsonResult setMonitorIp(@RequestParam String ip) {
        JsonResult result = new JsonResult();
        this.monitorService.setMonitorIp(ip);
        result.setSuccess();
        return result;
    }

    @GetMapping(value={"/deleteCurTaskPaper"})
    public JsonResult deleteCurTaskPaper() {
        JsonResult result = new JsonResult();
        this.monitorService.deleteCurTaskPaper();
        result.setSuccess();
        return result;
    }

    @PostMapping(value={"/setScreenResolution"})
    public JsonResult<Boolean> setScreenResolution(@RequestBody Map<String, String> params) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        Integer screenWidth = MapUtils.getInteger(params, "screenWidth");
        Integer screenHeigth = MapUtils.getInteger(params, "screenHeigth");
        Integer scaleRatio = MapUtils.getInteger(params, "scaleRatio");
        if (MapUtils.isEmpty(params) || Objects.isNull(screenWidth) || Objects.isNull(screenHeigth)) {
            jsonResult.setFail(JsonResponseStatus.BlankParamsError);
            return jsonResult;
        }
        if (scaleRatio == null) {
            scaleRatio = 100;
        }
        this.monitorService.setScreenResolution(screenWidth, screenHeigth, scaleRatio);
        jsonResult.setSuccess(true);
        return jsonResult;
    }

    @PostMapping(value={"/saveRecollectStudent"})
    public JsonResult<Boolean> saveRecollectStudent(@RequestBody Map<String, Object> params) throws InterruptedException {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        String studentList = params.get("studentList").toString();
        String taskId = params.get("taskId").toString();
        List<ExamineeInfo> recoverList = JSON.parseArray(studentList, ExamineeInfo.class);
        this.monitorService.saveRecollectStudent(taskId, recoverList);
        jsonResult.setSuccess(true);
        return jsonResult;
    }

    @PostMapping(value={"/cleanHistory"})
    public JsonResult<Boolean> cleanHistory() {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        result.setSuccess(this.monitorService.cleanHistory());
        return result;
    }
}

