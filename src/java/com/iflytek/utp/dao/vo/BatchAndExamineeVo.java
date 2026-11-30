/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import com.iflytek.utp.dao.pojo.ExamBatch;
import com.iflytek.utp.dao.pojo.ExamineeInfo;
import java.io.Serializable;
import java.util.List;

public class BatchAndExamineeVo
implements Serializable {
    private static final long serialVersionUID = 6941453750880180099L;
    private List<ExamineeInfo> examineeInfos;
    private List<ExamBatch> examBatches;

    public List<ExamineeInfo> getExamineeInfos() {
        return this.examineeInfos;
    }

    public List<ExamBatch> getExamBatches() {
        return this.examBatches;
    }

    public void setExamineeInfos(List<ExamineeInfo> examineeInfos) {
        this.examineeInfos = examineeInfos;
    }

    public void setExamBatches(List<ExamBatch> examBatches) {
        this.examBatches = examBatches;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof BatchAndExamineeVo)) {
            return false;
        }
        BatchAndExamineeVo other = (BatchAndExamineeVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        List<ExamineeInfo> this$examineeInfos = this.getExamineeInfos();
        List<ExamineeInfo> other$examineeInfos = other.getExamineeInfos();
        if (this$examineeInfos == null ? other$examineeInfos != null : !((Object)this$examineeInfos).equals(other$examineeInfos)) {
            return false;
        }
        List<ExamBatch> this$examBatches = this.getExamBatches();
        List<ExamBatch> other$examBatches = other.getExamBatches();
        return !(this$examBatches == null ? other$examBatches != null : !((Object)this$examBatches).equals(other$examBatches));
    }

    protected boolean canEqual(Object other) {
        return other instanceof BatchAndExamineeVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        List<ExamineeInfo> $examineeInfos = this.getExamineeInfos();
        result = result * 59 + ($examineeInfos == null ? 43 : ((Object)$examineeInfos).hashCode());
        List<ExamBatch> $examBatches = this.getExamBatches();
        result = result * 59 + ($examBatches == null ? 43 : ((Object)$examBatches).hashCode());
        return result;
    }

    public String toString() {
        return "BatchAndExamineeVo(examineeInfos=" + this.getExamineeInfos() + ", examBatches=" + this.getExamBatches() + ")";
    }
}

