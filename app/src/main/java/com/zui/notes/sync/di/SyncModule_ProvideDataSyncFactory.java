package com.zui.notes.sync.di;

import android.content.Context;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.sync.cloud.IDataSync;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class SyncModule_ProvideDataSyncFactory implements Factory<IDataSync> {
    private final Provider<Context> contextProvider;
    private final Provider<DbRepository> dbRepositoryProvider;

    public SyncModule_ProvideDataSyncFactory(Provider<Context> provider, Provider<DbRepository> provider2) {
        this.contextProvider = provider;
        this.dbRepositoryProvider = provider2;
    }

    @Override // javax.inject.Provider
    public IDataSync get() {
        return provideDataSync(this.contextProvider.get(), this.dbRepositoryProvider.get());
    }

    public static SyncModule_ProvideDataSyncFactory create(Provider<Context> provider, Provider<DbRepository> provider2) {
        return new SyncModule_ProvideDataSyncFactory(provider, provider2);
    }

    public static IDataSync provideDataSync(Context context, DbRepository dbRepository) {
        return (IDataSync) Preconditions.checkNotNullFromProvides(SyncModule.INSTANCE.provideDataSync(context, dbRepository));
    }
}
