/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.impl;

import com.alibaba.fastjson.JSONObject;
import com.iflytek.utp.commons.annotation.TaskTransaction;
import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.config.MkConfig;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.commons.util.DbHelper;
import com.iflytek.utp.commons.util.PackagePathUtil;
import com.iflytek.utp.dao.ConfigDao;
import com.iflytek.utp.dao.ExamBatchDao;
import com.iflytek.utp.dao.ExamineeDao;
import com.iflytek.utp.dao.dto.SelectExamineeDto;
import com.iflytek.utp.dao.impl.ExamInfoDaoImpl;
import com.iflytek.utp.dao.pojo.DBParam;
import com.iflytek.utp.dao.pojo.ExamBatch;
import com.iflytek.utp.dao.pojo.Examinee;
import com.iflytek.utp.dao.pojo.ExamineeInfo;
import com.iflytek.utp.dao.pojo.TaskDetailParams;
import com.iflytek.utp.dao.vo.OnSiteExcelTemplateVo;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.compress.utils.Lists;
import org.apache.commons.lang3.StringUtils;
import org.joda.time.LocalDateTime;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Repository;

@Repository
public class ExamineeDaoImpl
implements ExamineeDao {
    private static final Logger LOGGER = LoggerFactory.getLogger(ExamInfoDaoImpl.class);
    @Value(value="${task.password:9290c9fe-3059-4651-a831-ae031801d523}")
    private String password;
    @Autowired
    private ConfigDao configDao;
    @Autowired
    private ExamBatchDao examBatchDao;

    private Integer getList(String taskId, String sql) {
        String taskPath = PackagePathUtil.getTaskPath(taskId);
        return DbHelper.dbSelectCount(sql, this.password, taskPath);
    }

    @Override
    public List<ExamineeInfo> getExamineeDetailsByBatchNum(String taskId, Integer batchNum) {
        String taskPath = PackagePathUtil.getTaskPath(taskId);
        String sql = "select Examinees.* , ExamBatch.BatchName, ExamBatch.BatchState from Examinees left join ExamBatch on ExamBatch.BatchNum = Examinees.BatchNum where Examinees.BatchNum = " + batchNum;
        sql = sql + " ORDER BY ExamineeId ASC";
        List<Map<String, Object>> list = DbHelper.dbConnectionSelect(sql, this.password, taskPath);
        ArrayList<ExamineeInfo> examineeInfos = Lists.newArrayList();
        if (CollectionUtils.isNotEmpty(list)) {
            List<ExamBatch> examBatchList = this.examBatchDao.getAllBatchList(taskId);
            for (Map<String, Object> m : list) {
                ExamineeInfo examineeInfo = JSONObject.parseObject(JSONObject.toJSONString(m), ExamineeInfo.class);
                examineeInfo.setStuState(this.setStuState(examineeInfo, examineeInfo.getBatchState()));
                examineeInfo.setResultState(this.setResultState(examineeInfo));
                if (examineeInfo.getChangedBatch() != -1) {
                    examineeInfo.setChangedBatchName(this.getBatchName(examBatchList, examineeInfo.getChangedBatch()));
                }
                examineeInfos.add(examineeInfo);
            }
        }
        examineeInfos.sort(Comparator.comparingInt(ExamineeInfo::getArrangedCode));
        return examineeInfos;
    }

    @Override
    public List<ExamineeInfo> getAllExaminees(String taskId) {
        String path = PackagePathUtil.getTaskPath(taskId);
        String sql = "select * from Examinees left join ExamBatch on ExamBatch.BatchNum = Examinees.BatchNum where Enabled = 1";
        List<Map<String, Object>> list = DbHelper.dbConnectionSelect(sql, this.password, path);
        ArrayList<ExamineeInfo> examinees = Lists.newArrayList();
        for (Map<String, Object> m : list) {
            ExamineeInfo examineeInfo = JSONObject.parseObject(JSONObject.toJSONString(m), ExamineeInfo.class);
            examineeInfo.setStuState(this.setStuState(examineeInfo, examineeInfo.getBatchState()));
            examineeInfo.setResultState(this.setResultState(examineeInfo));
            examinees.add(examineeInfo);
        }
        return examinees;
    }

    @Override
    public List<ExamineeInfo> getAllExamineesNoState(String taskId) {
        String path = PackagePathUtil.getTaskPath(taskId);
        String sql = "select * from Examinees where Enabled = 1";
        return DbHelper.dbQuery(sql, this.password, path, ExamineeInfo.class);
    }

    @Override
    public List<ExamineeInfo> getAllExamineesLastData(String taskId) {
        String path = PackagePathUtil.getTaskPath(taskId);
        String sql = "SELECT o.*,o.Reserve3 as classId FROM Examinees o INNER JOIN (SELECT SeatCode, MAX(Reserve2) AS latest_date FROM Examinees GROUP BY SeatCode) lo ON o.SeatCode = lo.SeatCode AND o.Reserve2 = lo.latest_date AND o.ExamState = 1";
        List<Map<String, Object>> list = DbHelper.dbConnectionSelect(sql, this.password, path);
        ArrayList<ExamineeInfo> examinees = Lists.newArrayList();
        for (Map<String, Object> m : list) {
            ExamineeInfo examineeInfo = JSONObject.parseObject(JSONObject.toJSONString(m), ExamineeInfo.class);
            examinees.add(examineeInfo);
        }
        return examinees;
    }

    @Override
    public List<ExamineeInfo> getAllExamineesWithDisable(String taskId) {
        String path = PackagePathUtil.getTaskPath(taskId);
        String sql = "select * from Examinees left join ExamBatch on ExamBatch.BatchNum = Examinees.BatchNum";
        List<ExamineeInfo> examineeInfos = DbHelper.dbQuery(sql, this.password, path, ExamineeInfo.class);
        for (ExamineeInfo examineeInfo : examineeInfos) {
            examineeInfo.setStuState(this.setStuState(examineeInfo, examineeInfo.getBatchState()));
            examineeInfo.setResultState(this.setResultState(examineeInfo));
            if (examineeInfo.getEnabled() == 0) {
                List tranExaminee = examineeInfos.stream().filter(s -> s.getExamineeId().equals(examineeInfo.getExamineeId())).collect(Collectors.toList());
                for (ExamineeInfo ex2 : tranExaminee) {
                    if (!examineeInfo.getBatchNum().equals(ex2.getChangedBatch())) continue;
                    examineeInfo.setChangingBatch(ex2.getBatchNum());
                    examineeInfo.setChangingBatchName(ex2.getBatchName());
                }
            }
            if (examineeInfo.getChangingBatch() != null) continue;
            examineeInfo.setChangingBatch(-1);
        }
        return examineeInfos;
    }

    @Override
    public Integer getToRevoverExaminees(String taskId) {
        String sql = String.format("select count(1) from Examinees where Enabled=1 and ResultFlag = %s", Constants.ExamResultFlag.RECOVER_EXAM);
        return this.getList(taskId, sql);
    }

    @Override
    public Integer getUploadedOefCount(TaskDetailParams taskDetailParams) {
        String path = PackagePathUtil.getTaskPath(taskDetailParams.getTaskId());
        String sql = String.format("select count(1) from Examinees where BatchNum = %s and ExamState in (%s,%s) and ResultFlag = %s and UploadFlag= %s", taskDetailParams.getBatchNum(), Constants.ExamState.EXAM_SUCCESS, Constants.ExamState.AUDIO_ABNORMAL, Constants.ExamResultFlag.SUCCEED_EXAM, Constants.UploadFlag.UPLOADED);
        Integer count = DbHelper.dbSelectCount(sql, this.password, path);
        return count;
    }

    @Override
    public Integer getAllCount(TaskDetailParams taskDetailParams) {
        String path = PackagePathUtil.getTaskPath(taskDetailParams.getTaskId());
        String sql = String.format("select count(1) from Examinees where BatchNum = %s ", taskDetailParams.getBatchNum());
        Integer count = DbHelper.dbSelectCount(sql, this.password, path);
        return count;
    }

    @Override
    public Integer getSuccCount(TaskDetailParams taskDetailParams) {
        String path = PackagePathUtil.getTaskPath(taskDetailParams.getTaskId());
        String sql = String.format("select count(1) from Examinees where BatchNum = %s and ExamState in (%s,%s) and ResultFlag = %s ", taskDetailParams.getBatchNum(), Constants.ExamState.EXAM_SUCCESS, Constants.ExamState.AUDIO_ABNORMAL, Constants.ExamResultFlag.SUCCEED_EXAM);
        Integer count = DbHelper.dbSelectCount(sql, this.password, path);
        return count;
    }

    @Override
    public List<ExamineeInfo> getSuccExaminees(TaskDetailParams taskDetailParams) {
        String path = PackagePathUtil.getTaskPath(taskDetailParams.getTaskId());
        String sql = String.format("select ExamineeId,ExamineeName,BatchNum from Examinees where BatchNum = %s and ExamState in (%s,%s) and ResultFlag = %s ", taskDetailParams.getBatchNum(), Constants.ExamState.EXAM_SUCCESS, Constants.ExamState.AUDIO_ABNORMAL, Constants.ExamResultFlag.SUCCEED_EXAM);
        List<ExamineeInfo> examineeInfos = DbHelper.dbQuery(sql, this.password, path, ExamineeInfo.class);
        return examineeInfos;
    }

    @Override
    public Integer getFailCount(TaskDetailParams taskDetailParams) {
        String path = PackagePathUtil.getTaskPath(taskDetailParams.getTaskId());
        String sql = String.format("select count(1) from Examinees where BatchNum = %s and ExamState in (%s,%s) and ResultFlag in (%s,%s)", taskDetailParams.getBatchNum(), Constants.ExamState.EXAM_FAIL, Constants.ExamState.AUDIO_ABNORMAL, Constants.ExamResultFlag.ABANDON_EXAM, Constants.ExamResultFlag.RE_EXAMINE);
        Integer count = DbHelper.dbSelectCount(sql, this.password, path);
        return count;
    }

    @Override
    public List<ExamineeInfo> getExaminee(SelectExamineeDto selectExamineeDto) throws IllegalAccessException {
        String path = PackagePathUtil.getTaskPath(selectExamineeDto.getTaskId());
        StringBuilder sb = new StringBuilder("select * from Examinees");
        Field[] fields = selectExamineeDto.getClass().getDeclaredFields();
        DBParam dbParam = new DBParam();
        boolean whereFlag = false;
        for (Field field : fields) {
            Object value;
            field.setAccessible(true);
            String name = field.getName();
            if ("taskId".equals(name) || "serialVersionUID".equals(name) || (value = field.get(selectExamineeDto)) == null || !StringUtils.isNotBlank(value.toString())) continue;
            if (!whereFlag) {
                sb.append(" where ").append(name).append(" = ? ");
                whereFlag = true;
            } else {
                sb.append(" and ").append(name).append(" = ? ");
            }
            dbParam.addParam(value);
        }
        List<Map<String, Object>> list = DbHelper.dbConnectionSelect(sb.toString(), this.password, path, dbParam);
        ArrayList<ExamineeInfo> examinees = Lists.newArrayList();
        if (CollectionUtils.isEmpty(list)) {
            throw new BusinessError("\u672a\u627e\u5230\u8003\u751f\u4fe1\u606f\uff01");
        }
        List<ExamBatch> examBatches = this.examBatchDao.getAllBatchList(selectExamineeDto.getTaskId());
        for (Map<String, Object> m : list) {
            ExamineeInfo examineeInfo = JSONObject.parseObject(JSONObject.toJSONString(m), ExamineeInfo.class);
            ExamBatch examBatch = examBatches.stream().filter(o -> o.getBatchNum().equals(examineeInfo.getBatchNum())).findAny().orElse(null);
            examineeInfo.setStuState(this.setStuState(examineeInfo, examBatch.getBatchState()));
            examineeInfo.setResultState(this.setResultState(examineeInfo));
            examinees.add(examineeInfo);
        }
        return examinees;
    }

    @Override
    public boolean updateStatus(List<ExamineeInfo> list, String taskId) {
        String path = PackagePathUtil.getTaskPath(taskId);
        ArrayList<DBParam> dbParamList = Lists.newArrayList();
        String sql = "update Examinees set ResultFlag =?,ChangedBatch = ?,Enabled = ? where BatchNum = ? and ExamineeId = ?";
        for (ExamineeInfo examineeInfo : list) {
            DBParam dbParam = new DBParam();
            dbParam.addParam(examineeInfo.getResultFlag());
            dbParam.addParam(examineeInfo.getChangedBatch());
            dbParam.addParam(examineeInfo.getEnabled());
            dbParam.addParam(examineeInfo.getBatchNum());
            dbParam.addParam(examineeInfo.getExamineeId());
            dbParamList.add(dbParam);
        }
        return DbHelper.batchInsert(sql, this.password, path, dbParamList);
    }

    @Override
    public Integer getOriginOnSiteCount(String taskId) {
        String path = PackagePathUtil.getTaskPath(taskId);
        String sql = String.format("select count(1) from Examinees where Origin = 1 and ChangedBatch = -1", new Object[0]);
        return DbHelper.dbSelectCount(sql, this.password, path);
    }

    @Override
    public Integer getExamineeCount(String taskId) {
        String path = PackagePathUtil.getTaskPath(taskId);
        String sql = String.format("select count(1) from Examinees where Enabled = 1", new Object[0]);
        return DbHelper.dbSelectCount(sql, this.password, path);
    }

    @Override
    public Integer getAllExamBatchesCount(String taskId) {
        String path = PackagePathUtil.getTaskPath(taskId);
        String sql = "select count(1) from exambatch where RealExamTime is not null or (batchnum in(select BatchNum from Examinees group by BatchNum having count(*) > 0))";
        return DbHelper.dbSelectCount(sql, this.password, path);
    }

    @Override
    public Map<String, Integer> checkRecoverOrUnexam(String taskId) {
        HashMap<String, Integer> resultMap = new HashMap<String, Integer>();
        String path = PackagePathUtil.getTaskPath(taskId);
        String recoverSql = String.format("select count(1) from Examinees where ResultFlag=%s and Enabled = 1", Constants.ExamResultFlag.RECOVER_EXAM);
        String unExamSql = String.format("select count(1) from Examinees where ResultFlag=%s and Enabled = 1", Constants.ExamResultFlag.DEFAULT);
        Integer recoverCount = DbHelper.dbSelectCount(recoverSql, this.password, path);
        Integer unExamCount = DbHelper.dbSelectCount(unExamSql, this.password, path);
        resultMap.put("recoverCount", recoverCount);
        resultMap.put("unExamCount", unExamCount);
        return resultMap;
    }

    private Integer setStuState(ExamineeInfo examineeInfo, Integer batchState) {
        Integer examState = examineeInfo.getExamState();
        Integer resultFlag = examineeInfo.getResultFlag();
        if (batchState == 0 && examState.equals(Constants.ExamState.DEFAULT) && (resultFlag.equals(Constants.ExamResultFlag.DEFAULT) || resultFlag.equals(Constants.ExamResultFlag.ABANDON_EXAM) || resultFlag.equals(Constants.ExamResultFlag.RE_EXAMINE))) {
            return Constants.StuState.UN_EXAM;
        }
        if (batchState == 3 && examState.equals(Constants.ExamState.DEFAULT)) {
            return Constants.StuState.MISS_EXAM;
        }
        if (resultFlag.equals(Constants.ExamResultFlag.SUCCEED_EXAM)) {
            return Constants.StuState.SUCCESS_EXAM;
        }
        if ((examState.equals(Constants.ExamResultFlag.RE_EXAMINE) || examState.equals(Constants.ExamResultFlag.RECOVER_EXAM)) && (resultFlag.equals(Constants.ExamResultFlag.ABANDON_EXAM) || resultFlag.equals(Constants.ExamResultFlag.RE_EXAMINE))) {
            return Constants.StuState.FAIL_EXAM;
        }
        if (resultFlag.equals(Constants.ExamResultFlag.RECOVER_EXAM)) {
            return Constants.StuState.RECOVER_EXAM;
        }
        return null;
    }

    private Integer setResultState(ExamineeInfo examineeInfo) {
        Integer examState = examineeInfo.getExamState();
        Integer resultFlag = examineeInfo.getResultFlag();
        if (!resultFlag.equals(Constants.ExamResultFlag.SUCCEED_EXAM) && !resultFlag.equals(Constants.ExamResultFlag.RE_EXAMINE)) {
            return resultFlag;
        }
        if (resultFlag.equals(Constants.ExamResultFlag.RE_EXAMINE) && !examState.equals(Constants.ExamState.DEFAULT)) {
            return Constants.ResultState.RE_EXAMINE;
        }
        if (resultFlag.equals(Constants.ExamResultFlag.RE_EXAMINE) && examState.equals(Constants.ExamState.DEFAULT)) {
            return Constants.ResultState.CHANGE_BATCH_EXAM;
        }
        if (resultFlag.equals(Constants.ExamResultFlag.SUCCEED_EXAM) && examState.equals(Constants.ExamState.AUDIO_ABNORMAL)) {
            return Constants.ResultState.SOUND_NORMAL_EXAM;
        }
        if (resultFlag.equals(Constants.ExamResultFlag.SUCCEED_EXAM) && examState.equals(Constants.ExamState.EXAM_SUCCESS)) {
            return Constants.ResultState.SUCCEED_EXAM;
        }
        return null;
    }

    @Override
    public List<ExamineeInfo> getExamineeById(String taskId, String examineeId) {
        String path = PackagePathUtil.getTaskPath(taskId);
        String sql = String.format("select Examinees.* , ExamBatch.BatchName, ExamBatch.BatchState from Examinees left join ExamBatch on ExamBatch.BatchNum = Examinees.BatchNum where ExamineeId = '%s'", examineeId);
        List<Map<String, Object>> list = DbHelper.dbConnectionSelect(sql, this.password, path);
        ArrayList<ExamineeInfo> examinees = Lists.newArrayList();
        if (CollectionUtils.isEmpty(list)) {
            throw new BusinessError("\u672a\u627e\u5230\u8003\u751f" + examineeId + "\u4fe1\u606f\uff01");
        }
        List<ExamBatch> examBatches = this.examBatchDao.getAllBatchList(taskId);
        for (Map<String, Object> m : list) {
            ExamineeInfo examineeInfo = JSONObject.parseObject(JSONObject.toJSONString(m), ExamineeInfo.class);
            examineeInfo.setStuState(this.setStuState(examineeInfo, examineeInfo.getBatchState()));
            examineeInfo.setResultState(this.setResultState(examineeInfo));
            if (examineeInfo.getChangedBatch() != -1) {
                examineeInfo.setChangedBatchName(this.getBatchName(examBatches, examineeInfo.getChangedBatch()));
            }
            examinees.add(examineeInfo);
        }
        return examinees;
    }

    @Override
    public Integer getImportExamineeCount(String dbPath) {
        return DbHelper.dbSelectCount("select count(*) from Examinees", this.password, dbPath);
    }

    @Override
    public List<ExamineeInfo> getExamineeByExamineeId(String taskId, String examineeId) {
        String taskPath = PackagePathUtil.getTaskPath(taskId);
        String sql = "select * from Examinees where ExamineeId= ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(examineeId);
        return DbHelper.dbQuery(sql, this.password, taskPath, dbParam, ExamineeInfo.class);
    }

    @Override
    public ExamineeInfo getEnabledExamineeByExamineeId(String taskId, String examineeId) {
        String taskPath = PackagePathUtil.getTaskPath(taskId);
        String sql = "select * from Examinees where CardId= ? and Enabled = " + Constants.Enabled.ALLOWED;
        DBParam dbParam = new DBParam();
        dbParam.addParam(examineeId);
        List<ExamineeInfo> examineeInfos = DbHelper.dbQuery(sql, this.password, taskPath, dbParam, ExamineeInfo.class);
        return CollectionUtils.isNotEmpty(examineeInfos) ? examineeInfos.get(0) : null;
    }

    @Override
    public Integer saveResumePaperCode(String taskId, String examineeId, Integer batchNum, String paperCode, Integer authFlag) {
        String sql = "update Examinees set PaperCode=?,AuthFlag=?,ResultFlag=5,LoginIP = null where BatchNum = ? and CardId = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(paperCode);
        dbParam.addParam(authFlag);
        dbParam.addParam(batchNum);
        dbParam.addParam(examineeId);
        return DbHelper.dbConnectionUpdate(sql, this.password, PackagePathUtil.getTaskPath(taskId), dbParam);
    }

    @Override
    public List<Examinee> getRecoverList(String taskId) {
        String sql = String.format("select * from Examinees where Enabled = %s and ResultFlag = %s", Constants.Enabled.ALLOWED, Constants.ExamResultFlag.RECOVER_EXAM);
        return DbHelper.dbQuery(sql, this.password, PackagePathUtil.getTaskPath(taskId), Examinee.class);
    }

    @Override
    public List<Examinee> getRecollectList(String taskId) {
        String sql = String.format("select * from Examinees where Enabled = %s and FlowState in (6,7,8)", Constants.Enabled.ALLOWED);
        return DbHelper.dbQuery(sql, this.password, PackagePathUtil.getTaskPath(taskId), Examinee.class);
    }

    @Override
    public List<ExamineeInfo> getOriginOnSiteList(String taskId) {
        String path = PackagePathUtil.getTaskPath(taskId);
        String sql = "select * from Examinees where Origin = ? and ChangedBatch = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(1);
        dbParam.addParam(-1);
        return DbHelper.dbQuery(sql, this.password, path, dbParam, ExamineeInfo.class);
    }

    @Override
    public Boolean saveOriginOnSite(String taskId, ExamineeInfo examineeInfo) {
        String path = PackagePathUtil.getTaskPath(taskId);
        String sql = "insert into Examinees (ExamineeId,ExamineeName,ArrangedCode,Gender,Photograph,BatchNum,CardId,SchoolName,Enabled,Origin) values (?,?,?,?,?,?,?,?,1,1)";
        DBParam dbParam = new DBParam();
        dbParam.addParam(examineeInfo.getExamineeId());
        dbParam.addParam(examineeInfo.getExamineeName());
        int maxEcp = 99;
        if (MkConfig.largeSeatNum) {
            maxEcp = 999;
        }
        dbParam.addParam(maxEcp);
        dbParam.addParam(examineeInfo.getGender());
        dbParam.addParam(examineeInfo.getPhotograph());
        dbParam.addParam(examineeInfo.getBatchNum());
        dbParam.addParam(examineeInfo.getCardId());
        dbParam.addParam(examineeInfo.getSchoolName());
        return DbHelper.dbConnectionUpdate(sql, this.password, path, dbParam) > 0;
    }

    @Override
    public Boolean uploadAnswer(List<ExamineeInfo> examineeInfos, String taskId) {
        String sql = "update Examinees set CRCCode = ? where ExamineeId =? and BatchNum =?";
        ArrayList<DBParam> dbParams = Lists.newArrayList();
        for (ExamineeInfo examineeInfo : examineeInfos) {
            DBParam dbParam = new DBParam();
            dbParam.addParam(examineeInfo.getCrcCode());
            dbParam.addParam(examineeInfo.getExamineeId());
            dbParam.addParam(examineeInfo.getBatchNum());
            dbParams.add(dbParam);
        }
        return DbHelper.batchInsert(sql, this.password, PackagePathUtil.getTaskPath(taskId), dbParams);
    }

    @Override
    @TaskTransaction(value="taskId")
    public Boolean batchInsertOnSite(String taskId, List<OnSiteExcelTemplateVo> batchOnSiteList) {
        String sql = "insert into Examinees (ExamineeId,ExamineeName,ArrangedCode,Gender,Photograph,BatchNum,CardId,SchoolName,Enabled,Origin) values (?,?,?,?,?,?,?,?,1,1)";
        ArrayList<DBParam> dbParams = Lists.newArrayList();
        for (OnSiteExcelTemplateVo vo : batchOnSiteList) {
            DBParam dbParam = new DBParam();
            dbParam.addParam(vo.getExamineeId().toUpperCase().trim());
            dbParam.addParam(vo.getExamineeName().trim());
            dbParam.addParam(vo.getArrangedCode());
            if ("\u7537".equals(vo.getGender())) {
                dbParam.addParam(1);
            } else {
                dbParam.addParam(0);
            }
            dbParam.addParam(vo.getExamineeId().trim() + ".jpg");
            dbParam.addParam(vo.getBatchNum());
            dbParam.addParam(vo.getCardId().trim());
            dbParam.addParam(vo.getSchoolName().trim());
            dbParams.add(dbParam);
        }
        return DbHelper.batchInsert(sql, this.password, PackagePathUtil.getTaskPath(taskId), dbParams);
    }

    @Override
    public Integer countExamineeByBatchNum(String taskId, Integer batchNum) {
        String sql = "select count(*) from Examinees where BatchNum = ? and Enabled = 1";
        DBParam dbParam = new DBParam();
        dbParam.addParam(batchNum);
        return DbHelper.dbSelectCount(sql, this.password, PackagePathUtil.getTaskPath(taskId), dbParam);
    }

    @Override
    public Integer updateExaminee(Examinee examinee, String taskId) throws IllegalAccessException {
        StringBuilder sb = new StringBuilder("update Examinees set ");
        Field[] fields = examinee.getClass().getDeclaredFields();
        DBParam dbParam = new DBParam();
        for (Field field : fields) {
            Object value;
            field.setAccessible(true);
            String name = field.getName();
            if ("taskId".equalsIgnoreCase(name) || "serialVersionUID".equalsIgnoreCase(name) || "BatchNum".equalsIgnoreCase(name) || "ExamineeId".equalsIgnoreCase(name) || "id".equals(name) || "ChangedBatch".equalsIgnoreCase(name) || (value = field.get(examinee)) == null || !StringUtils.isNotBlank(value.toString())) continue;
            sb.append(name).append("=? ,");
            dbParam.addParam(value);
        }
        sb.delete(sb.lastIndexOf(","), sb.length());
        sb.append("where ExamineeId = ? And BatchNum = ?");
        dbParam.addParam(examinee.getExamineeId());
        dbParam.addParam(examinee.getBatchNum());
        return DbHelper.dbConnectionUpdate(sb.toString(), this.password, PackagePathUtil.getTaskPath(taskId), dbParam);
    }

    @Override
    public Integer uploadCrcCode(String taskId, String examineeId, Integer batchNum, String crcCode) {
        String sql = "update Examinees set CRCCode = ? where ExamineeId = ? and BatchNum = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(crcCode);
        dbParam.addParam(examineeId);
        dbParam.addParam(batchNum);
        return DbHelper.dbConnectionUpdate(sql, this.password, PackagePathUtil.getTaskPath(taskId), dbParam);
    }

    @Override
    public Integer clearSeatAndIP(String taskId, Integer batchNum) {
        String sql = "update Examinees set LoginIP = null where ResultFlag<>4 and  BatchNum = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(batchNum);
        return DbHelper.dbConnectionUpdate(sql, this.password, PackagePathUtil.getTaskPath(taskId), dbParam);
    }

    @Override
    public Examinee getExamineeByBatchAndId(String taskId, Integer batchNum, String examineeId) {
        String sql = "select * from examinees where ExamineeId = ? and BatchNum = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(examineeId);
        dbParam.addParam(batchNum);
        return DbHelper.dbQueryOne(sql, this.password, PackagePathUtil.getTaskPath(taskId), dbParam, Examinee.class);
    }

    @Override
    public Integer examineeLogout(String examineeId, String taskId) {
        String sql = "update Examinees set SeatCode = null ,LoginIP = null, Reserve2 = null where Enabled = 1 and CardId = ? ";
        DBParam dbParam = new DBParam();
        dbParam.addParam(examineeId);
        return DbHelper.dbConnectionUpdate(sql, this.password, PackagePathUtil.getTaskPath(taskId), dbParam);
    }

    @Override
    public Integer examineeLogin(ExamineeInfo examineeInfo, String taskId, Integer batchNum) {
        String sql = "update Examinees set SeatCode = ? ,LoginIP = ?, Reserve2 = ? where batchNum = ? and ExamineeId = ? ";
        DBParam dbParam = new DBParam();
        dbParam.addParam(examineeInfo.getSeatCode());
        dbParam.addParam(examineeInfo.getLoginIp());
        dbParam.addParam(LocalDateTime.now().toString("yyyy-MM-dd HH:mm:ss"));
        dbParam.addParam(examineeInfo.getBatchNum());
        dbParam.addParam(examineeInfo.getExamineeId());
        return DbHelper.dbConnectionUpdate(sql, this.password, PackagePathUtil.getTaskPath(taskId), dbParam);
    }

    @Override
    @TaskTransaction(value="taskId")
    public boolean batchUpdateLoginInfo(String taskId, List<ExamineeInfo> examineeInfos) {
        String sql = "update Examinees set SeatCode = ? ,LoginIP = ?, PaperCode = ?, Reserve2 = ? where batchNum = ? and ExamineeId = ? ";
        ArrayList<DBParam> dbParams = Lists.newArrayList();
        for (ExamineeInfo examinee : examineeInfos) {
            DBParam dbParam = new DBParam();
            dbParam.addParam(examinee.getSeatCode());
            dbParam.addParam(examinee.getLoginIp());
            dbParam.addParam(examinee.getPaperCode());
            dbParam.addParam(examinee.getReserve2());
            dbParam.addParam(examinee.getBatchNum());
            dbParam.addParam(examinee.getExamineeId());
            dbParams.add(dbParam);
        }
        return DbHelper.batchInsert(sql, this.password, PackagePathUtil.getTaskPath(taskId), dbParams);
    }

    private String getBatchName(List<ExamBatch> examBatchList, Integer batchNum) {
        ExamBatch examBatch = examBatchList.stream().filter(o -> o.getBatchNum().equals(batchNum)).findAny().orElse(null);
        if (Objects.nonNull(examBatch)) {
            return examBatch.getBatchName();
        }
        return null;
    }

    @Override
    @TaskTransaction(value="taskId")
    public boolean insertExaminee(List<Examinee> examineeList, String taskId) {
        String sql = "insert into Examinees (ExamineeId,ExamineeName,ArrangedCode,Gender,Photograph,BatchNum,CardId,SchoolName,Enabled,Origin,Reserve3) values (?,?,?,?,?,?,?,?,1,1,?)";
        ArrayList<DBParam> dbParams = Lists.newArrayList();
        for (Examinee examinee : examineeList) {
            DBParam dbParam = new DBParam();
            dbParam.addParam(examinee.getExamineeId());
            dbParam.addParam(examinee.getExamineeName());
            int maxEcp = 99;
            if (MkConfig.largeSeatNum) {
                maxEcp = 999;
            }
            dbParam.addParam(maxEcp);
            dbParam.addParam(examinee.getGender());
            dbParam.addParam(examinee.getExamineeId() + ".jpg");
            dbParam.addParam(examinee.getBatchNum());
            dbParam.addParam(examinee.getCardId());
            dbParam.addParam(examinee.getSchoolName());
            dbParam.addParam(examinee.getReserve3());
            dbParams.add(dbParam);
        }
        return DbHelper.batchInsert(sql, this.password, PackagePathUtil.getTaskPath(taskId), dbParams);
    }

    @Override
    @TaskTransaction(value="checkTaskId")
    public boolean batchInsertExamineesForEC(List<Examinee> examinees, String checkTaskId) {
        String path = PackagePathUtil.getTaskPath(checkTaskId);
        String sql = "insert into Examinees (ExamineeId,ExamineeName,ArrangedCode,Gender,Photograph,BatchNum,Enabled,CardId) values (?,?,?,?,?,?,?,?)";
        ArrayList<DBParam> dbParams = Lists.newArrayList();
        for (Examinee examinee : examinees) {
            DBParam dbParam = new DBParam();
            dbParam.addParam(examinee.getExamineeId());
            dbParam.addParam(examinee.getExamineeName());
            dbParam.addParam(examinee.getArrangedCode());
            dbParam.addParam(examinee.getGender());
            dbParam.addParam(examinee.getPhotograph());
            dbParam.addParam(examinee.getBatchNum());
            dbParam.addParam(examinee.getEnabled());
            dbParam.addParam(examinee.getCardId());
            dbParams.add(dbParam);
        }
        return DbHelper.batchInsert(sql, this.password, path, dbParams);
    }

    @Override
    public Integer clearExaminee(String taskId) {
        String sql = "delete from Examinees";
        return DbHelper.dbConnectionUpdate(sql, this.password, PackagePathUtil.getTaskPath(taskId), null);
    }

    @Override
    public Integer clearCardIdFromExaminee(String taskDbPath) {
        String sql = "Update Examinees Set CardId = null";
        return DbHelper.dbConnectionUpdate(sql, this.password, taskDbPath, null);
    }

    @Override
    public List<Map<String, Object>> getPagerExaminees(String taskId, String className, String examState, int pageSize, int pageNum) {
        String path = PackagePathUtil.getTaskPath(taskId);
        String baseSql = String.format("select * from Examinees where  1=1 %s %s ORDER BY ExamineeId DESC ", "".equals(examState) ? "" : "and ExamState=" + examState, "".equals(className) ? "" : "and SchoolName='" + className + "'");
        String countSql = String.format("select count(*) AS ItemCount from Examinees where 1=1 %s %s ORDER BY ExamineeId DESC ", "".equals(examState) ? "" : "and ExamState=" + examState, "".equals(className) ? "" : "and SchoolName='" + className + "'");
        String mainSql = String.format("select * from (%s) left join (%s) where ExamineeId not in (select ExamineeId from (%s) limit %s ) %s %s order by ExamineeId desc limit 0, %s", baseSql, countSql, baseSql, (pageNum - 1) * pageSize, "".equals(examState) ? "" : "and ExamState=" + examState, "".equals(className) ? "" : "and SchoolName='" + className + "'", pageSize);
        List<Map<String, Object>> list = DbHelper.dbConnectionSelect(mainSql, this.password, path);
        return list;
    }

    @Override
    public Examinee getEnabledExamineeById(String taskId, String examineeId) {
        String sql = "select * from Examinees where Enabled = 1 and ExamineeId = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(examineeId);
        return DbHelper.dbQueryOne(sql, this.password, PackagePathUtil.getTaskPath(taskId), dbParam, Examinee.class);
    }

    @Override
    public List<ExamineeInfo> getExamineeForUpload(String taskId) {
        String path = PackagePathUtil.getTaskPath(taskId);
        String sql = String.format("select *  from Examinees where ExamState = '1' and UploadFlag='0'", new Object[0]);
        List<Map<String, Object>> list = DbHelper.dbConnectionSelect(sql, this.password, path);
        ArrayList<ExamineeInfo> examinees = Lists.newArrayList();
        for (Map<String, Object> m : list) {
            ExamineeInfo examineeInfo = JSONObject.parseObject(JSONObject.toJSONString(m), ExamineeInfo.class);
            examinees.add(examineeInfo);
        }
        return examinees;
    }

    @Override
    public Examinee getEnabledExamineeByLoginIp(String taskId, Integer batchNum, String loginIp) {
        String sql = "select * from Examinees where ResultFlag<>4 and Enabled = 1 and BatchNum = ? and LoginIP= ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(batchNum);
        dbParam.addParam(loginIp);
        return DbHelper.dbQueryOne(sql, this.password, PackagePathUtil.getTaskPath(taskId), dbParam, Examinee.class);
    }

    @Override
    public Integer deleteExaminee(List<Integer> batchNums, String taskId) {
        StringBuilder sb = new StringBuilder();
        sb.append("delete from Examinees where BatchNum in (");
        for (Integer batchNum : batchNums) {
            sb.append(batchNum).append(",");
        }
        String sql = batchNums.size() > 0 ? sb.deleteCharAt(sb.lastIndexOf(",")).append(")").toString() : sb.append(")").toString();
        return DbHelper.dbConnectionUpdate(sql, this.password, PackagePathUtil.getTaskPath(taskId), null);
    }

    @Override
    public List<Examinee> getValidExamineesByBatchNum(String taskId, Integer batchNum) {
        String sql = "select * from Examinees where BatchNum = ?  and Enabled=1";
        DBParam dbParam = new DBParam();
        dbParam.addParam(batchNum);
        return DbHelper.dbQuery(sql, this.password, PackagePathUtil.getTaskPath(taskId), dbParam, Examinee.class);
    }

    @Override
    public List<Examinee> getExamineesByBatchNum(String taskId, Integer batchNum) {
        String sql = "select * from Examinees where BatchNum = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(batchNum);
        return DbHelper.dbQuery(sql, this.password, PackagePathUtil.getTaskPath(taskId), dbParam, Examinee.class);
    }

    @Override
    public Integer reExamAndInsert(ExamineeInfo examineeInfo, Integer newBatchNum, String taskId) {
        String updateSql = "update Examinees set ResultFlag = 2 ,Enabled = 0 where ExamineeId = ? and BatchNum = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(examineeInfo.getExamineeId());
        dbParam.addParam(examineeInfo.getBatchNum());
        DbHelper.dbConnectionUpdate(updateSql, this.password, PackagePathUtil.getTaskPath(taskId), dbParam);
        String insertSql = "insert into Examinees (ExamineeId,ExamineeName,Photograph,BatchNum,ArrangedCode,Gender,Birthday,SchoolName,CardId,ChangedBatch,Password,Origin,Enabled) values (?,?,?,?,?,?,?,?,?,?,?,?,1)";
        DBParam insertParam = new DBParam();
        insertParam.addParam(examineeInfo.getExamineeId());
        insertParam.addParam(examineeInfo.getExamineeName());
        insertParam.addParam(examineeInfo.getPhotograph());
        insertParam.addParam(newBatchNum);
        insertParam.addParam(examineeInfo.getArrangedCode());
        insertParam.addParam(examineeInfo.getGender());
        insertParam.addParam(examineeInfo.getBirthday());
        insertParam.addParam(examineeInfo.getSchoolName());
        insertParam.addParam(examineeInfo.getCardId());
        insertParam.addParam(examineeInfo.getBatchNum());
        insertParam.addParam(examineeInfo.getPassword());
        insertParam.addParam(examineeInfo.getOrigin());
        return DbHelper.dbConnectionUpdate(insertSql, this.password, PackagePathUtil.getTaskPath(taskId), insertParam);
    }

    @Override
    public Integer reExamAndUpdate(ExamineeInfo examineeById, Integer batchNum, String taskId) {
        String updateSql = "update Examinees set ResultFlag = 2 ,Enabled = 0 where ExamineeId = ? and BatchNum = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(examineeById.getExamineeId());
        dbParam.addParam(examineeById.getBatchNum());
        DbHelper.dbConnectionUpdate(updateSql, this.password, PackagePathUtil.getTaskPath(taskId), dbParam);
        String updateSql2 = "update Examinees set ResultFlag = 0 ,Enabled = 1 where ExamineeId = ? and BatchNum = ?";
        DBParam updateParam = new DBParam();
        updateParam.addParam(examineeById.getExamineeId());
        updateParam.addParam(batchNum);
        return DbHelper.dbConnectionUpdate(updateSql2, this.password, PackagePathUtil.getTaskPath(taskId), updateParam);
    }

    @Override
    public boolean getExamineesUploadState(String taskId, String examineeId) {
        String sql = "select * from Examinees where ExamineeId = ? and UploadFlag = ?";
        DBParam dbParam = new DBParam();
        dbParam.addParam(examineeId);
        dbParam.addParam("1");
        List<Examinee> examinees = DbHelper.dbQuery(sql, this.password, PackagePathUtil.getTaskPath(taskId), dbParam, Examinee.class);
        return (long)examinees.size() > 0L;
    }
}

