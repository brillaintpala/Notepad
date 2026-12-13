package com.zui.notes.sync.di;

import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.sync.backup.ICloudService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SyncModule_ProvideCloudServiceFactory implements Factory<ICloudService> {
    private final Provider<DbRepository> dbRepositoryProvider;

    public SyncModule_ProvideCloudServiceFactory(Provider<DbRepository> provider) {
        this.dbRepositoryProvider = provider;
    }

    @Override // javax.inject.Provider
    public ICloudService get() {
        return provideCloudService(this.dbRepositoryProvider.get());
    }

    public static SyncModule_ProvideCloudServiceFactory create(Provider<DbRepository> provider) {
        return new SyncModule_ProvideCloudServiceFactory(provider);
    }

    public static ICloudService provideCloudService(DbRepository dbRepository) {
        return (ICloudService) Preconditions.checkNotNullFromProvides(SyncModule.INSTANCE.provideCloudService(dbRepository));
    }
}
