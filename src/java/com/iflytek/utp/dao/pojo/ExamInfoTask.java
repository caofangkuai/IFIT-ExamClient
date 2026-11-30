/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import java.io.Serializable;

public class ExamInfoTask
implements Serializable {
    private static final long serialVersionUID = -7122068897866522911L;
    private int id;
    private String planId;
    private String planName;
    private String taskId;
    private String taskName;
    private String password;
    private String beginDate;
    private String endDate;
    private String venueCode;
    private String venueName;
    private String examRoomName;
    private Integer examMachineCount;
    private Integer examineeCount;
    private Integer status;
    private Integer type;
    private Integer paperStatus;
    private String memo;
    private Integer originOnSiteCount;
    private String initialExamBatchName;
    private String teacherList;
    private String classList;
    private Integer paperNum;
    private String paperList;

    public int getId() {
        return this.id;
    }

    public String getPlanId() {
        return this.planId;
    }

    public String getPlanName() {
        return this.planName;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public String getTaskName() {
        return this.taskName;
    }

    public String getPassword() {
        return this.password;
    }

    public String getBeginDate() {
        return this.beginDate;
    }

    public String getEndDate() {
        return this.endDate;
    }

    public String getVenueCode() {
        return this.venueCode;
    }

    public String getVenueName() {
        return this.venueName;
    }

    public String getExamRoomName() {
        return this.examRoomName;
    }

    public Integer getExamMachineCount() {
        return this.examMachineCount;
    }

    public Integer getExamineeCount() {
        return this.examineeCount;
    }

    public Integer getStatus() {
        return this.status;
    }

    public Integer getType() {
        return this.type;
    }

    public Integer getPaperStatus() {
        return this.paperStatus;
    }

    public String getMemo() {
        return this.memo;
    }

    public Integer getOriginOnSiteCount() {
        return this.originOnSiteCount;
    }

    public String getInitialExamBatchName() {
        return this.initialExamBatchName;
    }

    public String getTeacherList() {
        return this.teacherList;
    }

    public String getClassList() {
        return this.classList;
    }

    public Integer getPaperNum() {
        return this.paperNum;
    }

    public String getPaperList() {
        return this.paperList;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setPlanId(String planId) {
        this.planId = planId;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setBeginDate(String beginDate) {
        this.beginDate = beginDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public void setVenueCode(String venueCode) {
        this.venueCode = venueCode;
    }

    public void setVenueName(String venueName) {
        this.venueName = venueName;
    }

    public void setExamRoomName(String examRoomName) {
        this.examRoomName = examRoomName;
    }

    public void setExamMachineCount(Integer examMachineCount) {
        this.examMachineCount = examMachineCount;
    }

    public void setExamineeCount(Integer examineeCount) {
        this.examineeCount = examineeCount;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public void setPaperStatus(Integer paperStatus) {
        this.paperStatus = paperStatus;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public void setOriginOnSiteCount(Integer originOnSiteCount) {
        this.originOnSiteCount = originOnSiteCount;
    }

    public void setInitialExamBatchName(String initialExamBatchName) {
        this.initialExamBatchName = initialExamBatchName;
    }

    public void setTeacherList(String teacherList) {
        this.teacherList = teacherList;
    }

    public void setClassList(String classList) {
        this.classList = classList;
    }

    public void setPaperNum(Integer paperNum) {
        this.paperNum = paperNum;
    }

    public void setPaperList(String paperList) {
        this.paperList = paperList;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ExamInfoTask)) {
            return false;
        }
        ExamInfoTask other = (ExamInfoTask)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getId() != other.getId()) {
            return false;
        }
        String this$planId = this.getPlanId();
        String other$planId = other.getPlanId();
        if (this$planId == null ? other$planId != null : !this$planId.equals(other$planId)) {
            return false;
        }
        String this$planName = this.getPlanName();
        String other$planName = other.getPlanName();
        if (this$planName == null ? other$planName != null : !this$planName.equals(other$planName)) {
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
        String this$password = this.getPassword();
        String other$password = other.getPassword();
        if (this$password == null ? other$password != null : !this$password.equals(other$password)) {
            return false;
        }
        String this$beginDate = this.getBeginDate();
        String other$beginDate = other.getBeginDate();
        if (this$beginDate == null ? other$beginDate != null : !this$beginDate.equals(other$beginDate)) {
            return false;
        }
        String this$endDate = this.getEndDate();
        String other$endDate = other.getEndDate();
        if (this$endDate == null ? other$endDate != null : !this$endDate.equals(other$endDate)) {
            return false;
        }
        String this$venueCode = this.getVenueCode();
        String other$venueCode = other.getVenueCode();
        if (this$venueCode == null ? other$venueCode != null : !this$venueCode.equals(other$venueCode)) {
            return false;
        }
        String this$venueName = this.getVenueName();
        String other$venueName = other.getVenueName();
        if (this$venueName == null ? other$venueName != null : !this$venueName.equals(other$venueName)) {
            return false;
        }
        String this$examRoomName = this.getExamRoomName();
        String other$examRoomName = other.getExamRoomName();
        if (this$examRoomName == null ? other$examRoomName != null : !this$examRoomName.equals(other$examRoomName)) {
            return false;
        }
        Integer this$examMachineCount = this.getExamMachineCount();
        Integer other$examMachineCount = other.getExamMachineCount();
        if (this$examMachineCount == null ? other$examMachineCount != null : !((Object)this$examMachineCount).equals(other$examMachineCount)) {
            return false;
        }
        Integer this$examineeCount = this.getExamineeCount();
        Integer other$examineeCount = other.getExamineeCount();
        if (this$examineeCount == null ? other$examineeCount != null : !((Object)this$examineeCount).equals(other$examineeCount)) {
            return false;
        }
        Integer this$status = this.getStatus();
        Integer other$status = other.getStatus();
        if (this$status == null ? other$status != null : !((Object)this$status).equals(other$status)) {
            return false;
        }
        Integer this$type = this.getType();
        Integer other$type = other.getType();
        if (this$type == null ? other$type != null : !((Object)this$type).equals(other$type)) {
            return false;
        }
        Integer this$paperStatus = this.getPaperStatus();
        Integer other$paperStatus = other.getPaperStatus();
        if (this$paperStatus == null ? other$paperStatus != null : !((Object)this$paperStatus).equals(other$paperStatus)) {
            return false;
        }
        String this$memo = this.getMemo();
        String other$memo = other.getMemo();
        if (this$memo == null ? other$memo != null : !this$memo.equals(other$memo)) {
            return false;
        }
        Integer this$originOnSiteCount = this.getOriginOnSiteCount();
        Integer other$originOnSiteCount = other.getOriginOnSiteCount();
        if (this$originOnSiteCount == null ? other$originOnSiteCount != null : !((Object)this$originOnSiteCount).equals(other$originOnSiteCount)) {
            return false;
        }
        String this$initialExamBatchName = this.getInitialExamBatchName();
        String other$initialExamBatchName = other.getInitialExamBatchName();
        if (this$initialExamBatchName == null ? other$initialExamBatchName != null : !this$initialExamBatchName.equals(other$initialExamBatchName)) {
            return false;
        }
        String this$teacherList = this.getTeacherList();
        String other$teacherList = other.getTeacherList();
        if (this$teacherList == null ? other$teacherList != null : !this$teacherList.equals(other$teacherList)) {
            return false;
        }
        String this$classList = this.getClassList();
        String other$classList = other.getClassList();
        if (this$classList == null ? other$classList != null : !this$classList.equals(other$classList)) {
            return false;
        }
        Integer this$paperNum = this.getPaperNum();
        Integer other$paperNum = other.getPaperNum();
        if (this$paperNum == null ? other$paperNum != null : !((Object)this$paperNum).equals(other$paperNum)) {
            return false;
        }
        String this$paperList = this.getPaperList();
        String other$paperList = other.getPaperList();
        return !(this$paperList == null ? other$paperList != null : !this$paperList.equals(other$paperList));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ExamInfoTask;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getId();
        String $planId = this.getPlanId();
        result = result * 59 + ($planId == null ? 43 : $planId.hashCode());
        String $planName = this.getPlanName();
        result = result * 59 + ($planName == null ? 43 : $planName.hashCode());
        String $taskId = this.getTaskId();
        result = result * 59 + ($taskId == null ? 43 : $taskId.hashCode());
        String $taskName = this.getTaskName();
        result = result * 59 + ($taskName == null ? 43 : $taskName.hashCode());
        String $password = this.getPassword();
        result = result * 59 + ($password == null ? 43 : $password.hashCode());
        String $beginDate = this.getBeginDate();
        result = result * 59 + ($beginDate == null ? 43 : $beginDate.hashCode());
        String $endDate = this.getEndDate();
        result = result * 59 + ($endDate == null ? 43 : $endDate.hashCode());
        String $venueCode = this.getVenueCode();
        result = result * 59 + ($venueCode == null ? 43 : $venueCode.hashCode());
        String $venueName = this.getVenueName();
        result = result * 59 + ($venueName == null ? 43 : $venueName.hashCode());
        String $examRoomName = this.getExamRoomName();
        result = result * 59 + ($examRoomName == null ? 43 : $examRoomName.hashCode());
        Integer $examMachineCount = this.getExamMachineCount();
        result = result * 59 + ($examMachineCount == null ? 43 : ((Object)$examMachineCount).hashCode());
        Integer $examineeCount = this.getExamineeCount();
        result = result * 59 + ($examineeCount == null ? 43 : ((Object)$examineeCount).hashCode());
        Integer $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : ((Object)$status).hashCode());
        Integer $type = this.getType();
        result = result * 59 + ($type == null ? 43 : ((Object)$type).hashCode());
        Integer $paperStatus = this.getPaperStatus();
        result = result * 59 + ($paperStatus == null ? 43 : ((Object)$paperStatus).hashCode());
        String $memo = this.getMemo();
        result = result * 59 + ($memo == null ? 43 : $memo.hashCode());
        Integer $originOnSiteCount = this.getOriginOnSiteCount();
        result = result * 59 + ($originOnSiteCount == null ? 43 : ((Object)$originOnSiteCount).hashCode());
        String $initialExamBatchName = this.getInitialExamBatchName();
        result = result * 59 + ($initialExamBatchName == null ? 43 : $initialExamBatchName.hashCode());
        String $teacherList = this.getTeacherList();
        result = result * 59 + ($teacherList == null ? 43 : $teacherList.hashCode());
        String $classList = this.getClassList();
        result = result * 59 + ($classList == null ? 43 : $classList.hashCode());
        Integer $paperNum = this.getPaperNum();
        result = result * 59 + ($paperNum == null ? 43 : ((Object)$paperNum).hashCode());
        String $paperList = this.getPaperList();
        result = result * 59 + ($paperList == null ? 43 : $paperList.hashCode());
        return result;
    }

    public String toString() {
        return "ExamInfoTask(id=" + this.getId() + ", planId=" + this.getPlanId() + ", planName=" + this.getPlanName() + ", taskId=" + this.getTaskId() + ", taskName=" + this.getTaskName() + ", password=" + this.getPassword() + ", beginDate=" + this.getBeginDate() + ", endDate=" + this.getEndDate() + ", venueCode=" + this.getVenueCode() + ", venueName=" + this.getVenueName() + ", examRoomName=" + this.getExamRoomName() + ", examMachineCount=" + this.getExamMachineCount() + ", examineeCount=" + this.getExamineeCount() + ", status=" + this.getStatus() + ", type=" + this.getType() + ", paperStatus=" + this.getPaperStatus() + ", memo=" + this.getMemo() + ", originOnSiteCount=" + this.getOriginOnSiteCount() + ", initialExamBatchName=" + this.getInitialExamBatchName() + ", teacherList=" + this.getTeacherList() + ", classList=" + this.getClassList() + ", paperNum=" + this.getPaperNum() + ", paperList=" + this.getPaperList() + ")";
    }
}

