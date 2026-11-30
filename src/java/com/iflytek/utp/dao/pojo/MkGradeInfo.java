/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

public class MkGradeInfo {
    public String gradeCode;
    public String gradeName;

    public String getGradeCode() {
        return this.gradeCode;
    }

    public String getGradeName() {
        return this.gradeName;
    }

    public void setGradeCode(String gradeCode) {
        this.gradeCode = gradeCode;
    }

    public void setGradeName(String gradeName) {
        this.gradeName = gradeName;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MkGradeInfo)) {
            return false;
        }
        MkGradeInfo other = (MkGradeInfo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$gradeCode = this.getGradeCode();
        String other$gradeCode = other.getGradeCode();
        if (this$gradeCode == null ? other$gradeCode != null : !this$gradeCode.equals(other$gradeCode)) {
            return false;
        }
        String this$gradeName = this.getGradeName();
        String other$gradeName = other.getGradeName();
        return !(this$gradeName == null ? other$gradeName != null : !this$gradeName.equals(other$gradeName));
    }

    protected boolean canEqual(Object other) {
        return other instanceof MkGradeInfo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $gradeCode = this.getGradeCode();
        result = result * 59 + ($gradeCode == null ? 43 : $gradeCode.hashCode());
        String $gradeName = this.getGradeName();
        result = result * 59 + ($gradeName == null ? 43 : $gradeName.hashCode());
        return result;
    }

    public String toString() {
        return "MkGradeInfo(gradeCode=" + this.getGradeCode() + ", gradeName=" + this.getGradeName() + ")";
    }
}

