/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

public class ExamineeCount {
    private int allExamBatchesCount;
    private int allExamineeCount;
    private int originOnSiteCount;
    private int examedBatches;
    private int unExamBatches;
    private int recoverCount;
    private int sucCount;
    private int failCount;
    private int missExamCount;
    private int unExamCount;

    public int getAllExamBatchesCount() {
        return this.allExamBatchesCount;
    }

    public int getAllExamineeCount() {
        return this.allExamineeCount;
    }

    public int getOriginOnSiteCount() {
        return this.originOnSiteCount;
    }

    public int getExamedBatches() {
        return this.examedBatches;
    }

    public int getUnExamBatches() {
        return this.unExamBatches;
    }

    public int getRecoverCount() {
        return this.recoverCount;
    }

    public int getSucCount() {
        return this.sucCount;
    }

    public int getFailCount() {
        return this.failCount;
    }

    public int getMissExamCount() {
        return this.missExamCount;
    }

    public int getUnExamCount() {
        return this.unExamCount;
    }

    public void setAllExamBatchesCount(int allExamBatchesCount) {
        this.allExamBatchesCount = allExamBatchesCount;
    }

    public void setAllExamineeCount(int allExamineeCount) {
        this.allExamineeCount = allExamineeCount;
    }

    public void setOriginOnSiteCount(int originOnSiteCount) {
        this.originOnSiteCount = originOnSiteCount;
    }

    public void setExamedBatches(int examedBatches) {
        this.examedBatches = examedBatches;
    }

    public void setUnExamBatches(int unExamBatches) {
        this.unExamBatches = unExamBatches;
    }

    public void setRecoverCount(int recoverCount) {
        this.recoverCount = recoverCount;
    }

    public void setSucCount(int sucCount) {
        this.sucCount = sucCount;
    }

    public void setFailCount(int failCount) {
        this.failCount = failCount;
    }

    public void setMissExamCount(int missExamCount) {
        this.missExamCount = missExamCount;
    }

    public void setUnExamCount(int unExamCount) {
        this.unExamCount = unExamCount;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ExamineeCount)) {
            return false;
        }
        ExamineeCount other = (ExamineeCount)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getAllExamBatchesCount() != other.getAllExamBatchesCount()) {
            return false;
        }
        if (this.getAllExamineeCount() != other.getAllExamineeCount()) {
            return false;
        }
        if (this.getOriginOnSiteCount() != other.getOriginOnSiteCount()) {
            return false;
        }
        if (this.getExamedBatches() != other.getExamedBatches()) {
            return false;
        }
        if (this.getUnExamBatches() != other.getUnExamBatches()) {
            return false;
        }
        if (this.getRecoverCount() != other.getRecoverCount()) {
            return false;
        }
        if (this.getSucCount() != other.getSucCount()) {
            return false;
        }
        if (this.getFailCount() != other.getFailCount()) {
            return false;
        }
        if (this.getMissExamCount() != other.getMissExamCount()) {
            return false;
        }
        return this.getUnExamCount() == other.getUnExamCount();
    }

    protected boolean canEqual(Object other) {
        return other instanceof ExamineeCount;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getAllExamBatchesCount();
        result = result * 59 + this.getAllExamineeCount();
        result = result * 59 + this.getOriginOnSiteCount();
        result = result * 59 + this.getExamedBatches();
        result = result * 59 + this.getUnExamBatches();
        result = result * 59 + this.getRecoverCount();
        result = result * 59 + this.getSucCount();
        result = result * 59 + this.getFailCount();
        result = result * 59 + this.getMissExamCount();
        result = result * 59 + this.getUnExamCount();
        return result;
    }

    public String toString() {
        return "ExamineeCount(allExamBatchesCount=" + this.getAllExamBatchesCount() + ", allExamineeCount=" + this.getAllExamineeCount() + ", originOnSiteCount=" + this.getOriginOnSiteCount() + ", examedBatches=" + this.getExamedBatches() + ", unExamBatches=" + this.getUnExamBatches() + ", recoverCount=" + this.getRecoverCount() + ", sucCount=" + this.getSucCount() + ", failCount=" + this.getFailCount() + ", missExamCount=" + this.getMissExamCount() + ", unExamCount=" + this.getUnExamCount() + ")";
    }
}

