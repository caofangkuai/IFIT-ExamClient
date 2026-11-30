/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown=true)
public class MkTaskParams {
    public String startTime;
    public String endTime;
    public String keyword;
    public int status;
    public String classId;
    public int pageNum;
    public int pageSize;

    public String getStartTime() {
        return this.startTime;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public String getKeyword() {
        return this.keyword;
    }

    public int getStatus() {
        return this.status;
    }

    public String getClassId() {
        return this.classId;
    }

    public int getPageNum() {
        return this.pageNum;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setPageNum(int pageNum) {
        this.pageNum = pageNum;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MkTaskParams)) {
            return false;
        }
        MkTaskParams other = (MkTaskParams)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$startTime = this.getStartTime();
        String other$startTime = other.getStartTime();
        if (this$startTime == null ? other$startTime != null : !this$startTime.equals(other$startTime)) {
            return false;
        }
        String this$endTime = this.getEndTime();
        String other$endTime = other.getEndTime();
        if (this$endTime == null ? other$endTime != null : !this$endTime.equals(other$endTime)) {
            return false;
        }
        String this$keyword = this.getKeyword();
        String other$keyword = other.getKeyword();
        if (this$keyword == null ? other$keyword != null : !this$keyword.equals(other$keyword)) {
            return false;
        }
        if (this.getStatus() != other.getStatus()) {
            return false;
        }
        String this$classId = this.getClassId();
        String other$classId = other.getClassId();
        if (this$classId == null ? other$classId != null : !this$classId.equals(other$classId)) {
            return false;
        }
        if (this.getPageNum() != other.getPageNum()) {
            return false;
        }
        return this.getPageSize() == other.getPageSize();
    }

    protected boolean canEqual(Object other) {
        return other instanceof MkTaskParams;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $startTime = this.getStartTime();
        result = result * 59 + ($startTime == null ? 43 : $startTime.hashCode());
        String $endTime = this.getEndTime();
        result = result * 59 + ($endTime == null ? 43 : $endTime.hashCode());
        String $keyword = this.getKeyword();
        result = result * 59 + ($keyword == null ? 43 : $keyword.hashCode());
        result = result * 59 + this.getStatus();
        String $classId = this.getClassId();
        result = result * 59 + ($classId == null ? 43 : $classId.hashCode());
        result = result * 59 + this.getPageNum();
        result = result * 59 + this.getPageSize();
        return result;
    }

    public String toString() {
        return "MkTaskParams(startTime=" + this.getStartTime() + ", endTime=" + this.getEndTime() + ", keyword=" + this.getKeyword() + ", status=" + this.getStatus() + ", classId=" + this.getClassId() + ", pageNum=" + this.getPageNum() + ", pageSize=" + this.getPageSize() + ")";
    }
}

