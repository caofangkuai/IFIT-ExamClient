/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import java.io.Serializable;

public class QuestionAudio
implements Serializable {
    private static final long serialVersionUID = -8830762725730644087L;
    private String id;
    private Integer questionIndex;
    private String audioName;
    private Boolean flag;
    private String audioPath;
    private String questionType;

    public String getId() {
        return this.id;
    }

    public Integer getQuestionIndex() {
        return this.questionIndex;
    }

    public String getAudioName() {
        return this.audioName;
    }

    public Boolean getFlag() {
        return this.flag;
    }

    public String getAudioPath() {
        return this.audioPath;
    }

    public String getQuestionType() {
        return this.questionType;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setQuestionIndex(Integer questionIndex) {
        this.questionIndex = questionIndex;
    }

    public void setAudioName(String audioName) {
        this.audioName = audioName;
    }

    public void setFlag(Boolean flag) {
        this.flag = flag;
    }

    public void setAudioPath(String audioPath) {
        this.audioPath = audioPath;
    }

    public void setQuestionType(String questionType) {
        this.questionType = questionType;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof QuestionAudio)) {
            return false;
        }
        QuestionAudio other = (QuestionAudio)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$id = this.getId();
        String other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) {
            return false;
        }
        Integer this$questionIndex = this.getQuestionIndex();
        Integer other$questionIndex = other.getQuestionIndex();
        if (this$questionIndex == null ? other$questionIndex != null : !((Object)this$questionIndex).equals(other$questionIndex)) {
            return false;
        }
        String this$audioName = this.getAudioName();
        String other$audioName = other.getAudioName();
        if (this$audioName == null ? other$audioName != null : !this$audioName.equals(other$audioName)) {
            return false;
        }
        Boolean this$flag = this.getFlag();
        Boolean other$flag = other.getFlag();
        if (this$flag == null ? other$flag != null : !((Object)this$flag).equals(other$flag)) {
            return false;
        }
        String this$audioPath = this.getAudioPath();
        String other$audioPath = other.getAudioPath();
        if (this$audioPath == null ? other$audioPath != null : !this$audioPath.equals(other$audioPath)) {
            return false;
        }
        String this$questionType = this.getQuestionType();
        String other$questionType = other.getQuestionType();
        return !(this$questionType == null ? other$questionType != null : !this$questionType.equals(other$questionType));
    }

    protected boolean canEqual(Object other) {
        return other instanceof QuestionAudio;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        Integer $questionIndex = this.getQuestionIndex();
        result = result * 59 + ($questionIndex == null ? 43 : ((Object)$questionIndex).hashCode());
        String $audioName = this.getAudioName();
        result = result * 59 + ($audioName == null ? 43 : $audioName.hashCode());
        Boolean $flag = this.getFlag();
        result = result * 59 + ($flag == null ? 43 : ((Object)$flag).hashCode());
        String $audioPath = this.getAudioPath();
        result = result * 59 + ($audioPath == null ? 43 : $audioPath.hashCode());
        String $questionType = this.getQuestionType();
        result = result * 59 + ($questionType == null ? 43 : $questionType.hashCode());
        return result;
    }

    public String toString() {
        return "QuestionAudio(id=" + this.getId() + ", questionIndex=" + this.getQuestionIndex() + ", audioName=" + this.getAudioName() + ", flag=" + this.getFlag() + ", audioPath=" + this.getAudioPath() + ", questionType=" + this.getQuestionType() + ")";
    }
}

