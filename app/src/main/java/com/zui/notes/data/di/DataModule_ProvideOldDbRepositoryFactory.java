package com.zui.notes.data.di;

import com.zui.notes.data.repository.OldDbRepository;
import com.zui.notes.data.source.db.dao.OldNoteDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class DataModule_ProvideOldDbRepositoryFactory implements Factory<OldDbRepository> {
    private final Provider<OldNoteDao> daoProvider;

    public DataModule_ProvideOldDbRepositoryFactory(Provider<OldNoteDao> daoProvider) {
        this.daoProvider = daoProvider;
    }

    @Override // javax.inject.Provider
    public OldDbRepository get() {
        return provideOldDbRepository(this.daoProvider.get());
    }

    public static DataModule_ProvideOldDbRepositoryFactory create(Provider<OldNoteDao> daoProvider) {
        return new DataModule_ProvideOldDbRepositoryFactory(daoProvider);
    }

    public static OldDbRepository provideOldDbRepository(OldNoteDao dao) {
        return (OldDbRepository) Preconditions.checkNotNullFromProvides(DataModule.INSTANCE.provideOldDbRepository(dao));
    }
}
