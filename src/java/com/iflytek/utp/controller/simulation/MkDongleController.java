/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.controller.simulation;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.common.JsonResponseStatus;
import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.commons.config.MkConfig;
import com.iflytek.utp.commons.util.AESUtil;
import com.iflytek.utp.commons.util.DateUtils;
import com.iflytek.utp.commons.util.MD5Helper;
import com.iflytek.utp.commons.util.RSAUtil;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.commons.util.kernel.ActivationLibMgr;
import com.iflytek.utp.commons.util.kernel.KernelUtil;
import com.iflytek.utp.dao.pojo.MkDonlgeInfo;
import com.iflytek.utp.service.MkDongleService;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.codec.binary.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/mkdongle"})
public class MkDongleController {
    @Autowired
    private MkDongleService dongleService;

    @GetMapping(value={"/checkDongle"})
    public JsonResult<String> checkDongle(String key) {
        JsonResult<String> result = new JsonResult<String>();
        try {
            key = key.replaceAll(" ", "+");
            String AESKEY = new String(RSAUtil.decryptByPrivateKey(Base64.decodeBase64(key), Base64.decodeBase64("MIIBVAIBADANBgkqhkiG9w0BAQEFAASCAT4wggE6AgEAAkEAh/C8T84GF24B1NNwwWo/UE9A0N6j+NpVruZGrrizyCtISSeEWcBGbvrA7laGW/haX5pJOcw6qjHCwL4kk8RqIQIDAQABAkA9ggJihZCiB0dS2by59u3g04s7NpGwpnGAanbu1WmbFrj9Y21yZ9cslyqy5bOiSVsq1lDwtMduW8JMuAGHLZOVAiEAytAzfnucPSs1p0OD509Y1KKwC4I7lS3rLysWE6EPba8CIQCrlwt/fCSXo7vIVVv873Ogmk8axQs6WKu3n8E0NFXpLwIgTNMK/nliWIVaoI5hk6gp1Pn/R4zAdyTatpZSmYLj7j8CIQClq5RiZk4+SswHxMKoF9mf+tzdj9ojX3GMPSahbNZ16QIgTBgz4HxDUtJq0Rg2vVCzH/Xe3hZR9f+hdaXkDDSd1QM=")));
            HashMap<String, Object> bakAuthResult = new HashMap<String, Object>();
            bakAuthResult.put("dogCheckCode", 0);
            bakAuthResult.put("authCheckCode", 0);
            Map<String, Object> authResultMap = ActivationLibMgr.ActivatedAuthInfo(MkConfig.ActSerProCode);
            boolean authResult = (Boolean)authResultMap.get("authResult");
            bakAuthResult.put("authCheckCode", authResultMap.get("errCode"));
            bakAuthResult.put("activeCode", authResultMap.get("returnActivateCode"));
            bakAuthResult.put("activeCodeBindSchoolName", authResultMap.get("returnSchoolName"));
            if (!authResult) {
                authResultMap = this.dogAuthInfo();
                authResult = (Boolean)authResultMap.get("authResult");
                bakAuthResult.put("dogCheckCode", authResultMap.get("errCode"));
                bakAuthResult.put("schoolName", authResultMap.get("schoolName"));
                bakAuthResult.put("dongleKey", MkConfig.DogId);
                if (authResult) {
                    MkConfig.ClientAuthType = "dongle";
                }
            } else {
                MkConfig.ClientAuthType = "activationCode";
            }
            bakAuthResult.put("saleType", MkConfig.authApplyFor);
            bakAuthResult.put("authResult", authResult);
            String aesBakAuthResult = AESUtil.aesEncrypt(JSON.toJSONString(bakAuthResult), AESKEY);
            result.setSuccess(aesBakAuthResult);
        }
        catch (Exception e) {
            result.setFailSystemError("加密锁检查异常！");
        }
        return result;
    }

