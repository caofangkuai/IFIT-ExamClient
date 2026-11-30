/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.impl;

import com.iflytek.utp.dao.MonitorDao;
import com.iflytek.utp.dao.pojo.ExamineeInfo;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class MonitorDaoImpl
implements MonitorDao {
    @Override
    public Integer handlerExamState(List<ExamineeInfo> examinees, String taskId) {
        return null;
    }
}

