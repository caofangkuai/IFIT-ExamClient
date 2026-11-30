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
            log.error("上传考生答卷包异常", e);
        }
    }

    @PostConstruct
    private void synchronizeAnswerProgress() {
        try {
            this.monitorService.syncAnswerProgress();
        }
        catch (Exception e) {
            log.error("同步答题进度异常", e);
        }
    }

    @Scheduled(fixedDelay=1800000L)
    private void synchronizeOssTokenProgress() {
    }
}

