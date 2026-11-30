/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.TypeReference;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.serializer.SerializerFeature;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class JsonUtil {
    public static String toJsonString(Object object) {
        if (object == null) {
            return null;
        }
        return JSON.toJSONString(object, SerializerFeature.DisableCircularReferenceDetect);
    }

    public static String toJsonStringHaveNullKey(Object object) {
        if (object == null) {
            return null;
        }
        return JSON.toJSONString(object, SerializerFeature.DisableCircularReferenceDetect, SerializerFeature.WriteMapNullValue);
    }

    public static Map<String, Object> objectToMap(Object object) {
        HashMap<String, Object> result = new HashMap<String, Object>();
        if (object == null) {
            return result;
        }
        return JSON.parseObject(JsonUtil.toJsonString(object));
    }

    public static <T> T toObject(Map<String, Object> map, Class<T> clazz) {
        if (map == null) {
            return null;
        }
        return JSON.parseObject(JsonUtil.toJsonString(map), clazz);
    }

    public static <T> T toObject(Map<Object, Object> map, TypeReference<T> type) {
        if (map == null) {
            return null;
        }
        return JSON.parseObject(JsonUtil.toJsonString(map), type, new Feature[0]);
    }

    public static <T> T toObject(String result, Class<T> clazz) {
        if (result == null) {
            return null;
        }
        return JSON.parseObject(result, clazz);
    }

    public static <T> List<T> toList(String result, Class<T> clazz) {
        if (result == null) {
            return null;
        }
        return JSON.parseArray(result, clazz);
    }

    public static <T> T toObject(String result, TypeReference<T> type) {
        if (result == null) {
            return null;
        }
        return JSON.parseObject(result, type, new Feature[0]);
    }

    public static Integer getInteger(Map<?, ?> param, String key) {
        Number number = (Number)param.get(key);
        return number == null ? null : Integer.valueOf(number.intValue());
    }

    public static String getString(Map<?, ?> param, String key) {
        Object obj = param.get(key);
        if (obj == null || !(obj instanceof String)) {
            return null;
        }
        return (String)obj;
    }

    public static boolean getBoolean(Map<?, ?> param, String key) {
        return JsonUtil.getBoolean(param, key, false);
    }

    public static boolean getBoolean(Map<?, ?> param, String key, boolean defValue) {
        Boolean value = (Boolean)param.get(key);
        return value == null ? defValue : value;
    }

    public static String[] toStringArray(String jsonString) {
        JSONArray json = JSONArray.parseArray(jsonString);
        String[] objs = new String[json.size()];
        for (int i = 0; i < json.size(); ++i) {
            objs[i] = json.get(i).toString();
        }
        return objs;
    }
}

