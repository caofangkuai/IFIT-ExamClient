/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import com.alibaba.fastjson.JSONObject;
import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.commons.config.MkConfig;
import com.iflytek.utp.commons.util.HttpUtil;
import com.iflytek.utp.commons.util.JsonUtil;
import com.iflytek.utp.commons.util.LogSampler;
import com.iflytek.utp.commons.util.SsoUtils;
import com.iflytek.utp.commons.util.StringUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ApiRequestUtil {
    private static String _appKey;
    private static String _clientType;
    private static String _clientIp;
    private static String _deviceId;
    private static String _mac;
    private static String _host;
    private static final Logger LOGGER;
    private static final Set<String> POLLING_API_KEYWORDS;

    public ApiRequestUtil(String host, String appKey, String clientIp, String clientType, String deviceId, String mac) {
        _appKey = appKey;
        _clientType = clientType;
        _clientIp = clientIp;
        _deviceId = deviceId;
        _mac = mac;
        _host = host;
    }

    public JsonResult<String> PostForm(String relativeUrl, String token, String param, int requestCount) {
        boolean needLog;
        long startTime = System.currentTimeMillis();
        boolean bl = needLog = !this.isPollingApi(relativeUrl) || LogSampler.shouldLog(relativeUrl, 10);
        if (needLog) {
            LOGGER.info("[API\u8c03\u7528] [\u5f00\u59cb] \u5730\u5740={}", (Object)relativeUrl);
        }
        JsonResult<String> jsonResult = new JsonResult<String>();
        try {
            String prefix = MkConfig.apiPrefix;
            String postUrl = relativeUrl;
            if (!StringUtils.isNullOrEmpty(prefix).booleanValue()) {
                postUrl = "/" + prefix + relativeUrl;
            }
            String reqProType = "base.manager.pc";
            String phaseCode = "";
            if (MkConfig.periodType.equals("1")) {
                reqProType = "primary.ems.pc";
                phaseCode = "03";
            } else if (MkConfig.choosePeriodType != null) {
                if (MkConfig.choosePeriodType.equals("2")) {
                    reqProType = "junior.ems.pc";
                    phaseCode = "04";
                } else if (MkConfig.choosePeriodType.equals("3")) {
                    reqProType = "senior.ems.pc";
                    phaseCode = "05";
                }
            }
            String extInfo = String.format("roleCode:teacher;deviceId:%s;productType:%s;phaseCode:%s;authToken:%s", MkConfig.loginDeviceId, reqProType, phaseCode, MkConfig.authToken);
            HashMap<String, Object> headers = new HashMap<String, Object>();
            headers.put("Content-Type", "application/json");
            headers.put("S-Auth-Token", token);
            headers.put("S-Auth-ClientType", _clientType);
            headers.put("S-Auth-DeviceId", _deviceId);
            headers.put("S-Auth-Mac", _mac);
            headers.put("S-Auth-ClientIp", _clientIp);
            headers.put("S-Auth-ExtInfo", extInfo);
            headers.put("S-Auth-AppId", _appKey);
            String strResult = HttpUtil.doPostJson(_host + postUrl, param, headers);
            JSONObject jsonObject = JSONObject.parseObject(strResult);
            if (needLog) {
                LOGGER.info("[API\u8c03\u7528] [\u7ed3\u675f] \u5730\u5740={} \u8017\u65f6={}ms statusCode={}", relativeUrl, System.currentTimeMillis() - startTime, jsonObject == null ? "null" : jsonObject.getString("statusCode"));
            }
            if (jsonObject == null) {
                LOGGER.error("ApiRequestUtil:PostForm:\u5730\u5740={},\u54cd\u5e94\u4e3a\u7a7a\u6216\u975eJSON,\u539f\u59cb\u54cd\u5e94=[{}]", (Object)relativeUrl, (Object)strResult);
                HashMap<String, String> errMap = new HashMap<String, String>();
                errMap.put("ErrorCode", "QM-EMPTY");
                errMap.put("ErrorMessage", "\u8d44\u6e90\u63a5\u53e3\u8fd4\u56de\u7a7a\u54cd\u5e94");
                jsonResult.setFailBusinessError(JsonUtil.toJsonString(errMap));
                return jsonResult;
            }
            if (jsonObject.getString("statusCode").equals("1")) {
                jsonResult.setSuccess(jsonObject.getString("data"));
            } else if (requestCount > 3) {
                LOGGER.error("ApiRequestUtil:PostForm:errCode:{},Msg:\u91cd\u5237Token\u5931\u8d25\u3002", (Object)jsonObject.getString("statusCode"));
                HashMap<String, String> errMap = new HashMap<String, String>();
                errMap.put("ErrorCode", "SHD-0112");
                errMap.put("ErrorMessage", "token\u83b7\u53d6\u5931\u8d25");
                jsonResult.setFailBusinessError(JsonUtil.toJsonString(errMap));
                MkConfig.Token = "";
            } else {
                if (jsonObject.getString("statusCode").equals("SHD-0112") || jsonObject.getString("statusCode").equals("SHD-0111")) {
                    if (!this.FlushToken().booleanValue()) {
                        HashMap<String, String> errMap = new HashMap<String, String>();
                        errMap.put("ErrorCode", "SHD-0112");
                        errMap.put("ErrorMessage", "token\u83b7\u53d6\u5931\u8d25");
                        jsonResult.setFailBusinessError(JsonUtil.toJsonString(errMap));
                    }
                    return this.PostForm(relativeUrl, MkConfig.Token, param, ++requestCount);
                }
                LOGGER.error("ApiRequestUtil:PostForm:errCode:{},Msg:{}", (Object)jsonObject.getString("statusCode"), (Object)jsonObject.getString("message"));
                HashMap<String, String> errMap = new HashMap<String, String>();
                errMap.put("ErrorCode", jsonObject.getString("statusCode"));
                errMap.put("ErrorMessage", jsonObject.getString("message"));
                jsonResult.setFailBusinessError(JsonUtil.toJsonString(errMap));
            }
        }
        catch (Throwable e) {
            LOGGER.error("ApiRequestUtil:PostForm:errCode:-1,\u5730\u5740={},\u8017\u65f6={}ms,Msg:{}", relativeUrl, System.currentTimeMillis() - startTime, e.getMessage(), e);
            jsonResult.setFailSystemError("\u7f51\u7edc\u8bf7\u6c42\u5f02\u5e38," + e.getMessage());
        }
        return jsonResult;
    }

    public Boolean FlushToken() {
        String newToken;
        SsoUtils ssoUtils = new SsoUtils(MkConfig.SsoUrl + "/v1", MkConfig.AppKey, MkConfig.ServiceUrl, MkConfig.ClientType, MkConfig.LocalMac, MkConfig.SsoExtInfo);
        JsonResult<String> result = ssoUtils.GetFlushToken();
        if (result.getCode() != 1000) {
            return false;
        }
        MkConfig.Token = newToken = result.getData();
        LOGGER.info("[FlushToken]\u5237\u65b0token:{}", (Object)newToken);
        return true;
    }

    private boolean isPollingApi(String relativeUrl) {
        if (relativeUrl == null) {
            return false;
        }
        for (String keyword : POLLING_API_KEYWORDS) {
            if (!relativeUrl.contains(keyword)) continue;
            return true;
        }
        return false;
    }

    static {
        LOGGER = LoggerFactory.getLogger(ApiRequestUtil.class);
        POLLING_API_KEYWORDS = new HashSet<String>(Arrays.asList("getTaskProcessingInfo", "serverTime", "heartbeat", "ping"));
    }
}

