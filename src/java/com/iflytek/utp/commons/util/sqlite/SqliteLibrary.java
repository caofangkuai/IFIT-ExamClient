/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util.sqlite;

import com.sun.jna.Library;
import com.sun.jna.ptr.PointerByReference;

public interface SqliteLibrary
extends Library {
    public int sqlite3_open_interop(String var1, int var2, PointerByReference var3);

    public int sqlite3_key_interop(PointerByReference var1, byte[] var2, int var3);

    public int sqlite3_rekey_interop(PointerByReference var1, byte[] var2, int var3);

    public int sqlite3_close_interop(PointerByReference var1);
}

