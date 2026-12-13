package com.zui.notes.data.di;

import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.data.source.db.dao.NoteDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class DataModule_ProvideDbRepositoryFactory implements Factory<DbRepository> {
    private final Provider<NoteDao> daoProvider;

    public DataModule_ProvideDbRepositoryFactory(Provider<NoteDao> daoProvider) {
        this.daoProvider = daoProvider;
    }

    @Override // javax.inject.Provider
    public DbRepository get() {
        return provideDbRepository(this.daoProvider.get());
    }

    public static DataModule_ProvideDbRepositoryFactory create(Provider<NoteDao> daoProvider) {
        return new DataModule_ProvideDbRepositoryFactory(daoProvider);
    }

    public static DbRepository provideDbRepository(NoteDao dao) {
        return (DbRepository) Preconditions.checkNotNullFromProvides(DataModule.INSTANCE.provideDbRepository(dao));
    }
}
