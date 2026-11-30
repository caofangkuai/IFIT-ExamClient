/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import javax.validation.constraints.NotNull;

public class TaskDetailParams {
    @NotNull
    private String taskId;
    private Integer batchNum;
    private Integer examStatus;
    private Integer dealStatus;
    private Integer enabled;
    private String param1;
    private String param2;

    public String getTaskId() {
        return this.taskId;
    }

    public Integer getBatchNum() {
        return this.batchNum;
    }

    public Integer getExamStatus() {
        return this.examStatus;
    }

    public Integer getDealStatus() {
        return this.dealStatus;
    }

    public Integer getEnabled() {
        return this.enabled;
    }

    public String getParam1() {
        return this.param1;
    }

    public String getParam2() {
        return this.param2;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public void setBatchNum(Integer batchNum) {
        this.batchNum = batchNum;
    }

    public void setExamStatus(Integer examStatus) {
        this.examStatus = examStatus;
    }

    public void setDealStatus(Integer dealStatus) {
        this.dealStatus = dealStatus;
    }

    public void setEnabled(Integer enabled) {
        this.enabled = enabled;
    }

    public void setParam1(String param1) {
        this.param1 = param1;
    }

    public void setParam2(String param2) {
        this.param2 = param2;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof TaskDetailParams)) {
            return false;
        }
        TaskDetailParams other = (TaskDetailParams)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$taskId = this.getTaskId();
        String other$taskId = other.getTaskId();
        if (this$taskId == null ? other$taskId != null : !this$taskId.equals(other$taskId)) {
            return false;
        }
        Integer this$batchNum = this.getBatchNum();
        Integer other$batchNum = other.getBatchNum();
        if (this$batchNum == null ? other$batchNum != null : !((Object)this$batchNum).equals(other$batchNum)) {
            return false;
        }
        Integer this$examStatus = this.getExamStatus();
        Integer other$examStatus = other.getExamStatus();
        if (this$examStatus == null ? other$examStatus != null : !((Object)this$examStatus).equals(other$examStatus)) {
            return false;
        }
        Integer this$dealStatus = this.getDealStatus();
        Integer other$dealStatus = other.getDealStatus();
        if (this$dealStatus == null ? other$dealStatus != null : !((Object)this$dealStatus).equals(other$dealStatus)) {
            return false;
        }
        Integer this$enabled = this.getEnabled();
        Integer other$enabled = other.getEnabled();
        if (this$enabled == null ? other$enabled != null : !((Object)this$enabled).equals(other$enabled)) {
            return false;
        }
        String this$param1 = this.getParam1();
        String other$param1 = other.getParam1();
        if (this$param1 == null ? other$param1 != null : !this$param1.equals(other$param1)) {
            return false;
        }
        String this$param2 = this.getParam2();
        String other$param2 = other.getParam2();
        return !(this$param2 == null ? other$param2 != null : !this$param2.equals(other$param2));
    }

    protected boolean canEqual(Object other) {
        return other instanceof TaskDetailParams;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $taskId = this.getTaskId();
        result = result * 59 + ($taskId == null ? 43 : $taskId.hashCode());
        Integer $batchNum = this.getBatchNum();
        result = result * 59 + ($batchNum == null ? 43 : ((Object)$batchNum).hashCode());
        Integer $examStatus = this.getExamStatus();
        result = result * 59 + ($examStatus == null ? 43 : ((Object)$examStatus).hashCode());
        Integer $dealStatus = this.getDealStatus();
        result = result * 59 + ($dealStatus == null ? 43 : ((Object)$dealStatus).hashCode());
        Integer $enabled = this.getEnabled();
        result = result * 59 + ($enabled == null ? 43 : ((Object)$enabled).hashCode());
        String $param1 = this.getParam1();
        result = result * 59 + ($param1 == null ? 43 : $param1.hashCode());
        String $param2 = this.getParam2();
        result = result * 59 + ($param2 == null ? 43 : $param2.hashCode());
        return result;
    }

    public String toString() {
        return "TaskDetailParams(taskId=" + this.getTaskId() + ", batchNum=" + this.getBatchNum() + ", examStatus=" + this.getExamStatus() + ", dealStatus=" + this.getDealStatus() + ", enabled=" + this.getEnabled() + ", param1=" + this.getParam1() + ", param2=" + this.getParam2() + ")";
    }
}

