package com.zui.notes.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes3.dex */
public class DisplayUtils {
    private DisplayUtils() {
    }

    public static int dp2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static Drawable png2Drawable(Context context, int i, float f) {
        if (context == null) {
            Logger.e(" context is null.");
            return null;
        }
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), i);
        if (bitmapDecodeResource == null) {
            Logger.e(" decode bitmap is null.");
            return null;
        }
        Bitmap bitmapCopy = bitmapDecodeResource.copy(Bitmap.Config.ARGB_8888, true);
        if (bitmapCopy == null) {
            Logger.e(" temp copy bitmap is null.");
            return null;
        }
        int width = bitmapCopy.getWidth();
        int height = bitmapCopy.getHeight();
        float fDp2px = dp2px(context, f);
        Matrix matrix = new Matrix();
        matrix.postScale(fDp2px / width, fDp2px / height);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(Bitmap.createBitmap(bitmapCopy, 0, 0, width, height, matrix, true));
        bitmapDecodeResource.recycle();
        bitmapCopy.recycle();
        return bitmapDrawable;
    }

    public static boolean isFullScreen(Activity activity) {
        Display defaultDisplay;
        try {
            int i = activity.getResources().getConfiguration().screenHeightDp;
            int i2 = activity.getResources().getConfiguration().screenWidthDp;
            int iDp2px = dp2px(activity, i);
            int iDp2px2 = dp2px(activity, i2);
            WindowManager windowManager = activity.getWindowManager();
            if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
                return false;
            }
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            return displayMetrics.widthPixels - iDp2px2 == 0 && displayMetrics.heightPixels - iDp2px == dp2px(activity, 48.0f);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
