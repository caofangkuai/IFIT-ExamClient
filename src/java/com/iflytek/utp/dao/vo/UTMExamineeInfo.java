/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

public class UTMExamineeInfo {
    public String TaskCode;
    public String PlanId;
    public String ExamineeId;
    public String Name;
    public String PaperCode;
    public String ExamPath;
    public String School;
    public String ExamSchoolId;
    public String ExamSchool;
    public String ExamResult;
    public int Gender;
    public String CRCCode;
    public int ExamState;
    public int ResultFlag;
    public int UploadFlag;
    public int SpeechLevel;
    public String BatchCode;
    public int BatchNum;
    public String BatchName;
    public Integer SeatNumber;
    public String ExamDate;
    public int CheckResult;
    public String RoomId;
    public String RoomName;
    public int SceneRegistration;
    public int Checkable;
    public String CardId;

    public String getTaskCode() {
        return this.TaskCode;
    }

    public String getPlanId() {
        return this.PlanId;
    }

    public String getExamineeId() {
        return this.ExamineeId;
    }

    public String getName() {
        return this.Name;
    }

    public String getPaperCode() {
        return this.PaperCode;
    }

    public String getExamPath() {
        return this.ExamPath;
    }

    public String getSchool() {
        return this.School;
    }

    public String getExamSchoolId() {
        return this.ExamSchoolId;
    }

    public String getExamSchool() {
        return this.ExamSchool;
    }

    public String getExamResult() {
        return this.ExamResult;
    }

    public int getGender() {
        return this.Gender;
    }

    public String getCRCCode() {
        return this.CRCCode;
    }

    public int getExamState() {
        return this.ExamState;
    }

    public int getResultFlag() {
        return this.ResultFlag;
    }

    public int getUploadFlag() {
        return this.UploadFlag;
    }

    public int getSpeechLevel() {
        return this.SpeechLevel;
    }

    public String getBatchCode() {
        return this.BatchCode;
    }

    public int getBatchNum() {
        return this.BatchNum;
    }

    public String getBatchName() {
        return this.BatchName;
    }

    public Integer getSeatNumber() {
        return this.SeatNumber;
    }

    public String getExamDate() {
        return this.ExamDate;
    }

    public int getCheckResult() {
        return this.CheckResult;
    }

    public String getRoomId() {
        return this.RoomId;
    }

    public String getRoomName() {
        return this.RoomName;
    }

    public int getSceneRegistration() {
        return this.SceneRegistration;
    }

    public int getCheckable() {
        return this.Checkable;
    }

    public String getCardId() {
        return this.CardId;
    }

    public void setTaskCode(String TaskCode) {
        this.TaskCode = TaskCode;
    }

    public void setPlanId(String PlanId) {
        this.PlanId = PlanId;
    }

    public void setExamineeId(String ExamineeId) {
        this.ExamineeId = ExamineeId;
    }

    public void setName(String Name2) {
        this.Name = Name2;
    }

    public void setPaperCode(String PaperCode) {
        this.PaperCode = PaperCode;
    }

    public void setExamPath(String ExamPath) {
        this.ExamPath = ExamPath;
    }

    public void setSchool(String School) {
        this.School = School;
    }

    public void setExamSchoolId(String ExamSchoolId) {
        this.ExamSchoolId = ExamSchoolId;
    }

    public void setExamSchool(String ExamSchool) {
        this.ExamSchool = ExamSchool;
    }

    public void setExamResult(String ExamResult) {
        this.ExamResult = ExamResult;
    }

    public void setGender(int Gender) {
        this.Gender = Gender;
    }

    public void setCRCCode(String CRCCode) {
        this.CRCCode = CRCCode;
    }

    public void setExamState(int ExamState2) {
        this.ExamState = ExamState2;
    }

    public void setResultFlag(int ResultFlag2) {
        this.ResultFlag = ResultFlag2;
    }

    public void setUploadFlag(int UploadFlag2) {
        this.UploadFlag = UploadFlag2;
    }

    public void setSpeechLevel(int SpeechLevel) {
        this.SpeechLevel = SpeechLevel;
    }

    public void setBatchCode(String BatchCode) {
        this.BatchCode = BatchCode;
    }

    public void setBatchNum(int BatchNum) {
        this.BatchNum = BatchNum;
    }

    public void setBatchName(String BatchName) {
        this.BatchName = BatchName;
    }

    public void setSeatNumber(Integer SeatNumber) {
        this.SeatNumber = SeatNumber;
    }

    public void setExamDate(String ExamDate) {
        this.ExamDate = ExamDate;
    }

    public void setCheckResult(int CheckResult) {
        this.CheckResult = CheckResult;
    }

    public void setRoomId(String RoomId) {
        this.RoomId = RoomId;
    }

    public void setRoomName(String RoomName) {
        this.RoomName = RoomName;
    }

