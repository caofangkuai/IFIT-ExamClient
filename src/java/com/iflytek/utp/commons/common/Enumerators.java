/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.common;

public class Enumerators {
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Enumerators)) {
            return false;
        }
        Enumerators other = (Enumerators)o;
        return other.canEqual(this);
    }

    protected boolean canEqual(Object other) {
        return other instanceof Enumerators;
    }

    public int hashCode() {
        boolean result = true;
        return 1;
    }

    public String toString() {
        return "Enumerators()";
    }

    public static enum BatchState {
        None(0, "\u9ed8\u8ba4\u9636\u6bb5"),
        Prepare(1, "\u51c6\u5907\u9636\u6bb5"),
        Begin(2, "\u5f00\u59cb\u9636\u6bb5"),
        End(3, "\u7ed3\u675f\u9636\u6bb5");

        private int code;
        private String desc;

        private BatchState(int i, String s) {
            this.code = i;
            this.desc = s;
        }
    }

    public static enum BatchType {
        Nonoe(0, "\u9ed8\u8ba4\u72b6\u6001"),
        Normal(1, "\u6b63\u5e38\u573a\u6b21"),
        Reserve(2, "\u5907\u7528\u573a\u6b21");

        private int code;
        private String desc;

        private BatchType(int i, String s) {
            this.code = i;
            this.desc = s;
        }
    }

    public static enum ExamState {
        Default(0, "\u9ed8\u8ba4\u72b6\u6001"),
        ExamFinished(1, "\u5b8c\u6210"),
        ExamUnFinished(2, "\u672a\u5b8c\u6210"),
        AudioAbnormal(3, "\u8bed\u97f3\u5f02\u5e38");

        private int code;
        private String desc;

        private ExamState(int i, String s) {
            this.code = i;
            this.desc = s;
        }
    }

    public static enum ResultFlag {
        Default(0, "\u9ed8\u8ba4"),
        UnattendExam(1, "\u7f3a\u8003"),
        ReExaminee(2, "\u91cd\u8003"),
        CancelExam(3, "\u53d6\u6d88\u8003\u8bd5\u8d44\u683c"),
        SucceddExam(4, "\u8003\u8bd5\u5b8c\u6210");

        private int code;
        private String desc;

        private ResultFlag(int i, String s) {
            this.code = i;
            this.desc = s;
        }
    }

    public static enum ExamineeOrigin {
        Arrange(0, "\u7f16\u6392\u8003\u751f"),
        ReExam(1, "\u91cd\u8003\u8003\u751f"),
        Privilege(2, "\u7279\u6743\u8003\u751f"),
        Activated(4, "\u73b0\u573a\u62a5\u540d");

        private int code;
        private String desc;

        private ExamineeOrigin(int i, String s) {
            this.code = i;
            this.desc = s;
        }
    }

    public static enum ExamCategory {
        NoLimited(1, "\u975e\u9650\u5236\u6027\u7f16\u6392"),
        Limited(2, "\u9650\u5236\u6027\u7f16\u6392");

        private int code;
        private String desc;

        private ExamCategory(int i, String s) {
            this.code = i;
            this.desc = s;
        }
    }

    public static enum AllowRollbackOper {
        NotAllow(0, "\u5141\u8bb8\u91cd\u8003"),
        Allow(1, "\u4e0d\u5141\u8bb8");

        private int code;
        private String desc;

        private AllowRollbackOper(int code, String name) {
            this.code = code;
            this.desc = name;
        }
    }
}

