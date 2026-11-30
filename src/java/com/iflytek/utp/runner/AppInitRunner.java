/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.runner;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.config.MkConfig;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.FileUtils;
import com.iflytek.utp.commons.util.SqlliteLibraryLoadHelper;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.commons.util.kernel.ActivationLibMgr;
import com.iflytek.utp.commons.util.kernel.KernelUtil;
import com.iflytek.utp.dao.ConfigDao;
import com.iflytek.utp.service.ExamClientsService;
import com.sun.jna.Memory;
import com.sun.jna.Pointer;
import com.sun.jna.platform.win32.Kernel32;
import com.sun.jna.platform.win32.Version;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.PointerByReference;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.TimeZone;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.redisson.api.RBucket;
import org.redisson.api.RMap;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(value=1)
public class AppInitRunner
implements CommandLineRunner {
    private static final Logger log = LoggerFactory.getLogger(AppInitRunner.class);
    @Value(value="${examInfo.password:4ffc5d437e684c0087429dcb95c557fb}")
    private String examInfoPassword;
    @Autowired
    private RedissonClient redissonClient;
    @Autowired
    private ExamClientsService clientsService;
    @Autowired
    private ConfigDao configDao;
    private static final ThreadPoolExecutor executorService = new ThreadPoolExecutor(1, 1, 10L, TimeUnit.SECONDS, new ArrayBlockingQueue<Runnable>(1), new ThreadPoolExecutor.DiscardOldestPolicy());

    @Override
    public void run(String ... args) {
        executorService.submit(() -> {
            try {
                this.doRun();
            }
            catch (IOException e) {
                e.printStackTrace();
            }
        });
        if (Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
            System.setProperty("jna.encoding", "GBK");
        } else {
            System.setProperty("jna.encoding", "utf-8");
            KernelUtil.isDongleExist();
        }
        this.setStanderTimeZone();
        SqlliteLibraryLoadHelper.init();
        MkConfig.actInitState = ActivationLibMgr.InitActAuth();
        RBucket<String> clientVersionBucket = this.redissonClient.getBucket("ClientVersion");
        clientVersionBucket.delete();
        if (Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
            log.info("local.db3文件路径：{}", (Object)Paths.get(System.getenv("APPDATA"), "utp", "local.db3"));
        } else {
            log.info("local.db3文件路径：{}", (Object)Paths.get(System.getenv("HOME"), ".ustp", "local.db3"));
        }
        this.redissonClient.getMap("local_allclient").delete();
        this.clientsService.getAllClientMap();
        String currVersion = this.getCurVersion();
        clientVersionBucket.set(currVersion);
        log.info("当前客户端版本号：{}", (Object)currVersion);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void doRun() throws IOException {
        File configFile = new File(Constants.ResourceContants.APP_CONFIG_FILE);
        if (configFile.exists()) {
            try (FileInputStream in = null;){
                byte[] fileContent = new byte[(int)configFile.length()];
                in = new FileInputStream(configFile);
                in.read(fileContent);
                in.close();
                JSONObject mConfig = JSON.parseObject(new String(fileContent, "UTF-8"));
                RMap<String, Object> map = this.redissonClient.getMap("appConfig");
                map.putAll(mConfig);
            }
        }
        String clientPath = Constants.ResourceContants.RESOURCES_CLIENT_SETUP;
        this.redissonClient.getBucket("examClientSilence").delete();
        RMap map = this.redissonClient.getMap("appConfig");
        String ip = null;
        String destPath = null;
        if (map.get("ExamServerIP") != null) {
            ip = (String)map.get("ExamServerIP");
        }
        if (map.get("ExamInstallPath") != null) {
            destPath = (String)map.get("ExamInstallPath");
        }
        String periodType = null;
        if (map.get("PeriodType") != null) {
            periodType = (String)map.get("PeriodType");
        }
        String batName = "set.bat";
        if (!(FileUtils.writeConfig(clientPath + "config.txt", ip, destPath) && FileUtils.writeBat(batName, Constants.ResourceContants.RESOURCES_UTINSTALLER, periodType) && FileUtils.runbat(batName, Constants.ResourceContants.RESOURCES_UTINSTALLER))) {
            throw new BusinessError("bat文件生成错误！");
        }
        this.redissonClient.getBucket("examClientSilence").set("ok");
    }

    private void setStanderTimeZone() {
        TimeZone defaultTimeZone = TimeZone.getDefault();
        String timeZoneID = defaultTimeZone.getID();
        if (timeZoneID.equals("Asia/Shanghai")) {
            return;
        }
        TimeZone.setDefault(TimeZone.getTimeZone("Asia/Shanghai"));
        try {
            if (Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
                boolean tzutilExists;
                Process process = Runtime.getRuntime().exec("tzutil.exe /?");
                boolean bl = tzutilExists = process.waitFor() == 0;
                if (tzutilExists) {
                    String timezone = "China Standard Time";
                    String command = "tzutil.exe /s \"" + timezone + "\"";
                    Runtime.getRuntime().exec(command);
                }
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getCurVersion() {
        String version = "";
        log.debug("开始获取客户端版本号，当前系统：{}", (Object)Constants.SYSTEM);
        try {
            if (Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
                log.debug("尝试从可执行文件获取版本信息：{}", (Object)Constants.ResourceContants.LAUNCH_PATH);
                int versionInfoSize = Version.INSTANCE.GetFileVersionInfoSize(Constants.ResourceContants.LAUNCH_PATH, null);
                if (versionInfoSize == 0) {
                    int hr = Kernel32.INSTANCE.GetLastError();
                    log.warn("无法获取版本信息大小（错误代码: {}），尝试降级方案", (Object)hr);
                } else {
                    Memory buffer = new Memory(versionInfoSize);
                    if (!Version.INSTANCE.GetFileVersionInfo(Constants.ResourceContants.LAUNCH_PATH, 0, versionInfoSize, buffer)) {
                        log.warn("无法获取版本信息，尝试降级方案");
                    } else {
                        PointerByReference lplpBuffer = new PointerByReference();
                        IntByReference puLen = new IntByReference();
                        if (!Version.INSTANCE.VerQueryValue(buffer, "\\VarFileInfo\\Translation", lplpBuffer, puLen) || lplpBuffer.getValue() == null) {
                            log.warn("无法查询翻译列表，尝试降级方案");
                        } else {
                            PointerByReference versionInfoPtr;
                            int langCodePage = lplpBuffer.getValue().getInt(0L);
                            int langID = langCodePage & 0xFFFF;
                            int codePage = langCodePage >> 16 & 0xFFFF;
                            String langCode = String.format("%04X%04X", langID, codePage);
                            String subBlock = "\\StringFileInfo\\" + langCode + "\\FileVersion";
                            if (Version.INSTANCE.VerQueryValue(buffer, subBlock, versionInfoPtr = new PointerByReference(), puLen) && puLen.getValue() > 0 && versionInfoPtr.getValue() != null) {
                                Pointer pointer = versionInfoPtr.getValue();
                                version = pointer.getWideString(0L);
                                log.debug("成功从可执行文件获取版本号：{}", (Object)version);
                            } else {
                                log.warn("无法查询文件版本字符串，尝试降级方案");
                            }
                        }
                    }
                }
            }
            if (StringUtils.isNullOrEmpty(version).booleanValue()) {
                log.debug("尝试从 Redis APP_CONFIG 获取版本号");
                RMap map = this.redissonClient.getMap("appConfig");
                Object clientVersion = map.get("ClientVersion");
                if (clientVersion instanceof String) {
                    version = (String)clientVersion;
                    log.debug("成功从配置获取版本号：{}", (Object)version);
                } else {
                    log.warn("无法获取客户端版本号，所有方法均失败");
                }
            }
        }
        catch (Exception e) {
            log.error("获取版本号时发生异常，所有方法均失败：{}", (Object)e.getMessage(), (Object)e);
        }
        return version;
    }
}

