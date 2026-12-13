package com.zui.notes.utils;

import android.os.SystemClock;
import java.util.Date;

/* JADX INFO: loaded from: classes3.dex */
public class FastClickUtil {
    private static final int DELAY_TIME = 400;
    private static final int DELAY_TIME_ADD_NOTE = 1000;
    private static final int GRAFFITI_TEST_COUNT = 20;
    private static int count = 1;
    private static long lastClickTime;
    private static long lastClickTimeAddNote;
    private static long lastClickTimeKeyboard;
    private static long time;

    public static boolean isFastClick() {
        if (SystemClock.elapsedRealtime() - lastClickTime < 400) {
            return true;
        }
        lastClickTime = SystemClock.elapsedRealtime();
        return false;
    }

    public static boolean isFastClickAddNote() {
        if (SystemClock.elapsedRealtime() - lastClickTimeAddNote < 1000) {
            Logger.d("click add btn too quick");
            return true;
        }
        lastClickTimeAddNote = SystemClock.elapsedRealtime();
        return false;
    }

    public static boolean isFastClickKeyboard() {
        if (SystemClock.elapsedRealtime() - lastClickTimeKeyboard < 1000) {
            Logger.d("click Keyboard too quick");
            return true;
        }
        lastClickTimeKeyboard = SystemClock.elapsedRealtime();
        return false;
    }

    public static boolean isCallFast(int i) {
        if (SystemClock.elapsedRealtime() - lastClickTime < i) {
            return true;
        }
        lastClickTime = SystemClock.elapsedRealtime();
        return false;
    }

    public static boolean isShowTestBtn() {
        long time2 = new Date().getTime();
        if (time2 - time < 1000) {
            count++;
        } else {
            count = 1;
        }
        time = time2;
        return count >= 20;
    }

    public static boolean isInTestState() {
        return count >= 20;
    }
}
