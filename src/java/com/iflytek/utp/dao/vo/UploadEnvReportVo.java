/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import com.iflytek.utp.dao.vo.CheckReportForm;
import com.iflytek.utp.dao.vo.EnviornmentCheckReportVo;

public class UploadEnvReportVo {
    private CheckReportForm areaInfo;
    private EnviornmentCheckReportVo checkReportInfo;

    public CheckReportForm getAreaInfo() {
        return this.areaInfo;
    }

    public EnviornmentCheckReportVo getCheckReportInfo() {
        return this.checkReportInfo;
    }

    public void setAreaInfo(CheckReportForm areaInfo) {
        this.areaInfo = areaInfo;
    }

    public void setCheckReportInfo(EnviornmentCheckReportVo checkReportInfo) {
        this.checkReportInfo = checkReportInfo;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof UploadEnvReportVo)) {
            return false;
        }
        UploadEnvReportVo other = (UploadEnvReportVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        CheckReportForm this$areaInfo = this.getAreaInfo();
        CheckReportForm other$areaInfo = other.getAreaInfo();
        if (this$areaInfo == null ? other$areaInfo != null : !((Object)this$areaInfo).equals(other$areaInfo)) {
            return false;
        }
        EnviornmentCheckReportVo this$checkReportInfo = this.getCheckReportInfo();
        EnviornmentCheckReportVo other$checkReportInfo = other.getCheckReportInfo();
        return !(this$checkReportInfo == null ? other$checkReportInfo != null : !((Object)this$checkReportInfo).equals(other$checkReportInfo));
    }

    protected boolean canEqual(Object other) {
        return other instanceof UploadEnvReportVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        CheckReportForm $areaInfo = this.getAreaInfo();
        result = result * 59 + ($areaInfo == null ? 43 : ((Object)$areaInfo).hashCode());
        EnviornmentCheckReportVo $checkReportInfo = this.getCheckReportInfo();
        result = result * 59 + ($checkReportInfo == null ? 43 : ((Object)$checkReportInfo).hashCode());
        return result;
    }

    public String toString() {
        return "UploadEnvReportVo(areaInfo=" + this.getAreaInfo() + ", checkReportInfo=" + this.getCheckReportInfo() + ")";
    }
}

