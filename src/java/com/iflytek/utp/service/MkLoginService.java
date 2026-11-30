/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service;

import com.iflytek.utp.commons.common.JsonResult;
import com.iflytek.utp.dao.pojo.MkConfigInfo;
import com.iflytek.utp.dao.pojo.MkUserInfo;

public interface MkLoginService {
    public JsonResult<Integer> checkUpdate();

    public JsonResult<MkUserInfo> getUserInfo();

    public JsonResult<Boolean> setUpgradeIniInfo(MkUserInfo var1);

    public JsonResult<MkConfigInfo> setConfigInfo(String var1);

    public JsonResult<Boolean> logsUpload(String var1, String var2);

    public JsonResult<Boolean> syncConfigServerTime();

    public JsonResult<Boolean> setChoosePeriod(String var1);

    public JsonResult<Boolean> jumpStudentReportPage(String var1, String var2);
}

