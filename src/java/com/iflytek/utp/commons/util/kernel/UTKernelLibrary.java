/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util.kernel;

import com.sun.jna.Library;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.IntByReference;
import com.sun.jna.ptr.LongByReference;
import com.sun.jna.ptr.PointerByReference;

public interface UTKernelLibrary
extends Library {
    public int F1();

    public int F2(LongByReference var1);

    public int F3(PointerByReference var1);

    public int F4(String var1, int var2);

    public int F5(String var1, String var2, String var3);

    public int F6(String var1, int var2);

    public int F7(byte[] var1, int var2, String var3, String var4, String var5, boolean var6);

    public int F8(byte[] var1, int var2, String var3, Integer var4, Integer var5, String var6, String var7);

    public int F88(byte[] var1, int var2, String var3, Integer var4, Integer var5, String var6, String var7, PointerByReference var8);

    public int F9(String var1, int var2, String var3, PointerByReference var4);

    public int F10(String var1, int var2, String var3, PointerByReference var4);

    public int F11(String var1, String var2, String var3);

    public int F12(String var1, String var2, PointerByReference var3, PointerByReference var4, IntByReference var5);

    public int F13(String var1, String var2);

    public int F14(PointerByReference var1);

    public int F15(PointerByReference var1);

    public int F22(String var1, String var2);

    public int F23(String var1, String var2, PointerByReference var3);

    public int F24(String var1, int var2, PointerByReference var3);

    public int F99(Pointer var1);
}

