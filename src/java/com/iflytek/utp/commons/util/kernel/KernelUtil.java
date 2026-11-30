/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util.kernel;

import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.util.CommandUtil;
import com.iflytek.utp.commons.util.FileUtils;
import com.iflytek.utp.commons.util.kernel.UTKernelLibrary;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.ByReference;
import com.sun.jna.ptr.LongByReference;
import com.sun.jna.ptr.PointerByReference;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Paths;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class KernelUtil {
    private static final Logger LOGGER = LoggerFactory.getLogger(KernelUtil.class);
    private static final UTKernelLibrary INSTANCE = Native.load(Paths.get(Constants.ResourceContants.TOOLS_PATH, "Kernel", "UTKernel" + Constants.ENGINE_SUFFIX).toString(), UTKernelLibrary.class);

    public static Boolean isDongleExist() {
        if (INSTANCE.F1() == 0) {
            LOGGER.info("\u68c0\u6d4b\u5230\u5f53\u524d\u63d2\u5165\u52a0\u5bc6\u9501");
            return true;
        }
        LOGGER.info("\u68c0\u6d4b\u5230\u5f53\u524d\u672a\u63d2\u5165\u52a0\u5bc6\u9501");
        return false;
    }

    private static int runProcess(String exePath, String cmd) {
        try {
            if (Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
                String string = exePath = exePath.endsWith(".exe") ? exePath : exePath + ".exe";
                if (new File(exePath).exists()) {
                    Process ps = Runtime.getRuntime().exec(exePath + " " + cmd);
                    BufferedReader reader = new BufferedReader(new InputStreamReader(ps.getInputStream(), "gbk"));
                    String line = null;
                    while ((line = reader.readLine()) != null) {
                        LOGGER.debug("[runProcess]1::{}", (Object)line);
                    }
                    int exit = ps.waitFor();
                    if (exit != 0) {
                        String safeCmd = cmd.replaceAll("-p\\S*", "-p***");
                        LOGGER.warn("[runProcess] 7z\u547d\u4ee4\u9000\u51fa\u7801\u975e0(\u7591\u4f3c\u5931\u8d25,\u5f53\u524d\u4ecd\u6309\u6210\u529f\u5904\u7406) exit={}, exe={}, cmd={}", exit, exePath, safeCmd);
                    }
                    return 1;
                }
                return -2;
            }
            return CommandUtil.executeCommand(exePath + " " + cmd) ? 1 : -1;
        }
        catch (Exception ex) {
            LOGGER.error("\u547d\u4ee4\uff1a{} {}\uff1b\u6267\u884c\u5f02\u5e38\uff1a{}", exePath, cmd, ex.getMessage());
            return -1;
        }
    }

    public static Long getCurDongleTime() {
        LongByReference longByReference = new LongByReference();
        int result = INSTANCE.F2(longByReference);
        if (result == 0) {
            long value = longByReference.getValue() * 1000L;
            KernelUtil.freeMemory(longByReference);
            return value;
        }
        return null;
    }

    public static String getCurDonglePassword() {
        PointerByReference pointerByReference = new PointerByReference();
        int result = INSTANCE.F3(pointerByReference);
        if (result == -1) {
            return null;
        }
        String value = pointerByReference.getValue().getString(0L);
        KernelUtil.freeMemory(pointerByReference);
        return value;
    }

    public static boolean verifyAllDonglePassword(String pszVerifyString) {
        if (StringUtils.isNotBlank(pszVerifyString)) {
            int result = INSTANCE.F4(pszVerifyString, pszVerifyString.length());
            if (result == 0) {
                return true;
            }
            LOGGER.error("verifyAllDonglePassword(F4) Error,result value:{}", (Object)result);
        }
        return false;
    }

    public static boolean decryptBlob(String file7zPath, String pszOutputDir, String pszPassword, String pszFileFilter, boolean general7zFlag, boolean deleteFlag) throws IOException {
        File file7z = new File(file7zPath);
        if (!file7z.exists()) {
            LOGGER.error("\u538b\u7f29\u5305\u6587\u4ef6\u4e0d\u5b58\u5728\uff01");
            return false;
        }
        byte[] pszBlob = FileUtils.readFileToByteArray(file7z);
        if (pszBlob.length == 0 || StringUtils.isNoneBlank(pszOutputDir)) {
            int result = INSTANCE.F7(pszBlob, pszBlob.length, pszPassword, pszFileFilter, pszOutputDir, general7zFlag);
            pszBlob = null;
            if (result == 0) {
                if (deleteFlag) {
                    return FileUtils.deleteFolderOrFile(file7z);
                }
                return true;
            }
        }
        return false;
    }

    public static boolean decryptBlobPrefix(byte[] pszBlob1, String pszBlob2, int nPrefix, String pszPassword, String pszOutputDir) {
        int result;
        return StringUtils.isNoneBlank(pszOutputDir) && (result = StringUtils.isBlank(pszBlob2) ? INSTANCE.F8(pszBlob1, pszBlob1.length, null, 0, 0, pszPassword, pszOutputDir) : INSTANCE.F8(pszBlob1, pszBlob1.length, pszBlob2, pszBlob2.length(), nPrefix, pszPassword, pszOutputDir)) == 0;
    }

    public static String decryptString(String pszCipher, String pszPassword) {
        if (StringUtils.isNoneBlank(pszPassword)) {
            PointerByReference pointerByReference = new PointerByReference();
            int result = 0;
            result = StringUtils.isBlank(pszCipher) ? INSTANCE.F9(pszCipher, 0, pszPassword, pointerByReference) : INSTANCE.F9(pszCipher, pszCipher.length(), pszPassword, pointerByReference);
            if (result != -1) {
                String value = pointerByReference.getValue().getString(0L);
                KernelUtil.freeMemory(pointerByReference);
                return value;
            }
        }
        return null;
    }

    public static boolean encryptFiles(String pszFileList, String pszPassword, String pszOutputFile) {
        if (StringUtils.isNoneBlank(pszFileList, pszOutputFile)) {
            int result = INSTANCE.F11(pszFileList, pszPassword, pszOutputFile);
            return result == 0;
        }
        return false;
    }

    public static boolean encryptPaper(String pszSrcFolder, String pszDestFile) {
        int result;
        return StringUtils.isNoneBlank(pszSrcFolder, pszDestFile) && (result = INSTANCE.F22(pszSrcFolder, pszDestFile)) == 0;
    }

    public static boolean verifyFileDamage(String filePath, String password) {
        if (StringUtils.isAnyBlank(filePath, password) || !Paths.get(filePath, new String[0]).toFile().exists()) {
            return false;
        }
        int result = INSTANCE.F13(filePath, password);
        return result == 0;
    }

    public static String getDongleSN() {
        PointerByReference pointerByReference = new PointerByReference();
        int result = INSTANCE.F14(pointerByReference);
        if (result == -1) {
            return null;
        }
        String value = pointerByReference.getValue().getString(0L);
        KernelUtil.freeMemory(pointerByReference);
        LOGGER.info("\u5f53\u524d\u52a0\u5bc6\u9501\u7684SN\u53f7\u4e3a:" + value);
        return value;
    }

    public static String getDongleVerifyInfo() {
        PointerByReference pointerByReference = new PointerByReference();
        int result = INSTANCE.F15(pointerByReference);
        LOGGER.debug("getDongleVerifyInfo result: {}", (Object)result);
        if (result == -1) {
            return null;
        }
        String value = pointerByReference.getValue().getString(0L);
        KernelUtil.freeMemory(pointerByReference);
        LOGGER.debug("getDongleVerifyInfo value: {}", (Object)value);
        return value;
    }

    public static void freeMemory(Pointer pointer) {
        long peer = Pointer.nativeValue(pointer);
        if (peer == 0L) {
            return;
        }
        int i = INSTANCE.F99(pointer);
        Pointer.nativeValue(pointer, 0L);
    }

    public static void freeMemory(ByReference byReference) {
        if (byReference == null || byReference.getPointer() == Pointer.NULL) {
            return;
        }
        long peer = Pointer.nativeValue(byReference.getPointer());
        if (peer == 0L) {
            return;
        }
        Native.free(peer);
        Pointer.nativeValue(byReference.getPointer(), 0L);
        byReference.setPointer(Pointer.NULL);
    }

    public static String encryptSecretKey(String pszPlain, String pszSalt) {
        PointerByReference pointerByReference;
        int result;
        if (!StringUtils.isAllBlank(pszPlain, pszSalt) && (result = INSTANCE.F23(pszPlain, pszSalt, pointerByReference = new PointerByReference())) != -1) {
            String value = pointerByReference.getValue().getString(0L);
            KernelUtil.freeMemory(pointerByReference);
            return value;
        }
        return null;
    }

    public static Boolean compress(String sourcePath, String destFile, String password, String type) {
        String pszPlain = "a -t" + type + " -mx=0 -mmt=4 -mhe=on -r \"" + destFile + "\" -p" + password + " \"" + sourcePath + "\" -y";
        String sevenZip = Paths.get(Constants.ResourceContants.TOOLS_PATH, "Kernel", "UTKernel").toString();
        int ret = KernelUtil.runProcess(sevenZip, pszPlain);
        return ret > 0;
    }

    public static Boolean unCompress(String sourceFile, String destPath, String password) {
        String pszPlain = "x -p" + password + " \"" + sourceFile + "\" -o\"" + destPath + "\" -y";
        String sevenZip = Paths.get(Constants.ResourceContants.TOOLS_PATH, "Kernel", "UTKernel").toString();
        int ret = KernelUtil.runProcess(sevenZip, pszPlain);
        return ret > 0;
    }
}

