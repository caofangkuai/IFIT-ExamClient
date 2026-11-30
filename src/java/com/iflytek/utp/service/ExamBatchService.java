/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service;

import com.iflytek.utp.dao.pojo.ExamBatch;
import com.iflytek.utp.dao.pojo.ExamineeCount;
import java.util.List;

public interface ExamBatchService {
    public List<ExamBatch> getAllBatchList(String var1);

    public ExamBatch currentBatchAndCount(String var1);

    public ExamBatch currentBatch(String var1);

    public ExamineeCount examineeInfoCount(String var1);

    public ExamBatch getBatchByNum(String var1, Integer var2);

    public List<ExamBatch> getUnExaminedBatch(String var1);

    public Integer updateExamBatchPaperCode(String var1, String var2, Integer var3);
}

