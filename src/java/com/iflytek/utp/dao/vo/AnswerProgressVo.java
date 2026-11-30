/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import java.io.Serializable;

public class AnswerProgressVo
implements Serializable {
    private static final long serialVersionUID = 9054294692222564081L;
    private String ecpKey;
    private Integer sectionIndex;
    private String sectionName;
    private String state;

    public String getEcpKey() {
        return this.ecpKey;
    }

    public Integer getSectionIndex() {
        return this.sectionIndex;
    }

    public String getSectionName() {
        return this.sectionName;
    }

    public String getState() {
        return this.state;
    }

    public void setEcpKey(String ecpKey) {
        this.ecpKey = ecpKey;
    }

    public void setSectionIndex(Integer sectionIndex) {
        this.sectionIndex = sectionIndex;
    }

    public void setSectionName(String sectionName) {
        this.sectionName = sectionName;
    }

    public void setState(String state) {
        this.state = state;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AnswerProgressVo)) {
            return false;
        }
        AnswerProgressVo other = (AnswerProgressVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$ecpKey = this.getEcpKey();
        String other$ecpKey = other.getEcpKey();
        if (this$ecpKey == null ? other$ecpKey != null : !this$ecpKey.equals(other$ecpKey)) {
            return false;
        }
        Integer this$sectionIndex = this.getSectionIndex();
        Integer other$sectionIndex = other.getSectionIndex();
        if (this$sectionIndex == null ? other$sectionIndex != null : !((Object)this$sectionIndex).equals(other$sectionIndex)) {
            return false;
        }
        String this$sectionName = this.getSectionName();
        String other$sectionName = other.getSectionName();
        if (this$sectionName == null ? other$sectionName != null : !this$sectionName.equals(other$sectionName)) {
            return false;
        }
        String this$state = this.getState();
        String other$state = other.getState();
        return !(this$state == null ? other$state != null : !this$state.equals(other$state));
    }

    protected boolean canEqual(Object other) {
        return other instanceof AnswerProgressVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $ecpKey = this.getEcpKey();
        result = result * 59 + ($ecpKey == null ? 43 : $ecpKey.hashCode());
        Integer $sectionIndex = this.getSectionIndex();
        result = result * 59 + ($sectionIndex == null ? 43 : ((Object)$sectionIndex).hashCode());
        String $sectionName = this.getSectionName();
        result = result * 59 + ($sectionName == null ? 43 : $sectionName.hashCode());
        String $state = this.getState();
        result = result * 59 + ($state == null ? 43 : $state.hashCode());
        return result;
    }

    public String toString() {
        return "AnswerProgressVo(ecpKey=" + this.getEcpKey() + ", sectionIndex=" + this.getSectionIndex() + ", sectionName=" + this.getSectionName() + ", state=" + this.getState() + ")";
    }
}

