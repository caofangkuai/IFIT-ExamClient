/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import java.io.Serializable;
import javax.validation.constraints.NotNull;

public class Client
implements Serializable {
    private static final long serialVersionUID = 2792711490497654034L;
    private Integer id;
    @NotNull
    private String ecpKey;
    private Integer ecpId;
    private String ecpIp;
    private Integer enabled;
    private String ecpHostName;
    private String ecpVersion;
    private String ecpRoomCode;
    private String memo;

    public Integer getId() {
        return this.id;
    }

    public String getEcpKey() {
        return this.ecpKey;
    }

    public Integer getEcpId() {
        return this.ecpId;
    }

    public String getEcpIp() {
        return this.ecpIp;
    }

    public Integer getEnabled() {
        return this.enabled;
    }

    public String getEcpHostName() {
        return this.ecpHostName;
    }

    public String getEcpVersion() {
        return this.ecpVersion;
    }

    public String getEcpRoomCode() {
        return this.ecpRoomCode;
    }

    public String getMemo() {
        return this.memo;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public void setEnabled(Integer enabled) {
        this.enabled = enabled;
    }

    public void setEcpHostName(String ecpHostName) {
        this.ecpHostName = ecpHostName;
    }

    public void setEcpVersion(String ecpVersion) {
        this.ecpVersion = ecpVersion;
    }

    public void setEcpRoomCode(String ecpRoomCode) {
        this.ecpRoomCode = ecpRoomCode;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Client)) {
            return false;
        }
        Client other = (Client)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$id = this.getId();
        Integer other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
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
        Integer this$enabled = this.getEnabled();
        Integer other$enabled = other.getEnabled();
        if (this$enabled == null ? other$enabled != null : !((Object)this$enabled).equals(other$enabled)) {
            return false;
        }
        String this$ecpHostName = this.getEcpHostName();
        String other$ecpHostName = other.getEcpHostName();
        if (this$ecpHostName == null ? other$ecpHostName != null : !this$ecpHostName.equals(other$ecpHostName)) {
            return false;
        }
        String this$ecpVersion = this.getEcpVersion();
        String other$ecpVersion = other.getEcpVersion();
        if (this$ecpVersion == null ? other$ecpVersion != null : !this$ecpVersion.equals(other$ecpVersion)) {
            return false;
        }
        String this$ecpRoomCode = this.getEcpRoomCode();
        String other$ecpRoomCode = other.getEcpRoomCode();
        if (this$ecpRoomCode == null ? other$ecpRoomCode != null : !this$ecpRoomCode.equals(other$ecpRoomCode)) {
            return false;
        }
        String this$memo = this.getMemo();
        String other$memo = other.getMemo();
        return !(this$memo == null ? other$memo != null : !this$memo.equals(other$memo));
    }

    protected boolean canEqual(Object other) {
        return other instanceof Client;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        String $ecpKey = this.getEcpKey();
        result = result * 59 + ($ecpKey == null ? 43 : $ecpKey.hashCode());
        Integer $ecpId = this.getEcpId();
        result = result * 59 + ($ecpId == null ? 43 : ((Object)$ecpId).hashCode());
        String $ecpIp = this.getEcpIp();
        result = result * 59 + ($ecpIp == null ? 43 : $ecpIp.hashCode());
        Integer $enabled = this.getEnabled();
        result = result * 59 + ($enabled == null ? 43 : ((Object)$enabled).hashCode());
        String $ecpHostName = this.getEcpHostName();
        result = result * 59 + ($ecpHostName == null ? 43 : $ecpHostName.hashCode());
        String $ecpVersion = this.getEcpVersion();
        result = result * 59 + ($ecpVersion == null ? 43 : $ecpVersion.hashCode());
        String $ecpRoomCode = this.getEcpRoomCode();
        result = result * 59 + ($ecpRoomCode == null ? 43 : $ecpRoomCode.hashCode());
        String $memo = this.getMemo();
        result = result * 59 + ($memo == null ? 43 : $memo.hashCode());
        return result;
    }

    public String toString() {
        return "Client(id=" + this.getId() + ", ecpKey=" + this.getEcpKey() + ", ecpId=" + this.getEcpId() + ", ecpIp=" + this.getEcpIp() + ", enabled=" + this.getEnabled() + ", ecpHostName=" + this.getEcpHostName() + ", ecpVersion=" + this.getEcpVersion() + ", ecpRoomCode=" + this.getEcpRoomCode() + ", memo=" + this.getMemo() + ")";
    }
}

