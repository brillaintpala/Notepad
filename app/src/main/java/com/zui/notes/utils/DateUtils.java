package com.zui.notes.utils;

import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public class DateUtils {
    private DateUtils() {
    }

    public static boolean isBehindDayTime(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        int i = calendar.get(1);
        int i2 = calendar.get(6);
        calendar.setTimeInMillis(System.currentTimeMillis());
        int i3 = calendar.get(1);
        int i4 = calendar.get(6);
        return !(i2 == i4 && i == i3) && i4 >= i2 && i3 >= i;
    }
}
