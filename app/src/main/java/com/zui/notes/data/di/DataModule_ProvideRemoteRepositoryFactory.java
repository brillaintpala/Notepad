package com.zui.notes.data.di;

import com.zui.notes.data.repository.RemoteRepository;
import com.zui.notes.data.source.remote.RemoteService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class DataModule_ProvideRemoteRepositoryFactory implements Factory<RemoteRepository> {
    private final Provider<RemoteService> serviceProvider;

    public DataModule_ProvideRemoteRepositoryFactory(Provider<RemoteService> serviceProvider) {
        this.serviceProvider = serviceProvider;
    }

    @Override // javax.inject.Provider
    public RemoteRepository get() {
        return provideRemoteRepository(this.serviceProvider.get());
    }

    public static DataModule_ProvideRemoteRepositoryFactory create(Provider<RemoteService> serviceProvider) {
        return new DataModule_ProvideRemoteRepositoryFactory(serviceProvider);
    }

    public static RemoteRepository provideRemoteRepository(RemoteService service) {
        return (RemoteRepository) Preconditions.checkNotNullFromProvides(DataModule.INSTANCE.provideRemoteRepository(service));
    }
}
