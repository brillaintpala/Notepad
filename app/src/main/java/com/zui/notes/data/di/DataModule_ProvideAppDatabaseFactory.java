package com.zui.notes.data.di;

import android.content.Context;
import com.zui.notes.data.source.db.NoteDatabase;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class DataModule_ProvideAppDatabaseFactory implements Factory<NoteDatabase> {
    private final Provider<Context> contextProvider;

    public DataModule_ProvideAppDatabaseFactory(Provider<Context> contextProvider) {
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider
    public NoteDatabase get() {
        return provideAppDatabase(this.contextProvider.get());
    }

    public static DataModule_ProvideAppDatabaseFactory create(Provider<Context> contextProvider) {
        return new DataModule_ProvideAppDatabaseFactory(contextProvider);
    }

    public static NoteDatabase provideAppDatabase(Context context) {
        return (NoteDatabase) Preconditions.checkNotNullFromProvides(DataModule.INSTANCE.provideAppDatabase(context));
    }
}
