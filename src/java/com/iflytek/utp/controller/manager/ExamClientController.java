/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.controller.manager;

import com.alibaba.fastjson.JSON;
import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.common.JsonResponseStatus;
import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.DateUtils;
import com.iflytek.utp.commons.util.FileUtils;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.commons.util.kernel.KernelUtil;
import com.iflytek.utp.dao.pojo.CheckReport;
import com.iflytek.utp.dao.pojo.Client;
import com.iflytek.utp.dao.pojo.ExamClient;
import com.iflytek.utp.dao.pojo.StudentReportInfo;
import com.iflytek.utp.dao.vo.AnswerProgressVo;
import com.iflytek.utp.dao.vo.DownloadPaperVo;
import com.iflytek.utp.dao.vo.EcpStateVo;
import com.iflytek.utp.dao.vo.ExamConfigVo;
import com.iflytek.utp.dao.vo.ExamStateVo;
import com.iflytek.utp.dao.vo.StartupInfoVo;
import com.iflytek.utp.service.EnvironmentCheckService;
import com.iflytek.utp.service.ExamClientsService;
import com.iflytek.utp.service.MonitorService;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import org.apache.commons.collections4.CollectionUtils;
import org.joda.time.DateTime;
import org.redisson.api.RBucket;
import org.redisson.api.RMap;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping(value={"/client"})
public class ExamClientController {
    private static final Logger LOGGER = LoggerFactory.getLogger(ExamClientController.class);
    @Autowired
    private ExamClientsService examClientsService;
    @Autowired
    private MonitorService monitorService;
    @Autowired
    private EnvironmentCheckService environmentCheckService;
    @Resource
    private RedissonClient redissonClient;
    @Value(value="${oec.password:dssxbwjls6b6s6h}")
    private String oecPassword;

    @PostMapping(value={"/registeExamClient"})
    public JsonResult<Integer> registClient(@Valid @RequestBody Client client) {
        JsonResult<Integer> jsonResult = new JsonResult<Integer>();
        Integer maxNum = this.examClientsService.registClient(client);
        jsonResult.setSuccess(maxNum);
        return jsonResult;
    }

