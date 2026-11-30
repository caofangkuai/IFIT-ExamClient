/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import com.iflytek.utp.dao.pojo.ExamTaskPaperAuthDTO;
import java.util.List;

public class MkTaskInfo {
    public String taskId;
    public String taskName;
    public String taskState;
    public String clientMac;
    public String classNames;
    public String paperCount;
    public String totalStuCount;
    public String createTime;
    public String completeStuCount;
    public List<String> monitorTeachers;
    public String startTime;
    public String endTime;
    public boolean taskAuth;
    public List<String> classList;
    public boolean startTimeLimit;
    public String gradeCode;
    public String phaseCode;
    public String taskTypeDesc;
    public int taskType;
    public String paperTemplateCode;
    public int sourcePlanType;
    public List<String> paperList;
    public boolean localDefect;
    public String planId;
    public String planMockId;
    public String planCityId;
    public String planTownId;
    public String rootId;
    public String usageType;
    public String pinCodeIconPath;
    public String taskIconnPath;
    public boolean taskPaperAuthStatus;
    public Integer taskPaperAuthType;
    public List<ExamTaskPaperAuthDTO> taskPaperAuthInfo;

    public String getTaskId() {
        return this.taskId;
    }

    public String getTaskName() {
        return this.taskName;
    }

    public String getTaskState() {
        return this.taskState;
    }

    public String getClientMac() {
        return this.clientMac;
    }

    public String getClassNames() {
        return this.classNames;
    }

    public String getPaperCount() {
        return this.paperCount;
    }

