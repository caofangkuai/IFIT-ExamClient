/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.controller.simulation;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.commons.config.MkConfig;
import com.iflytek.utp.commons.util.FileUtils;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.commons.util.TokenUtil;
import com.iflytek.utp.dao.pojo.ManagerCenters;
import com.iflytek.utp.dao.pojo.MkConfigInfo;
import com.iflytek.utp.dao.pojo.MkUserInfo;
import com.iflytek.utp.service.ExamClientsService;
import com.iflytek.utp.service.MkLoginService;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.servlet.http.HttpServletResponse;
import org.redisson.api.RBucket;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/mklogin"})
public class MkLoginController {
    @Autowired
    private MkLoginService mkLoginService;
    @Autowired
    private RedissonClient redissonClient;
    @Autowired
    private ExamClientsService examClientsService;

    @GetMapping(value={"/syncConfigServerTime"})
    public JsonResult<Boolean> syncConfigServerTime() {
        JsonResult<Boolean> jsonResult = new JsonResult();
        try {
            jsonResult = this.mkLoginService.syncConfigServerTime();
        }
        catch (Exception e) {
            jsonResult.setFailSystemError("\u540c\u6b65\u670d\u52a1\u5668\u65f6\u95f4\u5931\u8d25\uff01");
        }
        return jsonResult;
    }

    @PostMapping(value={"/checkUpdate"})
    public JsonResult<Integer> checkUpdate() {
        return this.mkLoginService.checkUpdate();
    }

    @PostMapping(value={"setServeConfigInfo"})
    public JsonResult<MkConfigInfo> setConfigInfoNL(@RequestBody Map<String, Object> params) {
        ObjectMapper objectMapper = new ObjectMapper();
        String configStr = objectMapper.convertValue(params.get("configStr"), String.class);
        return this.mkLoginService.setConfigInfo(configStr);
    }

    @GetMapping(value={"/setLoginToken"})
    public JsonResult<String> setLoginToken(String ssotoken, String ssotgt, String username) {
        JsonResult<String> jsonResult = new JsonResult<String>();
        MkConfig.Token = ssotoken;
        MkConfig.CurLoginTgt = ssotgt;
        MkConfig.currUserName = username;
        ManagerCenters managerCenters = new ManagerCenters();
        managerCenters.setUserName(username);
        String token = TokenUtil.createToken(managerCenters);
        jsonResult.setSuccess(token);
        RBucket<String> userToken = this.redissonClient.getBucket(username + "_token");
        userToken.set(token, 20736000000L, TimeUnit.MILLISECONDS);
        return jsonResult;
    }

    @GetMapping(value={"/setLargeSeatNum"})
    public JsonResult<Boolean> setLargeSeatNum(Boolean largeSeatNum) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        MkConfig.largeSeatNum = largeSeatNum;
        this.examClientsService.deleteExcessiveClient(largeSeatNum);
        return jsonResult;
    }

    @PostMapping(value={"/getUserInfo"})
    public JsonResult<MkUserInfo> getUserInfo() {
        return this.mkLoginService.getUserInfo();
    }

    @GetMapping(value={"/setChoosePeriod"})
    public JsonResult<Boolean> setChoosePeriod(String phaseCode) {
        return this.mkLoginService.setChoosePeriod(phaseCode);
    }

    @GetMapping(value={"/exportManual"})
    public void exportManual(HttpServletResponse response) {
        ClassPathResource resource = new ClassPathResource("/Templates/\u4ea7\u54c1\u5e2e\u52a9\u6587\u6863.zip");
        try {
            InputStream inputStream = resource.getInputStream();
            FileUtils.downloadFile(response, "\u4ea7\u54c1\u5e2e\u52a9\u6587\u6863", inputStream);
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }

    @PostMapping(value={"/setUpgradeIniInfo"})
    public JsonResult<Boolean> setUpgradeIniInfo(@RequestBody Map<String, Object> params) {
        ObjectMapper objectMapper = new ObjectMapper();
        MkUserInfo mkUserInfo = objectMapper.convertValue(params.get("userInfo"), MkUserInfo.class);
        return this.mkLoginService.setUpgradeIniInfo(mkUserInfo);
    }

    @GetMapping(value={"/jumpWebUrl"})
    public JsonResult<Boolean> jumpWebUrl(String WebUrl) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        try {
            if (Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
                new ProcessBuilder("rundll32", "url.dll,FileProtocolHandler", WebUrl).start();
            } else {
                new ProcessBuilder("xdg-open", WebUrl).start();
            }
            jsonResult.setSuccess(true);
        }
        catch (Exception e) {
            jsonResult.setFailSystemError("\u8df3\u8f6c\u7f51\u9875\u5931\u8d25\u3002");
        }
        return jsonResult;
    }

    @GetMapping(value={"/jumpStudentReportPage"})
    public JsonResult<Boolean> jumpStudentReportPage(String taskId, String schoolId) {
        return this.mkLoginService.jumpStudentReportPage(taskId, schoolId);
    }

    @GetMapping(value={"/openHelpFile"})
    public JsonResult<Boolean> openHelpFile() {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        try {
            if (Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
                new ProcessBuilder("rundll32", "url.dll,FileProtocolHandler", MkConfig.jkptHelpUrl).start();
            } else {
                new ProcessBuilder("xdg-open", MkConfig.jkptHelpUrl).start();
            }
            jsonResult.setSuccess(true);
        }
        catch (Exception e) {
            jsonResult.setFailSystemError("\u8df3\u8f6c\u7f51\u9875\u5931\u8d25\u3002");
        }
        return jsonResult;
    }

    @PostMapping(value={"/logsUpload"})
    public JsonResult<Boolean> logsUpload(@RequestBody Map<String, String> params) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        try {
            String interceptTime = params.get("interceptTime");
            String objectName = params.get("objectName");
            JsonResult<Boolean> upResult = this.mkLoginService.logsUpload(interceptTime, objectName);
            if (upResult.getData().booleanValue()) {
                jsonResult.setSuccess(true);
            } else {
                jsonResult.setFailBusinessError("\u4e0a\u4f20\u65e5\u5fd7\u5931\u8d25\u3002\u8bf7\u68c0\u67e5\u7f51\u7edc\u540e\u91cd\u8bd5\uff01");
            }
        }
        catch (Exception e) {
            jsonResult.setFailBusinessError("\u4e0a\u4f20\u65e5\u5fd7\u5931\u8d25\u3002\u8bf7\u68c0\u67e5\u7f51\u7edc\u540e\u91cd\u8bd5\uff01");
        }
        return jsonResult;
    }

    @GetMapping(value={"/getApiTokenState"})
    public Boolean getApiTokenState() {
        return StringUtils.isNullOrEmpty(MkConfig.Token) == false;
    }
}

