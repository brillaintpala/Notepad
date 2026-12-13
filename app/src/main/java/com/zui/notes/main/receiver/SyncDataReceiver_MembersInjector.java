package com.zui.notes.main.receiver;

import com.zui.notes.sync.cloud.IDataSync;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class SyncDataReceiver_MembersInjector implements MembersInjector<SyncDataReceiver> {
    private final Provider<IDataSync> dataSyncProvider;

    public SyncDataReceiver_MembersInjector(Provider<IDataSync> provider) {
        this.dataSyncProvider = provider;
    }

    public static MembersInjector<SyncDataReceiver> create(Provider<IDataSync> provider) {
        return new SyncDataReceiver_MembersInjector(provider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(SyncDataReceiver syncDataReceiver) {
        injectDataSync(syncDataReceiver, this.dataSyncProvider.get());
    }

    public static void injectDataSync(SyncDataReceiver syncDataReceiver, IDataSync iDataSync) {
        syncDataReceiver.dataSync = iDataSync;
    }
}
