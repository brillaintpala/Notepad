package com.zui.notes.data.utils;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.zui.notes.data.service.NotesService;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MigrateHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020!H\u0002R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0011\u0010\u000b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0011\u0010\r\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\bR\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\bR\u0011\u0010\u0011\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\bR\u0011\u0010\u0013\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\bR\u0011\u0010\u0015\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\bR\u0011\u0010\u0017\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\bR\u0011\u0010\u0019\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\b¨\u0006\""}, d2 = {"Lcom/zui/notes/data/utils/MigrateHelper;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "migration10To11", "Landroidx/room/migration/Migration;", "getMigration10To11", "()Landroidx/room/migration/Migration;", "migration1To10", "getMigration1To10", "migration2To10", "getMigration2To10", "migration3To10", "getMigration3To10", "migration4To10", "getMigration4To10", "migration5To10", "getMigration5To10", "migration6To7", "getMigration6To7", "migration7To8", "getMigration7To8", "migration8To9", "getMigration8To9", "migration9To10", "getMigration9To10", "startService", "", "action", "", "to10AddColumn", "database", "Landroidx/sqlite/db/SupportSQLiteDatabase;", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MigrateHelper {
    private final Migration migration10To11;
    private final Migration migration1To10;
    private final Migration migration2To10;
    private final Migration migration3To10;
    private final Migration migration4To10;
    private final Migration migration5To10;
    private final Migration migration6To7;
    private final Migration migration7To8;
    private final Migration migration8To9;
    private final Migration migration9To10;

    public MigrateHelper(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.migration1To10 = new Migration() { // from class: com.zui.notes.data.utils.MigrateHelper$migration1To10$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1, 10);
            }

            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                Log.e("MigrateHelper", "upgrade old version: 1 new version: 10");
                database.execSQL("CREATE TABLE IF NOT EXISTS `notes_v2` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `uuid` TEXT NOT NULL DEFAULT '', `title` TEXT NOT NULL DEFAULT '', `summary` TEXT NOT NULL DEFAULT '', `plain` TEXT NOT NULL DEFAULT '', `first_img` TEXT NOT NULL DEFAULT '', `data` TEXT NOT NULL DEFAULT '', `ink_folder` TEXT NOT NULL DEFAULT '', `ink_files` TEXT NOT NULL DEFAULT '', `img_folder` TEXT NOT NULL DEFAULT '', `img_files` TEXT NOT NULL DEFAULT '', `voice_folder` TEXT NOT NULL DEFAULT '', `voice_files` TEXT NOT NULL DEFAULT '', `created_time` INTEGER NOT NULL DEFAULT 0, `modified_time` INTEGER NOT NULL DEFAULT 0, `alerted_time` INTEGER NOT NULL DEFAULT 0, `pen_size` INTEGER NOT NULL DEFAULT 0, `auto_shape_pen_size` INTEGER NOT NULL DEFAULT 0, `water_pen_size` INTEGER NOT NULL DEFAULT 0, `pen_type` INTEGER NOT NULL DEFAULT 0, `pen_color` INTEGER NOT NULL DEFAULT 0, `water_pen_color` INTEGER NOT NULL DEFAULT 0, `auto_shape_color` INTEGER NOT NULL DEFAULT 0, `rubber_type` INTEGER NOT NULL DEFAULT 0, `rubber_size` INTEGER NOT NULL DEFAULT 0, `is_dark` INTEGER NOT NULL DEFAULT false, `folder_id` INTEGER NOT NULL DEFAULT 0, `is_upload` INTEGER NOT NULL DEFAULT 0, `ai_notes_id` TEXT NOT NULL DEFAULT '', `ai_notes_time` INTEGER NOT NULL DEFAULT -1, `ai_notes_type` INTEGER NOT NULL DEFAULT -1, `ai_notes_status` INTEGER NOT NULL DEFAULT -1, `ai_notes_image` TEXT NOT NULL DEFAULT '', `is_memo_source` INTEGER NOT NULL DEFAULT 0)");
                database.execSQL("CREATE TABLE IF NOT EXISTS tem_notes AS SELECT * from notes");
                database.execSQL("DROP TABLE IF EXISTS notes");
                database.execSQL("CREATE TABLE IF NOT EXISTS notes (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT, `body` TEXT, `createdTime` INTEGER, `modifiedTime` INTEGER, `isUpload` INTEGER, `firstPicPath` TEXT)");
                database.execSQL("INSERT INTO  notes (`_id`, `title` , `body` , `createdTime` , `modifiedTime` , `isUpload` , `firstPicPath` ) SELECT `_id`, `title` , `body` , `createdTime` , `modifiedTime` , `isUpload` , `firstPicPath` FROM tem_notes");
                this.this$0.startService(context, 4);
            }
        };
        this.migration2To10 = new Migration() { // from class: com.zui.notes.data.utils.MigrateHelper$migration2To10$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2, 10);
            }

            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                Log.e("MigrateHelper", "upgrade old version: 2 new version: 10");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN img_files  TEXT NOT NULL DEFAULT ''");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN voice_files  TEXT NOT NULL DEFAULT ''");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN voice_folder  TEXT NOT NULL DEFAULT ''");
                this.this$0.to10AddColumn(database);
                this.this$0.startService(context, 5);
            }
        };
        this.migration3To10 = new Migration() { // from class: com.zui.notes.data.utils.MigrateHelper$migration3To10$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3, 10);
            }

            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                Log.e("MigrateHelper", "upgrade old version: 2 new version: 10");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN img_files  TEXT NOT NULL DEFAULT ''");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN voice_files  TEXT NOT NULL DEFAULT ''");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN voice_folder  TEXT NOT NULL DEFAULT ''");
                this.this$0.to10AddColumn(database);
                this.this$0.startService(context, 5);
            }
        };
        this.migration4To10 = new Migration() { // from class: com.zui.notes.data.utils.MigrateHelper$migration4To10$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4, 10);
            }

            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                Log.e("MigrateHelper", "upgrade old version: 4 new version: 10");
                this.this$0.to10AddColumn(database);
                this.this$0.startService(context, 6);
            }
        };
        this.migration5To10 = new Migration() { // from class: com.zui.notes.data.utils.MigrateHelper$migration5To10$1
            {
                super(5, 10);
            }

            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                Log.e("MigrateHelper", "upgrade old version: 5 new version: 10");
                this.this$0.to10AddColumn(database);
            }
        };
        this.migration6To7 = new Migration() { // from class: com.zui.notes.data.utils.MigrateHelper$migration6To7$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN water_pen_color INTEGER NOT NULL DEFAULT 0");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN water_pen_size INTEGER NOT NULL DEFAULT 0");
            }
        };
        this.migration7To8 = new Migration() { // from class: com.zui.notes.data.utils.MigrateHelper$migration7To8$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN auto_shape_pen_size INTEGER NOT NULL DEFAULT 0");
            }
        };
        this.migration8To9 = new Migration() { // from class: com.zui.notes.data.utils.MigrateHelper$migration8To9$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN auto_shape_color INTEGER NOT NULL DEFAULT 0");
            }
        };
        this.migration9To10 = new Migration() { // from class: com.zui.notes.data.utils.MigrateHelper$migration9To10$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN is_memo_source INTEGER NOT NULL DEFAULT 0");
            }
        };
        this.migration10To11 = new Migration() { // from class: com.zui.notes.data.utils.MigrateHelper$migration10To11$1
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase database) {
                Intrinsics.checkNotNullParameter(database, "database");
                Log.e("MigrateHelper", "upgrade old version: 10 new version: 11");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN note_type INTEGER NOT NULL DEFAULT 0");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN graffiti_mode INTEGER NOT NULL DEFAULT 0");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN note_int_1 INTEGER NOT NULL DEFAULT 0");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN note_int_2 INTEGER NOT NULL DEFAULT 0");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN note_int_3 INTEGER NOT NULL DEFAULT 0");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN note_int_4 INTEGER NOT NULL DEFAULT 0");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN note_int_5 INTEGER NOT NULL DEFAULT 0");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN note_string_1  TEXT NOT NULL DEFAULT ''");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN note_string_2  TEXT NOT NULL DEFAULT ''");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN note_string_3  TEXT NOT NULL DEFAULT ''");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN note_string_4  TEXT NOT NULL DEFAULT ''");
                database.execSQL("ALTER TABLE notes_v2 ADD COLUMN note_string_5  TEXT NOT NULL DEFAULT ''");
            }
        };
    }

    public final Migration getMigration1To10() {
        return this.migration1To10;
    }

    public final Migration getMigration2To10() {
        return this.migration2To10;
    }

    public final Migration getMigration3To10() {
        return this.migration3To10;
    }

    public final Migration getMigration4To10() {
        return this.migration4To10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startService(Context context, int action) {
        Intent intent = new Intent(context, (Class<?>) NotesService.class);
        intent.putExtra(NotesService.ACTION_NAME, action);
        if (Build.VERSION.SDK_INT >= 26) {
            context.startForegroundService(intent);
        } else {
            context.startService(intent);
        }
    }

    public final Migration getMigration5To10() {
        return this.migration5To10;
    }

    public final Migration getMigration6To7() {
        return this.migration6To7;
    }

    public final Migration getMigration7To8() {
        return this.migration7To8;
    }

    public final Migration getMigration8To9() {
        return this.migration8To9;
    }

    public final Migration getMigration9To10() {
        return this.migration9To10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void to10AddColumn(SupportSQLiteDatabase database) {
        database.execSQL("CREATE TABLE IF NOT EXISTS `note_v2_temp` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `uuid` TEXT NOT NULL DEFAULT '', `title` TEXT NOT NULL DEFAULT '', `summary` TEXT NOT NULL DEFAULT '', `plain` TEXT NOT NULL DEFAULT '', `first_img` TEXT NOT NULL DEFAULT '', `data` TEXT NOT NULL DEFAULT '', `ink_folder` TEXT NOT NULL DEFAULT '', `ink_files` TEXT NOT NULL DEFAULT '', `img_folder` TEXT NOT NULL DEFAULT '', `img_files` TEXT NOT NULL DEFAULT '', `voice_folder` TEXT NOT NULL DEFAULT '', `voice_files` TEXT NOT NULL DEFAULT '', `created_time` INTEGER NOT NULL DEFAULT 0, `modified_time` INTEGER NOT NULL DEFAULT 0, `alerted_time` INTEGER NOT NULL DEFAULT 0, `pen_size` INTEGER NOT NULL DEFAULT 0, `auto_shape_pen_size` INTEGER NOT NULL DEFAULT 0, `water_pen_size` INTEGER NOT NULL DEFAULT 0, `pen_type` INTEGER NOT NULL DEFAULT 0, `pen_color` INTEGER NOT NULL DEFAULT 0, `water_pen_color` INTEGER NOT NULL DEFAULT 0, `auto_shape_color` INTEGER NOT NULL DEFAULT 0, `rubber_type` INTEGER NOT NULL DEFAULT 0, `rubber_size` INTEGER NOT NULL DEFAULT 0, `is_dark` INTEGER NOT NULL DEFAULT false, `folder_id` INTEGER NOT NULL DEFAULT 0, `is_upload` INTEGER NOT NULL DEFAULT 0, `ai_notes_id` TEXT NOT NULL DEFAULT '', `ai_notes_time` INTEGER NOT NULL DEFAULT -1, `ai_notes_type` INTEGER NOT NULL DEFAULT -1, `ai_notes_status` INTEGER NOT NULL DEFAULT -1, `ai_notes_image` TEXT NOT NULL DEFAULT '', `is_memo_source` INTEGER NOT NULL DEFAULT 0)");
        try {
            database.execSQL(" INSERT INTO `note_v2_temp` (_id,uuid,title,summary,plain,first_img,data,voice_folder,voice_files,created_time,modified_time,alerted_time,folder_id,is_upload) SELECT _id,uuid,title,summary,plain,first_img,data,voice_folder,voice_files,created_time,modified_time,alerted_time,folder_id,is_upload  FROM `notes_v2` ");
        } catch (Exception e) {
            e.printStackTrace();
            Log.e("MigrateHelper", "The table was damaged before the upgrade");
        }
        database.execSQL(" ALTER  TABLE `notes_v2`  RENAME to `note_v2_backup` ");
        database.execSQL(" ALTER  TABLE `note_v2_temp`  RENAME to `notes_v2` ");
        database.execSQL("drop table if exists notes");
        database.execSQL("CREATE TABLE IF NOT EXISTS notes (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT, `body` TEXT, `createdTime` INTEGER, `modifiedTime` INTEGER, `isUpload` INTEGER, `firstPicPath` TEXT)");
    }

    public final Migration getMigration10To11() {
        return this.migration10To11;
    }
}
