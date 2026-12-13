package com.zui.notes.main.ui.viewmodel;

import com.zui.notes.data.repository.DbRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class ShareViewModel_Factory implements Factory<ShareViewModel> {
    private final Provider<DbRepository> dbRepositoryProvider;

    public ShareViewModel_Factory(Provider<DbRepository> provider) {
        this.dbRepositoryProvider = provider;
    }

    @Override // javax.inject.Provider
    public ShareViewModel get() {
        return newInstance(this.dbRepositoryProvider.get());
    }

    public static ShareViewModel_Factory create(Provider<DbRepository> provider) {
        return new ShareViewModel_Factory(provider);
    }

    public static ShareViewModel newInstance(DbRepository dbRepository) {
        return new ShareViewModel(dbRepository);
    }
}
