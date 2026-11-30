/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.controller.manager;

import com.alibaba.fastjson.JSONObject;
import com.iflytek.utp.commons.annotation.SingleParam;
import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.common.JsonResponseStatus;
import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.commons.config.MkConfig;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.FileUtils;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.dao.ConfigDao;
import com.iflytek.utp.dao.LoginDao;
import com.iflytek.utp.dao.dto.OnlineUploadAnsDto;
import com.iflytek.utp.dao.dto.UtmPlanTaskDto;
import com.iflytek.utp.dao.pojo.ExamInfoTask;
import com.iflytek.utp.dao.pojo.ManagerCenters;
import com.iflytek.utp.dao.pojo.TaskDetailParams;
import com.iflytek.utp.dao.vo.ExportAnsPackVo;
import com.iflytek.utp.dao.vo.ProgressVo;
import com.iflytek.utp.dao.vo.TaskDetailVo;
import com.iflytek.utp.service.TaskService;
import com.iflytek.utp.service.UtmWebService;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import org.apache.commons.codec.binary.Hex;
import org.apache.commons.collections4.CollectionUtils;
import org.redisson.api.RBucket;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping(value={"/task"})
public class TaskController {
    private static final Logger log = LoggerFactory.getLogger(TaskController.class);
    @Value(value="${task.password}")
    private String taskPassword;
    @Autowired
    private TaskService taskService;
    @Autowired
    private ConfigDao configDao;
    @Autowired
    private LoginDao loginDao;
    @Autowired
    private RestTemplate restTemplate;
    @Autowired
    private RedissonClient redissonClient;
    @Autowired
    private UtmWebService utmWebService;

    @GetMapping(value={"/listTask"})
    public JsonResult<List<ExamInfoTask>> listTask(HttpServletRequest request) {
        String token = request.getHeader("token");
        List<ExamInfoTask> examInfoTasks = this.taskService.listTask(token);
        JsonResult<List<ExamInfoTask>> result = new JsonResult<List<ExamInfoTask>>();
        result.setSuccess(examInfoTasks);
        return result;
    }

    @GetMapping(value={"/getTaskDetails"})
    public JsonResult<TaskDetailVo> getTaskDetails(@Valid TaskDetailParams taskDetailParams) {
        if (StringUtils.isBlank(taskDetailParams.getTaskId())) {
            throw new BusinessError("taskId\u4e3a\u7a7a\uff01");
        }
        JsonResult<TaskDetailVo> jsonResult = new JsonResult<TaskDetailVo>();
        jsonResult.setSuccess(this.taskService.getTaskDetail(taskDetailParams));
        return jsonResult;
    }

    @PostMapping(value={"/insertTask"})
    public JsonResult<Integer> insertTask(@RequestParam(value="taskFile") MultipartFile taskFile) {
        JsonResult<Integer> jsonResult = new JsonResult<Integer>();
        jsonResult.setSuccess(this.taskService.insertTask(taskFile));
        return jsonResult;
    }

    @GetMapping(value={"/onlineTaskList"})
    public JsonResult<List<UtmPlanTaskDto>> onlineTaskList(@RequestParam(value="orgId") String orgId) {
        JsonResult<List<UtmPlanTaskDto>> jsonResult = new JsonResult<List<UtmPlanTaskDto>>();
        List<UtmPlanTaskDto> taskDtos = this.utmWebService.getPlanTaskList(orgId);
        jsonResult.setSuccess(taskDtos);
        return jsonResult;
    }

