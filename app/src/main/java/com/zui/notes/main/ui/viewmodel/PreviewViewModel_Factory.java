package com.zui.notes.main.ui.viewmodel;

import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.sync.cloud.IDataSync;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class PreviewViewModel_Factory implements Factory<PreviewViewModel> {
    private final Provider<IDataSync> dataSyncProvider;
    private final Provider<DbRepository> dbRepositoryProvider;

    public PreviewViewModel_Factory(Provider<DbRepository> provider, Provider<IDataSync> provider2) {
        this.dbRepositoryProvider = provider;
        this.dataSyncProvider = provider2;
    }

    @Override // javax.inject.Provider
    public PreviewViewModel get() {
        return newInstance(this.dbRepositoryProvider.get(), this.dataSyncProvider.get());
    }

    public static PreviewViewModel_Factory create(Provider<DbRepository> provider, Provider<IDataSync> provider2) {
        return new PreviewViewModel_Factory(provider, provider2);
    }

    public static PreviewViewModel newInstance(DbRepository dbRepository, IDataSync iDataSync) {
        return new PreviewViewModel(dbRepository, iDataSync);
    }
}
