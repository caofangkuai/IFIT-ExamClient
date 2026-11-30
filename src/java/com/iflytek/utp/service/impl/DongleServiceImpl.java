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
            throw new BusinessError("\u8bf7\u8f93\u5165\u6279\u6b21\u7f16\u53f7");
        }
        if (StringUtils.isNotEmpty(pinCodeSign) && !pinCodeSign.equalsIgnoreCase(serPsw = this.mkSerTaskService.getPaperPswFromService(taskId))) {
            throw new BusinessError("\u8bd5\u5377\u4f7f\u7528\u65f6\u95f4\u5df2\u8fc7\u671f\uff0c\u8bf7\u624b\u52a8\u8f93\u5165\u5bc6\u7801\u51fd\u542f\u7528\u8bd5\u5377");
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
        throw new BusinessError("\u5bc6\u7801\u51fd\u65e0\u6548\uff0c\u8bf7\u91cd\u65b0\u8f93\u5165");
    }

    public PaperGroup getPaperGroupByPassword(String pinCode, String taskId) {
        List<PaperGroup> allPaperGroup = this.paperService.getAllPaperGroup(taskId);
        PaperGroup paperGroup = allPaperGroup.stream().filter(pg -> pg.getPassword().equalsIgnoreCase(pinCode)).findFirst().orElseThrow(() -> new BusinessError("\u8bd5\u5377\u5bc6\u7801\u4e0d\u6b63\u786e"));
        return paperGroup;
    }
}

