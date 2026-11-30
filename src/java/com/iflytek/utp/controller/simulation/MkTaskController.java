/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.controller.simulation;

import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.iflytek.utp.commons.annotation.SingleParam;
import com.iflytek.utp.commons.common.JsonResponseStatus;
import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.commons.config.MkConfig;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.dao.dto.ExamineeDto;
import com.iflytek.utp.dao.pojo.ExamTaskJpSchedule;
import com.iflytek.utp.dao.pojo.ExamineeInfo;
import com.iflytek.utp.dao.pojo.MKPaperGroup;
import com.iflytek.utp.dao.pojo.MkPaperInfo;
import com.iflytek.utp.dao.pojo.MkStudentInfo;
import com.iflytek.utp.dao.pojo.MkTaskDetail;
import com.iflytek.utp.dao.pojo.MkTaskParams;
import com.iflytek.utp.dao.pojo.ResourceInfo;
import com.iflytek.utp.dao.pojo.Section;
import com.iflytek.utp.dao.vo.MkPaperGroupVo;
import com.iflytek.utp.service.MkTaskService;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/mktask"})
public class MkTaskController {
    @Autowired
    private MkTaskService mkSerTaskService;

    @PostMapping(value={"/getSerTaskList"})
    public JsonResult<Map<String, Object>> getSerTaskList(@RequestBody Map<String, Object> Params) {
        ObjectMapper objectMapper = new ObjectMapper();
        MkTaskParams mkTaskParams = objectMapper.convertValue(Params.get("mkTaskParams"), MkTaskParams.class);
        return this.mkSerTaskService.getSerTaskList(mkTaskParams, Params.get("userId").toString());
    }

    @PostMapping(value={"/getLocalTaskList"})
    public JsonResult<Map<String, Object>> getLocalTaskListNL(@RequestBody Map<String, Object> Params) {
        ObjectMapper objectMapper = new ObjectMapper();
        MkTaskParams mkTaskParams = objectMapper.convertValue(Params.get("mkTaskParams"), MkTaskParams.class);
        return this.mkSerTaskService.getLocalTaskList(mkTaskParams, Params.get("userId").toString());
    }

    @GetMapping(value={"/getTaskDetail"})
    public JsonResult<MkTaskDetail> getTaskDetail(String taskId) {
        return this.mkSerTaskService.getSerTaskDetail(taskId);
    }

    @GetMapping(value={"/getTaskDetailForStart"})
    public JsonResult<MkTaskDetail> getTaskDetailForStart(String taskId) {
        return this.mkSerTaskService.getSerTaskDetailForStart(taskId);
    }

    @GetMapping(value={"/getTaskDetailForUpload"})
    public JsonResult<MkTaskDetail> getTaskDetailForUpload(String taskId) {
        return this.mkSerTaskService.getSerTaskDetailForUpload(taskId);
    }

    @GetMapping(value={"/bindTaskMac"})
    public JsonResult<Boolean> bindTaskMac(String taskId) {
        return this.mkSerTaskService.bindTaskMac(taskId, MkConfig.LocalMac);
    }

    @GetMapping(value={"/getTaskPapers"})
    public JsonResult<List<MKPaperGroup>> getTaskPaper(String taskId, Integer usageType) {
        return this.mkSerTaskService.getTaskPaper(taskId, usageType);
    }

    @PostMapping(value={"/downloadPaper"})
    public JsonResult<Map<String, String>> downLoadPaper(@RequestBody Map<String, Object> paperInfoMap) {
        ObjectMapper objectMapper = new ObjectMapper();
        List<MkPaperInfo> papers = objectMapper.convertValue(paperInfoMap.get("papersList"), new TypeReference<List<MkPaperInfo>>(){});
        return this.mkSerTaskService.dealTaskPapers(papers, paperInfoMap.get("taskId").toString());
    }

    @PostMapping(value={"/downloadExamTemplate"})
    public JsonResult<Boolean> downloadExamTemplate(@RequestBody Map<String, String> params) {
        return this.mkSerTaskService.dealFlowPackage(params.get("paperTemplateCode"), params.get("firstPaperId"), params.get("firstPersonalPaperType"), params.get("taskId"), params.get("paperMode"));
    }

    @GetMapping(value={"/setTaskStateExaminee"})
    public JsonResult<Boolean> setTaskStateExaminee(String taskId) {
        return this.mkSerTaskService.setTaskStateExaminee(taskId);
    }

    @GetMapping(value={"/getTaskStudentList"})
    public JsonResult<List<MkStudentInfo>> getTaskStudentList(String taskId) {
        return this.mkSerTaskService.getTaskStudentList(taskId);
    }

    @GetMapping(value={"/deleteTaskExamineesByTaskId"})
    public JsonResult<Boolean> deleteTaskExamineesByTaskId(String taskId) {
        return this.mkSerTaskService.deleteTaskExamineesByTaskId(taskId);
    }

