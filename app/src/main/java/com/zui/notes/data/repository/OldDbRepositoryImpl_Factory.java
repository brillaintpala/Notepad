package com.zui.notes.data.repository;

import com.zui.notes.data.source.db.dao.OldNoteDao;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class OldDbRepositoryImpl_Factory implements Factory<OldDbRepositoryImpl> {
    private final Provider<OldNoteDao> daoProvider;

    public OldDbRepositoryImpl_Factory(Provider<OldNoteDao> daoProvider) {
        this.daoProvider = daoProvider;
    }

    @Override // javax.inject.Provider
    public OldDbRepositoryImpl get() {
        return newInstance(this.daoProvider.get());
    }

    public static OldDbRepositoryImpl_Factory create(Provider<OldNoteDao> daoProvider) {
        return new OldDbRepositoryImpl_Factory(daoProvider);
    }

    public static OldDbRepositoryImpl newInstance(OldNoteDao dao) {
        return new OldDbRepositoryImpl(dao);
    }
}
