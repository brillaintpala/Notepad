package com.zui.notes.data.source.db;

import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import com.ted.android.data.BubbleEntity;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.entity.OldNote;
import com.zui.notes.data.source.db.dao.NoteDao;
import com.zui.notes.data.source.db.dao.NoteDao_Impl;
import com.zui.notes.data.source.db.dao.OldNoteDao;
import com.zui.notes.data.source.db.dao.OldNoteDao_Impl;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class NoteDatabase_Impl extends NoteDatabase {
    private volatile NoteDao _noteDao;
    private volatile OldNoteDao _oldNoteDao;

    @Override // androidx.room.RoomDatabase
    protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration configuration) {
        return configuration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(configuration.context).name(configuration.name).callback(new RoomOpenHelper(configuration, new RoomOpenHelper.Delegate(11) { // from class: com.zui.notes.data.source.db.NoteDatabase_Impl.1
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPostMigrate(SupportSQLiteDatabase _db) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void createAllTables(SupportSQLiteDatabase _db) {
                _db.execSQL("CREATE TABLE IF NOT EXISTS `notes_v2` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT, `uuid` TEXT NOT NULL DEFAULT '', `title` TEXT NOT NULL DEFAULT '', `summary` TEXT NOT NULL DEFAULT '', `plain` TEXT NOT NULL DEFAULT '', `first_img` TEXT NOT NULL DEFAULT '', `data` TEXT NOT NULL DEFAULT '', `ink_folder` TEXT NOT NULL DEFAULT '', `ink_files` TEXT NOT NULL DEFAULT '', `img_folder` TEXT NOT NULL DEFAULT '', `img_files` TEXT NOT NULL DEFAULT '', `voice_folder` TEXT NOT NULL DEFAULT '', `voice_files` TEXT NOT NULL DEFAULT '', `created_time` INTEGER NOT NULL DEFAULT 0, `modified_time` INTEGER NOT NULL DEFAULT 0, `alerted_time` INTEGER NOT NULL DEFAULT 0, `pen_size` INTEGER NOT NULL DEFAULT 0, `auto_shape_pen_size` INTEGER NOT NULL DEFAULT 0, `water_pen_size` INTEGER NOT NULL DEFAULT 0, `pen_type` INTEGER NOT NULL DEFAULT 0, `pen_color` INTEGER NOT NULL DEFAULT 0, `water_pen_color` INTEGER NOT NULL DEFAULT 0, `auto_shape_color` INTEGER NOT NULL DEFAULT 0, `rubber_type` INTEGER NOT NULL DEFAULT 0, `rubber_size` INTEGER NOT NULL DEFAULT 0, `is_dark` INTEGER NOT NULL DEFAULT false, `folder_id` INTEGER NOT NULL DEFAULT 0, `is_upload` INTEGER NOT NULL DEFAULT 0, `ai_notes_id` TEXT NOT NULL DEFAULT '', `ai_notes_time` INTEGER NOT NULL DEFAULT -1, `ai_notes_type` INTEGER NOT NULL DEFAULT -1, `ai_notes_status` INTEGER NOT NULL DEFAULT -1, `ai_notes_image` TEXT NOT NULL DEFAULT '', `is_memo_source` INTEGER NOT NULL DEFAULT 0, `note_type` INTEGER NOT NULL DEFAULT 0, `graffiti_mode` INTEGER NOT NULL DEFAULT 0, `note_int_1` INTEGER NOT NULL DEFAULT 0, `note_int_2` INTEGER NOT NULL DEFAULT 0, `note_int_3` INTEGER NOT NULL DEFAULT 0, `note_int_4` INTEGER NOT NULL DEFAULT 0, `note_int_5` INTEGER NOT NULL DEFAULT 0, `note_string_1` TEXT NOT NULL DEFAULT '', `note_string_2` TEXT NOT NULL DEFAULT '', `note_string_3` TEXT NOT NULL DEFAULT '', `note_string_4` TEXT NOT NULL DEFAULT '', `note_string_5` TEXT NOT NULL DEFAULT '')");
                _db.execSQL("CREATE TABLE IF NOT EXISTS `notes` (`_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `title` TEXT, `body` TEXT, `createdTime` INTEGER, `modifiedTime` INTEGER, `isUpload` INTEGER, `firstPicPath` TEXT)");
                _db.execSQL(RoomMasterTable.CREATE_QUERY);
                _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f632ff754e2b2b0435e096c30585f622')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void dropAllTables(SupportSQLiteDatabase _db) {
                _db.execSQL("DROP TABLE IF EXISTS `notes_v2`");
                _db.execSQL("DROP TABLE IF EXISTS `notes`");
                if (NoteDatabase_Impl.this.mCallbacks != null) {
                    int size = NoteDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) NoteDatabase_Impl.this.mCallbacks.get(i)).onDestructiveMigration(_db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            protected void onCreate(SupportSQLiteDatabase _db) {
                if (NoteDatabase_Impl.this.mCallbacks != null) {
                    int size = NoteDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) NoteDatabase_Impl.this.mCallbacks.get(i)).onCreate(_db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onOpen(SupportSQLiteDatabase _db) {
                NoteDatabase_Impl.this.mDatabase = _db;
                NoteDatabase_Impl.this.internalInitInvalidationTracker(_db);
                if (NoteDatabase_Impl.this.mCallbacks != null) {
                    int size = NoteDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) NoteDatabase_Impl.this.mCallbacks.get(i)).onOpen(_db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPreMigrate(SupportSQLiteDatabase _db) {
                DBUtil.dropFtsSyncTriggers(_db);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            protected RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase _db) {
                HashMap map = new HashMap(46);
                map.put("_id", new TableInfo.Column("_id", "INTEGER", false, 1, null, 1));
                map.put(Note.Columns.UUID, new TableInfo.Column(Note.Columns.UUID, "TEXT", true, 0, "''", 1));
                map.put("title", new TableInfo.Column("title", "TEXT", true, 0, "''", 1));
                map.put(Note.Columns.SUMMARY, new TableInfo.Column(Note.Columns.SUMMARY, "TEXT", true, 0, "''", 1));
                map.put(Note.Columns.PLAIN, new TableInfo.Column(Note.Columns.PLAIN, "TEXT", true, 0, "''", 1));
                map.put(Note.Columns.FIRST_IMG, new TableInfo.Column(Note.Columns.FIRST_IMG, "TEXT", true, 0, "''", 1));
                map.put("data", new TableInfo.Column("data", "TEXT", true, 0, "''", 1));
                map.put(Note.Columns.INK_FOLDER, new TableInfo.Column(Note.Columns.INK_FOLDER, "TEXT", true, 0, "''", 1));
                map.put(Note.Columns.INK_FILES, new TableInfo.Column(Note.Columns.INK_FILES, "TEXT", true, 0, "''", 1));
                map.put("img_folder", new TableInfo.Column("img_folder", "TEXT", true, 0, "''", 1));
                map.put(Note.Columns.IMG_FILES, new TableInfo.Column(Note.Columns.IMG_FILES, "TEXT", true, 0, "''", 1));
                map.put(Note.Columns.VOICE_FOLDER, new TableInfo.Column(Note.Columns.VOICE_FOLDER, "TEXT", true, 0, "''", 1));
                map.put(Note.Columns.VOICE_FILES, new TableInfo.Column(Note.Columns.VOICE_FILES, "TEXT", true, 0, "''", 1));
                map.put(Note.Columns.CREATED_TIME, new TableInfo.Column(Note.Columns.CREATED_TIME, "INTEGER", true, 0, "0", 1));
                map.put(Note.Columns.MODIFIED_TIME, new TableInfo.Column(Note.Columns.MODIFIED_TIME, "INTEGER", true, 0, "0", 1));
                map.put(Note.Columns.ALERTED_TIME, new TableInfo.Column(Note.Columns.ALERTED_TIME, "INTEGER", true, 0, "0", 1));
                map.put(Note.Columns.PEN_SIZE, new TableInfo.Column(Note.Columns.PEN_SIZE, "INTEGER", true, 0, "0", 1));
                map.put(Note.Columns.AUTO_SHAPE_PEN_SIZE, new TableInfo.Column(Note.Columns.AUTO_SHAPE_PEN_SIZE, "INTEGER", true, 0, "0", 1));
                map.put(Note.Columns.WATER_PEN_SIZE, new TableInfo.Column(Note.Columns.WATER_PEN_SIZE, "INTEGER", true, 0, "0", 1));
                map.put(Note.Columns.PEN_TYPE, new TableInfo.Column(Note.Columns.PEN_TYPE, "INTEGER", true, 0, "0", 1));
                map.put("pen_color", new TableInfo.Column("pen_color", "INTEGER", true, 0, "0", 1));
                map.put(Note.Columns.WATER_PEN_COLOR, new TableInfo.Column(Note.Columns.WATER_PEN_COLOR, "INTEGER", true, 0, "0", 1));
                map.put(Note.Columns.AUTO_SHAPE_COLOR, new TableInfo.Column(Note.Columns.AUTO_SHAPE_COLOR, "INTEGER", true, 0, "0", 1));
                map.put(Note.Columns.RUBBER_TYPE, new TableInfo.Column(Note.Columns.RUBBER_TYPE, "INTEGER", true, 0, "0", 1));
                map.put(Note.Columns.RUBBER_SIZE, new TableInfo.Column(Note.Columns.RUBBER_SIZE, "INTEGER", true, 0, "0", 1));
                map.put(Note.Columns.IS_DARK, new TableInfo.Column(Note.Columns.IS_DARK, "INTEGER", true, 0, "false", 1));
                map.put(Note.Columns.FOLDER_ID, new TableInfo.Column(Note.Columns.FOLDER_ID, "INTEGER", true, 0, "0", 1));
                map.put(Note.Columns.IS_UPLOAD, new TableInfo.Column(Note.Columns.IS_UPLOAD, "INTEGER", true, 0, "0", 1));
                map.put(Note.Columns.AI_NOTES_ID, new TableInfo.Column(Note.Columns.AI_NOTES_ID, "TEXT", true, 0, "''", 1));
                map.put(Note.Columns.AI_NOTES_TIME, new TableInfo.Column(Note.Columns.AI_NOTES_TIME, "INTEGER", true, 0, BubbleEntity.VERIFICATION_ID, 1));
                map.put(Note.Columns.AI_NOTES_TYPE, new TableInfo.Column(Note.Columns.AI_NOTES_TYPE, "INTEGER", true, 0, BubbleEntity.VERIFICATION_ID, 1));
                map.put(Note.Columns.AI_NOTES_STATUS, new TableInfo.Column(Note.Columns.AI_NOTES_STATUS, "INTEGER", true, 0, BubbleEntity.VERIFICATION_ID, 1));
                map.put(Note.Columns.AI_NOTES_IMAGE, new TableInfo.Column(Note.Columns.AI_NOTES_IMAGE, "TEXT", true, 0, "''", 1));
                map.put(Note.Columns.IS_MEMO_SOURCE, new TableInfo.Column(Note.Columns.IS_MEMO_SOURCE, "INTEGER", true, 0, "0", 1));
                map.put(Note.Columns.NOTE_TYPE, new TableInfo.Column(Note.Columns.NOTE_TYPE, "INTEGER", true, 0, "0", 1));
                map.put(Note.Columns.GRAFFITI_MODE, new TableInfo.Column(Note.Columns.GRAFFITI_MODE, "INTEGER", true, 0, "0", 1));
                map.put(Note.Columns.NOTE_PARM_INT_1, new TableInfo.Column(Note.Columns.NOTE_PARM_INT_1, "INTEGER", true, 0, "0", 1));
                map.put(Note.Columns.NOTE_PARM_INT_2, new TableInfo.Column(Note.Columns.NOTE_PARM_INT_2, "INTEGER", true, 0, "0", 1));
                map.put(Note.Columns.NOTE_PARM_INT_3, new TableInfo.Column(Note.Columns.NOTE_PARM_INT_3, "INTEGER", true, 0, "0", 1));
                map.put(Note.Columns.NOTE_PARM_INT_4, new TableInfo.Column(Note.Columns.NOTE_PARM_INT_4, "INTEGER", true, 0, "0", 1));
                map.put(Note.Columns.NOTE_PARM_INT_5, new TableInfo.Column(Note.Columns.NOTE_PARM_INT_5, "INTEGER", true, 0, "0", 1));
                map.put(Note.Columns.NOTE_PARM_STRING_1, new TableInfo.Column(Note.Columns.NOTE_PARM_STRING_1, "TEXT", true, 0, "''", 1));
                map.put(Note.Columns.NOTE_PARM_STRING_2, new TableInfo.Column(Note.Columns.NOTE_PARM_STRING_2, "TEXT", true, 0, "''", 1));
                map.put(Note.Columns.NOTE_PARM_STRING_3, new TableInfo.Column(Note.Columns.NOTE_PARM_STRING_3, "TEXT", true, 0, "''", 1));
                map.put(Note.Columns.NOTE_PARM_STRING_4, new TableInfo.Column(Note.Columns.NOTE_PARM_STRING_4, "TEXT", true, 0, "''", 1));
                map.put(Note.Columns.NOTE_PARM_STRING_5, new TableInfo.Column(Note.Columns.NOTE_PARM_STRING_5, "TEXT", true, 0, "''", 1));
                TableInfo tableInfo = new TableInfo(Note.TABLE_NAME, map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(_db, Note.TABLE_NAME);
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "notes_v2(com.zui.notes.data.entity.Note).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                HashMap map2 = new HashMap(7);
                map2.put("_id", new TableInfo.Column("_id", "INTEGER", true, 1, null, 1));
                map2.put("title", new TableInfo.Column("title", "TEXT", false, 0, null, 1));
                map2.put(OldNote.Columns.BODY, new TableInfo.Column(OldNote.Columns.BODY, "TEXT", false, 0, null, 1));
                map2.put(OldNote.Columns.CREATE_TIME, new TableInfo.Column(OldNote.Columns.CREATE_TIME, "INTEGER", false, 0, null, 1));
                map2.put(OldNote.Columns.MODIFIED_TIME, new TableInfo.Column(OldNote.Columns.MODIFIED_TIME, "INTEGER", false, 0, null, 1));
                map2.put(OldNote.Columns.IS_UPLOAD, new TableInfo.Column(OldNote.Columns.IS_UPLOAD, "INTEGER", false, 0, null, 1));
                map2.put(OldNote.Columns.FIRST_PIC_PATH, new TableInfo.Column(OldNote.Columns.FIRST_PIC_PATH, "TEXT", false, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo(OldNote.TABLE_NAME, map2, new HashSet(0), new HashSet(0));
                TableInfo tableInfo4 = TableInfo.read(_db, OldNote.TABLE_NAME);
                if (!tableInfo3.equals(tableInfo4)) {
                    return new RoomOpenHelper.ValidationResult(false, "notes(com.zui.notes.data.entity.OldNote).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "f632ff754e2b2b0435e096c30585f622", "359c1843539fdd4331927f28fa67ac7d")).build());
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), Note.TABLE_NAME, OldNote.TABLE_NAME);
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `notes_v2`");
            writableDatabase.execSQL("DELETE FROM `notes`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            writableDatabase.query("PRAGMA wal_checkpoint(FULL)").close();
            if (!writableDatabase.inTransaction()) {
                writableDatabase.execSQL("VACUUM");
            }
        }
    }

    @Override // androidx.room.RoomDatabase
    protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(NoteDao.class, NoteDao_Impl.getRequiredConverters());
        map.put(OldNoteDao.class, OldNoteDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // androidx.room.RoomDatabase
    public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> getAutoMigrations(Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecsMap) {
        return Arrays.asList(new Migration[0]);
    }

    @Override // com.zui.notes.data.source.db.NoteDatabase
    public NoteDao noteDao() {
        NoteDao noteDao;
        if (this._noteDao != null) {
            return this._noteDao;
        }
        synchronized (this) {
            if (this._noteDao == null) {
                this._noteDao = new NoteDao_Impl(this);
            }
            noteDao = this._noteDao;
        }
        return noteDao;
    }

    @Override // com.zui.notes.data.source.db.NoteDatabase
    public OldNoteDao oldNoteDao() {
        OldNoteDao oldNoteDao;
        if (this._oldNoteDao != null) {
            return this._oldNoteDao;
        }
        synchronized (this) {
            if (this._oldNoteDao == null) {
                this._oldNoteDao = new OldNoteDao_Impl(this);
            }
            oldNoteDao = this._oldNoteDao;
        }
        return oldNoteDao;
    }
}
