/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service;

import com.iflytek.utp.dao.pojo.LoginParams;
import com.iflytek.utp.dao.pojo.ManagerCenters;

public interface LoginService {
    public ManagerCenters login(LoginParams var1, String var2);

    public String getServerAddress();

    public boolean saveServerAddress(String var1, String var2);

    public ManagerCenters getManagerCenter(Integer var1);

    public String getImageCodeFromUTM(String var1);
}

