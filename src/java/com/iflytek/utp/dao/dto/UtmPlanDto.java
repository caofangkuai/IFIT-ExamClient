/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.dto;

import java.io.Serializable;
import java.util.Date;

public class UtmPlanDto
implements Serializable {
    private static final long serialVersionUID = 1830899173624520497L;
    private Integer planId;
    private String orgCode;
    private String orgGroup;
    private String planCode;
    private String planName;
    private Date planStartDate;
    private Date planEndDate;
    private Date signEndDate;
    private Date envCheckStartDate;
    private Date envCheckEndDate;
    private Integer status;
    private Integer mainInvMachine;
    private Integer subInvMachine;
    private String isRepeatDownload;
    private String loginType;
    private String arrangeType;
    private String isResumeExam;
    private String isEnable;
    private String isDelete;
    private String creator;
    private Date createDate;
    private Date lastModifyDate;

    public Integer getPlanId() {
        return this.planId;
    }

    public String getOrgCode() {
        return this.orgCode;
    }

    public String getOrgGroup() {
        return this.orgGroup;
    }

    public String getPlanCode() {
        return this.planCode;
    }

    public String getPlanName() {
        return this.planName;
    }

    public Date getPlanStartDate() {
        return this.planStartDate;
    }

    public Date getPlanEndDate() {
        return this.planEndDate;
    }

    public Date getSignEndDate() {
        return this.signEndDate;
    }

    public Date getEnvCheckStartDate() {
        return this.envCheckStartDate;
    }

    public Date getEnvCheckEndDate() {
        return this.envCheckEndDate;
    }

    public Integer getStatus() {
        return this.status;
    }

    public Integer getMainInvMachine() {
        return this.mainInvMachine;
    }

    public Integer getSubInvMachine() {
        return this.subInvMachine;
    }

    public String getIsRepeatDownload() {
        return this.isRepeatDownload;
    }

    public String getLoginType() {
        return this.loginType;
    }

    public String getArrangeType() {
        return this.arrangeType;
    }

    public String getIsResumeExam() {
        return this.isResumeExam;
    }

    public String getIsEnable() {
        return this.isEnable;
    }

    public String getIsDelete() {
        return this.isDelete;
    }

    public String getCreator() {
        return this.creator;
    }

    public Date getCreateDate() {
        return this.createDate;
    }

    public Date getLastModifyDate() {
        return this.lastModifyDate;
    }

    public void setPlanId(Integer planId) {
        this.planId = planId;
    }

    public void setOrgCode(String orgCode) {
        this.orgCode = orgCode;
    }

    public void setOrgGroup(String orgGroup) {
        this.orgGroup = orgGroup;
    }

    public void setPlanCode(String planCode) {
        this.planCode = planCode;
    }

    public void setPlanName(String planName) {
        this.planName = planName;
    }

    public void setPlanStartDate(Date planStartDate) {
        this.planStartDate = planStartDate;
    }

    public void setPlanEndDate(Date planEndDate) {
        this.planEndDate = planEndDate;
    }

    public void setSignEndDate(Date signEndDate) {
        this.signEndDate = signEndDate;
    }

    public void setEnvCheckStartDate(Date envCheckStartDate) {
        this.envCheckStartDate = envCheckStartDate;
    }

    public void setEnvCheckEndDate(Date envCheckEndDate) {
        this.envCheckEndDate = envCheckEndDate;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public void setMainInvMachine(Integer mainInvMachine) {
        this.mainInvMachine = mainInvMachine;
    }

    public void setSubInvMachine(Integer subInvMachine) {
        this.subInvMachine = subInvMachine;
    }

    public void setIsRepeatDownload(String isRepeatDownload) {
        this.isRepeatDownload = isRepeatDownload;
    }

    public void setLoginType(String loginType) {
        this.loginType = loginType;
    }

    public void setArrangeType(String arrangeType) {
        this.arrangeType = arrangeType;
    }

    public void setIsResumeExam(String isResumeExam) {
        this.isResumeExam = isResumeExam;
    }

    public void setIsEnable(String isEnable) {
        this.isEnable = isEnable;
    }

    public void setIsDelete(String isDelete) {
        this.isDelete = isDelete;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public void setLastModifyDate(Date lastModifyDate) {
        this.lastModifyDate = lastModifyDate;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof UtmPlanDto)) {
            return false;
        }
        UtmPlanDto other = (UtmPlanDto)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$planId = this.getPlanId();
        Integer other$planId = other.getPlanId();
        if (this$planId == null ? other$planId != null : !((Object)this$planId).equals(other$planId)) {
            return false;
        }
        String this$orgCode = this.getOrgCode();
        String other$orgCode = other.getOrgCode();
        if (this$orgCode == null ? other$orgCode != null : !this$orgCode.equals(other$orgCode)) {
            return false;
        }
        String this$orgGroup = this.getOrgGroup();
        String other$orgGroup = other.getOrgGroup();
        if (this$orgGroup == null ? other$orgGroup != null : !this$orgGroup.equals(other$orgGroup)) {
            return false;
        }
        String this$planCode = this.getPlanCode();
        String other$planCode = other.getPlanCode();
        if (this$planCode == null ? other$planCode != null : !this$planCode.equals(other$planCode)) {
            return false;
        }
        String this$planName = this.getPlanName();
        String other$planName = other.getPlanName();
        if (this$planName == null ? other$planName != null : !this$planName.equals(other$planName)) {
            return false;
        }
        Date this$planStartDate = this.getPlanStartDate();
        Date other$planStartDate = other.getPlanStartDate();
        if (this$planStartDate == null ? other$planStartDate != null : !((Object)this$planStartDate).equals(other$planStartDate)) {
            return false;
        }
        Date this$planEndDate = this.getPlanEndDate();
        Date other$planEndDate = other.getPlanEndDate();
        if (this$planEndDate == null ? other$planEndDate != null : !((Object)this$planEndDate).equals(other$planEndDate)) {
            return false;
        }
        Date this$signEndDate = this.getSignEndDate();
        Date other$signEndDate = other.getSignEndDate();
        if (this$signEndDate == null ? other$signEndDate != null : !((Object)this$signEndDate).equals(other$signEndDate)) {
            return false;
        }
        Date this$envCheckStartDate = this.getEnvCheckStartDate();
        Date other$envCheckStartDate = other.getEnvCheckStartDate();
        if (this$envCheckStartDate == null ? other$envCheckStartDate != null : !((Object)this$envCheckStartDate).equals(other$envCheckStartDate)) {
            return false;
        }
        Date this$envCheckEndDate = this.getEnvCheckEndDate();
        Date other$envCheckEndDate = other.getEnvCheckEndDate();
        if (this$envCheckEndDate == null ? other$envCheckEndDate != null : !((Object)this$envCheckEndDate).equals(other$envCheckEndDate)) {
            return false;
        }
        Integer this$status = this.getStatus();
        Integer other$status = other.getStatus();
        if (this$status == null ? other$status != null : !((Object)this$status).equals(other$status)) {
            return false;
        }
        Integer this$mainInvMachine = this.getMainInvMachine();
        Integer other$mainInvMachine = other.getMainInvMachine();
        if (this$mainInvMachine == null ? other$mainInvMachine != null : !((Object)this$mainInvMachine).equals(other$mainInvMachine)) {
            return false;
        }
        Integer this$subInvMachine = this.getSubInvMachine();
        Integer other$subInvMachine = other.getSubInvMachine();
        if (this$subInvMachine == null ? other$subInvMachine != null : !((Object)this$subInvMachine).equals(other$subInvMachine)) {
            return false;
        }
        String this$isRepeatDownload = this.getIsRepeatDownload();
        String other$isRepeatDownload = other.getIsRepeatDownload();
        if (this$isRepeatDownload == null ? other$isRepeatDownload != null : !this$isRepeatDownload.equals(other$isRepeatDownload)) {
            return false;
        }
        String this$loginType = this.getLoginType();
        String other$loginType = other.getLoginType();
        if (this$loginType == null ? other$loginType != null : !this$loginType.equals(other$loginType)) {
            return false;
        }
        String this$arrangeType = this.getArrangeType();
        String other$arrangeType = other.getArrangeType();
        if (this$arrangeType == null ? other$arrangeType != null : !this$arrangeType.equals(other$arrangeType)) {
            return false;
        }
        String this$isResumeExam = this.getIsResumeExam();
        String other$isResumeExam = other.getIsResumeExam();
        if (this$isResumeExam == null ? other$isResumeExam != null : !this$isResumeExam.equals(other$isResumeExam)) {
            return false;
        }
        String this$isEnable = this.getIsEnable();
        String other$isEnable = other.getIsEnable();
        if (this$isEnable == null ? other$isEnable != null : !this$isEnable.equals(other$isEnable)) {
            return false;
        }
        String this$isDelete = this.getIsDelete();
        String other$isDelete = other.getIsDelete();
        if (this$isDelete == null ? other$isDelete != null : !this$isDelete.equals(other$isDelete)) {
            return false;
        }
        String this$creator = this.getCreator();
        String other$creator = other.getCreator();
        if (this$creator == null ? other$creator != null : !this$creator.equals(other$creator)) {
            return false;
        }
        Date this$createDate = this.getCreateDate();
        Date other$createDate = other.getCreateDate();
        if (this$createDate == null ? other$createDate != null : !((Object)this$createDate).equals(other$createDate)) {
            return false;
        }
        Date this$lastModifyDate = this.getLastModifyDate();
        Date other$lastModifyDate = other.getLastModifyDate();
        return !(this$lastModifyDate == null ? other$lastModifyDate != null : !((Object)this$lastModifyDate).equals(other$lastModifyDate));
    }

    protected boolean canEqual(Object other) {
        return other instanceof UtmPlanDto;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $planId = this.getPlanId();
        result = result * 59 + ($planId == null ? 43 : ((Object)$planId).hashCode());
        String $orgCode = this.getOrgCode();
        result = result * 59 + ($orgCode == null ? 43 : $orgCode.hashCode());
        String $orgGroup = this.getOrgGroup();
        result = result * 59 + ($orgGroup == null ? 43 : $orgGroup.hashCode());
        String $planCode = this.getPlanCode();
        result = result * 59 + ($planCode == null ? 43 : $planCode.hashCode());
        String $planName = this.getPlanName();
        result = result * 59 + ($planName == null ? 43 : $planName.hashCode());
        Date $planStartDate = this.getPlanStartDate();
        result = result * 59 + ($planStartDate == null ? 43 : ((Object)$planStartDate).hashCode());
        Date $planEndDate = this.getPlanEndDate();
        result = result * 59 + ($planEndDate == null ? 43 : ((Object)$planEndDate).hashCode());
        Date $signEndDate = this.getSignEndDate();
        result = result * 59 + ($signEndDate == null ? 43 : ((Object)$signEndDate).hashCode());
        Date $envCheckStartDate = this.getEnvCheckStartDate();
        result = result * 59 + ($envCheckStartDate == null ? 43 : ((Object)$envCheckStartDate).hashCode());
        Date $envCheckEndDate = this.getEnvCheckEndDate();
        result = result * 59 + ($envCheckEndDate == null ? 43 : ((Object)$envCheckEndDate).hashCode());
        Integer $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : ((Object)$status).hashCode());
        Integer $mainInvMachine = this.getMainInvMachine();
        result = result * 59 + ($mainInvMachine == null ? 43 : ((Object)$mainInvMachine).hashCode());
        Integer $subInvMachine = this.getSubInvMachine();
        result = result * 59 + ($subInvMachine == null ? 43 : ((Object)$subInvMachine).hashCode());
        String $isRepeatDownload = this.getIsRepeatDownload();
        result = result * 59 + ($isRepeatDownload == null ? 43 : $isRepeatDownload.hashCode());
        String $loginType = this.getLoginType();
        result = result * 59 + ($loginType == null ? 43 : $loginType.hashCode());
        String $arrangeType = this.getArrangeType();
        result = result * 59 + ($arrangeType == null ? 43 : $arrangeType.hashCode());
        String $isResumeExam = this.getIsResumeExam();
        result = result * 59 + ($isResumeExam == null ? 43 : $isResumeExam.hashCode());
        String $isEnable = this.getIsEnable();
        result = result * 59 + ($isEnable == null ? 43 : $isEnable.hashCode());
        String $isDelete = this.getIsDelete();
        result = result * 59 + ($isDelete == null ? 43 : $isDelete.hashCode());
        String $creator = this.getCreator();
        result = result * 59 + ($creator == null ? 43 : $creator.hashCode());
        Date $createDate = this.getCreateDate();
        result = result * 59 + ($createDate == null ? 43 : ((Object)$createDate).hashCode());
        Date $lastModifyDate = this.getLastModifyDate();
        result = result * 59 + ($lastModifyDate == null ? 43 : ((Object)$lastModifyDate).hashCode());
        return result;
    }

    public String toString() {
        return "UtmPlanDto(planId=" + this.getPlanId() + ", orgCode=" + this.getOrgCode() + ", orgGroup=" + this.getOrgGroup() + ", planCode=" + this.getPlanCode() + ", planName=" + this.getPlanName() + ", planStartDate=" + this.getPlanStartDate() + ", planEndDate=" + this.getPlanEndDate() + ", signEndDate=" + this.getSignEndDate() + ", envCheckStartDate=" + this.getEnvCheckStartDate() + ", envCheckEndDate=" + this.getEnvCheckEndDate() + ", status=" + this.getStatus() + ", mainInvMachine=" + this.getMainInvMachine() + ", subInvMachine=" + this.getSubInvMachine() + ", isRepeatDownload=" + this.getIsRepeatDownload() + ", loginType=" + this.getLoginType() + ", arrangeType=" + this.getArrangeType() + ", isResumeExam=" + this.getIsResumeExam() + ", isEnable=" + this.getIsEnable() + ", isDelete=" + this.getIsDelete() + ", creator=" + this.getCreator() + ", createDate=" + this.getCreateDate() + ", lastModifyDate=" + this.getLastModifyDate() + ")";
    }
}

