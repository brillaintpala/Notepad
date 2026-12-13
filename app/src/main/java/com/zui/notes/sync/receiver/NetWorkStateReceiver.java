package com.zui.notes.sync.receiver;

import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.os.Parcelable;
import com.zui.notes.sync.cloud.IDataSync;
import com.zui.notes.sync.utils.SyncPrefsUtils;
import com.zui.notes.utils.Logger;
import dagger.hilt.android.AndroidEntryPoint;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NetWorkStateReceiver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0018\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/zui/notes/sync/receiver/NetWorkStateReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "iDataSync", "Lcom/zui/notes/sync/cloud/IDataSync;", "getIDataSync", "()Lcom/zui/notes/sync/cloud/IDataSync;", "setIDataSync", "(Lcom/zui/notes/sync/cloud/IDataSync;)V", "cancelAutoSync", "", "context", "Landroid/content/Context;", "onReceive", "intent", "Landroid/content/Intent;", "lib_sync_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@AndroidEntryPoint
public final class NetWorkStateReceiver extends Hilt_NetWorkStateReceiver {

    @Inject
    public IDataSync iDataSync;

    public final IDataSync getIDataSync() {
        IDataSync iDataSync = this.iDataSync;
        if (iDataSync != null) {
            return iDataSync;
        }
        Intrinsics.throwUninitializedPropertyAccessException("iDataSync");
        return null;
    }

    public final void setIDataSync(IDataSync iDataSync) {
        Intrinsics.checkNotNullParameter(iDataSync, "<set-?>");
        this.iDataSync = iDataSync;
    }

    @Override // com.zui.notes.sync.receiver.Hilt_NetWorkStateReceiver, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Parcelable parcelableExtra;
        super.onReceive(context, intent);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String action = intent.getAction();
        Logger.d("onReceive :: action is : " + action);
        if (Intrinsics.areEqual(action, "android.net.wifi.WIFI_STATE_CHANGED")) {
            int intExtra = intent.getIntExtra("wifi_state", 0);
            Logger.d("wifi state is : " + intExtra);
            if (intExtra != 1) {
                return;
            }
            cancelAutoSync(context);
            return;
        }
        if (!Intrinsics.areEqual(action, "android.net.wifi.STATE_CHANGE") || (parcelableExtra = intent.getParcelableExtra("networkInfo")) == null) {
            return;
        }
        NetworkInfo.State state = ((NetworkInfo) parcelableExtra).getState();
        Logger.d("network state is : " + state);
        if (state == NetworkInfo.State.DISCONNECTED) {
            cancelAutoSync(context);
        }
    }

    private final void cancelAutoSync(Context context) {
        SyncPrefsUtils companion = SyncPrefsUtils.INSTANCE.getInstance(context);
        boolean zIsAutoSync = companion != null ? companion.isAutoSync() : false;
        boolean autoSyncOnlyWlan = companion != null ? companion.getAutoSyncOnlyWlan() : false;
        boolean zIsSync = getIDataSync().isSync();
        Logger.d("cancelAutoSync :: is auto syncing : " + zIsAutoSync + " , only wlan : " + autoSyncOnlyWlan + ", isSync : " + zIsSync);
        if (zIsAutoSync && autoSyncOnlyWlan && zIsSync) {
            getIDataSync().cancelSync(false);
        }
    }
}
