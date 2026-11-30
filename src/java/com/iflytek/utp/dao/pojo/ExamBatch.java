/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import java.io.Serializable;

public class ExamBatch
implements Serializable {
    private static final long serialVersionUID = -2058838947711791094L;
    private int id;
    private String batchCode;
    private Integer batchNum;
    private int batchPeriod;
    private String batchName;
    private int batchState;
    private int batchType;
    private String allowLoginTime;
    private String beginTime;
    private String endTime;
    private String paperGroupCode;
    private String realExamTime;
    private String createTime;
    private Integer reserve1;
    private Integer reserve2;
    private String reserve3;
    private String reserve4;
    private String reserve5;
    private Integer countExamineeByBatchNum;

    public int getId() {
        return this.id;
    }

    public String getBatchCode() {
        return this.batchCode;
    }

    public Integer getBatchNum() {
        return this.batchNum;
    }

    public int getBatchPeriod() {
        return this.batchPeriod;
    }

    public String getBatchName() {
        return this.batchName;
    }

    public int getBatchState() {
        return this.batchState;
    }

    public int getBatchType() {
        return this.batchType;
    }

    public String getAllowLoginTime() {
        return this.allowLoginTime;
    }

    public String getBeginTime() {
        return this.beginTime;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public String getPaperGroupCode() {
        return this.paperGroupCode;
    }

    public String getRealExamTime() {
        return this.realExamTime;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public Integer getReserve1() {
        return this.reserve1;
    }

    public Integer getReserve2() {
        return this.reserve2;
    }

    public String getReserve3() {
        return this.reserve3;
    }

    public String getReserve4() {
        return this.reserve4;
    }

    public String getReserve5() {
        return this.reserve5;
    }

    public Integer getCountExamineeByBatchNum() {
        return this.countExamineeByBatchNum;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setBatchCode(String batchCode) {
        this.batchCode = batchCode;
    }

    public void setBatchNum(Integer batchNum) {
        this.batchNum = batchNum;
    }

    public void setBatchPeriod(int batchPeriod) {
        this.batchPeriod = batchPeriod;
    }

    public void setBatchName(String batchName) {
        this.batchName = batchName;
    }

    public void setBatchState(int batchState) {
        this.batchState = batchState;
    }

    public void setBatchType(int batchType) {
        this.batchType = batchType;
    }

    public void setAllowLoginTime(String allowLoginTime) {
        this.allowLoginTime = allowLoginTime;
    }

    public void setBeginTime(String beginTime) {
        this.beginTime = beginTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public void setPaperGroupCode(String paperGroupCode) {
        this.paperGroupCode = paperGroupCode;
    }

    public void setRealExamTime(String realExamTime) {
        this.realExamTime = realExamTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public void setReserve1(Integer reserve1) {
        this.reserve1 = reserve1;
    }

    public void setReserve2(Integer reserve2) {
        this.reserve2 = reserve2;
    }

    public void setReserve3(String reserve3) {
        this.reserve3 = reserve3;
    }

    public void setReserve4(String reserve4) {
        this.reserve4 = reserve4;
    }

    public void setReserve5(String reserve5) {
        this.reserve5 = reserve5;
    }

    public void setCountExamineeByBatchNum(Integer countExamineeByBatchNum) {
        this.countExamineeByBatchNum = countExamineeByBatchNum;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ExamBatch)) {
            return false;
        }
        ExamBatch other = (ExamBatch)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getId() != other.getId()) {
            return false;
        }
        String this$batchCode = this.getBatchCode();
        String other$batchCode = other.getBatchCode();
        if (this$batchCode == null ? other$batchCode != null : !this$batchCode.equals(other$batchCode)) {
            return false;
        }
        Integer this$batchNum = this.getBatchNum();
        Integer other$batchNum = other.getBatchNum();
        if (this$batchNum == null ? other$batchNum != null : !((Object)this$batchNum).equals(other$batchNum)) {
            return false;
        }
        if (this.getBatchPeriod() != other.getBatchPeriod()) {
            return false;
        }
        String this$batchName = this.getBatchName();
        String other$batchName = other.getBatchName();
        if (this$batchName == null ? other$batchName != null : !this$batchName.equals(other$batchName)) {
            return false;
        }
        if (this.getBatchState() != other.getBatchState()) {
            return false;
        }
        if (this.getBatchType() != other.getBatchType()) {
            return false;
        }
        String this$allowLoginTime = this.getAllowLoginTime();
        String other$allowLoginTime = other.getAllowLoginTime();
        if (this$allowLoginTime == null ? other$allowLoginTime != null : !this$allowLoginTime.equals(other$allowLoginTime)) {
            return false;
        }
        String this$beginTime = this.getBeginTime();
        String other$beginTime = other.getBeginTime();
        if (this$beginTime == null ? other$beginTime != null : !this$beginTime.equals(other$beginTime)) {
            return false;
        }
        String this$endTime = this.getEndTime();
        String other$endTime = other.getEndTime();
        if (this$endTime == null ? other$endTime != null : !this$endTime.equals(other$endTime)) {
            return false;
        }
        String this$paperGroupCode = this.getPaperGroupCode();
        String other$paperGroupCode = other.getPaperGroupCode();
        if (this$paperGroupCode == null ? other$paperGroupCode != null : !this$paperGroupCode.equals(other$paperGroupCode)) {
            return false;
        }
        String this$realExamTime = this.getRealExamTime();
        String other$realExamTime = other.getRealExamTime();
        if (this$realExamTime == null ? other$realExamTime != null : !this$realExamTime.equals(other$realExamTime)) {
            return false;
        }
        String this$createTime = this.getCreateTime();
        String other$createTime = other.getCreateTime();
        if (this$createTime == null ? other$createTime != null : !this$createTime.equals(other$createTime)) {
            return false;
        }
        Integer this$reserve1 = this.getReserve1();
        Integer other$reserve1 = other.getReserve1();
        if (this$reserve1 == null ? other$reserve1 != null : !((Object)this$reserve1).equals(other$reserve1)) {
            return false;
        }
        Integer this$reserve2 = this.getReserve2();
        Integer other$reserve2 = other.getReserve2();
        if (this$reserve2 == null ? other$reserve2 != null : !((Object)this$reserve2).equals(other$reserve2)) {
            return false;
        }
        String this$reserve3 = this.getReserve3();
        String other$reserve3 = other.getReserve3();
        if (this$reserve3 == null ? other$reserve3 != null : !this$reserve3.equals(other$reserve3)) {
            return false;
        }
        String this$reserve4 = this.getReserve4();
        String other$reserve4 = other.getReserve4();
        if (this$reserve4 == null ? other$reserve4 != null : !this$reserve4.equals(other$reserve4)) {
            return false;
        }
        String this$reserve5 = this.getReserve5();
        String other$reserve5 = other.getReserve5();
        if (this$reserve5 == null ? other$reserve5 != null : !this$reserve5.equals(other$reserve5)) {
            return false;
        }
        Integer this$countExamineeByBatchNum = this.getCountExamineeByBatchNum();
        Integer other$countExamineeByBatchNum = other.getCountExamineeByBatchNum();
        return !(this$countExamineeByBatchNum == null ? other$countExamineeByBatchNum != null : !((Object)this$countExamineeByBatchNum).equals(other$countExamineeByBatchNum));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ExamBatch;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getId();
        String $batchCode = this.getBatchCode();
        result = result * 59 + ($batchCode == null ? 43 : $batchCode.hashCode());
        Integer $batchNum = this.getBatchNum();
        result = result * 59 + ($batchNum == null ? 43 : ((Object)$batchNum).hashCode());
        result = result * 59 + this.getBatchPeriod();
        String $batchName = this.getBatchName();
        result = result * 59 + ($batchName == null ? 43 : $batchName.hashCode());
        result = result * 59 + this.getBatchState();
        result = result * 59 + this.getBatchType();
        String $allowLoginTime = this.getAllowLoginTime();
        result = result * 59 + ($allowLoginTime == null ? 43 : $allowLoginTime.hashCode());
        String $beginTime = this.getBeginTime();
        result = result * 59 + ($beginTime == null ? 43 : $beginTime.hashCode());
        String $endTime = this.getEndTime();
        result = result * 59 + ($endTime == null ? 43 : $endTime.hashCode());
        String $paperGroupCode = this.getPaperGroupCode();
        result = result * 59 + ($paperGroupCode == null ? 43 : $paperGroupCode.hashCode());
        String $realExamTime = this.getRealExamTime();
        result = result * 59 + ($realExamTime == null ? 43 : $realExamTime.hashCode());
        String $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : $createTime.hashCode());
        Integer $reserve1 = this.getReserve1();
        result = result * 59 + ($reserve1 == null ? 43 : ((Object)$reserve1).hashCode());
        Integer $reserve2 = this.getReserve2();
        result = result * 59 + ($reserve2 == null ? 43 : ((Object)$reserve2).hashCode());
        String $reserve3 = this.getReserve3();
        result = result * 59 + ($reserve3 == null ? 43 : $reserve3.hashCode());
        String $reserve4 = this.getReserve4();
        result = result * 59 + ($reserve4 == null ? 43 : $reserve4.hashCode());
        String $reserve5 = this.getReserve5();
        result = result * 59 + ($reserve5 == null ? 43 : $reserve5.hashCode());
        Integer $countExamineeByBatchNum = this.getCountExamineeByBatchNum();
        result = result * 59 + ($countExamineeByBatchNum == null ? 43 : ((Object)$countExamineeByBatchNum).hashCode());
        return result;
    }

    public String toString() {
        return "ExamBatch(id=" + this.getId() + ", batchCode=" + this.getBatchCode() + ", batchNum=" + this.getBatchNum() + ", batchPeriod=" + this.getBatchPeriod() + ", batchName=" + this.getBatchName() + ", batchState=" + this.getBatchState() + ", batchType=" + this.getBatchType() + ", allowLoginTime=" + this.getAllowLoginTime() + ", beginTime=" + this.getBeginTime() + ", endTime=" + this.getEndTime() + ", paperGroupCode=" + this.getPaperGroupCode() + ", realExamTime=" + this.getRealExamTime() + ", createTime=" + this.getCreateTime() + ", reserve1=" + this.getReserve1() + ", reserve2=" + this.getReserve2() + ", reserve3=" + this.getReserve3() + ", reserve4=" + this.getReserve4() + ", reserve5=" + this.getReserve5() + ", countExamineeByBatchNum=" + this.getCountExamineeByBatchNum() + ")";
    }
}

