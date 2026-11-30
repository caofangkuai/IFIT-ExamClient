/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service.base.impl;

import com.google.common.util.concurrent.RateLimiter;
import com.iflytek.utp.commons.exception.RateLimitException;
import com.iflytek.utp.service.base.RateLimiterService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class RateLimiterServiceImpl
implements RateLimiterService {
    private static final Logger LOGGER = LoggerFactory.getLogger(RateLimiterServiceImpl.class);
    private static RateLimiter limiter;

    @Value(value="${interceptor.ratelimit:5.0}")
    public void setRateLimit(double rateLimit) {
        limiter = RateLimiter.create(rateLimit);
        LOGGER.info("\u8bbe\u7f6e\u9650\u6d41\u53c2\u6570: {}", (Object)rateLimit);
    }

    @Override
    public void authRateLimiterToken() throws Exception {
        if (!limiter.tryAcquire()) {
            throw new RateLimitException("\u83b7\u53d6\u4ee4\u724c\u5931\u8d25");
        }
    }
}

