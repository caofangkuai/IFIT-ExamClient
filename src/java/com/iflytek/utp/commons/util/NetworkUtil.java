/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.List;

public class NetworkUtil {
    public static List<String> getNetworkAllAddress() {
        ArrayList<String> result = new ArrayList<String>();
        try {
            Enumeration<NetworkInterface> netInterfaces = NetworkInterface.getNetworkInterfaces();
            while (netInterfaces.hasMoreElements()) {
                NetworkInterface ni = netInterfaces.nextElement();
                Enumeration<InetAddress> addresses = ni.getInetAddresses();
                while (addresses.hasMoreElements()) {
                    InetAddress ip = addresses.nextElement();
                    if (ip.isLoopbackAddress() || ip.getHostAddress().indexOf(58) != -1) continue;
                    result.add(ip.getHostAddress().trim());
                }
            }
            return result;
        }
        catch (Exception e) {
            throw new RuntimeException("\u8bfb\u53d6\u672c\u673a\u6240\u6709\u6709\u6548IP\u5730\u5740\u51fa\u73b0\u5f02\u5e38", e);
        }
    }
}

