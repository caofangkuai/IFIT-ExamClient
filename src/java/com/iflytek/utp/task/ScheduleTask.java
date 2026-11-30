/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.task;

import com.iflytek.utp.commons.config.MkConfig;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.service.MkTaskService;
import com.iflytek.utp.service.MonitorService;
import javax.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.scheduling.annotation.Scheduled;

@Lazy(value=false)
@Configuration
public class ScheduleTask {
    private static final Logger log = LoggerFactory.getLogger(ScheduleTask.class);
    @Autowired
    private MonitorService monitorService;
    @Autowired
    private MkTaskService mkTaskService;

    @Scheduled(fixedDelay=10000L)
    private void synchronizeUploadStuOefProgress() {
        try {
            if (!StringUtils.isNullOrEmpty(MkConfig.Token).booleanValue()) {
                this.mkTaskService.synUploadStuOef();
            }
        }
        catch (Exception e) {
            log.error("\u4e0a\u4f20\u8003\u751f\u7b54\u5377\u5305\u5f02\u5e38", e);
        }
    }

    @PostConstruct
    private void synchronizeAnswerProgress() {
        try {
            this.monitorService.syncAnswerProgress();
        }
        catch (Exception e) {
            log.error("\u540c\u6b65\u7b54\u9898\u8fdb\u5ea6\u5f02\u5e38", e);
        }
    }

    @Scheduled(fixedDelay=1800000L)
    private void synchronizeOssTokenProgress() {
    }
}

