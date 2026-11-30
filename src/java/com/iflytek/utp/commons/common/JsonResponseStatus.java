/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.common;

public enum JsonResponseStatus {
    SUCCESS(1000, "\u64cd\u4f5c\u6210\u529f"),
    FAILURE(2000, "\u64cd\u4f5c\u5931\u8d25"),
    LoginError(2021, "\u9a8c\u8bc1\u767b\u5f55\u5931\u8d25"),
    NoRight(2013, "\u6ca1\u6709\u6743\u9650"),
    BusinessError(2100, "\u4e1a\u52a1\u5f02\u5e38"),
    BlankParamsError(2101, "\u7a7a\u53c2\u6570"),
    ParamsFormatError(2102, "\u53c2\u6570\u683c\u5f0f\u9519\u8bef"),
    SystemError(2200, "\u7cfb\u7edf\u9519\u8bef"),
    NoResult(2103, "\u6ca1\u6709\u6570\u636e"),
    ParamError(2104, "\u53c2\u6570\u6709\u8bef"),
    RateLimiterError(2105, "\u63a5\u53e3\u9650\u6d41\uff0c\u83b7\u53d6\u4ee4\u724c\u5931\u8d25"),
    NotRegist(9000, "\u8003\u8bd5\u673a\u672a\u6ce8\u518c"),
    OefException(9100, "\u7b54\u5377\u5305\u5f02\u5e38");

    private int code;
    private String Message;

    private JsonResponseStatus(int code, String message) {
        this.code = code;
        this.Message = message;
    }

    public int getCode() {
        return this.code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return this.Message;
    }

    public void setMessage(String message) {
        this.Message = message;
    }
}

