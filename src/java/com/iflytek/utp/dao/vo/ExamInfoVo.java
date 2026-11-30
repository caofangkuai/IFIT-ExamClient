/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import java.io.Serializable;

public class ExamInfoVo
implements Serializable {
    private static final long serialVersionUID = 1329663698054891787L;
    private Integer batchState;
    private Boolean isCurrentBatch;
    private Boolean isExist;

    public Integer getBatchState() {
        return this.batchState;
    }

    public Boolean getIsCurrentBatch() {
        return this.isCurrentBatch;
    }

    public Boolean getIsExist() {
        return this.isExist;
    }

    public void setBatchState(Integer batchState) {
        this.batchState = batchState;
    }

    public void setIsCurrentBatch(Boolean isCurrentBatch) {
        this.isCurrentBatch = isCurrentBatch;
    }

    public void setIsExist(Boolean isExist) {
        this.isExist = isExist;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ExamInfoVo)) {
            return false;
        }
        ExamInfoVo other = (ExamInfoVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$batchState = this.getBatchState();
        Integer other$batchState = other.getBatchState();
        if (this$batchState == null ? other$batchState != null : !((Object)this$batchState).equals(other$batchState)) {
            return false;
        }
        Boolean this$isCurrentBatch = this.getIsCurrentBatch();
        Boolean other$isCurrentBatch = other.getIsCurrentBatch();
        if (this$isCurrentBatch == null ? other$isCurrentBatch != null : !((Object)this$isCurrentBatch).equals(other$isCurrentBatch)) {
            return false;
        }
        Boolean this$isExist = this.getIsExist();
        Boolean other$isExist = other.getIsExist();
        return !(this$isExist == null ? other$isExist != null : !((Object)this$isExist).equals(other$isExist));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ExamInfoVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $batchState = this.getBatchState();
        result = result * 59 + ($batchState == null ? 43 : ((Object)$batchState).hashCode());
        Boolean $isCurrentBatch = this.getIsCurrentBatch();
        result = result * 59 + ($isCurrentBatch == null ? 43 : ((Object)$isCurrentBatch).hashCode());
        Boolean $isExist = this.getIsExist();
        result = result * 59 + ($isExist == null ? 43 : ((Object)$isExist).hashCode());
        return result;
    }

    public String toString() {
        return "ExamInfoVo(batchState=" + this.getBatchState() + ", isCurrentBatch=" + this.getIsCurrentBatch() + ", isExist=" + this.getIsExist() + ")";
    }
}

