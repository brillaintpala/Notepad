package com.zui.notes.main.widget.widget;

import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import dagger.hilt.android.internal.managers.BroadcastReceiverComponentManager;
import dagger.hilt.internal.UnsafeCasts;

/* JADX INFO: loaded from: classes2.dex */
abstract class Hilt_NotesFirstWidget extends AppWidgetProvider {
    private volatile boolean injected = false;
    private final Object injectedLock = new Object();

    Hilt_NotesFirstWidget() {
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        inject(context);
        super.onReceive(context, intent);
    }

    protected void inject(Context context) {
        if (this.injected) {
            return;
        }
        synchronized (this.injectedLock) {
            if (!this.injected) {
                ((NotesFirstWidget_GeneratedInjector) BroadcastReceiverComponentManager.generatedComponent(context)).injectNotesFirstWidget((NotesFirstWidget) UnsafeCasts.unsafeCast(this));
                this.injected = true;
            }
        }
    }
}
