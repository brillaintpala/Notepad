package com.zui.notes.main.widget.rich;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.NotificationCompat;
import com.zui.notes.main.widget.tuya.SdkCustomView;
import com.zui.notes.utils.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RichUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ&\u0010\f\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000eJ&\u0010\u0012\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u000eJ\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u000eH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/zui/notes/main/widget/rich/RichUtils;", "", "()V", "xFloat", "", "yFloat", "isTouchInGraffitiView", "Lcom/zui/notes/main/widget/tuya/SdkCustomView;", "parent", "Landroid/view/ViewGroup;", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "isTransformedTouchPointInGraffitiView", "", "Landroid/view/View;", "x", "y", "child", "isTransformedTouchPointInView", "transformPointToViewLocal", "", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RichUtils {
    public static final RichUtils INSTANCE = new RichUtils();
    private static float xFloat;
    private static float yFloat;

    private RichUtils() {
    }

    private final void transformPointToViewLocal(View child, View parent) {
        xFloat = (xFloat + parent.getScrollX()) - child.getLeft();
        yFloat = (yFloat + parent.getScrollY()) - child.getTop();
    }

    public final boolean isTransformedTouchPointInView(View parent, float x, float y, View child) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        xFloat = x;
        yFloat = y;
        transformPointToViewLocal(child, parent);
        return RichUtilsKt.pointInView(child, xFloat, yFloat, 0.0f);
    }

    public final boolean isTransformedTouchPointInGraffitiView(View parent, float x, float y, View child) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        xFloat = x;
        yFloat = y;
        transformPointToViewLocal(child, parent);
        return RichUtilsKt.pointInGraffitiView(child, xFloat, yFloat, 0.0f);
    }

    public final SdkCustomView isTouchInGraffitiView(ViewGroup parent, MotionEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(event, "event");
        int childCount = parent.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = parent.getChildAt(i);
            if ((childAt instanceof SdkCustomView) && RichUtilsKt.pointInView(childAt, event)) {
                SdkCustomView sdkCustomView = (SdkCustomView) childAt;
                if (sdkCustomView.getVisibility() == 0) {
                    Logger.d("isTouchInGraffitiView child hashCode = " + childAt.hashCode() + ", visible = " + sdkCustomView.getVisibility());
                    return sdkCustomView;
                }
            }
        }
        return null;
    }
}
