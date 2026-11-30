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
                LOGGER.error("MkSerTaskServiceImpl\uff1agetSerTaskList Error,code={},message={}", (Object)taskResultCode, (Object)taskResult.getMessage());
                JSONObject resultObj = JSONObject.parseObject(taskResult.getMessage());
                if (resultObj.get("ErrorCode").equals("SHD-0112")) {
                    result.setFailLoginError("\u767b\u5f55\u5df2\u7ecf\u8fc7\u671f");
                } else if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    result.setFailBusinessError("\u83b7\u53d6\u670d\u52a1\u7aef\u4efb\u52a1\u5f02\u5e38\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
                    result.setFailBusinessError("\u4efb\u52a1\u540c\u6b65\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                }
                result = this.getLocalTaskList(mkTaskParams, userId);
                MkTaskServiceImpl.classListSort(allTaskClassList);
                result.getData().put("tasksClassList", allTaskClassList);
            }
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl\uff1agetSerTaskList Error,code={},message={}", -1, e.getMessage(), e);
            result.setFailSystemError("\u83b7\u53d6\u670d\u52a1\u7aef\u4efb\u52a1\u5f02\u5e38\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
                        LOGGER.error("MkSerTaskServiceImpl\uff1agetLocalTaskList Error,code={},message={}", (Object)taskResultCode, (Object)taskPaperAuthResult.getMessage());
                        JSONObject resultObj = JSONObject.parseObject(taskPaperAuthResult.getMessage());
                        if (resultObj.get("ErrorCode").equals("SHD-0112")) {
                            jsonResult.setFailLoginError("\u767b\u5f55\u5df2\u7ecf\u8fc7\u671f");
                        } else if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                            jsonResult.setFailBusinessError("\u83b7\u53d6\u670d\u52a1\u7aef\u4efb\u52a1\u5f02\u5e38\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
            LOGGER.error("MkSerTaskServiceImpl\uff1agetLocalTaskList Error,code={},message={}", -1, e.getMessage(), e);
            jsonResult.setFailSystemError("\u83b7\u53d6\u672c\u5730\u4efb\u52a1\u5f02\u5e38\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
                    jsonResult.setFailLoginError("\u767b\u5f55\u5df2\u7ecf\u8fc7\u671f");
                } else if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    jsonResult.setFailBusinessError("\u83b7\u53d6\u4efb\u52a1\u8be6\u60c5\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                } else {
                    jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
                return jsonResult;
            }
            MkTaskDetail mkTaskDetail = JSONObject.parseObject(taskDetail.getData(), MkTaskDetail.class);
            if (mkTaskDetail.sourcePlanType != Constants.MkSourcePlanType.TASK) {
                if (mkTaskDetail.examEnd.booleanValue()) {
                    jsonResult.setFailBusinessError("\u672c\u4efb\u52a1\u5df2\u7ed3\u675f\uff0c\u65e0\u6cd5\u4e0b\u8f7d\u3002");
                    return jsonResult;
                }
                String curTime = this.getServerTime();
                int flag = curTime.compareTo(mkTaskDetail.endTime);
                if (flag > 0) {
                    jsonResult.setFailBusinessError("\u672c\u4efb\u52a1\u5df2\u7ed3\u675f\uff0c\u65e0\u6cd5\u4e0b\u8f7d\u3002");
                    return jsonResult;
                }
                if (mkTaskDetail.taskState.equals("0")) {
                    jsonResult.setFailBusinessError("\u672c\u4efb\u52a1\u672a\u63a5\u6536\uff0c\u65e0\u6cd5\u4e0b\u8f7d\u3002");
                    return jsonResult;
                }
            }
            if (mkTaskDetail.taskState.equals("1")) {
                jsonResult.setFailBusinessError("\u672c\u4efb\u52a1\u672a\u4e0b\u53d1\uff0c\u5df2\u65e0\u6cd5\u4e0b\u8f7d\uff0c\u8bf7\u5148\u5230\u6559\u8003\u5e73\u53f0\u5b8c\u6210\u4e0b\u53d1\uff0c\u70b9\u51fb\u786e\u5b9a\u540e\u5237\u65b0\u9875\u9762\u3002");
                return jsonResult;
            }
            if (!StringUtil.isNullOrEmpty(mkTaskDetail.clientMac) && !MkConfig.LocalMacMap.containsKey(mkTaskDetail.clientMac)) {
                jsonResult.setFailBusinessError("\u8be5\u4efb\u52a1\u5df2\u5728\u5176\u4ed6\u673a\u623f\u4e0b\u8f7d\uff0c\u65e0\u6cd5\u91cd\u590d\u4e0b\u8f7d\uff0c\u8bf7\u8054\u7cfb\u5de5\u4f5c\u4eba\u5458\u5904\u7406\u3002");
                return jsonResult;
            }
            jsonResult.setSuccess(mkTaskDetail);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:getSerTaskDetail Error,massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailBusinessError("\u83b7\u53d6\u4efb\u52a1\u8be6\u60c5\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
                    jsonResult.setFailLoginError("\u767b\u5f55\u5df2\u7ecf\u8fc7\u671f");
                } else if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    jsonResult.setFailBusinessError("\u83b7\u53d6\u4efb\u52a1\u8be6\u60c5\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
            jsonResult.setFailBusinessError("\u83b7\u53d6\u4efb\u52a1\u8be6\u60c5\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
                    jsonResult.setFailLoginError("\u767b\u5f55\u5df2\u7ecf\u8fc7\u671f");
                } else if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    jsonResult.setFailBusinessError("\u83b7\u53d6\u670d\u52a1\u7aef\u4efb\u52a1\u5f02\u5e38\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                } else {
                    jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
                return jsonResult;
            }
            MkTaskDetail mkTaskDetail = JSONObject.parseObject(taskDetail.getData(), MkTaskDetail.class);
            if (!mkTaskDetail.clientMac.isEmpty() && !MkConfig.LocalMacMap.containsKey(mkTaskDetail.clientMac)) {
                jsonResult.setFailBusinessError("\u4efb\u52a1\u5df2\u5728\u5176\u4ed6\u673a\u623f" + (MkConfig.periodType.equals("1") ? "\u6d4b\u8bd5" : "\u8003\u8bd5") + "\uff0c\u672c\u673a\u623f\u6570\u636e\u4e0d\u80fd\u4e0a\u4f20\uff0c\u8bf7\u8054\u7cfb\u5de5\u4f5c\u4eba\u5458\u5904\u7406\u3002");
                return jsonResult;
            }
            if (mkTaskDetail.sourcePlanType != Constants.MkSourcePlanType.TASK) {
                if (mkTaskDetail.taskState.equals("99") || mkTaskDetail.taskState.equals("100")) {
                    jsonResult.setFailBusinessError("\u4efb\u52a1\u5df2\u5f03\u8003\u6216\u5220\u9664\uff01");
                    return jsonResult;
                }
                JsonResult<String> isUpoadResult = MkConfig.ApiRequestUtil.PostForm("/jk/ems/testtask/checkTestTaskUpload", MkConfig.Token, strParam, 1);
                Integer isUpoadResultCode = isUpoadResult.getCode();
                if (!isUpoadResultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                    LOGGER.error("MkSerTaskServiceImpl:getSerTaskDetail Error,code={},massage={}", (Object)isUpoadResultCode, (Object)isUpoadResult.getMessage());
                    JSONObject resultObj = JSONObject.parseObject(isUpoadResult.getMessage());
                    if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                        jsonResult.setFailBusinessError("\u83b7\u53d6\u670d\u52a1\u7aef\u4efb\u52a1\u5f02\u5e38\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                    } else {
                        jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                    }
                    return jsonResult;
                }
                boolean isUploadAlow = Boolean.parseBoolean(isUpoadResult.getData());
                if (!isUploadAlow) {
                    jsonResult.setFailBusinessError("\u8be5\u8ba1\u5212\u5df2\u7ecf\u7ed3\u675f\uff0c\u8bf7\u6559\u7814\u5458\u5728\u5e73\u53f0\u70b9\u51fb\u5141\u8bb8\u4e0a\u4f20\u3002");
                    return jsonResult;
                }
            }
            if (mkTaskDetail.taskState.equals("4") || mkTaskDetail.taskState.equals("5")) {
                jsonResult.setFailBusinessError("\u4efb\u52a1\u5df2\u7ecf\u5728\u8bc4\u6d4b\u4e2d\u6216\u5df2\u7ecf\u5b8c\u6210\uff01");
                return jsonResult;
            }
            jsonResult.setSuccess(mkTaskDetail);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:getSerTaskDetailForUpload Error,massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailBusinessError("\u83b7\u53d6\u4efb\u52a1\u8be6\u60c5\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
                    jsonPaperListResult.setFailBusinessError("\u83b7\u53d6\u4efb\u52a1\u8bd5\u5377\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
            jsonPaperListResult.setFailBusinessError("\u83b7\u53d6\u4efb\u52a1\u8bd5\u5377\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
        }
        return jsonPaperListResult;
    }

    @Override
    public JsonResult<Map<String, String>> dealTaskPapers(List<MkPaperInfo> mkPapers, String taskId) {
        LOGGER.info("\u5f00\u59cb\u4e0b\u8f7d\u5904\u7406\u8bd5\u5377\u5305\uff0c\u8bd5\u5377\u6570\u91cf\uff1a{} ,taskID\uff1a{}", (Object)mkPapers.size(), (Object)taskId);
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
                LOGGER.error("MkSerTaskServiceImpl:dealTaskPapers Error,massage=\u65b0\u589e\u672c\u5730\u8bd5\u5377\u5931\u8d25\uff01");
                jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                return jsonResult;
            }
            jsonResult.setSuccess(firstPaperInfoMap);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:dealTaskPapers Error,massage={}", (Object)e.getMessage());
            jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
        }
        return jsonResult;
    }

    @Override
    public JsonResult<Boolean> dealFlowPackage(String paperTemplateCode, String firstPaperId, String firstPersonalPaperType, String taskId, String paperMode2) {
        LOGGER.info("\u5f00\u59cb\u4e0b\u8f7d\u5904\u7406\u8003\u8bd5\u8d44\u6e90\u5305\uff0ctaskID\uff1a{}", (Object)taskId);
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
                        jsonResult.setFailBusinessError("\u83b7\u53d6\u8bd5\u5377\u6a21\u7248\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                    }
                }
                catch (Exception ignore) {
                    jsonResult.setFailBusinessError("\u83b7\u53d6\u8bd5\u5377\u6a21\u7248\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
                LOGGER.info("\u6a21\u7248\u5305{}\uff0c\u672c\u5730\u5df2\u7ecf\u5b58\u5728\uff0c\u542f\u7528\u672c\u5730\u7f13\u5b58flow\u3002", (Object)paperTemplateCode);
                boolean result = this.handleTemplate(templateId, taskId, localTemplateInfo.getSalt(), serialNumMap, paperMode2);
                if (!result) {
                    LOGGER.error("MkSerTaskServiceImpl:dealFlowPackage Error,massage=\u5904\u7406\u8003\u8bd5\u8d44\u6e90\u5305\u5931\u8d25\uff01");
                    jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
            LOGGER.info("\u83b7\u53d6\u6a21\u7248schema\u6587\u4ef6\uff0ctemplateCode\uff1a{}, schemaName: {}", (Object)paperTemplateCode, (Object)schemaName);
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
                        jsonResult.setFailBusinessError("\u83b7\u53d6\u8bd5\u5377\u6a21\u7248\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                    }
                }
                catch (Exception ignore) {
                    jsonResult.setFailBusinessError("\u83b7\u53d6\u8bd5\u5377\u6a21\u7248\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                }
                return jsonResult;
            }
            String saveTempPath = Constants.ResourceContants.RESOURCE_KDXF + File.separator + "downloadTempPath" + File.separator + "ExamPackage" + File.separator + System.currentTimeMillis() + File.separator;
            String tempMaterialsPath = saveTempPath + "PaperStructure.zip";
            String tempSchemaPath = saveTempPath + schemaName;
            String tempUpkPath = saveTempPath + "support" + File.separator + upkName;
            long materialsStart = System.currentTimeMillis();
            HttpUtil.httpGet(materialsUrl, tempMaterialsPath);
            LOGGER.info("[\u8017\u65f6\u7edf\u8ba1] dealFlowPackage \u4e0b\u8f7dmaterials(PaperStructure.zip) \u8017\u65f6={}ms", (Object)(System.currentTimeMillis() - materialsStart));
            long materialsDeCompressStart = System.currentTimeMillis();
            if (!Zip4jUtils.deCompress(tempMaterialsPath, saveTempPath, "")) {
                LOGGER.error("MkSerTaskServiceImpl:dealFlowPackage Error, massage={}", (Object)"materials\u4e0d\u5b8c\u6574\u6216\u89e3\u538b\u5931\u8d25\uff01");
                jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(saveTempPath);
                return jsonResult;
            }
            LOGGER.info("[\u8017\u65f6\u7edf\u8ba1] dealFlowPackage \u89e3\u538bmaterials \u8017\u65f6={}ms", (Object)(System.currentTimeMillis() - materialsDeCompressStart));
            com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(tempMaterialsPath);
            String schemaContent = paperConvertResult.getData();
            if (StringUtils.isNullOrEmpty(schemaContent).booleanValue()) {
                LOGGER.error("MkSerTaskServiceImpl:dealFlowPackage paperConvert Error, massage={}", (Object)"\u8f6c\u6362\u540e\u7684paperSchema\u6587\u4ef6\u662f\u7a7a\u7684\uff01");
                jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(saveTempPath);
                return jsonResult;
            }
            schemaContent = this.getSchemaContent(schemaContent, paperMode2);
            com.iflytek.utp.commons.util.FileUtils.writeStringToFile(new File(tempSchemaPath), schemaContent, StandardCharsets.UTF_8);
            long upkStart = System.currentTimeMillis();
            HttpUtil.httpGet(upkUrl, tempUpkPath);
            LOGGER.info("[\u8017\u65f6\u7edf\u8ba1] dealFlowPackage \u4e0b\u8f7dupk \u8017\u65f6={}ms", (Object)(System.currentTimeMillis() - upkStart));
            if (com.iflytek.utp.commons.util.FileUtils.exist(templateSavePath)) {
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(templateSavePath);
            }
            String flowZipPath = templateSavePath + "paperflow.zip";
            String templateIdMd5 = MD5Helper.getMD5(templateId);
            String randomSalt = templateIdMd5.length() > 6 ? templateIdMd5.substring(0, 6) : templateIdMd5;
            String curPaperPwd = KernelUtil.encryptSecretKey(templateId, randomSalt);
            long flowCompressStart = System.currentTimeMillis();
            if (!KernelUtil.compress(saveTempPath + "*", flowZipPath, curPaperPwd, "7z").booleanValue()) {
                LOGGER.error("MkSerTaskServiceImpl:dealFlowPackage compress_PaperFlow Error, massage={}", (Object)"\u538b\u7f29paperFlow.zip\u5931\u8d25\uff01");
                jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(saveTempPath);
                return jsonResult;
            }
            LOGGER.info("[\u8017\u65f6\u7edf\u8ba1] dealFlowPackage \u538b\u7f29paperflow.zip \u8017\u65f6={}ms", (Object)(System.currentTimeMillis() - flowCompressStart));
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
                LOGGER.error("MkSerTaskServiceImpl:dealFlowPackage handleTemplate Error,massage=\u5904\u7406\u8003\u8bd5\u8d44\u6e90\u5305\u5931\u8d25\uff01");
                jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                return jsonResult;
            }
            this.downloadAssessmentTestCss(aiResTemplateInfo, taskId);
            jsonResult.setSuccess(true);
            LOGGER.info("\u4e0b\u8f7d\u8003\u8bd5\u8d44\u6e90\u5305\u5b8c\u6bd5\u3002");
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:dealFlowPackage Error,massage={}", (Object)e.getMessage());
            jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
                    jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                } else {
                    jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
                return jsonResult;
            }
            jsonResult.setSuccess(true);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:setTaskStateExaminee Error,massage={}", (Object)e.getMessage());
            jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002\u3002");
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
                    jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
            jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
                    jsonResult.setFailBusinessError("\u5220\u9664\u4e0b\u8f7d\u8bb0\u5f55\u5931\u8d25\u3002");
                } else {
                    jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
                return jsonResult;
            }
            jsonResult.setSuccess(true);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:deleteTaskExamineesByTaskId Error,massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailSystemError("\u5220\u9664\u4e0b\u8f7d\u8bb0\u5f55\u5f02\u5e38\u3002");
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
                    jsonResult.setFailBusinessError("\u66f4\u65b0" + (MkConfig.periodType.equals("1") ? "\u6d4b\u8bd5" : "\u8003\u8bd5") + "\u72b6\u6001\u5931\u8d25\u3002");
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
            jsonResult.setFailSystemError("\u66f4\u65b0" + (MkConfig.periodType.equals("1") ? "\u6d4b\u8bd5" : "\u8003\u8bd5") + "\u72b6\u6001\u5f02\u5e38\u3002");
        }
        return jsonResult;
    }

    @Override
    public JsonResult<Boolean> setMonitorExamInfo(MkTaskDetail task, String ownerId) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        try {
            LOGGER.info("\u5f00\u59cb\u63d2\u5165examInfo.db3");
            boolean examInfoResult = this.setExamInfo(task, ownerId);
            if (!examInfoResult) {
                LOGGER.error("MkSerTaskServiceImpl:setMonitorExamInfo Error, massage={}", (Object)"examInfo.db3\u751f\u6210\u5931\u8d25");
                jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                return jsonResult;
            }
            jsonResult.setSuccess(true);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:buildManagerTask Error, massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
            return jsonResult;
        }
        return jsonResult;
    }

    @Override
    public JsonResult<Boolean> setMonitorTask(List<MkStudentInfo> studentList, MkTaskDetail task) {
        LOGGER.info("\u5f00\u59cb\u5904\u7406\u6a21\u7248\u5305\u89e3\u6790\u3001taskDb3\u751f\u6210\u3002taskId={} ", (Object)task.taskId);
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
            LOGGER.info("\u5f00\u59cb\u63d2\u5165task.db3");
            boolean taskdbResult = this.setMoKaoTask(task, studentList, taskDbPath, clientTypeStr);
            if (!taskdbResult) {
                LOGGER.error("MkSerTaskServiceImpl:setMonitorTask Error, massage={}", (Object)"task.db3\u751f\u6210\u5931\u8d25");
                jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(sourceMkTaskDir);
                return jsonResult;
            }
            LOGGER.info("setMonitorTask\u5904\u7406\u6210\u529f");
            jsonResult.setSuccess(true);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:setMonitorTask Error, massage={}", (Object)e.getMessage(), (Object)e);
            com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(sourceMkTaskDir);
            jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
                paperGroup.setName(String.format("\u8bd5\u5377\u7ec4%d", i + 1));
                LOGGER.info("\u5f00\u59cb\u63d2\u5165Resource->PaperGroup");
                boolean setPaperGroupResult = this.paperDao.insertPaperGroup(paperGroup, taskId);
                if (!setPaperGroupResult) {
                    LOGGER.error("MkSerTaskServiceImpl:setResourcePaper Error, massage={}", (Object)"resource.db3=>PaperGroup\u8868\u63d2\u5165\u5931\u8d25");
                    throw new BusinessError("PaperGroup\u8868\u63d2\u5165\u5931\u8d25");
                }
                ArrayList<PaperList> paperLists = new ArrayList<PaperList>();
                for (int j = 0; j < mkGroup.getPaperList().size(); ++j) {
                    MkPaperInfo info = objectMapper.convertValue((Object)mkGroup.getPaperList().get(j), MkPaperInfo.class);
                    String srcPaperPath = paperResFolder + File.separator + info.getPaperId() + File.separator + "paperitem.zip";
                    if (!com.iflytek.utp.commons.util.FileUtils.exist(srcPaperPath)) {
                        LOGGER.error("MkSerTaskServiceImpl:setResourcePaper Error, massage={}", (Object)("\u6307\u5b9a\u8bd5\u5377\u4e0d\u5b58\u5728" + info.getPaperCode()));
                        throw new BusinessError("\u6307\u5b9a\u8bd5\u5377\u4e0d\u5b58\u5728");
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
                LOGGER.error("MkSerTaskServiceImpl:setResourcePaper Error, massage={}", (Object)"resource.db3\u751f\u6210\u5931\u8d25");
                throw new BusinessError("resource.db3\u751f\u6210\u5931\u8d25");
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
            jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
        }
        finally {
            com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(paperTempFolder);
        }
        return jsonResult;
    }

    @Override
    public JsonResult<Boolean> getResourcePaper(MkPaperInfo paperInfo, String paperPassword, String taskId, ResourceInfo commResInfo, Boolean commFlag) {
        LOGGER.info("\u5f00\u59cb\u8bbe\u7f6e\u8d44\u6e90\u4fe1\u606f\uff1acode:{}", (Object)paperInfo.paperCode);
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
                LOGGER.error("MkSerTaskServiceImpl:getResourcePaper Error, massage={}", (Object)("\u6307\u5b9a\u8bd5\u5377\u4e0d\u5b58\u5728" + mkPaperInfo.paperCode));
                jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(sourceMkTaskDir);
                return jsonResult;
            }
            LOGGER.info("\u5f00\u59cb\u8fdb\u884c\u8bd5\u5377\u89e3\u538b\uff1acode:{}", (Object)paperInfo.paperCode);
            if (!KernelUtil.decryptBlob(srcPaperPath, paperTempFolder, paperPassword, "", false, false)) {
                LOGGER.error("MkSerTaskServiceImpl:buildManagerTask Error, massage={}", (Object)"\u8bd5\u5377\u5305\u4e0d\u5b8c\u6574\u6216\u89e3\u538b\u5931\u8d25");
                jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(sourceMkTaskDir);
                return jsonResult;
            }
            PaperList paper = new PaperList();
            Map<String, String> cfg = this.parsePaperConfig(paperTempFolder);
            Map<String, String> resIds = this.parsePaperConfigResIds(paperTempFolder);
            LOGGER.info("\u5f00\u59cb\u8fdb\u884c\u7ec4\u5efapaperGroup\uff1acode:{}", (Object)paperInfo.paperCode);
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
                LOGGER.error("MkSerTaskServiceImpl:setMonitorResource Error, massage={}", (Object)"resource.db3\u751f\u6210\u5931\u8d25");
                jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(sourceMkTaskDir);
                return jsonResult;
            }
            jsonResult.setSuccess(true);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:getResourcePaper Error, massage={}", (Object)e.getMessage(), (Object)e);
            com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(sourceMkTaskDir);
            jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
            paperGroup.setName("\u6a21\u8003\u8bd5\u5377\u7ec4");
            paperGroup.setPassword("k4aM8AGK4oJd3yEUz7FZDDQ05dTVw21y+6a1kfrvG6+pe1YvEikezmwBNapv4plX");
            paperGroup.setBeginTime(DateUtils.getStringDate(DateTime.now().toDate(), "yyyy-MM-dd HH:mm:ss"));
            paperGroup.setEndTime(DateUtils.getStringDate(DateTime.now().toDate(), "yyyy-MM-dd HH:mm:ss"));
            paperGroup.setActiveBeginTime(DateUtils.getStringDate(DateTime.now().toDate(), "yyyy-MM-dd HH:mm:ss"));
            paperGroup.setBatchList("1");
            LOGGER.info("\u5f00\u59cb\u63d2\u5165Resource->PaperGroup");
            boolean setPaperGroupResult = this.paperDao.insertPaperGroup(paperGroup, taskId);
            if (!setPaperGroupResult) {
                LOGGER.error("MkSerTaskServiceImpl:setMonitorResource Error, massage={}", (Object)"resource.db3=>PaperGroup\u8868\u63d2\u5165\u5931\u8d25");
                jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(sourceMkTaskDir);
                return jsonResult;
            }
            jsonResult.setSuccess(tempResourceInfo);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:setMonitorResource Error, massage={}", (Object)e.getMessage(), (Object)e);
            com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(sourceMkTaskDir);
            jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
            result.setFailSystemError("\u83b7\u53d6\u672c\u5730\u8003\u751f\u5217\u8868\u5931\u8d25");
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
                defectStuOefStr = String.format("%s\u3001%s", defectStuOefStr, examineeInfo.getExamineeName());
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
                result.setFailSystemError("\u83b7\u53d6\u5b66\u751f\u6d4b\u8bd5\u60c5\u51b5\u5931\u8d25");
            }
            result.setFailSystemError("\u83b7\u53d6\u8003\u751f\u8003\u8bd5\u60c5\u51b5\u5931\u8d25");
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
            throw new BusinessError("\u8bd5\u5377\u914d\u7f6econfig.xml\u6587\u4ef6\u4e0d\u5408\u6cd5");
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
                        throw new BusinessError("\u8bd5\u5377\u914d\u7f6econfig.xml\u6587\u4ef6resIndex\u542b\u6709\u91cd\u590d\u9879");
                    }
                    resIdDic.put(((DefaultElement)node).attribute("id").getValue(), node.getStringValue());
                }
            }
        }
        catch (Exception e) {
            throw new BusinessError("\u8bd5\u5377\u914d\u7f6econfig.xml\u6587\u4ef6\u4e0d\u5408\u6cd5");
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
            throw new BusinessError("\u8bd5\u5377\u914d\u7f6econfig.xml\u6587\u4ef6\u4e0d\u5408\u6cd5");
        }
        return resourceInfos;
    }

    private Boolean setMoKaoTask(MkTaskDetail task, List<MkStudentInfo> studentList, String dbFilePath, String clientTypeStr) {
        HashMap<String, String> configMap = new HashMap<String, String>();
        configMap.put("PlanID", "1001");
        configMap.put("PlanName", "\u6a21\u8003\u8003\u8bd5\u4efb\u52a1");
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
            LOGGER.error("MkSerTaskServiceImpl:setMoKaoTask Error, massage={}", (Object)"task.db3=>Configuration\u8868\u63d2\u5165\u5931\u8d25");
            return false;
        }
        ExamBatch examBatch = new ExamBatch();
        examBatch.setBatchCode("00001");
        examBatch.setBatchNum(1);
        examBatch.setBatchPeriod(1);
        examBatch.setBatchName("\u6a21\u8003\u6d4b\u8bd5\u573a\u6b21");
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
            LOGGER.error("MkSerTaskServiceImpl:setMoKaoTask Error, massage={}", (Object)"task.db3=>examBath\u8868\u63d2\u5165\u5931\u8d25");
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
            LOGGER.error("MkSerTaskServiceImpl:setMoKaoTask Error, massage={}", (Object)"task.db3=>examinee\u8868\u63d2\u5165\u5931\u8d25");
            return false;
        }
        return true;
    }

    private Boolean setResourcePaperList(List<PaperList> paperList, String taskId) {
        boolean setPaperListResult = this.paperDao.insertPapers(paperList, taskId);
        if (!setPaperListResult) {
            LOGGER.error("MkSerTaskServiceImpl:setMoKaoResource Error, massage={}", (Object)"resource.db3=>PaperList\u8868\u63d2\u5165\u5931\u8d25");
            return false;
        }
        return true;
    }

    private Boolean setExamInfo(MkTaskDetail task, String ownerId) {
        try {
            ExamInfoTask examInfoTask = new ExamInfoTask();
            examInfoTask.setPlanId("1001");
            examInfoTask.setPlanName("\u6a21\u8003\u8003\u8bd5\u4efb\u52a1");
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
            throw new BusinessError("\u63d2\u5165\u672c\u5730\u4efb\u52a1\u5931\u8d25");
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
                LOGGER.error("MkTaskServiceImpl:getUploadInfo \u83b7\u53d6\u4e0a\u4f20\u8def\u5f84\u5931\u8d25\uff01");
                jsonResult.setFailBusinessError("\u4e0a\u4f20\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u4e0a\u4f20\uff0c\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                return jsonResult;
            }
            map.put("fileList", files);
            map.put("examInfo", mapExamines);
            map.put("uploadPath", uploadPath);
            jsonResult.setSuccess(map);
        }
        catch (Exception e) {
            LOGGER.error("MkTaskServiceImpl:getUploadSrcFiles Error,Massage:{}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailBusinessError("\u4e0a\u4f20\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u4e0a\u4f20\uff0c\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
                jsonResult.setMessage("\u7b54\u5377\u5305\u5f02\u5e38");
                return jsonResult;
            }
            jsonResult.setSuccess();
        }
        catch (Exception e) {
            LOGGER.error("MkTaskServiceImpl:checkLocalFile Error,Massage:{}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailSystemError("\u4e0a\u4f20\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u4e0a\u4f20\uff0c\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
            return jsonResult;
        }
        return jsonResult;
    }

    private boolean isOefExceptionState(String oefPath, String oefCrcCode, String examineeId) {
        boolean exceptionState = false;
        File stuOefFile = new File(oefPath);
        if (com.iflytek.utp.commons.util.FileUtils.exist(oefPath)) {
            if (stuOefFile.length() == 0L) {
                LOGGER.error("MkTaskServiceImpl:checkLocalFile Error,Massage:\u7b54\u5377\u5305\u5927\u5c0f\u4e3a\u7a7a:{}\uff01", (Object)examineeId);
                exceptionState = true;
            } else if (stuOefFile.length() >= 0x1400000L) {
                LOGGER.error("MkTaskServiceImpl:checkLocalFile Error,Massage:\u7b54\u5377\u5305\u5927\u5c0f\u8d85\u51fa\u9650\u5236:{}\uff01", (Object)examineeId);
                exceptionState = true;
            } else {
                String crc32 = MD5Helper.getMD5(stuOefFile);
                if (!crc32.equalsIgnoreCase(oefCrcCode)) {
                    LOGGER.error("MkTaskServiceImpl:checkLocalFile Error,Massage:\u5b66\u751f{}\u8bed\u97f3\u5305\u635f\u574f\u6216\u4e22\u5931,\u6e90\u6587\u4ef6CRC\u6821\u9a8c\u7801:{}\uff0c\u751f\u6210CRC\u6821\u9a8c\u7801:{}\uff01", examineeId, oefCrcCode, crc32);
                    exceptionState = true;
                }
            }
        } else {
            LOGGER.error("MkTaskServiceImpl:checkLocalFile Error,Massage: \u7f3a\u5c11\u5b66\u751f\u7b54\u5377\u5305{}", (Object)examineeId);
            exceptionState = true;
        }
        return exceptionState;
    }

    @Override
    public JsonResult<Boolean> answerUpload(String sourceFilePath, String relUrl, String taskId, String oefMd5Code) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        try {
            String uploadTaskDbPath;
            LOGGER.info("MkTaskServiceImpl:answerUpload begin.\u5f00\u59cb\u6587\u4ef6\u4e0a\u4f20");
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
                LOGGER.info("MkTaskServiceImpl:answerUpload result\u7ed3\u679c\uff1a{},\u5269\u4f59\u91cd\u8bd5\u6b21\u6570\uff1a{}", (Object)result, (Object)i);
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
                LOGGER.error("MkTaskServiceImpl:answerUpload Error,Massage: MD5\u6821\u9a8c\u5931\u8d25\uff0c\u6587\u4ef6\u518d\u4e0a\u4f20\u4e2d\u635f\u574f\u3002");
                jsonResult.setFailBusinessError("\u4e0a\u4f20\u5931\u8d25\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                return jsonResult;
            }
            if (result.equals("")) {
                LOGGER.error("MkTaskServiceImpl:answerUpload Error,Massage: \u4e0a\u4f20\u5931\u8d25");
                jsonResult.setFailBusinessError("\u4e0a\u4f20\u5931\u8d25\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
            jsonResult.setFailSystemError("\u4e0a\u4f20\u5931\u8d25\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
            LOGGER.info("MkTaskServiceImpl:answerUploadForAliyun begin.\u5f00\u59cb\u6587\u4ef6\u4e0a\u4f20");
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
                    LOGGER.error("MkTaskServiceImpl:answerUploadForAliyun Error,Massage: \u83b7\u53d6OSS\u4e0a\u4f20\u9274\u6743\u5931\u8d25\u3002");
                    jsonResult.setFailBusinessError("\u4e0a\u4f20\u5931\u8d25\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                    return jsonResult;
                }
                String accessKeyId = mossToken.get("AccessKeyId").toString();
                String secretAccessKey = mossToken.get("AccessKeySecret").toString();
                String securityToken = mossToken.get("SecurityToken").toString();
                AliyunUtils AliyunUtils2 = new AliyunUtils(MkConfig.ossEndpoint, accessKeyId, secretAccessKey, securityToken, MkConfig.ossBucketForFile);
                JsonResult<String> aliyunResult = AliyunUtils2.uploadStuAnswer(file, destPath);
                LOGGER.info("MkTaskServiceImpl:answerUploadForAliyun result\u7ed3\u679c\uff1a{},\u5269\u4f59\u91cd\u8bd5\u6b21\u6570\uff1a{}", (Object)aliyunResult.getData(), (Object)i);
                if (!StringUtils.isNullOrEmpty(aliyunResult.getData()).booleanValue()) {
                    LOGGER.info("MkTaskServiceImpl:answerUploadForAliyun result\uff1a{}\uff0cData\uff1a{}", (Object)aliyunResult.getCode(), (Object)destPath);
                    if (!aliyunResult.getData().equals(oefMd5Code.toUpperCase())) {
                        if (--i != 0) continue;
                        LOGGER.error("MkTaskServiceImpl:answerUploadForAliyun Error,Massage: MD5\u6821\u9a8c\u5931\u8d25\uff0c\u6587\u4ef6\u518d\u4e0a\u4f20\u4e2d\u635f\u574f\u3002");
                        jsonResult.setFailBusinessError("\u4e0a\u4f20\u5931\u8d25\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
                LOGGER.error("MkTaskServiceImpl:answerUploadForAliyun Error,Massage: \u4e0a\u4f20\u5931\u8d25\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                jsonResult.setFailBusinessError("\u4e0a\u4f20\u5931\u8d25\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
            jsonResult.setFailSystemError("\u4e0a\u4f20\u5931\u8d25\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
                    LOGGER.info("MkSerTaskServiceImpl:uploadExamStudentList body\u672a\u4f20clientVer\uff0c\u4f7f\u7528\u672c\u5730\u7248\u672c\u53f7\uff1a{}", (Object)clientVer);
                }
                catch (Exception e) {
                    clientVer = "";
                    LOGGER.error("MkSerTaskServiceImpl:uploadExamStudentList \u8bfb\u53d6\u672c\u5730\u7248\u672c\u53f7\u7f13\u5b58\u5f02\u5e38\uff0c\u964d\u7ea7\u4e3a\u7a7a\uff1a{}", (Object)e.getMessage(), (Object)e);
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
                    jsonResult.setFailBusinessError("\u66f4\u65b0\u5b66\u751f\u72b6\u6001\u5931\u8d25\uff01");
                } else {
                    jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
                return jsonResult;
            }
            jsonResult.setSuccess(true);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:uploadExamStudentList Error,massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailSystemError("\u66f4\u65b0\u5b66\u751f\u72b6\u6001\u5931\u8d25\uff01");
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
                jsonResult.setFailBusinessError("\u5220\u9664\u672c\u5730\u5df2\u5b8c\u6210\u4efb\u52a1\u5931\u8d25\u3002");
            } else {
                jsonResult.setSuccess(true);
            }
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:deleteLocalTask Error,massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailSystemError("\u5220\u9664\u672c\u5730\u5df2\u5b8c\u6210\u4efb\u52a1\u5f02\u5e38\u3002");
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
            jsonResult.setFailSystemError("\u5220\u9664\u4e0b\u8f7d\u4e34\u65f6\u8def\u5f84\u5f02\u5e38\u3002");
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
                    jsonResult.setFailBusinessError("\u83b7\u53d6\u4efb\u52a1\u7c7b\u578b\u56fe\u6807\u5931\u8d25\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
                jsonResult.setFailBusinessError("\u83b7\u53d6\u4efb\u52a1\u7c7b\u578b\u56fe\u6807\u5931\u8d25\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                return jsonResult;
            }
            for (int i = 0; i < iconAr.size(); ++i) {
                com.iflytek.utp.commons.util.FileUtils.convertBase64ToImage(iconAr.getJSONObject(i).getString("iconData"), iconPath + File.separator + iconAr.getJSONObject(i).getString("taskType"));
            }
            jsonResult.setSuccess(true);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:saveExamTypeIcon Error,massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailSystemError("\u83b7\u53d6\u4efb\u52a1\u7c7b\u578b\u56fe\u6807\u5931\u8d25\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
                LOGGER.info("MkTaskServiceImpl:: syncTaskToLocal:\u83b7\u53d6\u4efb\u52a1\u8be6\u7ec6\u4fe1\u606f\u5931\u8d25\uff01");
                throw new Exception("\u540c\u6b65\u5f85\u4e0a\u4f20\u72b6\u6001\uff0c\u83b7\u53d6\u4efb\u52a1\u8be6\u7ec6\u4fe1\u606f\u5931\u8d25\uff01");
            }
            MkTaskDetail mkTaskDetail = jsonResult.getData();
            if (MkConfig.LocalMacMap.containsKey(mkTaskDetail.clientMac)) {
                this.setTaskStateById(taskId, Integer.parseInt("38"), Integer.parseInt("38"), 1);
            }
        }
        catch (Exception e) {
            LOGGER.info("MkTaskServiceImpl:: syncTaskToLocal:\u83b7\u53d6\u4efb\u52a1\u8be6\u7ec6\u4fe1\u606f\u5f02\u5e38\uff01");
            throw new BusinessError("\u540c\u6b65\u5f85\u4e0a\u4f20\u72b6\u6001\uff0c\u83b7\u53d6\u4efb\u52a1\u8be6\u7ec6\u4fe1\u606f\u5931\u8d25\uff01");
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
            com.iflytek.utp.commons.util.FileUtils.deleteQuietly(answer);
        }
    }

    private boolean getZipFile(String taskId, Integer batchNum, String examineeId, String fileFilter) throws IOException {
        File answerFile = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, taskId, "Examinees", batchNum.toString(), examineeId + ".oef").toFile();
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
                                questionAudio.setAudioName(String.format("\u7b2c%d\u5c0f\u9898\uff1a\u95ee\u9898%d", itemIndex + 1, questionIndex + 1));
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
                                throw new BusinessError("\u8bd5\u5377\u6a21\u677f\u5e8f\u53f7\u914d\u7f6e\u5f02\u5e38\uff0c\u65e0\u6cd5\u89e3\u6790\u8003\u751f\u7b54\u6848\uff01");
                            }
                            questionAudio = new QuestionAudio();
                            wovName = node.getText().trim();
                            id = ((DefaultElement)node).attribute("id").getValue();
                            sectionName = ((DefaultElement)node).attribute("sectiontitle").getValue();
                            type = ((DefaultElement)node).attribute("type").getValue();
                            String serialNum = (String)serialNumMap.get(id);
                            String[] stringArray = split = StringUtil.isNullOrEmpty(serialNum) ? new String[]{} : serialNum.split("-");
                            if (split.length < 3) {
                                LOGGER.warn("parseCode\uff1a\u4efb\u52a1{} \u9898\u76ee{} \u5e8f\u5217\u53f7\u683c\u5f0f\u5f02\u5e38 serialNum={}\uff0c\u6309\u9ed8\u8ba4\u5e8f\u53f7\u5904\u7406", taskId, id, serialNum);
                            }
                            String sectionIndexStr = split.length > 0 ? split[0] : "0";
                            String itemIndexStr = split.length >= 2 ? split[split.length - 2] : "0";
                            String questionIndexStr = split.length >= 1 ? split[split.length - 1] : "0";
                            sectionIndex = StringUtil.isNullOrEmpty(sectionIndexStr) ? 0 : Integer.parseInt(sectionIndexStr);
                            int itemIndex = StringUtil.isNullOrEmpty(itemIndexStr) ? 0 : Integer.parseInt(itemIndexStr);
                            int questionIndex = StringUtil.isNullOrEmpty(questionIndexStr) ? 0 : Integer.parseInt(questionIndexStr);
                            questionAudio.setId(id);
                            questionAudio.setQuestionIndex(itemIndex * 10 + questionIndex);
                            questionAudio.setAudioName(String.format("\u7b2c%d\u5c0f\u9898\uff1a\u95ee\u9898%d", itemIndex, questionIndex));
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
            throw new BusinessError("\u89e3\u6790\u6587\u4ef6\u5f02\u5e38\uff01");
        }
    }

    @Override
    public JsonResult<MkPaperGroupVo> getCurrentValidPaper(String taskId) {
        JsonResult<MkPaperGroupVo> ret = new JsonResult<MkPaperGroupVo>();
        try {
            String pinCodeSign = this.getPaperPswFromService(taskId);
            if (pinCodeSign == null) {
                ret.setFailBusinessError("\u7f51\u7edc\u672a\u8fde\u63a5\uff0c\u53ef\u624b\u52a8\u8f93\u5165\u5bc6\u7801\u51fd\u542f\u7528\u8bd5\u5377");
            } else if (pinCodeSign.isEmpty()) {
                ret.setFailBusinessError("\u672a\u5230" + (MkConfig.periodType.equals("1") ? "\u6d4b\u8bd5" : "\u8003\u8bd5") + "\u65f6\u95f4\uff0c\u53ef\u624b\u52a8\u8f93\u5165\u5bc6\u7801\u51fd\u542f\u7528\u8bd5\u5377");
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
            LOGGER.error("MkSerTaskServiceImpl\uff1agetSerTaskList Error,code={},message={}", -1, e.getMessage(), e);
            throw new BusinessError("\u542f\u7528\u8bd5\u5377\u5931\u8d25\uff0c\u53ef\u624b\u52a8\u8f93\u5165\u5bc6\u7801\u51fd\u542f\u7528\u8bd5\u5377");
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
            LOGGER.error("MkSerTaskServiceImpl\uff1asynUploadStuOef Error,message={}", (Object)e.getMessage(), (Object)e);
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
            LOGGER.info("\u7b54\u5377\u5305{}\u4e0a\u4f20\u6210\u529f\uff1a", (Object)stuOef);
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
            LOGGER.error("MkSerTaskServiceImpl\uff1agetAllLocalPaper Error,code={},message={}", -1, e.getMessage(), e);
            jsonResult.setFailSystemError("\u83b7\u53d6\u672c\u5730\u8bd5\u5377\u5f02\u5e38\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
                LOGGER.warn("MkTaskServiceImpl:getAllLocalPaperWithState \u670d\u52a1\u7aef\u65f6\u95f4\u83b7\u53d6\u5931\u8d25\uff0c\u964d\u7ea7\u4f7f\u7528\u672c\u5730\u65f6\u95f4");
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
                        jsonResult.setFailBusinessError("\u83b7\u53d6\u4efb\u52a1\u8bd5\u5377\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                    }
                }
                catch (Exception ignore) {
                    jsonResult.setFailBusinessError("\u83b7\u53d6\u4efb\u52a1\u8bd5\u5377\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
                        LOGGER.warn("MkTaskServiceImpl:getAllLocalPaperWithState \u89e3\u6790PaperList\u5931\u8d25, value={}, msg={}", (Object)paperListStr, (Object)e.getMessage());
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
            jsonResult.setFailSystemError("\u83b7\u53d6\u672c\u5730\u8bd5\u5377\u72b6\u6001\u5f02\u5e38\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
        }
        return jsonResult;
    }

    @Override
    public void exportStudentData(String savePath, String taskId, String taskName, String clientVersion, String userId, String schoolName) {
        LOGGER.info("[exportStudentData]::\u5bfc\u51fa\u8003\u8bd5\u6570\u636e" + taskId);
        String destDirName = String.format("%s_%s_%s", taskName, "\u5f85\u4e0a\u4f20\u6570\u636e", LocalDateTime.now().toString("yyyyMMdd"));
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
                throw new BusinessError("\u8003\u751f\u7b54\u5377\u5747\u5df2\u4e0a\u4f20\uff0c\u65e0\u9700\u5bfc\u51fa\u6570\u636e");
            }
            LOGGER.info("[exportStudentData]::\u5bfc\u51fa\u8003\u8bd5\u6570\u636e\u521d\u59cb\u5316\u5b8c\u6210,\u672c\u6b21\u5bfc\u51fa\u6570\u636e" + ((index - 1) * max + curCount) + "\u4efd");
            String taskDbFile = PackagePathUtil.getTaskPath(taskId);
            String uuid = UUID.randomUUID().toString();
            String uploadPath = this.getTaskUploadPath(taskId);
            LOGGER.info("[exportStudentData]::\u5bfc\u51fa\u8003\u8bd5\u6570\u636e\uff0c\u4e0a\u4f20\u8def\u5f84" + uploadPath);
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
                    LOGGER.info("[exportStudentData]::\u5bfc\u51fa\u8003\u8bd5\u6570\u636e\u5f00\u59cb\u538b\u5305");
                    boolean zipR = KernelUtil.compress(destTaskPath + File.separator + i + File.separator + "*", destZipFile, randomPwd, "7z");
                    LOGGER.info("[exportStudentData]::\u5bfc\u51fa\u8003\u8bd5\u6570\u636e\u538b\u5305\u5b8c\u6210");
                    if (!zipR) {
                        throw new BusinessError("\u538b\u7f29\u5bfc\u51fa\u6570\u636e\u5931\u8d25");
                    }
                } else {
                    throw new BusinessError("\u4fdd\u5b58Json\u6570\u636e\u5931\u8d25");
                }
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(destTaskPath + File.separator + i);
                Integer n = i;
                Integer n3 = i = Integer.valueOf(i + 1);
            }
            LOGGER.info("[exportStudentData]::\u5bfc\u51fa\u8003\u8bd5\u6570\u636e\u7ed3\u675f");
        }
        catch (BusinessError be) {
            throw be;
        }
        catch (Exception ex) {
            LOGGER.error(Arrays.toString(ex.getStackTrace()));
            throw new BusinessError("\u5bfc\u51fa\u6570\u636e\u5931\u8d25\uff0c\u53ef\u80fd\u662f\u78c1\u76d8\u7a7a\u95f4\u4e0d\u8db3\u5bfc\u81f4\uff0c\u8bf7\u786e\u8ba4\u540e\u91cd\u8bd5\u3002");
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
                jsonResult.setFailBusinessError("\u672c\u5730\u8bd5\u5377\u5220\u9664\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
            }
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl\uff1adeleteLocalPaper Error,code={},message={}", -1, e.getMessage(), e);
            jsonResult.setFailSystemError("\u672c\u5730\u8bd5\u5377\u5220\u9664\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
            LOGGER.info("[importOutLinePaper]\u78c1\u76d8\u7a7a\u95f4\u8fc7\u5c0f\u3002");
            jsonResult.setFailBusinessError("\u8bd5\u5377\u5bfc\u5165\u5931\u8d25\uff0c\u5269\u4f59\u78c1\u76d8\u7a7a\u95f4\u8fc7\u5c0f\uff0c\u8bf7\u6e05\u7406\u540e\u91cd\u8bd5\u3002");
            return jsonResult;
        }
        try {
            if (StringUtils.isNullOrEmpty(outlinePath).booleanValue()) {
                LOGGER.info("[importOutLinePaper]\u6240\u9009\u8def\u5f84\u4e3a\u7a7a\u3002");
                jsonResult.setFailBusinessError("\u8bd5\u5377\u5bfc\u5165\u5931\u8d25\uff0c\u8bf7\u91cd\u8bd5\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                JsonResult<Map<String, Object>> jsonResult2 = jsonResult;
                return jsonResult2;
            }
            if (!KernelUtil.unCompress(outlinePath, tempPath, "ZmzxMDYMMDQ2UWYxYTQ3NTA5MDQyOTY0MjRkNGM5YTg").booleanValue()) {
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(tempPath);
                LOGGER.error("MkSerTaskServiceImpl:importOutLinePaper Error,massage=\u5bfc\u5165\u672c\u5730\u8bd5\u5377\u5931\u8d25\uff01");
                jsonResult.setFailBusinessError("\u6240\u9009\u8bd5\u5377\u5305\u89e3\u538b\u5931\u8d25\uff01");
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
                    LOGGER.info("\u5f00\u59cb\u5bfc\u5165\u8bd5\u5377\u5305\uff0cpaperCode:{}", (Object)paperId);
                    String fileMd5 = MD5Helper.getMD5(new File(tempPath + File.separator + fileUrl));
                    if (serMd5Code.isEmpty()) {
                        serMd5Code = fileMd5;
                    }
                    if (!fileMd5.equals(serMd5Code)) {
                        LOGGER.error("MkSerTaskServiceImpl:importOutLinePaper Error,massage=\u8bd5\u5377\u5305\u5bfc\u5165\u540emd5\u6821\u9a8c\u4e0d\u4e00\u81f4\uff01\uff0c\u8bd5\u5377id\uff1a{}", (Object)paperId);
                        jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
                        LOGGER.error("MkSerTaskServiceImpl:importOutLinePaper Error,massage=\u8bd5\u5377\u5305\u89e3\u538b\u5931\u8d25\uff01paperId:{}", (Object)paperId);
                        com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(paperUnzipTemp);
                        jsonResult.setFailBusinessError("\u8bd5\u5377\u5bfc\u5165\u5931\u8d25\uff0c\u8bf7\u91cd\u8bd5\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                        JsonResult<Map<String, Object>> jsonResult5 = jsonResult;
                        return jsonResult5;
                    }
                    File paperDir = new File(paperUnzipTemp, paperId);
                    if (!this.writeItemXmlFiles(paperDir)) {
                        com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(paperUnzipTemp);
                        jsonResult.setFailBusinessError("\u8bd5\u5377\u5bfc\u5165\u5931\u8d25\uff0c\u8bf7\u91cd\u8bd5\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                        JsonResult<Map<String, Object>> jsonResult6 = jsonResult;
                        return jsonResult6;
                    }
                    String curPaperPwd = KernelUtil.encryptSecretKey(paperCode, randomSalt);
                    if (!KernelUtil.compress(paperUnzipTemp + File.separator + paperId + File.separator + "*", destPaperPath, curPaperPwd, "7z").booleanValue()) {
                        com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(paperUnzipTemp);
                        com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(tempPath);
                        LOGGER.error("MkSerTaskServiceImpl:importOutLinePaper Error,massage=\u672c\u5730\u8bd5\u5377\u4f7f\u7528\u52a8\u6001\u5bc6\u7801\u52a0\u5bc6\u5931\u8d25\uff01");
                        jsonResult.setFailBusinessError("\u8bd5\u5377\u5bfc\u5165\u5931\u8d25\uff0c\u8bf7\u91cd\u8bd5\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
                    LOGGER.info("[importOutLinePaper]\u5bfc\u5165\u8bd5\u5377\u5305\u5b8c\u6bd5\u3002\u8bd5\u5377code{}", (Object)paperCode);
                    continue;
                }
                LOGGER.info("[importOutLinePaper]{}\u5bfc\u5165\u672c\u5730\u7f13\u5b58\u8bd5\u5377\u3002", (Object)paperCode);
            }
            boolean insetResult = true;
            if (!listUpdatePaper.isEmpty()) {
                insetResult = this.examInfoDao.batchUpdateLocalPaper(listUpdatePaper);
            }
            if (!listInsertPaper.isEmpty()) {
                insetResult = this.examInfoDao.batchInsertLocalPaper(listInsertPaper);
            }
            if (!insetResult) {
                LOGGER.error("MkSerTaskServiceImpl:importOutLinePaper Error,massage=\u5bfc\u5165\u672c\u5730\u8bd5\u5377\u5931\u8d25\uff01");
                jsonResult.setFailBusinessError("\u8bd5\u5377\u5bfc\u5165\u5931\u8d25\uff0c\u8bf7\u91cd\u8bd5\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                JsonResult<Map<String, Object>> jsonResult8 = jsonResult;
                return jsonResult8;
            }
            mapResult.put("result", Boolean.valueOf(true));
            mapResult.put("count", Integer.valueOf(importCount));
            jsonResult.setSuccess(mapResult);
        }
        catch (Exception e) {
            LOGGER.error("MkSerTaskServiceImpl:importOutLinePaper Error,massage={}", (Object)e.getMessage());
            jsonResult.setFailBusinessError("\u8bd5\u5377\u5bfc\u5165\u5931\u8d25\uff0c\u8bf7\u91cd\u8bd5\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
            jsonResult.setFailBusinessError("\u83b7\u53d6\u672c\u5730\u8bd5\u5377\u72b6\u6001\u5931\u8d25\uff0c\u8bf7\u91cd\u8bd5\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
                throw new BusinessError("\u4fee\u6539app.json\u6587\u4ef6\u65f6\u53d1\u751f\u9519\u8bef");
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
        sheet1 = MkConfig.periodType.equals("1") ? workbook.createSheet("\u6d4b\u8bd5\u8be6\u60c5") : workbook.createSheet("\u8003\u8bd5\u8be6\u60c5");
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
        font.setFontName("\u5fae\u8f6f\u96c5\u9ed1");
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
            strBuilder.append("\u76d1\u8003\u8001\u5e08\uff1a" + jsonObject.getString("teachers"));
        }
        strBuilder.append("\r\n");
        if (MkConfig.periodType.equals("1")) {
            strBuilder.append("\u53ef\u6d4b\u8bd5\u65f6\u95f4\uff1a" + (taskType == Constants.MkSourcePlanType.TASK ? "\u968f\u65f6" : jsonObject.getString("startTime")));
            strBuilder.append("\r\n");
            strBuilder.append("\u6d4b\u8bd5\u73ed\u7ea7\uff1a" + jsonObject.getString("strClassNames"));
        } else {
            strBuilder.append("\u53ef\u8003\u8bd5\u65f6\u95f4\uff1a" + (taskType == Constants.MkSourcePlanType.TASK ? "\u968f\u65f6" : jsonObject.getString("startTime")));
            strBuilder.append("\r\n");
            strBuilder.append("\u8003\u8bd5\u73ed\u7ea7\uff1a" + jsonObject.getString("strClassNames"));
        }
        strBuilder.append("\r\n");
        strBuilder.append("\u521b\u5efa\u65f6\u95f4\uff1a" + jsonObject.getString("createTime"));
        taskInfoCell.setCellValue(strBuilder.toString());
        sheet1.getRow(1).setHeightInPoints(100.0f);
        taskInfoCell.setCellStyle(leftCellStyle);
        String taskReportStr = String.format("\u8003\u751f\u8be6\u60c5\uff1a\u603b\u4eba\u6570 %s\u4eba | \u8003\u8bd5\u6210\u529f %s\u4eba | \u8003\u8bd5\u5931\u8d25 %s\u4eba | \u672a\u8003 %s\u4eba", allexamNum, successNum, failNum, allexamNum - successNum - failNum);
        if (MkConfig.periodType.equals("1")) {
            taskReportStr = String.format("\u5b66\u751f\u8be6\u60c5\uff1a\u603b\u4eba\u6570 %s\u4eba | \u6d4b\u8bd5\u6210\u529f %s\u4eba | \u6d4b\u8bd5\u5931\u8d25 %s\u4eba | \u672a\u6d4b %s\u4eba", allexamNum, successNum, failNum, allexamNum - successNum - failNum);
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
        studentNameHeaderCell.setCellValue("\u59d3\u540d");
        if (MkConfig.periodType.equals("1")) {
            studentNoHeaderCell.setCellValue("\u5b66\u53f7");
            studentExamTimeHeaderCell.setCellValue("\u6d4b\u8bd5\u65f6\u95f4");
        } else {
            studentNoHeaderCell.setCellValue("\u8003\u53f7");
            studentExamTimeHeaderCell.setCellValue("\u8003\u8bd5\u65f6\u95f4");
        }
        studentClassNameHeaderCell.setCellValue("\u73ed\u7ea7");
        studentExamStateHeaderCell.setCellValue("\u72b6\u6001");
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
                        studentExamStateCell.setCellValue("\u672a\u6d4b");
                        continue;
                    }
                    if (examState == Constants.ExamState.EXAM_SUCCESS) {
                        studentExamStateCell.setCellValue("\u6d4b\u8bd5\u6210\u529f");
                        continue;
                    }
                    studentExamStateCell.setCellValue("\u6d4b\u8bd5\u5931\u8d25");
                    continue;
                }
                if (examState == Constants.ExamState.DEFAULT) {
                    studentExamStateCell.setCellValue("\u672a\u8003");
                    continue;
                }
                if (examState == Constants.ExamState.EXAM_SUCCESS) {
                    studentExamStateCell.setCellValue("\u8003\u8bd5\u6210\u529f");
                    continue;
                }
                studentExamStateCell.setCellValue("\u8003\u8bd5\u5931\u8d25");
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
                LOGGER.debug("MkTaskServiceImpl::synchronizeOssToken \u4ece\u7f13\u5b58\u83b7\u53d6Token\u6210\u529f, taskId={}", (Object)taskId);
                return ossConfig;
            }
            LOGGER.info("MkTaskServiceImpl::synchronizeOssToken \u8bf7\u6c42\u8fdc\u7aefToken, taskId={}, isFlush={}", (Object)taskId, (Object)isFlush);
            String key = TokenUtil.getOssAuthKey(objectPath + "/");
            HashMap<String, String> param = Maps.newHashMap();
            param.put("key", key);
            JsonResult<String> result = MkConfig.ApiRequestUtil.PostForm("/jk/user/user/sts/url/ticket", MkConfig.Token, JsonUtil.toJsonString(param), 1);
            Integer resultCode = result.getCode();
            if (!resultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkTaskServiceImpl::synchronizeOssToken \u8fdc\u7aef\u8bf7\u6c42\u5931\u8d25, resultCode={}", (Object)resultCode);
            } else {
                String serData = result.getData();
                JSONObject jsonObject = JSON.parseObject(serData);
                this.extractOssCredentials(jsonObject, ossConfig);
                RMapCache<String, String> mapCache2 = this.redissonClient.getMapCache("oss_token_data");
                mapCache2.put(taskId, serData, 50L, TimeUnit.MINUTES);
                LOGGER.info("MkTaskServiceImpl::synchronizeOssToken Token\u5df2\u7f13\u5b58, taskId={}, ttl={}min", (Object)taskId, (Object)50);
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
                    jsonResult.setFailBusinessError("\u83b7\u53d6\u4efb\u52a1\u8bd5\u5377\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                }
            }
            catch (Exception ignore) {
                jsonResult.setFailBusinessError("\u83b7\u53d6\u4efb\u52a1\u8bd5\u5377\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
            }
            return false;
        }
        List<AiResPaperInfo> aiResPaperInfos = JSONObject.parseArray(paperResult.getData(), AiResPaperInfo.class);
        if (aiResPaperInfos == null || aiResPaperInfos.isEmpty()) {
            LOGGER.error("MkSerTaskServiceImpl:paper_findByIds \u8fd4\u56de\u4e3a\u7a7a, paperId={}", (Object)paperId);
            jsonResult.setFailBusinessError("\u83b7\u53d6\u4efb\u52a1\u8bd5\u5377\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
            LOGGER.info("\u8bd5\u5377\u5305{}\uff0c\u672c\u5730\u5df2\u7ecf\u5b58\u5728\uff0c\u542f\u7528\u672c\u5730\u7f13\u5b58\u8bd5\u5377\u3002", (Object)paperCode);
            if (firstPaperInfoMap.isEmpty()) {
                firstPaperInfoMap.put("paperId", paperId);
                firstPaperInfoMap.put("personalPaperType", personalPaperType);
            }
            return true;
        }
        LOGGER.info("\u5f00\u59cb\u4e0b\u8f7d\u8003\u8bd5\u5305\uff0c\u8bd5\u5377\u540d\u79f0:{}\uff0c\u8bd5\u5377code:{}", (Object)paperName, (Object)paperCode);
        JSONArray itemIdsList = JSONArray.parseArray(aiResPaperInfo.getItems());
        ArrayList<String> itemIds = new ArrayList<String>();
        for (Object object : itemIdsList) {
            JSONObject jsonObject = (JSONObject)object;
            itemIds.add(jsonObject.getString("id"));
        }
        long itemsStart = System.currentTimeMillis();
        List<MkItemConvertDto> itemsLst = this.getItemsInfo(itemIds, paperTemplateCode);
        LOGGER.info("[\u8017\u65f6\u7edf\u8ba1] handleSinglePaper \u83b7\u53d6\u5e76\u8f6c\u6362\u8bd5\u9898 paperCode={} \u8017\u65f6={}ms, \u8bd5\u9898\u6570={}", paperCode, System.currentTimeMillis() - itemsStart, itemIds.size());
        if (itemsLst.isEmpty()) {
            LOGGER.error("MkSerTaskServiceImpl:handleSinglePaper Error, massage={}", (Object)"\u672a\u83b7\u53d6\u5230\u8bd5\u9898\uff01");
            jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
        LOGGER.info("[\u8017\u65f6\u7edf\u8ba1] handleSinglePaper \u4e0b\u8f7d\u8bd5\u5377\u5305paper.zip paperCode={} \u8017\u65f6={}ms", (Object)paperCode, (Object)(System.currentTimeMillis() - downloadStart));
        String zipPwd = CommUtils.getZipPassword(new File(saveTempZip));
        long deCompressStart = System.currentTimeMillis();
        if (!Zip4jUtils.deCompress(saveTempZip, saveTempPath, zipPwd)) {
            LOGGER.error("MkSerTaskServiceImpl:handleSinglePaper Error, massage={}", (Object)"\u8bd5\u5377\u5305\u4e0d\u5b8c\u6574\u6216\u89e3\u538b\u5931\u8d25\uff01");
            jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
            com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(saveTempPath);
            return false;
        }
        LOGGER.info("[\u8017\u65f6\u7edf\u8ba1] handleSinglePaper \u89e3\u538b\u8bd5\u5377\u5305 paperCode={} \u8017\u65f6={}ms", (Object)paperCode, (Object)(System.currentTimeMillis() - deCompressStart));
        com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(saveTempZip);
        String paperFilesPath = saveTempPath + File.separator + paperId + File.separator;
        String universalFile = paperFilesPath + "universal.json";
        if (!com.iflytek.utp.commons.util.FileUtils.exist(universalFile)) {
            LOGGER.error("MkSerTaskServiceImpl:handleSinglePaper Error,massage= \u7f3a\u5931universal.json\u6587\u4ef6\uff01");
            jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
            LOGGER.error("MkSerTaskServiceImpl:handleSinglePaper Error,massage=\u672c\u5730\u8bd5\u5377\u4f7f\u7528\u52a8\u6001\u5bc6\u7801\u52a0\u5bc6\u5931\u8d25\uff01");
            jsonResult.setFailBusinessError("\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u4e0b\u8f7d\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
            return false;
        }
        LOGGER.info("[\u8017\u65f6\u7edf\u8ba1] handleSinglePaper \u538b\u7f29paperitem.zip paperCode={} \u8017\u65f6={}ms", (Object)paperCode, (Object)(System.currentTimeMillis() - compressStart));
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
        LOGGER.info("\u4e0b\u8f7d\u66f4\u65b0\u8bd5\u5377\u5305\u5b8c\u6bd5\u3002\u8bd5\u5377code{}", (Object)paperCode);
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
                LOGGER.error("MkSerTaskServiceImpl: \u83b7\u53d6\u8bd5\u9898\u5217\u8868 Error,code={},massage={}", (Object)itemListResultCode, (Object)itemListResult.getMessage());
                String tipsMsg = "\u83b7\u53d6\u8bd5\u5377\u8bd5\u9898\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002";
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
                LOGGER.error("MkSerTaskServiceImpl: \u8bd5\u5377\u683c\u5f0f\u8f6c\u6362 Error,code={},massage={}", (Object)convertItemListResultCode, (Object)convertItemListResult.getMessage());
                JSONObject resultObj = JSONObject.parseObject(convertItemListResult.getMessage());
                if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    throw new BusinessError("\u8bd5\u5377\u8bd5\u9898\u8f6c\u6362\u5931\u8d25\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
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
                LOGGER.error("MkSerTaskServiceImpl:writeItemXmlFiles Error,path={},message=\u7f3a\u5931universal.json\u6587\u4ef6\uff01", (Object)universalFile);
                return false;
            }
            JSONObject universalJson = JSONObject.parseObject(com.iflytek.utp.commons.util.FileUtils.readFileToString(universalFile, "utf-8"));
            String string = paperId = universalJson == null ? null : universalJson.getString("id");
            if (universalJson == null) {
                LOGGER.error("MkSerTaskServiceImpl:writeItemXmlFiles Error,path={},message=universal.json\u89e3\u6790\u5931\u8d25\uff01", (Object)universalFile);
                return false;
            }
            String paperTemplateCode = universalJson.getString("templateCode");
            JSONArray itemArr = universalJson.getJSONArray("items");
            if (itemArr == null || itemArr.isEmpty()) {
                LOGGER.error("MkSerTaskServiceImpl:writeItemXmlFiles Error,paperId={},message=universal.json\u4e2d\u672a\u53d6\u5230\u8bd5\u9898\u5217\u8868\uff01", (Object)paperId);
                return false;
            }
            ArrayList<String> itemIds = new ArrayList<String>(itemArr.size());
            for (Object o : itemArr) {
                itemIds.add(((JSONObject)o).getString("id"));
            }
            List<MkItemConvertDto> itemsLst = this.getItemsInfo(itemIds, paperTemplateCode);
            if (itemsLst.isEmpty()) {
                LOGGER.error("MkSerTaskServiceImpl:writeItemXmlFiles Error,paperId={},message=\u672a\u83b7\u53d6\u5230\u8bd5\u9898\u8f6c\u6362\u7ed3\u679c\uff01", (Object)paperId);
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
                LOGGER.warn("[CSS] paperFlowGCH.xmlPath \u7f3a\u5931\u6216\u65e0\u76ee\u5f55\u5c42\u7ea7\uff0c\u8df3\u8fc7\u6837\u5f0f\u8868\u4e0b\u8f7d, xmlPath={}", (Object)xmlPath);
                return;
            }
            String cssPath = xmlPath.substring(0, xmlPath.lastIndexOf(47) + 1) + "assessmentTest.css";
            boolean present = HttpUtil.httpGetFileIfPresent(templateInfo.getBaseUrl() + cssPath + templateInfo.getBaseSign(), cssSavePath);
            if (!present) {
                LOGGER.warn("[CSS] \u8fdc\u7aef\u4e0d\u5b58\u5728\u6837\u5f0f\u8868\uff0c\u8df3\u8fc7, cssPath={}", (Object)cssPath);
                return;
            }
            File cssFile = new File(cssSavePath);
            LOGGER.info("[CSS] \u6837\u5f0f\u8868\u4e0b\u8f7d\u5b8c\u6210, cssPath={}, \u843d\u4f4d={}, size={}B", cssPath, cssSavePath, cssFile.length());
        }
        catch (Exception e) {
            LOGGER.warn("[CSS] \u6837\u5f0f\u8868\u4e0b\u8f7d\u5931\u8d25\uff0c\u4e0d\u963b\u65ad\u4efb\u52a1\u4e0b\u8f7d, taskId={}, massage={}", taskId, e.getMessage(), e);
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
                LOGGER.error("MkSerTaskServiceImpl:handleTemplate Error,Massage:{}", (Object)"\u672c\u5730flow\u5305\u89e3\u538b\u5931\u8d25\uff01");
                return false;
            }
            com.iflytek.utp.commons.util.FileUtils.copyDir(Constants.ResourceContants.RESOURCE_MKTEMPLATE, sourceMkTaskDir);
            LOGGER.info("\u5f00\u59cb\u5904\u7406\u6d41\u7a0b\u6a21\u7248");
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
                    LOGGER.error("MkSerTaskServiceImpl:handleTemplate Error, massage={}", (Object)"task.db3=>Configuration\u8868\u63d2\u5165\u5931\u8d25");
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
                LOGGER.error("\u542c\u529b\u3001\u53e3\u8bed\u6a21\u5f0fschema\u89e3\u6790\u5931\u8d25: {}", (Object)e.getMessage(), (Object)e);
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
            LOGGER.info("\u5f00\u59cb\u6e05\u9664\u5386\u53f2\u4efb\u52a1\uff0c\u6e05\u9664\u65f6\u95f4\u70b9\uff1a{}", (Object)threeMonthsAgoStr);
            List<Map<String, Object>> historyTasks = this.examInfoDao.listHistoryTasks(7, threeMonthsAgoStr);
            List<String> taskIdsToDelete = historyTasks.stream().map(task -> (String)task.get("TaskId")).filter(taskId -> taskId != null && !taskId.isEmpty()).collect(Collectors.toList());
            LOGGER.info("\u627e\u5230 {} \u4e2a\u9700\u8981\u6e05\u9664\u7684\u5386\u53f2\u4efb\u52a1", (Object)taskIdsToDelete.size());
            for (String taskId2 : taskIdsToDelete) {
                String taskDir = Constants.ResourceContants.RESOURCE_KDXF + File.separator + taskId2;
                File[] taskDirFile = new File(taskDir);
                if (!taskDirFile.exists()) continue;
                long dirSize = com.iflytek.utp.commons.util.FileUtils.sizeOfDirectory((File)taskDirFile);
                boolean deleted = com.iflytek.utp.commons.util.FileUtils.deleteQuietly((File)taskDirFile);
                if (deleted) {
                    ++clearedTaskCount;
                    clearedSize += dirSize;
                    LOGGER.info("\u5220\u9664\u4efb\u52a1\u76ee\u5f55\u6210\u529f\uff1a{}, \u5927\u5c0f\uff1a{} bytes", (Object)taskDir, (Object)dirSize);
                    continue;
                }
                LOGGER.warn("\u5220\u9664\u4efb\u52a1\u76ee\u5f55\u5931\u8d25\uff1a{}", (Object)taskDir);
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
                            LOGGER.info("\u5220\u9664\u5386\u53f2\u5907\u4efd\u6210\u529f\uff1a{}, \u5927\u5c0f\uff1a{} bytes", (Object)folderName, (Object)folderSize);
                            continue;
                        }
                        LOGGER.warn("\u5220\u9664\u5386\u53f2\u5907\u4efd\u5931\u8d25\uff1a{}", (Object)folderName);
                    }
                    catch (Exception e) {
                        LOGGER.warn("\u89e3\u6790\u5907\u4efd\u6587\u4ef6\u5939\u540d\u79f0\u5931\u8d25\uff1a{}", (Object)folderName);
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
                            LOGGER.info("\u5220\u9664\u5386\u53f2\u65e5\u5fd7\u6210\u529f\uff1a{}, \u5927\u5c0f\uff1a{} bytes", (Object)folderName, (Object)folderSize);
                            continue;
                        }
                        LOGGER.warn("\u5220\u9664\u5386\u53f2\u65e5\u5fd7\u5931\u8d25\uff1a{}", (Object)folderName);
                    }
                    catch (Exception e) {
                        LOGGER.warn("\u89e3\u6790\u65e5\u5fd7\u6587\u4ef6\u5939\u540d\u79f0\u5931\u8d25\uff1a{}", (Object)folderName);
                    }
                }
            }
            if (!taskIdsToDelete.isEmpty() && !(dbDeleted = this.examInfoDao.batchDeleteTask(taskIdsToDelete))) {
                LOGGER.warn("\u4ece\u6570\u636e\u5e93\u5220\u9664\u4efb\u52a1\u8bb0\u5f55\u5931\u8d25");
            }
            double clearedSizeMB = (double)clearedSize / 1048576.0;
            String summaryMsg = String.format("\u6210\u529f\u6e05\u9664 %d \u4e2a\u5386\u53f2\u4efb\u52a1\u3001%d \u4e2a\u5386\u53f2\u5907\u4efd\u3001%d \u4e2a\u65e5\u5fd7\u6587\u4ef6\u5939\uff0c\u91ca\u653e\u7a7a\u95f4 %.2f MB", clearedTaskCount, clearedHistoryCount, clearedLogCount, clearedSizeMB);
            LOGGER.info("\u5386\u53f2\u4efb\u52a1\u6e05\u9664\u5b8c\u6210 - {}", (Object)summaryMsg);
            result.setData(true);
            result.setSuccess(true);
            result.setMessage(summaryMsg);
        }
        catch (Exception e) {
            LOGGER.error("\u6e05\u9664\u5386\u53f2\u4efb\u52a1\u5931\u8d25", e);
            result.setData(false);
            result.setSuccess(false);
            result.setMessage("\u6e05\u9664\u5386\u53f2\u4efb\u52a1\u5931\u8d25\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
        }
        return result;
    }
}

