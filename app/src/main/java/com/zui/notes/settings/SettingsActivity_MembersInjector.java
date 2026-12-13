package com.zui.notes.settings;

import com.zui.notes.sync.account.IAccount;
import com.zui.notes.sync.backup.ICloudService;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SettingsActivity_MembersInjector implements MembersInjector<SettingsActivity> {
    private final Provider<IAccount> accountProvider;
    private final Provider<ICloudService> cloudServiceProvider;

    public SettingsActivity_MembersInjector(Provider<ICloudService> provider, Provider<IAccount> provider2) {
        this.cloudServiceProvider = provider;
        this.accountProvider = provider2;
    }

    public static MembersInjector<SettingsActivity> create(Provider<ICloudService> provider, Provider<IAccount> provider2) {
        return new SettingsActivity_MembersInjector(provider, provider2);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(SettingsActivity settingsActivity) {
        injectCloudService(settingsActivity, this.cloudServiceProvider.get());
        injectAccount(settingsActivity, this.accountProvider.get());
    }

    public static void injectCloudService(SettingsActivity settingsActivity, ICloudService iCloudService) {
        settingsActivity.cloudService = iCloudService;
    }

    public static void injectAccount(SettingsActivity settingsActivity, IAccount iAccount) {
        settingsActivity.account = iAccount;
    }
}
