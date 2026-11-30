/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

public class RunTimeSituationVo {
    private String realExamTime;
    private Integer ecpCount;
    private String completRate;
    private Integer successExamCount;
    private Integer failExamCount;

    public String getRealExamTime() {
        return this.realExamTime;
    }

    public Integer getEcpCount() {
        return this.ecpCount;
    }

    public String getCompletRate() {
        return this.completRate;
    }

    public Integer getSuccessExamCount() {
        return this.successExamCount;
    }

    public Integer getFailExamCount() {
        return this.failExamCount;
    }

    public void setRealExamTime(String realExamTime) {
        this.realExamTime = realExamTime;
    }

    public void setEcpCount(Integer ecpCount) {
        this.ecpCount = ecpCount;
    }

    public void setCompletRate(String completRate) {
        this.completRate = completRate;
    }

    public void setSuccessExamCount(Integer successExamCount) {
        this.successExamCount = successExamCount;
    }

    public void setFailExamCount(Integer failExamCount) {
        this.failExamCount = failExamCount;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof RunTimeSituationVo)) {
            return false;
        }
        RunTimeSituationVo other = (RunTimeSituationVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$realExamTime = this.getRealExamTime();
        String other$realExamTime = other.getRealExamTime();
        if (this$realExamTime == null ? other$realExamTime != null : !this$realExamTime.equals(other$realExamTime)) {
            return false;
        }
        Integer this$ecpCount = this.getEcpCount();
        Integer other$ecpCount = other.getEcpCount();
        if (this$ecpCount == null ? other$ecpCount != null : !((Object)this$ecpCount).equals(other$ecpCount)) {
            return false;
        }
        String this$completRate = this.getCompletRate();
        String other$completRate = other.getCompletRate();
        if (this$completRate == null ? other$completRate != null : !this$completRate.equals(other$completRate)) {
            return false;
        }
        Integer this$successExamCount = this.getSuccessExamCount();
        Integer other$successExamCount = other.getSuccessExamCount();
        if (this$successExamCount == null ? other$successExamCount != null : !((Object)this$successExamCount).equals(other$successExamCount)) {
            return false;
        }
        Integer this$failExamCount = this.getFailExamCount();
        Integer other$failExamCount = other.getFailExamCount();
        return !(this$failExamCount == null ? other$failExamCount != null : !((Object)this$failExamCount).equals(other$failExamCount));
    }

    protected boolean canEqual(Object other) {
        return other instanceof RunTimeSituationVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $realExamTime = this.getRealExamTime();
        result = result * 59 + ($realExamTime == null ? 43 : $realExamTime.hashCode());
        Integer $ecpCount = this.getEcpCount();
        result = result * 59 + ($ecpCount == null ? 43 : ((Object)$ecpCount).hashCode());
        String $completRate = this.getCompletRate();
        result = result * 59 + ($completRate == null ? 43 : $completRate.hashCode());
        Integer $successExamCount = this.getSuccessExamCount();
        result = result * 59 + ($successExamCount == null ? 43 : ((Object)$successExamCount).hashCode());
        Integer $failExamCount = this.getFailExamCount();
        result = result * 59 + ($failExamCount == null ? 43 : ((Object)$failExamCount).hashCode());
        return result;
    }

    public String toString() {
        return "RunTimeSituationVo(realExamTime=" + this.getRealExamTime() + ", ecpCount=" + this.getEcpCount() + ", completRate=" + this.getCompletRate() + ", successExamCount=" + this.getSuccessExamCount() + ", failExamCount=" + this.getFailExamCount() + ")";
    }
}

