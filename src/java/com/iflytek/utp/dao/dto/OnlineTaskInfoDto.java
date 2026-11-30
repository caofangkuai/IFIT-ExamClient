/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.dto;

import java.util.Date;

public class OnlineTaskInfoDto {
    public String ExamRoomName;
    public String PlanId;
    public String TaskId;
    public String TaskName;
    public String TaskPassword;
    public String OrgID;
    public String OrgName;
    public int ExamineeCount;
    public Date TaskDate;
    public int MachineCount;
    public String DownloadUrl;
    public String Token;
    public String State;
    public String PlanName;
    public String TaskDescription;
    public String TaskCode;

    public String getExamRoomName() {
        return this.ExamRoomName;
    }

    public String getPlanId() {
        return this.PlanId;
    }

    public String getTaskId() {
        return this.TaskId;
    }

    public String getTaskName() {
        return this.TaskName;
    }

    public String getTaskPassword() {
        return this.TaskPassword;
    }

    public String getOrgID() {
        return this.OrgID;
    }

    public String getOrgName() {
        return this.OrgName;
    }

    public int getExamineeCount() {
        return this.ExamineeCount;
    }

    public Date getTaskDate() {
        return this.TaskDate;
    }

    public int getMachineCount() {
        return this.MachineCount;
    }

    public String getDownloadUrl() {
        return this.DownloadUrl;
    }

    public String getToken() {
        return this.Token;
    }

    public String getState() {
        return this.State;
    }

    public String getPlanName() {
        return this.PlanName;
    }

    public String getTaskDescription() {
        return this.TaskDescription;
    }

    public String getTaskCode() {
        return this.TaskCode;
    }

    public void setExamRoomName(String ExamRoomName) {
        this.ExamRoomName = ExamRoomName;
    }

    public void setPlanId(String PlanId) {
        this.PlanId = PlanId;
    }

    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    public void setTaskName(String TaskName) {
        this.TaskName = TaskName;
    }

    public void setTaskPassword(String TaskPassword) {
        this.TaskPassword = TaskPassword;
    }

    public void setOrgID(String OrgID) {
        this.OrgID = OrgID;
    }

    public void setOrgName(String OrgName) {
        this.OrgName = OrgName;
    }

    public void setExamineeCount(int ExamineeCount2) {
        this.ExamineeCount = ExamineeCount2;
    }

    public void setTaskDate(Date TaskDate) {
        this.TaskDate = TaskDate;
    }

    public void setMachineCount(int MachineCount) {
        this.MachineCount = MachineCount;
    }

    public void setDownloadUrl(String DownloadUrl) {
        this.DownloadUrl = DownloadUrl;
    }

    public void setToken(String Token) {
        this.Token = Token;
    }

    public void setState(String State2) {
        this.State = State2;
    }

    public void setPlanName(String PlanName) {
        this.PlanName = PlanName;
    }

    public void setTaskDescription(String TaskDescription) {
        this.TaskDescription = TaskDescription;
    }

