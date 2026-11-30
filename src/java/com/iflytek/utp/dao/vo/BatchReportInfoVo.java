/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import com.iflytek.utp.dao.pojo.ExamineeInfo;
import com.iflytek.utp.dao.vo.BatchDetailVo;
import java.io.Serializable;
import java.util.List;

public class BatchReportInfoVo
implements Serializable {
    private BatchDetailVo batchStatusCount;
    private List<ExamineeInfo> failExamList;
    private List<ExamineeInfo> absentExamList;
    private List<ExamineeInfo> recoverExamList;
    private List<ExamineeInfo> audioAbnormalList;
    private List<ExamineeInfo> onSiteList;

    public BatchDetailVo getBatchStatusCount() {
        return this.batchStatusCount;
    }

    public List<ExamineeInfo> getFailExamList() {
        return this.failExamList;
    }

    public List<ExamineeInfo> getAbsentExamList() {
        return this.absentExamList;
    }

    public List<ExamineeInfo> getRecoverExamList() {
        return this.recoverExamList;
    }

    public List<ExamineeInfo> getAudioAbnormalList() {
        return this.audioAbnormalList;
    }

    public List<ExamineeInfo> getOnSiteList() {
        return this.onSiteList;
    }

    public void setBatchStatusCount(BatchDetailVo batchStatusCount) {
        this.batchStatusCount = batchStatusCount;
    }

    public void setFailExamList(List<ExamineeInfo> failExamList) {
        this.failExamList = failExamList;
    }

    public void setAbsentExamList(List<ExamineeInfo> absentExamList) {
        this.absentExamList = absentExamList;
    }

    public void setRecoverExamList(List<ExamineeInfo> recoverExamList) {
        this.recoverExamList = recoverExamList;
    }

    public void setAudioAbnormalList(List<ExamineeInfo> audioAbnormalList) {
        this.audioAbnormalList = audioAbnormalList;
    }

    public void setOnSiteList(List<ExamineeInfo> onSiteList) {
        this.onSiteList = onSiteList;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof BatchReportInfoVo)) {
            return false;
        }
        BatchReportInfoVo other = (BatchReportInfoVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        BatchDetailVo this$batchStatusCount = this.getBatchStatusCount();
        BatchDetailVo other$batchStatusCount = other.getBatchStatusCount();
        if (this$batchStatusCount == null ? other$batchStatusCount != null : !((Object)this$batchStatusCount).equals(other$batchStatusCount)) {
            return false;
        }
        List<ExamineeInfo> this$failExamList = this.getFailExamList();
        List<ExamineeInfo> other$failExamList = other.getFailExamList();
        if (this$failExamList == null ? other$failExamList != null : !((Object)this$failExamList).equals(other$failExamList)) {
            return false;
        }
        List<ExamineeInfo> this$absentExamList = this.getAbsentExamList();
        List<ExamineeInfo> other$absentExamList = other.getAbsentExamList();
        if (this$absentExamList == null ? other$absentExamList != null : !((Object)this$absentExamList).equals(other$absentExamList)) {
            return false;
        }
        List<ExamineeInfo> this$recoverExamList = this.getRecoverExamList();
        List<ExamineeInfo> other$recoverExamList = other.getRecoverExamList();
        if (this$recoverExamList == null ? other$recoverExamList != null : !((Object)this$recoverExamList).equals(other$recoverExamList)) {
            return false;
        }
        List<ExamineeInfo> this$audioAbnormalList = this.getAudioAbnormalList();
        List<ExamineeInfo> other$audioAbnormalList = other.getAudioAbnormalList();
        if (this$audioAbnormalList == null ? other$audioAbnormalList != null : !((Object)this$audioAbnormalList).equals(other$audioAbnormalList)) {
            return false;
        }
        List<ExamineeInfo> this$onSiteList = this.getOnSiteList();
        List<ExamineeInfo> other$onSiteList = other.getOnSiteList();
        return !(this$onSiteList == null ? other$onSiteList != null : !((Object)this$onSiteList).equals(other$onSiteList));
    }

    protected boolean canEqual(Object other) {
        return other instanceof BatchReportInfoVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        BatchDetailVo $batchStatusCount = this.getBatchStatusCount();
        result = result * 59 + ($batchStatusCount == null ? 43 : ((Object)$batchStatusCount).hashCode());
        List<ExamineeInfo> $failExamList = this.getFailExamList();
        result = result * 59 + ($failExamList == null ? 43 : ((Object)$failExamList).hashCode());
        List<ExamineeInfo> $absentExamList = this.getAbsentExamList();
        result = result * 59 + ($absentExamList == null ? 43 : ((Object)$absentExamList).hashCode());
        List<ExamineeInfo> $recoverExamList = this.getRecoverExamList();
        result = result * 59 + ($recoverExamList == null ? 43 : ((Object)$recoverExamList).hashCode());
        List<ExamineeInfo> $audioAbnormalList = this.getAudioAbnormalList();
        result = result * 59 + ($audioAbnormalList == null ? 43 : ((Object)$audioAbnormalList).hashCode());
        List<ExamineeInfo> $onSiteList = this.getOnSiteList();
        result = result * 59 + ($onSiteList == null ? 43 : ((Object)$onSiteList).hashCode());
        return result;
    }

    public String toString() {
        return "BatchReportInfoVo(batchStatusCount=" + this.getBatchStatusCount() + ", failExamList=" + this.getFailExamList() + ", absentExamList=" + this.getAbsentExamList() + ", recoverExamList=" + this.getRecoverExamList() + ", audioAbnormalList=" + this.getAudioAbnormalList() + ", onSiteList=" + this.getOnSiteList() + ")";
    }
}

