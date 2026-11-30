/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import org.apache.commons.codec.binary.Hex;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.DigestUtils;

public class MD5Helper {
    private static final Logger LOGGER = LoggerFactory.getLogger(MD5Helper.class);

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    public static String getMD5(File file) {
        int length;
        FileInputStream fileInputStream = null;
        MessageDigest messageDigest = MessageDigest.getInstance("MD5");
        fileInputStream = new FileInputStream(file);
        byte[] buffer = new byte[8192];
        while ((length = fileInputStream.read(buffer)) != -1) {
            messageDigest.update(buffer, 0, length);
        }
        String string = new String(Hex.encodeHex(messageDigest.digest()));
        try {
            if (fileInputStream != null) {
                fileInputStream.close();
            }
        }
        catch (IOException e) {
            LOGGER.error("\u5173\u95ed\u6587\u4ef6\u6d41\u5931\u8d25\u3002path={}", (Object)(file == null ? "null" : file.getAbsolutePath()), (Object)e);
        }
        return string;
        catch (Exception e) {
            String string2;
            try {
                LOGGER.error("\u8ba1\u7b97\u6587\u4ef6MD5\u5931\u8d25\uff0c\u8fd4\u56denull\u3002path={}, exists={}, length={}", file == null ? "null" : file.getAbsolutePath(), file != null && file.exists(), file == null || !file.exists() ? -1L : file.length(), e);
                string2 = null;
            }
            catch (Throwable throwable) {
                try {
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                }
                catch (IOException e2) {
                    LOGGER.error("\u5173\u95ed\u6587\u4ef6\u6d41\u5931\u8d25\u3002path={}", (Object)(file == null ? "null" : file.getAbsolutePath()), (Object)e2);
                }
                throw throwable;
            }
            try {
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
            }
            catch (IOException e3) {
                LOGGER.error("\u5173\u95ed\u6587\u4ef6\u6d41\u5931\u8d25\u3002path={}", (Object)(file == null ? "null" : file.getAbsolutePath()), (Object)e3);
            }
            return string2;
        }
    }

    public static String getMD5(String source) {
        return DigestUtils.md5DigestAsHex(source.getBytes());
    }

    public static String getRandomSalt() {
        String model = "abcdefghijklmnopqrstuvwxyz1234567890";
        StringBuffer salt = new StringBuffer();
        char[] m = model.toCharArray();
        for (int i = 0; i < 6; ++i) {
            char c = m[(int)(Math.random() * 36.0)];
            salt = salt.append(c);
        }
        return salt.toString();
    }
}

