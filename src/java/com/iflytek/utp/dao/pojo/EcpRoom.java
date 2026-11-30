/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import java.io.Serializable;

public class EcpRoom
implements Serializable {
    private Integer id;
    private String ecpRoomCode;
    private String ecpRoomName;
    private Integer examClientCount;

    public Integer getId() {
        return this.id;
    }

    public String getEcpRoomCode() {
        return this.ecpRoomCode;
    }

    public String getEcpRoomName() {
        return this.ecpRoomName;
    }

    public Integer getExamClientCount() {
        return this.examClientCount;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setEcpRoomCode(String ecpRoomCode) {
        this.ecpRoomCode = ecpRoomCode;
    }

    public void setEcpRoomName(String ecpRoomName) {
        this.ecpRoomName = ecpRoomName;
    }

    public void setExamClientCount(Integer examClientCount) {
        this.examClientCount = examClientCount;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof EcpRoom)) {
            return false;
        }
        EcpRoom other = (EcpRoom)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$id = this.getId();
        Integer other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        String this$ecpRoomCode = this.getEcpRoomCode();
        String other$ecpRoomCode = other.getEcpRoomCode();
        if (this$ecpRoomCode == null ? other$ecpRoomCode != null : !this$ecpRoomCode.equals(other$ecpRoomCode)) {
            return false;
        }
        String this$ecpRoomName = this.getEcpRoomName();
        String other$ecpRoomName = other.getEcpRoomName();
        if (this$ecpRoomName == null ? other$ecpRoomName != null : !this$ecpRoomName.equals(other$ecpRoomName)) {
            return false;
        }
        Integer this$examClientCount = this.getExamClientCount();
        Integer other$examClientCount = other.getExamClientCount();
        return !(this$examClientCount == null ? other$examClientCount != null : !((Object)this$examClientCount).equals(other$examClientCount));
    }

    protected boolean canEqual(Object other) {
        return other instanceof EcpRoom;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        String $ecpRoomCode = this.getEcpRoomCode();
        result = result * 59 + ($ecpRoomCode == null ? 43 : $ecpRoomCode.hashCode());
        String $ecpRoomName = this.getEcpRoomName();
        result = result * 59 + ($ecpRoomName == null ? 43 : $ecpRoomName.hashCode());
        Integer $examClientCount = this.getExamClientCount();
        result = result * 59 + ($examClientCount == null ? 43 : ((Object)$examClientCount).hashCode());
        return result;
    }

    public String toString() {
        return "EcpRoom(id=" + this.getId() + ", ecpRoomCode=" + this.getEcpRoomCode() + ", ecpRoomName=" + this.getEcpRoomName() + ", examClientCount=" + this.getExamClientCount() + ")";
    }
}

