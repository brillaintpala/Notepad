package com.zui.notes.main.ui.viewmodel;

import com.zui.notes.data.repository.DbRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class SearchViewModel_Factory implements Factory<SearchViewModel> {
    private final Provider<DbRepository> dbRepositoryProvider;

    public SearchViewModel_Factory(Provider<DbRepository> provider) {
        this.dbRepositoryProvider = provider;
    }

    @Override // javax.inject.Provider
    public SearchViewModel get() {
        return newInstance(this.dbRepositoryProvider.get());
    }

    public static SearchViewModel_Factory create(Provider<DbRepository> provider) {
        return new SearchViewModel_Factory(provider);
    }

    public static SearchViewModel newInstance(DbRepository dbRepository) {
        return new SearchViewModel(dbRepository);
    }
}
