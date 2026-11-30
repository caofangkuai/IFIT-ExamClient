/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import com.iflytek.utp.commons.common.Constants;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.sqlite.util.OSInfo;

public class SqlliteLibraryLoadHelper {
    private static final Logger LOGGER = LoggerFactory.getLogger(SqlliteLibraryLoadHelper.class);

    public static void init() {
        String basePath = SqlliteLibraryLoadHelper.getBasePath();
        String osPath = OSInfo.getNativeLibFolderPathForCurrentOS();
        String sqliteNativeLibraryName = "";
        if (osPath.toLowerCase().startsWith("linux")) {
            sqliteNativeLibraryName = "libsqlitejdbc.so";
        } else if (osPath.toLowerCase().startsWith("window")) {
            sqliteNativeLibraryName = "sqlitejdbc.dll";
        } else {
            throw new RuntimeException("\u672a\u77e5\u7684\u64cd\u4f5c\u7cfb\u7edf[" + osPath + "]\uff0c\u8bf7\u68c0\u67e5");
        }
        String sqliteNativeLibraryPath = String.format("/%s/Sqlite", basePath);
        sqliteNativeLibraryPath = SqlliteLibraryLoadHelper.formatUnixPath(sqliteNativeLibraryPath);
        String totalPath = sqliteNativeLibraryPath + "/" + sqliteNativeLibraryName;
        File file = new File(totalPath);
        if (!file.exists() || !file.isFile()) {
            throw new RuntimeException("\u8bf7\u68c0\u67e5sqllite\u7684library\u662f\u5426\u5b58\u5728\uff0c[" + totalPath + "]");
        }
        System.setProperty("org.sqlite.lib.path", sqliteNativeLibraryPath);
        System.setProperty("org.sqlite.lib.name", sqliteNativeLibraryName);
        LOGGER.info("The sqlite library file path currently loaded by the system is [{}]", (Object)totalPath);
    }

    private static String getBasePath() {
        return SqlliteLibraryLoadHelper.getClassPath();
    }

    private static String getClassPath() {
        String path = Constants.ResourceContants.TOOLS_PATH;
        try {
            path = URLDecoder.decode(path, "UTF-8");
            return SqlliteLibraryLoadHelper.appendSeparation(path);
        }
        catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

    private static String appendSeparation(String path) {
        if (path == null) {
            return null;
        }
        if (!(path = path.replace("\\", "/")).endsWith("/")) {
            path = path + "/";
        }
        return path;
    }

    private static String formatUnixPath(String filePath) {
        if (filePath == null) {
            return filePath;
        }
        filePath = filePath.replace("\\", "/");
        filePath = filePath.replaceAll("\\/+", "/");
        return filePath;
    }
}

