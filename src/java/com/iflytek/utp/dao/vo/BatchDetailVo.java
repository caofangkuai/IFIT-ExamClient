/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import com.iflytek.utp.dao.pojo.ExamBatch;
import com.iflytek.utp.dao.pojo.ExamineeInfo;
import java.io.Serializable;
import java.util.List;

public class BatchDetailVo
implements Serializable {
    private static final long serialVersionUID = -987206593155755826L;
    private ExamBatch examBatch;
    private int examineeCounts;
    private int examSuccCounts;
    private int examFailedCounts;
    private int absentCount;
    private int reExamCount;
    private int recoverCount;
    private List<ExamineeInfo> examineeList;

    public ExamBatch getExamBatch() {
        return this.examBatch;
    }

    public int getExamineeCounts() {
        return this.examineeCounts;
    }

    public int getExamSuccCounts() {
        return this.examSuccCounts;
    }

    public int getExamFailedCounts() {
        return this.examFailedCounts;
    }

    public int getAbsentCount() {
        return this.absentCount;
    }

    public int getReExamCount() {
        return this.reExamCount;
    }

    public int getRecoverCount() {
        return this.recoverCount;
    }

    public List<ExamineeInfo> getExamineeList() {
        return this.examineeList;
    }

    public void setExamBatch(ExamBatch examBatch) {
        this.examBatch = examBatch;
    }

    public void setExamineeCounts(int examineeCounts) {
        this.examineeCounts = examineeCounts;
    }

    public void setExamSuccCounts(int examSuccCounts) {
        this.examSuccCounts = examSuccCounts;
    }

    public void setExamFailedCounts(int examFailedCounts) {
        this.examFailedCounts = examFailedCounts;
    }

    public void setAbsentCount(int absentCount) {
        this.absentCount = absentCount;
    }

    public void setReExamCount(int reExamCount) {
        this.reExamCount = reExamCount;
    }

    public void setRecoverCount(int recoverCount) {
        this.recoverCount = recoverCount;
    }

    public void setExamineeList(List<ExamineeInfo> examineeList) {
        this.examineeList = examineeList;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof BatchDetailVo)) {
            return false;
        }
        BatchDetailVo other = (BatchDetailVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        ExamBatch this$examBatch = this.getExamBatch();
        ExamBatch other$examBatch = other.getExamBatch();
        if (this$examBatch == null ? other$examBatch != null : !((Object)this$examBatch).equals(other$examBatch)) {
            return false;
        }
        if (this.getExamineeCounts() != other.getExamineeCounts()) {
            return false;
        }
        if (this.getExamSuccCounts() != other.getExamSuccCounts()) {
            return false;
        }
        if (this.getExamFailedCounts() != other.getExamFailedCounts()) {
            return false;
        }
        if (this.getAbsentCount() != other.getAbsentCount()) {
            return false;
        }
        if (this.getReExamCount() != other.getReExamCount()) {
            return false;
        }
        if (this.getRecoverCount() != other.getRecoverCount()) {
            return false;
        }
        List<ExamineeInfo> this$examineeList = this.getExamineeList();
        List<ExamineeInfo> other$examineeList = other.getExamineeList();
        return !(this$examineeList == null ? other$examineeList != null : !((Object)this$examineeList).equals(other$examineeList));
    }

    protected boolean canEqual(Object other) {
        return other instanceof BatchDetailVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        ExamBatch $examBatch = this.getExamBatch();
        result = result * 59 + ($examBatch == null ? 43 : ((Object)$examBatch).hashCode());
        result = result * 59 + this.getExamineeCounts();
        result = result * 59 + this.getExamSuccCounts();
        result = result * 59 + this.getExamFailedCounts();
        result = result * 59 + this.getAbsentCount();
        result = result * 59 + this.getReExamCount();
        result = result * 59 + this.getRecoverCount();
        List<ExamineeInfo> $examineeList = this.getExamineeList();
        result = result * 59 + ($examineeList == null ? 43 : ((Object)$examineeList).hashCode());
        return result;
    }

    public String toString() {
        return "BatchDetailVo(examBatch=" + this.getExamBatch() + ", examineeCounts=" + this.getExamineeCounts() + ", examSuccCounts=" + this.getExamSuccCounts() + ", examFailedCounts=" + this.getExamFailedCounts() + ", absentCount=" + this.getAbsentCount() + ", reExamCount=" + this.getReExamCount() + ", recoverCount=" + this.getRecoverCount() + ", examineeList=" + this.getExamineeList() + ")";
    }
}

