package com.zui.notes.data.di;

import android.content.Context;
import com.zui.notes.data.repository.MemoDbRepository;
import com.zui.notes.data.repository.MemoDbRepositoryImpl;
import com.zui.notes.data.source.db.MemoNoteDatabase;
import com.zui.notes.data.source.db.dao.MemoNoteDao;
import dagger.Module;
import dagger.Provides;
import dagger.hilt.android.qualifiers.ApplicationContext;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemoDatabaseModule.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u0007J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0007J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0007¨\u0006\r"}, d2 = {"Lcom/zui/notes/data/di/MemoDatabaseModule;", "", "()V", "provideAppDatabase", "Lcom/zui/notes/data/source/db/MemoNoteDatabase;", "context", "Landroid/content/Context;", "provideMemoDbRepository", "Lcom/zui/notes/data/repository/MemoDbRepository;", "dao", "Lcom/zui/notes/data/source/db/dao/MemoNoteDao;", "provideNoteDao", "appDatabase", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Module
public final class MemoDatabaseModule {
    @Provides
    @Singleton
    public final MemoNoteDatabase provideAppDatabase(@ApplicationContext Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return MemoNoteDatabase.INSTANCE.getInstance(context);
    }

    @Provides
    public final MemoNoteDao provideNoteDao(MemoNoteDatabase appDatabase) {
        if (appDatabase != null) {
            return appDatabase.memoNoteDao();
        }
        return null;
    }

    @Provides
    @Singleton
    public final MemoDbRepository provideMemoDbRepository(MemoNoteDao dao) {
        return new MemoDbRepositoryImpl(dao);
    }
}
