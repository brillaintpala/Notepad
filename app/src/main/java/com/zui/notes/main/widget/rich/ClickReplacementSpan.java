package com.zui.notes.main.widget.rich;

import android.text.Spannable;
import android.text.style.ReplacementSpan;
import com.zui.notes.main.common.global.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ClickReplacementSpan.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0016\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000fJ \u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u0006H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001a\u0010\u000e\u001a\u00020\u000fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u000fX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013¨\u0006!"}, d2 = {"Lcom/zui/notes/main/widget/rich/ClickReplacementSpan;", "Landroid/text/style/ReplacementSpan;", "Lcom/zui/notes/main/widget/rich/SpanOnLongClickListener;", "Lcom/zui/notes/main/widget/rich/SpanClickListener;", "()V", "showHeight", "", "getShowHeight", "()I", "setShowHeight", "(I)V", "showWidth", "getShowWidth", "setShowWidth", "touchBottom", "", "getTouchBottom", "()F", "setTouchBottom", "(F)V", "touchX", "getTouchX", "setTouchX", "isTouchIn", "", "x", "y", "resetSpanRange", "", "spannable", "Landroid/text/Spannable;", "start", Constants.LOCATION_END, "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class ClickReplacementSpan extends ReplacementSpan implements SpanOnLongClickListener, SpanClickListener {
    private int showHeight;
    private int showWidth;
    private float touchBottom;
    private float touchX;

    public void resetSpanRange(Spannable spannable, int start, int end) {
        Intrinsics.checkNotNullParameter(spannable, "spannable");
    }

    public float getTouchX() {
        return this.touchX;
    }

    public void setTouchX(float f) {
        this.touchX = f;
    }

    public float getTouchBottom() {
        return this.touchBottom;
    }

    public void setTouchBottom(float f) {
        this.touchBottom = f;
    }

    public int getShowWidth() {
        return this.showWidth;
    }

    public void setShowWidth(int i) {
        this.showWidth = i;
    }

    public int getShowHeight() {
        return this.showHeight;
    }

    public void setShowHeight(int i) {
        this.showHeight = i;
    }

    public final boolean isTouchIn(float x, float y) {
        boolean z = getTouchX() <= x;
        boolean z2 = getTouchX() + ((float) getShowWidth()) <= x;
        boolean z3 = getTouchBottom() <= y;
        boolean z4 = getTouchBottom() - ((float) getShowHeight()) <= y;
        return ((z || z2) ^ (z && z2)) && ((z4 || z3) ^ (z4 && z3));
    }
}
