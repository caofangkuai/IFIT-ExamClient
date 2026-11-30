/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util.kernel;

import com.sun.jna.Library;

public interface ActivationLibrary
extends Library {
    public int init_act_auth();

    public int uninit_act_auth();

    public int act_auth(String var1, String var2, String var3, byte[] var4, byte[] var5);

    public int get_act_auth(String var1, String var2, byte[] var3, byte[] var4);

    public int get_machine_id(byte[] var1, byte[] var2);

    public int get_token(String var1, String var2, byte[] var3, byte[] var4);
}

