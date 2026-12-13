package com.zui.notes.main.widget.rich;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ClickImageSpan.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0015\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0016\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u0014R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0007X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0007X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001a\u0010\u0013\u001a\u00020\u0014X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0019\u001a\u00020\u0014X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018¨\u0006 "}, d2 = {"Lcom/zui/notes/main/widget/rich/ClickImageSpan;", "Lcom/zui/notes/main/widget/rich/ZuiDrawableSpan;", "Lcom/zui/notes/main/widget/rich/SpanOnLongClickListener;", "Lcom/zui/notes/main/widget/rich/SpanClickListener;", "drawable", "Landroid/graphics/drawable/Drawable;", "pad", "", "(Landroid/graphics/drawable/Drawable;I)V", "getDrawable", "()Landroid/graphics/drawable/Drawable;", "showHeight", "getShowHeight", "()I", "setShowHeight", "(I)V", "showWidth", "getShowWidth", "setShowWidth", "touchBottom", "", "getTouchBottom", "()F", "setTouchBottom", "(F)V", "touchX", "getTouchX", "setTouchX", "isTouchIn", "", "x", "y", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class ClickImageSpan extends ZuiDrawableSpan implements SpanOnLongClickListener, SpanClickListener {
    private final Drawable drawable;
    private int showHeight;
    private int showWidth;
    private float touchBottom;
    private float touchX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClickImageSpan(Drawable drawable, int i) {
        super(drawable, i);
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.drawable = drawable;
    }

    public final Drawable getDrawable() {
        return this.drawable;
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
