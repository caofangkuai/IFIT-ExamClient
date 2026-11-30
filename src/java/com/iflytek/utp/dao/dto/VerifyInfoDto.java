/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.dto;

import java.io.Serializable;

public class VerifyInfoDto
implements Serializable {
    private String file;
    private String crc;

    public String getFile() {
        return this.file;
    }

    public String getCrc() {
        return this.crc;
    }

    public void setFile(String file) {
        this.file = file;
    }

    public void setCrc(String crc) {
        this.crc = crc;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof VerifyInfoDto)) {
            return false;
        }
        VerifyInfoDto other = (VerifyInfoDto)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$file = this.getFile();
        String other$file = other.getFile();
        if (this$file == null ? other$file != null : !this$file.equals(other$file)) {
            return false;
        }
        String this$crc = this.getCrc();
        String other$crc = other.getCrc();
        return !(this$crc == null ? other$crc != null : !this$crc.equals(other$crc));
    }

    protected boolean canEqual(Object other) {
        return other instanceof VerifyInfoDto;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $file = this.getFile();
        result = result * 59 + ($file == null ? 43 : $file.hashCode());
        String $crc = this.getCrc();
        result = result * 59 + ($crc == null ? 43 : $crc.hashCode());
        return result;
    }

    public String toString() {
        return "VerifyInfoDto(file=" + this.getFile() + ", crc=" + this.getCrc() + ")";
    }
}

