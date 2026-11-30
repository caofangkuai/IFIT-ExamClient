/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service.impl;

import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.dao.ConfigDao;
import com.iflytek.utp.service.BackUpService;
import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.redisson.api.RBucket;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class BackUpServiceImpl
implements BackUpService {
    private static final Logger log = LoggerFactory.getLogger(BackUpServiceImpl.class);
    @Autowired
    private RedissonClient redissonClient;
    @Autowired
    private ConfigDao configDao;
    @Value(value="${task.password}")
    private String taskPassword;

    @Override
    public void backUpExamData() {
        File[] srcListFiles;
        RBucket backupRBucket = this.redissonClient.getBucket("backupPath");
        if (backupRBucket == null || StringUtils.isBlank((CharSequence)backupRBucket.get())) {
            return;
        }
        String backUpPath = (String)backupRBucket.get();
        String examDataPath = Constants.ResourceContants.RESOURCES_ROOT;
        log.info("\u5907\u4efd\u6e90\u6587\u4ef6\u8def\u5f84 src = {}, \u5907\u4efd\u76ee\u6807\u6587\u4ef6\u8def\u5f84 dest = {}", (Object)examDataPath, (Object)backUpPath);
        File examDataFileDir = new File(examDataPath);
        File backUpFileDir = new File(backUpPath);
        if (!examDataFileDir.exists()) {
            log.error("\u5907\u4efd\u6587\u4ef6\u5939ExamData\u4e0d\u5b58\u5728, examDataPath = {}", (Object)examDataPath);
            return;
        }
        if (!backUpFileDir.exists()) {
            backUpFileDir.mkdirs();
        }
        if ((srcListFiles = examDataFileDir.listFiles()) == null || srcListFiles.length == 0) {
            return;
        }
        this.copyFiles(examDataFileDir, backUpPath);
    }

    private void copyFiles(File srcFileDir, String destDir) {
        File[] srcListFiles;
        for (File childFile : srcListFiles = srcFileDir.listFiles()) {
            File targetFile;
            String targetPath;
            if (childFile.isDirectory()) {
                targetPath = destDir + File.separator + childFile.getName();
                targetFile = new File(targetPath);
                if (!targetFile.exists()) {
                    targetFile.mkdirs();
                }
                this.copyFiles(childFile, targetPath);
                continue;
            }
            targetPath = destDir + File.separator + childFile.getName();
            targetFile = new File(targetPath);
            if (!targetFile.exists()) {
                try {
                    FileUtils.copyFile(childFile, targetFile);
                }
                catch (IOException e) {
                    log.error("\u590d\u5236\u6587\u4ef6\u5931\u8d25, srcPath = {}, destPath = {}", (Object)childFile.getPath(), (Object)targetFile.getPath());
                }
                continue;
            }
            long srcLastModified = childFile.lastModified();
            long targetLastModified = targetFile.lastModified();
            long srcLength = childFile.length();
            long targetLength = targetFile.length();
            if (srcLastModified == targetLastModified && srcLength == targetLength) continue;
            targetFile.delete();
            try {
                FileUtils.copyFile(childFile, targetFile);
            }
            catch (IOException e) {
                log.error("\u590d\u5236\u6587\u4ef6\u5931\u8d25, srcPath = {}, destPath = {}", (Object)childFile.getPath(), (Object)targetFile.getPath());
            }
        }
    }

    @Override
    public void readPathToRedis(String taskId) {
        try {
            if (StringUtils.isBlank(taskId)) {
                log.error("read backup path to redis, taskId is blank");
                return;
            }
            String backupPath = this.configDao.getConfigByKey(this.taskPassword, PackagePathUtil.getTaskPath(taskId), "BackupPath");
            if (StringUtils.isBlank(backupPath)) {
                log.error("\u6570\u636e\u5e93\u4e2d\u914d\u7f6e\u7684\u5907\u4efd\u8def\u5f84\u4e3a\u7a7a, taskId = {}", (Object)taskId);
                return;
            }
            RBucket<String> backup = this.redissonClient.getBucket("backupPath");
            backup.set(backupPath);
        }
        catch (Exception e) {
            log.error("\u8bbe\u7f6e\u5907\u4efd\u8def\u5f84\u5230redis\u5931\u8d25", e);
        }
    }
}

