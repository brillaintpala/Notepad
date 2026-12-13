package com.zui.notes.data.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import okhttp3.logging.HttpLoggingInterceptor;

/* JADX INFO: loaded from: classes2.dex */
public final class DataModule_ProvideHttpLoggingInterceptorFactory implements Factory<HttpLoggingInterceptor> {
    @Override // javax.inject.Provider
    public HttpLoggingInterceptor get() {
        return provideHttpLoggingInterceptor();
    }

    public static DataModule_ProvideHttpLoggingInterceptorFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HttpLoggingInterceptor provideHttpLoggingInterceptor() {
        return (HttpLoggingInterceptor) Preconditions.checkNotNullFromProvides(DataModule.INSTANCE.provideHttpLoggingInterceptor());
    }

    private static final class InstanceHolder {
        private static final DataModule_ProvideHttpLoggingInterceptorFactory INSTANCE = new DataModule_ProvideHttpLoggingInterceptorFactory();

        private InstanceHolder() {
        }
    }
}