    @GetMapping(value={"/setTaskStateById"})
    public JsonResult<Boolean> setTaskStateById(String taskId, int state, int localState, int synFlag) {
        return this.mkSerTaskService.setTaskStateById(taskId, state, localState, synFlag);
    }

    @PostMapping(value={"/setMonitorExamInfo"})
    public JsonResult<Boolean> setMonitorExamInfo(@RequestBody Map<String, Object> params) {
        ObjectMapper objectMapper = new ObjectMapper();
        MkTaskDetail mkTaskDetail = objectMapper.convertValue(params.get("task"), MkTaskDetail.class);
        String ownerId = params.get("ownerId").toString();
        return this.mkSerTaskService.setMonitorExamInfo(mkTaskDetail, ownerId);
    }

    @PostMapping(value={"/setMonitorTask"})
    public JsonResult<Boolean> setMonitorTask(@RequestBody Map<String, Object> params) {
        ObjectMapper objectMapper = new ObjectMapper();
        List studentList = objectMapper.convertValue(params.get("studentList"), ArrayList.class);
        MkTaskDetail mkTaskDetail = objectMapper.convertValue(params.get("task"), MkTaskDetail.class);
        return this.mkSerTaskService.setMonitorTask(studentList, mkTaskDetail);
    }

    @PostMapping(value={"/setResourcePaper"})
    public JsonResult<Boolean> setResourcePaperNL(@RequestBody Map<String, Object> params) {
        ObjectMapper objectMapper = new ObjectMapper();
        List groupList = objectMapper.convertValue(params.get("paperGroups"), ArrayList.class);
        String paperPwd = params.get("paperPwd").toString();
        String taskId = params.get("taskId").toString();
        Integer usageType = Integer.parseInt(params.get("usageType").toString());
        return this.mkSerTaskService.setResourcePaper(groupList, paperPwd, taskId, usageType);
    }

    @PostMapping(value={"/getResourcePaper"})
    public JsonResult<Boolean> getResourcePaper(@RequestBody Map<String, Object> params) {
        ObjectMapper objectMapper = new ObjectMapper();
        MkPaperInfo mkPaperInfo = objectMapper.convertValue(params.get("paperInfo"), MkPaperInfo.class);
        String paperPwd = params.get("paperPwd").toString();
        String taskId = params.get("taskId").toString();
        Boolean commFlag = Boolean.parseBoolean(params.get("commFlag").toString());
        ResourceInfo commRes = objectMapper.convertValue(params.get("commRes"), ResourceInfo.class);
        return this.mkSerTaskService.getResourcePaper(mkPaperInfo, paperPwd, taskId, commRes, commFlag);
    }

    @PostMapping(value={"/setMonitorResource"})
    public JsonResult<ResourceInfo> setMonitorResource(@RequestBody Map<String, Object> params) {
        return this.mkSerTaskService.setMonitorResource(params.get("taskId").toString());
    }

    @GetMapping(value={"/getLocalTaskStudents"})
    public JsonResult<Map<String, Object>> getLocalTaskStudents(String taskId, String className, String examState, int pageSize, int pageNum) {
        return this.mkSerTaskService.getLocalTaskStudents(taskId, className, examState, pageSize, pageNum);
    }

    @GetMapping(value={"/getLocalExamInfo"})
    public JsonResult<Map<String, Object>> getLocalExamInfoNL(String taskId) {
        return this.mkSerTaskService.getLocalExamInfo(taskId);
    }

    @GetMapping(value={"/answerUpload"})
    public JsonResult<Boolean> answerUpload(String sourceFilePath, String relUrl, String taskId) {
        return this.mkSerTaskService.answerUpload(sourceFilePath, relUrl, taskId, "");
    }

    @GetMapping(value={"/answerUploadForAliyun"})
    public JsonResult<Boolean> answerUploadForAliyun(String sourceFilePath, String relUrl, String taskId) {
        return this.mkSerTaskService.answerUploadForAliyun(sourceFilePath, relUrl, taskId, "");
    }

    @GetMapping(value={"/getUploadInfo"})
    public JsonResult<Map<String, Object>> getUploadInfo(String taskId) {
        return this.mkSerTaskService.getUploadInfo(taskId);
    }

    @PostMapping(value={"/getExceptionOefList"})
    public JsonResult<List<ExamineeInfo>> getExceptionOefList(@RequestBody Map<String, Object> params) {
        String strExamList = params.get("strExamList").toString();
        String taskId = params.get("taskId").toString();
        JSONObject jsonObject = JSONObject.parseObject(strExamList);
        HashMap<String, ExamineeInfo> map = new HashMap<String, ExamineeInfo>();
        for (Map.Entry<String, Object> entry : jsonObject.entrySet()) {
            String key = entry.getKey();
            ExamineeInfo value = JSONObject.parseObject(entry.getValue().toString(), ExamineeInfo.class);
            map.put(key, value);
        }
        return this.mkSerTaskService.getExceptionOefList(map, taskId);
    }

