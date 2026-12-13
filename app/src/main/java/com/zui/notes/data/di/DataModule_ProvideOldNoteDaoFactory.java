package com.zui.notes.data.di;

import com.zui.notes.data.source.db.NoteDatabase;
import com.zui.notes.data.source.db.dao.OldNoteDao;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class DataModule_ProvideOldNoteDaoFactory implements Factory<OldNoteDao> {
    private final Provider<NoteDatabase> appDatabaseProvider;

    public DataModule_ProvideOldNoteDaoFactory(Provider<NoteDatabase> appDatabaseProvider) {
        this.appDatabaseProvider = appDatabaseProvider;
    }

    @Override // javax.inject.Provider
    public OldNoteDao get() {
        return provideOldNoteDao(this.appDatabaseProvider.get());
    }

    public static DataModule_ProvideOldNoteDaoFactory create(Provider<NoteDatabase> appDatabaseProvider) {
        return new DataModule_ProvideOldNoteDaoFactory(appDatabaseProvider);
    }

    public static OldNoteDao provideOldNoteDao(NoteDatabase appDatabase) {
        return (OldNoteDao) Preconditions.checkNotNullFromProvides(DataModule.INSTANCE.provideOldNoteDao(appDatabase));
    }
}
