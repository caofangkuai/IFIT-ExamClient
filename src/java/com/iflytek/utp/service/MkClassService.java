/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service;

import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.dao.pojo.MkClassInfo;
import java.util.List;

public interface MkClassService {
    public JsonResult<List<MkClassInfo>> getServiceClassList(String var1);
}

