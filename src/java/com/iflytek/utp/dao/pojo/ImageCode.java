/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import java.awt.image.BufferedImage;
import org.joda.time.LocalDateTime;

public class ImageCode {
    private BufferedImage image;
    private String code;
    private LocalDateTime expireTime;

    public ImageCode(BufferedImage image, String code, int expireIn) {
        this.image = image;
        this.code = code;
        this.expireTime = LocalDateTime.now().plusSeconds(expireIn);
    }

    public boolean isExpire() {
        return LocalDateTime.now().isAfter(this.expireTime);
    }

    public BufferedImage getImage() {
        return this.image;
    }

    public String getCode() {
        return this.code;
    }

    public LocalDateTime getExpireTime() {
        return this.expireTime;
    }

    public void setImage(BufferedImage image) {
        this.image = image;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setExpireTime(LocalDateTime expireTime) {
        this.expireTime = expireTime;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ImageCode)) {
            return false;
        }
        ImageCode other = (ImageCode)o;
        if (!other.canEqual(this)) {
            return false;
        }
        BufferedImage this$image = this.getImage();
        BufferedImage other$image = other.getImage();
        if (this$image == null ? other$image != null : !this$image.equals(other$image)) {
            return false;
        }
        String this$code = this.getCode();
        String other$code = other.getCode();
        if (this$code == null ? other$code != null : !this$code.equals(other$code)) {
            return false;
        }
        LocalDateTime this$expireTime = this.getExpireTime();
        LocalDateTime other$expireTime = other.getExpireTime();
        return !(this$expireTime == null ? other$expireTime != null : !((Object)this$expireTime).equals(other$expireTime));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ImageCode;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        BufferedImage $image = this.getImage();
        result = result * 59 + ($image == null ? 43 : $image.hashCode());
        String $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        LocalDateTime $expireTime = this.getExpireTime();
        result = result * 59 + ($expireTime == null ? 43 : ((Object)$expireTime).hashCode());
        return result;
    }

    public String toString() {
        return "ImageCode(image=" + this.getImage() + ", code=" + this.getCode() + ", expireTime=" + this.getExpireTime() + ")";
    }
}

