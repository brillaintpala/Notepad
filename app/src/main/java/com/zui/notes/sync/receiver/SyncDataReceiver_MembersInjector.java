package com.zui.notes.sync.receiver;

import com.zui.notes.sync.cloud.IDataSync;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SyncDataReceiver_MembersInjector implements MembersInjector<SyncDataReceiver> {
    private final Provider<IDataSync> iDataSyncProvider;

    public SyncDataReceiver_MembersInjector(Provider<IDataSync> provider) {
        this.iDataSyncProvider = provider;
    }

    public static MembersInjector<SyncDataReceiver> create(Provider<IDataSync> provider) {
        return new SyncDataReceiver_MembersInjector(provider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(SyncDataReceiver syncDataReceiver) {
        injectIDataSync(syncDataReceiver, this.iDataSyncProvider.get());
    }

    public static void injectIDataSync(SyncDataReceiver syncDataReceiver, IDataSync iDataSync) {
        syncDataReceiver.iDataSync = iDataSync;
    }
}
