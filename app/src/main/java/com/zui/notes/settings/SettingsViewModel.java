package com.zui.notes.settings;

import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.zui.notes.sync.cloud.IDataSync;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes3.dex */
public class SettingsViewModel extends ViewModel {

    @Inject
    public IDataSync dataSync;

    @Inject
    public SettingsViewModel() {
    }

    public void cancelSync() {
        this.dataSync.cancelSync(false);
    }

    public void startSync() {
        if (this.dataSync.isSync()) {
            return;
        }
        this.dataSync.syncData();
    }

    public void showServerFullDialog(Context context, boolean z) {
        this.dataSync.showServerFullDialog(context, z);
    }

    public boolean isSync() {
        return this.dataSync.isSync();
    }

    public void autoSync() {
        this.dataSync.autoSync();
    }
}
