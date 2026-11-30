/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

public class ManagerCenters {
    private Integer id;
    private Integer type;
    private String name;
    private String address;
    private String userName;
    private String password;
    private String venueCode;
    private Integer count = 0;
    private String orgId;
    private String areaCode;

    public Integer getId() {
        return this.id;
    }

    public Integer getType() {
        return this.type;
    }

    public String getName() {
        return this.name;
    }

    public String getAddress() {
        return this.address;
    }

    public String getUserName() {
        return this.userName;
    }

    public String getPassword() {
        return this.password;
    }

    public String getVenueCode() {
        return this.venueCode;
    }

    public Integer getCount() {
        return this.count;
    }

    public String getOrgId() {
        return this.orgId;
    }

    public String getAreaCode() {
        return this.areaCode;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setVenueCode(String venueCode) {
        this.venueCode = venueCode;
    }

    public void setCount(Integer count) {
        this.count = count;
    }

    public void setOrgId(String orgId) {
        this.orgId = orgId;
    }

    public void setAreaCode(String areaCode) {
        this.areaCode = areaCode;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ManagerCenters)) {
            return false;
        }
        ManagerCenters other = (ManagerCenters)o;
        if (!other.canEqual(this)) {
            return false;
        }
        Integer this$id = this.getId();
        Integer other$id = other.getId();
        if (this$id == null ? other$id != null : !((Object)this$id).equals(other$id)) {
            return false;
        }
        Integer this$type = this.getType();
        Integer other$type = other.getType();
        if (this$type == null ? other$type != null : !((Object)this$type).equals(other$type)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$address = this.getAddress();
        String other$address = other.getAddress();
        if (this$address == null ? other$address != null : !this$address.equals(other$address)) {
            return false;
        }
        String this$userName = this.getUserName();
        String other$userName = other.getUserName();
        if (this$userName == null ? other$userName != null : !this$userName.equals(other$userName)) {
            return false;
        }
        String this$password = this.getPassword();
        String other$password = other.getPassword();
        if (this$password == null ? other$password != null : !this$password.equals(other$password)) {
            return false;
        }
        String this$venueCode = this.getVenueCode();
        String other$venueCode = other.getVenueCode();
        if (this$venueCode == null ? other$venueCode != null : !this$venueCode.equals(other$venueCode)) {
            return false;
        }
        Integer this$count = this.getCount();
        Integer other$count = other.getCount();
        if (this$count == null ? other$count != null : !((Object)this$count).equals(other$count)) {
            return false;
        }
        String this$orgId = this.getOrgId();
        String other$orgId = other.getOrgId();
        if (this$orgId == null ? other$orgId != null : !this$orgId.equals(other$orgId)) {
            return false;
        }
        String this$areaCode = this.getAreaCode();
        String other$areaCode = other.getAreaCode();
        return !(this$areaCode == null ? other$areaCode != null : !this$areaCode.equals(other$areaCode));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ManagerCenters;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        Integer $id = this.getId();
        result = result * 59 + ($id == null ? 43 : ((Object)$id).hashCode());
        Integer $type = this.getType();
        result = result * 59 + ($type == null ? 43 : ((Object)$type).hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $address = this.getAddress();
        result = result * 59 + ($address == null ? 43 : $address.hashCode());
        String $userName = this.getUserName();
        result = result * 59 + ($userName == null ? 43 : $userName.hashCode());
        String $password = this.getPassword();
        result = result * 59 + ($password == null ? 43 : $password.hashCode());
        String $venueCode = this.getVenueCode();
        result = result * 59 + ($venueCode == null ? 43 : $venueCode.hashCode());
        Integer $count = this.getCount();
        result = result * 59 + ($count == null ? 43 : ((Object)$count).hashCode());
        String $orgId = this.getOrgId();
        result = result * 59 + ($orgId == null ? 43 : $orgId.hashCode());
        String $areaCode = this.getAreaCode();
        result = result * 59 + ($areaCode == null ? 43 : $areaCode.hashCode());
        return result;
    }

    public String toString() {
        return "ManagerCenters(id=" + this.getId() + ", type=" + this.getType() + ", name=" + this.getName() + ", address=" + this.getAddress() + ", userName=" + this.getUserName() + ", password=" + this.getPassword() + ", venueCode=" + this.getVenueCode() + ", count=" + this.getCount() + ", orgId=" + this.getOrgId() + ", areaCode=" + this.getAreaCode() + ")";
    }
}

