/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import com.iflytek.utp.dao.dto.AbnormalAbsentDto;
import com.iflytek.utp.dao.dto.AbnormalFailDto;
import com.iflytek.utp.dao.dto.ReExamAbsentListDto;
import com.iflytek.utp.dao.dto.ReExamFailDto;
import com.iflytek.utp.dao.dto.TaskOnSiteDto;
import com.iflytek.utp.dao.dto.TaskUnAudioDto;
import java.io.Serializable;
import java.util.List;
import java.util.Set;

public class TaskReportPdfVo
implements Serializable {
    private static final long serialVersionUID = 3999954890095961766L;
    private List<AbnormalFailDto> failList;
    private List<AbnormalAbsentDto> absentList;
    private List<ReExamFailDto> reExamFailList;
    private List<ReExamAbsentListDto> reExamAbsentListList;
    private List<TaskUnAudioDto> unAudioList;
    private List<TaskOnSiteDto> onSiteList;
    private Integer successCount;
    private Integer failCount;
    private Integer absentCount;
    private Integer enableExamineeCount;
    private Set<Integer> examedBatchSet;

    public List<AbnormalFailDto> getFailList() {
        return this.failList;
    }

    public List<AbnormalAbsentDto> getAbsentList() {
        return this.absentList;
    }

    public List<ReExamFailDto> getReExamFailList() {
        return this.reExamFailList;
    }

    public List<ReExamAbsentListDto> getReExamAbsentListList() {
        return this.reExamAbsentListList;
    }

    public List<TaskUnAudioDto> getUnAudioList() {
        return this.unAudioList;
    }

    public List<TaskOnSiteDto> getOnSiteList() {
        return this.onSiteList;
    }

    public Integer getSuccessCount() {
        return this.successCount;
    }

    public Integer getFailCount() {
        return this.failCount;
    }

    public Integer getAbsentCount() {
        return this.absentCount;
    }

    public Integer getEnableExamineeCount() {
        return this.enableExamineeCount;
    }

    public Set<Integer> getExamedBatchSet() {
        return this.examedBatchSet;
    }

    public void setFailList(List<AbnormalFailDto> failList) {
        this.failList = failList;
    }

    public void setAbsentList(List<AbnormalAbsentDto> absentList) {
        this.absentList = absentList;
    }

    public void setReExamFailList(List<ReExamFailDto> reExamFailList) {
        this.reExamFailList = reExamFailList;
    }

    public void setReExamAbsentListList(List<ReExamAbsentListDto> reExamAbsentListList) {
        this.reExamAbsentListList = reExamAbsentListList;
    }

    public void setUnAudioList(List<TaskUnAudioDto> unAudioList) {
        this.unAudioList = unAudioList;
    }

    public void setOnSiteList(List<TaskOnSiteDto> onSiteList) {
        this.onSiteList = onSiteList;
    }

    public void setSuccessCount(Integer successCount) {
        this.successCount = successCount;
    }

    public void setFailCount(Integer failCount) {
        this.failCount = failCount;
    }

    public void setAbsentCount(Integer absentCount) {
        this.absentCount = absentCount;
    }

    public void setEnableExamineeCount(Integer enableExamineeCount) {
        this.enableExamineeCount = enableExamineeCount;
    }

    public void setExamedBatchSet(Set<Integer> examedBatchSet) {
        this.examedBatchSet = examedBatchSet;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof TaskReportPdfVo)) {
            return false;
        }
        TaskReportPdfVo other = (TaskReportPdfVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        List<AbnormalFailDto> this$failList = this.getFailList();
        List<AbnormalFailDto> other$failList = other.getFailList();
        if (this$failList == null ? other$failList != null : !((Object)this$failList).equals(other$failList)) {
            return false;
        }
        List<AbnormalAbsentDto> this$absentList = this.getAbsentList();
        List<AbnormalAbsentDto> other$absentList = other.getAbsentList();
        if (this$absentList == null ? other$absentList != null : !((Object)this$absentList).equals(other$absentList)) {
            return false;
        }
        List<ReExamFailDto> this$reExamFailList = this.getReExamFailList();
        List<ReExamFailDto> other$reExamFailList = other.getReExamFailList();
        if (this$reExamFailList == null ? other$reExamFailList != null : !((Object)this$reExamFailList).equals(other$reExamFailList)) {
            return false;
        }
        List<ReExamAbsentListDto> this$reExamAbsentListList = this.getReExamAbsentListList();
        List<ReExamAbsentListDto> other$reExamAbsentListList = other.getReExamAbsentListList();
        if (this$reExamAbsentListList == null ? other$reExamAbsentListList != null : !((Object)this$reExamAbsentListList).equals(other$reExamAbsentListList)) {
            return false;
        }
        List<TaskUnAudioDto> this$unAudioList = this.getUnAudioList();
        List<TaskUnAudioDto> other$unAudioList = other.getUnAudioList();
        if (this$unAudioList == null ? other$unAudioList != null : !((Object)this$unAudioList).equals(other$unAudioList)) {
            return false;
        }
        List<TaskOnSiteDto> this$onSiteList = this.getOnSiteList();
        List<TaskOnSiteDto> other$onSiteList = other.getOnSiteList();
        if (this$onSiteList == null ? other$onSiteList != null : !((Object)this$onSiteList).equals(other$onSiteList)) {
            return false;
        }
        Integer this$successCount = this.getSuccessCount();
        Integer other$successCount = other.getSuccessCount();
        if (this$successCount == null ? other$successCount != null : !((Object)this$successCount).equals(other$successCount)) {
            return false;
        }
        Integer this$failCount = this.getFailCount();
        Integer other$failCount = other.getFailCount();
        if (this$failCount == null ? other$failCount != null : !((Object)this$failCount).equals(other$failCount)) {
            return false;
        }
        Integer this$absentCount = this.getAbsentCount();
        Integer other$absentCount = other.getAbsentCount();
        if (this$absentCount == null ? other$absentCount != null : !((Object)this$absentCount).equals(other$absentCount)) {
            return false;
        }
        Integer this$enableExamineeCount = this.getEnableExamineeCount();
        Integer other$enableExamineeCount = other.getEnableExamineeCount();
        if (this$enableExamineeCount == null ? other$enableExamineeCount != null : !((Object)this$enableExamineeCount).equals(other$enableExamineeCount)) {
            return false;
        }
        Set<Integer> this$examedBatchSet = this.getExamedBatchSet();
        Set<Integer> other$examedBatchSet = other.getExamedBatchSet();
        return !(this$examedBatchSet == null ? other$examedBatchSet != null : !((Object)this$examedBatchSet).equals(other$examedBatchSet));
    }

    protected boolean canEqual(Object other) {
        return other instanceof TaskReportPdfVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        List<AbnormalFailDto> $failList = this.getFailList();
        result = result * 59 + ($failList == null ? 43 : ((Object)$failList).hashCode());
        List<AbnormalAbsentDto> $absentList = this.getAbsentList();
        result = result * 59 + ($absentList == null ? 43 : ((Object)$absentList).hashCode());
        List<ReExamFailDto> $reExamFailList = this.getReExamFailList();
        result = result * 59 + ($reExamFailList == null ? 43 : ((Object)$reExamFailList).hashCode());
        List<ReExamAbsentListDto> $reExamAbsentListList = this.getReExamAbsentListList();
        result = result * 59 + ($reExamAbsentListList == null ? 43 : ((Object)$reExamAbsentListList).hashCode());
        List<TaskUnAudioDto> $unAudioList = this.getUnAudioList();
        result = result * 59 + ($unAudioList == null ? 43 : ((Object)$unAudioList).hashCode());
        List<TaskOnSiteDto> $onSiteList = this.getOnSiteList();
        result = result * 59 + ($onSiteList == null ? 43 : ((Object)$onSiteList).hashCode());
        Integer $successCount = this.getSuccessCount();
        result = result * 59 + ($successCount == null ? 43 : ((Object)$successCount).hashCode());
        Integer $failCount = this.getFailCount();
        result = result * 59 + ($failCount == null ? 43 : ((Object)$failCount).hashCode());
        Integer $absentCount = this.getAbsentCount();
        result = result * 59 + ($absentCount == null ? 43 : ((Object)$absentCount).hashCode());
        Integer $enableExamineeCount = this.getEnableExamineeCount();
        result = result * 59 + ($enableExamineeCount == null ? 43 : ((Object)$enableExamineeCount).hashCode());
        Set<Integer> $examedBatchSet = this.getExamedBatchSet();
        result = result * 59 + ($examedBatchSet == null ? 43 : ((Object)$examedBatchSet).hashCode());
        return result;
    }

    public String toString() {
        return "TaskReportPdfVo(failList=" + this.getFailList() + ", absentList=" + this.getAbsentList() + ", reExamFailList=" + this.getReExamFailList() + ", reExamAbsentListList=" + this.getReExamAbsentListList() + ", unAudioList=" + this.getUnAudioList() + ", onSiteList=" + this.getOnSiteList() + ", successCount=" + this.getSuccessCount() + ", failCount=" + this.getFailCount() + ", absentCount=" + this.getAbsentCount() + ", enableExamineeCount=" + this.getEnableExamineeCount() + ", examedBatchSet=" + this.getExamedBatchSet() + ")";
    }
}

