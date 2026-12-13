package com.zui.notes.data.repository;

import com.zui.notes.data.source.db.dao.NoteDao;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class DbRepositoryImpl_Factory implements Factory<DbRepositoryImpl> {
    private final Provider<NoteDao> daoProvider;

    public DbRepositoryImpl_Factory(Provider<NoteDao> daoProvider) {
        this.daoProvider = daoProvider;
    }

    @Override // javax.inject.Provider
    public DbRepositoryImpl get() {
        return newInstance(this.daoProvider.get());
    }

    public static DbRepositoryImpl_Factory create(Provider<NoteDao> daoProvider) {
        return new DbRepositoryImpl_Factory(daoProvider);
    }

    public static DbRepositoryImpl newInstance(NoteDao dao) {
        return new DbRepositoryImpl(dao);
    }
}
