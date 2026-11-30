/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import com.iflytek.utp.dao.pojo.ExamineeInfo;
import java.io.Serializable;
import java.util.List;

public class OriginOnSiteListVo
implements Serializable {
    private static final long serialVersionUID = 7493223851482854357L;
    private int originOnSiteCount;
    private List<ExamineeInfo> originOnSiteList;

    public int getOriginOnSiteCount() {
        return this.originOnSiteCount;
    }

    public List<ExamineeInfo> getOriginOnSiteList() {
        return this.originOnSiteList;
    }

    public void setOriginOnSiteCount(int originOnSiteCount) {
        this.originOnSiteCount = originOnSiteCount;
    }

    public void setOriginOnSiteList(List<ExamineeInfo> originOnSiteList) {
        this.originOnSiteList = originOnSiteList;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof OriginOnSiteListVo)) {
            return false;
        }
        OriginOnSiteListVo other = (OriginOnSiteListVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getOriginOnSiteCount() != other.getOriginOnSiteCount()) {
            return false;
        }
        List<ExamineeInfo> this$originOnSiteList = this.getOriginOnSiteList();
        List<ExamineeInfo> other$originOnSiteList = other.getOriginOnSiteList();
        return !(this$originOnSiteList == null ? other$originOnSiteList != null : !((Object)this$originOnSiteList).equals(other$originOnSiteList));
    }

    protected boolean canEqual(Object other) {
        return other instanceof OriginOnSiteListVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getOriginOnSiteCount();
        List<ExamineeInfo> $originOnSiteList = this.getOriginOnSiteList();
        result = result * 59 + ($originOnSiteList == null ? 43 : ((Object)$originOnSiteList).hashCode());
        return result;
    }

    public String toString() {
        return "OriginOnSiteListVo(originOnSiteCount=" + this.getOriginOnSiteCount() + ", originOnSiteList=" + this.getOriginOnSiteList() + ")";
    }
}

