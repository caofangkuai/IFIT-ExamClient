/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import com.iflytek.utp.dao.pojo.PaperList;
import java.io.Serializable;
import java.util.List;

public class PaperGroup
implements Serializable {
    private static final long serialVersionUID = 1790581362729788980L;
    private int id;
    private String code;
    private String name;
    private String password;
    private String beginTime;
    private String endTime;
    private String activeBeginTime;
    private String activeEndTime;
    private int status;
    private int type;
    private String batchList;
    private String memo;
    private int reserver1;
    private String reserver2;
    private String reserver3;
    private List<PaperList> papers;

    public int getId() {
        return this.id;
    }

    public String getCode() {
        return this.code;
    }

    public String getName() {
        return this.name;
    }

    public String getPassword() {
        return this.password;
    }

    public String getBeginTime() {
        return this.beginTime;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public String getActiveBeginTime() {
        return this.activeBeginTime;
    }

    public String getActiveEndTime() {
        return this.activeEndTime;
    }

    public int getStatus() {
        return this.status;
    }

    public int getType() {
        return this.type;
    }

    public String getBatchList() {
        return this.batchList;
    }

    public String getMemo() {
        return this.memo;
    }

    public int getReserver1() {
        return this.reserver1;
    }

    public String getReserver2() {
        return this.reserver2;
    }

    public String getReserver3() {
        return this.reserver3;
    }

    public List<PaperList> getPapers() {
        return this.papers;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setBeginTime(String beginTime) {
        this.beginTime = beginTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public void setActiveBeginTime(String activeBeginTime) {
        this.activeBeginTime = activeBeginTime;
    }

    public void setActiveEndTime(String activeEndTime) {
        this.activeEndTime = activeEndTime;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setBatchList(String batchList) {
        this.batchList = batchList;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public void setReserver1(int reserver1) {
        this.reserver1 = reserver1;
    }

    public void setReserver2(String reserver2) {
        this.reserver2 = reserver2;
    }

    public void setReserver3(String reserver3) {
        this.reserver3 = reserver3;
    }

    public void setPapers(List<PaperList> papers) {
        this.papers = papers;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PaperGroup)) {
            return false;
        }
        PaperGroup other = (PaperGroup)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getId() != other.getId()) {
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
        String this$password = this.getPassword();
        String other$password = other.getPassword();
        if (this$password == null ? other$password != null : !this$password.equals(other$password)) {
            return false;
        }
        String this$beginTime = this.getBeginTime();
        String other$beginTime = other.getBeginTime();
        if (this$beginTime == null ? other$beginTime != null : !this$beginTime.equals(other$beginTime)) {
            return false;
        }
        String this$endTime = this.getEndTime();
        String other$endTime = other.getEndTime();
        if (this$endTime == null ? other$endTime != null : !this$endTime.equals(other$endTime)) {
            return false;
        }
        String this$activeBeginTime = this.getActiveBeginTime();
        String other$activeBeginTime = other.getActiveBeginTime();
        if (this$activeBeginTime == null ? other$activeBeginTime != null : !this$activeBeginTime.equals(other$activeBeginTime)) {
            return false;
        }
        String this$activeEndTime = this.getActiveEndTime();
        String other$activeEndTime = other.getActiveEndTime();
        if (this$activeEndTime == null ? other$activeEndTime != null : !this$activeEndTime.equals(other$activeEndTime)) {
            return false;
        }
        if (this.getStatus() != other.getStatus()) {
            return false;
        }
        if (this.getType() != other.getType()) {
            return false;
        }
        String this$batchList = this.getBatchList();
        String other$batchList = other.getBatchList();
        if (this$batchList == null ? other$batchList != null : !this$batchList.equals(other$batchList)) {
            return false;
        }
        String this$memo = this.getMemo();
        String other$memo = other.getMemo();
        if (this$memo == null ? other$memo != null : !this$memo.equals(other$memo)) {
            return false;
        }
        if (this.getReserver1() != other.getReserver1()) {
            return false;
        }
        String this$reserver2 = this.getReserver2();
        String other$reserver2 = other.getReserver2();
        if (this$reserver2 == null ? other$reserver2 != null : !this$reserver2.equals(other$reserver2)) {
            return false;
        }
        String this$reserver3 = this.getReserver3();
        String other$reserver3 = other.getReserver3();
        if (this$reserver3 == null ? other$reserver3 != null : !this$reserver3.equals(other$reserver3)) {
            return false;
        }
        List<PaperList> this$papers = this.getPapers();
        List<PaperList> other$papers = other.getPapers();
        return !(this$papers == null ? other$papers != null : !((Object)this$papers).equals(other$papers));
    }

    protected boolean canEqual(Object other) {
        return other instanceof PaperGroup;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getId();
        String $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $password = this.getPassword();
        result = result * 59 + ($password == null ? 43 : $password.hashCode());
        String $beginTime = this.getBeginTime();
        result = result * 59 + ($beginTime == null ? 43 : $beginTime.hashCode());
        String $endTime = this.getEndTime();
        result = result * 59 + ($endTime == null ? 43 : $endTime.hashCode());
        String $activeBeginTime = this.getActiveBeginTime();
        result = result * 59 + ($activeBeginTime == null ? 43 : $activeBeginTime.hashCode());
        String $activeEndTime = this.getActiveEndTime();
        result = result * 59 + ($activeEndTime == null ? 43 : $activeEndTime.hashCode());
        result = result * 59 + this.getStatus();
        result = result * 59 + this.getType();
        String $batchList = this.getBatchList();
        result = result * 59 + ($batchList == null ? 43 : $batchList.hashCode());
        String $memo = this.getMemo();
        result = result * 59 + ($memo == null ? 43 : $memo.hashCode());
        result = result * 59 + this.getReserver1();
        String $reserver2 = this.getReserver2();
        result = result * 59 + ($reserver2 == null ? 43 : $reserver2.hashCode());
        String $reserver3 = this.getReserver3();
        result = result * 59 + ($reserver3 == null ? 43 : $reserver3.hashCode());
        List<PaperList> $papers = this.getPapers();
        result = result * 59 + ($papers == null ? 43 : ((Object)$papers).hashCode());
        return result;
    }

    public String toString() {
        return "PaperGroup(id=" + this.getId() + ", code=" + this.getCode() + ", name=" + this.getName() + ", password=" + this.getPassword() + ", beginTime=" + this.getBeginTime() + ", endTime=" + this.getEndTime() + ", activeBeginTime=" + this.getActiveBeginTime() + ", activeEndTime=" + this.getActiveEndTime() + ", status=" + this.getStatus() + ", type=" + this.getType() + ", batchList=" + this.getBatchList() + ", memo=" + this.getMemo() + ", reserver1=" + this.getReserver1() + ", reserver2=" + this.getReserver2() + ", reserver3=" + this.getReserver3() + ", papers=" + this.getPapers() + ")";
    }
}