    public void setSceneRegistration(int SceneRegistration) {
        this.SceneRegistration = SceneRegistration;
    }

    public void setCheckable(int Checkable) {
        this.Checkable = Checkable;
    }

    public void setCardId(String CardId) {
        this.CardId = CardId;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof UTMExamineeInfo)) {
            return false;
        }
        UTMExamineeInfo other = (UTMExamineeInfo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$TaskCode = this.getTaskCode();
        String other$TaskCode = other.getTaskCode();
        if (this$TaskCode == null ? other$TaskCode != null : !this$TaskCode.equals(other$TaskCode)) {
            return false;
        }
        String this$PlanId = this.getPlanId();
        String other$PlanId = other.getPlanId();
        if (this$PlanId == null ? other$PlanId != null : !this$PlanId.equals(other$PlanId)) {
            return false;
        }
        String this$ExamineeId = this.getExamineeId();
        String other$ExamineeId = other.getExamineeId();
        if (this$ExamineeId == null ? other$ExamineeId != null : !this$ExamineeId.equals(other$ExamineeId)) {
            return false;
        }
        String this$Name = this.getName();
        String other$Name = other.getName();
        if (this$Name == null ? other$Name != null : !this$Name.equals(other$Name)) {
            return false;
        }
        String this$PaperCode = this.getPaperCode();
        String other$PaperCode = other.getPaperCode();
        if (this$PaperCode == null ? other$PaperCode != null : !this$PaperCode.equals(other$PaperCode)) {
            return false;
        }
        String this$ExamPath = this.getExamPath();
        String other$ExamPath = other.getExamPath();
        if (this$ExamPath == null ? other$ExamPath != null : !this$ExamPath.equals(other$ExamPath)) {
            return false;
        }
        String this$School = this.getSchool();
        String other$School = other.getSchool();
        if (this$School == null ? other$School != null : !this$School.equals(other$School)) {
            return false;
        }
        String this$ExamSchoolId = this.getExamSchoolId();
        String other$ExamSchoolId = other.getExamSchoolId();
        if (this$ExamSchoolId == null ? other$ExamSchoolId != null : !this$ExamSchoolId.equals(other$ExamSchoolId)) {
            return false;
        }
        String this$ExamSchool = this.getExamSchool();
        String other$ExamSchool = other.getExamSchool();
        if (this$ExamSchool == null ? other$ExamSchool != null : !this$ExamSchool.equals(other$ExamSchool)) {
            return false;
        }
        String this$ExamResult = this.getExamResult();
        String other$ExamResult = other.getExamResult();
        if (this$ExamResult == null ? other$ExamResult != null : !this$ExamResult.equals(other$ExamResult)) {
            return false;
        }
        if (this.getGender() != other.getGender()) {
            return false;
        }
        String this$CRCCode = this.getCRCCode();
        String other$CRCCode = other.getCRCCode();
        if (this$CRCCode == null ? other$CRCCode != null : !this$CRCCode.equals(other$CRCCode)) {
            return false;
        }
        if (this.getExamState() != other.getExamState()) {
            return false;
        }
        if (this.getResultFlag() != other.getResultFlag()) {
            return false;
        }
        if (this.getUploadFlag() != other.getUploadFlag()) {
            return false;
        }
        if (this.getSpeechLevel() != other.getSpeechLevel()) {
            return false;
        }
        String this$BatchCode = this.getBatchCode();
        String other$BatchCode = other.getBatchCode();
        if (this$BatchCode == null ? other$BatchCode != null : !this$BatchCode.equals(other$BatchCode)) {
            return false;
        }
        if (this.getBatchNum() != other.getBatchNum()) {
            return false;
        }
        String this$BatchName = this.getBatchName();
        String other$BatchName = other.getBatchName();
        if (this$BatchName == null ? other$BatchName != null : !this$BatchName.equals(other$BatchName)) {
            return false;
        }
        Integer this$SeatNumber = this.getSeatNumber();
        Integer other$SeatNumber = other.getSeatNumber();
        if (this$SeatNumber == null ? other$SeatNumber != null : !((Object)this$SeatNumber).equals(other$SeatNumber)) {
            return false;
        }
        String this$ExamDate = this.getExamDate();
        String other$ExamDate = other.getExamDate();
        if (this$ExamDate == null ? other$ExamDate != null : !this$ExamDate.equals(other$ExamDate)) {
            return false;
        }
        if (this.getCheckResult() != other.getCheckResult()) {
            return false;
        }
        String this$RoomId = this.getRoomId();
        String other$RoomId = other.getRoomId();
        if (this$RoomId == null ? other$RoomId != null : !this$RoomId.equals(other$RoomId)) {
            return false;
        }
        String this$RoomName = this.getRoomName();
        String other$RoomName = other.getRoomName();
        if (this$RoomName == null ? other$RoomName != null : !this$RoomName.equals(other$RoomName)) {
            return false;
        }
        if (this.getSceneRegistration() != other.getSceneRegistration()) {
            return false;
        }
        if (this.getCheckable() != other.getCheckable()) {
            return false;
        }
        String this$CardId = this.getCardId();
        String other$CardId = other.getCardId();
        return !(this$CardId == null ? other$CardId != null : !this$CardId.equals(other$CardId));
    }

    protected boolean canEqual(Object other) {
        return other instanceof UTMExamineeInfo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $TaskCode = this.getTaskCode();
        result = result * 59 + ($TaskCode == null ? 43 : $TaskCode.hashCode());
        String $PlanId = this.getPlanId();
        result = result * 59 + ($PlanId == null ? 43 : $PlanId.hashCode());
        String $ExamineeId = this.getExamineeId();
        result = result * 59 + ($ExamineeId == null ? 43 : $ExamineeId.hashCode());
        String $Name = this.getName();
        result = result * 59 + ($Name == null ? 43 : $Name.hashCode());
        String $PaperCode = this.getPaperCode();
        result = result * 59 + ($PaperCode == null ? 43 : $PaperCode.hashCode());
        String $ExamPath = this.getExamPath();
        result = result * 59 + ($ExamPath == null ? 43 : $ExamPath.hashCode());
        String $School = this.getSchool();
        result = result * 59 + ($School == null ? 43 : $School.hashCode());
        String $ExamSchoolId = this.getExamSchoolId();
        result = result * 59 + ($ExamSchoolId == null ? 43 : $ExamSchoolId.hashCode());
        String $ExamSchool = this.getExamSchool();
        result = result * 59 + ($ExamSchool == null ? 43 : $ExamSchool.hashCode());
        String $ExamResult = this.getExamResult();
        result = result * 59 + ($ExamResult == null ? 43 : $ExamResult.hashCode());
        result = result * 59 + this.getGender();
        String $CRCCode = this.getCRCCode();
        result = result * 59 + ($CRCCode == null ? 43 : $CRCCode.hashCode());
        result = result * 59 + this.getExamState();
        result = result * 59 + this.getResultFlag();
        result = result * 59 + this.getUploadFlag();
        result = result * 59 + this.getSpeechLevel();
        String $BatchCode = this.getBatchCode();
        result = result * 59 + ($BatchCode == null ? 43 : $BatchCode.hashCode());
        result = result * 59 + this.getBatchNum();
        String $BatchName = this.getBatchName();
        result = result * 59 + ($BatchName == null ? 43 : $BatchName.hashCode());
        Integer $SeatNumber = this.getSeatNumber();
        result = result * 59 + ($SeatNumber == null ? 43 : ((Object)$SeatNumber).hashCode());
        String $ExamDate = this.getExamDate();
        result = result * 59 + ($ExamDate == null ? 43 : $ExamDate.hashCode());
        result = result * 59 + this.getCheckResult();
        String $RoomId = this.getRoomId();
        result = result * 59 + ($RoomId == null ? 43 : $RoomId.hashCode());
        String $RoomName = this.getRoomName();
        result = result * 59 + ($RoomName == null ? 43 : $RoomName.hashCode());
        result = result * 59 + this.getSceneRegistration();
        result = result * 59 + this.getCheckable();
        String $CardId = this.getCardId();
        result = result * 59 + ($CardId == null ? 43 : $CardId.hashCode());
        return result;
    }

    public String toString() {
        return "UTMExamineeInfo(TaskCode=" + this.getTaskCode() + ", PlanId=" + this.getPlanId() + ", ExamineeId=" + this.getExamineeId() + ", Name=" + this.getName() + ", PaperCode=" + this.getPaperCode() + ", ExamPath=" + this.getExamPath() + ", School=" + this.getSchool() + ", ExamSchoolId=" + this.getExamSchoolId() + ", ExamSchool=" + this.getExamSchool() + ", ExamResult=" + this.getExamResult() + ", Gender=" + this.getGender() + ", CRCCode=" + this.getCRCCode() + ", ExamState=" + this.getExamState() + ", ResultFlag=" + this.getResultFlag() + ", UploadFlag=" + this.getUploadFlag() + ", SpeechLevel=" + this.getSpeechLevel() + ", BatchCode=" + this.getBatchCode() + ", BatchNum=" + this.getBatchNum() + ", BatchName=" + this.getBatchName() + ", SeatNumber=" + this.getSeatNumber() + ", ExamDate=" + this.getExamDate() + ", CheckResult=" + this.getCheckResult() + ", RoomId=" + this.getRoomId() + ", RoomName=" + this.getRoomName() + ", SceneRegistration=" + this.getSceneRegistration() + ", Checkable=" + this.getCheckable() + ", CardId=" + this.getCardId() + ")";
    }
}

