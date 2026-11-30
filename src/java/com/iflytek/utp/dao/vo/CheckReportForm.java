/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

public class CheckReportForm {
    private Integer planId;
    private String cityCode;
    private String cityName;
    private String areaCode;
    private String areaName;
    private String orgCode;
    private String orgName;
    private Integer examRoomId;
    private String examRoomName;
    private Integer monitorMachineType;

    public Integer getPlanId() {
        return this.planId;
    }

    public String getCityCode() {
        return this.cityCode;
    }

    public String getCityName() {
        return this.cityName;
    }

    public String getAreaCode() {
        return this.areaCode;
    }

    public String getAreaName() {
        return this.areaName;
    }

    public String getOrgCode() {
        return this.orgCode;
    }

    public String getOrgName() {
        return this.orgName;
    }

    public Integer getExamRoomId() {
        return this.examRoomId;
    }

    public String getExamRoomName() {
        return this.examRoomName;
    }

    public Integer getMonitorMachineType() {
        return this.monitorMachineType;
    }

    public void setPlanId(Integer planId) {
        this.planId = planId;
    }

    public void setCityCode(String cityCode) {
        this.cityCode = cityCode;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public void setAreaCode(String areaCode) {
        this.areaCode = areaCode;
    }

    public void setAreaName(String areaName) {
        this.areaName = areaName;
    }

    public void setOrgCode(String orgCode) {
        this.orgCode = orgCode;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public void setExamRoomId(Integer examRoomId) {
        this.examRoomId = examRoomId;
    }

    public void setExamRoomName(String examRoomName) {
        this.examRoomName = examRoomName;
    }

    public void setMonitorMachineType(Integer monitorMachineType) {
        this.monitorMachineType = monitorMachineType;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CheckReportForm)) {
            return false;
        }
        CheckReportForm other = (CheckReportForm)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$planId = this.getPlanId();
        Integer other$planId = other.getPlanId();
        if (this$planId == null ? other$planId != null : !((Object)this$planId).equals(other$planId)) {
            return false;
        }
        String this$cityCode = this.getCityCode();
        String other$cityCode = other.getCityCode();
        if (this$cityCode == null ? other$cityCode != null : !this$cityCode.equals(other$cityCode)) {
            return false;
        }
        String this$cityName = this.getCityName();
        String other$cityName = other.getCityName();
        if (this$cityName == null ? other$cityName != null : !this$cityName.equals(other$cityName)) {
            return false;
        }
        String this$areaCode = this.getAreaCode();
        String other$areaCode = other.getAreaCode();
        if (this$areaCode == null ? other$areaCode != null : !this$areaCode.equals(other$areaCode)) {
            return false;
        }
        String this$areaName = this.getAreaName();
        String other$areaName = other.getAreaName();
        if (this$areaName == null ? other$areaName != null : !this$areaName.equals(other$areaName)) {
            return false;
        }
        String this$orgCode = this.getOrgCode();
        String other$orgCode = other.getOrgCode();
        if (this$orgCode == null ? other$orgCode != null : !this$orgCode.equals(other$orgCode)) {
            return false;
        }
        String this$orgName = this.getOrgName();
        String other$orgName = other.getOrgName();
        if (this$orgName == null ? other$orgName != null : !this$orgName.equals(other$orgName)) {
            return false;
        }
        Integer this$examRoomId = this.getExamRoomId();
        Integer other$examRoomId = other.getExamRoomId();
        if (this$examRoomId == null ? other$examRoomId != null : !((Object)this$examRoomId).equals(other$examRoomId)) {
            return false;
        }
        String this$examRoomName = this.getExamRoomName();
        String other$examRoomName = other.getExamRoomName();
        if (this$examRoomName == null ? other$examRoomName != null : !this$examRoomName.equals(other$examRoomName)) {
            return false;
        }
        Integer this$monitorMachineType = this.getMonitorMachineType();
        Integer other$monitorMachineType = other.getMonitorMachineType();
        return !(this$monitorMachineType == null ? other$monitorMachineType != null : !((Object)this$monitorMachineType).equals(other$monitorMachineType));
    }

    protected boolean canEqual(Object other) {
        return other instanceof CheckReportForm;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $planId = this.getPlanId();
        result = result * 59 + ($planId == null ? 43 : ((Object)$planId).hashCode());
        String $cityCode = this.getCityCode();
        result = result * 59 + ($cityCode == null ? 43 : $cityCode.hashCode());
        String $cityName = this.getCityName();
        result = result * 59 + ($cityName == null ? 43 : $cityName.hashCode());
        String $areaCode = this.getAreaCode();
        result = result * 59 + ($areaCode == null ? 43 : $areaCode.hashCode());
        String $areaName = this.getAreaName();
        result = result * 59 + ($areaName == null ? 43 : $areaName.hashCode());
        String $orgCode = this.getOrgCode();
        result = result * 59 + ($orgCode == null ? 43 : $orgCode.hashCode());
        String $orgName = this.getOrgName();
        result = result * 59 + ($orgName == null ? 43 : $orgName.hashCode());
        Integer $examRoomId = this.getExamRoomId();
        result = result * 59 + ($examRoomId == null ? 43 : ((Object)$examRoomId).hashCode());
        String $examRoomName = this.getExamRoomName();
        result = result * 59 + ($examRoomName == null ? 43 : $examRoomName.hashCode());
        Integer $monitorMachineType = this.getMonitorMachineType();
        result = result * 59 + ($monitorMachineType == null ? 43 : ((Object)$monitorMachineType).hashCode());
        return result;
    }

    public String toString() {
        return "CheckReportForm(planId=" + this.getPlanId() + ", cityCode=" + this.getCityCode() + ", cityName=" + this.getCityName() + ", areaCode=" + this.getAreaCode() + ", areaName=" + this.getAreaName() + ", orgCode=" + this.getOrgCode() + ", orgName=" + this.getOrgName() + ", examRoomId=" + this.getExamRoomId() + ", examRoomName=" + this.getExamRoomName() + ", monitorMachineType=" + this.getMonitorMachineType() + ")";
    }
}

