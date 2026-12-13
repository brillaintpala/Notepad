package com.zui.notes.sync.receiver;

import com.zui.notes.sync.cloud.IDataSync;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class NetWorkStateReceiver_MembersInjector implements MembersInjector<NetWorkStateReceiver> {
    private final Provider<IDataSync> iDataSyncProvider;

    public NetWorkStateReceiver_MembersInjector(Provider<IDataSync> provider) {
        this.iDataSyncProvider = provider;
    }

    public static MembersInjector<NetWorkStateReceiver> create(Provider<IDataSync> provider) {
        return new NetWorkStateReceiver_MembersInjector(provider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(NetWorkStateReceiver netWorkStateReceiver) {
        injectIDataSync(netWorkStateReceiver, this.iDataSyncProvider.get());
    }

    public static void injectIDataSync(NetWorkStateReceiver netWorkStateReceiver, IDataSync iDataSync) {
        netWorkStateReceiver.iDataSync = iDataSync;
    }
}
