/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.google.common.collect.Maps;
import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.common.JsonResponseStatus;
import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.commons.config.MkConfig;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.AliyunUtils;
import com.iflytek.utp.commons.util.ApiRequestUtil;
import com.iflytek.utp.commons.util.CommUtils;
import com.iflytek.utp.commons.util.DateUtils;
import com.iflytek.utp.commons.util.FileUtils;
import com.iflytek.utp.commons.util.IniFileUtil;
import com.iflytek.utp.commons.util.JsonUtil;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.commons.util.TokenUtil;
import com.iflytek.utp.commons.util.Zip4jUtils;
import com.iflytek.utp.commons.util.kernel.ActivationLibMgr;
import com.iflytek.utp.dao.ConfigDao;
import com.iflytek.utp.dao.ExamInfoDao;
import com.iflytek.utp.dao.ExamineeDao;
import com.iflytek.utp.dao.StudentReportDao;
import com.iflytek.utp.dao.pojo.Client;
import com.iflytek.utp.dao.pojo.ExamInfoPaper;
import com.iflytek.utp.dao.pojo.ExamineeInfo;
import com.iflytek.utp.dao.pojo.MkConfigInfo;
import com.iflytek.utp.dao.pojo.MkUserInfo;
import com.iflytek.utp.dao.pojo.StudentReportInfo;
import com.iflytek.utp.service.ExamClientRestartGuard;
import com.iflytek.utp.service.ExamClientsService;
import com.iflytek.utp.service.MkLoginService;
import com.iflytek.utp.service.TaskService;
import com.iflytek.utp.service.impl.LoginServiceImpl;
import io.netty.util.internal.StringUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.joda.time.DateTime;
import org.redisson.api.RBucket;
import org.redisson.api.RMap;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class MkLoginServiceImpl
implements MkLoginService {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoginServiceImpl.class);
    @Value(value="${task.password}")
    private String taskPassword;
    @Autowired
    private RedissonClient redissonClient;
    @Autowired
    private ExamClientsService clientsService;
    @Autowired
    private ExamClientRestartGuard examClientRestartGuard;
    @Autowired
    private ExamineeDao examineeDao;
    @Autowired
    private ExamInfoDao examInfoDao;
    @Autowired
    private TaskService taskService;
    @Autowired
    private ConfigDao configDao;
    @Autowired
    private StudentReportDao studentReportDao;

    @Override
    public JsonResult<MkConfigInfo> setConfigInfo(String configStr) {
        JsonResult<MkConfigInfo> jsonResult = new JsonResult<MkConfigInfo>();
        try {
            String machineId;
            String answerUploadType;
            File configFile;
            MkConfigInfo mkConfigInfo = JSONObject.parseObject(configStr, MkConfigInfo.class);
            if (Arrays.stream(new String[]{mkConfigInfo.appKey, mkConfigInfo.appSecret, mkConfigInfo.authStage, mkConfigInfo.client, mkConfigInfo.serviceUrl, mkConfigInfo.ssoUrl, mkConfigInfo.loginKey, mkConfigInfo.fileServiceAppKey, mkConfigInfo.fileServiceAppSecret, mkConfigInfo.fileServiceUploadUrl, mkConfigInfo.fileServiceDownloadUrl, mkConfigInfo.idataAppKey}).anyMatch(StringUtil::isNullOrEmpty)) {
                LOGGER.error("获取模考配置信息不完整");
                jsonResult.setFailBusinessError("配置信息不完整，请检查配置服务。");
                return jsonResult;
            }
            MkConfig.AppKey = mkConfigInfo.appKey;
            MkConfig.AppSecret = mkConfigInfo.appSecret;
            MkConfig.AuthStage = mkConfigInfo.authStage;
            MkConfig.ClientType = mkConfigInfo.ssoClient;
            MkConfig.ServiceUrl = mkConfigInfo.serviceUrl;
            MkConfig.ApiRootUrl = mkConfigInfo.apiRootUrl;
            MkConfig.SsoUrl = mkConfigInfo.ssoUrl;
            MkConfig.FileServiceAppKey = mkConfigInfo.fileServiceAppKey;
            MkConfig.FileServiceAppSecret = mkConfigInfo.fileServiceAppSecret;
            MkConfig.FileServiceUploadUrl = mkConfigInfo.fileServiceUploadUrl;
            MkConfig.FileServiceUrl = mkConfigInfo.fileServiceDownloadUrl;
            MkConfig.IdataAppKey = mkConfigInfo.idataAppKey;
            MkConfig.AcountPrefix = mkConfigInfo.acountPrefix;
            MkConfig.AcountSuffix = mkConfigInfo.acountSuffix;
            MkConfig.serInformation = mkConfigInfo.serInformation;
            MkConfig.supportResumeProduct = mkConfigInfo.supportResumeProduct;
            MkConfig.apiconfigHost = mkConfigInfo.apiconfigHost;
            MkConfig.apiconfigHttpPort = mkConfigInfo.apiconfigHttpPort;
            MkConfig.apiconfigHttpsPort = mkConfigInfo.apiconfigHttpsPort;
            MkConfig.apiconfigPublicKey = mkConfigInfo.apiconfigPublicKey;
            MkConfig.apiPrefix = mkConfigInfo.apiPrefix;
            MkConfig.examClientType = mkConfigInfo.examClientType;
            MkConfig.webUrl = mkConfigInfo.webUrl;
            MkConfig.ossTokenAppID = mkConfigInfo.ossTokenAppID;
            MkConfig.oosTokenPublicKey = mkConfigInfo.ossTokenPublicKey;
            Map mConfig = this.redissonClient.getMap("appConfig");
            if (mConfig.get("ExamServerIP") == null && (configFile = new File(Constants.ResourceContants.APP_CONFIG_FILE)).exists()) {
                try {
                    byte[] fileContent = Files.readAllBytes(configFile.toPath());
                    mConfig = JSON.parseObject(new String(fileContent, StandardCharsets.UTF_8));
                }
                catch (IOException e) {
                    LOGGER.error("读取 app.json 失败: {}", (Object)e.getMessage());
                }
            }
            String ip = mConfig.get("ExamServerIP") != null ? mConfig.get("ExamServerIP").toString() : "";
            String periodType = mConfig.get("PeriodType") != null ? mConfig.get("PeriodType").toString() : "";
            String string = answerUploadType = mConfig.get("AnswerUploadType") != null ? mConfig.get("AnswerUploadType").toString() : "";
            if (ip.isEmpty()) {
                LOGGER.warn("ExamServerIP 未配置：Redis 与 app.json 均缺失");
            }
            String mac = "";
            Map<Object, Object> localMacMap = new HashMap<String, String>();
            if (Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
                MkConfig.Ip = ip;
                mkConfigInfo.systemVersion = System.getProperty("os.name");
                localMacMap = CommUtils.getAllNetworkMac();
                for (Map.Entry<Object, Object> entry : localMacMap.entrySet()) {
                    if (!((String)entry.getValue()).equals(ip)) continue;
                    mac = (String)entry.getKey();
                }
                if (mac.isEmpty()) {
                    mac = CommUtils.getMACAddress(ip);
                }
            } else {
                MkConfig.Ip = this.getLinuxLocalIp();
                mac = CommUtils.getMACAddress(ip);
                localMacMap.put(mac, "");
            }
            MkConfig.periodType = "0";
            MkConfig.answerUploadType = "0";
            MkConfig.ActSerProCode = mkConfigInfo.actSerProCode;
            if (periodType != null && !periodType.isEmpty()) {
                MkConfig.periodType = periodType;
                if (periodType.equals("1")) {
                    MkConfig.ActSerProCode = mkConfigInfo.actSerPrimaryProCode;
                }
            }
            if (answerUploadType != null && !answerUploadType.isEmpty()) {
                MkConfig.answerUploadType = answerUploadType;
            }
            MkConfig.LocalMacMap = localMacMap;
            MkConfig.LocalMac = mac;
            mkConfigInfo.localMacMapStr = JSON.toJSONString(localMacMap);
            mkConfigInfo.localMac = mac;
            mkConfigInfo.machineId = machineId = ActivationLibMgr.GetMachineId();
            MkConfig.MachineId = machineId;
            MkConfig.loginDeviceId = mkConfigInfo.loginDeviceId;
            MkConfig.SsoExtInfo = String.format("{\"deviceId\":\"%s\"}", mkConfigInfo.loginDeviceId);
            MkConfig.ApiExtInfo = String.format("deviceId:%s", mkConfigInfo.loginDeviceId);
            MkConfig.ApiRequestUtil = new ApiRequestUtil(MkConfig.ApiRootUrl, MkConfig.AppKey, MkConfig.Ip, MkConfig.ClientType, MkConfig.loginDeviceId, MkConfig.loginDeviceId);
            mkConfigInfo.ipAddress = String.format("%s:%s", MkConfig.Ip, "");
            mkConfigInfo.firstLoad = MkConfig.firstLoad;
            MkConfig.uploadTimeOut = mkConfigInfo.uploadTimeOut;
            MkConfig.LoginType = mkConfigInfo.loginType;
            MkConfig.GetUserInfoUrlKey = mkConfigInfo.getUserInfoUrlKey;
            MkConfig.ValidateAccountKey = mkConfigInfo.validateAccountKey;
            MkConfig.ValidateUserUrlKey = mkConfigInfo.validateUserUrlKey;
            MkConfig.ValidatePasswordKey = mkConfigInfo.validatePasswordKey;
            MkConfig.examClientType = mkConfigInfo.examClientType;
            MkConfig.apiPrefix = mkConfigInfo.apiPrefix;
            MkConfig.ActSerUrl = mkConfigInfo.actSerUrl;
            MkConfig.JumpPlatformBackUrl = mkConfigInfo.jumpPlatformBackUrl;
            MkConfig.jkptHelpUrl = mkConfigInfo.jkptHelpUrl;
            MkConfig.ossBucketForFile = mkConfigInfo.ossBucketForFile;
            MkConfig.ossBucketForLog = mkConfigInfo.ossBucketForLog;
            MkConfig.ossEndpoint = mkConfigInfo.ossEndpoint;
            MkConfig.ossTokenUrl = mkConfigInfo.ossTokenUrl;
            MkConfig.computerName = CommUtils.getComputerName();
            jsonResult.setSuccess(mkConfigInfo);
        }
        catch (Exception e) {
            LOGGER.error("设置模考配置失败：{}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailBusinessError("配置信息初始化失败，请尝试重新启动。");
        }
        return jsonResult;
    }

    @Override
    public JsonResult<Integer> checkUpdate() {
        JsonResult<Integer> jsonResult = new JsonResult<Integer>();
        LOGGER.info("开始检查自动更新");
        try {
            File file = Paths.get(Constants.ResourceContants.UPDATE_PRODUCT_EXE_PATH, new String[0]).toFile();
            if (file.exists()) {
                String command = "cmd /C \"" + Constants.ResourceContants.UPDATE_PRODUCT_EXE_PATH + "\"";
                Process p = Runtime.getRuntime().exec(command);
                Integer exitcode = p.waitFor();
                jsonResult.setSuccess(exitcode);
            } else {
                LOGGER.info("自动更新exe不存在" + Constants.ResourceContants.UPDATE_PRODUCT_EXE_PATH);
                jsonResult.setSuccess(0);
            }
        }
        catch (Exception e) {
            LOGGER.error("检查自动更新失败：{}", (Object)e.getMessage());
            jsonResult.setSuccess(0);
        }
        return jsonResult;
    }

    public String getLinuxLocalIp() {
        String ip = "";
        try {
            Enumeration<NetworkInterface> en = NetworkInterface.getNetworkInterfaces();
            while (en.hasMoreElements()) {
                NetworkInterface intf = en.nextElement();
                String name = intf.getName();
                if (name.contains("docker") || name.contains("lo")) continue;
                Enumeration<InetAddress> enumIpAddr = intf.getInetAddresses();
                while (enumIpAddr.hasMoreElements()) {
                    InetAddress inetAddress = enumIpAddr.nextElement();
                    ip = this.getIpByAddressInLinux(inetAddress);
                }
            }
        }
        catch (Exception ex) {
            ip = "127.0.0.1";
            ex.printStackTrace();
        }
        return ip;
    }

    private String getIpByAddressInLinux(InetAddress inetAddress) {
        String ip = "";
        try {
            String ipaddress;
            ip = !inetAddress.isLoopbackAddress() ? (!((ipaddress = inetAddress.getHostAddress()).contains("::") || ipaddress.contains("0:0:") || ipaddress.contains("fe80")) ? ipaddress : "127.0.0.1") : "127.0.0.1";
        }
        catch (Exception ex) {
            ex.printStackTrace();
        }
        return ip;
    }

    @Override
    public JsonResult<MkUserInfo> getUserInfo() {
        JsonResult<MkUserInfo> result = new JsonResult<MkUserInfo>();
        HashMap<String, Object> param = Maps.newHashMap();
        param.put("flush", true);
        RBucket versionBucket = this.redissonClient.getBucket("ClientVersion");
        Object versionObj = versionBucket.get();
        if (versionObj != null) {
            String versionStr = String.valueOf(versionObj);
            if (!StringUtils.isNullOrEmpty(versionStr).booleanValue()) {
                param.put("version", versionStr);
            }
        } else {
            LOGGER.warn("未能从 Redis 获取版本号");
        }
        param.put("clientType", Constants.getClientType());
        JsonResult<String> userInfoResult = MkConfig.ApiRequestUtil.PostForm("/jk/user/user/loginUser", MkConfig.Token, JsonUtil.toJsonString(param), 1);
        Integer userInfoCode = userInfoResult.getCode();
        if (!userInfoCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
            LOGGER.error("MkLoginService:getUserInfo Error,code={},message={}", (Object)userInfoCode, (Object)userInfoResult.getMessage());
            JSONObject resultObj = JSONObject.parseObject(userInfoResult.getMessage());
            if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                if (resultObj.get("ErrorCode").equals("QM-1003")) {
                    result.setFailLoginError("该角色不允许登录本系统，请使用英语老师账号登录。（可能原因：1.非老师角色；2.老师无授课班级；3.老师所教学科无英语学科。）");
                } else {
                    result.setFailLoginError("登录服务链接失败，请尝试重新登录；若仍无法解决，请联系服务人员处理。");
                }
            } else {
                result.setFailLoginError(resultObj.get("ErrorMessage").toString());
            }
            MkConfig.Token = "";
        } else {
            boolean isAlowLogin = false;
            MkUserInfo mkUserInfo = JSONObject.parseObject(userInfoResult.getData(), MkUserInfo.class);
            JSONObject phaseCodes = JSONObject.parseObject(mkUserInfo.phaseInfo);
            mkUserInfo.phaseCode = StringUtils.join(phaseCodes.getJSONArray("teacherPhase"), ",");
            JSONArray roleCodes = JSONArray.parseArray(mkUserInfo.roleCodes);
            for (int i = 0; i < roleCodes.size(); ++i) {
                if (!roleCodes.getString(i).equals("teacher")) continue;
                isAlowLogin = true;
            }
            if (!isAlowLogin) {
                result.setFailLoginError("该角色不允许登录本系统，请使用英语老师账号登录。（可能原因：1.非老师角色；2.老师无授课班级；3.老师所教学科无英语学科。）");
                MkConfig.Token = "";
            } else {
                result.setSuccess(mkUserInfo);
            }
        }
        return result;
    }

    @Override
    public JsonResult<Boolean> setUpgradeIniInfo(MkUserInfo mkUserInfo) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        try {
            StringBuilder tagNamesAndCodes = new StringBuilder();
            tagNamesAndCodes.append(String.format("%s:%s|", mkUserInfo.provinceName, mkUserInfo.provinceCode));
            tagNamesAndCodes.append(String.format("%s:%s|", mkUserInfo.cityName, mkUserInfo.cityCode));
            tagNamesAndCodes.append(String.format("%s:%s|", mkUserInfo.districtName, mkUserInfo.districtCode));
            tagNamesAndCodes.append(String.format("%s:%s|", mkUserInfo.schoolName, mkUserInfo.schoolId));
            for (int i = 0; i < 6; ++i) {
                tagNamesAndCodes.append(" |");
            }
            if (Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
                IniFileUtil.writeCfgValue(Constants.ResourceContants.UPDATE_INI, "UpdateTag", "clientCode", MkConfig.LocalMac);
                IniFileUtil.writeCfgValue(Constants.ResourceContants.UPDATE_INI, "UpdateTag", "tagNamesAndCodes", tagNamesAndCodes.toString());
            } else {
                File jsonFile = new File(Constants.ResourceContants.UPDATE_JSON);
                if (jsonFile.exists()) {
                    JSONObject mConfig;
                    try {
                        byte[] fileContent = new byte[(int)jsonFile.length()];
                        try (FileInputStream in = new FileInputStream(jsonFile);){
                            in.read(fileContent);
                        }
                        mConfig = JSON.parseObject(new String(fileContent, StandardCharsets.UTF_8));
                    }
                    catch (IOException e) {
                        LOGGER.error(e.getMessage());
                        throw new BusinessError("修改update.json文件时发生错误");
                    }
                    JSONObject updateTag = (JSONObject)mConfig.get("UpdateTag");
                    updateTag.put("clientCode", MkConfig.LocalMac);
                    updateTag.put("tagNamesAndCodes", tagNamesAndCodes.toString());
                    mConfig.put("UpdateTag", updateTag);
                    FileUtils.writeTxtForUtf(Constants.ResourceContants.UPDATE_JSON, JSON.toJSONString(mConfig));
                }
            }
            jsonResult.setSuccess(true);
        }
        catch (Exception e) {
            jsonResult.setFailBusinessError("");
        }
        return jsonResult;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public JsonResult<Boolean> logsUpload(String interceptTime, String objectName) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        if (StringUtil.isNullOrEmpty(interceptTime)) {
            jsonResult.setFailBusinessError("interceptTime 不能为空。");
            return jsonResult;
        }
        String logsPath = Constants.ResourceContants.ROOT_PATH + File.separator + "Logs";
        String zipName = "logs_" + System.currentTimeMillis();
        String tempLogsPath = logsPath + File.separator + zipName;
        String desTipPath = logsPath + File.separator + zipName + ".zip";
        File tempLogsFile = new File(tempLogsPath);
        File zipFileObj = new File(desTipPath);
        LOGGER.info("MkLoginServiceImpl::logsUpload begin, interceptTime={}, objectName={}", (Object)interceptTime, (Object)objectName);
        try {
            String securityToken;
            String secretAccessKey;
            DateTime threshold = DateTime.parse(interceptTime.replace("-", ""));
            File[] files = new File(logsPath).listFiles();
            if (files != null) {
                for (File logFile : files) {
                    DateTime fileDate;
                    if (logFile.getName().startsWith("logs_")) continue;
                    try {
                        fileDate = DateTime.parse(logFile.getName());
                    }
                    catch (Exception ignore) {
                        continue;
                    }
                    if (fileDate.compareTo(threshold) <= 0) continue;
                    File newFile = new File(tempLogsPath + File.separator + logFile.getName());
                    if (logFile.isDirectory()) {
                        FileUtils.copyDir(logFile, newFile);
                        continue;
                    }
                    FileUtils.copyFile(logFile, newFile);
                }
            }
            if (!Zip4jUtils.compress(desTipPath, null, tempLogsFile)) {
                jsonResult.setFailBusinessError("日志文件压缩失败。");
                JsonResult<Boolean> jsonResult2 = jsonResult;
                return jsonResult2;
            }
            Map<String, Object> map = this.setOssTokenData(objectName);
            if (map.isEmpty()) {
                jsonResult.setFailBusinessError("获取上传日志授权信息失败。");
                JsonResult<Boolean> jsonResult3 = jsonResult;
                return jsonResult3;
            }
            String accessKeyId = map.get("AccessKeyId").toString();
            AliyunUtils AliyunUtils2 = new AliyunUtils(MkConfig.ossEndpoint, accessKeyId, secretAccessKey = map.get("AccessKeySecret").toString(), securityToken = map.get("SecurityToken").toString(), MkConfig.ossBucketForLog);
            JsonResult<String> pathResult = AliyunUtils2.upload(desTipPath, objectName + zipName + ".zip");
            if (pathResult != null && !StringUtils.isNullOrEmpty(pathResult.getData()).booleanValue()) {
                jsonResult.setSuccess(true);
                LOGGER.info("MkLoginServiceImpl::logsUpload success, ossKey={}", (Object)(objectName + zipName + ".zip"));
            } else {
                jsonResult.setFailBusinessError("日志上传至OSS失败。");
            }
        }
        catch (Exception e) {
            LOGGER.error("MkLoginServiceImpl::logsUpload error", e);
            jsonResult.setFailBusinessError("上传日志失败。请检查网络后重试！");
        }
        finally {
            if (tempLogsFile.exists()) {
                FileUtils.deleteDir(tempLogsFile);
            }
            if (zipFileObj.exists()) {
                FileUtils.deleteFolderOrFile(zipFileObj);
            }
        }
        return jsonResult;
    }

    @Override
    public JsonResult<Boolean> syncConfigServerTime() {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        try {
            JsonResult<String> getTimeResult = MkConfig.ApiRequestUtil.PostForm("/jk/user/config/serverTime", "", "", 1);
            Integer taskResultCode = getTimeResult.getCode();
            if (taskResultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                String serNow = getTimeResult.getData();
                if (!serNow.isEmpty() && Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
                    LocalDateTime localNow = LocalDateTime.now();
                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                    LocalDateTime serDateTime = LocalDateTime.parse(serNow, formatter);
                    if (serDateTime.isAfter(localNow.plusMinutes(10L)) || serDateTime.isBefore(localNow.minusMinutes(10L))) {
                        String serDate = serNow.split(" ")[0];
                        String serTime = serNow.split(" ")[1];
                        String timeCommand = String.format("cmd /c date %s && time %s", serDate, serTime);
                        Process process = Runtime.getRuntime().exec(timeCommand);
                        process.waitFor();
                        LOGGER.info("MkLoginServiceImpl::syncConfigServerTime Success!");
                    }
                    jsonResult.setSuccess(true);
                }
            } else {
                LOGGER.info("MkLoginServiceImpl::syncConfigServerTime Fail!");
                jsonResult.setFailBusinessError("获取服务器时间失败！");
            }
        }
        catch (Exception e) {
            LOGGER.info("MkLoginServiceImpl::syncConfigServerTime Error {}", (Object)e.getMessage());
            jsonResult.setFailSystemError("设置服务器时间失败！");
        }
        return jsonResult;
    }

    private Map<String, Object> setOssTokenData(String url) {
        LOGGER.info("MkLoginServiceImpl::setOssTokenData begin");
        HashMap<String, Object> ossConfig = new HashMap<String, Object>();
        try {
            if (MkConfig.answerUploadType.equals("0")) {
                String key = TokenUtil.getOssAuthKey(url);
                HashMap<String, String> param = Maps.newHashMap();
                param.put("key", key);
                JsonResult<String> result = MkConfig.ApiRequestUtil.PostForm("/jk/user/user/sts/url/ticket", MkConfig.Token, JsonUtil.toJsonString(param), 1);
                Integer resultCode = result.getCode();
                if (!resultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                    LOGGER.info("MkLoginServiceImpl::setOssTokenData fail");
                } else {
                    String serData = result.getData();
                    JSONObject jsonObject = JSON.parseObject(serData);
                    ossConfig.put("AccessKeyId", jsonObject.getString("AccessKeyId"));
                    ossConfig.put("AccessKeySecret", jsonObject.getString("AccessKeySecret"));
                    ossConfig.put("SecurityToken", jsonObject.getString("SecurityToken"));
                    LOGGER.info("MkLoginServiceImpl::setOssTokenData end");
                }
            }
        }
        catch (Exception e) {
            LOGGER.info("MkLoginServiceImpl::setOssTokenData Error {}", (Object)e.getMessage());
        }
        return ossConfig;
    }

    @Override
    public JsonResult<Boolean> setChoosePeriod(String phaseCode) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        try {
            MkConfig.choosePhaseCode = phaseCode;
            switch (phaseCode) {
                case "03": {
                    MkConfig.choosePeriodType = "1";
                    jsonResult.setSuccess(true);
                    break;
                }
                case "04": {
                    MkConfig.choosePeriodType = "2";
                    jsonResult.setSuccess(true);
                    break;
                }
                case "05": {
                    MkConfig.choosePeriodType = "3";
                    jsonResult.setSuccess(true);
                    break;
                }
                default: {
                    jsonResult.setFailBusinessError("phaseCode参数错误！");
                    break;
                }
            }
        }
        catch (Exception e) {
            jsonResult.setFailBusinessError("phaseCode参数错误！");
        }
        return jsonResult;
    }

    @Override
    public JsonResult<Boolean> jumpStudentReportPage(String taskId, String schoolId) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        this.dealStuReportTask(taskId);
        this.taskService.setTaskConfiguration(taskId);
        String studentReportUrl = MkConfig.JumpPlatformBackUrl + "?param=%s";
        JSONObject json = new JSONObject();
        JSONObject dataJson = new JSONObject();
        json.put("platformType", (Object)"examClient");
        json.put("targetType", (Object)"ExamStudentReportDetail");
        dataJson.put("roleCode", (Object)"teacher");
        dataJson.put("typeName", (Object)"class");
        dataJson.put("phaseCode", (Object)MkConfig.choosePhaseCode);
        dataJson.put("schoolId", (Object)schoolId);
        dataJson.put("taskId", (Object)taskId);
        dataJson.put("sourcePlanType", (Object)Constants.MkSourcePlanType.TASK);
        String loginBaseUrl = MkConfig.SsoUrl + "/addTGCCookie?tgtId=" + MkConfig.CurLoginTgt + "&service=%s";
        try {
            RMap<String, Client> alClientMap = this.clientsService.getAllClientMap();
            ArrayList<StudentReportInfo> studentReportInfoList = new ArrayList<StudentReportInfo>();
            List<ExamineeInfo> examineeInfoList = this.examineeDao.getAllExamineesLastData(taskId);
            for (ExamineeInfo examineeInfo : examineeInfoList) {
                StudentReportInfo studentReportInfo = new StudentReportInfo();
                Integer seatCode = examineeInfo.getSeatCode();
                ExamInfoPaper localPaperInfo = this.examInfoDao.getPaperForPaperCode(examineeInfo.getPaperCode());
                Map.Entry entry = alClientMap.entrySet().stream().filter(e -> e.getValue() != null).filter(e -> seatCode.equals(((Client)e.getValue()).getEcpId())).findFirst().orElse(null);
                if (entry == null) continue;
                Client client = (Client)entry.getValue();
                dataJson.put("studentId", (Object)examineeInfo.getExamineeId());
                dataJson.put("paperId", (Object)localPaperInfo.getPaperId());
                dataJson.put("classId", (Object)examineeInfo.getClassId());
                String encodedString = Base64.getEncoder().encodeToString(dataJson.toJSONString().getBytes());
                json.put("data", (Object)encodedString);
                String paramStr = Base64.getEncoder().encodeToString(json.toJSONString().getBytes());
                String backUrl = String.format(studentReportUrl, paramStr);
                String jumpReportUrl = String.format(loginBaseUrl, backUrl);
                studentReportInfo.setEcpKey(client.getEcpKey());
                studentReportInfo.setSeatCode(examineeInfo.getSeatCode());
                studentReportInfo.setJumpUrl(jumpReportUrl);
                studentReportInfo.setCreateTime(DateUtils.getStringDate(DateTime.now().toDate(), "yyyy-MM-dd HH:mm:ss"));
                studentReportInfoList.add(studentReportInfo);
            }
            this.studentReportDao.deleteStudentReport(taskId);
            boolean dealResult = this.studentReportDao.insertStudentReport(studentReportInfoList, taskId);
            if (!dealResult) {
                LOGGER.error("MkSerTaskServiceImpl:jumpStudentReportPage Error, massage={}", (Object)"Report.db3=>StudentReportInfo表插入失败");
                throw new BusinessError("学生报告文件数据处理失败！");
            }
            this.redissonClient.getMap("task_configurations").delete();
            this.examClientRestartGuard.clear();
            RBucket<Integer> bucket = this.redissonClient.getBucket("isStartUp");
            bucket.set(Constants.StartupState.STARTUP);
            this.taskService.getTaskModuleMD5(taskId);
            jsonResult.setSuccess(true);
        }
        catch (Exception e2) {
            LOGGER.info("MkLoginServiceImpl::jumpStudentReportPage Error {}", (Object)e2.getMessage());
            jsonResult.setFailSystemError("跳转网页失败。");
        }
        return jsonResult;
    }

    private void dealStuReportTask(String taskId) {
        String reportModulesName = "MockReport.upk";
        String taskPath = Constants.ResourceContants.RESOURCE_KDXF + File.separator + taskId;
        String taskDbPath = taskPath + File.separator + "Task.db3";
        String reportDbPath = taskPath + File.separator + "Report.db3";
        String taskModulesPath = taskPath + File.separator + "Papers" + File.separator + "Modules" + File.separator + reportModulesName;
        File taskDbFile = new File(taskDbPath);
        File reportDbFile = new File(reportDbPath);
        File taskModulesFile = new File(taskModulesPath);
        try {
            String templatePath = Constants.ResourceContants.RESOURCE_MKTEMPLATE;
            if (!taskDbFile.exists()) {
                FileUtils.copyFile(new File(templatePath + File.separator + "Task.db3"), taskDbFile);
            }
            if (!taskModulesFile.exists()) {
                String modulesDir = taskPath + File.separator + "Papers" + File.separator + "Modules";
                FileUtils.createNotExistsDirs(modulesDir);
                FileUtils.copyFile(new File(templatePath + File.separator + "Papers" + File.separator + "Modules" + File.separator + reportModulesName), taskModulesFile);
            }
            if (!reportDbFile.exists()) {
                FileUtils.copyFile(new File(templatePath + File.separator + "Report.db3"), reportDbFile);
            }
            HashMap<String, String> configMap = new HashMap<String, String>();
            configMap.put("ModuleName", reportModulesName);
            if (MkConfig.periodType.equals("1")) {
                configMap.put("ExamClientType", "ExamClient_XX.exe");
            } else {
                configMap.put("ExamClientType", "ExamClient_60.exe");
            }
            boolean setConfigResult = this.configDao.setConfiguration(configMap, taskDbPath, this.taskPassword);
            if (!setConfigResult) {
                throw new BusinessError("设置报告任务失败！");
            }
        }
        catch (Exception e) {
            LOGGER.error("设置报告任务失败: {}", (Object)e.getMessage(), (Object)e);
            throw new BusinessError("设置报告任务失败！");
        }
    }
}

