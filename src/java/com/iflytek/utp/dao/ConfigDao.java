/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao;

import java.util.Map;

public interface ConfigDao {
    public String getConfigByKey(String var1, String var2, String var3);

    public boolean checkKey(String var1, String var2, String var3);

    public Map<String, Object> getAllConfig(String var1, String var2);

    public boolean setConfiguration(Map<String, String> var1, String var2, String var3);
}

