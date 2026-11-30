/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.StringUtils;
import java.awt.image.BufferedImage;
import java.awt.image.RenderedImage;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.URLEncoder;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Objects;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import javax.imageio.ImageIO;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import javax.swing.filechooser.FileSystemView;
import javax.xml.bind.DatatypeConverter;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.compress.utils.IOUtils;
import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.commons.CommonsMultipartFile;

public class FileUtils
extends org.apache.commons.io.FileUtils {
    private static Log log = LogFactory.getLog(FileUtils.class);
    public static String separator = "/";
    public static String FILE_EMPTY = "The FileName is Empty";

    public static String handleFileSeparator(String fileName) {
        if (StringUtils.isNotBlank(fileName)) {
            fileName = StringUtils.replace(fileName, "\\", "/");
            if ("/".equals((fileName = StringUtils.replace(fileName, "//", "/")).substring(fileName.length() - 1))) {
                fileName = fileName.substring(0, fileName.length() - 1);
            }
        }
        return fileName;
    }

    public static void copyDir(File fromDir, File toDir) throws IOException {
        String[] filePath = fromDir.list();
        if (!toDir.exists()) {
            toDir.mkdirs();
        }
        for (String temp : filePath) {
            if (new File(fromDir.getAbsoluteFile() + File.separator + temp).isDirectory()) {
                FileUtils.copyDir(new File(fromDir.getAbsoluteFile() + File.separator + temp), new File(toDir.getAbsoluteFile() + File.separator + temp));
                continue;
            }
            FileUtils.copyFile(new File(fromDir.getAbsoluteFile() + File.separator + temp), new File(toDir.getAbsoluteFile() + File.separator + temp));
        }
    }

    public static boolean exist(String dirs) {
        File savePathF = new File(dirs);
        return savePathF.exists();
    }

    public static void copyFile(File src, File dest) {
        BufferedInputStream bis = null;
        FilterOutputStream bos = null;
        try {
            bis = new BufferedInputStream(new FileInputStream(src));
            bos = new BufferedOutputStream(new FileOutputStream(dest));
            int len = 0;
            byte[] flush = new byte[1024];
            while ((len = bis.read(flush)) != -1) {
                ((BufferedOutputStream)bos).write(flush, 0, len);
            }
            ((BufferedOutputStream)bos).flush();
        }
        catch (FileNotFoundException e) {
            log.error("\u6587\u4ef6\u4e0d\u5b58\u5728\uff1asrc=" + src.getAbsolutePath() + ", dest=" + dest.getAbsolutePath(), e);
            throw new BusinessError("\u6587\u4ef6\u4e0d\u5b58\u5728\uff1a" + src.getName());
        }
        catch (IOException e) {
            log.error("\u6587\u4ef6\u590d\u5236\u5931\u8d25\uff1asrc=" + src.getAbsolutePath() + ", dest=" + dest.getAbsolutePath(), e);
            throw new BusinessError("\u6587\u4ef6\u590d\u5236\u5931\u8d25\uff1a" + e.getMessage());
        }
        finally {
            if (bis != null) {
                try {
                    bis.close();
                }
                catch (IOException e) {
                    log.warn("\u5173\u95ed\u8f93\u5165\u6d41\u5931\u8d25", e);
                }
            }
            if (bos != null) {
                try {
                    bos.close();
                }
                catch (IOException e) {
                    log.warn("\u5173\u95ed\u8f93\u51fa\u6d41\u5931\u8d25", e);
                }
            }
        }
    }

    public static void copyFileNew(File src, File dest) {
        BufferedInputStream bis = null;
        FilterOutputStream bos = null;
        try {
            bis = new BufferedInputStream(new FileInputStream(src));
            bos = new BufferedOutputStream(new FileOutputStream(dest));
            int len = 0;
            byte[] flush = new byte[1024];
            while ((len = bis.read(flush)) != -1) {
                ((BufferedOutputStream)bos).write(flush, 0, len);
            }
            ((BufferedOutputStream)bos).flush();
        }
        catch (FileNotFoundException e) {
            log.error("\u6587\u4ef6\u4e0d\u5b58\u5728\uff1asrc=" + src.getAbsolutePath() + ", dest=" + dest.getAbsolutePath(), e);
            throw new BusinessError("\u6587\u4ef6\u4e0d\u5b58\u5728\uff1a" + src.getName());
        }
        catch (IOException e) {
            log.error("\u6587\u4ef6\u590d\u5236\u5931\u8d25\uff1asrc=" + src.getAbsolutePath() + ", dest=" + dest.getAbsolutePath(), e);
            throw new BusinessError("\u6587\u4ef6\u590d\u5236\u5931\u8d25\uff1a" + e.getMessage());
        }
        finally {
            if (bis != null) {
                try {
                    bis.close();
                }
                catch (IOException e) {
                    log.warn("\u5173\u95ed\u8f93\u5165\u6d41\u5931\u8d25", e);
                }
            }
            if (bos != null) {
                try {
                    bos.close();
                }
                catch (IOException e) {
                    log.warn("\u5173\u95ed\u8f93\u51fa\u6d41\u5931\u8d25", e);
                }
            }
        }
    }

    public static void copyDir(String fromDir, String toDir) throws IOException {
        FileUtils.copyDir(new File(fromDir), new File(toDir));
    }

    public static String getFileNameWithoutExtention(File file) {
        String fileName = FileUtils.getFileName(file);
        return fileName.substring(0, fileName.lastIndexOf("."));
    }

    public static String getFileName(File file) {
        String fileName = file.getName();
        return fileName.substring(fileName.lastIndexOf("\\") + 1);
    }

    public static String mergeFilePathAndName(String filePath, String fileName) {
        String pathAndName = null;
        if (StringUtils.isNotBlank(filePath)) {
            filePath = FileUtils.handleFileSeparator(filePath);
            pathAndName = filePath + separator + fileName;
        } else {
            pathAndName = fileName;
        }
        return pathAndName;
    }

    public static boolean deleteFolderOrFile(String dirOrFileName) throws IllegalArgumentException {
        if (StringUtils.isEmpty(dirOrFileName)) {
            throw new IllegalArgumentException(FILE_EMPTY);
        }
        return FileUtils.deleteFolderOrFile(new File(dirOrFileName), null, false);
    }

    public static boolean deleteFolderOrFile(File file) throws IllegalArgumentException {
        if (file == null) {
            throw new IllegalArgumentException(" The File is Empty ");
        }
        return FileUtils.deleteFolderOrFile(file, null, false);
    }

    public static void deleteFile(File file) {
        File[] temp = file.listFiles();
        for (int i = 0; i < temp.length; ++i) {
            log.debug("\u5220\u9664\u6587\u4ef6\uff1a" + temp[i].getName());
            if (temp[i].isDirectory()) {
                if (temp[i].listFiles().length != 0) {
                    FileUtils.deleteFile(temp[i]);
                }
                FileUtils.deleteDir(temp[i]);
                continue;
            }
            temp[i].delete();
        }
    }

    public static boolean deleteFolderOrFile(String dirOrFileName, String suffix) throws IllegalArgumentException {
        if (StringUtils.isEmpty(dirOrFileName)) {
            throw new IllegalArgumentException(FILE_EMPTY);
        }
        return FileUtils.deleteFolderOrFile(new File(dirOrFileName), suffix, true);
    }

    public static boolean deleteFolderOrFileExcept(String dirOrFileName, String suffix) throws IllegalArgumentException {
        if (StringUtils.isEmpty(dirOrFileName)) {
            throw new IllegalArgumentException(FILE_EMPTY);
        }
        return FileUtils.deleteFolderOrFile(new File(dirOrFileName), suffix, false);
    }

    public static boolean deleteFolderOrFile(String dirOrFileName, String suffix, boolean filterSuffix) throws IllegalArgumentException {
        if (StringUtils.isEmpty(dirOrFileName)) {
            throw new IllegalArgumentException(FILE_EMPTY);
        }
        return FileUtils.deleteFolderOrFile(new File(dirOrFileName), suffix, filterSuffix);
    }

    public static boolean deleteFolderOrFile(File folderOrFile, String suffix, boolean filterSuffix) {
        File[] allFiles = null;
        int len = 0;
        if (folderOrFile == null) {
            return false;
        }
        if (!folderOrFile.exists()) {
            return false;
        }
        if (folderOrFile.isFile()) {
            return folderOrFile.delete();
        }
        try {
            boolean hasDeleted = true;
            allFiles = FileUtils.listFiles(folderOrFile, suffix, filterSuffix);
            if (allFiles == null || allFiles.length == 0) {
                hasDeleted = true;
            } else {
                len = allFiles.length;
            }
            for (int i = 0; i < len && hasDeleted; ++i) {
                if (allFiles[i].isDirectory()) {
                    hasDeleted = FileUtils.deleteFolderOrFile(allFiles[i], suffix, filterSuffix);
                    continue;
                }
                if (!allFiles[i].isFile()) continue;
                try {
                    if (allFiles[i].delete()) continue;
                    hasDeleted = false;
                    continue;
                }
                catch (Exception se) {
                    se.printStackTrace();
                    hasDeleted = false;
                }
            }
            if (hasDeleted) {
                folderOrFile.delete();
            }
            return hasDeleted;
        }
        catch (Exception ex) {
            log.error("\u5220\u9664\u76ee\u5f55\u5931\u8d25");
            ex.printStackTrace();
            return false;
        }
    }

    public static boolean deleteDir(File dir) {
        if (dir.isDirectory()) {
            String[] children = dir.list();
            for (int i = 0; i < children.length; ++i) {
                boolean success = FileUtils.deleteDir(new File(dir, children[i]));
                if (success) continue;
                return false;
            }
        }
        return dir.delete();
    }

    public static File[] listFiles(File file, String suffix, boolean filterSuffix) {
        if (file == null) {
            return null;
        }
        if (suffix == null) {
            return file.listFiles();
        }
        return file.listFiles(new SuffixFilter(suffix, filterSuffix));
    }

    public static String[] list(File file, String suffix, boolean filterSuffix) {
        if (file == null) {
            return null;
        }
        if (suffix == null) {
            return file.list();
        }
        return file.list(new SuffixFilter(suffix, filterSuffix));
    }

    public static boolean contains(String path, String name) throws IllegalArgumentException {
        if (StringUtils.isEmpty(path)) {
            throw new IllegalArgumentException("The path is null! ");
        }
        File pathF = new File(path);
        if (!pathF.exists()) {
            throw new IllegalArgumentException("The file is not exists! ");
        }
        String[] files = pathF.list();
        if (files == null || files.length == 0) {
            return false;
        }
        for (int i = 0; i < files.length; ++i) {
            if (!files[i].equalsIgnoreCase(name)) continue;
            return true;
        }
        return false;
    }

    public static ArrayList<File> getFileList(String strPath, String suffix, boolean filterSuffix) {
        ArrayList<File> returnFileList = new ArrayList<File>();
        File dir = new File(strPath);
        File[] files = dir.listFiles(new SuffixFilter(suffix, filterSuffix));
        if (files == null) {
            return null;
        }
        for (int i = 0; i < files.length; ++i) {
            if (files[i].isDirectory()) {
                ArrayList<File> returnFileList1 = FileUtils.getFileList(files[i].getAbsolutePath(), suffix, filterSuffix);
                returnFileList.addAll(returnFileList1);
                continue;
            }
            returnFileList.add(files[i]);
        }
        return returnFileList;
    }

    public static boolean createNewFileWithPath(File f, boolean mkdirs) throws IOException {
        File parent = f.getParentFile();
        if (mkdirs && !parent.exists()) {
            parent.mkdirs();
        }
        return f.createNewFile();
    }

    public static File createDirsAndFile(String dirs, String fileName) {
        File newFile;
        File savePathF = new File(dirs);
        if (!savePathF.exists()) {
            savePathF.mkdirs();
        }
        if (!(newFile = new File(dirs + File.separator + fileName)).exists()) {
            try {
                newFile.createNewFile();
            }
            catch (IOException e) {
                e.printStackTrace();
                log.error("\u9519\u8bef\u4fe1\u606f\uff1a \u76ee\u5f55\u3010" + dirs + "\u3011,\u6587\u4ef6\u540d\u3010" + fileName + "\u3011");
            }
        }
        return newFile;
    }

    public static File createDirs(String dirs) {
        File savePathF = new File(dirs);
        if (!savePathF.exists()) {
            savePathF.mkdirs();
        }
        return savePathF;
    }

    public static void createNotExistsDirs(String dirs) {
        File savePathF = new File(dirs);
        if (!savePathF.exists()) {
            savePathF.mkdirs();
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean uploadFile(String uploadFileName, String savePath, File uploadFile) throws IOException {
        boolean success = false;
        FileOutputStream fos = null;
        FileInputStream fis = null;
        try {
            fos = new FileOutputStream(savePath + uploadFileName);
            fis = new FileInputStream(uploadFile);
            byte[] buffer = new byte[8192];
            int len = 0;
            while ((len = fis.read(buffer, 0, 8192)) > 0) {
                fos.write(buffer, 0, len);
            }
            success = true;
        }
        catch (FileNotFoundException e) {
            try {
                throw e;
                catch (IOException e2) {
                    throw e2;
                }
            }
            catch (Throwable throwable) {
                IOUtils.closeQuietly(fos);
                IOUtils.closeQuietly(fis);
                throw throwable;
            }
        }
        IOUtils.closeQuietly(fos);
        IOUtils.closeQuietly(fis);
        return success;
    }

    public static boolean renameFile(String resFilePath, String newFileName) {
        File resFile = new File(resFilePath);
        String newFilePath = resFile.getPath() + File.separator + newFileName;
        File newFile = new File(newFilePath);
        return resFile.renameTo(newFile);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static void getFile(byte[] bfile, String filePath, String fileName) {
        FilterOutputStream bos = null;
        FileOutputStream fos = null;
        File file = null;
        try {
            File dir = new File(filePath);
            if (!dir.exists() && dir.isDirectory()) {
                dir.mkdirs();
            }
            file = new File(filePath + File.separator + fileName);
            fos = new FileOutputStream(file);
            bos = new BufferedOutputStream(fos);
            bos.write(bfile);
        }
        catch (Exception e) {
            e.printStackTrace();
            log.error(e.getMessage());
        }
        finally {
            if (bos != null) {
                try {
                    bos.close();
                }
                catch (IOException e1) {
                    e1.printStackTrace();
                }
            }
            if (fos != null) {
                try {
                    fos.close();
                }
                catch (IOException e1) {
                    e1.printStackTrace();
                }
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    public static byte[] getBytes(String filePath) {
        byte[] buffer;
        block8: {
            buffer = null;
            FileInputStream fis = null;
            ByteArrayOutputStream bos = null;
            try {
                int n;
                File file = new File(filePath);
                fis = new FileInputStream(file);
                bos = new ByteArrayOutputStream(1024);
                byte[] b = new byte[1024];
                while ((n = fis.read(b)) != -1) {
                    bos.write(b, 0, n);
                }
                fis.close();
                bos.close();
                buffer = bos.toByteArray();
                IOUtils.closeQuietly(fis);
            }
            catch (FileNotFoundException e) {
                e.printStackTrace();
                break block8;
            }
            catch (IOException e2) {
                e2.printStackTrace();
                break block8;
                {
                    catch (Throwable throwable) {
                        throw throwable;
                    }
                }
            }
            finally {
                IOUtils.closeQuietly(fis);
                IOUtils.closeQuietly(bos);
            }
            IOUtils.closeQuietly(bos);
        }
        return buffer;
    }

    public static byte[] byteMerger(byte[] byte_1, byte[] byte_2) {
        byte[] byte_3 = new byte[byte_1.length + byte_2.length];
        System.arraycopy(byte_1, 0, byte_3, 0, byte_1.length);
        System.arraycopy(byte_2, 0, byte_3, byte_1.length, byte_2.length);
        return byte_3;
    }

    public static String getFileType(String filename) {
        if (!StringUtils.isBlank(filename) && filename.lastIndexOf(".") >= 0) {
            String fileType = filename.substring(filename.lastIndexOf(".") + 1, filename.length());
            return fileType;
        }
        return null;
    }

    public static String getLastModifyTime(File file) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        long lasttime = file.lastModified();
        Date date = new Date(lasttime);
        return sdf.format(date);
    }

    public static String getPrettyFileSizeStr(Long size) {
        String[] sizeUnitArray = new String[]{"B", "KB", "MB", "GB", "TB", "PB"};
        int index = 0;
        while (size >= 1024L) {
            size = size / 1024L;
            ++index;
        }
        return size + " " + sizeUnitArray[index];
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static byte[] getBytes(File file) {
        byte[] buffer;
        block10: {
            buffer = null;
            FileInputStream fis = null;
            ByteArrayOutputStream bos = null;
            try {
                int n;
                if (file == null || !file.exists()) {
                    byte[] byArray = null;
                    return byArray;
                }
                fis = new FileInputStream(file);
                bos = new ByteArrayOutputStream(1024);
                byte[] b = new byte[1024];
                while ((n = fis.read(b)) != -1) {
                    bos.write(b, 0, n);
                }
                fis.close();
                bos.close();
                buffer = bos.toByteArray();
                IOUtils.closeQuietly(fis);
            }
            catch (FileNotFoundException e) {
                e.printStackTrace();
                break block10;
            }
            catch (IOException e) {
                e.printStackTrace();
                break block10;
            }
            finally {
                IOUtils.closeQuietly(fis);
                IOUtils.closeQuietly(bos);
            }
            IOUtils.closeQuietly(bos);
        }
        return buffer;
    }

    public static void downloadFile(HttpServletResponse response, String fileName, InputStream inputData) throws IOException {
        ServletOutputStream outs = response.getOutputStream();
        response.setContentType("application/octet-stream");
        response.setHeader("Content-disposition", "attachment;filename=" + URLEncoder.encode(fileName, "UTF-8"));
        IOUtils.copy(inputData, outs);
        IOUtils.closeQuietly(inputData);
        IOUtils.closeQuietly(outs);
    }

    public static void downloadFileZip(HttpServletResponse response, String fileName, InputStream inputData) throws IOException {
        ServletOutputStream outs = response.getOutputStream();
        response.setContentType("application/octet-stream");
        response.setHeader("Content-disposition", "attachment;filename=" + URLEncoder.encode(fileName, "UTF-8"));
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outs);
        ZipOutputStream zipOutputStream = new ZipOutputStream(bufferedOutputStream);
        zipOutputStream.putNextEntry(new ZipEntry(fileName));
        byte[] bytes = new byte[1024];
        int read = 0;
        while ((read = inputData.read(bytes)) != -1) {
            zipOutputStream.write(bytes, 0, read);
        }
        zipOutputStream.closeEntry();
        zipOutputStream.close();
        bufferedOutputStream.close();
    }

    public static void downloadFile(HttpServletResponse response, String fileName, byte[] source) {
        try (ServletOutputStream outs = response.getOutputStream();){
            response.setContentType("application/octet-stream");
            response.setHeader("Content-disposition", "attachment;filename=" + URLEncoder.encode(fileName, "UTF-8"));
            org.apache.commons.io.IOUtils.write(source, (OutputStream)outs);
        }
        catch (IOException e) {
            log.error(e.getMessage(), e);
        }
    }

    public static boolean runbat(String batName, String batPath) {
        try {
            Process ps;
            if (Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
                ps = Runtime.getRuntime().exec("\"" + batPath + File.separator + batName + "\"", null, new File(batPath));
            } else {
                String[] commands = new String[]{"/bin/sh", batPath + File.separator + batName, ""};
                ps = Runtime.getRuntime().exec(commands);
            }
            ps.waitFor();
        }
        catch (IOException | InterruptedException ioe) {
            ioe.printStackTrace();
            log.error(ioe.getMessage(), ioe);
            return false;
        }
        log.info("bat\u6587\u4ef6\u8fd0\u884c\u5b8c\u6210");
        return true;
    }

    public static boolean writeBat(String batName, String batPath, String periodType) {
        String command;
        File file = new File(batPath);
        String[] list = file.list();
        if (list == null) {
            log.error("\u5b89\u88c5\u5305\u8def\u5f84:" + batPath + "\u9519\u8bef\uff01");
            return false;
        }
        if (Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
            String patchName = "";
            for (String s : list) {
                if (!s.startsWith("ExamClient_Setup_") || !s.endsWith(".patch") || s.compareTo(patchName) <= 0) continue;
                patchName = s;
            }
            if (StringUtils.isEmpty(patchName)) {
                log.error("\u7f3a\u5c11patch\u5305\u6587\u4ef6\uff01");
                return false;
            }
            String version = patchName.substring(patchName.lastIndexOf("_") + 1, patchName.lastIndexOf("."));
            command = "copy /b .\\7zS.sfx + .\\config.txt + .\\" + patchName + " .\\" + "ExamClient_Setup_" + version + ".exe";
        } else {
            command = periodType.equals("1") ? "cd " + batPath + " && tar -cvf ExamClient_Setup.tar com.iflytek.ustp.examclientxx.deb config.txt && cat install.sh ExamClient_Setup.tar > ExamClient_Setup && chmod +x ExamClient_Setup && tar -cvf ExamClient_Setup.zip ExamClient_Setup && mv ExamClient_Setup ExamClient_Setup.exe && rm -f ExamClient_Setup.tar" : "cd " + batPath + " && tar -cvf ExamClient_Setup.tar com.iflytek.ustp.examclient.deb config.txt && cat install.sh ExamClient_Setup.tar > ExamClient_Setup && chmod +x ExamClient_Setup && tar -cvf ExamClient_Setup.zip ExamClient_Setup && mv ExamClient_Setup ExamClient_Setup.exe && rm -f ExamClient_Setup.tar";
        }
        log.info(command);
        return FileUtils.writeTxt(batPath + File.separator + batName, command, "gbk");
    }

    public static boolean writeConfig(String configPath, String ip, String path) {
        if (StringUtils.isEmpty(ip)) {
            InetAddress address;
            try {
                address = InetAddress.getLocalHost();
            }
            catch (UnknownHostException e) {
                log.error(e.getMessage(), e);
                return false;
            }
            ip = address.getHostAddress();
        }
        String installPath = "";
        if (StringUtils.isNotEmpty(path)) {
            installPath = " /D '" + path + "'";
        }
        String s = Constants.SYSTEM_WIN.equals(Constants.SYSTEM) ? ";!@Install@!UTF-8!\nProgress=\"no\"\nExecuteFile=\"ExamClient_Setup.exe\"\nExecuteParameters=\"/NALT /IP " + ip + installPath + "\"\n;!@InstallEnd@!" : "{\"ExamServerIP\": \"" + ip + "\"}";
        return FileUtils.writeTxt(configPath, s, "gbk");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static boolean writeTxt(String txtPath, String content, String pattern) {
        FileOutputStream fileOutputStream = null;
        File file = new File(txtPath);
        try {
            if (!file.exists()) {
                file.createNewFile();
                file.setExecutable(true);
            }
            fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(content.getBytes(pattern));
            fileOutputStream.flush();
        }
        catch (Exception e) {
            log.error(e.getMessage());
        }
        finally {
            try {
                fileOutputStream.close();
            }
            catch (IOException e) {
                log.error(e.getMessage());
            }
        }
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static boolean writeTxtForUtf(String txtPath, String content) {
        FileOutputStream fileOutputStream = null;
        File file = new File(txtPath);
        try {
            if (file.exists()) {
                file.createNewFile();
            }
            fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(content.getBytes("utf-8"));
            fileOutputStream.flush();
        }
        catch (Exception e) {
            log.error(e.getMessage());
        }
        finally {
            try {
                fileOutputStream.close();
            }
            catch (IOException e) {
                log.error(e.getMessage());
            }
        }
        return true;
    }

    public static String getDesktopPath() {
        FileSystemView fsv = FileSystemView.getFileSystemView();
        File com = fsv.getHomeDirectory();
        return com.getPath();
    }

    public static void convertBase64ToImage(String base64Code, String savePath) {
        BufferedImage image = null;
        byte[] imageByte = null;
        try {
            imageByte = DatatypeConverter.parseBase64Binary((String)base64Code);
            ByteArrayInputStream bis = new ByteArrayInputStream(imageByte);
            image = ImageIO.read(new ByteArrayInputStream(imageByte));
            bis.close();
            File outputfile = new File(savePath + ".png");
            ImageIO.write((RenderedImage)image, "png", outputfile);
        }
        catch (Exception e) {
            log.error("base64\u8f6c\u56fe\u7247\u9519\u8bef\uff1a" + e.getMessage());
        }
    }

    public static String GetImgStr(String imgFile) {
        byte[] data = null;
        try (FileInputStream in = new FileInputStream(imgFile);){
            data = new byte[((InputStream)in).available()];
            ((InputStream)in).read(data);
            ((InputStream)in).close();
        }
        catch (IOException e) {
            log.error(imgFile + "|\u6587\u4ef6\u8f6cbase64\u7801\u9519\u8bef\uff1a" + e.getMessage());
        }
        return new String(Objects.requireNonNull(Base64.encodeBase64(data)));
    }

    public static MultipartFile getMultipartFile(File file) {
        FileItem fileItem = new DiskFileItemFactory().createItem("file", "multipart/form-data", true, file.getName());
        try (FileInputStream input = new FileInputStream(file);
             OutputStream out = fileItem.getOutputStream();){
            IOUtils.copy(input, out);
        }
        catch (Exception ex) {
            log.error(ex.getMessage());
            throw new BusinessError("\u6587\u4ef6\u7c7b\u578b\u8f6c\u6362\u5f02\u5e38");
        }
        return new CommonsMultipartFile(fileItem);
    }

    private static class SuffixFilter
    implements FilenameFilter {
        private String suffix = "";
        private boolean filterSuffix = false;

        SuffixFilter(String suffix, boolean filterSuffix) {
            this.suffix = suffix;
            this.filterSuffix = filterSuffix;
        }

        @Override
        public boolean accept(File dir, String name) {
            File file = new File(dir, name);
            int index = name.lastIndexOf(".");
            String suf = name.substring(index + 1);
            if (file.isDirectory()) {
                return true;
            }
            if (index != -1 && suf.equalsIgnoreCase(this.suffix)) {
                return this.filterSuffix;
            }
            return !this.filterSuffix;
        }
    }
}

