/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import java.io.Serializable;

public class ExamConfigVo
implements Serializable {
    private static final long serialVersionUID = 9054294696146564081L;
    private Integer isSuperLock;
    private Integer sectionSyncPolicy;
    private String speechPattern;
    private Integer isAuditionCheck;
    private Integer loginVerifyPattern;
    private Integer isCapturePhoto;
    private Integer isResumeExam;
    private Integer isAdjustPiexl;
    private String batchIdentity;

    public Integer getIsSuperLock() {
        return this.isSuperLock;
    }

    public Integer getSectionSyncPolicy() {
        return this.sectionSyncPolicy;
    }

    public String getSpeechPattern() {
        return this.speechPattern;
    }

    public Integer getIsAuditionCheck() {
        return this.isAuditionCheck;
    }

    public Integer getLoginVerifyPattern() {
        return this.loginVerifyPattern;
    }

    public Integer getIsCapturePhoto() {
        return this.isCapturePhoto;
    }

    public Integer getIsResumeExam() {
        return this.isResumeExam;
    }

    public Integer getIsAdjustPiexl() {
        return this.isAdjustPiexl;
    }

    public String getBatchIdentity() {
        return this.batchIdentity;
    }

    public void setIsSuperLock(Integer isSuperLock) {
        this.isSuperLock = isSuperLock;
    }

    public void setSectionSyncPolicy(Integer sectionSyncPolicy) {
        this.sectionSyncPolicy = sectionSyncPolicy;
    }

    public void setSpeechPattern(String speechPattern) {
        this.speechPattern = speechPattern;
    }

    public void setIsAuditionCheck(Integer isAuditionCheck) {
        this.isAuditionCheck = isAuditionCheck;
    }

    public void setLoginVerifyPattern(Integer loginVerifyPattern) {
        this.loginVerifyPattern = loginVerifyPattern;
    }

    public void setIsCapturePhoto(Integer isCapturePhoto) {
        this.isCapturePhoto = isCapturePhoto;
    }

    public void setIsResumeExam(Integer isResumeExam) {
        this.isResumeExam = isResumeExam;
    }

    public void setIsAdjustPiexl(Integer isAdjustPiexl) {
        this.isAdjustPiexl = isAdjustPiexl;
    }

    public void setBatchIdentity(String batchIdentity) {
        this.batchIdentity = batchIdentity;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ExamConfigVo)) {
            return false;
        }
        ExamConfigVo other = (ExamConfigVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$isSuperLock = this.getIsSuperLock();
        Integer other$isSuperLock = other.getIsSuperLock();
        if (this$isSuperLock == null ? other$isSuperLock != null : !((Object)this$isSuperLock).equals(other$isSuperLock)) {
            return false;
        }
        Integer this$sectionSyncPolicy = this.getSectionSyncPolicy();
        Integer other$sectionSyncPolicy = other.getSectionSyncPolicy();
        if (this$sectionSyncPolicy == null ? other$sectionSyncPolicy != null : !((Object)this$sectionSyncPolicy).equals(other$sectionSyncPolicy)) {
            return false;
        }
        String this$speechPattern = this.getSpeechPattern();
        String other$speechPattern = other.getSpeechPattern();
        if (this$speechPattern == null ? other$speechPattern != null : !this$speechPattern.equals(other$speechPattern)) {
            return false;
        }
        Integer this$isAuditionCheck = this.getIsAuditionCheck();
        Integer other$isAuditionCheck = other.getIsAuditionCheck();
        if (this$isAuditionCheck == null ? other$isAuditionCheck != null : !((Object)this$isAuditionCheck).equals(other$isAuditionCheck)) {
            return false;
        }
        Integer this$loginVerifyPattern = this.getLoginVerifyPattern();
        Integer other$loginVerifyPattern = other.getLoginVerifyPattern();
        if (this$loginVerifyPattern == null ? other$loginVerifyPattern != null : !((Object)this$loginVerifyPattern).equals(other$loginVerifyPattern)) {
            return false;
        }
        Integer this$isCapturePhoto = this.getIsCapturePhoto();
        Integer other$isCapturePhoto = other.getIsCapturePhoto();
        if (this$isCapturePhoto == null ? other$isCapturePhoto != null : !((Object)this$isCapturePhoto).equals(other$isCapturePhoto)) {
            return false;
        }
        Integer this$isResumeExam = this.getIsResumeExam();
        Integer other$isResumeExam = other.getIsResumeExam();
        if (this$isResumeExam == null ? other$isResumeExam != null : !((Object)this$isResumeExam).equals(other$isResumeExam)) {
            return false;
        }
        Integer this$isAdjustPiexl = this.getIsAdjustPiexl();
        Integer other$isAdjustPiexl = other.getIsAdjustPiexl();
        if (this$isAdjustPiexl == null ? other$isAdjustPiexl != null : !((Object)this$isAdjustPiexl).equals(other$isAdjustPiexl)) {
            return false;
        }
        String this$batchIdentity = this.getBatchIdentity();
        String other$batchIdentity = other.getBatchIdentity();
        return !(this$batchIdentity == null ? other$batchIdentity != null : !this$batchIdentity.equals(other$batchIdentity));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ExamConfigVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $isSuperLock = this.getIsSuperLock();
        result = result * 59 + ($isSuperLock == null ? 43 : ((Object)$isSuperLock).hashCode());
        Integer $sectionSyncPolicy = this.getSectionSyncPolicy();
        result = result * 59 + ($sectionSyncPolicy == null ? 43 : ((Object)$sectionSyncPolicy).hashCode());
        String $speechPattern = this.getSpeechPattern();
        result = result * 59 + ($speechPattern == null ? 43 : $speechPattern.hashCode());
        Integer $isAuditionCheck = this.getIsAuditionCheck();
        result = result * 59 + ($isAuditionCheck == null ? 43 : ((Object)$isAuditionCheck).hashCode());
        Integer $loginVerifyPattern = this.getLoginVerifyPattern();
        result = result * 59 + ($loginVerifyPattern == null ? 43 : ((Object)$loginVerifyPattern).hashCode());
        Integer $isCapturePhoto = this.getIsCapturePhoto();
        result = result * 59 + ($isCapturePhoto == null ? 43 : ((Object)$isCapturePhoto).hashCode());
        Integer $isResumeExam = this.getIsResumeExam();
        result = result * 59 + ($isResumeExam == null ? 43 : ((Object)$isResumeExam).hashCode());
        Integer $isAdjustPiexl = this.getIsAdjustPiexl();
        result = result * 59 + ($isAdjustPiexl == null ? 43 : ((Object)$isAdjustPiexl).hashCode());
        String $batchIdentity = this.getBatchIdentity();
        result = result * 59 + ($batchIdentity == null ? 43 : $batchIdentity.hashCode());
        return result;
    }

    public String toString() {
        return "ExamConfigVo(isSuperLock=" + this.getIsSuperLock() + ", sectionSyncPolicy=" + this.getSectionSyncPolicy() + ", speechPattern=" + this.getSpeechPattern() + ", isAuditionCheck=" + this.getIsAuditionCheck() + ", loginVerifyPattern=" + this.getLoginVerifyPattern() + ", isCapturePhoto=" + this.getIsCapturePhoto() + ", isResumeExam=" + this.getIsResumeExam() + ", isAdjustPiexl=" + this.getIsAdjustPiexl() + ", batchIdentity=" + this.getBatchIdentity() + ")";
    }
}

