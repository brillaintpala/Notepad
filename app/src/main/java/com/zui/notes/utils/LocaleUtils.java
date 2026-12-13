package com.zui.notes.utils;

import android.content.res.Resources;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public class LocaleUtils {
    private LocaleUtils() {
    }

    public static boolean isChinese() {
        String string = Resources.getSystem().getConfiguration().locale.toString();
        if (!TextUtils.isEmpty(string) && (string.contains("zh_CN") || string.contains("zh_TW") || string.contains("zh_HK") || string.contains("zh_MO"))) {
            return true;
        }
        Logger.d("isChinese language: " + string);
        return false;
    }
}
