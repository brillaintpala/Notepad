package com.zui.notes.data.source.db;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.zui.notes.data.source.db.dao.MemoNoteDao;
import com.zui.notes.data.utils.MemoMigrateHelper;
import com.zui.notes.utils.Logger;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MemoNoteDatabase.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&¨\u0006\u0006"}, d2 = {"Lcom/zui/notes/data/source/db/MemoNoteDatabase;", "Landroidx/room/RoomDatabase;", "()V", "memoNoteDao", "Lcom/zui/notes/data/source/db/dao/MemoNoteDao;", "Companion", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class MemoNoteDatabase extends RoomDatabase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String databaseName = "/styluspen/databases/note_database";
    private static volatile MemoNoteDatabase instance;

    public abstract MemoNoteDao memoNoteDao();

    /* JADX INFO: compiled from: MemoNoteDatabase.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/zui/notes/data/source/db/MemoNoteDatabase$Companion;", "", "()V", "databaseName", "", "instance", "Lcom/zui/notes/data/source/db/MemoNoteDatabase;", "buildDatabase", "context", "Landroid/content/Context;", "getInstance", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final MemoNoteDatabase getInstance(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            MemoNoteDatabase memoNoteDatabase = MemoNoteDatabase.instance;
            if (memoNoteDatabase == null) {
                synchronized (this) {
                    memoNoteDatabase = MemoNoteDatabase.instance;
                    if (memoNoteDatabase == null) {
                        MemoNoteDatabase memoNoteDatabaseBuildDatabase = MemoNoteDatabase.INSTANCE.buildDatabase(context);
                        Companion companion = MemoNoteDatabase.INSTANCE;
                        MemoNoteDatabase.instance = memoNoteDatabaseBuildDatabase;
                        memoNoteDatabase = memoNoteDatabaseBuildDatabase;
                    }
                }
            }
            return memoNoteDatabase;
        }

        private final MemoNoteDatabase buildDatabase(Context context) {
            String str = context.getDataDir() + MemoNoteDatabase.databaseName;
            if (!new File(str).exists()) {
                Logger.d("Memo 的数据库文件不存在");
                return null;
            }
            Logger.d("存在Memo数据文件，需要走数据导入流程");
            return (MemoNoteDatabase) Room.databaseBuilder(context, MemoNoteDatabase.class, str).addMigrations(MemoMigrateHelper.MIGRATION_1_2, MemoMigrateHelper.MIGRATION_2_3, MemoMigrateHelper.MIGRATION_3_4, MemoMigrateHelper.MIGRATION_4_5, MemoMigrateHelper.MIGRATION_5_6, MemoMigrateHelper.MIGRATION_6_7, MemoMigrateHelper.MIGRATION_2_1, MemoMigrateHelper.MIGRATION_3_2, MemoMigrateHelper.MIGRATION_4_3, MemoMigrateHelper.MIGRATION_5_4, MemoMigrateHelper.MIGRATION_6_5, MemoMigrateHelper.MIGRATION_7_6, MemoMigrateHelper.MIGRATION_7_8, MemoMigrateHelper.MIGRATION_8_7).build();
        }
    }
}
