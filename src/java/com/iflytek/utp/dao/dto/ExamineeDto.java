/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.dto;

import java.io.Serializable;
import org.springframework.web.multipart.MultipartFile;

public class ExamineeDto
implements Serializable {
    private static final long serialVersionUID = -1133371083156528009L;
    private String taskId;
    private String ecpKey;
    private Integer ecpId;
    private String ecpRoomCode;
    private String batchIdentity;
    private String examineeId;
    private Integer batchNum;
    private Integer resumeFlag;
    private String checksum;
    private String loginIp;
    private Integer tempType;
    private Integer uploadFlag;
    private String answerName;
    private MultipartFile file;

    public String getTaskId() {
        return this.taskId;
    }

    public String getEcpKey() {
        return this.ecpKey;
    }

    public Integer getEcpId() {
        return this.ecpId;
    }

    public String getEcpRoomCode() {
        return this.ecpRoomCode;
    }

    public String getBatchIdentity() {
        return this.batchIdentity;
    }

    public String getExamineeId() {
        return this.examineeId;
    }

    public Integer getBatchNum() {
        return this.batchNum;
    }

    public Integer getResumeFlag() {
        return this.resumeFlag;
    }

    public String getChecksum() {
        return this.checksum;
    }

    public String getLoginIp() {
        return this.loginIp;
    }

    public Integer getTempType() {
        return this.tempType;
    }

    public Integer getUploadFlag() {
        return this.uploadFlag;
    }

    public String getAnswerName() {
        return this.answerName;
    }

    public MultipartFile getFile() {
        return this.file;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public void setEcpKey(String ecpKey) {
        this.ecpKey = ecpKey;
    }

    public void setEcpId(Integer ecpId) {
        this.ecpId = ecpId;
    }

    public void setEcpRoomCode(String ecpRoomCode) {
        this.ecpRoomCode = ecpRoomCode;
    }

    public void setBatchIdentity(String batchIdentity) {
        this.batchIdentity = batchIdentity;
    }

    public void setExamineeId(String examineeId) {
        this.examineeId = examineeId;
    }

    public void setBatchNum(Integer batchNum) {
        this.batchNum = batchNum;
    }

    public void setResumeFlag(Integer resumeFlag) {
        this.resumeFlag = resumeFlag;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public void setLoginIp(String loginIp) {
        this.loginIp = loginIp;
    }

    public void setTempType(Integer tempType) {
        this.tempType = tempType;
    }

    public void setUploadFlag(Integer uploadFlag) {
        this.uploadFlag = uploadFlag;
    }

    public void setAnswerName(String answerName) {
        this.answerName = answerName;
    }

    public void setFile(MultipartFile file) {
        this.file = file;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ExamineeDto)) {
            return false;
        }
        ExamineeDto other = (ExamineeDto)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$taskId = this.getTaskId();
        String other$taskId = other.getTaskId();
        if (this$taskId == null ? other$taskId != null : !this$taskId.equals(other$taskId)) {
            return false;
        }
        String this$ecpKey = this.getEcpKey();
        String other$ecpKey = other.getEcpKey();
        if (this$ecpKey == null ? other$ecpKey != null : !this$ecpKey.equals(other$ecpKey)) {
            return false;
        }
        Integer this$ecpId = this.getEcpId();
        Integer other$ecpId = other.getEcpId();
        if (this$ecpId == null ? other$ecpId != null : !((Object)this$ecpId).equals(other$ecpId)) {
            return false;
        }
        String this$ecpRoomCode = this.getEcpRoomCode();
        String other$ecpRoomCode = other.getEcpRoomCode();
        if (this$ecpRoomCode == null ? other$ecpRoomCode != null : !this$ecpRoomCode.equals(other$ecpRoomCode)) {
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
        Integer this$batchNum = this.getBatchNum();
        Integer other$batchNum = other.getBatchNum();
        if (this$batchNum == null ? other$batchNum != null : !((Object)this$batchNum).equals(other$batchNum)) {
            return false;
        }
        Integer this$resumeFlag = this.getResumeFlag();
        Integer other$resumeFlag = other.getResumeFlag();
        if (this$resumeFlag == null ? other$resumeFlag != null : !((Object)this$resumeFlag).equals(other$resumeFlag)) {
            return false;
        }
        String this$checksum = this.getChecksum();
        String other$checksum = other.getChecksum();
        if (this$checksum == null ? other$checksum != null : !this$checksum.equals(other$checksum)) {
            return false;
        }
        String this$loginIp = this.getLoginIp();
        String other$loginIp = other.getLoginIp();
        if (this$loginIp == null ? other$loginIp != null : !this$loginIp.equals(other$loginIp)) {
            return false;
        }
        Integer this$tempType = this.getTempType();
        Integer other$tempType = other.getTempType();
        if (this$tempType == null ? other$tempType != null : !((Object)this$tempType).equals(other$tempType)) {
            return false;
        }
        Integer this$uploadFlag = this.getUploadFlag();
        Integer other$uploadFlag = other.getUploadFlag();
        if (this$uploadFlag == null ? other$uploadFlag != null : !((Object)this$uploadFlag).equals(other$uploadFlag)) {
            return false;
        }
        String this$answerName = this.getAnswerName();
        String other$answerName = other.getAnswerName();
        if (this$answerName == null ? other$answerName != null : !this$answerName.equals(other$answerName)) {
            return false;
        }
        MultipartFile this$file = this.getFile();
        MultipartFile other$file = other.getFile();
        return !(this$file == null ? other$file != null : !this$file.equals(other$file));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ExamineeDto;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $taskId = this.getTaskId();
        result = result * 59 + ($taskId == null ? 43 : $taskId.hashCode());
        String $ecpKey = this.getEcpKey();
        result = result * 59 + ($ecpKey == null ? 43 : $ecpKey.hashCode());
        Integer $ecpId = this.getEcpId();
        result = result * 59 + ($ecpId == null ? 43 : ((Object)$ecpId).hashCode());
        String $ecpRoomCode = this.getEcpRoomCode();
        result = result * 59 + ($ecpRoomCode == null ? 43 : $ecpRoomCode.hashCode());
        String $batchIdentity = this.getBatchIdentity();
        result = result * 59 + ($batchIdentity == null ? 43 : $batchIdentity.hashCode());
        String $examineeId = this.getExamineeId();
        result = result * 59 + ($examineeId == null ? 43 : $examineeId.hashCode());
        Integer $batchNum = this.getBatchNum();
        result = result * 59 + ($batchNum == null ? 43 : ((Object)$batchNum).hashCode());
        Integer $resumeFlag = this.getResumeFlag();
        result = result * 59 + ($resumeFlag == null ? 43 : ((Object)$resumeFlag).hashCode());
        String $checksum = this.getChecksum();
        result = result * 59 + ($checksum == null ? 43 : $checksum.hashCode());
        String $loginIp = this.getLoginIp();
        result = result * 59 + ($loginIp == null ? 43 : $loginIp.hashCode());
        Integer $tempType = this.getTempType();
        result = result * 59 + ($tempType == null ? 43 : ((Object)$tempType).hashCode());
        Integer $uploadFlag = this.getUploadFlag();
        result = result * 59 + ($uploadFlag == null ? 43 : ((Object)$uploadFlag).hashCode());
        String $answerName = this.getAnswerName();
        result = result * 59 + ($answerName == null ? 43 : $answerName.hashCode());
        MultipartFile $file = this.getFile();
        result = result * 59 + ($file == null ? 43 : $file.hashCode());
        return result;
    }

    public String toString() {
        return "ExamineeDto(taskId=" + this.getTaskId() + ", ecpKey=" + this.getEcpKey() + ", ecpId=" + this.getEcpId() + ", ecpRoomCode=" + this.getEcpRoomCode() + ", batchIdentity=" + this.getBatchIdentity() + ", examineeId=" + this.getExamineeId() + ", batchNum=" + this.getBatchNum() + ", resumeFlag=" + this.getResumeFlag() + ", checksum=" + this.getChecksum() + ", loginIp=" + this.getLoginIp() + ", tempType=" + this.getTempType() + ", uploadFlag=" + this.getUploadFlag() + ", answerName=" + this.getAnswerName() + ", file=" + this.getFile() + ")";
    }
}

