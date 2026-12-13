package com.zui.notes.data.source.db;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.zui.notes.data.source.db.dao.NoteDao;
import com.zui.notes.data.source.db.dao.OldNoteDao;
import com.zui.notes.data.utils.MigrateHelper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoteDatabase.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&¨\u0006\b"}, d2 = {"Lcom/zui/notes/data/source/db/NoteDatabase;", "Landroidx/room/RoomDatabase;", "()V", "noteDao", "Lcom/zui/notes/data/source/db/dao/NoteDao;", "oldNoteDao", "Lcom/zui/notes/data/source/db/dao/OldNoteDao;", "Companion", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class NoteDatabase extends RoomDatabase {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile NoteDatabase instance;

    public abstract NoteDao noteDao();

    public abstract OldNoteDao oldNoteDao();

    /* JADX INFO: compiled from: NoteDatabase.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/zui/notes/data/source/db/NoteDatabase$Companion;", "", "()V", "instance", "Lcom/zui/notes/data/source/db/NoteDatabase;", "buildDatabase", "context", "Landroid/content/Context;", "close", "", "getInstance", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final NoteDatabase getInstance(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            NoteDatabase noteDatabase = NoteDatabase.instance;
            if (noteDatabase == null) {
                synchronized (this) {
                    noteDatabase = NoteDatabase.instance;
                    if (noteDatabase == null) {
                        NoteDatabase noteDatabaseBuildDatabase = NoteDatabase.INSTANCE.buildDatabase(context);
                        Companion companion = NoteDatabase.INSTANCE;
                        NoteDatabase.instance = noteDatabaseBuildDatabase;
                        noteDatabase = noteDatabaseBuildDatabase;
                    }
                }
            }
            return noteDatabase;
        }

        private final NoteDatabase buildDatabase(Context context) {
            RoomDatabase roomDatabaseBuild = Room.databaseBuilder(context, NoteDatabase.class, NoteDatabaseKt.DB_NAME).allowMainThreadQueries().addMigrations(new MigrateHelper(context).getMigration1To10(), new MigrateHelper(context).getMigration2To10(), new MigrateHelper(context).getMigration3To10(), new MigrateHelper(context).getMigration4To10(), new MigrateHelper(context).getMigration5To10(), new MigrateHelper(context).getMigration6To7(), new MigrateHelper(context).getMigration7To8(), new MigrateHelper(context).getMigration8To9(), new MigrateHelper(context).getMigration9To10(), new MigrateHelper(context).getMigration10To11()).fallbackToDestructiveMigration().build();
            Intrinsics.checkNotNullExpressionValue(roomDatabaseBuild, "databaseBuilder(context,…                 .build()");
            return (NoteDatabase) roomDatabaseBuild;
        }

        public final void close(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            getInstance(context).close();
        }
    }
}
