/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import com.iflytek.utp.commons.util.StringUtils;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;
import org.apache.commons.compress.archivers.ArchiveEntry;
import org.apache.commons.compress.archivers.zip.ZipArchiveInputStream;
import org.apache.commons.compress.archivers.zip.ZipUtil;
import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ZipUtils {
    private static final int BUFFER_SIZE = 10240;
    private static final Logger LOGGER = LoggerFactory.getLogger(ZipUtils.class);

    public static void unzip(String zipFilePath, String destDir, String charset) {
        if (!ZipUtils.isEndsWithZip(zipFilePath)) {
            throw new IllegalArgumentException("zipFilePath is not end with .zip");
        }
        File zipFile = new File(zipFilePath);
        ZipUtils.unzip(zipFile, destDir, charset);
    }

    public static void unzip(String zipFilePath, String destDir) {
        if (!ZipUtils.isEndsWithZip(zipFilePath)) {
            throw new IllegalArgumentException("zipFilePath is not end with .zip");
        }
        File zipFile = new File(zipFilePath);
        ZipUtils.unzip(zipFile, destDir);
    }

    public static void unzip(File zipFile, String destDir) {
        ZipUtils.unzip(zipFile, destDir, "UTF-8");
    }

    public static boolean deleteDir(File dir) {
        if (dir.exists() && dir.isDirectory()) {
            String[] children = dir.list();
            for (int i = 0; i < children.length; ++i) {
                boolean success = ZipUtils.deleteDir(new File(dir, children[i]));
                if (success) continue;
                return false;
            }
        }
        return dir.delete();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void unzip(File zipFile, String destDir, String charset) {
        if (!zipFile.exists()) {
            throw new IllegalArgumentException(zipFile.toString() + " doesn't exitst");
        }
        if (StringUtils.isBlank(destDir)) {
            destDir = zipFile.getParent();
        }
        ZipArchiveInputStream is = null;
        try {
            is = new ZipArchiveInputStream(new FileInputStream(zipFile), charset);
            ArchiveEntry entry = null;
            while ((entry = is.getNextEntry()) != null) {
                if (entry.isDirectory()) {
                    File directory = new File(destDir, entry.getName());
                    directory.mkdirs();
                    continue;
                }
                BufferedOutputStream os = null;
                try {
                    os = new BufferedOutputStream(new FileOutputStream(new File(destDir, entry.getName())), 10240);
                    IOUtils.copy((InputStream)is, (OutputStream)os);
                }
                catch (Throwable throwable) {
                    IOUtils.closeQuietly(os);
                    throw throwable;
                }
                IOUtils.closeQuietly(os);
            }
        }
        catch (Exception e) {
            try {
                throw new RuntimeException(e);
            }
            catch (Throwable throwable) {
                IOUtils.closeQuietly(is);
                throw throwable;
            }
        }
        IOUtils.closeQuietly(is);
    }

    private static boolean isEndsWithZip(String fileName) {
        boolean flag = false;
        if (fileName != null && !"".equals(fileName.trim()) && (fileName.endsWith(".ZIP") || fileName.endsWith(".zip"))) {
            flag = true;
        }
        return flag;
    }

    public static void zip(String sourceFilePath, String zipFileName) throws Exception {
        File sourceFile = new File(sourceFilePath);
        ZipUtils.zip(sourceFile, zipFileName);
    }

    @Deprecated
    public static void zip(File sourceFile, String zipFileName) throws Exception {
        if (!sourceFile.exists()) {
            throw new FileNotFoundException("\u6587\u4ef6\u4e0d\u5b58\u5728");
        }
        ZipOutputStream out = new ZipOutputStream(new FileOutputStream(zipFileName));
        ZipUtils.compress(out, sourceFile, sourceFile.getName());
        out.close();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void zip(List<File> fileList, String zipFileName) throws IOException {
        ZipOutputStream out = null;
        FileInputStream fis = null;
        try {
            out = new ZipOutputStream(new FileOutputStream(zipFileName));
            for (File file : fileList) {
                if (!file.exists()) {
                    throw new FileNotFoundException("\u6587\u4ef6\u4e0d\u5b58\u5728");
                }
                if (file.isDirectory()) {
                    File[] flist = file.listFiles();
                    if (flist.length == 0) {
                        out.putNextEntry(new ZipEntry(file.getName() + "/"));
                    } else {
                        for (File aFlist : flist) {
                            ZipUtils.compress(out, aFlist, file.getName() + "/" + aFlist.getName());
                        }
                    }
                } else {
                    int tag;
                    out.putNextEntry(new ZipEntry(file.getName()));
                    byte[] by = new byte[1024];
                    fis = new FileInputStream(file);
                    while ((tag = fis.read(by)) != -1) {
                        out.write(by, 0, tag);
                    }
                    fis.close();
                }
                out.flush();
            }
        }
        catch (Exception e) {
            try {
                LOGGER.error(e.getMessage(), e);
            }
            catch (Throwable throwable) {
                IOUtils.closeQuietly(out);
                IOUtils.closeQuietly(fis);
                throw throwable;
            }
            IOUtils.closeQuietly(out);
            IOUtils.closeQuietly(fis);
        }
        IOUtils.closeQuietly(out);
        IOUtils.closeQuietly(fis);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void addFile(InputStream inputStream, String addFilePath, String outFilePath) throws IOException {
        ZipInputStream zipInputStream = null;
        FileInputStream fileInputStream = null;
        try (ZipOutputStream zipOutputStream = new ZipOutputStream(new FileOutputStream(outFilePath));){
            int len;
            ZipEntry nextEntry;
            File file = new File(addFilePath);
            fileInputStream = new FileInputStream(file);
            zipInputStream = new ZipInputStream(inputStream);
            byte[] bytes = new byte[1024];
            while ((nextEntry = zipInputStream.getNextEntry()) != null) {
                zipOutputStream.putNextEntry(nextEntry);
                while ((len = zipInputStream.read(bytes)) != -1) {
                    zipOutputStream.write(bytes, 0, len);
                }
                zipOutputStream.closeEntry();
            }
            zipOutputStream.putNextEntry(new ZipEntry(file.getName()));
            while ((len = fileInputStream.read(bytes)) != -1) {
                zipOutputStream.write(bytes, 0, len);
            }
            zipOutputStream.closeEntry();
        }
        catch (Throwable throwable) {
            IOUtils.closeQuietly(zipInputStream);
            IOUtils.closeQuietly(fileInputStream);
            throw throwable;
        }
        IOUtils.closeQuietly(zipInputStream);
        IOUtils.closeQuietly(fileInputStream);
    }

    public static boolean checkSuffix(File sourceFile, String suffix) throws IOException {
        if (sourceFile.exists()) {
            FileInputStream fileInputStream = new FileInputStream(sourceFile);
            return ZipUtils.checkSuffix(fileInputStream, suffix);
        }
        return false;
    }

    public static boolean checkSuffix(InputStream inputStream, String suffix) throws IOException {
        ZipInputStream zipInputStream = new ZipInputStream(inputStream);
        ZipEntry zipEntry = null;
        int count = 0;
        while ((zipEntry = zipInputStream.getNextEntry()) != null) {
            if (zipEntry.isDirectory()) continue;
            ++count;
            if (zipEntry.getName().substring(zipEntry.getName().lastIndexOf("/") + 1).endsWith(suffix)) continue;
            return false;
        }
        return count > 0;
    }

    private static void compress(ZipOutputStream out, File sourceFile, String base) throws Exception {
        if (out == null || sourceFile == null || !sourceFile.exists()) {
            throw new IllegalArgumentException(ZipUtil.class + " The ZipOutputStream or the file is null");
        }
        if (sourceFile.isDirectory()) {
            File[] flist = sourceFile.listFiles();
            if (flist.length == 0) {
                out.putNextEntry(new ZipEntry(base + "/"));
            } else {
                for (int i = 0; i < flist.length; ++i) {
                    ZipUtils.compress(out, flist[i], base + "/" + flist[i].getName());
                }
            }
        } else {
            out.putNextEntry(new ZipEntry(base));
            try (FileInputStream fis = new FileInputStream(sourceFile);){
                int tag;
                byte[] by = new byte[1024];
                while ((tag = fis.read(by)) != -1) {
                    out.write(by, 0, tag);
                }
                out.flush();
            }
        }
    }
}

