/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.controller.manager;

import com.iflytek.utp.commons.common.JsonResponseStatus;
import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.commons.util.TokenUtil;
import com.iflytek.utp.dao.pojo.LoginData;
import com.iflytek.utp.dao.pojo.LoginParams;
import com.iflytek.utp.dao.pojo.ManagerCenters;
import com.iflytek.utp.service.LoginService;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import org.apache.commons.lang3.StringUtils;
import org.redisson.api.RBucket;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/login"})
public class LoginController {
    private static final Logger log = LoggerFactory.getLogger(LoginController.class);
    @Autowired
    private LoginService loginService;
    @Autowired
    private RedissonClient redissonClient;

    @PostMapping(value={"/checkLogin"})
    public JsonResult<LoginData> login(HttpServletRequest request, @Valid @RequestBody LoginParams loginParams) {
        log.info("check login param = {}", (Object)loginParams);
        RBucket bucket = this.redissonClient.getBucket(request.getSession().getId());
        ManagerCenters managerCenters = this.loginService.login(loginParams, (String)bucket.get());
        LoginData loginData = new LoginData();
        JsonResult<LoginData> result = new JsonResult<LoginData>();
        if (managerCenters != null) {
            bucket.delete();
            String token = TokenUtil.createToken(managerCenters);
            RBucket<String> userToken = this.redissonClient.getBucket(loginParams.getUsername() + "_token");
            userToken.set(token, 20736000000L, TimeUnit.MILLISECONDS);
            loginData.setId(managerCenters.getId());
            loginData.setUsername(loginParams.getUsername());
            loginData.setType(managerCenters.getType());
            loginData.setOrgId(managerCenters.getOrgId());
            loginData.setToken(token);
            result.setSuccess(loginData);
        } else {
            result.setFail(JsonResponseStatus.FAILURE);
        }
        return result;
    }

    @GetMapping(value={"/getServerAddress"})
    public JsonResult<String> getServerAddress() {
        JsonResult<String> result = new JsonResult<String>();
        String address = this.loginService.getServerAddress();
        result.setSuccess(address);
        return result;
    }

    @GetMapping(value={"/getManagerCenter"})
    public JsonResult<ManagerCenters> getManagerCenter(Integer type) {
        JsonResult<ManagerCenters> result = new JsonResult<ManagerCenters>();
        ManagerCenters center = this.loginService.getManagerCenter(type);
        result.setSuccess(center);
        return result;
    }

    @PostMapping(value={"/saveServerAddress"})
    public JsonResult<Boolean> saveServerAddress(@RequestBody ManagerCenters center) {
        JsonResult<Boolean> result = new JsonResult<Boolean>();
        if (StringUtils.isNotBlank(center.getAddress()) && this.loginService.saveServerAddress(center.getAddress(), center.getAreaCode())) {
            result.setSuccess(true);
            return result;
        }
        result.setFail(JsonResponseStatus.FAILURE);
        return result;
    }

    @GetMapping(value={"/getImageCode"})
    public JsonResult<String> createCode(HttpServletRequest request, HttpServletResponse response) throws IOException {
        JsonResult<String> result = new JsonResult<String>();
        String imageCode = this.loginService.getImageCodeFromUTM(request.getSession().getId());
        result.setSuccess(imageCode);
        return result;
    }
}

