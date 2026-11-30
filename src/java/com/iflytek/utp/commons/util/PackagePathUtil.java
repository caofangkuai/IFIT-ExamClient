/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.StringUtils;
import java.io.File;
import java.nio.file.Paths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PackagePathUtil {
    private static final Logger LOGGER = LoggerFactory.getLogger(PackagePathUtil.class);

    public static String getExamInfoPath() {
        File file = Paths.get(Constants.ResourceContants.RESOURCES_ROOT, "ExamInfo.db3").toFile();
        if (file.exists() && file.isFile()) {
            return file.getAbsolutePath();
        }
        throw new BusinessError("\u672a\u627e\u5230ExamInfo.db3\u6587\u4ef6");
    }

    public static String getPaperListPath() {
        File file = Paths.get(Constants.ResourceContants.RESOURCE_PAPERLIST, "PaperList.db3").toFile();
        if (file.exists() && file.isFile()) {
            return file.getAbsolutePath();
        }
        throw new BusinessError("\u672a\u627e\u5230PaperLit.db3\u6587\u4ef6");
    }

    public static String getTaskPath(String taskId) {
        File file;
        if (StringUtils.isNotEmpty(taskId) && (file = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, taskId, "Task.db3").toFile()).exists() && file.isFile()) {
            return file.getAbsolutePath();
        }
        throw new BusinessError("\u672a\u627e\u5230Task.db3\u6587\u4ef6");
    }

    public static String getResourcePath(String taskId) {
        File file;
        if (StringUtils.isNotEmpty(taskId) && (file = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, taskId, "Papers", "Resource.db3").toFile()).exists() && file.isFile()) {
            return file.getAbsolutePath();
        }
        throw new BusinessError("\u672a\u627e\u5230Resource.db3\u6587\u4ef6");
    }

    public static String getReportPath(String taskId) {
        File file;
        if (StringUtils.isNotEmpty(taskId) && (file = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, taskId, "Report.db3").toFile()).exists() && file.isFile()) {
            return file.getAbsolutePath();
        }
        throw new BusinessError("Report.db3\u6587\u4ef6");
    }

    public static String getClientsPath() {
        if (Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
            if (Paths.get(System.getenv("APPDATA"), "utp", "local.db3").toFile().exists()) {
                return Paths.get(System.getenv("APPDATA"), "utp", "local.db3").toString();
            }
        } else if (Paths.get(System.getenv("HOME"), ".ustp", "local.db3").toFile().exists()) {
            return Paths.get(System.getenv("HOME"), ".ustp", "local.db3").toString();
        }
        throw new BusinessError("\u672a\u627e\u5230local.db3\u6587\u4ef6");
    }
}

