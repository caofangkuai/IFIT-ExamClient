/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service;

import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.kernel.KernelUtil;
import com.iflytek.utp.dao.ConfigDao;
import com.iflytek.utp.dao.ExamInfoDao;
import com.iflytek.utp.dao.ExamineeDao;
import com.iflytek.utp.dao.pojo.ExamInfoTask;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Map;
import org.apache.commons.collections4.MapUtils;
import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

@Component
public class ResourcesImporter {
    private static final Logger LOGGER = LoggerFactory.getLogger(ResourcesImporter.class);
    @Autowired
    private ExamInfoDao examInfoDao;
    @Autowired
    private ConfigDao configDao;
    @Autowired
    private ExamineeDao examineeDao;
    @Value(value="${oec.password:dssxbwjls6b6s6h}")
    private String oecPassword;
    @Value(value="${task.password:9290c9fe-3059-4651-a831-ae031801d523}")
    private String taskPassword;

    public void importTask(MultipartFile file) {
        File tempFile = com.iflytek.utp.commons.util.FileUtils.createDirsAndFile(Constants.ResourceContants.RESOURCE_TASKTEMP, file.getOriginalFilename().split("\\.")[0]);
        try {
            file.transferTo(tempFile);
            if (!file.getOriginalFilename().endsWith("oec")) {
                throw new BusinessError("\u4efb\u52a1\u7c7b\u578b\u6709\u8bef\uff01");
            }
            this.importTaskOec(tempFile);
        }
        catch (Exception ex) {
            LOGGER.error(ex.getMessage(), ex);
            throw new BusinessError(ex.getMessage());
        }
    }

    public void importPaper(MultipartFile file, String taskId) {
        block5: {
            ExamInfoTask task = this.examInfoDao.getTaskByTaskId(taskId);
            if (task != null) {
                try {
                    String tempDir = Constants.ResourceContants.RESOURCES_TEMP;
                    String paperPath = Constants.ResourceContants.RESOURCE_KDXF + File.separator + task.getTaskId() + File.separator + "Papers";
                    if (!new File(paperPath).exists()) {
                        new File(paperPath).mkdirs();
                    }
                    File tempFile = com.iflytek.utp.commons.util.FileUtils.createDirsAndFile(tempDir, file.getOriginalFilename());
                    file.transferTo(tempFile);
                    KernelUtil.decryptBlob(tempFile.getAbsolutePath(), paperPath, this.taskPassword, "", false, true);
                    com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(tempDir);
                    if (!this.examInfoDao.updatePaperStatus(task.getTaskId(), file.getOriginalFilename().substring(0, file.getOriginalFilename().indexOf(".")), true)) {
                        throw new BusinessError("\u66f4\u65b0\u8bd5\u5377\u72b6\u6001\u5931\u8d25");
                    }
                    break block5;
                }
                catch (IOException e) {
                    LOGGER.error(e.getMessage(), e);
                    throw new BusinessError("\u5bfc\u5165\u8bd5\u5377\u5931\u8d25");
                }
            }
            throw new BusinessError("\u4efb\u52a1Id\u4e0d\u5b58\u5728");
        }
    }

    private void importTaskOec(File file) {
        String tempDir = Constants.ResourceContants.RESOURCES_TEMP + File.separator + file.getName();
        String destDir = Constants.ResourceContants.RESOURCE_KDXF;
        try {
            KernelUtil.decryptBlob(file.getAbsolutePath(), tempDir, this.oecPassword, "", false, true);
            ExamInfoTask examInfoTask = this.parseTaskInfo(tempDir);
            ExamInfoTask task = this.examInfoDao.getTask(examInfoTask.getTaskId());
            if (task != null) {
                throw new BusinessError("\u672c\u5730\u5df2\u5b58\u5728\u8be5\u4efb\u52a1\uff01");
            }
            destDir = destDir + File.separator + examInfoTask.getTaskId();
            FileUtils.copyDirectory(new File(tempDir), new File(destDir));
            this.examInfoDao.insertTask(examInfoTask);
        }
        catch (IOException e) {
            LOGGER.error(e.getMessage(), e);
            FileUtils.deleteQuietly(new File(destDir));
            throw new BusinessError("\u5bfc\u5165\u4efb\u52a1\u5931\u8d25");
        }
        finally {
            FileUtils.deleteQuietly(new File(tempDir));
            com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(file);
        }
    }

    private ExamInfoTask parseTaskInfo(String tempDir) {
        ExamInfoTask examInfoTask = new ExamInfoTask();
        File task = Paths.get(tempDir, "Task.db3").toFile();
        if (task.exists() && task.isFile()) {
            Map<String, Object> configs = this.configDao.getAllConfig(this.taskPassword, task.getAbsolutePath());
            examInfoTask.setPlanId(MapUtils.getString(configs, "PlanID"));
            examInfoTask.setPlanName(MapUtils.getString(configs, "PlanName"));
            examInfoTask.setTaskName(MapUtils.getString(configs, "TaskName"));
            examInfoTask.setPassword(MapUtils.getString(configs, "Password"));
            examInfoTask.setTaskId(MapUtils.getString(configs, "TaskID"));
            examInfoTask.setVenueCode(MapUtils.getString(configs, "VenueCode"));
            examInfoTask.setVenueName(MapUtils.getString(configs, "VenueName"));
            examInfoTask.setExamRoomName(MapUtils.getString(configs, "ExamRoomName"));
            examInfoTask.setBeginDate(MapUtils.getString(configs, "BeginDate"));
            examInfoTask.setEndDate(MapUtils.getString(configs, "EndDate"));
            examInfoTask.setExamRoomName(MapUtils.getString(configs, "ExamRoomName"));
            examInfoTask.setExamMachineCount(MapUtils.getInteger(configs, "MaxSeatNum"));
            examInfoTask.setExamineeCount(this.examineeDao.getImportExamineeCount(task.getAbsolutePath()));
            examInfoTask.setStatus(Constants.TaskStatus.DEFAULT);
            examInfoTask.setType(0);
            examInfoTask.setPaperStatus(Constants.PaperType.UN_IMPORT);
            return examInfoTask;
        }
        throw new BusinessError("\u4efb\u52a1\u5305\u635f\u574f\uff01");
    }
}

