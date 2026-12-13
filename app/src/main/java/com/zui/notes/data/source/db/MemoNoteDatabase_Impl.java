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
import com.zui.notes.data.entity.MemoNote;
import com.zui.notes.data.source.db.dao.MemoNoteDao;
import com.zui.notes.data.source.db.dao.MemoNoteDao_Impl;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class MemoNoteDatabase_Impl extends MemoNoteDatabase {
    private volatile MemoNoteDao _memoNoteDao;

    @Override // androidx.room.RoomDatabase
    protected SupportSQLiteOpenHelper createOpenHelper(DatabaseConfiguration configuration) {
        return configuration.sqliteOpenHelperFactory.create(SupportSQLiteOpenHelper.Configuration.builder(configuration.context).name(configuration.name).callback(new RoomOpenHelper(configuration, new RoomOpenHelper.Delegate(8) { // from class: com.zui.notes.data.source.db.MemoNoteDatabase_Impl.1
            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPostMigrate(SupportSQLiteDatabase _db) {
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void createAllTables(SupportSQLiteDatabase _db) {
                _db.execSQL("CREATE TABLE IF NOT EXISTS `note` (`note_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `note_title` TEXT, `note_text` TEXT, `thumb_path` TEXT, `is_pinned` INTEGER NOT NULL, `pen_write` TEXT, `ent_path` TEXT, `is_deleted` INTEGER NOT NULL, `is_synced` INTEGER NOT NULL, `image_path` TEXT, `show_rect` TEXT, `create_time` INTEGER NOT NULL, `update_time` INTEGER NOT NULL, `screen_ori` INTEGER NOT NULL, `has_hover` INTEGER NOT NULL, `prcogniton_graffiti` TEXT, `is_darkmode` INTEGER NOT NULL, `note_hovertext` TEXT, `note_pentype` INTEGER NOT NULL, `note_pensize` INTEGER NOT NULL, `note_pencolor` INTEGER NOT NULL, `note_marksize` INTEGER NOT NULL, `note_markcolor` INTEGER NOT NULL, `note_rubbertype` INTEGER NOT NULL, `note_rubbersize` INTEGER NOT NULL, `auto_save` INTEGER NOT NULL, `all_text` TEXT)");
                _db.execSQL(RoomMasterTable.CREATE_QUERY);
                _db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '0515b8e028072f1aa32e38e72b003aa8')");
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void dropAllTables(SupportSQLiteDatabase _db) {
                _db.execSQL("DROP TABLE IF EXISTS `note`");
                if (MemoNoteDatabase_Impl.this.mCallbacks != null) {
                    int size = MemoNoteDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) MemoNoteDatabase_Impl.this.mCallbacks.get(i)).onDestructiveMigration(_db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            protected void onCreate(SupportSQLiteDatabase _db) {
                if (MemoNoteDatabase_Impl.this.mCallbacks != null) {
                    int size = MemoNoteDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) MemoNoteDatabase_Impl.this.mCallbacks.get(i)).onCreate(_db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onOpen(SupportSQLiteDatabase _db) {
                MemoNoteDatabase_Impl.this.mDatabase = _db;
                MemoNoteDatabase_Impl.this.internalInitInvalidationTracker(_db);
                if (MemoNoteDatabase_Impl.this.mCallbacks != null) {
                    int size = MemoNoteDatabase_Impl.this.mCallbacks.size();
                    for (int i = 0; i < size; i++) {
                        ((RoomDatabase.Callback) MemoNoteDatabase_Impl.this.mCallbacks.get(i)).onOpen(_db);
                    }
                }
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            public void onPreMigrate(SupportSQLiteDatabase _db) {
                DBUtil.dropFtsSyncTriggers(_db);
            }

            @Override // androidx.room.RoomOpenHelper.Delegate
            protected RoomOpenHelper.ValidationResult onValidateSchema(SupportSQLiteDatabase _db) {
                HashMap map = new HashMap(27);
                map.put(MemoNote.COLUMN_NOTE_ID, new TableInfo.Column(MemoNote.COLUMN_NOTE_ID, "INTEGER", true, 1, null, 1));
                map.put(MemoNote.COLUMN_NOTE_TITLE, new TableInfo.Column(MemoNote.COLUMN_NOTE_TITLE, "TEXT", false, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_TEXT, new TableInfo.Column(MemoNote.COLUMN_NOTE_TEXT, "TEXT", false, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_THUMB_PATH, new TableInfo.Column(MemoNote.COLUMN_NOTE_THUMB_PATH, "TEXT", false, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_PINNED, new TableInfo.Column(MemoNote.COLUMN_NOTE_PINNED, "INTEGER", true, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_PEN_WRITE, new TableInfo.Column(MemoNote.COLUMN_NOTE_PEN_WRITE, "TEXT", false, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_ENT_PATH, new TableInfo.Column(MemoNote.COLUMN_NOTE_ENT_PATH, "TEXT", false, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_DELETED, new TableInfo.Column(MemoNote.COLUMN_NOTE_DELETED, "INTEGER", true, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_SYNCED, new TableInfo.Column(MemoNote.COLUMN_NOTE_SYNCED, "INTEGER", true, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_IMAGE_PATH, new TableInfo.Column(MemoNote.COLUMN_NOTE_IMAGE_PATH, "TEXT", false, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_SHOW_RECT, new TableInfo.Column(MemoNote.COLUMN_NOTE_SHOW_RECT, "TEXT", false, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_CREATE_TIME, new TableInfo.Column(MemoNote.COLUMN_NOTE_CREATE_TIME, "INTEGER", true, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_UPDATE_TIME, new TableInfo.Column(MemoNote.COLUMN_NOTE_UPDATE_TIME, "INTEGER", true, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_SCREEN_ORI, new TableInfo.Column(MemoNote.COLUMN_NOTE_SCREEN_ORI, "INTEGER", true, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_HAS_HOVER, new TableInfo.Column(MemoNote.COLUMN_NOTE_HAS_HOVER, "INTEGER", true, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_RECOGNITON_GRAFFITI, new TableInfo.Column(MemoNote.COLUMN_NOTE_RECOGNITON_GRAFFITI, "TEXT", false, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_ISDARkMODE, new TableInfo.Column(MemoNote.COLUMN_NOTE_ISDARkMODE, "INTEGER", true, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_HOVERTEXT, new TableInfo.Column(MemoNote.COLUMN_NOTE_HOVERTEXT, "TEXT", false, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_PEN_TYPE, new TableInfo.Column(MemoNote.COLUMN_NOTE_PEN_TYPE, "INTEGER", true, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_PEN_SIZE, new TableInfo.Column(MemoNote.COLUMN_NOTE_PEN_SIZE, "INTEGER", true, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_PEN_COLOR, new TableInfo.Column(MemoNote.COLUMN_NOTE_PEN_COLOR, "INTEGER", true, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_MARK_SIZE, new TableInfo.Column(MemoNote.COLUMN_NOTE_MARK_SIZE, "INTEGER", true, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_MARK_COLOR, new TableInfo.Column(MemoNote.COLUMN_NOTE_MARK_COLOR, "INTEGER", true, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_RUBBER_TYPE, new TableInfo.Column(MemoNote.COLUMN_NOTE_RUBBER_TYPE, "INTEGER", true, 0, null, 1));
                map.put(MemoNote.COLUMN_NOTE_RUBBER_SIZE, new TableInfo.Column(MemoNote.COLUMN_NOTE_RUBBER_SIZE, "INTEGER", true, 0, null, 1));
                map.put(MemoNote.COLUMN_AUTO_SAVE, new TableInfo.Column(MemoNote.COLUMN_AUTO_SAVE, "INTEGER", true, 0, null, 1));
                map.put(MemoNote.COLUMN_ALL_TEXT, new TableInfo.Column(MemoNote.COLUMN_ALL_TEXT, "TEXT", false, 0, null, 1));
                TableInfo tableInfo = new TableInfo("note", map, new HashSet(0), new HashSet(0));
                TableInfo tableInfo2 = TableInfo.read(_db, "note");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenHelper.ValidationResult(false, "note(com.zui.notes.data.entity.MemoNote).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                return new RoomOpenHelper.ValidationResult(true, null);
            }
        }, "0515b8e028072f1aa32e38e72b003aa8", "e1e85297152a813c9c4a2d1c5615fc3f")).build());
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new HashMap(0), new HashMap(0), "note");
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.assertNotMainThread();
        SupportSQLiteDatabase writableDatabase = super.getOpenHelper().getWritableDatabase();
        try {
            super.beginTransaction();
            writableDatabase.execSQL("DELETE FROM `note`");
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
        map.put(MemoNoteDao.class, MemoNoteDao_Impl.getRequiredConverters());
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

    @Override // com.zui.notes.data.source.db.MemoNoteDatabase
    public MemoNoteDao memoNoteDao() {
        MemoNoteDao memoNoteDao;
        if (this._memoNoteDao != null) {
            return this._memoNoteDao;
        }
        synchronized (this) {
            if (this._memoNoteDao == null) {
                this._memoNoteDao = new MemoNoteDao_Impl(this);
            }
            memoNoteDao = this._memoNoteDao;
        }
        return memoNoteDao;
    }
}
