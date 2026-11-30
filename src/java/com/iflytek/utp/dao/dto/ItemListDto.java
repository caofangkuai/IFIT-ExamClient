/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.dto;

public class ItemListDto {
    private String item;
    private String password;
    private String prefix;
    private String resId;

    public String getItem() {
        return this.item;
    }

    public String getPassword() {
        return this.password;
    }

    public String getPrefix() {
        return this.prefix;
    }

    public String getResId() {
        return this.resId;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setPrefix(String prefix) {
        this.prefix = prefix;
    }

    public void setResId(String resId) {
        this.resId = resId;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ItemListDto)) {
            return false;
        }
        ItemListDto other = (ItemListDto)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$item = this.getItem();
        String other$item = other.getItem();
        if (this$item == null ? other$item != null : !this$item.equals(other$item)) {
            return false;
        }
        String this$password = this.getPassword();
        String other$password = other.getPassword();
        if (this$password == null ? other$password != null : !this$password.equals(other$password)) {
            return false;
        }
        String this$prefix = this.getPrefix();
        String other$prefix = other.getPrefix();
        if (this$prefix == null ? other$prefix != null : !this$prefix.equals(other$prefix)) {
            return false;
        }
        String this$resId = this.getResId();
        String other$resId = other.getResId();
        return !(this$resId == null ? other$resId != null : !this$resId.equals(other$resId));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ItemListDto;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $item = this.getItem();
        result = result * 59 + ($item == null ? 43 : $item.hashCode());
        String $password = this.getPassword();
        result = result * 59 + ($password == null ? 43 : $password.hashCode());
        String $prefix = this.getPrefix();
        result = result * 59 + ($prefix == null ? 43 : $prefix.hashCode());
        String $resId = this.getResId();
        result = result * 59 + ($resId == null ? 43 : $resId.hashCode());
        return result;
    }

    public String toString() {
        return "ItemListDto(item=" + this.getItem() + ", password=" + this.getPassword() + ", prefix=" + this.getPrefix() + ", resId=" + this.getResId() + ")";
    }
}

