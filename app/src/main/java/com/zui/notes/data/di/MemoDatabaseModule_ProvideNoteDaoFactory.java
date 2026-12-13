package com.zui.notes.data.di;

import com.zui.notes.data.source.db.MemoNoteDatabase;
import com.zui.notes.data.source.db.dao.MemoNoteDao;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class MemoDatabaseModule_ProvideNoteDaoFactory implements Factory<MemoNoteDao> {
    private final Provider<MemoNoteDatabase> appDatabaseProvider;
    private final MemoDatabaseModule module;

    public MemoDatabaseModule_ProvideNoteDaoFactory(MemoDatabaseModule module, Provider<MemoNoteDatabase> appDatabaseProvider) {
        this.module = module;
        this.appDatabaseProvider = appDatabaseProvider;
    }

    @Override // javax.inject.Provider
    public MemoNoteDao get() {
        return provideNoteDao(this.module, this.appDatabaseProvider.get());
    }

    public static MemoDatabaseModule_ProvideNoteDaoFactory create(MemoDatabaseModule module, Provider<MemoNoteDatabase> appDatabaseProvider) {
        return new MemoDatabaseModule_ProvideNoteDaoFactory(module, appDatabaseProvider);
    }

    public static MemoNoteDao provideNoteDao(MemoDatabaseModule instance, MemoNoteDatabase appDatabase) {
        return instance.provideNoteDao(appDatabase);
    }
}
