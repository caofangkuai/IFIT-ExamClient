/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import java.io.Serializable;

public class CheckReport
implements Serializable {
    private static final long serialVersionUID = -1375460276971806797L;
    private String ecpKey;
    private Integer type;
    private Integer checkDogNum;
    private String seatCode;
    private String checkData;
    private String createTime;
    private String reserve1;
    private String reserve2;
    private Integer resultFlag;

    public String getEcpKey() {
        return this.ecpKey;
    }

    public Integer getType() {
        return this.type;
    }

    public Integer getCheckDogNum() {
        return this.checkDogNum;
    }

    public String getSeatCode() {
        return this.seatCode;
    }

    public String getCheckData() {
        return this.checkData;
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

    public Integer getResultFlag() {
        return this.resultFlag;
    }

    public void setEcpKey(String ecpKey) {
        this.ecpKey = ecpKey;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public void setCheckDogNum(Integer checkDogNum) {
        this.checkDogNum = checkDogNum;
    }

    public void setSeatCode(String seatCode) {
        this.seatCode = seatCode;
    }

    public void setCheckData(String checkData) {
        this.checkData = checkData;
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

    public void setResultFlag(Integer resultFlag) {
        this.resultFlag = resultFlag;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CheckReport)) {
            return false;
        }
        CheckReport other = (CheckReport)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$ecpKey = this.getEcpKey();
        String other$ecpKey = other.getEcpKey();
        if (this$ecpKey == null ? other$ecpKey != null : !this$ecpKey.equals(other$ecpKey)) {
            return false;
        }
        Integer this$type = this.getType();
        Integer other$type = other.getType();
        if (this$type == null ? other$type != null : !((Object)this$type).equals(other$type)) {
            return false;
        }
        Integer this$checkDogNum = this.getCheckDogNum();
        Integer other$checkDogNum = other.getCheckDogNum();
        if (this$checkDogNum == null ? other$checkDogNum != null : !((Object)this$checkDogNum).equals(other$checkDogNum)) {
            return false;
        }
        String this$seatCode = this.getSeatCode();
        String other$seatCode = other.getSeatCode();
        if (this$seatCode == null ? other$seatCode != null : !this$seatCode.equals(other$seatCode)) {
            return false;
        }
        String this$checkData = this.getCheckData();
        String other$checkData = other.getCheckData();
        if (this$checkData == null ? other$checkData != null : !this$checkData.equals(other$checkData)) {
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
        if (this$reserve2 == null ? other$reserve2 != null : !this$reserve2.equals(other$reserve2)) {
            return false;
        }
        Integer this$resultFlag = this.getResultFlag();
        Integer other$resultFlag = other.getResultFlag();
        return !(this$resultFlag == null ? other$resultFlag != null : !((Object)this$resultFlag).equals(other$resultFlag));
    }

    protected boolean canEqual(Object other) {
        return other instanceof CheckReport;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $ecpKey = this.getEcpKey();
        result = result * 59 + ($ecpKey == null ? 43 : $ecpKey.hashCode());
        Integer $type = this.getType();
        result = result * 59 + ($type == null ? 43 : ((Object)$type).hashCode());
        Integer $checkDogNum = this.getCheckDogNum();
        result = result * 59 + ($checkDogNum == null ? 43 : ((Object)$checkDogNum).hashCode());
        String $seatCode = this.getSeatCode();
        result = result * 59 + ($seatCode == null ? 43 : $seatCode.hashCode());
        String $checkData = this.getCheckData();
        result = result * 59 + ($checkData == null ? 43 : $checkData.hashCode());
        String $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : $createTime.hashCode());
        String $reserve1 = this.getReserve1();
        result = result * 59 + ($reserve1 == null ? 43 : $reserve1.hashCode());
        String $reserve2 = this.getReserve2();
        result = result * 59 + ($reserve2 == null ? 43 : $reserve2.hashCode());
        Integer $resultFlag = this.getResultFlag();
        result = result * 59 + ($resultFlag == null ? 43 : ((Object)$resultFlag).hashCode());
        return result;
    }

    public String toString() {
        return "CheckReport(ecpKey=" + this.getEcpKey() + ", type=" + this.getType() + ", checkDogNum=" + this.getCheckDogNum() + ", seatCode=" + this.getSeatCode() + ", checkData=" + this.getCheckData() + ", createTime=" + this.getCreateTime() + ", reserve1=" + this.getReserve1() + ", reserve2=" + this.getReserve2() + ", resultFlag=" + this.getResultFlag() + ")";
    }
}

