/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown=true)
public class MkUserInfo {
    public String loginName;
    public String userId;
    public String userName;
    public String roleCodes;
    public String townName;
    public String townId;
    public String districtCode;
    public String districtName;
    public String districtId;
    public String cityCode;
    public String cityId;
    public String cityName;
    public String provinceCode;
    public String provinceName;
    public String provinceId;
    public String schoolId;
    public String schoolName;
    public String mobile;
    public String email;
    public String phaseCode;
    public String phaseInfo;

    public String getLoginName() {
        return this.loginName;
    }

    public String getUserId() {
        return this.userId;
    }

    public String getUserName() {
        return this.userName;
    }

    public String getRoleCodes() {
        return this.roleCodes;
    }

    public String getTownName() {
        return this.townName;
    }

    public String getTownId() {
        return this.townId;
    }

    public String getDistrictCode() {
        return this.districtCode;
    }

    public String getDistrictName() {
        return this.districtName;
    }

    public String getDistrictId() {
        return this.districtId;
    }

    public String getCityCode() {
        return this.cityCode;
    }

    public String getCityId() {
        return this.cityId;
    }

    public String getCityName() {
        return this.cityName;
    }

    public String getProvinceCode() {
        return this.provinceCode;
    }

    public String getProvinceName() {
        return this.provinceName;
    }

    public String getProvinceId() {
        return this.provinceId;
    }

    public String getSchoolId() {
        return this.schoolId;
    }

    public String getSchoolName() {
        return this.schoolName;
    }

    public String getMobile() {
        return this.mobile;
    }

    public String getEmail() {
        return this.email;
    }

    public String getPhaseCode() {
        return this.phaseCode;
    }

    public String getPhaseInfo() {
        return this.phaseInfo;
    }

