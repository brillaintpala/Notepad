package com.zui.notes.utils;

import com.zui.notes.main.utils.ApplicationContext;

/* JADX INFO: loaded from: classes3.dex */
public class ModeNightUtils {
    public static boolean isModeNight() {
        return (ApplicationContext.context.getResources().getConfiguration().uiMode & 48) == 32;
    }
}
