package com.zui.notes.settings;

import com.zui.notes.sync.account.IAccount;
import com.zui.notes.sync.backup.ICloudService;
import com.zui.notes.sync.cloud.IDataSync;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SettingsFragment_MembersInjector implements MembersInjector<SettingsFragment> {
    private final Provider<IAccount> iAccountProvider;
    private final Provider<ICloudService> iCloudServiceProvider;
    private final Provider<IDataSync> iDataSyncProvider;

    public SettingsFragment_MembersInjector(Provider<IAccount> provider, Provider<IDataSync> provider2, Provider<ICloudService> provider3) {
        this.iAccountProvider = provider;
        this.iDataSyncProvider = provider2;
        this.iCloudServiceProvider = provider3;
    }

    public static MembersInjector<SettingsFragment> create(Provider<IAccount> provider, Provider<IDataSync> provider2, Provider<ICloudService> provider3) {
        return new SettingsFragment_MembersInjector(provider, provider2, provider3);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(SettingsFragment settingsFragment) {
        injectIAccount(settingsFragment, this.iAccountProvider.get());
        injectIDataSync(settingsFragment, this.iDataSyncProvider.get());
        injectICloudService(settingsFragment, this.iCloudServiceProvider.get());
    }

    public static void injectIAccount(SettingsFragment settingsFragment, IAccount iAccount) {
        settingsFragment.iAccount = iAccount;
    }

    public static void injectIDataSync(SettingsFragment settingsFragment, IDataSync iDataSync) {
        settingsFragment.iDataSync = iDataSync;
    }

    public static void injectICloudService(SettingsFragment settingsFragment, ICloudService iCloudService) {
        settingsFragment.iCloudService = iCloudService;
    }
}
