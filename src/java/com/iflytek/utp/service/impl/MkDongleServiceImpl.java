/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.google.common.collect.Maps;
import com.iflytek.utp.commons.common.JsonResponseStatus;
import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.commons.config.MkConfig;
import com.iflytek.utp.commons.enums.AuthApplyType;
import com.iflytek.utp.commons.util.AESUtil;
import com.iflytek.utp.commons.util.JsonUtil;
import com.iflytek.utp.commons.util.MD5Helper;
import com.iflytek.utp.commons.util.RSAUtil;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.dao.pojo.MkDonlgeInfo;
import com.iflytek.utp.service.MkDongleService;
import com.iflytek.utp.service.impl.LoginServiceImpl;
import java.util.HashMap;
import java.util.UUID;
import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class MkDongleServiceImpl
implements MkDongleService {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoginServiceImpl.class);

    @Override
    public JsonResult<MkDonlgeInfo> getDongleInfo(String dogId) {
        JsonResult<MkDonlgeInfo> jsonResult = new JsonResult<MkDonlgeInfo>();
        try {
            HashMap<String, String> param = Maps.newHashMap();
            param.put("dogId", dogId);
            param.put("token", "");
            JsonResult<String> aipResult = MkConfig.ApiRequestUtil.PostForm("/jk/ems/comdata/getDongleInfo", MkConfig.Token == null ? "" : MkConfig.Token, JsonUtil.toJsonString(param), 1);
            Integer resultCode = aipResult.getCode();
            if (!resultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkClassServiceImpl:getServiceClassList error,code={}.message={}", (Object)resultCode, (Object)aipResult.getMessage());
                JSONObject resultObj = JSONObject.parseObject(aipResult.getMessage());
                if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    jsonResult.setFailBusinessError("\u52a0\u5bc6\u9501\u4fe1\u606f\u8bfb\u53d6\u51fa\u73b0\u5f02\u5e38\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                } else {
                    jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
            } else {
                MkDonlgeInfo mkDonlgeInfo = JSONObject.parseObject(aipResult.getData(), MkDonlgeInfo.class);
                if (mkDonlgeInfo == null) {
                    jsonResult.setFailBusinessError("\u52a0\u5bc6\u9501\u4fe1\u606f\u8bfb\u53d6\u51fa\u73b0\u5f02\u5e38\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                } else {
                    jsonResult.setSuccess(mkDonlgeInfo);
                }
            }
        }
        catch (Exception e) {
            LOGGER.error("MkDongleServiceImpl:MkDongleService Error, massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailSystemError("\u52a0\u5bc6\u9501\u4fe1\u606f\u8bfb\u53d6\u51fa\u73b0\u5f02\u5e38\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
        }
        return jsonResult;
    }

    @Override
    public JsonResult<Boolean> bindDongleInfo(String dogId, String realName, String schoolId, String schoolName) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        try {
            HashMap<String, Object> param = Maps.newHashMap();
            param.put("dogId", dogId);
            param.put("realName", realName);
            param.put("schoolId", schoolId);
            param.put("qq", null);
            param.put("tel", null);
            param.put("sex", 0);
            JsonResult<String> aipResult = MkConfig.ApiRequestUtil.PostForm("/jk/ems/comdata/updateDongleToActivate", MkConfig.Token, JsonUtil.toJsonString(param), 1);
            Integer resultCode = aipResult.getCode();
            if (!resultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkClassServiceImpl:bindDonlgeInfo error,code={}.message={}", (Object)resultCode, (Object)aipResult.getMessage());
                JSONObject resultObj = JSONObject.parseObject(aipResult.getMessage());
                if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    jsonResult.setFailBusinessError("\u52a0\u5bc6\u9501\u7ed1\u5b9a\u51fa\u73b0\u5f02\u5e38\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u7ed1\u5b9a\uff1b\u82e5\u4ecd\u65e0\u6cd5\u7ed1\u5b9a\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                } else {
                    jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
            } else {
                jsonResult.setSuccess(true);
                MkConfig.IsAuthBindState = true;
                MkConfig.AuthBindSchoolName = schoolName;
            }
        }
        catch (Exception e) {
            LOGGER.error("MkDongleServiceImpl:bindDonlgeInfo Error, massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailSystemError("\u52a0\u5bc6\u9501\u7ed1\u5b9a\u51fa\u73b0\u5f02\u5e38\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u7ed1\u5b9a\uff1b\u82e5\u4ecd\u65e0\u6cd5\u7ed1\u5b9a\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
        }
        return jsonResult;
    }

    @Override
    public JsonResult<String> checkDongleInfo(String dogId, String loginName, String schoolId, String key) {
        JsonResult<String> jsonResult = new JsonResult<String>();
        try {
            key = key.replaceAll(" ", "+");
            String AESKEY = new String(RSAUtil.decryptByPrivateKey(Base64.decodeBase64(key), Base64.decodeBase64("MIIBVAIBADANBgkqhkiG9w0BAQEFAASCAT4wggE6AgEAAkEAh/C8T84GF24B1NNwwWo/UE9A0N6j+NpVruZGrrizyCtISSeEWcBGbvrA7laGW/haX5pJOcw6qjHCwL4kk8RqIQIDAQABAkA9ggJihZCiB0dS2by59u3g04s7NpGwpnGAanbu1WmbFrj9Y21yZ9cslyqy5bOiSVsq1lDwtMduW8JMuAGHLZOVAiEAytAzfnucPSs1p0OD509Y1KKwC4I7lS3rLysWE6EPba8CIQCrlwt/fCSXo7vIVVv873Ogmk8axQs6WKu3n8E0NFXpLwIgTNMK/nliWIVaoI5hk6gp1Pn/R4zAdyTatpZSmYLj7j8CIQClq5RiZk4+SswHxMKoF9mf+tzdj9ojX3GMPSahbNZ16QIgTBgz4HxDUtJq0Rg2vVCzH/Xe3hZR9f+hdaXkDDSd1QM=")));
            HashMap<String, String> param = Maps.newHashMap();
            String strParam = String.format("dongleId=%s&userName=%s", dogId, loginName);
            String dongleUrl = this.getDongleUrl(strParam);
            param.put("dongleUrl", dongleUrl);
            param.put("schoolId", schoolId);
            JsonResult<String> aipResult = MkConfig.ApiRequestUtil.PostForm("/jk/ems/comdata/checkDongle", MkConfig.Token, JsonUtil.toJsonString(param), 1);
            Integer resultCode = aipResult.getCode();
            if (!resultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkClassServiceImpl:checkDongleInfo error,code={}.message={}", (Object)resultCode, (Object)aipResult.getMessage());
                JSONObject resultObj = JSONObject.parseObject(aipResult.getMessage());
                if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    jsonResult.setFailBusinessError("\u52a0\u5bc6\u9501\u68c0\u6d4b\u670d\u52a1\u51fa\u73b0\u5f02\u5e38\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                } else if (StringUtils.isNotEmpty(MkConfig.AuthBindSchoolName)) {
                    jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString() + "</br>\u5f53\u524d\u7ed1\u5b9a\u5b66\u6821\uff1a" + MkConfig.AuthBindSchoolName);
                } else {
                    jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
            } else {
                String aesBakAuthResult = AESUtil.aesEncrypt(JSON.toJSONString(true), AESKEY);
                jsonResult.setSuccess(aesBakAuthResult);
            }
        }
        catch (Exception e) {
            LOGGER.error("MkDongleServiceImpl:checkDongleInfo Error, massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailSystemError("\u52a0\u5bc6\u9501\u68c0\u6d4b\u670d\u52a1\u51fa\u73b0\u5f02\u5e38\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u767b\u5f55\uff1b\u82e5\u4ecd\u65e0\u6cd5\u89e3\u51b3\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
        }
        return jsonResult;
    }

    private String getDongleUrl(String urlParam) {
        String encryptSalt = MD5Helper.getMD5(urlParam + "efe19b7f6d824362");
        String source = String.format("%s@%s@%s", urlParam, encryptSalt, System.currentTimeMillis());
        return AESUtil.mkAesEncrypt(source, "efe19b7f6d824362");
    }

    @Override
    public JsonResult<String> activateCodeAuth(String mchineId, String schoolId, String proCode) {
        JsonResult<String> jsonResult = new JsonResult<String>();
        try {
            HashMap<String, String> params = Maps.newHashMap();
            HashMap<String, String> contentParams = Maps.newHashMap();
            String randomKey = UUID.randomUUID().toString().substring(0, 16);
            byte[] authKey = RSAUtil.encryptByPublicKey(randomKey, "MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAIfwvE/OBhduAdTTcMFqP1BPQNDeo/jaVa7mRq64s8grSEknhFnARm76wO5Whlv4Wl+aSTnMOqoxwsC+JJPEaiECAwEAAQ==");
            String authKeyStr = Base64.encodeBase64String(authKey);
            contentParams.put("deviceCode", mchineId);
            contentParams.put("productCode", proCode);
            contentParams.put("schoolId", schoolId);
            String contentStr = AESUtil.aesEncrypt(JsonUtil.toJsonString(contentParams), randomKey);
            params.put("content", contentStr);
            params.put("key", authKeyStr);
            JsonResult<String> aipResult = MkConfig.ApiRequestUtil.PostForm("/jk/auth/authcode/bind/auth", MkConfig.Token, JsonUtil.toJsonString(params), 1);
            Integer resultCode = aipResult.getCode();
            if (!resultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkClassServiceImpl:activateCodeAuth error,code={}.message={}", (Object)resultCode, (Object)aipResult.getMessage());
                JSONObject resultObj = JSONObject.parseObject(aipResult.getMessage());
                if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    jsonResult.setFailBusinessError("\u8f6f\u4ef6\u7ed1\u5b9a\u9274\u6743\u5f02\u5e38\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                } else {
                    jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
            } else {
                jsonResult.setSuccess(aipResult.getData());
            }
        }
        catch (Exception e) {
            LOGGER.error("MkDongleServiceImpl:activateCodeAuth Error, massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailSystemError("\u8f6f\u4ef6\u7ed1\u5b9a\u9274\u6743\u5f02\u5e38\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
        }
        return jsonResult;
    }

    @Override
    public JsonResult<Boolean> bindActivateCode(String mchineId, String schoolId, String schoolName, String proCode) {
        JsonResult<Boolean> jsonResult = new JsonResult<Boolean>();
        try {
            HashMap<String, String> params = Maps.newHashMap();
            HashMap<String, String> contentParams = Maps.newHashMap();
            String randomKey = UUID.randomUUID().toString().substring(0, 16);
            byte[] authKey = RSAUtil.encryptByPublicKey(randomKey, "MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAIfwvE/OBhduAdTTcMFqP1BPQNDeo/jaVa7mRq64s8grSEknhFnARm76wO5Whlv4Wl+aSTnMOqoxwsC+JJPEaiECAwEAAQ==");
            String authKeyStr = Base64.encodeBase64String(authKey);
            contentParams.put("deviceCode", mchineId);
            contentParams.put("productCode", proCode);
            contentParams.put("schoolId", schoolId);
            contentParams.put("schoolName", schoolName);
            contentParams.put("deviceName", MkConfig.computerName);
            String contentStr = AESUtil.aesEncrypt(JsonUtil.toJsonString(contentParams), randomKey);
            params.put("content", contentStr);
            params.put("key", authKeyStr);
            JsonResult<String> aipResult = MkConfig.ApiRequestUtil.PostForm("/jk/auth/authcode/bind/school", MkConfig.Token, JsonUtil.toJsonString(params), 1);
            Integer resultCode = aipResult.getCode();
            if (!resultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                LOGGER.error("MkClassServiceImpl:bindActivateCode error,code={}.message={}", (Object)resultCode, (Object)aipResult.getMessage());
                JSONObject resultObj = JSONObject.parseObject(aipResult.getMessage());
                if (!resultObj.get("ErrorCode").equals("QM-1000")) {
                    jsonResult.setFailBusinessError("\u8f6f\u4ef6\u7ed1\u5b9a\u51fa\u73b0\u5f02\u5e38\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u7ed1\u5b9a\uff1b\u82e5\u4ecd\u65e0\u6cd5\u7ed1\u5b9a\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
                } else {
                    jsonResult.setFailBusinessError(resultObj.get("ErrorMessage").toString());
                }
            } else {
                jsonResult.setSuccess(true);
                MkConfig.IsAuthBindState = true;
                MkConfig.AuthBindSchoolName = schoolName;
            }
        }
        catch (Exception e) {
            LOGGER.error("MkDongleServiceImpl:bindActivateCode Error, massage={}", (Object)e.getMessage(), (Object)e);
            jsonResult.setFailSystemError("\u8f6f\u4ef6\u7ed1\u5b9a\u51fa\u73b0\u5f02\u5e38\uff0c\u8bf7\u5c1d\u8bd5\u91cd\u65b0\u7ed1\u5b9a\uff1b\u82e5\u4ecd\u65e0\u6cd5\u7ed1\u5b9a\uff0c\u8bf7\u8054\u7cfb\u670d\u52a1\u4eba\u5458\u5904\u7406\u3002");
        }
        return jsonResult;
    }

    @Override
    public boolean checkExpiredAccess(String accessType) {
        boolean state;
        try {
            HashMap<String, String> param = Maps.newHashMap();
            param.put("accessType", accessType);
            JsonResult<String> result = MkConfig.ApiRequestUtil.PostForm("/jk/ems/ems/checkExpiredAccess", MkConfig.Token, JsonUtil.toJsonString(param), 1);
            Integer taskResultCode = result.getCode();
            if (taskResultCode.equals(JsonResponseStatus.SUCCESS.getCode())) {
                boolean resultState = Boolean.parseBoolean(result.getData());
                if ("0".equals(accessType)) {
                    boolean bl = state = resultState && MkConfig.isOverdue && (AuthApplyType.SALES.getType().equals(MkConfig.authApplyFor) || AuthApplyType.LIMIT_DELAY.getType().equals(MkConfig.authApplyFor));
                    if (state) {
                        MkConfig.ClientAuthType = MkConfig.isIsOverdueType.equals("dongle") ? "dongle" : "activationCode";
                    }
                } else {
                    state = resultState && !MkConfig.isOverdue && AuthApplyType.LIMIT_DELAY.getType().equals(MkConfig.authApplyFor);
                }
            } else {
                LOGGER.info("MkLoginServiceImpl::checkExpiredAccess Fail!");
                state = false;
            }
        }
        catch (Exception e) {
            LOGGER.info("MkLoginServiceImpl::checkExpiredAccess Error {}", (Object)e.getMessage());
            state = false;
        }
        MkConfig.expiredAccessState = state;
        return state;
    }
}

