/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.dto;

import java.io.Serializable;

public class BatchPaperDto
implements Serializable {
    private static final long serialVersionUID = -6272196938746038554L;
    private String code;
    private String name;
    private String reserver2;
    private int count;

    public String getCode() {
        return this.code;
    }

    public String getName() {
        return this.name;
    }

    public String getReserver2() {
        return this.reserver2;
    }

    public int getCount() {
        return this.count;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setReserver2(String reserver2) {
        this.reserver2 = reserver2;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof BatchPaperDto)) {
            return false;
        }
        BatchPaperDto other = (BatchPaperDto)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$code = this.getCode();
        String other$code = other.getCode();
        if (this$code == null ? other$code != null : !this$code.equals(other$code)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$reserver2 = this.getReserver2();
        String other$reserver2 = other.getReserver2();
        if (this$reserver2 == null ? other$reserver2 != null : !this$reserver2.equals(other$reserver2)) {
            return false;
        }
        return this.getCount() == other.getCount();
    }

    protected boolean canEqual(Object other) {
        return other instanceof BatchPaperDto;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $reserver2 = this.getReserver2();
        result = result * 59 + ($reserver2 == null ? 43 : $reserver2.hashCode());
        result = result * 59 + this.getCount();
        return result;
    }

    public String toString() {
        return "BatchPaperDto(code=" + this.getCode() + ", name=" + this.getName() + ", reserver2=" + this.getReserver2() + ", count=" + this.getCount() + ")";
    }
}

