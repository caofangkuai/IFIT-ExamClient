/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util.kernel;

import com.sun.jna.Library;

public interface SndConverterLibrary
extends Library {
    public int sndConverter(String var1, String var2);

    public int PreciseConvert(String var1, String var2);
}

