/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao;

import com.iflytek.utp.dao.dto.SelectExamineeDto;
import com.iflytek.utp.dao.pojo.Examinee;
import com.iflytek.utp.dao.pojo.ExamineeInfo;
import com.iflytek.utp.dao.pojo.TaskDetailParams;
import com.iflytek.utp.dao.vo.OnSiteExcelTemplateVo;
import java.util.List;
import java.util.Map;

public interface ExamineeDao {
    public List<ExamineeInfo> getAllExaminees(String var1);

    public List<ExamineeInfo> getAllExamineesWithDisable(String var1);

    public List<ExamineeInfo> getAllExamineesLastData(String var1);

    public List<ExamineeInfo> getAllExamineesNoState(String var1);

    public List<ExamineeInfo> getSuccExaminees(TaskDetailParams var1);

    public Integer getToRevoverExaminees(String var1);

    public Integer getUploadedOefCount(TaskDetailParams var1);

    public Integer getAllCount(TaskDetailParams var1);

    public Integer getSuccCount(TaskDetailParams var1);

    public Integer getFailCount(TaskDetailParams var1);

    public List<ExamineeInfo> getExaminee(SelectExamineeDto var1) throws IllegalAccessException;

    public boolean updateStatus(List<ExamineeInfo> var1, String var2);

    public Integer getOriginOnSiteCount(String var1);

    public Integer getExamineeCount(String var1);

    public Integer getAllExamBatchesCount(String var1);

    public Map<String, Integer> checkRecoverOrUnexam(String var1);

    public List<ExamineeInfo> getExamineeById(String var1, String var2);

    public Integer getImportExamineeCount(String var1);

    public List<ExamineeInfo> getExamineeByExamineeId(String var1, String var2);

    public ExamineeInfo getEnabledExamineeByExamineeId(String var1, String var2);

    public Integer saveResumePaperCode(String var1, String var2, Integer var3, String var4, Integer var5);

    public List<Examinee> getRecoverList(String var1);

    public List<Examinee> getRecollectList(String var1);

    public List<ExamineeInfo> getOriginOnSiteList(String var1);

    public Boolean saveOriginOnSite(String var1, ExamineeInfo var2);

    public Boolean uploadAnswer(List<ExamineeInfo> var1, String var2);

    public Boolean batchInsertOnSite(String var1, List<OnSiteExcelTemplateVo> var2);

    public Integer countExamineeByBatchNum(String var1, Integer var2);

    public Integer updateExaminee(Examinee var1, String var2) throws IllegalAccessException;

    public Integer examineeLogout(String var1, String var2);

    public Integer examineeLogin(ExamineeInfo var1, String var2, Integer var3);

    public boolean batchUpdateLoginInfo(String var1, List<ExamineeInfo> var2);

    public Integer uploadCrcCode(String var1, String var2, Integer var3, String var4);

    public Integer clearSeatAndIP(String var1, Integer var2);

    public Examinee getExamineeByBatchAndId(String var1, Integer var2, String var3);

    public boolean insertExaminee(List<Examinee> var1, String var2);

    public boolean batchInsertExamineesForEC(List<Examinee> var1, String var2);

    public Integer clearExaminee(String var1);

    public Integer clearCardIdFromExaminee(String var1);

    public List<Map<String, Object>> getPagerExaminees(String var1, String var2, String var3, int var4, int var5);

    public Examinee getEnabledExamineeById(String var1, String var2);

    public Examinee getEnabledExamineeByLoginIp(String var1, Integer var2, String var3);

    public Integer deleteExaminee(List<Integer> var1, String var2);

    public List<Examinee> getExamineesByBatchNum(String var1, Integer var2);

    public List<ExamineeInfo> getExamineeDetailsByBatchNum(String var1, Integer var2);

    public List<Examinee> getValidExamineesByBatchNum(String var1, Integer var2);

    public Integer reExamAndInsert(ExamineeInfo var1, Integer var2, String var3);

    public Integer reExamAndUpdate(ExamineeInfo var1, Integer var2, String var3);

    public List<ExamineeInfo> getExamineeForUpload(String var1);

    public boolean getExamineesUploadState(String var1, String var2);
}

