/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.enums;

public enum ClientState {
    DISCONNECT(0, "\u5931\u53bb\u8fde\u63a5"),
    CONNECT(1, "\u5df2\u8fde\u63a5");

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

