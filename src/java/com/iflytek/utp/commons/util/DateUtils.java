/*
 * Decompiled with CFR 0.152.
 */
package com.iflytek.utp.commons.util;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class DateUtils {
    public static final String SECOND = "second";
    public static final String MINUTE = "minute";
    public static final String DAY = "day";

    public static String getStringDate(Date date, String formatter) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(formatter);
            return sdf.format(date);
        }
        catch (NullPointerException e) {
            throw new NullPointerException("\u53c2\u6570\u4e3a\u7a7a");
        }
        catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("\u53c2\u6570\u4e0d\u5408\u6cd5");
        }
    }

    public static String timeStamp2Date(String time, String formatter) {
        Long timeLong = Long.parseLong(time);
        SimpleDateFormat sdf = new SimpleDateFormat(formatter);
        try {
            Date date = sdf.parse(sdf.format(timeLong));
            return sdf.format(date);
        }
        catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static int getMonthSpace(String startDate, String endDate) throws Exception {
        int monthCount = 0;
        Calendar startCalendar = Calendar.getInstance();
        Calendar endCalendar = Calendar.getInstance();
        startCalendar.setTime(new SimpleDateFormat("yyyy-MM-dd").parse(startDate));
        endCalendar.setTime(new SimpleDateFormat("yyyy-MM-dd").parse(endDate));
        int year = endCalendar.get(1) - startCalendar.get(1);
        int month = endCalendar.get(2) - startCalendar.get(2);
        int day = Math.abs(endCalendar.get(5) - startCalendar.get(5));
        if (year == 0 && month == 0) {
            startCalendar.set(5, 1);
            endCalendar.set(5, 1);
            endCalendar.roll(5, -1);
            monthCount = day == endCalendar.get(5) - startCalendar.get(5) ? 1 : 0;
        } else if (year != 0 && month == 0) {
            if (startCalendar.get(5) < endCalendar.get(5)) {
                monthCount = 1;
            }
            monthCount += year * 12 + month;
        } else {
            monthCount = startCalendar.get(5) >= endCalendar.get(5) ? year * 12 + month : year * 12 + month + 1;
        }
        return monthCount;
    }

    public static int differentDaysByMillisecend(String startDate, String endDate) throws Exception {
        Date start = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(startDate);
        Date end = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").parse(endDate);
        int days = (int)((end.getTime() - start.getTime()) / 86400000L);
        return days;
    }
}

