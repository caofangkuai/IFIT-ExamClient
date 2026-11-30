/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import java.io.Serializable;

public class ExamineeLoginVo
implements Serializable {
    private static final long serialVersionUID = 6030378819462300825L;
    private String planId;
    private String taskId;
    private String taskName;
    private String venueCode;
    private String venueName;
    private String roomName;
    private Integer batchNum;
    private String paperCode;
    private String primitiveCode;
    private String examineeId;
    private String examineeName;
    private String cardId;
    private String photo;

    public String getPlanId() {
        return this.planId;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public String getTaskName() {
        return this.taskName;
    }

    public String getVenueCode() {
        return this.venueCode;
    }

    public String getVenueName() {
        return this.venueName;
    }

    public String getRoomName() {
        return this.roomName;
    }

    public Integer getBatchNum() {
        return this.batchNum;
    }

    public String getPaperCode() {
        return this.paperCode;
    }

    public String getPrimitiveCode() {
        return this.primitiveCode;
    }

    public String getExamineeId() {
        return this.examineeId;
    }

    public String getExamineeName() {
        return this.examineeName;
    }

    public String getCardId() {
        return this.cardId;
    }

    public String getPhoto() {
        return this.photo;
    }

    public void setPlanId(String planId) {
        this.planId = planId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public void setVenueCode(String venueCode) {
        this.venueCode = venueCode;
    }

    public void setVenueName(String venueName) {
        this.venueName = venueName;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public void setBatchNum(Integer batchNum) {
        this.batchNum = batchNum;
    }

    public void setPaperCode(String paperCode) {
        this.paperCode = paperCode;
    }

    public void setPrimitiveCode(String primitiveCode) {
        this.primitiveCode = primitiveCode;
    }

    public void setExamineeId(String examineeId) {
        this.examineeId = examineeId;
    }

    public void setExamineeName(String examineeName) {
        this.examineeName = examineeName;
    }

    public void setCardId(String cardId) {
        this.cardId = cardId;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ExamineeLoginVo)) {
            return false;
        }
        ExamineeLoginVo other = (ExamineeLoginVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$planId = this.getPlanId();
        String other$planId = other.getPlanId();
        if (this$planId == null ? other$planId != null : !this$planId.equals(other$planId)) {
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
        String this$roomName = this.getRoomName();
        String other$roomName = other.getRoomName();
        if (this$roomName == null ? other$roomName != null : !this$roomName.equals(other$roomName)) {
            return false;
        }
        Integer this$batchNum = this.getBatchNum();
        Integer other$batchNum = other.getBatchNum();
        if (this$batchNum == null ? other$batchNum != null : !((Object)this$batchNum).equals(other$batchNum)) {
            return false;
        }
        String this$paperCode = this.getPaperCode();
        String other$paperCode = other.getPaperCode();
        if (this$paperCode == null ? other$paperCode != null : !this$paperCode.equals(other$paperCode)) {
            return false;
        }
        String this$primitiveCode = this.getPrimitiveCode();
        String other$primitiveCode = other.getPrimitiveCode();
        if (this$primitiveCode == null ? other$primitiveCode != null : !this$primitiveCode.equals(other$primitiveCode)) {
            return false;
        }
        String this$examineeId = this.getExamineeId();
        String other$examineeId = other.getExamineeId();
        if (this$examineeId == null ? other$examineeId != null : !this$examineeId.equals(other$examineeId)) {
            return false;
        }
        String this$examineeName = this.getExamineeName();
        String other$examineeName = other.getExamineeName();
        if (this$examineeName == null ? other$examineeName != null : !this$examineeName.equals(other$examineeName)) {
            return false;
        }
        String this$cardId = this.getCardId();
        String other$cardId = other.getCardId();
        if (this$cardId == null ? other$cardId != null : !this$cardId.equals(other$cardId)) {
            return false;
        }
        String this$photo = this.getPhoto();
        String other$photo = other.getPhoto();
        return !(this$photo == null ? other$photo != null : !this$photo.equals(other$photo));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ExamineeLoginVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $planId = this.getPlanId();
        result = result * 59 + ($planId == null ? 43 : $planId.hashCode());
        String $taskId = this.getTaskId();
        result = result * 59 + ($taskId == null ? 43 : $taskId.hashCode());
        String $taskName = this.getTaskName();
        result = result * 59 + ($taskName == null ? 43 : $taskName.hashCode());
        String $venueCode = this.getVenueCode();
        result = result * 59 + ($venueCode == null ? 43 : $venueCode.hashCode());
        String $venueName = this.getVenueName();
        result = result * 59 + ($venueName == null ? 43 : $venueName.hashCode());
        String $roomName = this.getRoomName();
        result = result * 59 + ($roomName == null ? 43 : $roomName.hashCode());
        Integer $batchNum = this.getBatchNum();
        result = result * 59 + ($batchNum == null ? 43 : ((Object)$batchNum).hashCode());
        String $paperCode = this.getPaperCode();
        result = result * 59 + ($paperCode == null ? 43 : $paperCode.hashCode());
        String $primitiveCode = this.getPrimitiveCode();
        result = result * 59 + ($primitiveCode == null ? 43 : $primitiveCode.hashCode());
        String $examineeId = this.getExamineeId();
        result = result * 59 + ($examineeId == null ? 43 : $examineeId.hashCode());
        String $examineeName = this.getExamineeName();
        result = result * 59 + ($examineeName == null ? 43 : $examineeName.hashCode());
        String $cardId = this.getCardId();
        result = result * 59 + ($cardId == null ? 43 : $cardId.hashCode());
        String $photo = this.getPhoto();
        result = result * 59 + ($photo == null ? 43 : $photo.hashCode());
        return result;
    }

    public String toString() {
        return "ExamineeLoginVo(planId=" + this.getPlanId() + ", taskId=" + this.getTaskId() + ", taskName=" + this.getTaskName() + ", venueCode=" + this.getVenueCode() + ", venueName=" + this.getVenueName() + ", roomName=" + this.getRoomName() + ", batchNum=" + this.getBatchNum() + ", paperCode=" + this.getPaperCode() + ", primitiveCode=" + this.getPrimitiveCode() + ", examineeId=" + this.getExamineeId() + ", examineeName=" + this.getExamineeName() + ", cardId=" + this.getCardId() + ", photo=" + this.getPhoto() + ")";
    }
}

