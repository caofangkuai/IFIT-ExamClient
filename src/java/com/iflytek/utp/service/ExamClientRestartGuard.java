/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.service;

import com.iflytek.utp.commons.common.Constants;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Component;

@Component
public class ExamClientRestartGuard {
    private final Set<String> suppressedClients = ConcurrentHashMap.newKeySet();
    private volatile boolean armed;

    public synchronized void arm() {
        this.armed = false;
        this.suppressedClients.clear();
        this.armed = true;
    }

    public synchronized void clear() {
        this.armed = false;
        this.suppressedClients.clear();
    }

    public Integer resolveStartupState(Integer state, String ecpKey, String ip, Integer ecpId) {
        if (state == null || state != Constants.StartupState.STARTUP) {
            return state;
        }
        return this.suppressFirstStartupPoll(ecpKey, ip, ecpId) ? Constants.StartupState.DEFAULT : state;
    }

    public synchronized boolean suppressFirstStartupPoll(String ecpKey, String ip, Integer ecpId) {
        if (!this.armed || ecpId == null) {
            return false;
        }
        String clientAddress = ip == null || ip.trim().isEmpty() ? ecpKey : ip.trim();
        return this.suppressedClients.add(String.valueOf(ecpId) + '@' + clientAddress);
    }
}

