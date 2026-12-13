package com.zui.notes.main.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathDashPathEffect;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.zui.notes.main.common.global.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: XuiDashLine.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0014R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/zui/notes/main/widget/XuiDashLine;", "Landroid/view/View;", "mContext", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "colors", "", "lineColor", "", "mPaint", "Landroid/graphics/Paint;", "mPath", "Landroid/graphics/Path;", "mPathEffect", "Landroid/graphics/PathDashPathEffect;", "onDraw", "", Constants.CANVAS_NAME, "Landroid/graphics/Canvas;", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class XuiDashLine extends View {
    private final int[] colors;
    private int lineColor;
    private final Paint mPaint;
    private final Path mPath;
    private final PathDashPathEffect mPathEffect;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XuiDashLine(Context mContext, AttributeSet attributeSet) {
        super(mContext, attributeSet);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Path path = new Path();
        this.mPath = path;
        this.mPaint = new Paint();
        this.colors = new int[]{Color.parseColor("#00FFFFFF"), Color.parseColor("#45E0E0F0"), Color.parseColor("#00FFFFFF")};
        this.lineColor = Color.parseColor("#14000000");
        path.addCircle(0.0f, 0.0f, 1.0f, Path.Direction.CCW);
        this.mPathEffect = new PathDashPathEffect(path, 6.0f, 0.0f, PathDashPathEffect.Style.ROTATE);
        this.lineColor = Color.parseColor("#14000000");
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.mPaint.reset();
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeWidth(2.0f);
        if (getContext().getResources().getConfiguration().uiMode == 17) {
            this.mPaint.setColor(this.lineColor);
        } else {
            this.mPaint.setShader(new LinearGradient(0.0f, 0.0f, getWidth(), 2.0f, this.colors, (float[]) null, Shader.TileMode.MIRROR));
        }
        this.mPath.reset();
        this.mPath.moveTo(0.0f, getMeasuredHeight() / 2);
        this.mPath.lineTo(getMeasuredWidth(), getMeasuredHeight() / 2);
        canvas.drawPath(this.mPath, this.mPaint);
    }
}
