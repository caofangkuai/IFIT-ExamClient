/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.dto;

import com.iflytek.utp.dao.dto.VerifyInfoDto;
import java.io.Serializable;
import java.util.List;

public class VerifyAnswerDto
implements Serializable {
    private String taskId;
    private String ecpId;
    private String examineeId;
    private String batchNum;
    private List<VerifyInfoDto> answerFiles;

    public String getTaskId() {
        return this.taskId;
    }

    public String getEcpId() {
        return this.ecpId;
    }

    public String getExamineeId() {
        return this.examineeId;
    }

    public String getBatchNum() {
        return this.batchNum;
    }

    public List<VerifyInfoDto> getAnswerFiles() {
        return this.answerFiles;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public void setEcpId(String ecpId) {
        this.ecpId = ecpId;
    }

    public void setExamineeId(String examineeId) {
        this.examineeId = examineeId;
    }

    public void setBatchNum(String batchNum) {
        this.batchNum = batchNum;
    }

    public void setAnswerFiles(List<VerifyInfoDto> answerFiles) {
        this.answerFiles = answerFiles;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof VerifyAnswerDto)) {
            return false;
        }
        VerifyAnswerDto other = (VerifyAnswerDto)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$taskId = this.getTaskId();
        String other$taskId = other.getTaskId();
        if (this$taskId == null ? other$taskId != null : !this$taskId.equals(other$taskId)) {
            return false;
        }
        String this$ecpId = this.getEcpId();
        String other$ecpId = other.getEcpId();
        if (this$ecpId == null ? other$ecpId != null : !this$ecpId.equals(other$ecpId)) {
            return false;
        }
        String this$examineeId = this.getExamineeId();
        String other$examineeId = other.getExamineeId();
        if (this$examineeId == null ? other$examineeId != null : !this$examineeId.equals(other$examineeId)) {
            return false;
        }
        String this$batchNum = this.getBatchNum();
        String other$batchNum = other.getBatchNum();
        if (this$batchNum == null ? other$batchNum != null : !this$batchNum.equals(other$batchNum)) {
            return false;
        }
        List<VerifyInfoDto> this$answerFiles = this.getAnswerFiles();
        List<VerifyInfoDto> other$answerFiles = other.getAnswerFiles();
        return !(this$answerFiles == null ? other$answerFiles != null : !((Object)this$answerFiles).equals(other$answerFiles));
    }

    protected boolean canEqual(Object other) {
        return other instanceof VerifyAnswerDto;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $taskId = this.getTaskId();
        result = result * 59 + ($taskId == null ? 43 : $taskId.hashCode());
        String $ecpId = this.getEcpId();
        result = result * 59 + ($ecpId == null ? 43 : $ecpId.hashCode());
        String $examineeId = this.getExamineeId();
        result = result * 59 + ($examineeId == null ? 43 : $examineeId.hashCode());
        String $batchNum = this.getBatchNum();
        result = result * 59 + ($batchNum == null ? 43 : $batchNum.hashCode());
        List<VerifyInfoDto> $answerFiles = this.getAnswerFiles();
        result = result * 59 + ($answerFiles == null ? 43 : ((Object)$answerFiles).hashCode());
        return result;
    }

    public String toString() {
        return "VerifyAnswerDto(taskId=" + this.getTaskId() + ", ecpId=" + this.getEcpId() + ", examineeId=" + this.getExamineeId() + ", batchNum=" + this.getBatchNum() + ", answerFiles=" + this.getAnswerFiles() + ")";
    }
}

