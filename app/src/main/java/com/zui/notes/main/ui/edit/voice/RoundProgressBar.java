package com.zui.notes.main.ui.edit.voice;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.utils.Utils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RoundProgressBar.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000  2\u00020\u0001:\u0001 B%\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0014R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R$\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0014\"\u0004\b\u0019\u0010\u0016R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/zui/notes/main/ui/edit/voice/RoundProgressBar;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "bigCircleColors", "", "circleProgressColor", "colors", "mMax", "mPaint", "Landroid/graphics/Paint;", "mProgress", "mStyle", "max", "getMax", "()I", "setMax", "(I)V", "progress", "getProgress", "setProgress", "roundWidth", "", "onDraw", "", Constants.CANVAS_NAME, "Landroid/graphics/Canvas;", "Companion", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RoundProgressBar extends View {
    public static final int FILL = 1;
    public static final int STROKE = 0;
    private final int[] bigCircleColors;
    private final int circleProgressColor;
    private final int[] colors;
    private int mMax;
    private final Paint mPaint;
    private int mProgress;
    private final int mStyle;
    private final float roundWidth;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundProgressBar(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundProgressBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ RoundProgressBar(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundProgressBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.mPaint = new Paint();
        this.colors = new int[]{getResources().getColor(R.color.round_circle_start_color), getResources().getColor(R.color.round_circle_end_color)};
        this.bigCircleColors = new int[]{getResources().getColor(R.color.round_big_circle_start_color), getResources().getColor(R.color.round_big_circle_end_color)};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RoundProgressBar);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…yleable.RoundProgressBar)");
        this.circleProgressColor = typedArrayObtainStyledAttributes.getColor(R.styleable.RoundProgressBar_roundProgressColor, R.color.round_circle_progress_color);
        this.roundWidth = typedArrayObtainStyledAttributes.getDimension(R.styleable.RoundProgressBar_roundWidth, Utils.dp2px(context, 2.61f));
        this.mMax = typedArrayObtainStyledAttributes.getInteger(R.styleable.RoundProgressBar_max, 100);
        this.mStyle = typedArrayObtainStyledAttributes.getInt(R.styleable.RoundProgressBar_style, 0);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int width = getWidth() / 2;
        float f = width;
        int i = (int) (f - (this.roundWidth / 2.0f));
        this.mPaint.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), getHeight(), this.bigCircleColors, (float[]) null, Shader.TileMode.CLAMP));
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setStrokeWidth(this.roundWidth);
        this.mPaint.setAntiAlias(true);
        canvas.drawCircle(f, f, f, this.mPaint);
        float dimension = getResources().getDimension(R.dimen.round_progress_center_circle);
        this.mPaint.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), getHeight(), this.colors, (float[]) null, Shader.TileMode.CLAMP));
        this.mPaint.setStyle(Paint.Style.FILL);
        this.mPaint.setStrokeWidth(this.roundWidth);
        this.mPaint.setAntiAlias(true);
        canvas.drawCircle(f, f, dimension, this.mPaint);
        this.mPaint.setShader(null);
        this.mPaint.setStrokeWidth(this.roundWidth);
        this.mPaint.setColor(getResources().getColor(this.circleProgressColor));
        float f2 = width - i;
        float f3 = width + i;
        RectF rectF = new RectF(f2, f2, f3, f3);
        int i2 = this.mStyle;
        if (i2 == 0) {
            this.mPaint.setStyle(Paint.Style.STROKE);
            canvas.drawArc(rectF, 270.0f, (this.mProgress * 360.0f) / this.mMax, false, this.mPaint);
        } else {
            if (i2 != 1) {
                return;
            }
            this.mPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            int i3 = this.mProgress;
            if (i3 != 0) {
                canvas.drawArc(rectF, 270.0f, (i3 * 360.0f) / this.mMax, true, this.mPaint);
            }
        }
    }

    public final synchronized int getMax() {
        return this.mMax;
    }

    public final synchronized void setMax(int i) {
        try {
            if (!(i >= 0)) {
                throw new IllegalArgumentException("max not less than 0".toString());
            }
            this.mMax = i;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized int getProgress() {
        return this.mProgress;
    }

    public final synchronized void setProgress(int i) {
        try {
            if (!(i >= 0)) {
                throw new IllegalArgumentException("progress not less than 0".toString());
            }
            int i2 = this.mMax;
            if (i > i2) {
                i = i2;
            }
            this.mProgress = i;
            postInvalidate();
        } catch (Throwable th) {
            throw th;
        }
    }
}
