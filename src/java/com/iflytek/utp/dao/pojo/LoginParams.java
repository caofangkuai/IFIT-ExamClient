/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import javax.validation.constraints.NotNull;

public class LoginParams {
    @NotNull(message="\u7528\u6237\u540d\u4e0d\u80fd\u4e3a\u7a7a")
    private @NotNull(message="\u7528\u6237\u540d\u4e0d\u80fd\u4e3a\u7a7a") String username;
    @NotNull(message="\u5bc6\u7801\u4e0d\u80fd\u4e3a\u7a7a")
    private @NotNull(message="\u5bc6\u7801\u4e0d\u80fd\u4e3a\u7a7a") String password;
    private String validCode;
    @NotNull(message="\u5bc6\u7801\u4e0d\u80fd\u4e3a\u7a7a")
    private @NotNull(message="\u5bc6\u7801\u4e0d\u80fd\u4e3a\u7a7a") Integer type;

    public String toString() {
        return "LoginParams{username='" + this.username + '\'' + ", validCode='" + this.validCode + '\'' + ", type=" + this.type + '}';
    }

    public String getUsername() {
        return this.username;
    }

    public String getPassword() {
        return this.password;
    }

    public String getValidCode() {
        return this.validCode;
    }

    public Integer getType() {
        return this.type;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setValidCode(String validCode) {
        this.validCode = validCode;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof LoginParams)) {
            return false;
        }
        LoginParams other = (LoginParams)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$username = this.getUsername();
        String other$username = other.getUsername();
        if (this$username == null ? other$username != null : !this$username.equals(other$username)) {
            return false;
        }
        String this$password = this.getPassword();
        String other$password = other.getPassword();
        if (this$password == null ? other$password != null : !this$password.equals(other$password)) {
            return false;
        }
        String this$validCode = this.getValidCode();
        String other$validCode = other.getValidCode();
        if (this$validCode == null ? other$validCode != null : !this$validCode.equals(other$validCode)) {
            return false;
        }
        Integer this$type = this.getType();
        Integer other$type = other.getType();
        return !(this$type == null ? other$type != null : !((Object)this$type).equals(other$type));
    }

    protected boolean canEqual(Object other) {
        return other instanceof LoginParams;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $username = this.getUsername();
        result = result * 59 + ($username == null ? 43 : $username.hashCode());
        String $password = this.getPassword();
        result = result * 59 + ($password == null ? 43 : $password.hashCode());
        String $validCode = this.getValidCode();
        result = result * 59 + ($validCode == null ? 43 : $validCode.hashCode());
        Integer $type = this.getType();
        result = result * 59 + ($type == null ? 43 : ((Object)$type).hashCode());
        return result;
    }
}

