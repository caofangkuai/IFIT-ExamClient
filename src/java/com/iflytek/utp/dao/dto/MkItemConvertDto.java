/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.dto;

public class MkItemConvertDto {
    private String itemId;
    private String paperTemplateCode;
    private String templateCode;
    private String itemData;
    private String itemXmlData;

    public String getItemId() {
        return this.itemId;
    }

    public String getPaperTemplateCode() {
        return this.paperTemplateCode;
    }

    public String getTemplateCode() {
        return this.templateCode;
    }

    public String getItemData() {
        return this.itemData;
    }

    public String getItemXmlData() {
        return this.itemXmlData;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public void setPaperTemplateCode(String paperTemplateCode) {
        this.paperTemplateCode = paperTemplateCode;
    }

    public void setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
    }

    public void setItemData(String itemData) {
        this.itemData = itemData;
    }

    public void setItemXmlData(String itemXmlData) {
        this.itemXmlData = itemXmlData;
    }
}

