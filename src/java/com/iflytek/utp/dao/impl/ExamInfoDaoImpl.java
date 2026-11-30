/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.impl;

import com.alibaba.fastjson.JSONObject;
import com.iflytek.utp.commons.annotation.ExamInfoTransaction;
import com.iflytek.utp.commons.config.MkConfig;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.DbHelper;
import com.iflytek.utp.commons.util.JsonUtil;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.commons.util.StringUtils;
import com.iflytek.utp.dao.ConfigDao;
import com.iflytek.utp.dao.ExamInfoDao;
import com.iflytek.utp.dao.ExamineeDao;
import com.iflytek.utp.dao.pojo.DBParam;
import com.iflytek.utp.dao.pojo.ExamInfoPaper;
import com.iflytek.utp.dao.pojo.ExamInfoTask;
import com.iflytek.utp.dao.pojo.MkTaskInfo;
import com.iflytek.utp.dao.pojo.MkTaskParams;
import io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.compress.utils.Lists;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.stereotype.Repository;

@Repository
@CacheConfig(cacheNames={"examInfo"})
public class ExamInfoDaoImpl
implements ExamInfoDao {
    @Autowired
    ExamineeDao examineeDao;
    @Autowired
    private ConfigDao configDao;
    private static final Logger LOGGER = LoggerFactory.getLogger(ExamInfoDaoImpl.class);
    @Value(value="${examInfo.password:dssxbwjls6b6s6h}")
    private String password;

    @Override
    public List<ExamInfoTask> listTask(String taskId) {
        String sql;
        String path = PackagePathUtil.getExamInfoPath();
        LOGGER.info("\u83b7\u53d6\u4efb\u52a1\u5217\u8868\u8bf7\u6c42\u6570\u636e\u5e93\u8def\u5f84\u4e3a\uff1a{}", (Object)path);
        DBParam dbParam = new DBParam();
        if (StringUtils.isBlank(taskId)) {
            sql = "select * from TaskList where Type = 0 order by (case Status when 0 then 1 when 1 then 1 when 2 then 2 when 3 then 2 else Status end),  begindate desc";
        } else {
            sql = "select * from TaskList where TaskId = ? and Type = 0  order by (case Status when 0 then 1 when 1 then 1 when 2 then 2 when 3 then 2 else Status end),  begindate desc";
            dbParam.addParam(taskId);
        }
        ArrayList<ExamInfoTask> examInfoTasks = Lists.newArrayList();
        List<Map<String, Object>> tasks = DbHelper.dbConnectionSelect(sql, this.password, path, dbParam);
        for (Map<String, Object> m : tasks) {
            ExamInfoTask examInfoTask = JSONObject.parseObject(JSONObject.toJSONString(m), ExamInfoTask.class);
            examInfoTask.setExamineeCount(this.examineeDao.getExamineeCount(examInfoTask.getTaskId()));
            examInfoTask.setOriginOnSiteCount(this.examineeDao.getOriginOnSiteCount(examInfoTask.getTaskId()));
            examInfoTasks.add(examInfoTask);
        }
        return examInfoTasks;
    }

    @Override
    public ExamInfoTask getTaskByTaskId(String taskId) {
        String path = PackagePathUtil.getExamInfoPath();
        DBParam dbParam = new DBParam();
        dbParam.addParam(taskId);
        String sql = "select * from TaskList where TaskId = ?";
        List<Map<String, Object>> tasks = DbHelper.dbConnectionSelect(sql, this.password, path, dbParam);
        ArrayList<ExamInfoTask> examInfoTasks = Lists.newArrayList();
        for (Map<String, Object> m : tasks) {
            ExamInfoTask examInfoTask = JSONObject.parseObject(JSONObject.toJSONString(m), ExamInfoTask.class);
            examInfoTasks.add(examInfoTask);
        }
        if (CollectionUtils.isEmpty(examInfoTasks)) {
            throw new BusinessError("\u672a\u627e\u5230\u8be5\u4efb\u52a1\uff01");
        }
        return (ExamInfoTask)examInfoTasks.get(0);
    }

    @Override
    public boolean insertTask(ExamInfoTask task) {
        String path = PackagePathUtil.getExamInfoPath();
        String insertSql = "insert into TaskList(TaskId,TaskName,VenueCode,BeginDate,EndDate,VenueName,Status,Type,PlanName,ExamRoomName,PlanId,ExamineeCount,ExamMachineCount,Memo,PaperNum,TeacherList,ClassList) values(?,?,?,?,?,?,? ,?,?,?,?,?,?,?,?,?,?)";
        DBParam dbParam = new DBParam();
        dbParam.addParam(task.getTaskId());
        dbParam.addParam(task.getTaskName());
        dbParam.addParam(task.getVenueCode());
        dbParam.addParam(task.getBeginDate());
        dbParam.addParam(task.getEndDate());
        dbParam.addParam(task.getVenueName());
        dbParam.addParam(task.getStatus());
        dbParam.addParam(task.getType());
        dbParam.addParam(task.getPlanName());
        dbParam.addParam(task.getExamRoomName());
        dbParam.addParam(task.getPlanId());
        dbParam.addParam(task.getExamineeCount());
        dbParam.addParam(task.getExamMachineCount());
        dbParam.addParam(task.getMemo());
        dbParam.addParam(task.getPaperNum());
        dbParam.addParam(task.getTeacherList());
        dbParam.addParam(task.getClassList());
        Integer result = DbHelper.dbConnectionUpdate(insertSql, this.password, path, dbParam);
        if (result > 0) {
            return true;
        }
        LOGGER.error("\u65b0\u589e\u4efb\u52a1\u5931\u8d25\uff01");
        return false;
    }

    @Override
    @CacheEvict(key="'taskList'", beforeInvocation=true)
    public boolean updatePaperStatus(String taskId, String fileName, boolean status) {
        String path = PackagePathUtil.getExamInfoPath();
        DBParam dbParam = new DBParam();
        String sql = "update TaskList set PaperStatus = ?,Memo = ? where TaskId= ?";
        dbParam.addParam(status ? 1 : 0);
        dbParam.addParam(fileName);
        dbParam.addParam(taskId);
        Integer result = DbHelper.dbConnectionUpdate(sql, this.password, path, dbParam);
        if (result > 0) {
            return true;
        }
        LOGGER.error("\u66f4\u65b0\u8bd5\u5377\u72b6\u6001\u5931\u8d25\uff01");
        return false;
    }

    @Override
    public boolean endTask(String taskId) {
        String path = PackagePathUtil.getExamInfoPath();
        DBParam dbParam = new DBParam();
        String sql = "update TaskList set Status=2 where TaskId=?";
        dbParam.addParam(taskId);
        Integer result = DbHelper.dbConnectionUpdate(sql, this.password, path, dbParam);
        if (result > 0) {
            return true;
        }
        LOGGER.error("\u7ed3\u675f\u4efb\u52a1\u5931\u8d25\uff01");
        throw new BusinessError("\u7ed3\u675f\u4efb\u52a1\u5931\u8d25\uff01");
    }

    @Override
    public boolean deleteTask(String taskId) {
        String path = PackagePathUtil.getExamInfoPath();
        DBParam dbParam = new DBParam();
        String sql = "delete from TaskList where TaskId=?";
        dbParam.addParam(taskId);
        Integer result = DbHelper.dbConnectionUpdate(sql, this.password, path, dbParam);
        if (result > 0) {
            return true;
        }
        LOGGER.error("\u5220\u9664\u4efb\u52a1\u5931\u8d25\uff01");
        return false;
    }

    @Override
    public ExamInfoTask getTask(String taskId) {
        String path = PackagePathUtil.getExamInfoPath();
        String sql = "select * from TaskList where TaskId = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(taskId);
        List<Map<String, Object>> tasks = DbHelper.dbConnectionSelect(sql, this.password, path, dbParam);
        ArrayList<ExamInfoTask> examInfoTasks = Lists.newArrayList();
        for (Map<String, Object> m : tasks) {
            ExamInfoTask examInfoTask = JSONObject.parseObject(JSONObject.toJSONString(m), ExamInfoTask.class);
            examInfoTasks.add(examInfoTask);
        }
        ExamInfoTask examInfoTask = null;
        if (!CollectionUtils.isEmpty(examInfoTasks)) {
            examInfoTask = (ExamInfoTask)examInfoTasks.get(0);
        }
        return examInfoTask;
    }

    @Override
    public ExamInfoTask getTaskByTaskIdNoExc(String taskId) {
        String path = PackagePathUtil.getExamInfoPath();
        String sql = "select * from TaskList where TaskId = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(taskId);
        List<Map<String, Object>> tasks = DbHelper.dbConnectionSelect(sql, this.password, path, dbParam);
        ArrayList<ExamInfoTask> examInfoTasks = Lists.newArrayList();
        for (Map<String, Object> m : tasks) {
            ExamInfoTask examInfoTask = JSONObject.parseObject(JSONObject.toJSONString(m), ExamInfoTask.class);
            examInfoTasks.add(examInfoTask);
        }
        if (CollectionUtils.isEmpty(examInfoTasks)) {
            return null;
        }
        return (ExamInfoTask)examInfoTasks.get(0);
    }

    @Override
    public boolean updateTaskStatus(String taskId, Integer status) {
        String path = PackagePathUtil.getExamInfoPath();
        String sql = "update TaskList set Status = ? where TaskId = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(status);
        dbParam.addParam(taskId);
        DbHelper.dbConnectionUpdate(sql, this.password, path, dbParam);
        return true;
    }

    @Override
    public List<ExamInfoTask> listTaskByVenueCode(String venueCode) {
        String sql = "select * from TaskList where VenueCode = ? and Type = 0  order by (case Status when 0 then 1 when 1 then 1 when 2 then 2 when 3 then 2 else Status end),  begindate desc";
        DBParam dbParam = new DBParam();
        dbParam.addParam(venueCode);
        List<ExamInfoTask> examInfoTasks = DbHelper.dbQuery(sql, this.password, PackagePathUtil.getExamInfoPath(), dbParam, ExamInfoTask.class);
        for (ExamInfoTask examInfoTask : examInfoTasks) {
            examInfoTask.setExamineeCount(this.examineeDao.getExamineeCount(examInfoTask.getTaskId()));
            examInfoTask.setOriginOnSiteCount(this.examineeDao.getOriginOnSiteCount(examInfoTask.getTaskId()));
        }
        return examInfoTasks;
    }

    @Override
    public List<Map<String, Object>> mkListTask(MkTaskParams mkTaskParams, String userId) {
        String path = PackagePathUtil.getExamInfoPath();
        String classIdSql = !Objects.equals(mkTaskParams.classId, "") ? "and ClassList LIKE '%" + mkTaskParams.classId + "%'" : "";
        String tempKeyword = mkTaskParams.keyword;
        String escapeStr = "";
        if (mkTaskParams.keyword.contains("_")) {
            tempKeyword = tempKeyword.replace("_", "$_");
            escapeStr = "escape '$'";
        }
        String taskNameSql = !mkTaskParams.keyword.equals("") ? "and TaskName LIKE '%" + tempKeyword + "%'" + escapeStr : "";
        String taskStateSql = mkTaskParams.status != 0 && mkTaskParams.status != -1 ? String.format("and Status = %s", mkTaskParams.status) : "";
        StringBuilder macs = new StringBuilder();
        for (String key : MkConfig.LocalMacMap.keySet()) {
            macs.append("'").append(key).append("'").append(",");
        }
        if (macs.length() > 0) {
            macs.deleteCharAt(macs.length() - 1);
        }
        String phaseCode = "04";
        switch (MkConfig.choosePeriodType) {
            case "2": {
                phaseCode = "04";
                break;
            }
            case "3": {
                phaseCode = "05";
                break;
            }
            case "1": {
                phaseCode = "03";
            }
        }
        String taskAuthSql = mkTaskParams.status == 200 ? String.format("and (Mac='' or Mac in (%s))", macs) : "";
        String phaseCodeSql = String.format("and PhaseCode = '%s'", phaseCode);
        String baseSql = String.format("select * from TaskList  where CreateDate between '%s' and '%s' and VenueCode = '%s' %s %s %s %s %s order by CreateDate desc", mkTaskParams.startTime, mkTaskParams.endTime, userId, classIdSql, taskNameSql, taskStateSql, taskAuthSql, phaseCodeSql);
        String countSql = String.format("select  count(*) AS ItemCount from TaskList  where CreateDate between '%s' and '%s' and VenueCode = '%s' %s %s %s %s %s order by CreateDate desc", mkTaskParams.startTime, mkTaskParams.endTime, userId, classIdSql, taskNameSql, taskStateSql, taskAuthSql, phaseCodeSql);
        String mainSql = String.format("select * from (%s) left join (%s) where TaskId not in(select TaskId from (%s) limit %s) order by CreateDate desc limit 0, %s", baseSql, countSql, baseSql, (mkTaskParams.pageNum - 1) * mkTaskParams.pageSize, mkTaskParams.pageSize);
        return DbHelper.dbConnectionSelect(mainSql, this.password, path);
    }

    @Override
    public List<Map<String, Object>> mkListAllTask(String userId) {
        String path = PackagePathUtil.getExamInfoPath();
        String mainSql = "select * from TaskList";
        return DbHelper.dbConnectionSelect(mainSql, this.password, path);
    }

    @Override
    public List<Map<String, Object>> listHistoryTasks(Integer status, String endDateBefore) {
        String path = PackagePathUtil.getExamInfoPath();
        String sql = "select TaskId from TaskList where Status = ? and EndDate < ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(status);
        dbParam.addParam(endDateBefore);
        return DbHelper.dbConnectionSelect(sql, this.password, path, dbParam);
    }

    @Override
    @ExamInfoTransaction(value="examInfo")
    public boolean batchDeleteTask(List<String> taskIds) {
        String path = PackagePathUtil.getExamInfoPath();
        String sql = "delete from TaskList where TaskId=?";
        ArrayList<DBParam> dbParams = Lists.newArrayList();
        for (String taskId : taskIds) {
            DBParam dbParam = new DBParam();
            dbParam.addParam(taskId);
            dbParams.add(dbParam);
        }
        return DbHelper.batchInsert(sql, this.password, path, dbParams);
    }

    @Override
    @ExamInfoTransaction(value="examInfo")
    public boolean batchInsertTask(List<MkTaskInfo> tasks, String ownerId) {
        String path = PackagePathUtil.getExamInfoPath();
        String insertSql = "insert into TaskList(TaskId,TaskName,VenueCode,CreateDate,BeginDate,EndDate,VenueName,Status,Type,PlanName,ExamRoomName,PlanId,ExamineeCount,ExamMachineCount,Memo,PaperNum,Mac,UsageType,PhaseCode,TeacherList,ClassList,PaperList) values(?,?,?,?,?,?,? ,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        ArrayList<DBParam> dbParams = Lists.newArrayList();
        for (MkTaskInfo task : tasks) {
            DBParam dbParam = new DBParam();
            dbParam.addParam(task.getTaskId());
            dbParam.addParam(task.getTaskName());
            dbParam.addParam(ownerId);
            dbParam.addParam(task.getCreateTime());
            dbParam.addParam(task.getStartTime());
            dbParam.addParam(task.getEndTime());
            dbParam.addParam(task.getTaskTypeDesc());
            dbParam.addParam(task.getTaskState());
            dbParam.addParam(task.getTaskType() == 1 ? 0 : task.getTaskType());
            dbParam.addParam("\u6a21\u8003\u8003\u8bd5\u4efb\u52a1");
            dbParam.addParam("");
            dbParam.addParam(task.getRootId());
            dbParam.addParam(task.getTotalStuCount());
            dbParam.addParam(100);
            dbParam.addParam(task.getPaperTemplateCode());
            dbParam.addParam(task.getPaperList().size());
            dbParam.addParam(task.getClientMac());
            dbParam.addParam(task.getUsageType() != null ? (task.getUsageType().equals("1") ? 1 : 0) : 0);
            dbParam.addParam(task.getPhaseCode());
            dbParam.addParam(JsonUtil.toJsonString(task.getMonitorTeachers()));
            dbParam.addParam(JsonUtil.toJsonString(task.getClassList()));
            dbParam.addParam(JsonUtil.toJsonString(task.getPaperList()));
            dbParams.add(dbParam);
        }
        return DbHelper.batchInsert(insertSql, this.password, path, dbParams);
    }

    @Override
    @ExamInfoTransaction(value="examInfo")
    public boolean batchUpdateTask(List<MkTaskInfo> tasks, String ownerId) {
        String path = PackagePathUtil.getExamInfoPath();
        String updateSql = "update TaskList set TaskName=?,ExamineeCount=?,Memo =?,CreateDate=?,BeginDate=?,EndDate=?,VenueCode=?,VenueName=?,PaperNum=?,Mac=?,UsageType=?,PhaseCode=?,TeacherList=?,ClassList=?,PaperList=? where TaskId=?";
        ArrayList<DBParam> dbParams = Lists.newArrayList();
        for (MkTaskInfo task : tasks) {
            DBParam dbParam = new DBParam();
            dbParam.addParam(task.getTaskName());
            dbParam.addParam(task.getTotalStuCount());
            dbParam.addParam(task.getPaperTemplateCode());
            dbParam.addParam(task.getCreateTime());
            dbParam.addParam(task.getStartTime());
            dbParam.addParam(task.getEndTime());
            dbParam.addParam(ownerId);
            dbParam.addParam(task.getTaskTypeDesc());
            dbParam.addParam(task.getPaperList().size());
            dbParam.addParam(task.getClientMac());
            dbParam.addParam(task.getUsageType() != null ? (task.getUsageType().equals("1") ? 1 : 0) : 0);
            dbParam.addParam(task.getPhaseCode());
            dbParam.addParam(JsonUtil.toJsonString(task.getMonitorTeachers()));
            dbParam.addParam(JsonUtil.toJsonString(task.getClassList()));
            dbParam.addParam(JsonUtil.toJsonString(task.getPaperList()));
            dbParam.addParam(task.getTaskId());
            dbParams.add(dbParam);
        }
        return DbHelper.batchInsert(updateSql, this.password, path, dbParams);
    }

    @Override
    @ExamInfoTransaction(value="examInfo")
    public boolean batchUpdateTaskState(Map<String, Integer> updateTaskStateDic, String ownerId) {
        String path = PackagePathUtil.getExamInfoPath();
        String updateSql = "update TaskList set Status=?,VenueCode=? where TaskId=?";
        ArrayList<DBParam> dbParams = Lists.newArrayList();
        for (String item : updateTaskStateDic.keySet()) {
            DBParam dbParam = new DBParam();
            dbParam.addParam(updateTaskStateDic.get(item));
            dbParam.addParam(ownerId);
            dbParam.addParam(item);
            dbParams.add(dbParam);
        }
        return DbHelper.batchInsert(updateSql, this.password, path, dbParams);
    }

    @Override
    public String getUploadPath(String taskId) {
        String path = PackagePathUtil.getExamInfoPath();
        String sql = "select UploadPath from TaskList where TaskId = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(taskId);
        List<Map<String, Object>> list = DbHelper.dbConnectionSelect(sql, this.password, path, dbParam);
        if (CollectionUtils.isNotEmpty(list)) {
            Map<String, Object> map = list.get(0);
            return (String)map.get("UploadPath");
        }
        return "";
    }

    @Override
    public boolean setUploadPath(String taskId, String uploadPath) {
        String path = PackagePathUtil.getExamInfoPath();
        String sql = "update TaskList set UploadPath = ? where TaskId = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(uploadPath);
        dbParam.addParam(taskId);
        DbHelper.dbConnectionUpdate(sql, this.password, path, dbParam);
        return true;
    }

    @Override
    public String getExaminfoConfig(String key) {
        String value = this.configDao.getConfigByKey(this.password, PackagePathUtil.getExamInfoPath(), key);
        return StringUtil.isNullOrEmpty(value) ? "" : value;
    }

    @Override
    public List<Map<String, Object>> getLocalExamTasks() {
        String path = PackagePathUtil.getExamInfoPath();
        String mainSql = "select taskId from TaskList where Status=='300'";
        return DbHelper.dbConnectionSelect(mainSql, this.password, path);
    }

    @Override
    public List<Map<String, Object>> getLocalExamTasksDownLoaded() {
        String path = PackagePathUtil.getExamInfoPath();
        String mainSql = "select taskId,PaperList from TaskList where Status in ('300','22')";
        return DbHelper.dbConnectionSelect(mainSql, this.password, path);
    }

    @Override
    public Integer getTaskStateById(String taskId) {
        String path = PackagePathUtil.getExamInfoPath();
        DBParam dbParam = new DBParam();
        String sql = "select count(1)  from TaskList where TaskId=? and Status=='300'";
        dbParam.addParam(taskId);
        return DbHelper.dbSelectCount(sql, this.password, path, dbParam);
    }

    @Override
    public boolean insertLocalPaper(ExamInfoPaper paper, boolean isInsert) {
        Integer result;
        String mainSql;
        String path = PackagePathUtil.getPaperListPath();
        DBParam dbParam = new DBParam();
        if (!isInsert) {
            mainSql = "update PaperList set PaperCode=?,Md5Code=?,PaperName=?,TemplateCode=?,Salt=?,Size=?,FileUrl=?,CreateDate=?,UpdateDate=?,SerDownLoadDate=?,SerUpdateDate=?,ResType=? where PaperId=?";
        } else {
            mainSql = "insert into PaperList(PaperId,PaperCode,Md5Code,PaperName,TemplateCode,Salt,Size,FileUrl,CreateDate,UpdateDate,SerDownLoadDate,SerUpdateDate,ResType) values(?,?,?,?,?,?,?,?,?,?,?,?,?)";
            dbParam.addParam(paper.getPaperId());
        }
        dbParam.addParam(paper.getPaperCode());
        dbParam.addParam(paper.getMd5Code());
        dbParam.addParam(paper.getPaperName());
        dbParam.addParam(paper.getTemplateCode());
        dbParam.addParam(paper.getSalt());
        dbParam.addParam(paper.getSize());
        dbParam.addParam(paper.getFileUrl());
        dbParam.addParam(paper.getCreateDate());
        dbParam.addParam(paper.getUpdateDate());
        dbParam.addParam(paper.getSerDownloadDate());
        dbParam.addParam(paper.getSerUpdateDate());
        dbParam.addParam(paper.getResType());
        if (!isInsert) {
            dbParam.addParam(paper.getPaperId());
        }
        if ((result = DbHelper.dbConnectionUpdate(mainSql, this.password, path, dbParam)) > 0) {
            return true;
        }
        LOGGER.error("\u65b0\u589e\u6216\u4fee\u6539\u8bd5\u5377\u5931\u8d25\uff01");
        return false;
    }

    @Override
    public boolean batchInsertLocalPaper(List<ExamInfoPaper> papers) {
        String path = PackagePathUtil.getPaperListPath();
        String insertSql = "insert into PaperList(PaperId,PaperCode,Md5Code,PaperName,TemplateCode,Salt,Size,FileUrl,CreateDate,UpdateDate,SerDownLoadDate,SerUpdateDate,ResType) values(?,?,?,?,?,?,?,?,?,?,?,?,?)";
        ArrayList<DBParam> dbParams = Lists.newArrayList();
        for (ExamInfoPaper paper : papers) {
            DBParam dbParam = new DBParam();
            dbParam.addParam(paper.getPaperId());
            dbParam.addParam(paper.getPaperCode());
            dbParam.addParam(paper.getMd5Code());
            dbParam.addParam(paper.getPaperName());
            dbParam.addParam(paper.getTemplateCode());
            dbParam.addParam(paper.getSalt());
            dbParam.addParam(paper.getSize());
            dbParam.addParam(paper.getFileUrl());
            dbParam.addParam(paper.getCreateDate());
            dbParam.addParam(paper.getUpdateDate());
            dbParam.addParam(paper.getSerDownloadDate());
            dbParam.addParam(paper.getSerUpdateDate());
            dbParam.addParam(paper.getResType());
            dbParams.add(dbParam);
        }
        return DbHelper.batchInsert(insertSql, this.password, path, dbParams);
    }

    @Override
    public boolean batchUpdateLocalPaper(List<ExamInfoPaper> papers) {
        String path = PackagePathUtil.getPaperListPath();
        String mainSql = "update PaperList set PaperCode=?,Md5Code=?,PaperName=?,TemplateCode=?,Salt=?,Size=?,FileUrl=?,CreateDate=?,UpdateDate=?,SerDownLoadDate=?,SerUpdateDate=?,ResType=? where PaperId=?";
        ArrayList<DBParam> dbParams = Lists.newArrayList();
        for (ExamInfoPaper paper : papers) {
            DBParam dbParam = new DBParam();
            dbParam.addParam(paper.getPaperCode());
            dbParam.addParam(paper.getMd5Code());
            dbParam.addParam(paper.getPaperName());
            dbParam.addParam(paper.getTemplateCode());
            dbParam.addParam(paper.getSalt());
            dbParam.addParam(paper.getSize());
            dbParam.addParam(paper.getFileUrl());
            dbParam.addParam(paper.getCreateDate());
            dbParam.addParam(paper.getUpdateDate());
            dbParam.addParam(paper.getSerDownloadDate());
            dbParam.addParam(paper.getSerUpdateDate());
            dbParam.addParam(paper.getResType());
            dbParam.addParam(paper.getPaperId());
            dbParams.add(dbParam);
        }
        return DbHelper.batchInsert(mainSql, this.password, path, dbParams);
    }

    @Override
    public ExamInfoPaper getPaperForPaperCode(String paperCode) {
        String path = PackagePathUtil.getPaperListPath();
        DBParam dbParam = new DBParam();
        String sql = "select * from PaperList where PaperCode=?";
        dbParam.addParam(paperCode);
        return DbHelper.dbQueryOne(sql, this.password, path, dbParam, ExamInfoPaper.class);
    }

    @Override
    public ExamInfoPaper getTemplateForId(String templateId) {
        String path = PackagePathUtil.getPaperListPath();
        DBParam dbParam = new DBParam();
        String sql = "select * from PaperList where PaperId=?";
        dbParam.addParam(templateId);
        return DbHelper.dbQueryOne(sql, this.password, path, dbParam, ExamInfoPaper.class);
    }

    @Override
    public List<ExamInfoPaper> getAllLocalPaper() {
        String path = PackagePathUtil.getPaperListPath();
        DBParam dbParam = new DBParam();
        String sql = "select * from PaperList where ResType = 0 order by UpdateDate Desc,PaperName Asc";
        return DbHelper.dbQuery(sql, this.password, path, dbParam, ExamInfoPaper.class);
    }

    @Override
    public boolean deleteLocalPaper(List<String> paperIds) {
        String path = PackagePathUtil.getPaperListPath();
        String sql = "delete from PaperList where PaperId=?";
        ArrayList<DBParam> dbParams = Lists.newArrayList();
        for (String paperId : paperIds) {
            DBParam dbParam = new DBParam();
            dbParam.addParam(paperId);
            dbParams.add(dbParam);
        }
        return DbHelper.batchInsert(sql, this.password, path, dbParams);
    }
}

