/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service;

import com.iflytek.utp.dao.dto.ExamineeDto;
import com.iflytek.utp.dao.dto.SelectExamineeDto;
import com.iflytek.utp.dao.pojo.Examinee;
import com.iflytek.utp.dao.pojo.ExamineeInfo;
import com.iflytek.utp.dao.vo.ExamineeDetailVo;
import com.iflytek.utp.dao.vo.ExamineeLoginVo;
import com.iflytek.utp.dao.vo.OnSiteExcelTemplateVo;
import com.iflytek.utp.dao.vo.OriginOnSiteListVo;
import java.io.IOException;
import java.util.List;
import javax.servlet.http.HttpServletResponse;

public interface ExamineeService {
    public List<ExamineeInfo> getExamineeList(SelectExamineeDto var1) throws IllegalAccessException;

    public ExamineeDetailVo examineeDetail(String var1, String var2);

    public List<Examinee> getRecoverList(String var1);

    public OriginOnSiteListVo originOnSiteList(String var1);

    public Boolean saveOriginOnSite(String var1, ExamineeInfo var2);

    public Boolean batchImportOnSite(String var1, List<OnSiteExcelTemplateVo> var2);

    public ExamineeLoginVo requestLogin(ExamineeDto var1) throws IOException;

    public ExamineeLoginVo login(ExamineeDto var1) throws IllegalAccessException;

    public List<ExamineeInfo> selectExamineeList(SelectExamineeDto var1) throws IllegalAccessException;

    public String getExamineeAnswerPassword(String var1);

    public Integer clearSeatAndIP(String var1, Integer var2);

    public Examinee getExamineeByBatchAndId(String var1, Integer var2, String var3);

    public Examinee getEnabledExamineeById(String var1, String var2);

    public Examinee getEnabledExamineeByLoginIp(String var1, Integer var2, String var3);

    public void examineePhoto(String var1, String var2, HttpServletResponse var3);
}

