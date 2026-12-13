package com.zui.notes.main.receiver;

import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.os.Parcelable;
import com.zui.notes.main.common.global.ConfigManager;
import com.zui.notes.sync.cloud.IDataSync;
import com.zui.notes.utils.Logger;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes2.dex */
public class NetWorkStateReceiver extends Hilt_NetWorkStateReceiver {
    private static final String TAG = "com.zui.notes.main.receiver.NetWorkStateReceiver";

    @Inject
    public IDataSync dataSync;

    @Override // com.zui.notes.main.receiver.Hilt_NetWorkStateReceiver, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Parcelable parcelableExtra;
        super.onReceive(context, intent);
        String action = intent.getAction();
        Logger.d("onReceive :: action is : " + action);
        action.hashCode();
        if (action.equals("android.net.wifi.WIFI_STATE_CHANGED")) {
            int intExtra = intent.getIntExtra("wifi_state", 0);
            Logger.d("wifi state is : " + intExtra);
            if (intExtra != 1) {
                return;
            }
            cancelAutoSync(context);
            return;
        }
        if (action.equals("android.net.wifi.STATE_CHANGE") && (parcelableExtra = intent.getParcelableExtra("networkInfo")) != null) {
            NetworkInfo.State state = ((NetworkInfo) parcelableExtra).getState();
            Logger.d("network state is : " + state);
            if (state == NetworkInfo.State.DISCONNECTED) {
                cancelAutoSync(context);
            }
        }
    }

    private void cancelAutoSync(Context context) {
        ConfigManager configManager = ConfigManager.getInstance(context);
        boolean isAutoSync = configManager.getIsAutoSync();
        boolean autoSyncOnlyWlan = configManager.getAutoSyncOnlyWlan();
        boolean zIsSync = this.dataSync.isSync();
        Logger.d("cancelAutoSync :: is auto syncing : " + isAutoSync + " , only wlan : " + autoSyncOnlyWlan + ", isSync : " + zIsSync);
        if (isAutoSync && autoSyncOnlyWlan && zIsSync) {
            this.dataSync.cancelSync(false);
        }
    }
}
