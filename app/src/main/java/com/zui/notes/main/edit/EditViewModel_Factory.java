package com.zui.notes.main.edit;

import com.zui.notes.data.repository.DbRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class EditViewModel_Factory implements Factory<EditViewModel> {
    private final Provider<DbRepository> dbRepositoryProvider;

    public EditViewModel_Factory(Provider<DbRepository> provider) {
        this.dbRepositoryProvider = provider;
    }

    @Override // javax.inject.Provider
    public EditViewModel get() {
        return newInstance(this.dbRepositoryProvider.get());
    }

    public static EditViewModel_Factory create(Provider<DbRepository> provider) {
        return new EditViewModel_Factory(provider);
    }

    public static EditViewModel newInstance(DbRepository dbRepository) {
        return new EditViewModel(dbRepository);
    }
}
