package com.zui.notes.main.widget;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;

/* JADX INFO: loaded from: classes2.dex */
public class ResizableImageView extends AppCompatImageView {
    private int mWidth;

    public ResizableImageView(Context context, int i) {
        super(context);
        this.mWidth = i;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), this.mWidth), 1073741824), i2);
    }
}
