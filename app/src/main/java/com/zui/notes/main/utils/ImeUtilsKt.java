package com.zui.notes.main.utils;

import android.app.Activity;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ImeUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0018\u0010\u0006\u001a\u00020\u0007*\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u001a\u0018\u0010\u0006\u001a\u00020\u0007*\u0004\u0018\u00010\n2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u001a\u0018\u0010\u000b\u001a\u00020\u0007*\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u001a\u0018\u0010\u000b\u001a\u00020\u0007*\u0004\u0018\u00010\n2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¨\u0006\f"}, d2 = {"getImeHeight", "", "view", "Landroid/view/View;", "hasIme", "", "hideIme", "", "Landroid/app/Activity;", "currentFocusView", "Landroidx/fragment/app/Fragment;", "showIme", "lib_utils_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ImeUtilsKt {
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
        view.setFocusable(true);
        view.requestFocus();
        view.findFocus();
        WindowCompat.getInsetsController(activity.getWindow(), view).show(WindowInsetsCompat.Type.ime());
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
        view.clearFocus();
        WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(activity.getWindow(), view);
        Intrinsics.checkNotNullExpressionValue(insetsController, "getInsetsController(window, view)");
        insetsController.hide(WindowInsetsCompat.Type.ime());
    }

    public static final boolean hasIme(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(view);
        if (rootWindowInsets == null) {
            return false;
        }
        return rootWindowInsets.isVisible(WindowInsetsCompat.Type.ime());
    }

    public static final int getImeHeight(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        WindowInsetsCompat rootWindowInsets = ViewCompat.getRootWindowInsets(view);
        if (rootWindowInsets == null) {
            return 0;
        }
        return rootWindowInsets.getInsets(WindowInsetsCompat.Type.ime()).bottom;
    }
}
