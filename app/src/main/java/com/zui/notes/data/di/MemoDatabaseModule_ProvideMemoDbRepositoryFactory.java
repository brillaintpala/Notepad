package com.zui.notes.data.di;

import com.zui.notes.data.repository.MemoDbRepository;
import com.zui.notes.data.source.db.dao.MemoNoteDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class MemoDatabaseModule_ProvideMemoDbRepositoryFactory implements Factory<MemoDbRepository> {
    private final Provider<MemoNoteDao> daoProvider;
    private final MemoDatabaseModule module;

    public MemoDatabaseModule_ProvideMemoDbRepositoryFactory(MemoDatabaseModule module, Provider<MemoNoteDao> daoProvider) {
        this.module = module;
        this.daoProvider = daoProvider;
    }

    @Override // javax.inject.Provider
    public MemoDbRepository get() {
        return provideMemoDbRepository(this.module, this.daoProvider.get());
    }

    public static MemoDatabaseModule_ProvideMemoDbRepositoryFactory create(MemoDatabaseModule module, Provider<MemoNoteDao> daoProvider) {
        return new MemoDatabaseModule_ProvideMemoDbRepositoryFactory(module, daoProvider);
    }

    public static MemoDbRepository provideMemoDbRepository(MemoDatabaseModule instance, MemoNoteDao dao) {
        return (MemoDbRepository) Preconditions.checkNotNullFromProvides(instance.provideMemoDbRepository(dao));
    }
}
