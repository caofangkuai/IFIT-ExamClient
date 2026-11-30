/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.exception;

import com.iflytek.utp.commons.common.I18NMessage;
import com.iflytek.utp.commons.exception.BusinessError;

public class RateLimitException
extends BusinessError {
    private static final long serialVersionUID = 1L;

    public RateLimitException(String key, String[] args) {
        super(key, args);
    }

    public RateLimitException(String key, String[] args, Throwable e) {
        super(key, args, e);
    }

    public RateLimitException(String key, I18NMessage[] i18nArgs) {
        super(key, i18nArgs);
    }

    public RateLimitException(String key, I18NMessage[] i18nArgs, Throwable e) {
        super(key, i18nArgs, e);
    }

    public RateLimitException(String key, String message) {
        super(key, message);
    }

    public RateLimitException(String message) {
        super(message);
    }

    public RateLimitException(String key, Throwable e) {
        super(key, e);
    }
}

