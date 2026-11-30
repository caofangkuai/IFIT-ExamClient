/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.enums;

public enum AuthApplyType {
    SALES("1", "销售-销售"),
    JOINT_EXAMINATION("3", "联考"),
    OTHER_APPLY("2", "其他"),
    LIMIT_DELAY("4", "限制延期");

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

