/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URLDecoder;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class IniFileUtil {
    private static Pattern p = Pattern.compile("\\[\\w+]");

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean writeCfgValue(String file, String section, String variable, String value) throws IOException {
        String allLine;
        String getValue = null;
        boolean isInSection = false;
        boolean canAdd = true;
        BufferedReader bufferedReader = null;
        String fileContent = "";
        bufferedReader = new BufferedReader(new FileReader(URLDecoder.decode(file, "UTF-8")));
        while ((allLine = bufferedReader.readLine()) != null) {
            String[] strArray;
            allLine = allLine.trim();
            String strLine = allLine.split(";")[0];
            p = Pattern.compile("\\[\\w+]");
            Matcher m = p.matcher(strLine);
            if (m.matches()) {
                p = Pattern.compile("\\[" + section + "\\]");
                m = p.matcher(strLine);
                isInSection = m.matches();
            }
            if (isInSection && (getValue = (strArray = (strLine = strLine.trim()).split("="))[0].trim()).equalsIgnoreCase(variable)) {
                String newLine = getValue + "=" + value;
                fileContent = fileContent + newLine;
                while ((allLine = bufferedReader.readLine()) != null) {
                    fileContent = fileContent + "\r\n" + allLine;
                }
                bufferedReader.close();
                canAdd = false;
                try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file, false));){
                    bufferedWriter.write(fileContent);
                    bufferedWriter.flush();
                    boolean bl = true;
                    return bl;
                }
            }
            fileContent = fileContent + allLine + "\r\n";
        }
        if (!canAdd) return false;
        String str = variable + "=" + value;
        fileContent = fileContent + str + "\r\n";
        BufferedWriter bufferedWriter2 = new BufferedWriter(new FileWriter(file, false));
        Throwable throwable = null;
        try {
            bufferedWriter2.write(fileContent);
            bufferedWriter2.flush();
            return false;
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            bufferedReader.close();
        }
    }
}