    @GetMapping(value={"/checkOnlyDongle"})
    public JsonResult<String> checkOnlyDongle(String key) {
        JsonResult<String> result = new JsonResult<String>();
        try {
            key = key.replaceAll(" ", "+");
            String AESKEY = new String(RSAUtil.decryptByPrivateKey(Base64.decodeBase64(key), Base64.decodeBase64("MIIBVAIBADANBgkqhkiG9w0BAQEFAASCAT4wggE6AgEAAkEAh/C8T84GF24B1NNwwWo/UE9A0N6j+NpVruZGrrizyCtISSeEWcBGbvrA7laGW/haX5pJOcw6qjHCwL4kk8RqIQIDAQABAkA9ggJihZCiB0dS2by59u3g04s7NpGwpnGAanbu1WmbFrj9Y21yZ9cslyqy5bOiSVsq1lDwtMduW8JMuAGHLZOVAiEAytAzfnucPSs1p0OD509Y1KKwC4I7lS3rLysWE6EPba8CIQCrlwt/fCSXo7vIVVv873Ogmk8axQs6WKu3n8E0NFXpLwIgTNMK/nliWIVaoI5hk6gp1Pn/R4zAdyTatpZSmYLj7j8CIQClq5RiZk4+SswHxMKoF9mf+tzdj9ojX3GMPSahbNZ16QIgTBgz4HxDUtJq0Rg2vVCzH/Xe3hZR9f+hdaXkDDSd1QM=")));
            HashMap<String, Object> bakAuthResult = new HashMap<String, Object>();
            Map<String, Object> authResultMap = this.dogAuthInfo();
            boolean authResult = (Boolean)authResultMap.get("authResult");
            bakAuthResult.put("dogCheckCode", authResultMap.get("errCode"));
            bakAuthResult.put("schoolName", authResultMap.get("schoolName"));
            bakAuthResult.put("dongleKey", MkConfig.DogId);
            if (authResult) {
                MkConfig.ClientAuthType = "dongle";
            }
            bakAuthResult.put("authResult", authResult);
            String aesBakAuthResult = AESUtil.aesEncrypt(JSON.toJSONString(bakAuthResult), AESKEY);
            result.setSuccess(aesBakAuthResult);
        }
        catch (Exception e) {
            result.setFailSystemError("加密锁检查异常！");
        }
        return result;
    }

    @GetMapping(value={"/getDongleInfo"})
    public JsonResult<MkDonlgeInfo> getDongleInfo() {
        JsonResult<MkDonlgeInfo> result = new JsonResult<MkDonlgeInfo>();
        if (!KernelUtil.isDongleExist().booleanValue()) {
            result.setFailBusinessError("未检测到加密锁，请检查加密锁是否插好或驱动是否安装完成。");
            return result;
        }
        String dogId = MD5Helper.getMD5(Objects.requireNonNull(KernelUtil.getDongleSN()));
        result = this.dongleService.getDongleInfo(AESUtil.mkAesEncrypt(dogId + "_" + new Date().getTime(), "efe19b7f6d824362"));
        return result;
    }

    @GetMapping(value={"/bindDongleInfo"})
    public JsonResult<Boolean> bindDongleInfo(String dogId, String realName, String schoolId, String schoolName) {
        dogId = AESUtil.mkAesEncrypt(dogId + "_" + new Date().getTime(), "efe19b7f6d824362");
        return this.dongleService.bindDongleInfo(dogId, realName, schoolId, schoolName);
    }

    @GetMapping(value={"/bindActivateCode"})
    public JsonResult<Boolean> bindActivateCode(String mchineId, String schoolId, String schoolName) {
        return this.dongleService.bindActivateCode(mchineId, schoolId, schoolName, MkConfig.ActSerProCode);
    }

    @GetMapping(value={"/checkDongleInfo"})
    public JsonResult<String> checkDongleInfo(String dogId, String loginName, String schoolId, String key) {
        return this.dongleService.checkDongleInfo(dogId, loginName, schoolId, key);
    }

    @GetMapping(value={"/setActCode"})
    public JsonResult<Boolean> setActCode(String activeCode) {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        String setCodeResult = ActivationLibMgr.SetActiveCode(activeCode, MkConfig.ActSerProCode);
        if (StringUtils.isNotBlank(setCodeResult)) {
            JSONObject jsonObject = JSON.parseObject(setCodeResult);
            Integer status = jsonObject.getInteger("status");
            if (status.equals(Constants.ActivateResultStatus.CHENGGONG)) {
                result.setSuccess(true);
            } else if (status.equals(Constants.ActivateResultStatus.WUXIAO)) {
                result.setFailBusinessError("激活码无效，请使用正确的激活码重试。");
            } else if (status.equals(Constants.ActivateResultStatus.YIJIHUO)) {
                result.setFailBusinessError("机器已激活，请勿重复激活。");
            } else {
                result.setFailBusinessError("激活失败，请使用正确的激活码重试。");
            }
        } else {
            result.setFailBusinessError("激活失败，请检查网络是否正常。");
        }
        return result;
    }

