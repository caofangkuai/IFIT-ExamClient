/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao;

import com.iflytek.utp.dao.pojo.ExamInfoPaper;
import com.iflytek.utp.dao.pojo.ExamInfoTask;
import com.iflytek.utp.dao.pojo.MkTaskInfo;
import com.iflytek.utp.dao.pojo.MkTaskParams;
import java.util.List;
import java.util.Map;

public interface ExamInfoDao {
    public List<ExamInfoTask> listTask(String var1);

    public ExamInfoTask getTaskByTaskId(String var1);

    public boolean insertTask(ExamInfoTask var1);

    public boolean updatePaperStatus(String var1, String var2, boolean var3);

    public boolean endTask(String var1);

    public boolean deleteTask(String var1);

    public ExamInfoTask getTask(String var1);

    public ExamInfoTask getTaskByTaskIdNoExc(String var1);

    public boolean updateTaskStatus(String var1, Integer var2);

    public List<ExamInfoTask> listTaskByVenueCode(String var1);

    public List<Map<String, Object>> mkListTask(MkTaskParams var1, String var2);

    public List<Map<String, Object>> mkListAllTask(String var1);

    public List<Map<String, Object>> listHistoryTasks(Integer var1, String var2);

    public boolean batchDeleteTask(List<String> var1);

    public boolean batchInsertTask(List<MkTaskInfo> var1, String var2);

    public boolean batchUpdateTask(List<MkTaskInfo> var1, String var2);

    public boolean batchUpdateTaskState(Map<String, Integer> var1, String var2);

    public String getUploadPath(String var1);

    public boolean setUploadPath(String var1, String var2);

    public String getExaminfoConfig(String var1);

    public List<Map<String, Object>> getLocalExamTasks();

    public List<Map<String, Object>> getLocalExamTasksDownLoaded();

    public Integer getTaskStateById(String var1);

    public boolean insertLocalPaper(ExamInfoPaper var1, boolean var2);

    public boolean batchInsertLocalPaper(List<ExamInfoPaper> var1);

    public boolean batchUpdateLocalPaper(List<ExamInfoPaper> var1);

    public ExamInfoPaper getPaperForPaperCode(String var1);

    public ExamInfoPaper getTemplateForId(String var1);

    public List<ExamInfoPaper> getAllLocalPaper();

    public boolean deleteLocalPaper(List<String> var1);
}

