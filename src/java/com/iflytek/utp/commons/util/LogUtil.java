/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import com.iflytek.utp.commons.util.StringUtils;
import java.util.Arrays;
import org.slf4j.Logger;

public class LogUtil {
    public static void logApiStart(Logger log, String url, Object ... params) {
        if (params.length > 0) {
            log.info("[API\u8c03\u7528] [\u5f00\u59cb] \u5730\u5740={}, \u53c2\u6570={}", (Object)url, (Object)LogUtil.formatParams(params));
        } else {
            log.debug("[API\u8c03\u7528] [\u5f00\u59cb] \u5730\u5740={}", (Object)url);
        }
    }

    public static void logApiSuccess(Logger log, String url, long duration) {
        log.debug("[API\u8c03\u7528] [\u6210\u529f] \u5730\u5740={}, \u8017\u65f6={}ms", (Object)url, (Object)duration);
    }

    public static void logApiError(Logger log, String url, String error) {
        log.error("[API\u8c03\u7528] [\u5931\u8d25] \u5730\u5740={}, \u9519\u8bef={}", (Object)url, (Object)error);
    }

    public static void logApiError(Logger log, String url, String error, Throwable e) {
        log.error("[API\u8c03\u7528] [\u5931\u8d25] \u5730\u5740={}, \u9519\u8bef={}", url, error, e);
    }

    public static void logBizStart(Logger log, String operation, Object ... params) {
        log.info("[\u4e1a\u52a1\u64cd\u4f5c] [\u5f00\u59cb] \u64cd\u4f5c={}, \u53c2\u6570={}", (Object)operation, (Object)LogUtil.formatParams(params));
    }

    public static void logBizSuccess(Logger log, String operation, String result) {
        if (StringUtils.isNotBlank(result)) {
            log.info("[\u4e1a\u52a1\u64cd\u4f5c] [\u6210\u529f] \u64cd\u4f5c={}, \u7ed3\u679c={}", (Object)operation, (Object)result);
        } else {
            log.info("[\u4e1a\u52a1\u64cd\u4f5c] [\u6210\u529f] \u64cd\u4f5c={}", (Object)operation);
        }
    }

    public static void logBizError(Logger log, String operation, String error) {
        log.error("[\u4e1a\u52a1\u64cd\u4f5c] [\u5931\u8d25] \u64cd\u4f5c={}, \u9519\u8bef={}", (Object)operation, (Object)error);
    }

    public static void logBizError(Logger log, String operation, String error, Throwable e) {
        log.error("[\u4e1a\u52a1\u64cd\u4f5c] [\u5931\u8d25] \u64cd\u4f5c={}, \u9519\u8bef={}", operation, error, e);
    }

    public static void logDbOperation(Logger log, String operation, String table, String condition) {
        log.debug("[\u6570\u636e\u5e93\u64cd\u4f5c] \u64cd\u4f5c={}, \u8868={}, \u6761\u4ef6={}", operation, table, condition);
    }

    public static void logDbError(Logger log, String operation, String table, String error, Throwable e) {
        log.error("[\u6570\u636e\u5e93\u64cd\u4f5c] [\u5931\u8d25] \u64cd\u4f5c={}, \u8868={}, \u9519\u8bef={}", operation, table, error, e);
    }

    public static void logSocketMessage(Logger log, String event, String clientId, String message) {
        log.debug("[Socket.IO] \u4e8b\u4ef6={}, \u5ba2\u6237\u7aef={}, \u6d88\u606f={}", event, clientId, message);
    }

    public static void logTask(Logger log, String operation, String taskId, String detail) {
        log.info("[\u4efb\u52a1\u64cd\u4f5c] \u64cd\u4f5c={}, taskId={}, \u8be6\u60c5={}", operation, taskId, detail);
    }

    public static void logExaminee(Logger log, String operation, String examineeId, String detail) {
        log.info("[\u8003\u751f\u64cd\u4f5c] \u64cd\u4f5c={}, examineeId={}, \u8be6\u60c5={}", operation, examineeId, detail);
    }

    private static String formatParams(Object ... params) {
        if (params == null || params.length == 0) {
            return "";
        }
        return Arrays.toString(params);
    }

    public static String maskMobile(String mobile) {
        if (StringUtils.isBlank(mobile) || mobile.length() < 11) {
            return mobile;
        }
        return mobile.substring(0, 3) + "****" + mobile.substring(7);
    }

    public static String maskIdCard(String idCard) {
        if (StringUtils.isBlank(idCard) || idCard.length() < 15) {
            return idCard;
        }
        return idCard.substring(0, 6) + "********" + idCard.substring(idCard.length() - 4);
    }

    public static String maskName(String name) {
        if (StringUtils.isBlank(name) || name.length() < 2) {
            return name;
        }
        StringBuilder masked = new StringBuilder(name.length());
        masked.append(name.charAt(0));
        for (int i = 1; i < name.length(); ++i) {
            masked.append('*');
        }
        return masked.toString();
    }
}

