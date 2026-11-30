/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import com.iflytek.utp.dao.pojo.CheckReport;
import com.iflytek.utp.dao.vo.RunTimeSituationVo;
import java.util.List;

public class EnvExportJsonVo {
    private String planId;
    private String cityCode;
    private String areaCode;
    private String venueCode;
    private String roomCode;
    private Integer monitorType;
    private List<RunTimeSituationVo> runTimeSituationList;
    private List<CheckReport> checkReportList;

    public String getPlanId() {
        return this.planId;
    }

    public String getCityCode() {
        return this.cityCode;
    }

    public String getAreaCode() {
        return this.areaCode;
    }

    public String getVenueCode() {
        return this.venueCode;
    }

    public String getRoomCode() {
        return this.roomCode;
    }

    public Integer getMonitorType() {
        return this.monitorType;
    }

    public List<RunTimeSituationVo> getRunTimeSituationList() {
        return this.runTimeSituationList;
    }

    public List<CheckReport> getCheckReportList() {
        return this.checkReportList;
    }

    public void setPlanId(String planId) {
        this.planId = planId;
    }

    public void setCityCode(String cityCode) {
        this.cityCode = cityCode;
    }

    public void setAreaCode(String areaCode) {
        this.areaCode = areaCode;
    }

    public void setVenueCode(String venueCode) {
        this.venueCode = venueCode;
    }

    public void setRoomCode(String roomCode) {
        this.roomCode = roomCode;
    }

    public void setMonitorType(Integer monitorType) {
        this.monitorType = monitorType;
    }

    public void setRunTimeSituationList(List<RunTimeSituationVo> runTimeSituationList) {
        this.runTimeSituationList = runTimeSituationList;
    }

    public void setCheckReportList(List<CheckReport> checkReportList) {
        this.checkReportList = checkReportList;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof EnvExportJsonVo)) {
            return false;
        }
        EnvExportJsonVo other = (EnvExportJsonVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$planId = this.getPlanId();
        String other$planId = other.getPlanId();
        if (this$planId == null ? other$planId != null : !this$planId.equals(other$planId)) {
            return false;
        }
        String this$cityCode = this.getCityCode();
        String other$cityCode = other.getCityCode();
        if (this$cityCode == null ? other$cityCode != null : !this$cityCode.equals(other$cityCode)) {
            return false;
        }
        String this$areaCode = this.getAreaCode();
        String other$areaCode = other.getAreaCode();
        if (this$areaCode == null ? other$areaCode != null : !this$areaCode.equals(other$areaCode)) {
            return false;
        }
        String this$venueCode = this.getVenueCode();
        String other$venueCode = other.getVenueCode();
        if (this$venueCode == null ? other$venueCode != null : !this$venueCode.equals(other$venueCode)) {
            return false;
        }
        String this$roomCode = this.getRoomCode();
        String other$roomCode = other.getRoomCode();
        if (this$roomCode == null ? other$roomCode != null : !this$roomCode.equals(other$roomCode)) {
            return false;
        }
        Integer this$monitorType = this.getMonitorType();
        Integer other$monitorType = other.getMonitorType();
        if (this$monitorType == null ? other$monitorType != null : !((Object)this$monitorType).equals(other$monitorType)) {
            return false;
        }
        List<RunTimeSituationVo> this$runTimeSituationList = this.getRunTimeSituationList();
        List<RunTimeSituationVo> other$runTimeSituationList = other.getRunTimeSituationList();
        if (this$runTimeSituationList == null ? other$runTimeSituationList != null : !((Object)this$runTimeSituationList).equals(other$runTimeSituationList)) {
            return false;
        }
        List<CheckReport> this$checkReportList = this.getCheckReportList();
        List<CheckReport> other$checkReportList = other.getCheckReportList();
        return !(this$checkReportList == null ? other$checkReportList != null : !((Object)this$checkReportList).equals(other$checkReportList));
    }

    protected boolean canEqual(Object other) {
        return other instanceof EnvExportJsonVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $planId = this.getPlanId();
        result = result * 59 + ($planId == null ? 43 : $planId.hashCode());
        String $cityCode = this.getCityCode();
        result = result * 59 + ($cityCode == null ? 43 : $cityCode.hashCode());
        String $areaCode = this.getAreaCode();
        result = result * 59 + ($areaCode == null ? 43 : $areaCode.hashCode());
        String $venueCode = this.getVenueCode();
        result = result * 59 + ($venueCode == null ? 43 : $venueCode.hashCode());
        String $roomCode = this.getRoomCode();
        result = result * 59 + ($roomCode == null ? 43 : $roomCode.hashCode());
        Integer $monitorType = this.getMonitorType();
        result = result * 59 + ($monitorType == null ? 43 : ((Object)$monitorType).hashCode());
        List<RunTimeSituationVo> $runTimeSituationList = this.getRunTimeSituationList();
        result = result * 59 + ($runTimeSituationList == null ? 43 : ((Object)$runTimeSituationList).hashCode());
        List<CheckReport> $checkReportList = this.getCheckReportList();
        result = result * 59 + ($checkReportList == null ? 43 : ((Object)$checkReportList).hashCode());
        return result;
    }

    public String toString() {
        return "EnvExportJsonVo(planId=" + this.getPlanId() + ", cityCode=" + this.getCityCode() + ", areaCode=" + this.getAreaCode() + ", venueCode=" + this.getVenueCode() + ", roomCode=" + this.getRoomCode() + ", monitorType=" + this.getMonitorType() + ", runTimeSituationList=" + this.getRunTimeSituationList() + ", checkReportList=" + this.getCheckReportList() + ")";
    }
}

