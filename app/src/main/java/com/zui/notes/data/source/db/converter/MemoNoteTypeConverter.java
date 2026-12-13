package com.zui.notes.data.source.db.converter;

import android.graphics.Rect;
import android.text.TextUtils;
import com.zui.notes.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class MemoNoteTypeConverter {
    private static String SEPARATOR = ",";

    public static String rectToString(Rect rect) {
        StringBuffer stringBuffer = new StringBuffer();
        if (rect != null) {
            stringBuffer.append(rect.left).append(SEPARATOR).append(rect.top).append(SEPARATOR).append(rect.right).append(SEPARATOR).append(rect.bottom);
        }
        return stringBuffer.toString();
    }

    public static Rect stringToRect(String str) {
        if (!TextUtils.isEmpty(str)) {
            String[] strArrSplit = str.split(SEPARATOR);
            if (strArrSplit.length == 4) {
                try {
                    return new Rect(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), Integer.parseInt(strArrSplit[3]));
                } catch (Exception e) {
                    Logger.e("stringToRect has an error!!! " + e);
                }
            }
        }
        return new Rect();
    }
}
