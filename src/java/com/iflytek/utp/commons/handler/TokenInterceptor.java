/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.handler;

import com.alibaba.fastjson.JSONObject;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.commons.util.TokenUtil;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.redisson.api.RBucket;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class TokenInterceptor
implements HandlerInterceptor {
    private static final Logger LOGGER = LoggerFactory.getLogger(TokenInterceptor.class);
    @Autowired
    private RedissonClient redissonClient;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if (request.getMethod().equals("OPTIONS")) {
            response.setStatus(200);
            return true;
        }
        response.setCharacterEncoding("utf-8");
        String token = request.getHeader("token");
        if (StringUtils.isNotBlank(token)) {
            String userName = TokenUtil.getUserName(token);
            RBucket bucket = this.redissonClient.getBucket(userName + "_token");
            boolean isTokenEqu = token.equals(bucket.get());
            if (isTokenEqu) {
                return true;
            }
            LOGGER.info("request token: " + token);
            LOGGER.info("redis token: " + bucket.get());
        }
        response.setContentType("application/json; charset=utf-8");
        try {
            JSONObject json = new JSONObject();
            json.put("msg", (Object)"token verify fail");
            json.put("code", (Object)400);
            response.getWriter().append(json.toString());
            LOGGER.warn("token\u5931\u6548!");
        }
        catch (Exception e) {
            return false;
        }
        return false;
    }
}

