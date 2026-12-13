package com.zui.notes.main.widget.rich;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.LeadingMarginSpan;
import android.text.style.LineHeightSpan;
import com.zui.notes.main.R;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ResUtils;

/* JADX INFO: loaded from: classes2.dex */
public class ZuiDrawableSpan implements LeadingMarginSpan, LineHeightSpan {
    private static final int STANDARD_PAD_WIDTH = 0;
    private Drawable mDrawable;
    protected int mDrawableHeight;
    protected int mDrawableWidth;
    protected float mLeft;
    private final int mPad;
    protected float mRight;
    protected float mTop;

    public ZuiDrawableSpan(Drawable drawable) {
        this(drawable, 0);
    }

    public ZuiDrawableSpan(Drawable drawable, int i) {
        this.mDrawable = drawable;
        this.mPad = i;
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z) {
        return this.mDrawable.getIntrinsicWidth() + this.mPad;
    }

    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        Logger.d("reDraw todo drawable");
        int lineForOffset = layout.getLineForOffset(((Spanned) charSequence).getSpanStart(this));
        this.mLeft = layout.getLineLeft(lineForOffset);
        this.mRight = layout.getLineRight(lineForOffset);
        int dimensionPixelSize = (int) (Utils.isRTL() ? this.mRight - ResUtils.getDimensionPixelSize(R.dimen.dp_20) : this.mLeft);
        this.mTop = layout.getLineTop(lineForOffset);
        this.mDrawableWidth = this.mDrawable.getIntrinsicWidth();
        int intrinsicHeight = this.mDrawable.getIntrinsicHeight();
        this.mDrawableHeight = intrinsicHeight;
        Drawable drawable = this.mDrawable;
        float f = this.mTop;
        drawable.setBounds(dimensionPixelSize, (int) f, this.mDrawableWidth + dimensionPixelSize, (int) (f + intrinsicHeight));
        this.mDrawable.draw(canvas);
    }

    public void setDefaultDrawable(Drawable drawable) {
        this.mDrawable = drawable;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
        if (i2 == ((Spanned) charSequence).getSpanEnd(this)) {
            int intrinsicHeight = this.mDrawable.getIntrinsicHeight();
            int i5 = intrinsicHeight - (((fontMetricsInt.descent + i4) - fontMetricsInt.ascent) - i3);
            if (i5 > 0) {
                fontMetricsInt.descent += i5;
            }
            int i6 = intrinsicHeight - (((i4 + fontMetricsInt.bottom) - fontMetricsInt.top) - i3);
            if (i6 > 0) {
                fontMetricsInt.bottom += i6;
            }
        }
    }
}
