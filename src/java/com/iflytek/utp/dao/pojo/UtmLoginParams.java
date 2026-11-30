/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

public class UtmLoginParams {
    private String userName;
    private String password;
    private String codeKey;
    private String verifyCode;
    private String clientType;
    private String orgGroup;

    public String getUserName() {
        return this.userName;
    }

    public String getPassword() {
        return this.password;
    }

    public String getCodeKey() {
        return this.codeKey;
    }

    public String getVerifyCode() {
        return this.verifyCode;
    }

    public String getClientType() {
        return this.clientType;
    }

    public String getOrgGroup() {
        return this.orgGroup;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setCodeKey(String codeKey) {
        this.codeKey = codeKey;
    }

    public void setVerifyCode(String verifyCode) {
        this.verifyCode = verifyCode;
    }

    public void setClientType(String clientType) {
        this.clientType = clientType;
    }

    public void setOrgGroup(String orgGroup) {
        this.orgGroup = orgGroup;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof UtmLoginParams)) {
            return false;
        }
        UtmLoginParams other = (UtmLoginParams)o;
        if (!other.canEqual(this)) {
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
        String this$codeKey = this.getCodeKey();
        String other$codeKey = other.getCodeKey();
        if (this$codeKey == null ? other$codeKey != null : !this$codeKey.equals(other$codeKey)) {
            return false;
        }
        String this$verifyCode = this.getVerifyCode();
        String other$verifyCode = other.getVerifyCode();
        if (this$verifyCode == null ? other$verifyCode != null : !this$verifyCode.equals(other$verifyCode)) {
            return false;
        }
        String this$clientType = this.getClientType();
        String other$clientType = other.getClientType();
        if (this$clientType == null ? other$clientType != null : !this$clientType.equals(other$clientType)) {
            return false;
        }
        String this$orgGroup = this.getOrgGroup();
        String other$orgGroup = other.getOrgGroup();
        return !(this$orgGroup == null ? other$orgGroup != null : !this$orgGroup.equals(other$orgGroup));
    }

    protected boolean canEqual(Object other) {
        return other instanceof UtmLoginParams;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $userName = this.getUserName();
        result = result * 59 + ($userName == null ? 43 : $userName.hashCode());
        String $password = this.getPassword();
        result = result * 59 + ($password == null ? 43 : $password.hashCode());
        String $codeKey = this.getCodeKey();
        result = result * 59 + ($codeKey == null ? 43 : $codeKey.hashCode());
        String $verifyCode = this.getVerifyCode();
        result = result * 59 + ($verifyCode == null ? 43 : $verifyCode.hashCode());
        String $clientType = this.getClientType();
        result = result * 59 + ($clientType == null ? 43 : $clientType.hashCode());
        String $orgGroup = this.getOrgGroup();
        result = result * 59 + ($orgGroup == null ? 43 : $orgGroup.hashCode());
        return result;
    }

    public String toString() {
        return "UtmLoginParams(userName=" + this.getUserName() + ", password=" + this.getPassword() + ", codeKey=" + this.getCodeKey() + ", verifyCode=" + this.getVerifyCode() + ", clientType=" + this.getClientType() + ", orgGroup=" + this.getOrgGroup() + ")";
    }
}

