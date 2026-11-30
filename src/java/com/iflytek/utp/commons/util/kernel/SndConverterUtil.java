/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util.kernel;

import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.util.kernel.SndConverterLibrary;
import com.sun.jna.Native;
import java.io.File;
import java.nio.file.Paths;

public class SndConverterUtil {
    private static final SndConverterLibrary INSTANCE = Constants.SYSTEM_WIN.equals(Constants.SYSTEM) ? Native.load(Paths.get(Constants.ResourceContants.TOOLS_PATH, "Kernel", "sndconverter" + Constants.ENGINE_SUFFIX).toString(), SndConverterLibrary.class) : Native.load(Paths.get(Constants.ResourceContants.TOOLS_PATH, "Kernel", "libsndConverter" + Constants.ENGINE_SUFFIX).toString(), SndConverterLibrary.class);

    public static boolean wov2wav(String srcPath, String destPath) {
        File srcFile = new File(srcPath);
        if (srcFile.exists() && srcFile.isFile()) {
            return Constants.SYSTEM_WIN.equals(Constants.SYSTEM) ? INSTANCE.sndConverter(srcPath, destPath) == 1 : INSTANCE.PreciseConvert(srcPath, destPath) == 1;
        }
        return false;
    }
}

