/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import java.io.Serializable;
import java.util.List;

public class PeriodBatchVo
implements Serializable {
    private static final long serialVersionUID = -7804364765914893922L;
    private int period;
    private List<Integer> batches;
    private List<String> batchesName;

    public int getPeriod() {
        return this.period;
    }

    public List<Integer> getBatches() {
        return this.batches;
    }

    public List<String> getBatchesName() {
        return this.batchesName;
    }

    public void setPeriod(int period) {
        this.period = period;
    }

    public void setBatches(List<Integer> batches) {
        this.batches = batches;
    }

    public void setBatchesName(List<String> batchesName) {
        this.batchesName = batchesName;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PeriodBatchVo)) {
            return false;
        }
        PeriodBatchVo other = (PeriodBatchVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getPeriod() != other.getPeriod()) {
            return false;
        }
        List<Integer> this$batches = this.getBatches();
        List<Integer> other$batches = other.getBatches();
        if (this$batches == null ? other$batches != null : !((Object)this$batches).equals(other$batches)) {
            return false;
        }
        List<String> this$batchesName = this.getBatchesName();
        List<String> other$batchesName = other.getBatchesName();
        return !(this$batchesName == null ? other$batchesName != null : !((Object)this$batchesName).equals(other$batchesName));
    }

    protected boolean canEqual(Object other) {
        return other instanceof PeriodBatchVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getPeriod();
        List<Integer> $batches = this.getBatches();
        result = result * 59 + ($batches == null ? 43 : ((Object)$batches).hashCode());
        List<String> $batchesName = this.getBatchesName();
        result = result * 59 + ($batchesName == null ? 43 : ((Object)$batchesName).hashCode());
        return result;
    }

    public String toString() {
        return "PeriodBatchVo(period=" + this.getPeriod() + ", batches=" + this.getBatches() + ", batchesName=" + this.getBatchesName() + ")";
    }
}

