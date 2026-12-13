package com.zui.notes.data.di;

import com.zui.notes.data.source.db.NoteDatabase;
import com.zui.notes.data.source.db.dao.NoteDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class DataModule_ProvideNoteDaoFactory implements Factory<NoteDao> {
    private final Provider<NoteDatabase> appDatabaseProvider;

    public DataModule_ProvideNoteDaoFactory(Provider<NoteDatabase> appDatabaseProvider) {
        this.appDatabaseProvider = appDatabaseProvider;
    }

    @Override // javax.inject.Provider
    public NoteDao get() {
        return provideNoteDao(this.appDatabaseProvider.get());
    }

    public static DataModule_ProvideNoteDaoFactory create(Provider<NoteDatabase> appDatabaseProvider) {
        return new DataModule_ProvideNoteDaoFactory(appDatabaseProvider);
    }

    public static NoteDao provideNoteDao(NoteDatabase appDatabase) {
        return (NoteDao) Preconditions.checkNotNullFromProvides(DataModule.INSTANCE.provideNoteDao(appDatabase));
    }
}
