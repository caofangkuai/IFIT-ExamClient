/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CodingErrorAction;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.zip.ZipInputStream;
import net.lingala.zip4j.core.ZipFile;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.model.ZipParameters;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Zip4jUtils {
    private static final Logger log = LoggerFactory.getLogger(Zip4jUtils.class);

    public static boolean compress(String destFileName, String passwd, File ... files) {
        ZipParameters parameters = new ZipParameters();
        parameters.setCompressionMethod(8);
        parameters.setCompressionLevel(5);
        if (!StringUtils.isEmpty(passwd)) {
            parameters.setEncryptFiles(true);
            parameters.setEncryptionMethod(0);
            parameters.setPassword(passwd.toCharArray());
        }
        try {
            ZipFile zipFile = new ZipFile(destFileName);
            for (File file : files) {
                if (file.isFile()) {
                    zipFile.addFile(file, parameters);
                    continue;
                }
                if (!file.isDirectory()) continue;
                zipFile.addFolder(file, parameters);
            }
            return true;
        }
        catch (ZipException e) {
            log.error(destFileName + "文件压缩失败", e);
            return false;
        }
    }

    public static boolean compress(String destFileName, String passwd, String ... filePaths) {
        int size = filePaths.length;
        File[] files = new File[size];
        for (int i = 0; i < size; ++i) {
            files[i] = new File(filePaths[i]);
        }
        return Zip4jUtils.compress(destFileName, passwd, files);
    }

    public static void zip(String src, String dest, boolean isCreateDir, String passwd) {
        File srcFile = new File(src);
        dest = Zip4jUtils.buildDestinationZipFilePath(srcFile, dest);
        ZipParameters parameters = new ZipParameters();
        parameters.setCompressionMethod(8);
        parameters.setCompressionLevel(5);
        if (!StringUtils.isEmpty(passwd)) {
            parameters.setEncryptFiles(true);
            parameters.setEncryptionMethod(0);
            parameters.setPassword(passwd.toCharArray());
        }
        try {
            ZipFile zipFile = new ZipFile(dest);
            if (srcFile.isDirectory()) {
                if (!isCreateDir) {
                    File[] subFiles = srcFile.listFiles();
                    ArrayList temp = new ArrayList();
                    Collections.addAll(temp, subFiles);
                    zipFile.addFiles(temp, parameters);
                }
                zipFile.addFolder(srcFile, parameters);
            } else {
                zipFile.addFile(srcFile, parameters);
            }
        }
        catch (ZipException e) {
            e.printStackTrace();
        }
    }

    private static String buildDestinationZipFilePath(File srcFile, String destParam) {
        if (StringUtils.isEmpty(destParam)) {
            if (srcFile.isDirectory()) {
                destParam = srcFile.getParent() + File.separator + srcFile.getName() + ".zip";
            } else {
                String fileName = srcFile.getName().substring(0, srcFile.getName().lastIndexOf("."));
                destParam = srcFile.getParent() + File.separator + fileName + ".zip";
            }
        } else {
            Zip4jUtils.createDestDirectoryIfNecessary(destParam);
            if (destParam.endsWith(File.separator)) {
                String fileName = srcFile.isDirectory() ? srcFile.getName() : srcFile.getName().substring(0, srcFile.getName().lastIndexOf("."));
                destParam = destParam + fileName + ".zip";
            }
        }
        return destParam;
    }

    private static void createDestDirectoryIfNecessary(String destParam) {
        File destDir = destParam.endsWith(File.separator) ? new File(destParam) : new File(destParam.substring(0, destParam.lastIndexOf(File.separator)));
        if (!destDir.exists()) {
            destDir.mkdirs();
        }
    }

    public static File[] deCompress(File zipFile, String dest, String passwd, String charserStr) throws ZipException {
        File destDir = new File(dest);
        if (!destDir.exists()) {
            destDir.mkdirs();
        }
        ZipFile zFile = new ZipFile(zipFile);
        zFile.setFileNameCharset(charserStr);
        if (!zFile.isValidZipFile()) {
            throw new ZipException("压缩文件不合法,可能被损坏.");
        }
        if (zFile.isEncrypted()) {
            zFile.setPassword(passwd.toCharArray());
        }
        zFile.extractAll(dest);
        List headerList = zFile.getFileHeaders();
        ArrayList<File> extractedFileList = new ArrayList<File>();
        for (FileHeader fileHeader : headerList) {
            if (fileHeader.isDirectory()) continue;
            extractedFileList.add(new File(destDir, fileHeader.getFileName()));
        }
        File[] extractedFiles = new File[extractedFileList.size()];
        extractedFileList.toArray(extractedFiles);
        return extractedFiles;
    }

    public static File[] deCompress(File zipFile, String dest) {
        try {
            return Zip4jUtils.deCompress(zipFile, dest, null, "UTF-8");
        }
        catch (ZipException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean deCompress(String zipFilePath, String dest, String passwd) {
        try {
            File zipFile = new File(zipFilePath);
            if (!zipFile.exists()) {
                throw new ZipException("压缩文件不存在,可能被损坏.");
            }
            Zip4jUtils.deCompress(zipFile, dest, passwd, "UTF-8");
        }
        catch (ZipException e) {
            log.error("Zip4jUtil deCompress error", e);
            return false;
        }
        return true;
    }

    public static boolean deCompressForItem(String zipFilePath, String dest, String passwd) {
        try {
            File zipFile = new File(zipFilePath);
            if (!zipFile.exists()) {
                throw new ZipException("压缩文件不存在,可能被损坏.");
            }
            String charset = Zip4jUtils.detectZipCharset(zipFilePath);
            Zip4jUtils.deCompress(zipFile, dest, passwd, charset);
        }
        catch (ZipException e) {
            log.error("[OEE][小题解压] Zip4jUtil deCompress error, zip=" + zipFilePath, e);
            return false;
        }
        return true;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String detectZipCharset(String zipFilePath) {
        block23: {
            hasNonAsciiName = false;
            try {
                zis = new ZipInputStream((InputStream)new FileInputStream(zipFilePath), StandardCharsets.ISO_8859_1);
                var3_4 = null;
                ** try [egrp 1[TRYBLOCK] [3, 6 : 23->101)] { 
lbl6:
                // 1 sources

                break block23;
lbl7:
                // 1 sources

                catch (Throwable var4_7) {
                    var3_4 = var4_7;
                    throw var4_7;
                }
            }
            catch (IOException e) {
                Zip4jUtils.log.warn("[OEE][编码检测] {} 检测失败，按存量默认GBK处理: {}", (Object)zipFilePath, (Object)e.getMessage());
                return "GBK";
            }
        }
        while (true) {
            if ((entry = zis.getNextEntry()) == null) ** GOTO lbl-1000
            name = entry.getName();
            wide = false;
            ** GOTO lbl22
lbl-1000:
            // 1 sources

            {
                result = hasNonAsciiName != false ? "UTF-8" : "GBK";
                Zip4jUtils.log.info("[OEE][编码检测] {} → {} (L2遍历完成)", (Object)zipFilePath, (Object)result);
                return result;
lbl22:
                // 2 sources

                for (i = 0; i < name.length(); ++i) {
                    if (name.charAt(i) <= 'ÿ') continue;
                    wide = true;
                    break;
                }
                if (wide) {
                    Zip4jUtils.log.info("[OEE][编码检测] {} → UTF-8 (L0: 条目名含EFS宽字符)", (Object)zipFilePath);
                    return "UTF-8";
                }
                raw = name.getBytes(StandardCharsets.ISO_8859_1);
                if (!Zip4jUtils.hasHighByte(raw)) continue;
                hasNonAsciiName = true;
                if (!Zip4jUtils.isValidUtf8(raw)) ** break;
                continue;
                Zip4jUtils.log.info("[OEE][编码检测] {} → GBK (L2: 中文名不符合UTF-8结构)", (Object)zipFilePath);
                return "GBK";
lbl36:
                // 1 sources

                ** finally { 
lbl37:
                // 1 sources

                if (zis != null) {
                    if (var3_4 != null) {
                        try {
                            zis.close();
                        }
                        catch (Throwable var8_13) {
                            var3_4.addSuppressed(var8_13);
                        }
                    } else {
                        zis.close();
                    }
                }
            }
            break;
        }
    }

    private static boolean hasHighByte(byte[] bytes) {
        for (byte b : bytes) {
            if ((b & 0xFF) <= 127) continue;
            return true;
        }
        return false;
    }

    private static boolean isValidUtf8(byte[] raw) {
        try {
            StandardCharsets.UTF_8.newDecoder().onMalformedInput(CodingErrorAction.REPORT).onUnmappableCharacter(CodingErrorAction.REPORT).decode(ByteBuffer.wrap(raw));
            return true;
        }
        catch (CharacterCodingException e) {
            return false;
        }
    }

    public static File[] deCompress(String zipFilePath, String dest) {
        try {
            return Zip4jUtils.deCompress(new File(zipFilePath), dest, null, "UTF-8");
        }
        catch (ZipException e) {
            e.printStackTrace();
            return null;
        }
    }
}

