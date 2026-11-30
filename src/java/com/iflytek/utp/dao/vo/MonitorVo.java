/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import com.iflytek.utp.dao.pojo.ExamBatch;
import com.iflytek.utp.dao.pojo.ExamInfoTask;
import com.iflytek.utp.dao.pojo.PaperGroup;
import java.io.Serializable;

public class MonitorVo
implements Serializable {
    private static final long serialVersionUID = -4260882950279951795L;
    private ExamInfoTask examInfoTask;
    private ExamBatch examBatch;
    private int paperCount;
    private String taskName;
    private Integer curExamBatch;
    private Integer allExamCount;
    private PaperGroup paperGroup;

    public ExamInfoTask getExamInfoTask() {
        return this.examInfoTask;
    }

    public ExamBatch getExamBatch() {
        return this.examBatch;
    }

    public int getPaperCount() {
        return this.paperCount;
    }

    public String getTaskName() {
        return this.taskName;
    }

    public Integer getCurExamBatch() {
        return this.curExamBatch;
    }

    public Integer getAllExamCount() {
        return this.allExamCount;
    }

    public PaperGroup getPaperGroup() {
        return this.paperGroup;
    }

    public void setExamInfoTask(ExamInfoTask examInfoTask) {
        this.examInfoTask = examInfoTask;
    }

    public void setExamBatch(ExamBatch examBatch) {
        this.examBatch = examBatch;
    }

    public void setPaperCount(int paperCount) {
        this.paperCount = paperCount;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public void setCurExamBatch(Integer curExamBatch) {
        this.curExamBatch = curExamBatch;
    }

    public void setAllExamCount(Integer allExamCount) {
        this.allExamCount = allExamCount;
    }

    public void setPaperGroup(PaperGroup paperGroup) {
        this.paperGroup = paperGroup;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MonitorVo)) {
            return false;
        }
        MonitorVo other = (MonitorVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        ExamInfoTask this$examInfoTask = this.getExamInfoTask();
        ExamInfoTask other$examInfoTask = other.getExamInfoTask();
        if (this$examInfoTask == null ? other$examInfoTask != null : !((Object)this$examInfoTask).equals(other$examInfoTask)) {
            return false;
        }
        ExamBatch this$examBatch = this.getExamBatch();
        ExamBatch other$examBatch = other.getExamBatch();
        if (this$examBatch == null ? other$examBatch != null : !((Object)this$examBatch).equals(other$examBatch)) {
            return false;
        }
        if (this.getPaperCount() != other.getPaperCount()) {
            return false;
        }
        String this$taskName = this.getTaskName();
        String other$taskName = other.getTaskName();
        if (this$taskName == null ? other$taskName != null : !this$taskName.equals(other$taskName)) {
            return false;
        }
        Integer this$curExamBatch = this.getCurExamBatch();
        Integer other$curExamBatch = other.getCurExamBatch();
        if (this$curExamBatch == null ? other$curExamBatch != null : !((Object)this$curExamBatch).equals(other$curExamBatch)) {
            return false;
        }
        Integer this$allExamCount = this.getAllExamCount();
        Integer other$allExamCount = other.getAllExamCount();
        if (this$allExamCount == null ? other$allExamCount != null : !((Object)this$allExamCount).equals(other$allExamCount)) {
            return false;
        }
        PaperGroup this$paperGroup = this.getPaperGroup();
        PaperGroup other$paperGroup = other.getPaperGroup();
        return !(this$paperGroup == null ? other$paperGroup != null : !((Object)this$paperGroup).equals(other$paperGroup));
    }

    protected boolean canEqual(Object other) {
        return other instanceof MonitorVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        ExamInfoTask $examInfoTask = this.getExamInfoTask();
        result = result * 59 + ($examInfoTask == null ? 43 : ((Object)$examInfoTask).hashCode());
        ExamBatch $examBatch = this.getExamBatch();
        result = result * 59 + ($examBatch == null ? 43 : ((Object)$examBatch).hashCode());
        result = result * 59 + this.getPaperCount();
        String $taskName = this.getTaskName();
        result = result * 59 + ($taskName == null ? 43 : $taskName.hashCode());
        Integer $curExamBatch = this.getCurExamBatch();
        result = result * 59 + ($curExamBatch == null ? 43 : ((Object)$curExamBatch).hashCode());
        Integer $allExamCount = this.getAllExamCount();
        result = result * 59 + ($allExamCount == null ? 43 : ((Object)$allExamCount).hashCode());
        PaperGroup $paperGroup = this.getPaperGroup();
        result = result * 59 + ($paperGroup == null ? 43 : ((Object)$paperGroup).hashCode());
        return result;
    }

    public String toString() {
        return "MonitorVo(examInfoTask=" + this.getExamInfoTask() + ", examBatch=" + this.getExamBatch() + ", paperCount=" + this.getPaperCount() + ", taskName=" + this.getTaskName() + ", curExamBatch=" + this.getCurExamBatch() + ", allExamCount=" + this.getAllExamCount() + ", paperGroup=" + this.getPaperGroup() + ")";
    }
}

