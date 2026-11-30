/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao;

import com.iflytek.utp.dao.pojo.ExamineeInfo;
import java.util.List;

public interface MonitorDao {
    public Integer handlerExamState(List<ExamineeInfo> var1, String var2);
}