    @PostMapping(value={"/uploadExamStudentList"})
    public JsonResult<Boolean> uploadExamStudentList(@RequestBody Map<String, Object> params) {
        return this.mkSerTaskService.uploadExamStudentList(params);
    }

    @GetMapping(value={"/getServerTime"})
    public String getServerTime() {
        return this.mkSerTaskService.getServerTime();
    }

    @GetMapping(value={"/deleteLocalTask"})
    public JsonResult<Boolean> deleteLocalTask(String taskId) {
        return this.mkSerTaskService.deleteLocalTask(taskId);
    }

    @GetMapping(value={"/deleteDownLoadTempPath"})
    public JsonResult<Boolean> deleteDownLoadTempPath() {
        return this.mkSerTaskService.deleteDownLoadTempPath();
    }

    @GetMapping(value={"/exportStuExamList"})
    public void exportStuExamList(HttpServletRequest request, HttpServletResponse response, @RequestParam String task, @RequestParam Integer successNum, @RequestParam Integer failNum, @RequestParam Integer allexamNum) {
        try {
            HSSFWorkbook workbook = this.mkSerTaskService.exportStuExamList(task, successNum, failNum, allexamNum);
            workbook.write(response.getOutputStream());
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    @GetMapping(value={"/saveExamTypeIcon"})
    public JsonResult<Boolean> saveExamTypeIcon() {
        return this.mkSerTaskService.saveExamTypeIcon();
    }

    @GetMapping(value={"/getStuAnswerDetail"})
    public JsonResult<List<Section>> getStuAnswerDetail(ExamineeDto examineeDto) {
        JsonResult<List<Section>> result = new JsonResult<List<Section>>();
        if (StringUtils.isAnyBlank(examineeDto.getTaskId(), examineeDto.getExamineeId()) || examineeDto.getBatchNum() == null) {
            result.setFail(JsonResponseStatus.BlankParamsError);
            return result;
        }
        List<Section> sectionList = this.mkSerTaskService.getStuAnswerDetail(examineeDto.getTaskId(), examineeDto.getBatchNum(), examineeDto.getExamineeId(), examineeDto.getTempType());
        result.setSuccess(sectionList);
        return result;
    }

    @PostMapping(value={"/getPaperPswFromSer"})
    public JsonResult<MkPaperGroupVo> getPaperPswFromSer(@SingleParam(value="taskId") String taskId) {
        if (StringUtils.isBlank(taskId)) {
            throw new BusinessError("taskId\u53c2\u6570\u4e0d\u80fd\u4e3a\u7a7a");
        }
        return this.mkSerTaskService.getCurrentValidPaper(taskId);
    }

    @GetMapping(value={"/getLocalPaperList"})
    public JsonResult<Map<String, Object>> getLocalPaperList() {
        return this.mkSerTaskService.getAllLocalPaper();
    }

    @PostMapping(value={"/exportStudentData"})
    public JsonResult<Boolean> exportStudentData(@RequestBody Map<String, String> params) {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        String savePath = params.get("savePath");
        String taskId = params.get("taskId");
        String taskName = params.get("taskName");
        String clientVersion = params.get("clientVer");
        String userId = params.get("userId");
        String schoolName = params.get("schoolName");
        if (StringUtils.isAnyBlank(savePath, taskId, clientVersion, userId)) {
            result.setFailBusinessError("\u53c2\u6570\u4e0d\u997f\u80fd\u4e3a\u7a7a");
        } else {
            this.mkSerTaskService.exportStudentData(savePath, taskId, taskName, clientVersion, userId, schoolName);
            result.setSuccess(true);
        }
        return result;
    }

    @PostMapping(value={"/deleteLocalPaper"})
    public JsonResult<Boolean> deleteLocalPaper(@RequestBody List<String> paperIds) {
        return this.mkSerTaskService.deleteLocalPaper(paperIds);
    }

    @GetMapping(value={"/importOutLinePaper"})
    public JsonResult<Map<String, Object>> importOutLinePaper(String outlinePath) {
        return this.mkSerTaskService.importOutLinePaper(outlinePath);
    }

    @GetMapping(value={"/getLocalPaperListWithState"})
    public JsonResult<Map<String, Object>> getLocalPaperListWithState() {
        return this.mkSerTaskService.getAllLocalPaperWithState();
    }

    @PostMapping(value={"/getLocalPaperExistState"})
    public JsonResult<Boolean> getLocalPaperExistState(@RequestBody List<String> lstPaper) {
        return this.mkSerTaskService.getLocalPaperExistState(lstPaper);
    }

    @PostMapping(value={"/getTaskProcessingInfo"})
    public JsonResult<List<ExamTaskJpSchedule>> getTaskProcessingInfoNL(@RequestBody List<String> taskIds) {
        return this.mkSerTaskService.getTaskProcessingInfo(taskIds);
    }

    @PostMapping(value={"/clearHistoryTasks"})
    public JsonResult<Boolean> clearHistoryTasks() {
        return this.mkSerTaskService.clearHistoryTasks();
    }
}

