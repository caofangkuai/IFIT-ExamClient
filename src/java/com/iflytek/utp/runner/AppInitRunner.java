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
            log.info("local.db3\u6587\u4ef6\u8def\u5f84\uff1a{}", (Object)Paths.get(System.getenv("APPDATA"), "utp", "local.db3"));
        } else {
            log.info("local.db3\u6587\u4ef6\u8def\u5f84\uff1a{}", (Object)Paths.get(System.getenv("HOME"), ".ustp", "local.db3"));
        }
        this.redissonClient.getMap("local_allclient").delete();
        this.clientsService.getAllClientMap();
        String currVersion = this.getCurVersion();
        clientVersionBucket.set(currVersion);
        log.info("\u5f53\u524d\u5ba2\u6237\u7aef\u7248\u672c\u53f7\uff1a{}", (Object)currVersion);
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
            throw new BusinessError("bat\u6587\u4ef6\u751f\u6210\u9519\u8bef\uff01");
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
        log.debug("\u5f00\u59cb\u83b7\u53d6\u5ba2\u6237\u7aef\u7248\u672c\u53f7\uff0c\u5f53\u524d\u7cfb\u7edf\uff1a{}", (Object)Constants.SYSTEM);
        try {
            if (Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
                log.debug("\u5c1d\u8bd5\u4ece\u53ef\u6267\u884c\u6587\u4ef6\u83b7\u53d6\u7248\u672c\u4fe1\u606f\uff1a{}", (Object)Constants.ResourceContants.LAUNCH_PATH);
                int versionInfoSize = Version.INSTANCE.GetFileVersionInfoSize(Constants.ResourceContants.LAUNCH_PATH, null);
                if (versionInfoSize == 0) {
                    int hr = Kernel32.INSTANCE.GetLastError();
                    log.warn("\u65e0\u6cd5\u83b7\u53d6\u7248\u672c\u4fe1\u606f\u5927\u5c0f\uff08\u9519\u8bef\u4ee3\u7801: {}\uff09\uff0c\u5c1d\u8bd5\u964d\u7ea7\u65b9\u6848", (Object)hr);
                } else {
                    Memory buffer = new Memory(versionInfoSize);
                    if (!Version.INSTANCE.GetFileVersionInfo(Constants.ResourceContants.LAUNCH_PATH, 0, versionInfoSize, buffer)) {
                        log.warn("\u65e0\u6cd5\u83b7\u53d6\u7248\u672c\u4fe1\u606f\uff0c\u5c1d\u8bd5\u964d\u7ea7\u65b9\u6848");
                    } else {
                        PointerByReference lplpBuffer = new PointerByReference();
                        IntByReference puLen = new IntByReference();
                        if (!Version.INSTANCE.VerQueryValue(buffer, "\\VarFileInfo\\Translation", lplpBuffer, puLen) || lplpBuffer.getValue() == null) {
                            log.warn("\u65e0\u6cd5\u67e5\u8be2\u7ffb\u8bd1\u5217\u8868\uff0c\u5c1d\u8bd5\u964d\u7ea7\u65b9\u6848");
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
                                log.debug("\u6210\u529f\u4ece\u53ef\u6267\u884c\u6587\u4ef6\u83b7\u53d6\u7248\u672c\u53f7\uff1a{}", (Object)version);
                            } else {
                                log.warn("\u65e0\u6cd5\u67e5\u8be2\u6587\u4ef6\u7248\u672c\u5b57\u7b26\u4e32\uff0c\u5c1d\u8bd5\u964d\u7ea7\u65b9\u6848");
                            }
                        }
                    }
                }
            }
            if (StringUtils.isNullOrEmpty(version).booleanValue()) {
                log.debug("\u5c1d\u8bd5\u4ece Redis APP_CONFIG \u83b7\u53d6\u7248\u672c\u53f7");
                RMap map = this.redissonClient.getMap("appConfig");
                Object clientVersion = map.get("ClientVersion");
                if (clientVersion instanceof String) {
                    version = (String)clientVersion;
                    log.debug("\u6210\u529f\u4ece\u914d\u7f6e\u83b7\u53d6\u7248\u672c\u53f7\uff1a{}", (Object)version);
                } else {
                    log.warn("\u65e0\u6cd5\u83b7\u53d6\u5ba2\u6237\u7aef\u7248\u672c\u53f7\uff0c\u6240\u6709\u65b9\u6cd5\u5747\u5931\u8d25");
                }
            }
        }
        catch (Exception e) {
            log.error("\u83b7\u53d6\u7248\u672c\u53f7\u65f6\u53d1\u751f\u5f02\u5e38\uff0c\u6240\u6709\u65b9\u6cd5\u5747\u5931\u8d25\uff1a{}", (Object)e.getMessage(), (Object)e);
        }
        return version;
    }
}