    @GetMapping(value={"/getAuthInfo"})
    public JsonResult<Map<String, Object>> getAuthInfo() {
        JsonResult<Map<String, Object>> jsonResult = new JsonResult<Map<String, Object>>();
        HashMap<String, String> map = new HashMap<String, String>();
        if (MkConfig.ClientAuthType.equals("activationCode")) {
            map.put("AuthOverTime", MkConfig.AuthOverTime);
            map.put("SalesExtTime", MkConfig.authSalesExtTime);
        } else {
            map.put("AuthOverTime", MkConfig.DogOverTime);
            map.put("SalesExtTime", MkConfig.dogSalesExtTime);
        }
        map.put("ClientAuthType", MkConfig.ClientAuthType);
        map.put("ActivateCode", MkConfig.ActivateCode);
        map.put("DogKey", MkConfig.DogKey);
        map.put("DogId", MkConfig.DogId);
        map.put("AuthBindSchoolName", MkConfig.AuthBindSchoolName);
        jsonResult.setSuccess(map);
        return jsonResult;
    }

    @GetMapping(value={"/checkAuthAgain"})
    public JsonResult<String> checkAuthAgain(String schoolId, String key) {
        JsonResult<String> jsonResult = new JsonResult<String>();
        try {
            HashMap<String, Object> map = new HashMap<String, Object>();
            boolean returnResult = true;
            Boolean isAuthBindState = false;
            String currOverTime = "";
            String hardwareCode = "";
            String errMsg = "";
            key = key.replaceAll(" ", "+");
            String AESKEY = new String(RSAUtil.decryptByPrivateKey(Base64.decodeBase64(key), Base64.decodeBase64("MIIBVAIBADANBgkqhkiG9w0BAQEFAASCAT4wggE6AgEAAkEAh/C8T84GF24B1NNwwWo/UE9A0N6j+NpVruZGrrizyCtISSeEWcBGbvrA7laGW/haX5pJOcw6qjHCwL4kk8RqIQIDAQABAkA9ggJihZCiB0dS2by59u3g04s7NpGwpnGAanbu1WmbFrj9Y21yZ9cslyqy5bOiSVsq1lDwtMduW8JMuAGHLZOVAiEAytAzfnucPSs1p0OD509Y1KKwC4I7lS3rLysWE6EPba8CIQCrlwt/fCSXo7vIVVv873Ogmk8axQs6WKu3n8E0NFXpLwIgTNMK/nliWIVaoI5hk6gp1Pn/R4zAdyTatpZSmYLj7j8CIQClq5RiZk4+SswHxMKoF9mf+tzdj9ojX3GMPSahbNZ16QIgTBgz4HxDUtJq0Rg2vVCzH/Xe3hZR9f+hdaXkDDSd1QM=")));
            if (MkConfig.ClientAuthType.equals("activationCode")) {
                String mchineId = MkConfig.MachineId;
                JsonResult<String> activateCodeAuthResult = this.dongleService.activateCodeAuth(mchineId, schoolId, MkConfig.ActSerProCode);
                if (activateCodeAuthResult.getCode().equals(JsonResponseStatus.SUCCESS.getCode())) {
                    int machineBindSchoolStatus = Integer.parseInt(activateCodeAuthResult.getData());
                    if (machineBindSchoolStatus == 1601) {
                        MkConfig.IsAuthBindState = false;
                        isAuthBindState = false;
                    } else if (machineBindSchoolStatus == 1602) {
                        MkConfig.IsAuthBindState = true;
                        isAuthBindState = true;
                    } else {
                        returnResult = false;
                        errMsg = StringUtils.isNotBlank(MkConfig.AuthBindSchoolName) ? "该激活码授权信息与登录账号不在同一所学校。</br>当前绑定学校：" + MkConfig.AuthBindSchoolName : "该激活码授权信息与登录账号不在同一所学校。";
                    }
                } else {
                    returnResult = false;
                    errMsg = activateCodeAuthResult.getMessage();
                }
                currOverTime = MkConfig.AuthOverTime;
                hardwareCode = mchineId;
            } else if (!KernelUtil.isDongleExist().booleanValue()) {
                returnResult = false;
                errMsg = "未检测到加密锁，请检查加密锁是否插好或驱动是否安装完成。";
            } else {
                String dogId = MD5Helper.getMD5(Objects.requireNonNull(KernelUtil.getDongleSN()));
                isAuthBindState = MkConfig.IsAuthBindState;
                currOverTime = MkConfig.DogOverTime;
                hardwareCode = dogId;
            }
            map.put("returnResult", returnResult);
            map.put("isAuthBindState", isAuthBindState);
            map.put("currOverTime", currOverTime);
            map.put("hardwareCode", hardwareCode);
            map.put("errMsg", errMsg);
            String aesMap = AESUtil.aesEncrypt(JSON.toJSONString(map), AESKEY);
            jsonResult.setSuccess(aesMap);
        }
        catch (Exception e) {
            jsonResult.setFailSystemError("加密锁检查异常！");
        }
        return jsonResult;
    }

