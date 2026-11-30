/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import java.io.Serializable;

public class DownloadPaperVo
implements Serializable {
    private static final long serialVersionUID = 471728470843436521L;
    private String ecpKey;
    private Integer ecpId;
    private String taskId;
    private String examineeId;
    private String paperCode;
    private String paperGroupPassword;

    public String getEcpKey() {
        return this.ecpKey;
    }

    public Integer getEcpId() {
        return this.ecpId;
    }

    public String getTaskId() {
        return this.taskId;
    }

    public String getExamineeId() {
        return this.examineeId;
    }

    public String getPaperCode() {
        return this.paperCode;
    }

    public String getPaperGroupPassword() {
        return this.paperGroupPassword;
    }

    public void setEcpKey(String ecpKey) {
        this.ecpKey = ecpKey;
    }

    public void setEcpId(Integer ecpId) {
        this.ecpId = ecpId;
    }

    public void setTaskId(String taskId) {
        this.taskId = taskId;
    }

    public void setExamineeId(String examineeId) {
        this.examineeId = examineeId;
    }

    public void setPaperCode(String paperCode) {
        this.paperCode = paperCode;
    }

    public void setPaperGroupPassword(String paperGroupPassword) {
        this.paperGroupPassword = paperGroupPassword;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof DownloadPaperVo)) {
            return false;
        }
        DownloadPaperVo other = (DownloadPaperVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$ecpKey = this.getEcpKey();
        String other$ecpKey = other.getEcpKey();
        if (this$ecpKey == null ? other$ecpKey != null : !this$ecpKey.equals(other$ecpKey)) {
            return false;
        }
        Integer this$ecpId = this.getEcpId();
        Integer other$ecpId = other.getEcpId();
        if (this$ecpId == null ? other$ecpId != null : !((Object)this$ecpId).equals(other$ecpId)) {
            return false;
        }
        String this$taskId = this.getTaskId();
        String other$taskId = other.getTaskId();
        if (this$taskId == null ? other$taskId != null : !this$taskId.equals(other$taskId)) {
            return false;
        }
        String this$examineeId = this.getExamineeId();
        String other$examineeId = other.getExamineeId();
        if (this$examineeId == null ? other$examineeId != null : !this$examineeId.equals(other$examineeId)) {
            return false;
        }
        String this$paperCode = this.getPaperCode();
        String other$paperCode = other.getPaperCode();
        if (this$paperCode == null ? other$paperCode != null : !this$paperCode.equals(other$paperCode)) {
            return false;
        }
        String this$paperGroupPassword = this.getPaperGroupPassword();
        String other$paperGroupPassword = other.getPaperGroupPassword();
        return !(this$paperGroupPassword == null ? other$paperGroupPassword != null : !this$paperGroupPassword.equals(other$paperGroupPassword));
    }

    protected boolean canEqual(Object other) {
        return other instanceof DownloadPaperVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $ecpKey = this.getEcpKey();
        result = result * 59 + ($ecpKey == null ? 43 : $ecpKey.hashCode());
        Integer $ecpId = this.getEcpId();
        result = result * 59 + ($ecpId == null ? 43 : ((Object)$ecpId).hashCode());
        String $taskId = this.getTaskId();
        result = result * 59 + ($taskId == null ? 43 : $taskId.hashCode());
        String $examineeId = this.getExamineeId();
        result = result * 59 + ($examineeId == null ? 43 : $examineeId.hashCode());
        String $paperCode = this.getPaperCode();
        result = result * 59 + ($paperCode == null ? 43 : $paperCode.hashCode());
        String $paperGroupPassword = this.getPaperGroupPassword();
        result = result * 59 + ($paperGroupPassword == null ? 43 : $paperGroupPassword.hashCode());
        return result;
    }

    public String toString() {
        return "DownloadPaperVo(ecpKey=" + this.getEcpKey() + ", ecpId=" + this.getEcpId() + ", taskId=" + this.getTaskId() + ", examineeId=" + this.getExamineeId() + ", paperCode=" + this.getPaperCode() + ", paperGroupPassword=" + this.getPaperGroupPassword() + ")";
    }
}

