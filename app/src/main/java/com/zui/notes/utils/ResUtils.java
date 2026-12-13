package com.zui.notes.utils;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.zui.notes.main.utils.ApplicationContext;

/* JADX INFO: loaded from: classes3.dex */
public class ResUtils {
    private static int getIdentifier(String str, String str2) {
        try {
            return ApplicationContext.context.getResources().getIdentifier(str, str2, ApplicationContext.context.getApplicationContext().getPackageName());
        } catch (Exception unused) {
            return 0;
        }
    }

    public static Drawable getDrawable(int i) {
        return ContextCompat.getDrawable(ApplicationContext.context.getApplicationContext(), i);
    }

    public static void setViewDrawable(View view, int i) {
        setDrawable(view, ContextCompat.getDrawable(ApplicationContext.context.getApplicationContext(), i));
    }

    private static void setDrawable(View view, Drawable drawable) {
        if (view instanceof ImageView) {
            ((ImageView) view).setImageDrawable(drawable);
        } else {
            view.setBackground(drawable);
        }
    }

    public static int getDimensionPixelSize(int i) {
        return ApplicationContext.context.getApplicationContext().getResources().getDimensionPixelSize(i);
    }

    public static String getString(int i) {
        return ApplicationContext.context.getApplicationContext().getResources().getString(i);
    }
}
