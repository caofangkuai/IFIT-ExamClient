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
        log.info("备份源文件路径 src = {}, 备份目标文件路径 dest = {}", (Object)examDataPath, (Object)backUpPath);
        File examDataFileDir = new File(examDataPath);
        File backUpFileDir = new File(backUpPath);
        if (!examDataFileDir.exists()) {
            log.error("备份文件夹ExamData不存在, examDataPath = {}", (Object)examDataPath);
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
                    log.error("复制文件失败, srcPath = {}, destPath = {}", (Object)childFile.getPath(), (Object)targetFile.getPath());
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
                log.error("复制文件失败, srcPath = {}, destPath = {}", (Object)childFile.getPath(), (Object)targetFile.getPath());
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
                log.error("数据库中配置的备份路径为空, taskId = {}", (Object)taskId);
                return;
            }
            RBucket<String> backup = this.redissonClient.getBucket("backupPath");
            backup.set(backupPath);
        }
        catch (Exception e) {
            log.error("设置备份路径到redis失败", e);
        }
    }
}

