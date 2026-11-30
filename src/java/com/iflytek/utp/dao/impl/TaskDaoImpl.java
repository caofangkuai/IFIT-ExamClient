/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.impl;

import com.alibaba.fastjson.JSONObject;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.DbHelper;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.dao.ConfigDao;
import com.iflytek.utp.dao.TaskDao;
import com.iflytek.utp.dao.dto.BatchPaperDto;
import com.iflytek.utp.dao.pojo.DBParam;
import com.iflytek.utp.dao.pojo.ExamBatch;
import com.iflytek.utp.dao.pojo.ExamInfoTask;
import com.iflytek.utp.dao.pojo.TaskDetailParams;
import com.iflytek.utp.dao.vo.BatchPaperVo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.compress.utils.Lists;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.aop.framework.AopContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

@Repository
public class TaskDaoImpl
implements TaskDao {
    private static final Logger LOGGER = LoggerFactory.getLogger(TaskDaoImpl.class);
    @Autowired
    private ConfigDao configDao;
    @Value(value="${task.password:9290c9fe-3059-4651-a831-ae031801d523}")
    protected String taskPassword;
    @Value(value="${examInfo.password}")
    protected String examInfoPassword;

    @Override
    public List<BatchPaperVo> getPaperInfo(String taskId) {
        List<BatchPaperDto> paperGroup = ((TaskDao)AopContext.currentProxy()).getPaperGroup(taskId);
        ArrayList<BatchPaperVo> result = Lists.newArrayList();
        paperGroup.stream().forEach(paper -> {
            if (paper.getReserver2().trim().length() > 0) {
                BatchPaperVo batchPaperVo = new BatchPaperVo();
                batchPaperVo.setBatchPaperDto((BatchPaperDto)paper);
                DBParam dbParam = new DBParam();
                String sql = "select BatchCode,BatchNum,BatchName from ExamBatch where BatchPeriod in (?)";
                dbParam.addParam(paper.getReserver2());
                String taskPath = PackagePathUtil.getTaskPath(taskId);
                List<Map<String, Object>> list = DbHelper.dbConnectionSelect(sql, this.taskPassword, taskPath, dbParam);
                ArrayList<ExamBatch> examBatches = Lists.newArrayList();
                if (CollectionUtils.isNotEmpty(list)) {
                    for (Map<String, Object> m : list) {
                        ExamBatch examBatch = JSONObject.parseObject(JSONObject.toJSONString(m), ExamBatch.class);
                        examBatches.add(examBatch);
                    }
                    batchPaperVo.setBatchList(examBatches);
                    result.add(batchPaperVo);
                }
            }
        });
        return result;
    }

    @Override
    public List<BatchPaperDto> getPaperGroup(String taskId) {
        String resourcePath = PackagePathUtil.getResourcePath(taskId);
        String sql = "select pg.Code,pg.Name ,pg.Reserver2,count(pl.PaperGroupCode) count from PaperGroup pg left join PaperList pl on pg.Code = pl.PaperGroupCode group by pg.code";
        List<Map<String, Object>> list = DbHelper.dbConnectionSelect(sql, this.taskPassword, resourcePath);
        ArrayList<BatchPaperDto> batchPaperDtos = Lists.newArrayList();
        if (CollectionUtils.isNotEmpty(list)) {
            for (Map<String, Object> m : list) {
                BatchPaperDto batchPaperDto = JSONObject.parseObject(JSONObject.toJSONString(m), BatchPaperDto.class);
                batchPaperDtos.add(batchPaperDto);
            }
        }
        return batchPaperDtos;
    }

    @Override
    public boolean updateConfig(String taskId, String key, String value) {
        String sql = "update Configuration set Value=? where Key=?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(key);
        dbParam.addParam(value);
        DbHelper.dbConnectionUpdate(sql, this.taskPassword, PackagePathUtil.getTaskPath(taskId), dbParam);
        return true;
    }

    @Override
    public boolean updateConfig(String managerCenterId, String taskId, Map<String, String> keys) {
        return false;
    }

    @Override
    public List<ExamBatch> getExamBatchList(TaskDetailParams taskDetailParams) {
        String sql = "select * from ExamBatch";
        DBParam dbParam = new DBParam();
        if (taskDetailParams.getBatchNum() != null) {
            sql = sql + " where BatchNum = ?";
            dbParam.addParam(taskDetailParams.getBatchNum());
        }
        String taskPath = PackagePathUtil.getTaskPath(taskDetailParams.getTaskId());
        List<Map<String, Object>> list = DbHelper.dbConnectionSelect(sql, this.taskPassword, taskPath, dbParam);
        ArrayList<ExamBatch> examBatches = Lists.newArrayList();
        if (CollectionUtils.isNotEmpty(list)) {
            for (Map<String, Object> m : list) {
                ExamBatch examBatch = JSONObject.parseObject(JSONObject.toJSONString(m), ExamBatch.class);
                examBatches.add(examBatch);
            }
        }
        return examBatches;
    }

    @Override
    public ExamBatch getExamBatchByBatchNum(String managerCenterId, String taskId, String batchNum) {
        return null;
    }

    @Override
    public ExamInfoTask getTaskInfoById(String taskId) {
        String sql = "select * from TaskList where TaskId = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(taskId);
        ExamInfoTask taskInfo = DbHelper.dbQueryOne(sql, this.examInfoPassword, PackagePathUtil.getExamInfoPath(), dbParam, ExamInfoTask.class);
        if (Objects.isNull(taskInfo)) {
            throw new BusinessError("\u672a\u627e\u5230\u8be5\u4efb\u52a1\u4fe1\u606f\uff01");
        }
        return taskInfo;
    }

    @Override
    public Boolean updateTaskStatus(String taskId, Integer status) {
        String sql = "update TaskList set Status = ? where TaskId= ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(status);
        dbParam.addParam(taskId);
        Integer result = DbHelper.dbConnectionUpdate(sql, this.examInfoPassword, PackagePathUtil.getExamInfoPath(), dbParam);
        if (result > 0) {
            return true;
        }
        LOGGER.error("\u66f4\u65b0\u4efb\u52a1\u72b6\u6001\u5931\u8d25\uff01");
        return false;
    }

    @Override
    public String getTaskConfig(String taskId, String key) {
        return this.configDao.getConfigByKey(this.taskPassword, PackagePathUtil.getTaskPath(taskId), key);
    }
}

