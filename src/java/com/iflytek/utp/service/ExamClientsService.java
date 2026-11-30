/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service;

import com.iflytek.utp.dao.pojo.Client;
import com.iflytek.utp.dao.pojo.ExamClient;
import com.iflytek.utp.dao.pojo.StudentReportInfo;
import com.iflytek.utp.dao.vo.DownloadPaperVo;
import com.iflytek.utp.dao.vo.EcpStateVo;
import com.iflytek.utp.dao.vo.ExamConfigVo;
import com.iflytek.utp.dao.vo.ExamStateVo;
import com.iflytek.utp.dao.vo.StartupInfoVo;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import javax.servlet.http.HttpServletResponse;
import org.redisson.api.RMap;
import org.springframework.web.multipart.MultipartFile;

public interface ExamClientsService {
    public RMap<String, Client> getAllClientMap();

    public Integer registClient(Client var1);

    public Boolean clearClients(List<Client> var1);

    public Boolean deleteClients(List<Client> var1);

    public Boolean batchModifyExamClient(List<Client> var1);

    public Boolean autoModifyExamClient(List<Client> var1);

    public Boolean modifyExamClient(Client var1);

    public String getVersionInfo() throws IOException;

    public StartupInfoVo getStartupInfoAgent(String var1, String var2);

    public List<EcpStateVo> getAllClients();

    public StartupInfoVo getStartupInfoExamClient(String var1);

    public Boolean downloadPaper(DownloadPaperVo var1);

    public void createPaper(DownloadPaperVo var1);

    public String getPaperMD5(DownloadPaperVo var1);

    public String getModuleMD5(String var1) throws IOException;

    public void downloadModule(String var1, HttpServletResponse var2) throws IOException;

    public List<ExamClient> getExamClients(String var1);

    public List<Map<String, Integer>> getClientsFlowState();

    public ExamStateVo getExamState(String var1);

    public ExamConfigVo getExamConfig();

    public void saveExamClientLogs(String var1, String var2, String var3, MultipartFile var4);

    public void deleteExcessiveClient(Boolean var1);

    public StudentReportInfo getReportUrlByEcpKey(String var1);
}

