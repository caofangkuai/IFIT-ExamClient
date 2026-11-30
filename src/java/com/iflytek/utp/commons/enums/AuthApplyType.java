/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.enums;

public enum AuthApplyType {
    SALES("1", "\u9500\u552e-\u9500\u552e"),
    JOINT_EXAMINATION("3", "\u8054\u8003"),
    OTHER_APPLY("2", "\u5176\u4ed6"),
    LIMIT_DELAY("4", "\u9650\u5236\u5ef6\u671f");

    private String type;
    private String desc;

    private AuthApplyType(String type, String desc) {
        this.type = type;
        this.desc = desc;
    }

    public String getType() {
        return this.type;
    }

    public String getDesc() {
        return this.desc;
    }
}

