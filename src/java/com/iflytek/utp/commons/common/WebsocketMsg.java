/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.common;

import com.iflytek.utp.commons.enums.SocketCommand;
import java.io.Serializable;

public class WebsocketMsg<T>
implements Serializable {
    private static final long serialVersionUID = -569315342607629651L;
    private Integer code;
    private String message;
    private T data;

    public WebsocketMsg() {
    }

    public WebsocketMsg(SocketCommand socketCommand) {
        this.code = socketCommand.getCommand();
        this.message = socketCommand.getMsg();
    }

    public String toString() {
        return "{code:" + this.code + ", message:'" + this.message + '\'' + ", data:" + this.data + '}';
    }

    public Integer getCode() {
        return this.code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return this.data;
    }

    public void setData(T data) {
        this.data = data;
    }
}

