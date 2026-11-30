/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.common.WebsocketMsg;
import com.iflytek.utp.commons.config.MkConfig;
import com.iflytek.utp.commons.enums.ClientState;
import com.iflytek.utp.commons.enums.SocketCommand;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.DateUtils;
import com.iflytek.utp.commons.util.MD5Helper;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.commons.util.Zip4jUtils;
import com.iflytek.utp.commons.util.kernel.KernelUtil;
import com.iflytek.utp.dao.ConfigDao;
import com.iflytek.utp.dao.ExamBatchDao;
import com.iflytek.utp.dao.ExamClientsDao;
import com.iflytek.utp.dao.ExamInfoDao;
import com.iflytek.utp.dao.PaperDao;
import com.iflytek.utp.dao.StudentReportDao;
import com.iflytek.utp.dao.dto.ItemListDto;
import com.iflytek.utp.dao.pojo.Client;
import com.iflytek.utp.dao.pojo.ExamBatch;
import com.iflytek.utp.dao.pojo.ExamClient;
import com.iflytek.utp.dao.pojo.ExamInfoPaper;
import com.iflytek.utp.dao.pojo.ExamineeInfo;
import com.iflytek.utp.dao.pojo.PaperList;
import com.iflytek.utp.dao.pojo.ResourceInfo;
import com.iflytek.utp.dao.pojo.StudentReportInfo;
import com.iflytek.utp.dao.vo.DownloadPaperVo;
import com.iflytek.utp.dao.vo.EcpStateVo;
import com.iflytek.utp.dao.vo.ExamConfigVo;
import com.iflytek.utp.dao.vo.ExamStateVo;
import com.iflytek.utp.dao.vo.StartupInfoVo;
import com.iflytek.utp.service.ExamClientRestartGuard;
import com.iflytek.utp.service.ExamClientsService;
import com.iflytek.utp.service.MonitorService;
import com.iflytek.utp.service.PaperService;
import com.iflytek.utp.service.TaskService;
import com.iflytek.utp.service.socketIo.MessageEventHandler;
import io.netty.util.internal.StringUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletResponse;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.collections4.MapUtils;
import org.apache.commons.compress.utils.Lists;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.StringUtils;
import org.joda.time.DateTime;
import org.redisson.api.RBucket;
import org.redisson.api.RMap;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ExamClientsServiceImpl
implements ExamClientsService {
    private static final Logger LOGGER = LoggerFactory.getLogger(ExamClientsServiceImpl.class);
    private static final ReentrantReadWriteLock lock = new ReentrantReadWriteLock();
    private static final ExecutorService DB_UPDATE_EXECUTOR = Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "db-ip-updater");
        t.setDaemon(true);
        return t;
    });
    @Autowired
    private ExamClientRestartGuard examClientRestartGuard;
    @Value(value="${client.maxseatcode}")
    private int MAX_ECPID;
    @Value(value="${client.largemaxseatcode}")
    private int LARGE_MAX_ECPID;
    @Value(value="${task.password:9290c9fe-3059-4651-a831-ae031801d523}")
    private String taskPassword;
    @Value(value="${examInfo.password:4ffc5d437e684c0087429dcb95c557fb}")
    private String examInfoPassword;
    @Value(value="${resource.password:d5bea6dcb7264e0c80350e3a58df5db4}")
    private String resourePassword;
    @Value(value="${downloadPaper.timeout}")
    private Integer downloadTimeout;
    @Autowired
    private RedissonClient redissonClient;
    @Autowired
    private ExamClientsDao examClientsDao;
    @Autowired
    private ExamBatchDao examBatchDao;
    @Autowired
    private PaperDao paperDao;
    @Autowired
    private ConfigDao configDao;
    @Autowired
    private StudentReportDao studentReportDao;
    @Autowired
    private MessageEventHandler messageEventHandler;
    @Autowired
    private MonitorService monitorService;
    @Autowired
    private TaskService taskService;
    @Autowired
    private PaperService paperService;
    @Autowired
    private ExamInfoDao examInfoDao;

    private String getTaskId() {
        RMap taskConfigs = this.redissonClient.getMap("task_configurations");
        Object taskIdObj = taskConfigs.get("TaskID");
        if (taskIdObj != null) {
            return taskIdObj.toString();
        }
        return this.configDao.getConfigByKey(this.examInfoPassword, PackagePathUtil.getExamInfoPath(), "TaskId");
    }

    @Override
    public synchronized RMap<String, Client> getAllClientMap() {
        RMap<String, Client> rMap = this.redissonClient.getMap("local_allclient");
        if (MapUtils.isEmpty(rMap)) {
            List<Client> allClients = this.examClientsDao.getAllClients();
            for (Client client : allClients) {
                rMap.put(client.getEcpKey(), client);
            }
        }
        return rMap;
    }

    @Override
    public synchronized Integer registClient(Client client) {
        Integer ok;
        RMap<String, Client> alClientMap = this.getAllClientMap();
        Client registedClient = alClientMap.get(client.getEcpKey());
        if (Objects.nonNull(registedClient)) {
            return registedClient.getEcpId();
        }
        Client localDbClient = this.examClientsDao.getClientByEcpKey(client.getEcpKey());
        if (localDbClient != null) {
            RMap<String, Client> rMap = this.redissonClient.getMap("local_allclient");
            rMap.put(localDbClient.getEcpKey(), localDbClient);
            return localDbClient.getEcpId();
        }
        int maxEcp = this.MAX_ECPID;
        if (MkConfig.largeSeatNum) {
            maxEcp = this.LARGE_MAX_ECPID;
        }
        if (null != client.getEcpId() && client.getEcpId() > 0 && client.getEcpId() <= maxEcp) {
            long count;
            if (MapUtils.isNotEmpty(alClientMap) && (count = alClientMap.values().stream().filter(c -> client.getEcpId().equals(c.getEcpId()) && !client.getEcpKey().equals(c.getEcpKey())).count()) > 0L) {
                throw new BusinessError((MkConfig.periodType.equals("1") ? "\u5b66\u751f\u673a" : "\u8003\u8bd5\u673a") + "\u53f7\u91cd\u590d\uff01");
            }
        } else {
            Integer maxEcpId = -1;
            if (MapUtils.isNotEmpty(alClientMap)) {
                Set ecpIds = alClientMap.values().stream().filter(c -> c.getEcpId() != null).map(Client::getEcpId).collect(Collectors.toSet());
                for (int i = 1; i <= maxEcp; ++i) {
                    if (ecpIds.contains(i)) continue;
                    maxEcpId = i;
                    break;
                }
            } else {
                maxEcpId = 1;
            }
            if (maxEcpId <= maxEcp && maxEcpId > 0) {
                client.setEcpId(maxEcpId);
            } else {
                throw new BusinessError(String.format("\u6ce8\u518c\u5931\u8d25\uff01" + (MkConfig.periodType.equals("1") ? "\u5b66\u751f" : "\u8003\u8bd5") + "\u53f7\u4e0d\u80fd\u8d85\u8fc7%d\uff01", maxEcp));
            }
        }
        if (client.getEcpRoomCode() == null) {
            client.setEcpRoomCode("1");
        }
        if ((ok = this.examClientsDao.registClient(client)) == 1) {
            alClientMap.put(client.getEcpKey(), client);
            return client.getEcpId();
        }
        throw new BusinessError("\u6ce8\u518c\u5931\u8d25\uff01");
    }

    @Override
    public synchronized Boolean clearClients(List<Client> clients) {
        if (this.examClientsDao.clearClients(clients).booleanValue()) {
            Set ecpKeys = clients.stream().map(Client::getEcpKey).collect(Collectors.toSet());
            List<Client> allClients = this.examClientsDao.getAllClients();
            List updateClients = allClients.stream().filter(c -> ecpKeys.contains(c.getEcpKey())).collect(Collectors.toList());
            RMap<String, Client> alClientMap = this.getAllClientMap();
            RMap map = this.redissonClient.getMap("ecpState");
            for (Client updateClient : updateClients) {
                alClientMap.put(updateClient.getEcpKey(), updateClient);
                map.remove(updateClient.getEcpKey());
                try {
                    WebsocketMsg<String> msg = new WebsocketMsg<String>(SocketCommand.RESET_CLIENT_NUMBER);
                    msg.setData("");
                    this.messageEventHandler.handlerSingleton(msg, updateClient.getEcpRoomCode(), updateClient.getEcpKey(), "agent");
                }
                catch (Exception exception) {}
            }
            return true;
        }
        return false;
    }

    @Override
    public synchronized Boolean deleteClients(List<Client> clients) {
        if (this.examClientsDao.deleteClients(clients).booleanValue()) {
            RMap rMap = this.redissonClient.getMap("local_allclient");
            if (MapUtils.isNotEmpty(rMap)) {
                clients.forEach(c -> rMap.remove(c.getEcpKey()));
            }
            return true;
        }
        return false;
    }

    @Override
    public synchronized Boolean batchModifyExamClient(List<Client> clients) {
        int maxEcp = this.MAX_ECPID;
        if (MkConfig.largeSeatNum) {
            maxEcp = this.LARGE_MAX_ECPID;
        }
        for (Client client : clients) {
            if (client.getEcpId() == null || client.getEcpId() <= maxEcp) continue;
            throw new BusinessError(String.format("\u6ce8\u518c\u5931\u8d25\uff01" + (MkConfig.periodType.equals("1") ? "\u5b66\u751f" : "\u8003\u8bd5") + "\u673a\u53f7\u4e0d\u80fd\u8d85\u8fc7%d\uff01", maxEcp));
        }
        List<Client> allClient = this.examClientsDao.getAllClients();
        for (Client client : clients) {
            allClient.stream().filter(c -> c.getEcpKey().equals(client.getEcpKey())).forEach(c -> c.setEcpId(client.getEcpId()));
        }
        Map<Integer, List<Client>> map = allClient.stream().filter(c -> c.getEcpId() != null).collect(Collectors.groupingBy(Client::getEcpId));
        for (List<Client> list : map.values()) {
            if (list.size() <= 1) continue;
            throw new BusinessError((MkConfig.periodType.equals("1") ? "\u5b66\u751f" : "\u8003\u8bd5") + "\u673a\u53f7\u91cd\u590d\uff01");
        }
        this.examClientsDao.clearClients(allClient);
        Boolean bl = this.examClientsDao.updateClients(allClient);
        if (bl.booleanValue()) {
            RMap<String, Client> rMap = this.getAllClientMap();
            for (Client client : allClient) {
                rMap.put(client.getEcpKey(), client);
                try {
                    WebsocketMsg<String> msg = new WebsocketMsg<String>(SocketCommand.RESET_CLIENT_NUMBER);
                    msg.setData(client.getEcpId() == null ? "" : client.getEcpId().toString());
                    this.messageEventHandler.handlerSingleton(msg, client.getEcpRoomCode(), client.getEcpKey(), "agent");
                }
                catch (Exception ex) {
                    LOGGER.info("[batchModifyExamClient]\u8003\u8bd5\u673a\u53f7" + client.getEcpId() + "\u547d\u4ee4\u53d1\u9001\u5931\u8d25");
                }
            }
            this.monitorService.cleanCache();
            return true;
        }
        return false;
    }

    @Override
    public synchronized Boolean autoModifyExamClient(List<Client> clients) {
        Integer maxEcpId = this.examClientsDao.getMaxEcpId();
        for (Client client : clients) {
            maxEcpId = maxEcpId + 1;
            client.setEcpId(maxEcpId);
        }
        RMap<String, Client> alClientMap = this.getAllClientMap();
        if (this.examClientsDao.updateClients(clients).booleanValue()) {
            for (Client client : clients) {
                Client existClient = alClientMap.get(client.getEcpKey());
                if (!Objects.nonNull(existClient)) continue;
                alClientMap.remove(existClient.getEcpKey());
                existClient.setEcpId(client.getEcpId());
                alClientMap.put(existClient.getEcpKey(), existClient);
                try {
                    WebsocketMsg<String> msg = new WebsocketMsg<String>(SocketCommand.RESET_CLIENT_NUMBER);
                    msg.setData(client.getEcpId() == null ? "" : client.getEcpId().toString());
                    this.messageEventHandler.handlerSingleton(msg, existClient.getEcpRoomCode(), existClient.getEcpKey(), "agent");
                }
                catch (Exception ex) {
                    LOGGER.info("[autoModifyExamClient]\u8003\u8bd5\u673a" + client.getEcpId() + "\u53d1\u9001\u547d\u4ee4\u5931\u8d25");
                }
            }
            this.monitorService.cleanCache();
            return true;
        }
        return false;
    }

    @Override
    public synchronized Boolean modifyExamClient(Client client) {
        if (client.getEcpId() == null) {
            throw new BusinessError("\u8bf7\u4f20\u5165" + (MkConfig.periodType.equals("1") ? "\u5b66\u751f" : "\u8003\u8bd5") + "\u673a\u53f7");
        }
        int maxEcp = this.MAX_ECPID;
        if (MkConfig.largeSeatNum) {
            maxEcp = this.LARGE_MAX_ECPID;
        }
        if (client.getEcpId() > maxEcp) {
            throw new BusinessError(String.format("\u6ce8\u518c\u5931\u8d25\uff01" + (MkConfig.periodType.equals("1") ? "\u5b66\u751f" : "\u8003\u8bd5") + "\u673a\u53f7\u4e0d\u80fd\u8d85\u8fc7%d\uff01", maxEcp));
        }
        RMap<String, Client> alClientMap = this.getAllClientMap();
        long count = alClientMap.values().stream().filter(c -> client.getEcpId().equals(c.getEcpId()) && !client.getEcpKey().equals(c.getEcpKey())).count();
        if (count > 0L) {
            throw new BusinessError((MkConfig.periodType.equals("1") ? "\u5b66\u751f" : "\u8003\u8bd5") + "\u673a\u53f7\u91cd\u590d\uff01");
        }
        ArrayList<Client> clients = Lists.newArrayList();
        clients.add(client);
        if (this.examClientsDao.updateClients(clients).booleanValue()) {
            Client oldClient = alClientMap.get(client.getEcpKey());
            if (Objects.nonNull(oldClient)) {
                alClientMap.remove(client.getEcpKey());
                oldClient.setEcpId(client.getEcpId());
                alClientMap.put(client.getEcpKey(), oldClient);
            }
            return true;
        }
        return false;
    }

    @Override
    public String getVersionInfo() throws IOException {
        File installer = Paths.get(Constants.ResourceContants.RESOURCES_CLIENT_SETUP, new String[0]).toFile();
        RBucket<String> clientVersion = this.redissonClient.getBucket("ClientVersion");
        if (StringUtils.isNotBlank((CharSequence)clientVersion.get())) {
            return (String)clientVersion.get();
        }
        ArrayList list = Lists.newArrayList();
        String version = null;
        if (Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
            version = this.getVersionByFile(Constants.ResourceContants.RESOURCES_UTINSTALLER, "ExamClient_Setup_", ".update");
            if (version == null) {
                version = this.getVersionByFile(Constants.ResourceContants.RESOURCES_UTINSTALLER, "ExamClient_Setup_", ".exe");
            }
        } else {
            File debFile;
            RMap map = this.redissonClient.getMap("appConfig");
            String periodType = null;
            if (map.get("PeriodType") != null) {
                periodType = (String)map.get("PeriodType");
            }
            String clientDebName = "com.iflytek.ustp.examclient.deb";
            if (periodType != null && periodType.equals("1")) {
                clientDebName = "com.iflytek.ustp.examclientxx.deb";
            }
            if ((debFile = Paths.get(Constants.ResourceContants.RESOURCES_UTINSTALLER, clientDebName).toFile()).exists()) {
                String[] args = new String[]{"dpkg-deb", "-W", Paths.get(Constants.ResourceContants.RESOURCES_UTINSTALLER, clientDebName).toString()};
                Process p = new ProcessBuilder(args).start();
                BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()));
                String line = br.readLine();
                if (line != null) {
                    version = line.split("\\s+")[1];
                    LOGGER.info("\u8003\u8bd5\u673a\u7248\u672c\u53f7\uff1a" + version);
                }
                br.close();
            }
        }
        clientVersion.set(version, 5L, TimeUnit.MINUTES);
        return version;
    }

    private String getVersionByFile(String path, String start, String end) {
        String res = null;
        File file = new File(path);
        String[] list = file.list();
        if (list == null) {
            return res;
        }
        String patchName = null;
        for (String s : list) {
            if (!s.startsWith(start) || !s.endsWith(end)) continue;
            patchName = s;
            break;
        }
        if (patchName != null) {
            return patchName.substring(patchName.lastIndexOf("_") + 1, patchName.lastIndexOf("."));
        }
        return null;
    }

    @Override
    public StartupInfoVo getStartupInfoAgent(String ecpKey, String ip) {
        StartupInfoVo startupInfoVo = new StartupInfoVo();
        RMap<String, Client> alClientMap = this.getAllClientMap();
        Client clientByMac = alClientMap.get(ecpKey);
        if (Objects.isNull(clientByMac)) {
            return null;
        }
        if (!ip.equals(clientByMac.getEcpIp())) {
            clientByMac.setEcpIp(ip);
            alClientMap.put(ecpKey, clientByMac);
            CompletableFuture.runAsync(() -> {
                try {
                    this.examClientsDao.updateClientIp(ecpKey, ip);
                }
                catch (Exception e) {
                    LOGGER.error("\u5f02\u6b65\u66f4\u65b0\u8003\u8bd5\u673aIP\u5931\u8d25, ecpKey={}, ip={}", ecpKey, ip, e);
                }
            }, DB_UPDATE_EXECUTOR);
        }
        startupInfoVo.setEcpRoomCode(clientByMac.getEcpRoomCode());
        if (Objects.isNull(clientByMac.getEcpId())) {
            return startupInfoVo;
        }
        startupInfoVo.setEcpId(clientByMac.getEcpId());
        startupInfoVo.setEcpPixel("");
        String taskId = this.getTaskId();
        if (StringUtils.isBlank(taskId)) {
            return startupInfoVo;
        }
        RBucket bucket = this.redissonClient.getBucket("isStartUp");
        Integer startupState = (Integer)bucket.get();
        try {
            startupInfoVo.setIsStartup(this.examClientRestartGuard.resolveStartupState(startupState, ecpKey, ip, clientByMac.getEcpId()));
        }
        catch (RuntimeException e) {
            LOGGER.error("\u8003\u8bd5\u673a\u542f\u52a8\u9632\u91cd\u542f\u7b56\u7565\u5f02\u5e38\uff0c\u56de\u9000\u539f\u59cb\u542f\u52a8\u72b6\u6001", e);
            startupInfoVo.setIsStartup(startupState);
        }
        ExamBatch examBatch = this.examBatchDao.currentBatch(taskId);
        if (Objects.nonNull(examBatch)) {
            startupInfoVo.setPhase(examBatch.getBatchState());
        }
        startupInfoVo.setTaskId(taskId);
        startupInfoVo.setIsSuperLock(this.taskService.getTaskConfig(taskId, "IsSuperLock"));
        startupInfoVo.setExamClientType(this.taskService.getTaskConfig(taskId, "ExamClientType"));
        startupInfoVo.setModuleName(this.taskService.getTaskConfig(taskId, "ModuleName"));
        RMap map = this.redissonClient.getMap("examState");
        ExamStateVo examStateVo = (ExamStateVo)map.get(ecpKey);
        if (Objects.nonNull(examStateVo) && StringUtils.isNotBlank(examStateVo.getExamineeId())) {
            startupInfoVo.setExamineeId(examStateVo.getExamineeId());
        } else {
            startupInfoVo.setExamineeId("");
        }
        return startupInfoVo;
    }

    @Override
    public List<EcpStateVo> getAllClients() {
        RMap<String, Client> alClientMap = this.getAllClientMap();
        RMap ecpState = this.redissonClient.getMap("ecpState");
        Set ecpKeys = ecpState.keySet();
        ArrayList<EcpStateVo> result = Lists.newArrayList();
        for (Map.Entry<String, Client> entry : alClientMap.entrySet()) {
            Client client = entry.getValue();
            EcpStateVo ecpStateVo = new EcpStateVo();
            BeanUtils.copyProperties(client, ecpStateVo);
            if (ecpKeys.contains(ecpStateVo.getEcpKey())) {
                if (this.redissonClient.getBucket(ecpStateVo.getEcpKey() + "_Connection").isExists()) {
                    ecpStateVo.setStatus(ClientState.CONNECT.getState());
                    ecpStateVo.setMessage(ClientState.CONNECT.getMsg());
                } else {
                    ecpStateVo.setStatus(ClientState.DISCONNECT.getState());
                    ecpStateVo.setMessage(ClientState.DISCONNECT.getMsg());
                }
            } else {
                ecpStateVo.setStatus(ClientState.DISCONNECT.getState());
                ecpStateVo.setMessage(ClientState.DISCONNECT.getMsg());
            }
            result.add(ecpStateVo);
        }
        return result;
    }

    @Override
    public StartupInfoVo getStartupInfoExamClient(String ecpKey) {
        StartupInfoVo startupInfoVo = new StartupInfoVo();
        String taskId = this.getTaskId();
        if (StringUtils.isBlank(taskId)) {
            throw new BusinessError("\u672a\u627e\u5230\u76d1\u8003\u4efb\u52a1\uff01");
        }
        RMap<String, Client> alClientMap = this.getAllClientMap();
        Client clientByMac = alClientMap.get(ecpKey);
        if (Objects.isNull(clientByMac) || clientByMac.getEcpId() == null) {
            throw new BusinessError("\u8003\u8bd5\u673a\u4e0d\u5b58\u5728");
        }
        String curExamBatch = this.configDao.getConfigByKey(this.taskPassword, PackagePathUtil.getTaskPath(taskId), "CurExamBatch");
        RBucket batchIdentity = this.redissonClient.getBucket("batchIdentity");
        if (Objects.isNull(batchIdentity) || StringUtil.isNullOrEmpty((String)batchIdentity.get())) {
            startupInfoVo.setBatchIdentity("");
        } else {
            startupInfoVo.setBatchIdentity((String)batchIdentity.get());
        }
        RMap ecpState = this.redissonClient.getMap("ecpState");
        EcpStateVo ecpStateVo = (EcpStateVo)ecpState.get(ecpKey);
        if (Objects.isNull(ecpStateVo)) {
            startupInfoVo.setExamineeId("");
        } else {
            Integer ecpId = ecpStateVo.getEcpId();
            RMap allLoginedMap = this.redissonClient.getMap("taskExamineeLoginedList");
            ExamineeInfo examinee = null;
            if (allLoginedMap != null) {
                examinee = allLoginedMap.values().stream().filter(s -> ecpId.equals(s.getSeatCode())).findFirst().orElse(null);
            }
            startupInfoVo.setExamineeId(Objects.isNull(examinee) ? "" : examinee.getCardId());
        }
        startupInfoVo.setEcpId(clientByMac.getEcpId());
        startupInfoVo.setPlanId(this.taskService.getTaskConfig(taskId, "PlanID"));
        startupInfoVo.setPlanName(this.taskService.getTaskConfig(taskId, "PlanName"));
        startupInfoVo.setTaskName(this.taskService.getTaskConfig(taskId, "TaskName"));
        startupInfoVo.setVenueName(this.taskService.getTaskConfig(taskId, "VenueName"));
        startupInfoVo.setVenueCode(this.taskService.getTaskConfig(taskId, "VenueCode"));
        startupInfoVo.setEcpRoomCode(clientByMac.getEcpRoomCode());
        String authType = this.taskService.getTaskConfig(taskId, "AuthType");
        startupInfoVo.setAuthType(StringUtil.isNullOrEmpty(authType) ? 0 : Integer.parseInt(authType));
        int batchNum = Integer.parseInt(curExamBatch);
        ExamBatch examBatch = this.examBatchDao.getBatchByBatchNum(taskId, batchNum);
        startupInfoVo.setPhase(Objects.nonNull(examBatch) ? examBatch.getBatchState() : Constants.BatchState.DEFAULT.intValue());
        startupInfoVo.setBatchNum(Objects.nonNull(examBatch) ? examBatch.getBatchNum() : batchNum);
        String testAudio = this.taskService.getTaskConfig(taskId, "TestAudio");
        startupInfoVo.setTestAudio(StringUtil.isNullOrEmpty(testAudio) ? 1 : Integer.parseInt(testAudio));
        startupInfoVo.setIsSuperLock(this.taskService.getTaskConfig(taskId, "IsSuperLock"));
        startupInfoVo.setIsResumeExam(this.taskService.getTaskConfig(taskId, "IsResumeExam"));
        startupInfoVo.setTaskId(taskId);
        return startupInfoVo;
    }

    private Boolean buildPaperNew(DownloadPaperVo downloadPaperVo) {
        LOGGER.info("[OEE] \u6267\u884c buildPaperNew, taskId={}, paperCode={}", (Object)downloadPaperVo.getTaskId(), (Object)downloadPaperVo.getPaperCode());
        String path = Constants.ResourceContants.RESOURCE_KDXF + File.separator + downloadPaperVo.getTaskId() + File.separator + "Papers";
        PaperList paperList = this.paperDao.getPaperListByCode(downloadPaperVo.getTaskId(), downloadPaperVo.getPaperCode());
        if (Objects.isNull(paperList)) {
            throw new BusinessError("\u65e0\u8bd5\u5377\u4fe1\u606f\uff01");
        }
        ExamInfoPaper cachePaper = this.examInfoDao.getPaperForPaperCode(paperList.getPrimitiveCode());
        if (cachePaper == null) {
            throw new BusinessError("\u65e0\u6cd5\u83b7\u53d6\u672c\u5730\u8bd5\u5377\u4fe1\u606f\uff01");
        }
        String srcPaperPath = Constants.ResourceContants.RESOURCE_PAPERLIST + File.separator + cachePaper.getFileUrl();
        String paperTemp = path + File.separator + "Temp";
        try {
            File tempOee;
            File file = new File(paperTemp);
            if (file.exists()) {
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(file);
            }
            file.mkdirs();
            String randomPwd = KernelUtil.encryptSecretKey(cachePaper.getPaperCode(), cachePaper.getSalt());
            String unZipPsw = "55555555";
            if (!KernelUtil.unCompress(srcPaperPath, paperTemp, randomPwd).booleanValue()) {
                throw new BusinessError("\u8bd5\u5377\u5305\u4e0d\u5b8c\u6574\u6216\u89e3\u538b\u5931\u8d25");
            }
            File innerItemZip = new File(paperTemp + File.separator + "paperitem.zip");
            if (innerItemZip.exists()) {
                LOGGER.info("[OEE] \u5224\u5b9a\u4e3a\u3010\u4e09\u5c42\u7ed3\u6784\u3011: \u6267\u884c\u5185\u5c42\u89e3\u538b + \u5c0f\u9898\u5faa\u73af\u89e3\u538b");
                if (!KernelUtil.unCompress(innerItemZip.getPath(), paperTemp, unZipPsw).booleanValue()) {
                    throw new BusinessError("\u8bd5\u5377\u5305\u4e0d\u5b8c\u6574\u6216\u89e3\u538b\u5931\u8d25");
                }
                com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(innerItemZip.getPath());
                File[] itemFiles = file.listFiles();
                if (itemFiles == null) {
                    throw new BusinessError("\u8bd5\u5377\u4e34\u65f6\u76ee\u5f55\u8bfb\u53d6\u5931\u8d25");
                }
                Arrays.asList(itemFiles).forEach(item -> {
                    String itemFileName = item.getName();
                    if (itemFileName.toLowerCase().endsWith(".zip")) {
                        String itemCode = itemFileName.substring(0, itemFileName.length() - 4);
                        if (!Zip4jUtils.deCompressForItem(paperTemp + File.separator + itemFileName, paperTemp + File.separator + itemCode, "")) {
                            throw new BusinessError("\u8bd5\u9898\u5305\u4e0d\u5b8c\u6574\u6216\u89e3\u538b\u5931\u8d25");
                        }
                        com.iflytek.utp.commons.util.FileUtils.deleteFolderOrFile(item);
                    }
                });
            } else {
                LOGGER.info("[OEE] \u5224\u5b9a\u4e3a\u3010\u4e24\u5c42\u7ed3\u6784(\u4e2d\u53f0)\u3011: Temp \u5df2\u662f\u6210\u54c1\u5c0f\u9898\u76ee\u5f55, \u8df3\u8fc7\u5185\u5c42\u89e3\u538b");
            }
            File sourcePaperStructure = new File(path + File.separator + "PaperStructure");
            if (sourcePaperStructure.exists()) {
                FileUtils.copyDirectory(sourcePaperStructure, new File(path + File.separator + "Temp"));
            }
            if (!(tempOee = new File(path + File.separator + "tmp_oee")).exists()) {
                tempOee.mkdirs();
            }
            String oeePath = path + File.separator + "tmp_oee" + File.separator + downloadPaperVo.getPaperCode() + ".oee";
            File cssInStructure = new File(path + File.separator + "PaperStructure" + File.separator + "assessmentTest.css");
            File cssInTemp = new File(path + File.separator + "Temp" + File.separator + "assessmentTest.css");
            LOGGER.info("[CSS] \u52a0\u5bc6\u524d: PaperStructure/assessmentTest.css exists={}, Temp/assessmentTest.css exists={}", (Object)cssInStructure.exists(), (Object)cssInTemp.exists());
            boolean encOk = KernelUtil.encryptPaper(path + File.separator + "Temp" + File.separator, oeePath);
            File oeeFile = new File(oeePath);
            LOGGER.info("[OEE] encryptPaper \u8fd4\u56de={}, OEE={}, exists={}, size={} bytes", encOk, oeePath, oeeFile.exists(), oeeFile.exists() ? oeeFile.length() : -1L);
            if (!encOk) {
                throw new BusinessError("\u52a0\u5bc6\u5931\u8d25");
            }
            Boolean bl = true;
            return bl;
        }
        catch (IOException ex) {
            LOGGER.error("[OEE] buildPaperNew \u53d1\u751f IOException: {}", (Object)ex.getMessage(), (Object)ex);
            throw new BusinessError("\u8bd5\u5377\u5305\u4e0d\u5b8c\u6574\u6216\u89e3\u538b\u5931\u8d25");
        }
        finally {
            try {
                FileUtils.deleteDirectory(new File(paperTemp));
            }
            catch (IOException ex) {
                LOGGER.error("\u5220\u9664\u4e34\u65f6\u76ee\u5f55\u5931\u8d25:" + ex.getMessage());
            }
        }
    }

    private Boolean buildPaperOld(DownloadPaperVo downloadPaperVo) {
        LOGGER.info("\u6267\u884c buildPaperOld");
        String path = Constants.ResourceContants.RESOURCE_KDXF + File.separator + downloadPaperVo.getTaskId() + File.separator + "Papers";
        PaperList paperList = this.paperDao.getPaperListByCode(downloadPaperVo.getTaskId(), downloadPaperVo.getPaperCode());
        if (Objects.isNull(paperList)) {
            throw new BusinessError("\u65e0\u8bd5\u5377\u4fe1\u606f\uff01");
        }
        List<ItemListDto> itemList = JSONArray.parseArray(paperList.getItemList(), ItemListDto.class);
        if (CollectionUtils.isNotEmpty(itemList)) {
            for (ItemListDto item : itemList) {
                boolean decryptBlobFlag;
                RMap map = this.redissonClient.getMap(downloadPaperVo.getTaskId() + "_paperGroup");
                String papergroupPsw = (String)map.get(paperList.getPaperGroupCode());
                String prefix = KernelUtil.decryptString(item.getPrefix(), papergroupPsw);
                String itemPassword = KernelUtil.decryptString(item.getPassword(), papergroupPsw);
                ResourceInfo resourceInfo = this.paperDao.getResourceInfo(downloadPaperVo.getTaskId(), item.getResId());
                if (Objects.isNull(resourceInfo)) {
                    throw new BusinessError("\u672a\u627e\u5230\u76f8\u5173\u5c0f\u9898\u8d44\u6e90");
                }
                if (StringUtils.isEmpty(prefix)) {
                    prefix = "0";
                }
                if (decryptBlobFlag = KernelUtil.decryptBlobPrefix(resourceInfo.getData(), resourceInfo.getPassword(), Integer.parseInt(prefix), itemPassword, path + File.separator + "Temp" + File.separator + item.getItem())) continue;
                throw new BusinessError("\u63d0\u53d6\u5c0f\u9898\u8d44\u6e90\u5931\u8d25");
            }
            File paperschema = new File(path + File.separator + "Temp" + File.separator + "paper.schema");
            File sourcepaperschema = new File(path + File.separator + "paper.schema");
            if (!paperschema.exists() && sourcepaperschema.exists()) {
                try {
                    FileUtils.copyFile(sourcepaperschema, paperschema);
                    File sourcePaperStructure = new File(path + File.separator + "PaperStructure");
                    if (sourcePaperStructure.exists()) {
                        FileUtils.copyDirectory(sourcePaperStructure, new File(path + File.separator + "Temp"));
                    }
                }
                catch (IOException ex) {
                    LOGGER.error(ex.getMessage());
                }
            }
            boolean encryptFlag = KernelUtil.encryptPaper(path + File.separator + "Temp" + File.separator, path + File.separator + "tmp_oee" + File.separator + downloadPaperVo.getPaperCode() + ".oee");
            try {
                FileUtils.deleteDirectory(new File(path + File.separator + "Temp"));
            }
            catch (IOException e) {
                LOGGER.error(e.getMessage());
            }
            if (!encryptFlag) {
                throw new BusinessError("\u52a0\u5bc6\u5931\u8d25");
            }
            return true;
        }
        return false;
    }

    @Override
    public Boolean downloadPaper(DownloadPaperVo downloadPaperVo) {
        String assginPaperType = this.paperService.getConfig(downloadPaperVo.getTaskId(), "AssginPaperType");
        if ("1".equals(assginPaperType)) {
            return this.buildPaperNew(downloadPaperVo);
        }
        return true;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void createPaper(DownloadPaperVo downloadPaperVo) {
        int count = 0;
        while (!this.redissonClient.getBucket(downloadPaperVo.getPaperCode()).isExists()) {
            LOGGER.debug("---in loop count:{}", (Object)count);
            try {
                if (!lock.writeLock().tryLock(1L, TimeUnit.SECONDS)) {
                    if (count++ < this.downloadTimeout) continue;
                    throw new BusinessError("\u4e0b\u8f7d\u8bd5\u5377\u5931\u8d25\uff01");
                }
                if (this.redissonClient.getBucket(downloadPaperVo.getPaperCode()).isExists()) {
                    return;
                }
                Boolean downFlag = this.downloadPaper(downloadPaperVo);
                if (!downFlag.booleanValue()) continue;
                this.redissonClient.getBucket(downloadPaperVo.getPaperCode()).set("ok");
            }
            catch (InterruptedException e) {
                LOGGER.warn(e.getMessage(), e);
            }
            finally {
                if (!lock.writeLock().isHeldByCurrentThread()) continue;
                LOGGER.debug("\u91ca\u653e\u5199\u9501\uff01");
                lock.writeLock().unlock();
            }
        }
    }

    @Override
    public String getPaperMD5(DownloadPaperVo downloadPaperVo) {
        String paperPath = Constants.ResourceContants.RESOURCE_KDXF + File.separator + downloadPaperVo.getTaskId() + File.separator + "Papers" + File.separator + "tmp_oee";
        String fileName = downloadPaperVo.getPaperCode() + ".oee";
        File zipFile = new File(paperPath + File.separator + fileName);
        if (zipFile.exists() && zipFile.isFile()) {
            try {
                if (!lock.readLock().tryLock(10L, TimeUnit.SECONDS)) {
                    throw new BusinessError("\u83b7\u53d6\u8bd5\u5377\u5931\u8d25\uff01");
                }
                String string = MD5Helper.getMD5(zipFile);
                return string;
            }
            catch (InterruptedException e) {
                LOGGER.error(e.getMessage());
                throw new BusinessError("\u83b7\u53d6\u8bd5\u5377\u5931\u8d25");
            }
            finally {
                lock.readLock().unlock();
            }
        }
        throw new BusinessError("\u83b7\u53d6\u8bd5\u5377\u5931\u8d25");
    }

    @Override
    public String getModuleMD5(String moduleName) {
        moduleName = moduleName == null || moduleName.isEmpty() ? "MockExam.upk" : moduleName;
        RMap<String, String> moduleMap = this.redissonClient.getMap("cuurenttaskmodulesmd");
        if (Objects.isNull(moduleMap) || moduleMap.isEmpty()) {
            throw new BusinessError("\u5f53\u524d\u4efb\u52a1\u4e0d\u5b58\u5728\uff01");
        }
        if (!moduleMap.containsKey(moduleName)) {
            String taskId = this.configDao.getConfigByKey(this.examInfoPassword, PackagePathUtil.getExamInfoPath(), "TaskId");
            File moduleFile = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, taskId, "Papers", "Modules", moduleName).toFile();
            try {
                if (!moduleFile.exists()) {
                    throw new BusinessError("\u6d41\u7a0b\u6587\u4ef6\u4e0d\u5b58\u5728");
                }
                moduleMap.put(moduleName, DigestUtils.md5Hex(FileUtils.readFileToByteArray(moduleFile)));
            }
            catch (IOException e) {
                throw new BusinessError("\u83b7\u53d6\u6d41\u7a0b\u6587\u4ef6MD5\u5f02\u5e38:" + e.getMessage());
            }
        }
        return moduleMap.get(moduleName).toString();
    }

    @Override
    public void downloadModule(String moduleName, HttpServletResponse response) throws IOException {
        String taskId = this.configDao.getConfigByKey(this.examInfoPassword, PackagePathUtil.getExamInfoPath(), "TaskId");
        if (StringUtils.isBlank(taskId)) {
            LOGGER.error("\u5f53\u524d\u4efb\u52a1\u4e0d\u5b58\u5728\uff01");
            response.sendError(500, "\u5f53\u524d\u4efb\u52a1\u4e0d\u5b58\u5728\uff01");
            return;
        }
        File modules = Paths.get(Constants.ResourceContants.RESOURCE_KDXF, taskId, "Papers", "Modules", moduleName = moduleName == null || moduleName.isEmpty() ? "MockExam.upk" : moduleName).toFile();
        if (!modules.exists()) {
            LOGGER.error("\u6d41\u7a0b\u6587\u4ef6\u4e0d\u5b58\u5728\uff01");
            response.sendError(500, "\u6d41\u7a0b\u6587\u4ef6\u4e0d\u5b58\u5728\uff01");
            return;
        }
        com.iflytek.utp.commons.util.FileUtils.downloadFile(response, moduleName, FileUtils.openInputStream(modules));
    }

    @Override
    public List<ExamClient> getExamClients(String mac) {
        RMap ecpState = this.redissonClient.getMap("ecpState");
        RMap examState = this.redissonClient.getMap("examState");
        ArrayList<ExamClient> clients = Lists.newArrayList();
        if (StringUtils.isBlank(mac)) {
            Iterable<String> keysByPattern = this.redissonClient.getKeys().getKeysByPattern("*_Connection");
            ArrayList list = Lists.newArrayList();
            keysByPattern.forEach(list::add);
            for (String key : ecpState.keySet()) {
                EcpStateVo ecpStateVo = (EcpStateVo)ecpState.get(key);
                if (!Objects.nonNull(ecpStateVo) || !Objects.nonNull(ecpStateVo.getEcpId())) continue;
                ExamClient examClient = new ExamClient();
                if (!list.contains(ecpStateVo.getEcpKey() + "_Connection")) {
                    ecpStateVo.setStatus(ClientState.DISCONNECT.getState());
                    ecpStateVo.setMessage(ClientState.DISCONNECT.getMsg());
                }
                examClient.setEcpStateVo(ecpStateVo);
                examClient.setExamStateVo((ExamStateVo)examState.get(key));
                clients.add(examClient);
            }
        } else {
            ExamClient examClient = new ExamClient();
            examClient.setEcpStateVo((EcpStateVo)ecpState.get(mac));
            examClient.setExamStateVo((ExamStateVo)examState.get(mac));
            clients.add(examClient);
        }
        return clients;
    }

    @Override
    public List<Map<String, Integer>> getClientsFlowState() {
        ArrayList<Map<String, Integer>> clients = new ArrayList<Map<String, Integer>>();
        RMap examState = this.redissonClient.getMap("examState");
        for (String key : examState.keySet()) {
            ExamStateVo examStateVo = (ExamStateVo)examState.get(key);
            if (examStateVo == null || examStateVo.getExamineeId() == null) continue;
            HashMap<String, Integer> rMap = new HashMap<String, Integer>();
            rMap.put(examStateVo.getExamineeId(), examStateVo.getStatus());
            clients.add(rMap);
        }
        return clients;
    }

    @Override
    public ExamStateVo getExamState(String ecpKey) {
        ExamStateVo examInfoVo = new ExamStateVo();
        RMap map = this.redissonClient.getMap("examState");
        if (Objects.nonNull(map.get(ecpKey))) {
            examInfoVo = (ExamStateVo)map.get(ecpKey);
        } else {
            examInfoVo.setEcpKey(ecpKey);
        }
        return examInfoVo;
    }

    @Override
    public ExamConfigVo getExamConfig() {
        ExamConfigVo examconfigVo = new ExamConfigVo();
        String taskId = this.getTaskId();
        if (!StringUtils.isBlank(taskId)) {
            String isSuperLock = this.taskService.getTaskConfig(taskId, "IsSuperLock");
            String isAuditionCheck = this.taskService.getTaskConfig(taskId, "IsAuditionCheck");
            String sectionSyncPolicy = this.taskService.getTaskConfig(taskId, "SectionSyncPolicy");
            String isResumeExam = this.paperService.getConfig(taskId, "IsResumeExam");
            String speechPattern = this.paperService.getConfig(taskId, "SpeechPattern");
            examconfigVo.setIsSuperLock(StringUtil.isNullOrEmpty(isSuperLock) ? 1 : Integer.parseInt(isSuperLock));
            examconfigVo.setIsCapturePhoto(0);
            examconfigVo.setIsResumeExam(StringUtil.isNullOrEmpty(isResumeExam) ? 0 : Integer.parseInt(isResumeExam));
            examconfigVo.setIsAdjustPiexl(1);
            examconfigVo.setIsAuditionCheck(StringUtil.isNullOrEmpty(isAuditionCheck) ? 1 : Integer.parseInt(isAuditionCheck));
            examconfigVo.setLoginVerifyPattern(0);
            examconfigVo.setSectionSyncPolicy(StringUtil.isNullOrEmpty(sectionSyncPolicy) ? 1 : Integer.parseInt(sectionSyncPolicy));
            examconfigVo.setSpeechPattern(StringUtil.isNullOrEmpty(speechPattern) ? "" : speechPattern);
            RBucket batchIdentity = this.redissonClient.getBucket("batchIdentity");
            if (Objects.isNull(batchIdentity) || StringUtil.isNullOrEmpty((String)batchIdentity.get())) {
                examconfigVo.setBatchIdentity("");
            } else {
                examconfigVo.setBatchIdentity((String)batchIdentity.get());
            }
        }
        return examconfigVo;
    }

    @Override
    public void saveExamClientLogs(String ecpKey, String ecpId, String logName, MultipartFile logsFile) {
        try {
            byte[] bytes = logsFile.getBytes();
            String originalFilename = logName;
            String savePath = Constants.ResourceContants.ROOT_PATH + File.separator + "Logs" + File.separator + DateUtils.getStringDate(DateTime.now().toDate(), "yyyyMMdd") + File.separator + "ExamClient" + File.separator + ecpId;
            File file = Paths.get(savePath, originalFilename).toFile();
            com.iflytek.utp.commons.util.FileUtils.writeByteArrayToFile(file, bytes);
        }
        catch (Exception e) {
            LOGGER.error("\u65e5\u5fd7\u6587\u4ef6\u4fdd\u5b58\u5931\u8d25\uff01");
        }
    }

    @Override
    public void deleteExcessiveClient(Boolean largeSeatNum) {
        if (!largeSeatNum.booleanValue() && this.examClientsDao.deleteExcessiveClient(this.MAX_ECPID).booleanValue()) {
            RMap<String, Client> alClientMap = this.getAllClientMap();
            for (Map.Entry<String, Client> entry : alClientMap.entrySet()) {
                Client client = entry.getValue();
                if (client.getEcpId() == null || client.getEcpId() <= this.MAX_ECPID) continue;
                alClientMap.remove(client.getEcpKey());
            }
        }
    }

    @Override
    public StudentReportInfo getReportUrlByEcpKey(String ecpKey) {
        String taskId = this.configDao.getConfigByKey(this.examInfoPassword, PackagePathUtil.getExamInfoPath(), "TaskId");
        if (StringUtils.isBlank(taskId)) {
            throw new BusinessError("\u672a\u627e\u5230\u76d1\u8003\u4efb\u52a1\uff01");
        }
        return this.studentReportDao.getJumpUrlByEcpKey(ecpKey, taskId);
    }
}

