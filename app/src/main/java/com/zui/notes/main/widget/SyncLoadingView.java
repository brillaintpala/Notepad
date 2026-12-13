package com.zui.notes.main.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ProgressBar;

/* JADX INFO: loaded from: classes2.dex */
public class SyncLoadingView extends ProgressBar {
    public SyncLoadingView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public SyncLoadingView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SyncLoadingView(Context context) {
        super(context);
    }

    public void startAnimation() {
        setVisibility(0);
    }

    public void stopAnimation() {
        setVisibility(8);
    }
}