    public Map<String, Object> dogAuthInfo() {
        boolean authResult;
        int errCode = 0;
        String overTime = "";
        String schoolName = "";
        String authdogKey = "";
        HashMap<String, Object> authResultMap = new HashMap<String, Object>();
        try {
            authResult = KernelUtil.isDongleExist();
            if (authResult) {
                String verifyInfo = KernelUtil.getDongleVerifyInfo();
                String data = AESUtil.mkAesDecrypt(verifyInfo, "efe19b7f6d824362");
                authResult = "TYMK".equals(data.split("\\|")[0]);
                if (authResult) {
                    String dogKey = data.split("\\|")[2];
                    if (StringUtils.isNotBlank(dogKey)) {
                        MkConfig.DogKey = dogKey;
                        JsonResult<MkDonlgeInfo> dogResult = this.dongleService.getDongleInfo(AESUtil.mkAesEncrypt(dogKey + "_" + new Date().getTime(), "efe19b7f6d824362"));
                        MkDonlgeInfo donlgeInfo = dogResult.getData();
                        MkConfig.DogId = donlgeInfo.dogKey;
                        MkConfig.DogOverTime = DateUtils.timeStamp2Date(donlgeInfo.overdueTime, "yyyy年MM月dd日");
                        MkConfig.dogSalesExtTime = DateUtils.timeStamp2Date(donlgeInfo.salesExtTime, "yyyy年MM月dd日");
                        MkConfig.authToken = donlgeInfo.authToken;
                        overTime = MkConfig.DogOverTime;
                        schoolName = donlgeInfo.schoolName;
                        authdogKey = donlgeInfo.dogKey;
                        MkConfig.authApplyFor = donlgeInfo.saleType;
                        MkConfig.isOverdue = false;
                        switch (donlgeInfo.dogState) {
                            case 1: {
                                authResult = false;
                                errCode = Constants.DogAuthErrorCode.unauthorized;
                                break;
                            }
                            case 2: {
                                authResult = false;
                                errCode = Constants.DogAuthErrorCode.disable;
                                break;
                            }
                            case 3: {
                                authResult = false;
                                MkConfig.IsAuthBindState = true;
                                MkConfig.isOverdue = true;
                                MkConfig.isIsOverdueType = "dongle";
                                errCode = Constants.DogAuthErrorCode.expire;
                                break;
                            }
                            case 4: {
                                MkConfig.IsAuthBindState = false;
                                MkConfig.AuthBindSchoolName = "";
                                break;
                            }
                            case 5: {
                                MkConfig.IsAuthBindState = true;
                                MkConfig.AuthBindSchoolName = donlgeInfo.schoolName;
                                break;
                            }
                            default: {
                                authResult = false;
                                errCode = Constants.DogAuthErrorCode.other;
                                break;
                            }
                        }
                    } else {
                        authResult = false;
                        errCode = Constants.DogAuthErrorCode.other;
                    }
                } else {
                    errCode = Constants.DogAuthErrorCode.inconsistentType;
                }
            } else {
                errCode = Constants.DogAuthErrorCode.notInserted;
            }
        }
        catch (Exception e) {
            authResult = false;
            errCode = Constants.DogAuthErrorCode.other;
        }
        authResultMap.put("authResult", authResult);
        authResultMap.put("errCode", errCode);
        authResultMap.put("overTime", overTime);
        authResultMap.put("schoolName", schoolName);
        authResultMap.put("dogKey", authdogKey);
        return authResultMap;
    }

    @GetMapping(value={"/checkExpiredAccess"})
    public JsonResult<Boolean> checkExpiredAccess(String accessType) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        boolean result = this.dongleService.checkExpiredAccess(accessType);
        jsonResult.setSuccess(result);
        return jsonResult;
    }
}

