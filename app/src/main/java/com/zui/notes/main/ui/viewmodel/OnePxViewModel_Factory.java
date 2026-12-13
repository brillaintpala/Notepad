package com.zui.notes.main.ui.viewmodel;

import com.zui.notes.data.repository.DbRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class OnePxViewModel_Factory implements Factory<OnePxViewModel> {
    private final Provider<DbRepository> dbRepositoryProvider;

    public OnePxViewModel_Factory(Provider<DbRepository> provider) {
        this.dbRepositoryProvider = provider;
    }

    @Override // javax.inject.Provider
    public OnePxViewModel get() {
        return newInstance(this.dbRepositoryProvider.get());
    }

    public static OnePxViewModel_Factory create(Provider<DbRepository> provider) {
        return new OnePxViewModel_Factory(provider);
    }

    public static OnePxViewModel newInstance(DbRepository dbRepository) {
        return new OnePxViewModel(dbRepository);
    }
}
