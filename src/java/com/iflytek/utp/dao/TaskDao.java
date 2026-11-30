/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao;

import com.iflytek.utp.dao.dto.BatchPaperDto;
import com.iflytek.utp.dao.pojo.ExamBatch;
import com.iflytek.utp.dao.pojo.ExamInfoTask;
import com.iflytek.utp.dao.pojo.TaskDetailParams;
import com.iflytek.utp.dao.vo.BatchPaperVo;
import java.util.List;
import java.util.Map;

public interface TaskDao {
    public List<BatchPaperVo> getPaperInfo(String var1);

    public List<BatchPaperDto> getPaperGroup(String var1);

    public boolean updateConfig(String var1, String var2, String var3);

    public boolean updateConfig(String var1, String var2, Map<String, String> var3);

    public List<ExamBatch> getExamBatchList(TaskDetailParams var1);

    public ExamBatch getExamBatchByBatchNum(String var1, String var2, String var3);

    public ExamInfoTask getTaskInfoById(String var1);

    public Boolean updateTaskStatus(String var1, Integer var2);

    public String getTaskConfig(String var1, String var2);
}

