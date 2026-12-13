package com.zui.notes.main.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.utils.DisplayUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PromptTextView.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007B\u001f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\u0006\u0010\u0018\u001a\u00020\u0015J\u0010\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u000e\u0010\u000b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/zui/notes/main/widget/PromptTextView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "colorBackground", "colorStroke", "lagSize", "", "paint", "Landroid/graphics/Paint;", "paintStroke", "path", "Landroid/graphics/Path;", "onDraw", "", Constants.CANVAS_NAME, "Landroid/graphics/Canvas;", "onFirstModeChange", "startDraw", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PromptTextView extends AppCompatTextView {
    private int colorBackground;
    private int colorStroke;
    private final float lagSize;
    private final Paint paint;
    private final Paint paintStroke;
    private final Path path;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromptTextView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        this.paint = paint;
        Paint paint2 = new Paint();
        this.paintStroke = paint2;
        this.colorStroke = ContextCompat.getColor(getContext(), R.color.add_voice_bg_stroke);
        this.colorBackground = ContextCompat.getColor(getContext(), R.color.add_voice_bg);
        this.path = new Path();
        this.lagSize = DisplayUtils.dp2px(getContext(), 5.0f);
        paint.setColor(this.colorBackground);
        paint2.setColor(this.colorStroke);
        setLayerType(1, null);
        paint.setAntiAlias(true);
        paint2.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(DisplayUtils.dp2px(getContext(), 1.0f));
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromptTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        Paint paint = new Paint();
        this.paint = paint;
        Paint paint2 = new Paint();
        this.paintStroke = paint2;
        this.colorStroke = ContextCompat.getColor(getContext(), R.color.add_voice_bg_stroke);
        this.colorBackground = ContextCompat.getColor(getContext(), R.color.add_voice_bg);
        this.path = new Path();
        this.lagSize = DisplayUtils.dp2px(getContext(), 5.0f);
        paint.setColor(this.colorBackground);
        paint2.setColor(this.colorStroke);
        setLayerType(1, null);
        paint.setAntiAlias(true);
        paint2.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(DisplayUtils.dp2px(getContext(), 1.0f));
        setWillNotDraw(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PromptTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        Paint paint = new Paint();
        this.paint = paint;
        Paint paint2 = new Paint();
        this.paintStroke = paint2;
        this.colorStroke = ContextCompat.getColor(getContext(), R.color.add_voice_bg_stroke);
        this.colorBackground = ContextCompat.getColor(getContext(), R.color.add_voice_bg);
        this.path = new Path();
        this.lagSize = DisplayUtils.dp2px(getContext(), 5.0f);
        paint.setColor(this.colorBackground);
        paint2.setColor(this.colorStroke);
        setLayerType(1, null);
        paint.setAntiAlias(true);
        paint2.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(DisplayUtils.dp2px(getContext(), 1.0f));
        setWillNotDraw(false);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        if (canvas != null) {
            startDraw(canvas);
        }
        super.onDraw(canvas);
    }

    private final void startDraw(Canvas canvas) {
        float height = canvas.getHeight() * 1.0f;
        float width = canvas.getWidth() * 1.0f;
        float f = 2;
        float f2 = height / f;
        this.path.rewind();
        this.path.moveTo(f2, 0.0f);
        float f3 = width - f2;
        this.path.lineTo(f3, 0.0f);
        float f4 = f2 * f;
        float f5 = width - f4;
        this.path.arcTo(new RectF(f5, 0.0f, width, height - this.lagSize), 270.0f, 180.0f);
        Path path = this.path;
        float f6 = width / f;
        float f7 = this.lagSize;
        path.lineTo(f6 + f7, height - f7);
        this.path.lineTo(f6, height);
        Path path2 = this.path;
        float f8 = this.lagSize;
        path2.lineTo(f6 - f8, height - f8);
        this.path.lineTo(f2, height - this.lagSize);
        this.path.arcTo(new RectF(0.0f, 0.0f, f4, height - this.lagSize), 90.0f, 180.0f);
        canvas.drawPath(this.path, this.paint);
        float fDp2px = DisplayUtils.dp2px(getContext(), 0.5f);
        this.path.rewind();
        this.path.moveTo(f2, fDp2px);
        this.path.lineTo(f3, fDp2px);
        this.path.arcTo(new RectF(f5 - fDp2px, fDp2px, width - fDp2px, height - this.lagSize), 270.0f, 180.0f);
        Path path3 = this.path;
        float f9 = this.lagSize;
        path3.lineTo(f6 + f9, height - f9);
        this.path.lineTo(f6, height);
        Path path4 = this.path;
        float f10 = this.lagSize;
        path4.lineTo(f6 - f10, height - f10);
        this.path.lineTo(f2, height - this.lagSize);
        this.path.arcTo(new RectF(fDp2px, fDp2px, f4, height - this.lagSize), 90.0f, 180.0f);
        canvas.drawPath(this.path, this.paintStroke);
    }

    public final void onFirstModeChange() {
        this.colorStroke = ContextCompat.getColor(getContext(), R.color.add_voice_bg_stroke);
        int color = ContextCompat.getColor(getContext(), R.color.add_voice_bg);
        this.colorBackground = color;
        this.paint.setColor(color);
        this.paintStroke.setColor(this.colorStroke);
    }
}
