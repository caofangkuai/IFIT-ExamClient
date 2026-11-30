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
        LOGGER.info("==================== 开始解压 paperitem.zip ====================");
        LOGGER.info("ZIP路径: {}", (Object)zipPath);
        LOGGER.info("PaperCode: {}", (Object)paperCode);
        LOGGER.info("输出目录: {}", (Object)outputPath);
        try {
            int n;
            File[] fileArray;
            boolean success;
            block12: {
                if (StringUtils.isNullOrEmpty(zipPath).booleanValue() || StringUtils.isNullOrEmpty(paperCode).booleanValue()) {
                    LOGGER.error("参数不能为空: zipPath={}, paperCode={}", (Object)zipPath, (Object)paperCode);
                    return false;
                }
                File zipFile = new File(zipPath);
                if (!zipFile.exists()) {
                    LOGGER.error("ZIP文件不存在: {}", (Object)zipPath);
                    return false;
                }
                LOGGER.info("ZIP文件大小: {} MB", (Object)((double)zipFile.length() / 1024.0 / 1024.0));
                String paperCodeMd5 = MD5Helper.getMD5(paperCode);
                if (StringUtils.isNullOrEmpty(paperCodeMd5).booleanValue()) {
                    LOGGER.error("计算 paperCode 的 MD5 失败");
                    return false;
                }
                String salt = paperCodeMd5.length() > 6 ? paperCodeMd5.substring(0, 6) : paperCodeMd5;
                LOGGER.info("PaperCode MD5: {}", (Object)paperCodeMd5);
                LOGGER.info("Salt: {}", (Object)salt);
                LOGGER.info("正在生成解压密码...");
                String password = KernelUtil.encryptSecretKey(paperCode, salt);
                if (StringUtils.isNullOrEmpty(password).booleanValue()) {
                    LOGGER.error("密码生成失败！可能原因:");
                    LOGGER.error("  1. UTKernel 动态库未加载（检查 Tools/Kernel/UTKernel.dll 或 UTKernel.so）");
                    LOGGER.error("  2. paperCode 或 salt 参数错误");
                    return false;
                }
                LOGGER.info("密码生成成功（长度: {}）", (Object)password.length());
                File outputDir = new File(outputPath);
                if (!outputDir.exists()) {
                    boolean created = outputDir.mkdirs();
                    if (!created) {
                        LOGGER.error("创建输出目录失败: {}", (Object)outputPath);
                        return false;
                    }
                    LOGGER.info("输出目录已创建: {}", (Object)outputPath);
                }
                LOGGER.info("开始解压，请稍候...");
                long startTime = System.currentTimeMillis();
                success = KernelUtil.unCompress(zipPath, outputPath, password);
                long elapsed = System.currentTimeMillis() - startTime;
                if (success) {
                    LOGGER.info("==================== 解压成功 ====================");
                    LOGGER.info("耗时: {} ms ({} 秒)", (Object)elapsed, (Object)((double)elapsed / 1000.0));
                    LOGGER.info("输出目录: {}", (Object)outputPath);
                    File[] files = outputDir.listFiles();
                    if (files != null && files.length > 0) {
                        LOGGER.info("解压后的文件/目录（共 {} 个）:", (Object)files.length);
                        fileArray = files;
                        n = fileArray.length;
                        break block12;
                    } else {
                        LOGGER.warn("输出目录为空，可能解压失败");
                        return false;
                    }
                }
                LOGGER.error("==================== 解压失败 ====================");
                LOGGER.error("可能原因:");
                LOGGER.error("  1. 密码错误（paperCode 不匹配）");
                LOGGER.error("  2. ZIP 文件损坏");
                LOGGER.error("  3. UTKernel.exe/dll 执行失败");
                LOGGER.error("  4. 输出目录权限不足");
                return success;
            }
            for (int i = 0; i < n; ++i) {
                File file = fileArray[i];
                LOGGER.info("  - {}{}", (Object)file.getName(), (Object)(file.isDirectory() ? "/" : ""));
            }
            return success;
        }
        catch (Exception e) {
            LOGGER.error("解压过程中发生异常: {}", (Object)e.getMessage(), (Object)e);
            return false;
        }
    }

    public static boolean unzipPaperItemWithSalt(String zipPath, String paperCode, String salt, String outputPath) {
        LOGGER.info("==================== 开始解压 paperitem.zip（使用数据库 salt） ====================");
        LOGGER.info("ZIP路径: {}", (Object)zipPath);
        LOGGER.info("PaperCode: {}", (Object)paperCode);
        LOGGER.info("Salt（来自数据库）: {}", (Object)salt);
        LOGGER.info("输出目录: {}", (Object)outputPath);
        try {
            if (StringUtils.isNullOrEmpty(zipPath).booleanValue() || StringUtils.isNullOrEmpty(paperCode).booleanValue() || StringUtils.isNullOrEmpty(salt).booleanValue()) {
                LOGGER.error("参数不能为空: zipPath={}, paperCode={}, salt={}", zipPath, paperCode, salt);
                return false;
            }
            File zipFile = new File(zipPath);
            if (!zipFile.exists()) {
                LOGGER.error("ZIP文件不存在: {}", (Object)zipPath);
                return false;
            }
            LOGGER.info("ZIP文件大小: {} MB", (Object)((double)zipFile.length() / 1024.0 / 1024.0));
            LOGGER.info("正在生成解压密码（使用数据库 salt）...");
            String password = KernelUtil.encryptSecretKey(paperCode, salt);
            if (StringUtils.isNullOrEmpty(password).booleanValue()) {
                LOGGER.error("密码生成失败！");
                return false;
            }
            LOGGER.info("密码生成成功（长度: {}）", (Object)password.length());
            File outputDir = new File(outputPath);
            if (!outputDir.exists()) {
                boolean created = outputDir.mkdirs();
                if (!created) {
                    LOGGER.error("创建输出目录失败: {}", (Object)outputPath);
                    return false;
                }
                LOGGER.info("输出目录已创建: {}", (Object)outputPath);
            }
            LOGGER.info("开始解压，请稍候...");
            long startTime = System.currentTimeMillis();
            boolean success = KernelUtil.unCompress(zipPath, outputPath, password);
            long elapsed = System.currentTimeMillis() - startTime;
            if (success) {
                LOGGER.info("==================== 解压成功 ====================");
                LOGGER.info("耗时: {} ms ({} 秒)", (Object)elapsed, (Object)((double)elapsed / 1000.0));
                LOGGER.info("输出目录: {}", (Object)outputPath);
                File[] files = outputDir.listFiles();
                if (files != null && files.length > 0) {
                    LOGGER.info("解压后的文件/目录（共 {} 个）:", (Object)files.length);
                    for (File file : files) {
                        LOGGER.info("  - {}{}", (Object)file.getName(), (Object)(file.isDirectory() ? "/" : ""));
                    }
                }
            } else {
                LOGGER.error("==================== 解压失败 ====================");
            }
            return success;
        }
        catch (Exception e) {
            LOGGER.error("解压过程中发生异常: {}", (Object)e.getMessage(), (Object)e);
            return false;
        }
    }

    public static boolean unzipPaperItemFromDatabase(String zipPath, String paperCode, String outputPath, String dbPassword) {
        LOGGER.info("==================== 从数据库查询试卷信息并解压 ====================");
        try {
            LOGGER.warn("此方法需要数据库访问，建议通过 Spring 服务调用");
            LOGGER.warn("如果是独立测试，请使用 unzipPaperItem() 或 unzipPaperItemWithSalt() 方法");
            return false;
        }
        catch (Exception e) {
            LOGGER.error("解压过程中发生异常: {}", (Object)e.getMessage(), (Object)e);
            return false;
        }
    }

    public static void main(String[] args) {
        String kernelPath;
        File kernelFile;
        System.out.println("==========================================================");
        System.out.println("          paperitem.zip 解压工具");
        System.out.println("==========================================================");
        System.out.println();
        String zipPath = "C:\\Users\\zthuang5\\Desktop\\新建文件夹 (6)\\paperitem.zip";
        String paperCode = "prod_jk_sj_2512240000017";
        String outputPath = "C:\\Users\\zthuang5\\Desktop\\新建文件夹 (7)";
        String saltFromDatabase = null;
        System.out.println("配置信息:");
        System.out.println("  ZIP路径: " + zipPath);
        System.out.println("  PaperCode: " + paperCode);
        System.out.println("  输出目录: " + outputPath);
        System.out.println();
        if (zipPath.contains("your-paper-id") || paperCode.equals("PaperCode_12345")) {
            System.err.println("错误：请先修改 main 方法中的配置参数！");
            System.err.println("需要修改:");
            System.err.println("  1. zipPath - paperitem.zip 的实际路径");
            System.err.println("  2. paperCode - 实际的试卷代码");
            System.err.println("  3. outputPath - 解压输出目录（可选）");
            System.exit(1);
        }
        if (!(kernelFile = new File(kernelPath = Paths.get(Constants.ResourceContants.TOOLS_PATH, "Kernel", "UTKernel" + Constants.ENGINE_SUFFIX).toString())).exists()) {
            System.err.println("错误：UTKernel 动态库不存在: " + kernelPath);
            System.err.println("请确保 Tools/Kernel/ 目录下存在对应的动态库文件");
            System.exit(1);
        }
        System.out.println("UTKernel 动态库: " + kernelPath);
        System.out.println();
        boolean success = saltFromDatabase != null && !saltFromDatabase.isEmpty() ? PaperItemUnzipUtil.unzipPaperItemWithSalt(zipPath, paperCode, saltFromDatabase, outputPath) : PaperItemUnzipUtil.unzipPaperItem(zipPath, paperCode, outputPath);
        System.out.println();
        if (success) {
            System.out.println("✓ 解压成功！");
            System.out.println("输出目录: " + outputPath);
        } else {
            System.err.println("✗ 解压失败！");
            System.err.println("请查看上方的错误日志排查原因");
            System.exit(1);
        }
    }
}

