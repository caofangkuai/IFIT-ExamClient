/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service;

import com.iflytek.utp.dao.pojo.PaperGroup;

public interface DongleService {
    public Boolean checkDog();

    public Boolean verifyAllDonglePassword(String var1);

    public String getCurDonglePassword();

    public PaperGroup verifyPassword(Integer var1, String var2, String var3, String var4);
}

