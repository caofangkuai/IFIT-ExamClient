/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.config.MkConfig;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.DateUtils;
import com.iflytek.utp.commons.util.FileUtils;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.commons.util.kernel.KernelUtil;
import com.iflytek.utp.dao.CheckReportDao;
import com.iflytek.utp.dao.ConfigDao;
import com.iflytek.utp.dao.ExamBatchDao;
import com.iflytek.utp.dao.ExamClientsDao;
import com.iflytek.utp.dao.ExamineeDao;
import com.iflytek.utp.dao.LoginDao;
import com.iflytek.utp.dao.dto.UtmPlanDto;
import com.iflytek.utp.dao.dto.UtmPlanOrganizationDto;
import com.iflytek.utp.dao.dto.UtmPlanOrganizationExamRoomDto;
import com.iflytek.utp.dao.pojo.CheckReport;
import com.iflytek.utp.dao.pojo.Client;
import com.iflytek.utp.dao.pojo.ExamBatch;
import com.iflytek.utp.dao.pojo.Examinee;
import com.iflytek.utp.dao.pojo.ExamineeInfo;
import com.iflytek.utp.dao.pojo.ManagerCenters;
import com.iflytek.utp.dao.pojo.PaperGroup;
import com.iflytek.utp.dao.vo.CheckReportForm;
import com.iflytek.utp.dao.vo.EcpDetailsVo;
import com.iflytek.utp.dao.vo.EnvExportJsonVo;
import com.iflytek.utp.dao.vo.EnviornmentCheckReportVo;
import com.iflytek.utp.dao.vo.MonitorDetailsVo;
import com.iflytek.utp.dao.vo.RunTimeSituationVo;
import com.iflytek.utp.dao.vo.UploadEnvReportVo;
import com.iflytek.utp.service.EnvironmentCheckService;
import com.iflytek.utp.service.PaperService;
import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import org.apache.commons.collections4.CollectionUtils;
import org.joda.time.DateTime;
import org.joda.time.LocalDateTime;
import org.redisson.api.RMap;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.web.client.RestTemplate;

