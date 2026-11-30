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
            log.info("[API调用] [开始] 地址={}, 参数={}", (Object)url, (Object)LogUtil.formatParams(params));
        } else {
            log.debug("[API调用] [开始] 地址={}", (Object)url);
        }
    }

    public static void logApiSuccess(Logger log, String url, long duration) {
        log.debug("[API调用] [成功] 地址={}, 耗时={}ms", (Object)url, (Object)duration);
    }

    public static void logApiError(Logger log, String url, String error) {
        log.error("[API调用] [失败] 地址={}, 错误={}", (Object)url, (Object)error);
    }

    public static void logApiError(Logger log, String url, String error, Throwable e) {
        log.error("[API调用] [失败] 地址={}, 错误={}", url, error, e);
    }

    public static void logBizStart(Logger log, String operation, Object ... params) {
        log.info("[业务操作] [开始] 操作={}, 参数={}", (Object)operation, (Object)LogUtil.formatParams(params));
    }

    public static void logBizSuccess(Logger log, String operation, String result) {
        if (StringUtils.isNotBlank(result)) {
            log.info("[业务操作] [成功] 操作={}, 结果={}", (Object)operation, (Object)result);
        } else {
            log.info("[业务操作] [成功] 操作={}", (Object)operation);
        }
    }

    public static void logBizError(Logger log, String operation, String error) {
        log.error("[业务操作] [失败] 操作={}, 错误={}", (Object)operation, (Object)error);
    }

    public static void logBizError(Logger log, String operation, String error, Throwable e) {
        log.error("[业务操作] [失败] 操作={}, 错误={}", operation, error, e);
    }

    public static void logDbOperation(Logger log, String operation, String table, String condition) {
        log.debug("[数据库操作] 操作={}, 表={}, 条件={}", operation, table, condition);
    }

    public static void logDbError(Logger log, String operation, String table, String error, Throwable e) {
        log.error("[数据库操作] [失败] 操作={}, 表={}, 错误={}", operation, table, error, e);
    }

    public static void logSocketMessage(Logger log, String event, String clientId, String message) {
        log.debug("[Socket.IO] 事件={}, 客户端={}, 消息={}", event, clientId, message);
    }

    public static void logTask(Logger log, String operation, String taskId, String detail) {
        log.info("[任务操作] 操作={}, taskId={}, 详情={}", operation, taskId, detail);
    }

    public static void logExaminee(Logger log, String operation, String examineeId, String detail) {
        log.info("[考生操作] 操作={}, examineeId={}, 详情={}", operation, examineeId, detail);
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

