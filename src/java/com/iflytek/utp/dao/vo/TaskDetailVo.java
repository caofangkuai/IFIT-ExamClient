/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import com.iflytek.utp.dao.vo.BatchDetailVo;
import java.io.Serializable;
import java.util.List;

public class TaskDetailVo
implements Serializable {
    private static final long serialVersionUID = -4064876155549531142L;
    private String taskId;
    private String examRommName;
    private String examRoomId;
    private String venueName;
    private String veunueId;
    private List<BatchDetailVo> batchDetailVoList;

    public String getTaskId() {
        return this.taskId;
    }

    public String getExamRommName() {
        return this.examRommName;
    }

    public String getExamRoomId() {
        return this.examRoomId;
    }

    public String getVenueName() {
        return this.venueName;
    }

    public String getVeunueId() {
        return this.veunueId;
    }

    public List<BatchDetailVo> getBatchDetailVoList() {
        return this.batchDetailVoList;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public void setExamRommName(String examRommName) {
        this.examRommName = examRommName;
    }

    public void setExamRoomId(String examRoomId) {
        this.examRoomId = examRoomId;
    }

    public void setVenueName(String venueName) {
        this.venueName = venueName;
    }

    public void setVeunueId(String veunueId) {
        this.veunueId = veunueId;
    }

    public void setBatchDetailVoList(List<BatchDetailVo> batchDetailVoList) {
        this.batchDetailVoList = batchDetailVoList;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof TaskDetailVo)) {
            return false;
        }
        TaskDetailVo other = (TaskDetailVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$taskId = this.getTaskId();
        String other$taskId = other.getTaskId();
        if (this$taskId == null ? other$taskId != null : !this$taskId.equals(other$taskId)) {
            return false;
        }
        String this$examRommName = this.getExamRommName();
        String other$examRommName = other.getExamRommName();
        if (this$examRommName == null ? other$examRommName != null : !this$examRommName.equals(other$examRommName)) {
            return false;
        }
        String this$examRoomId = this.getExamRoomId();
        String other$examRoomId = other.getExamRoomId();
        if (this$examRoomId == null ? other$examRoomId != null : !this$examRoomId.equals(other$examRoomId)) {
            return false;
        }
        String this$venueName = this.getVenueName();
        String other$venueName = other.getVenueName();
        if (this$venueName == null ? other$venueName != null : !this$venueName.equals(other$venueName)) {
            return false;
        }
        String this$veunueId = this.getVeunueId();
        String other$veunueId = other.getVeunueId();
        if (this$veunueId == null ? other$veunueId != null : !this$veunueId.equals(other$veunueId)) {
            return false;
        }
        List<BatchDetailVo> this$batchDetailVoList = this.getBatchDetailVoList();
        List<BatchDetailVo> other$batchDetailVoList = other.getBatchDetailVoList();
        return !(this$batchDetailVoList == null ? other$batchDetailVoList != null : !((Object)this$batchDetailVoList).equals(other$batchDetailVoList));
    }

    protected boolean canEqual(Object other) {
        return other instanceof TaskDetailVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $taskId = this.getTaskId();
        result = result * 59 + ($taskId == null ? 43 : $taskId.hashCode());
        String $examRommName = this.getExamRommName();
        result = result * 59 + ($examRommName == null ? 43 : $examRommName.hashCode());
        String $examRoomId = this.getExamRoomId();
        result = result * 59 + ($examRoomId == null ? 43 : $examRoomId.hashCode());
        String $venueName = this.getVenueName();
        result = result * 59 + ($venueName == null ? 43 : $venueName.hashCode());
        String $veunueId = this.getVeunueId();
        result = result * 59 + ($veunueId == null ? 43 : $veunueId.hashCode());
        List<BatchDetailVo> $batchDetailVoList = this.getBatchDetailVoList();
        result = result * 59 + ($batchDetailVoList == null ? 43 : ((Object)$batchDetailVoList).hashCode());
        return result;
    }

    public String toString() {
        return "TaskDetailVo(taskId=" + this.getTaskId() + ", examRommName=" + this.getExamRommName() + ", examRoomId=" + this.getExamRoomId() + ", venueName=" + this.getVenueName() + ", veunueId=" + this.getVeunueId() + ", batchDetailVoList=" + this.getBatchDetailVoList() + ")";
    }
}

