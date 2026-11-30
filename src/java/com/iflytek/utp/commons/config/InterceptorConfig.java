/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.config;

import com.iflytek.utp.commons.config.RateLimiterInterceptorConfig;
import com.iflytek.utp.commons.handler.TraceIdInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class InterceptorConfig
implements WebMvcConfigurer {
    @Autowired
    private RateLimiterInterceptorConfig rateLimiterInterceptor;
    @Autowired
    private TraceIdInterceptor traceIdInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(this.traceIdInterceptor).addPathPatterns("/**").excludePathPatterns("/static/**", "/css/**", "/js/**", "/images/**", "/favicon.ico").order(0);
        InterceptorRegistration rateLimiter = registry.addInterceptor(this.rateLimiterInterceptor);
        rateLimiter.addPathPatterns("/examinee/uploadAnswer", "/mktask/downloadPaper", "/client/downloadModule", "/examinee/uploadResumeAnswer");
    }
}

