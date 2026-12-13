package com.zui.notes.data.di;

import com.zui.notes.data.source.remote.RemoteService;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes2.dex */
public final class DataModule_ProvideRemoteServiceFactory implements Factory<RemoteService> {
    private final Provider<Retrofit> retrofitProvider;

    public DataModule_ProvideRemoteServiceFactory(Provider<Retrofit> retrofitProvider) {
        this.retrofitProvider = retrofitProvider;
    }

    @Override // javax.inject.Provider
    public RemoteService get() {
        return provideRemoteService(this.retrofitProvider.get());
    }

    public static DataModule_ProvideRemoteServiceFactory create(Provider<Retrofit> retrofitProvider) {
        return new DataModule_ProvideRemoteServiceFactory(retrofitProvider);
    }

    public static RemoteService provideRemoteService(Retrofit retrofit) {
        return (RemoteService) Preconditions.checkNotNullFromProvides(DataModule.INSTANCE.provideRemoteService(retrofit));
    }
}
