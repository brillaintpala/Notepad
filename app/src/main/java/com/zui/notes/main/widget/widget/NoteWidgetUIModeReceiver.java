package com.zui.notes.main.widget.widget;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.zui.notes.utils.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoteWidgetUIModeReceiver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016¨\u0006\t"}, d2 = {"Lcom/zui/notes/main/widget/widget/NoteWidgetUIModeReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NoteWidgetUIModeReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent != null ? intent.getAction() : null;
        Logger.d("receiver action " + action);
        if (Intrinsics.areEqual(NotesListWidgetDeal.STATUS_UIMODE, action) && NotesListWidgetDeal.ifWidgetExists(context, NotesFirstWidget.class)) {
            Intent intent2 = new Intent(NotesListWidgetDeal.NOTES_CHANGED_ACTION);
            Intrinsics.checkNotNull(context);
            intent2.setComponent(new ComponentName(context, (Class<?>) NotesFirstWidget.class));
            context.sendBroadcast(intent2);
        }
    }
}
