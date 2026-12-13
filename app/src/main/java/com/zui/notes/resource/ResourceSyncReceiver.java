package com.zui.notes.resource;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.zui.notes.utils.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ResourceSyncReceiver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/zui/notes/resource/ResourceSyncReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "action", "", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app_release_signatureRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ResourceSyncReceiver extends BroadcastReceiver {
    private final String action = "lenovo.intent.action.LANGUAGE_PACKAGE_STATUS";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Logger.d("ResourceSyncReceiver action :" + (intent != null ? intent.getAction() : null));
        if (Intrinsics.areEqual(intent != null ? intent.getAction() : null, this.action)) {
            try {
                ResourceSyncManager.INSTANCE.start(context, intent.getIntExtra("code", 0), intent.getStringExtra(ResourceSyncManager.LANGUAGE_TYPE));
            } catch (Exception e) {
                Logger.e("ResourceSyncReceiver err : " + e.getMessage());
            }
        }
    }
}
