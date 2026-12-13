package com.zui.notes.main.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.GridView;

/* JADX INFO: loaded from: classes2.dex */
public class ColorGridView extends GridView {
    private int position;

    public ColorGridView(Context context) {
        super(context);
        this.position = 0;
    }

    public ColorGridView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.position = 0;
        setChildrenDrawingOrderEnabled(true);
    }

    public void setCurrentPosition(int i) {
        this.position = i;
    }

    @Override // android.view.ViewGroup
    protected void setChildrenDrawingOrderEnabled(boolean z) {
        super.setChildrenDrawingOrderEnabled(z);
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i, int i2) {
        int i3 = i - 1;
        int i4 = this.position;
        if (i3 >= i4 && i2 != i3) {
            return i2 == i4 ? i3 : i2;
        }
        return i4;
    }
}
