package com.zui.notes.main.receiver;

import android.content.Context;
import android.content.Intent;
import com.zui.notes.sync.cloud.IDataSync;
import com.zui.notes.utils.Logger;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes2.dex */
public class SyncDataReceiver extends Hilt_SyncDataReceiver {
    private static final String ACTION_SYNC_STATUS = "com.lenovo.SYNC_SDK.action.SYNC_SDK_STATUS";
    private static final String SYNC_DATA_ERRCODE = "errcode";
    private static final String SYNC_DATA_STATE = "sync_state";

    @Inject
    public IDataSync dataSync;

    @Override // com.zui.notes.main.receiver.Hilt_SyncDataReceiver, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        super.onReceive(context, intent);
        if (ACTION_SYNC_STATUS.equals(intent.getAction())) {
            Logger.i(String.format("Sync data result - state is : %s, errcode is : %s", Integer.valueOf(intent.getIntExtra(SYNC_DATA_STATE, -1)), Integer.valueOf(intent.getIntExtra(SYNC_DATA_ERRCODE, -1))));
        }
    }
}
