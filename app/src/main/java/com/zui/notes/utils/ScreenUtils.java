package com.zui.notes.utils;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.constraintlayout.core.motion.utils.TypedValues;

/* JADX INFO: loaded from: classes3.dex */
public class ScreenUtils {
    private static final int NAV_STYLE_GESTURE = 2;
    private static double minFloatScreenInches = 10.0d;
    private static double minScreenInches = 7.0d;

    public static int getScreenWidth(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    public static int getScreenHeight(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    public static int getScreenWidth2(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return getScreenWidth(context);
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = windowManager.getDefaultDisplay();
        if (defaultDisplay == null) {
            return getScreenWidth(context);
        }
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    public static int getScreenHeight2(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return getScreenHeight(context);
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = windowManager.getDefaultDisplay();
        if (defaultDisplay == null) {
            return getScreenHeight(context);
        }
        defaultDisplay.getRealMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static boolean getScreenMin(Context context, float f) {
        float fMax = Math.max(getScreenWidth(context), getScreenWidth2(context));
        return f == fMax || f >= fMax || f + 50.0f > fMax / 2.0f;
    }

    public static int getDirection(Context context, float f, float f2) {
        float f3;
        DisplayMetrics windowMetrics = getWindowMetrics(context);
        float f4 = 0.0f;
        if (windowMetrics != null) {
            f4 = windowMetrics.widthPixels;
            f3 = windowMetrics.heightPixels;
        } else {
            f3 = 0.0f;
        }
        Logger.d(" screenWidth =====> " + f4);
        Logger.d(" screenHeight =====> " + f3);
        float fMin = Math.min(f4, f3) / 2.0f;
        float f5 = (f4 / f3) * f2;
        float f6 = f4 - f5;
        if (f4 > f3) {
            if (f2 < fMin) {
                if ((f > fMin && f < f4 - fMin) || (f > f5 && f < f6)) {
                    return 48;
                }
            } else if (f2 > f3 - fMin && ((f > fMin && f < f4 - fMin) || (f < f5 && f > f6))) {
                return 80;
            }
            return f < fMin ? 3 : 5;
        }
        if (f < fMin) {
            float f7 = f3 / 2.0f;
            if ((f2 < f7 && f < f5) || ((f2 > f7 && f < f6) || (f2 > fMin && f2 < f3 - fMin))) {
                return 3;
            }
        } else if (f > f4 - fMin) {
            float f8 = f3 / 2.0f;
            if ((f2 < f8 && f > f6) || ((f2 > f8 && f > f5) || (f2 > fMin && f2 < f3 - fMin))) {
                return 5;
            }
        }
        return f2 < f3 / 2.0f ? 48 : 80;
    }

    public static DisplayMetrics getWindowMetrics(Context context) {
        Display defaultDisplay;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return null;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return displayMetrics;
    }

    public static boolean isPad(Context context) {
        Display defaultDisplay;
        if (context == null) {
            Logger.e("context is null");
            return true;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return true;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return Math.sqrt(Math.pow((double) (((float) displayMetrics.widthPixels) / displayMetrics.xdpi), 2.0d) + Math.pow((double) (((float) displayMetrics.heightPixels) / displayMetrics.ydpi), 2.0d)) >= minScreenInches && isLargeScreenMode(context);
    }

    public static boolean isLargeScreenMode(Context context) {
        Display defaultDisplay;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return true;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int iMax = (Math.max(getScreenWidth2(context), getScreenHeight2(context)) / 2) - 16;
        return displayMetrics.heightPixels >= iMax && displayMetrics.widthPixels >= iMax;
    }

    public static boolean isMainShowBothListAndDetail(Context context) {
        Display defaultDisplay;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return true;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        boolean z = displayMetrics.widthPixels > Math.max(getScreenWidth2(context), getScreenHeight2(context)) / 2 && isHorizontalScreen(context);
        Logger.d("ScreenUtils isMainShowBothListAndDetail: " + z);
        return z;
    }

    public static boolean isFloatPad(Context context) {
        Display defaultDisplay;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return true;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return Math.sqrt(Math.pow((double) (((float) displayMetrics.widthPixels) / displayMetrics.xdpi), 2.0d) + Math.pow((double) (((float) displayMetrics.heightPixels) / displayMetrics.ydpi), 2.0d)) >= minFloatScreenInches;
    }

    public static boolean isHorizontalScreen(Context context) {
        Display defaultDisplay;
        int rotation;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        return windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null || (rotation = defaultDisplay.getRotation()) == 1 || rotation == 3;
    }

    public static int getStatusBarHeight(Context context) {
        Resources resources = context.getResources();
        return resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
    }

    public static int isEdgeToEdgeEnabled(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("config_navBarInteractionMode", TypedValues.Custom.S_INT, "android");
        Logger.d("isEdgeToEdgeEnabled:" + identifier);
        if (identifier > 0) {
            return resources.getInteger(identifier);
        }
        return 0;
    }

    public static int setStatusBarHeight(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(resources.getIdentifier("status_bar_height", "dimen", "android"));
        Logger.d("statusHeight:" + dimensionPixelSize);
        return dimensionPixelSize;
    }

    public static int getNavigationBarHeight(Context context) {
        int dimensionPixelSize;
        if (!SystemProps.isPCModeNew(context) && Build.VERSION.SDK_INT >= 30) {
            dimensionPixelSize = ((WindowManager) context.getSystemService("window")).getCurrentWindowMetrics().getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars()).bottom;
        } else {
            Resources resources = context.getResources();
            dimensionPixelSize = resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android"));
        }
        Logger.d("navigationBarHeight:" + dimensionPixelSize);
        return dimensionPixelSize;
    }
}
