/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service;

import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.dao.pojo.ExamTaskJpSchedule;
import com.iflytek.utp.dao.pojo.ExamineeInfo;
import com.iflytek.utp.dao.pojo.MKPaperGroup;
import com.iflytek.utp.dao.pojo.MkPaperInfo;
import com.iflytek.utp.dao.pojo.MkStudentInfo;
import com.iflytek.utp.dao.pojo.MkTaskDetail;
import com.iflytek.utp.dao.pojo.MkTaskParams;
import com.iflytek.utp.dao.pojo.ResourceInfo;
import com.iflytek.utp.dao.pojo.Section;
import com.iflytek.utp.dao.vo.MkPaperGroupVo;
import java.util.List;
import java.util.Map;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

public interface MkTaskService {
    public JsonResult<Map<String, Object>> getSerTaskList(MkTaskParams var1, String var2);

    public JsonResult<Map<String, Object>> getLocalTaskList(MkTaskParams var1, String var2);

    public JsonResult<MkTaskDetail> getSerTaskDetail(String var1);

    public JsonResult<MkTaskDetail> getSerTaskDetailForStart(String var1);

    public JsonResult<MkTaskDetail> getSerTaskDetailForUpload(String var1);

    public JsonResult<Boolean> bindTaskMac(String var1, String var2);

    public JsonResult<List<MKPaperGroup>> getTaskPaper(String var1, Integer var2);

    public JsonResult<Map<String, String>> dealTaskPapers(List<MkPaperInfo> var1, String var2);

    public JsonResult<Boolean> dealFlowPackage(String var1, String var2, String var3, String var4, String var5);

    public JsonResult<Boolean> setTaskStateExaminee(String var1);

    public JsonResult<List<MkStudentInfo>> getTaskStudentList(String var1);

    public JsonResult<Boolean> setMonitorExamInfo(MkTaskDetail var1, String var2);

    public JsonResult<Boolean> setMonitorTask(List<MkStudentInfo> var1, MkTaskDetail var2);

    public JsonResult<Boolean> setResourcePaper(List<MKPaperGroup> var1, String var2, String var3, Integer var4);

    public JsonResult<Boolean> getResourcePaper(MkPaperInfo var1, String var2, String var3, ResourceInfo var4, Boolean var5);

    public JsonResult<ResourceInfo> setMonitorResource(String var1);

    public String getServerTime();

    public JsonResult<Boolean> deleteTaskExamineesByTaskId(String var1);

    public JsonResult<Boolean> setTaskStateById(String var1, int var2, int var3, int var4);

    public JsonResult<Map<String, Object>> getLocalTaskStudents(String var1, String var2, String var3, int var4, int var5);

    public JsonResult<Map<String, Object>> getLocalExamInfo(String var1);

    public JsonResult<Map<String, Object>> getUploadInfo(String var1);

    public JsonResult<List<ExamineeInfo>> getExceptionOefList(Map<String, ExamineeInfo> var1, String var2);

    public JsonResult<Boolean> answerUpload(String var1, String var2, String var3, String var4);

    public JsonResult<Boolean> answerUploadForAliyun(String var1, String var2, String var3, String var4);

    public JsonResult<Boolean> uploadExamStudentList(Map<String, Object> var1);

    public JsonResult<Boolean> deleteDownLoadTempPath();

    public JsonResult<Boolean> deleteLocalTask(String var1);

    public JsonResult<Boolean> saveExamTypeIcon();

    public List<Section> getStuAnswerDetail(String var1, Integer var2, String var3, Integer var4);

    public JsonResult<MkPaperGroupVo> getCurrentValidPaper(String var1);

    public String getPaperPswFromService(String var1);

    public void synUploadStuOef();

    public JsonResult<Map<String, Object>> getAllLocalPaper();

    public void exportStudentData(String var1, String var2, String var3, String var4, String var5, String var6);

    public JsonResult<Boolean> deleteLocalPaper(List<String> var1);

    public JsonResult<Map<String, Object>> importOutLinePaper(String var1);

    public JsonResult<Map<String, Object>> getAllLocalPaperWithState();

    public JsonResult<Boolean> getLocalPaperExistState(List<String> var1);

    public HSSFWorkbook exportStuExamList(String var1, Integer var2, Integer var3, Integer var4);

    public JsonResult<List<ExamTaskJpSchedule>> getTaskProcessingInfo(List<String> var1);

    public JsonResult<Boolean> clearHistoryTasks();
}

