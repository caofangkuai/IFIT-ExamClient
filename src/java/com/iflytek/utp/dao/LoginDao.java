/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao;

import com.iflytek.utp.dao.pojo.LoginParams;
import com.iflytek.utp.dao.pojo.ManagerCenters;
import java.util.List;

public interface LoginDao {
    public List<ManagerCenters> offlineLogin(LoginParams var1);

    public List<ManagerCenters> getCenterByType(String var1, Integer var2);

    public boolean updateSerAddress(String var1, String var2, String var3);

    public Integer updateUser(LoginParams var1, String var2);

    public Integer updateMkVenueCode(String var1);
}

