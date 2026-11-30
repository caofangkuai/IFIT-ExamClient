/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import com.iflytek.utp.dao.dto.AbsentDto;
import com.iflytek.utp.dao.dto.FailDto;
import com.iflytek.utp.dao.dto.OnSiteDto;
import com.iflytek.utp.dao.dto.RecoverDto;
import com.iflytek.utp.dao.dto.UnAudioDto;
import java.io.Serializable;
import java.util.List;

public class BatchReportPdfVo
implements Serializable {
    private static final long serialVersionUID = 3999954890095961766L;
    private List<FailDto> failList;
    private List<AbsentDto> absentList;
    private List<RecoverDto> recoverList;
    private List<UnAudioDto> unAudioList;
    private List<OnSiteDto> onSiteList;

    public List<FailDto> getFailList() {
        return this.failList;
    }

    public List<AbsentDto> getAbsentList() {
        return this.absentList;
    }

    public List<RecoverDto> getRecoverList() {
        return this.recoverList;
    }

    public List<UnAudioDto> getUnAudioList() {
        return this.unAudioList;
    }

    public List<OnSiteDto> getOnSiteList() {
        return this.onSiteList;
    }

    public void setFailList(List<FailDto> failList) {
        this.failList = failList;
    }

    public void setAbsentList(List<AbsentDto> absentList) {
        this.absentList = absentList;
    }

    public void setRecoverList(List<RecoverDto> recoverList) {
        this.recoverList = recoverList;
    }

    public void setUnAudioList(List<UnAudioDto> unAudioList) {
        this.unAudioList = unAudioList;
    }

    public void setOnSiteList(List<OnSiteDto> onSiteList) {
        this.onSiteList = onSiteList;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof BatchReportPdfVo)) {
            return false;
        }
        BatchReportPdfVo other = (BatchReportPdfVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        List<FailDto> this$failList = this.getFailList();
        List<FailDto> other$failList = other.getFailList();
        if (this$failList == null ? other$failList != null : !((Object)this$failList).equals(other$failList)) {
            return false;
        }
        List<AbsentDto> this$absentList = this.getAbsentList();
        List<AbsentDto> other$absentList = other.getAbsentList();
        if (this$absentList == null ? other$absentList != null : !((Object)this$absentList).equals(other$absentList)) {
            return false;
        }
        List<RecoverDto> this$recoverList = this.getRecoverList();
        List<RecoverDto> other$recoverList = other.getRecoverList();
        if (this$recoverList == null ? other$recoverList != null : !((Object)this$recoverList).equals(other$recoverList)) {
            return false;
        }
        List<UnAudioDto> this$unAudioList = this.getUnAudioList();
        List<UnAudioDto> other$unAudioList = other.getUnAudioList();
        if (this$unAudioList == null ? other$unAudioList != null : !((Object)this$unAudioList).equals(other$unAudioList)) {
            return false;
        }
        List<OnSiteDto> this$onSiteList = this.getOnSiteList();
        List<OnSiteDto> other$onSiteList = other.getOnSiteList();
        return !(this$onSiteList == null ? other$onSiteList != null : !((Object)this$onSiteList).equals(other$onSiteList));
    }

    protected boolean canEqual(Object other) {
        return other instanceof BatchReportPdfVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        List<FailDto> $failList = this.getFailList();
        result = result * 59 + ($failList == null ? 43 : ((Object)$failList).hashCode());
        List<AbsentDto> $absentList = this.getAbsentList();
        result = result * 59 + ($absentList == null ? 43 : ((Object)$absentList).hashCode());
        List<RecoverDto> $recoverList = this.getRecoverList();
        result = result * 59 + ($recoverList == null ? 43 : ((Object)$recoverList).hashCode());
        List<UnAudioDto> $unAudioList = this.getUnAudioList();
        result = result * 59 + ($unAudioList == null ? 43 : ((Object)$unAudioList).hashCode());
        List<OnSiteDto> $onSiteList = this.getOnSiteList();
        result = result * 59 + ($onSiteList == null ? 43 : ((Object)$onSiteList).hashCode());
        return result;
    }

    public String toString() {
        return "BatchReportPdfVo(failList=" + this.getFailList() + ", absentList=" + this.getAbsentList() + ", recoverList=" + this.getRecoverList() + ", unAudioList=" + this.getUnAudioList() + ", onSiteList=" + this.getOnSiteList() + ")";
    }
}

