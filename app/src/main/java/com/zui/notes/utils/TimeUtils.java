package com.zui.notes.utils;

import android.content.Context;
import android.os.CountDownTimer;
import android.widget.TextView;
import androidx.lifecycle.CoroutineLiveDataKt;
import com.ted.sdk.yellow.util.ProvinceUtils;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class TimeUtils {
    public static final long ONE_WEEK_TIME = 604800000;

    private TimeUtils() {
    }

    public static String getNowTime(Context context) {
        return new SimpleDateFormat(context.getResources().getString(R.string.setting_last_sync_time_format), Locale.getDefault()).format(new Date());
    }

    public static String getNowTime(String str) {
        return new SimpleDateFormat(str, Locale.getDefault()).format(new Date());
    }

    public static CountDownTimer voiceReminderTimer(final TextView textView) {
        return new CountDownTimer(CoroutineLiveDataKt.DEFAULT_TIMEOUT, 1000L) { // from class: com.zui.notes.utils.TimeUtils.1
            @Override // android.os.CountDownTimer
            public void onTick(long j) {
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                textView.setVisibility(8);
            }
        };
    }

    public static String formatSeconds(int i) {
        int i2 = i / 3600;
        int i3 = i % 3600;
        int i4 = i3 / 60;
        int i5 = i3 % 60;
        return (i2 < 10 ? "0" + i2 : Integer.valueOf(i2)) + ProvinceUtils.SEGMENT_INNER_SEPARATOR + (i4 < 10 ? "0" + i4 : Integer.valueOf(i4)) + ProvinceUtils.SEGMENT_INNER_SEPARATOR + (i5 < 10 ? "0" + i5 : Integer.valueOf(i5));
    }
}
