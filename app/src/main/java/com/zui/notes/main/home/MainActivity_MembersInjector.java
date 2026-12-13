package com.zui.notes.main.home;

import com.zui.notes.sync.account.IAccount;
import com.zui.notes.sync.backup.ICloudService;
import com.zui.notes.sync.cloud.IDataSync;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class MainActivity_MembersInjector implements MembersInjector<MainActivity> {
    private final Provider<IAccount> accountProvider;
    private final Provider<ICloudService> cloudServiceProvider;
    private final Provider<IDataSync> dataSyncProvider;

    public MainActivity_MembersInjector(Provider<IDataSync> provider, Provider<ICloudService> provider2, Provider<IAccount> provider3) {
        this.dataSyncProvider = provider;
        this.cloudServiceProvider = provider2;
        this.accountProvider = provider3;
    }

    public static MembersInjector<MainActivity> create(Provider<IDataSync> provider, Provider<ICloudService> provider2, Provider<IAccount> provider3) {
        return new MainActivity_MembersInjector(provider, provider2, provider3);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(MainActivity mainActivity) {
        injectDataSync(mainActivity, this.dataSyncProvider.get());
        injectCloudService(mainActivity, this.cloudServiceProvider.get());
        injectAccount(mainActivity, this.accountProvider.get());
    }

    public static void injectDataSync(MainActivity mainActivity, IDataSync iDataSync) {
        mainActivity.dataSync = iDataSync;
    }

    public static void injectCloudService(MainActivity mainActivity, ICloudService iCloudService) {
        mainActivity.cloudService = iCloudService;
    }

    public static void injectAccount(MainActivity mainActivity, IAccount iAccount) {
        mainActivity.account = iAccount;
    }
}
