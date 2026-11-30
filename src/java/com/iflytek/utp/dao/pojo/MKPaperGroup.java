/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.iflytek.utp.dao.pojo.MkPaperInfo;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown=true)
public class MKPaperGroup {
    public String pinCode;
    public String pinCodeSign;
    public String paperStartTime;
    public String paperEndTime;
    public List<MkPaperInfo> paperList;

    public String getPinCode() {
        return this.pinCode;
    }

    public String getPinCodeSign() {
        return this.pinCodeSign;
    }

    public String getPaperStartTime() {
        return this.paperStartTime;
    }

    public String getPaperEndTime() {
        return this.paperEndTime;
    }

    public List<MkPaperInfo> getPaperList() {
        return this.paperList;
    }

    public void setPinCode(String pinCode) {
        this.pinCode = pinCode;
    }

    public void setPinCodeSign(String pinCodeSign) {
        this.pinCodeSign = pinCodeSign;
    }

    public void setPaperStartTime(String paperStartTime) {
        this.paperStartTime = paperStartTime;
    }

    public void setPaperEndTime(String paperEndTime) {
        this.paperEndTime = paperEndTime;
    }

    public void setPaperList(List<MkPaperInfo> paperList) {
        this.paperList = paperList;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MKPaperGroup)) {
            return false;
        }
        MKPaperGroup other = (MKPaperGroup)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$pinCode = this.getPinCode();
        String other$pinCode = other.getPinCode();
        if (this$pinCode == null ? other$pinCode != null : !this$pinCode.equals(other$pinCode)) {
            return false;
        }
        String this$pinCodeSign = this.getPinCodeSign();
        String other$pinCodeSign = other.getPinCodeSign();
        if (this$pinCodeSign == null ? other$pinCodeSign != null : !this$pinCodeSign.equals(other$pinCodeSign)) {
            return false;
        }
        String this$paperStartTime = this.getPaperStartTime();
        String other$paperStartTime = other.getPaperStartTime();
        if (this$paperStartTime == null ? other$paperStartTime != null : !this$paperStartTime.equals(other$paperStartTime)) {
            return false;
        }
        String this$paperEndTime = this.getPaperEndTime();
        String other$paperEndTime = other.getPaperEndTime();
        if (this$paperEndTime == null ? other$paperEndTime != null : !this$paperEndTime.equals(other$paperEndTime)) {
            return false;
        }
        List<MkPaperInfo> this$paperList = this.getPaperList();
        List<MkPaperInfo> other$paperList = other.getPaperList();
        return !(this$paperList == null ? other$paperList != null : !((Object)this$paperList).equals(other$paperList));
    }

    protected boolean canEqual(Object other) {
        return other instanceof MKPaperGroup;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $pinCode = this.getPinCode();
        result = result * 59 + ($pinCode == null ? 43 : $pinCode.hashCode());
        String $pinCodeSign = this.getPinCodeSign();
        result = result * 59 + ($pinCodeSign == null ? 43 : $pinCodeSign.hashCode());
        String $paperStartTime = this.getPaperStartTime();
        result = result * 59 + ($paperStartTime == null ? 43 : $paperStartTime.hashCode());
        String $paperEndTime = this.getPaperEndTime();
        result = result * 59 + ($paperEndTime == null ? 43 : $paperEndTime.hashCode());
        List<MkPaperInfo> $paperList = this.getPaperList();
        result = result * 59 + ($paperList == null ? 43 : ((Object)$paperList).hashCode());
        return result;
    }

    public String toString() {
        return "MKPaperGroup(pinCode=" + this.getPinCode() + ", pinCodeSign=" + this.getPinCodeSign() + ", paperStartTime=" + this.getPaperStartTime() + ", paperEndTime=" + this.getPaperEndTime() + ", paperList=" + this.getPaperList() + ")";
    }
}

