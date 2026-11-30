/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import com.iflytek.utp.dao.pojo.PaperGroup;

public class MkPaperGroupVo {
    private static final long serialVersionUID = 1790581362222788980L;
    private String pinCodeSign;
    private PaperGroup group;

    public String getPinCodeSign() {
        return this.pinCodeSign;
    }

    public PaperGroup getGroup() {
        return this.group;
    }

    public void setPinCodeSign(String pinCodeSign) {
        this.pinCodeSign = pinCodeSign;
    }

    public void setGroup(PaperGroup group) {
        this.group = group;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MkPaperGroupVo)) {
            return false;
        }
        MkPaperGroupVo other = (MkPaperGroupVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$pinCodeSign = this.getPinCodeSign();
        String other$pinCodeSign = other.getPinCodeSign();
        if (this$pinCodeSign == null ? other$pinCodeSign != null : !this$pinCodeSign.equals(other$pinCodeSign)) {
            return false;
        }
        PaperGroup this$group = this.getGroup();
        PaperGroup other$group = other.getGroup();
        return !(this$group == null ? other$group != null : !((Object)this$group).equals(other$group));
    }

    protected boolean canEqual(Object other) {
        return other instanceof MkPaperGroupVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $pinCodeSign = this.getPinCodeSign();
        result = result * 59 + ($pinCodeSign == null ? 43 : $pinCodeSign.hashCode());
        PaperGroup $group = this.getGroup();
        result = result * 59 + ($group == null ? 43 : ((Object)$group).hashCode());
        return result;
    }

    public String toString() {
        return "MkPaperGroupVo(pinCodeSign=" + this.getPinCodeSign() + ", group=" + this.getGroup() + ")";
    }
}

