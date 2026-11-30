/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service.impl;

import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.FileUtils;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.dao.ConfigDao;
import com.iflytek.utp.dao.ExamBatchDao;
import com.iflytek.utp.dao.ExamInfoDao;
import com.iflytek.utp.dao.PaperDao;
import com.iflytek.utp.dao.pojo.ExamBatch;
import com.iflytek.utp.dao.pojo.ExamInfoTask;
import com.iflytek.utp.dao.pojo.PaperGroup;
import com.iflytek.utp.dao.pojo.PaperList;
import com.iflytek.utp.dao.vo.PaperPackageVo;
import com.iflytek.utp.dao.vo.PeriodBatchVo;
import com.iflytek.utp.service.PaperService;
import com.iflytek.utp.service.ResourcesImporter;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.compress.utils.Lists;
import org.redisson.api.RMap;
import org.redisson.api.RedissonClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class PaperServiceImpl
implements PaperService {
    private static final Logger LOGGER = LoggerFactory.getLogger(PaperServiceImpl.class);
    @Autowired
    private PaperDao paperDao;
    @Autowired
    private ExamInfoDao examInfoDao;
    @Autowired
    private ExamBatchDao examBatchDao;
    @Autowired
    private ResourcesImporter resourcesImporter;
    @Autowired
    private ConfigDao configDao;
    @Autowired
    private RedissonClient redissonClient;
    @Value(value="${resource.password:d5bea6dcb7264e0c80350e3a58df5db4}")
    private String resourceNum;

    @Override
    public List<PaperGroup> getAllPaperGroup(String taskId) {
        return this.paperDao.getPaperGroup(taskId);
    }

    @Override
    public PaperGroup getPaperGroupByCode(String taskId, String paperGroupCode) {
        if (StringUtils.isAnyBlank(taskId, paperGroupCode)) {
            return null;
        }
        return this.paperDao.getPaperGroupByCode(taskId, paperGroupCode);
    }

    @Override
    public PaperGroup getPaperGroupByPassword(String taskId, String psw) {
        return this.paperDao.getPaperGroupByPassword(taskId, psw);
    }

    @Override
    public boolean deletePapers(String taskId) {
        block5: {
            ExamInfoTask task = this.examInfoDao.getTaskByTaskId(taskId);
            if (task != null) {
                List<ExamBatch> examingBatchList = this.examBatchDao.getExamingBatch(taskId);
                if (task.getStatus().equals(Constants.TaskStatus.EXAMING) || task.getStatus().equals(Constants.TaskStatus.EXAMED) || CollectionUtils.isNotEmpty(examingBatchList)) {
                    throw new BusinessError("\u8fdb\u884c\u4e2d\u6216\u5df2\u7ed3\u675f\u7684\u4efb\u52a1\uff0c\u4e0d\u80fd\u5220\u9664\u8bd5\u5377\uff01");
                }
                try {
                    String paperPath = Constants.ResourceContants.RESOURCE_KDXF + File.separator + task.getTaskId() + File.separator + "Papers";
                    FileUtils.deleteFolderOrFile(paperPath);
                    if (!this.examInfoDao.updatePaperStatus(task.getTaskId(), "", false)) {
                        throw new BusinessError("\u66f4\u65b0\u8bd5\u5377\u72b6\u6001\u5931\u8d25");
                    }
                    break block5;
                }
                catch (Exception e) {
                    throw new BusinessError("\u5220\u9664\u8bd5\u5377\u5305\u5931\u8d25");
                }
            }
            throw new BusinessError("\u4efb\u52a1Id\u4e0d\u5b58\u5728");
        }
        return true;
    }

    @Override
    public List<PaperPackageVo> getPaperPackage(String taskId) {
        List<PaperGroup> list = this.paperDao.getPaperGroup(taskId);
        if (CollectionUtils.isEmpty(list)) {
            throw new BusinessError("\u672a\u627e\u5230\u76f8\u5173\u8bd5\u5377\u7ec4");
        }
        ArrayList<PaperPackageVo> paperPackageVos = Lists.newArrayList();
        List<PaperList> allPapers = this.paperDao.getAllPapers(taskId);
        List<ExamBatch> allBatchList = this.examBatchDao.getAllBatchList(taskId);
        for (PaperGroup paperGroup : list) {
            List papers = allPapers.stream().filter(paperList -> paperGroup.getCode().equals(paperList.getPaperGroupCode())).collect(Collectors.toList());
            PaperPackageVo paperPackageVo = new PaperPackageVo();
            String batchList = paperGroup.getBatchList();
            if (!StringUtils.isNotEmpty(batchList)) continue;
            List<String> periods = Arrays.asList(batchList.split(","));
            ArrayList<PeriodBatchVo> periodBatchVos = Lists.newArrayList();
            for (String period : periods) {
                PeriodBatchVo periodBatchVo = new PeriodBatchVo();
                List examBatchList = allBatchList.stream().filter(batch -> Integer.parseInt(period) == batch.getBatchNum()).collect(Collectors.toList());
                ArrayList<Integer> batches = Lists.newArrayList();
                ArrayList<String> batchesName = Lists.newArrayList();
                for (ExamBatch examBatch : examBatchList) {
                    batches.add(examBatch.getBatchNum());
                    batchesName.add(examBatch.getBatchName());
                }
                periodBatchVo.setPeriod(Integer.parseInt(period));
                periodBatchVo.setBatches(batches);
                periodBatchVo.setBatchesName(batchesName);
                periodBatchVos.add(periodBatchVo);
            }
            paperPackageVo.setPeriodBatches(periodBatchVos);
            paperPackageVo.setBeginTime(paperGroup.getBeginTime());
            paperPackageVo.setEndTime(paperGroup.getEndTime());
            paperPackageVo.setActiveBeginTime(paperGroup.getActiveBeginTime());
            paperPackageVo.setActiveEndTime(paperGroup.getActiveEndTime());
            paperPackageVo.setPaperGroupName(paperGroup.getName());
            paperPackageVo.setPaperCount(papers.size());
            paperPackageVos.add(paperPackageVo);
        }
        return paperPackageVos;
    }

    @Override
    public Integer insertPaper(MultipartFile file, String taskId) {
        this.resourcesImporter.importPaper(file, taskId);
        return 1;
    }

    @Override
    public String getConfig(String taskId, String key) {
        RMap<String, String> taskconfigs = this.redissonClient.getMap("task_configurations");
        String value = null;
        if (taskconfigs.containsKey(key)) {
            value = taskconfigs.get(key).toString();
        } else {
            value = this.configDao.getConfigByKey(this.resourceNum, PackagePathUtil.getResourcePath(taskId), key);
            value = value == null ? "" : value;
            taskconfigs.put(key, value);
        }
        return value;
    }

    @Override
    public PaperList getPaperListByCode(String taskId, String code) {
        return this.paperDao.getPaperListByCode(taskId, code);
    }

    @Override
    public List<PaperList> getPaperListCodeAndName(String taskId, String paperGroupCode) {
        return this.paperDao.getPaperListCodeAndName(taskId, paperGroupCode);
    }
}

