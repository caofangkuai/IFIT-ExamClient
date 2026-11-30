/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao;

import com.iflytek.utp.dao.pojo.ExamBatch;
import java.util.List;

public interface ExamBatchDao {
    public List<ExamBatch> getAllBatchList(String var1);

    public Integer getMaxBatchNum(String var1);

    public ExamBatch currentBatch(String var1);

    public Integer getExamedBatch(String var1, boolean var2);

    public List<ExamBatch> getExamingBatch(String var1);

    public List<ExamBatch> getUnExamingBatch(String var1);

    public ExamBatch getBatchByBatchNum(String var1, Integer var2);

    public Boolean updateBatchStateByNum(String var1, Integer var2, Integer var3);

    public Boolean startExam(String var1, Integer var2);

    public void DisabledBeforeBatchState(String var1, Integer var2);

    public List<ExamBatch> getBatchListByExamineeId(String var1, String var2);

    public List<ExamBatch> getUnExaminedBatch(String var1);

    public boolean insertExamBatch(ExamBatch var1, String var2);

    public boolean batchInsertExamBatches(List<ExamBatch> var1, String var2);

    public Integer clearExamBatch(String var1);

    public Integer deleteExamBatch(Integer var1, String var2);

    public Integer updateExamBatchPaperCode(String var1, String var2, Integer var3);

    public Integer forceEnvExamBatchComplate();

    public List<ExamBatch> getBatchRecent6Times();

    public void setCompleteBatchState(String var1);
}

