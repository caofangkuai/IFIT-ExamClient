/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service.impl;

import cn.hutool.core.util.ObjectUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.collect.Maps;
import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.common.JsonResponseStatus;
import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.commons.config.MkConfig;
import com.iflytek.utp.commons.enums.AuthApplyType;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.AESUtil;
import com.iflytek.utp.commons.util.AliyunUtils;
import com.iflytek.utp.commons.util.CommUtils;
import com.iflytek.utp.commons.util.DateUtils;
import com.iflytek.utp.commons.util.HttpUtil;
import com.iflytek.utp.commons.util.JsonUtil;
import com.iflytek.utp.commons.util.MD5Helper;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.commons.util.TokenUtil;
import com.iflytek.utp.commons.util.Zip4jUtils;
import com.iflytek.utp.commons.util.kernel.KernelUtil;
import com.iflytek.utp.dao.ConfigDao;
import com.iflytek.utp.dao.ExamBatchDao;
import com.iflytek.utp.dao.ExamInfoDao;
import com.iflytek.utp.dao.ExamineeDao;
import com.iflytek.utp.dao.PaperDao;
import com.iflytek.utp.dao.dto.MkItemConvertDto;
import com.iflytek.utp.dao.dto.SelectExamineeDto;
import com.iflytek.utp.dao.pojo.ExamBatch;
import com.iflytek.utp.dao.pojo.ExamInfoPaper;
import com.iflytek.utp.dao.pojo.ExamInfoTask;
import com.iflytek.utp.dao.pojo.ExamTaskAuthDTO;
import com.iflytek.utp.dao.pojo.ExamTaskJpSchedule;
import com.iflytek.utp.dao.pojo.ExamTaskPaperAuthDTO;
import com.iflytek.utp.dao.pojo.Examinee;
import com.iflytek.utp.dao.pojo.ExamineeInfo;
import com.iflytek.utp.dao.pojo.MKPaperGroup;
import com.iflytek.utp.dao.pojo.MkExportStudentData;
import com.iflytek.utp.dao.pojo.MkPaperInfo;
import com.iflytek.utp.dao.pojo.MkStudentInfo;
import com.iflytek.utp.dao.pojo.MkStudentSysc;
import com.iflytek.utp.dao.pojo.MkTaskDetail;
import com.iflytek.utp.dao.pojo.MkTaskInfo;
import com.iflytek.utp.dao.pojo.MkTaskParams;
import com.iflytek.utp.dao.pojo.PaperGroup;
import com.iflytek.utp.dao.pojo.PaperList;
import com.iflytek.utp.dao.pojo.QuestionAudio;
import com.iflytek.utp.dao.pojo.ResourceInfo;
import com.iflytek.utp.dao.pojo.Section;
import com.iflytek.utp.dao.pojo.TaskDetailParams;
import com.iflytek.utp.dao.vo.AiResPaperInfo;
import com.iflytek.utp.dao.vo.AiResTemplateInfo;
import com.iflytek.utp.dao.vo.MkPaperGroupVo;
import com.iflytek.utp.service.ExamineeService;
import com.iflytek.utp.service.MkTaskService;
import com.iflytek.utp.service.PaperService;
import com.iflytek.utp.service.impl.LoginServiceImpl;
import io.netty.util.internal.StringUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Paths;
import java.text.Collator;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.collections4.MapUtils;
import org.apache.commons.compress.utils.Lists;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang.text.StrBuilder;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.CellUtil;
import org.dom4j.Attribute;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.Node;
import org.dom4j.io.SAXReader;
import org.dom4j.tree.DefaultElement;
import org.joda.time.DateTime;
import org.joda.time.LocalDateTime;
import org.redisson.api.RBucket;
import org.redisson.api.RMapCache;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class MkTaskServiceImpl
implements MkTaskService {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoginServiceImpl.class);
    @Value(value="${task.password}")
    private String taskPassword;
    @Value(value="${resource.password}")
    private String resourcePassword;
    @Autowired
    private ConfigDao configDao;
    @Autowired
    private ExamineeDao examineeDao;
    @Autowired
    private ExamInfoDao examInfoDao;
    @Autowired
    private ExamBatchDao examBatchDao;
    @Autowired
    private PaperDao paperDao;
    @Autowired
    private ExamineeService examineeService;
    @Autowired
    private PaperService paperService;
    @Autowired
    private RedissonClient redissonClient;

    @Override
    public JsonResult<Map<String, Object>> getSerTaskList(MkTaskParams mkTaskParams, String userId) {
        JsonResult<Map<String, Object>> result = new JsonResult<Map<String, Object>>();
        try {
            HashMap<String, Object> param = Maps.newHashMap();
            LinkedList phaseCodes = new LinkedList();
            String examPhaseCodes = this.getExamPhaseCodes();
            if (!StringUtils.isNullOrEmpty(examPhaseCodes).booleanValue()) {
                String[] examPhaseChars = examPhaseCodes.split("\\|");
                Collections.addAll(phaseCodes, examPhaseChars);
                param.put("phaseCodes", phaseCodes);
            }
            param.put("startTime", mkTaskParams.startTime);
            param.put("endTime", mkTaskParams.endTime);
            param.put("pageNum", 1);
            param.put("pageSize", 100);
            String strParam = JSONObject.toJSONString(param);
            JsonResult<String> taskResult = MkConfig.ApiRequestUtil.PostForm("/jk/ems/testtask/listTestTaskClientV2", MkConfig.Token, strParam, 1);
            Integer taskResultCode = taskResult.getCode();
            if (!taskResultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkSerTaskServiceImpl：getSerTaskList Error,code={},message={}", (Object)taskResultCode, (Object)taskResult.getMessage());
                JSONObject resultObj = JSONObject.parseObject(taskResult.getMessage());
                if (resultObj.get("ErrorCode").equals("SHD-0112")) {
                    result.setFailLoginError("登录已经过期");
                } else if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    result.setFailBusinessError("获取服务端任务异常，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
                } else {
                    result.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
            } else {
                ArrayList<MkTaskInfo> mkTaskInfos = new ArrayList<MkTaskInfo>();
                JSONArray taskList = new JSONArray();
                JSONObject resultObj = JSONObject.parseObject(taskResult.getData());
                int taskPages = resultObj.getInteger("pages");
                taskList = resultObj.getJSONArray("list");
                if (taskPages > 1) {
                    for (int i = 1; i < taskPages; ++i) {
                        param.put("pageNum", i + 1);
                        strParam = JSONObject.toJSONString(param);
                        JsonResult<String> tempTaskResult = MkConfig.ApiRequestUtil.PostForm("/jk/ems/testtask/listTestTaskClientV2", MkConfig.Token, strParam, 1);
                        JSONObject tempResultObj = JSONObject.parseObject(tempTaskResult.getData());
                        taskList.addAll((Collection<?>)tempResultObj.getJSONArray("list"));
                    }
                }
                ArrayList<Map<String, String>> allTaskClassList = new ArrayList<Map<String, String>>();
                for (int i = 0; i < taskList.size(); ++i) {
                    int j;
                    MkTaskInfo mkTaskInfo = JSONObject.parseObject(taskList.getString(i), MkTaskInfo.class);
                    LinkedList<String> classArr = new LinkedList<String>();
                    LinkedList<String> paperArr = new LinkedList<String>();
                    for (j = 0; j < mkTaskInfo.classList.size(); ++j) {
                        Map existObj;
                        HashMap<String, String> classMap = new HashMap<String, String>();
                        JSONObject classObj = JSONObject.parseObject(mkTaskInfo.classList.get(j));
                        String classId = classObj.getString("classId");
                        String className = classObj.getString("className");
                        String gradeCode = classObj.getString("gradeCode");
                        if (MapUtils.isNotEmpty(MkConfig.GradeMap) && MkConfig.GradeMap.containsKey(gradeCode)) {
                            JSONObject newObj = new JSONObject();
                            String fullClassName = String.format("%s%s", MkConfig.GradeMap.get(gradeCode), className);
                            newObj.put("classId", (Object)classId);
                            newObj.put("className", (Object)fullClassName);
                            newObj.put("gradeCode", (Object)gradeCode);
                            className = fullClassName;
                            classArr.add(newObj.toJSONString());
                        }
                        if ((existObj = (Map)allTaskClassList.stream().filter(c -> ((String)c.get("classId")).equals(classId)).findFirst().orElse(null)) != null) continue;
                        classMap.put("classId", classId);
                        classMap.put("className", className);
                        classMap.put("gradeCode", gradeCode);
                        allTaskClassList.add(classMap);
                    }
                    for (j = 0; j < mkTaskInfo.paperList.size(); ++j) {
                        JSONObject paperObj = JSONObject.parseObject(mkTaskInfo.paperList.get(j));
                        JSONObject newObj = new JSONObject();
                        newObj.put("paperId", (Object)paperObj.getString("paperId"));
                        newObj.put("paperName", (Object)paperObj.getString("paperName"));
                        paperArr.add(newObj.toJSONString());
                    }
                    mkTaskInfo.classList = classArr;
                    mkTaskInfo.paperList = paperArr;
                    mkTaskInfos.add(mkTaskInfo);
                }
                boolean syncResult = this.syncTaskToLocal(userId, mkTaskInfos);
                if (!syncResult) {
                    result.setFailBusinessError("任务同步失败，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
                }
                result = this.getLocalTaskList(mkTaskParams, userId);
                MkTaskServiceImpl.classListSort(allTaskClassList);
                result.getData().put("tasksClassList", allTaskClassList);
            }
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl：getSerTaskList Error,code={},message={}", -1, e.getMessage(), e);
            result.setFailSystemError("获取服务端任务异常，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
        }
        return result;
    }

    @Override
    public JsonResult<Map<String, Object>> getLocalTaskList(MkTaskParams mkTaskParams, String userId) {
        JsonResult<Map<String, Object>> jsonResult = new JsonResult<Map<String, Object>>();
        try {
            List<Map<String, Object>> list = this.examInfoDao.mkListTask(mkTaskParams, userId);
            ArrayList<MkTaskInfo> mkTaskInfos = new ArrayList<MkTaskInfo>();
            HashMap<String, Object> result = new HashMap<String, Object>();
            if (list.size() > 0) {
                for (Map<String, Object> map : list) {
                    MkTaskInfo mkTaskInfo = new MkTaskInfo();
                    String status = map.get("Status").toString();
                    mkTaskInfo.taskState = status.equals(Constants.TaskStatus.EXAMING.toString()) || status.equals(Constants.TaskStatus.EXAMED.toString()) ? "3" : status;
                    mkTaskInfo.paperCount = map.get("PaperNum").toString();
                    mkTaskInfo.taskId = map.get("TaskId").toString();
                    mkTaskInfo.taskName = map.get("TaskName").toString();
                    mkTaskInfo.taskType = Integer.parseInt(map.get("Type").toString()) == 0 ? 1 : Integer.parseInt(map.get("Type").toString());
                    mkTaskInfo.createTime = map.get("CreateDate").toString();
                    mkTaskInfo.startTime = map.get("BeginDate").toString();
                    mkTaskInfo.endTime = map.get("EndDate").toString();
                    mkTaskInfo.totalStuCount = map.get("ExamineeCount").toString();
                    mkTaskInfo.clientMac = map.get("Mac").toString();
                    mkTaskInfo.classList = JSON.parseArray(map.get("ClassList").toString(), String.class);
                    mkTaskInfo.paperList = JSON.parseArray(map.get("PaperList").toString(), String.class);
                    mkTaskInfo.monitorTeachers = JSON.parseArray(map.get("TeacherList").toString(), String.class);
                    mkTaskInfo.taskTypeDesc = map.get("VenueName").toString();
                    mkTaskInfo.paperTemplateCode = map.get("Memo").toString();
                    mkTaskInfo.usageType = map.get("UsageType").toString();
                    mkTaskInfo.phaseCode = map.get("PhaseCode") != null ? map.get("PhaseCode").toString() : "04";
                    mkTaskInfo.rootId = map.get("PlanID").toString();
                    mkTaskInfo.sourcePlanType = map.get("Type").toString().equals("0") ? 1 : Integer.parseInt(map.get("Type").toString());
                    mkTaskInfo.localDefect = false;
                    if (MkConfig.isOverdue) {
                        mkTaskInfo.taskPaperAuthStatus = false;
                    } else if (MkConfig.expiredAccessState) {
                        boolean isPlanTypeValid;
                        boolean bl = isPlanTypeValid = mkTaskInfo.sourcePlanType == Constants.MkSourcePlanType.PLAN || mkTaskInfo.sourcePlanType == Constants.MkSourcePlanType.CITY || mkTaskInfo.sourcePlanType == Constants.MkSourcePlanType.CENTER;
                        mkTaskInfo.taskPaperAuthStatus = MkConfig.authApplyFor.equals(AuthApplyType.LIMIT_DELAY.getType()) ? isPlanTypeValid : (MkConfig.ClientAuthType.equals("activationCode") ? MkConfig.authApplyFor.equals(AuthApplyType.SALES.getType()) || MkConfig.authApplyFor.equals(AuthApplyType.OTHER_APPLY.getType()) || isPlanTypeValid : true);
                    } else {
                        mkTaskInfo.taskPaperAuthStatus = true;
                    }
                    mkTaskInfo.taskAuth = StringUtil.isNullOrEmpty(mkTaskInfo.clientMac) || MkConfig.LocalMacMap.containsKey(mkTaskInfo.clientMac);
                    String iconPath = Constants.ResourceContants.RESOURCE_EXAMTYPEICON;
                    if (mkTaskInfo.usageType.equals("1")) {
                        mkTaskInfo.pinCodeIconPath = "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAABgAAAASCAYAAAE26y4IAAAAAXNSR0IArs4c6QAAAERlWElmTU0AKgAAAAgAAYdpAAQAAAABAAAAGgAAAAAAA6ABAAMAAAABAAEAAKACAAQAAAABAAAAGKADAAQAAAABAAAAEgAAAACohW0MAAAC8klEQVQ4EY1UTUgVURT+7rx5PiuUVFA0NVLLwkoKIeuFSrSLglpl2CIIciOWC1dKOxMXURQYCEZQSQQuXGRQhJFPTIjSfkQJtTJNS/OH/Hk/cztnxnFm9A164HL/vvOdc8895wiwVAYlTwovHpap2LFd0LZapg/9kZKHMCEQYhx8klcfMm54w8qT84AOG6r18h4vByRO5jIRM6/I3U4Nw9MST3t1JdK4GnwMiVIToM8+b4YweR0XtFml6vkmMfDbunbXuBfQLNjKak9deFo3PlTjdRpfBzUOmESxe9raJzG1AHz/C7wblegekbj+3LJU7leg2smStgFnmsKIjwWykwTe/5QIVDogZIEDvCLF2QIc3FivwAcCJ8eJ1cAxxAg5fROC4R5CppqKUWeBFtyKuaBW+7Uf5X6n2agKQGkWglD4IWul5pn1UMcdfaUDXduuoX8CmFk0otU1bH2+qehQGJyUaH4bwd4UgY9jElt9gH+XkUZRFRK2AKoH+DIu0dStIYdCmxZvQo3ZYaGIwnrjlAd5aQKPyjy6khNOhBzb5Djr+GxzBBNzUs/qXzRfK7Zx0p8JtSo01VmhJtqVLHVrxXnUEFAyBNeXGg73VhUriecOKg5rFnzzK/a4tU/DzdfadFhV8ym7Q2PdlWrqRh5t3oSBZEOFt8PjKqdcNPKOrxKNa2puYl7iXxDIot+xy5VjCk7sdp7pnMTtmqMlOQI+VcELajHzyxIXCxREqFBeDXKSScxQWV4qVOAh3sPpTnK7cdsX2o+B2SWg7bOGiiIFY3PA5ScRdFF9876OUieWWtzsIjA4Cdx541IKROn6gvZ+iSOZ1CAocTkHl0LA/R4ND2gcz1JQf9oDjXgFuejjZ7iI6wvOHxJYoLbOhCzssennvhQghgw3dmlo+2Q0Yhd+eHC0Npc8OFCQud6LXKrRvFSB5Qj0kU8Vtd+25+a1M0FETW2ug8CIbDFY9SYWaqAHl2zYyNxcNc/1Dio7EOOtRoMY/Q9K9TT275Y7wQAAAABJRU5ErkJggg==";
                    }
                    mkTaskInfo.taskIconnPath = String.format("data:image/png;base64,%s", com.iflytek.utp.commons.util.FileUtils.GetImgStr(String.format("%s/%s.png", iconPath, mkTaskInfo.taskType)));
                    TaskDetailParams taskDetailParams = new TaskDetailParams();
                    taskDetailParams.setBatchNum(1);
                    taskDetailParams.setTaskId(mkTaskInfo.taskId);
                    File file = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, mkTaskInfo.taskId, "Task.db3").toFile();
                    int completeStuCount = 0;
                    if (file.exists() && file.isFile()) {
                        completeStuCount = this.examineeDao.getSuccCount(taskDetailParams);
                    } else if (mkTaskInfo.taskState.equals("23") || mkTaskInfo.taskState.equals("3") || mkTaskInfo.taskState.equals("300")) {
                        mkTaskInfo.localDefect = true;
                    }
                    mkTaskInfo.completeStuCount = String.valueOf(completeStuCount);
                    mkTaskInfos.add(mkTaskInfo);
                }
                ArrayList<String> taskIds = new ArrayList<String>();
                for (MkTaskInfo taskInfo : mkTaskInfos) {
                    String taskId = taskInfo.getTaskId();
                    if (taskId == null || taskInfo.taskPaperAuthStatus) continue;
                    taskIds.add(taskId);
                }
                if (!taskIds.isEmpty()) {
                    HashMap hashMap = Maps.newHashMap();
                    hashMap.put("taskIds", taskIds);
                    String strParam = JSONObject.toJSONString(hashMap);
                    JsonResult<String> taskPaperAuthResult = MkConfig.ApiRequestUtil.PostForm("/jk/ems/testtask/listTaskPaperAuth", MkConfig.Token, strParam, 1);
                    Integer taskResultCode = taskPaperAuthResult.getCode();
                    if (!taskResultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                        LOGGER.error("MkSerTaskServiceImpl：getLocalTaskList Error,code={},message={}", (Object)taskResultCode, (Object)taskPaperAuthResult.getMessage());
                        JSONObject resultObj = JSONObject.parseObject(taskPaperAuthResult.getMessage());
                        if (resultObj.get("ErrorCode").equals("SHD-0112")) {
                            jsonResult.setFailLoginError("登录已经过期");
                        } else if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                            jsonResult.setFailBusinessError("获取服务端任务异常，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
                        } else {
                            jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                        }
                    } else {
                        ExamTaskAuthDTO[] examTaskAuthDTOList = null;
                        if (taskPaperAuthResult.getData() != null) {
                            ObjectMapper mapper = new ObjectMapper();
                            examTaskAuthDTOList = mapper.readValue(taskPaperAuthResult.getData(), ExamTaskAuthDTO[].class);
                        }
                        for (ExamTaskAuthDTO examTaskAuthDTO : examTaskAuthDTOList) {
                            for (MkTaskInfo mkTaskInfo : mkTaskInfos) {
                                if (!mkTaskInfo.taskId.equals(examTaskAuthDTO.taskId)) continue;
                                mkTaskInfo.taskPaperAuthType = examTaskAuthDTO.taskStatus;
                                List<ExamTaskPaperAuthDTO> tempPaperAuth = new ArrayList<ExamTaskPaperAuthDTO>();
                                if (examTaskAuthDTO.taskStatus == 2) {
                                    tempPaperAuth = examTaskAuthDTO.paperList.stream().filter(p -> p.getPaperStatus() == 2).collect(Collectors.toList());
                                } else if (examTaskAuthDTO.taskStatus == 3) {
                                    tempPaperAuth = examTaskAuthDTO.paperList.stream().filter(p -> p.getPaperStatus() == 3).collect(Collectors.toList());
                                }
                                mkTaskInfo.taskPaperAuthInfo = tempPaperAuth;
                                if (examTaskAuthDTO.taskStatus != 1) continue;
                                mkTaskInfo.taskPaperAuthStatus = true;
                            }
                        }
                    }
                }
                result.put("list", mkTaskInfos);
                result.put("total", list.get(0).get("ItemCount"));
                result.put("pages", Integer.parseInt(list.get(0).get("ItemCount").toString()) / mkTaskParams.pageSize + (Integer.parseInt(list.get(0).get("ItemCount").toString()) % mkTaskParams.pageSize == 0 ? 0 : 1));
                result.put("pageNum", mkTaskParams.pageNum);
                result.put("pageSize", mkTaskParams.pageSize);
            } else {
                result.put("list", mkTaskInfos);
                result.put("total", 0);
                result.put("pages", 0);
                result.put("pageNum", 0);
            }
            jsonResult.setSuccess(result);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl：getLocalTaskList Error,code={},message={}", -1, e.getMessage(), e);
            jsonResult.setFailSystemError("获取本地任务异常，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
        }
        return jsonResult;
    }

    @Override
    public JsonResult<MkTaskDetail> getSerTaskDetail(String taskId) {
        JsonResult<MkTaskDetail> jsonResult = new JsonResult<MkTaskDetail>();
        try {
            HashMap<String, String> param = Maps.newHashMap();
            param.put("taskId", taskId);
            String strParam = JSONObject.toJSONString(param);
            JsonResult<String> taskDetail = MkConfig.ApiRequestUtil.PostForm("/jk/ems/testtask/getTestTaskDetailClient", MkConfig.Token, strParam, 1);
            Integer taskResultCode = taskDetail.getCode();
            if (!taskResultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkSerTaskServiceImpl:getSerTaskDetail Error,code={},massage={}", (Object)taskResultCode, (Object)taskDetail.getMessage());
                JSONObject resultObj = JSONObject.parseObject(taskDetail.getMessage());
                if (resultObj.get("ErrorCode").equals("SHD-0112")) {
                    jsonResult.setFailLoginError("登录已经过期");
                } else if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    jsonResult.setFailBusinessError("获取任务详情失败，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
                } else {
                    jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
                return jsonResult;
            }
            MkTaskDetail mkTaskDetail = JSONObject.parseObject(taskDetail.getData(), MkTaskDetail.class);
            if (mkTaskDetail.sourcePlanType != Constants.MkSourcePlanType.TASK) {
                if (mkTaskDetail.examEnd.booleanValue()) {
                    jsonResult.setFailBusinessError("本任务已结束，无法下载。");
                    return jsonResult;
                }
                String curTime = this.getServerTime();
                int flag = curTime.compareTo(mkTaskDetail.endTime);
                if (flag > 0) {
                    jsonResult.setFailBusinessError("本任务已结束，无法下载。");
                    return jsonResult;
                }
                if (mkTaskDetail.taskState.equals("0")) {
                    jsonResult.setFailBusinessError("本任务未接收，无法下载。");
                    return jsonResult;
                }
            }
            if (mkTaskDetail.taskState.equals("1")) {
                jsonResult.setFailBusinessError("本任务未下发，已无法下载，请先到教考平台完成下发，点击确定后刷新页面。");
                return jsonResult;
            }
            if (!StringUtil.isNullOrEmpty(mkTaskDetail.clientMac) && !MkConfig.LocalMacMap.containsKey(mkTaskDetail.clientMac)) {
                jsonResult.setFailBusinessError("该任务已在其他机房下载，无法重复下载，请联系工作人员处理。");
                return jsonResult;
            }
            jsonResult.setSuccess(mkTaskDetail);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:getSerTaskDetail Error,massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailBusinessError("获取任务详情失败，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
        }
        return jsonResult;
    }

    @Override
    public JsonResult<MkTaskDetail> getSerTaskDetailForStart(String taskId) {
        JsonResult<MkTaskDetail> jsonResult = new JsonResult<MkTaskDetail>();
        try {
            HashMap<String, String> param = Maps.newHashMap();
            param.put("taskId", taskId);
            String strParam = JSONObject.toJSONString(param);
            JsonResult<String> taskDetail = MkConfig.ApiRequestUtil.PostForm("/jk/ems/testtask/getTestTaskDetailClient", MkConfig.Token, strParam, 1);
            Integer taskResultCode = taskDetail.getCode();
            if (!taskResultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkSerTaskServiceImpl:getSerTaskDetailForStart Error,code={},massage={}", (Object)taskResultCode, (Object)taskDetail.getMessage());
                JSONObject resultObj = JSONObject.parseObject(taskDetail.getMessage());
                if (resultObj.get("ErrorCode").equals("SHD-0112")) {
                    jsonResult.setFailLoginError("登录已经过期");
                } else if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    jsonResult.setFailBusinessError("获取任务详情失败，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
                } else {
                    jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
                return jsonResult;
            }
            MkTaskDetail mkTaskDetail = JSONObject.parseObject(taskDetail.getData(), MkTaskDetail.class);
            jsonResult.setSuccess(mkTaskDetail);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:getSerTaskDetailForStart Error,massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailBusinessError("获取任务详情失败，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
        }
        return jsonResult;
    }

    @Override
    public JsonResult<MkTaskDetail> getSerTaskDetailForUpload(String taskId) {
        JsonResult<MkTaskDetail> jsonResult = new JsonResult<MkTaskDetail>();
        try {
            HashMap<String, String> param = Maps.newHashMap();
            param.put("taskId", taskId);
            String strParam = JSONObject.toJSONString(param);
            JsonResult<String> taskDetail = MkConfig.ApiRequestUtil.PostForm("/jk/ems/testtask/getTestTaskDetailClient", MkConfig.Token, strParam, 1);
            Integer taskResultCode = taskDetail.getCode();
            if (!taskResultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkSerTaskServiceImpl:getSerTaskDetailForUpload Error,code={},massage={}", (Object)taskResultCode, (Object)taskDetail.getMessage());
                JSONObject resultObj = JSONObject.parseObject(taskDetail.getMessage());
                if (resultObj.get("ErrorCode").equals("SHD-0112")) {
                    jsonResult.setFailLoginError("登录已经过期");
                } else if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    jsonResult.setFailBusinessError("获取服务端任务异常，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
                } else {
                    jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
                return jsonResult;
            }
            MkTaskDetail mkTaskDetail = JSONObject.parseObject(taskDetail.getData(), MkTaskDetail.class);
            if (!mkTaskDetail.clientMac.isEmpty() && !MkConfig.LocalMacMap.containsKey(mkTaskDetail.clientMac)) {
                jsonResult.setFailBusinessError("任务已在其他机房" + (MkConfig.periodType.equals("1") ? "测试" : "考试") + "，本机房数据不能上传，请联系工作人员处理。");
                return jsonResult;
            }
            if (mkTaskDetail.sourcePlanType != Constants.MkSourcePlanType.TASK) {
                if (mkTaskDetail.taskState.equals("99") || mkTaskDetail.taskState.equals("100")) {
                    jsonResult.setFailBusinessError("任务已弃考或删除！");
                    return jsonResult;
                }
                JsonResult<String> isUpoadResult = MkConfig.ApiRequestUtil.PostForm("/jk/ems/testtask/checkTestTaskUpload", MkConfig.Token, strParam, 1);
                Integer isUpoadResultCode = isUpoadResult.getCode();
                if (!isUpoadResultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                    LOGGER.error("MkSerTaskServiceImpl:getSerTaskDetail Error,code={},massage={}", (Object)isUpoadResultCode, (Object)isUpoadResult.getMessage());
                    JSONObject resultObj = JSONObject.parseObject(isUpoadResult.getMessage());
                    if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                        jsonResult.setFailBusinessError("获取服务端任务异常，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
                    } else {
                        jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                    }
                    return jsonResult;
                }
                boolean isUploadAlow = Boolean.parseBoolean(isUpoadResult.getData());
                if (!isUploadAlow) {
                    jsonResult.setFailBusinessError("该计划已经结束，请教研员在平台点击允许上传。");
                    return jsonResult;
                }
            }
            if (mkTaskDetail.taskState.equals("4") || mkTaskDetail.taskState.equals("5")) {
                jsonResult.setFailBusinessError("任务已经在评测中或已经完成！");
                return jsonResult;
            }
            jsonResult.setSuccess(mkTaskDetail);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:getSerTaskDetailForUpload Error,massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailBusinessError("获取任务详情失败，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
        }
        return jsonResult;
    }

    @Override
    public JsonResult<Boolean> bindTaskMac(String taskId, String mac) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        HashMap<String, String> param = Maps.newHashMap();
        param.put("taskId", taskId);
        param.put("mac", mac);
        String strParam = JSONObject.toJSONString(param);
        JsonResult<String> bindResult = MkConfig.ApiRequestUtil.PostForm("/jk/ems/testtask/saveBindMac", MkConfig.Token, strParam, 1);
        Integer bindResultCode = bindResult.getCode();
        if (!bindResultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
            LOGGER.error("MkSerTaskServiceImpl:bindTaskMac Error,code={},massage={}", (Object)bindResultCode, (Object)bindResult.getMessage());
            JSONObject resultObj = JSONObject.parseObject(bindResult.getMessage());
            jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
        } else {
            jsonResult.setSuccess(true);
        }
        return jsonResult;
    }

    @Override
    public JsonResult<List<MKPaperGroup>> getTaskPaper(String taskId, Integer usageType) {
        JsonResult<List<MKPaperGroup>> jsonPaperListResult = new JsonResult<List<MKPaperGroup>>();
        try {
            HashMap<String, String> param = Maps.newHashMap();
            param.put("taskId", taskId);
            String strParam = JSONObject.toJSONString(param);
            JsonResult<String> paperListResult = MkConfig.ApiRequestUtil.PostForm("/jk/ems/testtask/getPaperInfoForTaskClientV2", MkConfig.Token, strParam, 1);
            Integer paperListResultCode = paperListResult.getCode();
            if (!paperListResultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkSerTaskServiceImpl:getTaskPaper Error,code={},massage={}", (Object)paperListResultCode, (Object)paperListResult.getMessage());
                JSONObject resultObj = JSONObject.parseObject(paperListResult.getMessage());
                if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    jsonPaperListResult.setFailBusinessError("获取任务试卷失败，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
                } else {
                    jsonPaperListResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
            } else {
                ArrayList<MKPaperGroup> mkPaperInfos = new ArrayList<MKPaperGroup>();
                JSONArray paperList = JSONArray.parseArray(paperListResult.getData());
                if (Constants.MkUsageType.DONGLE.equals(usageType)) {
                    MKPaperGroup group = new MKPaperGroup();
                    group.setPinCode("");
                    group.setPaperList(new ArrayList<MkPaperInfo>());
                    for (int i = 0; i < paperList.size(); ++i) {
                        MkPaperInfo mkPaperInfo = JSONObject.parseObject(paperList.getString(i), MkPaperInfo.class);
                        group.getPaperList().add(mkPaperInfo);
                    }
                    mkPaperInfos.add(group);
                } else {
                    for (int i = 0; i < paperList.size(); ++i) {
                        MKPaperGroup mkPaperInfo = JSONObject.parseObject(paperList.getString(i), MKPaperGroup.class);
                        mkPaperInfos.add(mkPaperInfo);
                    }
                }
                jsonPaperListResult.setSuccess(mkPaperInfos);
            }
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:getTaskPaper Error,massage={}", (Object)e.getMessage(), (Object)e);
            jsonPaperListResult.setFailBusinessError("获取任务试卷失败，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
        }
        return jsonPaperListResult;
    }

    @Override
    public JsonResult<Map<String, String>> dealTaskPapers(List<MkPaperInfo> mkPapers, String taskId) {
        LOGGER.info("开始下载处理试卷包，试卷数量：{} ,taskID：{}", (Object)mkPapers.size(), (Object)taskId);
        JsonResult<Map<String, String>> jsonResult = new JsonResult<Map<String, String>>();
        ArrayList<ExamInfoPaper> listInsertExamPaper = new ArrayList<ExamInfoPaper>();
        ArrayList<ExamInfoPaper> listUpdateExamPaper = new ArrayList<ExamInfoPaper>();
        try {
            HashMap<String, String> firstPaperInfoMap = new HashMap<String, String>();
            for (MkPaperInfo mkPaperInfo : mkPapers) {
                if (this.handleSinglePaper(mkPaperInfo, listInsertExamPaper, listUpdateExamPaper, firstPaperInfoMap, jsonResult)) continue;
                return jsonResult;
            }
            boolean insertResult = this.insertOrUpDateLocalPaper(listInsertExamPaper, listUpdateExamPaper);
            if (!insertResult) {
                LOGGER.error("MkSerTaskServiceImpl:dealTaskPapers Error,massage=新增本地试卷失败！");
                jsonResult.setFailBusinessError("任务下载失败，请尝试重新下载；若仍无法解决，请联系服务人员处理。");
                return jsonResult;
            }
            jsonResult.setSuccess(firstPaperInfoMap);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:dealTaskPapers Error,massage={}", (Object)e.getMessage());
            jsonResult.setFailBusinessError("任务下载失败，请尝试重新下载；若仍无法解决，请联系服务人员处理。");
        }
        return jsonResult;
    }

    @Override
    public JsonResult<Boolean> dealFlowPackage(String paperTemplateCode, String firstPaperId, String firstPersonalPaperType, String taskId, String paperMode2) {
        LOGGER.info("开始下载处理考试资源包，taskID：{}", (Object)taskId);
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        try {
            JsonResult<String> templateResult;
            String strParam;
            HashMap<String, Object> param = Maps.newHashMap();
            param.put("clientType", Constants.getClientType());
            boolean systemTemplateSign = true;
            if ("0".equals(firstPersonalPaperType)) {
                param.put("code", paperTemplateCode);
                strParam = JSONObject.toJSONString(param);
                templateResult = MkConfig.ApiRequestUtil.PostForm("/jk/ems/v1/paperTemplate/findByCode", MkConfig.Token, strParam, 1);
            } else {
                systemTemplateSign = false;
                param.put("resId", firstPaperId);
                strParam = JSONObject.toJSONString(param);
                templateResult = MkConfig.ApiRequestUtil.PostForm("/jk/ems/v1/paperTemplate/findTemplateByResId", MkConfig.Token, strParam, 1);
            }
            Integer templateResultCode = templateResult.getCode();
            if (!templateResultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkSerTaskServiceImpl:findByCode Error,code={},massage={}", (Object)templateResultCode, (Object)templateResult.getMessage());
                try {
                    JSONObject resultObj = JSONObject.parseObject(templateResult.getMessage());
                    if (resultObj != null && "QM-1000".equals(resultObj.get("ErrorCode"))) {
                        jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                    } else {
                        jsonResult.setFailBusinessError("获取试卷模版失败，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
                    }
                }
                catch (Exception ignore) {
                    jsonResult.setFailBusinessError("获取试卷模版失败，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
                }
                return jsonResult;
            }
            AiResTemplateInfo aiResTemplateInfo = JSONObject.parseObject(templateResult.getData(), AiResTemplateInfo.class);
            LinkedHashMap<String, String> serialNumMap = new LinkedHashMap();
            if (!Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
                JSONArray examSections = aiResTemplateInfo.getSections();
                serialNumMap = this.getSerialNumMap(examSections);
            }
            String templateId = aiResTemplateInfo.getId();
            if (!systemTemplateSign) {
                templateId = templateId + "custom";
            } else if (paperMode2.equals("13002")) {
                templateId = templateId + "listen";
            } else if (paperMode2.equals("13003")) {
                templateId = templateId + "oral";
            }
            String templateVersionMd5 = "";
            if (ObjectUtil.isNotEmpty(aiResTemplateInfo.getPaperFlow())) {
                String paperFlowObj = aiResTemplateInfo.getPaperFlow();
                JSONObject flow = JSONObject.parseObject(paperFlowObj);
                templateVersionMd5 = flow.getString("zipMD5");
            }
            ExamInfoPaper localTemplateInfo = this.examInfoDao.getTemplateForId(templateId);
            boolean needUpdate = true;
            boolean isInsert = true;
            String templateCreateData = "";
            if (localTemplateInfo != null) {
                needUpdate = this.getLocalPaperState(templateVersionMd5, localTemplateInfo);
                isInsert = false;
                templateCreateData = localTemplateInfo.getCreateDate();
            }
            if (!systemTemplateSign) {
                needUpdate = true;
            }
            if (!needUpdate) {
                LOGGER.info("模版包{}，本地已经存在，启用本地缓存flow。", (Object)paperTemplateCode);
                boolean result = this.handleTemplate(templateId, taskId, localTemplateInfo.getSalt(), serialNumMap, paperMode2);
                if (!result) {
                    LOGGER.error("MkSerTaskServiceImpl:dealFlowPackage Error,massage=处理考试资源包失败！");
                    jsonResult.setFailBusinessError("任务下载失败，请尝试重新下载；若仍无法解决，请联系服务人员处理。");
                    return jsonResult;
                }
                this.downloadAssessmentTestCss(aiResTemplateInfo, taskId);
                jsonResult.setSuccess(true);
                return jsonResult;
            }
            String upkName = "MockExam.upk";
            String schemaName = "paper.schema";
            String baseUrl = aiResTemplateInfo.getBaseUrl();
            String baseSign = aiResTemplateInfo.getBaseSign();
            String paperFlowJK = aiResTemplateInfo.getPaperFlowJK();
            String materials = aiResTemplateInfo.getMaterials();
            JSONObject flowJk = JSONObject.parseObject(paperFlowJK);
            String templateSavePath = Constants.ResourceContants.RESOURCE_PAPERLIST + File.separator + templateId + File.separator;
            String upkUrl = flowJk.getString("upkPath");
            String materialsUrl = String.format("%s%s%s", baseUrl, materials, baseSign);
            String method = "/jk/resmake/paperTemplate/converter2Schema";
            if (!Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
                method = "/jk/resmake/paperTemplate/converter2AssessmentTest";
                upkName = "MockExamQTI2.upk";
                schemaName = "assessmentTest.xml";
                JSONObject flowGCH = JSONObject.parseObject(aiResTemplateInfo.getPaperFlowGCH());
                upkUrl = flowGCH.getString("upkPath");
            }
            upkUrl = String.format("%s%s%s", baseUrl, upkUrl, baseSign);
            LOGGER.info("获取模版schema文件，templateCode：{}, schemaName: {}", (Object)paperTemplateCode, (Object)schemaName);
            HashMap<String, String> paperConvertParam = Maps.newHashMap();
            paperConvertParam.put("templateCode", paperTemplateCode);
            paperConvertParam.put("paperId", firstPaperId);
            String paperConvertStrParam = JSONObject.toJSONString(paperConvertParam);
            JsonResult<String> paperConvertResult = MkConfig.ApiRequestUtil.PostForm(method, MkConfig.Token, paperConvertStrParam, 1);
            Integer paperConvertResultCode = paperConvertResult.getCode();
            if (!paperConvertResultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkSerTaskServiceImpl:converter2Schema Error,code={},massage={}", (Object)paperConvertResultCode, (Object)paperConvertResult.getMessage());
                try {
                    JSONObject resultObj = JSONObject.parseObject(paperConvertResult.getMessage());
                    if (resultObj != null && "QM-1000".equals(resultObj.get("ErrorCode"))) {
                        jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                    } else {
                        jsonResult.setFailBusinessError("获取试卷模版失败，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
                    }
                }
                catch (Exception ignore) {
                    jsonResult.setFailBusinessError("获取试卷模版失败，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
                }
                return jsonResult;
            }
            String saveTempPath = Constants.ResourceContants.RESOURCE_KDXF + File.separator + "downloadTempPath" + File.separator + "ExamPackage" + File.separator + System.currentTimeMillis() + File.separator;
            String tempMaterialsPath = saveTempPath + "PaperStructure.zip";
            String tempSchemaPath = saveTempPath + schemaName;
            String tempUpkPath = saveTempPath + "support" + File.separator + upkName;
            long materialsStart = System.currentTimeMillis();
            HttpUtil.httpGet(materialsUrl, tempMaterialsPath);
            LOGGER.info("[耗时统计] dealFlowPackage 下载materials(PaperStructure.zip) 耗时={}ms", (Object)(System.currentTimeMillis() - materialsStart));
            long materialsDeCompressStart = System.currentTimeMillis();
            if (!Zip4jUtils.deCompress(tempMaterialsPath, saveTempPath, "")) {
                LOGGER.error("MkSerTaskServiceImpl:dealFlowPackage Error, massage={}", (Object)"materials不完整或解压失败！");
                jsonResult.setFailBusinessError("任务下载失败，请重新下载；若仍无法解决，请联系服务人员处理。");
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(saveTempPath);
                return jsonResult;
            }
            LOGGER.info("[耗时统计] dealFlowPackage 解压materials 耗时={}ms", (Object)(System.currentTimeMillis() - materialsDeCompressStart));
            com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(tempMaterialsPath);
            String schemaContent = paperConvertResult.getData();
            if (StringUtils.isNullOrEmpty(schemaContent).booleanValue()) {
                LOGGER.error("MkSerTaskServiceImpl:dealFlowPackage paperConvert Error, massage={}", (Object)"转换后的paperSchema文件是空的！");
                jsonResult.setFailBusinessError("任务下载失败，请重新下载；若仍无法解决，请联系服务人员处理。");
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(saveTempPath);
                return jsonResult;
            }
            schemaContent = this.getSchemaContent(schemaContent, paperMode2);
            com.iflytek.utp.commons.util.FileUtils.writeStringToFile(new File(tempSchemaPath), schemaContent, StandardCharsets.UTF_8);
            long upkStart = System.currentTimeMillis();
            HttpUtil.httpGet(upkUrl, tempUpkPath);
            LOGGER.info("[耗时统计] dealFlowPackage 下载upk 耗时={}ms", (Object)(System.currentTimeMillis() - upkStart));
            if (com.iflytek.utp.commons.util.FileUtils.exist(templateSavePath)) {
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(templateSavePath);
            }
            String flowZipPath = templateSavePath + "paperflow.zip";
            String templateIdMd5 = MD5Helper.getMD5(templateId);
            String randomSalt = templateIdMd5.length() > 6 ? templateIdMd5.substring(0, 6) : templateIdMd5;
            String curPaperPwd = KernelUtil.encryptSecretKey(templateId, randomSalt);
            long flowCompressStart = System.currentTimeMillis();
            if (!KernelUtil.compress(saveTempPath + "*", flowZipPath, curPaperPwd, "7z").booleanValue()) {
                LOGGER.error("MkSerTaskServiceImpl:dealFlowPackage compress_PaperFlow Error, massage={}", (Object)"压缩paperFlow.zip失败！");
                jsonResult.setFailBusinessError("任务下载失败，请重新下载；若仍无法解决，请联系服务人员处理。");
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(saveTempPath);
                return jsonResult;
            }
            LOGGER.info("[耗时统计] dealFlowPackage 压缩paperflow.zip 耗时={}ms", (Object)(System.currentTimeMillis() - flowCompressStart));
            File templateFile = new File(flowZipPath);
            Date templateModifiedDate = new Date(templateFile.lastModified());
            String templateModifiedStr = DateUtils.getStringDate(templateModifiedDate, "yyy-MM-dd HH:mm:ss");
            ExamInfoPaper examInfoPaper = new ExamInfoPaper();
            examInfoPaper.setPaperId(templateId);
            examInfoPaper.setPaperName(aiResTemplateInfo.getName());
            examInfoPaper.setMd5Code(templateVersionMd5);
            examInfoPaper.setTemplateCode(aiResTemplateInfo.getIdentifier());
            examInfoPaper.setPaperCode(templateId);
            examInfoPaper.setSalt(randomSalt);
            examInfoPaper.setSize("");
            examInfoPaper.setFileUrl(templateId + File.separator + "paperflow.zip");
            examInfoPaper.setUpdateDate(templateModifiedStr);
            examInfoPaper.setSerDownloadDate("");
            examInfoPaper.setSerUpdateDate("");
            examInfoPaper.setResType(1);
            if (isInsert) {
                examInfoPaper.setCreateDate(DateUtils.getStringDate(DateTime.now().toDate(), "yyyy-MM-dd HH:mm:ss"));
            } else {
                examInfoPaper.setCreateDate(templateCreateData);
            }
            this.examInfoDao.insertLocalPaper(examInfoPaper, isInsert);
            boolean result = this.handleTemplate(templateId, taskId, randomSalt, serialNumMap, paperMode2);
            if (!result) {
                LOGGER.error("MkSerTaskServiceImpl:dealFlowPackage handleTemplate Error,massage=处理考试资源包失败！");
                jsonResult.setFailBusinessError("任务下载失败，请尝试重新下载；若仍无法解决，请联系服务人员处理。");
                return jsonResult;
            }
            this.downloadAssessmentTestCss(aiResTemplateInfo, taskId);
            jsonResult.setSuccess(true);
            LOGGER.info("下载考试资源包完毕。");
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:dealFlowPackage Error,massage={}", (Object)e.getMessage());
            jsonResult.setFailBusinessError("任务下载失败，请尝试重新下载；若仍无法解决，请联系服务人员处理。");
        }
        return jsonResult;
    }

    @Override
    public JsonResult<Boolean> setTaskStateExaminee(String taskId) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        try {
            HashMap<String, String> param = Maps.newHashMap();
            param.put("taskId", taskId);
            String strParam = JSONObject.toJSONString(param);
            JsonResult<String> result = MkConfig.ApiRequestUtil.PostForm("/jk/ems/exam/updateTaskExaminees", MkConfig.Token, strParam, 1);
            Integer resultCode = result.getCode();
            if (!resultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkSerTaskServiceImpl:setTaskStateExaminee Error,code={},massage={}", (Object)resultCode, (Object)result.getMessage());
                JSONObject resultObj = JSONObject.parseObject(result.getMessage());
                if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    jsonResult.setFailBusinessError("任务下载失败，请尝试重新下载；若仍无法解决，请联系服务人员处理。");
                } else {
                    jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
                return jsonResult;
            }
            jsonResult.setSuccess(true);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:setTaskStateExaminee Error,massage={}", (Object)e.getMessage());
            jsonResult.setFailBusinessError("任务下载失败，请尝试重新下载；若仍无法解决，请联系服务人员处理。。");
        }
        return jsonResult;
    }

    @Override
    public JsonResult<List<MkStudentInfo>> getTaskStudentList(String taskId) {
        JsonResult<List<MkStudentInfo>> jsonResult = new JsonResult<List<MkStudentInfo>>();
        try {
            HashMap<String, String> param = Maps.newHashMap();
            param.put("taskId", taskId);
            String strParam = JSONObject.toJSONString(param);
            JsonResult<String> result = MkConfig.ApiRequestUtil.PostForm("/jk/ems/exam/listTaskStudentsInfo", MkConfig.Token, strParam, 1);
            Integer resultCode = result.getCode();
            if (!resultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkSerTaskServiceImpl:getTaskStudentList Error,code={},massage={}", (Object)resultCode, (Object)result.getMessage());
                JSONObject resultObj = JSONObject.parseObject(result.getMessage());
                if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    jsonResult.setFailBusinessError("任务下载失败，请尝试重新下载；若仍无法解决，请联系服务人员处理。");
                } else {
                    jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
                return jsonResult;
            }
            ArrayList<MkStudentInfo> mkStudentInfos = new ArrayList<MkStudentInfo>();
            JSONArray stuList = JSONArray.parseArray(result.getData());
            for (int i = 0; i < stuList.size(); ++i) {
                MkStudentInfo mkStudentInfo = JSONObject.parseObject(stuList.getString(i), MkStudentInfo.class);
                mkStudentInfos.add(mkStudentInfo);
            }
            jsonResult.setSuccess(mkStudentInfos);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:getTaskStudentList Error,massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailBusinessError("任务下载失败，请尝试重新下载；若仍无法解决，请联系服务人员处理。");
        }
        return jsonResult;
    }

    @Override
    public JsonResult<Boolean> deleteTaskExamineesByTaskId(String taskId) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        try {
            HashMap<String, String> param = Maps.newHashMap();
            param.put("taskId", taskId);
            String strParam = JSONObject.toJSONString(param);
            JsonResult<String> result = MkConfig.ApiRequestUtil.PostForm("/jk/ems/exam/deleteTaskExaminees", MkConfig.Token, strParam, 1);
            Integer resultCode = result.getCode();
            if (!resultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkSerTaskServiceImpl:deleteTaskExamineesByTaskId Error,code={},massage={}", (Object)resultCode, (Object)result.getMessage());
                JSONObject resultObj = JSONObject.parseObject(result.getMessage());
                if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    jsonResult.setFailBusinessError("删除下载记录失败。");
                } else {
                    jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
                return jsonResult;
            }
            jsonResult.setSuccess(true);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:deleteTaskExamineesByTaskId Error,massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailSystemError("删除下载记录异常。");
        }
        return jsonResult;
    }

    @Override
    public JsonResult<Boolean> setTaskStateById(String taskId, int state, int localState, int synFlag) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        try {
            HashMap<String, Object> param = Maps.newHashMap();
            param.put("taskId", taskId);
            param.put("taskState", state);
            if (String.valueOf(state).equals("23") && MkConfig.isOverdue) {
                param.put("synFlag", -1);
            } else {
                param.put("synFlag", synFlag);
            }
            String strParam = JSONObject.toJSONString(param);
            JsonResult<String> result = MkConfig.ApiRequestUtil.PostForm("/jk/ems/testtask/updateTestTaskStateClient", MkConfig.Token, strParam, 1);
            Integer resultCode = result.getCode();
            if (!resultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkSerTaskServiceImpl:setTaskStateById Error,code={},massage={}", (Object)resultCode, (Object)result.getMessage());
                JSONObject resultObj = JSONObject.parseObject(result.getMessage());
                if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    jsonResult.setFailBusinessError("更新" + (MkConfig.periodType.equals("1") ? "测试" : "考试") + "状态失败。");
                } else {
                    jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
                return jsonResult;
            }
            if (String.valueOf(localState).equals("4") && MkConfig.isOverdue) {
                localState = Integer.parseInt("98");
            }
            this.examInfoDao.updateTaskStatus(taskId, localState);
            jsonResult.setSuccess(true);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:setTaskStateById Error,massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailSystemError("更新" + (MkConfig.periodType.equals("1") ? "测试" : "考试") + "状态异常。");
        }
        return jsonResult;
    }

    @Override
    public JsonResult<Boolean> setMonitorExamInfo(MkTaskDetail task, String ownerId) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        try {
            LOGGER.info("开始插入examInfo.db3");
            boolean examInfoResult = this.setExamInfo(task, ownerId);
            if (!examInfoResult) {
                LOGGER.error("MkSerTaskServiceImpl:setMonitorExamInfo Error, massage={}", (Object)"examInfo.db3生成失败");
                jsonResult.setFailBusinessError("任务下载失败，请重新下载；若仍无法解决，请联系服务人员处理。");
                return jsonResult;
            }
            jsonResult.setSuccess(true);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:buildManagerTask Error, massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailBusinessError("任务下载失败，请重新下载；若仍无法解决，请联系服务人员处理。");
            return jsonResult;
        }
        return jsonResult;
    }

    @Override
    public JsonResult<Boolean> setMonitorTask(List<MkStudentInfo> studentList, MkTaskDetail task) {
        LOGGER.info("开始处理模版包解析、taskDb3生成。taskId={} ", (Object)task.taskId);
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        String sourceMkTaskDir = Constants.ResourceContants.RESOURCE_KDXF + File.separator + task.taskId;
        try {
            String clientType;
            SAXReader reader;
            Document document;
            List<Node> confNode;
            Attribute clientTypeAttribute;
            String paperXmlPath = sourceMkTaskDir + File.separator + "Papers" + File.separator + "PaperStructure" + File.separator + "paper.schema";
            String taskDbPath = sourceMkTaskDir + File.separator + "Task.db3";
            String clientTypeStr = "";
            File clienttypeFile = new File(paperXmlPath);
            if (clienttypeFile.exists() && (clientTypeAttribute = ((DefaultElement)(confNode = (document = (reader = new SAXReader()).read(clienttypeFile)).selectNodes("paper")).get(0)).attribute("clientType")) != null && !(clientType = clientTypeAttribute.getValue()).isEmpty()) {
                clientTypeStr = String.format("%s.exe", clientType);
            }
            LOGGER.info("开始插入task.db3");
            boolean taskdbResult = this.setMoKaoTask(task, studentList, taskDbPath, clientTypeStr);
            if (!taskdbResult) {
                LOGGER.error("MkSerTaskServiceImpl:setMonitorTask Error, massage={}", (Object)"task.db3生成失败");
                jsonResult.setFailBusinessError("任务下载失败，请重新下载；若仍无法解决，请联系服务人员处理。");
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(sourceMkTaskDir);
                return jsonResult;
            }
            LOGGER.info("setMonitorTask处理成功");
            jsonResult.setSuccess(true);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:setMonitorTask Error, massage={}", (Object)e.getMessage(), (Object)e);
            com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(sourceMkTaskDir);
            jsonResult.setFailBusinessError("任务下载失败，请重新下载；若仍无法解决，请联系服务人员处理。");
            return jsonResult;
        }
        return jsonResult;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public JsonResult<Boolean> setResourcePaper(List<MKPaperGroup> groupList, String paperPassword, String taskId, Integer usageType) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        String sourceMkTaskDir = Constants.ResourceContants.RESOURCE_KDXF + File.separator + taskId;
        String paperTempFolder = Constants.ResourceContants.RESOURCE_TASKTEMP + File.separator + "mkTaskPaperTemp";
        String paperResFolder = Constants.ResourceContants.RESOURCE_PAPERLIST;
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            for (int i = 0; i < groupList.size(); ++i) {
                MKPaperGroup mkGroup = objectMapper.convertValue((Object)groupList.get(i), MKPaperGroup.class);
                String tempRandomId = UUID.randomUUID().toString();
                PaperGroup paperGroup = new PaperGroup();
                paperGroup.setCode(tempRandomId);
                String groupPassword = mkGroup.getPinCodeSign();
                if (!Constants.MkUsageType.PASSCODE.equals(usageType)) {
                    groupPassword = MD5Helper.getMD5(taskId + "_" + mkGroup.getPinCode());
                }
                paperGroup.setPassword(groupPassword.toLowerCase());
                paperGroup.setBeginTime(mkGroup.getPaperStartTime());
                paperGroup.setEndTime(mkGroup.getPaperEndTime());
                paperGroup.setActiveBeginTime(mkGroup.getPaperStartTime());
                paperGroup.setBatchList("1");
                paperGroup.setName(String.format("试卷组%d", i + 1));
                LOGGER.info("开始插入Resource->PaperGroup");
                boolean setPaperGroupResult = this.paperDao.insertPaperGroup(paperGroup, taskId);
                if (!setPaperGroupResult) {
                    LOGGER.error("MkSerTaskServiceImpl:setResourcePaper Error, massage={}", (Object)"resource.db3=>PaperGroup表插入失败");
                    throw new BusinessError("PaperGroup表插入失败");
                }
                ArrayList<PaperList> paperLists = new ArrayList<PaperList>();
                for (int j = 0; j < mkGroup.getPaperList().size(); ++j) {
                    MkPaperInfo info = objectMapper.convertValue((Object)mkGroup.getPaperList().get(j), MkPaperInfo.class);
                    String srcPaperPath = paperResFolder + File.separator + info.getPaperId() + File.separator + "paperitem.zip";
                    if (!com.iflytek.utp.commons.util.FileUtils.exist(srcPaperPath)) {
                        LOGGER.error("MkSerTaskServiceImpl:setResourcePaper Error, massage={}", (Object)("指定试卷不存在" + info.getPaperCode()));
                        throw new BusinessError("指定试卷不存在");
                    }
                    PaperList paper = new PaperList();
                    paper.setCode(System.currentTimeMillis() / 1000L + String.valueOf(i) + j);
                    paper.setPrimitiveCode(info.getPaperCode());
                    paper.setName(info.getPaperName());
                    paper.setCreateTime(DateUtils.getStringDate(DateTime.now().toDate(), "yyyy-MM-dd HH:mm:ss"));
                    paper.setItemList("");
                    paper.setPaperGroupCode(tempRandomId);
                    paperLists.add(paper);
                }
                boolean insertResult = this.setResourcePaperList(paperLists, taskId);
                if (insertResult) continue;
                LOGGER.error("MkSerTaskServiceImpl:setResourcePaper Error, massage={}", (Object)"resource.db3生成失败");
                throw new BusinessError("resource.db3生成失败");
            }
            HashMap<String, String> configMap = new HashMap<String, String>();
            if (Constants.MkUsageType.PASSCODE.equals(usageType)) {
                configMap.put("VerifyPattern", "0");
            } else {
                configMap.put("VerifyPattern", "1");
            }
            configMap.put("AssginPaperType", "1");
            this.configDao.setConfiguration(configMap, PackagePathUtil.getResourcePath(taskId), this.resourcePassword);
            jsonResult.setSuccess(true);
        }
        catch (Exception ex) {
            LOGGER.error("MkSerTaskServiceImpl:setResourcePaper Error, massage={}", (Object)ex.getMessage(), (Object)ex);
            com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(sourceMkTaskDir);
            jsonResult.setFailBusinessError("任务下载失败，请重新下载；若仍无法解决，请联系服务人员处理。");
        }
        finally {
            com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(paperTempFolder);
        }
        return jsonResult;
    }

    @Override
    public JsonResult<Boolean> getResourcePaper(MkPaperInfo paperInfo, String paperPassword, String taskId, ResourceInfo commResInfo, Boolean commFlag) {
        LOGGER.info("开始设置资源信息：code:{}", (Object)paperInfo.paperCode);
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        String sourceMkTaskDir = Constants.ResourceContants.RESOURCE_KDXF + File.separator + taskId;
        String paperTempFolder = Constants.ResourceContants.RESOURCE_TASKTEMP + File.separator + "mkTaskPaperTemp";
        String paperResFolder = sourceMkTaskDir + File.separator + "TaskResource" + File.separator + "Papers";
        String examDatePaperDir = sourceMkTaskDir + File.separator + "Papers";
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            MkPaperInfo mkPaperInfo = objectMapper.convertValue((Object)paperInfo, MkPaperInfo.class);
            String srcPaperPath = paperResFolder + File.separator + mkPaperInfo.paperCode + ".zip";
            ArrayList<PaperList> paperLists = new ArrayList<PaperList>();
            if (!com.iflytek.utp.commons.util.FileUtils.exist(srcPaperPath)) {
                LOGGER.error("MkSerTaskServiceImpl:getResourcePaper Error, massage={}", (Object)("指定试卷不存在" + mkPaperInfo.paperCode));
                jsonResult.setFailBusinessError("任务下载失败，请重新下载；若仍无法解决，请联系服务人员处理。");
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(sourceMkTaskDir);
                return jsonResult;
            }
            LOGGER.info("开始进行试卷解压：code:{}", (Object)paperInfo.paperCode);
            if (!KernelUtil.decryptBlob(srcPaperPath, paperTempFolder, paperPassword, "", false, false)) {
                LOGGER.error("MkSerTaskServiceImpl:buildManagerTask Error, massage={}", (Object)"试卷包不完整或解压失败");
                jsonResult.setFailBusinessError("任务下载失败，请重新下载；若仍无法解决，请联系服务人员处理。");
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(sourceMkTaskDir);
                return jsonResult;
            }
            PaperList paper = new PaperList();
            Map<String, String> cfg = this.parsePaperConfig(paperTempFolder);
            Map<String, String> resIds = this.parsePaperConfigResIds(paperTempFolder);
            LOGGER.info("开始进行组建paperGroup：code:{}", (Object)paperInfo.paperCode);
            if (cfg.containsKey("papercode")) {
                paper.setCode(cfg.get("papercode"));
            } else {
                paper.setCode("unkownCode");
            }
            ArrayList<ResourceInfo> resourceInfos = new ArrayList<ResourceInfo>();
            List<ResourceInfo> resourceInfoList = this.parseResourcePackage(paperTempFolder, resIds);
            if (commFlag.booleanValue()) {
                String commzip = examDatePaperDir + File.separator + "common.zip";
                commResInfo.setAnswer("");
                byte[] bytes = com.iflytek.utp.commons.util.FileUtils.getBytes(commzip);
                commResInfo.setData(bytes);
                commResInfo.setDuration(30);
                resourceInfos.add(0, commResInfo);
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(commzip);
            }
            resourceInfos.addAll(resourceInfoList);
            resourceInfoList.add(0, commResInfo);
            JSONArray itemArray = new JSONArray();
            for (int j = 0; j < resourceInfoList.size(); ++j) {
                ResourceInfo resourceInfo = objectMapper.convertValue((Object)resourceInfoList.get(j), ResourceInfo.class);
                JSONObject object = new JSONObject();
                object.put("Item", (Object)resourceInfo.getResourceName());
                object.put("ResId", (Object)resourceInfo.getResourceId());
                object.put("Password", (Object)"");
                object.put("Prefix", (Object)"");
                itemArray.add(object);
            }
            paper.setName(mkPaperInfo.paperName);
            paper.setCreateTime(DateUtils.getStringDate(DateTime.now().toDate(), "yyyy-MM-dd HH:mm:ss"));
            paper.setId(1);
            paper.setItemList(itemArray.toString());
            paper.setPaperGroupCode("025bae47-2ef6-4b90-9d2f-6c0753cc56b5");
            paper.setResourceInfos(resourceInfos);
            paperLists.add(paper);
            com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(paperTempFolder);
            boolean insertResult = this.setResourcePaperList(paperLists, taskId);
            if (!insertResult) {
                LOGGER.error("MkSerTaskServiceImpl:setMonitorResource Error, massage={}", (Object)"resource.db3生成失败");
                jsonResult.setFailBusinessError("任务下载失败，请重新下载；若仍无法解决，请联系服务人员处理。");
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(sourceMkTaskDir);
                return jsonResult;
            }
            jsonResult.setSuccess(true);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:getResourcePaper Error, massage={}", (Object)e.getMessage(), (Object)e);
            com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(sourceMkTaskDir);
            jsonResult.setFailBusinessError("任务下载失败，请重新下载；若仍无法解决，请联系服务人员处理。");
            return jsonResult;
        }
        return jsonResult;
    }

    @Override
    public JsonResult<ResourceInfo> setMonitorResource(String taskId) {
        JsonResult<ResourceInfo> jsonResult = new JsonResult<ResourceInfo>();
        String sourceMkTaskDir = Constants.ResourceContants.RESOURCE_KDXF + File.separator + taskId;
        try {
            String tempResRandomId = UUID.randomUUID().toString();
            ResourceInfo tempResourceInfo = new ResourceInfo();
            tempResourceInfo.setResourceName("");
            tempResourceInfo.setResourceId(tempResRandomId);
            PaperGroup paperGroup = new PaperGroup();
            paperGroup.setCode("025bae47-2ef6-4b90-9d2f-6c0753cc56b5");
            paperGroup.setName("模考试卷组");
            paperGroup.setPassword("k4aM8AGK4oJd3yEUz7FZDDQ05dTVw21y+6a1kfrvG6+pe1YvEikezmwBNapv4plX");
            paperGroup.setBeginTime(DateUtils.getStringDate(DateTime.now().toDate(), "yyyy-MM-dd HH:mm:ss"));
            paperGroup.setEndTime(DateUtils.getStringDate(DateTime.now().toDate(), "yyyy-MM-dd HH:mm:ss"));
            paperGroup.setActiveBeginTime(DateUtils.getStringDate(DateTime.now().toDate(), "yyyy-MM-dd HH:mm:ss"));
            paperGroup.setBatchList("1");
            LOGGER.info("开始插入Resource->PaperGroup");
            boolean setPaperGroupResult = this.paperDao.insertPaperGroup(paperGroup, taskId);
            if (!setPaperGroupResult) {
                LOGGER.error("MkSerTaskServiceImpl:setMonitorResource Error, massage={}", (Object)"resource.db3=>PaperGroup表插入失败");
                jsonResult.setFailBusinessError("任务下载失败，请重新下载；若仍无法解决，请联系服务人员处理。");
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(sourceMkTaskDir);
                return jsonResult;
            }
            jsonResult.setSuccess(tempResourceInfo);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:setMonitorResource Error, massage={}", (Object)e.getMessage(), (Object)e);
            com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(sourceMkTaskDir);
            jsonResult.setFailBusinessError("任务下载失败，请重新下载；若仍无法解决，请联系服务人员处理。");
            return jsonResult;
        }
        return jsonResult;
    }

    @Override
    public String getServerTime() {
        String currSerTime = "";
        try {
            JsonResult<String> sertime = MkConfig.ApiRequestUtil.PostForm("/jk/user/config/serverTime", MkConfig.Token, "", 1);
            Integer taskResultCode = sertime.getCode();
            if (!taskResultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                currSerTime = df.format(new Date());
            } else {
                currSerTime = sertime.getData();
            }
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:getServerTime Error, massage={}", (Object)e.getMessage(), (Object)e);
        }
        return currSerTime;
    }

    @Override
    public JsonResult<Map<String, Object>> getLocalTaskStudents(String taskId, String className, String examState, int pageSize, int pageNum) {
        JsonResult<Map<String, Object>> result = new JsonResult<Map<String, Object>>();
        try {
            HashMap<String, Object> resultMap = new HashMap<String, Object>();
            ArrayList resultList = new ArrayList();
            List<Map<String, Object>> list = this.examineeDao.getPagerExaminees(taskId, className, examState, pageSize, pageNum);
            for (Map<String, Object> m : list) {
                HashMap<String, Object> map = new HashMap<String, Object>();
                map.put("studentName", m.get("ExamineeName"));
                map.put("studentCode", m.get("CardId"));
                map.put("className", m.get("SchoolName"));
                map.put("examTime", m.get("Reserve2"));
                map.put("examState", m.get("ExamState"));
                map.put("examineeId", m.get("ExamineeId"));
                map.put("batchNum", m.get("BatchNum"));
                resultList.add(map);
            }
            resultMap.put("list", resultList);
            resultMap.put("total", list.get(0).get("ItemCount"));
            resultMap.put("pages", Integer.parseInt(list.get(0).get("ItemCount").toString()) / pageSize + (Integer.parseInt(list.get(0).get("ItemCount").toString()) % pageSize == 0 ? 0 : 1));
            resultMap.put("pageNum", pageNum);
            resultMap.put("pageSize", pageSize);
            result.setSuccess(resultMap);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:getLocalTaskStudents  Error, massage={}", (Object)e.getMessage(), (Object)e);
            result.setFailSystemError("获取本地考生列表失败");
        }
        return result;
    }

    @Override
    public JsonResult<Map<String, Object>> getLocalExamInfo(String taskId) {
        JsonResult<Map<String, Object>> result = new JsonResult<Map<String, Object>>();
        try {
            HashMap<String, Object> map = new HashMap<String, Object>();
            TaskDetailParams taskDetailParams = new TaskDetailParams();
            taskDetailParams.setBatchNum(1);
            taskDetailParams.setTaskId(taskId);
            int succNum = this.examineeDao.getSuccCount(taskDetailParams);
            int failNum = this.examineeDao.getFailCount(taskDetailParams);
            int total = this.examineeDao.getAllCount(taskDetailParams);
            int uploadedNum = this.examineeDao.getUploadedOefCount(taskDetailParams);
            List<ExamineeInfo> succExaminee = this.examineeDao.getSuccExaminees(taskDetailParams);
            String defectStuOefStr = "";
            int defectCount = 0;
            for (ExamineeInfo examineeInfo : succExaminee) {
                String stuOefPath = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, taskId, "Examinees", examineeInfo.getBatchNum().toString(), examineeInfo.getExamineeId() + ".oef").toString();
                File oefFile = new File(stuOefPath);
                if (oefFile.exists()) continue;
                defectStuOefStr = String.format("%s、%s", defectStuOefStr, examineeInfo.getExamineeName());
                ++defectCount;
            }
            if (defectCount > 0) {
                defectStuOefStr = defectStuOefStr.substring(1);
                map.put("defectCount", defectCount);
                map.put("defectStuOefStr", defectStuOefStr);
            }
            map.put("succNum", succNum);
            map.put("failNum", failNum);
            map.put("total", total);
            map.put("uploadedNum", uploadedNum);
            result.setSuccess(map);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:getLocalExamInfo  Error, massage={}", (Object)e.getMessage(), (Object)e);
            if (MkConfig.periodType.equals("1")) {
                result.setFailSystemError("获取学生测试情况失败");
            }
            result.setFailSystemError("获取考生考试情况失败");
        }
        return result;
    }

    private Map<String, String> parsePaperConfig(String paperTempFolder) {
        HashMap<String, String> cfg = new HashMap<String, String>();
        try {
            SAXReader reader = new SAXReader();
            Document document = reader.read(new File(paperTempFolder + File.separator + "config.xml"));
            List<Node> confNode = document.selectNodes("config/*");
            for (Node node : confNode) {
                cfg.put(node.getName(), node.getStringValue());
            }
        }
        catch (Exception e) {
            throw new BusinessError("试卷配置config.xml文件不合法");
        }
        return cfg;
    }

    private Map<String, String> parsePaperConfigResIds(String paperTempFolder) {
        HashMap<String, String> resIdDic = new HashMap<String, String>();
        try {
            File configFile = new File(paperTempFolder + File.separator + "config.xml");
            if (configFile.exists()) {
                SAXReader reader = new SAXReader();
                Document document = reader.read(configFile);
                List<Node> confNode = document.selectNodes("config/resource/*");
                for (Node node : confNode) {
                    if (resIdDic.containsValue(node.getStringValue())) {
                        throw new BusinessError("试卷配置config.xml文件resIndex含有重复项");
                    }
                    resIdDic.put(((DefaultElement)node).attribute("id").getValue(), node.getStringValue());
                }
            }
        }
        catch (Exception e) {
            throw new BusinessError("试卷配置config.xml文件不合法");
        }
        return resIdDic;
    }

    private List<ResourceInfo> parseResourcePackage(String resFolder, Map<String, String> resIds) {
        ArrayList<ResourceInfo> resourceInfos = new ArrayList<ResourceInfo>();
        try {
            ArrayList<File> allZipFile = com.iflytek.utp.commons.util.FileUtils.getFileList(resFolder, "zip", true);
            for (File sourceFile : allZipFile) {
                ResourceInfo resourceInfo = new ResourceInfo();
                resourceInfo.setResourceName(com.iflytek.utp.commons.util.FileUtils.getFileNameWithoutExtention(sourceFile));
                resourceInfo.setResourceId(resIds.get(com.iflytek.utp.commons.util.FileUtils.getFileNameWithoutExtention(sourceFile)));
                resourceInfo.setAnswer("");
                byte[] bytes = com.iflytek.utp.commons.util.FileUtils.getBytes(sourceFile);
                resourceInfo.setData(bytes);
                resourceInfo.setDuration(30);
                resourceInfos.add(resourceInfo);
            }
        }
        catch (Exception e) {
            throw new BusinessError("试卷配置config.xml文件不合法");
        }
        return resourceInfos;
    }

    private Boolean setMoKaoTask(MkTaskDetail task, List<MkStudentInfo> studentList, String dbFilePath, String clientTypeStr) {
        HashMap<String, String> configMap = new HashMap<String, String>();
        configMap.put("PlanID", "1001");
        configMap.put("PlanName", "模考考试任务");
        configMap.put("TaskID", task.taskId);
        configMap.put("TaskName", task.taskName);
        configMap.put("VenueCode", task.paperTemplateCode);
        configMap.put("VenueName", task.paperTemplateCode);
        configMap.put("CurExamBatch", "1");
        if (clientTypeStr.isEmpty()) {
            if (StringUtil.isNullOrEmpty(MkConfig.examClientType)) {
                configMap.put("ExamClientType", "ExamClient.exe");
            } else {
                JSONObject jsonObject = JSON.parseObject(MkConfig.examClientType);
                if (StringUtil.isNullOrEmpty(jsonObject.getString(task.paperTemplateCode))) {
                    configMap.put("ExamClientType", "ExamClient.exe");
                } else {
                    configMap.put("ExamClientType", jsonObject.getString(task.paperTemplateCode));
                }
            }
        } else {
            configMap.put("ExamClientType", clientTypeStr);
        }
        boolean setConfigResult = this.configDao.setConfiguration(configMap, dbFilePath, this.taskPassword);
        if (!setConfigResult) {
            LOGGER.error("MkSerTaskServiceImpl:setMoKaoTask Error, massage={}", (Object)"task.db3=>Configuration表插入失败");
            return false;
        }
        ExamBatch examBatch = new ExamBatch();
        examBatch.setBatchCode("00001");
        examBatch.setBatchNum(1);
        examBatch.setBatchPeriod(1);
        examBatch.setBatchName("模考测试场次");
        examBatch.setBatchState(0);
        examBatch.setBatchType(0);
        examBatch.setAllowLoginTime(DateUtils.getStringDate(DateTime.now().toDate(), "yyyy-MM-dd HH:mm:ss"));
        examBatch.setBeginTime(DateUtils.getStringDate(DateTime.now().toDate(), "yyyy-MM-dd HH:mm:ss"));
        examBatch.setEndTime(DateUtils.getStringDate(DateTime.now().toDate(), "yyyy-MM-dd HH:mm:ss"));
        examBatch.setPaperGroupCode("Res" + task.taskId);
        examBatch.setRealExamTime(DateUtils.getStringDate(DateTime.now().toDate(), "yyyy-MM-dd HH:mm:ss"));
        examBatch.setCreateTime(DateUtils.getStringDate(DateTime.now().toDate(), "yyyy-MM-dd HH:mm:ss"));
        boolean examBathResult = this.examBatchDao.insertExamBatch(examBatch, task.taskId);
        if (!examBathResult) {
            LOGGER.error("MkSerTaskServiceImpl:setMoKaoTask Error, massage={}", (Object)"task.db3=>examBath表插入失败");
            return false;
        }
        ArrayList<Examinee> examinees = new ArrayList<Examinee>();
        for (int i = 0; i < studentList.size(); ++i) {
            Examinee examinee = new Examinee();
            ObjectMapper objectMapper = new ObjectMapper();
            MkStudentInfo mkStudentInfo = objectMapper.convertValue((Object)studentList.get(i), MkStudentInfo.class);
            examinee.setExamineeId(mkStudentInfo.studentCode.toUpperCase());
            examinee.setExamineeName(mkStudentInfo.studentName);
            examinee.setGender(2);
            examinee.setBatchNum(1);
            examinee.setCardId(mkStudentInfo.loginName.toUpperCase());
            examinee.setSchoolName(mkStudentInfo.fullClassName);
            examinee.setUploadFlag(0);
            examinee.setReserve3(mkStudentInfo.classId);
            examinees.add(examinee);
        }
        boolean insertExamineeResult = this.examineeDao.insertExaminee(examinees, task.taskId);
        if (!insertExamineeResult) {
            LOGGER.error("MkSerTaskServiceImpl:setMoKaoTask Error, massage={}", (Object)"task.db3=>examinee表插入失败");
            return false;
        }
        return true;
    }

    private Boolean setResourcePaperList(List<PaperList> paperList, String taskId) {
        boolean setPaperListResult = this.paperDao.insertPapers(paperList, taskId);
        if (!setPaperListResult) {
            LOGGER.error("MkSerTaskServiceImpl:setMoKaoResource Error, massage={}", (Object)"resource.db3=>PaperList表插入失败");
            return false;
        }
        return true;
    }

    private Boolean setExamInfo(MkTaskDetail task, String ownerId) {
        try {
            ExamInfoTask examInfoTask = new ExamInfoTask();
            examInfoTask.setPlanId("1001");
            examInfoTask.setPlanName("模考考试任务");
            examInfoTask.setTaskName(task.taskName);
            examInfoTask.setPassword("");
            examInfoTask.setTaskId(task.taskId);
            examInfoTask.setVenueCode(ownerId);
            examInfoTask.setVenueName(task.taskTypeDesc);
            examInfoTask.setExamRoomName("");
            examInfoTask.setBeginDate(task.createTime);
            examInfoTask.setEndDate("");
            examInfoTask.setExamRoomName("");
            examInfoTask.setExamMachineCount(100);
            examInfoTask.setExamineeCount(task.totalStuCount);
            examInfoTask.setStatus(Integer.parseInt("23"));
            if (task.taskType == 1) {
                examInfoTask.setType(0);
            } else {
                examInfoTask.setType(task.taskType);
            }
            examInfoTask.setPaperStatus(Constants.PaperType.UN_IMPORT);
            examInfoTask.setMemo(task.paperTemplateCode);
            examInfoTask.setPaperNum(task.paperList.size());
            examInfoTask.setTeacherList(JsonUtil.toJsonString(task.monitorTeachers));
            examInfoTask.setClassList(JsonUtil.toJsonString(task.classList));
            ExamInfoTask oldExamInfo = this.examInfoDao.getTask(examInfoTask.getTaskId());
            if (oldExamInfo == null) {
                return this.examInfoDao.insertTask(examInfoTask);
            }
        }
        catch (Exception e) {
            throw new BusinessError("插入本地任务失败");
        }
        return true;
    }

    @Override
    public JsonResult<Map<String, Object>> getUploadInfo(String taskId) {
        JsonResult<Map<String, Object>> jsonResult = new JsonResult<Map<String, Object>>();
        try {
            HashMap<String, Object> map = new HashMap<String, Object>();
            ArrayList<String> files = new ArrayList<String>();
            HashMap<String, ExamineeInfo> mapExamines = new HashMap<String, ExamineeInfo>();
            String taskDbFile = PackagePathUtil.getTaskPath(taskId);
            String taskPath = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, taskId).toString();
            String uploadTaskDbPath = taskPath + File.separator + "UploadTaskDB";
            com.iflytek.utp.commons.util.FileUtils.copyFileToDirectory(new File(taskDbFile), new File(uploadTaskDbPath));
            File uploadDbFile = Paths.get(uploadTaskDbPath, "Task.db3").toFile();
            String uploadDbFilePath = uploadDbFile.getAbsolutePath();
            this.examineeDao.clearCardIdFromExaminee(uploadDbFilePath);
            files.add(uploadDbFilePath);
            SelectExamineeDto selectExamineeDto = new SelectExamineeDto();
            selectExamineeDto.setTaskId(taskId);
            List<ExamineeInfo> list = this.examineeDao.getExaminee(selectExamineeDto);
            for (ExamineeInfo exam : list) {
                if (Constants.ExamState.EXAM_SUCCESS.equals(exam.getExamState()) && Constants.UploadFlag.DEFAULT.equals(exam.getUploadFlag())) {
                    String stuOef = Constants.ResourceContants.RESOURCE_KDXF + File.separator + taskId + File.separator + "Examinees" + File.separator + exam.getBatchNum() + File.separator + String.format("%s%s", exam.getExamineeId(), ".oef");
                    files.add(stuOef);
                }
                mapExamines.put(exam.getExamineeId(), exam);
            }
            String uploadPath = this.getTaskUploadPath(taskId);
            if ("".equals(uploadPath)) {
                LOGGER.error("MkTaskServiceImpl:getUploadInfo 获取上传路径失败！");
                jsonResult.setFailBusinessError("上传失败，请尝试重新上传，若仍无法解决，请联系服务人员处理。");
                return jsonResult;
            }
            map.put("fileList", files);
            map.put("examInfo", mapExamines);
            map.put("uploadPath", uploadPath);
            jsonResult.setSuccess(map);
        }
        catch (Exception e) {
            LOGGER.error("MkTaskServiceImpl:getUploadSrcFiles Error,Massage:{}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailBusinessError("上传失败，请尝试重新上传，若仍无法解决，请联系服务人员处理。");
            return jsonResult;
        }
        return jsonResult;
    }

    @Override
    public JsonResult<List<ExamineeInfo>> getExceptionOefList(Map<String, ExamineeInfo> examineeInfoMap, String taskId) {
        JsonResult<List<ExamineeInfo>> jsonResult = new JsonResult<List<ExamineeInfo>>();
        try {
            ArrayList<ExamineeInfo> exceptionOefExaminees = Lists.newArrayList();
            for (ExamineeInfo exam : examineeInfoMap.values()) {
                String stuOef;
                if (!Constants.ExamState.EXAM_SUCCESS.equals(exam.getExamState()) || !this.isOefExceptionState(stuOef = Constants.ResourceContants.RESOURCE_KDXF + File.separator + taskId + File.separator + "Examinees" + File.separator + exam.getBatchNum() + File.separator + String.format("%s%s", exam.getExamineeId(), ".oef"), exam.getCrcCode(), exam.getExamineeId())) continue;
                exceptionOefExaminees.add(exam);
            }
            if (exceptionOefExaminees.size() > 0) {
                jsonResult.setCode(JsonResponseStatus.OefException.getCode());
                jsonResult.setData(exceptionOefExaminees);
                jsonResult.setMessage("答卷包异常");
                return jsonResult;
            }
            jsonResult.setSuccess();
        }
        catch (Exception e) {
            LOGGER.error("MkTaskServiceImpl:checkLocalFile Error,Massage:{}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailSystemError("上传失败，请尝试重新上传，若仍无法解决，请联系服务人员处理。");
            return jsonResult;
        }
        return jsonResult;
    }

    private boolean isOefExceptionState(String oefPath, String oefCrcCode, String examineeId) {
        boolean exceptionState = false;
        File stuOefFile = new File(oefPath);
        if (com.iflytek.utp.commons.util.FileUtils.exist(oefPath)) {
            if (stuOefFile.length() == 0L) {
                LOGGER.error("MkTaskServiceImpl:checkLocalFile Error,Massage:答卷包大小为空:{}！", (Object)examineeId);
                exceptionState = true;
            } else if (stuOefFile.length() >= 0x1400000L) {
                LOGGER.error("MkTaskServiceImpl:checkLocalFile Error,Massage:答卷包大小超出限制:{}！", (Object)examineeId);
                exceptionState = true;
            } else {
                String crc32 = MD5Helper.getMD5(stuOefFile);
                if (!crc32.equalsIgnoreCase(oefCrcCode)) {
                    LOGGER.error("MkTaskServiceImpl:checkLocalFile Error,Massage:学生{}语音包损坏或丢失,源文件CRC校验码:{}，生成CRC校验码:{}！", examineeId, oefCrcCode, crc32);
                    exceptionState = true;
                }
            }
        } else {
            LOGGER.error("MkTaskServiceImpl:checkLocalFile Error,Massage: 缺少学生答卷包{}", (Object)examineeId);
            exceptionState = true;
        }
        return exceptionState;
    }

    @Override
    public JsonResult<Boolean> answerUpload(String sourceFilePath, String relUrl, String taskId, String oefMd5Code) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        try {
            String uploadTaskDbPath;
            LOGGER.info("MkTaskServiceImpl:answerUpload begin.开始文件上传");
            String oefPath = String.format("%s/%s", relUrl, "Examinees");
            File file = new File(sourceFilePath);
            String fileName = com.iflytek.utp.commons.util.FileUtils.getFileName(file);
            String suffix = com.iflytek.utp.commons.util.FileUtils.getFileType(sourceFilePath);
            String destPath = "";
            if (suffix.equals("oef")) {
                String studentId = com.iflytek.utp.commons.util.FileUtils.getFileNameWithoutExtention(file);
                destPath = String.format("%s/%s/%s", oefPath, studentId, fileName);
            } else {
                destPath = String.format("%s/%s", relUrl, fileName);
            }
            HashMap<String, String> param = new HashMap<String, String>();
            param.put("filePath", destPath);
            if ("".equals(oefMd5Code)) {
                oefMd5Code = MD5Helper.getMD5(file);
            }
            int i = 3;
            String result = "";
            while (i > 0) {
                result = HttpUtil.sendHttpPost(String.format("%s/v2/files/upload", MkConfig.FileServiceUploadUrl), param, file);
                LOGGER.info("MkTaskServiceImpl:answerUpload result结果：{},剩余重试次数：{}", (Object)result, (Object)i);
                JSONObject jsonObject = JSONObject.parseObject(result);
                if (!jsonObject.getInteger("status").equals(2)) {
                    result = "";
                    break;
                }
                if (StringUtil.isNullOrEmpty(jsonObject.getString("contextId"))) {
                    result = "";
                    break;
                }
                if (jsonObject.getString("md5").equals(oefMd5Code)) break;
                if (--i != 0) continue;
                LOGGER.error("MkTaskServiceImpl:answerUpload Error,Massage: MD5校验失败，文件再上传中损坏。");
                jsonResult.setFailBusinessError("上传失败，请联系服务人员处理。");
                return jsonResult;
            }
            if (result.equals("")) {
                LOGGER.error("MkTaskServiceImpl:answerUpload Error,Massage: 上传失败");
                jsonResult.setFailBusinessError("上传失败，请联系服务人员处理。");
                return jsonResult;
            }
            if (suffix.equals("oef")) {
                Examinee examinee = new Examinee();
                examinee.setExamineeId(com.iflytek.utp.commons.util.FileUtils.getFileNameWithoutExtention(file));
                examinee.setBatchNum(1);
                examinee.setUploadFlag(Constants.UploadFlag.UPLOADED);
                this.examineeDao.updateExaminee(examinee, taskId);
            } else if (suffix.equals("db3") && com.iflytek.utp.commons.util.FileUtils.exist(uploadTaskDbPath = Paths.get(Constants.ResourceContants.ROOT_PATH.split("\\\\")[0], "utp" + File.separator + taskId).toString())) {
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(uploadTaskDbPath);
            }
            jsonResult.setSuccess(true);
        }
        catch (Exception e) {
            LOGGER.error("MkTaskServiceImpl:answerUpload Error,Massage:{}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailSystemError("上传失败，请联系服务人员处理。");
            return jsonResult;
        }
        return jsonResult;
    }

    @Override
    public JsonResult<Boolean> answerUploadForAliyun(String sourceFilePath, String relUrl, String taskId, String oefMd5Code) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        try {
            String uploadTaskDbPath;
            String destPath;
            LOGGER.info("MkTaskServiceImpl:answerUploadForAliyun begin.开始文件上传");
            String oefPath = String.format("%s/%s", relUrl, "Examinees");
            File file = new File(sourceFilePath);
            String fileName = com.iflytek.utp.commons.util.FileUtils.getFileName(file);
            String suffix = com.iflytek.utp.commons.util.FileUtils.getFileType(sourceFilePath);
            if (suffix.equals("oef")) {
                String studentId = com.iflytek.utp.commons.util.FileUtils.getFileNameWithoutExtention(file);
                destPath = String.format("%s/%s/%s", oefPath, studentId, fileName);
            } else {
                destPath = String.format("%s/%s", relUrl, fileName);
            }
            if ("".equals(oefMd5Code)) {
                oefMd5Code = MD5Helper.getMD5(file);
            }
            destPath = destPath.substring(1);
            int i = 3;
            String result = "";
            while (i > 0) {
                Map<String, Object> mossToken = this.synchronizeOssToken(relUrl, taskId, false);
                if (mossToken.isEmpty()) {
                    LOGGER.error("MkTaskServiceImpl:answerUploadForAliyun Error,Massage: 获取OSS上传鉴权失败。");
                    jsonResult.setFailBusinessError("上传失败，请联系服务人员处理。");
                    return jsonResult;
                }
                String accessKeyId = mossToken.get("AccessKeyId").toString();
                String secretAccessKey = mossToken.get("AccessKeySecret").toString();
                String securityToken = mossToken.get("SecurityToken").toString();
                AliyunUtils AliyunUtils2 = new AliyunUtils(MkConfig.ossEndpoint, accessKeyId, secretAccessKey, securityToken, MkConfig.ossBucketForFile);
                JsonResult<String> aliyunResult = AliyunUtils2.uploadStuAnswer(file, destPath);
                LOGGER.info("MkTaskServiceImpl:answerUploadForAliyun result结果：{},剩余重试次数：{}", (Object)aliyunResult.getData(), (Object)i);
                if (!StringUtils.isNullOrEmpty(aliyunResult.getData()).booleanValue()) {
                    LOGGER.info("MkTaskServiceImpl:answerUploadForAliyun result：{}，Data：{}", (Object)aliyunResult.getCode(), (Object)destPath);
                    if (!aliyunResult.getData().equals(oefMd5Code.toUpperCase())) {
                        if (--i != 0) continue;
                        LOGGER.error("MkTaskServiceImpl:answerUploadForAliyun Error,Massage: MD5校验失败，文件再上传中损坏。");
                        jsonResult.setFailBusinessError("上传失败，请联系服务人员处理。");
                        return jsonResult;
                    }
                    jsonResult.setSuccess(true);
                    result = aliyunResult.getData();
                    break;
                }
                --i;
                this.synchronizeOssToken(relUrl, taskId, true);
            }
            if (result.equals("")) {
                LOGGER.error("MkTaskServiceImpl:answerUploadForAliyun Error,Massage: 上传失败，请联系服务人员处理。");
                jsonResult.setFailBusinessError("上传失败，请联系服务人员处理。");
                return jsonResult;
            }
            if (suffix.equals("oef")) {
                Examinee examinee = new Examinee();
                examinee.setExamineeId(com.iflytek.utp.commons.util.FileUtils.getFileNameWithoutExtention(file));
                examinee.setBatchNum(1);
                examinee.setUploadFlag(Constants.UploadFlag.UPLOADED);
                this.examineeDao.updateExaminee(examinee, taskId);
            } else if (suffix.equals("db3") && com.iflytek.utp.commons.util.FileUtils.exist(uploadTaskDbPath = Paths.get(Constants.ResourceContants.ROOT_PATH.split("\\\\")[0], "utp" + File.separator + taskId).toString())) {
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(uploadTaskDbPath);
            }
        }
        catch (Exception e) {
            LOGGER.error("MkTaskServiceImpl:answerUploadForAliyun Error,Massage:{}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailSystemError("上传失败，请联系服务人员处理。");
            return jsonResult;
        }
        return jsonResult;
    }

    private String getTaskUploadPath(String taskId) {
        String uploadPath;
        try {
            uploadPath = this.examInfoDao.getUploadPath(taskId);
            if (StringUtils.isNullOrEmpty(uploadPath).booleanValue()) {
                HashMap<String, String> param = Maps.newHashMap();
                param.put("taskId", taskId);
                String strParam = JSONObject.toJSONString(param);
                JsonResult<String> pathResult = MkConfig.ApiRequestUtil.PostForm("/jk/user/config/getExamUploadPath", MkConfig.Token, strParam, 1);
                Integer resultCode = pathResult.getCode();
                if (!resultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                    LOGGER.error("MkSerTaskServiceImpl:getTaskUploadPath Error,code={},massage={}", (Object)resultCode, (Object)pathResult.getMessage());
                } else {
                    uploadPath = pathResult.getData();
                    this.examInfoDao.setUploadPath(taskId, AESUtil.mkAesEncrypt(uploadPath, "efe19b7f6d824362"));
                }
            } else {
                uploadPath = AESUtil.mkAesDecrypt(uploadPath, "efe19b7f6d824362");
            }
        }
        catch (Exception e) {
            uploadPath = "";
            LOGGER.error("MkSerTaskServiceImpl:getTaskUploadPath Error,massage={}", (Object)e.getMessage(), (Object)e);
        }
        return uploadPath;
    }

    @Override
    public JsonResult<Boolean> uploadExamStudentList(Map<String, Object> params) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        try {
            int pageSize;
            String clientVer;
            String strExamList = params.get("strExamList").toString();
            String taskId = params.get("taskId").toString();
            Object clientVerParam = params.get("clientVer");
            String string = clientVer = clientVerParam == null ? "" : clientVerParam.toString();
            if (StringUtil.isNullOrEmpty(clientVer)) {
                try {
                    RBucket versionBucket = this.redissonClient.getBucket("ClientVersion");
                    Object versionObj = versionBucket.get();
                    clientVer = versionObj == null ? "" : String.valueOf(versionObj);
                    LOGGER.info("MkSerTaskServiceImpl:uploadExamStudentList body未传clientVer，使用本地版本号：{}", (Object)clientVer);
                }
                catch (Exception e) {
                    clientVer = "";
                    LOGGER.error("MkSerTaskServiceImpl:uploadExamStudentList 读取本地版本号缓存异常，降级为空：{}", (Object)e.getMessage(), (Object)e);
                }
            }
            clientVer = clientVer + "_" + Constants.getClientType();
            JSONObject jsonObject = JSONObject.parseObject(strExamList);
            LinkedList lstExamm = new LinkedList();
            Iterator<Map.Entry<String, Object>> iter = jsonObject.entrySet().iterator();
            while (iter.hasNext()) {
                HashMap<String, Object> map = new HashMap<String, Object>();
                Map.Entry<String, Object> entry = iter.next();
                ExamineeInfo value = JSONObject.parseObject(entry.getValue().toString(), ExamineeInfo.class);
                map.put("studentCode", value.getExamineeId());
                map.put("paperCode", value.getPaperCode());
                map.put("clientState", value.getExamState());
                map.put("clientTime", value.getReserve2());
                lstExamm.add(map);
            }
            String answerPath = this.getTaskUploadPath(taskId);
            int pages = 1;
            int totalStu = lstExamm.size();
            if (totalStu > (pageSize = 100)) {
                pages = totalStu % pageSize == 0 ? totalStu / pageSize : totalStu / pageSize + 1;
            }
            for (int i = 0; i < pages; ++i) {
                List tempExamines = new ArrayList();
                HashMap<String, Object> param = Maps.newHashMap();
                if (i == pages - 1) {
                    tempExamines = lstExamm.subList(i * pageSize, totalStu);
                    param.put("complete", true);
                } else {
                    tempExamines = lstExamm.subList(i * pageSize, (i + 1) * pageSize);
                    param.put("complete", false);
                }
                param.put("taskId", taskId);
                param.put("answerPath", answerPath);
                param.put("clientVersion", clientVer);
                param.put("studentList", tempExamines);
                param.put("clientType", 2);
                param.put("osType", Constants.getClientType());
                String strParam = JSONObject.toJSONString(param);
                JsonResult<String> result = MkConfig.ApiRequestUtil.PostForm("/jk/ems/exam/uploadExamStudentList", MkConfig.Token, strParam, 1);
                Integer resultCode = result.getCode();
                if (resultCode.equals(JsonResponseStatus.SUCCESS.getCode())) continue;
                LOGGER.error("MkSerTaskServiceImpl:uploadExamStudentList Error,code={},massage={}", (Object)resultCode, (Object)result.getMessage());
                JSONObject resultObj = JSONObject.parseObject(result.getMessage());
                if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    jsonResult.setFailBusinessError("更新学生状态失败！");
                } else {
                    jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
                return jsonResult;
            }
            jsonResult.setSuccess(true);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:uploadExamStudentList Error,massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailSystemError("更新学生状态失败！");
        }
        return jsonResult;
    }

    @Override
    public JsonResult<Boolean> deleteLocalTask(String taskId) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        String sourceMkTaskDir = Constants.ResourceContants.RESOURCE_KDXF + File.separator + taskId;
        try {
            com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(sourceMkTaskDir);
            boolean result = this.examInfoDao.deleteTask(taskId);
            if (!result) {
                jsonResult.setFailBusinessError("删除本地已完成任务失败。");
            } else {
                jsonResult.setSuccess(true);
            }
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:deleteLocalTask Error,massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailSystemError("删除本地已完成任务异常。");
        }
        return jsonResult;
    }

    @Override
    public JsonResult<Boolean> deleteDownLoadTempPath() {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        String sourceMkTaskDir = Constants.ResourceContants.RESOURCE_KDXF + File.separator + "downloadTempPath";
        try {
            com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(sourceMkTaskDir);
            jsonResult.setSuccess(true);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:deleteDownLoadTempPath Error,massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailSystemError("删除下载临时路径异常。");
        }
        return jsonResult;
    }

    @Override
    public JsonResult<Boolean> saveExamTypeIcon() {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        try {
            HashMap param = Maps.newHashMap();
            String strParam = JSONObject.toJSONString(param);
            JsonResult<String> result = MkConfig.ApiRequestUtil.PostForm("/jk/ems/testtask/listExamClientIcon", MkConfig.Token, strParam, 1);
            Integer resultCode = result.getCode();
            if (!resultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkSerTaskServiceImpl:saveExamTypeIcon Error,code={},massage={}", (Object)resultCode, (Object)result.getMessage());
                JSONObject resultObj = JSONObject.parseObject(result.getMessage());
                if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    jsonResult.setFailBusinessError("获取任务类型图标失败，请联系服务人员处理。");
                } else {
                    jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
                return jsonResult;
            }
            JSONArray iconAr = JSONArray.parseArray(result.getData());
            String iconPath = Constants.ResourceContants.RESOURCE_EXAMTYPEICON;
            File dirIcon = new File(iconPath);
            if (!dirIcon.exists()) {
                dirIcon.mkdirs();
            }
            if (iconAr == null || iconAr.size() < 1) {
                jsonResult.setFailBusinessError("获取任务类型图标失败，请联系服务人员处理。");
                return jsonResult;
            }
            for (int i = 0; i < iconAr.size(); ++i) {
                com.iflytek.utp.commons.util.FileUtils.convertBase64ToImage(iconAr.getJSONObject(i).getString("iconData"), iconPath + File.separator + iconAr.getJSONObject(i).getString("taskType"));
            }
            jsonResult.setSuccess(true);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:saveExamTypeIcon Error,massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailSystemError("获取任务类型图标失败，请联系服务人员处理。");
        }
        return jsonResult;
    }

    public Boolean syncTaskToLocal(String userId, List<MkTaskInfo> mkTaskInfos) {
        LOGGER.info("MkTaskServiceImpl:: syncTaskToLocal start");
        LinkedList<MkTaskInfo> newTaskList = new LinkedList<MkTaskInfo>();
        HashMap<String, String> offtaskDic = new HashMap<String, String>();
        HashMap<String, Integer> updateTaskStateDic = new HashMap<String, Integer>();
        LinkedList<MkTaskInfo> updateTaskInfoLst = new LinkedList<MkTaskInfo>();
        LinkedList<String> deleteTaskInfoLst = new LinkedList<String>();
        try {
            List<Map<String, Object>> list = this.examInfoDao.mkListAllTask(userId);
            String serCurrTime = this.getServerTime();
            LinkedList<String> deleteNoDownLoadTask = new LinkedList<String>();
            for (Map<String, Object> mk : list) {
                String status = mk.get("Status").toString();
                String taskId = mk.get("TaskId").toString();
                if (status.equals("200")) {
                    deleteNoDownLoadTask.add(taskId);
                    continue;
                }
                offtaskDic.put(taskId, status);
            }
            if (deleteNoDownLoadTask.size() > 0) {
                this.examInfoDao.batchDeleteTask(deleteNoDownLoadTask);
            }
            for (MkTaskInfo task : mkTaskInfos) {
                SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                Date startDateTime = format.parse(task.startTime);
                Date serCurrDateTime = format.parse(serCurrTime);
                Date endDateTime = format.parse(task.endTime);
                if (!offtaskDic.containsKey(task.taskId) || offtaskDic.get(task.taskId) == null) {
                    if (task.taskType != Constants.MkSourcePlanType.TASK && (task.startTimeLimit && endDateTime.compareTo(serCurrDateTime) < 0 || startDateTime.compareTo(serCurrDateTime) > 0) || !task.taskState.equals("22") && !task.taskState.equals("23") && !task.taskState.equals("3")) continue;
                    task.taskState = "200";
                    newTaskList.add(task);
                    continue;
                }
                if (task.taskState.equals("22")) {
                    if (task.startTimeLimit && endDateTime.compareTo(serCurrDateTime) < 0 || startDateTime.compareTo(serCurrDateTime) > 0) {
                        deleteTaskInfoLst.add(task.taskId);
                    } else {
                        updateTaskInfoLst.add(task);
                    }
                    if (!offtaskDic.containsKey(task.taskId) || ((String)offtaskDic.get(task.taskId)).equals("200")) continue;
                    updateTaskStateDic.put(task.taskId, Integer.parseInt("200"));
                    continue;
                }
                if (task.taskState.equals("23") || task.taskState.equals("3")) {
                    if (offtaskDic.containsKey(task.taskId) && ((String)offtaskDic.get(task.taskId)).equals("38")) {
                        this.setLocalUploadStatus(task.taskId);
                    }
                    updateTaskInfoLst.add(task);
                    continue;
                }
                if (task.taskState.equals("38")) {
                    updateTaskInfoLst.add(task);
                    continue;
                }
                if (task.taskState.equals("5") || task.taskState.equals("6")) {
                    updateTaskStateDic.put(task.taskId, Integer.parseInt("4"));
                    continue;
                }
                if (task.taskState.equals("4")) {
                    updateTaskStateDic.put(task.taskId, Integer.parseInt("4"));
                    continue;
                }
                if (task.taskState.equals("98")) {
                    updateTaskStateDic.put(task.taskId, Integer.parseInt("98"));
                    continue;
                }
                if (task.taskState.equals("7")) {
                    File file = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, task.taskId, "Task.db3").toFile();
                    if (!file.exists() || !file.isFile()) continue;
                    updateTaskStateDic.put(task.taskId, Integer.parseInt("7"));
                    continue;
                }
                deleteTaskInfoLst.add(task.taskId);
            }
            if (newTaskList.size() > 0) {
                this.examInfoDao.batchInsertTask(newTaskList, userId);
            }
            if (updateTaskInfoLst.size() > 0) {
                this.examInfoDao.batchUpdateTask(updateTaskInfoLst, userId);
            }
            if (updateTaskStateDic.size() > 0) {
                this.examInfoDao.batchUpdateTaskState(updateTaskStateDic, userId);
            }
            if (deleteTaskInfoLst.size() > 0) {
                this.examInfoDao.batchDeleteTask(deleteTaskInfoLst);
            }
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:syncTaskToLocal Error,massage={}", (Object)e.getMessage(), (Object)e);
            return false;
        }
        LOGGER.info("MkTaskServiceImpl:: syncTaskToLocal end");
        return true;
    }

    private void setLocalUploadStatus(String taskId) {
        try {
            JsonResult<MkTaskDetail> jsonResult = this.getSerTaskDetail(taskId);
            if (!jsonResult.getCode().equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.info("MkTaskServiceImpl:: syncTaskToLocal:获取任务详细信息失败！");
                throw new Exception("同步待上传状态，获取任务详细信息失败！");
            }
            MkTaskDetail mkTaskDetail = jsonResult.getData();
            if (MkConfig.LocalMacMap.containsKey(mkTaskDetail.clientMac)) {
                this.setTaskStateById(taskId, Integer.parseInt("38"), Integer.parseInt("38"), 1);
            }
        }
        catch (Exception e) {
            LOGGER.info("MkTaskServiceImpl:: syncTaskToLocal:获取任务详细信息异常！");
            throw new BusinessError("同步待上传状态，获取任务详细信息失败！");
        }
    }

    @Override
    public List<Section> getStuAnswerDetail(String taskId, Integer batchNum, String examineeId, Integer tempType) {
        File answer = Paths.get(Constants.ResourceContants.RESOURCES_PLAY_BACK_ANSWER, taskId, batchNum.toString(), examineeId, examineeId + ".xml").toFile();
        try {
            boolean result = this.getZipFile(taskId, batchNum, examineeId, examineeId + ".xml");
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
            com.iflytek.utp.commons.util.FileUtils.deleteQuietly(answer);
        }
    }

    private boolean getZipFile(String taskId, Integer batchNum, String examineeId, String fileFilter) throws IOException {
        File answerFile = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, taskId, "Examinees", batchNum.toString(), examineeId + ".oef").toFile();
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List<Section> parseCode(File stateFile, String taskId) throws DocumentException {
        ArrayList<Section> lists = Lists.newArrayList();
        String taskTemplateSerialNum = this.configDao.getConfigByKey(this.taskPassword, PackagePathUtil.getTaskPath(taskId), "TaskTemplateSerialNum");
        Map<Object, Object> serialNumMap = new LinkedHashMap();
        if (StringUtils.isNotBlank(taskTemplateSerialNum)) {
            serialNumMap = JsonUtil.toObject(taskTemplateSerialNum, new TypeReference<Map<String, String>>(){});
        }
        try (FileInputStream inputStream = FileUtils.openInputStream(stateFile);){
            SAXReader saxReader = new SAXReader();
            Document document = saxReader.read(inputStream);
            List<Node> nodes = document.selectNodes("/examination/answersheet/answers/question");
            Object arrayList = nodes.iterator();
            while (true) {
                String aqccode;
                Integer sectionIndex;
                String type;
                String sectionName;
                QuestionAudio questionAudio;
                block26: {
                    String aqccode2;
                    Integer sectionIndex2;
                    block25: {
                        block23: {
                            String[] split;
                            String id;
                            String wovName;
                            Node node;
                            block24: {
                                if (!arrayList.hasNext()) break block23;
                                node = arrayList.next();
                                if (!Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) break block24;
                                questionAudio = new QuestionAudio();
                                wovName = node.getText().trim();
                                id = ((DefaultElement)node).attribute("id").getValue();
                                sectionName = ((DefaultElement)node).attribute("sectiontitle") == null ? "" : ((DefaultElement)node).attribute("sectiontitle").getValue();
                                type = ((DefaultElement)node).attribute("type").getValue();
                                String tempIndex = ((DefaultElement)node).attribute("sectionindex") == null ? "" : ((DefaultElement)node).attribute("sectionindex").getValue();
                                sectionIndex2 = StringUtil.isNullOrEmpty(tempIndex) ? 0 : Integer.parseInt(tempIndex);
                                tempIndex = ((DefaultElement)node).attribute("itemindex") == null ? "" : ((DefaultElement)node).attribute("itemindex").getValue();
                                int itemIndex = StringUtil.isNullOrEmpty(tempIndex) ? 0 : Integer.parseInt(tempIndex);
                                tempIndex = ((DefaultElement)node).attribute("index").getValue();
                                int questionIndex = StringUtil.isNullOrEmpty(tempIndex) ? 0 : Integer.parseInt(tempIndex);
                                questionAudio.setId(id);
                                questionAudio.setQuestionIndex(itemIndex * 10 + questionIndex);
                                questionAudio.setAudioName(String.format("第%d小题：问题%d", itemIndex + 1, questionIndex + 1));
                                questionAudio.setAudioPath(wovName);
                                questionAudio.setFlag(true);
                                aqccode2 = "";
                                if ("oral".equals(type)) {
                                    Node evalNode = document.selectSingleNode("/examination/answersheet/evalinfo/question[@id='" + id + "']");
                                    aqccode2 = ((DefaultElement)evalNode).attribute("resultcode").getValue();
                                }
                                break block25;
                            }
                            if (serialNumMap.isEmpty()) {
                                throw new BusinessError("试卷模板序号配置异常，无法解析考生答案！");
                            }
                            questionAudio = new QuestionAudio();
                            wovName = node.getText().trim();
                            id = ((DefaultElement)node).attribute("id").getValue();
                            sectionName = ((DefaultElement)node).attribute("sectiontitle").getValue();
                            type = ((DefaultElement)node).attribute("type").getValue();
                            String serialNum = (String)serialNumMap.get(id);
                            String[] stringArray = split = StringUtil.isNullOrEmpty(serialNum) ? new String[]{} : serialNum.split("-");
                            if (split.length < 3) {
                                LOGGER.warn("parseCode：任务{} 题目{} 序列号格式异常 serialNum={}，按默认序号处理", taskId, id, serialNum);
                            }
                            String sectionIndexStr = split.length > 0 ? split[0] : "0";
                            String itemIndexStr = split.length >= 2 ? split[split.length - 2] : "0";
                            String questionIndexStr = split.length >= 1 ? split[split.length - 1] : "0";
                            sectionIndex = StringUtil.isNullOrEmpty(sectionIndexStr) ? 0 : Integer.parseInt(sectionIndexStr);
                            int itemIndex = StringUtil.isNullOrEmpty(itemIndexStr) ? 0 : Integer.parseInt(itemIndexStr);
                            int questionIndex = StringUtil.isNullOrEmpty(questionIndexStr) ? 0 : Integer.parseInt(questionIndexStr);
                            questionAudio.setId(id);
                            questionAudio.setQuestionIndex(itemIndex * 10 + questionIndex);
                            questionAudio.setAudioName(String.format("第%d小题：问题%d", itemIndex, questionIndex));
                            questionAudio.setAudioPath(wovName);
                            questionAudio.setFlag(true);
                            aqccode = "";
                            if (!"oral".equals(type)) break block26;
                            aqccode = ((DefaultElement)node).attribute("aqccode").getValue();
                            break block26;
                        }
                        arrayList = lists;
                        return arrayList;
                    }
                    for (int i = 0; i < Constants.AUDIO_ABNORMAL.length; ++i) {
                        if (!aqccode2.contains(Constants.AUDIO_ABNORMAL[i])) continue;
                        questionAudio.setFlag(false);
                        break;
                    }
                    questionAudio.setQuestionType(type);
                    Section section = lists.stream().filter(s -> sectionName.equals(s.getSectionName())).findFirst().orElse(new Section());
                    if (StringUtils.isBlank(section.getSectionName())) {
                        section.setSectionName(sectionName);
                    }
                    section.setSectionIndex(sectionIndex2);
                    List<Object> questionAudioList = CollectionUtils.isEmpty(section.getQuestionAudioList()) ? Lists.newArrayList() : section.getQuestionAudioList();
                    questionAudioList.add(questionAudio);
                    section.setQuestionAudioList(questionAudioList);
                    if (lists.contains(section)) continue;
                    lists.add(section);
                    continue;
                }
                for (int i = 0; i < Constants.AUDIO_ABNORMAL.length; ++i) {
                    if (!aqccode.contains(Constants.AUDIO_ABNORMAL[i])) continue;
                    questionAudio.setFlag(false);
                    break;
                }
                questionAudio.setQuestionType(type);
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
        catch (IOException e) {
            LOGGER.error(e.getMessage(), e);
            throw new BusinessError("解析文件异常！");
        }
    }

    @Override
    public JsonResult<MkPaperGroupVo> getCurrentValidPaper(String taskId) {
        JsonResult<MkPaperGroupVo> ret = new JsonResult<MkPaperGroupVo>();
        try {
            String pinCodeSign = this.getPaperPswFromService(taskId);
            if (pinCodeSign == null) {
                ret.setFailBusinessError("网络未连接，可手动输入密码函启用试卷");
            } else if (pinCodeSign.isEmpty()) {
                ret.setFailBusinessError("未到" + (MkConfig.periodType.equals("1") ? "测试" : "考试") + "时间，可手动输入密码函启用试卷");
            } else {
                PaperGroup group = this.paperService.getPaperGroupByPassword(taskId, pinCodeSign);
                MkPaperGroupVo groupVo = new MkPaperGroupVo();
                groupVo.setGroup(group);
                groupVo.setPinCodeSign(pinCodeSign);
                ret.setSuccess(groupVo);
            }
            return ret;
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl：getSerTaskList Error,code={},message={}", -1, e.getMessage(), e);
            throw new BusinessError("启用试卷失败，可手动输入密码函启用试卷");
        }
    }

    @Override
    public String getPaperPswFromService(String taskId) {
        HashMap<String, String> param = Maps.newHashMap();
        param.put("taskId", taskId);
        String strParam = JSONObject.toJSONString(param);
        JsonResult<String> taskResult = MkConfig.ApiRequestUtil.PostForm("/jk/ems/testtask/getPaperUsageForClientV2", MkConfig.Token, strParam, 1);
        Integer code = taskResult.getCode();
        if (code.equals(JsonResponseStatus.SUCCESS.getCode())) {
            JSONObject resultObj = JSONObject.parseObject(taskResult.getData());
            if (resultObj.containsKey("pinCodeSign")) {
                return resultObj.getString("pinCodeSign");
            }
            return "";
        }
        return null;
    }

    @Override
    public void synUploadStuOef() {
        try {
            List<Map<String, Object>> allExamTasks = this.examInfoDao.getLocalExamTasks();
            allExamTasks.forEach(t -> {
                String taskId = t.get("TaskId").toString();
                this.executeUploadStuOef(taskId);
            });
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl：synUploadStuOef Error,message={}", (Object)e.getMessage(), (Object)e);
        }
    }

    private void executeUploadStuOef(String taskId) {
        String taskPath = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, taskId).toString();
        String uploadPath = this.getTaskUploadPath(taskId);
        if (StringUtils.isNullOrEmpty(uploadPath).booleanValue() || !com.iflytek.utp.commons.util.FileUtils.exist(taskPath)) {
            return;
        }
        List<ExamineeInfo> list = this.examineeDao.getExamineeForUpload(taskId);
        for (ExamineeInfo exam : list) {
            String stuOef = Constants.ResourceContants.RESOURCE_KDXF + File.separator + taskId + File.separator + "Examinees" + File.separator + exam.getBatchNum() + File.separator + String.format("%s%s", exam.getExamineeId(), ".oef");
            File stuOefFile = new File(stuOef);
            boolean uploadState = this.examineeDao.getExamineesUploadState(taskId, exam.getExamineeId());
            if (uploadState) continue;
            String crc32 = MD5Helper.getMD5(stuOefFile);
            if (!com.iflytek.utp.commons.util.FileUtils.exist(stuOef) || stuOef.length() == 0 || stuOefFile.length() >= 0x1400000L || !crc32.equalsIgnoreCase(exam.getCrcCode())) continue;
            JsonResult<Object> jsonResult = new JsonResult();
            jsonResult = MkConfig.answerUploadType.equals("1") ? this.answerUpload(stuOef, uploadPath, taskId, crc32) : this.answerUploadForAliyun(stuOef, uploadPath, taskId, crc32);
            if (!((Boolean)jsonResult.getData()).booleanValue()) continue;
            LOGGER.info("答卷包{}上传成功：", (Object)stuOef);
            if (this.examInfoDao.getTaskStateById(taskId) != 0) continue;
            break;
        }
    }

    @Override
    public JsonResult<Map<String, Object>> getAllLocalPaper() {
        JsonResult<Map<String, Object>> jsonResult = new JsonResult<Map<String, Object>>();
        try {
            List<ExamInfoPaper> list = this.examInfoDao.getAllLocalPaper();
            HashMap<String, List<ExamInfoPaper>> result = new HashMap<String, List<ExamInfoPaper>>();
            if (!list.isEmpty()) {
                result.put("list", list);
            }
            jsonResult.setSuccess(result);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl：getAllLocalPaper Error,code={},message={}", -1, e.getMessage(), e);
            jsonResult.setFailSystemError("获取本地试卷异常，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
        }
        return jsonResult;
    }

    @Override
    public JsonResult<Map<String, Object>> getAllLocalPaperWithState() {
        int LOCAL_PAPER_EXPIRE_DAYS = 180;
        JsonResult<Map<String, Object>> jsonResult = new JsonResult<Map<String, Object>>();
        try {
            ArrayList list = this.examInfoDao.getAllLocalPaper();
            HashMap result = new HashMap();
            if (list == null || list.isEmpty()) {
                result.put("list", list == null ? new ArrayList() : list);
                jsonResult.setSuccess(result);
                return jsonResult;
            }
            String serTime = this.getServerTime();
            if (StringUtils.isNullOrEmpty(serTime).booleanValue()) {
                serTime = DateUtils.getStringDate(new Date(), "yyyy-MM-dd HH:mm:ss");
                LOGGER.warn("MkTaskServiceImpl:getAllLocalPaperWithState 服务端时间获取失败，降级使用本地时间");
            }
            List paperIds = list.stream().map(ExamInfoPaper::getPaperId).collect(Collectors.toList());
            HashMap<String, Object> param = Maps.newHashMap();
            param.put("ids", paperIds);
            param.put("clientType", Constants.getClientType());
            String strParam = JSONObject.toJSONString(param);
            JsonResult<String> paperResult = MkConfig.ApiRequestUtil.PostForm("/jk/ems/v1/paper/findByIds", MkConfig.Token, strParam, 1);
            Integer paperListResultCode = paperResult.getCode();
            if (!paperListResultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkTaskServiceImpl:paper_findByIds Error,code={},massage={}", (Object)paperListResultCode, (Object)paperResult.getMessage());
                String errMsg = paperResult.getMessage();
                try {
                    JSONObject resultObj = JSONObject.parseObject(errMsg);
                    if (resultObj != null && "QM-1000".equals(resultObj.get("ErrorCode"))) {
                        jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                    } else {
                        jsonResult.setFailBusinessError("获取任务试卷失败，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
                    }
                }
                catch (Exception ignore) {
                    jsonResult.setFailBusinessError("获取任务试卷失败，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
                }
                return jsonResult;
            }
            List<AiResPaperInfo> aiResPaperInfos = JSONObject.parseArray(paperResult.getData(), AiResPaperInfo.class);
            HashMap aiResMap = aiResPaperInfos == null ? new HashMap() : aiResPaperInfos.stream().collect(Collectors.toMap(AiResPaperInfo::getId, r -> r, (a, b) -> a));
            List<Map<String, Object>> exitPaperTask = this.examInfoDao.getLocalExamTasksDownLoaded();
            HashSet<String> usingPaperIds = new HashSet<String>();
            if (exitPaperTask != null) {
                for (Map<String, Object> task : exitPaperTask) {
                    String paperListStr;
                    Object paperListVal = task.get("PaperList");
                    if (paperListVal == null || (paperListStr = paperListVal.toString()).isEmpty()) continue;
                    try {
                        JSONArray paperArr = JSON.parseArray(paperListStr);
                        for (int i = 0; i < paperArr.size(); ++i) {
                            JSONObject paperObj = JSON.parseObject(paperArr.getString(i));
                            String pid = paperObj.getString("paperId");
                            if (StringUtils.isNullOrEmpty(pid).booleanValue()) continue;
                            usingPaperIds.add(pid);
                        }
                    }
                    catch (Exception e) {
                        LOGGER.warn("MkTaskServiceImpl:getAllLocalPaperWithState 解析PaperList失败, value={}, msg={}", (Object)paperListStr, (Object)e.getMessage());
                    }
                }
            }
            ArrayList<String> overTimePaperIds = new ArrayList<String>();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ExamInfoPaper examInfoPaper = (ExamInfoPaper)it.next();
                String paperId = examInfoPaper.getPaperId();
                if (usingPaperIds.contains(paperId)) {
                    examInfoPaper.setUsingState(true);
                } else {
                    int daysCount = DateUtils.differentDaysByMillisecend(examInfoPaper.getUpdateDate(), serTime);
                    if (daysCount >= 180) {
                        overTimePaperIds.add(paperId);
                        it.remove();
                        continue;
                    }
                    examInfoPaper.setUsingState(false);
                }
                AiResPaperInfo serPaperInfo = (AiResPaperInfo)aiResMap.get(paperId);
                boolean needsUpdate = serPaperInfo != null && this.getLocalPaperState(serPaperInfo.getPaperZipMd5(), examInfoPaper);
                examInfoPaper.setIsUpdate(needsUpdate);
            }
            if (!overTimePaperIds.isEmpty()) {
                this.deleteLocalPaper(overTimePaperIds);
            }
            result.put("list", list);
            jsonResult.setSuccess(result);
        }
        catch (Exception e) {
            LOGGER.error("MkTaskServiceImpl:getAllLocalPaperWithState Error", e);
            jsonResult.setFailSystemError("获取本地试卷状态异常，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
        }
        return jsonResult;
    }

    @Override
    public void exportStudentData(String savePath, String taskId, String taskName, String clientVersion, String userId, String schoolName) {
        LOGGER.info("[exportStudentData]::导出考试数据" + taskId);
        String destDirName = String.format("%s_%s_%s", taskName, "待上传数据", LocalDateTime.now().toString("yyyyMMdd"));
        String destTaskPath = savePath + File.separator + destDirName;
        File exportTaskFilePath = new File(destTaskPath);
        try {
            if (exportTaskFilePath.exists()) {
                com.iflytek.utp.commons.util.FileUtils.deleteDirectory(exportTaskFilePath);
            }
            exportTaskFilePath.mkdirs();
            List<ExamineeInfo> list = this.examineeDao.getAllExaminees(taskId);
            HashMap notUploadListMap = new HashMap();
            ArrayList<MkStudentSysc> commonStudentList = new ArrayList<MkStudentSysc>();
            int max = 100;
            int curCount = 0;
            Integer index = 1;
            for (ExamineeInfo info : list) {
                MkStudentSysc student = new MkStudentSysc();
                student.setStudentCode(info.getExamineeId());
                student.setPaperCode(info.getPaperCode());
                student.setClientState(info.getExamState());
                student.setClientTime(info.getReserve2());
                student.setUploadFlag(info.getUploadFlag());
                student.setCurrentFlag(0);
                if (Constants.ExamState.EXAM_SUCCESS.equals(info.getExamState()) && Constants.UploadFlag.DEFAULT.equals(info.getUploadFlag())) {
                    if (++curCount > max) {
                        Integer n = index;
                        Integer n2 = index = Integer.valueOf(index + 1);
                        curCount = 1;
                    }
                    String destOefPath = destTaskPath + File.separator + index + File.separator + "Examinees" + File.separator + info.getExamineeId();
                    File oefPathFile = new File(destOefPath);
                    oefPathFile.mkdirs();
                    String stuOef = Constants.ResourceContants.RESOURCE_KDXF + File.separator + taskId + File.separator + "Examinees" + File.separator + info.getBatchNum() + File.separator + String.format("%s%s", info.getExamineeId(), ".oef");
                    String destOef = destOefPath + File.separator + String.format("%s%s", info.getExamineeId(), ".oef");
                    com.iflytek.utp.commons.util.FileUtils.copyFileNew(new File(stuOef), new File(destOef));
                    if (!notUploadListMap.containsKey(index)) {
                        notUploadListMap.put(index, new ArrayList());
                    }
                    ((List)notUploadListMap.get(index)).add(student);
                    continue;
                }
                commonStudentList.add(student);
            }
            if (MapUtils.isEmpty(notUploadListMap)) {
                throw new BusinessError("考生答卷均已上传，无需导出数据");
            }
            LOGGER.info("[exportStudentData]::导出考试数据初始化完成,本次导出数据" + ((index - 1) * max + curCount) + "份");
            String taskDbFile = PackagePathUtil.getTaskPath(taskId);
            String uuid = UUID.randomUUID().toString();
            String uploadPath = this.getTaskUploadPath(taskId);
            LOGGER.info("[exportStudentData]::导出考试数据，上传路径" + uploadPath);
            MkExportStudentData exportStudentData = new MkExportStudentData();
            exportStudentData.setTaskId(taskId);
            exportStudentData.setTaskName(taskName);
            exportStudentData.setAnswerPath(uploadPath);
            exportStudentData.setClientVersion(clientVersion);
            exportStudentData.setClientType("2");
            exportStudentData.setGroupId(uuid);
            Date date = new Date();
            SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");
            exportStudentData.setDownloadTime(dateFormat.format(date));
            String randomPwd = KernelUtil.encryptSecretKey(userId, "");
            exportStudentData.setGroupFileCount(index);
            Integer i = 1;
            while (i <= index) {
                exportStudentData.setGroupFileSerial(i);
                exportStudentData.setStudentList(new ArrayList<MkStudentSysc>());
                if (i == 1) {
                    exportStudentData.setTaskDb3(true);
                    String destTaskDb = destTaskPath + File.separator + i + File.separator + "Task.db3";
                    com.iflytek.utp.commons.util.FileUtils.copyFileNew(new File(taskDbFile), new File(destTaskDb));
                    this.examineeDao.clearCardIdFromExaminee(destTaskDb);
                } else {
                    exportStudentData.setTaskDb3(false);
                }
                exportStudentData.getStudentList().addAll(commonStudentList);
                for (Map.Entry entry : notUploadListMap.entrySet()) {
                    if (i.equals(entry.getKey())) {
                        ((List)entry.getValue()).forEach(s -> s.setCurrentFlag(1));
                    } else {
                        ((List)entry.getValue()).forEach(s -> s.setCurrentFlag(0));
                    }
                    exportStudentData.getStudentList().addAll((Collection)entry.getValue());
                }
                String destTaskJson = destTaskPath + File.separator + i + File.separator + "task.json";
                if (com.iflytek.utp.commons.util.FileUtils.writeTxt(destTaskJson, JSON.toJSONString(exportStudentData), "UTF-8")) {
                    String destZipFile = destTaskPath + File.separator + taskName + "_" + schoolName + "_" + i + "_" + index + ".zip";
                    LOGGER.info("[exportStudentData]::导出考试数据开始压包");
                    boolean zipR = KernelUtil.compress(destTaskPath + File.separator + i + File.separator + "*", destZipFile, randomPwd, "7z");
                    LOGGER.info("[exportStudentData]::导出考试数据压包完成");
                    if (!zipR) {
                        throw new BusinessError("压缩导出数据失败");
                    }
                } else {
                    throw new BusinessError("保存Json数据失败");
                }
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(destTaskPath + File.separator + i);
                Integer n = i;
                Integer n3 = i = Integer.valueOf(i + 1);
            }
            LOGGER.info("[exportStudentData]::导出考试数据结束");
        }
        catch (BusinessError be) {
            throw be;
        }
        catch (Exception ex) {
            LOGGER.error(Arrays.toString(ex.getStackTrace()));
            throw new BusinessError("导出数据失败，可能是磁盘空间不足导致，请确认后重试。");
        }
        finally {
            if (exportTaskFilePath.exists()) {
                exportTaskFilePath.delete();
            }
        }
    }

    @Override
    public JsonResult<Boolean> deleteLocalPaper(List<String> paperIds) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        String paperCachePath = Constants.ResourceContants.RESOURCE_PAPERLIST;
        try {
            boolean result = this.examInfoDao.deleteLocalPaper(paperIds);
            if (result) {
                for (String paperId : paperIds) {
                    File paperFile = new File(paperCachePath + File.separator + paperId);
                    if (!paperFile.exists()) continue;
                    com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(paperFile);
                }
                jsonResult.setSuccess(true);
            } else {
                jsonResult.setFailBusinessError("本地试卷删除失败，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
            }
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl：deleteLocalPaper Error,code={},message={}", -1, e.getMessage(), e);
            jsonResult.setFailSystemError("本地试卷删除失败，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
        }
        return jsonResult;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public JsonResult<Map<String, Object>> importOutLinePaper(String outlinePath) {
        long fileSize;
        String tempPath = Constants.ResourceContants.RESOURCES_TEMP + File.separator + "importPaperTemp";
        String paperListPath = Constants.ResourceContants.RESOURCE_PAPERLIST;
        JsonResult<Map<String, Object>> jsonResult = new JsonResult<Map<String, Object>>();
        HashMap<String, Comparable<Boolean>> mapResult = new HashMap<String, Comparable<Boolean>>();
        File filePaperListPath = new File(paperListPath);
        File filePath = new File(outlinePath);
        long freeSpace = filePaperListPath.getFreeSpace();
        if (freeSpace / (fileSize = filePath.length()) < 3L) {
            LOGGER.info("[importOutLinePaper]磁盘空间过小。");
            jsonResult.setFailBusinessError("试卷导入失败，剩余磁盘空间过小，请清理后重试。");
            return jsonResult;
        }
        try {
            if (StringUtils.isNullOrEmpty(outlinePath).booleanValue()) {
                LOGGER.info("[importOutLinePaper]所选路径为空。");
                jsonResult.setFailBusinessError("试卷导入失败，请重试；若仍无法解决，请联系服务人员处理。");
                JsonResult<Map<String, Object>> jsonResult2 = jsonResult;
                return jsonResult2;
            }
            if (!KernelUtil.unCompress(outlinePath, tempPath, "ZmzxMDYMMDQ2UWYxYTQ3NTA5MDQyOTY0MjRkNGM5YTg").booleanValue()) {
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(tempPath);
                LOGGER.error("MkSerTaskServiceImpl:importOutLinePaper Error,massage=导入本地试卷失败！");
                jsonResult.setFailBusinessError("所选试卷包解压失败！");
                JsonResult<Map<String, Object>> jsonResult3 = jsonResult;
                return jsonResult3;
            }
            String papersInfo = com.iflytek.utp.commons.util.FileUtils.readFileToString(new File(tempPath + File.separator + "paper.json"), "utf-8");
            JSONArray paperList = JSONArray.parseArray(papersInfo);
            List<ExamInfoPaper> listExamPaper = this.examInfoDao.getAllLocalPaper();
            ArrayList<ExamInfoPaper> listInsertPaper = new ArrayList<ExamInfoPaper>();
            ArrayList<ExamInfoPaper> listUpdatePaper = new ArrayList<ExamInfoPaper>();
            int importCount = 0;
            for (int i = 0; i < paperList.size(); ++i) {
                ExamInfoPaper examInfoPaper = new ExamInfoPaper();
                String serMd5Code = ((JSONObject)paperList.get(i)).get("fileMd5").toString();
                String paperId = ((JSONObject)paperList.get(i)).get("paperId").toString();
                String paperCode = ((JSONObject)paperList.get(i)).get("paperCode").toString();
                String fileUrl = ((JSONObject)paperList.get(i)).get("fileUrl").toString();
                String savePathDir = Constants.ResourceContants.RESOURCE_PAPERLIST + File.separator + paperId;
                ExamInfoPaper localPaperInfo = listExamPaper.stream().filter(x -> x.getPaperId().equals(paperId)).findFirst().orElse(null);
                boolean flag = true;
                boolean isInsert = true;
                String paperCreateData = "";
                if (localPaperInfo != null) {
                    flag = this.getLocalPaperState(serMd5Code, localPaperInfo);
                    isInsert = false;
                    paperCreateData = localPaperInfo.getCreateDate();
                }
                if (flag) {
                    String paperUnzipTemp;
                    File paperUnzipTempFile;
                    LOGGER.info("开始导入试卷包，paperCode:{}", (Object)paperId);
                    String fileMd5 = MD5Helper.getMD5(new File(tempPath + File.separator + fileUrl));
                    if (serMd5Code.isEmpty()) {
                        serMd5Code = fileMd5;
                    }
                    if (!fileMd5.equals(serMd5Code)) {
                        LOGGER.error("MkSerTaskServiceImpl:importOutLinePaper Error,massage=试卷包导入后md5校验不一致！，试卷id：{}", (Object)paperId);
                        jsonResult.setFailBusinessError("任务下载失败，请尝试重新下载；若仍无法解决，请联系服务人员处理。");
                        JsonResult<Map<String, Object>> jsonResult4 = jsonResult;
                        return jsonResult4;
                    }
                    String paperCodeMd5 = MD5Helper.getMD5(paperCode);
                    String randomSalt = paperCodeMd5.length() > 6 ? paperCodeMd5.substring(0, 6) : paperCodeMd5;
                    com.iflytek.utp.commons.util.FileUtils.createNotExistsDirs(savePathDir);
                    String destPaperPath = paperListPath + File.separator + fileUrl;
                    File destPaperFile = new File(destPaperPath);
                    if (destPaperFile.exists()) {
                        destPaperFile.delete();
                    }
                    if ((paperUnzipTempFile = new File(paperUnzipTemp = tempPath + File.separator + "paperUnzipTemp_" + paperId)).exists()) {
                        com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(paperUnzipTempFile);
                    }
                    paperUnzipTempFile.mkdirs();
                    String srcPaperFile = tempPath + File.separator + fileUrl;
                    String zipPwd = CommUtils.getZipPassword(new File(srcPaperFile));
                    if (!Zip4jUtils.deCompress(srcPaperFile, paperUnzipTemp, zipPwd)) {
                        LOGGER.error("MkSerTaskServiceImpl:importOutLinePaper Error,massage=试卷包解压失败！paperId:{}", (Object)paperId);
                        com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(paperUnzipTemp);
                        jsonResult.setFailBusinessError("试卷导入失败，请重试；若仍无法解决，请联系服务人员处理。");
                        JsonResult<Map<String, Object>> jsonResult5 = jsonResult;
                        return jsonResult5;
                    }
                    File paperDir = new File(paperUnzipTemp, paperId);
                    if (!this.writeItemXmlFiles(paperDir)) {
                        com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(paperUnzipTemp);
                        jsonResult.setFailBusinessError("试卷导入失败，请重试；若仍无法解决，请联系服务人员处理。");
                        JsonResult<Map<String, Object>> jsonResult6 = jsonResult;
                        return jsonResult6;
                    }
                    String curPaperPwd = KernelUtil.encryptSecretKey(paperCode, randomSalt);
                    if (!KernelUtil.compress(paperUnzipTemp + File.separator + paperId + File.separator + "*", destPaperPath, curPaperPwd, "7z").booleanValue()) {
                        com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(paperUnzipTemp);
                        com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(tempPath);
                        LOGGER.error("MkSerTaskServiceImpl:importOutLinePaper Error,massage=本地试卷使用动态密码加密失败！");
                        jsonResult.setFailBusinessError("试卷导入失败，请重试；若仍无法解决，请联系服务人员处理。");
                        JsonResult<Map<String, Object>> jsonResult7 = jsonResult;
                        return jsonResult7;
                    }
                    com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(paperUnzipTemp);
                    examInfoPaper.setPaperId(paperId);
                    examInfoPaper.setPaperCode(paperCode);
                    examInfoPaper.setMd5Code(serMd5Code);
                    examInfoPaper.setPaperName(((JSONObject)paperList.get(i)).get("paperName").toString());
                    examInfoPaper.setTemplateCode(((JSONObject)paperList.get(i)).get("paperTemplateCode").toString());
                    examInfoPaper.setFileUrl(fileUrl);
                    examInfoPaper.setSalt(randomSalt);
                    examInfoPaper.setSize("");
                    examInfoPaper.setSerDownloadDate("");
                    examInfoPaper.setSerUpdateDate("");
                    examInfoPaper.setResType(0);
                    Date paperModifiedDate = new Date(destPaperFile.lastModified());
                    String paperModifiedStr = DateUtils.getStringDate(paperModifiedDate, "yyy-MM-dd HH:mm:ss");
                    examInfoPaper.setUpdateDate(paperModifiedStr);
                    if (isInsert) {
                        examInfoPaper.setCreateDate(DateUtils.getStringDate(DateTime.now().toDate(), "yyyy-MM-dd HH:mm:ss"));
                        listInsertPaper.add(examInfoPaper);
                    } else {
                        examInfoPaper.setCreateDate(paperCreateData);
                        listUpdatePaper.add(examInfoPaper);
                    }
                    ++importCount;
                    LOGGER.info("[importOutLinePaper]导入试卷包完毕。试卷code{}", (Object)paperCode);
                    continue;
                }
                LOGGER.info("[importOutLinePaper]{}导入本地缓存试卷。", (Object)paperCode);
            }
            boolean insetResult = true;
            if (!listUpdatePaper.isEmpty()) {
                insetResult = this.examInfoDao.batchUpdateLocalPaper(listUpdatePaper);
            }
            if (!listInsertPaper.isEmpty()) {
                insetResult = this.examInfoDao.batchInsertLocalPaper(listInsertPaper);
            }
            if (!insetResult) {
                LOGGER.error("MkSerTaskServiceImpl:importOutLinePaper Error,massage=导入本地试卷失败！");
                jsonResult.setFailBusinessError("试卷导入失败，请重试；若仍无法解决，请联系服务人员处理。");
                JsonResult<Map<String, Object>> jsonResult8 = jsonResult;
                return jsonResult8;
            }
            mapResult.put("result", Boolean.valueOf(true));
            mapResult.put("count", Integer.valueOf(importCount));
            jsonResult.setSuccess(mapResult);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:importOutLinePaper Error,massage={}", (Object)e.getMessage());
            jsonResult.setFailBusinessError("试卷导入失败，请重试；若仍无法解决，请联系服务人员处理。");
        }
        finally {
            if (com.iflytek.utp.commons.util.FileUtils.exist(tempPath)) {
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(tempPath);
            }
        }
        return jsonResult;
    }

    private boolean getLocalPaperState(String serMd5Code, ExamInfoPaper examPaper) {
        File localPaper;
        long lastModified;
        Date date;
        String fileUrl;
        boolean flag = true;
        if (serMd5Code.isEmpty()) {
            return true;
        }
        if (examPaper.getMd5Code() != null && examPaper.getMd5Code().equals(serMd5Code) && !(fileUrl = examPaper.getFileUrl()).isEmpty() && DateUtils.getStringDate(date = new Date(lastModified = (localPaper = new File(Constants.ResourceContants.RESOURCE_PAPERLIST + File.separator + fileUrl)).lastModified()), "yyy-MM-dd HH:mm:ss").equals(examPaper.getUpdateDate())) {
            String randomPwd = KernelUtil.encryptSecretKey(examPaper.getPaperCode(), examPaper.getSalt());
            if (KernelUtil.verifyFileDamage(localPaper.toString(), randomPwd)) {
                flag = false;
            }
        }
        return flag;
    }

    private static void classListSort(List<Map<String, String>> list) {
        Collections.sort(list, new Comparator<Map<String, String>>(){

            @Override
            public int compare(Map<String, String> o1, Map<String, String> o2) {
                String gradeCode1 = o1.get("gradeCode");
                String gradeCode2 = o2.get("gradeCode");
                String className1 = o1.get("className");
                String className2 = o2.get("className");
                Collator instance = Collator.getInstance(Locale.CHINA);
                if (gradeCode1.equals(gradeCode2)) {
                    return className1.compareTo(className2);
                }
                return instance.compare(gradeCode1, gradeCode2);
            }
        });
    }

    @Override
    public JsonResult<Boolean> getLocalPaperExistState(List<String> lstPaper) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        String paperListPath = Constants.ResourceContants.RESOURCE_PAPERLIST;
        try {
            for (String paperStr : lstPaper) {
                JSONObject paper = JSONObject.parseObject(paperStr);
                String curPaperPath = paperListPath + File.separator + paper.get("paperId") + File.separator + "paperitem.zip";
                if (com.iflytek.utp.commons.util.FileUtils.exist(curPaperPath)) continue;
                jsonResult.setSuccess(false);
                return jsonResult;
            }
            jsonResult.setSuccess(true);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:getLocalPaperExistState Error,massage={}", (Object)e.getMessage());
            jsonResult.setFailBusinessError("获取本地试卷状态失败，请重试；若仍无法解决，请联系服务人员处理。");
        }
        return jsonResult;
    }

    private String getExamPhaseCodes() {
        Object examPhaseCodes;
        File configFile = new File(Constants.ResourceContants.APP_CONFIG_FILE);
        Map mConfig = new HashMap();
        if (configFile.exists()) {
            try (FileInputStream in = new FileInputStream(configFile);){
                byte[] fileContent = new byte[(int)configFile.length()];
                in.read(fileContent);
                mConfig = JSON.parseObject(new String(fileContent, StandardCharsets.UTF_8));
            }
            catch (IOException e) {
                LOGGER.error(e.getMessage(), e);
                throw new BusinessError("修改app.json文件时发生错误");
            }
        }
        return (examPhaseCodes = mConfig.get("ExamPhaseCodes")) != null ? examPhaseCodes.toString() : "";
    }

    @Override
    public HSSFWorkbook exportStuExamList(String task, Integer successNum, Integer failNum, Integer allexamNum) {
        Cell singleCell;
        int j;
        Row row;
        int i;
        JSONObject jsonObject = JSONObject.parseObject(task);
        HSSFWorkbook workbook = new HSSFWorkbook();
        HSSFSheet sheet1 = null;
        sheet1 = MkConfig.periodType.equals("1") ? workbook.createSheet("测试详情") : workbook.createSheet("考试详情");
        CellRangeAddress firstRegion = new CellRangeAddress(0, 0, 0, 4);
        CellRangeAddress secondRegion = new CellRangeAddress(1, 1, 0, 4);
        CellRangeAddress thirdRegion = new CellRangeAddress(2, 2, 0, 4);
        sheet1.addMergedRegion(firstRegion);
        sheet1.addMergedRegion(secondRegion);
        sheet1.addMergedRegion(thirdRegion);
        sheet1.setColumnWidth(0, 5120);
        sheet1.setColumnWidth(1, 3840);
        sheet1.setColumnWidth(2, 5120);
        sheet1.setColumnWidth(3, 7680);
        sheet1.setColumnWidth(4, 2560);
        HSSFCellStyle cellStyle = workbook.createCellStyle();
        HSSFFont font = workbook.createFont();
        font.setFontName("微软雅黑");
        font.setFontHeightInPoints((short)10);
        cellStyle.setBorderBottom(BorderStyle.THIN);
        cellStyle.setBorderLeft(BorderStyle.THIN);
        cellStyle.setBorderRight(BorderStyle.THIN);
        cellStyle.setBorderTop(BorderStyle.THIN);
        cellStyle.setBottomBorderColor(HSSFColor.HSSFColorPredefined.BLACK.getIndex());
        cellStyle.setTopBorderColor(HSSFColor.HSSFColorPredefined.BLACK.getIndex());
        cellStyle.setLeftBorderColor(HSSFColor.HSSFColorPredefined.BLACK.getIndex());
        cellStyle.setRightBorderColor(HSSFColor.HSSFColorPredefined.BLACK.getIndex());
        cellStyle.setAlignment(HorizontalAlignment.CENTER);
        cellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        cellStyle.setFont(font);
        HSSFCellStyle leftCellStyle = workbook.createCellStyle();
        leftCellStyle.setBorderBottom(BorderStyle.THIN);
        leftCellStyle.setBorderLeft(BorderStyle.THIN);
        leftCellStyle.setBorderRight(BorderStyle.THIN);
        leftCellStyle.setBorderTop(BorderStyle.THIN);
        leftCellStyle.setBottomBorderColor(HSSFColor.HSSFColorPredefined.BLACK.getIndex());
        leftCellStyle.setTopBorderColor(HSSFColor.HSSFColorPredefined.BLACK.getIndex());
        leftCellStyle.setLeftBorderColor(HSSFColor.HSSFColorPredefined.BLACK.getIndex());
        leftCellStyle.setRightBorderColor(HSSFColor.HSSFColorPredefined.BLACK.getIndex());
        leftCellStyle.setAlignment(HorizontalAlignment.LEFT);
        leftCellStyle.setWrapText(true);
        leftCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        leftCellStyle.setFont(font);
        HSSFCellStyle headerCellStyle = workbook.createCellStyle();
        headerCellStyle.setBorderBottom(BorderStyle.THIN);
        headerCellStyle.setBorderLeft(BorderStyle.THIN);
        headerCellStyle.setBorderRight(BorderStyle.THIN);
        headerCellStyle.setBorderTop(BorderStyle.THIN);
        headerCellStyle.setBottomBorderColor(HSSFColor.HSSFColorPredefined.BLACK.getIndex());
        headerCellStyle.setTopBorderColor(HSSFColor.HSSFColorPredefined.BLACK.getIndex());
        headerCellStyle.setLeftBorderColor(HSSFColor.HSSFColorPredefined.BLACK.getIndex());
        headerCellStyle.setRightBorderColor(HSSFColor.HSSFColorPredefined.BLACK.getIndex());
        headerCellStyle.setAlignment(HorizontalAlignment.CENTER);
        headerCellStyle.setVerticalAlignment(VerticalAlignment.CENTER);
        headerCellStyle.setFont(font);
        headerCellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        headerCellStyle.setFillForegroundColor(HSSFColor.HSSFColorPredefined.BLUE_GREY.getIndex());
        Cell taskNameCell = sheet1.createRow(0).createCell(0);
        taskNameCell.setCellValue(jsonObject.getString("taskName"));
        taskNameCell.setCellStyle(cellStyle);
        Cell taskInfoCell = sheet1.createRow(1).createCell(0);
        StrBuilder strBuilder = new StrBuilder();
        int taskType = jsonObject.getInteger("taskType");
        if (taskType != Constants.MkSourcePlanType.TASK) {
            strBuilder.append("监考老师：" + jsonObject.getString("teachers"));
        }
        strBuilder.append("\r\n");
        if (MkConfig.periodType.equals("1")) {
            strBuilder.append("可测试时间：" + (taskType == Constants.MkSourcePlanType.TASK ? "随时" : jsonObject.getString("startTime")));
            strBuilder.append("\r\n");
            strBuilder.append("测试班级：" + jsonObject.getString("strClassNames"));
        } else {
            strBuilder.append("可考试时间：" + (taskType == Constants.MkSourcePlanType.TASK ? "随时" : jsonObject.getString("startTime")));
            strBuilder.append("\r\n");
            strBuilder.append("考试班级：" + jsonObject.getString("strClassNames"));
        }
        strBuilder.append("\r\n");
        strBuilder.append("创建时间：" + jsonObject.getString("createTime"));
        taskInfoCell.setCellValue(strBuilder.toString());
        sheet1.getRow(1).setHeightInPoints(100.0f);
        taskInfoCell.setCellStyle(leftCellStyle);
        String taskReportStr = String.format("考生详情：总人数 %s人 | 考试成功 %s人 | 考试失败 %s人 | 未考 %s人", allexamNum, successNum, failNum, allexamNum - successNum - failNum);
        if (MkConfig.periodType.equals("1")) {
            taskReportStr = String.format("学生详情：总人数 %s人 | 测试成功 %s人 | 测试失败 %s人 | 未测 %s人", allexamNum, successNum, failNum, allexamNum - successNum - failNum);
        }
        Cell taskReportCell = sheet1.createRow(2).createCell(0);
        taskReportCell.setCellValue(taskReportStr);
        taskReportCell.setCellStyle(leftCellStyle);
        for (i = firstRegion.getFirstRow(); i <= firstRegion.getLastRow(); ++i) {
            row = CellUtil.getRow(i, sheet1);
            for (j = firstRegion.getFirstColumn(); j <= firstRegion.getLastColumn(); ++j) {
                singleCell = CellUtil.getCell(row, j);
                singleCell.setCellStyle(cellStyle);
            }
        }
        for (i = secondRegion.getFirstRow(); i <= secondRegion.getLastRow(); ++i) {
            row = CellUtil.getRow(i, sheet1);
            for (j = secondRegion.getFirstColumn(); j <= secondRegion.getLastColumn(); ++j) {
                singleCell = CellUtil.getCell(row, j);
                singleCell.setCellStyle(leftCellStyle);
            }
        }
        for (i = thirdRegion.getFirstRow(); i <= thirdRegion.getLastRow(); ++i) {
            row = CellUtil.getRow(i, sheet1);
            for (j = thirdRegion.getFirstColumn(); j <= thirdRegion.getLastColumn(); ++j) {
                singleCell = CellUtil.getCell(row, j);
                singleCell.setCellStyle(leftCellStyle);
            }
        }
        Cell studentNameHeaderCell = sheet1.createRow(3).createCell(0);
        Cell studentNoHeaderCell = sheet1.getRow(3).createCell(1);
        Cell studentExamTimeHeaderCell = sheet1.getRow(3).createCell(2);
        Cell studentClassNameHeaderCell = sheet1.getRow(3).createCell(3);
        Cell studentExamStateHeaderCell = sheet1.getRow(3).createCell(4);
        studentNameHeaderCell.setCellValue("姓名");
        if (MkConfig.periodType.equals("1")) {
            studentNoHeaderCell.setCellValue("学号");
            studentExamTimeHeaderCell.setCellValue("测试时间");
        } else {
            studentNoHeaderCell.setCellValue("考号");
            studentExamTimeHeaderCell.setCellValue("考试时间");
        }
        studentClassNameHeaderCell.setCellValue("班级");
        studentExamStateHeaderCell.setCellValue("状态");
        studentNameHeaderCell.setCellStyle(headerCellStyle);
        studentNoHeaderCell.setCellStyle(headerCellStyle);
        studentExamTimeHeaderCell.setCellStyle(headerCellStyle);
        studentClassNameHeaderCell.setCellStyle(headerCellStyle);
        studentExamStateHeaderCell.setCellStyle(headerCellStyle);
        JsonResult<Map<String, Object>> mapJsonResult = this.getLocalTaskStudents(jsonObject.getString("taskId"), "", "", 999, 1);
        if (mapJsonResult.getCode().equals(JsonResponseStatus.SUCCESS.getCode())) {
            ArrayList arrayList = (ArrayList)mapJsonResult.getData().get("list");
            for (int i2 = 0; i2 < arrayList.size(); ++i2) {
                Cell studentNameCell = sheet1.createRow(i2 + 4).createCell(0);
                Cell studentNoCell = sheet1.createRow(i2 + 4).createCell(1);
                Cell studentExamTimeCell = sheet1.createRow(i2 + 4).createCell(2);
                Cell studentClassNameCell = sheet1.createRow(i2 + 4).createCell(3);
                Cell studentExamStateCell = sheet1.createRow(i2 + 4).createCell(4);
                studentNameCell.setCellStyle(cellStyle);
                studentNoCell.setCellStyle(cellStyle);
                studentExamTimeCell.setCellStyle(cellStyle);
                studentClassNameCell.setCellStyle(cellStyle);
                studentExamStateCell.setCellStyle(cellStyle);
                studentNameCell.setCellValue(((Map)arrayList.get(i2)).get("studentName").toString());
                studentNoCell.setCellValue(((Map)arrayList.get(i2)).get("studentCode").toString());
                Object examTime = ((Map)arrayList.get(i2)).get("examTime");
                if (examTime == null) {
                    studentExamTimeCell.setCellValue("--");
                } else {
                    studentExamTimeCell.setCellValue(examTime.toString());
                }
                studentClassNameCell.setCellValue(((Map)arrayList.get(i2)).get("className").toString());
                int examState = Integer.parseInt(((Map)arrayList.get(i2)).get("examState").toString());
                if (MkConfig.periodType.equals("1")) {
                    if (examState == Constants.ExamState.DEFAULT) {
                        studentExamStateCell.setCellValue("未测");
                        continue;
                    }
                    if (examState == Constants.ExamState.EXAM_SUCCESS) {
                        studentExamStateCell.setCellValue("测试成功");
                        continue;
                    }
                    studentExamStateCell.setCellValue("测试失败");
                    continue;
                }
                if (examState == Constants.ExamState.DEFAULT) {
                    studentExamStateCell.setCellValue("未考");
                    continue;
                }
                if (examState == Constants.ExamState.EXAM_SUCCESS) {
                    studentExamStateCell.setCellValue("考试成功");
                    continue;
                }
                studentExamStateCell.setCellValue("考试失败");
            }
        }
        return workbook;
    }

    @Override
    public JsonResult<List<ExamTaskJpSchedule>> getTaskProcessingInfo(List<String> taskIds) {
        JsonResult<List<ExamTaskJpSchedule>> jsonResult = new JsonResult<List<ExamTaskJpSchedule>>();
        ArrayList<ExamTaskJpSchedule> taskProcessingList = Lists.newArrayList();
        try {
            HashMap<String, String> param = Maps.newHashMap();
            String taskIdStr = String.join((CharSequence)",", taskIds);
            param.put("taskIds", taskIdStr);
            String strParam = JSONObject.toJSONString(param);
            JsonResult<String> result = MkConfig.ApiRequestUtil.PostForm("/jk/ems/exam/getTaskProcessingInfo", MkConfig.Token, strParam, 1);
            Integer resultCode = result.getCode();
            if (!resultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkSerTaskServiceImpl:getTaskProcessingInfo Error,code={},massage={}", (Object)resultCode, (Object)result.getMessage());
            } else {
                JSONArray taskProList = JSONArray.parseArray(result.getData());
                for (int i = 0; i < taskProList.size(); ++i) {
                    ExamTaskJpSchedule mkPaperInfo = JSONObject.parseObject(taskProList.getString(i), ExamTaskJpSchedule.class);
                    taskProcessingList.add(mkPaperInfo);
                }
            }
            jsonResult.setSuccess(taskProcessingList);
        }
        catch (Exception e) {
            LOGGER.error("MkTaskServiceImpl:getTaskProcessingInfo Error,Massage:{}", (Object)e.getMessage(), (Object)e);
        }
        return jsonResult;
    }

    public Map<String, Object> synchronizeOssToken(String objectPath, String taskId, boolean isFlush) {
        int OSS_TOKEN_CACHE_TTL_MINUTES = 50;
        HashMap<String, Object> ossConfig = new HashMap<String, Object>();
        try {
            RMapCache mapCache;
            Object cached;
            if (!MkConfig.answerUploadType.equals("0")) {
                return ossConfig;
            }
            if (!isFlush && (cached = (mapCache = this.redissonClient.getMapCache("oss_token_data")).get(taskId)) != null) {
                JSONObject jsonObject = JSON.parseObject(cached.toString());
                this.extractOssCredentials(jsonObject, ossConfig);
                LOGGER.debug("MkTaskServiceImpl::synchronizeOssToken 从缓存获取Token成功, taskId={}", (Object)taskId);
                return ossConfig;
            }
            LOGGER.info("MkTaskServiceImpl::synchronizeOssToken 请求远端Token, taskId={}, isFlush={}", (Object)taskId, (Object)isFlush);
            String key = TokenUtil.getOssAuthKey(objectPath + "/");
            HashMap<String, String> param = Maps.newHashMap();
            param.put("key", key);
            JsonResult<String> result = MkConfig.ApiRequestUtil.PostForm("/jk/user/user/sts/url/ticket", MkConfig.Token, JsonUtil.toJsonString(param), 1);
            Integer resultCode = result.getCode();
            if (!resultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkTaskServiceImpl::synchronizeOssToken 远端请求失败, resultCode={}", (Object)resultCode);
            } else {
                String serData = result.getData();
                JSONObject jsonObject = JSON.parseObject(serData);
                this.extractOssCredentials(jsonObject, ossConfig);
                RMapCache<String, String> mapCache2 = this.redissonClient.getMapCache("oss_token_data");
                mapCache2.put(taskId, serData, 50L, TimeUnit.MINUTES);
                LOGGER.info("MkTaskServiceImpl::synchronizeOssToken Token已缓存, taskId={}, ttl={}min", (Object)taskId, (Object)50);
            }
        }
        catch (Exception e) {
            LOGGER.error("MkTaskServiceImpl::synchronizeOssToken Error, taskId={}", (Object)taskId, (Object)e);
        }
        return ossConfig;
    }

    private void extractOssCredentials(JSONObject jsonObject, Map<String, Object> ossConfig) {
        ossConfig.put("AccessKeyId", jsonObject.getString("AccessKeyId"));
        ossConfig.put("AccessKeySecret", jsonObject.getString("AccessKeySecret"));
        ossConfig.put("SecurityToken", jsonObject.getString("SecurityToken"));
    }

    private boolean handleSinglePaper(MkPaperInfo mkPaperInfo, List<ExamInfoPaper> listInsertExamPaper, List<ExamInfoPaper> listUpdateExamPaper, Map<String, String> firstPaperInfoMap, JsonResult<Map<String, String>> jsonResult) throws IOException {
        String paperId = mkPaperInfo.getPaperId();
        String paperCode = mkPaperInfo.getPaperCode();
        HashMap<String, Object> param = Maps.newHashMap();
        param.put("ids", Collections.singletonList(paperId));
        param.put("clientType", Constants.getClientType());
        String strParam = JSONObject.toJSONString(param);
        JsonResult<String> paperResult = MkConfig.ApiRequestUtil.PostForm("/jk/ems/v1/paper/findByIds", MkConfig.Token, strParam, 1);
        Integer paperListResultCode = paperResult.getCode();
        if (!paperListResultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
            LOGGER.error("MkSerTaskServiceImpl:paper_findByIds Error,code={},massage={}", (Object)paperListResultCode, (Object)paperResult.getMessage());
            try {
                JSONObject resultObj = JSONObject.parseObject(paperResult.getMessage());
                if (resultObj != null && "QM-1000".equals(resultObj.get("ErrorCode"))) {
                    jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                } else {
                    jsonResult.setFailBusinessError("获取任务试卷失败，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
                }
            }
            catch (Exception ignore) {
                jsonResult.setFailBusinessError("获取任务试卷失败，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
            }
            return false;
        }
        List<AiResPaperInfo> aiResPaperInfos = JSONObject.parseArray(paperResult.getData(), AiResPaperInfo.class);
        if (aiResPaperInfos == null || aiResPaperInfos.isEmpty()) {
            LOGGER.error("MkSerTaskServiceImpl:paper_findByIds 返回为空, paperId={}", (Object)paperId);
            jsonResult.setFailBusinessError("获取任务试卷失败，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
            return false;
        }
        AiResPaperInfo aiResPaperInfo = aiResPaperInfos.get(0);
        String baseUrl = aiResPaperInfo.getBaseUrl();
        String baseSign = aiResPaperInfo.getBaseSign();
        String paperTemplateCode = aiResPaperInfo.getTemplateCode();
        String paperZipMd5 = aiResPaperInfo.getPaperZipMd5();
        String paperName = aiResPaperInfo.getName();
        String paperZipSize = aiResPaperInfo.getPaperZipSize();
        String personalPaperType = aiResPaperInfo.getPersonalPaperType();
        ExamInfoPaper localPaperInfo = this.examInfoDao.getPaperForPaperCode(paperCode);
        boolean needUpdate = true;
        boolean isInsert = true;
        String paperCreateData = "";
        if (localPaperInfo != null) {
            needUpdate = this.getLocalPaperState(paperZipMd5, localPaperInfo);
            isInsert = false;
            paperCreateData = localPaperInfo.getCreateDate();
        }
        if (!needUpdate) {
            LOGGER.info("试卷包{}，本地已经存在，启用本地缓存试卷。", (Object)paperCode);
            if (firstPaperInfoMap.isEmpty()) {
                firstPaperInfoMap.put("paperId", paperId);
                firstPaperInfoMap.put("personalPaperType", personalPaperType);
            }
            return true;
        }
        LOGGER.info("开始下载考试包，试卷名称:{}，试卷code:{}", (Object)paperName, (Object)paperCode);
        JSONArray itemIdsList = JSONArray.parseArray(aiResPaperInfo.getItems());
        ArrayList<String> itemIds = new ArrayList<String>();
        for (Object object : itemIdsList) {
            JSONObject jsonObject = (JSONObject)object;
            itemIds.add(jsonObject.getString("id"));
        }
        long itemsStart = System.currentTimeMillis();
        List<MkItemConvertDto> itemsLst = this.getItemsInfo(itemIds, paperTemplateCode);
        LOGGER.info("[耗时统计] handleSinglePaper 获取并转换试题 paperCode={} 耗时={}ms, 试题数={}", paperCode, System.currentTimeMillis() - itemsStart, itemIds.size());
        if (itemsLst.isEmpty()) {
            LOGGER.error("MkSerTaskServiceImpl:handleSinglePaper Error, massage={}", (Object)"未获取到试题！");
            jsonResult.setFailBusinessError("任务下载失败，请重新下载；若仍无法解决，请联系服务人员处理。");
            return false;
        }
        String downloadUrl = String.format("%spaper.zip%s", baseUrl, baseSign);
        String saveTempPath = Constants.ResourceContants.RESOURCE_KDXF + File.separator + "downloadTempPath" + File.separator + "Papers" + File.separator + System.currentTimeMillis();
        String saveTempZip = saveTempPath + File.separator + "paper.zip";
        String savePath = Constants.ResourceContants.RESOURCE_PAPERLIST + File.separator + paperId + File.separator + "paperitem.zip";
        File paperFile = new File(savePath);
        if (paperFile.exists()) {
            paperFile.delete();
        }
        if (com.iflytek.utp.commons.util.FileUtils.exist(saveTempZip)) {
            com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(saveTempZip);
        }
        long downloadStart = System.currentTimeMillis();
        HttpUtil.httpGet(downloadUrl, saveTempZip);
        LOGGER.info("[耗时统计] handleSinglePaper 下载试卷包paper.zip paperCode={} 耗时={}ms", (Object)paperCode, (Object)(System.currentTimeMillis() - downloadStart));
        String zipPwd = CommUtils.getZipPassword(new File(saveTempZip));
        long deCompressStart = System.currentTimeMillis();
        if (!Zip4jUtils.deCompress(saveTempZip, saveTempPath, zipPwd)) {
            LOGGER.error("MkSerTaskServiceImpl:handleSinglePaper Error, massage={}", (Object)"试卷包不完整或解压失败！");
            jsonResult.setFailBusinessError("任务下载失败，请重新下载；若仍无法解决，请联系服务人员处理。");
            com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(saveTempPath);
            return false;
        }
        LOGGER.info("[耗时统计] handleSinglePaper 解压试卷包 paperCode={} 耗时={}ms", (Object)paperCode, (Object)(System.currentTimeMillis() - deCompressStart));
        com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(saveTempZip);
        String paperFilesPath = saveTempPath + File.separator + paperId + File.separator;
        String universalFile = paperFilesPath + "universal.json";
        if (!com.iflytek.utp.commons.util.FileUtils.exist(universalFile)) {
            LOGGER.error("MkSerTaskServiceImpl:handleSinglePaper Error,massage= 缺失universal.json文件！");
            jsonResult.setFailBusinessError("任务下载失败，请尝试重新下载；若仍无法解决，请联系服务人员处理。");
            return false;
        }
        for (MkItemConvertDto mkItemConvertDto : itemsLst) {
            String itemId = mkItemConvertDto.getItemId();
            String xmlContent = mkItemConvertDto.getItemXmlData();
            String itemFilePath = paperFilesPath + itemId + File.separator + "item.xml";
            com.iflytek.utp.commons.util.FileUtils.writeStringToFile(new File(itemFilePath), xmlContent, StandardCharsets.UTF_8);
        }
        String paperCodeMd5 = MD5Helper.getMD5(paperCode);
        String randomSalt = paperCodeMd5.length() > 6 ? paperCodeMd5.substring(0, 6) : paperCodeMd5;
        String curPaperPwd = KernelUtil.encryptSecretKey(paperCode, randomSalt);
        long compressStart = System.currentTimeMillis();
        if (!KernelUtil.compress(paperFilesPath + "*", savePath, curPaperPwd, "7z").booleanValue()) {
            LOGGER.error("MkSerTaskServiceImpl:handleSinglePaper Error,massage=本地试卷使用动态密码加密失败！");
            jsonResult.setFailBusinessError("任务下载失败，请尝试重新下载；若仍无法解决，请联系服务人员处理。");
            return false;
        }
        LOGGER.info("[耗时统计] handleSinglePaper 压缩paperitem.zip paperCode={} 耗时={}ms", (Object)paperCode, (Object)(System.currentTimeMillis() - compressStart));
        Date paperModifiedDate = new Date(paperFile.lastModified());
        String paperModifiedStr = DateUtils.getStringDate(paperModifiedDate, "yyy-MM-dd HH:mm:ss");
        ExamInfoPaper examInfoPaper = new ExamInfoPaper();
        examInfoPaper.setPaperId(paperId);
        examInfoPaper.setPaperCode(paperCode);
        examInfoPaper.setMd5Code(paperZipMd5);
        examInfoPaper.setPaperName(paperName);
        examInfoPaper.setTemplateCode(paperTemplateCode);
        examInfoPaper.setSalt(randomSalt);
        examInfoPaper.setSize(paperZipSize);
        examInfoPaper.setFileUrl(paperId + File.separator + "paperitem.zip");
        examInfoPaper.setUpdateDate(paperModifiedStr);
        examInfoPaper.setSerDownloadDate("");
        examInfoPaper.setSerUpdateDate("");
        examInfoPaper.setResType(0);
        if (isInsert) {
            examInfoPaper.setCreateDate(DateUtils.getStringDate(DateTime.now().toDate(), "yyyy-MM-dd HH:mm:ss"));
            listInsertExamPaper.add(examInfoPaper);
        } else {
            examInfoPaper.setCreateDate(paperCreateData);
            listUpdateExamPaper.add(examInfoPaper);
        }
        if (firstPaperInfoMap.isEmpty()) {
            firstPaperInfoMap.put("paperId", paperId);
            firstPaperInfoMap.put("personalPaperType", personalPaperType);
        }
        LOGGER.info("下载更新试卷包完毕。试卷code{}", (Object)paperCode);
        return true;
    }

    private List<MkItemConvertDto> getItemsInfo(List<String> items, String paperTemplateCode) {
        try {
            ArrayList<MkItemConvertDto> list = new ArrayList<MkItemConvertDto>();
            HashMap<String, Object> itemsParam = Maps.newHashMap();
            itemsParam.put("ids", items);
            itemsParam.put("clientType", Constants.getClientType());
            String itemsParamStr = JSONObject.toJSONString(itemsParam);
            JsonResult<String> itemListResult = MkConfig.ApiRequestUtil.PostForm("/jk/ems/v1/item/findByIds", MkConfig.Token, itemsParamStr, 1);
            Integer itemListResultCode = itemListResult.getCode();
            if (!itemListResultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkSerTaskServiceImpl: 获取试题列表 Error,code={},massage={}", (Object)itemListResultCode, (Object)itemListResult.getMessage());
                String tipsMsg = "获取试卷试题失败，请尝试重新登录；若仍无法解决，请联系服务人员处理。";
                try {
                    JSONObject resultObj = JSONObject.parseObject(itemListResult.getMessage());
                    if (resultObj != null && "QM-1000".equals(resultObj.get("ErrorCode"))) {
                        tipsMsg = resultObj.get("ErrorMessage").toString();
                    }
                }
                catch (Exception resultObj) {
                    // empty catch block
                }
                throw new BusinessError(tipsMsg);
            }
            JSONArray itemList = JSONArray.parseArray(itemListResult.getData());
            for (Object object : itemList) {
                MkItemConvertDto mkItemConvertDto = new MkItemConvertDto();
                JSONObject jsonObject = (JSONObject)object;
                mkItemConvertDto.setItemId(jsonObject.getString("id"));
                mkItemConvertDto.setItemData(jsonObject.getString("content"));
                mkItemConvertDto.setPaperTemplateCode(paperTemplateCode);
                mkItemConvertDto.setTemplateCode(jsonObject.getString("templateCode"));
                list.add(mkItemConvertDto);
            }
            HashMap<String, ArrayList<MkItemConvertDto>> convertItemsParam = Maps.newHashMap();
            convertItemsParam.put("itemList", list);
            String convertItemsParamStr = JSONObject.toJSONString(convertItemsParam);
            JsonResult<String> convertItemListResult = MkConfig.ApiRequestUtil.PostForm("/jk/resmake/paperitem/converterItem", MkConfig.Token, convertItemsParamStr, 1);
            Integer convertItemListResultCode = convertItemListResult.getCode();
            if (!convertItemListResultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkSerTaskServiceImpl: 试卷格式转换 Error,code={},massage={}", (Object)convertItemListResultCode, (Object)convertItemListResult.getMessage());
                JSONObject resultObj = JSONObject.parseObject(convertItemListResult.getMessage());
                if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    throw new BusinessError("试卷试题转换失败，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
                }
                throw new BusinessError(resultObj.get("ErrorMessage").toString());
            }
            JSONArray convertItemList = JSONArray.parseArray(convertItemListResult.getData());
            for (int i = 0; i < convertItemList.size(); ++i) {
                String xmlContent = convertItemList.get(i).toString();
                ((MkItemConvertDto)list.get(i)).setItemXmlData(xmlContent);
            }
            return list;
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:getItemsInfo Error,Massage:{}", (Object)e.getMessage(), (Object)e);
            throw new BusinessError(e.getMessage(), e);
        }
    }

    private boolean writeItemXmlFiles(File paperDir) {
        File universalFile = new File(paperDir, "universal.json");
        try {
            String paperId;
            if (!universalFile.exists()) {
                LOGGER.error("MkSerTaskServiceImpl:writeItemXmlFiles Error,path={},message=缺失universal.json文件！", (Object)universalFile);
                return false;
            }
            JSONObject universalJson = JSONObject.parseObject(com.iflytek.utp.commons.util.FileUtils.readFileToString(universalFile, "utf-8"));
            String string = paperId = universalJson == null ? null : universalJson.getString("id");
            if (universalJson == null) {
                LOGGER.error("MkSerTaskServiceImpl:writeItemXmlFiles Error,path={},message=universal.json解析失败！", (Object)universalFile);
                return false;
            }
            String paperTemplateCode = universalJson.getString("templateCode");
            JSONArray itemArr = universalJson.getJSONArray("items");
            if (itemArr == null || itemArr.isEmpty()) {
                LOGGER.error("MkSerTaskServiceImpl:writeItemXmlFiles Error,paperId={},message=universal.json中未取到试题列表！", (Object)paperId);
                return false;
            }
            ArrayList<String> itemIds = new ArrayList<String>(itemArr.size());
            for (Object o : itemArr) {
                itemIds.add(((JSONObject)o).getString("id"));
            }
            List<MkItemConvertDto> itemsLst = this.getItemsInfo(itemIds, paperTemplateCode);
            if (itemsLst.isEmpty()) {
                LOGGER.error("MkSerTaskServiceImpl:writeItemXmlFiles Error,paperId={},message=未获取到试题转换结果！", (Object)paperId);
                return false;
            }
            for (MkItemConvertDto dto : itemsLst) {
                File itemFile = new File(new File(paperDir, dto.getItemId()), "item.xml");
                com.iflytek.utp.commons.util.FileUtils.writeStringToFile(itemFile, dto.getItemXmlData(), StandardCharsets.UTF_8);
            }
            return true;
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:writeItemXmlFiles Error,path={},message={}", universalFile, e.getMessage(), e);
            return false;
        }
    }

    private boolean insertOrUpDateLocalPaper(List<ExamInfoPaper> listInsertExamPaper, List<ExamInfoPaper> listUpdateExamPaper) {
        boolean insertResult = true;
        if (!listUpdateExamPaper.isEmpty()) {
            insertResult = this.examInfoDao.batchUpdateLocalPaper(listUpdateExamPaper);
        }
        if (!listInsertExamPaper.isEmpty() && insertResult) {
            ArrayList<ExamInfoPaper> tempInsertPaper = new ArrayList<ExamInfoPaper>();
            ArrayList<ExamInfoPaper> tempUpdatePaper = new ArrayList<ExamInfoPaper>();
            listInsertExamPaper.forEach(p -> {
                ExamInfoPaper existPaper = this.examInfoDao.getPaperForPaperCode(p.getPaperCode());
                if (existPaper != null) {
                    tempUpdatePaper.add((ExamInfoPaper)p);
                } else {
                    tempInsertPaper.add((ExamInfoPaper)p);
                }
            });
            if (!tempUpdatePaper.isEmpty()) {
                insertResult = this.examInfoDao.batchUpdateLocalPaper(tempUpdatePaper);
            }
            if (!tempInsertPaper.isEmpty()) {
                insertResult = this.examInfoDao.batchInsertLocalPaper(tempInsertPaper);
            }
        }
        return insertResult;
    }

    private void downloadAssessmentTestCss(AiResTemplateInfo templateInfo, String taskId) {
        if (Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
            return;
        }
        String cssSavePath = Constants.ResourceContants.RESOURCE_KDXF + File.separator + taskId + File.separator + "Papers" + File.separator + "PaperStructure" + File.separator + "assessmentTest.css";
        try {
            String xmlPath;
            JSONObject flowGCH = JSONObject.parseObject(templateInfo.getPaperFlowGCH());
            String string = xmlPath = flowGCH == null ? null : flowGCH.getString("xmlPath");
            if (StringUtils.isNullOrEmpty(xmlPath).booleanValue() || !xmlPath.contains("/")) {
                LOGGER.warn("[CSS] paperFlowGCH.xmlPath 缺失或无目录层级，跳过样式表下载, xmlPath={}", (Object)xmlPath);
                return;
            }
            String cssPath = xmlPath.substring(0, xmlPath.lastIndexOf(47) + 1) + "assessmentTest.css";
            boolean present = HttpUtil.httpGetFileIfPresent(templateInfo.getBaseUrl() + cssPath + templateInfo.getBaseSign(), cssSavePath);
            if (!present) {
                LOGGER.warn("[CSS] 远端不存在样式表，跳过, cssPath={}", (Object)cssPath);
                return;
            }
            File cssFile = new File(cssSavePath);
            LOGGER.info("[CSS] 样式表下载完成, cssPath={}, 落位={}, size={}B", cssPath, cssSavePath, cssFile.length());
        }
        catch (Exception e) {
            LOGGER.warn("[CSS] 样式表下载失败，不阻断任务下载, taskId={}, massage={}", taskId, e.getMessage(), e);
            com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(new File(cssSavePath));
        }
    }

    private boolean handleTemplate(String templateId, String taskId, String salt, Map<String, String> serialNumMap, String paperMode2) {
        try {
            String sourceMkTaskDir = Constants.ResourceContants.RESOURCE_KDXF + File.separator + taskId;
            String examDatePaperDir = sourceMkTaskDir + File.separator + "Papers";
            String unzipPaperFlowPath = Constants.ResourceContants.RESOURCE_PAPERLIST + File.separator + templateId + File.separator;
            String tempUnzipFlowPath = unzipPaperFlowPath + "unzipFlow" + File.separator;
            com.iflytek.utp.commons.util.FileUtils.createNotExistsDirs(sourceMkTaskDir);
            String randomPwd = KernelUtil.encryptSecretKey(templateId, salt);
            if (!KernelUtil.unCompress(unzipPaperFlowPath + "paperflow.zip", tempUnzipFlowPath, randomPwd).booleanValue()) {
                LOGGER.error("MkSerTaskServiceImpl:handleTemplate Error,Massage:{}", (Object)"本地flow包解压失败！");
                return false;
            }
            com.iflytek.utp.commons.util.FileUtils.copyDir(Constants.ResourceContants.RESOURCE_MKTEMPLATE, sourceMkTaskDir);
            LOGGER.info("开始处理流程模版");
            String paperStructureWovPth = tempUnzipFlowPath + "PaperStructure" + File.separator + "wov";
            String destUpkPath = examDatePaperDir + File.separator + "Modules";
            String commonResPath = examDatePaperDir + File.separator + "PaperStructure";
            com.iflytek.utp.commons.util.FileUtils.createNotExistsDirs(destUpkPath);
            com.iflytek.utp.commons.util.FileUtils.createNotExistsDirs(commonResPath);
            com.iflytek.utp.commons.util.FileUtils.copyDirectory(new File(paperStructureWovPth), new File(commonResPath));
            File upkPath = new File(tempUnzipFlowPath + File.separator + "support" + File.separator);
            Arrays.asList((Object[])Objects.requireNonNull(upkPath.listFiles())).forEach(upk -> com.iflytek.utp.commons.util.FileUtils.copyFile(upk, new File(destUpkPath + File.separator + upk.getName())));
            String[] schemas = new String[]{"paper.schema", "assessmentTest.xml", "assessmentTest.css"};
            Arrays.asList(schemas).forEach(schema -> {
                File paperSchema = new File(tempUnzipFlowPath + File.separator + schema);
                if (paperSchema.exists()) {
                    com.iflytek.utp.commons.util.FileUtils.copyFile(paperSchema, new File(commonResPath + File.separator + paperSchema.getName()));
                }
            });
            if (!serialNumMap.isEmpty()) {
                HashMap<String, String> configMap = new HashMap<String, String>();
                configMap.put("TaskTemplateSerialNum", JsonUtil.toJsonString(serialNumMap));
                String taskDbPath = sourceMkTaskDir + File.separator + "Task.db3";
                boolean setConfigResult = this.configDao.setConfiguration(configMap, taskDbPath, this.taskPassword);
                if (!setConfigResult) {
                    LOGGER.error("MkSerTaskServiceImpl:handleTemplate Error, massage={}", (Object)"task.db3=>Configuration表插入失败");
                    return false;
                }
            }
            com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(tempUnzipFlowPath);
            return true;
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:handleTemplate Error,Massage:{}", (Object)e.getMessage(), (Object)e);
            return false;
        }
    }

    private Map<String, String> getSerialNumMap(JSONArray examSections) {
        LinkedHashMap<String, String> serialNumMap = new LinkedHashMap<String, String>();
        int sectionIndex = 0;
        for (int i = 0; i < examSections.size(); ++i) {
            JSONObject section = examSections.getJSONObject(i);
            if (!"examination".equals(section.getString("category"))) continue;
            JSONArray items = section.getJSONArray("items");
            for (int j = 0; j < items.size(); ++j) {
                JSONObject item = items.getJSONObject(j);
                JSONArray groups = item.getJSONArray("groups");
                for (int k = 0; k < groups.size(); ++k) {
                    JSONObject group = groups.getJSONObject(k);
                    JSONArray questions = group.getJSONArray("questions");
                    for (int l = 0; l < questions.size(); ++l) {
                        JSONObject question = questions.getJSONObject(l);
                        String name = question.getString("name");
                        String serialNum = sectionIndex + 1 + "-" + (j + 1) + "-" + (k + 1) + "-" + (l + 1);
                        serialNumMap.put(name, serialNum);
                    }
                }
            }
            ++sectionIndex;
        }
        return serialNumMap;
    }

    private String getSchemaContent(String schemaContent, String paperMode2) {
        String topicType;
        if (Objects.equals(paperMode2, "13001") || Objects.equals(paperMode2, "13004")) {
            return schemaContent;
        }
        String string = topicType = "13003".equals(paperMode2) ? "oral" : "listen";
        if (!StringUtils.isNullOrEmpty(schemaContent).booleanValue()) {
            try {
                String type;
                Element section;
                SAXReader reader = new SAXReader();
                Document document = reader.read(new StringReader(schemaContent));
                List<Node> sections = document.selectNodes("//section");
                ArrayList<String> typeNameList = new ArrayList<String>();
                for (Node node : sections) {
                    section = (Element)node;
                    String name = section.attributeValue("name");
                    type = section.attributeValue("type");
                    if (!topicType.equals(type)) continue;
                    typeNameList.add(name);
                }
                for (Node node : sections) {
                    Node prev;
                    List influenceList;
                    section = (Element)node;
                    String category = section.attributeValue("category");
                    if ("ListenExaminationInstructions".equals(category)) continue;
                    type = section.attributeValue("type");
                    String influence = section.attributeValue("influence");
                    List<Object> list = influenceList = StringUtils.isNotEmpty(influence) ? Arrays.asList(influence.split("\\|")) : Collections.emptyList();
                    if (topicType.equals(type) || !Collections.disjoint(influenceList, typeNameList)) continue;
                    Element parent = section.getParent();
                    List<Object> siblings = parent instanceof Element ? parent.content() : Collections.emptyList();
                    int nodeIndex = siblings.indexOf(section);
                    section.addAttribute("skip", "true");
                    if (nodeIndex <= 0 || (prev = parent.node(nodeIndex - 1)).getNodeType() != 3 || !prev.getText().trim().isEmpty()) continue;
                    section.addAttribute("skip", "true");
                }
                schemaContent = document.asXML();
            }
            catch (DocumentException e) {
                LOGGER.error("听力、口语模式schema解析失败: {}", (Object)e.getMessage(), (Object)e);
            }
        }
        return schemaContent;
    }

    @Override
    public JsonResult<Boolean> clearHistoryTasks() {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        int clearedTaskCount = 0;
        int clearedHistoryCount = 0;
        long clearedSize = 0L;
        try {
            boolean dbDeleted;
            File[] logFolders;
            File[] historyFolders;
            Calendar calendar = Calendar.getInstance();
            calendar.add(2, -3);
            Date threeMonthsAgo = calendar.getTime();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            String threeMonthsAgoStr = sdf.format(threeMonthsAgo);
            LOGGER.info("开始清除历史任务，清除时间点：{}", (Object)threeMonthsAgoStr);
            List<Map<String, Object>> historyTasks = this.examInfoDao.listHistoryTasks(7, threeMonthsAgoStr);
            List<String> taskIdsToDelete = historyTasks.stream().map(task -> (String)task.get("TaskId")).filter(taskId -> taskId != null && !taskId.isEmpty()).collect(Collectors.toList());
            LOGGER.info("找到 {} 个需要清除的历史任务", (Object)taskIdsToDelete.size());
            for (String taskId2 : taskIdsToDelete) {
                String taskDir = Constants.ResourceContants.RESOURCE_KDXF + File.separator + taskId2;
                File[] taskDirFile = new File(taskDir);
                if (!taskDirFile.exists()) continue;
                long dirSize = com.iflytek.utp.commons.util.FileUtils.sizeOfDirectory((File)taskDirFile);
                boolean deleted = com.iflytek.utp.commons.util.FileUtils.deleteQuietly((File)taskDirFile);
                if (deleted) {
                    ++clearedTaskCount;
                    clearedSize += dirSize;
                    LOGGER.info("删除任务目录成功：{}, 大小：{} bytes", (Object)taskDir, (Object)dirSize);
                    continue;
                }
                LOGGER.warn("删除任务目录失败：{}", (Object)taskDir);
            }
            String historyDir = Constants.ResourceContants.ROOT_PATH + File.separator + "~History";
            File historyDirFile = new File(historyDir);
            if (historyDirFile.exists() && historyDirFile.isDirectory() && (historyFolders = historyDirFile.listFiles(File::isDirectory)) != null) {
                for (File historyFolder : historyFolders) {
                    String folderName = historyFolder.getName();
                    try {
                        Date folderDate = null;
                        if (folderName.matches("\\d{8,}.*")) {
                            folderDate = new SimpleDateFormat("yyyyMMdd").parse(folderName.substring(0, 8));
                        }
                        if (folderDate == null || !folderDate.before(threeMonthsAgo)) continue;
                        long folderSize = com.iflytek.utp.commons.util.FileUtils.sizeOfDirectory(historyFolder);
                        boolean deleted = com.iflytek.utp.commons.util.FileUtils.deleteQuietly(historyFolder);
                        if (deleted) {
                            ++clearedHistoryCount;
                            clearedSize += folderSize;
                            LOGGER.info("删除历史备份成功：{}, 大小：{} bytes", (Object)folderName, (Object)folderSize);
                            continue;
                        }
                        LOGGER.warn("删除历史备份失败：{}", (Object)folderName);
                    }
                    catch (Exception e) {
                        LOGGER.warn("解析备份文件夹名称失败：{}", (Object)folderName);
                    }
                }
            }
            String logsDir = Constants.ResourceContants.ROOT_PATH + File.separator + "Logs";
            File logsDirFile = new File(logsDir);
            int clearedLogCount = 0;
            if (logsDirFile.exists() && logsDirFile.isDirectory() && (logFolders = logsDirFile.listFiles(File::isDirectory)) != null) {
                for (File logFolder : logFolders) {
                    String folderName = logFolder.getName();
                    try {
                        Date folderDate = null;
                        if (folderName.matches("\\d{8}")) {
                            folderDate = new SimpleDateFormat("yyyyMMdd").parse(folderName);
                        }
                        if (folderDate == null || !folderDate.before(threeMonthsAgo)) continue;
                        long folderSize = com.iflytek.utp.commons.util.FileUtils.sizeOfDirectory(logFolder);
                        boolean deleted = com.iflytek.utp.commons.util.FileUtils.deleteQuietly(logFolder);
                        if (deleted) {
                            ++clearedLogCount;
                            clearedSize += folderSize;
                            LOGGER.info("删除历史日志成功：{}, 大小：{} bytes", (Object)folderName, (Object)folderSize);
                            continue;
                        }
                        LOGGER.warn("删除历史日志失败：{}", (Object)folderName);
                    }
                    catch (Exception e) {
                        LOGGER.warn("解析日志文件夹名称失败：{}", (Object)folderName);
                    }
                }
            }
            if (!taskIdsToDelete.isEmpty() && !(dbDeleted = this.examInfoDao.batchDeleteTask(taskIdsToDelete))) {
                LOGGER.warn("从数据库删除任务记录失败");
            }
            double clearedSizeMB = (double)clearedSize / 1048576.0;
            String summaryMsg = String.format("成功清除 %d 个历史任务、%d 个历史备份、%d 个日志文件夹，释放空间 %.2f MB", clearedTaskCount, clearedHistoryCount, clearedLogCount, clearedSizeMB);
            LOGGER.info("历史任务清除完成 - {}", (Object)summaryMsg);
            result.setData(true);
            result.setSuccess(true);
            result.setMessage(summaryMsg);
        }
        catch (Exception e) {
            LOGGER.error("清除历史任务失败", e);
            result.setData(false);
            result.setSuccess(false);
            result.setMessage("清除历史任务失败；若仍无法解决，请联系服务人员处理。");
        }
        return result;
    }
}

