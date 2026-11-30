/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown=true)
public class MkTaskDetail {
    public String clientMac;
    public String rootId;
    public List<String> paperList;
    public Boolean startTimeLimit;
    public String taskState;
    public Boolean examEnd;
    public int sourcePlanType;
    public String paperTemplateCode;
    public String endTime;
    public String taskName;
    public String taskId;
    public String createTime;
    public int totalStuCount;
    public List<String> classList;
    public List<String> monitorTeachers;
    public int taskType;
    public String startTime;
    public String taskTypeDesc;
    public String gradeCode;
    public String phaseCode;
    public String usageType;
    public String paperMode;

    public String getClientMac() {
        return this.clientMac;
    }

    public String getRootId() {
        return this.rootId;
    }

    public List<String> getPaperList() {
        return this.paperList;
    }

    public Boolean getStartTimeLimit() {
        return this.startTimeLimit;
    }

    public String getTaskState() {
        return this.taskState;
    }

    public Boolean getExamEnd() {
        return this.examEnd;
    }

    public int getSourcePlanType() {
        return this.sourcePlanType;
    }

    public String getPaperTemplateCode() {
        return this.paperTemplateCode;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public String getTaskName() {
        return this.taskName;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public int getTotalStuCount() {
        return this.totalStuCount;
    }

    public List<String> getClassList() {
        return this.classList;
    }

    public List<String> getMonitorTeachers() {
        return this.monitorTeachers;
    }

    public int getTaskType() {
        return this.taskType;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public String getTaskTypeDesc() {
        return this.taskTypeDesc;
    }

    public String getGradeCode() {
        return this.gradeCode;
    }

    public String getPhaseCode() {
        return this.phaseCode;
    }

    public String getUsageType() {
        return this.usageType;
    }

    public String getPaperMode() {
        return this.paperMode;
    }

    public void setClientMac(String clientMac) {
        this.clientMac = clientMac;
    }

    public void setRootId(String rootId) {
        this.rootId = rootId;
    }

    public void setPaperList(List<String> paperList) {
        this.paperList = paperList;
    }

    public void setStartTimeLimit(Boolean startTimeLimit) {
        this.startTimeLimit = startTimeLimit;
    }

    public void setTaskState(String taskState) {
        this.taskState = taskState;
    }

    public void setExamEnd(Boolean examEnd) {
        this.examEnd = examEnd;
    }

    public void setSourcePlanType(int sourcePlanType) {
        this.sourcePlanType = sourcePlanType;
    }

    public void setPaperTemplateCode(String paperTemplateCode) {
        this.paperTemplateCode = paperTemplateCode;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public void setTotalStuCount(int totalStuCount) {
        this.totalStuCount = totalStuCount;
    }

    public void setClassList(List<String> classList) {
        this.classList = classList;
    }

    public void setMonitorTeachers(List<String> monitorTeachers) {
        this.monitorTeachers = monitorTeachers;
    }

    public void setTaskType(int taskType) {
        this.taskType = taskType;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public void setTaskTypeDesc(String taskTypeDesc) {
        this.taskTypeDesc = taskTypeDesc;
    }

    public void setGradeCode(String gradeCode) {
        this.gradeCode = gradeCode;
    }

    public void setPhaseCode(String phaseCode) {
        this.phaseCode = phaseCode;
    }

    public void setUsageType(String usageType) {
        this.usageType = usageType;
    }

    public void setPaperMode(String paperMode2) {
        this.paperMode = paperMode2;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MkTaskDetail)) {
            return false;
        }
        MkTaskDetail other = (MkTaskDetail)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$clientMac = this.getClientMac();
        String other$clientMac = other.getClientMac();
        if (this$clientMac == null ? other$clientMac != null : !this$clientMac.equals(other$clientMac)) {
            return false;
        }
        String this$rootId = this.getRootId();
        String other$rootId = other.getRootId();
        if (this$rootId == null ? other$rootId != null : !this$rootId.equals(other$rootId)) {
            return false;
        }
        List<String> this$paperList = this.getPaperList();
        List<String> other$paperList = other.getPaperList();
        if (this$paperList == null ? other$paperList != null : !((Object)this$paperList).equals(other$paperList)) {
            return false;
        }
        Boolean this$startTimeLimit = this.getStartTimeLimit();
        Boolean other$startTimeLimit = other.getStartTimeLimit();
        if (this$startTimeLimit == null ? other$startTimeLimit != null : !((Object)this$startTimeLimit).equals(other$startTimeLimit)) {
            return false;
        }
        String this$taskState = this.getTaskState();
        String other$taskState = other.getTaskState();
        if (this$taskState == null ? other$taskState != null : !this$taskState.equals(other$taskState)) {
            return false;
        }
        Boolean this$examEnd = this.getExamEnd();
        Boolean other$examEnd = other.getExamEnd();
        if (this$examEnd == null ? other$examEnd != null : !((Object)this$examEnd).equals(other$examEnd)) {
            return false;
        }
        if (this.getSourcePlanType() != other.getSourcePlanType()) {
            return false;
        }
        String this$paperTemplateCode = this.getPaperTemplateCode();
        String other$paperTemplateCode = other.getPaperTemplateCode();
        if (this$paperTemplateCode == null ? other$paperTemplateCode != null : !this$paperTemplateCode.equals(other$paperTemplateCode)) {
            return false;
        }
        String this$endTime = this.getEndTime();
        String other$endTime = other.getEndTime();
        if (this$endTime == null ? other$endTime != null : !this$endTime.equals(other$endTime)) {
            return false;
        }
        String this$taskName = this.getTaskName();
        String other$taskName = other.getTaskName();
        if (this$taskName == null ? other$taskName != null : !this$taskName.equals(other$taskName)) {
            return false;
        }
        String this$taskId = this.getTaskId();
        String other$taskId = other.getTaskId();
        if (this$taskId == null ? other$taskId != null : !this$taskId.equals(other$taskId)) {
            return false;
        }
        String this$createTime = this.getCreateTime();
        String other$createTime = other.getCreateTime();
        if (this$createTime == null ? other$createTime != null : !this$createTime.equals(other$createTime)) {
            return false;
        }
        if (this.getTotalStuCount() != other.getTotalStuCount()) {
            return false;
        }
        List<String> this$classList = this.getClassList();
        List<String> other$classList = other.getClassList();
        if (this$classList == null ? other$classList != null : !((Object)this$classList).equals(other$classList)) {
            return false;
        }
        List<String> this$monitorTeachers = this.getMonitorTeachers();
        List<String> other$monitorTeachers = other.getMonitorTeachers();
        if (this$monitorTeachers == null ? other$monitorTeachers != null : !((Object)this$monitorTeachers).equals(other$monitorTeachers)) {
            return false;
        }
        if (this.getTaskType() != other.getTaskType()) {
            return false;
        }
        String this$startTime = this.getStartTime();
        String other$startTime = other.getStartTime();
        if (this$startTime == null ? other$startTime != null : !this$startTime.equals(other$startTime)) {
            return false;
        }
        String this$taskTypeDesc = this.getTaskTypeDesc();
        String other$taskTypeDesc = other.getTaskTypeDesc();
        if (this$taskTypeDesc == null ? other$taskTypeDesc != null : !this$taskTypeDesc.equals(other$taskTypeDesc)) {
            return false;
        }
        String this$gradeCode = this.getGradeCode();
        String other$gradeCode = other.getGradeCode();
        if (this$gradeCode == null ? other$gradeCode != null : !this$gradeCode.equals(other$gradeCode)) {
            return false;
        }
        String this$phaseCode = this.getPhaseCode();
        String other$phaseCode = other.getPhaseCode();
        if (this$phaseCode == null ? other$phaseCode != null : !this$phaseCode.equals(other$phaseCode)) {
            return false;
        }
        String this$usageType = this.getUsageType();
        String other$usageType = other.getUsageType();
        if (this$usageType == null ? other$usageType != null : !this$usageType.equals(other$usageType)) {
            return false;
        }
        String this$paperMode = this.getPaperMode();
        String other$paperMode = other.getPaperMode();
        return !(this$paperMode == null ? other$paperMode != null : !this$paperMode.equals(other$paperMode));
    }

    protected boolean canEqual(Object other) {
        return other instanceof MkTaskDetail;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $clientMac = this.getClientMac();
        result = result * 59 + ($clientMac == null ? 43 : $clientMac.hashCode());
        String $rootId = this.getRootId();
        result = result * 59 + ($rootId == null ? 43 : $rootId.hashCode());
        List<String> $paperList = this.getPaperList();
        result = result * 59 + ($paperList == null ? 43 : ((Object)$paperList).hashCode());
        Boolean $startTimeLimit = this.getStartTimeLimit();
        result = result * 59 + ($startTimeLimit == null ? 43 : ((Object)$startTimeLimit).hashCode());
        String $taskState = this.getTaskState();
        result = result * 59 + ($taskState == null ? 43 : $taskState.hashCode());
        Boolean $examEnd = this.getExamEnd();
        result = result * 59 + ($examEnd == null ? 43 : ((Object)$examEnd).hashCode());
        result = result * 59 + this.getSourcePlanType();
        String $paperTemplateCode = this.getPaperTemplateCode();
        result = result * 59 + ($paperTemplateCode == null ? 43 : $paperTemplateCode.hashCode());
        String $endTime = this.getEndTime();
        result = result * 59 + ($endTime == null ? 43 : $endTime.hashCode());
        String $taskName = this.getTaskName();
        result = result * 59 + ($taskName == null ? 43 : $taskName.hashCode());
        String $taskId = this.getTaskId();
        result = result * 59 + ($taskId == null ? 43 : $taskId.hashCode());
        String $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : $createTime.hashCode());
        result = result * 59 + this.getTotalStuCount();
        List<String> $classList = this.getClassList();
        result = result * 59 + ($classList == null ? 43 : ((Object)$classList).hashCode());
        List<String> $monitorTeachers = this.getMonitorTeachers();
        result = result * 59 + ($monitorTeachers == null ? 43 : ((Object)$monitorTeachers).hashCode());
        result = result * 59 + this.getTaskType();
        String $startTime = this.getStartTime();
        result = result * 59 + ($startTime == null ? 43 : $startTime.hashCode());
        String $taskTypeDesc = this.getTaskTypeDesc();
        result = result * 59 + ($taskTypeDesc == null ? 43 : $taskTypeDesc.hashCode());
        String $gradeCode = this.getGradeCode();
        result = result * 59 + ($gradeCode == null ? 43 : $gradeCode.hashCode());
        String $phaseCode = this.getPhaseCode();
        result = result * 59 + ($phaseCode == null ? 43 : $phaseCode.hashCode());
        String $usageType = this.getUsageType();
        result = result * 59 + ($usageType == null ? 43 : $usageType.hashCode());
        String $paperMode = this.getPaperMode();
        result = result * 59 + ($paperMode == null ? 43 : $paperMode.hashCode());
        return result;
    }

    public String toString() {
        return "MkTaskDetail(clientMac=" + this.getClientMac() + ", rootId=" + this.getRootId() + ", paperList=" + this.getPaperList() + ", startTimeLimit=" + this.getStartTimeLimit() + ", taskState=" + this.getTaskState() + ", examEnd=" + this.getExamEnd() + ", sourcePlanType=" + this.getSourcePlanType() + ", paperTemplateCode=" + this.getPaperTemplateCode() + ", endTime=" + this.getEndTime() + ", taskName=" + this.getTaskName() + ", taskId=" + this.getTaskId() + ", createTime=" + this.getCreateTime() + ", totalStuCount=" + this.getTotalStuCount() + ", classList=" + this.getClassList() + ", monitorTeachers=" + this.getMonitorTeachers() + ", taskType=" + this.getTaskType() + ", startTime=" + this.getStartTime() + ", taskTypeDesc=" + this.getTaskTypeDesc() + ", gradeCode=" + this.getGradeCode() + ", phaseCode=" + this.getPhaseCode() + ", usageType=" + this.getUsageType() + ", paperMode=" + this.getPaperMode() + ")";
    }
}

