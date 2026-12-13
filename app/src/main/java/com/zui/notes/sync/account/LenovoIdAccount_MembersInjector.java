package com.zui.notes.sync.account;

import com.zui.notes.sync.cloud.IDataSync;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class LenovoIdAccount_MembersInjector implements MembersInjector<LenovoIdAccount> {
    private final Provider<IDataSync> iDataSyncProvider;

    public LenovoIdAccount_MembersInjector(Provider<IDataSync> provider) {
        this.iDataSyncProvider = provider;
    }

    public static MembersInjector<LenovoIdAccount> create(Provider<IDataSync> provider) {
        return new LenovoIdAccount_MembersInjector(provider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(LenovoIdAccount lenovoIdAccount) {
        injectIDataSync(lenovoIdAccount, this.iDataSyncProvider.get());
    }

    public static void injectIDataSync(LenovoIdAccount lenovoIdAccount, IDataSync iDataSync) {
        lenovoIdAccount.iDataSync = iDataSync;
    }
}
