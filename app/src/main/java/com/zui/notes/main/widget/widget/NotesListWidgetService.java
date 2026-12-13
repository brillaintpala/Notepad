package com.zui.notes.main.widget.widget;

import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViewsService;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.utils.Logger;
import dagger.hilt.android.AndroidEntryPoint;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotesListWidgetService.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\r"}, d2 = {"Lcom/zui/notes/main/widget/widget/NotesListWidgetService;", "Landroid/widget/RemoteViewsService;", "()V", "dbRepository", "Lcom/zui/notes/data/repository/DbRepository;", "getDbRepository", "()Lcom/zui/notes/data/repository/DbRepository;", "setDbRepository", "(Lcom/zui/notes/data/repository/DbRepository;)V", "onGetViewFactory", "Landroid/widget/RemoteViewsService$RemoteViewsFactory;", "intent", "Landroid/content/Intent;", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@AndroidEntryPoint
public final class NotesListWidgetService extends Hilt_NotesListWidgetService {

    @Inject
    public DbRepository dbRepository;

    public final DbRepository getDbRepository() {
        DbRepository dbRepository = this.dbRepository;
        if (dbRepository != null) {
            return dbRepository;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dbRepository");
        return null;
    }

    public final void setDbRepository(DbRepository dbRepository) {
        Intrinsics.checkNotNullParameter(dbRepository, "<set-?>");
        this.dbRepository = dbRepository;
    }

    @Override // android.widget.RemoteViewsService
    public RemoteViewsService.RemoteViewsFactory onGetViewFactory(Intent intent) {
        Logger.d("NotesListWidgetService onBind");
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "this.applicationContext");
        return new NotesListRemoteViewsFactory(applicationContext, intent, getDbRepository());
    }
}
