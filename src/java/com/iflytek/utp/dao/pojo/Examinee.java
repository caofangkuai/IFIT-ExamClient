/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import java.io.Serializable;

public class Examinee
implements Serializable {
    private static final long serialVersionUID = 1803394421914844695L;
    private Integer id;
    private String examineeId;
    private String examineeName;
    private String photograph;
    private Integer batchNum;
    private Integer arrangedCode;
    private Integer gender;
    private String birthday;
    private String schoolName;
    private String cardId;
    private String paperCode;
    private Integer seatCode;
    private String loginIp;
    private Integer checkinState;
    private Integer examState;
    private Integer flowState;
    private Integer resultFlag;
    private String flagMessage;
    private String crcCode;
    private Integer speechLevel;
    private Integer enabled;
    private Integer changedBatch;
    private Integer uploadFlag;
    private String password;
    private Integer origin;
    private String identityFea;
    private String headphoneID;
    private String reserve1;
    private String reserve2;
    private String reserve3;
    private String reserve4;
    private Integer authFlag;

    public Integer getId() {
        return this.id;
    }

    public String getExamineeId() {
        return this.examineeId;
    }

    public String getExamineeName() {
        return this.examineeName;
    }

    public String getPhotograph() {
        return this.photograph;
    }

    public Integer getBatchNum() {
        return this.batchNum;
    }

    public Integer getArrangedCode() {
        return this.arrangedCode;
    }

    public Integer getGender() {
        return this.gender;
    }

    public String getBirthday() {
        return this.birthday;
    }

    public String getSchoolName() {
        return this.schoolName;
    }

    public String getCardId() {
        return this.cardId;
    }

    public String getPaperCode() {
        return this.paperCode;
    }

    public Integer getSeatCode() {
        return this.seatCode;
    }

    public String getLoginIp() {
        return this.loginIp;
    }

    public Integer getCheckinState() {
        return this.checkinState;
    }

    public Integer getExamState() {
        return this.examState;
    }

    public Integer getFlowState() {
        return this.flowState;
    }

    public Integer getResultFlag() {
        return this.resultFlag;
    }

    public String getFlagMessage() {
        return this.flagMessage;
    }

    public String getCrcCode() {
        return this.crcCode;
    }

    public Integer getSpeechLevel() {
        return this.speechLevel;
    }

    public Integer getEnabled() {
        return this.enabled;
    }

    public Integer getChangedBatch() {
        return this.changedBatch;
    }

    public Integer getUploadFlag() {
        return this.uploadFlag;
    }

    public String getPassword() {
        return this.password;
    }

    public Integer getOrigin() {
        return this.origin;
    }

    public String getIdentityFea() {
        return this.identityFea;
    }

    public String getHeadphoneID() {
        return this.headphoneID;
    }

    public String getReserve1() {
        return this.reserve1;
    }

    public String getReserve2() {
        return this.reserve2;
    }

    public String getReserve3() {
        return this.reserve3;
    }

    public String getReserve4() {
        return this.reserve4;
    }

    public Integer getAuthFlag() {
        return this.authFlag;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setExamineeId(String examineeId) {
        this.examineeId = examineeId;
    }

    public void setExamineeName(String examineeName) {
        this.examineeName = examineeName;
    }

    public void setPhotograph(String photograph) {
        this.photograph = photograph;
    }

    public void setBatchNum(Integer batchNum) {
        this.batchNum = batchNum;
    }

    public void setArrangedCode(Integer arrangedCode) {
        this.arrangedCode = arrangedCode;
    }

    public void setGender(Integer gender) {
        this.gender = gender;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public void setCardId(String cardId) {
        this.cardId = cardId;
    }

    public void setPaperCode(String paperCode) {
        this.paperCode = paperCode;
    }

    public void setSeatCode(Integer seatCode) {
        this.seatCode = seatCode;
    }

    public void setLoginIp(String loginIp) {
        this.loginIp = loginIp;
    }

    public void setCheckinState(Integer checkinState) {
        this.checkinState = checkinState;
    }

    public void setExamState(Integer examState) {
        this.examState = examState;
    }

    public void setFlowState(Integer flowState) {
        this.flowState = flowState;
    }

    public void setResultFlag(Integer resultFlag) {
        this.resultFlag = resultFlag;
    }

    public void setFlagMessage(String flagMessage) {
        this.flagMessage = flagMessage;
    }

    public void setCrcCode(String crcCode) {
        this.crcCode = crcCode;
    }

    public void setSpeechLevel(Integer speechLevel) {
        this.speechLevel = speechLevel;
    }

    public void setEnabled(Integer enabled) {
        this.enabled = enabled;
    }

    public void setChangedBatch(Integer changedBatch) {
        this.changedBatch = changedBatch;
    }

    public void setUploadFlag(Integer uploadFlag) {
        this.uploadFlag = uploadFlag;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setOrigin(Integer origin) {
        this.origin = origin;
    }

    public void setIdentityFea(String identityFea) {
        this.identityFea = identityFea;
    }

    public void setHeadphoneID(String headphoneID) {
        this.headphoneID = headphoneID;
    }

    public void setReserve1(String reserve1) {
        this.reserve1 = reserve1;
    }

    public void setReserve2(String reserve2) {
        this.reserve2 = reserve2;
    }

    public void setReserve3(String reserve3) {
        this.reserve3 = reserve3;
    }

    public void setReserve4(String reserve4) {
        this.reserve4 = reserve4;
    }

    public void setAuthFlag(Integer authFlag) {
        this.authFlag = authFlag;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Examinee)) {
            return false;
        }
        Examinee other = (Examinee)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$id = this.getId();
        Integer other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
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
        String this$photograph = this.getPhotograph();
        String other$photograph = other.getPhotograph();
        if (this$photograph == null ? other$photograph != null : !this$photograph.equals(other$photograph)) {
            return false;
        }
        Integer this$batchNum = this.getBatchNum();
        Integer other$batchNum = other.getBatchNum();
        if (this$batchNum == null ? other$batchNum != null : !((Object)this$batchNum).equals(other$batchNum)) {
            return false;
        }
        Integer this$arrangedCode = this.getArrangedCode();
        Integer other$arrangedCode = other.getArrangedCode();
        if (this$arrangedCode == null ? other$arrangedCode != null : !((Object)this$arrangedCode).equals(other$arrangedCode)) {
            return false;
        }
        Integer this$gender = this.getGender();
        Integer other$gender = other.getGender();
        if (this$gender == null ? other$gender != null : !((Object)this$gender).equals(other$gender)) {
            return false;
        }
        String this$birthday = this.getBirthday();
        String other$birthday = other.getBirthday();
        if (this$birthday == null ? other$birthday != null : !this$birthday.equals(other$birthday)) {
            return false;
        }
        String this$schoolName = this.getSchoolName();
        String other$schoolName = other.getSchoolName();
        if (this$schoolName == null ? other$schoolName != null : !this$schoolName.equals(other$schoolName)) {
            return false;
        }
        String this$cardId = this.getCardId();
        String other$cardId = other.getCardId();
        if (this$cardId == null ? other$cardId != null : !this$cardId.equals(other$cardId)) {
            return false;
        }
        String this$paperCode = this.getPaperCode();
        String other$paperCode = other.getPaperCode();
        if (this$paperCode == null ? other$paperCode != null : !this$paperCode.equals(other$paperCode)) {
            return false;
        }
        Integer this$seatCode = this.getSeatCode();
        Integer other$seatCode = other.getSeatCode();
        if (this$seatCode == null ? other$seatCode != null : !((Object)this$seatCode).equals(other$seatCode)) {
            return false;
        }
        String this$loginIp = this.getLoginIp();
        String other$loginIp = other.getLoginIp();
        if (this$loginIp == null ? other$loginIp != null : !this$loginIp.equals(other$loginIp)) {
            return false;
        }
        Integer this$checkinState = this.getCheckinState();
        Integer other$checkinState = other.getCheckinState();
        if (this$checkinState == null ? other$checkinState != null : !((Object)this$checkinState).equals(other$checkinState)) {
            return false;
        }
        Integer this$examState = this.getExamState();
        Integer other$examState = other.getExamState();
        if (this$examState == null ? other$examState != null : !((Object)this$examState).equals(other$examState)) {
            return false;
        }
        Integer this$flowState = this.getFlowState();
        Integer other$flowState = other.getFlowState();
        if (this$flowState == null ? other$flowState != null : !((Object)this$flowState).equals(other$flowState)) {
            return false;
        }
        Integer this$resultFlag = this.getResultFlag();
        Integer other$resultFlag = other.getResultFlag();
        if (this$resultFlag == null ? other$resultFlag != null : !((Object)this$resultFlag).equals(other$resultFlag)) {
            return false;
        }
        String this$flagMessage = this.getFlagMessage();
        String other$flagMessage = other.getFlagMessage();
        if (this$flagMessage == null ? other$flagMessage != null : !this$flagMessage.equals(other$flagMessage)) {
            return false;
        }
        String this$crcCode = this.getCrcCode();
        String other$crcCode = other.getCrcCode();
        if (this$crcCode == null ? other$crcCode != null : !this$crcCode.equals(other$crcCode)) {
            return false;
        }
        Integer this$speechLevel = this.getSpeechLevel();
        Integer other$speechLevel = other.getSpeechLevel();
        if (this$speechLevel == null ? other$speechLevel != null : !((Object)this$speechLevel).equals(other$speechLevel)) {
            return false;
        }
        Integer this$enabled = this.getEnabled();
        Integer other$enabled = other.getEnabled();
        if (this$enabled == null ? other$enabled != null : !((Object)this$enabled).equals(other$enabled)) {
            return false;
        }
        Integer this$changedBatch = this.getChangedBatch();
        Integer other$changedBatch = other.getChangedBatch();
        if (this$changedBatch == null ? other$changedBatch != null : !((Object)this$changedBatch).equals(other$changedBatch)) {
            return false;
        }
        Integer this$uploadFlag = this.getUploadFlag();
        Integer other$uploadFlag = other.getUploadFlag();
        if (this$uploadFlag == null ? other$uploadFlag != null : !((Object)this$uploadFlag).equals(other$uploadFlag)) {
            return false;
        }
        String this$password = this.getPassword();
        String other$password = other.getPassword();
        if (this$password == null ? other$password != null : !this$password.equals(other$password)) {
            return false;
        }
        Integer this$origin = this.getOrigin();
        Integer other$origin = other.getOrigin();
        if (this$origin == null ? other$origin != null : !((Object)this$origin).equals(other$origin)) {
            return false;
        }
        String this$identityFea = this.getIdentityFea();
        String other$identityFea = other.getIdentityFea();
        if (this$identityFea == null ? other$identityFea != null : !this$identityFea.equals(other$identityFea)) {
            return false;
        }
        String this$headphoneID = this.getHeadphoneID();
        String other$headphoneID = other.getHeadphoneID();
        if (this$headphoneID == null ? other$headphoneID != null : !this$headphoneID.equals(other$headphoneID)) {
            return false;
        }
        String this$reserve1 = this.getReserve1();
        String other$reserve1 = other.getReserve1();
        if (this$reserve1 == null ? other$reserve1 != null : !this$reserve1.equals(other$reserve1)) {
            return false;
        }
        String this$reserve2 = this.getReserve2();
        String other$reserve2 = other.getReserve2();
        if (this$reserve2 == null ? other$reserve2 != null : !this$reserve2.equals(other$reserve2)) {
            return false;
        }
        String this$reserve3 = this.getReserve3();
        String other$reserve3 = other.getReserve3();
        if (this$reserve3 == null ? other$reserve3 != null : !this$reserve3.equals(other$reserve3)) {
            return false;
        }
        String this$reserve4 = this.getReserve4();
        String other$reserve4 = other.getReserve4();
        if (this$reserve4 == null ? other$reserve4 != null : !this$reserve4.equals(other$reserve4)) {
            return false;
        }
        Integer this$authFlag = this.getAuthFlag();
        Integer other$authFlag = other.getAuthFlag();
        return !(this$authFlag == null ? other$authFlag != null : !((Object)this$authFlag).equals(other$authFlag));
    }

    protected boolean canEqual(Object other) {
        return other instanceof Examinee;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        String $examineeId = this.getExamineeId();
        result = result * 59 + ($examineeId == null ? 43 : $examineeId.hashCode());
        String $examineeName = this.getExamineeName();
        result = result * 59 + ($examineeName == null ? 43 : $examineeName.hashCode());
        String $photograph = this.getPhotograph();
        result = result * 59 + ($photograph == null ? 43 : $photograph.hashCode());
        Integer $batchNum = this.getBatchNum();
        result = result * 59 + ($batchNum == null ? 43 : ((Object)$batchNum).hashCode());
        Integer $arrangedCode = this.getArrangedCode();
        result = result * 59 + ($arrangedCode == null ? 43 : ((Object)$arrangedCode).hashCode());
        Integer $gender = this.getGender();
        result = result * 59 + ($gender == null ? 43 : ((Object)$gender).hashCode());
        String $birthday = this.getBirthday();
        result = result * 59 + ($birthday == null ? 43 : $birthday.hashCode());
        String $schoolName = this.getSchoolName();
        result = result * 59 + ($schoolName == null ? 43 : $schoolName.hashCode());
        String $cardId = this.getCardId();
        result = result * 59 + ($cardId == null ? 43 : $cardId.hashCode());
        String $paperCode = this.getPaperCode();
        result = result * 59 + ($paperCode == null ? 43 : $paperCode.hashCode());
        Integer $seatCode = this.getSeatCode();
        result = result * 59 + ($seatCode == null ? 43 : ((Object)$seatCode).hashCode());
        String $loginIp = this.getLoginIp();
        result = result * 59 + ($loginIp == null ? 43 : $loginIp.hashCode());
        Integer $checkinState = this.getCheckinState();
        result = result * 59 + ($checkinState == null ? 43 : ((Object)$checkinState).hashCode());
        Integer $examState = this.getExamState();
        result = result * 59 + ($examState == null ? 43 : ((Object)$examState).hashCode());
        Integer $flowState = this.getFlowState();
        result = result * 59 + ($flowState == null ? 43 : ((Object)$flowState).hashCode());
        Integer $resultFlag = this.getResultFlag();
        result = result * 59 + ($resultFlag == null ? 43 : ((Object)$resultFlag).hashCode());
        String $flagMessage = this.getFlagMessage();
        result = result * 59 + ($flagMessage == null ? 43 : $flagMessage.hashCode());
        String $crcCode = this.getCrcCode();
        result = result * 59 + ($crcCode == null ? 43 : $crcCode.hashCode());
        Integer $speechLevel = this.getSpeechLevel();
        result = result * 59 + ($speechLevel == null ? 43 : ((Object)$speechLevel).hashCode());
        Integer $enabled = this.getEnabled();
        result = result * 59 + ($enabled == null ? 43 : ((Object)$enabled).hashCode());
        Integer $changedBatch = this.getChangedBatch();
        result = result * 59 + ($changedBatch == null ? 43 : ((Object)$changedBatch).hashCode());
        Integer $uploadFlag = this.getUploadFlag();
        result = result * 59 + ($uploadFlag == null ? 43 : ((Object)$uploadFlag).hashCode());
        String $password = this.getPassword();
        result = result * 59 + ($password == null ? 43 : $password.hashCode());
        Integer $origin = this.getOrigin();
        result = result * 59 + ($origin == null ? 43 : ((Object)$origin).hashCode());
        String $identityFea = this.getIdentityFea();
        result = result * 59 + ($identityFea == null ? 43 : $identityFea.hashCode());
        String $headphoneID = this.getHeadphoneID();
        result = result * 59 + ($headphoneID == null ? 43 : $headphoneID.hashCode());
        String $reserve1 = this.getReserve1();
        result = result * 59 + ($reserve1 == null ? 43 : $reserve1.hashCode());
        String $reserve2 = this.getReserve2();
        result = result * 59 + ($reserve2 == null ? 43 : $reserve2.hashCode());
        String $reserve3 = this.getReserve3();
        result = result * 59 + ($reserve3 == null ? 43 : $reserve3.hashCode());
        String $reserve4 = this.getReserve4();
        result = result * 59 + ($reserve4 == null ? 43 : $reserve4.hashCode());
        Integer $authFlag = this.getAuthFlag();
        result = result * 59 + ($authFlag == null ? 43 : ((Object)$authFlag).hashCode());
        return result;
    }

    public String toString() {
        return "Examinee(id=" + this.getId() + ", examineeId=" + this.getExamineeId() + ", examineeName=" + this.getExamineeName() + ", photograph=" + this.getPhotograph() + ", batchNum=" + this.getBatchNum() + ", arrangedCode=" + this.getArrangedCode() + ", gender=" + this.getGender() + ", birthday=" + this.getBirthday() + ", schoolName=" + this.getSchoolName() + ", cardId=" + this.getCardId() + ", paperCode=" + this.getPaperCode() + ", seatCode=" + this.getSeatCode() + ", loginIp=" + this.getLoginIp() + ", checkinState=" + this.getCheckinState() + ", examState=" + this.getExamState() + ", flowState=" + this.getFlowState() + ", resultFlag=" + this.getResultFlag() + ", flagMessage=" + this.getFlagMessage() + ", crcCode=" + this.getCrcCode() + ", speechLevel=" + this.getSpeechLevel() + ", enabled=" + this.getEnabled() + ", changedBatch=" + this.getChangedBatch() + ", uploadFlag=" + this.getUploadFlag() + ", password=" + this.getPassword() + ", origin=" + this.getOrigin() + ", identityFea=" + this.getIdentityFea() + ", headphoneID=" + this.getHeadphoneID() + ", reserve1=" + this.getReserve1() + ", reserve2=" + this.getReserve2() + ", reserve3=" + this.getReserve3() + ", reserve4=" + this.getReserve4() + ", authFlag=" + this.getAuthFlag() + ")";
    }
}

