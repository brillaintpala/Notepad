package com.zui.notes.utils;

/* JADX INFO: loaded from: classes3.dex */
public class StringUtils {
    private StringUtils() {
    }

    public static boolean isNullOrEmpty(String str) {
        if (str == null) {
            return true;
        }
        return str.isEmpty();
    }
}
