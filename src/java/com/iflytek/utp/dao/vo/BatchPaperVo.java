/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import com.iflytek.utp.dao.dto.BatchPaperDto;
import com.iflytek.utp.dao.pojo.ExamBatch;
import java.io.Serializable;
import java.util.List;

public class BatchPaperVo
implements Serializable {
    private static final long serialVersionUID = -5223160983585834534L;
    private List<ExamBatch> batchList;
    private BatchPaperDto batchPaperDto;

    public List<ExamBatch> getBatchList() {
        return this.batchList;
    }

    public BatchPaperDto getBatchPaperDto() {
        return this.batchPaperDto;
    }

    public void setBatchList(List<ExamBatch> batchList) {
        this.batchList = batchList;
    }

    public void setBatchPaperDto(BatchPaperDto batchPaperDto) {
        this.batchPaperDto = batchPaperDto;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof BatchPaperVo)) {
            return false;
        }
        BatchPaperVo other = (BatchPaperVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        List<ExamBatch> this$batchList = this.getBatchList();
        List<ExamBatch> other$batchList = other.getBatchList();
        if (this$batchList == null ? other$batchList != null : !((Object)this$batchList).equals(other$batchList)) {
            return false;
        }
        BatchPaperDto this$batchPaperDto = this.getBatchPaperDto();
        BatchPaperDto other$batchPaperDto = other.getBatchPaperDto();
        return !(this$batchPaperDto == null ? other$batchPaperDto != null : !((Object)this$batchPaperDto).equals(other$batchPaperDto));
    }

    protected boolean canEqual(Object other) {
        return other instanceof BatchPaperVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        List<ExamBatch> $batchList = this.getBatchList();
        result = result * 59 + ($batchList == null ? 43 : ((Object)$batchList).hashCode());
        BatchPaperDto $batchPaperDto = this.getBatchPaperDto();
        result = result * 59 + ($batchPaperDto == null ? 43 : ((Object)$batchPaperDto).hashCode());
        return result;
    }

    public String toString() {
        return "BatchPaperVo(batchList=" + this.getBatchList() + ", batchPaperDto=" + this.getBatchPaperDto() + ")";
    }
}