    public String getTotalStuCount() {
        return this.totalStuCount;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public String getCompleteStuCount() {
        return this.completeStuCount;
    }

    public List<String> getMonitorTeachers() {
        return this.monitorTeachers;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public boolean isTaskAuth() {
        return this.taskAuth;
    }

    public List<String> getClassList() {
        return this.classList;
    }

    public boolean isStartTimeLimit() {
        return this.startTimeLimit;
    }

    public String getGradeCode() {
        return this.gradeCode;
    }

    public String getPhaseCode() {
        return this.phaseCode;
    }

    public String getTaskTypeDesc() {
        return this.taskTypeDesc;
    }

    public int getTaskType() {
        return this.taskType;
    }

    public String getPaperTemplateCode() {
        return this.paperTemplateCode;
    }

    public int getSourcePlanType() {
        return this.sourcePlanType;
    }

    public List<String> getPaperList() {
        return this.paperList;
    }

    public boolean isLocalDefect() {
        return this.localDefect;
    }

    public String getPlanId() {
        return this.planId;
    }

    public String getPlanMockId() {
        return this.planMockId;
    }

    public String getPlanCityId() {
        return this.planCityId;
    }

    public String getPlanTownId() {
        return this.planTownId;
    }

    public String getRootId() {
        return this.rootId;
    }

    public String getUsageType() {
        return this.usageType;
    }

    public String getPinCodeIconPath() {
        return this.pinCodeIconPath;
    }

    public String getTaskIconnPath() {
        return this.taskIconnPath;
    }

    public boolean isTaskPaperAuthStatus() {
        return this.taskPaperAuthStatus;
    }

    public Integer getTaskPaperAuthType() {
        return this.taskPaperAuthType;
    }

    public List<ExamTaskPaperAuthDTO> getTaskPaperAuthInfo() {
        return this.taskPaperAuthInfo;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public void setTaskState(String taskState) {
        this.taskState = taskState;
    }

    public void setClientMac(String clientMac) {
        this.clientMac = clientMac;
    }

    public void setClassNames(String classNames) {
        this.classNames = classNames;
    }

    public void setPaperCount(String paperCount) {
        this.paperCount = paperCount;
    }

    public void setTotalStuCount(String totalStuCount) {
        this.totalStuCount = totalStuCount;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public void setCompleteStuCount(String completeStuCount) {
        this.completeStuCount = completeStuCount;
    }

    public void setMonitorTeachers(List<String> monitorTeachers) {
        this.monitorTeachers = monitorTeachers;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public void setTaskAuth(boolean taskAuth) {
        this.taskAuth = taskAuth;
    }

    public void setClassList(List<String> classList) {
        this.classList = classList;
    }

    public void setStartTimeLimit(boolean startTimeLimit) {
        this.startTimeLimit = startTimeLimit;
    }

    public void setGradeCode(String gradeCode) {
        this.gradeCode = gradeCode;
    }

    public void setPhaseCode(String phaseCode) {
        this.phaseCode = phaseCode;
    }

    public void setTaskTypeDesc(String taskTypeDesc) {
        this.taskTypeDesc = taskTypeDesc;
    }

    public void setTaskType(int taskType) {
        this.taskType = taskType;
    }

    public void setPaperTemplateCode(String paperTemplateCode) {
        this.paperTemplateCode = paperTemplateCode;
    }

    public void setSourcePlanType(int sourcePlanType) {
        this.sourcePlanType = sourcePlanType;
    }

    public void setPaperList(List<String> paperList) {
        this.paperList = paperList;
    }

    public void setLocalDefect(boolean localDefect) {
        this.localDefect = localDefect;
    }

    public void setPlanId(String planId) {
        this.planId = planId;
    }

    public void setPlanMockId(String planMockId) {
        this.planMockId = planMockId;
    }

    public void setPlanCityId(String planCityId) {
        this.planCityId = planCityId;
    }

    public void setPlanTownId(String planTownId) {
        this.planTownId = planTownId;
    }

    public void setRootId(String rootId) {
        this.rootId = rootId;
    }

    public void setUsageType(String usageType) {
        this.usageType = usageType;
    }

    public void setPinCodeIconPath(String pinCodeIconPath) {
        this.pinCodeIconPath = pinCodeIconPath;
    }

    public void setTaskIconnPath(String taskIconnPath) {
        this.taskIconnPath = taskIconnPath;
    }

    public void setTaskPaperAuthStatus(boolean taskPaperAuthStatus) {
        this.taskPaperAuthStatus = taskPaperAuthStatus;
    }

    public void setTaskPaperAuthType(Integer taskPaperAuthType) {
        this.taskPaperAuthType = taskPaperAuthType;
    }

    public void setTaskPaperAuthInfo(List<ExamTaskPaperAuthDTO> taskPaperAuthInfo) {
        this.taskPaperAuthInfo = taskPaperAuthInfo;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MkTaskInfo)) {
            return false;
        }
        MkTaskInfo other = (MkTaskInfo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$taskId = this.getTaskId();
        String other$taskId = other.getTaskId();
        if (this$taskId == null ? other$taskId != null : !this$taskId.equals(other$taskId)) {
            return false;
        }
        String this$taskName = this.getTaskName();
        String other$taskName = other.getTaskName();
        if (this$taskName == null ? other$taskName != null : !this$taskName.equals(other$taskName)) {
            return false;
        }
        String this$taskState = this.getTaskState();
        String other$taskState = other.getTaskState();
        if (this$taskState == null ? other$taskState != null : !this$taskState.equals(other$taskState)) {
            return false;
        }
        String this$clientMac = this.getClientMac();
        String other$clientMac = other.getClientMac();
        if (this$clientMac == null ? other$clientMac != null : !this$clientMac.equals(other$clientMac)) {
            return false;
        }
        String this$classNames = this.getClassNames();
        String other$classNames = other.getClassNames();
        if (this$classNames == null ? other$classNames != null : !this$classNames.equals(other$classNames)) {
            return false;
        }
        String this$paperCount = this.getPaperCount();
        String other$paperCount = other.getPaperCount();
        if (this$paperCount == null ? other$paperCount != null : !this$paperCount.equals(other$paperCount)) {
            return false;
        }
        String this$totalStuCount = this.getTotalStuCount();
        String other$totalStuCount = other.getTotalStuCount();
        if (this$totalStuCount == null ? other$totalStuCount != null : !this$totalStuCount.equals(other$totalStuCount)) {
            return false;
        }
        String this$createTime = this.getCreateTime();
        String other$createTime = other.getCreateTime();
        if (this$createTime == null ? other$createTime != null : !this$createTime.equals(other$createTime)) {
            return false;
        }
        String this$completeStuCount = this.getCompleteStuCount();
        String other$completeStuCount = other.getCompleteStuCount();
        if (this$completeStuCount == null ? other$completeStuCount != null : !this$completeStuCount.equals(other$completeStuCount)) {
            return false;
        }
        List<String> this$monitorTeachers = this.getMonitorTeachers();
        List<String> other$monitorTeachers = other.getMonitorTeachers();
        if (this$monitorTeachers == null ? other$monitorTeachers != null : !((Object)this$monitorTeachers).equals(other$monitorTeachers)) {
            return false;
        }
        String this$startTime = this.getStartTime();
        String other$startTime = other.getStartTime();
        if (this$startTime == null ? other$startTime != null : !this$startTime.equals(other$startTime)) {
            return false;
        }
        String this$endTime = this.getEndTime();
        String other$endTime = other.getEndTime();
        if (this$endTime == null ? other$endTime != null : !this$endTime.equals(other$endTime)) {
            return false;
        }
        if (this.isTaskAuth() != other.isTaskAuth()) {
            return false;
        }
        List<String> this$classList = this.getClassList();
        List<String> other$classList = other.getClassList();
        if (this$classList == null ? other$classList != null : !((Object)this$classList).equals(other$classList)) {
            return false;
        }
        if (this.isStartTimeLimit() != other.isStartTimeLimit()) {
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
        String this$taskTypeDesc = this.getTaskTypeDesc();
        String other$taskTypeDesc = other.getTaskTypeDesc();
        if (this$taskTypeDesc == null ? other$taskTypeDesc != null : !this$taskTypeDesc.equals(other$taskTypeDesc)) {
            return false;
        }
        if (this.getTaskType() != other.getTaskType()) {
            return false;
        }
        String this$paperTemplateCode = this.getPaperTemplateCode();
        String other$paperTemplateCode = other.getPaperTemplateCode();
        if (this$paperTemplateCode == null ? other$paperTemplateCode != null : !this$paperTemplateCode.equals(other$paperTemplateCode)) {
            return false;
        }
        if (this.getSourcePlanType() != other.getSourcePlanType()) {
            return false;
        }
        List<String> this$paperList = this.getPaperList();
        List<String> other$paperList = other.getPaperList();
        if (this$paperList == null ? other$paperList != null : !((Object)this$paperList).equals(other$paperList)) {
            return false;
        }
        if (this.isLocalDefect() != other.isLocalDefect()) {
            return false;
        }
        String this$planId = this.getPlanId();
        String other$planId = other.getPlanId();
        if (this$planId == null ? other$planId != null : !this$planId.equals(other$planId)) {
            return false;
        }
        String this$planMockId = this.getPlanMockId();
        String other$planMockId = other.getPlanMockId();
        if (this$planMockId == null ? other$planMockId != null : !this$planMockId.equals(other$planMockId)) {
            return false;
        }
        String this$planCityId = this.getPlanCityId();
        String other$planCityId = other.getPlanCityId();
        if (this$planCityId == null ? other$planCityId != null : !this$planCityId.equals(other$planCityId)) {
            return false;
        }
        String this$planTownId = this.getPlanTownId();
        String other$planTownId = other.getPlanTownId();
        if (this$planTownId == null ? other$planTownId != null : !this$planTownId.equals(other$planTownId)) {
            return false;
        }
        String this$rootId = this.getRootId();
        String other$rootId = other.getRootId();
        if (this$rootId == null ? other$rootId != null : !this$rootId.equals(other$rootId)) {
            return false;
        }
        String this$usageType = this.getUsageType();
        String other$usageType = other.getUsageType();
        if (this$usageType == null ? other$usageType != null : !this$usageType.equals(other$usageType)) {
            return false;
        }
        String this$pinCodeIconPath = this.getPinCodeIconPath();
        String other$pinCodeIconPath = other.getPinCodeIconPath();
        if (this$pinCodeIconPath == null ? other$pinCodeIconPath != null : !this$pinCodeIconPath.equals(other$pinCodeIconPath)) {
            return false;
        }
        String this$taskIconnPath = this.getTaskIconnPath();
        String other$taskIconnPath = other.getTaskIconnPath();
        if (this$taskIconnPath == null ? other$taskIconnPath != null : !this$taskIconnPath.equals(other$taskIconnPath)) {
            return false;
        }
        if (this.isTaskPaperAuthStatus() != other.isTaskPaperAuthStatus()) {
            return false;
        }
        Integer this$taskPaperAuthType = this.getTaskPaperAuthType();
        Integer other$taskPaperAuthType = other.getTaskPaperAuthType();
        if (this$taskPaperAuthType == null ? other$taskPaperAuthType != null : !((Object)this$taskPaperAuthType).equals(other$taskPaperAuthType)) {
            return false;
        }
        List<ExamTaskPaperAuthDTO> this$taskPaperAuthInfo = this.getTaskPaperAuthInfo();
        List<ExamTaskPaperAuthDTO> other$taskPaperAuthInfo = other.getTaskPaperAuthInfo();
        return !(this$taskPaperAuthInfo == null ? other$taskPaperAuthInfo != null : !((Object)this$taskPaperAuthInfo).equals(other$taskPaperAuthInfo));
    }

    protected boolean canEqual(Object other) {
        return other instanceof MkTaskInfo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $taskId = this.getTaskId();
        result = result * 59 + ($taskId == null ? 43 : $taskId.hashCode());
        String $taskName = this.getTaskName();
        result = result * 59 + ($taskName == null ? 43 : $taskName.hashCode());
        String $taskState = this.getTaskState();
        result = result * 59 + ($taskState == null ? 43 : $taskState.hashCode());
        String $clientMac = this.getClientMac();
        result = result * 59 + ($clientMac == null ? 43 : $clientMac.hashCode());
        String $classNames = this.getClassNames();
        result = result * 59 + ($classNames == null ? 43 : $classNames.hashCode());
        String $paperCount = this.getPaperCount();
        result = result * 59 + ($paperCount == null ? 43 : $paperCount.hashCode());
        String $totalStuCount = this.getTotalStuCount();
        result = result * 59 + ($totalStuCount == null ? 43 : $totalStuCount.hashCode());
        String $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : $createTime.hashCode());
        String $completeStuCount = this.getCompleteStuCount();
        result = result * 59 + ($completeStuCount == null ? 43 : $completeStuCount.hashCode());
        List<String> $monitorTeachers = this.getMonitorTeachers();
        result = result * 59 + ($monitorTeachers == null ? 43 : ((Object)$monitorTeachers).hashCode());
        String $startTime = this.getStartTime();
        result = result * 59 + ($startTime == null ? 43 : $startTime.hashCode());
        String $endTime = this.getEndTime();
        result = result * 59 + ($endTime == null ? 43 : $endTime.hashCode());
        result = result * 59 + (this.isTaskAuth() ? 79 : 97);
        List<String> $classList = this.getClassList();
        result = result * 59 + ($classList == null ? 43 : ((Object)$classList).hashCode());
        result = result * 59 + (this.isStartTimeLimit() ? 79 : 97);
        String $gradeCode = this.getGradeCode();
        result = result * 59 + ($gradeCode == null ? 43 : $gradeCode.hashCode());
        String $phaseCode = this.getPhaseCode();
        result = result * 59 + ($phaseCode == null ? 43 : $phaseCode.hashCode());
        String $taskTypeDesc = this.getTaskTypeDesc();
        result = result * 59 + ($taskTypeDesc == null ? 43 : $taskTypeDesc.hashCode());
        result = result * 59 + this.getTaskType();
        String $paperTemplateCode = this.getPaperTemplateCode();
        result = result * 59 + ($paperTemplateCode == null ? 43 : $paperTemplateCode.hashCode());
        result = result * 59 + this.getSourcePlanType();
        List<String> $paperList = this.getPaperList();
        result = result * 59 + ($paperList == null ? 43 : ((Object)$paperList).hashCode());
        result = result * 59 + (this.isLocalDefect() ? 79 : 97);
        String $planId = this.getPlanId();
        result = result * 59 + ($planId == null ? 43 : $planId.hashCode());
        String $planMockId = this.getPlanMockId();
        result = result * 59 + ($planMockId == null ? 43 : $planMockId.hashCode());
        String $planCityId = this.getPlanCityId();
        result = result * 59 + ($planCityId == null ? 43 : $planCityId.hashCode());
        String $planTownId = this.getPlanTownId();
        result = result * 59 + ($planTownId == null ? 43 : $planTownId.hashCode());
        String $rootId = this.getRootId();
        result = result * 59 + ($rootId == null ? 43 : $rootId.hashCode());
        String $usageType = this.getUsageType();
        result = result * 59 + ($usageType == null ? 43 : $usageType.hashCode());
        String $pinCodeIconPath = this.getPinCodeIconPath();
        result = result * 59 + ($pinCodeIconPath == null ? 43 : $pinCodeIconPath.hashCode());
        String $taskIconnPath = this.getTaskIconnPath();
        result = result * 59 + ($taskIconnPath == null ? 43 : $taskIconnPath.hashCode());
        result = result * 59 + (this.isTaskPaperAuthStatus() ? 79 : 97);
        Integer $taskPaperAuthType = this.getTaskPaperAuthType();
        result = result * 59 + ($taskPaperAuthType == null ? 43 : ((Object)$taskPaperAuthType).hashCode());
        List<ExamTaskPaperAuthDTO> $taskPaperAuthInfo = this.getTaskPaperAuthInfo();
        result = result * 59 + ($taskPaperAuthInfo == null ? 43 : ((Object)$taskPaperAuthInfo).hashCode());
        return result;
    }

    public String toString() {
        return "MkTaskInfo(taskId=" + this.getTaskId() + ", taskName=" + this.getTaskName() + ", taskState=" + this.getTaskState() + ", clientMac=" + this.getClientMac() + ", classNames=" + this.getClassNames() + ", paperCount=" + this.getPaperCount() + ", totalStuCount=" + this.getTotalStuCount() + ", createTime=" + this.getCreateTime() + ", completeStuCount=" + this.getCompleteStuCount() + ", monitorTeachers=" + this.getMonitorTeachers() + ", startTime=" + this.getStartTime() + ", endTime=" + this.getEndTime() + ", taskAuth=" + this.isTaskAuth() + ", classList=" + this.getClassList() + ", startTimeLimit=" + this.isStartTimeLimit() + ", gradeCode=" + this.getGradeCode() + ", phaseCode=" + this.getPhaseCode() + ", taskTypeDesc=" + this.getTaskTypeDesc() + ", taskType=" + this.getTaskType() + ", paperTemplateCode=" + this.getPaperTemplateCode() + ", sourcePlanType=" + this.getSourcePlanType() + ", paperList=" + this.getPaperList() + ", localDefect=" + this.isLocalDefect() + ", planId=" + this.getPlanId() + ", planMockId=" + this.getPlanMockId() + ", planCityId=" + this.getPlanCityId() + ", planTownId=" + this.getPlanTownId() + ", rootId=" + this.getRootId() + ", usageType=" + this.getUsageType() + ", pinCodeIconPath=" + this.getPinCodeIconPath() + ", taskIconnPath=" + this.getTaskIconnPath() + ", taskPaperAuthStatus=" + this.isTaskPaperAuthStatus() + ", taskPaperAuthType=" + this.getTaskPaperAuthType() + ", taskPaperAuthInfo=" + this.getTaskPaperAuthInfo() + ")";
    }
}

