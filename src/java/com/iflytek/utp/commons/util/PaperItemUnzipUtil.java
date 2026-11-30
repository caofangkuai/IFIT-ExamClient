/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.util.MD5Helper;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.commons.util.kernel.KernelUtil;
import java.io.File;
import java.nio.file.Paths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PaperItemUnzipUtil {
    private static final Logger LOGGER = LoggerFactory.getLogger(PaperItemUnzipUtil.class);

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean unzipPaperItem(String zipPath, String paperCode, String outputPath) {
        LOGGER.info("==================== \u5f00\u59cb\u89e3\u538b paperitem.zip ====================");
        LOGGER.info("ZIP\u8def\u5f84: {}", (Object)zipPath);
        LOGGER.info("PaperCode: {}", (Object)paperCode);
        LOGGER.info("\u8f93\u51fa\u76ee\u5f55: {}", (Object)outputPath);
        try {
            int n;
            File[] fileArray;
            boolean success;
            block12: {
                if (StringUtils.isNullOrEmpty(zipPath).booleanValue() || StringUtils.isNullOrEmpty(paperCode).booleanValue()) {
                    LOGGER.error("\u53c2\u6570\u4e0d\u80fd\u4e3a\u7a7a: zipPath={}, paperCode={}", (Object)zipPath, (Object)paperCode);
                    return false;
                }
                File zipFile = new File(zipPath);
                if (!zipFile.exists()) {
                    LOGGER.error("ZIP\u6587\u4ef6\u4e0d\u5b58\u5728: {}", (Object)zipPath);
                    return false;
                }
                LOGGER.info("ZIP\u6587\u4ef6\u5927\u5c0f: {} MB", (Object)((double)zipFile.length() / 1024.0 / 1024.0));
                String paperCodeMd5 = MD5Helper.getMD5(paperCode);
                if (StringUtils.isNullOrEmpty(paperCodeMd5).booleanValue()) {
                    LOGGER.error("\u8ba1\u7b97 paperCode \u7684 MD5 \u5931\u8d25");
                    return false;
                }
                String salt = paperCodeMd5.length() > 6 ? paperCodeMd5.substring(0, 6) : paperCodeMd5;
                LOGGER.info("PaperCode MD5: {}", (Object)paperCodeMd5);
                LOGGER.info("Salt: {}", (Object)salt);
                LOGGER.info("\u6b63\u5728\u751f\u6210\u89e3\u538b\u5bc6\u7801...");
                String password = KernelUtil.encryptSecretKey(paperCode, salt);
                if (StringUtils.isNullOrEmpty(password).booleanValue()) {
                    LOGGER.error("\u5bc6\u7801\u751f\u6210\u5931\u8d25\uff01\u53ef\u80fd\u539f\u56e0:");
                    LOGGER.error("  1. UTKernel \u52a8\u6001\u5e93\u672a\u52a0\u8f7d\uff08\u68c0\u67e5 Tools/Kernel/UTKernel.dll \u6216 UTKernel.so\uff09");
                    LOGGER.error("  2. paperCode \u6216 salt \u53c2\u6570\u9519\u8bef");
                    return false;
                }
                LOGGER.info("\u5bc6\u7801\u751f\u6210\u6210\u529f\uff08\u957f\u5ea6: {}\uff09", (Object)password.length());
                File outputDir = new File(outputPath);
                if (!outputDir.exists()) {
                    boolean created = outputDir.mkdirs();
                    if (!created) {
                        LOGGER.error("\u521b\u5efa\u8f93\u51fa\u76ee\u5f55\u5931\u8d25: {}", (Object)outputPath);
                        return false;
                    }
                    LOGGER.info("\u8f93\u51fa\u76ee\u5f55\u5df2\u521b\u5efa: {}", (Object)outputPath);
                }
                LOGGER.info("\u5f00\u59cb\u89e3\u538b\uff0c\u8bf7\u7a0d\u5019...");
                long startTime = System.currentTimeMillis();
                success = KernelUtil.unCompress(zipPath, outputPath, password);
                long elapsed = System.currentTimeMillis() - startTime;
                if (success) {
                    LOGGER.info("==================== \u89e3\u538b\u6210\u529f ====================");
                    LOGGER.info("\u8017\u65f6: {} ms ({} \u79d2)", (Object)elapsed, (Object)((double)elapsed / 1000.0));
                    LOGGER.info("\u8f93\u51fa\u76ee\u5f55: {}", (Object)outputPath);
                    File[] files = outputDir.listFiles();
                    if (files != null && files.length > 0) {
                        LOGGER.info("\u89e3\u538b\u540e\u7684\u6587\u4ef6/\u76ee\u5f55\uff08\u5171 {} \u4e2a\uff09:", (Object)files.length);
                        fileArray = files;
                        n = fileArray.length;
                        break block12;
                    } else {
                        LOGGER.warn("\u8f93\u51fa\u76ee\u5f55\u4e3a\u7a7a\uff0c\u53ef\u80fd\u89e3\u538b\u5931\u8d25");
                        return false;
                    }
                }
                LOGGER.error("==================== \u89e3\u538b\u5931\u8d25 ====================");
                LOGGER.error("\u53ef\u80fd\u539f\u56e0:");
                LOGGER.error("  1. \u5bc6\u7801\u9519\u8bef\uff08paperCode \u4e0d\u5339\u914d\uff09");
                LOGGER.error("  2. ZIP \u6587\u4ef6\u635f\u574f");
                LOGGER.error("  3. UTKernel.exe/dll \u6267\u884c\u5931\u8d25");
                LOGGER.error("  4. \u8f93\u51fa\u76ee\u5f55\u6743\u9650\u4e0d\u8db3");
                return success;
            }
            for (int i = 0; i < n; ++i) {
                File file = fileArray[i];
                LOGGER.info("  - {}{}", (Object)file.getName(), (Object)(file.isDirectory() ? "/" : ""));
            }
            return success;
        }
        catch (Exception e) {
            LOGGER.error("\u89e3\u538b\u8fc7\u7a0b\u4e2d\u53d1\u751f\u5f02\u5e38: {}", (Object)e.getMessage(), (Object)e);
            return false;
        }
    }

    public static boolean unzipPaperItemWithSalt(String zipPath, String paperCode, String salt, String outputPath) {
        LOGGER.info("==================== \u5f00\u59cb\u89e3\u538b paperitem.zip\uff08\u4f7f\u7528\u6570\u636e\u5e93 salt\uff09 ====================");
        LOGGER.info("ZIP\u8def\u5f84: {}", (Object)zipPath);
        LOGGER.info("PaperCode: {}", (Object)paperCode);
        LOGGER.info("Salt\uff08\u6765\u81ea\u6570\u636e\u5e93\uff09: {}", (Object)salt);
        LOGGER.info("\u8f93\u51fa\u76ee\u5f55: {}", (Object)outputPath);
        try {
            if (StringUtils.isNullOrEmpty(zipPath).booleanValue() || StringUtils.isNullOrEmpty(paperCode).booleanValue() || StringUtils.isNullOrEmpty(salt).booleanValue()) {
                LOGGER.error("\u53c2\u6570\u4e0d\u80fd\u4e3a\u7a7a: zipPath={}, paperCode={}, salt={}", zipPath, paperCode, salt);
                return false;
            }
            File zipFile = new File(zipPath);
            if (!zipFile.exists()) {
                LOGGER.error("ZIP\u6587\u4ef6\u4e0d\u5b58\u5728: {}", (Object)zipPath);
                return false;
            }
            LOGGER.info("ZIP\u6587\u4ef6\u5927\u5c0f: {} MB", (Object)((double)zipFile.length() / 1024.0 / 1024.0));
            LOGGER.info("\u6b63\u5728\u751f\u6210\u89e3\u538b\u5bc6\u7801\uff08\u4f7f\u7528\u6570\u636e\u5e93 salt\uff09...");
            String password = KernelUtil.encryptSecretKey(paperCode, salt);
            if (StringUtils.isNullOrEmpty(password).booleanValue()) {
                LOGGER.error("\u5bc6\u7801\u751f\u6210\u5931\u8d25\uff01");
                return false;
            }
            LOGGER.info("\u5bc6\u7801\u751f\u6210\u6210\u529f\uff08\u957f\u5ea6: {}\uff09", (Object)password.length());
            File outputDir = new File(outputPath);
            if (!outputDir.exists()) {
                boolean created = outputDir.mkdirs();
                if (!created) {
                    LOGGER.error("\u521b\u5efa\u8f93\u51fa\u76ee\u5f55\u5931\u8d25: {}", (Object)outputPath);
                    return false;
                }
                LOGGER.info("\u8f93\u51fa\u76ee\u5f55\u5df2\u521b\u5efa: {}", (Object)outputPath);
            }
            LOGGER.info("\u5f00\u59cb\u89e3\u538b\uff0c\u8bf7\u7a0d\u5019...");
            long startTime = System.currentTimeMillis();
            boolean success = KernelUtil.unCompress(zipPath, outputPath, password);
            long elapsed = System.currentTimeMillis() - startTime;
            if (success) {
                LOGGER.info("==================== \u89e3\u538b\u6210\u529f ====================");
                LOGGER.info("\u8017\u65f6: {} ms ({} \u79d2)", (Object)elapsed, (Object)((double)elapsed / 1000.0));
                LOGGER.info("\u8f93\u51fa\u76ee\u5f55: {}", (Object)outputPath);
                File[] files = outputDir.listFiles();
                if (files != null && files.length > 0) {
                    LOGGER.info("\u89e3\u538b\u540e\u7684\u6587\u4ef6/\u76ee\u5f55\uff08\u5171 {} \u4e2a\uff09:", (Object)files.length);
                    for (File file : files) {
                        LOGGER.info("  - {}{}", (Object)file.getName(), (Object)(file.isDirectory() ? "/" : ""));
                    }
                }
            } else {
                LOGGER.error("==================== \u89e3\u538b\u5931\u8d25 ====================");
            }
            return success;
        }
        catch (Exception e) {
            LOGGER.error("\u89e3\u538b\u8fc7\u7a0b\u4e2d\u53d1\u751f\u5f02\u5e38: {}", (Object)e.getMessage(), (Object)e);
            return false;
        }
    }

    public static boolean unzipPaperItemFromDatabase(String zipPath, String paperCode, String outputPath, String dbPassword) {
        LOGGER.info("==================== \u4ece\u6570\u636e\u5e93\u67e5\u8be2\u8bd5\u5377\u4fe1\u606f\u5e76\u89e3\u538b ====================");
        try {
            LOGGER.warn("\u6b64\u65b9\u6cd5\u9700\u8981\u6570\u636e\u5e93\u8bbf\u95ee\uff0c\u5efa\u8bae\u901a\u8fc7 Spring \u670d\u52a1\u8c03\u7528");
            LOGGER.warn("\u5982\u679c\u662f\u72ec\u7acb\u6d4b\u8bd5\uff0c\u8bf7\u4f7f\u7528 unzipPaperItem() \u6216 unzipPaperItemWithSalt() \u65b9\u6cd5");
            return false;
        }
        catch (Exception e) {
            LOGGER.error("\u89e3\u538b\u8fc7\u7a0b\u4e2d\u53d1\u751f\u5f02\u5e38: {}", (Object)e.getMessage(), (Object)e);
            return false;
        }
    }

    public static void main(String[] args) {
        String kernelPath;
        File kernelFile;
        System.out.println("==========================================================");
        System.out.println("          paperitem.zip \u89e3\u538b\u5de5\u5177");
        System.out.println("==========================================================");
        System.out.println();
        String zipPath = "C:\\Users\\zthuang5\\Desktop\\\u65b0\u5efa\u6587\u4ef6\u5939 (6)\\paperitem.zip";
        String paperCode = "prod_jk_sj_2512240000017";
        String outputPath = "C:\\Users\\zthuang5\\Desktop\\\u65b0\u5efa\u6587\u4ef6\u5939 (7)";
        String saltFromDatabase = null;
        System.out.println("\u914d\u7f6e\u4fe1\u606f:");
        System.out.println("  ZIP\u8def\u5f84: " + zipPath);
        System.out.println("  PaperCode: " + paperCode);
        System.out.println("  \u8f93\u51fa\u76ee\u5f55: " + outputPath);
        System.out.println();
        if (zipPath.contains("your-paper-id") || paperCode.equals("PaperCode_12345")) {
            System.err.println("\u9519\u8bef\uff1a\u8bf7\u5148\u4fee\u6539 main \u65b9\u6cd5\u4e2d\u7684\u914d\u7f6e\u53c2\u6570\uff01");
            System.err.println("\u9700\u8981\u4fee\u6539:");
            System.err.println("  1. zipPath - paperitem.zip \u7684\u5b9e\u9645\u8def\u5f84");
            System.err.println("  2. paperCode - \u5b9e\u9645\u7684\u8bd5\u5377\u4ee3\u7801");
            System.err.println("  3. outputPath - \u89e3\u538b\u8f93\u51fa\u76ee\u5f55\uff08\u53ef\u9009\uff09");
            System.exit(1);
        }
        if (!(kernelFile = new File(kernelPath = Paths.get(Constants.ResourceContants.TOOLS_PATH, "Kernel", "UTKernel" + Constants.ENGINE_SUFFIX).toString())).exists()) {
            System.err.println("\u9519\u8bef\uff1aUTKernel \u52a8\u6001\u5e93\u4e0d\u5b58\u5728: " + kernelPath);
            System.err.println("\u8bf7\u786e\u4fdd Tools/Kernel/ \u76ee\u5f55\u4e0b\u5b58\u5728\u5bf9\u5e94\u7684\u52a8\u6001\u5e93\u6587\u4ef6");
            System.exit(1);
        }
        System.out.println("UTKernel \u52a8\u6001\u5e93: " + kernelPath);
        System.out.println();
        boolean success = saltFromDatabase != null && !saltFromDatabase.isEmpty() ? PaperItemUnzipUtil.unzipPaperItemWithSalt(zipPath, paperCode, saltFromDatabase, outputPath) : PaperItemUnzipUtil.unzipPaperItem(zipPath, paperCode, outputPath);
        System.out.println();
        if (success) {
            System.out.println("\u2713 \u89e3\u538b\u6210\u529f\uff01");
            System.out.println("\u8f93\u51fa\u76ee\u5f55: " + outputPath);
        } else {
            System.err.println("\u2717 \u89e3\u538b\u5931\u8d25\uff01");
            System.err.println("\u8bf7\u67e5\u770b\u4e0a\u65b9\u7684\u9519\u8bef\u65e5\u5fd7\u6392\u67e5\u539f\u56e0");
            System.exit(1);
        }
    }
}

