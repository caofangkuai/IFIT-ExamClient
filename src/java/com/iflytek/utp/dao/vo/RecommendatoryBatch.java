/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import com.iflytek.utp.dao.pojo.ExamBatch;
import java.io.Serializable;
import java.util.List;

public class RecommendatoryBatch
implements Serializable {
    private static final long serialVersionUID = 2125117604790244240L;
    private ExamBatch recommendatoryBatch;
    private List<ExamBatch> useableBatches;

    public ExamBatch getRecommendatoryBatch() {
        return this.recommendatoryBatch;
    }

    public List<ExamBatch> getUseableBatches() {
        return this.useableBatches;
    }

    public void setRecommendatoryBatch(ExamBatch recommendatoryBatch) {
        this.recommendatoryBatch = recommendatoryBatch;
    }

    public void setUseableBatches(List<ExamBatch> useableBatches) {
        this.useableBatches = useableBatches;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof RecommendatoryBatch)) {
            return false;
        }
        RecommendatoryBatch other = (RecommendatoryBatch)o;
        if (!other.canEqual(this)) {
            return false;
        }
        ExamBatch this$recommendatoryBatch = this.getRecommendatoryBatch();
        ExamBatch other$recommendatoryBatch = other.getRecommendatoryBatch();
        if (this$recommendatoryBatch == null ? other$recommendatoryBatch != null : !((Object)this$recommendatoryBatch).equals(other$recommendatoryBatch)) {
            return false;
        }
        List<ExamBatch> this$useableBatches = this.getUseableBatches();
        List<ExamBatch> other$useableBatches = other.getUseableBatches();
        return !(this$useableBatches == null ? other$useableBatches != null : !((Object)this$useableBatches).equals(other$useableBatches));
    }

    protected boolean canEqual(Object other) {
        return other instanceof RecommendatoryBatch;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        ExamBatch $recommendatoryBatch = this.getRecommendatoryBatch();
        result = result * 59 + ($recommendatoryBatch == null ? 43 : ((Object)$recommendatoryBatch).hashCode());
        List<ExamBatch> $useableBatches = this.getUseableBatches();
        result = result * 59 + ($useableBatches == null ? 43 : ((Object)$useableBatches).hashCode());
        return result;
    }

    public String toString() {
        return "RecommendatoryBatch(recommendatoryBatch=" + this.getRecommendatoryBatch() + ", useableBatches=" + this.getUseableBatches() + ")";
    }
}

