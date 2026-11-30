/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import com.iflytek.utp.dao.pojo.ResourceInfo;
import java.io.Serializable;
import java.util.List;

public class PaperList
implements Serializable {
    private static final long serialVersionUID = 7283692664289417545L;
    private int id;
    private String code;
    private String primitiveCode;
    private String name;
    private String itemList;
    private String paperGroupCode;
    private int status;
    private String memo;
    private String createTime;
    private String reserver1;
    private String reserver2;
    private Boolean reserver3;
    private String password;
    private List<ResourceInfo> resourceInfos;

    public int getId() {
        return this.id;
    }

    public String getCode() {
        return this.code;
    }

    public String getPrimitiveCode() {
        return this.primitiveCode;
    }

    public String getName() {
        return this.name;
    }

    public String getItemList() {
        return this.itemList;
    }

    public String getPaperGroupCode() {
        return this.paperGroupCode;
    }

    public int getStatus() {
        return this.status;
    }

    public String getMemo() {
        return this.memo;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public String getReserver1() {
        return this.reserver1;
    }

    public String getReserver2() {
        return this.reserver2;
    }

    public Boolean getReserver3() {
        return this.reserver3;
    }

    public String getPassword() {
        return this.password;
    }

    public List<ResourceInfo> getResourceInfos() {
        return this.resourceInfos;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setPrimitiveCode(String primitiveCode) {
        this.primitiveCode = primitiveCode;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setItemList(String itemList) {
        this.itemList = itemList;
    }

    public void setPaperGroupCode(String paperGroupCode) {
        this.paperGroupCode = paperGroupCode;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setMemo(String memo) {
        this.memo = memo;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }

    public void setReserver1(String reserver1) {
        this.reserver1 = reserver1;
    }

    public void setReserver2(String reserver2) {
        this.reserver2 = reserver2;
    }

    public void setReserver3(Boolean reserver3) {
        this.reserver3 = reserver3;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setResourceInfos(List<ResourceInfo> resourceInfos) {
        this.resourceInfos = resourceInfos;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof PaperList)) {
            return false;
        }
        PaperList other = (PaperList)o;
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
        String this$primitiveCode = this.getPrimitiveCode();
        String other$primitiveCode = other.getPrimitiveCode();
        if (this$primitiveCode == null ? other$primitiveCode != null : !this$primitiveCode.equals(other$primitiveCode)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$itemList = this.getItemList();
        String other$itemList = other.getItemList();
        if (this$itemList == null ? other$itemList != null : !this$itemList.equals(other$itemList)) {
            return false;
        }
        String this$paperGroupCode = this.getPaperGroupCode();
        String other$paperGroupCode = other.getPaperGroupCode();
        if (this$paperGroupCode == null ? other$paperGroupCode != null : !this$paperGroupCode.equals(other$paperGroupCode)) {
            return false;
        }
        if (this.getStatus() != other.getStatus()) {
            return false;
        }
        String this$memo = this.getMemo();
        String other$memo = other.getMemo();
        if (this$memo == null ? other$memo != null : !this$memo.equals(other$memo)) {
            return false;
        }
        String this$createTime = this.getCreateTime();
        String other$createTime = other.getCreateTime();
        if (this$createTime == null ? other$createTime != null : !this$createTime.equals(other$createTime)) {
            return false;
        }
        String this$reserver1 = this.getReserver1();
        String other$reserver1 = other.getReserver1();
        if (this$reserver1 == null ? other$reserver1 != null : !this$reserver1.equals(other$reserver1)) {
            return false;
        }
        String this$reserver2 = this.getReserver2();
        String other$reserver2 = other.getReserver2();
        if (this$reserver2 == null ? other$reserver2 != null : !this$reserver2.equals(other$reserver2)) {
            return false;
        }
        Boolean this$reserver3 = this.getReserver3();
        Boolean other$reserver3 = other.getReserver3();
        if (this$reserver3 == null ? other$reserver3 != null : !((Object)this$reserver3).equals(other$reserver3)) {
            return false;
        }
        String this$password = this.getPassword();
        String other$password = other.getPassword();
        if (this$password == null ? other$password != null : !this$password.equals(other$password)) {
            return false;
        }
        List<ResourceInfo> this$resourceInfos = this.getResourceInfos();
        List<ResourceInfo> other$resourceInfos = other.getResourceInfos();
        return !(this$resourceInfos == null ? other$resourceInfos != null : !((Object)this$resourceInfos).equals(other$resourceInfos));
    }

    protected boolean canEqual(Object other) {
        return other instanceof PaperList;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getId();
        String $code = this.getCode();
        result = result * 59 + ($code == null ? 43 : $code.hashCode());
        String $primitiveCode = this.getPrimitiveCode();
        result = result * 59 + ($primitiveCode == null ? 43 : $primitiveCode.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $itemList = this.getItemList();
        result = result * 59 + ($itemList == null ? 43 : $itemList.hashCode());
        String $paperGroupCode = this.getPaperGroupCode();
        result = result * 59 + ($paperGroupCode == null ? 43 : $paperGroupCode.hashCode());
        result = result * 59 + this.getStatus();
        String $memo = this.getMemo();
        result = result * 59 + ($memo == null ? 43 : $memo.hashCode());
        String $createTime = this.getCreateTime();
        result = result * 59 + ($createTime == null ? 43 : $createTime.hashCode());
        String $reserver1 = this.getReserver1();
        result = result * 59 + ($reserver1 == null ? 43 : $reserver1.hashCode());
        String $reserver2 = this.getReserver2();
        result = result * 59 + ($reserver2 == null ? 43 : $reserver2.hashCode());
        Boolean $reserver3 = this.getReserver3();
        result = result * 59 + ($reserver3 == null ? 43 : ((Object)$reserver3).hashCode());
        String $password = this.getPassword();
        result = result * 59 + ($password == null ? 43 : $password.hashCode());
        List<ResourceInfo> $resourceInfos = this.getResourceInfos();
        result = result * 59 + ($resourceInfos == null ? 43 : ((Object)$resourceInfos).hashCode());
        return result;
    }

    public String toString() {
        return "PaperList(id=" + this.getId() + ", code=" + this.getCode() + ", primitiveCode=" + this.getPrimitiveCode() + ", name=" + this.getName() + ", itemList=" + this.getItemList() + ", paperGroupCode=" + this.getPaperGroupCode() + ", status=" + this.getStatus() + ", memo=" + this.getMemo() + ", createTime=" + this.getCreateTime() + ", reserver1=" + this.getReserver1() + ", reserver2=" + this.getReserver2() + ", reserver3=" + this.getReserver3() + ", password=" + this.getPassword() + ", resourceInfos=" + this.getResourceInfos() + ")";
    }
}

