/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import java.io.Serializable;

public class ProgressVo
implements Serializable {
    private static final long serialVersionUID = -6823291369494915630L;
    private long bytesRead = 0L;
    private long contentLength;
    private long items;
    private Integer status;
    private String percentProgress;

    public ProgressVo() {
        this.setPercentProgress("0.00%");
    }

    public String toString() {
        return "Progress{\u5df2\u8bfb\u53d6\u957f\u5ea6=" + this.bytesRead + ", \u603b\u957f\u5ea6=" + this.contentLength + ", items=" + this.items + '}';
    }

    public long getBytesRead() {
        return this.bytesRead;
    }

    public long getContentLength() {
        return this.contentLength;
    }

    public long getItems() {
        return this.items;
    }

    public Integer getStatus() {
        return this.status;
    }

    public String getPercentProgress() {
        return this.percentProgress;
    }

    public void setBytesRead(long bytesRead) {
        this.bytesRead = bytesRead;
    }

    public void setContentLength(long contentLength) {
        this.contentLength = contentLength;
    }

    public void setItems(long items) {
        this.items = items;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public void setPercentProgress(String percentProgress) {
        this.percentProgress = percentProgress;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ProgressVo)) {
            return false;
        }
        ProgressVo other = (ProgressVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getBytesRead() != other.getBytesRead()) {
            return false;
        }
        if (this.getContentLength() != other.getContentLength()) {
            return false;
        }
        if (this.getItems() != other.getItems()) {
            return false;
        }
        Integer this$status = this.getStatus();
        Integer other$status = other.getStatus();
        if (this$status == null ? other$status != null : !((Object)this$status).equals(other$status)) {
            return false;
        }
        String this$percentProgress = this.getPercentProgress();
        String other$percentProgress = other.getPercentProgress();
        return !(this$percentProgress == null ? other$percentProgress != null : !this$percentProgress.equals(other$percentProgress));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ProgressVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        long $bytesRead = this.getBytesRead();
        result = result * 59 + (int)($bytesRead >>> 32 ^ $bytesRead);
        long $contentLength = this.getContentLength();
        result = result * 59 + (int)($contentLength >>> 32 ^ $contentLength);
        long $items = this.getItems();
        result = result * 59 + (int)($items >>> 32 ^ $items);
        Integer $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : ((Object)$status).hashCode());
        String $percentProgress = this.getPercentProgress();
        result = result * 59 + ($percentProgress == null ? 43 : $percentProgress.hashCode());
        return result;
    }
}

