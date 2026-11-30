/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.impl;

import com.alibaba.fastjson.JSONObject;
import com.iflytek.utp.commons.annotation.TaskTransaction;
import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.DbHelper;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.dao.ConfigDao;
import com.iflytek.utp.dao.ExamBatchDao;
import com.iflytek.utp.dao.pojo.DBParam;
import com.iflytek.utp.dao.pojo.ExamBatch;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.apache.commons.compress.utils.Lists;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.stereotype.Repository;

@Repository
@CacheConfig(cacheNames={"task"})
public class ExamBatchDaoImpl
implements ExamBatchDao {
    private static final Logger LOGGER = LoggerFactory.getLogger(ExamBatchDaoImpl.class);
    @Value(value="${task.password}")
    private String password;
    @Autowired
    private ConfigDao configDao;

    @Override
    public List<ExamBatch> getAllBatchList(String taskId) {
        String path = PackagePathUtil.getTaskPath(taskId);
        String sql = "select * from ExamBatch";
        ArrayList<ExamBatch> examBatches = Lists.newArrayList();
        List<Map<String, Object>> list = DbHelper.dbConnectionSelect(sql, this.password, path);
        for (Map<String, Object> m : list) {
            ExamBatch examBatch = JSONObject.parseObject(JSONObject.toJSONString(m), ExamBatch.class);
            examBatches.add(examBatch);
        }
        return examBatches;
    }

    @Override
    public Integer getMaxBatchNum(String taskId) {
        String sql = "select max(batchNum) from examBatch";
        ArrayList examBatches = Lists.newArrayList();
        Integer maxBatchNum = DbHelper.dbSelectCount(sql, this.password, PackagePathUtil.getTaskPath(taskId), null);
        return maxBatchNum == null ? 0 : maxBatchNum;
    }

    @Override
    public ExamBatch currentBatch(String taskId) {
        String path = PackagePathUtil.getTaskPath(taskId);
        String examBatchNum = this.configDao.getConfigByKey(this.password, path, "CurExamBatch");
        if (examBatchNum == null) {
            throw new BusinessError("\u672a\u67e5\u627e\u5230\u5f53\u524d\u573a\u6b21\u53f7\uff01");
        }
        String examSql = "select * from ExamBatch where BatchNum = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(Integer.parseInt(examBatchNum));
        return DbHelper.dbQueryOne(examSql, this.password, path, dbParam, ExamBatch.class);
    }

    @Override
    public Integer getExamedBatch(String taskId, boolean flag) {
        String path = PackagePathUtil.getTaskPath(taskId);
        String sql = "";
        DBParam dbParam = new DBParam();
        if (flag) {
            sql = "select count(1) from exambatch where RealExamTime is not null or (BatchState = ? and batchnum in(select BatchNum from Examinees where Enabled= ? group by BatchNum having count(*) > 0))";
            dbParam.addParam(Constants.BatchState.EXAMED);
            dbParam.addParam(Constants.Enabled.ALLOWED);
        } else {
            sql = "select count(1) from (select Examinees.BatchNum,count(*) num from Examinees left join ExamBatch on Examinees.BatchNum = ExamBatch.BatchNum where Enabled = ? and ExamBatch.BatchState <> ? group by Examinees.BatchNum) numList  where num>0";
            dbParam.addParam(Constants.Enabled.ALLOWED);
            dbParam.addParam(Constants.BatchState.EXAMED);
        }
        Integer count = DbHelper.dbSelectCount(sql, this.password, path, dbParam);
        return count;
    }

    @Override
    public List<ExamBatch> getExamingBatch(String taskId) {
        String path = PackagePathUtil.getTaskPath(taskId);
        String sql = "select * from ExamBatch where BatchState in (?,?) ";
        DBParam dbParam = new DBParam();
        dbParam.addParam(Constants.BatchState.PREPARE);
        dbParam.addParam(Constants.BatchState.EXAMING);
        LOGGER.info("\u83b7\u53d6\u5df2\u8003\u6216\u672a\u8003\u573a\u6b21\u5217\u8868\u6570\u636e\u5e93\u8def\u5f84\u548csql\u5206\u522b\u4e3a\uff1a{},{}", (Object)path, (Object)sql);
        ArrayList<ExamBatch> examBatches = Lists.newArrayList();
        List<Map<String, Object>> list = DbHelper.dbConnectionSelect(sql, this.password, path, dbParam);
        for (Map<String, Object> m : list) {
            ExamBatch examBatch = JSONObject.parseObject(JSONObject.toJSONString(m), ExamBatch.class);
            examBatches.add(examBatch);
        }
        return examBatches;
    }

    @Override
    public List<ExamBatch> getUnExamingBatch(String taskId) {
        String sql = "select * from ExamBatch where BatchState = 0";
        return DbHelper.dbQuery(sql, this.password, PackagePathUtil.getTaskPath(taskId), ExamBatch.class);
    }

    @Override
    public ExamBatch getBatchByBatchNum(String taskId, Integer batchNum) {
        String examSql = "select * from ExamBatch where BatchNum = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(batchNum);
        return DbHelper.dbQueryOne(examSql, this.password, PackagePathUtil.getTaskPath(taskId), dbParam, ExamBatch.class);
    }

    @Override
    public Boolean updateBatchStateByNum(String taskId, Integer batchNum, Integer batchState) {
        String path = PackagePathUtil.getTaskPath(taskId);
        String sql = "update ExamBatch set BatchState = ? where BatchNum = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(batchState);
        dbParam.addParam(batchNum);
        Integer result = DbHelper.dbConnectionUpdate(sql, this.password, path, dbParam);
        if (result > 0) {
            return true;
        }
        throw new BusinessError("\u66f4\u65b0\u573a\u6b21\u72b6\u6001\u5931\u8d25\uff01");
    }

    @Override
    public void DisabledBeforeBatchState(String taskId, Integer batchNum) {
        String path = PackagePathUtil.getTaskPath(taskId);
        String sql = "update ExamBatch set BatchState = ? where BatchNum < ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(Constants.BatchState.EXAMED);
        dbParam.addParam(batchNum);
        DbHelper.dbConnectionUpdate(sql, this.password, path, dbParam);
    }

    @Override
    public Boolean startExam(String taskId, Integer batchNum) {
        String path = PackagePathUtil.getTaskPath(taskId);
        String sql = "update ExamBatch set RealExamTime = ?, BatchState=2 where BatchNum = ?";
        Date d = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        DBParam dbParam = new DBParam();
        dbParam.addParam(sdf.format(d));
        dbParam.addParam(batchNum);
        Integer result = DbHelper.dbConnectionUpdate(sql, this.password, path, dbParam);
        if (result > 0) {
            return true;
        }
        throw new BusinessError("\u66f4\u65b0\u573a\u6b21\u5b9e\u9645\u5f00\u8003\u65f6\u95f4\u5931\u8d25\uff01");
    }

    @Override
    public List<ExamBatch> getBatchListByExamineeId(String taskId, String examineeId) {
        String sql = "select ExamBatch.* from Examinees left join ExamBatch on Examinees.BatchNum = ExamBatch.BatchNum where Examinees.ExamineeId = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(examineeId);
        return DbHelper.dbQuery(sql, this.password, taskId, dbParam, ExamBatch.class);
    }

    @Override
    public List<ExamBatch> getUnExaminedBatch(String taskId) {
        String sql = "select b.*,count(e.ExamineeId) as countExamineeByBatchNum from ExamBatch b left join Examinees e on e.BatchNum = b.BatchNum and e.Enabled = 1 where b.BatchState = 0 group by b.BatchNum order by b.BatchNum asc";
        return DbHelper.dbQuery(sql, this.password, PackagePathUtil.getTaskPath(taskId), ExamBatch.class);
    }

    @Override
    @TaskTransaction(value="taskId")
    public boolean insertExamBatch(ExamBatch examBatch, String taskId) {
        String path = PackagePathUtil.getTaskPath(taskId);
        String insertSql = "insert into ExamBatch(BatchCode,BatchNum,BatchPeriod,BatchName,BatchState,BatchType,AllowLoginTime,BeginTime,EndTime,PaperGroupCode,RealExamTime,CreateTime) values(?,?,?,?,?,?,?,?,?,?,?,?)";
        DBParam dbParam = new DBParam();
        dbParam.addParam(examBatch.getBatchCode());
        dbParam.addParam(examBatch.getBatchNum());
        dbParam.addParam(examBatch.getBatchPeriod());
        dbParam.addParam(examBatch.getBatchName());
        dbParam.addParam(examBatch.getBatchState());
        dbParam.addParam(examBatch.getBatchType());
        dbParam.addParam(examBatch.getAllowLoginTime());
        dbParam.addParam(examBatch.getBeginTime());
        dbParam.addParam(examBatch.getEndTime());
        dbParam.addParam(examBatch.getPaperGroupCode());
        dbParam.addParam(examBatch.getRealExamTime());
        dbParam.addParam(examBatch.getCreateTime());
        Integer result = DbHelper.dbConnectionUpdate(insertSql, this.password, path, dbParam);
        if (result > 0) {
            return true;
        }
        LOGGER.error("\u65b0\u589eExamBath\u5931\u8d25\uff01");
        return false;
    }

    @Override
    @TaskTransaction(value="taskId")
    public boolean batchInsertExamBatches(List<ExamBatch> examBatches, String taskId) {
        String path = PackagePathUtil.getTaskPath(taskId);
        String insertSql = "insert into ExamBatch(BatchCode,BatchNum,BatchPeriod,BatchName,BatchType,BeginTime,EndTime,PaperGroupCode,CreateTime) values(?,?,?,?,?,?,?,?,?)";
        ArrayList<DBParam> dbParams = Lists.newArrayList();
        for (ExamBatch examBatch : examBatches) {
            DBParam dbParam = new DBParam();
            dbParam.addParam(examBatch.getBatchCode());
            dbParam.addParam(examBatch.getBatchNum());
            dbParam.addParam(examBatch.getBatchPeriod());
            dbParam.addParam(examBatch.getBatchName());
            dbParam.addParam(examBatch.getBatchType());
            dbParam.addParam(examBatch.getBeginTime());
            dbParam.addParam(examBatch.getEndTime());
            dbParam.addParam(examBatch.getPaperGroupCode());
            dbParam.addParam(examBatch.getCreateTime());
            dbParams.add(dbParam);
        }
        return DbHelper.batchInsert(insertSql, this.password, path, dbParams);
    }

    @Override
    public Integer clearExamBatch(String taskId) {
        String sql = "delete from ExamBatch";
        return DbHelper.dbConnectionUpdate(sql, this.password, PackagePathUtil.getTaskPath(taskId), null);
    }

    @Override
    public Integer deleteExamBatch(Integer batchNum, String taskId) {
        String sql = "delete from ExamBatch where BatchNum > ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(batchNum);
        return DbHelper.dbConnectionUpdate(sql, this.password, PackagePathUtil.getTaskPath(taskId), dbParam);
    }

    @Override
    public Integer updateExamBatchPaperCode(String paperCode, String taskId, Integer batchNum) {
        String sql = "update Exambatch set PaperGroupCode = ? where BatchNum = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(paperCode);
        dbParam.addParam(batchNum);
        return DbHelper.dbConnectionUpdate(sql, this.password, PackagePathUtil.getTaskPath(taskId), dbParam);
    }

    @Override
    public Integer forceEnvExamBatchComplate() {
        List<ExamBatch> unExamingBatch = this.getUnExamingBatch("1000");
        List unExamingBatchNums = unExamingBatch.stream().map(ExamBatch::getBatchNum).collect(Collectors.toList());
        String sql = "update ExamBatch set BatchState = 3 where BatchState in (1,2)";
        DbHelper.dbConnectionUpdate(sql, this.password, PackagePathUtil.getTaskPath("1000"), null);
        String delete = "delete from ExamBatch where BatchState = 0";
        DbHelper.dbConnectionUpdate(delete, this.password, PackagePathUtil.getTaskPath("1000"), null);
        StringBuilder sb = new StringBuilder();
        sb.append("delete from Examinees where BatchNum in (");
        for (Integer batchNum : unExamingBatchNums) {
            sb.append(batchNum).append(",");
        }
        String updaetSql = unExamingBatchNums.size() > 0 ? sb.deleteCharAt(sb.lastIndexOf(",")).append(")").toString() : sb.append(")").toString();
        return DbHelper.dbConnectionUpdate(updaetSql, this.password, PackagePathUtil.getTaskPath("1000"), null);
    }

    @Override
    public List<ExamBatch> getBatchRecent6Times() {
        String sql = "select * from ExamBatch where BatchState = ? and RealExamTime is not null and RealExamTime !='' order by BatchNum desc LIMIT 6";
        DBParam dbParam = new DBParam();
        dbParam.addParam(Constants.BatchState.EXAMED);
        return DbHelper.dbQuery(sql, this.password, PackagePathUtil.getTaskPath("1000"), dbParam, ExamBatch.class);
    }

    @Override
    public void setCompleteBatchState(String taskId) {
        String sql = "update ExamBatch set BatchState = 3";
        DbHelper.dbConnectionUpdate(sql, this.password, PackagePathUtil.getTaskPath(taskId), null);
    }
}

