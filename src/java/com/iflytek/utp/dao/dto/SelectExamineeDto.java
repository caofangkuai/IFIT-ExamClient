/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.dto;

import java.io.Serializable;
import javax.validation.constraints.NotNull;

public class SelectExamineeDto
implements Serializable {
    private static final long serialVersionUID = -8260202954358189289L;
    @NotNull
    private String taskId;
    private Integer batchNum;
    private String examineeId;
    private String examineeName;
    private Integer enabled;
    private Integer examState;
    private Integer resultFlag;
    private Integer uploadFlag;

    public String getTaskId() {
        return this.taskId;
    }

    public Integer getBatchNum() {
        return this.batchNum;
    }

    public String getExamineeId() {
        return this.examineeId;
    }

    public String getExamineeName() {
        return this.examineeName;
    }

    public Integer getEnabled() {
        return this.enabled;
    }

    public Integer getExamState() {
        return this.examState;
    }

    public Integer getResultFlag() {
        return this.resultFlag;
    }

    public Integer getUploadFlag() {
        return this.uploadFlag;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public void setBatchNum(Integer batchNum) {
        this.batchNum = batchNum;
    }

    public void setExamineeId(String examineeId) {
        this.examineeId = examineeId;
    }

    public void setExamineeName(String examineeName) {
        this.examineeName = examineeName;
    }

    public void setEnabled(Integer enabled) {
        this.enabled = enabled;
    }

    public void setExamState(Integer examState) {
        this.examState = examState;
    }

    public void setResultFlag(Integer resultFlag) {
        this.resultFlag = resultFlag;
    }

    public void setUploadFlag(Integer uploadFlag) {
        this.uploadFlag = uploadFlag;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SelectExamineeDto)) {
            return false;
        }
        SelectExamineeDto other = (SelectExamineeDto)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$taskId = this.getTaskId();
        String other$taskId = other.getTaskId();
        if (this$taskId == null ? other$taskId != null : !this$taskId.equals(other$taskId)) {
            return false;
        }
        Integer this$batchNum = this.getBatchNum();
        Integer other$batchNum = other.getBatchNum();
        if (this$batchNum == null ? other$batchNum != null : !((Object)this$batchNum).equals(other$batchNum)) {
            return false;
        }
        String this$examineeId = this.getExamineeId();
        String other$examineeId = other.getExamineeId();
        if (this$examineeId == null ? other$examineeId != null : !this$examineeId.equals(other$examineeId)) {
            return false;
        }
        String this$examineeName = this.getExamineeName();
        String other$examineeName = other.getExamineeName();
        if (this$examineeName == null ? other$examineeName != null : !this$examineeName.equals(other$examineeName)) {
            return false;
        }
        Integer this$enabled = this.getEnabled();
        Integer other$enabled = other.getEnabled();
        if (this$enabled == null ? other$enabled != null : !((Object)this$enabled).equals(other$enabled)) {
            return false;
        }
        Integer this$examState = this.getExamState();
        Integer other$examState = other.getExamState();
        if (this$examState == null ? other$examState != null : !((Object)this$examState).equals(other$examState)) {
            return false;
        }
        Integer this$resultFlag = this.getResultFlag();
        Integer other$resultFlag = other.getResultFlag();
        if (this$resultFlag == null ? other$resultFlag != null : !((Object)this$resultFlag).equals(other$resultFlag)) {
            return false;
        }
        Integer this$uploadFlag = this.getUploadFlag();
        Integer other$uploadFlag = other.getUploadFlag();
        return !(this$uploadFlag == null ? other$uploadFlag != null : !((Object)this$uploadFlag).equals(other$uploadFlag));
    }

    protected boolean canEqual(Object other) {
        return other instanceof SelectExamineeDto;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $taskId = this.getTaskId();
        result = result * 59 + ($taskId == null ? 43 : $taskId.hashCode());
        Integer $batchNum = this.getBatchNum();
        result = result * 59 + ($batchNum == null ? 43 : ((Object)$batchNum).hashCode());
        String $examineeId = this.getExamineeId();
        result = result * 59 + ($examineeId == null ? 43 : $examineeId.hashCode());
        String $examineeName = this.getExamineeName();
        result = result * 59 + ($examineeName == null ? 43 : $examineeName.hashCode());
        Integer $enabled = this.getEnabled();
        result = result * 59 + ($enabled == null ? 43 : ((Object)$enabled).hashCode());
        Integer $examState = this.getExamState();
        result = result * 59 + ($examState == null ? 43 : ((Object)$examState).hashCode());
        Integer $resultFlag = this.getResultFlag();
        result = result * 59 + ($resultFlag == null ? 43 : ((Object)$resultFlag).hashCode());
        Integer $uploadFlag = this.getUploadFlag();
        result = result * 59 + ($uploadFlag == null ? 43 : ((Object)$uploadFlag).hashCode());
        return result;
    }

    public String toString() {
        return "SelectExamineeDto(taskId=" + this.getTaskId() + ", batchNum=" + this.getBatchNum() + ", examineeId=" + this.getExamineeId() + ", examineeName=" + this.getExamineeName() + ", enabled=" + this.getEnabled() + ", examState=" + this.getExamState() + ", resultFlag=" + this.getResultFlag() + ", uploadFlag=" + this.getUploadFlag() + ")";
    }
}

