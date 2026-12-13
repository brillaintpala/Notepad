package com.zui.notes.main.receiver;

import com.zui.notes.sync.cloud.IDataSync;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class NetWorkStateReceiver_MembersInjector implements MembersInjector<NetWorkStateReceiver> {
    private final Provider<IDataSync> dataSyncProvider;

    public NetWorkStateReceiver_MembersInjector(Provider<IDataSync> provider) {
        this.dataSyncProvider = provider;
    }

    public static MembersInjector<NetWorkStateReceiver> create(Provider<IDataSync> provider) {
        return new NetWorkStateReceiver_MembersInjector(provider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(NetWorkStateReceiver netWorkStateReceiver) {
        injectDataSync(netWorkStateReceiver, this.dataSyncProvider.get());
    }

    public static void injectDataSync(NetWorkStateReceiver netWorkStateReceiver, IDataSync iDataSync) {
        netWorkStateReceiver.dataSync = iDataSync;
    }
}
