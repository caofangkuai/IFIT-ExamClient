/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import java.io.Serializable;

public class MkStudentSysc
implements Serializable {
    private static final long serialVersionUID = -1343772897825152944L;
    private String studentCode;
    private String paperCode;
    private Integer clientState;
    private String clientTime;
    private Integer uploadFlag;
    private Integer currentFlag;

    public String getStudentCode() {
        return this.studentCode;
    }

    public String getPaperCode() {
        return this.paperCode;
    }

    public Integer getClientState() {
        return this.clientState;
    }

    public String getClientTime() {
        return this.clientTime;
    }

    public Integer getUploadFlag() {
        return this.uploadFlag;
    }

    public Integer getCurrentFlag() {
        return this.currentFlag;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }

    public void setPaperCode(String paperCode) {
        this.paperCode = paperCode;
    }

    public void setClientState(Integer clientState) {
        this.clientState = clientState;
    }

    public void setClientTime(String clientTime) {
        this.clientTime = clientTime;
    }

    public void setUploadFlag(Integer uploadFlag) {
        this.uploadFlag = uploadFlag;
    }

    public void setCurrentFlag(Integer currentFlag) {
        this.currentFlag = currentFlag;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MkStudentSysc)) {
            return false;
        }
        MkStudentSysc other = (MkStudentSysc)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$studentCode = this.getStudentCode();
        String other$studentCode = other.getStudentCode();
        if (this$studentCode == null ? other$studentCode != null : !this$studentCode.equals(other$studentCode)) {
            return false;
        }
        String this$paperCode = this.getPaperCode();
        String other$paperCode = other.getPaperCode();
        if (this$paperCode == null ? other$paperCode != null : !this$paperCode.equals(other$paperCode)) {
            return false;
        }
        Integer this$clientState = this.getClientState();
        Integer other$clientState = other.getClientState();
        if (this$clientState == null ? other$clientState != null : !((Object)this$clientState).equals(other$clientState)) {
            return false;
        }
        String this$clientTime = this.getClientTime();
        String other$clientTime = other.getClientTime();
        if (this$clientTime == null ? other$clientTime != null : !this$clientTime.equals(other$clientTime)) {
            return false;
        }
        Integer this$uploadFlag = this.getUploadFlag();
        Integer other$uploadFlag = other.getUploadFlag();
        if (this$uploadFlag == null ? other$uploadFlag != null : !((Object)this$uploadFlag).equals(other$uploadFlag)) {
            return false;
        }
        Integer this$currentFlag = this.getCurrentFlag();
        Integer other$currentFlag = other.getCurrentFlag();
        return !(this$currentFlag == null ? other$currentFlag != null : !((Object)this$currentFlag).equals(other$currentFlag));
    }

    protected boolean canEqual(Object other) {
        return other instanceof MkStudentSysc;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $studentCode = this.getStudentCode();
        result = result * 59 + ($studentCode == null ? 43 : $studentCode.hashCode());
        String $paperCode = this.getPaperCode();
        result = result * 59 + ($paperCode == null ? 43 : $paperCode.hashCode());
        Integer $clientState = this.getClientState();
        result = result * 59 + ($clientState == null ? 43 : ((Object)$clientState).hashCode());
        String $clientTime = this.getClientTime();
        result = result * 59 + ($clientTime == null ? 43 : $clientTime.hashCode());
        Integer $uploadFlag = this.getUploadFlag();
        result = result * 59 + ($uploadFlag == null ? 43 : ((Object)$uploadFlag).hashCode());
        Integer $currentFlag = this.getCurrentFlag();
        result = result * 59 + ($currentFlag == null ? 43 : ((Object)$currentFlag).hashCode());
        return result;
    }

    public String toString() {
        return "MkStudentSysc(studentCode=" + this.getStudentCode() + ", paperCode=" + this.getPaperCode() + ", clientState=" + this.getClientState() + ", clientTime=" + this.getClientTime() + ", uploadFlag=" + this.getUploadFlag() + ", currentFlag=" + this.getCurrentFlag() + ")";
    }
}

