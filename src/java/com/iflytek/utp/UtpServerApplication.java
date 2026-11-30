/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableAspectJAutoProxy(proxyTargetClass=true, exposeProxy=true)
@EnableScheduling
public class UtpServerApplication {
    public static void main(String[] args) {
        System.setProperty("current.time", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
        SpringApplication.run(UtpServerApplication.class, args);
    }
}

