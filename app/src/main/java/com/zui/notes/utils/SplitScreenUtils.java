package com.zui.notes.utils;

import android.app.Activity;

/* JADX INFO: loaded from: classes3.dex */
public class SplitScreenUtils {
    public static final int SPLIT_SCREEN_ORDER_NULL = 0;
    public static final int SPLIT_SCREEN_ORDER_PRIMARY = 1;
    public static final int SPLIT_SCREEN_ORDER_SECONDARY = 2;

    private SplitScreenUtils() {
    }

    public static int getSplitScreenOrder(Activity activity) {
        String string = activity.getResources().getConfiguration().toString();
        Logger.d("getSplitScreenNumber:: " + string);
        if (string.contains("mWindowingMode=split-screen-primary")) {
            return 1;
        }
        return string.contains("mWindowingMode=split-screen-secondary") ? 2 : 0;
    }
}
