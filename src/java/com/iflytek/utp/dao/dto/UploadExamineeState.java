/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.dto;

public class UploadExamineeState {
    private String examineeId;
    private Integer examState;
    private Integer resultFlag;

    public String getExamineeId() {
        return this.examineeId;
    }

    public Integer getExamState() {
        return this.examState;
    }

    public Integer getResultFlag() {
        return this.resultFlag;
    }

    public void setExamineeId(String examineeId) {
        this.examineeId = examineeId;
    }

    public void setExamState(Integer examState) {
        this.examState = examState;
    }

    public void setResultFlag(Integer resultFlag) {
        this.resultFlag = resultFlag;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof UploadExamineeState)) {
            return false;
        }
        UploadExamineeState other = (UploadExamineeState)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$examineeId = this.getExamineeId();
        String other$examineeId = other.getExamineeId();
        if (this$examineeId == null ? other$examineeId != null : !this$examineeId.equals(other$examineeId)) {
            return false;
        }
        Integer this$examState = this.getExamState();
        Integer other$examState = other.getExamState();
        if (this$examState == null ? other$examState != null : !((Object)this$examState).equals(other$examState)) {
            return false;
        }
        Integer this$resultFlag = this.getResultFlag();
        Integer other$resultFlag = other.getResultFlag();
        return !(this$resultFlag == null ? other$resultFlag != null : !((Object)this$resultFlag).equals(other$resultFlag));
    }

    protected boolean canEqual(Object other) {
        return other instanceof UploadExamineeState;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $examineeId = this.getExamineeId();
        result = result * 59 + ($examineeId == null ? 43 : $examineeId.hashCode());
        Integer $examState = this.getExamState();
        result = result * 59 + ($examState == null ? 43 : ((Object)$examState).hashCode());
        Integer $resultFlag = this.getResultFlag();
        result = result * 59 + ($resultFlag == null ? 43 : ((Object)$resultFlag).hashCode());
        return result;
    }

    public String toString() {
        return "UploadExamineeState(examineeId=" + this.getExamineeId() + ", examState=" + this.getExamState() + ", resultFlag=" + this.getResultFlag() + ")";
    }
}