    public void setTaskCode(String TaskCode) {
        this.TaskCode = TaskCode;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof OnlineTaskInfoDto)) {
            return false;
        }
        OnlineTaskInfoDto other = (OnlineTaskInfoDto)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$ExamRoomName = this.getExamRoomName();
        String other$ExamRoomName = other.getExamRoomName();
        if (this$ExamRoomName == null ? other$ExamRoomName != null : !this$ExamRoomName.equals(other$ExamRoomName)) {
            return false;
        }
        String this$PlanId = this.getPlanId();
        String other$PlanId = other.getPlanId();
        if (this$PlanId == null ? other$PlanId != null : !this$PlanId.equals(other$PlanId)) {
            return false;
        }
        String this$TaskId = this.getTaskId();
        String other$TaskId = other.getTaskId();
        if (this$TaskId == null ? other$TaskId != null : !this$TaskId.equals(other$TaskId)) {
            return false;
        }
        String this$TaskName = this.getTaskName();
        String other$TaskName = other.getTaskName();
        if (this$TaskName == null ? other$TaskName != null : !this$TaskName.equals(other$TaskName)) {
            return false;
        }
        String this$TaskPassword = this.getTaskPassword();
        String other$TaskPassword = other.getTaskPassword();
        if (this$TaskPassword == null ? other$TaskPassword != null : !this$TaskPassword.equals(other$TaskPassword)) {
            return false;
        }
        String this$OrgID = this.getOrgID();
        String other$OrgID = other.getOrgID();
        if (this$OrgID == null ? other$OrgID != null : !this$OrgID.equals(other$OrgID)) {
            return false;
        }
        String this$OrgName = this.getOrgName();
        String other$OrgName = other.getOrgName();
        if (this$OrgName == null ? other$OrgName != null : !this$OrgName.equals(other$OrgName)) {
            return false;
        }
        if (this.getExamineeCount() != other.getExamineeCount()) {
            return false;
        }
        Date this$TaskDate = this.getTaskDate();
        Date other$TaskDate = other.getTaskDate();
        if (this$TaskDate == null ? other$TaskDate != null : !((Object)this$TaskDate).equals(other$TaskDate)) {
            return false;
        }
        if (this.getMachineCount() != other.getMachineCount()) {
            return false;
        }
        String this$DownloadUrl = this.getDownloadUrl();
        String other$DownloadUrl = other.getDownloadUrl();
        if (this$DownloadUrl == null ? other$DownloadUrl != null : !this$DownloadUrl.equals(other$DownloadUrl)) {
            return false;
        }
        String this$Token = this.getToken();
        String other$Token = other.getToken();
        if (this$Token == null ? other$Token != null : !this$Token.equals(other$Token)) {
            return false;
        }
        String this$State = this.getState();
        String other$State = other.getState();
        if (this$State == null ? other$State != null : !this$State.equals(other$State)) {
            return false;
        }
        String this$PlanName = this.getPlanName();
        String other$PlanName = other.getPlanName();
        if (this$PlanName == null ? other$PlanName != null : !this$PlanName.equals(other$PlanName)) {
            return false;
        }
        String this$TaskDescription = this.getTaskDescription();
        String other$TaskDescription = other.getTaskDescription();
        if (this$TaskDescription == null ? other$TaskDescription != null : !this$TaskDescription.equals(other$TaskDescription)) {
            return false;
        }
        String this$TaskCode = this.getTaskCode();
        String other$TaskCode = other.getTaskCode();
        return !(this$TaskCode == null ? other$TaskCode != null : !this$TaskCode.equals(other$TaskCode));
    }

    protected boolean canEqual(Object other) {
        return other instanceof OnlineTaskInfoDto;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $ExamRoomName = this.getExamRoomName();
        result = result * 59 + ($ExamRoomName == null ? 43 : $ExamRoomName.hashCode());
        String $PlanId = this.getPlanId();
        result = result * 59 + ($PlanId == null ? 43 : $PlanId.hashCode());
        String $TaskId = this.getTaskId();
        result = result * 59 + ($TaskId == null ? 43 : $TaskId.hashCode());
        String $TaskName = this.getTaskName();
        result = result * 59 + ($TaskName == null ? 43 : $TaskName.hashCode());
        String $TaskPassword = this.getTaskPassword();
        result = result * 59 + ($TaskPassword == null ? 43 : $TaskPassword.hashCode());
        String $OrgID = this.getOrgID();
        result = result * 59 + ($OrgID == null ? 43 : $OrgID.hashCode());
        String $OrgName = this.getOrgName();
        result = result * 59 + ($OrgName == null ? 43 : $OrgName.hashCode());
        result = result * 59 + this.getExamineeCount();
        Date $TaskDate = this.getTaskDate();
        result = result * 59 + ($TaskDate == null ? 43 : ((Object)$TaskDate).hashCode());
        result = result * 59 + this.getMachineCount();
        String $DownloadUrl = this.getDownloadUrl();
        result = result * 59 + ($DownloadUrl == null ? 43 : $DownloadUrl.hashCode());
        String $Token = this.getToken();
        result = result * 59 + ($Token == null ? 43 : $Token.hashCode());
        String $State = this.getState();
        result = result * 59 + ($State == null ? 43 : $State.hashCode());
        String $PlanName = this.getPlanName();
        result = result * 59 + ($PlanName == null ? 43 : $PlanName.hashCode());
        String $TaskDescription = this.getTaskDescription();
        result = result * 59 + ($TaskDescription == null ? 43 : $TaskDescription.hashCode());
        String $TaskCode = this.getTaskCode();
        result = result * 59 + ($TaskCode == null ? 43 : $TaskCode.hashCode());
        return result;
    }

    public String toString() {
        return "OnlineTaskInfoDto(ExamRoomName=" + this.getExamRoomName() + ", PlanId=" + this.getPlanId() + ", TaskId=" + this.getTaskId() + ", TaskName=" + this.getTaskName() + ", TaskPassword=" + this.getTaskPassword() + ", OrgID=" + this.getOrgID() + ", OrgName=" + this.getOrgName() + ", ExamineeCount=" + this.getExamineeCount() + ", TaskDate=" + this.getTaskDate() + ", MachineCount=" + this.getMachineCount() + ", DownloadUrl=" + this.getDownloadUrl() + ", Token=" + this.getToken() + ", State=" + this.getState() + ", PlanName=" + this.getPlanName() + ", TaskDescription=" + this.getTaskDescription() + ", TaskCode=" + this.getTaskCode() + ")";
    }
}

