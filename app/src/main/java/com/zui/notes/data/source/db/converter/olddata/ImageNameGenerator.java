package com.zui.notes.data.source.db.converter.olddata;

import android.content.Context;
import com.zui.notes.data.utils.DataUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class ImageNameGenerator {
    private static final AtomicInteger offset = new AtomicInteger();

    private ImageNameGenerator() {
    }

    public static String generate(Context context) {
        return "img_" + DataUtil.INSTANCE.getOaidString(context) + "_" + new SimpleDateFormat("yyyyMMdd_HHmmss_SSS", Locale.US).format(new Date(System.currentTimeMillis() + ((long) offset.getAndIncrement()))) + ".jpg";
    }

    public static String generateFolder() {
        return (System.currentTimeMillis() + ((long) offset.getAndIncrement())) + "";
    }
}
