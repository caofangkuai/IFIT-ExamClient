/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import java.io.Serializable;

public class ExamStateVo
implements Serializable {
    private static final long serialVersionUID = 1323699945572579816L;
    private String ecpKey;
    private Integer status;
    private String message;
    private String examineeId;
    private String examineeName;
    private String cardId;
    private String batchIdentity;
    private String paperCode;
    private String primitiveCode;
    private Integer batchNum;
    private Integer batchStatus;

    public String getEcpKey() {
        return this.ecpKey;
    }

    public Integer getStatus() {
        return this.status;
    }

    public String getMessage() {
        return this.message;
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

    public String getBatchIdentity() {
        return this.batchIdentity;
    }

    public String getPaperCode() {
        return this.paperCode;
    }

    public String getPrimitiveCode() {
        return this.primitiveCode;
    }

    public Integer getBatchNum() {
        return this.batchNum;
    }

    public Integer getBatchStatus() {
        return this.batchStatus;
    }

    public void setEcpKey(String ecpKey) {
        this.ecpKey = ecpKey;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public void setMessage(String message) {
        this.message = message;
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

    public void setBatchIdentity(String batchIdentity) {
        this.batchIdentity = batchIdentity;
    }

    public void setPaperCode(String paperCode) {
        this.paperCode = paperCode;
    }

    public void setPrimitiveCode(String primitiveCode) {
        this.primitiveCode = primitiveCode;
    }

    public void setBatchNum(Integer batchNum) {
        this.batchNum = batchNum;
    }

    public void setBatchStatus(Integer batchStatus) {
        this.batchStatus = batchStatus;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ExamStateVo)) {
            return false;
        }
        ExamStateVo other = (ExamStateVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$ecpKey = this.getEcpKey();
        String other$ecpKey = other.getEcpKey();
        if (this$ecpKey == null ? other$ecpKey != null : !this$ecpKey.equals(other$ecpKey)) {
            return false;
        }
        Integer this$status = this.getStatus();
        Integer other$status = other.getStatus();
        if (this$status == null ? other$status != null : !((Object)this$status).equals(other$status)) {
            return false;
        }
        String this$message = this.getMessage();
        String other$message = other.getMessage();
        if (this$message == null ? other$message != null : !this$message.equals(other$message)) {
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
        String this$batchIdentity = this.getBatchIdentity();
        String other$batchIdentity = other.getBatchIdentity();
        if (this$batchIdentity == null ? other$batchIdentity != null : !this$batchIdentity.equals(other$batchIdentity)) {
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
        Integer this$batchNum = this.getBatchNum();
        Integer other$batchNum = other.getBatchNum();
        if (this$batchNum == null ? other$batchNum != null : !((Object)this$batchNum).equals(other$batchNum)) {
            return false;
        }
        Integer this$batchStatus = this.getBatchStatus();
        Integer other$batchStatus = other.getBatchStatus();
        return !(this$batchStatus == null ? other$batchStatus != null : !((Object)this$batchStatus).equals(other$batchStatus));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ExamStateVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $ecpKey = this.getEcpKey();
        result = result * 59 + ($ecpKey == null ? 43 : $ecpKey.hashCode());
        Integer $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : ((Object)$status).hashCode());
        String $message = this.getMessage();
        result = result * 59 + ($message == null ? 43 : $message.hashCode());
        String $examineeId = this.getExamineeId();
        result = result * 59 + ($examineeId == null ? 43 : $examineeId.hashCode());
        String $examineeName = this.getExamineeName();
        result = result * 59 + ($examineeName == null ? 43 : $examineeName.hashCode());
        String $cardId = this.getCardId();
        result = result * 59 + ($cardId == null ? 43 : $cardId.hashCode());
        String $batchIdentity = this.getBatchIdentity();
        result = result * 59 + ($batchIdentity == null ? 43 : $batchIdentity.hashCode());
        String $paperCode = this.getPaperCode();
        result = result * 59 + ($paperCode == null ? 43 : $paperCode.hashCode());
        String $primitiveCode = this.getPrimitiveCode();
        result = result * 59 + ($primitiveCode == null ? 43 : $primitiveCode.hashCode());
        Integer $batchNum = this.getBatchNum();
        result = result * 59 + ($batchNum == null ? 43 : ((Object)$batchNum).hashCode());
        Integer $batchStatus = this.getBatchStatus();
        result = result * 59 + ($batchStatus == null ? 43 : ((Object)$batchStatus).hashCode());
        return result;
    }

    public String toString() {
        return "ExamStateVo(ecpKey=" + this.getEcpKey() + ", status=" + this.getStatus() + ", message=" + this.getMessage() + ", examineeId=" + this.getExamineeId() + ", examineeName=" + this.getExamineeName() + ", cardId=" + this.getCardId() + ", batchIdentity=" + this.getBatchIdentity() + ", paperCode=" + this.getPaperCode() + ", primitiveCode=" + this.getPrimitiveCode() + ", batchNum=" + this.getBatchNum() + ", batchStatus=" + this.getBatchStatus() + ")";
    }
}

