/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

public class ExamTaskPaperAuthDTO {
    public String paperId;
    public String paperName;
    public Integer paperStatus;

    public void setPaperStatus(Integer paperStatus) {
        this.paperStatus = paperStatus;
    }

    public Integer getPaperStatus() {
        return this.paperStatus;
    }
}

