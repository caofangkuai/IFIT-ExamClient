/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import java.io.Serializable;
import java.util.Arrays;

public class FilePrefix
implements Serializable {
    private static final long serialVersionUID = 3803648333566542530L;
    private byte[] blob;
    private String pszPatch;
    private int nRandom;

    public FilePrefix() {
    }

    public FilePrefix(byte[] blob, String pszPatch, int nRandom) {
        this.blob = blob;
        this.pszPatch = pszPatch;
        this.nRandom = nRandom;
    }

    public byte[] getBlob() {
        return this.blob;
    }

    public String getPszPatch() {
        return this.pszPatch;
    }

    public int getNRandom() {
        return this.nRandom;
    }

    public void setBlob(byte[] blob) {
        this.blob = blob;
    }

    public void setPszPatch(String pszPatch) {
        this.pszPatch = pszPatch;
    }

    public void setNRandom(int nRandom) {
        this.nRandom = nRandom;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof FilePrefix)) {
            return false;
        }
        FilePrefix other = (FilePrefix)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (!Arrays.equals(this.getBlob(), other.getBlob())) {
            return false;
        }
        String this$pszPatch = this.getPszPatch();
        String other$pszPatch = other.getPszPatch();
        if (this$pszPatch == null ? other$pszPatch != null : !this$pszPatch.equals(other$pszPatch)) {
            return false;
        }
        return this.getNRandom() == other.getNRandom();
    }

    protected boolean canEqual(Object other) {
        return other instanceof FilePrefix;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + Arrays.hashCode(this.getBlob());
        String $pszPatch = this.getPszPatch();
        result = result * 59 + ($pszPatch == null ? 43 : $pszPatch.hashCode());
        result = result * 59 + this.getNRandom();
        return result;
    }

    public String toString() {
        return "FilePrefix(blob=" + Arrays.toString(this.getBlob()) + ", pszPatch=" + this.getPszPatch() + ", nRandom=" + this.getNRandom() + ")";
    }
}

