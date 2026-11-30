/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service.impl;

import com.google.common.collect.Sets;
import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.config.MkConfig;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.MD5Helper;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.dao.ConfigDao;
import com.iflytek.utp.dao.ExamBatchDao;
import com.iflytek.utp.dao.ExamInfoDao;
import com.iflytek.utp.dao.ExamineeDao;
import com.iflytek.utp.dao.dto.ExamineeDto;
import com.iflytek.utp.dao.dto.SelectExamineeDto;
import com.iflytek.utp.dao.pojo.ExamBatch;
import com.iflytek.utp.dao.pojo.ExamInfoTask;
import com.iflytek.utp.dao.pojo.Examinee;
import com.iflytek.utp.dao.pojo.ExamineeInfo;
import com.iflytek.utp.dao.pojo.PaperGroup;
import com.iflytek.utp.dao.pojo.PaperList;
import com.iflytek.utp.dao.vo.ExamineeDetailVo;
import com.iflytek.utp.dao.vo.ExamineeLoginVo;
import com.iflytek.utp.dao.vo.OnSiteExcelTemplateVo;
import com.iflytek.utp.dao.vo.OriginOnSiteListVo;
import com.iflytek.utp.service.ExamBatchService;
import com.iflytek.utp.service.ExamineeService;
import com.iflytek.utp.service.PaperService;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Paths;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.servlet.http.HttpServletResponse;
import net.coobird.thumbnailator.Thumbnails;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.joda.time.LocalDateTime;
import org.redisson.api.RList;
import org.redisson.api.RLock;
import org.redisson.api.RMap;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class ExamineeInfoImpl
implements ExamineeService {
    private static final Logger LOGGER = LoggerFactory.getLogger(ExamineeInfoImpl.class);
    private static final int SIZE_TO_MB = 0x100000;
    private static final int PHOTO_MAX_SIZE = 2;
    @Value(value="${production.type}")
    private String productType;
    @Autowired
    private ExamineeDao examineeDao;
    @Autowired
    private ExamInfoDao examInfoDao;
    @Autowired
    private ExamBatchService examBatchService;
    @Autowired
    private ExamBatchDao examBatchDao;
    @Autowired
    private PaperService paperService;
    @Autowired
    private RedissonClient redissonClient;
    @Autowired
    private ConfigDao configDao;
    @Value(value="${task.password:9290c9fe-3059-4651-a831-ae031801d523}")
    private String taskPs;
    @Value(value="${examInfo.password:4ffc5d437e684c0087429dcb95c557fb}")
    private String examInfoPassword;

    @Override
    public List<ExamineeInfo> getExamineeList(SelectExamineeDto selectExamineeDto) throws IllegalAccessException {
        return this.examineeDao.getExaminee(selectExamineeDto);
    }

    @Override
    public ExamineeDetailVo examineeDetail(String taskId, String examineeId) {
        ExamineeDetailVo examineeDetailVo = new ExamineeDetailVo();
        List<ExamineeInfo> examineeInfoList = this.examineeDao.getExamineeById(taskId, examineeId);
        ExamInfoTask examInfoTask = this.examInfoDao.getTaskByTaskId(taskId);
        for (ExamineeInfo ex : examineeInfoList) {
            if (ex.getChangedBatch() == -1) {
                examInfoTask.setInitialExamBatchName(ex.getBatchName());
                examineeDetailVo.setRegisterInfo(ex);
            }
            for (ExamineeInfo ex2 : examineeInfoList) {
                if (!ex.getBatchNum().equals(ex2.getChangedBatch())) continue;
                ex.setChangingBatch(ex2.getBatchNum());
                ex.setChangingBatchName(ex2.getBatchName());
            }
            if (ex.getChangingBatch() != null) continue;
            ex.setChangingBatch(-1);
        }
        examineeDetailVo.setExamVenueInfo(examInfoTask);
        examineeDetailVo.setStateCountList(examineeInfoList);
        return examineeDetailVo;
    }

    @Override
    public List<Examinee> getRecoverList(String taskId) {
        List<Examinee> recoverList = this.examineeDao.getRecoverList(taskId);
        RList cacheList = this.redissonClient.getList("recoverExaminees");
        cacheList.delete();
        cacheList.addAll(recoverList);
        return recoverList;
    }

    @Override
    public OriginOnSiteListVo originOnSiteList(String taskId) {
        OriginOnSiteListVo originOnSiteListVo = new OriginOnSiteListVo();
        List<ExamineeInfo> originOnSiteList = this.examineeDao.getOriginOnSiteList(taskId);
        originOnSiteListVo.setOriginOnSiteList(originOnSiteList);
        originOnSiteListVo.setOriginOnSiteCount(originOnSiteList.size());
        return originOnSiteListVo;
    }

    @Override
    public Boolean saveOriginOnSite(String taskId, ExamineeInfo examineeInfo) {
        examineeInfo.setExamineeId(examineeInfo.getExamineeId().toUpperCase());
        List<ExamineeInfo> examineeInfoList = this.examineeDao.getExamineeByExamineeId(taskId, examineeInfo.getExamineeId());
        if (CollectionUtils.isNotEmpty(examineeInfoList)) {
            throw new BusinessError("该准考证号已存在！");
        }
        return this.examineeDao.saveOriginOnSite(taskId, examineeInfo);
    }

    @Override
    public Boolean batchImportOnSite(String taskId, List<OnSiteExcelTemplateVo> batchOnSiteList) {
        HashSet<OnSiteExcelTemplateVo> siteExcelTemplateVos = Sets.newHashSet(batchOnSiteList);
        if (batchOnSiteList.size() == siteExcelTemplateVos.size()) {
            List<ExamineeInfo> examineeInfoList = this.examineeDao.getAllExaminees(taskId);
            Map examineesMap = examineeInfoList.stream().collect(Collectors.toMap(ExamineeInfo::getExamineeId, Function.identity()));
            List<ExamBatch> allBatchList = this.examBatchDao.getAllBatchList(taskId);
            Map batchMaps = allBatchList.stream().collect(Collectors.toMap(ExamBatch::getBatchNum, Function.identity()));
            ExamineeInfo examineeInfo = null;
            Map<Integer, Integer> maxArrCode = this.maxArrCode(examineeInfoList);
            for (OnSiteExcelTemplateVo vo : batchOnSiteList) {
                this.isEmptyData(vo);
                if (!batchMaps.containsKey(vo.getBatchNum())) {
                    new BusinessError("不存在场次编号为[" + vo.getBatchNum() + "]的场次");
                }
                if (examineesMap.containsKey(vo.getExamineeId())) {
                    examineeInfo = (ExamineeInfo)examineesMap.get(vo.getExamineeId());
                    break;
                }
                Integer i = maxArrCode.get(vo.getBatchNum());
                Integer arrCode = 1;
                if (!ObjectUtils.isEmpty(i)) {
                    arrCode = i = Integer.valueOf(i + 1);
                }
                maxArrCode.put(vo.getBatchNum(), arrCode);
                vo.setArrangedCode(arrCode);
            }
            if (examineeInfo == null) {
                return this.examineeDao.batchInsertOnSite(taskId, batchOnSiteList);
            }
            throw new BusinessError("表格中[" + examineeInfo.getExamineeId() + "]为已存在的准考证号！");
        }
        throw new BusinessError("表格中存在重复的准考证号！");
    }

    private void isEmptyData(OnSiteExcelTemplateVo vo) {
        if (StringUtils.isEmpty(vo.getExamineeId())) {
            throw new BusinessError("表格中准考证号不能为空！");
        }
        if (StringUtils.isEmpty(vo.getCardId())) {
            throw new BusinessError("表格中证件号不能为空！");
        }
        if (StringUtils.isEmpty(vo.getExamineeName())) {
            throw new BusinessError("表格中姓名不能为空！");
        }
        if (StringUtils.isEmpty(vo.getSchoolName())) {
            throw new BusinessError("表格中生源校不能为空！");
        }
        if (vo.getBatchNum() == null) {
            throw new BusinessError("表格中" + (MkConfig.periodType.equals("1") ? "测试" : "考试") + "场次不能为空！");
        }
        if (vo.getGender() == null) {
            throw new BusinessError("表格中性别不能为空！");
        }
    }

    private Map<Integer, Integer> maxArrCode(List<ExamineeInfo> examineeInfoList) {
        HashMap<Integer, Integer> result = new HashMap<Integer, Integer>();
        if (CollectionUtils.isEmpty(examineeInfoList)) {
            return result;
        }
        Map collect = examineeInfoList.stream().collect(Collectors.groupingBy(ExamineeInfo::getBatchNum, Collectors.toList()));
        for (Map.Entry entry : collect.entrySet()) {
            entry.getValue().sort(Comparator.comparingInt(ExamineeInfo::getArrangedCode).reversed());
            result.put(entry.getKey(), ((ExamineeInfo)entry.getValue().get(0)).getArrangedCode());
        }
        return result;
    }

    @Override
    public ExamineeLoginVo requestLogin(ExamineeDto examineeDto) {
        String taskId = this.configDao.getConfigByKey(this.examInfoPassword, PackagePathUtil.getExamInfoPath(), "TaskId");
        ExamBatch examBatch = this.examBatchService.currentBatchAndCount(taskId);
        if (Objects.isNull(examBatch)) {
            throw new BusinessError((MkConfig.periodType.equals("1") ? "测试" : "考试") + "批次不存在！");
        }
        if (!Constants.ResumeState.RESUME.equals(examineeDto.getResumeFlag()) && !Constants.BatchState.PREPARE.equals(examBatch.getBatchState())) {
            throw new BusinessError("当前阶段禁止考生登录！");
        }
        ExamineeLoginVo examineeLoginVo = new ExamineeLoginVo();
        ExamineeInfo examineeById = this.examineeDao.getEnabledExamineeByExamineeId(taskId, examineeDto.getExamineeId().toUpperCase());
        if (Objects.nonNull(examineeById)) {
            RMap allLoginedMap;
            if (Constants.ExamResultFlag.SUCCEED_EXAM.equals(examineeById.getResultFlag())) {
                if (MkConfig.periodType.equals("1")) {
                    throw new BusinessError("该学生已完成测试，不允许重测！");
                }
                throw new BusinessError("该考生已完成考试，不允许重考！");
            }
            if (Constants.ExamResultFlag.RECOVER_EXAM.equals(examineeById.getResultFlag())) {
                if (MkConfig.periodType.equals("1")) {
                    throw new BusinessError("该学生为待回收学生，不允许登录！");
                }
                throw new BusinessError("该考生为待回收考生，不允许登录！");
            }
            String arrangeCategory = this.configDao.getConfigByKey(this.taskPs, PackagePathUtil.getTaskPath(taskId), "ArrangeCategory");
            if (!"1".equals(arrangeCategory) && "2".equals(arrangeCategory) && !examineeById.getBatchNum().equals(examBatch.getBatchNum())) {
                throw new BusinessError("考生信息不存在！");
            }
            if (!Constants.ResumeState.RESUME.equals(examineeDto.getResumeFlag()) && (allLoginedMap = this.redissonClient.getMap("taskExamineeLoginedList")) != null && Objects.nonNull(allLoginedMap.get(examineeDto.getExamineeId())) && !((ExamineeInfo)allLoginedMap.get(examineeDto.getExamineeId())).getSeatCode().equals(examineeDto.getEcpId())) {
                throw new BusinessError("考生已登录！");
            }
        } else {
            throw new BusinessError("考生信息不存在！");
        }
        examineeLoginVo.setExamineeId(examineeById.getExamineeId());
        examineeLoginVo.setExamineeName(examineeById.getExamineeName());
        examineeLoginVo.setCardId(examineeById.getCardId());
        examineeLoginVo.setTaskId(taskId);
        String s = "data:image/jpeg;base64," + Base64.getMimeEncoder().encodeToString(this.getPhotoBytes(taskId, examineeById.getPhotograph()));
        examineeLoginVo.setPhoto(s);
        LOGGER.info("[requestLogin]End::" + examineeDto.getExamineeId());
        return examineeLoginVo;
    }

    private byte[] getPhotoBytes(String taskId, String photograph) {
        String photoPath = Constants.ResourceContants.RESOURCE_KDXF + File.separator + taskId + File.separator + "Photos";
        String photoAbsPath = Paths.get(photoPath, "Register", photograph).toString();
        File photo = Paths.get(photoPath, "Register", photograph).toFile();
        File defaultPhoto = Paths.get(photoPath, "default.jpg").toFile();
        byte[] bytes = new byte[]{};
        try {
            if (photo.exists() && photo.isFile()) {
                long photoSize = photo.length() / 0x100000L;
                if (photoSize > 2L) {
                    Thumbnails.of(photoAbsPath).size(600, 700).outputFormat("jpg").outputQuality(0.5).toFile(photoAbsPath);
                }
                bytes = FileUtils.readFileToByteArray(photo);
            } else if (defaultPhoto.exists() && defaultPhoto.isFile()) {
                bytes = FileUtils.readFileToByteArray(defaultPhoto);
            }
        }
        catch (IOException e) {
            throw new BusinessError(e.getMessage());
        }
        return bytes;
    }

    @Override
    public ExamineeLoginVo login(ExamineeDto examineeDto) {
        ExamBatch examBatch = this.examBatchService.currentBatchAndCount(examineeDto.getTaskId());
        if (Objects.isNull(examBatch)) {
            throw new BusinessError("无可用场次！");
        }
        if (!Constants.ResumeState.RESUME.equals(examineeDto.getResumeFlag()) && !Constants.BatchState.PREPARE.equals(examBatch.getBatchState())) {
            throw new BusinessError("当前阶段禁止考生登录！");
        }
        RLock lock = this.redissonClient.getLock(examineeDto.getExamineeId());
        try {
            if (lock.tryLock(10L, TimeUnit.SECONDS)) {
                ExamineeInfo examineeById = this.examineeDao.getEnabledExamineeByExamineeId(examineeDto.getTaskId(), examineeDto.getExamineeId().toUpperCase());
                if (Objects.isNull(examineeById)) {
                    if (MkConfig.periodType.equals("1")) {
                        throw new BusinessError("学生信息不存在！");
                    }
                    throw new BusinessError("考生信息不存在！");
                }
                if (Constants.ExamResultFlag.SUCCEED_EXAM.equals(examineeById.getResultFlag())) {
                    if (MkConfig.periodType.equals("1")) {
                        throw new BusinessError("学生测试已完成！");
                    }
                    throw new BusinessError("考生考试已完成！");
                }
                RMap<String, ExamineeInfo> allLoginedMap = this.redissonClient.getMap("taskExamineeLoginedList");
                if (allLoginedMap != null && Objects.nonNull(allLoginedMap.get(examineeDto.getExamineeId())) && !((ExamineeInfo)allLoginedMap.get(examineeDto.getExamineeId())).getSeatCode().equals(examineeDto.getEcpId())) {
                    throw new BusinessError((MkConfig.periodType.equals("1") ? "学生" : "考生") + "已登录！");
                }
                String arrangeCategory = this.configDao.getConfigByKey(this.taskPs, PackagePathUtil.getTaskPath(examineeDto.getTaskId()), "ArrangeCategory");
                if ("1".equals(arrangeCategory) && !examineeById.getBatchNum().equals(examBatch.getBatchNum())) {
                    Examinee examineeExisted = this.examineeDao.getExamineeByBatchAndId(examineeDto.getTaskId(), examBatch.getBatchNum(), examineeDto.getExamineeId());
                    if (Objects.isNull(examineeExisted)) {
                        this.examineeDao.reExamAndInsert(examineeById, examBatch.getBatchNum(), examineeDto.getTaskId());
                    } else {
                        this.examineeDao.reExamAndUpdate(examineeById, examBatch.getBatchNum(), examineeDto.getTaskId());
                    }
                    examineeById.setBatchNum(examBatch.getBatchNum());
                }
                ExamineeLoginVo examineeLoginVo = new ExamineeLoginVo();
                PaperList paperList = null;
                if (!Constants.ResumeState.RESUME.equals(examineeDto.getResumeFlag())) {
                    paperList = this.getPaperList(examineeDto, examBatch);
                    examineeLoginVo.setPaperCode(paperList.getCode());
                    examineeLoginVo.setPrimitiveCode(paperList.getPrimitiveCode());
                    examineeById.setPaperCode(paperList.getCode());
                } else {
                    paperList = this.paperService.getPaperListByCode(examineeDto.getTaskId(), examineeById.getPaperCode());
                    if (Objects.isNull(paperList)) {
                        throw new BusinessError("续考试卷不存在！请重新登录！");
                    }
                    examineeLoginVo.setPaperCode(examineeById.getPaperCode());
                    examineeLoginVo.setPrimitiveCode(paperList.getPrimitiveCode());
                }
                ExamInfoTask curTask = this.examInfoDao.getTaskByTaskIdNoExc(examineeDto.getTaskId());
                if (Objects.isNull(curTask)) {
                    throw new BusinessError("考试任务信息不存在！请重新登录！");
                }
                examineeLoginVo.setBatchNum(examBatch.getBatchNum());
                examineeLoginVo.setTaskId(curTask.getTaskId());
                examineeLoginVo.setTaskName(curTask.getTaskName());
                examineeLoginVo.setVenueName(curTask.getVenueName());
                examineeLoginVo.setVenueCode(curTask.getVenueCode());
                examineeLoginVo.setRoomName(curTask.getExamRoomName());
                examineeById.setSeatCode(examineeDto.getEcpId());
                examineeById.setLoginIp(examineeDto.getLoginIp());
                examineeById.setReserve2(LocalDateTime.now().toString("yyyy-MM-dd HH:mm:ss"));
                examineeById.setBatchNum(examBatch.getBatchNum());
                allLoginedMap.put(examineeById.getCardId(), examineeById);
                ExamineeLoginVo examineeLoginVo2 = examineeLoginVo;
                return examineeLoginVo2;
            }
            try {
                throw new BusinessError("登录失败！请重新登录！");
            }
            catch (InterruptedException e) {
                LOGGER.error(e.getMessage(), e);
                throw new BusinessError("登录失败！请重新登录！");
            }
        }
        finally {
            if (lock.isHeldByCurrentThread()) {
                lock.unlock();
            }
        }
    }

    @Override
    public List<ExamineeInfo> selectExamineeList(SelectExamineeDto selectExamineeDto) throws IllegalAccessException {
        List<ExamineeInfo> examinee = this.examineeDao.getExaminee(selectExamineeDto);
        for (ExamineeInfo examineeInfo : examinee) {
            if (!Constants.ResultState.RE_EXAMINE.equals(examineeInfo.getResultFlag())) continue;
            List<ExamineeInfo> tranExaminee = this.examineeDao.getExamineeById(selectExamineeDto.getTaskId(), examineeInfo.getExamineeId());
            for (ExamineeInfo ex2 : tranExaminee) {
                if (!examineeInfo.getBatchNum().equals(ex2.getChangedBatch())) continue;
                examineeInfo.setChangingBatch(ex2.getBatchNum());
                examineeInfo.setChangingBatchName(ex2.getBatchName());
            }
        }
        return examinee;
    }

    @Override
    public String getExamineeAnswerPassword(String examineeId) {
        if ("Simulation".equals(this.productType) || "Primary".equals(this.productType)) {
            return "dssxbwjls6b6s6h";
        }
        return MD5Helper.getMD5(examineeId + "a2f918118e1248aaa4bce7789a8b9fcd").toUpperCase();
    }

    @Override
    public Integer clearSeatAndIP(String taskId, Integer batchNum) {
        return this.examineeDao.clearSeatAndIP(taskId, batchNum);
    }

    @Override
    public Examinee getExamineeByBatchAndId(String taskId, Integer batchNum, String examineeId) {
        return this.examineeDao.getExamineeByBatchAndId(taskId, batchNum, examineeId);
    }

    @Override
    public Examinee getEnabledExamineeById(String taskId, String examineeId) {
        return this.examineeDao.getEnabledExamineeById(taskId, examineeId);
    }

    @Override
    public Examinee getEnabledExamineeByLoginIp(String taskId, Integer batchNum, String loginIp) {
        return this.examineeDao.getEnabledExamineeByLoginIp(taskId, batchNum, loginIp);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void examineePhoto(String taskId, String examineeId, HttpServletResponse response) {
        OutputStream out = null;
        FileInputStream in = null;
        try {
            ExamineeInfo examineeById = this.examineeDao.getEnabledExamineeByExamineeId(taskId, examineeId.toUpperCase());
            if (ObjectUtils.isEmpty(examineeById)) {
                throw new BusinessError("未查询到考生信息！");
            }
            String photoName = examineeById.getPhotograph();
            String photoPath = null;
            photoPath = StringUtils.isEmpty(photoName) ? Constants.ResourceContants.RESOURCE_KDXF + File.separator + taskId + File.separator + "Photos" + File.separator + "default.jpg" : Constants.ResourceContants.RESOURCE_KDXF + File.separator + taskId + File.separator + "Photos" + File.separator + "Register" + File.separator + photoName;
            File photoFile = new File(photoPath);
            if (photoFile.exists()) {
                long photoSize = photoFile.length() / 0x100000L;
                if (photoSize > 2L) {
                    Thumbnails.of(photoPath).size(600, 700).outputFormat("jpg").outputQuality(0.5).toFile(photoPath);
                }
                in = new FileInputStream(new File(photoPath));
            } else {
                photoPath = Constants.ResourceContants.RESOURCE_KDXF + File.separator + taskId + File.separator + "Photos" + File.separator + "default.jpg";
                in = new FileInputStream(new File(photoPath));
            }
            response.setContentType("image/jpeg");
            out = response.getOutputStream();
            int len = 0;
            byte[] buffer = new byte[10240];
            while ((len = in.read(buffer)) != -1) {
                out.write(buffer, 0, len);
            }
            out.flush();
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        finally {
            try {
                out.close();
                in.close();
            }
            catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public PaperList getPaperList(ExamineeDto examineeDto, ExamBatch examBatch) {
        RMap map = this.redissonClient.getMap(examineeDto.getTaskId() + "_paperGroup");
        String currentGroup = (String)map.get("currentGroup");
        LOGGER.debug("currentGroup: {}", (Object)currentGroup);
        PaperGroup paperGroup = this.paperService.getPaperGroupByCode(examineeDto.getTaskId(), currentGroup);
        if (Objects.isNull(paperGroup)) {
            throw new BusinessError("无可用试卷");
        }
        if (CollectionUtils.isEmpty(paperGroup.getPapers())) {
            throw new BusinessError("无可用试卷");
        }
        String type = this.configDao.getConfigByKey(this.taskPs, PackagePathUtil.getTaskPath(examineeDto.getTaskId()), "AssignRegulationType");
        type = Objects.isNull(type) ? "0" : type;
        Integer paperIndex = this.getPaperCodeByType(Integer.valueOf(type), paperGroup.getPapers(), examineeDto);
        if (Objects.isNull(paperIndex)) {
            throw new BusinessError("组卷配置错误");
        }
        paperGroup.getPapers().get(paperIndex).setPassword(paperGroup.getPassword());
        return paperGroup.getPapers().get(paperIndex);
    }

    private Integer getPaperCodeByType(Integer type, List<PaperList> paperList, ExamineeDto examineeDto) {
        if (type.equals(Constants.AssignRegulationType.RANDOM)) {
            SecureRandom rd = null;
            try {
                rd = SecureRandom.getInstanceStrong();
            }
            catch (NoSuchAlgorithmException e) {
                return null;
            }
            int r = rd.nextInt(500) % paperList.size();
            return r;
        }
        if (type.equals(Constants.AssignRegulationType.ORDER)) {
            return 0;
        }
        if (type.equals(Constants.AssignRegulationType.MODULO)) {
            int m = (examineeDto.getEcpId() - 1) % paperList.size();
            return m;
        }
        return null;
    }
}

