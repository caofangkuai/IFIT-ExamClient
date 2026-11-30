/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import java.io.Serializable;

public class StudentReportInfo
implements Serializable {
    private static final long serialVersionUID = 1803394421914844705L;
    private String ecpKey;
    private Integer seatCode;
    private String jumpUrl;
    private String createTime;
    private String reserve1;
    private String reserve2;

    public String getEcpKey() {
        return this.ecpKey;
    }

    public Integer getSeatCode() {
        return this.seatCode;
    }

    public String getJumpUrl() {
        return this.jumpUrl;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public String getReserve1() {
        return this.reserve1;
    }

    public String getReserve2() {
        return this.reserve2;
    }

    public void setEcpKey(String ecpKey) {
        this.ecpKey = ecpKey;
    }

    public void setSeatCode(Integer seatCode) {
        this.seatCode = seatCode;
    }

    public void setJumpUrl(String jumpUrl) {
        this.jumpUrl = jumpUrl;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public void setReserve1(String reserve1) {
        this.reserve1 = reserve1;
    }

    public void setReserve2(String reserve2) {
        this.reserve2 = reserve2;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof StudentReportInfo)) {
            return false;
        }
        StudentReportInfo other = (StudentReportInfo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$ecpKey = this.getEcpKey();
        String other$ecpKey = other.getEcpKey();
        if (this$ecpKey == null ? other$ecpKey != null : !this$ecpKey.equals(other$ecpKey)) {
            return false;
        }
        Integer this$seatCode = this.getSeatCode();
        Integer other$seatCode = other.getSeatCode();
        if (this$seatCode == null ? other$seatCode != null : !((Object)this$seatCode).equals(other$seatCode)) {
            return false;
        }
        String this$jumpUrl = this.getJumpUrl();
        String other$jumpUrl = other.getJumpUrl();
        if (this$jumpUrl == null ? other$jumpUrl != null : !this$jumpUrl.equals(other$jumpUrl)) {
            return false;
        }
        String this$createTime = this.getCreateTime();
        String other$createTime = other.getCreateTime();
        if (this$createTime == null ? other$createTime != null : !this$createTime.equals(other$createTime)) {
            return false;
        }
        String this$reserve1 = this.getReserve1();
        String other$reserve1 = other.getReserve1();
        if (this$reserve1 == null ? other$reserve1 != null : !this$reserve1.equals(other$reserve1)) {
            return false;
        }
        String this$reserve2 = this.getReserve2();
        String other$reserve2 = other.getReserve2();
        return !(this$reserve2 == null ? other$reserve2 != null : !this$reserve2.equals(other$reserve2));
    }

    protected boolean canEqual(Object other) {
        return other instanceof StudentReportInfo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $ecpKey = this.getEcpKey();
        result = result * 59 + ($ecpKey == null ? 43 : $ecpKey.hashCode());
        Integer $seatCode = this.getSeatCode();
        result = result * 59 + ($seatCode == null ? 43 : ((Object)$seatCode).hashCode());
        String $jumpUrl = this.getJumpUrl();
        result = result * 59 + ($jumpUrl == null ? 43 : $jumpUrl.hashCode());
        String $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : $createTime.hashCode());
        String $reserve1 = this.getReserve1();
        result = result * 59 + ($reserve1 == null ? 43 : $reserve1.hashCode());
        String $reserve2 = this.getReserve2();
        result = result * 59 + ($reserve2 == null ? 43 : $reserve2.hashCode());
        return result;
    }

    public String toString() {
        return "StudentReportInfo(ecpKey=" + this.getEcpKey() + ", seatCode=" + this.getSeatCode() + ", jumpUrl=" + this.getJumpUrl() + ", createTime=" + this.getCreateTime() + ", reserve1=" + this.getReserve1() + ", reserve2=" + this.getReserve2() + ")";
    }
}

