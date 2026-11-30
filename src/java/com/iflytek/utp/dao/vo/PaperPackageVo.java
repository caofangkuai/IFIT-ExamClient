/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import com.iflytek.utp.dao.vo.PeriodBatchVo;
import java.io.Serializable;
import java.util.List;

public class PaperPackageVo
implements Serializable {
    private static final long serialVersionUID = 8916746565356160101L;
    private String paperGroupName;
    private int paperCount;
    private String beginTime;
    private String endTime;
    private String activeBeginTime;
    private String activeEndTime;
    private List<PeriodBatchVo> periodBatches;

    public String getPaperGroupName() {
        return this.paperGroupName;
    }

    public int getPaperCount() {
        return this.paperCount;
    }

    public String getBeginTime() {
        return this.beginTime;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public String getActiveBeginTime() {
        return this.activeBeginTime;
    }

    public String getActiveEndTime() {
        return this.activeEndTime;
    }

    public List<PeriodBatchVo> getPeriodBatches() {
        return this.periodBatches;
    }

    public void setPaperGroupName(String paperGroupName) {
        this.paperGroupName = paperGroupName;
    }

    public void setPaperCount(int paperCount) {
        this.paperCount = paperCount;
    }

    public void setBeginTime(String beginTime) {
        this.beginTime = beginTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public void setActiveBeginTime(String activeBeginTime) {
        this.activeBeginTime = activeBeginTime;
    }

    public void setActiveEndTime(String activeEndTime) {
        this.activeEndTime = activeEndTime;
    }

    public void setPeriodBatches(List<PeriodBatchVo> periodBatches) {
        this.periodBatches = periodBatches;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PaperPackageVo)) {
            return false;
        }
        PaperPackageVo other = (PaperPackageVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$paperGroupName = this.getPaperGroupName();
        String other$paperGroupName = other.getPaperGroupName();
        if (this$paperGroupName == null ? other$paperGroupName != null : !this$paperGroupName.equals(other$paperGroupName)) {
            return false;
        }
        if (this.getPaperCount() != other.getPaperCount()) {
            return false;
        }
        String this$beginTime = this.getBeginTime();
        String other$beginTime = other.getBeginTime();
        if (this$beginTime == null ? other$beginTime != null : !this$beginTime.equals(other$beginTime)) {
            return false;
        }
        String this$endTime = this.getEndTime();
        String other$endTime = other.getEndTime();
        if (this$endTime == null ? other$endTime != null : !this$endTime.equals(other$endTime)) {
            return false;
        }
        String this$activeBeginTime = this.getActiveBeginTime();
        String other$activeBeginTime = other.getActiveBeginTime();
        if (this$activeBeginTime == null ? other$activeBeginTime != null : !this$activeBeginTime.equals(other$activeBeginTime)) {
            return false;
        }
        String this$activeEndTime = this.getActiveEndTime();
        String other$activeEndTime = other.getActiveEndTime();
        if (this$activeEndTime == null ? other$activeEndTime != null : !this$activeEndTime.equals(other$activeEndTime)) {
            return false;
        }
        List<PeriodBatchVo> this$periodBatches = this.getPeriodBatches();
        List<PeriodBatchVo> other$periodBatches = other.getPeriodBatches();
        return !(this$periodBatches == null ? other$periodBatches != null : !((Object)this$periodBatches).equals(other$periodBatches));
    }

    protected boolean canEqual(Object other) {
        return other instanceof PaperPackageVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $paperGroupName = this.getPaperGroupName();
        result = result * 59 + ($paperGroupName == null ? 43 : $paperGroupName.hashCode());
        result = result * 59 + this.getPaperCount();
        String $beginTime = this.getBeginTime();
        result = result * 59 + ($beginTime == null ? 43 : $beginTime.hashCode());
        String $endTime = this.getEndTime();
        result = result * 59 + ($endTime == null ? 43 : $endTime.hashCode());
        String $activeBeginTime = this.getActiveBeginTime();
        result = result * 59 + ($activeBeginTime == null ? 43 : $activeBeginTime.hashCode());
        String $activeEndTime = this.getActiveEndTime();
        result = result * 59 + ($activeEndTime == null ? 43 : $activeEndTime.hashCode());
        List<PeriodBatchVo> $periodBatches = this.getPeriodBatches();
        result = result * 59 + ($periodBatches == null ? 43 : ((Object)$periodBatches).hashCode());
        return result;
    }

    public String toString() {
        return "PaperPackageVo(paperGroupName=" + this.getPaperGroupName() + ", paperCount=" + this.getPaperCount() + ", beginTime=" + this.getBeginTime() + ", endTime=" + this.getEndTime() + ", activeBeginTime=" + this.getActiveBeginTime() + ", activeEndTime=" + this.getActiveEndTime() + ", periodBatches=" + this.getPeriodBatches() + ")";
    }
}

