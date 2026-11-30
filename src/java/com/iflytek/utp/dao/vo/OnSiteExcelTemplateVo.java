/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import cn.afterturn.easypoi.excel.annotation.Excel;
import java.io.Serializable;
import java.util.Objects;

public class OnSiteExcelTemplateVo
implements Serializable {
    private static final long serialVersionUID = 1L;
    @Excel(name="\u59d3\u540d")
    private String examineeName;
    @Excel(name="\u6027\u522b")
    private String gender;
    @Excel(name="\u8003\u8bd5\u573a\u6b21")
    private Integer batchNum;
    @Excel(name="\u51c6\u8003\u8bc1\u53f7")
    private String examineeId;
    @Excel(name="\u8bc1\u4ef6\u53f7")
    private String cardId;
    @Excel(name="\u751f\u6e90\u6821")
    private String schoolName;
    private Integer arrangedCode;

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        OnSiteExcelTemplateVo vo = (OnSiteExcelTemplateVo)o;
        return Objects.equals(this.examineeId, vo.examineeId);
    }

    public int hashCode() {
        return Objects.hash(this.examineeId);
    }

    public String getExamineeName() {
        return this.examineeName;
    }

    public String getGender() {
        return this.gender;
    }

    public Integer getBatchNum() {
        return this.batchNum;
    }

    public String getExamineeId() {
        return this.examineeId;
    }

    public String getCardId() {
        return this.cardId;
    }

    public String getSchoolName() {
        return this.schoolName;
    }

    public Integer getArrangedCode() {
        return this.arrangedCode;
    }

    public void setExamineeName(String examineeName) {
        this.examineeName = examineeName;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setBatchNum(Integer batchNum) {
        this.batchNum = batchNum;
    }

    public void setExamineeId(String examineeId) {
        this.examineeId = examineeId;
    }

    public void setCardId(String cardId) {
        this.cardId = cardId;
    }

    public void setSchoolName(String schoolName) {
        this.schoolName = schoolName;
    }

    public void setArrangedCode(Integer arrangedCode) {
        this.arrangedCode = arrangedCode;
    }

    public String toString() {
        return "OnSiteExcelTemplateVo(examineeName=" + this.getExamineeName() + ", gender=" + this.getGender() + ", batchNum=" + this.getBatchNum() + ", examineeId=" + this.getExamineeId() + ", cardId=" + this.getCardId() + ", schoolName=" + this.getSchoolName() + ", arrangedCode=" + this.getArrangedCode() + ")";
    }
}

