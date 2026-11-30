/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.enums;

public enum SocketCommand {
    OPEN_CLIENT_PROGRAM(1001, "开启考试机程序"),
    CLOSE_CLIENT_PROGRAM(1002, "关闭考试机程序"),
    CLOSE_CLIENT_SYSTEM(1003, "关闭考试机系统"),
    RESTART_CLIENT_SYSTEM(1004, "重启考试机系统"),
    LOCK_WIN_KEY(1005, "锁定Win键"),
    RELEASE_WIN_KEY(1006, "解锁Win键"),
    UNLOCK_EXAMCLIENT_LINUX(1007, "解除linux系统考试机的锁定"),
    HEARTBEAT(2001, "心跳消息"),
    RECOVER_ANSWER(2002, "回收数据"),
    RESET_CLIENT_NUMBER(2003, "重设座位号"),
    LOGOUT(3001, "退出登录"),
    MONITOR_RECOVER(3002, "监考机恢复"),
    LICENCE_LOGIN(3003, "跳至准考证登录"),
    COMPELLENT_RECOVER_ANSWER(3004, "重新上传答卷包"),
    COMPELLENT_AUDITION_COMPLATE(3005, "强制试音成功"),
    PREPARE_EXAM(3006, "准备考试"),
    START_EXAM(3007, "开始考试"),
    END_EXAM(3008, "结束考试"),
    CLIENT_RECOVER(3009, "考试机恢复"),
    CLIENT_SYNCANSWER(3010, "大题同步"),
    RESET_SCREEN(3011, "调整分辨率"),
    JUMP_WEB_URL(3012, "用考试机浏览器打开地址");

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

