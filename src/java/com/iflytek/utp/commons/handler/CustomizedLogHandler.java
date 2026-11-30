/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.handler;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.classic.spi.IThrowableProxy;
import ch.qos.logback.classic.spi.StackTraceElementProxy;
import ch.qos.logback.core.filter.Filter;
import ch.qos.logback.core.spi.FilterReply;

public class CustomizedLogHandler
extends Filter<ILoggingEvent> {
    @Override
    public FilterReply decide(ILoggingEvent event) {
        if (event.getLevel().levelInt > 30000 && CustomizedLogHandler.isNeedFilter(event)) {
            return FilterReply.DENY;
        }
        return FilterReply.NEUTRAL;
    }

    public static boolean isNeedFilter(ILoggingEvent event) {
        String message = event.getMessage();
        if (message == null) {
            return false;
        }
        if (message.contains("\u8fdc\u7a0b\u4e3b\u673a\u5f3a\u8feb\u5173\u95ed\u4e86\u4e00\u4e2a\u73b0\u6709\u7684\u8fde\u63a5")) {
            return true;
        }
        IThrowableProxy throwable = event.getThrowableProxy();
        if (throwable == null) {
            return false;
        }
        String exceptionClass = throwable.getClassName();
        String exceptionMessage = throwable.getMessage();
        if ("java.lang.NullPointerException".equals(exceptionClass) && (message.contains("Error during data processing") || "null".equals(message)) && CustomizedLogHandler.hasReadAckArgsStackTrace(throwable)) {
            return true;
        }
        return "java.io.IOException".equals(exceptionClass) && message.contains("Exception occured. Channel") && "\u8fdc\u7a0b\u4e3b\u673a\u5f3a\u8feb\u5173\u95ed\u4e86\u4e00\u4e2a\u73b0\u6709\u7684\u8fde\u63a5\u3002".equals(exceptionMessage);
    }

    private static boolean hasReadAckArgsStackTrace(IThrowableProxy throwable) {
        StackTraceElementProxy[] stackTrace = throwable.getStackTraceElementProxyArray();
        return stackTrace.length > 0 && stackTrace[0].getSTEAsString().contains("readAckArgs");
    }
}