    public void setLoginName(String loginName) {
        this.loginName = loginName;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setRoleCodes(String roleCodes) {
        this.roleCodes = roleCodes;
    }

    public void setTownName(String townName) {
        this.townName = townName;
    }

    public void setTownId(String townId) {
        this.townId = townId;
    }

    public void setDistrictCode(String districtCode) {
        this.districtCode = districtCode;
    }

    public void setDistrictName(String districtName) {
        this.districtName = districtName;
    }

    public void setDistrictId(String districtId) {
        this.districtId = districtId;
    }

    public void setCityCode(String cityCode) {
        this.cityCode = cityCode;
    }

    public void setCityId(String cityId) {
        this.cityId = cityId;
    }

    public void setCityName(String cityName) {
        this.cityName = cityName;
    }

    public void setProvinceCode(String provinceCode) {
        this.provinceCode = provinceCode;
    }

    public void setProvinceName(String provinceName) {
        this.provinceName = provinceName;
    }

    public void setProvinceId(String provinceId) {
        this.provinceId = provinceId;
    }

    public void setSchoolId(String schoolId) {
        this.schoolId = schoolId;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhaseCode(String phaseCode) {
        this.phaseCode = phaseCode;
    }

    public void setPhaseInfo(String phaseInfo) {
        this.phaseInfo = phaseInfo;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof MkUserInfo)) {
            return false;
        }
        MkUserInfo other = (MkUserInfo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$loginName = this.getLoginName();
        String other$loginName = other.getLoginName();
        if (this$loginName == null ? other$loginName != null : !this$loginName.equals(other$loginName)) {
            return false;
        }
        String this$userId = this.getUserId();
        String other$userId = other.getUserId();
        if (this$userId == null ? other$userId != null : !this$userId.equals(other$userId)) {
            return false;
        }
        String this$userName = this.getUserName();
        String other$userName = other.getUserName();
        if (this$userName == null ? other$userName != null : !this$userName.equals(other$userName)) {
            return false;
        }
        String this$roleCodes = this.getRoleCodes();
        String other$roleCodes = other.getRoleCodes();
        if (this$roleCodes == null ? other$roleCodes != null : !this$roleCodes.equals(other$roleCodes)) {
            return false;
        }
        String this$townName = this.getTownName();
        String other$townName = other.getTownName();
        if (this$townName == null ? other$townName != null : !this$townName.equals(other$townName)) {
            return false;
        }
        String this$townId = this.getTownId();
        String other$townId = other.getTownId();
        if (this$townId == null ? other$townId != null : !this$townId.equals(other$townId)) {
            return false;
        }
        String this$districtCode = this.getDistrictCode();
        String other$districtCode = other.getDistrictCode();
        if (this$districtCode == null ? other$districtCode != null : !this$districtCode.equals(other$districtCode)) {
            return false;
        }
        String this$districtName = this.getDistrictName();
        String other$districtName = other.getDistrictName();
        if (this$districtName == null ? other$districtName != null : !this$districtName.equals(other$districtName)) {
            return false;
        }
        String this$districtId = this.getDistrictId();
        String other$districtId = other.getDistrictId();
        if (this$districtId == null ? other$districtId != null : !this$districtId.equals(other$districtId)) {
            return false;
        }
        String this$cityCode = this.getCityCode();
        String other$cityCode = other.getCityCode();
        if (this$cityCode == null ? other$cityCode != null : !this$cityCode.equals(other$cityCode)) {
            return false;
        }
        String this$cityId = this.getCityId();
        String other$cityId = other.getCityId();
        if (this$cityId == null ? other$cityId != null : !this$cityId.equals(other$cityId)) {
            return false;
        }
        String this$cityName = this.getCityName();
        String other$cityName = other.getCityName();
        if (this$cityName == null ? other$cityName != null : !this$cityName.equals(other$cityName)) {
            return false;
        }
        String this$provinceCode = this.getProvinceCode();
        String other$provinceCode = other.getProvinceCode();
        if (this$provinceCode == null ? other$provinceCode != null : !this$provinceCode.equals(other$provinceCode)) {
            return false;
        }
        String this$provinceName = this.getProvinceName();
        String other$provinceName = other.getProvinceName();
        if (this$provinceName == null ? other$provinceName != null : !this$provinceName.equals(other$provinceName)) {
            return false;
        }
        String this$provinceId = this.getProvinceId();
        String other$provinceId = other.getProvinceId();
        if (this$provinceId == null ? other$provinceId != null : !this$provinceId.equals(other$provinceId)) {
            return false;
        }
        String this$schoolId = this.getSchoolId();
        String other$schoolId = other.getSchoolId();
        if (this$schoolId == null ? other$schoolId != null : !this$schoolId.equals(other$schoolId)) {
            return false;
        }
        String this$schoolName = this.getSchoolName();
        String other$schoolName = other.getSchoolName();
        if (this$schoolName == null ? other$schoolName != null : !this$schoolName.equals(other$schoolName)) {
            return false;
        }
        String this$mobile = this.getMobile();
        String other$mobile = other.getMobile();
        if (this$mobile == null ? other$mobile != null : !this$mobile.equals(other$mobile)) {
            return false;
        }
        String this$email = this.getEmail();
        String other$email = other.getEmail();
        if (this$email == null ? other$email != null : !this$email.equals(other$email)) {
            return false;
        }
        String this$phaseCode = this.getPhaseCode();
        String other$phaseCode = other.getPhaseCode();
        if (this$phaseCode == null ? other$phaseCode != null : !this$phaseCode.equals(other$phaseCode)) {
            return false;
        }
        String this$phaseInfo = this.getPhaseInfo();
        String other$phaseInfo = other.getPhaseInfo();
        return !(this$phaseInfo == null ? other$phaseInfo != null : !this$phaseInfo.equals(other$phaseInfo));
    }

    protected boolean canEqual(Object other) {
        return other instanceof MkUserInfo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $loginName = this.getLoginName();
        result = result * 59 + ($loginName == null ? 43 : $loginName.hashCode());
        String $userId = this.getUserId();
        result = result * 59 + ($userId == null ? 43 : $userId.hashCode());
        String $userName = this.getUserName();
        result = result * 59 + ($userName == null ? 43 : $userName.hashCode());
        String $roleCodes = this.getRoleCodes();
        result = result * 59 + ($roleCodes == null ? 43 : $roleCodes.hashCode());
        String $townName = this.getTownName();
        result = result * 59 + ($townName == null ? 43 : $townName.hashCode());
        String $townId = this.getTownId();
        result = result * 59 + ($townId == null ? 43 : $townId.hashCode());
        String $districtCode = this.getDistrictCode();
        result = result * 59 + ($districtCode == null ? 43 : $districtCode.hashCode());
        String $districtName = this.getDistrictName();
        result = result * 59 + ($districtName == null ? 43 : $districtName.hashCode());
        String $districtId = this.getDistrictId();
        result = result * 59 + ($districtId == null ? 43 : $districtId.hashCode());
        String $cityCode = this.getCityCode();
        result = result * 59 + ($cityCode == null ? 43 : $cityCode.hashCode());
        String $cityId = this.getCityId();
        result = result * 59 + ($cityId == null ? 43 : $cityId.hashCode());
        String $cityName = this.getCityName();
        result = result * 59 + ($cityName == null ? 43 : $cityName.hashCode());
        String $provinceCode = this.getProvinceCode();
        result = result * 59 + ($provinceCode == null ? 43 : $provinceCode.hashCode());
        String $provinceName = this.getProvinceName();
        result = result * 59 + ($provinceName == null ? 43 : $provinceName.hashCode());
        String $provinceId = this.getProvinceId();
        result = result * 59 + ($provinceId == null ? 43 : $provinceId.hashCode());
        String $schoolId = this.getSchoolId();
        result = result * 59 + ($schoolId == null ? 43 : $schoolId.hashCode());
        String $schoolName = this.getSchoolName();
        result = result * 59 + ($schoolName == null ? 43 : $schoolName.hashCode());
        String $mobile = this.getMobile();
        result = result * 59 + ($mobile == null ? 43 : $mobile.hashCode());
        String $email = this.getEmail();
        result = result * 59 + ($email == null ? 43 : $email.hashCode());
        String $phaseCode = this.getPhaseCode();
        result = result * 59 + ($phaseCode == null ? 43 : $phaseCode.hashCode());
        String $phaseInfo = this.getPhaseInfo();
        result = result * 59 + ($phaseInfo == null ? 43 : $phaseInfo.hashCode());
        return result;
    }

    public String toString() {
        return "MkUserInfo(loginName=" + this.getLoginName() + ", userId=" + this.getUserId() + ", userName=" + this.getUserName() + ", roleCodes=" + this.getRoleCodes() + ", townName=" + this.getTownName() + ", townId=" + this.getTownId() + ", districtCode=" + this.getDistrictCode() + ", districtName=" + this.getDistrictName() + ", districtId=" + this.getDistrictId() + ", cityCode=" + this.getCityCode() + ", cityId=" + this.getCityId() + ", cityName=" + this.getCityName() + ", provinceCode=" + this.getProvinceCode() + ", provinceName=" + this.getProvinceName() + ", provinceId=" + this.getProvinceId() + ", schoolId=" + this.getSchoolId() + ", schoolName=" + this.getSchoolName() + ", mobile=" + this.getMobile() + ", email=" + this.getEmail() + ", phaseCode=" + this.getPhaseCode() + ", phaseInfo=" + this.getPhaseInfo() + ")";
    }
}

