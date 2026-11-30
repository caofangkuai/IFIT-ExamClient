/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.google.common.collect.Maps;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.HttpUtil;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.dao.LoginDao;
import com.iflytek.utp.dao.dto.UtmPlanTaskDto;
import com.iflytek.utp.dao.pojo.ManagerCenters;
import com.iflytek.utp.dao.pojo.UtmLoginParams;
import com.iflytek.utp.service.UtmWebService;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.apache.commons.collections4.CollectionUtils;
import org.redisson.api.RBucket;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UtmWebServiceImpl
implements UtmWebService {
    private static final Logger LOGGER = LoggerFactory.getLogger(UtmWebServiceImpl.class);
    @Autowired
    private RedissonClient redissonClient;
    @Autowired
    private LoginDao loginDao;

    @Override
    public String getImageCode(String sessionId) {
        ManagerCenters center = this.getUtmManagerCenter();
        JSONObject jsonData = this.doPostJson(center.getAddress() + "/user/verificationCode", "");
        String codeKey = jsonData.getString("codeKey");
        String base64Str = jsonData.getString("base64Str");
        RBucket<String> bucket = this.redissonClient.getBucket(sessionId);
        bucket.set(codeKey, 5L, TimeUnit.MINUTES);
        return base64Str;
    }

    @Override
    public JSONObject LoginInUtm(String username, String password, String validCode, String codeKey) {
        UtmLoginParams utmLoginParams = new UtmLoginParams();
        utmLoginParams.setUserName(username);
        utmLoginParams.setPassword(password);
        utmLoginParams.setVerifyCode(validCode);
        utmLoginParams.setCodeKey(codeKey);
        utmLoginParams.setClientType("1");
        ManagerCenters center = this.getUtmManagerCenter();
        utmLoginParams.setOrgGroup(center.getAreaCode());
        JSONObject jsonData = this.doPostJson(center.getAddress() + "/user/login", JSON.toJSONString(utmLoginParams));
        return jsonData;
    }

    @Override
    public List<UtmPlanTaskDto> getPlanTaskList(String orgId) {
        HashMap<String, String> params = Maps.newHashMap();
        params.put("orgId", orgId);
        HashMap<String, Object> headers = Maps.newHashMap();
        RBucket utmToken = this.redissonClient.getBucket("utm-login-token");
        headers.put("token", utmToken.get());
        ManagerCenters center = this.getUtmManagerCenter();
        JSONObject jsonData = this.doPostJson(center.getAddress() + "/task/lists", JSON.toJSONString(params), headers);
        String dataListStr = jsonData.getString("list");
        List<UtmPlanTaskDto> taskList = JSON.parseArray(dataListStr, UtmPlanTaskDto.class);
        return taskList;
    }

    @Override
    public void downloadPlanTask(String taskId, String fileName) throws IOException {
        HashMap<String, String> params = Maps.newHashMap();
        params.put("ids", taskId);
        HashMap<String, Object> headers = Maps.newHashMap();
        RBucket utmToken = this.redissonClient.getBucket("utm-login-token");
        headers.put("token", utmToken.get());
        ManagerCenters center = this.getUtmManagerCenter();
        String url = center.getAddress() + "/task/downloadGet" + "?id=" + taskId;
        this.getDownloadFile(url, headers, fileName);
    }

    private ManagerCenters getUtmManagerCenter() {
        List<ManagerCenters> managerCentersList = this.loginDao.getCenterByType(PackagePathUtil.getExamInfoPath(), 0);
        if (CollectionUtils.isEmpty(managerCentersList)) {
            throw new BusinessError("\u8bf7\u914d\u7f6e\u7ba1\u7406\u4e2d\u5fc3\u5730\u5740\uff01");
        }
        String address = managerCentersList.get(0).getAddress();
        if (StringUtils.isEmpty(address)) {
            throw new BusinessError("\u672a\u914d\u7f6e\u5728\u7ebf\u767b\u5f55\u5730\u5740\uff01");
        }
        return managerCentersList.get(0);
    }

    private void getDownloadFile(String url, Map<String, Object> headers, String fileName) throws IOException {
        HttpUtil.httpGetFile(url, headers, fileName);
    }

    private JSONObject doPostJson(String url, String jsonStr) {
        String message = HttpUtil.doPostJson(url, jsonStr);
        JSONObject jsonObject = JSON.parseObject(message);
        if ("1000".equals(jsonObject.getString("code"))) {
            return jsonObject.getJSONObject("data");
        }
        LOGGER.error("\u5f02\u5e38\u4fe1\u606fcode{}\uff1a{}", (Object)jsonObject.getString("code"), (Object)jsonObject.getString("message"));
        throw new BusinessError(jsonObject.getString("message"));
    }

    private JSONObject doPostJson(String url, String jsonStr, Map<String, Object> headers) {
        String message = HttpUtil.doPostJson(url, jsonStr, headers);
        JSONObject jsonObject = JSON.parseObject(message);
        if ("1000".equals(jsonObject.getString("code"))) {
            return jsonObject.getJSONObject("data");
        }
        LOGGER.error("\u5f02\u5e38\u4fe1\u606fcode{}\uff1a{}", (Object)jsonObject.getString("code"), (Object)jsonObject.getString("message"));
        throw new BusinessError(jsonObject.getString("message"));
    }

    private <T> T doPostJson(String url, String jsonStr, Map<String, Object> headers, Class<T> tClass) {
        String message = HttpUtil.doPostJson(url, jsonStr, headers);
        JSONObject jsonObject = JSON.parseObject(message);
        if ("1000".equals(jsonObject.getString("code"))) {
            String dataStr = jsonObject.getString("data");
            return JSON.parseObject(dataStr, tClass);
        }
        LOGGER.error("\u5f02\u5e38\u4fe1\u606fcode{}\uff1a{}", (Object)jsonObject.getString("code"), (Object)jsonObject.getString("message"));
        throw new BusinessError(jsonObject.getString("message"));
    }
}

