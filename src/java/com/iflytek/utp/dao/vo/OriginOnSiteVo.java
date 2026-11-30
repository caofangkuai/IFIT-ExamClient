/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import com.iflytek.utp.dao.pojo.ExamineeInfo;
import java.io.Serializable;

public class OriginOnSiteVo
implements Serializable {
    private static final long serialVersionUID = 1091358975722273604L;
    private String taskId;
    private ExamineeInfo examineeInfo;

    public String getTaskId() {
        return this.taskId;
    }

    public ExamineeInfo getExamineeInfo() {
        return this.examineeInfo;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public void setExamineeInfo(ExamineeInfo examineeInfo) {
        this.examineeInfo = examineeInfo;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof OriginOnSiteVo)) {
            return false;
        }
        OriginOnSiteVo other = (OriginOnSiteVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$taskId = this.getTaskId();
        String other$taskId = other.getTaskId();
        if (this$taskId == null ? other$taskId != null : !this$taskId.equals(other$taskId)) {
            return false;
        }
        ExamineeInfo this$examineeInfo = this.getExamineeInfo();
        ExamineeInfo other$examineeInfo = other.getExamineeInfo();
        return !(this$examineeInfo == null ? other$examineeInfo != null : !((Object)this$examineeInfo).equals(other$examineeInfo));
    }

    protected boolean canEqual(Object other) {
        return other instanceof OriginOnSiteVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $taskId = this.getTaskId();
        result = result * 59 + ($taskId == null ? 43 : $taskId.hashCode());
        ExamineeInfo $examineeInfo = this.getExamineeInfo();
        result = result * 59 + ($examineeInfo == null ? 43 : ((Object)$examineeInfo).hashCode());
        return result;
    }

    public String toString() {
        return "OriginOnSiteVo(taskId=" + this.getTaskId() + ", examineeInfo=" + this.getExamineeInfo() + ")";
    }
}

