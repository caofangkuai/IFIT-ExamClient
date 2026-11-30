/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import com.iflytek.utp.dao.vo.EcpDetailsVo;
import com.iflytek.utp.dao.vo.MonitorDetailsVo;
import com.iflytek.utp.dao.vo.RunTimeSituationVo;
import java.io.Serializable;
import java.util.List;

public class EnviornmentCheckReportVo
implements Serializable {
    private static final long serialVersionUID = -631375691526592082L;
    private boolean isSuccessCheck;
    private List<RunTimeSituationVo> runTimeSituationList;
    private List<MonitorDetailsVo> monitorDetailsList;
    private List<EcpDetailsVo> ecpDetailsList;
    private String checkData;

    public boolean isSuccessCheck() {
        return this.isSuccessCheck;
    }

    public List<RunTimeSituationVo> getRunTimeSituationList() {
        return this.runTimeSituationList;
    }

    public List<MonitorDetailsVo> getMonitorDetailsList() {
        return this.monitorDetailsList;
    }

    public List<EcpDetailsVo> getEcpDetailsList() {
        return this.ecpDetailsList;
    }

    public String getCheckData() {
        return this.checkData;
    }

    public void setSuccessCheck(boolean isSuccessCheck) {
        this.isSuccessCheck = isSuccessCheck;
    }

    public void setRunTimeSituationList(List<RunTimeSituationVo> runTimeSituationList) {
        this.runTimeSituationList = runTimeSituationList;
    }

    public void setMonitorDetailsList(List<MonitorDetailsVo> monitorDetailsList) {
        this.monitorDetailsList = monitorDetailsList;
    }

    public void setEcpDetailsList(List<EcpDetailsVo> ecpDetailsList) {
        this.ecpDetailsList = ecpDetailsList;
    }

    public void setCheckData(String checkData) {
        this.checkData = checkData;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof EnviornmentCheckReportVo)) {
            return false;
        }
        EnviornmentCheckReportVo other = (EnviornmentCheckReportVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isSuccessCheck() != other.isSuccessCheck()) {
            return false;
        }
        List<RunTimeSituationVo> this$runTimeSituationList = this.getRunTimeSituationList();
        List<RunTimeSituationVo> other$runTimeSituationList = other.getRunTimeSituationList();
        if (this$runTimeSituationList == null ? other$runTimeSituationList != null : !((Object)this$runTimeSituationList).equals(other$runTimeSituationList)) {
            return false;
        }
        List<MonitorDetailsVo> this$monitorDetailsList = this.getMonitorDetailsList();
        List<MonitorDetailsVo> other$monitorDetailsList = other.getMonitorDetailsList();
        if (this$monitorDetailsList == null ? other$monitorDetailsList != null : !((Object)this$monitorDetailsList).equals(other$monitorDetailsList)) {
            return false;
        }
        List<EcpDetailsVo> this$ecpDetailsList = this.getEcpDetailsList();
        List<EcpDetailsVo> other$ecpDetailsList = other.getEcpDetailsList();
        if (this$ecpDetailsList == null ? other$ecpDetailsList != null : !((Object)this$ecpDetailsList).equals(other$ecpDetailsList)) {
            return false;
        }
        String this$checkData = this.getCheckData();
        String other$checkData = other.getCheckData();
        return !(this$checkData == null ? other$checkData != null : !this$checkData.equals(other$checkData));
    }

    protected boolean canEqual(Object other) {
        return other instanceof EnviornmentCheckReportVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isSuccessCheck() ? 79 : 97);
        List<RunTimeSituationVo> $runTimeSituationList = this.getRunTimeSituationList();
        result = result * 59 + ($runTimeSituationList == null ? 43 : ((Object)$runTimeSituationList).hashCode());
        List<MonitorDetailsVo> $monitorDetailsList = this.getMonitorDetailsList();
        result = result * 59 + ($monitorDetailsList == null ? 43 : ((Object)$monitorDetailsList).hashCode());
        List<EcpDetailsVo> $ecpDetailsList = this.getEcpDetailsList();
        result = result * 59 + ($ecpDetailsList == null ? 43 : ((Object)$ecpDetailsList).hashCode());
        String $checkData = this.getCheckData();
        result = result * 59 + ($checkData == null ? 43 : $checkData.hashCode());
        return result;
    }

    public String toString() {
        return "EnviornmentCheckReportVo(isSuccessCheck=" + this.isSuccessCheck() + ", runTimeSituationList=" + this.getRunTimeSituationList() + ", monitorDetailsList=" + this.getMonitorDetailsList() + ", ecpDetailsList=" + this.getEcpDetailsList() + ", checkData=" + this.getCheckData() + ")";
    }
}

