package com.zui.notes.main.ui.edit.draw;

import android.view.ViewTreeObserver;
import com.zui.notes.main.ui.edit.spans.EmptyGraffitiSpan;

/* JADX INFO: loaded from: classes2.dex */
public abstract class GraffitiDrawListener implements ViewTreeObserver.OnDrawListener {
    protected EmptyGraffitiSpan emptyGraffitiSpan;
    protected int height;
    protected Boolean isBottom;
    protected boolean isInsertTop;
    private boolean open = false;
    protected int top;

    public void showLogic(int i, int i2, Boolean bool, EmptyGraffitiSpan emptyGraffitiSpan, boolean z) {
    }

    public void setData(int i, int i2, Boolean bool, EmptyGraffitiSpan emptyGraffitiSpan, boolean z) {
        this.top = i;
        this.height = i2;
        this.isBottom = bool;
        this.emptyGraffitiSpan = emptyGraffitiSpan;
        this.isInsertTop = z;
        open();
    }

    private void open() {
        this.open = true;
    }

    public boolean isOpen() {
        return this.open;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        if (isOpen()) {
            showLogic(this.top, this.height, this.isBottom, this.emptyGraffitiSpan, this.isInsertTop);
        }
        this.open = false;
    }
}
