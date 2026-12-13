package com.zui.notes.data.di;

import android.content.Context;
import com.zui.notes.data.source.db.MemoNoteDatabase;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class MemoDatabaseModule_ProvideAppDatabaseFactory implements Factory<MemoNoteDatabase> {
    private final Provider<Context> contextProvider;
    private final MemoDatabaseModule module;

    public MemoDatabaseModule_ProvideAppDatabaseFactory(MemoDatabaseModule module, Provider<Context> contextProvider) {
        this.module = module;
        this.contextProvider = contextProvider;
    }

    @Override // javax.inject.Provider
    public MemoNoteDatabase get() {
        return provideAppDatabase(this.module, this.contextProvider.get());
    }

    public static MemoDatabaseModule_ProvideAppDatabaseFactory create(MemoDatabaseModule module, Provider<Context> contextProvider) {
        return new MemoDatabaseModule_ProvideAppDatabaseFactory(module, contextProvider);
    }

    public static MemoNoteDatabase provideAppDatabase(MemoDatabaseModule instance, Context context) {
        return instance.provideAppDatabase(context);
    }
}
