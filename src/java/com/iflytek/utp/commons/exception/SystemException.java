/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.exception;

import com.iflytek.utp.commons.common.I18NMessage;

public class SystemException
extends RuntimeException {
    private static final long serialVersionUID = 1L;
    private I18NMessage i18NMessage;

    public SystemException() {
    }

    public SystemException(String key) {
        this.setI18NMessage(new I18NMessage(key, (String[])null));
    }

    public SystemException(String key, String message) {
        this.setI18NMessage(new I18NMessage(key, message));
    }

    public SystemException(Throwable e) {
        super(e);
    }

    public SystemException(String key, Throwable e) {
        super(e);
        this.setI18NMessage(new I18NMessage(key, (String[])null));
    }

    public SystemException(String key, String[] args) {
        this.setI18NMessage(new I18NMessage(key, args));
    }

    public SystemException(String key, String[] args, Throwable e) {
        super(e);
        this.setI18NMessage(new I18NMessage(key, args));
    }

    public SystemException(String key, I18NMessage[] i18nArgs) {
        this.setI18NMessage(new I18NMessage(key, i18nArgs));
    }

    public SystemException(String key, I18NMessage[] i18nArgs, Throwable e) {
        super(e);
        this.setI18NMessage(new I18NMessage(key, i18nArgs));
    }

    public void setI18NMessage(I18NMessage i18n) {
        this.i18NMessage = i18n;
    }

    public I18NMessage getI18NMessage() {
        return this.i18NMessage;
    }
}

