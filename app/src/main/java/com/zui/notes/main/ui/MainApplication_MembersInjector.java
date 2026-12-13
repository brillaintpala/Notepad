package com.zui.notes.main.ui;

import com.zui.notes.sync.account.IAccount;
import com.zui.notes.sync.backup.ICloudService;
import com.zui.notes.sync.cloud.IDataSync;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class MainApplication_MembersInjector implements MembersInjector<MainApplication> {
    private final Provider<IAccount> accountProvider;
    private final Provider<ICloudService> cloudServiceProvider;
    private final Provider<IDataSync> dataSyncProvider;

    public MainApplication_MembersInjector(Provider<IAccount> provider, Provider<IDataSync> provider2, Provider<ICloudService> provider3) {
        this.accountProvider = provider;
        this.dataSyncProvider = provider2;
        this.cloudServiceProvider = provider3;
    }

    public static MembersInjector<MainApplication> create(Provider<IAccount> provider, Provider<IDataSync> provider2, Provider<ICloudService> provider3) {
        return new MainApplication_MembersInjector(provider, provider2, provider3);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(MainApplication mainApplication) {
        injectAccount(mainApplication, this.accountProvider.get());
        injectDataSync(mainApplication, this.dataSyncProvider.get());
        injectCloudService(mainApplication, this.cloudServiceProvider.get());
    }

    public static void injectAccount(MainApplication mainApplication, IAccount iAccount) {
        mainApplication.account = iAccount;
    }

    public static void injectDataSync(MainApplication mainApplication, IDataSync iDataSync) {
        mainApplication.dataSync = iDataSync;
    }

    public static void injectCloudService(MainApplication mainApplication, ICloudService iCloudService) {
        mainApplication.cloudService = iCloudService;
    }
}
