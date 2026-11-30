/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import com.alibaba.fastjson.JSONObject;
import com.google.common.collect.Maps;
import com.iflytek.utp.commons.common.JsonResponseStatus;
import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.commons.config.MkConfig;
import com.iflytek.utp.commons.util.HttpUtil;
import com.iflytek.utp.service.impl.LoginServiceImpl;
import java.util.HashMap;
import org.apache.http.client.utils.URIBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SsoUtils {
    private static String _appKey;
    private static String _client;
    private static String _mac;
    private static String _extInfo;
    private static String _serviceUrl;
    private static String _ssoUrl;
    private static final Logger LOGGER;

    public SsoUtils(String ssoUrl, String appKey, String serviceUrl, String client, String mac, String extInfo) {
        _ssoUrl = ssoUrl;
        _appKey = appKey;
        _serviceUrl = serviceUrl;
        _client = client;
        _mac = mac;
        _extInfo = extInfo;
    }

    private JsonResult<String> GetSt(String url, String tgt, String serviceUrl) {
        JsonResult<String> jsonResult = new JsonResult<String>();
        try {
            HashMap<String, Object> headers = Maps.newHashMap();
            headers.put("Content-Type", "application/x-www-form-urlencoded");
            HashMap<String, Object> params = Maps.newHashMap();
            params.put("service", serviceUrl);
            String result = HttpUtil.httpPost(String.format("%s/getTickets/%s", url, tgt), headers, params);
            JSONObject jsonObject = JSONObject.parseObject(result);
            String code = jsonObject.getString("code");
            if (code.equals("1")) {
                String st = jsonObject.getString("data");
                jsonResult.setSuccess(st);
            } else {
                LOGGER.error("SsoUtils:GetSt:errCode:{},Msg:{}", (Object)jsonObject.getInteger("code"), (Object)jsonObject.getString("message"));
                jsonResult.setFail(jsonObject.getInteger("code"), jsonObject.getString("message"));
            }
        }
        catch (Exception e) {
            LOGGER.error("\u83b7\u53d6st\u7968\u636e\u5931\u8d25\uff1a{}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFail(-1, "\u83b7\u53d6st\u7968\u636e\u5931\u8d25");
        }
        return jsonResult;
    }

    private JsonResult<String> GetToken(String url, String tgt, String st, String appKey, String serviceUrl, int timeout, String client, String mac, String extInfo) {
        JsonResult<String> jsonResult = new JsonResult<String>();
        String token = "";
        try {
            URIBuilder builder = new URIBuilder(url + "/validationV2?");
            builder.setParameter("tgt", tgt);
            builder.setParameter("st", st);
            builder.setParameter("service", serviceUrl);
            builder.setParameter("appKey", appKey);
            builder.setParameter("client", client);
            builder.setParameter("mac", mac);
            builder.setParameter("extInfo", extInfo);
            String result = HttpUtil.httpGet(builder.toString());
            JSONObject jsonObject = JSONObject.parseObject(result);
            String code = jsonObject.getString("code");
            if (code.equals("1")) {
                JSONObject dataObj = JSONObject.parseObject(jsonObject.getString("data"));
                token = dataObj.getString("token");
                jsonResult.setSuccess(token);
            } else {
                LOGGER.error("SsoUtils:GetToken:errCode:{},Msg:{}", (Object)jsonObject.getInteger("code"), (Object)jsonObject.getString("message"));
                jsonResult.setFail(jsonObject.getInteger("code"), jsonObject.getString("message"));
            }
        }
        catch (Exception e) {
            LOGGER.error("\u83b7\u53d6token\u5f02\u5e38\uff1a{}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFail(-1, "\u83b7\u53d6token\u5f02\u5e38");
        }
        return jsonResult;
    }

    public JsonResult<String> GetFlushToken() {
        LOGGER.info("SsoUtils:GetFlushToken:\u5237\u65b0token");
        JsonResult<String> jsonResult = new JsonResult<String>();
        try {
            LOGGER.info("SsoUtils:GetFlushToken:loginDeviceId:" + MkConfig.loginDeviceId);
            LOGGER.info("SsoUtils:GetFlushToken:CurLoginTgt:" + MkConfig.CurLoginTgt);
            JsonResult<String> stResult = this.GetSt(_ssoUrl, MkConfig.CurLoginTgt, _serviceUrl);
            if (stResult.getCode().equals(JsonResponseStatus.SUCCESS.getCode())) {
                JsonResult<String> tokenResult = this.GetToken(_ssoUrl, MkConfig.CurLoginTgt, stResult.getData(), _appKey, _serviceUrl, 300000, _client, _mac, String.format("{\"deviceId\":\"%s\"}", MkConfig.loginDeviceId));
                if (tokenResult.getCode().equals(JsonResponseStatus.SUCCESS.getCode())) {
                    jsonResult.setSuccess(tokenResult.getData());
                } else {
                    jsonResult = tokenResult;
                }
            } else {
                jsonResult = stResult;
            }
        }
        catch (Exception e) {
            LOGGER.error("\u5237\u65b0token\u5f02\u5e38\uff1a{}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFail(-1, "\u5237\u65b0token\u5f02\u5e38");
        }
        return jsonResult;
    }

    static {
        LOGGER = LoggerFactory.getLogger(LoginServiceImpl.class);
    }
}

