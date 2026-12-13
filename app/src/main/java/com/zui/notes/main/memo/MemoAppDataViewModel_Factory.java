package com.zui.notes.main.memo;

import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.data.repository.MemoDbRepository;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class MemoAppDataViewModel_Factory implements Factory<MemoAppDataViewModel> {
    private final Provider<MemoDbRepository> memoNoRepositoryProvider;
    private final Provider<DbRepository> noteRepositoryProvider;

    public MemoAppDataViewModel_Factory(Provider<MemoDbRepository> provider, Provider<DbRepository> provider2) {
        this.memoNoRepositoryProvider = provider;
        this.noteRepositoryProvider = provider2;
    }

    @Override // javax.inject.Provider
    public MemoAppDataViewModel get() {
        return newInstance(this.memoNoRepositoryProvider.get(), this.noteRepositoryProvider.get());
    }

    public static MemoAppDataViewModel_Factory create(Provider<MemoDbRepository> provider, Provider<DbRepository> provider2) {
        return new MemoAppDataViewModel_Factory(provider, provider2);
    }

    public static MemoAppDataViewModel newInstance(MemoDbRepository memoDbRepository, DbRepository dbRepository) {
        return new MemoAppDataViewModel(memoDbRepository, dbRepository);
    }
}
