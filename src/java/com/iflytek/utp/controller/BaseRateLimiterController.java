/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.controller;

import com.iflytek.utp.service.base.RateLimiterService;
import org.springframework.beans.factory.annotation.Autowired;

public abstract class BaseRateLimiterController {
    @Autowired
    private RateLimiterService rateLimiterService;

    public void authRateLimiterToken() throws Exception {
        this.rateLimiterService.authRateLimiterToken();
    }
}

