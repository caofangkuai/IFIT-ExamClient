/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.dto;

import java.util.List;

public class OnlineTaskDto {
    private List<Integer> ids;
    private List<Integer> orgIds;
    private Integer planId;

    public List<Integer> getIds() {
        return this.ids;
    }

    public List<Integer> getOrgIds() {
        return this.orgIds;
    }

    public Integer getPlanId() {
        return this.planId;
    }

    public void setIds(List<Integer> ids) {
        this.ids = ids;
    }

    public void setOrgIds(List<Integer> orgIds) {
        this.orgIds = orgIds;
    }

    public void setPlanId(Integer planId) {
        this.planId = planId;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof OnlineTaskDto)) {
            return false;
        }
        OnlineTaskDto other = (OnlineTaskDto)o;
        if (!other.canEqual(this)) {
            return false;
        }
        List<Integer> this$ids = this.getIds();
        List<Integer> other$ids = other.getIds();
        if (this$ids == null ? other$ids != null : !((Object)this$ids).equals(other$ids)) {
            return false;
        }
        List<Integer> this$orgIds = this.getOrgIds();
        List<Integer> other$orgIds = other.getOrgIds();
        if (this$orgIds == null ? other$orgIds != null : !((Object)this$orgIds).equals(other$orgIds)) {
            return false;
        }
        Integer this$planId = this.getPlanId();
        Integer other$planId = other.getPlanId();
        return !(this$planId == null ? other$planId != null : !((Object)this$planId).equals(other$planId));
    }

    protected boolean canEqual(Object other) {
        return other instanceof OnlineTaskDto;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        List<Integer> $ids = this.getIds();
        result = result * 59 + ($ids == null ? 43 : ((Object)$ids).hashCode());
        List<Integer> $orgIds = this.getOrgIds();
        result = result * 59 + ($orgIds == null ? 43 : ((Object)$orgIds).hashCode());
        Integer $planId = this.getPlanId();
        result = result * 59 + ($planId == null ? 43 : ((Object)$planId).hashCode());
        return result;
    }

    public String toString() {
        return "OnlineTaskDto(ids=" + this.getIds() + ", orgIds=" + this.getOrgIds() + ", planId=" + this.getPlanId() + ")";
    }
}

