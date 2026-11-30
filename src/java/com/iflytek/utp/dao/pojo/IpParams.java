/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import java.util.List;

public class IpParams {
    private String localIp;
    private List<String> segmentIp;
    private String roomId;

    public String getLocalIp() {
        return this.localIp;
    }

    public List<String> getSegmentIp() {
        return this.segmentIp;
    }

    public String getRoomId() {
        return this.roomId;
    }

    public void setLocalIp(String localIp) {
        this.localIp = localIp;
    }

    public void setSegmentIp(List<String> segmentIp) {
        this.segmentIp = segmentIp;
    }

    public void setRoomId(String roomId) {
        this.roomId = roomId;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof IpParams)) {
            return false;
        }
        IpParams other = (IpParams)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$localIp = this.getLocalIp();
        String other$localIp = other.getLocalIp();
        if (this$localIp == null ? other$localIp != null : !this$localIp.equals(other$localIp)) {
            return false;
        }
        List<String> this$segmentIp = this.getSegmentIp();
        List<String> other$segmentIp = other.getSegmentIp();
        if (this$segmentIp == null ? other$segmentIp != null : !((Object)this$segmentIp).equals(other$segmentIp)) {
            return false;
        }
        String this$roomId = this.getRoomId();
        String other$roomId = other.getRoomId();
        return !(this$roomId == null ? other$roomId != null : !this$roomId.equals(other$roomId));
    }

    protected boolean canEqual(Object other) {
        return other instanceof IpParams;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $localIp = this.getLocalIp();
        result = result * 59 + ($localIp == null ? 43 : $localIp.hashCode());
        List<String> $segmentIp = this.getSegmentIp();
        result = result * 59 + ($segmentIp == null ? 43 : ((Object)$segmentIp).hashCode());
        String $roomId = this.getRoomId();
        result = result * 59 + ($roomId == null ? 43 : $roomId.hashCode());
        return result;
    }

    public String toString() {
        return "IpParams(localIp=" + this.getLocalIp() + ", segmentIp=" + this.getSegmentIp() + ", roomId=" + this.getRoomId() + ")";
    }
}

