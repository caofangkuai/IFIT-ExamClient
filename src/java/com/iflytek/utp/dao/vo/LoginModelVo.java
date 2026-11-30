/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

public class LoginModelVo {
    public String Account;
    public String Password;
    public String ValidCode;
    public int ClientType;

    public String getAccount() {
        return this.Account;
    }

    public String getPassword() {
        return this.Password;
    }

    public String getValidCode() {
        return this.ValidCode;
    }

    public int getClientType() {
        return this.ClientType;
    }

    public void setAccount(String Account) {
        this.Account = Account;
    }

    public void setPassword(String Password) {
        this.Password = Password;
    }

    public void setValidCode(String ValidCode) {
        this.ValidCode = ValidCode;
    }

    public void setClientType(int ClientType) {
        this.ClientType = ClientType;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof LoginModelVo)) {
            return false;
        }
        LoginModelVo other = (LoginModelVo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$Account = this.getAccount();
        String other$Account = other.getAccount();
        if (this$Account == null ? other$Account != null : !this$Account.equals(other$Account)) {
            return false;
        }
        String this$Password = this.getPassword();
        String other$Password = other.getPassword();
        if (this$Password == null ? other$Password != null : !this$Password.equals(other$Password)) {
            return false;
        }
        String this$ValidCode = this.getValidCode();
        String other$ValidCode = other.getValidCode();
        if (this$ValidCode == null ? other$ValidCode != null : !this$ValidCode.equals(other$ValidCode)) {
            return false;
        }
        return this.getClientType() == other.getClientType();
    }

    protected boolean canEqual(Object other) {
        return other instanceof LoginModelVo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $Account = this.getAccount();
        result = result * 59 + ($Account == null ? 43 : $Account.hashCode());
        String $Password = this.getPassword();
        result = result * 59 + ($Password == null ? 43 : $Password.hashCode());
        String $ValidCode = this.getValidCode();
        result = result * 59 + ($ValidCode == null ? 43 : $ValidCode.hashCode());
        result = result * 59 + this.getClientType();
        return result;
    }

    public String toString() {
        return "LoginModelVo(Account=" + this.getAccount() + ", Password=" + this.getPassword() + ", ValidCode=" + this.getValidCode() + ", ClientType=" + this.getClientType() + ")";
    }
}

