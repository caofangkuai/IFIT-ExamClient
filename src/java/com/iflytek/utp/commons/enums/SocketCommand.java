/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.enums;

public enum SocketCommand {
    OPEN_CLIENT_PROGRAM(1001, "\u5f00\u542f\u8003\u8bd5\u673a\u7a0b\u5e8f"),
    CLOSE_CLIENT_PROGRAM(1002, "\u5173\u95ed\u8003\u8bd5\u673a\u7a0b\u5e8f"),
    CLOSE_CLIENT_SYSTEM(1003, "\u5173\u95ed\u8003\u8bd5\u673a\u7cfb\u7edf"),
    RESTART_CLIENT_SYSTEM(1004, "\u91cd\u542f\u8003\u8bd5\u673a\u7cfb\u7edf"),
    LOCK_WIN_KEY(1005, "\u9501\u5b9aWin\u952e"),
    RELEASE_WIN_KEY(1006, "\u89e3\u9501Win\u952e"),
    UNLOCK_EXAMCLIENT_LINUX(1007, "\u89e3\u9664linux\u7cfb\u7edf\u8003\u8bd5\u673a\u7684\u9501\u5b9a"),
    HEARTBEAT(2001, "\u5fc3\u8df3\u6d88\u606f"),
    RECOVER_ANSWER(2002, "\u56de\u6536\u6570\u636e"),
    RESET_CLIENT_NUMBER(2003, "\u91cd\u8bbe\u5ea7\u4f4d\u53f7"),
    LOGOUT(3001, "\u9000\u51fa\u767b\u5f55"),
    MONITOR_RECOVER(3002, "\u76d1\u8003\u673a\u6062\u590d"),
    LICENCE_LOGIN(3003, "\u8df3\u81f3\u51c6\u8003\u8bc1\u767b\u5f55"),
    COMPELLENT_RECOVER_ANSWER(3004, "\u91cd\u65b0\u4e0a\u4f20\u7b54\u5377\u5305"),
    COMPELLENT_AUDITION_COMPLATE(3005, "\u5f3a\u5236\u8bd5\u97f3\u6210\u529f"),
    PREPARE_EXAM(3006, "\u51c6\u5907\u8003\u8bd5"),
    START_EXAM(3007, "\u5f00\u59cb\u8003\u8bd5"),
    END_EXAM(3008, "\u7ed3\u675f\u8003\u8bd5"),
    CLIENT_RECOVER(3009, "\u8003\u8bd5\u673a\u6062\u590d"),
    CLIENT_SYNCANSWER(3010, "\u5927\u9898\u540c\u6b65"),
    RESET_SCREEN(3011, "\u8c03\u6574\u5206\u8fa8\u7387"),
    JUMP_WEB_URL(3012, "\u7528\u8003\u8bd5\u673a\u6d4f\u89c8\u5668\u6253\u5f00\u5730\u5740");

    private Integer command;
    private String msg;

    private SocketCommand(Integer command, String msg) {
        this.command = command;
        this.msg = msg;
    }

    public Integer getCommand() {
        return this.command;
    }

    public String getMsg() {
        return this.msg;
    }
}

