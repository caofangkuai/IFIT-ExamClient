/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AESUtil {
    private static final Logger LOGGER = LoggerFactory.getLogger(AESUtil.class);

    public static String aesEncrypt(String data, String key) {
        try {
            byte[] keyBytes = key.getBytes();
            SecretKeySpec skeySpec = new SecretKeySpec(keyBytes, "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(1, skeySpec);
            byte[] encrypted = cipher.doFinal(data.getBytes("utf-8"));
            return Base64.encodeBase64String(encrypted);
        }
        catch (Exception e) {
            return e.getMessage();
        }
    }

    public static String aesDecrypt(String data, String key) {
        try {
            byte[] keyBytes = key.getBytes("utf-8");
            SecretKeySpec skeySpec = new SecretKeySpec(keyBytes, "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(2, skeySpec);
            byte[] secretBytes = Base64.decodeBase64(data);
            byte[] plainBytes = cipher.doFinal(secretBytes);
            return new String(plainBytes);
        }
        catch (Exception e) {
            return e.getMessage();
        }
    }

    public static String mkAesEncrypt(String message, String key) {
        try {
            byte[] e1 = key.getBytes("UTF-8");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            SecretKeySpec keySpec = new SecretKeySpec(e1, "AES");
            cipher.init(1, keySpec);
            byte[] byteAES = cipher.doFinal(message.getBytes("UTF-8"));
            return AESUtil.bcd2Str(byteAES);
        }
        catch (Exception e) {
            return "";
        }
    }

    public static String mkAesDecrypt(String secret, String key) {
        try {
            byte[] e1 = key.getBytes("UTF-8");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            SecretKeySpec keySpec = new SecretKeySpec(e1, "AES");
            cipher.init(2, keySpec);
            byte[] byteAES = cipher.doFinal(AESUtil.convertHexString(secret));
            return new String(byteAES);
        }
        catch (Exception ex) {
            return "";
        }
    }

    public static byte[] convertHexString(String ss) {
        byte[] digest = new byte[ss.length() / 2];
        for (int i = 0; i < digest.length; ++i) {
            String byteString = ss.substring(2 * i, 2 * i + 2);
            int byteValue = Integer.parseInt(byteString, 16);
            digest[i] = (byte)byteValue;
        }
        return digest;
    }

    public static String bcd2Str(byte[] bytes) {
        char[] temp = new char[bytes.length * 2];
        for (int i = 0; i < bytes.length; ++i) {
            char val = (char)((bytes[i] & 0xF0) >> 4 & 0xF);
            temp[i * 2] = (char)(val > '\t' ? val + 65 - 10 : val + 48);
            val = (char)(bytes[i] & 0xF);
            temp[i * 2 + 1] = (char)(val > '\t' ? val + 65 - 10 : val + 48);
        }
        return new String(temp);
    }
}

