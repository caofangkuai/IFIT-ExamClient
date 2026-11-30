/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.dto;

import java.io.Serializable;
import java.util.Date;

public class UtmPlanTaskDto
implements Serializable {
    private static final long serialVersionUID = -7393060049586927148L;
    private Integer id;
    private Integer planId;
    private String planName;
    private Integer orgId;
    private String orgCode;
    private String orgName;
    private Integer examRoomId;
    private String examRoomName;
    private String taskCode;
    private String taskName;
    private Integer downloadStatus;
    private Date downloadTime;
    private Integer taskStatus;
    private String taskUploadUrl;
    private Integer answerUploadStatus;
    private String areaCode;
    private Integer checkResult;
    private String cityCode;
    private Integer isAbleDongleWrite;
    private Integer isWroteDongle;
    private Integer paperDownloadStatus;
    private Date planStartDate;
    private String taskMd5;
    private Date taskPackageCreateTime;
    private Integer taskPackageStatus;

    public Integer getId() {
        return this.id;
    }

    public Integer getPlanId() {
        return this.planId;
    }

    public String getPlanName() {
        return this.planName;
    }

    public Integer getOrgId() {
        return this.orgId;
    }

    public String getOrgCode() {
        return this.orgCode;
    }

    public String getOrgName() {
        return this.orgName;
    }

    public Integer getExamRoomId() {
        return this.examRoomId;
    }

    public String getExamRoomName() {
        return this.examRoomName;
    }

    public String getTaskCode() {
        return this.taskCode;
    }

    public String getTaskName() {
        return this.taskName;
    }

    public Integer getDownloadStatus() {
        return this.downloadStatus;
    }

    public Date getDownloadTime() {
        return this.downloadTime;
    }

    public Integer getTaskStatus() {
        return this.taskStatus;
    }

    public String getTaskUploadUrl() {
        return this.taskUploadUrl;
    }

    public Integer getAnswerUploadStatus() {
        return this.answerUploadStatus;
    }

    public String getAreaCode() {
        return this.areaCode;
    }

    public Integer getCheckResult() {
        return this.checkResult;
    }

    public String getCityCode() {
        return this.cityCode;
    }

    public Integer getIsAbleDongleWrite() {
        return this.isAbleDongleWrite;
    }

    public Integer getIsWroteDongle() {
        return this.isWroteDongle;
    }

    public Integer getPaperDownloadStatus() {
        return this.paperDownloadStatus;
    }

    public Date getPlanStartDate() {
        return this.planStartDate;
    }

    public String getTaskMd5() {
        return this.taskMd5;
    }

    public Date getTaskPackageCreateTime() {
        return this.taskPackageCreateTime;
    }

    public Integer getTaskPackageStatus() {
        return this.taskPackageStatus;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setPlanId(Integer planId) {
        this.planId = planId;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public void setOrgId(Integer orgId) {
        this.orgId = orgId;
    }

    public void setOrgCode(String orgCode) {
        this.orgCode = orgCode;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public void setExamRoomId(Integer examRoomId) {
        this.examRoomId = examRoomId;
    }

    public void setExamRoomName(String examRoomName) {
        this.examRoomName = examRoomName;
    }

    public void setTaskCode(String taskCode) {
        this.taskCode = taskCode;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public void setDownloadStatus(Integer downloadStatus) {
        this.downloadStatus = downloadStatus;
    }

    public void setDownloadTime(Date downloadTime) {
        this.downloadTime = downloadTime;
    }

    public void setTaskStatus(Integer taskStatus) {
        this.taskStatus = taskStatus;
    }

    public void setTaskUploadUrl(String taskUploadUrl) {
        this.taskUploadUrl = taskUploadUrl;
    }

    public void setAnswerUploadStatus(Integer answerUploadStatus) {
        this.answerUploadStatus = answerUploadStatus;
    }

    public void setAreaCode(String areaCode) {
        this.areaCode = areaCode;
    }

    public void setCheckResult(Integer checkResult) {
        this.checkResult = checkResult;
    }

    public void setCityCode(String cityCode) {
        this.cityCode = cityCode;
    }

    public void setIsAbleDongleWrite(Integer isAbleDongleWrite) {
        this.isAbleDongleWrite = isAbleDongleWrite;
    }

    public void setIsWroteDongle(Integer isWroteDongle) {
        this.isWroteDongle = isWroteDongle;
    }

    public void setPaperDownloadStatus(Integer paperDownloadStatus) {
        this.paperDownloadStatus = paperDownloadStatus;
    }

    public void setPlanStartDate(Date planStartDate) {
        this.planStartDate = planStartDate;
    }

    public void setTaskMd5(String taskMd5) {
        this.taskMd5 = taskMd5;
    }

    public void setTaskPackageCreateTime(Date taskPackageCreateTime) {
        this.taskPackageCreateTime = taskPackageCreateTime;
    }

    public void setTaskPackageStatus(Integer taskPackageStatus) {
        this.taskPackageStatus = taskPackageStatus;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof UtmPlanTaskDto)) {
            return false;
        }
        UtmPlanTaskDto other = (UtmPlanTaskDto)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$id = this.getId();
        Integer other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Integer this$planId = this.getPlanId();
        Integer other$planId = other.getPlanId();
        if (this$planId == null ? other$planId != null : !((Object)this$planId).equals(other$planId)) {
            return false;
        }
        String this$planName = this.getPlanName();
        String other$planName = other.getPlanName();
        if (this$planName == null ? other$planName != null : !this$planName.equals(other$planName)) {
            return false;
        }
        Integer this$orgId = this.getOrgId();
        Integer other$orgId = other.getOrgId();
        if (this$orgId == null ? other$orgId != null : !((Object)this$orgId).equals(other$orgId)) {
            return false;
        }
        String this$orgCode = this.getOrgCode();
        String other$orgCode = other.getOrgCode();
        if (this$orgCode == null ? other$orgCode != null : !this$orgCode.equals(other$orgCode)) {
            return false;
        }
        String this$orgName = this.getOrgName();
        String other$orgName = other.getOrgName();
        if (this$orgName == null ? other$orgName != null : !this$orgName.equals(other$orgName)) {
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
        String this$taskCode = this.getTaskCode();
        String other$taskCode = other.getTaskCode();
        if (this$taskCode == null ? other$taskCode != null : !this$taskCode.equals(other$taskCode)) {
            return false;
        }
        String this$taskName = this.getTaskName();
        String other$taskName = other.getTaskName();
        if (this$taskName == null ? other$taskName != null : !this$taskName.equals(other$taskName)) {
            return false;
        }
        Integer this$downloadStatus = this.getDownloadStatus();
        Integer other$downloadStatus = other.getDownloadStatus();
        if (this$downloadStatus == null ? other$downloadStatus != null : !((Object)this$downloadStatus).equals(other$downloadStatus)) {
            return false;
        }
        Date this$downloadTime = this.getDownloadTime();
        Date other$downloadTime = other.getDownloadTime();
        if (this$downloadTime == null ? other$downloadTime != null : !((Object)this$downloadTime).equals(other$downloadTime)) {
            return false;
        }
        Integer this$taskStatus = this.getTaskStatus();
        Integer other$taskStatus = other.getTaskStatus();
        if (this$taskStatus == null ? other$taskStatus != null : !((Object)this$taskStatus).equals(other$taskStatus)) {
            return false;
        }
        String this$taskUploadUrl = this.getTaskUploadUrl();
        String other$taskUploadUrl = other.getTaskUploadUrl();
        if (this$taskUploadUrl == null ? other$taskUploadUrl != null : !this$taskUploadUrl.equals(other$taskUploadUrl)) {
            return false;
        }
        Integer this$answerUploadStatus = this.getAnswerUploadStatus();
        Integer other$answerUploadStatus = other.getAnswerUploadStatus();
        if (this$answerUploadStatus == null ? other$answerUploadStatus != null : !((Object)this$answerUploadStatus).equals(other$answerUploadStatus)) {
            return false;
        }
        String this$areaCode = this.getAreaCode();
        String other$areaCode = other.getAreaCode();
        if (this$areaCode == null ? other$areaCode != null : !this$areaCode.equals(other$areaCode)) {
            return false;
        }
        Integer this$checkResult = this.getCheckResult();
        Integer other$checkResult = other.getCheckResult();
        if (this$checkResult == null ? other$checkResult != null : !((Object)this$checkResult).equals(other$checkResult)) {
            return false;
        }
        String this$cityCode = this.getCityCode();
        String other$cityCode = other.getCityCode();
        if (this$cityCode == null ? other$cityCode != null : !this$cityCode.equals(other$cityCode)) {
            return false;
        }
        Integer this$isAbleDongleWrite = this.getIsAbleDongleWrite();
        Integer other$isAbleDongleWrite = other.getIsAbleDongleWrite();
        if (this$isAbleDongleWrite == null ? other$isAbleDongleWrite != null : !((Object)this$isAbleDongleWrite).equals(other$isAbleDongleWrite)) {
            return false;
        }
        Integer this$isWroteDongle = this.getIsWroteDongle();
        Integer other$isWroteDongle = other.getIsWroteDongle();
        if (this$isWroteDongle == null ? other$isWroteDongle != null : !((Object)this$isWroteDongle).equals(other$isWroteDongle)) {
            return false;
        }
        Integer this$paperDownloadStatus = this.getPaperDownloadStatus();
        Integer other$paperDownloadStatus = other.getPaperDownloadStatus();
        if (this$paperDownloadStatus == null ? other$paperDownloadStatus != null : !((Object)this$paperDownloadStatus).equals(other$paperDownloadStatus)) {
            return false;
        }
        Date this$planStartDate = this.getPlanStartDate();
        Date other$planStartDate = other.getPlanStartDate();
        if (this$planStartDate == null ? other$planStartDate != null : !((Object)this$planStartDate).equals(other$planStartDate)) {
            return false;
        }
        String this$taskMd5 = this.getTaskMd5();
        String other$taskMd5 = other.getTaskMd5();
        if (this$taskMd5 == null ? other$taskMd5 != null : !this$taskMd5.equals(other$taskMd5)) {
            return false;
        }
        Date this$taskPackageCreateTime = this.getTaskPackageCreateTime();
        Date other$taskPackageCreateTime = other.getTaskPackageCreateTime();
        if (this$taskPackageCreateTime == null ? other$taskPackageCreateTime != null : !((Object)this$taskPackageCreateTime).equals(other$taskPackageCreateTime)) {
            return false;
        }
        Integer this$taskPackageStatus = this.getTaskPackageStatus();
        Integer other$taskPackageStatus = other.getTaskPackageStatus();
        return !(this$taskPackageStatus == null ? other$taskPackageStatus != null : !((Object)this$taskPackageStatus).equals(other$taskPackageStatus));
    }

    protected boolean canEqual(Object other) {
        return other instanceof UtmPlanTaskDto;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Integer $planId = this.getPlanId();
        result = result * 59 + ($planId == null ? 43 : ((Object)$planId).hashCode());
        String $planName = this.getPlanName();
        result = result * 59 + ($planName == null ? 43 : $planName.hashCode());
        Integer $orgId = this.getOrgId();
        result = result * 59 + ($orgId == null ? 43 : ((Object)$orgId).hashCode());
        String $orgCode = this.getOrgCode();
        result = result * 59 + ($orgCode == null ? 43 : $orgCode.hashCode());
        String $orgName = this.getOrgName();
        result = result * 59 + ($orgName == null ? 43 : $orgName.hashCode());
        Integer $examRoomId = this.getExamRoomId();
        result = result * 59 + ($examRoomId == null ? 43 : ((Object)$examRoomId).hashCode());
        String $examRoomName = this.getExamRoomName();
        result = result * 59 + ($examRoomName == null ? 43 : $examRoomName.hashCode());
        String $taskCode = this.getTaskCode();
        result = result * 59 + ($taskCode == null ? 43 : $taskCode.hashCode());
        String $taskName = this.getTaskName();
        result = result * 59 + ($taskName == null ? 43 : $taskName.hashCode());
        Integer $downloadStatus = this.getDownloadStatus();
        result = result * 59 + ($downloadStatus == null ? 43 : ((Object)$downloadStatus).hashCode());
        Date $downloadTime = this.getDownloadTime();
        result = result * 59 + ($downloadTime == null ? 43 : ((Object)$downloadTime).hashCode());
        Integer $taskStatus = this.getTaskStatus();
        result = result * 59 + ($taskStatus == null ? 43 : ((Object)$taskStatus).hashCode());
        String $taskUploadUrl = this.getTaskUploadUrl();
        result = result * 59 + ($taskUploadUrl == null ? 43 : $taskUploadUrl.hashCode());
        Integer $answerUploadStatus = this.getAnswerUploadStatus();
        result = result * 59 + ($answerUploadStatus == null ? 43 : ((Object)$answerUploadStatus).hashCode());
        String $areaCode = this.getAreaCode();
        result = result * 59 + ($areaCode == null ? 43 : $areaCode.hashCode());
        Integer $checkResult = this.getCheckResult();
        result = result * 59 + ($checkResult == null ? 43 : ((Object)$checkResult).hashCode());
        String $cityCode = this.getCityCode();
        result = result * 59 + ($cityCode == null ? 43 : $cityCode.hashCode());
        Integer $isAbleDongleWrite = this.getIsAbleDongleWrite();
        result = result * 59 + ($isAbleDongleWrite == null ? 43 : ((Object)$isAbleDongleWrite).hashCode());
        Integer $isWroteDongle = this.getIsWroteDongle();
        result = result * 59 + ($isWroteDongle == null ? 43 : ((Object)$isWroteDongle).hashCode());
        Integer $paperDownloadStatus = this.getPaperDownloadStatus();
        result = result * 59 + ($paperDownloadStatus == null ? 43 : ((Object)$paperDownloadStatus).hashCode());
        Date $planStartDate = this.getPlanStartDate();
        result = result * 59 + ($planStartDate == null ? 43 : ((Object)$planStartDate).hashCode());
        String $taskMd5 = this.getTaskMd5();
        result = result * 59 + ($taskMd5 == null ? 43 : $taskMd5.hashCode());
        Date $taskPackageCreateTime = this.getTaskPackageCreateTime();
        result = result * 59 + ($taskPackageCreateTime == null ? 43 : ((Object)$taskPackageCreateTime).hashCode());
        Integer $taskPackageStatus = this.getTaskPackageStatus();
        result = result * 59 + ($taskPackageStatus == null ? 43 : ((Object)$taskPackageStatus).hashCode());
        return result;
    }

    public String toString() {
        return "UtmPlanTaskDto(id=" + this.getId() + ", planId=" + this.getPlanId() + ", planName=" + this.getPlanName() + ", orgId=" + this.getOrgId() + ", orgCode=" + this.getOrgCode() + ", orgName=" + this.getOrgName() + ", examRoomId=" + this.getExamRoomId() + ", examRoomName=" + this.getExamRoomName() + ", taskCode=" + this.getTaskCode() + ", taskName=" + this.getTaskName() + ", downloadStatus=" + this.getDownloadStatus() + ", downloadTime=" + this.getDownloadTime() + ", taskStatus=" + this.getTaskStatus() + ", taskUploadUrl=" + this.getTaskUploadUrl() + ", answerUploadStatus=" + this.getAnswerUploadStatus() + ", areaCode=" + this.getAreaCode() + ", checkResult=" + this.getCheckResult() + ", cityCode=" + this.getCityCode() + ", isAbleDongleWrite=" + this.getIsAbleDongleWrite() + ", isWroteDongle=" + this.getIsWroteDongle() + ", paperDownloadStatus=" + this.getPaperDownloadStatus() + ", planStartDate=" + this.getPlanStartDate() + ", taskMd5=" + this.getTaskMd5() + ", taskPackageCreateTime=" + this.getTaskPackageCreateTime() + ", taskPackageStatus=" + this.getTaskPackageStatus() + ")";
    }
}

