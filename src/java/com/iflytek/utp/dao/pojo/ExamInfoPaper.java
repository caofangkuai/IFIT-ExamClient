/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import java.io.Serializable;

public class ExamInfoPaper
implements Serializable {
    private static final long serialVersionUID = -1355572897866522911L;
    private int id;
    private String paperId;
    private String paperCode;
    private String md5Code;
    private String paperName;
    private String templateCode;
    private String salt;
    private String size;
    private String fileUrl;
    private String createDate;
    private String updateDate;
    private String serDownloadDate;
    private String serUpdateDate;
    private Integer resType;
    private Boolean isUpdate;
    private Boolean usingState;

    public int getId() {
        return this.id;
    }

    public String getPaperId() {
        return this.paperId;
    }

    public String getPaperCode() {
        return this.paperCode;
    }

    public String getMd5Code() {
        return this.md5Code;
    }

    public String getPaperName() {
        return this.paperName;
    }

    public String getTemplateCode() {
        return this.templateCode;
    }

    public String getSalt() {
        return this.salt;
    }

    public String getSize() {
        return this.size;
    }

    public String getFileUrl() {
        return this.fileUrl;
    }

    public String getCreateDate() {
        return this.createDate;
    }

    public String getUpdateDate() {
        return this.updateDate;
    }

    public String getSerDownloadDate() {
        return this.serDownloadDate;
    }

    public String getSerUpdateDate() {
        return this.serUpdateDate;
    }

    public Integer getResType() {
        return this.resType;
    }

    public Boolean getIsUpdate() {
        return this.isUpdate;
    }

    public Boolean getUsingState() {
        return this.usingState;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setPaperId(String paperId) {
        this.paperId = paperId;
    }

    public void setPaperCode(String paperCode) {
        this.paperCode = paperCode;
    }

    public void setMd5Code(String md5Code) {
        this.md5Code = md5Code;
    }

    public void setPaperName(String paperName) {
        this.paperName = paperName;
    }

    public void setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
    }

    public void setSalt(String salt) {
        this.salt = salt;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }

    public void setUpdateDate(String updateDate) {
        this.updateDate = updateDate;
    }

    public void setSerDownloadDate(String serDownloadDate) {
        this.serDownloadDate = serDownloadDate;
    }

    public void setSerUpdateDate(String serUpdateDate) {
        this.serUpdateDate = serUpdateDate;
    }

    public void setResType(Integer resType) {
        this.resType = resType;
    }

    public void setIsUpdate(Boolean isUpdate) {
        this.isUpdate = isUpdate;
    }

    public void setUsingState(Boolean usingState) {
        this.usingState = usingState;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ExamInfoPaper)) {
            return false;
        }
        ExamInfoPaper other = (ExamInfoPaper)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getId() != other.getId()) {
            return false;
        }
        String this$paperId = this.getPaperId();
        String other$paperId = other.getPaperId();
        if (this$paperId == null ? other$paperId != null : !this$paperId.equals(other$paperId)) {
            return false;
        }
        String this$paperCode = this.getPaperCode();
        String other$paperCode = other.getPaperCode();
        if (this$paperCode == null ? other$paperCode != null : !this$paperCode.equals(other$paperCode)) {
            return false;
        }
        String this$md5Code = this.getMd5Code();
        String other$md5Code = other.getMd5Code();
        if (this$md5Code == null ? other$md5Code != null : !this$md5Code.equals(other$md5Code)) {
            return false;
        }
        String this$paperName = this.getPaperName();
        String other$paperName = other.getPaperName();
        if (this$paperName == null ? other$paperName != null : !this$paperName.equals(other$paperName)) {
            return false;
        }
        String this$templateCode = this.getTemplateCode();
        String other$templateCode = other.getTemplateCode();
        if (this$templateCode == null ? other$templateCode != null : !this$templateCode.equals(other$templateCode)) {
            return false;
        }
        String this$salt = this.getSalt();
        String other$salt = other.getSalt();
        if (this$salt == null ? other$salt != null : !this$salt.equals(other$salt)) {
            return false;
        }
        String this$size = this.getSize();
        String other$size = other.getSize();
        if (this$size == null ? other$size != null : !this$size.equals(other$size)) {
            return false;
        }
        String this$fileUrl = this.getFileUrl();
        String other$fileUrl = other.getFileUrl();
        if (this$fileUrl == null ? other$fileUrl != null : !this$fileUrl.equals(other$fileUrl)) {
            return false;
        }
        String this$createDate = this.getCreateDate();
        String other$createDate = other.getCreateDate();
        if (this$createDate == null ? other$createDate != null : !this$createDate.equals(other$createDate)) {
            return false;
        }
        String this$updateDate = this.getUpdateDate();
        String other$updateDate = other.getUpdateDate();
        if (this$updateDate == null ? other$updateDate != null : !this$updateDate.equals(other$updateDate)) {
            return false;
        }
        String this$serDownloadDate = this.getSerDownloadDate();
        String other$serDownloadDate = other.getSerDownloadDate();
        if (this$serDownloadDate == null ? other$serDownloadDate != null : !this$serDownloadDate.equals(other$serDownloadDate)) {
            return false;
        }
        String this$serUpdateDate = this.getSerUpdateDate();
        String other$serUpdateDate = other.getSerUpdateDate();
        if (this$serUpdateDate == null ? other$serUpdateDate != null : !this$serUpdateDate.equals(other$serUpdateDate)) {
            return false;
        }
        Integer this$resType = this.getResType();
        Integer other$resType = other.getResType();
        if (this$resType == null ? other$resType != null : !((Object)this$resType).equals(other$resType)) {
            return false;
        }
        Boolean this$isUpdate = this.getIsUpdate();
        Boolean other$isUpdate = other.getIsUpdate();
        if (this$isUpdate == null ? other$isUpdate != null : !((Object)this$isUpdate).equals(other$isUpdate)) {
            return false;
        }
        Boolean this$usingState = this.getUsingState();
        Boolean other$usingState = other.getUsingState();
        return !(this$usingState == null ? other$usingState != null : !((Object)this$usingState).equals(other$usingState));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ExamInfoPaper;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getId();
        String $paperId = this.getPaperId();
        result = result * 59 + ($paperId == null ? 43 : $paperId.hashCode());
        String $paperCode = this.getPaperCode();
        result = result * 59 + ($paperCode == null ? 43 : $paperCode.hashCode());
        String $md5Code = this.getMd5Code();
        result = result * 59 + ($md5Code == null ? 43 : $md5Code.hashCode());
        String $paperName = this.getPaperName();
        result = result * 59 + ($paperName == null ? 43 : $paperName.hashCode());
        String $templateCode = this.getTemplateCode();
        result = result * 59 + ($templateCode == null ? 43 : $templateCode.hashCode());
        String $salt = this.getSalt();
        result = result * 59 + ($salt == null ? 43 : $salt.hashCode());
        String $size = this.getSize();
        result = result * 59 + ($size == null ? 43 : $size.hashCode());
        String $fileUrl = this.getFileUrl();
        result = result * 59 + ($fileUrl == null ? 43 : $fileUrl.hashCode());
        String $createDate = this.getCreateDate();
        result = result * 59 + ($createDate == null ? 43 : $createDate.hashCode());
        String $updateDate = this.getUpdateDate();
        result = result * 59 + ($updateDate == null ? 43 : $updateDate.hashCode());
        String $serDownloadDate = this.getSerDownloadDate();
        result = result * 59 + ($serDownloadDate == null ? 43 : $serDownloadDate.hashCode());
        String $serUpdateDate = this.getSerUpdateDate();
        result = result * 59 + ($serUpdateDate == null ? 43 : $serUpdateDate.hashCode());
        Integer $resType = this.getResType();
        result = result * 59 + ($resType == null ? 43 : ((Object)$resType).hashCode());
        Boolean $isUpdate = this.getIsUpdate();
        result = result * 59 + ($isUpdate == null ? 43 : ((Object)$isUpdate).hashCode());
        Boolean $usingState = this.getUsingState();
        result = result * 59 + ($usingState == null ? 43 : ((Object)$usingState).hashCode());
        return result;
    }

    public String toString() {
        return "ExamInfoPaper(id=" + this.getId() + ", paperId=" + this.getPaperId() + ", paperCode=" + this.getPaperCode() + ", md5Code=" + this.getMd5Code() + ", paperName=" + this.getPaperName() + ", templateCode=" + this.getTemplateCode() + ", salt=" + this.getSalt() + ", size=" + this.getSize() + ", fileUrl=" + this.getFileUrl() + ", createDate=" + this.getCreateDate() + ", updateDate=" + this.getUpdateDate() + ", serDownloadDate=" + this.getSerDownloadDate() + ", serUpdateDate=" + this.getSerUpdateDate() + ", resType=" + this.getResType() + ", isUpdate=" + this.getIsUpdate() + ", usingState=" + this.getUsingState() + ")";
    }
}

