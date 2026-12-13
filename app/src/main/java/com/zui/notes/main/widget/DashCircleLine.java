package com.zui.notes.main.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathDashPathEffect;
import android.util.AttributeSet;
import android.view.View;
import com.zui.notes.main.R;

/* JADX INFO: loaded from: classes2.dex */
public class DashCircleLine extends View {
    private int mLineHeigtht;
    private Paint mPaint;
    private Path mPath;
    private PathDashPathEffect mPathDashPathEffect;
    private Path mStylePath;
    private int phase;

    public DashCircleLine(Context context) {
        this(context, null);
    }

    public DashCircleLine(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DashCircleLine(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    private void init(Context context) {
        this.phase = 0;
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setColor(context.getResources().getColor(R.color.setting_view_divider));
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeWidth(2.0f);
        this.mPath = new Path();
        Path path = new Path();
        this.mStylePath = path;
        path.addCircle(0.0f, 0.0f, 0.8f, Path.Direction.CCW);
        PathDashPathEffect pathDashPathEffect = new PathDashPathEffect(this.mStylePath, 5.0f, this.phase, PathDashPathEffect.Style.ROTATE);
        this.mPathDashPathEffect = pathDashPathEffect;
        this.mPaint.setPathEffect(pathDashPathEffect);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode != 1073741824) {
            int height = getHeight();
            size = mode == Integer.MIN_VALUE ? Math.min(height, size) : height;
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mLineHeigtht = i2;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.mPath.rewind();
        int paddingStart = getPaddingStart();
        int width = (getWidth() - getPaddingStart()) - getPaddingEnd();
        float height = ((getHeight() - getPaddingTop()) - getPaddingBottom()) - (this.mLineHeigtht / 2);
        this.mPath.moveTo(paddingStart, height);
        this.mPath.lineTo(width, height);
        canvas.drawPath(this.mPath, this.mPaint);
    }
}
