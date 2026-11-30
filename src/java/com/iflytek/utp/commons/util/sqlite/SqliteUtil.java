/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util.sqlite;

import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.util.sqlite.SqliteLibrary;
import com.sun.jna.Native;
import com.sun.jna.Pointer;
import com.sun.jna.ptr.ByReference;
import com.sun.jna.ptr.PointerByReference;
import java.nio.charset.StandardCharsets;
import java.nio.file.Paths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SqliteUtil {
    private static final Logger log = LoggerFactory.getLogger(SqliteUtil.class);
    private static final SqliteLibrary INSTANCE = Constants.SYSTEM_WIN.equals(Constants.SYSTEM) ? Native.load(Paths.get(Constants.ResourceContants.TOOLS_PATH, "Sqlite", "SQLite.Interop.DLL").toString(), SqliteLibrary.class) : Native.load(Paths.get(Constants.ResourceContants.TOOLS_PATH, "Sqlite", "SQLite.Interop.so").toString(), SqliteLibrary.class);

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static boolean modifyDbPwd(String dbPath, String oldPassword, String newPassword) {
        byte[] oldPasswordBytes = oldPassword == null ? "".getBytes() : oldPassword.getBytes();
        int oldPasswordByteLength = oldPasswordBytes == null ? 0 : oldPasswordBytes.length;
        byte[] newPasswordBytes = newPassword == null ? "".getBytes() : newPassword.getBytes();
        int newPasswordByteLength = newPasswordBytes == null ? 0 : newPasswordBytes.length;
        log.info("modify sqlite password: dbPath = {}", (Object)dbPath);
        PointerByReference pointerByReference = new PointerByReference();
        try {
            dbPath = new String(dbPath.getBytes(StandardCharsets.UTF_8));
            int openResult = INSTANCE.sqlite3_open_interop(dbPath, 2, pointerByReference);
            log.info("modify sqlite pwd: openResult = {}", (Object)openResult);
            if (openResult != 0) {
                log.error("\u6253\u5f00sqlite\u6570\u636e\u5e93\u5931\u8d25\uff0c\u8fd4\u56de\u9519\u8bef\u7801\u4e3a\uff1a{}", (Object)openResult);
                boolean bl = false;
                return bl;
            }
            int keyResult = INSTANCE.sqlite3_key_interop(pointerByReference, oldPasswordBytes, oldPasswordByteLength);
            log.info("modify sqlite pwd: keyResult = {}", (Object)keyResult);
            if (keyResult != 0) {
                log.error("sqlite\u65e7\u5bc6\u7801\u9a8c\u8bc1\u5931\u8d25\uff0c\u8fd4\u56de\u9519\u8bef\u7801\u4e3a\uff1a{}", (Object)keyResult);
                boolean closeResult = false;
                return closeResult;
            }
            int rekeyResult = INSTANCE.sqlite3_rekey_interop(pointerByReference, newPasswordBytes, newPasswordByteLength);
            log.info("modify sqlite pwd: rekeyResult = {}", (Object)rekeyResult);
            if (rekeyResult != 0) {
                log.error("sqlite\u4fee\u6539\u5bc6\u7801\u5931\u8d25\uff0c\u8fd4\u56de\u9519\u8bef\u7801\u4e3a\uff1a{}", (Object)rekeyResult);
                boolean bl = false;
                return bl;
            }
            boolean bl = true;
            return bl;
        }
        catch (Exception e) {
            log.error("\u4fee\u6539\u6570\u636e\u5e93\u4fe1\u606f\u5931\u8d25", e);
            boolean bl = false;
            return bl;
        }
        finally {
            int closeResult = INSTANCE.sqlite3_close_interop(pointerByReference);
            log.info("modify sqlite pwd: closeResult = {}", (Object)closeResult);
            SqliteUtil.freeMemory(pointerByReference);
            if (closeResult != 0) {
                log.error("\u5173\u95edsqlite\u6570\u636e\u5e93\u5931\u8d25");
                return false;
            }
        }
    }

    private static void freeMemory(ByReference byReference) {
        if (byReference == null || byReference.getPointer() == Pointer.NULL) {
            return;
        }
        long peer = Pointer.nativeValue(byReference.getPointer());
        if (peer == 0L) {
            return;
        }
        Native.free(peer);
        Pointer.nativeValue(byReference.getPointer(), 0L);
        byReference.setPointer(Pointer.NULL);
    }
}

