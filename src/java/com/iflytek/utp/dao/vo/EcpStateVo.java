/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import java.io.Serializable;

public class EcpStateVo
implements Serializable {
    private String ecpKey;
    private Integer ecpId;
    private String ecpIp;
    private String ecpVersion;
    private Integer status;
    private String message;
    private String ecpRoomCode;
    private String ecpHostName;

    public String getEcpKey() {
        return this.ecpKey;
    }

    public Integer getEcpId() {
        return this.ecpId;
    }

    public String getEcpIp() {
        return this.ecpIp;
    }

    public String getEcpVersion() {
        return this.ecpVersion;
    }

    public Integer getStatus() {
        return this.status;
    }

    public String getMessage() {
        return this.message;
    }

    public String getEcpRoomCode() {
        return this.ecpRoomCode;
    }

    public String getEcpHostName() {
        return this.ecpHostName;
    }

    public void setEcpKey(String ecpKey) {
        this.ecpKey = ecpKey;
    }

    public void setEcpId(Integer ecpId) {
        this.ecpId = ecpId;
    }

    public void setEcpIp(String ecpIp) {
        this.ecpIp = ecpIp;
    }

    public void setEcpVersion(String ecpVersion) {
        this.ecpVersion = ecpVersion;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setEcpRoomCode(String ecpRoomCode) {
        this.ecpRoomCode = ecpRoomCode;
    }

    public void setEcpHostName(String ecpHostName) {
        this.ecpHostName = ecpHostName;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof EcpStateVo)) {
            return false;
        }
        EcpStateVo other = (EcpStateVo)o;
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
        String this$ecpIp = this.getEcpIp();
        String other$ecpIp = other.getEcpIp();
        if (this$ecpIp == null ? other$ecpIp != null : !this$ecpIp.equals(other$ecpIp)) {
            return false;
        }
        String this$ecpVersion = this.getEcpVersion();
        String other$ecpVersion = other.getEcpVersion();
        if (this$ecpVersion == null ? other$ecpVersion != null : !this$ecpVersion.equals(other$ecpVersion)) {
            return false;
        }
        Integer this$status = this.getStatus();
        Integer other$status = other.getStatus();
        if (this$status == null ? other$status != null : !((Object)this$status).equals(other$status)) {
            return false;
        }
        String this$message = this.getMessage();
        String other$message = other.getMessage();
        if (this$message == null ? other$message != null : !this$message.equals(other$message)) {
            return false;
        }
        String this$ecpRoomCode = this.getEcpRoomCode();
        String other$ecpRoomCode = other.getEcpRoomCode();
        if (this$ecpRoomCode == null ? other$ecpRoomCode != null : !this$ecpRoomCode.equals(other$ecpRoomCode)) {
            return false;
        }
        String this$ecpHostName = this.getEcpHostName();
        String other$ecpHostName = other.getEcpHostName();
        return !(this$ecpHostName == null ? other$ecpHostName != null : !this$ecpHostName.equals(other$ecpHostName));
    }

    protected boolean canEqual(Object other) {
        return other instanceof EcpStateVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $ecpKey = this.getEcpKey();
        result = result * 59 + ($ecpKey == null ? 43 : $ecpKey.hashCode());
        Integer $ecpId = this.getEcpId();
        result = result * 59 + ($ecpId == null ? 43 : ((Object)$ecpId).hashCode());
        String $ecpIp = this.getEcpIp();
        result = result * 59 + ($ecpIp == null ? 43 : $ecpIp.hashCode());
        String $ecpVersion = this.getEcpVersion();
        result = result * 59 + ($ecpVersion == null ? 43 : $ecpVersion.hashCode());
        Integer $status = this.getStatus();
        result = result * 59 + ($status == null ? 43 : ((Object)$status).hashCode());
        String $message = this.getMessage();
        result = result * 59 + ($message == null ? 43 : $message.hashCode());
        String $ecpRoomCode = this.getEcpRoomCode();
        result = result * 59 + ($ecpRoomCode == null ? 43 : $ecpRoomCode.hashCode());
        String $ecpHostName = this.getEcpHostName();
        result = result * 59 + ($ecpHostName == null ? 43 : $ecpHostName.hashCode());
        return result;
    }

    public String toString() {
        return "EcpStateVo(ecpKey=" + this.getEcpKey() + ", ecpId=" + this.getEcpId() + ", ecpIp=" + this.getEcpIp() + ", ecpVersion=" + this.getEcpVersion() + ", status=" + this.getStatus() + ", message=" + this.getMessage() + ", ecpRoomCode=" + this.getEcpRoomCode() + ", ecpHostName=" + this.getEcpHostName() + ")";
    }
}

