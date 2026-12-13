package com.zui.notes.utils;

import android.app.Activity;
import android.view.View;
import android.view.WindowInsets;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Ktx.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u001a\u0018\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u001a\u0018\u0010\u0006\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u001a\u0018\u0010\u0006\u001a\u00020\u0001*\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004¨\u0006\u0007"}, d2 = {"hideIme", "", "Landroid/app/Activity;", "currentFocusView", "Landroid/view/View;", "Landroidx/fragment/app/Fragment;", "showIme", "lib_utils_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class KtxKt {
    public static /* synthetic */ void showIme$default(Fragment fragment, View view, int i, Object obj) {
        if ((i & 1) != 0) {
            view = null;
        }
        showIme(fragment, view);
    }

    public static final void showIme(Fragment fragment, View view) {
        FragmentActivity activity;
        if (fragment == null || (activity = fragment.getActivity()) == null) {
            return;
        }
        showIme(activity, view);
    }

    public static /* synthetic */ void hideIme$default(Fragment fragment, View view, int i, Object obj) {
        if ((i & 1) != 0) {
            view = null;
        }
        hideIme(fragment, view);
    }

    public static final void hideIme(Fragment fragment, View view) {
        FragmentActivity activity;
        if (fragment == null || (activity = fragment.getActivity()) == null) {
            return;
        }
        hideIme(activity, view);
    }

    public static /* synthetic */ void showIme$default(Activity activity, View view, int i, Object obj) {
        if ((i & 1) != 0) {
            view = null;
        }
        showIme(activity, view);
    }

    public static final void showIme(Activity activity, View view) {
        if (activity == null || activity.getWindow() == null) {
            return;
        }
        if (view == null) {
            view = activity.getWindow().getDecorView();
            Intrinsics.checkNotNullExpressionValue(view, "window.decorView");
        }
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(activity.getWindow(), view);
        Intrinsics.checkNotNullExpressionValue(insetsController, "getInsetsController(window, view)");
        insetsController.show(WindowInsets.Type.ime());
    }

    public static /* synthetic */ void hideIme$default(Activity activity, View view, int i, Object obj) {
        if ((i & 1) != 0) {
            view = null;
        }
        hideIme(activity, view);
    }

    public static final void hideIme(Activity activity, View view) {
        if (activity == null || activity.getWindow() == null) {
            return;
        }
        if (view == null) {
            view = activity.getWindow().getDecorView();
            Intrinsics.checkNotNullExpressionValue(view, "window.decorView");
        }
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(activity.getWindow(), view);
        Intrinsics.checkNotNullExpressionValue(insetsController, "getInsetsController(window, view)");
        insetsController.hide(WindowInsets.Type.ime());
    }
}
