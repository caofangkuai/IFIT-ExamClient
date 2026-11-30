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
        None(0, "默认阶段"),
        Prepare(1, "准备阶段"),
        Begin(2, "开始阶段"),
        End(3, "结束阶段");

        private int code;
        private String desc;

        private BatchState(int i, String s) {
            this.code = i;
            this.desc = s;
        }
    }

    public static enum BatchType {
        Nonoe(0, "默认状态"),
        Normal(1, "正常场次"),
        Reserve(2, "备用场次");

        private int code;
        private String desc;

        private BatchType(int i, String s) {
            this.code = i;
            this.desc = s;
        }
    }

    public static enum ExamState {
        Default(0, "默认状态"),
        ExamFinished(1, "完成"),
        ExamUnFinished(2, "未完成"),
        AudioAbnormal(3, "语音异常");

        private int code;
        private String desc;

        private ExamState(int i, String s) {
            this.code = i;
            this.desc = s;
        }
    }

    public static enum ResultFlag {
        Default(0, "默认"),
        UnattendExam(1, "缺考"),
        ReExaminee(2, "重考"),
        CancelExam(3, "取消考试资格"),
        SucceddExam(4, "考试完成");

        private int code;
        private String desc;

        private ResultFlag(int i, String s) {
            this.code = i;
            this.desc = s;
        }
    }

    public static enum ExamineeOrigin {
        Arrange(0, "编排考生"),
        ReExam(1, "重考考生"),
        Privilege(2, "特权考生"),
        Activated(4, "现场报名");

        private int code;
        private String desc;

        private ExamineeOrigin(int i, String s) {
            this.code = i;
            this.desc = s;
        }
    }

    public static enum ExamCategory {
        NoLimited(1, "非限制性编排"),
        Limited(2, "限制性编排");

        private int code;
        private String desc;

        private ExamCategory(int i, String s) {
            this.code = i;
            this.desc = s;
        }
    }

    public static enum AllowRollbackOper {
        NotAllow(0, "允许重考"),
        Allow(1, "不允许");

        private int code;
        private String desc;

        private AllowRollbackOper(int code, String name) {
            this.code = code;
            this.desc = name;
        }
    }
}

