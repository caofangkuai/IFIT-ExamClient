/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.dto;

import javax.validation.constraints.NotNull;

public class OnlineUploadAnsDto {
    private Integer planId;
    @NotNull(message="\u8003\u70b9id\u4e0d\u80fd\u4e3a\u7a7a")
    private @NotNull(message="\u8003\u70b9id\u4e0d\u80fd\u4e3a\u7a7a") Integer orgId;
    private Integer examRoomId;
    private String examRoomName;
    @NotNull(message="\u4efb\u52a1id\u4e0d\u80fd\u4e3a\u7a7a")
    private @NotNull(message="\u4efb\u52a1id\u4e0d\u80fd\u4e3a\u7a7a") String taskId;
    private String filePath;

    public Integer getPlanId() {
        return this.planId;
    }

    public Integer getOrgId() {
        return this.orgId;
    }

    public Integer getExamRoomId() {
        return this.examRoomId;
    }

    public String getExamRoomName() {
        return this.examRoomName;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public String getFilePath() {
        return this.filePath;
    }

    public void setPlanId(Integer planId) {
        this.planId = planId;
    }

    public void setOrgId(Integer orgId) {
        this.orgId = orgId;
    }

    public void setExamRoomId(Integer examRoomId) {
        this.examRoomId = examRoomId;
    }

    public void setExamRoomName(String examRoomName) {
        this.examRoomName = examRoomName;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof OnlineUploadAnsDto)) {
            return false;
        }
        OnlineUploadAnsDto other = (OnlineUploadAnsDto)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$planId = this.getPlanId();
        Integer other$planId = other.getPlanId();
        if (this$planId == null ? other$planId != null : !((Object)this$planId).equals(other$planId)) {
            return false;
        }
        Integer this$orgId = this.getOrgId();
        Integer other$orgId = other.getOrgId();
        if (this$orgId == null ? other$orgId != null : !((Object)this$orgId).equals(other$orgId)) {
            return false;
        }
        Integer this$examRoomId = this.getExamRoomId();
        Integer other$examRoomId = other.getExamRoomId();
        if (this$examRoomId == null ? other$examRoomId != null : !((Object)this$examRoomId).equals(other$examRoomId)) {
            return false;
        }
        String this$examRoomName = this.getExamRoomName();
        String other$examRoomName = other.getExamRoomName();
        if (this$examRoomName == null ? other$examRoomName != null : !this$examRoomName.equals(other$examRoomName)) {
            return false;
        }
        String this$taskId = this.getTaskId();
        String other$taskId = other.getTaskId();
        if (this$taskId == null ? other$taskId != null : !this$taskId.equals(other$taskId)) {
            return false;
        }
        String this$filePath = this.getFilePath();
        String other$filePath = other.getFilePath();
        return !(this$filePath == null ? other$filePath != null : !this$filePath.equals(other$filePath));
    }

    protected boolean canEqual(Object other) {
        return other instanceof OnlineUploadAnsDto;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $planId = this.getPlanId();
        result = result * 59 + ($planId == null ? 43 : ((Object)$planId).hashCode());
        Integer $orgId = this.getOrgId();
        result = result * 59 + ($orgId == null ? 43 : ((Object)$orgId).hashCode());
        Integer $examRoomId = this.getExamRoomId();
        result = result * 59 + ($examRoomId == null ? 43 : ((Object)$examRoomId).hashCode());
        String $examRoomName = this.getExamRoomName();
        result = result * 59 + ($examRoomName == null ? 43 : $examRoomName.hashCode());
        String $taskId = this.getTaskId();
        result = result * 59 + ($taskId == null ? 43 : $taskId.hashCode());
        String $filePath = this.getFilePath();
        result = result * 59 + ($filePath == null ? 43 : $filePath.hashCode());
        return result;
    }

    public String toString() {
        return "OnlineUploadAnsDto(planId=" + this.getPlanId() + ", orgId=" + this.getOrgId() + ", examRoomId=" + this.getExamRoomId() + ", examRoomName=" + this.getExamRoomName() + ", taskId=" + this.getTaskId() + ", filePath=" + this.getFilePath() + ")";
    }
}

