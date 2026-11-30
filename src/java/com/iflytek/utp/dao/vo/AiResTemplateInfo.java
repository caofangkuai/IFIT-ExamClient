/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.vo;

import com.alibaba.fastjson.JSONArray;
import java.io.Serializable;

public class AiResTemplateInfo
implements Serializable {
    private static final long serialVersionUID = -987654321098765432L;
    private String id;
    private String identifier;
    private String name;
    private String baseUrl;
    private String baseSign;
    private String paperFlow;
    private String paperFlowJK;
    private String paperFlowGCH;
    private String costTime;
    private String materials;
    private String Version;
    private JSONArray sections;

    public String getId() {
        return this.id;
    }

    public String getIdentifier() {
        return this.identifier;
    }

    public String getName() {
        return this.name;
    }

    public String getBaseUrl() {
        return this.baseUrl;
    }

    public String getBaseSign() {
        return this.baseSign;
    }

    public String getPaperFlow() {
        return this.paperFlow;
    }

    public String getPaperFlowJK() {
        return this.paperFlowJK;
    }

    public String getPaperFlowGCH() {
        return this.paperFlowGCH;
    }

    public String getCostTime() {
        return this.costTime;
    }

    public String getMaterials() {
        return this.materials;
    }

    public String getVersion() {
        return this.Version;
    }

    public JSONArray getSections() {
        return this.sections;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public void setBaseSign(String baseSign) {
        this.baseSign = baseSign;
    }

    public void setPaperFlow(String paperFlow) {
        this.paperFlow = paperFlow;
    }

    public void setPaperFlowJK(String paperFlowJK) {
        this.paperFlowJK = paperFlowJK;
    }

    public void setPaperFlowGCH(String paperFlowGCH) {
        this.paperFlowGCH = paperFlowGCH;
    }

    public void setCostTime(String costTime) {
        this.costTime = costTime;
    }

    public void setMaterials(String materials) {
        this.materials = materials;
    }

    public void setVersion(String Version2) {
        this.Version = Version2;
    }

    public void setSections(JSONArray sections) {
        this.sections = sections;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof AiResTemplateInfo)) {
            return false;
        }
        AiResTemplateInfo other = (AiResTemplateInfo)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$id = this.getId();
        String other$id = other.getId();
        if (this$id == null ? other$id != null : !this$id.equals(other$id)) {
            return false;
        }
        String this$identifier = this.getIdentifier();
        String other$identifier = other.getIdentifier();
        if (this$identifier == null ? other$identifier != null : !this$identifier.equals(other$identifier)) {
            return false;
        }
        String this$name = this.getName();
        String other$name = other.getName();
        if (this$name == null ? other$name != null : !this$name.equals(other$name)) {
            return false;
        }
        String this$baseUrl = this.getBaseUrl();
        String other$baseUrl = other.getBaseUrl();
        if (this$baseUrl == null ? other$baseUrl != null : !this$baseUrl.equals(other$baseUrl)) {
            return false;
        }
        String this$baseSign = this.getBaseSign();
        String other$baseSign = other.getBaseSign();
        if (this$baseSign == null ? other$baseSign != null : !this$baseSign.equals(other$baseSign)) {
            return false;
        }
        String this$paperFlow = this.getPaperFlow();
        String other$paperFlow = other.getPaperFlow();
        if (this$paperFlow == null ? other$paperFlow != null : !this$paperFlow.equals(other$paperFlow)) {
            return false;
        }
        String this$paperFlowJK = this.getPaperFlowJK();
        String other$paperFlowJK = other.getPaperFlowJK();
        if (this$paperFlowJK == null ? other$paperFlowJK != null : !this$paperFlowJK.equals(other$paperFlowJK)) {
            return false;
        }
        String this$paperFlowGCH = this.getPaperFlowGCH();
        String other$paperFlowGCH = other.getPaperFlowGCH();
        if (this$paperFlowGCH == null ? other$paperFlowGCH != null : !this$paperFlowGCH.equals(other$paperFlowGCH)) {
            return false;
        }
        String this$costTime = this.getCostTime();
        String other$costTime = other.getCostTime();
        if (this$costTime == null ? other$costTime != null : !this$costTime.equals(other$costTime)) {
            return false;
        }
        String this$materials = this.getMaterials();
        String other$materials = other.getMaterials();
        if (this$materials == null ? other$materials != null : !this$materials.equals(other$materials)) {
            return false;
        }
        String this$Version = this.getVersion();
        String other$Version = other.getVersion();
        if (this$Version == null ? other$Version != null : !this$Version.equals(other$Version)) {
            return false;
        }
        JSONArray this$sections = this.getSections();
        JSONArray other$sections = other.getSections();
        return !(this$sections == null ? other$sections != null : !((Object)this$sections).equals(other$sections));
    }

    protected boolean canEqual(Object other) {
        return other instanceof AiResTemplateInfo;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $id = this.getId();
        result = result * 59 + ($id == null ? 43 : $id.hashCode());
        String $identifier = this.getIdentifier();
        result = result * 59 + ($identifier == null ? 43 : $identifier.hashCode());
        String $name = this.getName();
        result = result * 59 + ($name == null ? 43 : $name.hashCode());
        String $baseUrl = this.getBaseUrl();
        result = result * 59 + ($baseUrl == null ? 43 : $baseUrl.hashCode());
        String $baseSign = this.getBaseSign();
        result = result * 59 + ($baseSign == null ? 43 : $baseSign.hashCode());
        String $paperFlow = this.getPaperFlow();
        result = result * 59 + ($paperFlow == null ? 43 : $paperFlow.hashCode());
        String $paperFlowJK = this.getPaperFlowJK();
        result = result * 59 + ($paperFlowJK == null ? 43 : $paperFlowJK.hashCode());
        String $paperFlowGCH = this.getPaperFlowGCH();
        result = result * 59 + ($paperFlowGCH == null ? 43 : $paperFlowGCH.hashCode());
        String $costTime = this.getCostTime();
        result = result * 59 + ($costTime == null ? 43 : $costTime.hashCode());
        String $materials = this.getMaterials();
        result = result * 59 + ($materials == null ? 43 : $materials.hashCode());
        String $Version = this.getVersion();
        result = result * 59 + ($Version == null ? 43 : $Version.hashCode());
        JSONArray $sections = this.getSections();
        result = result * 59 + ($sections == null ? 43 : ((Object)$sections).hashCode());
        return result;
    }

    public String toString() {
        return "AiResTemplateInfo(id=" + this.getId() + ", identifier=" + this.getIdentifier() + ", name=" + this.getName() + ", baseUrl=" + this.getBaseUrl() + ", baseSign=" + this.getBaseSign() + ", paperFlow=" + this.getPaperFlow() + ", paperFlowJK=" + this.getPaperFlowJK() + ", paperFlowGCH=" + this.getPaperFlowGCH() + ", costTime=" + this.getCostTime() + ", materials=" + this.getMaterials() + ", Version=" + this.getVersion() + ", sections=" + this.getSections() + ")";
    }
}

