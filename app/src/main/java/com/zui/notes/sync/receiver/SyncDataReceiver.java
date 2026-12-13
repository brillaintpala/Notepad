package com.zui.notes.sync.receiver;

import android.content.Context;
import android.content.Intent;
import com.zui.notes.sync.cloud.IDataSync;
import com.zui.notes.utils.Logger;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Arrays;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: SyncDataReceiver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/zui/notes/sync/receiver/SyncDataReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "iDataSync", "Lcom/zui/notes/sync/cloud/IDataSync;", "getIDataSync", "()Lcom/zui/notes/sync/cloud/IDataSync;", "setIDataSync", "(Lcom/zui/notes/sync/cloud/IDataSync;)V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "lib_sync_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@AndroidEntryPoint
public final class SyncDataReceiver extends Hilt_SyncDataReceiver {
    private static final String ACTION_SYNC_STATUS = "com.lenovo.SYNC_SDK.action.SYNC_SDK_STATUS";
    private static final String SYNC_DATA_ERRCODE = "errcode";
    private static final String SYNC_DATA_STATE = "sync_state";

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

    @Override // com.zui.notes.sync.receiver.Hilt_SyncDataReceiver, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (Intrinsics.areEqual(ACTION_SYNC_STATUS, intent.getAction())) {
            int intExtra = intent.getIntExtra(SYNC_DATA_STATE, -1);
            int intExtra2 = intent.getIntExtra(SYNC_DATA_ERRCODE, -1);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("Sync data result - state is : %s, errcode is : %s", Arrays.copyOf(new Object[]{Integer.valueOf(intExtra), Integer.valueOf(intExtra2)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            Logger.i(str);
            getIDataSync().onSyncResult(intExtra, intExtra2);
        }
    }
}
