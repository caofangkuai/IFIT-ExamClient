/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import com.iflytek.utp.dao.pojo.ExamineeInfo;
import java.io.Serializable;
import java.util.List;

public class ExportAnsPackVo
implements Serializable {
    private static final long serialVersionUID = -8314277101404701110L;
    private Integer absentAnsPackCount;
    private List<ExamineeInfo> absentList;
    private Integer damagedAnsPackCount;
    private List<ExamineeInfo> damagedList;
    private Integer checkedAnsPackCount;
    private Integer allAnsPackCount;
    private Boolean success;
    private String answerPath;

    public Integer getAbsentAnsPackCount() {
        return this.absentAnsPackCount;
    }

    public List<ExamineeInfo> getAbsentList() {
        return this.absentList;
    }

    public Integer getDamagedAnsPackCount() {
        return this.damagedAnsPackCount;
    }

    public List<ExamineeInfo> getDamagedList() {
        return this.damagedList;
    }

    public Integer getCheckedAnsPackCount() {
        return this.checkedAnsPackCount;
    }

    public Integer getAllAnsPackCount() {
        return this.allAnsPackCount;
    }

    public Boolean getSuccess() {
        return this.success;
    }

    public String getAnswerPath() {
        return this.answerPath;
    }

    public void setAbsentAnsPackCount(Integer absentAnsPackCount) {
        this.absentAnsPackCount = absentAnsPackCount;
    }

    public void setAbsentList(List<ExamineeInfo> absentList) {
        this.absentList = absentList;
    }

    public void setDamagedAnsPackCount(Integer damagedAnsPackCount) {
        this.damagedAnsPackCount = damagedAnsPackCount;
    }

    public void setDamagedList(List<ExamineeInfo> damagedList) {
        this.damagedList = damagedList;
    }

    public void setCheckedAnsPackCount(Integer checkedAnsPackCount) {
        this.checkedAnsPackCount = checkedAnsPackCount;
    }

    public void setAllAnsPackCount(Integer allAnsPackCount) {
        this.allAnsPackCount = allAnsPackCount;
    }

    public void setSuccess(Boolean success) {
        this.success = success;
    }

    public void setAnswerPath(String answerPath) {
        this.answerPath = answerPath;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ExportAnsPackVo)) {
            return false;
        }
        ExportAnsPackVo other = (ExportAnsPackVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$absentAnsPackCount = this.getAbsentAnsPackCount();
        Integer other$absentAnsPackCount = other.getAbsentAnsPackCount();
        if (this$absentAnsPackCount == null ? other$absentAnsPackCount != null : !((Object)this$absentAnsPackCount).equals(other$absentAnsPackCount)) {
            return false;
        }
        List<ExamineeInfo> this$absentList = this.getAbsentList();
        List<ExamineeInfo> other$absentList = other.getAbsentList();
        if (this$absentList == null ? other$absentList != null : !((Object)this$absentList).equals(other$absentList)) {
            return false;
        }
        Integer this$damagedAnsPackCount = this.getDamagedAnsPackCount();
        Integer other$damagedAnsPackCount = other.getDamagedAnsPackCount();
        if (this$damagedAnsPackCount == null ? other$damagedAnsPackCount != null : !((Object)this$damagedAnsPackCount).equals(other$damagedAnsPackCount)) {
            return false;
        }
        List<ExamineeInfo> this$damagedList = this.getDamagedList();
        List<ExamineeInfo> other$damagedList = other.getDamagedList();
        if (this$damagedList == null ? other$damagedList != null : !((Object)this$damagedList).equals(other$damagedList)) {
            return false;
        }
        Integer this$checkedAnsPackCount = this.getCheckedAnsPackCount();
        Integer other$checkedAnsPackCount = other.getCheckedAnsPackCount();
        if (this$checkedAnsPackCount == null ? other$checkedAnsPackCount != null : !((Object)this$checkedAnsPackCount).equals(other$checkedAnsPackCount)) {
            return false;
        }
        Integer this$allAnsPackCount = this.getAllAnsPackCount();
        Integer other$allAnsPackCount = other.getAllAnsPackCount();
        if (this$allAnsPackCount == null ? other$allAnsPackCount != null : !((Object)this$allAnsPackCount).equals(other$allAnsPackCount)) {
            return false;
        }
        Boolean this$success = this.getSuccess();
        Boolean other$success = other.getSuccess();
        if (this$success == null ? other$success != null : !((Object)this$success).equals(other$success)) {
            return false;
        }
        String this$answerPath = this.getAnswerPath();
        String other$answerPath = other.getAnswerPath();
        return !(this$answerPath == null ? other$answerPath != null : !this$answerPath.equals(other$answerPath));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ExportAnsPackVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $absentAnsPackCount = this.getAbsentAnsPackCount();
        result = result * 59 + ($absentAnsPackCount == null ? 43 : ((Object)$absentAnsPackCount).hashCode());
        List<ExamineeInfo> $absentList = this.getAbsentList();
        result = result * 59 + ($absentList == null ? 43 : ((Object)$absentList).hashCode());
        Integer $damagedAnsPackCount = this.getDamagedAnsPackCount();
        result = result * 59 + ($damagedAnsPackCount == null ? 43 : ((Object)$damagedAnsPackCount).hashCode());
        List<ExamineeInfo> $damagedList = this.getDamagedList();
        result = result * 59 + ($damagedList == null ? 43 : ((Object)$damagedList).hashCode());
        Integer $checkedAnsPackCount = this.getCheckedAnsPackCount();
        result = result * 59 + ($checkedAnsPackCount == null ? 43 : ((Object)$checkedAnsPackCount).hashCode());
        Integer $allAnsPackCount = this.getAllAnsPackCount();
        result = result * 59 + ($allAnsPackCount == null ? 43 : ((Object)$allAnsPackCount).hashCode());
        Boolean $success = this.getSuccess();
        result = result * 59 + ($success == null ? 43 : ((Object)$success).hashCode());
        String $answerPath = this.getAnswerPath();
        result = result * 59 + ($answerPath == null ? 43 : $answerPath.hashCode());
        return result;
    }

    public String toString() {
        return "ExportAnsPackVo(absentAnsPackCount=" + this.getAbsentAnsPackCount() + ", absentList=" + this.getAbsentList() + ", damagedAnsPackCount=" + this.getDamagedAnsPackCount() + ", damagedList=" + this.getDamagedList() + ", checkedAnsPackCount=" + this.getCheckedAnsPackCount() + ", allAnsPackCount=" + this.getAllAnsPackCount() + ", success=" + this.getSuccess() + ", answerPath=" + this.getAnswerPath() + ")";
    }
}

