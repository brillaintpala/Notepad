package com.zui.notes.main.utils;

import android.app.Activity;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ContextHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/zui/notes/main/utils/ContextHelper;", "", "()V", "Companion", "lib_utils_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ContextHelper {
    private static ClipboardManager clipboardManager;
    private static DisplayMetrics displayMetrics;
    private static InputMethodManager inputMethodManager;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int heightPixels = -1;

    /* JADX INFO: compiled from: ContextHelper.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\u0017\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0000¢\u0006\u0002\b\u001bJ\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0001¢\u0006\u0002\b\u001dJ\u000e\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001f\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u000e\u0010!\u001a\u00020\"2\u0006\u0010\u0015\u001a\u00020\u0016R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006#"}, d2 = {"Lcom/zui/notes/main/utils/ContextHelper$Companion;", "", "()V", "clipboardManager", "Landroid/content/ClipboardManager;", "getClipboardManager", "()Landroid/content/ClipboardManager;", "setClipboardManager", "(Landroid/content/ClipboardManager;)V", "displayMetrics", "Landroid/util/DisplayMetrics;", "heightPixels", "", "inputMethodManager", "Landroid/view/inputmethod/InputMethodManager;", "getInputMethodManager", "()Landroid/view/inputmethod/InputMethodManager;", "setInputMethodManager", "(Landroid/view/inputmethod/InputMethodManager;)V", "getActivityFromView", "Landroid/app/Activity;", "view", "Landroid/view/View;", "getDisplayApiL", "Landroid/view/Display;", "context", "Landroid/content/Context;", "getDisplayApiL$lib_utils_release", "getDisplayApiR", "getDisplayApiR$lib_utils_release", "getHeightPixels", "initDisplayMetrics", "", "isActivityFromViewRunning", "", "lib_utils_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final InputMethodManager getInputMethodManager() {
            return ContextHelper.inputMethodManager;
        }

        public final void setInputMethodManager(InputMethodManager inputMethodManager) {
            ContextHelper.inputMethodManager = inputMethodManager;
        }

        public final ClipboardManager getClipboardManager() {
            return ContextHelper.clipboardManager;
        }

        public final void setClipboardManager(ClipboardManager clipboardManager) {
            ContextHelper.clipboardManager = clipboardManager;
        }

        public final Activity getActivityFromView(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof Activity) {
                    return (Activity) context;
                }
            }
            return null;
        }

        public final boolean isActivityFromViewRunning(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof Activity) {
                    Activity activity = (Activity) context;
                    return (activity.isDestroyed() || activity.isFinishing()) ? false : true;
                }
            }
            return false;
        }

        public final Display getDisplayApiL$lib_utils_release(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            Object systemService = context.getSystemService("window");
            Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            return ((WindowManager) systemService).getDefaultDisplay();
        }

        public final Display getDisplayApiR$lib_utils_release(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return context.getDisplay();
        }

        private final void initDisplayMetrics(Context context) {
            if (ContextHelper.displayMetrics == null) {
                Object systemService = context.getSystemService("window");
                Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
                ContextHelper.displayMetrics = new DisplayMetrics();
                ((WindowManager) systemService).getDefaultDisplay().getMetrics(ContextHelper.displayMetrics);
            }
        }

        public final int getHeightPixels(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (ContextHelper.heightPixels == -1) {
                initDisplayMetrics(context);
                DisplayMetrics displayMetrics = ContextHelper.displayMetrics;
                Intrinsics.checkNotNull(displayMetrics);
                ContextHelper.heightPixels = displayMetrics.heightPixels;
            }
            return ContextHelper.heightPixels;
        }
    }
}
