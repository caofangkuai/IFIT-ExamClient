/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service;

import com.alibaba.fastjson.JSONObject;
import com.iflytek.utp.dao.dto.UtmPlanTaskDto;
import java.io.IOException;
import java.util.List;

public interface UtmWebService {
    public String getImageCode(String var1);

    public JSONObject LoginInUtm(String var1, String var2, String var3, String var4);

    public List<UtmPlanTaskDto> getPlanTaskList(String var1);

    public void downloadPlanTask(String var1, String var2) throws IOException;
}