    @PostMapping(value={"/onlineInsertTask"})
    public JsonResult<Integer> onlineInsertTask(@SingleParam(value="taskId") String taskId) {
        JsonResult<Integer> jsonResult;
        block11: {
            jsonResult = new JsonResult<Integer>();
            FileInputStream inputStream = null;
            try {
                String taskFolderPath = Constants.ResourceContants.RESOURCES_TEMP;
                String tempTaskFilePath = taskFolderPath + File.separator + "taskTemp.oec";
                if (this.taskService.downloadTaskOnline(taskId, tempTaskFilePath)) {
                    File taskFile = new File(tempTaskFilePath);
                    this.taskService.insertTask(FileUtils.getMultipartFile(taskFile));
                    jsonResult.setSuccess();
                    break block11;
                }
                throw new BusinessError("\u8003\u573a" + (MkConfig.periodType.equals("1") ? "\u6d4b\u8bd5" : "\u8003\u8bd5") + "\u4efb\u52a1\u4e0b\u8f7d\u5931\u8d25\uff01");
            }
            catch (Exception e) {
                throw new BusinessError(e.getMessage());
            }
            finally {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    }
                    catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
        return jsonResult;
    }

    @GetMapping(value={"/deleteTask"})
    public JsonResult<Boolean> deleteTask(String taskId) {
        if (StringUtils.isBlank(taskId)) {
            throw new BusinessError("taskId\u4e3a\u7a7a\uff01");
        }
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        if (this.taskService.deleteTask(taskId)) {
            jsonResult.setSuccess();
        } else {
            jsonResult.setFail(JsonResponseStatus.FAILURE);
        }
        return jsonResult;
    }

    @GetMapping(value={"/checkEndTask"})
    public JsonResult<Integer> checkEndTask(String taskId) {
        if (StringUtils.isBlank(taskId)) {
            throw new BusinessError("taskId\u4e3a\u7a7a\uff01");
        }
        JsonResult<Integer> jsonResult = new JsonResult<Integer>();
        Map<String, Integer> map = this.taskService.checkEndTask(taskId);
        if (map.get("recoverCount") > 0) {
            jsonResult.setSuccess(0);
            jsonResult.setMessage(String.valueOf(map.get("recoverCount")));
        } else if (map.get("unExamCount") > 0) {
            jsonResult.setSuccess(1);
            jsonResult.setMessage(String.valueOf(map.get("unExamCount")));
        } else {
            jsonResult.setSuccess();
        }
        return jsonResult;
    }

    @GetMapping(value={"/endTask"})
    public JsonResult<Integer> endTask(String taskId) {
        if (StringUtils.isBlank(taskId)) {
            throw new BusinessError("taskId\u4e3a\u7a7a\uff01");
        }
        JsonResult<Integer> jsonResult = new JsonResult<Integer>();
        if (this.taskService.endTask(taskId) == 1) {
            jsonResult.setSuccess();
        } else {
            jsonResult.setFail(JsonResponseStatus.FAILURE);
        }
        return jsonResult;
    }

    @GetMapping(value={"/checkExportAnsPack"})
    public JsonResult<ExportAnsPackVo> checkExportAnsPack(String taskId) {
        JsonResult<ExportAnsPackVo> result = new JsonResult<ExportAnsPackVo>();
        if (StringUtils.isBlank(taskId)) {
            throw new BusinessError("taskId\u4e0d\u80fd\u4e3a\u7a7a\uff01");
        }
        ExportAnsPackVo exportAnsPackVo = this.taskService.checkExportAnsPack(taskId);
        if (exportAnsPackVo.getSuccess().booleanValue()) {
            String answerPath = Constants.ResourceContants.RESOURCE_KDXF + File.separator + taskId;
            exportAnsPackVo.setAnswerPath(answerPath);
        }
        result.setSuccess(exportAnsPackVo);
        return result;
    }

    @GetMapping(value={"/exportAnswerPackage"})
    public JsonResult exportAnswerPackage(HttpServletResponse response, String taskId, String savePath) {
        JsonResult jsonResult = new JsonResult();
        if (StringUtils.isAnyBlank(taskId, savePath)) {
            throw new BusinessError("taskId\u6216\u50a8\u5b58\u8def\u5f84\u4e0d\u80fd\u4e3a\u7a7a\uff01");
        }
        String answerPath = Constants.ResourceContants.RESOURCE_KDXF + File.separator + taskId;
        this.taskService.exportAnswerPackage(taskId, answerPath, savePath, response);
        jsonResult.setSuccess();
        return jsonResult;
    }

    @PostMapping(value={"/setTaskConfiguration"})
    public JsonResult<Boolean> setTaskConfiguration(@SingleParam(value="taskId") String taskId) {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        if (StringUtils.isNullOrEmpty(taskId).booleanValue()) {
            throw new BusinessError("taskId\u53c2\u6570\u4e0d\u80fd\u4e3a\u7a7a");
        }
        HashMap<String, String> configMap = new HashMap<String, String>();
        if (Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
            configMap.put("ModuleName", "MockExam.upk");
        } else {
            configMap.put("ModuleName", "MockExamQTI2.upk");
        }
        this.configDao.setConfiguration(configMap, PackagePathUtil.getTaskPath(taskId), this.taskPassword);
        this.taskService.setTaskConfiguration(taskId);
        result.setSuccess(true);
        return result;
    }

    @GetMapping(value={"/getTaskConfig"})
    public JsonResult<String> getTaskConfig(String taskId, String key) {
        JsonResult<String> result = new JsonResult<String>();
        if (StringUtils.isAnyBlank(taskId, key)) {
            result.setFail(JsonResponseStatus.BlankParamsError);
            return result;
        }
        String value = this.taskService.getTaskConfig(taskId, key);
        if (StringUtils.isNotBlank(value)) {
            result.setSuccess(value);
        } else {
            result.setFail(JsonResponseStatus.NoResult);
        }
        return result;
    }

    @PostMapping(value={"/onlineUploadAnswer"})
    public JsonResult<ExportAnsPackVo> onlineUploadAnswer(@RequestBody OnlineUploadAnsDto uploadAnsDto) {
        JsonResult<ExportAnsPackVo> result = new JsonResult<ExportAnsPackVo>();
        ExportAnsPackVo exportAnsPackVo = this.taskService.onlineUploadAnswer(uploadAnsDto);
        result.setSuccess(exportAnsPackVo);
        return result;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @PostMapping(value={"/uploadTest"})
    public JsonResult uploadFile(@RequestBody OnlineUploadAnsDto uploadAnsDto) {
        String code;
        Constants.TOTAL_LENGTH = 0L;
        RBucket<String> utmUploadFlag = this.redissonClient.getBucket(uploadAnsDto.getPlanId() + "_" + uploadAnsDto.getTaskId() + "_" + uploadAnsDto.getOrgId() + "_" + uploadAnsDto.getExamRoomId() + "_utmUpload");
        utmUploadFlag.set("ok");
        log.info("---------upload start---------");
        List<ManagerCenters> managerCentersList = this.loginDao.getCenterByType(PackagePathUtil.getExamInfoPath(), 0);
        if (CollectionUtils.isEmpty(managerCentersList)) {
            throw new BusinessError("\u8bf7\u914d\u7f6e\u7ba1\u7406\u4e2d\u5fc3\u5730\u5740\uff01");
        }
        String address = managerCentersList.get(0).getAddress();
        if (StringUtils.isEmpty(address)) {
            throw new BusinessError("\u672a\u914d\u7f6e\u5728\u7ebf\u767b\u5f55\u5730\u5740\uff01");
        }
        String url = address + "/upload";
        log.info("---------md5 start---------");
        FileInputStream fileInputStream = null;
        try {
            int length;
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            fileInputStream = new FileInputStream(new File(uploadAnsDto.getFilePath()));
            byte[] buffer = new byte[8192];
            while ((length = fileInputStream.read(buffer)) != -1) {
                Constants.TOTAL_LENGTH += (long)length;
                messageDigest.update(buffer, 0, length);
            }
            code = new String(Hex.encodeHex(messageDigest.digest()));
        }
        catch (Exception e) {
            e.printStackTrace();
            JsonResult buffer = null;
            return buffer;
        }
        finally {
            try {
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
            }
            catch (IOException e) {
                e.printStackTrace();
            }
        }
        log.info("---------md5 end---------");
        MediaType type = MediaType.parseMediaType("multipart/form-data");
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(type);
        headers.set("planId", String.valueOf(uploadAnsDto.getPlanId()));
        headers.set("orgId", String.valueOf(uploadAnsDto.getOrgId()));
        headers.set("examRoomId", String.valueOf(uploadAnsDto.getExamRoomId()));
        headers.set("taskId", uploadAnsDto.getTaskId());
        headers.set("md5", code);
        LinkedMultiValueMap<String, FileSystemResource> form = new LinkedMultiValueMap<String, FileSystemResource>();
        FileSystemResource fileSystemResource = new FileSystemResource(uploadAnsDto.getFilePath());
        if (!fileSystemResource.exists()) {
            throw new BusinessError("\u538b\u7f29\u6587\u4ef6\u4e0d\u5b58\u5728\uff01");
        }
        form.add("file", fileSystemResource);
        HttpEntity files = new HttpEntity(form, headers);
        ResponseEntity<String> response = null;
        try {
            utmUploadFlag.delete();
            response = this.restTemplate.postForEntity(url, files, String.class, new Object[0]);
        }
        catch (Exception e) {
            throw new BusinessError(e.getMessage());
        }
        String result = (String)response.getBody();
        JSONObject jsonObject = JSONObject.parseObject(result);
        if (!"1000".equals(jsonObject.getString("code"))) {
            throw new BusinessError(jsonObject.getString("message"));
        }
        JsonResult res = new JsonResult();
        res.setSuccess();
        return res;
    }

    @PostMapping(value={"/getProgressFromUtm"})
    public JsonResult<ProgressVo> getProgressFromUtm(@RequestBody OnlineUploadAnsDto taskInfoDto) {
        JsonResult<ProgressVo> result = new JsonResult<ProgressVo>();
        result.setSuccess(this.taskService.getProgressFromUtm(taskInfoDto));
        return result;
    }

    @GetMapping(value={"/getExaminfoConfig"})
    public JsonResult<String> getExaminfoConfig(String key) {
        JsonResult<String> result = new JsonResult<String>();
        String value = this.taskService.getExaminfoConfig(key);
        result.setSuccess(value);
        return result;
    }
}

