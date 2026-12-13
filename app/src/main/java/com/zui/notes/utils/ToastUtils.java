package com.zui.notes.utils;

import android.content.Context;
import android.view.View;
import android.widget.Toast;

/* JADX INFO: loaded from: classes3.dex */
public class ToastUtils {
    private static volatile Object lock = new Object();
    private static Toast toast;

    private ToastUtils() {
    }

    public static void showToast(Context context, String str) {
        synchronized (lock) {
            Toast toast2 = toast;
            if (toast2 == null) {
                toast = Toast.makeText(context, str, 0);
            } else {
                toast2.setText(str);
            }
            toast.show();
        }
    }

    public static void showToast(Context context, int i) {
        synchronized (lock) {
            Toast toast2 = toast;
            if (toast2 == null) {
                toast = Toast.makeText(context, i, 0);
            } else {
                View view = toast2.getView();
                toast.cancel();
                Toast toast3 = new Toast(context);
                toast = toast3;
                toast3.setView(view);
                toast.setDuration(0);
                toast.setText(i);
            }
            toast.show();
        }
    }
}
