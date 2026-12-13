package com.zui.notes.data.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;

/* JADX INFO: loaded from: classes2.dex */
public final class DataModule_ProvideOkHttpClientFactory implements Factory<OkHttpClient> {
    private final Provider<HttpLoggingInterceptor> loggerProvider;

    public DataModule_ProvideOkHttpClientFactory(Provider<HttpLoggingInterceptor> loggerProvider) {
        this.loggerProvider = loggerProvider;
    }

    @Override // javax.inject.Provider
    public OkHttpClient get() {
        return provideOkHttpClient(this.loggerProvider.get());
    }

    public static DataModule_ProvideOkHttpClientFactory create(Provider<HttpLoggingInterceptor> loggerProvider) {
        return new DataModule_ProvideOkHttpClientFactory(loggerProvider);
    }

    public static OkHttpClient provideOkHttpClient(HttpLoggingInterceptor logger) {
        return (OkHttpClient) Preconditions.checkNotNullFromProvides(DataModule.INSTANCE.provideOkHttpClient(logger));
    }
}
