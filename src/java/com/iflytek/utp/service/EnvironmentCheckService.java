/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service;

import com.iflytek.utp.dao.dto.UtmPlanDto;
import com.iflytek.utp.dao.dto.UtmPlanOrganizationDto;
import com.iflytek.utp.dao.dto.UtmPlanOrganizationExamRoomDto;
import com.iflytek.utp.dao.pojo.CheckReport;
import com.iflytek.utp.dao.pojo.ExamBatch;
import com.iflytek.utp.dao.vo.CheckReportForm;
import com.iflytek.utp.dao.vo.EnvExportJsonVo;
import com.iflytek.utp.dao.vo.EnviornmentCheckReportVo;
import java.util.List;

public interface EnvironmentCheckService {
    public boolean setOneClickCheck(Integer var1);

    public Integer beginAutoCheck();

    public Integer endAutoCheck();

    public boolean clearExamInfo();

    public boolean unZipDefaultTask();

    public Boolean envEndExam(Integer var1);

    public ExamBatch getEnvPhase();

    public void addCheckData(CheckReport var1);

    public void addDogNum(String var1);

    public EnviornmentCheckReportVo checkReport();

    public Boolean clearReport();

    public String getUploadAddress();

    public void updateUploadAddress(String var1);

    public List<UtmPlanOrganizationDto> getUTMAreaInfo(Integer var1, String var2);

    public EnvExportJsonVo exportCheckReport();

    public List<UtmPlanDto> getUTMPlanList(String var1);

    public List<UtmPlanOrganizationExamRoomDto> getUTMRoomInfo(Integer var1, Integer var2);

    public void uploadEnvRepToUTM(CheckReportForm var1);
}

