package com.zui.notes.utils;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.WindowInsetsCompat;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NavigationBarUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0018\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0004H\u0007¨\u0006\u000e"}, d2 = {"Lcom/zui/notes/utils/NavigationBarUtils;", "", "()V", "getNavigationBarBottom", "", "activity", "Landroid/app/Activity;", "getNavigationBarRight", "setDarkNavigationIcon", "", "bDark", "", "setNavigationBar", TypedValues.Custom.S_COLOR, "lib_utils_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NavigationBarUtils {
    public static final NavigationBarUtils INSTANCE = new NavigationBarUtils();

    private NavigationBarUtils() {
    }

    @JvmStatic
    public static final void setNavigationBar(Activity activity, int color) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.getWindow().setNavigationBarColor(activity.getResources().getColor(color));
        setDarkNavigationIcon(activity, true);
    }

    @JvmStatic
    public static final void setDarkNavigationIcon(Activity activity, boolean bDark) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (ModeNightUtils.isModeNight()) {
            bDark = false;
        }
        View decorView = activity.getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "activity.window.decorView");
        int systemUiVisibility = decorView.getSystemUiVisibility();
        decorView.setSystemUiVisibility(bDark ? systemUiVisibility | 16 : systemUiVisibility & (-17));
    }

    @JvmStatic
    public static final int getNavigationBarBottom(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WindowInsets rootWindowInsets = activity.getWindow().getDecorView().getRootWindowInsets();
        if (Build.VERSION.SDK_INT >= 30 && rootWindowInsets != null) {
            int i = rootWindowInsets.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom;
            Logger.d("getNavigationBarBottom: " + i);
            return i;
        }
        Logger.d("getNavigationBarBottom: null");
        return 0;
    }

    public final int getNavigationBarRight(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        WindowInsets rootWindowInsets = activity.getWindow().getDecorView().getRootWindowInsets();
        if (Build.VERSION.SDK_INT >= 30 && rootWindowInsets != null) {
            return rootWindowInsets.getInsets(WindowInsetsCompat.Type.navigationBars()).right;
        }
        Logger.d("getNavigationBarRight: null");
        return 0;
    }
}
