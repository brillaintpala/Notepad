package com.zui.notes.settings;

import com.zui.notes.sync.cloud.IDataSync;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SettingsViewModel_MembersInjector implements MembersInjector<SettingsViewModel> {
    private final Provider<IDataSync> dataSyncProvider;

    public SettingsViewModel_MembersInjector(Provider<IDataSync> provider) {
        this.dataSyncProvider = provider;
    }

    public static MembersInjector<SettingsViewModel> create(Provider<IDataSync> provider) {
        return new SettingsViewModel_MembersInjector(provider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(SettingsViewModel settingsViewModel) {
        injectDataSync(settingsViewModel, this.dataSyncProvider.get());
    }

    public static void injectDataSync(SettingsViewModel settingsViewModel, IDataSync iDataSync) {
        settingsViewModel.dataSync = iDataSync;
    }
}
