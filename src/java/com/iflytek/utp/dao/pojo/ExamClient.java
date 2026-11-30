/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.dao.pojo;

import com.iflytek.utp.dao.vo.EcpStateVo;
import com.iflytek.utp.dao.vo.ExamStateVo;
import java.io.Serializable;

public class ExamClient
implements Serializable {
    private String mac;
    private EcpStateVo ecpStateVo;
    private ExamStateVo examStateVo;

    public String getMac() {
        return this.mac;
    }

    public EcpStateVo getEcpStateVo() {
        return this.ecpStateVo;
    }

    public ExamStateVo getExamStateVo() {
        return this.examStateVo;
    }

    public void setMac(String mac) {
        this.mac = mac;
    }

    public void setEcpStateVo(EcpStateVo ecpStateVo) {
        this.ecpStateVo = ecpStateVo;
    }

    public void setExamStateVo(ExamStateVo examStateVo) {
        this.examStateVo = examStateVo;
    }

    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ExamClient)) {
            return false;
        }
        ExamClient other = (ExamClient)o;
        if (!other.canEqual(this)) {
            return false;
        }
        String this$mac = this.getMac();
        String other$mac = other.getMac();
        if (this$mac == null ? other$mac != null : !this$mac.equals(other$mac)) {
            return false;
        }
        EcpStateVo this$ecpStateVo = this.getEcpStateVo();
        EcpStateVo other$ecpStateVo = other.getEcpStateVo();
        if (this$ecpStateVo == null ? other$ecpStateVo != null : !((Object)this$ecpStateVo).equals(other$ecpStateVo)) {
            return false;
        }
        ExamStateVo this$examStateVo = this.getExamStateVo();
        ExamStateVo other$examStateVo = other.getExamStateVo();
        return !(this$examStateVo == null ? other$examStateVo != null : !((Object)this$examStateVo).equals(other$examStateVo));
    }

    protected boolean canEqual(Object other) {
        return other instanceof ExamClient;
    }

    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        String $mac = this.getMac();
        result = result * 59 + ($mac == null ? 43 : $mac.hashCode());
        EcpStateVo $ecpStateVo = this.getEcpStateVo();
        result = result * 59 + ($ecpStateVo == null ? 43 : ((Object)$ecpStateVo).hashCode());
        ExamStateVo $examStateVo = this.getExamStateVo();
        result = result * 59 + ($examStateVo == null ? 43 : ((Object)$examStateVo).hashCode());
        return result;
    }

    public String toString() {
        return "ExamClient(mac=" + this.getMac() + ", ecpStateVo=" + this.getEcpStateVo() + ", examStateVo=" + this.getExamStateVo() + ")";
    }
}

