/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.handler;

import com.alibaba.fastjson.JSONObject;
import com.iflytek.utp.commons.annotation.SingleParam;
import java.io.BufferedReader;
import javax.servlet.http.HttpServletRequest;
import org.springframework.core.MethodParameter;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

public class SingleParamResolver
implements HandlerMethodArgumentResolver {
    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return parameter.hasParameterAnnotation(SingleParam.class);
    }

    @Override
    public Object resolveArgument(MethodParameter parameter, ModelAndViewContainer mavContainer, NativeWebRequest webRequest, WebDataBinderFactory binderFactory) throws Exception {
        String paramName;
        int rd;
        SingleParam singleParam = parameter.getParameterAnnotation(SingleParam.class);
        HttpServletRequest request = webRequest.getNativeRequest(HttpServletRequest.class);
        BufferedReader reader = request.getReader();
        StringBuilder sb = new StringBuilder();
        char[] buf = new char[1024];
        while ((rd = reader.read(buf)) != -1) {
            sb.append(buf, 0, rd);
        }
        JSONObject jsonObject = JSONObject.parseObject(sb.toString());
        if (!jsonObject.containsKey(paramName = singleParam.value()) || jsonObject.get(paramName) == null) {
            throw new MissingServletRequestParameterException(paramName, parameter.getNestedParameterType().getSimpleName());
        }
        if (!jsonObject.get(paramName).getClass().equals(parameter.getNestedParameterType())) {
            throw new IllegalArgumentException(paramName + " \u7c7b\u578b\u4e0d\u6b63\u786e");
        }
        return jsonObject.get(paramName);
    }
}

