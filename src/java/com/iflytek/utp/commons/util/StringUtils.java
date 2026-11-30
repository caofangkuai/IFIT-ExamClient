/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.lang3.ArrayUtils;

public class StringUtils
extends org.apache.commons.lang3.StringUtils {
    public static final String ATTR_PRIFIX_STR = "[";
    public static final String ATTR_SUFFIX_STR = "]";
    private static final String CHARSET_NAME = "UTF-8";
    private static Pattern REG_PATTERN = Pattern.compile("<.+?>");
    private static Pattern ATTR_PATTERN = Pattern.compile("\\{\\[");

    public static String replaceHtml(String html) {
        if (org.apache.commons.lang3.StringUtils.isBlank(html)) {
            return "";
        }
        Matcher m = REG_PATTERN.matcher(html);
        String s = m.replaceAll("");
        s = s.replaceAll("<[^>]*>", "");
        return s;
    }

    public static String abbr(String str, int length) {
        if (StringUtils.isBlank(str)) {
            return "";
        }
        try {
            StringBuilder sb = new StringBuilder();
            int currentLength = 0;
            for (char c : str.toCharArray()) {
                if ((currentLength += String.valueOf(c).getBytes("GBK").length) > length - 3) {
                    sb.append("...");
                    break;
                }
                sb.append(c);
            }
            return sb.toString();
        }
        catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static Integer[] toIntegerArray(String val, String regex) throws NumberFormatException {
        if (StringUtils.isBlank(val)) {
            return new Integer[0];
        }
        String[] valArr = val.split(regex);
        int arrLen = valArr.length;
        Integer[] it = new Integer[arrLen];
        for (int i = 0; i < arrLen; ++i) {
            it[i] = Integer.parseInt(valArr[i].trim());
        }
        return it;
    }

    public static String argsToString(Object[] args) {
        StringBuilder s = new StringBuilder("args:[");
        for (Object o : args) {
            s.append(o).append(",");
        }
        s.append(ATTR_SUFFIX_STR);
        return s.toString();
    }

    public static String getString(String[] sources) {
        StringBuilder target = new StringBuilder();
        if (sources.length == 0) {
            return "";
        }
        for (String source : sources) {
            target.append(source);
        }
        return target.toString();
    }

    public static String argsToString(List<String> list) {
        StringBuilder s = new StringBuilder();
        if (list == null || list.size() == 0) {
            return "";
        }
        s.append(list.get(0));
        for (int i = 1; i < list.size(); ++i) {
            s.append(",").append(list.get(i));
        }
        return s.toString();
    }

    public static String argsToString(List<String> list, String separator) {
        StringBuilder s = new StringBuilder();
        if (list == null || list.size() == 0) {
            return "";
        }
        s.append(list.get(0));
        for (int i = 1; i < list.size(); ++i) {
            s.append(separator).append(list.get(i));
        }
        return s.toString();
    }

    public static Boolean isNullOrEmpty(String ... str) {
        if (ArrayUtils.isEmpty(str)) {
            return true;
        }
        for (String s : str) {
            if (s != null && !s.isEmpty()) continue;
            return true;
        }
        return false;
    }

    public static boolean isBlank(String str) {
        return org.apache.commons.lang3.StringUtils.isBlank(str);
    }

    public static boolean isEmpty(String str) {
        return org.apache.commons.lang3.StringUtils.isEmpty(str);
    }

    public static boolean isNotBlank(String str) {
        return !StringUtils.isBlank(str);
    }

    public static boolean isNotEmpty(String str) {
        return !StringUtils.isEmpty(str);
    }

    public static boolean isEmpty(Collection<?> list) {
        return list == null || list.isEmpty();
    }

    public static boolean isEmpty(Map<?, ?> map) {
        return map == null || map.isEmpty();
    }

    public static boolean isNotEmpty(Collection<?> list) {
        return !StringUtils.isEmpty(list);
    }

    public static boolean isNotEmpty(Map<?, ?> map) {
        return !StringUtils.isEmpty(map);
    }

    public static boolean isNoneEmpty(String ... str) {
        return org.apache.commons.lang3.StringUtils.isNoneEmpty(str);
    }

    public static String trim(String str) {
        return org.apache.commons.lang3.StringUtils.trim(str);
    }

    public static boolean equals(String str1, String str2) {
        return org.apache.commons.lang3.StringUtils.equals(str1, str2);
    }

    public static boolean equalsIgnoreCase(String str1, String str2) {
        return org.apache.commons.lang3.StringUtils.equalsIgnoreCase(str1, str2);
    }

    public static String upperCase(String str) {
        return org.apache.commons.lang3.StringUtils.upperCase(str);
    }

    public static String lowerCase(String str) {
        return org.apache.commons.lang3.StringUtils.lowerCase(str);
    }

    public static String htmlEscape(String content) {
        if (StringUtils.isNullOrEmpty(content).booleanValue()) {
            return "";
        }
        String html = content;
        html = html.replaceAll("&amp;", "&");
        html = html.replace("&quot;", "\"");
        html = html.replace("&nbsp;&nbsp;", "\t");
        html = html.replace("&nbsp;", " ");
        html = html.replace("&lt;", "<");
        html = html.replaceAll("&gt;", ">");
        return html;
    }

    public static String setAttrValue(String attrStr, String key, String value) {
        String temStr;
        if (StringUtils.isNullOrEmpty(attrStr).booleanValue()) {
            attrStr = "";
        }
        if (StringUtils.isNullOrEmpty(value).booleanValue()) {
            value = "";
        }
        if (null == (temStr = org.apache.commons.lang3.StringUtils.substringBetween(attrStr, ATTR_PRIFIX_STR + key + ATTR_SUFFIX_STR))) {
            attrStr = attrStr + String.format("%s%s%s%s", "{", ATTR_PRIFIX_STR + key + ATTR_SUFFIX_STR, value.trim(), ATTR_PRIFIX_STR + key + ATTR_SUFFIX_STR + "}");
        } else {
            String newAttr = String.format("%s%s%s%s", "{", ATTR_PRIFIX_STR + key + ATTR_SUFFIX_STR, value.trim(), ATTR_PRIFIX_STR + key + ATTR_SUFFIX_STR + "}");
            temStr = String.format("%s%s%s%s", "{", ATTR_PRIFIX_STR + key + ATTR_SUFFIX_STR, temStr.trim(), ATTR_PRIFIX_STR + key + ATTR_SUFFIX_STR + "}");
            attrStr = attrStr.replace(temStr, newAttr);
        }
        return attrStr;
    }

    public static String getAttrValue(String attrStr, String key) {
        return org.apache.commons.lang3.StringUtils.substringBetween(attrStr, ATTR_PRIFIX_STR + key.trim() + ATTR_SUFFIX_STR);
    }

    public static Hashtable<String, String> getHashTableAttr(List<String> keys, String attrString) {
        if (keys == null || keys.size() == 0) {
            return new Hashtable<String, String>();
        }
        Hashtable<String, String> table = new Hashtable<String, String>();
        for (String Key2 : keys) {
            table.put(Key2, StringUtils.getAttrValue(attrString, Key2));
        }
        return table;
    }

    public static String[] getBianMaKeyList(String bmExpression) {
        if ((bmExpression = bmExpression.replaceAll("\\%\\%", "%")).startsWith("%")) {
            bmExpression = bmExpression.substring(1);
        }
        if (bmExpression.endsWith("%")) {
            bmExpression = bmExpression.substring(0, bmExpression.length() - 1);
        }
        bmExpression = bmExpression.replaceAll("\\%", ",");
        return bmExpression.split(",");
    }

    public static Hashtable<String, String> getAttrAllKeyValue(String attrStr) {
        String tempStr = "";
        String keyString = "";
        String[] ms = ATTR_PATTERN.split(attrStr);
        String keyItem = "";
        Hashtable<String, String> tableHashtable = new Hashtable<String, String>();
        for (int i = 0; i < ms.length; ++i) {
            keyItem = ms[i];
            if (StringUtils.isEmpty(keyItem.trim())) continue;
            tempStr = StringUtils.getAttrValue(attrStr, keyItem = keyItem.substring(0, keyItem.indexOf(93)));
            if (tempStr == null) {
                tempStr = "";
            }
            tableHashtable.put(keyItem, tempStr);
        }
        return tableHashtable;
    }

    public static Map<String, String> getPermission(String str1, String str2, String str3) {
        HashMap<String, String> multiMap = new HashMap<String, String>();
        if (StringUtils.isBlank(str1) || StringUtils.isBlank(str2) || StringUtils.isBlank(str3)) {
            return null;
        }
        String[] xianzhi = str1.split(",");
        for (int i = 0; i < xianzhi.length; ++i) {
            if (i < xianzhi.length - 1) {
                if ("1".equals(str2.substring(0, str2.indexOf(",")))) {
                    multiMap.put(str3, xianzhi[i]);
                }
                str2 = str2.substring(str2.indexOf(",") + 1);
                continue;
            }
            if (!"1".equals(str2)) continue;
            multiMap.put(str3, xianzhi[i]);
        }
        return multiMap;
    }

    public static List<String> transPermission(Map<String, String> map) {
        ArrayList<String> list = new ArrayList<String>();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            list.add(new StringBuffer(key).append(":").append(value).toString());
        }
        return list;
    }

    public static String createCharacter(Graphics g) {
        char[] codeSeq = new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'J', 'K', 'M', 'N', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '2', '3', '4', '5', '6', '7', '8', '9'};
        String[] fontTypes = new String[]{"Arial", "Arial Black", "AvantGarde Bk BT", "Calibri"};
        SecureRandom random = null;
        try {
            random = SecureRandom.getInstanceStrong();
        }
        catch (NoSuchAlgorithmException e) {
            return null;
        }
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < 4; ++i) {
            String r = String.valueOf(codeSeq[random.nextInt(codeSeq.length)]);
            g.setColor(new Color(50 + random.nextInt(100), 50 + random.nextInt(100), 50 + random.nextInt(100)));
            g.setFont(new Font(fontTypes[random.nextInt(fontTypes.length)], 1, 26));
            g.drawString(r, 15 * i + 5, 19 + random.nextInt(8));
            s.append(r);
        }
        return s.toString();
    }

    public static byte[] getBytes(String str) {
        if (str != null) {
            try {
                return str.getBytes(CHARSET_NAME);
            }
            catch (UnsupportedEncodingException e) {
                return null;
            }
        }
        return null;
    }

    public static String toString(byte[] bytes) {
        try {
            return new String(bytes, CHARSET_NAME);
        }
        catch (UnsupportedEncodingException e) {
            return "";
        }
    }

    public static boolean inString(String str, String ... strs) {
        if (str != null) {
            for (String s : strs) {
                if (!str.equals(StringUtils.trim(s))) continue;
                return true;
            }
        }
        return false;
    }

    public static String convertList2StrBySeparator(List<String> list, String separator) {
        if (null == list || list.size() == 0) {
            return "";
        }
        String result = "";
        for (String item : list) {
            result = result + separator + item;
        }
        return result.substring(separator.length());
    }

    public static String convertPercentData(double dividend, double divisor, int decimalCount) {
        if (divisor == 0.0) {
            return null;
        }
        double percent = dividend / divisor;
        NumberFormat nt = NumberFormat.getPercentInstance();
        nt.setMinimumFractionDigits(decimalCount);
        return nt.format(percent);
    }

    public static String getLocalDate(String timeStr, String formartStr) {
        if (StringUtils.isNullOrEmpty(formartStr).booleanValue()) {
            formartStr = "yyyy-MM-dd HH:mm:ss";
        }
        SimpleDateFormat sf = new SimpleDateFormat(formartStr);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        sdf.setTimeZone(TimeZone.getTimeZone("UTC"));
        Date date = null;
        try {
            date = sdf.parse(timeStr);
            return sf.format(date);
        }
        catch (Exception exception) {
            return timeStr;
        }
    }

    public static String httpUrlSlic(String httpUrl) {
        if (org.apache.commons.lang3.StringUtils.isBlank(httpUrl)) {
            return null;
        }
        int index = httpUrl.indexOf("://");
        String pre = "";
        if (index != -1) {
            pre = httpUrl.substring(0, index + 3);
            httpUrl = httpUrl.substring(index + 3);
        }
        if ((index = httpUrl.indexOf("/")) != -1) {
            httpUrl = httpUrl.substring(0, index);
        }
        return pre + httpUrl;
    }

    public static List<String> splitToList(String source, String seperator) {
        String[] sources;
        source = source == null ? null : source.trim();
        ArrayList<String> result = new ArrayList<String>();
        if (source == null || source.isEmpty()) {
            return new ArrayList<String>();
        }
        for (String s : sources = source.split(seperator)) {
            result.add(s);
        }
        return result;
    }

    public static boolean containstr(String str, String[] s) {
        boolean flag = false;
        for (int i = 0; i < s.length; ++i) {
            if (!str.contains(s[i])) continue;
            flag = true;
            return flag;
        }
        return flag;
    }

    public static String escapeField(String field) {
        return StringUtils.escapeField(field, "/");
    }

    public static String escapeField(String field, String escape) {
        return field.replace(escape, escape + escape).replace("_", escape + "_").replace("%", escape + "%");
    }

    public static String trimXmlStr(String xml) {
        StringBuffer sb = new StringBuffer();
        for (String s : xml.split("\n")) {
            sb.append(s.trim());
        }
        return sb.toString();
    }
}

