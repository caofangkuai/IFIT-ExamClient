/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown=true)
public class MkStudentInfo {
    public String studentId;
    public String classId;
    public String studentCode;
    public String loginName;
    public String studentName;
    public String className;
    public String fullClassName;

    public String getStudentId() {
        return this.studentId;
    }

    public String getClassId() {
        return this.classId;
    }

    public String getStudentCode() {
        return this.studentCode;
    }

    public String getLoginName() {
        return this.loginName;
    }

    public String getStudentName() {
        return this.studentName;
    }

    public String getClassName() {
        return this.className;
    }

    public String getFullClassName() {
        return this.fullClassName;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setClassId(String classId) {
        this.classId = classId;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }

    public void setLoginName(String loginName) {
        this.loginName = loginName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public void setFullClassName(String fullClassName) {
        this.fullClassName = fullClassName;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MkStudentInfo)) {
            return false;
        }
        MkStudentInfo other = (MkStudentInfo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$studentId = this.getStudentId();
        String other$studentId = other.getStudentId();
        if (this$studentId == null ? other$studentId != null : !this$studentId.equals(other$studentId)) {
            return false;
        }
        String this$classId = this.getClassId();
        String other$classId = other.getClassId();
        if (this$classId == null ? other$classId != null : !this$classId.equals(other$classId)) {
            return false;
        }
        String this$studentCode = this.getStudentCode();
        String other$studentCode = other.getStudentCode();
        if (this$studentCode == null ? other$studentCode != null : !this$studentCode.equals(other$studentCode)) {
            return false;
        }
        String this$loginName = this.getLoginName();
        String other$loginName = other.getLoginName();
        if (this$loginName == null ? other$loginName != null : !this$loginName.equals(other$loginName)) {
            return false;
        }
        String this$studentName = this.getStudentName();
        String other$studentName = other.getStudentName();
        if (this$studentName == null ? other$studentName != null : !this$studentName.equals(other$studentName)) {
            return false;
        }
        String this$className = this.getClassName();
        String other$className = other.getClassName();
        if (this$className == null ? other$className != null : !this$className.equals(other$className)) {
            return false;
        }
        String this$fullClassName = this.getFullClassName();
        String other$fullClassName = other.getFullClassName();
        return !(this$fullClassName == null ? other$fullClassName != null : !this$fullClassName.equals(other$fullClassName));
    }

    protected boolean canEqual(Object other) {
        return other instanceof MkStudentInfo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $studentId = this.getStudentId();
        result = result * 59 + ($studentId == null ? 43 : $studentId.hashCode());
        String $classId = this.getClassId();
        result = result * 59 + ($classId == null ? 43 : $classId.hashCode());
        String $studentCode = this.getStudentCode();
        result = result * 59 + ($studentCode == null ? 43 : $studentCode.hashCode());
        String $loginName = this.getLoginName();
        result = result * 59 + ($loginName == null ? 43 : $loginName.hashCode());
        String $studentName = this.getStudentName();
        result = result * 59 + ($studentName == null ? 43 : $studentName.hashCode());
        String $className = this.getClassName();
        result = result * 59 + ($className == null ? 43 : $className.hashCode());
        String $fullClassName = this.getFullClassName();
        result = result * 59 + ($fullClassName == null ? 43 : $fullClassName.hashCode());
        return result;
    }

    public String toString() {
        return "MkStudentInfo(studentId=" + this.getStudentId() + ", classId=" + this.getClassId() + ", studentCode=" + this.getStudentCode() + ", loginName=" + this.getLoginName() + ", studentName=" + this.getStudentName() + ", className=" + this.getClassName() + ", fullClassName=" + this.getFullClassName() + ")";
    }
}

