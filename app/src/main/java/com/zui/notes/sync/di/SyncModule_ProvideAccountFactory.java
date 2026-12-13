package com.zui.notes.sync.di;

import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.sync.account.IAccount;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SyncModule_ProvideAccountFactory implements Factory<IAccount> {
    private final Provider<DbRepository> dbRepositoryProvider;

    public SyncModule_ProvideAccountFactory(Provider<DbRepository> provider) {
        this.dbRepositoryProvider = provider;
    }

    @Override // javax.inject.Provider
    public IAccount get() {
        return provideAccount(this.dbRepositoryProvider.get());
    }

    public static SyncModule_ProvideAccountFactory create(Provider<DbRepository> provider) {
        return new SyncModule_ProvideAccountFactory(provider);
    }

    public static IAccount provideAccount(DbRepository dbRepository) {
        return (IAccount) Preconditions.checkNotNullFromProvides(SyncModule.INSTANCE.provideAccount(dbRepository));
    }
}
