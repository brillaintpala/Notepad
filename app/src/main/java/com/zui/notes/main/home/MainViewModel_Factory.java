package com.zui.notes.main.home;

import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.data.repository.RemoteRepository;
import com.zui.notes.sync.cloud.IDataSync;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class MainViewModel_Factory implements Factory<MainViewModel> {
    private final Provider<IDataSync> dataSyncProvider;
    private final Provider<DbRepository> dbRepositoryProvider;
    private final Provider<RemoteRepository> remoteRepositoryProvider;

    public MainViewModel_Factory(Provider<DbRepository> provider, Provider<RemoteRepository> provider2, Provider<IDataSync> provider3) {
        this.dbRepositoryProvider = provider;
        this.remoteRepositoryProvider = provider2;
        this.dataSyncProvider = provider3;
    }

    @Override // javax.inject.Provider
    public MainViewModel get() {
        return newInstance(this.dbRepositoryProvider.get(), this.remoteRepositoryProvider.get(), this.dataSyncProvider.get());
    }

    public static MainViewModel_Factory create(Provider<DbRepository> provider, Provider<RemoteRepository> provider2, Provider<IDataSync> provider3) {
        return new MainViewModel_Factory(provider, provider2, provider3);
    }

    public static MainViewModel newInstance(DbRepository dbRepository, RemoteRepository remoteRepository, IDataSync iDataSync) {
        return new MainViewModel(dbRepository, remoteRepository, iDataSync);
    }
}
