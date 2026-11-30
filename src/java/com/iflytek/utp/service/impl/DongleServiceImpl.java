/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service.impl;

import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.MD5Helper;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.commons.util.kernel.KernelUtil;
import com.iflytek.utp.dao.ConfigDao;
import com.iflytek.utp.dao.pojo.PaperGroup;
import com.iflytek.utp.service.DongleService;
import com.iflytek.utp.service.ExamBatchService;
import com.iflytek.utp.service.MkTaskService;
import com.iflytek.utp.service.PaperService;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import org.redisson.api.RMap;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class DongleServiceImpl
implements DongleService {
    @Value(value="${resource.password:d5bea6dcb7264e0c80350e3a58df5db4}")
    private String resourceNum;
    @Autowired
    private ConfigDao configDao;
    @Autowired
    private PaperService paperService;
    @Autowired
    private ExamBatchService examBatchService;
    @Autowired
    private RedissonClient redissonClient;
    @Autowired
    private MkTaskService mkSerTaskService;

    @Override
    public Boolean checkDog() {
        return KernelUtil.isDongleExist();
    }

    @Override
    public Boolean verifyAllDonglePassword(String taskId) {
        String verifyData = this.configDao.getConfigByKey(this.resourceNum, PackagePathUtil.getResourcePath(taskId), "VerifyData");
        if (StringUtils.isBlank(verifyData)) {
            return false;
        }
        return KernelUtil.verifyAllDonglePassword(verifyData);
    }

    @Override
    public String getCurDonglePassword() {
        return KernelUtil.getCurDonglePassword();
    }

    @Override
    public PaperGroup verifyPassword(Integer batchNum, String password, String pinCodeSign, String taskId) {
        String serPsw;
        if (Objects.isNull(batchNum)) {
            throw new BusinessError("请输入批次编号");
        }
        if (StringUtils.isNotEmpty(pinCodeSign) && !pinCodeSign.equalsIgnoreCase(serPsw = this.mkSerTaskService.getPaperPswFromService(taskId))) {
            throw new BusinessError("试卷使用时间已过期，请手动输入密码函启用试卷");
        }
        String encryptPsw = StringUtils.isNotEmpty(pinCodeSign) ? pinCodeSign : MD5Helper.getMD5(taskId + "_" + password);
        PaperGroup paperGroup = this.getPaperGroupByPassword(encryptPsw, taskId);
        boolean pick = true;
        if (StringUtils.isNotBlank(paperGroup.getBatchList())) {
            String[] split = paperGroup.getBatchList().split(",");
            List<String> list = Arrays.asList(split);
            pick = list.contains(String.valueOf(batchNum));
        }
        if (pick) {
            RMap<String, String> map = this.redissonClient.getMap(taskId + "_paperGroup");
            map.put(paperGroup.getCode(), password);
            map.put("currentGroup", paperGroup.getCode());
            paperGroup.setPapers(this.paperService.getPaperListCodeAndName(taskId, paperGroup.getCode()));
            this.examBatchService.updateExamBatchPaperCode(paperGroup.getCode(), taskId, batchNum);
            return paperGroup;
        }
        throw new BusinessError("密码函无效，请重新输入");
    }

    public PaperGroup getPaperGroupByPassword(String pinCode, String taskId) {
        List<PaperGroup> allPaperGroup = this.paperService.getAllPaperGroup(taskId);
        PaperGroup paperGroup = allPaperGroup.stream().filter(pg -> pg.getPassword().equalsIgnoreCase(pinCode)).findFirst().orElseThrow(() -> new BusinessError("试卷密码不正确"));
        return paperGroup;
    }
}

