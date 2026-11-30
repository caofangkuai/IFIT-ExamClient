/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

public class MkClassInfo {
    public String className;
    public String classId;
    public String PhaseCode;
    public String GradeCode;

    public String getClassName() {
        return this.className;
    }

    public String getClassId() {
        return this.classId;
    }

    public String getPhaseCode() {
        return this.PhaseCode;
    }

    public String getGradeCode() {
        return this.GradeCode;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setPhaseCode(String PhaseCode) {
        this.PhaseCode = PhaseCode;
    }

    public void setGradeCode(String GradeCode) {
        this.GradeCode = GradeCode;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MkClassInfo)) {
            return false;
        }
        MkClassInfo other = (MkClassInfo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$className = this.getClassName();
        String other$className = other.getClassName();
        if (this$className == null ? other$className != null : !this$className.equals(other$className)) {
            return false;
        }
        String this$classId = this.getClassId();
        String other$classId = other.getClassId();
        if (this$classId == null ? other$classId != null : !this$classId.equals(other$classId)) {
            return false;
        }
        String this$PhaseCode = this.getPhaseCode();
        String other$PhaseCode = other.getPhaseCode();
        if (this$PhaseCode == null ? other$PhaseCode != null : !this$PhaseCode.equals(other$PhaseCode)) {
            return false;
        }
        String this$GradeCode = this.getGradeCode();
        String other$GradeCode = other.getGradeCode();
        return !(this$GradeCode == null ? other$GradeCode != null : !this$GradeCode.equals(other$GradeCode));
    }

    protected boolean canEqual(Object other) {
        return other instanceof MkClassInfo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $className = this.getClassName();
        result = result * 59 + ($className == null ? 43 : $className.hashCode());
        String $classId = this.getClassId();
        result = result * 59 + ($classId == null ? 43 : $classId.hashCode());
        String $PhaseCode = this.getPhaseCode();
        result = result * 59 + ($PhaseCode == null ? 43 : $PhaseCode.hashCode());
        String $GradeCode = this.getGradeCode();
        result = result * 59 + ($GradeCode == null ? 43 : $GradeCode.hashCode());
        return result;
    }

    public String toString() {
        return "MkClassInfo(className=" + this.getClassName() + ", classId=" + this.getClassId() + ", PhaseCode=" + this.getPhaseCode() + ", GradeCode=" + this.getGradeCode() + ")";
    }
}

