/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.dto;

import java.io.Serializable;

public class UtmPlanOrganizationExamRoomDto
implements Serializable {
    private static final long serialVersionUID = -6239707027274071288L;
    private Integer id;
    private Integer planId;
    private Integer orgId;
    private String orgCode;
    private String orgGroup;
    private String roomName;
    private Integer seatNum;
    private Integer reserveSeatNum;
    private Integer ovhDevice;
    private String photo;
    private String memo;
    private int type;

    public Integer getId() {
        return this.id;
    }

    public Integer getPlanId() {
        return this.planId;
    }

    public Integer getOrgId() {
        return this.orgId;
    }

    public String getOrgCode() {
        return this.orgCode;
    }

    public String getOrgGroup() {
        return this.orgGroup;
    }

    public String getRoomName() {
        return this.roomName;
    }

    public Integer getSeatNum() {
        return this.seatNum;
    }

    public Integer getReserveSeatNum() {
        return this.reserveSeatNum;
    }

    public Integer getOvhDevice() {
        return this.ovhDevice;
    }

    public String getPhoto() {
        return this.photo;
    }

    public String getMemo() {
        return this.memo;
    }

    public int getType() {
        return this.type;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setPlanId(Integer planId) {
        this.planId = planId;
    }

    public void setOrgId(Integer orgId) {
        this.orgId = orgId;
    }

    public void setOrgCode(String orgCode) {
        this.orgCode = orgCode;
    }

    public void setOrgGroup(String orgGroup) {
        this.orgGroup = orgGroup;
    }

    public void setRoomName(String roomName) {
        this.roomName = roomName;
    }

    public void setSeatNum(Integer seatNum) {
        this.seatNum = seatNum;
    }

    public void setReserveSeatNum(Integer reserveSeatNum) {
        this.reserveSeatNum = reserveSeatNum;
    }

    public void setOvhDevice(Integer ovhDevice) {
        this.ovhDevice = ovhDevice;
    }

    public void setPhoto(String photo) {
        this.photo = photo;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public void setType(int type) {
        this.type = type;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof UtmPlanOrganizationExamRoomDto)) {
            return false;
        }
        UtmPlanOrganizationExamRoomDto other = (UtmPlanOrganizationExamRoomDto)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$id = this.getId();
        Integer other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Integer this$planId = this.getPlanId();
        Integer other$planId = other.getPlanId();
        if (this$planId == null ? other$planId != null : !((Object)this$planId).equals(other$planId)) {
            return false;
        }
        Integer this$orgId = this.getOrgId();
        Integer other$orgId = other.getOrgId();
        if (this$orgId == null ? other$orgId != null : !((Object)this$orgId).equals(other$orgId)) {
            return false;
        }
        String this$orgCode = this.getOrgCode();
        String other$orgCode = other.getOrgCode();
        if (this$orgCode == null ? other$orgCode != null : !this$orgCode.equals(other$orgCode)) {
            return false;
        }
        String this$orgGroup = this.getOrgGroup();
        String other$orgGroup = other.getOrgGroup();
        if (this$orgGroup == null ? other$orgGroup != null : !this$orgGroup.equals(other$orgGroup)) {
            return false;
        }
        String this$roomName = this.getRoomName();
        String other$roomName = other.getRoomName();
        if (this$roomName == null ? other$roomName != null : !this$roomName.equals(other$roomName)) {
            return false;
        }
        Integer this$seatNum = this.getSeatNum();
        Integer other$seatNum = other.getSeatNum();
        if (this$seatNum == null ? other$seatNum != null : !((Object)this$seatNum).equals(other$seatNum)) {
            return false;
        }
        Integer this$reserveSeatNum = this.getReserveSeatNum();
        Integer other$reserveSeatNum = other.getReserveSeatNum();
        if (this$reserveSeatNum == null ? other$reserveSeatNum != null : !((Object)this$reserveSeatNum).equals(other$reserveSeatNum)) {
            return false;
        }
        Integer this$ovhDevice = this.getOvhDevice();
        Integer other$ovhDevice = other.getOvhDevice();
        if (this$ovhDevice == null ? other$ovhDevice != null : !((Object)this$ovhDevice).equals(other$ovhDevice)) {
            return false;
        }
        String this$photo = this.getPhoto();
        String other$photo = other.getPhoto();
        if (this$photo == null ? other$photo != null : !this$photo.equals(other$photo)) {
            return false;
        }
        String this$memo = this.getMemo();
        String other$memo = other.getMemo();
        if (this$memo == null ? other$memo != null : !this$memo.equals(other$memo)) {
            return false;
        }
        return this.getType() == other.getType();
    }

    protected boolean canEqual(Object other) {
        return other instanceof UtmPlanOrganizationExamRoomDto;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Integer $planId = this.getPlanId();
        result = result * 59 + ($planId == null ? 43 : ((Object)$planId).hashCode());
        Integer $orgId = this.getOrgId();
        result = result * 59 + ($orgId == null ? 43 : ((Object)$orgId).hashCode());
        String $orgCode = this.getOrgCode();
        result = result * 59 + ($orgCode == null ? 43 : $orgCode.hashCode());
        String $orgGroup = this.getOrgGroup();
        result = result * 59 + ($orgGroup == null ? 43 : $orgGroup.hashCode());
        String $roomName = this.getRoomName();
        result = result * 59 + ($roomName == null ? 43 : $roomName.hashCode());
        Integer $seatNum = this.getSeatNum();
        result = result * 59 + ($seatNum == null ? 43 : ((Object)$seatNum).hashCode());
        Integer $reserveSeatNum = this.getReserveSeatNum();
        result = result * 59 + ($reserveSeatNum == null ? 43 : ((Object)$reserveSeatNum).hashCode());
        Integer $ovhDevice = this.getOvhDevice();
        result = result * 59 + ($ovhDevice == null ? 43 : ((Object)$ovhDevice).hashCode());
        String $photo = this.getPhoto();
        result = result * 59 + ($photo == null ? 43 : $photo.hashCode());
        String $memo = this.getMemo();
        result = result * 59 + ($memo == null ? 43 : $memo.hashCode());
        result = result * 59 + this.getType();
        return result;
    }

    public String toString() {
        return "UtmPlanOrganizationExamRoomDto(id=" + this.getId() + ", planId=" + this.getPlanId() + ", orgId=" + this.getOrgId() + ", orgCode=" + this.getOrgCode() + ", orgGroup=" + this.getOrgGroup() + ", roomName=" + this.getRoomName() + ", seatNum=" + this.getSeatNum() + ", reserveSeatNum=" + this.getReserveSeatNum() + ", ovhDevice=" + this.getOvhDevice() + ", photo=" + this.getPhoto() + ", memo=" + this.getMemo() + ", type=" + this.getType() + ")";
    }
}

