/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import com.iflytek.utp.dao.pojo.ExamInfoTask;
import java.io.Serializable;

public class TaskInfoByConfigVo
implements Serializable {
    private static final long serialVersionUID = 3833334611725724256L;
    private String url;
    private ExamInfoTask examInfoTask;

    public String getUrl() {
        return this.url;
    }

    public ExamInfoTask getExamInfoTask() {
        return this.examInfoTask;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setExamInfoTask(ExamInfoTask examInfoTask) {
        this.examInfoTask = examInfoTask;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof TaskInfoByConfigVo)) {
            return false;
        }
        TaskInfoByConfigVo other = (TaskInfoByConfigVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$url = this.getUrl();
        String other$url = other.getUrl();
        if (this$url == null ? other$url != null : !this$url.equals(other$url)) {
            return false;
        }
        ExamInfoTask this$examInfoTask = this.getExamInfoTask();
        ExamInfoTask other$examInfoTask = other.getExamInfoTask();
        return !(this$examInfoTask == null ? other$examInfoTask != null : !((Object)this$examInfoTask).equals(other$examInfoTask));
    }

    protected boolean canEqual(Object other) {
        return other instanceof TaskInfoByConfigVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $url = this.getUrl();
        result = result * 59 + ($url == null ? 43 : $url.hashCode());
        ExamInfoTask $examInfoTask = this.getExamInfoTask();
        result = result * 59 + ($examInfoTask == null ? 43 : ((Object)$examInfoTask).hashCode());
        return result;
    }

    public String toString() {
        return "TaskInfoByConfigVo(url=" + this.getUrl() + ", examInfoTask=" + this.getExamInfoTask() + ")";
    }
}

