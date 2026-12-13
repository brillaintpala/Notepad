package com.zui.notes.settings;

import com.zui.notes.sync.cloud.IDataSync;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SettingsViewModel_Factory implements Factory<SettingsViewModel> {
    private final Provider<IDataSync> dataSyncProvider;

    public SettingsViewModel_Factory(Provider<IDataSync> provider) {
        this.dataSyncProvider = provider;
    }

    @Override // javax.inject.Provider
    public SettingsViewModel get() {
        SettingsViewModel settingsViewModelNewInstance = newInstance();
        SettingsViewModel_MembersInjector.injectDataSync(settingsViewModelNewInstance, this.dataSyncProvider.get());
        return settingsViewModelNewInstance;
    }

    public static SettingsViewModel_Factory create(Provider<IDataSync> provider) {
        return new SettingsViewModel_Factory(provider);
    }

    public static SettingsViewModel newInstance() {
        return new SettingsViewModel();
    }
}
