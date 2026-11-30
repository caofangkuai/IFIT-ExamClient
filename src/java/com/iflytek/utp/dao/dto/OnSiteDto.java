/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.dto;

public class OnSiteDto {
    private String id;
    private String name;
    private Integer seat;
    private String card;
    private String school;

    public String getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public Integer getSeat() {
        return this.seat;
    }

    public String getCard() {
        return this.card;
    }

    public String getSchool() {
        return this.school;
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

    public void setCard(String card) {
        this.card = card;
    }

    public void setSchool(String school) {
        this.school = school;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof OnSiteDto)) {
            return false;
        }
        OnSiteDto other = (OnSiteDto)o;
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
        String this$card = this.getCard();
        String other$card = other.getCard();
        if (this$card == null ? other$card != null : !this$card.equals(other$card)) {
            return false;
        }
        String this$school = this.getSchool();
        String other$school = other.getSchool();
        return !(this$school == null ? other$school != null : !this$school.equals(other$school));
    }

    protected boolean canEqual(Object other) {
        return other instanceof OnSiteDto;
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
        String $card = this.getCard();
        result = result * 59 + ($card == null ? 43 : $card.hashCode());
        String $school = this.getSchool();
        result = result * 59 + ($school == null ? 43 : $school.hashCode());
        return result;
    }

    public String toString() {
        return "OnSiteDto(id=" + this.getId() + ", name=" + this.getName() + ", seat=" + this.getSeat() + ", card=" + this.getCard() + ", school=" + this.getSchool() + ")";
    }
}

