package com.zui.notes.data.repository;

import com.zui.notes.data.source.db.dao.MemoNoteDao;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class MemoDbRepositoryImpl_Factory implements Factory<MemoDbRepositoryImpl> {
    private final Provider<MemoNoteDao> daoProvider;

    public MemoDbRepositoryImpl_Factory(Provider<MemoNoteDao> daoProvider) {
        this.daoProvider = daoProvider;
    }

    @Override // javax.inject.Provider
    public MemoDbRepositoryImpl get() {
        return newInstance(this.daoProvider.get());
    }

    public static MemoDbRepositoryImpl_Factory create(Provider<MemoNoteDao> daoProvider) {
        return new MemoDbRepositoryImpl_Factory(daoProvider);
    }

    public static MemoDbRepositoryImpl newInstance(MemoNoteDao dao) {
        return new MemoDbRepositoryImpl(dao);
    }
}
