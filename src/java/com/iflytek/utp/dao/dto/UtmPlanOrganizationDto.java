/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.dto;

import java.io.Serializable;
import java.util.Date;

public class UtmPlanOrganizationDto
implements Serializable {
    private static final long serialVersionUID = 4544763700936842217L;
    private Integer planOrgId;
    private Integer planId;
    private Integer orgId;
    private String orgParentCode;
    private String orgGroup;
    private String orgCode;
    private String orgName;
    private Integer orgTypeId;
    private String orgType;
    private String address;
    private Integer examRoom;
    private Integer waitingRoom;
    private Integer preparationRoom;
    private Integer leftNode;
    private Integer rightNode;
    private String isParticipate;
    private String creator;
    private Date createDate;
    private Date lastModifyDate;
    private Integer depth;
    private Integer seatNum;
    private Integer reserveSeatNum;
    private String userName;

    public Integer getPlanOrgId() {
        return this.planOrgId;
    }

    public Integer getPlanId() {
        return this.planId;
    }

    public Integer getOrgId() {
        return this.orgId;
    }

    public String getOrgParentCode() {
        return this.orgParentCode;
    }

    public String getOrgGroup() {
        return this.orgGroup;
    }

    public String getOrgCode() {
        return this.orgCode;
    }

    public String getOrgName() {
        return this.orgName;
    }

    public Integer getOrgTypeId() {
        return this.orgTypeId;
    }

    public String getOrgType() {
        return this.orgType;
    }

    public String getAddress() {
        return this.address;
    }

    public Integer getExamRoom() {
        return this.examRoom;
    }

    public Integer getWaitingRoom() {
        return this.waitingRoom;
    }

    public Integer getPreparationRoom() {
        return this.preparationRoom;
    }

    public Integer getLeftNode() {
        return this.leftNode;
    }

    public Integer getRightNode() {
        return this.rightNode;
    }

    public String getIsParticipate() {
        return this.isParticipate;
    }

    public String getCreator() {
        return this.creator;
    }

    public Date getCreateDate() {
        return this.createDate;
    }

    public Date getLastModifyDate() {
        return this.lastModifyDate;
    }

    public Integer getDepth() {
        return this.depth;
    }

    public Integer getSeatNum() {
        return this.seatNum;
    }

    public Integer getReserveSeatNum() {
        return this.reserveSeatNum;
    }

    public String getUserName() {
        return this.userName;
    }

    public void setPlanOrgId(Integer planOrgId) {
        this.planOrgId = planOrgId;
    }

    public void setPlanId(Integer planId) {
        this.planId = planId;
    }

    public void setOrgId(Integer orgId) {
        this.orgId = orgId;
    }

    public void setOrgParentCode(String orgParentCode) {
        this.orgParentCode = orgParentCode;
    }

    public void setOrgGroup(String orgGroup) {
        this.orgGroup = orgGroup;
    }

    public void setOrgCode(String orgCode) {
        this.orgCode = orgCode;
    }

    public void setOrgName(String orgName) {
        this.orgName = orgName;
    }

    public void setOrgTypeId(Integer orgTypeId) {
        this.orgTypeId = orgTypeId;
    }

    public void setOrgType(String orgType) {
        this.orgType = orgType;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setExamRoom(Integer examRoom) {
        this.examRoom = examRoom;
    }

    public void setWaitingRoom(Integer waitingRoom) {
        this.waitingRoom = waitingRoom;
    }

    public void setPreparationRoom(Integer preparationRoom) {
        this.preparationRoom = preparationRoom;
    }

    public void setLeftNode(Integer leftNode) {
        this.leftNode = leftNode;
    }

    public void setRightNode(Integer rightNode) {
        this.rightNode = rightNode;
    }

    public void setIsParticipate(String isParticipate) {
        this.isParticipate = isParticipate;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }

    public void setLastModifyDate(Date lastModifyDate) {
        this.lastModifyDate = lastModifyDate;
    }

    public void setDepth(Integer depth) {
        this.depth = depth;
    }

    public void setSeatNum(Integer seatNum) {
        this.seatNum = seatNum;
    }

    public void setReserveSeatNum(Integer reserveSeatNum) {
        this.reserveSeatNum = reserveSeatNum;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof UtmPlanOrganizationDto)) {
            return false;
        }
        UtmPlanOrganizationDto other = (UtmPlanOrganizationDto)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$planOrgId = this.getPlanOrgId();
        Integer other$planOrgId = other.getPlanOrgId();
        if (this$planOrgId == null ? other$planOrgId != null : !((Object)this$planOrgId).equals(other$planOrgId)) {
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
        String this$orgParentCode = this.getOrgParentCode();
        String other$orgParentCode = other.getOrgParentCode();
        if (this$orgParentCode == null ? other$orgParentCode != null : !this$orgParentCode.equals(other$orgParentCode)) {
            return false;
        }
        String this$orgGroup = this.getOrgGroup();
        String other$orgGroup = other.getOrgGroup();
        if (this$orgGroup == null ? other$orgGroup != null : !this$orgGroup.equals(other$orgGroup)) {
            return false;
        }
        String this$orgCode = this.getOrgCode();
        String other$orgCode = other.getOrgCode();
        if (this$orgCode == null ? other$orgCode != null : !this$orgCode.equals(other$orgCode)) {
            return false;
        }
        String this$orgName = this.getOrgName();
        String other$orgName = other.getOrgName();
        if (this$orgName == null ? other$orgName != null : !this$orgName.equals(other$orgName)) {
            return false;
        }
        Integer this$orgTypeId = this.getOrgTypeId();
        Integer other$orgTypeId = other.getOrgTypeId();
        if (this$orgTypeId == null ? other$orgTypeId != null : !((Object)this$orgTypeId).equals(other$orgTypeId)) {
            return false;
        }
        String this$orgType = this.getOrgType();
        String other$orgType = other.getOrgType();
        if (this$orgType == null ? other$orgType != null : !this$orgType.equals(other$orgType)) {
            return false;
        }
        String this$address = this.getAddress();
        String other$address = other.getAddress();
        if (this$address == null ? other$address != null : !this$address.equals(other$address)) {
            return false;
        }
        Integer this$examRoom = this.getExamRoom();
        Integer other$examRoom = other.getExamRoom();
        if (this$examRoom == null ? other$examRoom != null : !((Object)this$examRoom).equals(other$examRoom)) {
            return false;
        }
        Integer this$waitingRoom = this.getWaitingRoom();
        Integer other$waitingRoom = other.getWaitingRoom();
        if (this$waitingRoom == null ? other$waitingRoom != null : !((Object)this$waitingRoom).equals(other$waitingRoom)) {
            return false;
        }
        Integer this$preparationRoom = this.getPreparationRoom();
        Integer other$preparationRoom = other.getPreparationRoom();
        if (this$preparationRoom == null ? other$preparationRoom != null : !((Object)this$preparationRoom).equals(other$preparationRoom)) {
            return false;
        }
        Integer this$leftNode = this.getLeftNode();
        Integer other$leftNode = other.getLeftNode();
        if (this$leftNode == null ? other$leftNode != null : !((Object)this$leftNode).equals(other$leftNode)) {
            return false;
        }
        Integer this$rightNode = this.getRightNode();
        Integer other$rightNode = other.getRightNode();
        if (this$rightNode == null ? other$rightNode != null : !((Object)this$rightNode).equals(other$rightNode)) {
            return false;
        }
        String this$isParticipate = this.getIsParticipate();
        String other$isParticipate = other.getIsParticipate();
        if (this$isParticipate == null ? other$isParticipate != null : !this$isParticipate.equals(other$isParticipate)) {
            return false;
        }
        String this$creator = this.getCreator();
        String other$creator = other.getCreator();
        if (this$creator == null ? other$creator != null : !this$creator.equals(other$creator)) {
            return false;
        }
        Date this$createDate = this.getCreateDate();
        Date other$createDate = other.getCreateDate();
        if (this$createDate == null ? other$createDate != null : !((Object)this$createDate).equals(other$createDate)) {
            return false;
        }
        Date this$lastModifyDate = this.getLastModifyDate();
        Date other$lastModifyDate = other.getLastModifyDate();
        if (this$lastModifyDate == null ? other$lastModifyDate != null : !((Object)this$lastModifyDate).equals(other$lastModifyDate)) {
            return false;
        }
        Integer this$depth = this.getDepth();
        Integer other$depth = other.getDepth();
        if (this$depth == null ? other$depth != null : !((Object)this$depth).equals(other$depth)) {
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
        String this$userName = this.getUserName();
        String other$userName = other.getUserName();
        return !(this$userName == null ? other$userName != null : !this$userName.equals(other$userName));
    }

    protected boolean canEqual(Object other) {
        return other instanceof UtmPlanOrganizationDto;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $planOrgId = this.getPlanOrgId();
        result = result * 59 + ($planOrgId == null ? 43 : ((Object)$planOrgId).hashCode());
        Integer $planId = this.getPlanId();
        result = result * 59 + ($planId == null ? 43 : ((Object)$planId).hashCode());
        Integer $orgId = this.getOrgId();
        result = result * 59 + ($orgId == null ? 43 : ((Object)$orgId).hashCode());
        String $orgParentCode = this.getOrgParentCode();
        result = result * 59 + ($orgParentCode == null ? 43 : $orgParentCode.hashCode());
        String $orgGroup = this.getOrgGroup();
        result = result * 59 + ($orgGroup == null ? 43 : $orgGroup.hashCode());
        String $orgCode = this.getOrgCode();
        result = result * 59 + ($orgCode == null ? 43 : $orgCode.hashCode());
        String $orgName = this.getOrgName();
        result = result * 59 + ($orgName == null ? 43 : $orgName.hashCode());
        Integer $orgTypeId = this.getOrgTypeId();
        result = result * 59 + ($orgTypeId == null ? 43 : ((Object)$orgTypeId).hashCode());
        String $orgType = this.getOrgType();
        result = result * 59 + ($orgType == null ? 43 : $orgType.hashCode());
        String $address = this.getAddress();
        result = result * 59 + ($address == null ? 43 : $address.hashCode());
        Integer $examRoom = this.getExamRoom();
        result = result * 59 + ($examRoom == null ? 43 : ((Object)$examRoom).hashCode());
        Integer $waitingRoom = this.getWaitingRoom();
        result = result * 59 + ($waitingRoom == null ? 43 : ((Object)$waitingRoom).hashCode());
        Integer $preparationRoom = this.getPreparationRoom();
        result = result * 59 + ($preparationRoom == null ? 43 : ((Object)$preparationRoom).hashCode());
        Integer $leftNode = this.getLeftNode();
        result = result * 59 + ($leftNode == null ? 43 : ((Object)$leftNode).hashCode());
        Integer $rightNode = this.getRightNode();
        result = result * 59 + ($rightNode == null ? 43 : ((Object)$rightNode).hashCode());
        String $isParticipate = this.getIsParticipate();
        result = result * 59 + ($isParticipate == null ? 43 : $isParticipate.hashCode());
        String $creator = this.getCreator();
        result = result * 59 + ($creator == null ? 43 : $creator.hashCode());
        Date $createDate = this.getCreateDate();
        result = result * 59 + ($createDate == null ? 43 : ((Object)$createDate).hashCode());
        Date $lastModifyDate = this.getLastModifyDate();
        result = result * 59 + ($lastModifyDate == null ? 43 : ((Object)$lastModifyDate).hashCode());
        Integer $depth = this.getDepth();
        result = result * 59 + ($depth == null ? 43 : ((Object)$depth).hashCode());
        Integer $seatNum = this.getSeatNum();
        result = result * 59 + ($seatNum == null ? 43 : ((Object)$seatNum).hashCode());
        Integer $reserveSeatNum = this.getReserveSeatNum();
        result = result * 59 + ($reserveSeatNum == null ? 43 : ((Object)$reserveSeatNum).hashCode());
        String $userName = this.getUserName();
        result = result * 59 + ($userName == null ? 43 : $userName.hashCode());
        return result;
    }

    public String toString() {
        return "UtmPlanOrganizationDto(planOrgId=" + this.getPlanOrgId() + ", planId=" + this.getPlanId() + ", orgId=" + this.getOrgId() + ", orgParentCode=" + this.getOrgParentCode() + ", orgGroup=" + this.getOrgGroup() + ", orgCode=" + this.getOrgCode() + ", orgName=" + this.getOrgName() + ", orgTypeId=" + this.getOrgTypeId() + ", orgType=" + this.getOrgType() + ", address=" + this.getAddress() + ", examRoom=" + this.getExamRoom() + ", waitingRoom=" + this.getWaitingRoom() + ", preparationRoom=" + this.getPreparationRoom() + ", leftNode=" + this.getLeftNode() + ", rightNode=" + this.getRightNode() + ", isParticipate=" + this.getIsParticipate() + ", creator=" + this.getCreator() + ", createDate=" + this.getCreateDate() + ", lastModifyDate=" + this.getLastModifyDate() + ", depth=" + this.getDepth() + ", seatNum=" + this.getSeatNum() + ", reserveSeatNum=" + this.getReserveSeatNum() + ", userName=" + this.getUserName() + ")";
    }
}

