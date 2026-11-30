/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.config;

import cn.hutool.core.io.FileUtil;
import java.io.File;
import javax.servlet.MultipartConfigElement;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.MultipartConfigFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MultipartConfig {
    @Value(value="${spring.servlet.multipart.location}")
    private String tmpLocation;

    @Bean
    public MultipartConfigElement multipartConfigElement() {
        MultipartConfigFactory factory = new MultipartConfigFactory();
        String tmpDir = String.format("%s%s", FileUtil.getWebRoot().getPath(), this.tmpLocation);
        File file = new File(tmpDir);
        if (!file.exists()) {
            file.mkdirs();
        }
        factory.setLocation(tmpDir);
        return factory.createMultipartConfig();
    }
}

