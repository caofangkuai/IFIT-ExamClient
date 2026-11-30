/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import com.corundumstudio.socketio.SocketIOClient;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class SocketIoServerMapUtil {
    public static ConcurrentMap<String, SocketIOClient> webSocketMap = new ConcurrentHashMap<String, SocketIOClient>();

    public static void put(String key, SocketIOClient SocketIOClient2) {
        webSocketMap.put(key, SocketIOClient2);
    }

    public static SocketIOClient get(String key) {
        return (SocketIOClient)webSocketMap.get(key);
    }

    public static void remove(String key) {
        webSocketMap.remove(key);
    }

    public static Collection<SocketIOClient> getValues() {
        return webSocketMap.values();
    }

    public static ConcurrentMap<String, SocketIOClient> getWebSocketMap() {
        return webSocketMap;
    }
}

