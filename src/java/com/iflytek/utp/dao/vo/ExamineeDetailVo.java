/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import com.iflytek.utp.dao.pojo.ExamInfoTask;
import com.iflytek.utp.dao.pojo.ExamineeInfo;
import java.io.Serializable;
import java.util.List;

public class ExamineeDetailVo
implements Serializable {
    private static final long serialVersionUID = 82490576449291431L;
    private ExamineeInfo registerInfo;
    private ExamInfoTask examVenueInfo;
    private List<ExamineeInfo> stateCountList;

    public ExamineeInfo getRegisterInfo() {
        return this.registerInfo;
    }

    public ExamInfoTask getExamVenueInfo() {
        return this.examVenueInfo;
    }

    public List<ExamineeInfo> getStateCountList() {
        return this.stateCountList;
    }

    public void setRegisterInfo(ExamineeInfo registerInfo) {
        this.registerInfo = registerInfo;
    }

    public void setExamVenueInfo(ExamInfoTask examVenueInfo) {
        this.examVenueInfo = examVenueInfo;
    }

    public void setStateCountList(List<ExamineeInfo> stateCountList) {
        this.stateCountList = stateCountList;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ExamineeDetailVo)) {
            return false;
        }
        ExamineeDetailVo other = (ExamineeDetailVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        ExamineeInfo this$registerInfo = this.getRegisterInfo();
        ExamineeInfo other$registerInfo = other.getRegisterInfo();
        if (this$registerInfo == null ? other$registerInfo != null : !((Object)this$registerInfo).equals(other$registerInfo)) {
            return false;
        }
        ExamInfoTask this$examVenueInfo = this.getExamVenueInfo();
        ExamInfoTask other$examVenueInfo = other.getExamVenueInfo();
        if (this$examVenueInfo == null ? other$examVenueInfo != null : !((Object)this$examVenueInfo).equals(other$examVenueInfo)) {
            return false;
        }
        List<ExamineeInfo> this$stateCountList = this.getStateCountList();
        List<ExamineeInfo> other$stateCountList = other.getStateCountList();
        return !(this$stateCountList == null ? other$stateCountList != null : !((Object)this$stateCountList).equals(other$stateCountList));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ExamineeDetailVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        ExamineeInfo $registerInfo = this.getRegisterInfo();
        result = result * 59 + ($registerInfo == null ? 43 : ((Object)$registerInfo).hashCode());
        ExamInfoTask $examVenueInfo = this.getExamVenueInfo();
        result = result * 59 + ($examVenueInfo == null ? 43 : ((Object)$examVenueInfo).hashCode());
        List<ExamineeInfo> $stateCountList = this.getStateCountList();
        result = result * 59 + ($stateCountList == null ? 43 : ((Object)$stateCountList).hashCode());
        return result;
    }

    public String toString() {
        return "ExamineeDetailVo(registerInfo=" + this.getRegisterInfo() + ", examVenueInfo=" + this.getExamVenueInfo() + ", stateCountList=" + this.getStateCountList() + ")";
    }
}

