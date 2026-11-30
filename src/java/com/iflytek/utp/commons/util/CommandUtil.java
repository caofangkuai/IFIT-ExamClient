/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.util.RunThread;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import org.apache.commons.compress.utils.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CommandUtil {
    private static final Logger log = LoggerFactory.getLogger(CommandUtil.class);

    public static boolean executeCommand(String command) {
        return CommandUtil.executeCommand(command, null);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public static boolean executeCommand(String command, File file) {
        Closeable reader = null;
        Closeable inputStreamReader = null;
        try {
            String[] comds = Constants.SYSTEM_WIN.equals(Constants.SYSTEM) ? new String[]{"cmd", "/c", command} : new String[]{"/bin/sh", "-c", command};
            Process p = file != null ? Runtime.getRuntime().exec(comds, null, file) : Runtime.getRuntime().exec(comds);
            new RunThread(p.getInputStream(), "INFO").start();
            new RunThread(p.getErrorStream(), "ERROR").start();
            int flag = p.waitFor();
            log.info("\u547d\u4ee4\u6267\u884c\u7ed3\u675f: " + String.valueOf(flag));
            boolean bl = flag == 0;
            return bl;
        }
        catch (IOException e) {
            log.error("\u6267\u884c\u547d\u4ee4IO\u5f02\u5e38\uff01", e);
            boolean bl = false;
            return bl;
        }
        catch (InterruptedException e) {
            log.error("\u6267\u884c\u547d\u4ee4\u4e2d\u65ad\u5f02\u5e38\uff01", e);
            boolean bl = false;
            return bl;
        }
        catch (Exception e) {
            log.error("\u6267\u884c\u547d\u4ee4\u51fa\u73b0\u5f02\u5e38\uff01", e);
            boolean bl = false;
            return bl;
        }
        finally {
            IOUtils.closeQuietly(reader);
            IOUtils.closeQuietly(inputStreamReader);
        }
    }
}

