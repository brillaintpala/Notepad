package com.zui.notes.main.utils;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Build;
import android.os.IBinder;
import android.view.Display;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u0003\u001a\u0004\u0018\u00010\u0004*\u00020\u0005\u001a\f\u0010\u0006\u001a\u0004\u0018\u00010\u0007*\u00020\u0002\u001a\f\u0010\b\u001a\u0004\u0018\u00010\t*\u00020\u0002\u001a\u0016\u0010\n\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u001a\u0014\u0010\r\u001a\u00020\u0001*\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\u0005¨\u0006\u000f"}, d2 = {"clearClipBoard", "", "Landroid/content/Context;", "getActivity", "Landroid/app/Activity;", "Landroid/view/View;", "getClipData", "Landroid/content/ClipData;", "getDisplay", "Landroid/view/Display;", "hideInputMethod", "windowToken", "Landroid/os/IBinder;", "showInputMethod", "view", "lib_utils_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class ContextHelperKt {
    public static final void hideInputMethod(Context context, IBinder iBinder) {
        ContextHelper.Companion companion = ContextHelper.INSTANCE;
        Object systemService = context != null ? context.getSystemService("input_method") : null;
        Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        companion.setInputMethodManager((InputMethodManager) systemService);
        InputMethodManager inputMethodManager = ContextHelper.INSTANCE.getInputMethodManager();
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(iBinder, 0);
        }
    }

    public static final void showInputMethod(Context context, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ContextHelper.Companion companion = ContextHelper.INSTANCE;
        Object systemService = context != null ? context.getSystemService("input_method") : null;
        Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        companion.setInputMethodManager((InputMethodManager) systemService);
        InputMethodManager inputMethodManager = ContextHelper.INSTANCE.getInputMethodManager();
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(view, 0);
        }
    }

    public static final ClipData getClipData(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (ContextHelper.INSTANCE.getClipboardManager() == null) {
            ContextHelper.Companion companion = ContextHelper.INSTANCE;
            Object systemService = context.getSystemService("clipboard");
            Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            companion.setClipboardManager((ClipboardManager) systemService);
        }
        ClipboardManager clipboardManager = ContextHelper.INSTANCE.getClipboardManager();
        if (clipboardManager != null) {
            return clipboardManager.getPrimaryClip();
        }
        return null;
    }

    public static final void clearClipBoard(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (ContextHelper.INSTANCE.getClipboardManager() == null) {
            ContextHelper.Companion companion = ContextHelper.INSTANCE;
            Object systemService = context.getSystemService("clipboard");
            Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            companion.setClipboardManager((ClipboardManager) systemService);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            ClipboardManager clipboardManager = ContextHelper.INSTANCE.getClipboardManager();
            Intrinsics.checkNotNull(clipboardManager);
            clipboardManager.clearPrimaryClip();
        } else {
            ClipboardManager clipboardManager2 = ContextHelper.INSTANCE.getClipboardManager();
            Intrinsics.checkNotNull(clipboardManager2);
            clipboardManager2.setText(null);
        }
    }

    public static final Activity getActivity(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return ContextHelper.INSTANCE.getActivityFromView(view);
    }

    public static final Display getDisplay(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (Build.VERSION.SDK_INT >= 30) {
            return ContextHelper.INSTANCE.getDisplayApiR$lib_utils_release(context);
        }
        return ContextHelper.INSTANCE.getDisplayApiL$lib_utils_release(context);
    }
}
