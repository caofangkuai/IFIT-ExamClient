/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class LogSampler {
    private static final ConcurrentHashMap<String, AtomicLong> COUNTER_MAP = new ConcurrentHashMap();
    private static final int DEFAULT_SAMPLE_RATE = 10;
    private static final int MAX_COUNTER_SIZE = 1000;

    public static boolean shouldLog(String key) {
        return LogSampler.shouldLog(key, 10);
    }

    public static boolean shouldLog(String key, int sampleRate) {
        AtomicLong counter;
        long count;
        if (sampleRate <= 1) {
            return true;
        }
        if (COUNTER_MAP.size() >= 1000) {
            COUNTER_MAP.clear();
        }
        if ((count = (counter = COUNTER_MAP.computeIfAbsent(key, k -> new AtomicLong(0L))).incrementAndGet()) % (long)sampleRate == 0L) {
            return true;
        }
        if (count > 9223372036854774807L) {
            counter.set(0L);
        }
        return false;
    }

    public static long countAndGet(String key) {
        if (COUNTER_MAP.size() >= 1000) {
            COUNTER_MAP.clear();
        }
        return COUNTER_MAP.computeIfAbsent(key, k -> new AtomicLong(0L)).incrementAndGet();
    }

    public static long getCount(String key) {
        AtomicLong counter = COUNTER_MAP.get(key);
        return counter == null ? 0L : counter.get();
    }

    public static void reset(String key) {
        COUNTER_MAP.remove(key);
    }

    public static void resetAll() {
        COUNTER_MAP.clear();
    }

    public static int getCounterSize() {
        return COUNTER_MAP.size();
    }
}

