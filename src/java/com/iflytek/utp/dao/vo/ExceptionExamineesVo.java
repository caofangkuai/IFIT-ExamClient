/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import java.io.Serializable;

public class ExceptionExamineesVo
implements Serializable {
    private static final long serialVersionUID = -5857326804304414272L;
    private Integer recoverNum;
    private Integer noArrangedNum;

    public Integer getRecoverNum() {
        return this.recoverNum;
    }

    public Integer getNoArrangedNum() {
        return this.noArrangedNum;
    }

    public void setRecoverNum(Integer recoverNum) {
        this.recoverNum = recoverNum;
    }

    public void setNoArrangedNum(Integer noArrangedNum) {
        this.noArrangedNum = noArrangedNum;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ExceptionExamineesVo)) {
            return false;
        }
        ExceptionExamineesVo other = (ExceptionExamineesVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$recoverNum = this.getRecoverNum();
        Integer other$recoverNum = other.getRecoverNum();
        if (this$recoverNum == null ? other$recoverNum != null : !((Object)this$recoverNum).equals(other$recoverNum)) {
            return false;
        }
        Integer this$noArrangedNum = this.getNoArrangedNum();
        Integer other$noArrangedNum = other.getNoArrangedNum();
        return !(this$noArrangedNum == null ? other$noArrangedNum != null : !((Object)this$noArrangedNum).equals(other$noArrangedNum));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ExceptionExamineesVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $recoverNum = this.getRecoverNum();
        result = result * 59 + ($recoverNum == null ? 43 : ((Object)$recoverNum).hashCode());
        Integer $noArrangedNum = this.getNoArrangedNum();
        result = result * 59 + ($noArrangedNum == null ? 43 : ((Object)$noArrangedNum).hashCode());
        return result;
    }

    public String toString() {
        return "ExceptionExamineesVo(recoverNum=" + this.getRecoverNum() + ", noArrangedNum=" + this.getNoArrangedNum() + ")";
    }
}

