/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.exception;

import com.iflytek.utp.commons.common.I18NMessage;
import com.iflytek.utp.commons.exception.BusinessError;

public class ParamsException
extends BusinessError {
    public ParamsException() {
        super("\u5fc5\u586b\u53c2\u6570\u4e3a\u7a7a");
    }

    public ParamsException(String key, String[] args) {
        super(key, args);
    }

    public ParamsException(String key, String[] args, Throwable e) {
        super(key, args, e);
    }

    public ParamsException(String key, I18NMessage[] i18nArgs) {
        super(key, i18nArgs);
    }

    public ParamsException(String key, I18NMessage[] i18nArgs, Throwable e) {
        super(key, i18nArgs, e);
    }

    public ParamsException(String key, String message) {
        super(key, message);
    }

    public ParamsException(String message) {
        super(message);
    }

    public ParamsException(String key, Throwable e) {
        super(key, e);
    }
}

