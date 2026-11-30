/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.annotation;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(value={ElementType.PARAMETER})
@Retention(value=RetentionPolicy.RUNTIME)
@Documented
public @interface SingleParam {
    public String value();

    public boolean required() default true;

    public String defaultValue() default "";
}

