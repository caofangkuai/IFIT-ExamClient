/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import java.io.Serializable;

public class StartupInfoVo
implements Serializable {
    private static final long serialVersionUID = 9054294696143864081L;
    private Integer ecpId;
    private Integer isStartup;
    private String planId;
    private String planName;
    private String taskId;
    private String taskName;
    private String venueName;
    private String venueCode;
    private String ecpRoomCode;
    private Integer examRoomName;
    private Integer authType;
    private Integer phase;
    private Integer testAudio;
    private Integer batchNum;
    private String isSuperLock;
    private String isResumeExam;
    private String batchIdentity;
    private String examineeId;
    private String examClientType;
    private String ecpPixel;
    private String ModuleName;

    public Integer getEcpId() {
        return this.ecpId;
    }

    public Integer getIsStartup() {
        return this.isStartup;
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

    public String getVenueName() {
        return this.venueName;
    }

    public String getVenueCode() {
        return this.venueCode;
    }

    public String getEcpRoomCode() {
        return this.ecpRoomCode;
    }

    public Integer getExamRoomName() {
        return this.examRoomName;
    }

    public Integer getAuthType() {
        return this.authType;
    }

    public Integer getPhase() {
        return this.phase;
    }

    public Integer getTestAudio() {
        return this.testAudio;
    }

    public Integer getBatchNum() {
        return this.batchNum;
    }

    public String getIsSuperLock() {
        return this.isSuperLock;
    }

    public String getIsResumeExam() {
        return this.isResumeExam;
    }

    public String getBatchIdentity() {
        return this.batchIdentity;
    }

    public String getExamineeId() {
        return this.examineeId;
    }

    public String getExamClientType() {
        return this.examClientType;
    }

    public String getEcpPixel() {
        return this.ecpPixel;
    }

    public String getModuleName() {
        return this.ModuleName;
    }

    public void setEcpId(Integer ecpId) {
        this.ecpId = ecpId;
    }

    public void setIsStartup(Integer isStartup) {
        this.isStartup = isStartup;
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

    public void setVenueName(String venueName) {
        this.venueName = venueName;
    }

    public void setVenueCode(String venueCode) {
        this.venueCode = venueCode;
    }

    public void setEcpRoomCode(String ecpRoomCode) {
        this.ecpRoomCode = ecpRoomCode;
    }

    public void setExamRoomName(Integer examRoomName) {
        this.examRoomName = examRoomName;
    }

    public void setAuthType(Integer authType) {
        this.authType = authType;
    }

    public void setPhase(Integer phase) {
        this.phase = phase;
    }

    public void setTestAudio(Integer testAudio) {
        this.testAudio = testAudio;
    }

    public void setBatchNum(Integer batchNum) {
        this.batchNum = batchNum;
    }

    public void setIsSuperLock(String isSuperLock) {
        this.isSuperLock = isSuperLock;
    }

    public void setIsResumeExam(String isResumeExam) {
        this.isResumeExam = isResumeExam;
    }

    public void setBatchIdentity(String batchIdentity) {
        this.batchIdentity = batchIdentity;
    }

    public void setExamineeId(String examineeId) {
        this.examineeId = examineeId;
    }

    public void setExamClientType(String examClientType) {
        this.examClientType = examClientType;
    }

    public void setEcpPixel(String ecpPixel) {
        this.ecpPixel = ecpPixel;
    }

    public void setModuleName(String ModuleName) {
        this.ModuleName = ModuleName;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof StartupInfoVo)) {
            return false;
        }
        StartupInfoVo other = (StartupInfoVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$ecpId = this.getEcpId();
        Integer other$ecpId = other.getEcpId();
        if (this$ecpId == null ? other$ecpId != null : !((Object)this$ecpId).equals(other$ecpId)) {
            return false;
        }
        Integer this$isStartup = this.getIsStartup();
        Integer other$isStartup = other.getIsStartup();
        if (this$isStartup == null ? other$isStartup != null : !((Object)this$isStartup).equals(other$isStartup)) {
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
        String this$venueName = this.getVenueName();
        String other$venueName = other.getVenueName();
        if (this$venueName == null ? other$venueName != null : !this$venueName.equals(other$venueName)) {
            return false;
        }
        String this$venueCode = this.getVenueCode();
        String other$venueCode = other.getVenueCode();
        if (this$venueCode == null ? other$venueCode != null : !this$venueCode.equals(other$venueCode)) {
            return false;
        }
        String this$ecpRoomCode = this.getEcpRoomCode();
        String other$ecpRoomCode = other.getEcpRoomCode();
        if (this$ecpRoomCode == null ? other$ecpRoomCode != null : !this$ecpRoomCode.equals(other$ecpRoomCode)) {
            return false;
        }
        Integer this$examRoomName = this.getExamRoomName();
        Integer other$examRoomName = other.getExamRoomName();
        if (this$examRoomName == null ? other$examRoomName != null : !((Object)this$examRoomName).equals(other$examRoomName)) {
            return false;
        }
        Integer this$authType = this.getAuthType();
        Integer other$authType = other.getAuthType();
        if (this$authType == null ? other$authType != null : !((Object)this$authType).equals(other$authType)) {
            return false;
        }
        Integer this$phase = this.getPhase();
        Integer other$phase = other.getPhase();
        if (this$phase == null ? other$phase != null : !((Object)this$phase).equals(other$phase)) {
            return false;
        }
        Integer this$testAudio = this.getTestAudio();
        Integer other$testAudio = other.getTestAudio();
        if (this$testAudio == null ? other$testAudio != null : !((Object)this$testAudio).equals(other$testAudio)) {
            return false;
        }
        Integer this$batchNum = this.getBatchNum();
        Integer other$batchNum = other.getBatchNum();
        if (this$batchNum == null ? other$batchNum != null : !((Object)this$batchNum).equals(other$batchNum)) {
            return false;
        }
        String this$isSuperLock = this.getIsSuperLock();
        String other$isSuperLock = other.getIsSuperLock();
        if (this$isSuperLock == null ? other$isSuperLock != null : !this$isSuperLock.equals(other$isSuperLock)) {
            return false;
        }
        String this$isResumeExam = this.getIsResumeExam();
        String other$isResumeExam = other.getIsResumeExam();
        if (this$isResumeExam == null ? other$isResumeExam != null : !this$isResumeExam.equals(other$isResumeExam)) {
            return false;
        }
        String this$batchIdentity = this.getBatchIdentity();
        String other$batchIdentity = other.getBatchIdentity();
        if (this$batchIdentity == null ? other$batchIdentity != null : !this$batchIdentity.equals(other$batchIdentity)) {
            return false;
        }
        String this$examineeId = this.getExamineeId();
        String other$examineeId = other.getExamineeId();
        if (this$examineeId == null ? other$examineeId != null : !this$examineeId.equals(other$examineeId)) {
            return false;
        }
        String this$examClientType = this.getExamClientType();
        String other$examClientType = other.getExamClientType();
        if (this$examClientType == null ? other$examClientType != null : !this$examClientType.equals(other$examClientType)) {
            return false;
        }
        String this$ecpPixel = this.getEcpPixel();
        String other$ecpPixel = other.getEcpPixel();
        if (this$ecpPixel == null ? other$ecpPixel != null : !this$ecpPixel.equals(other$ecpPixel)) {
            return false;
        }
        String this$ModuleName = this.getModuleName();
        String other$ModuleName = other.getModuleName();
        return !(this$ModuleName == null ? other$ModuleName != null : !this$ModuleName.equals(other$ModuleName));
    }

    protected boolean canEqual(Object other) {
        return other instanceof StartupInfoVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $ecpId = this.getEcpId();
        result = result * 59 + ($ecpId == null ? 43 : ((Object)$ecpId).hashCode());
        Integer $isStartup = this.getIsStartup();
        result = result * 59 + ($isStartup == null ? 43 : ((Object)$isStartup).hashCode());
        String $planId = this.getPlanId();
        result = result * 59 + ($planId == null ? 43 : $planId.hashCode());
        String $planName = this.getPlanName();
        result = result * 59 + ($planName == null ? 43 : $planName.hashCode());
        String $taskId = this.getTaskId();
        result = result * 59 + ($taskId == null ? 43 : $taskId.hashCode());
        String $taskName = this.getTaskName();
        result = result * 59 + ($taskName == null ? 43 : $taskName.hashCode());
        String $venueName = this.getVenueName();
        result = result * 59 + ($venueName == null ? 43 : $venueName.hashCode());
        String $venueCode = this.getVenueCode();
        result = result * 59 + ($venueCode == null ? 43 : $venueCode.hashCode());
        String $ecpRoomCode = this.getEcpRoomCode();
        result = result * 59 + ($ecpRoomCode == null ? 43 : $ecpRoomCode.hashCode());
        Integer $examRoomName = this.getExamRoomName();
        result = result * 59 + ($examRoomName == null ? 43 : ((Object)$examRoomName).hashCode());
        Integer $authType = this.getAuthType();
        result = result * 59 + ($authType == null ? 43 : ((Object)$authType).hashCode());
        Integer $phase = this.getPhase();
        result = result * 59 + ($phase == null ? 43 : ((Object)$phase).hashCode());
        Integer $testAudio = this.getTestAudio();
        result = result * 59 + ($testAudio == null ? 43 : ((Object)$testAudio).hashCode());
        Integer $batchNum = this.getBatchNum();
        result = result * 59 + ($batchNum == null ? 43 : ((Object)$batchNum).hashCode());
        String $isSuperLock = this.getIsSuperLock();
        result = result * 59 + ($isSuperLock == null ? 43 : $isSuperLock.hashCode());
        String $isResumeExam = this.getIsResumeExam();
        result = result * 59 + ($isResumeExam == null ? 43 : $isResumeExam.hashCode());
        String $batchIdentity = this.getBatchIdentity();
        result = result * 59 + ($batchIdentity == null ? 43 : $batchIdentity.hashCode());
        String $examineeId = this.getExamineeId();
        result = result * 59 + ($examineeId == null ? 43 : $examineeId.hashCode());
        String $examClientType = this.getExamClientType();
        result = result * 59 + ($examClientType == null ? 43 : $examClientType.hashCode());
        String $ecpPixel = this.getEcpPixel();
        result = result * 59 + ($ecpPixel == null ? 43 : $ecpPixel.hashCode());
        String $ModuleName = this.getModuleName();
        result = result * 59 + ($ModuleName == null ? 43 : $ModuleName.hashCode());
        return result;
    }

    public String toString() {
        return "StartupInfoVo(ecpId=" + this.getEcpId() + ", isStartup=" + this.getIsStartup() + ", planId=" + this.getPlanId() + ", planName=" + this.getPlanName() + ", taskId=" + this.getTaskId() + ", taskName=" + this.getTaskName() + ", venueName=" + this.getVenueName() + ", venueCode=" + this.getVenueCode() + ", ecpRoomCode=" + this.getEcpRoomCode() + ", examRoomName=" + this.getExamRoomName() + ", authType=" + this.getAuthType() + ", phase=" + this.getPhase() + ", testAudio=" + this.getTestAudio() + ", batchNum=" + this.getBatchNum() + ", isSuperLock=" + this.getIsSuperLock() + ", isResumeExam=" + this.getIsResumeExam() + ", batchIdentity=" + this.getBatchIdentity() + ", examineeId=" + this.getExamineeId() + ", examClientType=" + this.getExamClientType() + ", ecpPixel=" + this.getEcpPixel() + ", ModuleName=" + this.getModuleName() + ")";
    }
}

