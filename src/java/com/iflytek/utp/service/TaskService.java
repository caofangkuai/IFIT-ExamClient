/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service;

import com.iflytek.utp.dao.dto.OnlineUploadAnsDto;
import com.iflytek.utp.dao.pojo.ExamInfoTask;
import com.iflytek.utp.dao.pojo.TaskDetailParams;
import com.iflytek.utp.dao.vo.ExportAnsPackVo;
import com.iflytek.utp.dao.vo.ProgressVo;
import com.iflytek.utp.dao.vo.TaskDetailVo;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

public interface TaskService {
    public List<ExamInfoTask> listTask(String var1);

    public TaskDetailVo getTaskDetail(TaskDetailParams var1);

    public Integer insertTask(MultipartFile var1);

    public boolean deleteTask(String var1);

    public Integer endTask(String var1);

    public Map<String, Integer> checkEndTask(String var1);

    public void exportAnswerPackage(String var1, String var2, String var3, HttpServletResponse var4);

    public Boolean updateTaskStatus(String var1);

    public void setTaskConfiguration(String var1);

    public String getTaskConfig(String var1, String var2);

    public ExportAnsPackVo checkExportAnsPack(String var1);

    public ExportAnsPackVo onlineUploadAnswer(OnlineUploadAnsDto var1);

    public ProgressVo getProgressFromUtm(OnlineUploadAnsDto var1);

    public boolean downloadTaskOnline(String var1, String var2);

    public String getExaminfoConfig(String var1);

    public void getTaskModuleMD5(String var1);
}

