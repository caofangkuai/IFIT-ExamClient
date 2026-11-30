/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.dao.LoginDao;
import com.iflytek.utp.dao.pojo.LoginParams;
import com.iflytek.utp.dao.pojo.ManagerCenters;
import com.iflytek.utp.service.LoginService;
import com.iflytek.utp.service.UtmWebService;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.apache.commons.collections4.CollectionUtils;
import org.redisson.api.RBucket;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoginServiceImpl
implements LoginService {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoginServiceImpl.class);
    @Autowired
    private LoginDao loginDao;
    @Autowired
    private RedissonClient redissonClient;
    @Autowired
    private UtmWebService utmWebService;

    @Override
    public ManagerCenters login(LoginParams loginParams, String codeKey) {
        ManagerCenters managerCenters = new ManagerCenters();
        if (Constants.LoginType.OFFLINE.equals(loginParams.getType())) {
            List<ManagerCenters> managerCentersList = this.loginDao.offlineLogin(loginParams);
            if (CollectionUtils.isEmpty(managerCentersList)) {
                throw new BusinessError("\u672a\u627e\u5230\u672c\u5730\u7ba1\u7406\u8bb0\u5f55\uff01");
            }
            managerCenters = managerCentersList.stream().filter(m -> m.getUserName().equals(loginParams.getUsername()) && m.getPassword().equalsIgnoreCase(loginParams.getPassword())).findFirst().orElseThrow(() -> new BusinessError("\u7528\u6237\u540d\u6216\u5bc6\u7801\u9519\u8bef"));
        } else {
            JSONObject result = this.utmWebService.LoginInUtm(loginParams.getUsername(), loginParams.getPassword(), loginParams.getValidCode(), codeKey);
            RBucket<String> utmToken = this.redissonClient.getBucket("utm-login-token");
            utmToken.set(result.getString("token"), Constants.UtmValue.UTM_LOGIN_TOKEN_EXPIRE_TIME_, TimeUnit.MILLISECONDS);
            managerCenters.setUserName(loginParams.getUsername());
            managerCenters.setType(Constants.LoginType.ONLINE);
            managerCenters.setVenueCode(result.getString("orgCode"));
            managerCenters.setOrgId(result.getString("orgId"));
            this.loginDao.updateUser(loginParams, result.getString("orgCode"));
            BeanUtils.copyProperties(loginParams, managerCenters);
        }
        return managerCenters;
    }

    @Override
    public ManagerCenters getManagerCenter(Integer type) {
        String path = PackagePathUtil.getExamInfoPath();
        List<ManagerCenters> managerCentersList = this.loginDao.getCenterByType(path, type);
        if (!CollectionUtils.isEmpty(managerCentersList)) {
            return managerCentersList.get(0);
        }
        return null;
    }

    @Override
    public String getServerAddress() {
        String path = PackagePathUtil.getExamInfoPath();
        List<ManagerCenters> managerCentersList = this.loginDao.getCenterByType(path, 0);
        String address = "";
        if (!CollectionUtils.isEmpty(managerCentersList)) {
            address = managerCentersList.get(0).getAddress();
        }
        return address;
    }

    @Override
    public boolean saveServerAddress(String address, String areaCode) {
        return this.loginDao.updateSerAddress(PackagePathUtil.getExamInfoPath(), address, areaCode);
    }

    @Override
    public String getImageCodeFromUTM(String sessionId) {
        return this.utmWebService.getImageCode(sessionId);
    }
}