    @PostMapping(value={"/batchModifyExamClient"})
    public JsonResult<Boolean> batchModifyExamClient(@RequestBody List<Client> clients) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        if (CollectionUtils.isEmpty(clients)) {
            jsonResult.setFail(JsonResponseStatus.BlankParamsError);
            return jsonResult;
        }
        if (this.examClientsService.batchModifyExamClient(clients).booleanValue()) {
            jsonResult.setSuccess(true);
        } else {
            jsonResult.setFail(JsonResponseStatus.BusinessError);
        }
        return jsonResult;
    }

    @PostMapping(value={"/autoModifyExamClient"})
    public JsonResult<Boolean> autoModifyExamClient(@RequestBody List<Client> clients) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        if (CollectionUtils.isEmpty(clients)) {
            jsonResult.setFail(JsonResponseStatus.BlankParamsError);
            return jsonResult;
        }
        if (this.examClientsService.autoModifyExamClient(clients).booleanValue()) {
            jsonResult.setSuccess(true);
        } else {
            jsonResult.setFail(JsonResponseStatus.BusinessError);
        }
        return jsonResult;
    }

    @PostMapping(value={"/modifyExamClient"})
    public JsonResult<Boolean> modifyExamClient(@RequestBody Client client) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        if (Objects.isNull(client)) {
            jsonResult.setFail(JsonResponseStatus.BlankParamsError);
            return jsonResult;
        }
        if (this.examClientsService.modifyExamClient(client).booleanValue()) {
            jsonResult.setSuccess(true);
        } else {
            jsonResult.setFail(JsonResponseStatus.BusinessError);
        }
        return jsonResult;
    }

    @PostMapping(value={"/clearClient"})
    public JsonResult<Boolean> clearClient(@RequestBody List<Client> clients) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        if (CollectionUtils.isEmpty(clients)) {
            jsonResult.setFail(JsonResponseStatus.BlankParamsError);
            return jsonResult;
        }
        if (this.examClientsService.clearClients(clients).booleanValue()) {
            jsonResult.setSuccess(true);
        } else {
            jsonResult.setFail(JsonResponseStatus.BusinessError);
        }
        return jsonResult;
    }

    @GetMapping(value={"/getAllClients"})
    public JsonResult<List<EcpStateVo>> getAllClients() {
        JsonResult<List<EcpStateVo>> result = new JsonResult<List<EcpStateVo>>();
        result.setSuccess(this.examClientsService.getAllClients());
        return result;
    }

    @PostMapping(value={"/deleteClient"})
    public JsonResult<Boolean> deleteClient(@RequestBody List<Client> clients) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        if (CollectionUtils.isEmpty(clients)) {
            jsonResult.setFail(JsonResponseStatus.BlankParamsError);
            return jsonResult;
        }
        if (this.examClientsService.deleteClients(clients).booleanValue()) {
            this.monitorService.cleanCache();
            jsonResult.setSuccess(true);
        } else {
            jsonResult.setFail(JsonResponseStatus.BusinessError);
        }
        return jsonResult;
    }

    @PostMapping(value={"/saveClient"})
    public JsonResult<ExamClient> saveClient(@RequestBody ExamClient examClient) {
        RMap<String, ExamClient> map = this.redissonClient.getMap("examClientInfo");
        map.put(examClient.getMac(), examClient);
        JsonResult<ExamClient> result = new JsonResult<ExamClient>();
        result.setSuccess(examClient);
        return result;
    }

    @GetMapping(value={"/getClient"})
    public JsonResult<List<ExamClient>> getClientNL(String mac) {
        JsonResult<List<ExamClient>> result = new JsonResult<List<ExamClient>>();
        List<ExamClient> clients = this.examClientsService.getExamClients(mac);
        result.setSuccess(clients);
        return result;
    }

    @GetMapping(value={"/getClientsFlowState"})
    public JsonResult<List<Map<String, Integer>>> getClientsFlowState() {
        JsonResult<List<Map<String, Integer>>> result = new JsonResult<List<Map<String, Integer>>>();
        List<Map<String, Integer>> objects = this.examClientsService.getClientsFlowState();
        result.setSuccess(objects);
        return result;
    }

    @GetMapping(value={"/getVersionInfo"})
    public JsonResult<String> getVersionInfoNL() throws IOException {
        JsonResult<String> result = new JsonResult<String>();
        String version = this.examClientsService.getVersionInfo();
        result.setSuccess(version);
        return result;
    }

    @PostMapping(value={"/sendEcpState"})
    public JsonResult sendEcpStateNL(@RequestBody EcpStateVo ecpStateVo) {
        JsonResult jsonResult = new JsonResult();
        RMap<String, EcpStateVo> map = this.redissonClient.getMap("ecpState");
        map.put(ecpStateVo.getEcpKey(), ecpStateVo);
        jsonResult.setSuccess();
        return jsonResult;
    }

    @PostMapping(value={"/sendExamState"})
    public JsonResult sendExamStateNL(@RequestBody ExamStateVo examStateVo) {
        JsonResult jsonResult = new JsonResult();
        RBucket batchIdentity = this.redissonClient.getBucket("batchIdentity");
        if (StringUtils.isBlank(examStateVo.getBatchIdentity()) || Objects.nonNull(batchIdentity) && examStateVo.getBatchIdentity().equals(batchIdentity.get())) {
            RMap<String, ExamStateVo> map = this.redissonClient.getMap("examState");
            map.put(examStateVo.getEcpKey(), examStateVo);
        }
        jsonResult.setSuccess();
        return jsonResult;
    }

    @GetMapping(value={"/getExamState"})
    public JsonResult<ExamStateVo> getExamStateNL(String ecpKey, Integer batchNum, String taskId) {
        JsonResult<ExamStateVo> jsonResult = new JsonResult<ExamStateVo>();
        if (StringUtils.isAnyBlank(ecpKey, taskId) || batchNum == null) {
            jsonResult.setFail(JsonResponseStatus.BlankParamsError);
            return jsonResult;
        }
        ExamStateVo examInfoVo = this.examClientsService.getExamState(ecpKey);
        jsonResult.setSuccess(examInfoVo);
        return jsonResult;
    }

    @GetMapping(value={"/getStartupInfoAgent"})
    public JsonResult<StartupInfoVo> getStartupInfoAgentNL(String ecpKey, String ip) {
        JsonResult<StartupInfoVo> result = new JsonResult<StartupInfoVo>();
        if (StringUtils.isBlank(ecpKey)) {
            result.setFail(JsonResponseStatus.BlankParamsError);
            return result;
        }
        StartupInfoVo startupInfoVo = this.examClientsService.getStartupInfoAgent(ecpKey, ip);
        if (Objects.isNull(startupInfoVo)) {
            result.setFail(JsonResponseStatus.NotRegist);
            return result;
        }
        result.setSuccess(startupInfoVo);
        return result;
    }

    @GetMapping(value={"/getStartupInfoExamClient"})
    public JsonResult<StartupInfoVo> getStartupInfoExamClientNL(String ecpKey) {
        JsonResult<StartupInfoVo> result = new JsonResult<StartupInfoVo>();
        if (StringUtils.isBlank(ecpKey)) {
            result.setFail(JsonResponseStatus.BlankParamsError);
            return result;
        }
        StartupInfoVo startupInfoVo = this.examClientsService.getStartupInfoExamClient(ecpKey);
        result.setSuccess(startupInfoVo);
        return result;
    }

    @GetMapping(value={"/downloadPaper"})
    public void downloadPaperNL(HttpServletResponse response, DownloadPaperVo downloadPaperVo) {
        if (StringUtils.isAnyBlank(downloadPaperVo.getTaskId(), downloadPaperVo.getPaperCode())) {
            throw new BusinessError("\u4efb\u52a1\u6216\u8bd5\u5377\u7f16\u53f7\u4e0d\u80fd\u4e3a\u7a7a\uff01");
        }
        String paperPath = Constants.ResourceContants.RESOURCE_KDXF + File.separator + downloadPaperVo.getTaskId() + File.separator + "Papers";
        String fileName = downloadPaperVo.getPaperCode() + ".oee";
        try {
            File paperFile = new File(paperPath + File.separator + "tmp_oee" + File.separator + fileName);
            RBucket paperCodeState = this.redissonClient.getBucket(downloadPaperVo.getPaperCode());
            if (paperCodeState == null || paperCodeState.get() == null || !((String)paperCodeState.get()).equals("ok") || !paperFile.exists()) {
                this.redissonClient.getBucket(downloadPaperVo.getPaperCode()).delete();
                this.examClientsService.createPaper(downloadPaperVo);
            }
            InputStream inputData = Files.newInputStream(paperFile.toPath(), new OpenOption[0]);
            FileUtils.downloadFile(response, fileName, inputData);
        }
        catch (IOException e) {
            LOGGER.error(e.getMessage(), e);
            throw new BusinessError("\u8bd5\u5377\u4e0b\u8f7d\u5931\u8d25\uff01");
        }
    }

    @GetMapping(value={"/getPaperMD5"})
    public JsonResult<String> getPaperMD5NL(DownloadPaperVo downloadPaperVo) {
        JsonResult<String> result = new JsonResult<String>();
        String md5 = this.examClientsService.getPaperMD5(downloadPaperVo);
        result.setSuccess(md5);
        return result;
    }

    @GetMapping(value={"/getModuleMD5"})
    public JsonResult<String> getModuleMD5NL(String moduleName) throws IOException {
        JsonResult<String> result = new JsonResult<String>();
        String md5 = this.examClientsService.getModuleMD5(moduleName);
        result.setSuccess(md5);
        return result;
    }

    @GetMapping(value={"/downloadModule"})
    public void downloadModule(String moduleName, HttpServletResponse response) throws IOException {
        this.examClientsService.downloadModule(moduleName, response);
    }

    @GetMapping(value={"/downloadExamClient"})
    public void downloadExamClient(HttpServletResponse response) {
        String clientName;
        String clientPath = Constants.ResourceContants.RESOURCES_CLIENT_SETUP;
        if (Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
            clientName = this.getClientNameByFile(Constants.ResourceContants.RESOURCES_UTINSTALLER, "ExamClient_Setup_", ".exe");
            if (!this.redissonClient.getBucket("examClientSilence").isExists() && new File(clientPath + clientName).exists()) {
                throw new BusinessError("\u9759\u9ed8\u5b89\u88c5\u5305\u751f\u6210\u4e2d\uff0c\u8bf7\u7a0d\u540e\u91cd\u8bd5");
            }
            if (!new File(clientPath + clientName).exists()) {
                throw new BusinessError("\u9759\u9ed8\u5b89\u88c5\u5305\u88ab\u5220\u9664\uff0c\u8bf7\u91cd\u542f\u670d\u52a1");
            }
        } else {
            clientName = "ExamClient_Setup.zip";
        }
        try (FileInputStream inputData = new FileInputStream(clientPath + clientName);){
            FileUtils.downloadFile(response, clientName, inputData);
        }
        catch (IOException e) {
            LOGGER.error(e.getMessage());
        }
    }

    @GetMapping(value={"/updateExamClient"})
    public void updateExamClient(HttpServletResponse response) throws IOException {
        String clientPath = Constants.ResourceContants.RESOURCES_CLIENT_SETUP;
        String clientName = this.getClientNameByFile(Constants.ResourceContants.RESOURCES_UTINSTALLER, "ExamClient_Setup_", ".update");
        if (clientName == null) {
            clientName = this.getClientNameByFile(Constants.ResourceContants.RESOURCES_UTINSTALLER, "ExamClient_Setup_", ".exe");
        }
        if (StringUtils.isNotEmpty(clientName)) {
            try (FileInputStream inputData = new FileInputStream(clientPath + clientName);){
                FileUtils.downloadFile(response, clientName, inputData);
            }
            catch (IOException e) {
                LOGGER.error(e.getMessage());
                response.sendError(400, "\u8003\u8bd5\u673a\u5b89\u88c5\u5305\u4e0b\u8f7d\u5931\u8d25\u3002");
            }
        } else {
            response.sendError(400, "\u672a\u627e\u5230\u8003\u8bd5\u673a\u5168\u91cf\u5305\u5b89\u88c5\u6587\u4ef6\u3002");
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @GetMapping(value={"/updateExamClientFull"})
    public void updateExamClientFull(HttpServletResponse response) throws IOException {
        block19: {
            String lockKey = "updateExamClientFullLock";
            RBucket<Boolean> lock = this.redissonClient.getBucket(lockKey);
            boolean acquired = lock.trySet(true, 10L, TimeUnit.SECONDS);
            if (!acquired) {
                response.sendError(400, "\u8bf7\u6c42\u5931\u8d25\uff0c\u7b49\u5f85\u4e0b\u6b21\u8bf7\u6c42\u3002");
                return;
            }
            try {
                String clientPath = Constants.ResourceContants.RESOURCES_CLIENT_SETUP;
                String clientName = this.getClientNameByFile(Constants.ResourceContants.RESOURCES_UTINSTALLER, "ExamClient_Setup_", ".exe");
                if (StringUtils.isNotEmpty(clientName)) {
                    try (InputStream inputData = Files.newInputStream(Paths.get(clientPath + clientName, new String[0]), new OpenOption[0]);){
                        FileUtils.downloadFile(response, clientName, inputData);
                        break block19;
                    }
                    catch (IOException e) {
                        LOGGER.error(e.getMessage());
                        response.sendError(400, "\u8003\u8bd5\u673a\u5b89\u88c5\u5305\u4e0b\u8f7d\u5931\u8d25\u3002");
                    }
                    break block19;
                }
                response.sendError(400, "\u672a\u627e\u5230\u8003\u8bd5\u673a\u5168\u91cf\u5305\u5b89\u88c5\u6587\u4ef6\u3002");
            }
            finally {
                lock.delete();
            }
        }
    }

    @GetMapping(value={"/downloadExamClientExe"})
    public void downloadExamClientExe(String exeName, HttpServletResponse response) {
        block15: {
            exeName = exeName != null ? exeName : "ExamClient.exe";
            String clientPath = Constants.ResourceContants.RESOURCES_CLIENT_SETUP + exeName;
            File file = new File(clientPath);
            if (file.exists()) {
                try (InputStream inputData = Files.newInputStream(Paths.get(clientPath, new String[0]), new OpenOption[0]);){
                    FileUtils.downloadFileZip(response, exeName, inputData);
                    break block15;
                }
                catch (IOException e) {
                    throw new BusinessError("\u8003\u8bd5\u673a\u66f4\u65b0\u5931\u8d25:" + e.getMessage());
                }
            }
            throw new BusinessError("\u8003\u8bd5\u673a\u66f4\u65b0\u7a0b\u5e8f\u6587\u4ef6\u7f3a\u5931!" + exeName);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @GetMapping(value={"/downloadAnswer"})
    public void downloadResumeAnswer(HttpServletResponse response, @RequestParam String taskId, @RequestParam String examineeId, @RequestParam String batchNum, @RequestParam String batchIdentity) {
        File tempFilePath = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, taskId, "Resume", examineeId + ".oef").toFile();
        try {
            File answerPath;
            if (tempFilePath.exists()) {
                tempFilePath.delete();
            }
            if (!KernelUtil.compress((answerPath = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, taskId, "Resume", batchNum, examineeId).toFile()) + File.separator + "*.*", tempFilePath.toString(), this.oecPassword, "7z").booleanValue()) {
                throw new BusinessError("\u7b54\u5377\u5305\u751f\u6210\u5931\u8d25");
            }
            try (InputStream inputData = Files.newInputStream(tempFilePath.toPath(), new OpenOption[0]);){
                FileUtils.downloadFile(response, tempFilePath.getName(), inputData);
            }
            catch (IOException e) {
                LOGGER.error(e.getMessage());
                throw new BusinessError("\u4e0b\u8f7d\u7eed\u8003\u7b54\u5377\u5931\u8d25!");
            }
        }
        finally {
            if (tempFilePath.exists()) {
                tempFilePath.delete();
            }
        }
    }

    @PostMapping(value={"/sendMessage"})
    public void sendMessage(HttpServletResponse response, @RequestParam String channel, @RequestParam String message) {
    }

    @PostMapping(value={"/sendAnswerState"})
    public JsonResult sendAnswerState(@RequestBody AnswerProgressVo answerProgressVo) {
        JsonResult result = new JsonResult();
        String ecpKey = answerProgressVo.getEcpKey();
        if (StringUtils.isBlank(ecpKey)) {
            throw new BusinessError("ecpKey\u53c2\u6570\u4e0d\u80fd\u4e3a\u7a7a!");
        }
        RMap<String, AnswerProgressVo> map = this.redissonClient.getMap("examAnswerProgress");
        map.put(answerProgressVo.getEcpKey(), answerProgressVo);
        result.setSuccess();
        return result;
    }

    @GetMapping(value={"/getConfiguration"})
    public JsonResult<String> getExamConfig() {
        JsonResult<String> result = new JsonResult<String>();
        ExamConfigVo config = this.examClientsService.getExamConfig();
        result.setSuccess(JSON.toJSONString(config));
        return result;
    }

    @PostMapping(value={"/uploadEcpInfo"})
    public JsonResult uploadEcpInfo(@RequestBody Map<String, Object> params) {
        JsonResult result = new JsonResult();
        String ecpId = params.get("ecpId").toString();
        String ecpKey = params.get("ecpKey").toString();
        String ecpInfo = params.get("ecpInfo").toString();
        if (StringUtils.isAnyBlank(ecpId, ecpKey, ecpInfo)) {
            throw new BusinessError("\u53c2\u6570\u4e0d\u80fd\u4e3a\u7a7a!");
        }
        CheckReport checkreport = new CheckReport();
        checkreport.setEcpKey(ecpKey);
        checkreport.setSeatCode(ecpId);
        checkreport.setCheckData(ecpInfo);
        checkreport.setType(1);
        checkreport.setCreateTime(DateUtils.getStringDate(DateTime.now().toDate(), "yyyy-MM-dd HH:mm:ss"));
        this.environmentCheckService.addCheckData(checkreport);
        result.setSuccess();
        return result;
    }

    @GetMapping(value={"/getRestoreInfo"})
    public JsonResult<String> getRestoreInfo(@RequestBody Map<String, Object> params) {
        JsonResult<String> result = new JsonResult<String>();
        String ecpId = params.get("ecpId").toString();
        String ecpKey = params.get("ecpKey").toString();
        if (StringUtils.isAnyBlank(ecpId, ecpKey)) {
            throw new BusinessError("\u53c2\u6570\u4e0d\u80fd\u4e3a\u7a7a!");
        }
        ExamStateVo examState = this.examClientsService.getExamState(ecpKey);
        result.setSuccess(JSON.toJSONString(examState));
        return result;
    }

    private String getClientNameByFile(String path, String start, String end) {
        String res = null;
        File file = new File(path);
        String[] list = file.list();
        if (list == null) {
            return res;
        }
        String patchName = null;
        for (String s : list) {
            if (!s.startsWith(start) || !s.endsWith(end)) continue;
            patchName = s;
            break;
        }
        return patchName;
    }

    @PostMapping(value={"/uploadExamClientLogs"})
    public JsonResult uploadExamClientLogs(String ecpKey, String ecpId, String logName, MultipartFile file) {
        JsonResult result = new JsonResult();
        if (StringUtils.isAnyBlank(ecpId, ecpKey, logName)) {
            throw new BusinessError("\u53c2\u6570\u4e0d\u80fd\u4e3a\u7a7a!");
        }
        this.examClientsService.saveExamClientLogs(ecpKey, ecpId, logName, file);
        result.setSuccess();
        return result;
    }

    @GetMapping(value={"/getReportUrlByEcpKey"})
    public JsonResult<StudentReportInfo> getReportUrlByEcpKey(String ecpKey) {
        JsonResult<StudentReportInfo> result = new JsonResult<StudentReportInfo>();
        if (StringUtils.isBlank(ecpKey)) {
            result.setFail(JsonResponseStatus.BlankParamsError);
            return result;
        }
        StudentReportInfo studentReportInfo = this.examClientsService.getReportUrlByEcpKey(ecpKey);
        result.setSuccess(studentReportInfo);
        return result;
    }
}

