/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service;

import com.iflytek.utp.commons.enums.SocketCommand;
import com.iflytek.utp.dao.dto.ExamineeDto;
import com.iflytek.utp.dao.dto.SelectExamineeDto;
import com.iflytek.utp.dao.dto.VerifyAnswerDto;
import com.iflytek.utp.dao.pojo.Examinee;
import com.iflytek.utp.dao.pojo.ExamineeInfo;
import com.iflytek.utp.dao.pojo.Section;
import com.iflytek.utp.dao.vo.BatchAndExamineeVo;
import com.iflytek.utp.dao.vo.BatchReportInfoVo;
import com.iflytek.utp.dao.vo.EcpStateVo;
import com.iflytek.utp.dao.vo.MonitorVo;
import com.iflytek.utp.dao.vo.RecommendatoryBatch;
import com.iflytek.utp.dao.vo.TaskInfoByConfigVo;
import java.io.IOException;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.dom4j.DocumentException;
import org.springframework.web.multipart.MultipartFile;

public interface MonitorService {
    public MonitorVo monitorExamInfo(String var1, Integer var2);

    public BatchReportInfoVo batchReport(String var1, Integer var2);

    public boolean updateStatus(List<ExamineeInfo> var1, String var2);

    public boolean setDefaultPage(String var1, String var2);

    public TaskInfoByConfigVo getDefaultPage();

    public BatchAndExamineeVo getExamineeListAndBatchList(SelectExamineeDto var1) throws IllegalAccessException;

    public void handlerExamState(List<ExamineeInfo> var1, String var2, Integer var3) throws IOException;

    public Boolean prepareExam(String var1, Integer var2);

    public Boolean startExam(String var1, Integer var2);

    public Boolean endExam(String var1, Integer var2, Boolean var3);

    public void cleanCache();

    public Boolean setBackupPath(String var1, String var2);

    public Boolean uploadAnswer(ExamineeDto var1) throws IOException;

    public Integer getDealwithCount(String var1);

    public Boolean uploadResumeAnswer(ExamineeDto var1) throws IOException;

    public Boolean verifyAnswer(VerifyAnswerDto var1) throws IOException;

    public Boolean uploadExamPhoto(ExamineeDto var1) throws IOException;

    public Boolean clientCommand(SocketCommand var1);

    public Boolean clientCommand(SocketCommand var1, EcpStateVo var2);

    public void lockClient(Integer var1);

    public Boolean examineeLogout(ExamineeDto var1);

    public List<ExamineeInfo> recoverAnswer(String var1, List<ExamineeInfo> var2) throws InterruptedException;

    public void uploadRecoverAnswer(ExamineeDto var1) throws IOException, DocumentException;

    public void createBatchReportPdf(String var1, Integer var2, String var3, BatchReportInfoVo var4, HttpServletRequest var5, HttpServletResponse var6);

    public RecommendatoryBatch getRecommendatoryBatch(String var1);

    public List<Section> getAudioList(String var1, Integer var2, String var3, Integer var4);

    public List<Examinee> offlineUploadRecoverAnswer(String var1, MultipartFile[] var2);

    public List<Examinee> getRecollectList(String var1);

    public byte[] audioPlayback(String var1, String var2, String var3, Integer var4, Integer var5);

    public boolean resumeExam(String var1, String var2, String var3, String var4, String var5, Integer var6, Integer var7);

    public void setMonitorIp(String var1);

    public void syncAnswerProgress();

    public void setScreenResolution(Integer var1, Integer var2, Integer var3);

    public void saveRecollectStudent(String var1, List<ExamineeInfo> var2);

    public void deleteCurTaskPaper();

    public boolean cleanHistory();
}

