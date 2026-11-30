/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.enums;

public enum ClientState {
    DISCONNECT(0, "失去连接"),
    CONNECT(1, "已连接");

    private Integer state;
    private String msg;

    private ClientState(Integer state, String msg) {
        this.state = state;
        this.msg = msg;
    }

    public Integer getState() {
        return this.state;
    }

    public String getMsg() {
        return this.msg;
    }

    public static String getMsg(Integer state) {
        ClientState[] values;
        for (ClientState clientState : values = ClientState.values()) {
            if (!clientState.state.equals(state)) continue;
            return clientState.getMsg();
        }
        return null;
    }
}

