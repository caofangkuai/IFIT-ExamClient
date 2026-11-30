/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.dto;

public class ReExamAbsentListDto {
    private String id;
    private String name;
    private Integer seat;
    private String state;
    private String deal;
    private Integer batch;
    private String reExam;

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public Integer getSeat() {
        return this.seat;
    }

    public String getState() {
        return this.state;
    }

    public String getDeal() {
        return this.deal;
    }

    public Integer getBatch() {
        return this.batch;
    }

    public String getReExam() {
        return this.reExam;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSeat(Integer seat) {
        this.seat = seat;
    }

    public void setState(String state) {
        this.state = state;
    }

    public void setDeal(String deal) {
        this.deal = deal;
    }

    public void setBatch(Integer batch) {
        this.batch = batch;
    }

    public void setReExam(String reExam) {
        this.reExam = reExam;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ReExamAbsentListDto)) {
            return false;
        }
        ReExamAbsentListDto other = (ReExamAbsentListDto)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$id = this.getId();
        String other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        Integer this$seat = this.getSeat();
        Integer other$seat = other.getSeat();
        if (this$seat == null ? other$seat != null : !((Object)this$seat).equals(other$seat)) {
            return false;
        }
        String this$state = this.getState();
        String other$state = other.getState();
        if (this$state == null ? other$state != null : !this$state.equals(other$state)) {
            return false;
        }
        String this$deal = this.getDeal();
        String other$deal = other.getDeal();
        if (this$deal == null ? other$deal != null : !this$deal.equals(other$deal)) {
            return false;
        }
        Integer this$batch = this.getBatch();
        Integer other$batch = other.getBatch();
        if (this$batch == null ? other$batch != null : !((Object)this$batch).equals(other$batch)) {
            return false;
        }
        String this$reExam = this.getReExam();
        String other$reExam = other.getReExam();
        return !(this$reExam == null ? other$reExam != null : !this$reExam.equals(other$reExam));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ReExamAbsentListDto;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        Integer $seat = this.getSeat();
        result = result * 59 + ($seat == null ? 43 : ((Object)$seat).hashCode());
        String $state = this.getState();
        result = result * 59 + ($state == null ? 43 : $state.hashCode());
        String $deal = this.getDeal();
        result = result * 59 + ($deal == null ? 43 : $deal.hashCode());
        Integer $batch = this.getBatch();
        result = result * 59 + ($batch == null ? 43 : ((Object)$batch).hashCode());
        String $reExam = this.getReExam();
        result = result * 59 + ($reExam == null ? 43 : $reExam.hashCode());
        return result;
    }

    public String toString() {
        return "ReExamAbsentListDto(id=" + this.getId() + ", name=" + this.getName() + ", seat=" + this.getSeat() + ", state=" + this.getState() + ", deal=" + this.getDeal() + ", batch=" + this.getBatch() + ", reExam=" + this.getReExam() + ")";
    }
}

