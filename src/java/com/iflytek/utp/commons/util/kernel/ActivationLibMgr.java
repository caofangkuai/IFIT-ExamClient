/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util.kernel;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.config.MkConfig;
import com.iflytek.utp.commons.util.kernel.ActivationLibrary;
import com.sun.jna.Native;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ActivationLibMgr {
    private static final Logger LOGGER = LoggerFactory.getLogger(ActivationLibMgr.class);
    private static final ActivationLibrary INSTANCE = Native.load(Paths.get(Constants.ResourceContants.TOOLS_PATH, "Kernel", "act_auth_java" + Constants.ENGINE_SUFFIX).toString(), ActivationLibrary.class);

    public static boolean InitActAuth() {
        int result = INSTANCE.init_act_auth();
        if (result == 0) {
            LOGGER.info("ActivationLibMgr:InitActAuth SUCCESS");
            return true;
        }
        LOGGER.error("ActivationLibMgr:InitActAuth FAIL");
        return false;
    }

    public static boolean UnInitActAuth() {
        int result = INSTANCE.uninit_act_auth();
        if (result == 0) {
            LOGGER.info("ActivationLibMgr:unInitActAuth SUCCESS");
            return true;
        }
        LOGGER.error("ActivationLibMgr:unInitActAuth FAIL");
        return false;
    }

    public static String IsActive(String proCode) {
        byte[] isActiveMemory = new byte[3200];
        byte[] sInfo_len = new byte[1];
        String resultData = "";
        int result = INSTANCE.get_act_auth(proCode, String.format("%s%s", MkConfig.ActSerUrl, "/sn/machine/auth"), isActiveMemory, sInfo_len);
        if (result == 0) {
            String sInfoStr = Native.toString(isActiveMemory);
            JSONObject serInfo = JSONObject.parseObject(sInfoStr);
            if (serInfo.getString("statusCode").equals("1")) {
                resultData = serInfo.getString("data");
                LOGGER.info("ActivationLibMgr:IsActive SUCCESS");
            } else {
                LOGGER.error("ActivationLibMgr:IsActive FAIL,ACT_MSG: {}", (Object)serInfo.getString("message"));
            }
        } else {
            LOGGER.info("ActivationLibMgr:IsActive FAIL,ACT_MSG:LibError");
        }
        return resultData;
    }

    public static String SetActiveCode(String activeCode, String proCode) {
        byte[] SetMemory = new byte[3200];
        byte[] setInfo_len = new byte[11];
        String resultData = "";
        int result = INSTANCE.act_auth(proCode, activeCode, String.format("%s%s", MkConfig.ActSerUrl, "/sn/code/active"), SetMemory, setInfo_len);
        if (result == 0) {
            String sInfoStr = Native.toString(SetMemory);
            JSONObject serInfo = JSONObject.parseObject(sInfoStr);
            if (serInfo.getString("statusCode").equals("1")) {
                resultData = serInfo.getString("data");
                LOGGER.info("ActivationLibMgr:SetActiveCode SUCCESS");
            } else {
                LOGGER.error("ActivationLibMgr:SetActiveCode FAIL,ACT_MSG: {} ", (Object)serInfo.getString("message"));
            }
        } else {
            LOGGER.error("ActivationLibMgr:SetActiveCode FAIL,ACT_MSG:LibError");
        }
        return resultData;
    }

    public static String GetMachineId() {
        byte[] machineId = new byte[1024];
        byte[] len = new byte[11];
        String resultData = "";
        int result = INSTANCE.get_machine_id(machineId, len);
        if (result == 0) {
            resultData = Native.toString(machineId);
            LOGGER.info("MachineId: {}", (Object)resultData);
        } else {
            LOGGER.info("ActivationLibMgr:GetMachineId FAIL,ACT_MSG:LibError");
        }
        return resultData;
    }

    public static String GetActSerToken(String proCode) {
        byte[] sInfo = new byte[1024];
        byte[] sInfo_len = new byte[11];
        String resultData = "";
        int result = INSTANCE.get_token(proCode, String.format("%s%s", MkConfig.ActSerUrl, "/sn/machine/token"), sInfo, sInfo_len);
        if (result == 0) {
            String sInfoStr = Native.toString(sInfo);
            JSONObject serInfo = JSONObject.parseObject(sInfoStr);
            if (serInfo.getString("statusCode").equals("1")) {
                resultData = serInfo.getString("data");
                LOGGER.info("ActivationLibMgr:GetActSerToken SUCCESS");
            } else {
                LOGGER.error("ActivationLibMgr:GetActSerToken FAIL,ACT_MSG:  {}", (Object)serInfo.getString("message"));
            }
        } else {
            LOGGER.info("ActivationLibMgr:GetActSerToken FAIL,ACT_MSG:LibError");
        }
        return resultData;
    }

    public static Map<String, Object> ActivatedAuthInfo(String proCode) {
        LOGGER.info("ActivationLibMgr::activatedAuthInfo:start");
        boolean authResult = false;
        int errCode = 0;
        String returnActivateCode = null;
        String returnSchoolName = null;
        HashMap<String, Object> authResultMap = new HashMap<String, Object>();
        try {
            String result = ActivationLibMgr.IsActive(proCode);
            if (result != null && !result.isEmpty()) {
                JSONObject jsonObject = JSON.parseObject(result);
                Integer status = jsonObject.getInteger("status");
                String token = jsonObject.getString("token");
                String expireTime = jsonObject.getString("expireTimeStr");
                String salesExpirationTime = jsonObject.getString("salesExpirationTimeStr");
                String bindSchoolName = jsonObject.getString("bindSchoolName");
                String activateCode = jsonObject.getString("code");
                String saleType = jsonObject.getString("saleType");
                String authToken = jsonObject.getString("authToken");
                if (expireTime != null && !expireTime.isEmpty()) {
                    MkConfig.AuthOverTime = expireTime.split(" ")[0];
                }
                if (saleType != null && !saleType.isEmpty()) {
                    MkConfig.authApplyFor = saleType;
                }
                if (authToken != null && !authToken.isEmpty()) {
                    MkConfig.authToken = authToken;
                }
                if (bindSchoolName != null && !bindSchoolName.isEmpty()) {
                    MkConfig.AuthBindSchoolName = bindSchoolName;
                }
                if (activateCode != null && !activateCode.isEmpty()) {
                    MkConfig.ActivateCode = activateCode;
                }
                if (salesExpirationTime != null && !salesExpirationTime.isEmpty()) {
                    MkConfig.authSalesExtTime = salesExpirationTime.split(" ")[0];
                }
                returnActivateCode = activateCode;
                returnSchoolName = bindSchoolName;
                MkConfig.isOverdue = false;
                if (Constants.SeviceActivationStatus.YIJIHUO.equals(status)) {
                    LOGGER.info("ActivationLibMgr::activatedAuthInfo success");
                    authResult = true;
                } else if (Constants.SeviceActivationStatus.YISHIXIAO.equals(status)) {
                    authResult = false;
                    LOGGER.error("\u6fc0\u6d3b\u7801\u5df2\u7ecf\u8fc7\u671f");
                    errCode = Constants.AuthCodeAuthErrorCode.expire;
                    MkConfig.isOverdue = true;
                    MkConfig.isIsOverdueType = "activationCode";
                } else if (Constants.SeviceActivationStatus.YIJINYONG.equals(status)) {
                    authResult = false;
                    errCode = Constants.AuthCodeAuthErrorCode.other;
                    LOGGER.error("\u8be5\u6fc0\u6d3b\u7801\u5df2\u7981\u7528");
                } else {
                    authResult = false;
                    errCode = Constants.AuthCodeAuthErrorCode.notActive;
                    LOGGER.error("\u8be5\u673a\u5668\u672a\u6fc0\u6d3b");
                }
            } else {
                authResult = false;
                errCode = Constants.AuthCodeAuthErrorCode.other;
                LOGGER.error("\u83b7\u53d6\u6fc0\u6d3b\u72b6\u6001\u5931\u8d25");
            }
        }
        catch (Exception e) {
            authResult = false;
            errCode = Constants.AuthCodeAuthErrorCode.other;
            LOGGER.error("ActivationLibMgr::activatedAuthInfo Error: {}", (Object)e.getMessage(), (Object)e);
        }
        authResultMap.put("authResult", authResult);
        authResultMap.put("errCode", errCode);
        authResultMap.put("returnActivateCode", returnActivateCode);
        authResultMap.put("returnSchoolName", returnSchoolName);
        LOGGER.info("ActivationLibMgr::activatedAuthInfo:end");
        return authResultMap;
    }
}