@Service
public class EnvironmentCheckServiceImpl
implements EnvironmentCheckService {
    private static final Logger LOGGER = LoggerFactory.getLogger(EnvironmentCheckServiceImpl.class);
    @Value(value="${defaultZip.password}")
    private String defaultZipPassword;
    @Value(value="${timedTask.prepare}")
    private int prepareTimeMin;
    @Value(value="${timedTask.begin}")
    private int beginTimeMin;
    @Value(value="${timedTask.end}")
    private int endTimeMin;
    @Value(value="${task.password}")
    private String taskPassword;
    @Autowired
    private ExamBatchDao examBatchDao;
    @Autowired
    private ExamClientsDao examClientsDao;
    @Autowired
    private ExamineeDao examineeDao;
    @Autowired
    private PaperService paperService;
    @Autowired
    private RedissonClient redissonClient;
    @Autowired
    private CheckReportDao checkReportDao;
    @Autowired
    private ConfigDao configDao;
    @Autowired
    private LoginDao loginDao;
    @Autowired
    private RestTemplate restTemplate;

    @Override
    public synchronized boolean setOneClickCheck(Integer runNumber) {
        ArrayList<ExamBatch> batches = new ArrayList<ExamBatch>();
        ArrayList<Examinee> examinees = new ArrayList<Examinee>();
        File file = new File(Constants.EnvironmentConstants.DEFAULT_TASK_DIR);
        if (!file.exists()) {
            throw new BusinessError("\u672a\u627e\u5230\u73af\u5883\u68c0\u6d4b\u6240\u9700\u6587\u4ef6\u5939\uff01");
        }
        List<Client> uesfulClients = this.examClientsDao.getAllUsefulClients();
        if (CollectionUtils.isEmpty(uesfulClients)) {
            throw new BusinessError("\u672a\u67e5\u8be2\u5230\u53ef\u7528" + (MkConfig.periodType.equals("1") ? "\u5b66\u751f\u673a" : "\u8003\u8bd5\u673a"));
        }
        List<PaperGroup> paperGroupList = this.paperService.getAllPaperGroup("1000");
        if (paperGroupList.size() == 0) {
            throw new BusinessError("\u73af\u5883\u68c0\u6d4b\u8bd5\u5377\u4fe1\u606f\u7f3a\u5931");
        }
        LocalDateTime flagTime = LocalDateTime.now();
        List<ExamBatch> unExaminedBatches = this.examBatchDao.getUnExaminedBatch("1000");
        int runFlag = runNumber - unExaminedBatches.size();
        if (runFlag <= 0) {
            return true;
        }
        runNumber = runFlag;
        Integer maxBatchNum = this.examBatchDao.getMaxBatchNum("1000");
        for (int i = maxBatchNum + 1; i <= maxBatchNum + runNumber; ++i) {
            LocalDateTime endTime;
            ExamBatch examBatch = new ExamBatch();
            examBatch.setBatchCode(String.format("%06d", i));
            examBatch.setBatchNum(i);
            examBatch.setBatchPeriod(i);
            examBatch.setBatchName("\u7b2c" + i + "\u573a\u6b21");
            examBatch.setPaperGroupCode(paperGroupList.get(0).getCode());
            LocalDateTime beginTime = i == maxBatchNum + 1 ? flagTime.plusSeconds(5) : flagTime.plusMinutes(this.endTimeMin);
            flagTime = endTime = beginTime.plusMinutes(this.prepareTimeMin + this.beginTimeMin);
            examBatch.setBeginTime(beginTime.toString("yyyy-MM-dd HH:mm:ss"));
            examBatch.setEndTime(endTime.toString("yyyy-MM-dd HH:mm:ss"));
            examBatch.setBatchType(1);
            examBatch.setCreateTime(DateUtils.getStringDate(DateTime.now().toDate(), "yyyy-MM-dd HH:mm:ss"));
            batches.add(examBatch);
            for (Client client : uesfulClients) {
                Examinee examinee = new Examinee();
                String examineeId = i + String.format("%03d", client.getEcpId());
                examinee.setExamineeId(examineeId);
                examinee.setCardId(examineeId);
                examinee.setExamineeName("\u8003\u751f" + examineeId);
                examinee.setPhotograph(examineeId + ".jpg");
                examinee.setBatchNum(i);
                examinee.setArrangedCode(client.getEcpId());
                examinee.setGender(1);
                examinee.setEnabled(1);
                examinees.add(examinee);
            }
        }
        boolean batchFlag = this.examBatchDao.batchInsertExamBatches(batches, "1000");
        if (!batchFlag) {
            throw new BusinessError("\u63d2\u5165\u6279\u6b21\u4fe1\u606f\u5931\u8d25");
        }
        boolean examineeFlag = this.examineeDao.batchInsertExamineesForEC(examinees, "1000");
        if (!examineeFlag) {
            throw new BusinessError("\u63d2\u5165\u8003\u751f\u4fe1\u606f\u5931\u8d25");
        }
        return true;
    }

    @Override
    public Integer beginAutoCheck() {
        List<ExamBatch> unExaminedBatch = this.examBatchDao.getUnExaminedBatch("1000");
        if (CollectionUtils.isEmpty(unExaminedBatch)) {
            return 0;
        }
        for (int i = 0; i < unExaminedBatch.size(); ++i) {
            this.redissonClient.getBucket("environment_" + unExaminedBatch.get(i).getBatchNum() + "_prepare").set("ok", (this.prepareTimeMin + this.beginTimeMin + this.endTimeMin) * i * 60 + 3, TimeUnit.SECONDS);
            this.redissonClient.getBucket("environment_" + unExaminedBatch.get(i).getBatchNum() + "_begin").set("ok", (this.prepareTimeMin + this.beginTimeMin + this.endTimeMin) * i * 60 + this.prepareTimeMin * 60 + 3, TimeUnit.SECONDS);
            this.redissonClient.getBucket("environment_" + unExaminedBatch.get(i).getBatchNum() + "_end").set("ok", (this.prepareTimeMin + this.beginTimeMin + this.endTimeMin) * i * 60 + this.prepareTimeMin * 60 + this.beginTimeMin * 60 + 3, TimeUnit.SECONDS);
        }
        RMap<String, String> map = this.redissonClient.getMap("1000_paperGroup");
        PaperGroup paperGroup = (PaperGroup)this.paperService.getAllPaperGroup("1000").stream().findFirst().orElseThrow(() -> new BusinessError("\u65e0\u53ef\u7528\u8bd5\u5377\uff01"));
        map.put(paperGroup.getCode(), "55555555");
        map.put("currentGroup", paperGroup.getCode());
        return unExaminedBatch.size();
    }

    @Override
    public Integer endAutoCheck() {
        ExamBatch examBatch = this.examBatchDao.currentBatch("1000");
        if (Objects.isNull(examBatch)) {
            return null;
        }
        this.clearCache(examBatch.getBatchNum());
        List<ExamBatch> unExamingBatch = this.examBatchDao.getUnExamingBatch("1000");
        List<Integer> batchNumList = unExamingBatch.stream().filter(e -> !examBatch.getBatchNum().equals(e.getBatchNum())).map(ExamBatch::getBatchNum).collect(Collectors.toList());
        this.examBatchDao.deleteExamBatch(examBatch.getBatchNum(), "1000");
        this.examineeDao.deleteExaminee(batchNumList, "1000");
        for (Integer integer : batchNumList) {
            boolean delete = this.redissonClient.getBucket("environment_" + integer + "_prepare").delete();
            boolean delete1 = this.redissonClient.getBucket("environment_" + integer + "_begin").delete();
            boolean delete2 = this.redissonClient.getBucket("environment_" + integer + "_end").delete();
            LOGGER.warn("endAutoCheck clear other cache:{};{};{}", delete, delete1, delete2);
        }
        return examBatch.getBatchNum();
    }

    @Override
    public boolean clearExamInfo() {
        this.examBatchDao.clearExamBatch("1000");
        this.examineeDao.clearExaminee("1000");
        this.redissonClient.getKeys().deleteByPattern("environment_*");
        return FileUtils.deleteFolderOrFile(Constants.EnvironmentConstants.EXAMINEES_DIR);
    }

    @Override
    public boolean unZipDefaultTask() {
        File file = new File(Constants.EnvironmentConstants.DEFAULT_TASK_DIR);
        if (file.exists()) {
            FileUtils.deleteFolderOrFile(Constants.EnvironmentConstants.DEFAULT_TASK_DIR);
        }
        if (!new File(Constants.EnvironmentConstants.DEFAULT_ZIPFILE).exists()) {
            throw new BusinessError("\u73af\u5883\u68c0\u6d4b\u6240\u9700\u6587\u4ef6\u4e0d\u5b58\u5728\uff01");
        }
        try {
            boolean blob = KernelUtil.decryptBlob(Constants.EnvironmentConstants.DEFAULT_ZIPFILE, Constants.EnvironmentConstants.DEFAULT_TASK_DIR, this.defaultZipPassword, "", false, false);
            if (!blob) {
                FileUtils.deleteFolderOrFile(Constants.EnvironmentConstants.DEFAULT_TASK_DIR);
                throw new BusinessError("\u73af\u5883\u68c0\u6d4b\u6587\u4ef6\u89e3\u538b\u5931\u8d25\uff01");
            }
        }
        catch (IOException e) {
            LOGGER.error(e.getMessage());
        }
        return true;
    }

    @Override
    public Boolean envEndExam(Integer batchNum) {
        ExamBatch examBatch = this.examBatchDao.currentBatch("1000");
        if (Objects.isNull(examBatch) || !batchNum.equals(examBatch.getBatchNum())) {
            return false;
        }
        this.clearCache(examBatch.getBatchNum());
        return true;
    }

    @Override
    public ExamBatch getEnvPhase() {
        return this.examBatchDao.currentBatch("1000");
    }

    private void clearCache(Integer batchNum) {
        boolean delete = this.redissonClient.getBucket("environment_" + batchNum + "_prepare").delete();
        boolean delete1 = this.redissonClient.getBucket("environment_" + batchNum + "_begin").delete();
        boolean expire = this.redissonClient.getBucket("environment_" + batchNum + "_end").expire(1L, TimeUnit.MILLISECONDS);
        LOGGER.warn("clearCache result:{};{};{}", delete, delete1, expire);
    }

    @Override
    @Transactional(rollbackFor={Exception.class})
    public void addCheckData(CheckReport checkReport) {
        boolean flag;
        Integer count = this.checkReportDao.countReportInfoByKey(checkReport.getEcpKey(), checkReport.getType());
        if (count > 0) {
            flag = this.checkReportDao.update(checkReport);
        } else {
            checkReport.setCreateTime(DateUtils.getStringDate(DateTime.now().toDate(), "yyyy-MM-dd HH:mm:ss"));
            flag = this.checkReportDao.insert(checkReport);
        }
        if (!flag) {
            throw new BusinessError("\u6dfb\u52a0\u6216\u66f4\u65b0\u6570\u636e\u5931\u8d25");
        }
    }

    @Override
    @Transactional(rollbackFor={Exception.class})
    public void addDogNum(String ecpKey) {
        Integer flag = this.checkReportDao.addDogNum(ecpKey);
        if (flag == 0) {
            throw new BusinessError("\u672a\u627e\u5230\u76d1\u8003\u673a\u4fe1\u606f");
        }
    }

    @Override
    public EnviornmentCheckReportVo checkReport() {
        EnviornmentCheckReportVo enviornmentCheckReportVo = new EnviornmentCheckReportVo();
        List<CheckReport> allReportInfo = this.checkReportDao.getAllReportInfo();
        if (CollectionUtils.isEmpty(allReportInfo)) {
            throw new BusinessError("checkReport\u8868\u4e2d\u6570\u636e\u4e3a\u7a7a\uff01");
        }
        List<ExamineeInfo> examineeInfoList = this.examineeDao.getAllExaminees("1000");
        List<RunTimeSituationVo> runTimeSituationVos = this.setRunTimeData(examineeInfoList);
        enviornmentCheckReportVo.setRunTimeSituationList(runTimeSituationVos);
        ArrayList<MonitorDetailsVo> monitorDetailsList = new ArrayList<MonitorDetailsVo>();
        ArrayList<EcpDetailsVo> ecpDetailsList = new ArrayList<EcpDetailsVo>();
        for (CheckReport checkReport : allReportInfo) {
            if (checkReport.getType() == 0) {
                monitorDetailsList.add(this.setMonitors(checkReport));
                continue;
            }
            if (checkReport.getType() != 1) continue;
            ecpDetailsList.add(this.setEcps(checkReport, examineeInfoList));
        }
        enviornmentCheckReportVo.setMonitorDetailsList(monitorDetailsList);
        enviornmentCheckReportVo.setEcpDetailsList(ecpDetailsList);
        return enviornmentCheckReportVo;
    }

    @Override
    public EnvExportJsonVo exportCheckReport() {
        EnvExportJsonVo envExportJsonVo = new EnvExportJsonVo();
        List<CheckReport> allReportInfo = this.checkReportDao.getAllReportInfo();
        List<ExamineeInfo> examineeInfoList = this.examineeDao.getAllExaminees("1000");
        List<RunTimeSituationVo> runTimeSituationVos = this.setRunTimeData(examineeInfoList);
        envExportJsonVo.setRunTimeSituationList(runTimeSituationVos);
        if (CollectionUtils.isNotEmpty(allReportInfo)) {
            for (CheckReport checkReport : allReportInfo) {
                List examineeLastInfo;
                if (checkReport.getType() != 1 || !CollectionUtils.isNotEmpty(examineeLastInfo = examineeInfoList.stream().filter(s -> checkReport.getSeatCode().equals(String.valueOf(s.getSeatCode()))).sorted(Comparator.comparing(ExamineeInfo::getBatchNum).reversed()).collect(Collectors.toList()))) continue;
                checkReport.setResultFlag(((ExamineeInfo)examineeLastInfo.get(0)).getResultFlag());
            }
        }
        envExportJsonVo.setCheckReportList(allReportInfo);
        return envExportJsonVo;
    }

    @Override
    public List<UtmPlanDto> getUTMPlanList(String orgGroup) {
        JSONObject jsonObject;
        String address = this.getUTMAddress();
        String url = address + "/checkEnvironment/listPlans";
        ResponseEntity<String> response = null;
        try {
            LinkedMultiValueMap<String, String> postParam = new LinkedMultiValueMap<String, String>();
            postParam.set("orgGroup", orgGroup);
            response = this.restTemplate.postForEntity(url, postParam, String.class, new Object[0]);
        }
        catch (Exception e) {
            LOGGER.error(e.getMessage());
            throw new BusinessError("\u8bf7\u6c42UTM\u8ba1\u5212\u5217\u8868\u51fa\u9519\uff01");
        }
        Integer status = response.getStatusCodeValue();
        if (status.equals(Constants.UtmValue.RESPONSE_SUCCESS_CODE)) {
            String body = (String)response.getBody();
            jsonObject = JSONObject.parseObject(body);
            if (!"1000".equals(jsonObject.getString("code"))) {
                throw new BusinessError(jsonObject.getString("message"));
            }
        } else {
            throw new BusinessError("UTM\u7cfb\u7edf\u670d\u52a1\u51fa\u9519\uff0c\u72b6\u6001\u7801\u4e3a\uff1a" + status);
        }
        List<UtmPlanDto> result = JSONArray.parseArray(jsonObject.getString("data"), UtmPlanDto.class);
        return result;
    }

    @Override
    public List<UtmPlanOrganizationExamRoomDto> getUTMRoomInfo(Integer planId, Integer orgId) {
        JSONObject jsonObject;
        String address = this.getUTMAddress();
        String url = address + "/checkEnvironment/listPlanExamRooms";
        ResponseEntity<String> response = null;
        try {
            LinkedMultiValueMap<String, Integer> postParam = new LinkedMultiValueMap<String, Integer>();
            postParam.set("planId", planId);
            postParam.set("orgId", orgId);
            response = this.restTemplate.postForEntity(url, postParam, String.class, new Object[0]);
        }
        catch (Exception e) {
            LOGGER.error(e.getMessage());
            throw new BusinessError("\u8bf7\u6c42UTM\u8003\u573a\u5217\u8868\u51fa\u9519\uff01");
        }
        Integer status = response.getStatusCodeValue();
        if (status.equals(Constants.UtmValue.RESPONSE_SUCCESS_CODE)) {
            String body = (String)response.getBody();
            jsonObject = JSONObject.parseObject(body);
            if (!"1000".equals(jsonObject.getString("code"))) {
                throw new BusinessError(jsonObject.getString("message"));
            }
        } else {
            throw new BusinessError("UTM\u7cfb\u7edf\u670d\u52a1\u51fa\u9519\uff0c\u72b6\u6001\u7801\u4e3a\uff1a" + status);
        }
        List<UtmPlanOrganizationExamRoomDto> result = JSONArray.parseArray(jsonObject.getString("data"), UtmPlanOrganizationExamRoomDto.class);
        return result;
    }

    @Override
    public void uploadEnvRepToUTM(CheckReportForm checkReportForm) {
        String address = this.getUTMAddress();
        UploadEnvReportVo uploadEnvReport = new UploadEnvReportVo();
        uploadEnvReport.setAreaInfo(checkReportForm);
        uploadEnvReport.setCheckReportInfo(this.checkReport());
        String url = address + "/checkEnvironment/upload";
        ResponseEntity<String> response = null;
        try {
            response = this.restTemplate.postForEntity(url, (Object)uploadEnvReport, String.class, new Object[0]);
        }
        catch (Exception e) {
            LOGGER.error(e.getMessage());
            throw new BusinessError("\u4e0a\u4f20\u73af\u5883\u68c0\u6d4b\u62a5\u544a\u51fa\u9519\uff01");
        }
        Integer status = response.getStatusCodeValue();
        if (status.equals(Constants.UtmValue.RESPONSE_SUCCESS_CODE)) {
            String body = (String)response.getBody();
            JSONObject jsonObject = JSONObject.parseObject(body);
            if (!"1000".equals(jsonObject.getString("code"))) {
                throw new BusinessError(jsonObject.getString("message"));
            }
        } else {
            throw new BusinessError("UTM\u7cfb\u7edf\u670d\u52a1\u51fa\u9519\uff0c\u72b6\u6001\u7801\u4e3a\uff1a" + status);
        }
    }

    private String getUTMAddress() {
        List<ManagerCenters> managerCentersList = this.loginDao.getCenterByType(PackagePathUtil.getExamInfoPath(), 0);
        if (CollectionUtils.isEmpty(managerCentersList)) {
            throw new BusinessError("\u8bf7\u914d\u7f6e\u7ba1\u7406\u4e2d\u5fc3\u5730\u5740\uff01");
        }
        String address = managerCentersList.get(0).getAddress();
        if (StringUtils.isEmpty(address)) {
            throw new BusinessError("\u672a\u914d\u7f6e\u5728\u7ebf\u767b\u5f55\u5730\u5740\uff01");
        }
        return address;
    }

    @Override
    @Transactional(rollbackFor={Exception.class})
    public Boolean clearReport() {
        this.checkReportDao.deleteAllInfo();
        this.examBatchDao.clearExamBatch("1000");
        this.examineeDao.clearExaminee("1000");
        HashMap<String, String> configMap = new HashMap<String, String>();
        configMap.put("CurExamBatch", "1");
        return this.configDao.setConfiguration(configMap, PackagePathUtil.getTaskPath("1000"), this.taskPassword);
    }

    @Override
    public String getUploadAddress() {
        return this.configDao.getConfigByKey(this.taskPassword, PackagePathUtil.getTaskPath("1000"), "UploadAddress");
    }

    @Override
    public void updateUploadAddress(String address) {
        HashMap<String, String> configMap = new HashMap<String, String>();
        configMap.put("UploadAddress", address);
        boolean flag = this.configDao.setConfiguration(configMap, PackagePathUtil.getTaskPath("1000"), this.taskPassword);
        if (!flag) {
            throw new BusinessError("\u66f4\u65b0\u4e0a\u4f20\u5730\u5740\u5931\u8d25\uff01");
        }
    }

    @Override
    public List<UtmPlanOrganizationDto> getUTMAreaInfo(Integer planId, String orgGroup) {
        JSONObject jsonObject;
        String address = this.getUTMAddress();
        String url = address + "/checkEnvironment/listPlanOrgs";
        ResponseEntity<String> response = null;
        try {
            LinkedMultiValueMap<String, Object> postParam = new LinkedMultiValueMap<String, Object>();
            postParam.set("planId", planId);
            postParam.set("orgGroup", orgGroup);
            response = this.restTemplate.postForEntity(url, postParam, String.class, new Object[0]);
        }
        catch (Exception e) {
            LOGGER.error(e.getMessage());
            throw new BusinessError("\u8bf7\u6c42UTM\u5730\u533a\u5217\u8868\u51fa\u9519\uff01");
        }
        Integer status = response.getStatusCodeValue();
        if (status.equals(Constants.UtmValue.RESPONSE_SUCCESS_CODE)) {
            String body = (String)response.getBody();
            jsonObject = JSONObject.parseObject(body);
            if (!"1000".equals(jsonObject.getString("code"))) {
                throw new BusinessError(jsonObject.getString("message"));
            }
        } else {
            throw new BusinessError("UTM\u7cfb\u7edf\u670d\u52a1\u51fa\u9519\uff0c\u72b6\u6001\u7801\u4e3a\uff1a" + status);
        }
        List<UtmPlanOrganizationDto> result = JSONArray.parseArray(jsonObject.getString("data"), UtmPlanOrganizationDto.class);
        return result;
    }

    private MonitorDetailsVo setMonitors(CheckReport checkReport) {
        MonitorDetailsVo monitorDetailsVo = new MonitorDetailsVo();
        ArrayList<String> ipList = new ArrayList<String>();
        ArrayList<String> otherInputDeviceList = new ArrayList<String>();
        ArrayList<String> otherOutDeviceList = new ArrayList<String>();
        monitorDetailsVo.setMac(checkReport.getEcpKey());
        monitorDetailsVo.setIsExistedDongle(checkReport.getCheckDogNum() == 1);
        JSONObject mapTypes = JSON.parseObject(checkReport.getCheckData());
        for (Map.Entry entry : mapTypes.entrySet()) {
            if (((String)entry.getKey()).startsWith("IP") && !"0.0.0.0".equals(entry.getValue())) {
                ipList.add((String)entry.getValue());
            }
            if ("SystemVersion".equals(entry.getKey())) {
                monitorDetailsVo.setOperatingSys((String)entry.getValue());
            }
            if ("systemzone".equals(entry.getKey())) {
                monitorDetailsVo.setTimeZone((String)entry.getValue());
            }
            if ("versioninfo".equals(entry.getKey())) {
                monitorDetailsVo.setMonitorVersion((String)entry.getValue());
            }
            if ("firewallinfo".equals(entry.getKey())) {
                monitorDetailsVo.setFirewall((String)entry.getValue());
                if ("\u5f00\u542f".equals(entry.getValue())) {
                    monitorDetailsVo.setFirewallState(Constants.FwAndAsStatus.OPEN_INT);
                } else {
                    monitorDetailsVo.setFirewallState(Constants.FwAndAsStatus.CLOSE_INT);
                }
            }
            if ("softwareInfo".equals(entry.getKey())) {
                monitorDetailsVo.setAntivirusSoftware((String)entry.getValue());
                if (StringUtils.isEmpty((String)entry.getValue())) {
                    monitorDetailsVo.setAntivirusSoftwareState(Constants.FwAndAsStatus.CLOSE_INT);
                } else {
                    monitorDetailsVo.setAntivirusSoftwareState(Constants.FwAndAsStatus.OPEN_INT);
                }
            }
            if ("free_size".equals(entry.getKey())) {
                monitorDetailsVo.setRemainingSpace((String)entry.getValue());
            }
            if ("Mixing".equals(entry.getKey())) {
                monitorDetailsVo.setMixing((String)entry.getValue());
                if ("\u5f00\u542f".equals(entry.getValue())) {
                    monitorDetailsVo.setMixingState(Constants.FwAndAsStatus.OPEN_INT);
                } else {
                    monitorDetailsVo.setMixingState(Constants.FwAndAsStatus.CLOSE_INT);
                }
            }
            if ("computername".equals(entry.getKey())) {
                monitorDetailsVo.setComputerName((String)entry.getValue());
            }
            if ("installDisk".equals(entry.getKey())) {
                monitorDetailsVo.setInstallDisk((String)entry.getValue());
            }
            if ("process_name".equals(entry.getKey())) {
                monitorDetailsVo.setCpuInfo((String)entry.getValue());
            }
            if ("physical_size".equals(entry.getKey())) {
                monitorDetailsVo.setCpuInfo((String)entry.getValue());
            }
            if ("InputDefault".equals(entry.getKey())) {
                monitorDetailsVo.setInputDevice((String)entry.getValue());
            }
            if ("OutputDefault".equals(entry.getKey())) {
                monitorDetailsVo.setOutDevice((String)entry.getValue());
            }
            if (((String)entry.getKey()).startsWith("InputDevice")) {
                otherInputDeviceList.add((String)entry.getValue());
            }
            if (!((String)entry.getKey()).startsWith("OutputDevice")) continue;
            otherOutDeviceList.add((String)entry.getValue());
        }
        monitorDetailsVo.setIp(ipList);
        monitorDetailsVo.setOtherInputDevice(StringUtils.join(otherInputDeviceList, ","));
        monitorDetailsVo.setOtherOutDevice(StringUtils.join(otherOutDeviceList, ","));
        return monitorDetailsVo;
    }

    private EcpDetailsVo setEcps(CheckReport checkReport, List<ExamineeInfo> examineeInfoList) {
        EcpDetailsVo ecpDetail = new EcpDetailsVo();
        ArrayList<String> ipList = new ArrayList<String>();
        ArrayList<String> otherInputDeviceList = new ArrayList<String>();
        ArrayList<String> otherOutDeviceList = new ArrayList<String>();
        JSONObject mapTypes = JSON.parseObject(checkReport.getCheckData());
        ecpDetail.setSeatCode(checkReport.getSeatCode());
        ecpDetail.setMac(checkReport.getEcpKey());
        for (Map.Entry entry : mapTypes.entrySet()) {
            if (((String)entry.getKey()).startsWith("IP") && !"0.0.0.0".equals(entry.getValue())) {
                ipList.add((String)entry.getValue());
            }
            if ("SystemVersion".equals(entry.getKey())) {
                ecpDetail.setOperatingSys((String)entry.getValue());
            }
            if ("versioninfo".equals(entry.getKey())) {
                ecpDetail.setEcpVersion((String)entry.getValue());
            }
            if ("firewallinfo".equals(entry.getKey())) {
                ecpDetail.setFirewall((String)entry.getValue());
                if ("\u5f00\u542f".equals(entry.getValue())) {
                    ecpDetail.setFirewallState(Constants.FwAndAsStatus.OPEN_INT);
                } else {
                    ecpDetail.setFirewallState(Constants.FwAndAsStatus.CLOSE_INT);
                }
            }
            if ("softwareInfo".equals(entry.getKey())) {
                ecpDetail.setAntivirusSoftware((String)entry.getValue());
                if (StringUtils.isEmpty((String)entry.getValue())) {
                    ecpDetail.setAntivirusSoftwareState(Constants.FwAndAsStatus.CLOSE_INT);
                } else {
                    ecpDetail.setAntivirusSoftwareState(Constants.FwAndAsStatus.OPEN_INT);
                }
            }
            if ("free_size".equals(entry.getKey())) {
                ecpDetail.setRemainingSpace((String)entry.getValue());
            }
            if ("InputDefault".equals(entry.getKey())) {
                ecpDetail.setInputDevice((String)entry.getValue());
            }
            if ("OutputDefault".equals(entry.getKey())) {
                ecpDetail.setOutDevice((String)entry.getValue());
            }
            if ("headPhone".equals(entry.getKey())) {
                ecpDetail.setHeadphoneModel((String)entry.getValue());
            }
            if ("Mixing".equals(entry.getKey())) {
                ecpDetail.setMixing((String)entry.getValue());
                if ("\u5f00\u542f".equals(entry.getValue())) {
                    ecpDetail.setMixingState(Constants.FwAndAsStatus.OPEN_INT);
                } else {
                    ecpDetail.setMixingState(Constants.FwAndAsStatus.CLOSE_INT);
                }
            }
            if ("computername".equals(entry.getKey())) {
                ecpDetail.setComputerName((String)entry.getValue());
            }
            if ("installDisk".equals(entry.getKey())) {
                ecpDetail.setInstallDisk((String)entry.getValue());
            }
            if ("process_name".equals(entry.getKey())) {
                ecpDetail.setCpuInfo((String)entry.getValue());
            }
            if ("physical_size".equals(entry.getKey())) {
                ecpDetail.setCpuInfo((String)entry.getValue());
            }
            if (((String)entry.getKey()).startsWith("InputDevice")) {
                otherInputDeviceList.add((String)entry.getValue());
            }
            if (!((String)entry.getKey()).startsWith("OutputDevice")) continue;
            otherOutDeviceList.add((String)entry.getValue());
        }
        ecpDetail.setIp(ipList);
        ecpDetail.setOtherInputDevice(StringUtils.join(otherInputDeviceList, ","));
        ecpDetail.setOtherOutDevice(StringUtils.join(otherOutDeviceList, ","));
        List examineeLastInfo = examineeInfoList.stream().filter(s -> checkReport.getSeatCode().equals(String.valueOf(s.getSeatCode()))).sorted(Comparator.comparing(ExamineeInfo::getBatchNum).reversed()).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(examineeLastInfo)) {
            ecpDetail.setExamSuccess(false);
        } else {
            ecpDetail.setExamSuccess(Constants.ExamResultFlag.SUCCEED_EXAM.equals(((ExamineeInfo)examineeLastInfo.get(0)).getResultFlag()));
        }
        return ecpDetail;
    }

    private List<RunTimeSituationVo> setRunTimeData(List<ExamineeInfo> examineeInfoList) {
        ArrayList<RunTimeSituationVo> runTimeSituationList = new ArrayList<RunTimeSituationVo>();
        List<ExamBatch> examBatchList = this.examBatchDao.getBatchRecent6Times();
        for (ExamBatch examBatch : examBatchList) {
            RunTimeSituationVo runTimeSituationVo = new RunTimeSituationVo();
            runTimeSituationVo.setRealExamTime(examBatch.getRealExamTime());
            List countList = examineeInfoList.stream().filter(s -> !Constants.ExamState.DEFAULT.equals(s.getExamState()) && s.getBatchNum().equals(examBatch.getBatchNum())).collect(Collectors.toList());
            runTimeSituationVo.setEcpCount(countList.size());
            List countSucceedList = countList.stream().filter(s -> Constants.ExamResultFlag.SUCCEED_EXAM.equals(s.getResultFlag())).collect(Collectors.toList());
            runTimeSituationVo.setSuccessExamCount(countSucceedList.size());
            List countFailList = countList.stream().filter(s -> Constants.ExamState.EXAM_FAIL.equals(s.getExamState()) || Constants.ExamState.AUDIO_ABNORMAL.equals(s.getExamState()) && !Constants.ExamResultFlag.SUCCEED_EXAM.equals(s.getResultFlag())).collect(Collectors.toList());
            runTimeSituationVo.setFailExamCount(countFailList.size());
            if (countList.size() == 0) {
                runTimeSituationVo.setCompletRate("0");
            } else {
                DecimalFormat decimalFormat = new DecimalFormat("0.0000");
                runTimeSituationVo.setCompletRate(decimalFormat.format((float)countSucceedList.size() / (float)countList.size()));
            }
            runTimeSituationList.add(runTimeSituationVo);
        }
        return runTimeSituationList;
    }
}

