/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import java.io.Serializable;

public class AiResPaperInfo
implements Serializable {
    private static final long serialVersionUID = -1234567890123456789L;
    private String id;
    private String code;
    private String name;
    private String templateCode;
    private String templateName;
    private String paperType;
    private String paperTypeName;
    private String createTime;
    private String updateTime;
    private String baseUrl;
    private String baseSign;
    private String paperZipSize;
    private String paperZipMd5;
    private String version;
    private String items;
    private String personalPaperType;

    public String getId() {
        return this.id;
    }

    public String getCode() {
        return this.code;
    }

    public String getName() {
        return this.name;
    }

    public String getTemplateCode() {
        return this.templateCode;
    }

    public String getTemplateName() {
        return this.templateName;
    }

    public String getPaperType() {
        return this.paperType;
    }

    public String getPaperTypeName() {
        return this.paperTypeName;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public String getUpdateTime() {
        return this.updateTime;
    }

    public String getBaseUrl() {
        return this.baseUrl;
    }

    public String getBaseSign() {
        return this.baseSign;
    }

    public String getPaperZipSize() {
        return this.paperZipSize;
    }

    public String getPaperZipMd5() {
        return this.paperZipMd5;
    }

    public String getVersion() {
        return this.version;
    }

    public String getItems() {
        return this.items;
    }

    public String getPersonalPaperType() {
        return this.personalPaperType;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
    }

    public void setTemplateName(String templateName) {
        this.templateName = templateName;
    }

    public void setPaperType(String paperType) {
        this.paperType = paperType;
    }

    public void setPaperTypeName(String paperTypeName) {
        this.paperTypeName = paperTypeName;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public void setBaseSign(String baseSign) {
        this.baseSign = baseSign;
    }

    public void setPaperZipSize(String paperZipSize) {
        this.paperZipSize = paperZipSize;
    }

    public void setPaperZipMd5(String paperZipMd5) {
        this.paperZipMd5 = paperZipMd5;
    }

    public void setVersion(String version) {
        this.version = version;
    }

    public void setItems(String items) {
        this.items = items;
    }

    public void setPersonalPaperType(String personalPaperType) {
        this.personalPaperType = personalPaperType;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AiResPaperInfo)) {
            return false;
        }
        AiResPaperInfo other = (AiResPaperInfo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$id = this.getId();
        String other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) {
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
        String this$templateCode = this.getTemplateCode();
        String other$templateCode = other.getTemplateCode();
        if (this$templateCode == null ? other$templateCode != null : !this$templateCode.equals(other$templateCode)) {
            return false;
        }
        String this$templateName = this.getTemplateName();
        String other$templateName = other.getTemplateName();
        if (this$templateName == null ? other$templateName != null : !this$templateName.equals(other$templateName)) {
            return false;
        }
        String this$paperType = this.getPaperType();
        String other$paperType = other.getPaperType();
        if (this$paperType == null ? other$paperType != null : !this$paperType.equals(other$paperType)) {
            return false;
        }
        String this$paperTypeName = this.getPaperTypeName();
        String other$paperTypeName = other.getPaperTypeName();
        if (this$paperTypeName == null ? other$paperTypeName != null : !this$paperTypeName.equals(other$paperTypeName)) {
            return false;
        }
        String this$createTime = this.getCreateTime();
        String other$createTime = other.getCreateTime();
        if (this$createTime == null ? other$createTime != null : !this$createTime.equals(other$createTime)) {
            return false;
        }
        String this$updateTime = this.getUpdateTime();
        String other$updateTime = other.getUpdateTime();
        if (this$updateTime == null ? other$updateTime != null : !this$updateTime.equals(other$updateTime)) {
            return false;
        }
        String this$baseUrl = this.getBaseUrl();
        String other$baseUrl = other.getBaseUrl();
        if (this$baseUrl == null ? other$baseUrl != null : !this$baseUrl.equals(other$baseUrl)) {
            return false;
        }
        String this$baseSign = this.getBaseSign();
        String other$baseSign = other.getBaseSign();
        if (this$baseSign == null ? other$baseSign != null : !this$baseSign.equals(other$baseSign)) {
            return false;
        }
        String this$paperZipSize = this.getPaperZipSize();
        String other$paperZipSize = other.getPaperZipSize();
        if (this$paperZipSize == null ? other$paperZipSize != null : !this$paperZipSize.equals(other$paperZipSize)) {
            return false;
        }
        String this$paperZipMd5 = this.getPaperZipMd5();
        String other$paperZipMd5 = other.getPaperZipMd5();
        if (this$paperZipMd5 == null ? other$paperZipMd5 != null : !this$paperZipMd5.equals(other$paperZipMd5)) {
            return false;
        }
        String this$version = this.getVersion();
        String other$version = other.getVersion();
        if (this$version == null ? other$version != null : !this$version.equals(other$version)) {
            return false;
        }
        String this$items = this.getItems();
        String other$items = other.getItems();
        if (this$items == null ? other$items != null : !this$items.equals(other$items)) {
            return false;
        }
        String this$personalPaperType = this.getPersonalPaperType();
        String other$personalPaperType = other.getPersonalPaperType();
        return !(this$personalPaperType == null ? other$personalPaperType != null : !this$personalPaperType.equals(other$personalPaperType));
    }

    protected boolean canEqual(Object other) {
        return other instanceof AiResPaperInfo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        String $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $templateCode = this.getTemplateCode();
        result = result * 59 + ($templateCode == null ? 43 : $templateCode.hashCode());
        String $templateName = this.getTemplateName();
        result = result * 59 + ($templateName == null ? 43 : $templateName.hashCode());
        String $paperType = this.getPaperType();
        result = result * 59 + ($paperType == null ? 43 : $paperType.hashCode());
        String $paperTypeName = this.getPaperTypeName();
        result = result * 59 + ($paperTypeName == null ? 43 : $paperTypeName.hashCode());
        String $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : $createTime.hashCode());
        String $updateTime = this.getUpdateTime();
        result = result * 59 + ($updateTime == null ? 43 : $updateTime.hashCode());
        String $baseUrl = this.getBaseUrl();
        result = result * 59 + ($baseUrl == null ? 43 : $baseUrl.hashCode());
        String $baseSign = this.getBaseSign();
        result = result * 59 + ($baseSign == null ? 43 : $baseSign.hashCode());
        String $paperZipSize = this.getPaperZipSize();
        result = result * 59 + ($paperZipSize == null ? 43 : $paperZipSize.hashCode());
        String $paperZipMd5 = this.getPaperZipMd5();
        result = result * 59 + ($paperZipMd5 == null ? 43 : $paperZipMd5.hashCode());
        String $version = this.getVersion();
        result = result * 59 + ($version == null ? 43 : $version.hashCode());
        String $items = this.getItems();
        result = result * 59 + ($items == null ? 43 : $items.hashCode());
        String $personalPaperType = this.getPersonalPaperType();
        result = result * 59 + ($personalPaperType == null ? 43 : $personalPaperType.hashCode());
        return result;
    }

    public String toString() {
        return "AiResPaperInfo(id=" + this.getId() + ", code=" + this.getCode() + ", name=" + this.getName() + ", templateCode=" + this.getTemplateCode() + ", templateName=" + this.getTemplateName() + ", paperType=" + this.getPaperType() + ", paperTypeName=" + this.getPaperTypeName() + ", createTime=" + this.getCreateTime() + ", updateTime=" + this.getUpdateTime() + ", baseUrl=" + this.getBaseUrl() + ", baseSign=" + this.getBaseSign() + ", paperZipSize=" + this.getPaperZipSize() + ", paperZipMd5=" + this.getPaperZipMd5() + ", version=" + this.getVersion() + ", items=" + this.getItems() + ", personalPaperType=" + this.getPersonalPaperType() + ")";
    }
}

