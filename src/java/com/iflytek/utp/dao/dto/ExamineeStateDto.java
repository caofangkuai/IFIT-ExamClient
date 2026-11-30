/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.dto;

import com.iflytek.utp.dao.pojo.ExamineeInfo;
import java.io.Serializable;
import java.util.List;

public class ExamineeStateDto
implements Serializable {
    private static final long serialVersionUID = -3469472465798429292L;
    private String taskId;
    private Integer type;
    private List<ExamineeInfo> examineeInfos;

    public String getTaskId() {
        return this.taskId;
    }

    public Integer getType() {
        return this.type;
    }

    public List<ExamineeInfo> getExamineeInfos() {
        return this.examineeInfos;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public void setExamineeInfos(List<ExamineeInfo> examineeInfos) {
        this.examineeInfos = examineeInfos;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ExamineeStateDto)) {
            return false;
        }
        ExamineeStateDto other = (ExamineeStateDto)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$taskId = this.getTaskId();
        String other$taskId = other.getTaskId();
        if (this$taskId == null ? other$taskId != null : !this$taskId.equals(other$taskId)) {
            return false;
        }
        Integer this$type = this.getType();
        Integer other$type = other.getType();
        if (this$type == null ? other$type != null : !((Object)this$type).equals(other$type)) {
            return false;
        }
        List<ExamineeInfo> this$examineeInfos = this.getExamineeInfos();
        List<ExamineeInfo> other$examineeInfos = other.getExamineeInfos();
        return !(this$examineeInfos == null ? other$examineeInfos != null : !((Object)this$examineeInfos).equals(other$examineeInfos));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ExamineeStateDto;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $taskId = this.getTaskId();
        result = result * 59 + ($taskId == null ? 43 : $taskId.hashCode());
        Integer $type = this.getType();
        result = result * 59 + ($type == null ? 43 : ((Object)$type).hashCode());
        List<ExamineeInfo> $examineeInfos = this.getExamineeInfos();
        result = result * 59 + ($examineeInfos == null ? 43 : ((Object)$examineeInfos).hashCode());
        return result;
    }

    public String toString() {
        return "ExamineeStateDto(taskId=" + this.getTaskId() + ", type=" + this.getType() + ", examineeInfos=" + this.getExamineeInfos() + ")";
    }
}

