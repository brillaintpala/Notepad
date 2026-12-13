package com.zui.notes.data.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.OkHttpClient;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes2.dex */
public final class DataModule_ProvideRetrofitFactory implements Factory<Retrofit> {
    private final Provider<OkHttpClient> clientProvider;

    public DataModule_ProvideRetrofitFactory(Provider<OkHttpClient> clientProvider) {
        this.clientProvider = clientProvider;
    }

    @Override // javax.inject.Provider
    public Retrofit get() {
        return provideRetrofit(this.clientProvider.get());
    }

    public static DataModule_ProvideRetrofitFactory create(Provider<OkHttpClient> clientProvider) {
        return new DataModule_ProvideRetrofitFactory(clientProvider);
    }

    public static Retrofit provideRetrofit(OkHttpClient client) {
        return (Retrofit) Preconditions.checkNotNullFromProvides(DataModule.INSTANCE.provideRetrofit(client));
    }
}
