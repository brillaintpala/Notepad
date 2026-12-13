package com.zui.notes.levoice.spans;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import androidx.appcompat.content.res.AppCompatResources;
import com.zui.notes.levoice.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.utils.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NumberSpan.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\u000e\u0010\u0011\u001a\u00020\u00122\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/zui/notes/levoice/spans/NumberSpan;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "drawable", "Landroid/graphics/drawable/Drawable;", "height", "", "text", "", "width", "addText", "Landroid/graphics/Canvas;", Constants.CANVAS_NAME, "getMyDrawable", "Landroid/graphics/Bitmap;", "getNumberSpan", "Lcom/zui/notes/levoice/spans/CenteredImageSpan;", "lib_levoice_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NumberSpan {
    private final Context context;
    private Drawable drawable;
    private int height;
    private String text;
    private int width;

    public NumberSpan(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.text = "";
        Drawable drawable = AppCompatResources.getDrawable(context.getApplicationContext(), R.drawable.ic_ai_notes_paragraph_mark);
        this.drawable = drawable;
        if (drawable == null) {
            Logger.e("missing resources: ic_paragraph_mark");
        } else {
            this.width = context.getResources().getDimensionPixelSize(R.dimen.ai_notes_number_mark_size_w);
            this.height = context.getResources().getDimensionPixelSize(R.dimen.ai_notes_number_mark_size_h);
        }
    }

    public final CenteredImageSpan getNumberSpan(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        return new CenteredImageSpan(this.context, getMyDrawable());
    }

    private final Bitmap getMyDrawable() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(this.width, this.height, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNull(bitmapCreateBitmap);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Drawable drawable = this.drawable;
        Intrinsics.checkNotNull(drawable);
        drawable.setBounds(0, 0, this.width, this.height);
        Drawable drawable2 = this.drawable;
        Intrinsics.checkNotNull(drawable2);
        drawable2.draw(canvas);
        canvas.save();
        addText(canvas);
        canvas.restore();
        canvas.setBitmap(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    private final Canvas addText(Canvas canvas) {
        Paint paint = new Paint();
        paint.setColor(-1);
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setTextSize(24.0f);
        if (this.text.length() > 1) {
            canvas.drawText(this.text, (this.width / 2.0f) - 13.0f, (this.height / 2) + 7.0f, paint);
        } else {
            canvas.drawText(this.text, (this.width / 2.0f) - 6.0f, (this.height / 2) + 7.0f, paint);
        }
        return canvas;
    }
}
