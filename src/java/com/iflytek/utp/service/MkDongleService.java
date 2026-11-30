/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service;

import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.dao.pojo.MkDonlgeInfo;

public interface MkDongleService {
    public JsonResult<MkDonlgeInfo> getDongleInfo(String var1);

    public JsonResult<Boolean> bindDongleInfo(String var1, String var2, String var3, String var4);

    public JsonResult<Boolean> bindActivateCode(String var1, String var2, String var3, String var4);

    public JsonResult<String> checkDongleInfo(String var1, String var2, String var3, String var4);

    public JsonResult<String> activateCodeAuth(String var1, String var2, String var3);

    public boolean checkExpiredAccess(String var1);
}

