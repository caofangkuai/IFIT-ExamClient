/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown=true)
public class MkPaperInfo {
    public String paperId;
    public String paperCode;
    public String paperName;
    public String contentPath;
    public String flowPath;
    public boolean cacheState;
    public String contentFileMd5;
    public int contentFileSize;

    public String getPaperId() {
        return this.paperId;
    }

    public String getPaperCode() {
        return this.paperCode;
    }

    public String getPaperName() {
        return this.paperName;
    }

    public String getContentPath() {
        return this.contentPath;
    }

    public String getFlowPath() {
        return this.flowPath;
    }

    public boolean isCacheState() {
        return this.cacheState;
    }

    public String getContentFileMd5() {
        return this.contentFileMd5;
    }

    public int getContentFileSize() {
        return this.contentFileSize;
    }

    public void setPaperId(String paperId) {
        this.paperId = paperId;
    }

    public void setPaperCode(String paperCode) {
        this.paperCode = paperCode;
    }

    public void setPaperName(String paperName) {
        this.paperName = paperName;
    }

    public void setContentPath(String contentPath) {
        this.contentPath = contentPath;
    }

    public void setFlowPath(String flowPath) {
        this.flowPath = flowPath;
    }

    public void setCacheState(boolean cacheState) {
        this.cacheState = cacheState;
    }

    public void setContentFileMd5(String contentFileMd5) {
        this.contentFileMd5 = contentFileMd5;
    }

    public void setContentFileSize(int contentFileSize) {
        this.contentFileSize = contentFileSize;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MkPaperInfo)) {
            return false;
        }
        MkPaperInfo other = (MkPaperInfo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$paperId = this.getPaperId();
        String other$paperId = other.getPaperId();
        if (this$paperId == null ? other$paperId != null : !this$paperId.equals(other$paperId)) {
            return false;
        }
        String this$paperCode = this.getPaperCode();
        String other$paperCode = other.getPaperCode();
        if (this$paperCode == null ? other$paperCode != null : !this$paperCode.equals(other$paperCode)) {
            return false;
        }
        String this$paperName = this.getPaperName();
        String other$paperName = other.getPaperName();
        if (this$paperName == null ? other$paperName != null : !this$paperName.equals(other$paperName)) {
            return false;
        }
        String this$contentPath = this.getContentPath();
        String other$contentPath = other.getContentPath();
        if (this$contentPath == null ? other$contentPath != null : !this$contentPath.equals(other$contentPath)) {
            return false;
        }
        String this$flowPath = this.getFlowPath();
        String other$flowPath = other.getFlowPath();
        if (this$flowPath == null ? other$flowPath != null : !this$flowPath.equals(other$flowPath)) {
            return false;
        }
        if (this.isCacheState() != other.isCacheState()) {
            return false;
        }
        String this$contentFileMd5 = this.getContentFileMd5();
        String other$contentFileMd5 = other.getContentFileMd5();
        if (this$contentFileMd5 == null ? other$contentFileMd5 != null : !this$contentFileMd5.equals(other$contentFileMd5)) {
            return false;
        }
        return this.getContentFileSize() == other.getContentFileSize();
    }

    protected boolean canEqual(Object other) {
        return other instanceof MkPaperInfo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $paperId = this.getPaperId();
        result = result * 59 + ($paperId == null ? 43 : $paperId.hashCode());
        String $paperCode = this.getPaperCode();
        result = result * 59 + ($paperCode == null ? 43 : $paperCode.hashCode());
        String $paperName = this.getPaperName();
        result = result * 59 + ($paperName == null ? 43 : $paperName.hashCode());
        String $contentPath = this.getContentPath();
        result = result * 59 + ($contentPath == null ? 43 : $contentPath.hashCode());
        String $flowPath = this.getFlowPath();
        result = result * 59 + ($flowPath == null ? 43 : $flowPath.hashCode());
        result = result * 59 + (this.isCacheState() ? 79 : 97);
        String $contentFileMd5 = this.getContentFileMd5();
        result = result * 59 + ($contentFileMd5 == null ? 43 : $contentFileMd5.hashCode());
        result = result * 59 + this.getContentFileSize();
        return result;
    }

    public String toString() {
        return "MkPaperInfo(paperId=" + this.getPaperId() + ", paperCode=" + this.getPaperCode() + ", paperName=" + this.getPaperName() + ", contentPath=" + this.getContentPath() + ", flowPath=" + this.getFlowPath() + ", cacheState=" + this.isCacheState() + ", contentFileMd5=" + this.getContentFileMd5() + ", contentFileSize=" + this.getContentFileSize() + ")";
    }
}

