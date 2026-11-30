/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import com.iflytek.utp.dao.pojo.QuestionAudio;
import java.io.Serializable;
import java.util.List;

public class Section
implements Serializable {
    private static final long serialVersionUID = 1102974109710208631L;
    private String sectionName;
    private Integer sectionIndex;
    private List<QuestionAudio> questionAudioList;

    public String getSectionName() {
        return this.sectionName;
    }

    public Integer getSectionIndex() {
        return this.sectionIndex;
    }

    public List<QuestionAudio> getQuestionAudioList() {
        return this.questionAudioList;
    }

    public void setSectionName(String sectionName) {
        this.sectionName = sectionName;
    }

    public void setSectionIndex(Integer sectionIndex) {
        this.sectionIndex = sectionIndex;
    }

    public void setQuestionAudioList(List<QuestionAudio> questionAudioList) {
        this.questionAudioList = questionAudioList;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Section)) {
            return false;
        }
        Section other = (Section)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$sectionName = this.getSectionName();
        String other$sectionName = other.getSectionName();
        if (this$sectionName == null ? other$sectionName != null : !this$sectionName.equals(other$sectionName)) {
            return false;
        }
        Integer this$sectionIndex = this.getSectionIndex();
        Integer other$sectionIndex = other.getSectionIndex();
        if (this$sectionIndex == null ? other$sectionIndex != null : !((Object)this$sectionIndex).equals(other$sectionIndex)) {
            return false;
        }
        List<QuestionAudio> this$questionAudioList = this.getQuestionAudioList();
        List<QuestionAudio> other$questionAudioList = other.getQuestionAudioList();
        return !(this$questionAudioList == null ? other$questionAudioList != null : !((Object)this$questionAudioList).equals(other$questionAudioList));
    }

    protected boolean canEqual(Object other) {
        return other instanceof Section;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $sectionName = this.getSectionName();
        result = result * 59 + ($sectionName == null ? 43 : $sectionName.hashCode());
        Integer $sectionIndex = this.getSectionIndex();
        result = result * 59 + ($sectionIndex == null ? 43 : ((Object)$sectionIndex).hashCode());
        List<QuestionAudio> $questionAudioList = this.getQuestionAudioList();
        result = result * 59 + ($questionAudioList == null ? 43 : ((Object)$questionAudioList).hashCode());
        return result;
    }

    public String toString() {
        return "Section(sectionName=" + this.getSectionName() + ", sectionIndex=" + this.getSectionIndex() + ", questionAudioList=" + this.getQuestionAudioList() + ")";
    }
}

