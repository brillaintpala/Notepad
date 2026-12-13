package com.zui.notes.sync.di;

import android.content.Context;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.sync.account.IAccount;
import com.zui.notes.sync.account.LenovoIdAccount;
import com.zui.notes.sync.backup.CloudServiceImpl;
import com.zui.notes.sync.backup.ICloudService;
import com.zui.notes.sync.cloud.DataSyncImpl;
import com.zui.notes.sync.cloud.IDataSync;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.android.qualifiers.ApplicationContext;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SyncModule.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u001a\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\r"}, d2 = {"Lcom/zui/notes/sync/di/SyncModule;", "", "()V", "provideAccount", "Lcom/zui/notes/sync/account/IAccount;", "dbRepository", "Lcom/zui/notes/data/repository/DbRepository;", "provideCloudService", "Lcom/zui/notes/sync/backup/ICloudService;", "provideDataSync", "Lcom/zui/notes/sync/cloud/IDataSync;", "context", "Landroid/content/Context;", "lib_sync_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Module
public final class SyncModule {
    public static final SyncModule INSTANCE = new SyncModule();

    private SyncModule() {
    }

    @Provides
    @Singleton
    public final IAccount provideAccount(DbRepository dbRepository) {
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        return LenovoIdAccount.INSTANCE.instance(dbRepository);
    }

    @Provides
    @Singleton
    public final IDataSync provideDataSync(@ApplicationContext Context context, DbRepository dbRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        return DataSyncImpl.INSTANCE.instance(context, dbRepository);
    }

    @Provides
    @Singleton
    public final ICloudService provideCloudService(DbRepository dbRepository) {
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        return CloudServiceImpl.INSTANCE.instance(dbRepository);
    }
}
