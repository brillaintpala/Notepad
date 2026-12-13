package com.zui.notes.main.ui.viewmodel;

import com.zui.notes.data.repository.DbRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class OnePxModel_Factory implements Factory<OnePxModel> {
    private final Provider<DbRepository> dbRepositoryProvider;

    public OnePxModel_Factory(Provider<DbRepository> provider) {
        this.dbRepositoryProvider = provider;
    }

    @Override // javax.inject.Provider
    public OnePxModel get() {
        return newInstance(this.dbRepositoryProvider.get());
    }

    public static OnePxModel_Factory create(Provider<DbRepository> provider) {
        return new OnePxModel_Factory(provider);
    }

    public static OnePxModel newInstance(DbRepository dbRepository) {
        return new OnePxModel(dbRepository);
    }
}
