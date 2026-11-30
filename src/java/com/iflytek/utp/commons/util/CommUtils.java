/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import cn.hutool.core.io.FileUtil;
import com.iflytek.utp.commons.common.Constants;
import com.iflytek.utp.commons.exception.BusinessError;
import com.iflytek.utp.service.impl.LoginServiceImpl;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.codec.digest.DigestUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CommUtils {
    private static final Logger LOGGER = LoggerFactory.getLogger(LoginServiceImpl.class);
    private static Pattern MAC_PATTERN = Pattern.compile("\\b\\w+:\\w+:\\w+:\\w+:\\w+:\\w+\\b");

    public static String getMACAddress(String IPAddress) throws IOException {
        try {
            String mac = "";
            if (Constants.SYSTEM_WIN.equals(Constants.SYSTEM)) {
                mac = CommUtils.getMacByIpStr(IPAddress);
            } else {
                String line;
                Process p = new ProcessBuilder("/usr/sbin/ifconfig").start();
                BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()));
                while ((line = br.readLine()) != null) {
                    Matcher mat = MAC_PATTERN.matcher(line);
                    if (!mat.find()) continue;
                    mac = mat.group(0);
                    LOGGER.info("\u672c\u673amac\u5730\u5740\uff1a" + mac);
                    break;
                }
                br.close();
            }
            if (mac.isEmpty()) {
                InetAddress ia = InetAddress.getLocalHost();
                mac = CommUtils.getMacByInetAddress(ia);
            }
            return mac;
        }
        catch (Exception e) {
            throw new BusinessError("MAC\u5730\u5740\u65e0\u6cd5\u83b7\u53d6\uff0c\u8bf7\u786e\u5b9aIP\u5730\u5740\u662f\u5426\u6b63\u786e\u6216\u5c1d\u8bd5\u91cd\u88c5\u8f6f\u4ef6\u3002");
        }
    }

    private static String getMacByIpStr(String IPAddress) {
        String mac = "";
        try {
            String[] ii = IPAddress.split("\\.");
            byte[] ips = new byte[4];
            for (int i = 0; i < 4; ++i) {
                ips[i] = (byte)Integer.parseInt(ii[i]);
            }
            InetAddress remote = InetAddress.getByAddress(ips);
            byte[] macB = NetworkInterface.getByInetAddress(remote).getHardwareAddress();
            StringBuffer sb = new StringBuffer();
            for (int i = 0; i < macB.length; ++i) {
                String s;
                if (i != 0) {
                    sb.append("-");
                }
                sb.append((s = Integer.toHexString(macB[i] & 0xFF)).length() == 1 ? 0 + s : s);
            }
            mac = sb.toString().toUpperCase();
        }
        catch (Exception e) {
            LOGGER.error("\u6839\u636e\u5b89\u88c5\u65f6\u5019\u9009\u62e9\u7684ip\u5730\u5740\u83b7\u53d6mac\u5730\u5740\u5931\u8d25\uff1a{}", (Object)e.getMessage());
        }
        return mac;
    }

    private static String getMacByInetAddress(InetAddress remote) {
        String mac = "";
        try {
            byte[] macB = NetworkInterface.getByInetAddress(remote).getHardwareAddress();
            StringBuffer sb = new StringBuffer();
            for (int i = 0; i < macB.length; ++i) {
                String s;
                if (i != 0) {
                    sb.append("-");
                }
                sb.append((s = Integer.toHexString(macB[i] & 0xFF)).length() == 1 ? 0 + s : s);
            }
            mac = sb.toString().toUpperCase();
        }
        catch (Exception e) {
            throw new BusinessError("MAC\u5730\u5740\u65e0\u6cd5\u83b7\u53d6\uff0c\u8bf7\u786e\u5b9aIP\u5730\u5740\u662f\u5426\u6b63\u786e\u6216\u5c1d\u8bd5\u91cd\u88c5\u8f6f\u4ef6\u3002");
        }
        return mac;
    }

    public static Map<String, String> getAllNetworkMac() {
        HashMap<String, String> objectMap = new HashMap<String, String>();
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                NetworkInterface networkInterface = networkInterfaces.nextElement();
                byte[] mac = networkInterface.getHardwareAddress();
                Enumeration<InetAddress> addresses = networkInterface.getInetAddresses();
                if (mac == null) continue;
                String temMac = "";
                String ipv4 = "";
                while (addresses.hasMoreElements()) {
                    InetAddress inetAddress = addresses.nextElement();
                    if (!(inetAddress instanceof Inet4Address)) continue;
                    ipv4 = inetAddress.getHostAddress();
                    break;
                }
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < mac.length; ++i) {
                    sb.append(String.format("%02X%s", mac[i], i < mac.length - 1 ? "-" : ""));
                }
                temMac = sb.toString();
                objectMap.put(temMac, ipv4);
            }
        }
        catch (SocketException e) {
            e.printStackTrace();
        }
        return objectMap;
    }

    public static void runProcess(String exePath, String cmd) {
        try {
            if (new File(exePath).exists()) {
                Process ps = Runtime.getRuntime().exec(exePath + " " + cmd);
                ps.waitFor();
            }
        }
        catch (IOException | InterruptedException ioe) {
            LOGGER.error("\u547d\u4ee4\uff1a{} {}\uff1b\u6267\u884c\u5f02\u5e38\uff1a{}", exePath, cmd, ioe);
        }
    }

    public static String getComputerName() {
        String computerName = System.getenv("COMPUTERNAME");
        if (computerName == null || computerName.isEmpty()) {
            computerName = System.getenv("HOSTNAME");
        }
        if (computerName == null || computerName.isEmpty()) {
            try {
                computerName = InetAddress.getLocalHost().getHostName();
            }
            catch (UnknownHostException e) {
                computerName = "";
            }
        }
        return computerName;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static String getZipPassword(File zipFile) throws IOException {
        if (!FileUtil.exist(zipFile)) throw new FileNotFoundException("file not exists");
        if (FileUtil.isEmpty(zipFile)) {
            throw new FileNotFoundException("file not exists");
        }
        byte[] bt = new byte[40];
        try (FileInputStream fileInputStream = new FileInputStream(zipFile);){
            int space = fileInputStream.available() - bt.length;
            if (space <= 0) {
                String string = "";
                return string;
            }
            fileInputStream.skip(space);
            fileInputStream.read(bt);
            String tail = new String(bt, StandardCharsets.UTF_8);
            String password = tail.substring(8);
            password = CommUtils.md5(password).toUpperCase();
            password = CommUtils.md52(password);
            String string = password = password.toUpperCase();
            return string;
        }
        catch (Exception e) {
            LOGGER.error("\u83b7\u53d6zip\u5bc6\u7801\u9519\u8bef", e);
            throw new RuntimeException(e);
        }
    }

    public static String md5(String src) {
        return CommUtils.md5(src.getBytes());
    }

    public static String md52(String text) {
        return DigestUtils.md5Hex(text);
    }

    private static String md5(byte[] ba) {
        if (ba == null) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bytes = messageDigest.digest(ba);
            StringBuilder md5Builder = new StringBuilder();
            for (byte aByte : bytes) {
                int temp = aByte & 0xFF;
                String strTemp = Integer.toHexString(temp);
                if (strTemp.length() < 2) {
                    strTemp = "0" + strTemp;
                }
                md5Builder.append(strTemp);
            }
            return md5Builder.toString();
        }
        catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }
}

