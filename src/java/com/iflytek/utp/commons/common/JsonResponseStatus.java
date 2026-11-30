/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.common;

public enum JsonResponseStatus {
    SUCCESS(1000, "操作成功"),
    FAILURE(2000, "操作失败"),
    LoginError(2021, "验证登录失败"),
    NoRight(2013, "没有权限"),
    BusinessError(2100, "业务异常"),
    BlankParamsError(2101, "空参数"),
    ParamsFormatError(2102, "参数格式错误"),
    SystemError(2200, "系统错误"),
    NoResult(2103, "没有数据"),
    ParamError(2104, "参数有误"),
    RateLimiterError(2105, "接口限流，获取令牌失败"),
    NotRegist(9000, "考试机未注册"),
    OefException(9100, "答卷包异常");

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

