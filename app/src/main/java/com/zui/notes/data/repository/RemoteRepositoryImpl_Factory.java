package com.zui.notes.data.repository;

import com.zui.notes.data.source.remote.RemoteService;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class RemoteRepositoryImpl_Factory implements Factory<RemoteRepositoryImpl> {
    private final Provider<RemoteService> serviceProvider;

    public RemoteRepositoryImpl_Factory(Provider<RemoteService> serviceProvider) {
        this.serviceProvider = serviceProvider;
    }

    @Override // javax.inject.Provider
    public RemoteRepositoryImpl get() {
        return newInstance(this.serviceProvider.get());
    }

    public static RemoteRepositoryImpl_Factory create(Provider<RemoteService> serviceProvider) {
        return new RemoteRepositoryImpl_Factory(serviceProvider);
    }

    public static RemoteRepositoryImpl newInstance(RemoteService service) {
        return new RemoteRepositoryImpl(service);
    }
}
