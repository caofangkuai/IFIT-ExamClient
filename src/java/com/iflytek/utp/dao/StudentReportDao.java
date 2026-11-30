/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao;

import com.iflytek.utp.dao.pojo.StudentReportInfo;
import java.util.List;

public interface StudentReportDao {
    public boolean insertStudentReport(List<StudentReportInfo> var1, String var2);

    public StudentReportInfo getJumpUrlByEcpKey(String var1, String var2);

    public void deleteStudentReport(String var1);

    public boolean singleInsertStudentReport(StudentReportInfo var1, String var2);
}

