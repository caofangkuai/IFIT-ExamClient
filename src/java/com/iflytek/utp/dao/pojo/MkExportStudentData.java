/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import com.iflytek.utp.dao.pojo.MkStudentSysc;
import java.io.Serializable;
import java.util.List;

public class MkExportStudentData
implements Serializable {
    private static final long serialVersionUID = -1343772897866652911L;
    private String taskId;
    private String taskName;
    private String answerPath;
    private String clientVersion;
    private String clientType;
    private String groupId;
    private Integer groupFileSerial;
    private Integer groupFileCount;
    private String downloadTime;
    private Boolean taskDb3;
    private List<MkStudentSysc> studentList;

    public String getTaskId() {
        return this.taskId;
    }

    public String getTaskName() {
        return this.taskName;
    }

    public String getAnswerPath() {
        return this.answerPath;
    }

    public String getClientVersion() {
        return this.clientVersion;
    }

    public String getClientType() {
        return this.clientType;
    }

    public String getGroupId() {
        return this.groupId;
    }

    public Integer getGroupFileSerial() {
        return this.groupFileSerial;
    }

    public Integer getGroupFileCount() {
        return this.groupFileCount;
    }

    public String getDownloadTime() {
        return this.downloadTime;
    }

    public Boolean getTaskDb3() {
        return this.taskDb3;
    }

    public List<MkStudentSysc> getStudentList() {
        return this.studentList;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public void setTaskName(String taskName) {
        this.taskName = taskName;
    }

    public void setAnswerPath(String answerPath) {
        this.answerPath = answerPath;
    }

    public void setClientVersion(String clientVersion) {
        this.clientVersion = clientVersion;
    }

    public void setClientType(String clientType) {
        this.clientType = clientType;
    }

    public void setGroupId(String groupId) {
        this.groupId = groupId;
    }

    public void setGroupFileSerial(Integer groupFileSerial) {
        this.groupFileSerial = groupFileSerial;
    }

    public void setGroupFileCount(Integer groupFileCount) {
        this.groupFileCount = groupFileCount;
    }

    public void setDownloadTime(String downloadTime) {
        this.downloadTime = downloadTime;
    }

    public void setTaskDb3(Boolean taskDb3) {
        this.taskDb3 = taskDb3;
    }

    public void setStudentList(List<MkStudentSysc> studentList) {
        this.studentList = studentList;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MkExportStudentData)) {
            return false;
        }
        MkExportStudentData other = (MkExportStudentData)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$taskId = this.getTaskId();
        String other$taskId = other.getTaskId();
        if (this$taskId == null ? other$taskId != null : !this$taskId.equals(other$taskId)) {
            return false;
        }
        String this$taskName = this.getTaskName();
        String other$taskName = other.getTaskName();
        if (this$taskName == null ? other$taskName != null : !this$taskName.equals(other$taskName)) {
            return false;
        }
        String this$answerPath = this.getAnswerPath();
        String other$answerPath = other.getAnswerPath();
        if (this$answerPath == null ? other$answerPath != null : !this$answerPath.equals(other$answerPath)) {
            return false;
        }
        String this$clientVersion = this.getClientVersion();
        String other$clientVersion = other.getClientVersion();
        if (this$clientVersion == null ? other$clientVersion != null : !this$clientVersion.equals(other$clientVersion)) {
            return false;
        }
        String this$clientType = this.getClientType();
        String other$clientType = other.getClientType();
        if (this$clientType == null ? other$clientType != null : !this$clientType.equals(other$clientType)) {
            return false;
        }
        String this$groupId = this.getGroupId();
        String other$groupId = other.getGroupId();
        if (this$groupId == null ? other$groupId != null : !this$groupId.equals(other$groupId)) {
            return false;
        }
        Integer this$groupFileSerial = this.getGroupFileSerial();
        Integer other$groupFileSerial = other.getGroupFileSerial();
        if (this$groupFileSerial == null ? other$groupFileSerial != null : !((Object)this$groupFileSerial).equals(other$groupFileSerial)) {
            return false;
        }
        Integer this$groupFileCount = this.getGroupFileCount();
        Integer other$groupFileCount = other.getGroupFileCount();
        if (this$groupFileCount == null ? other$groupFileCount != null : !((Object)this$groupFileCount).equals(other$groupFileCount)) {
            return false;
        }
        String this$downloadTime = this.getDownloadTime();
        String other$downloadTime = other.getDownloadTime();
        if (this$downloadTime == null ? other$downloadTime != null : !this$downloadTime.equals(other$downloadTime)) {
            return false;
        }
        Boolean this$taskDb3 = this.getTaskDb3();
        Boolean other$taskDb3 = other.getTaskDb3();
        if (this$taskDb3 == null ? other$taskDb3 != null : !((Object)this$taskDb3).equals(other$taskDb3)) {
            return false;
        }
        List<MkStudentSysc> this$studentList = this.getStudentList();
        List<MkStudentSysc> other$studentList = other.getStudentList();
        return !(this$studentList == null ? other$studentList != null : !((Object)this$studentList).equals(other$studentList));
    }

    protected boolean canEqual(Object other) {
        return other instanceof MkExportStudentData;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $taskId = this.getTaskId();
        result = result * 59 + ($taskId == null ? 43 : $taskId.hashCode());
        String $taskName = this.getTaskName();
        result = result * 59 + ($taskName == null ? 43 : $taskName.hashCode());
        String $answerPath = this.getAnswerPath();
        result = result * 59 + ($answerPath == null ? 43 : $answerPath.hashCode());
        String $clientVersion = this.getClientVersion();
        result = result * 59 + ($clientVersion == null ? 43 : $clientVersion.hashCode());
        String $clientType = this.getClientType();
        result = result * 59 + ($clientType == null ? 43 : $clientType.hashCode());
        String $groupId = this.getGroupId();
        result = result * 59 + ($groupId == null ? 43 : $groupId.hashCode());
        Integer $groupFileSerial = this.getGroupFileSerial();
        result = result * 59 + ($groupFileSerial == null ? 43 : ((Object)$groupFileSerial).hashCode());
        Integer $groupFileCount = this.getGroupFileCount();
        result = result * 59 + ($groupFileCount == null ? 43 : ((Object)$groupFileCount).hashCode());
        String $downloadTime = this.getDownloadTime();
        result = result * 59 + ($downloadTime == null ? 43 : $downloadTime.hashCode());
        Boolean $taskDb3 = this.getTaskDb3();
        result = result * 59 + ($taskDb3 == null ? 43 : ((Object)$taskDb3).hashCode());
        List<MkStudentSysc> $studentList = this.getStudentList();
        result = result * 59 + ($studentList == null ? 43 : ((Object)$studentList).hashCode());
        return result;
    }

    public String toString() {
        return "MkExportStudentData(taskId=" + this.getTaskId() + ", taskName=" + this.getTaskName() + ", answerPath=" + this.getAnswerPath() + ", clientVersion=" + this.getClientVersion() + ", clientType=" + this.getClientType() + ", groupId=" + this.getGroupId() + ", groupFileSerial=" + this.getGroupFileSerial() + ", groupFileCount=" + this.getGroupFileCount() + ", downloadTime=" + this.getDownloadTime() + ", taskDb3=" + this.getTaskDb3() + ", studentList=" + this.getStudentList() + ")";
    }
}

