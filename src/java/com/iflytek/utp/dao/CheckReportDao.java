/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao;

import com.iflytek.utp.dao.pojo.CheckReport;
import java.util.List;

public interface CheckReportDao {
    public List<CheckReport> getAllReportInfo();

    public Integer countReportInfoByKey(String var1, Integer var2);

    public boolean insert(CheckReport var1);

    public boolean update(CheckReport var1);

    public Integer addDogNum(String var1);

    public Integer deleteAllInfo();
}

