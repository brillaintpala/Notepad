package com.zui.notes.data.source.db.dao;

import android.database.Cursor;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.StringUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.zui.notes.data.entity.Note;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class NoteDao_Impl implements NoteDao {
    private final RoomDatabase __db;
    private final EntityDeletionOrUpdateAdapter<Note> __deletionAdapterOfNote;
    private final EntityInsertionAdapter<Note> __insertionAdapterOfNote;
    private final SharedSQLiteStatement __preparedStmtOfDeleteAll;
    private final SharedSQLiteStatement __preparedStmtOfDeleteById;
    private final SharedSQLiteStatement __preparedStmtOfDeleteByUuid;
    private final EntityDeletionOrUpdateAdapter<Note> __updateAdapterOfNote;

    public NoteDao_Impl(RoomDatabase __db) {
        this.__db = __db;
        this.__insertionAdapterOfNote = new EntityInsertionAdapter<Note>(__db) { // from class: com.zui.notes.data.source.db.dao.NoteDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "INSERT OR REPLACE INTO `notes_v2` (`_id`,`uuid`,`title`,`summary`,`plain`,`first_img`,`data`,`ink_folder`,`ink_files`,`img_folder`,`img_files`,`voice_folder`,`voice_files`,`created_time`,`modified_time`,`alerted_time`,`pen_size`,`auto_shape_pen_size`,`water_pen_size`,`pen_type`,`pen_color`,`water_pen_color`,`auto_shape_color`,`rubber_type`,`rubber_size`,`is_dark`,`folder_id`,`is_upload`,`ai_notes_id`,`ai_notes_time`,`ai_notes_type`,`ai_notes_status`,`ai_notes_image`,`is_memo_source`,`note_type`,`graffiti_mode`,`note_int_1`,`note_int_2`,`note_int_3`,`note_int_4`,`note_int_5`,`note_string_1`,`note_string_2`,`note_string_3`,`note_string_4`,`note_string_5`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.EntityInsertionAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, Note note) {
                if (note.getId() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindLong(1, note.getId().longValue());
                }
                if (note.getUuid() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, note.getUuid());
                }
                if (note.getTitle() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, note.getTitle());
                }
                if (note.getSummary() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, note.getSummary());
                }
                if (note.getPlain() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, note.getPlain());
                }
                if (note.getFirstImg() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, note.getFirstImg());
                }
                if (note.getData() == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, note.getData());
                }
                if (note.getInkFolder() == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindString(8, note.getInkFolder());
                }
                if (note.getInkFiles() == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindString(9, note.getInkFiles());
                }
                if (note.getImgFolder() == null) {
                    supportSQLiteStatement.bindNull(10);
                } else {
                    supportSQLiteStatement.bindString(10, note.getImgFolder());
                }
                if (note.getImgFiles() == null) {
                    supportSQLiteStatement.bindNull(11);
                } else {
                    supportSQLiteStatement.bindString(11, note.getImgFiles());
                }
                if (note.getVoiceFolder() == null) {
                    supportSQLiteStatement.bindNull(12);
                } else {
                    supportSQLiteStatement.bindString(12, note.getVoiceFolder());
                }
                if (note.getVoiceFiles() == null) {
                    supportSQLiteStatement.bindNull(13);
                } else {
                    supportSQLiteStatement.bindString(13, note.getVoiceFiles());
                }
                supportSQLiteStatement.bindLong(14, note.getCreatedTime());
                supportSQLiteStatement.bindLong(15, note.getModifiedTime());
                supportSQLiteStatement.bindLong(16, note.getAlertedTime());
                supportSQLiteStatement.bindLong(17, note.getPenSize());
                supportSQLiteStatement.bindLong(18, note.getAutoShapePenSize());
                supportSQLiteStatement.bindLong(19, note.getWaterPenSize());
                supportSQLiteStatement.bindLong(20, note.getPenType());
                supportSQLiteStatement.bindLong(21, note.getPenColor());
                supportSQLiteStatement.bindLong(22, note.getWaterPenColor());
                supportSQLiteStatement.bindLong(23, note.getAutoShapeColor());
                supportSQLiteStatement.bindLong(24, note.getRubberType());
                supportSQLiteStatement.bindLong(25, note.getRubberSize());
                supportSQLiteStatement.bindLong(26, note.getIsDark() ? 1L : 0L);
                supportSQLiteStatement.bindLong(27, note.getFolderId());
                supportSQLiteStatement.bindLong(28, note.getUpload() ? 1L : 0L);
                if (note.getAiNotesId() == null) {
                    supportSQLiteStatement.bindNull(29);
                } else {
                    supportSQLiteStatement.bindString(29, note.getAiNotesId());
                }
                supportSQLiteStatement.bindLong(30, note.getAiNotesTime());
                supportSQLiteStatement.bindLong(31, note.getAiNotesType());
                supportSQLiteStatement.bindLong(32, note.getAiNoteStatus());
                if (note.getAiNotesImage() == null) {
                    supportSQLiteStatement.bindNull(33);
                } else {
                    supportSQLiteStatement.bindString(33, note.getAiNotesImage());
                }
                supportSQLiteStatement.bindLong(34, note.getIsMemoSource() ? 1L : 0L);
                supportSQLiteStatement.bindLong(35, note.getNoteType());
                supportSQLiteStatement.bindLong(36, note.getGraffitiMode());
                supportSQLiteStatement.bindLong(37, note.getNoteParmInt1());
                supportSQLiteStatement.bindLong(38, note.getNoteParmInt2());
                supportSQLiteStatement.bindLong(39, note.getNoteParmInt3());
                supportSQLiteStatement.bindLong(40, note.getNoteParmInt4());
                supportSQLiteStatement.bindLong(41, note.getNoteParmInt5());
                if (note.getNoteParmString1() == null) {
                    supportSQLiteStatement.bindNull(42);
                } else {
                    supportSQLiteStatement.bindString(42, note.getNoteParmString1());
                }
                if (note.getNoteParmString2() == null) {
                    supportSQLiteStatement.bindNull(43);
                } else {
                    supportSQLiteStatement.bindString(43, note.getNoteParmString2());
                }
                if (note.getNoteParmString3() == null) {
                    supportSQLiteStatement.bindNull(44);
                } else {
                    supportSQLiteStatement.bindString(44, note.getNoteParmString3());
                }
                if (note.getNoteParmString4() == null) {
                    supportSQLiteStatement.bindNull(45);
                } else {
                    supportSQLiteStatement.bindString(45, note.getNoteParmString4());
                }
                if (note.getNoteParmString5() == null) {
                    supportSQLiteStatement.bindNull(46);
                } else {
                    supportSQLiteStatement.bindString(46, note.getNoteParmString5());
                }
            }
        };
        this.__deletionAdapterOfNote = new EntityDeletionOrUpdateAdapter<Note>(__db) { // from class: com.zui.notes.data.source.db.dao.NoteDao_Impl.2
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM `notes_v2` WHERE `_id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement stmt, Note value) {
                if (value.getId() == null) {
                    stmt.bindNull(1);
                } else {
                    stmt.bindLong(1, value.getId().longValue());
                }
            }
        };
        this.__updateAdapterOfNote = new EntityDeletionOrUpdateAdapter<Note>(__db) { // from class: com.zui.notes.data.source.db.dao.NoteDao_Impl.3
            @Override // androidx.room.EntityDeletionOrUpdateAdapter, androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "UPDATE OR ABORT `notes_v2` SET `_id` = ?,`uuid` = ?,`title` = ?,`summary` = ?,`plain` = ?,`first_img` = ?,`data` = ?,`ink_folder` = ?,`ink_files` = ?,`img_folder` = ?,`img_files` = ?,`voice_folder` = ?,`voice_files` = ?,`created_time` = ?,`modified_time` = ?,`alerted_time` = ?,`pen_size` = ?,`auto_shape_pen_size` = ?,`water_pen_size` = ?,`pen_type` = ?,`pen_color` = ?,`water_pen_color` = ?,`auto_shape_color` = ?,`rubber_type` = ?,`rubber_size` = ?,`is_dark` = ?,`folder_id` = ?,`is_upload` = ?,`ai_notes_id` = ?,`ai_notes_time` = ?,`ai_notes_type` = ?,`ai_notes_status` = ?,`ai_notes_image` = ?,`is_memo_source` = ?,`note_type` = ?,`graffiti_mode` = ?,`note_int_1` = ?,`note_int_2` = ?,`note_int_3` = ?,`note_int_4` = ?,`note_int_5` = ?,`note_string_1` = ?,`note_string_2` = ?,`note_string_3` = ?,`note_string_4` = ?,`note_string_5` = ? WHERE `_id` = ?";
            }

            @Override // androidx.room.EntityDeletionOrUpdateAdapter
            public void bind(SupportSQLiteStatement supportSQLiteStatement, Note note) {
                if (note.getId() == null) {
                    supportSQLiteStatement.bindNull(1);
                } else {
                    supportSQLiteStatement.bindLong(1, note.getId().longValue());
                }
                if (note.getUuid() == null) {
                    supportSQLiteStatement.bindNull(2);
                } else {
                    supportSQLiteStatement.bindString(2, note.getUuid());
                }
                if (note.getTitle() == null) {
                    supportSQLiteStatement.bindNull(3);
                } else {
                    supportSQLiteStatement.bindString(3, note.getTitle());
                }
                if (note.getSummary() == null) {
                    supportSQLiteStatement.bindNull(4);
                } else {
                    supportSQLiteStatement.bindString(4, note.getSummary());
                }
                if (note.getPlain() == null) {
                    supportSQLiteStatement.bindNull(5);
                } else {
                    supportSQLiteStatement.bindString(5, note.getPlain());
                }
                if (note.getFirstImg() == null) {
                    supportSQLiteStatement.bindNull(6);
                } else {
                    supportSQLiteStatement.bindString(6, note.getFirstImg());
                }
                if (note.getData() == null) {
                    supportSQLiteStatement.bindNull(7);
                } else {
                    supportSQLiteStatement.bindString(7, note.getData());
                }
                if (note.getInkFolder() == null) {
                    supportSQLiteStatement.bindNull(8);
                } else {
                    supportSQLiteStatement.bindString(8, note.getInkFolder());
                }
                if (note.getInkFiles() == null) {
                    supportSQLiteStatement.bindNull(9);
                } else {
                    supportSQLiteStatement.bindString(9, note.getInkFiles());
                }
                if (note.getImgFolder() == null) {
                    supportSQLiteStatement.bindNull(10);
                } else {
                    supportSQLiteStatement.bindString(10, note.getImgFolder());
                }
                if (note.getImgFiles() == null) {
                    supportSQLiteStatement.bindNull(11);
                } else {
                    supportSQLiteStatement.bindString(11, note.getImgFiles());
                }
                if (note.getVoiceFolder() == null) {
                    supportSQLiteStatement.bindNull(12);
                } else {
                    supportSQLiteStatement.bindString(12, note.getVoiceFolder());
                }
                if (note.getVoiceFiles() == null) {
                    supportSQLiteStatement.bindNull(13);
                } else {
                    supportSQLiteStatement.bindString(13, note.getVoiceFiles());
                }
                supportSQLiteStatement.bindLong(14, note.getCreatedTime());
                supportSQLiteStatement.bindLong(15, note.getModifiedTime());
                supportSQLiteStatement.bindLong(16, note.getAlertedTime());
                supportSQLiteStatement.bindLong(17, note.getPenSize());
                supportSQLiteStatement.bindLong(18, note.getAutoShapePenSize());
                supportSQLiteStatement.bindLong(19, note.getWaterPenSize());
                supportSQLiteStatement.bindLong(20, note.getPenType());
                supportSQLiteStatement.bindLong(21, note.getPenColor());
                supportSQLiteStatement.bindLong(22, note.getWaterPenColor());
                supportSQLiteStatement.bindLong(23, note.getAutoShapeColor());
                supportSQLiteStatement.bindLong(24, note.getRubberType());
                supportSQLiteStatement.bindLong(25, note.getRubberSize());
                supportSQLiteStatement.bindLong(26, note.getIsDark() ? 1L : 0L);
                supportSQLiteStatement.bindLong(27, note.getFolderId());
                supportSQLiteStatement.bindLong(28, note.getUpload() ? 1L : 0L);
                if (note.getAiNotesId() == null) {
                    supportSQLiteStatement.bindNull(29);
                } else {
                    supportSQLiteStatement.bindString(29, note.getAiNotesId());
                }
                supportSQLiteStatement.bindLong(30, note.getAiNotesTime());
                supportSQLiteStatement.bindLong(31, note.getAiNotesType());
                supportSQLiteStatement.bindLong(32, note.getAiNoteStatus());
                if (note.getAiNotesImage() == null) {
                    supportSQLiteStatement.bindNull(33);
                } else {
                    supportSQLiteStatement.bindString(33, note.getAiNotesImage());
                }
                supportSQLiteStatement.bindLong(34, note.getIsMemoSource() ? 1L : 0L);
                supportSQLiteStatement.bindLong(35, note.getNoteType());
                supportSQLiteStatement.bindLong(36, note.getGraffitiMode());
                supportSQLiteStatement.bindLong(37, note.getNoteParmInt1());
                supportSQLiteStatement.bindLong(38, note.getNoteParmInt2());
                supportSQLiteStatement.bindLong(39, note.getNoteParmInt3());
                supportSQLiteStatement.bindLong(40, note.getNoteParmInt4());
                supportSQLiteStatement.bindLong(41, note.getNoteParmInt5());
                if (note.getNoteParmString1() == null) {
                    supportSQLiteStatement.bindNull(42);
                } else {
                    supportSQLiteStatement.bindString(42, note.getNoteParmString1());
                }
                if (note.getNoteParmString2() == null) {
                    supportSQLiteStatement.bindNull(43);
                } else {
                    supportSQLiteStatement.bindString(43, note.getNoteParmString2());
                }
                if (note.getNoteParmString3() == null) {
                    supportSQLiteStatement.bindNull(44);
                } else {
                    supportSQLiteStatement.bindString(44, note.getNoteParmString3());
                }
                if (note.getNoteParmString4() == null) {
                    supportSQLiteStatement.bindNull(45);
                } else {
                    supportSQLiteStatement.bindString(45, note.getNoteParmString4());
                }
                if (note.getNoteParmString5() == null) {
                    supportSQLiteStatement.bindNull(46);
                } else {
                    supportSQLiteStatement.bindString(46, note.getNoteParmString5());
                }
                if (note.getId() == null) {
                    supportSQLiteStatement.bindNull(47);
                } else {
                    supportSQLiteStatement.bindLong(47, note.getId().longValue());
                }
            }
        };
        this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) { // from class: com.zui.notes.data.source.db.dao.NoteDao_Impl.4
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM notes_v2 WHERE _id=?";
            }
        };
        this.__preparedStmtOfDeleteByUuid = new SharedSQLiteStatement(__db) { // from class: com.zui.notes.data.source.db.dao.NoteDao_Impl.5
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM notes_v2 WHERE uuid=?";
            }
        };
        this.__preparedStmtOfDeleteAll = new SharedSQLiteStatement(__db) { // from class: com.zui.notes.data.source.db.dao.NoteDao_Impl.6
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM notes_v2";
            }
        };
    }

    @Override // com.zui.notes.data.source.db.dao.NoteDao
    public void insertAll(final Note... note) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfNote.insert(note);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.zui.notes.data.source.db.dao.NoteDao
    public long insert(final Note note) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long jInsertAndReturnId = this.__insertionAdapterOfNote.insertAndReturnId(note);
            this.__db.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.zui.notes.data.source.db.dao.NoteDao
    public int delete(final Note note) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            int iHandle = this.__deletionAdapterOfNote.handle(note) + 0;
            this.__db.setTransactionSuccessful();
            return iHandle;
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.zui.notes.data.source.db.dao.NoteDao
    public int update(final Note... note) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            int iHandleMultiple = this.__updateAdapterOfNote.handleMultiple(note) + 0;
            this.__db.setTransactionSuccessful();
            return iHandleMultiple;
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.zui.notes.data.source.db.dao.NoteDao
    public int deleteById(final String id) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteById.acquire();
        if (id == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, id);
        }
        this.__db.beginTransaction();
        try {
            int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            return iExecuteUpdateDelete;
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteById.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // com.zui.notes.data.source.db.dao.NoteDao
    public int deleteByUuid(final String uuid) {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteByUuid.acquire();
        if (uuid == null) {
            supportSQLiteStatementAcquire.bindNull(1);
        } else {
            supportSQLiteStatementAcquire.bindString(1, uuid);
        }
        this.__db.beginTransaction();
        try {
            int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            return iExecuteUpdateDelete;
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteByUuid.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // com.zui.notes.data.source.db.dao.NoteDao
    public int deleteAll() {
        this.__db.assertNotSuspendingTransaction();
        SupportSQLiteStatement supportSQLiteStatementAcquire = this.__preparedStmtOfDeleteAll.acquire();
        this.__db.beginTransaction();
        try {
            int iExecuteUpdateDelete = supportSQLiteStatementAcquire.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            return iExecuteUpdateDelete;
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAll.release(supportSQLiteStatementAcquire);
        }
    }

    @Override // com.zui.notes.data.source.db.dao.NoteDao
    public List<Note> getAll() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT `notes_v2`.`_id` AS `_id`, `notes_v2`.`uuid` AS `uuid`, `notes_v2`.`title` AS `title`, `notes_v2`.`summary` AS `summary`, `notes_v2`.`plain` AS `plain`, `notes_v2`.`first_img` AS `first_img`, `notes_v2`.`data` AS `data`, `notes_v2`.`ink_folder` AS `ink_folder`, `notes_v2`.`ink_files` AS `ink_files`, `notes_v2`.`img_folder` AS `img_folder`, `notes_v2`.`img_files` AS `img_files`, `notes_v2`.`voice_folder` AS `voice_folder`, `notes_v2`.`voice_files` AS `voice_files`, `notes_v2`.`created_time` AS `created_time`, `notes_v2`.`modified_time` AS `modified_time`, `notes_v2`.`alerted_time` AS `alerted_time`, `notes_v2`.`pen_size` AS `pen_size`, `notes_v2`.`auto_shape_pen_size` AS `auto_shape_pen_size`, `notes_v2`.`water_pen_size` AS `water_pen_size`, `notes_v2`.`pen_type` AS `pen_type`, `notes_v2`.`pen_color` AS `pen_color`, `notes_v2`.`water_pen_color` AS `water_pen_color`, `notes_v2`.`auto_shape_color` AS `auto_shape_color`, `notes_v2`.`rubber_type` AS `rubber_type`, `notes_v2`.`rubber_size` AS `rubber_size`, `notes_v2`.`is_dark` AS `is_dark`, `notes_v2`.`folder_id` AS `folder_id`, `notes_v2`.`is_upload` AS `is_upload`, `notes_v2`.`ai_notes_id` AS `ai_notes_id`, `notes_v2`.`ai_notes_time` AS `ai_notes_time`, `notes_v2`.`ai_notes_type` AS `ai_notes_type`, `notes_v2`.`ai_notes_status` AS `ai_notes_status`, `notes_v2`.`ai_notes_image` AS `ai_notes_image`, `notes_v2`.`is_memo_source` AS `is_memo_source`, `notes_v2`.`note_type` AS `note_type`, `notes_v2`.`graffiti_mode` AS `graffiti_mode`, `notes_v2`.`note_int_1` AS `note_int_1`, `notes_v2`.`note_int_2` AS `note_int_2`, `notes_v2`.`note_int_3` AS `note_int_3`, `notes_v2`.`note_int_4` AS `note_int_4`, `notes_v2`.`note_int_5` AS `note_int_5`, `notes_v2`.`note_string_1` AS `note_string_1`, `notes_v2`.`note_string_2` AS `note_string_2`, `notes_v2`.`note_string_3` AS `note_string_3`, `notes_v2`.`note_string_4` AS `note_string_4`, `notes_v2`.`note_string_5` AS `note_string_5` FROM notes_v2 order by modified_time desc", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                Note note = new Note();
                note.setId(cursorQuery.isNull(0) ? null : Long.valueOf(cursorQuery.getLong(0)));
                boolean z = true;
                note.setUuid(cursorQuery.isNull(1) ? null : cursorQuery.getString(1));
                note.setTitle(cursorQuery.isNull(2) ? null : cursorQuery.getString(2));
                note.setSummary(cursorQuery.isNull(3) ? null : cursorQuery.getString(3));
                note.setPlain(cursorQuery.isNull(4) ? null : cursorQuery.getString(4));
                note.setFirstImg(cursorQuery.isNull(5) ? null : cursorQuery.getString(5));
                note.setData(cursorQuery.isNull(6) ? null : cursorQuery.getString(6));
                note.setInkFolder(cursorQuery.isNull(7) ? null : cursorQuery.getString(7));
                note.setInkFiles(cursorQuery.isNull(8) ? null : cursorQuery.getString(8));
                note.setImgFolder(cursorQuery.isNull(9) ? null : cursorQuery.getString(9));
                note.setImgFiles(cursorQuery.isNull(10) ? null : cursorQuery.getString(10));
                note.setVoiceFolder(cursorQuery.isNull(11) ? null : cursorQuery.getString(11));
                note.setVoiceFiles(cursorQuery.isNull(12) ? null : cursorQuery.getString(12));
                note.setCreatedTime(cursorQuery.getLong(13));
                note.setModifiedTime(cursorQuery.getLong(14));
                note.setAlertedTime(cursorQuery.getLong(15));
                note.setPenSize(cursorQuery.getInt(16));
                note.setAutoShapePenSize(cursorQuery.getInt(17));
                note.setWaterPenSize(cursorQuery.getInt(18));
                note.setPenType(cursorQuery.getInt(19));
                note.setPenColor(cursorQuery.getInt(20));
                note.setWaterPenColor(cursorQuery.getInt(21));
                note.setAutoShapeColor(cursorQuery.getInt(22));
                note.setRubberType(cursorQuery.getLong(23));
                note.setRubberSize(cursorQuery.getLong(24));
                note.setDark(cursorQuery.getInt(25) != 0);
                note.setFolderId(cursorQuery.getInt(26));
                note.setUpload(cursorQuery.getInt(27) != 0);
                note.setAiNotesId(cursorQuery.isNull(28) ? null : cursorQuery.getString(28));
                note.setAiNotesTime(cursorQuery.getInt(29));
                note.setAiNotesType(cursorQuery.getInt(30));
                note.setAiNoteStatus(cursorQuery.getInt(31));
                note.setAiNotesImage(cursorQuery.isNull(32) ? null : cursorQuery.getString(32));
                if (cursorQuery.getInt(33) == 0) {
                    z = false;
                }
                note.setMemoSource(z);
                note.setNoteType(cursorQuery.getInt(34));
                note.setGraffitiMode(cursorQuery.getInt(35));
                note.setNoteParmInt1(cursorQuery.getInt(36));
                note.setNoteParmInt2(cursorQuery.getInt(37));
                note.setNoteParmInt3(cursorQuery.getInt(38));
                note.setNoteParmInt4(cursorQuery.getInt(39));
                note.setNoteParmInt5(cursorQuery.getInt(40));
                note.setNoteParmString1(cursorQuery.isNull(41) ? null : cursorQuery.getString(41));
                note.setNoteParmString2(cursorQuery.isNull(42) ? null : cursorQuery.getString(42));
                note.setNoteParmString3(cursorQuery.isNull(43) ? null : cursorQuery.getString(43));
                note.setNoteParmString4(cursorQuery.isNull(44) ? null : cursorQuery.getString(44));
                note.setNoteParmString5(cursorQuery.isNull(45) ? null : cursorQuery.getString(45));
                arrayList.add(note);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.zui.notes.data.source.db.dao.NoteDao
    public List<Note> getNoteByUuids(final List<String> ids) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("SELECT * FROM notes_v2 where uuid IN (");
        int size = ids.size();
        StringUtil.appendPlaceholders(sbNewStringBuilder, size);
        sbNewStringBuilder.append(")");
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire(sbNewStringBuilder.toString(), size + 0);
        int i = 1;
        for (String str : ids) {
            if (str == null) {
                roomSQLiteQueryAcquire.bindNull(i);
            } else {
                roomSQLiteQueryAcquire.bindString(i, str);
            }
            i++;
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.UUID);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "title");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.SUMMARY);
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.PLAIN);
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.FIRST_IMG);
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.INK_FOLDER);
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.INK_FILES);
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "img_folder");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IMG_FILES);
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.VOICE_FOLDER);
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.VOICE_FILES);
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.CREATED_TIME);
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.MODIFIED_TIME);
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.ALERTED_TIME);
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.PEN_SIZE);
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AUTO_SHAPE_PEN_SIZE);
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.WATER_PEN_SIZE);
                int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.PEN_TYPE);
                int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pen_color");
                int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.WATER_PEN_COLOR);
                int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AUTO_SHAPE_COLOR);
                int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.RUBBER_TYPE);
                int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.RUBBER_SIZE);
                int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IS_DARK);
                int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.FOLDER_ID);
                int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IS_UPLOAD);
                int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_ID);
                int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_TIME);
                int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_TYPE);
                int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_STATUS);
                int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_IMAGE);
                int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IS_MEMO_SOURCE);
                int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_TYPE);
                int columnIndexOrThrow36 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.GRAFFITI_MODE);
                int columnIndexOrThrow37 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_1);
                int columnIndexOrThrow38 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_2);
                int columnIndexOrThrow39 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_3);
                int columnIndexOrThrow40 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_4);
                int columnIndexOrThrow41 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_5);
                int columnIndexOrThrow42 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_1);
                int columnIndexOrThrow43 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_2);
                int columnIndexOrThrow44 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_3);
                int columnIndexOrThrow45 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_4);
                int columnIndexOrThrow46 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_5);
                int i2 = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    Note note = new Note();
                    note.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow)));
                    note.setUuid(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    note.setTitle(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    note.setSummary(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    note.setPlain(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    note.setFirstImg(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    note.setData(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                    note.setInkFolder(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    note.setInkFiles(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    note.setImgFolder(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    note.setImgFiles(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    note.setVoiceFolder(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    note.setVoiceFiles(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                    int i3 = columnIndexOrThrow12;
                    int i4 = i2;
                    int i5 = columnIndexOrThrow11;
                    note.setCreatedTime(cursorQuery.getLong(i4));
                    int i6 = columnIndexOrThrow15;
                    int i7 = columnIndexOrThrow13;
                    note.setModifiedTime(cursorQuery.getLong(i6));
                    int i8 = columnIndexOrThrow2;
                    int i9 = columnIndexOrThrow16;
                    int i10 = columnIndexOrThrow3;
                    note.setAlertedTime(cursorQuery.getLong(i9));
                    int i11 = columnIndexOrThrow17;
                    note.setPenSize(cursorQuery.getInt(i11));
                    int i12 = columnIndexOrThrow18;
                    note.setAutoShapePenSize(cursorQuery.getInt(i12));
                    int i13 = columnIndexOrThrow19;
                    note.setWaterPenSize(cursorQuery.getInt(i13));
                    columnIndexOrThrow19 = i13;
                    int i14 = columnIndexOrThrow20;
                    note.setPenType(cursorQuery.getInt(i14));
                    columnIndexOrThrow20 = i14;
                    int i15 = columnIndexOrThrow21;
                    note.setPenColor(cursorQuery.getInt(i15));
                    columnIndexOrThrow21 = i15;
                    int i16 = columnIndexOrThrow22;
                    note.setWaterPenColor(cursorQuery.getInt(i16));
                    columnIndexOrThrow22 = i16;
                    int i17 = columnIndexOrThrow23;
                    note.setAutoShapeColor(cursorQuery.getInt(i17));
                    int i18 = columnIndexOrThrow24;
                    note.setRubberType(cursorQuery.getLong(i18));
                    int i19 = columnIndexOrThrow25;
                    note.setRubberSize(cursorQuery.getLong(i19));
                    int i20 = columnIndexOrThrow26;
                    note.setDark(cursorQuery.getInt(i20) != 0);
                    int i21 = columnIndexOrThrow27;
                    note.setFolderId(cursorQuery.getInt(i21));
                    int i22 = columnIndexOrThrow28;
                    columnIndexOrThrow28 = i22;
                    note.setUpload(cursorQuery.getInt(i22) != 0);
                    columnIndexOrThrow29 = columnIndexOrThrow29;
                    note.setAiNotesId(cursorQuery.isNull(columnIndexOrThrow29) ? null : cursorQuery.getString(columnIndexOrThrow29));
                    int i23 = columnIndexOrThrow30;
                    note.setAiNotesTime(cursorQuery.getInt(i23));
                    columnIndexOrThrow30 = i23;
                    int i24 = columnIndexOrThrow31;
                    note.setAiNotesType(cursorQuery.getInt(i24));
                    columnIndexOrThrow31 = i24;
                    int i25 = columnIndexOrThrow32;
                    note.setAiNoteStatus(cursorQuery.getInt(i25));
                    int i26 = columnIndexOrThrow33;
                    note.setAiNotesImage(cursorQuery.isNull(i26) ? null : cursorQuery.getString(i26));
                    int i27 = columnIndexOrThrow34;
                    columnIndexOrThrow34 = i27;
                    note.setMemoSource(cursorQuery.getInt(i27) != 0);
                    int i28 = columnIndexOrThrow35;
                    note.setNoteType(cursorQuery.getInt(i28));
                    columnIndexOrThrow35 = i28;
                    int i29 = columnIndexOrThrow36;
                    note.setGraffitiMode(cursorQuery.getInt(i29));
                    columnIndexOrThrow36 = i29;
                    int i30 = columnIndexOrThrow37;
                    note.setNoteParmInt1(cursorQuery.getInt(i30));
                    columnIndexOrThrow37 = i30;
                    int i31 = columnIndexOrThrow38;
                    note.setNoteParmInt2(cursorQuery.getInt(i31));
                    columnIndexOrThrow38 = i31;
                    int i32 = columnIndexOrThrow39;
                    note.setNoteParmInt3(cursorQuery.getInt(i32));
                    columnIndexOrThrow39 = i32;
                    int i33 = columnIndexOrThrow40;
                    note.setNoteParmInt4(cursorQuery.getInt(i33));
                    columnIndexOrThrow40 = i33;
                    int i34 = columnIndexOrThrow41;
                    note.setNoteParmInt5(cursorQuery.getInt(i34));
                    int i35 = columnIndexOrThrow42;
                    note.setNoteParmString1(cursorQuery.isNull(i35) ? null : cursorQuery.getString(i35));
                    columnIndexOrThrow43 = columnIndexOrThrow43;
                    note.setNoteParmString2(cursorQuery.isNull(columnIndexOrThrow43) ? null : cursorQuery.getString(columnIndexOrThrow43));
                    columnIndexOrThrow44 = columnIndexOrThrow44;
                    note.setNoteParmString3(cursorQuery.isNull(columnIndexOrThrow44) ? null : cursorQuery.getString(columnIndexOrThrow44));
                    columnIndexOrThrow45 = columnIndexOrThrow45;
                    note.setNoteParmString4(cursorQuery.isNull(columnIndexOrThrow45) ? null : cursorQuery.getString(columnIndexOrThrow45));
                    columnIndexOrThrow46 = columnIndexOrThrow46;
                    note.setNoteParmString5(cursorQuery.isNull(columnIndexOrThrow46) ? null : cursorQuery.getString(columnIndexOrThrow46));
                    arrayList.add(note);
                    columnIndexOrThrow41 = i34;
                    columnIndexOrThrow = columnIndexOrThrow;
                    columnIndexOrThrow42 = i35;
                    columnIndexOrThrow11 = i5;
                    i2 = i4;
                    columnIndexOrThrow17 = i11;
                    columnIndexOrThrow13 = i7;
                    columnIndexOrThrow15 = i6;
                    columnIndexOrThrow18 = i12;
                    columnIndexOrThrow25 = i19;
                    columnIndexOrThrow12 = i3;
                    columnIndexOrThrow26 = i20;
                    columnIndexOrThrow2 = i8;
                    columnIndexOrThrow24 = i18;
                    columnIndexOrThrow27 = i21;
                    columnIndexOrThrow3 = i10;
                    columnIndexOrThrow16 = i9;
                    columnIndexOrThrow23 = i17;
                    columnIndexOrThrow33 = i26;
                    columnIndexOrThrow32 = i25;
                }
                cursorQuery.close();
                roomSQLiteQuery.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.zui.notes.data.source.db.dao.NoteDao
    public Note getById(final String id) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        Note note;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM notes_v2 where _id=?", 1);
        if (id == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, id);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.UUID);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "title");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.SUMMARY);
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.PLAIN);
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.FIRST_IMG);
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.INK_FOLDER);
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.INK_FILES);
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "img_folder");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IMG_FILES);
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.VOICE_FOLDER);
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.VOICE_FILES);
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.CREATED_TIME);
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.MODIFIED_TIME);
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.ALERTED_TIME);
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.PEN_SIZE);
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AUTO_SHAPE_PEN_SIZE);
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.WATER_PEN_SIZE);
                int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.PEN_TYPE);
                int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pen_color");
                int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.WATER_PEN_COLOR);
                int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AUTO_SHAPE_COLOR);
                int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.RUBBER_TYPE);
                int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.RUBBER_SIZE);
                int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IS_DARK);
                int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.FOLDER_ID);
                int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IS_UPLOAD);
                int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_ID);
                int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_TIME);
                int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_TYPE);
                int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_STATUS);
                int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_IMAGE);
                int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IS_MEMO_SOURCE);
                int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_TYPE);
                int columnIndexOrThrow36 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.GRAFFITI_MODE);
                int columnIndexOrThrow37 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_1);
                int columnIndexOrThrow38 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_2);
                int columnIndexOrThrow39 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_3);
                int columnIndexOrThrow40 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_4);
                int columnIndexOrThrow41 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_5);
                int columnIndexOrThrow42 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_1);
                int columnIndexOrThrow43 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_2);
                int columnIndexOrThrow44 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_3);
                int columnIndexOrThrow45 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_4);
                int columnIndexOrThrow46 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_5);
                if (cursorQuery.moveToFirst()) {
                    Note note2 = new Note();
                    note2.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow)));
                    note2.setUuid(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    note2.setTitle(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    note2.setSummary(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    note2.setPlain(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    note2.setFirstImg(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    note2.setData(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                    note2.setInkFolder(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    note2.setInkFiles(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    note2.setImgFolder(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    note2.setImgFiles(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    note2.setVoiceFolder(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    note2.setVoiceFiles(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                    note2.setCreatedTime(cursorQuery.getLong(columnIndexOrThrow14));
                    note2.setModifiedTime(cursorQuery.getLong(columnIndexOrThrow15));
                    note2.setAlertedTime(cursorQuery.getLong(columnIndexOrThrow16));
                    note2.setPenSize(cursorQuery.getInt(columnIndexOrThrow17));
                    note2.setAutoShapePenSize(cursorQuery.getInt(columnIndexOrThrow18));
                    note2.setWaterPenSize(cursorQuery.getInt(columnIndexOrThrow19));
                    note2.setPenType(cursorQuery.getInt(columnIndexOrThrow20));
                    note2.setPenColor(cursorQuery.getInt(columnIndexOrThrow21));
                    note2.setWaterPenColor(cursorQuery.getInt(columnIndexOrThrow22));
                    note2.setAutoShapeColor(cursorQuery.getInt(columnIndexOrThrow23));
                    note2.setRubberType(cursorQuery.getLong(columnIndexOrThrow24));
                    note2.setRubberSize(cursorQuery.getLong(columnIndexOrThrow25));
                    note2.setDark(cursorQuery.getInt(columnIndexOrThrow26) != 0);
                    note2.setFolderId(cursorQuery.getInt(columnIndexOrThrow27));
                    note2.setUpload(cursorQuery.getInt(columnIndexOrThrow28) != 0);
                    note2.setAiNotesId(cursorQuery.isNull(columnIndexOrThrow29) ? null : cursorQuery.getString(columnIndexOrThrow29));
                    note2.setAiNotesTime(cursorQuery.getInt(columnIndexOrThrow30));
                    note2.setAiNotesType(cursorQuery.getInt(columnIndexOrThrow31));
                    note2.setAiNoteStatus(cursorQuery.getInt(columnIndexOrThrow32));
                    note2.setAiNotesImage(cursorQuery.isNull(columnIndexOrThrow33) ? null : cursorQuery.getString(columnIndexOrThrow33));
                    note2.setMemoSource(cursorQuery.getInt(columnIndexOrThrow34) != 0);
                    note2.setNoteType(cursorQuery.getInt(columnIndexOrThrow35));
                    note2.setGraffitiMode(cursorQuery.getInt(columnIndexOrThrow36));
                    note2.setNoteParmInt1(cursorQuery.getInt(columnIndexOrThrow37));
                    note2.setNoteParmInt2(cursorQuery.getInt(columnIndexOrThrow38));
                    note2.setNoteParmInt3(cursorQuery.getInt(columnIndexOrThrow39));
                    note2.setNoteParmInt4(cursorQuery.getInt(columnIndexOrThrow40));
                    note2.setNoteParmInt5(cursorQuery.getInt(columnIndexOrThrow41));
                    note2.setNoteParmString1(cursorQuery.isNull(columnIndexOrThrow42) ? null : cursorQuery.getString(columnIndexOrThrow42));
                    note2.setNoteParmString2(cursorQuery.isNull(columnIndexOrThrow43) ? null : cursorQuery.getString(columnIndexOrThrow43));
                    note2.setNoteParmString3(cursorQuery.isNull(columnIndexOrThrow44) ? null : cursorQuery.getString(columnIndexOrThrow44));
                    note2.setNoteParmString4(cursorQuery.isNull(columnIndexOrThrow45) ? null : cursorQuery.getString(columnIndexOrThrow45));
                    note2.setNoteParmString5(cursorQuery.isNull(columnIndexOrThrow46) ? null : cursorQuery.getString(columnIndexOrThrow46));
                    note = note2;
                } else {
                    note = null;
                }
                cursorQuery.close();
                roomSQLiteQuery.release();
                return note;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.zui.notes.data.source.db.dao.NoteDao
    public Note getByUuid(final String uuid) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        Note note;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM notes_v2 where uuid=?", 1);
        if (uuid == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, uuid);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.UUID);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "title");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.SUMMARY);
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.PLAIN);
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.FIRST_IMG);
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.INK_FOLDER);
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.INK_FILES);
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "img_folder");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IMG_FILES);
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.VOICE_FOLDER);
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.VOICE_FILES);
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.CREATED_TIME);
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.MODIFIED_TIME);
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.ALERTED_TIME);
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.PEN_SIZE);
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AUTO_SHAPE_PEN_SIZE);
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.WATER_PEN_SIZE);
                int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.PEN_TYPE);
                int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pen_color");
                int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.WATER_PEN_COLOR);
                int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AUTO_SHAPE_COLOR);
                int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.RUBBER_TYPE);
                int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.RUBBER_SIZE);
                int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IS_DARK);
                int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.FOLDER_ID);
                int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IS_UPLOAD);
                int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_ID);
                int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_TIME);
                int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_TYPE);
                int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_STATUS);
                int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_IMAGE);
                int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IS_MEMO_SOURCE);
                int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_TYPE);
                int columnIndexOrThrow36 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.GRAFFITI_MODE);
                int columnIndexOrThrow37 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_1);
                int columnIndexOrThrow38 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_2);
                int columnIndexOrThrow39 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_3);
                int columnIndexOrThrow40 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_4);
                int columnIndexOrThrow41 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_5);
                int columnIndexOrThrow42 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_1);
                int columnIndexOrThrow43 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_2);
                int columnIndexOrThrow44 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_3);
                int columnIndexOrThrow45 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_4);
                int columnIndexOrThrow46 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_5);
                if (cursorQuery.moveToFirst()) {
                    Note note2 = new Note();
                    note2.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow)));
                    note2.setUuid(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    note2.setTitle(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    note2.setSummary(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    note2.setPlain(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    note2.setFirstImg(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    note2.setData(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                    note2.setInkFolder(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    note2.setInkFiles(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    note2.setImgFolder(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    note2.setImgFiles(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    note2.setVoiceFolder(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    note2.setVoiceFiles(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                    note2.setCreatedTime(cursorQuery.getLong(columnIndexOrThrow14));
                    note2.setModifiedTime(cursorQuery.getLong(columnIndexOrThrow15));
                    note2.setAlertedTime(cursorQuery.getLong(columnIndexOrThrow16));
                    note2.setPenSize(cursorQuery.getInt(columnIndexOrThrow17));
                    note2.setAutoShapePenSize(cursorQuery.getInt(columnIndexOrThrow18));
                    note2.setWaterPenSize(cursorQuery.getInt(columnIndexOrThrow19));
                    note2.setPenType(cursorQuery.getInt(columnIndexOrThrow20));
                    note2.setPenColor(cursorQuery.getInt(columnIndexOrThrow21));
                    note2.setWaterPenColor(cursorQuery.getInt(columnIndexOrThrow22));
                    note2.setAutoShapeColor(cursorQuery.getInt(columnIndexOrThrow23));
                    note2.setRubberType(cursorQuery.getLong(columnIndexOrThrow24));
                    note2.setRubberSize(cursorQuery.getLong(columnIndexOrThrow25));
                    note2.setDark(cursorQuery.getInt(columnIndexOrThrow26) != 0);
                    note2.setFolderId(cursorQuery.getInt(columnIndexOrThrow27));
                    note2.setUpload(cursorQuery.getInt(columnIndexOrThrow28) != 0);
                    note2.setAiNotesId(cursorQuery.isNull(columnIndexOrThrow29) ? null : cursorQuery.getString(columnIndexOrThrow29));
                    note2.setAiNotesTime(cursorQuery.getInt(columnIndexOrThrow30));
                    note2.setAiNotesType(cursorQuery.getInt(columnIndexOrThrow31));
                    note2.setAiNoteStatus(cursorQuery.getInt(columnIndexOrThrow32));
                    note2.setAiNotesImage(cursorQuery.isNull(columnIndexOrThrow33) ? null : cursorQuery.getString(columnIndexOrThrow33));
                    note2.setMemoSource(cursorQuery.getInt(columnIndexOrThrow34) != 0);
                    note2.setNoteType(cursorQuery.getInt(columnIndexOrThrow35));
                    note2.setGraffitiMode(cursorQuery.getInt(columnIndexOrThrow36));
                    note2.setNoteParmInt1(cursorQuery.getInt(columnIndexOrThrow37));
                    note2.setNoteParmInt2(cursorQuery.getInt(columnIndexOrThrow38));
                    note2.setNoteParmInt3(cursorQuery.getInt(columnIndexOrThrow39));
                    note2.setNoteParmInt4(cursorQuery.getInt(columnIndexOrThrow40));
                    note2.setNoteParmInt5(cursorQuery.getInt(columnIndexOrThrow41));
                    note2.setNoteParmString1(cursorQuery.isNull(columnIndexOrThrow42) ? null : cursorQuery.getString(columnIndexOrThrow42));
                    note2.setNoteParmString2(cursorQuery.isNull(columnIndexOrThrow43) ? null : cursorQuery.getString(columnIndexOrThrow43));
                    note2.setNoteParmString3(cursorQuery.isNull(columnIndexOrThrow44) ? null : cursorQuery.getString(columnIndexOrThrow44));
                    note2.setNoteParmString4(cursorQuery.isNull(columnIndexOrThrow45) ? null : cursorQuery.getString(columnIndexOrThrow45));
                    note2.setNoteParmString5(cursorQuery.isNull(columnIndexOrThrow46) ? null : cursorQuery.getString(columnIndexOrThrow46));
                    note = note2;
                } else {
                    note = null;
                }
                cursorQuery.close();
                roomSQLiteQuery.release();
                return note;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.zui.notes.data.source.db.dao.NoteDao
    public Note getLatestNoteInfo() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT `notes_v2`.`_id` AS `_id`, `notes_v2`.`uuid` AS `uuid`, `notes_v2`.`title` AS `title`, `notes_v2`.`summary` AS `summary`, `notes_v2`.`plain` AS `plain`, `notes_v2`.`first_img` AS `first_img`, `notes_v2`.`data` AS `data`, `notes_v2`.`ink_folder` AS `ink_folder`, `notes_v2`.`ink_files` AS `ink_files`, `notes_v2`.`img_folder` AS `img_folder`, `notes_v2`.`img_files` AS `img_files`, `notes_v2`.`voice_folder` AS `voice_folder`, `notes_v2`.`voice_files` AS `voice_files`, `notes_v2`.`created_time` AS `created_time`, `notes_v2`.`modified_time` AS `modified_time`, `notes_v2`.`alerted_time` AS `alerted_time`, `notes_v2`.`pen_size` AS `pen_size`, `notes_v2`.`auto_shape_pen_size` AS `auto_shape_pen_size`, `notes_v2`.`water_pen_size` AS `water_pen_size`, `notes_v2`.`pen_type` AS `pen_type`, `notes_v2`.`pen_color` AS `pen_color`, `notes_v2`.`water_pen_color` AS `water_pen_color`, `notes_v2`.`auto_shape_color` AS `auto_shape_color`, `notes_v2`.`rubber_type` AS `rubber_type`, `notes_v2`.`rubber_size` AS `rubber_size`, `notes_v2`.`is_dark` AS `is_dark`, `notes_v2`.`folder_id` AS `folder_id`, `notes_v2`.`is_upload` AS `is_upload`, `notes_v2`.`ai_notes_id` AS `ai_notes_id`, `notes_v2`.`ai_notes_time` AS `ai_notes_time`, `notes_v2`.`ai_notes_type` AS `ai_notes_type`, `notes_v2`.`ai_notes_status` AS `ai_notes_status`, `notes_v2`.`ai_notes_image` AS `ai_notes_image`, `notes_v2`.`is_memo_source` AS `is_memo_source`, `notes_v2`.`note_type` AS `note_type`, `notes_v2`.`graffiti_mode` AS `graffiti_mode`, `notes_v2`.`note_int_1` AS `note_int_1`, `notes_v2`.`note_int_2` AS `note_int_2`, `notes_v2`.`note_int_3` AS `note_int_3`, `notes_v2`.`note_int_4` AS `note_int_4`, `notes_v2`.`note_int_5` AS `note_int_5`, `notes_v2`.`note_string_1` AS `note_string_1`, `notes_v2`.`note_string_2` AS `note_string_2`, `notes_v2`.`note_string_3` AS `note_string_3`, `notes_v2`.`note_string_4` AS `note_string_4`, `notes_v2`.`note_string_5` AS `note_string_5` FROM notes_v2 order by modified_time DESC LIMIT 1", 0);
        this.__db.assertNotSuspendingTransaction();
        Note note = null;
        String string = null;
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            if (cursorQuery.moveToFirst()) {
                Note note2 = new Note();
                note2.setId(cursorQuery.isNull(0) ? null : Long.valueOf(cursorQuery.getLong(0)));
                note2.setUuid(cursorQuery.isNull(1) ? null : cursorQuery.getString(1));
                note2.setTitle(cursorQuery.isNull(2) ? null : cursorQuery.getString(2));
                note2.setSummary(cursorQuery.isNull(3) ? null : cursorQuery.getString(3));
                note2.setPlain(cursorQuery.isNull(4) ? null : cursorQuery.getString(4));
                note2.setFirstImg(cursorQuery.isNull(5) ? null : cursorQuery.getString(5));
                note2.setData(cursorQuery.isNull(6) ? null : cursorQuery.getString(6));
                note2.setInkFolder(cursorQuery.isNull(7) ? null : cursorQuery.getString(7));
                note2.setInkFiles(cursorQuery.isNull(8) ? null : cursorQuery.getString(8));
                note2.setImgFolder(cursorQuery.isNull(9) ? null : cursorQuery.getString(9));
                note2.setImgFiles(cursorQuery.isNull(10) ? null : cursorQuery.getString(10));
                note2.setVoiceFolder(cursorQuery.isNull(11) ? null : cursorQuery.getString(11));
                note2.setVoiceFiles(cursorQuery.isNull(12) ? null : cursorQuery.getString(12));
                note2.setCreatedTime(cursorQuery.getLong(13));
                note2.setModifiedTime(cursorQuery.getLong(14));
                note2.setAlertedTime(cursorQuery.getLong(15));
                note2.setPenSize(cursorQuery.getInt(16));
                note2.setAutoShapePenSize(cursorQuery.getInt(17));
                note2.setWaterPenSize(cursorQuery.getInt(18));
                note2.setPenType(cursorQuery.getInt(19));
                note2.setPenColor(cursorQuery.getInt(20));
                note2.setWaterPenColor(cursorQuery.getInt(21));
                note2.setAutoShapeColor(cursorQuery.getInt(22));
                note2.setRubberType(cursorQuery.getLong(23));
                note2.setRubberSize(cursorQuery.getLong(24));
                note2.setDark(cursorQuery.getInt(25) != 0);
                note2.setFolderId(cursorQuery.getInt(26));
                note2.setUpload(cursorQuery.getInt(27) != 0);
                note2.setAiNotesId(cursorQuery.isNull(28) ? null : cursorQuery.getString(28));
                note2.setAiNotesTime(cursorQuery.getInt(29));
                note2.setAiNotesType(cursorQuery.getInt(30));
                note2.setAiNoteStatus(cursorQuery.getInt(31));
                note2.setAiNotesImage(cursorQuery.isNull(32) ? null : cursorQuery.getString(32));
                note2.setMemoSource(cursorQuery.getInt(33) != 0);
                note2.setNoteType(cursorQuery.getInt(34));
                note2.setGraffitiMode(cursorQuery.getInt(35));
                note2.setNoteParmInt1(cursorQuery.getInt(36));
                note2.setNoteParmInt2(cursorQuery.getInt(37));
                note2.setNoteParmInt3(cursorQuery.getInt(38));
                note2.setNoteParmInt4(cursorQuery.getInt(39));
                note2.setNoteParmInt5(cursorQuery.getInt(40));
                note2.setNoteParmString1(cursorQuery.isNull(41) ? null : cursorQuery.getString(41));
                note2.setNoteParmString2(cursorQuery.isNull(42) ? null : cursorQuery.getString(42));
                note2.setNoteParmString3(cursorQuery.isNull(43) ? null : cursorQuery.getString(43));
                note2.setNoteParmString4(cursorQuery.isNull(44) ? null : cursorQuery.getString(44));
                if (!cursorQuery.isNull(45)) {
                    string = cursorQuery.getString(45);
                }
                note2.setNoteParmString5(string);
                note = note2;
            }
            return note;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.zui.notes.data.source.db.dao.NoteDao
    public List<Note> getLatestTenNoteInfo() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT `notes_v2`.`_id` AS `_id`, `notes_v2`.`uuid` AS `uuid`, `notes_v2`.`title` AS `title`, `notes_v2`.`summary` AS `summary`, `notes_v2`.`plain` AS `plain`, `notes_v2`.`first_img` AS `first_img`, `notes_v2`.`data` AS `data`, `notes_v2`.`ink_folder` AS `ink_folder`, `notes_v2`.`ink_files` AS `ink_files`, `notes_v2`.`img_folder` AS `img_folder`, `notes_v2`.`img_files` AS `img_files`, `notes_v2`.`voice_folder` AS `voice_folder`, `notes_v2`.`voice_files` AS `voice_files`, `notes_v2`.`created_time` AS `created_time`, `notes_v2`.`modified_time` AS `modified_time`, `notes_v2`.`alerted_time` AS `alerted_time`, `notes_v2`.`pen_size` AS `pen_size`, `notes_v2`.`auto_shape_pen_size` AS `auto_shape_pen_size`, `notes_v2`.`water_pen_size` AS `water_pen_size`, `notes_v2`.`pen_type` AS `pen_type`, `notes_v2`.`pen_color` AS `pen_color`, `notes_v2`.`water_pen_color` AS `water_pen_color`, `notes_v2`.`auto_shape_color` AS `auto_shape_color`, `notes_v2`.`rubber_type` AS `rubber_type`, `notes_v2`.`rubber_size` AS `rubber_size`, `notes_v2`.`is_dark` AS `is_dark`, `notes_v2`.`folder_id` AS `folder_id`, `notes_v2`.`is_upload` AS `is_upload`, `notes_v2`.`ai_notes_id` AS `ai_notes_id`, `notes_v2`.`ai_notes_time` AS `ai_notes_time`, `notes_v2`.`ai_notes_type` AS `ai_notes_type`, `notes_v2`.`ai_notes_status` AS `ai_notes_status`, `notes_v2`.`ai_notes_image` AS `ai_notes_image`, `notes_v2`.`is_memo_source` AS `is_memo_source`, `notes_v2`.`note_type` AS `note_type`, `notes_v2`.`graffiti_mode` AS `graffiti_mode`, `notes_v2`.`note_int_1` AS `note_int_1`, `notes_v2`.`note_int_2` AS `note_int_2`, `notes_v2`.`note_int_3` AS `note_int_3`, `notes_v2`.`note_int_4` AS `note_int_4`, `notes_v2`.`note_int_5` AS `note_int_5`, `notes_v2`.`note_string_1` AS `note_string_1`, `notes_v2`.`note_string_2` AS `note_string_2`, `notes_v2`.`note_string_3` AS `note_string_3`, `notes_v2`.`note_string_4` AS `note_string_4`, `notes_v2`.`note_string_5` AS `note_string_5` FROM notes_v2 order by modified_time DESC LIMIT 10", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                Note note = new Note();
                note.setId(cursorQuery.isNull(0) ? null : Long.valueOf(cursorQuery.getLong(0)));
                boolean z = true;
                note.setUuid(cursorQuery.isNull(1) ? null : cursorQuery.getString(1));
                note.setTitle(cursorQuery.isNull(2) ? null : cursorQuery.getString(2));
                note.setSummary(cursorQuery.isNull(3) ? null : cursorQuery.getString(3));
                note.setPlain(cursorQuery.isNull(4) ? null : cursorQuery.getString(4));
                note.setFirstImg(cursorQuery.isNull(5) ? null : cursorQuery.getString(5));
                note.setData(cursorQuery.isNull(6) ? null : cursorQuery.getString(6));
                note.setInkFolder(cursorQuery.isNull(7) ? null : cursorQuery.getString(7));
                note.setInkFiles(cursorQuery.isNull(8) ? null : cursorQuery.getString(8));
                note.setImgFolder(cursorQuery.isNull(9) ? null : cursorQuery.getString(9));
                note.setImgFiles(cursorQuery.isNull(10) ? null : cursorQuery.getString(10));
                note.setVoiceFolder(cursorQuery.isNull(11) ? null : cursorQuery.getString(11));
                note.setVoiceFiles(cursorQuery.isNull(12) ? null : cursorQuery.getString(12));
                note.setCreatedTime(cursorQuery.getLong(13));
                note.setModifiedTime(cursorQuery.getLong(14));
                note.setAlertedTime(cursorQuery.getLong(15));
                note.setPenSize(cursorQuery.getInt(16));
                note.setAutoShapePenSize(cursorQuery.getInt(17));
                note.setWaterPenSize(cursorQuery.getInt(18));
                note.setPenType(cursorQuery.getInt(19));
                note.setPenColor(cursorQuery.getInt(20));
                note.setWaterPenColor(cursorQuery.getInt(21));
                note.setAutoShapeColor(cursorQuery.getInt(22));
                note.setRubberType(cursorQuery.getLong(23));
                note.setRubberSize(cursorQuery.getLong(24));
                note.setDark(cursorQuery.getInt(25) != 0);
                note.setFolderId(cursorQuery.getInt(26));
                note.setUpload(cursorQuery.getInt(27) != 0);
                note.setAiNotesId(cursorQuery.isNull(28) ? null : cursorQuery.getString(28));
                note.setAiNotesTime(cursorQuery.getInt(29));
                note.setAiNotesType(cursorQuery.getInt(30));
                note.setAiNoteStatus(cursorQuery.getInt(31));
                note.setAiNotesImage(cursorQuery.isNull(32) ? null : cursorQuery.getString(32));
                if (cursorQuery.getInt(33) == 0) {
                    z = false;
                }
                note.setMemoSource(z);
                note.setNoteType(cursorQuery.getInt(34));
                note.setGraffitiMode(cursorQuery.getInt(35));
                note.setNoteParmInt1(cursorQuery.getInt(36));
                note.setNoteParmInt2(cursorQuery.getInt(37));
                note.setNoteParmInt3(cursorQuery.getInt(38));
                note.setNoteParmInt4(cursorQuery.getInt(39));
                note.setNoteParmInt5(cursorQuery.getInt(40));
                note.setNoteParmString1(cursorQuery.isNull(41) ? null : cursorQuery.getString(41));
                note.setNoteParmString2(cursorQuery.isNull(42) ? null : cursorQuery.getString(42));
                note.setNoteParmString3(cursorQuery.isNull(43) ? null : cursorQuery.getString(43));
                note.setNoteParmString4(cursorQuery.isNull(44) ? null : cursorQuery.getString(44));
                note.setNoteParmString5(cursorQuery.isNull(45) ? null : cursorQuery.getString(45));
                arrayList.add(note);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.zui.notes.data.source.db.dao.NoteDao
    public Note getByKey(final String key, final String value) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        Note note;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM notes_v2 where ?=?", 2);
        if (key == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, key);
        }
        if (value == null) {
            roomSQLiteQueryAcquire.bindNull(2);
        } else {
            roomSQLiteQueryAcquire.bindString(2, value);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.UUID);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "title");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.SUMMARY);
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.PLAIN);
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.FIRST_IMG);
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.INK_FOLDER);
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.INK_FILES);
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "img_folder");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IMG_FILES);
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.VOICE_FOLDER);
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.VOICE_FILES);
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.CREATED_TIME);
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.MODIFIED_TIME);
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.ALERTED_TIME);
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.PEN_SIZE);
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AUTO_SHAPE_PEN_SIZE);
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.WATER_PEN_SIZE);
                int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.PEN_TYPE);
                int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pen_color");
                int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.WATER_PEN_COLOR);
                int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AUTO_SHAPE_COLOR);
                int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.RUBBER_TYPE);
                int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.RUBBER_SIZE);
                int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IS_DARK);
                int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.FOLDER_ID);
                int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IS_UPLOAD);
                int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_ID);
                int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_TIME);
                int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_TYPE);
                int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_STATUS);
                int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_IMAGE);
                int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IS_MEMO_SOURCE);
                int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_TYPE);
                int columnIndexOrThrow36 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.GRAFFITI_MODE);
                int columnIndexOrThrow37 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_1);
                int columnIndexOrThrow38 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_2);
                int columnIndexOrThrow39 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_3);
                int columnIndexOrThrow40 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_4);
                int columnIndexOrThrow41 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_5);
                int columnIndexOrThrow42 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_1);
                int columnIndexOrThrow43 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_2);
                int columnIndexOrThrow44 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_3);
                int columnIndexOrThrow45 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_4);
                int columnIndexOrThrow46 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_5);
                if (cursorQuery.moveToFirst()) {
                    Note note2 = new Note();
                    note2.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow)));
                    note2.setUuid(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    note2.setTitle(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    note2.setSummary(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    note2.setPlain(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    note2.setFirstImg(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    note2.setData(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                    note2.setInkFolder(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    note2.setInkFiles(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    note2.setImgFolder(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    note2.setImgFiles(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    note2.setVoiceFolder(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    note2.setVoiceFiles(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                    note2.setCreatedTime(cursorQuery.getLong(columnIndexOrThrow14));
                    note2.setModifiedTime(cursorQuery.getLong(columnIndexOrThrow15));
                    note2.setAlertedTime(cursorQuery.getLong(columnIndexOrThrow16));
                    note2.setPenSize(cursorQuery.getInt(columnIndexOrThrow17));
                    note2.setAutoShapePenSize(cursorQuery.getInt(columnIndexOrThrow18));
                    note2.setWaterPenSize(cursorQuery.getInt(columnIndexOrThrow19));
                    note2.setPenType(cursorQuery.getInt(columnIndexOrThrow20));
                    note2.setPenColor(cursorQuery.getInt(columnIndexOrThrow21));
                    note2.setWaterPenColor(cursorQuery.getInt(columnIndexOrThrow22));
                    note2.setAutoShapeColor(cursorQuery.getInt(columnIndexOrThrow23));
                    note2.setRubberType(cursorQuery.getLong(columnIndexOrThrow24));
                    note2.setRubberSize(cursorQuery.getLong(columnIndexOrThrow25));
                    note2.setDark(cursorQuery.getInt(columnIndexOrThrow26) != 0);
                    note2.setFolderId(cursorQuery.getInt(columnIndexOrThrow27));
                    note2.setUpload(cursorQuery.getInt(columnIndexOrThrow28) != 0);
                    note2.setAiNotesId(cursorQuery.isNull(columnIndexOrThrow29) ? null : cursorQuery.getString(columnIndexOrThrow29));
                    note2.setAiNotesTime(cursorQuery.getInt(columnIndexOrThrow30));
                    note2.setAiNotesType(cursorQuery.getInt(columnIndexOrThrow31));
                    note2.setAiNoteStatus(cursorQuery.getInt(columnIndexOrThrow32));
                    note2.setAiNotesImage(cursorQuery.isNull(columnIndexOrThrow33) ? null : cursorQuery.getString(columnIndexOrThrow33));
                    note2.setMemoSource(cursorQuery.getInt(columnIndexOrThrow34) != 0);
                    note2.setNoteType(cursorQuery.getInt(columnIndexOrThrow35));
                    note2.setGraffitiMode(cursorQuery.getInt(columnIndexOrThrow36));
                    note2.setNoteParmInt1(cursorQuery.getInt(columnIndexOrThrow37));
                    note2.setNoteParmInt2(cursorQuery.getInt(columnIndexOrThrow38));
                    note2.setNoteParmInt3(cursorQuery.getInt(columnIndexOrThrow39));
                    note2.setNoteParmInt4(cursorQuery.getInt(columnIndexOrThrow40));
                    note2.setNoteParmInt5(cursorQuery.getInt(columnIndexOrThrow41));
                    note2.setNoteParmString1(cursorQuery.isNull(columnIndexOrThrow42) ? null : cursorQuery.getString(columnIndexOrThrow42));
                    note2.setNoteParmString2(cursorQuery.isNull(columnIndexOrThrow43) ? null : cursorQuery.getString(columnIndexOrThrow43));
                    note2.setNoteParmString3(cursorQuery.isNull(columnIndexOrThrow44) ? null : cursorQuery.getString(columnIndexOrThrow44));
                    note2.setNoteParmString4(cursorQuery.isNull(columnIndexOrThrow45) ? null : cursorQuery.getString(columnIndexOrThrow45));
                    note2.setNoteParmString5(cursorQuery.isNull(columnIndexOrThrow46) ? null : cursorQuery.getString(columnIndexOrThrow46));
                    note = note2;
                } else {
                    note = null;
                }
                cursorQuery.close();
                roomSQLiteQuery.release();
                return note;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.zui.notes.data.source.db.dao.NoteDao
    public List<Note> getByLimit(final int start, final int end) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM notes_v2 order by _id limit ? , ?", 2);
        roomSQLiteQueryAcquire.bindLong(1, start);
        roomSQLiteQueryAcquire.bindLong(2, end);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.UUID);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "title");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.SUMMARY);
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.PLAIN);
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.FIRST_IMG);
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.INK_FOLDER);
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.INK_FILES);
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "img_folder");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IMG_FILES);
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.VOICE_FOLDER);
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.VOICE_FILES);
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.CREATED_TIME);
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.MODIFIED_TIME);
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.ALERTED_TIME);
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.PEN_SIZE);
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AUTO_SHAPE_PEN_SIZE);
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.WATER_PEN_SIZE);
                int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.PEN_TYPE);
                int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pen_color");
                int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.WATER_PEN_COLOR);
                int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AUTO_SHAPE_COLOR);
                int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.RUBBER_TYPE);
                int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.RUBBER_SIZE);
                int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IS_DARK);
                int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.FOLDER_ID);
                int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IS_UPLOAD);
                int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_ID);
                int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_TIME);
                int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_TYPE);
                int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_STATUS);
                int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_IMAGE);
                int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IS_MEMO_SOURCE);
                int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_TYPE);
                int columnIndexOrThrow36 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.GRAFFITI_MODE);
                int columnIndexOrThrow37 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_1);
                int columnIndexOrThrow38 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_2);
                int columnIndexOrThrow39 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_3);
                int columnIndexOrThrow40 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_4);
                int columnIndexOrThrow41 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_5);
                int columnIndexOrThrow42 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_1);
                int columnIndexOrThrow43 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_2);
                int columnIndexOrThrow44 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_3);
                int columnIndexOrThrow45 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_4);
                int columnIndexOrThrow46 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_5);
                int i = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    Note note = new Note();
                    note.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow)));
                    note.setUuid(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    note.setTitle(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    note.setSummary(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    note.setPlain(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    note.setFirstImg(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    note.setData(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                    note.setInkFolder(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    note.setInkFiles(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    note.setImgFolder(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    note.setImgFiles(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    note.setVoiceFolder(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    note.setVoiceFiles(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                    int i2 = columnIndexOrThrow13;
                    int i3 = i;
                    int i4 = columnIndexOrThrow12;
                    note.setCreatedTime(cursorQuery.getLong(i3));
                    int i5 = columnIndexOrThrow15;
                    note.setModifiedTime(cursorQuery.getLong(i5));
                    int i6 = columnIndexOrThrow16;
                    int i7 = columnIndexOrThrow2;
                    note.setAlertedTime(cursorQuery.getLong(i6));
                    int i8 = columnIndexOrThrow17;
                    note.setPenSize(cursorQuery.getInt(i8));
                    int i9 = columnIndexOrThrow11;
                    int i10 = columnIndexOrThrow18;
                    note.setAutoShapePenSize(cursorQuery.getInt(i10));
                    int i11 = columnIndexOrThrow19;
                    note.setWaterPenSize(cursorQuery.getInt(i11));
                    columnIndexOrThrow19 = i11;
                    int i12 = columnIndexOrThrow20;
                    note.setPenType(cursorQuery.getInt(i12));
                    columnIndexOrThrow20 = i12;
                    int i13 = columnIndexOrThrow21;
                    note.setPenColor(cursorQuery.getInt(i13));
                    columnIndexOrThrow21 = i13;
                    int i14 = columnIndexOrThrow22;
                    note.setWaterPenColor(cursorQuery.getInt(i14));
                    columnIndexOrThrow22 = i14;
                    int i15 = columnIndexOrThrow23;
                    note.setAutoShapeColor(cursorQuery.getInt(i15));
                    int i16 = columnIndexOrThrow24;
                    note.setRubberType(cursorQuery.getLong(i16));
                    int i17 = columnIndexOrThrow25;
                    note.setRubberSize(cursorQuery.getLong(i17));
                    int i18 = columnIndexOrThrow26;
                    note.setDark(cursorQuery.getInt(i18) != 0);
                    int i19 = columnIndexOrThrow27;
                    note.setFolderId(cursorQuery.getInt(i19));
                    int i20 = columnIndexOrThrow28;
                    columnIndexOrThrow28 = i20;
                    note.setUpload(cursorQuery.getInt(i20) != 0);
                    columnIndexOrThrow29 = columnIndexOrThrow29;
                    note.setAiNotesId(cursorQuery.isNull(columnIndexOrThrow29) ? null : cursorQuery.getString(columnIndexOrThrow29));
                    int i21 = columnIndexOrThrow30;
                    note.setAiNotesTime(cursorQuery.getInt(i21));
                    columnIndexOrThrow30 = i21;
                    int i22 = columnIndexOrThrow31;
                    note.setAiNotesType(cursorQuery.getInt(i22));
                    columnIndexOrThrow31 = i22;
                    int i23 = columnIndexOrThrow32;
                    note.setAiNoteStatus(cursorQuery.getInt(i23));
                    int i24 = columnIndexOrThrow33;
                    note.setAiNotesImage(cursorQuery.isNull(i24) ? null : cursorQuery.getString(i24));
                    int i25 = columnIndexOrThrow34;
                    columnIndexOrThrow34 = i25;
                    note.setMemoSource(cursorQuery.getInt(i25) != 0);
                    int i26 = columnIndexOrThrow35;
                    note.setNoteType(cursorQuery.getInt(i26));
                    columnIndexOrThrow35 = i26;
                    int i27 = columnIndexOrThrow36;
                    note.setGraffitiMode(cursorQuery.getInt(i27));
                    columnIndexOrThrow36 = i27;
                    int i28 = columnIndexOrThrow37;
                    note.setNoteParmInt1(cursorQuery.getInt(i28));
                    columnIndexOrThrow37 = i28;
                    int i29 = columnIndexOrThrow38;
                    note.setNoteParmInt2(cursorQuery.getInt(i29));
                    columnIndexOrThrow38 = i29;
                    int i30 = columnIndexOrThrow39;
                    note.setNoteParmInt3(cursorQuery.getInt(i30));
                    columnIndexOrThrow39 = i30;
                    int i31 = columnIndexOrThrow40;
                    note.setNoteParmInt4(cursorQuery.getInt(i31));
                    columnIndexOrThrow40 = i31;
                    int i32 = columnIndexOrThrow41;
                    note.setNoteParmInt5(cursorQuery.getInt(i32));
                    int i33 = columnIndexOrThrow42;
                    note.setNoteParmString1(cursorQuery.isNull(i33) ? null : cursorQuery.getString(i33));
                    columnIndexOrThrow43 = columnIndexOrThrow43;
                    note.setNoteParmString2(cursorQuery.isNull(columnIndexOrThrow43) ? null : cursorQuery.getString(columnIndexOrThrow43));
                    columnIndexOrThrow44 = columnIndexOrThrow44;
                    note.setNoteParmString3(cursorQuery.isNull(columnIndexOrThrow44) ? null : cursorQuery.getString(columnIndexOrThrow44));
                    columnIndexOrThrow45 = columnIndexOrThrow45;
                    note.setNoteParmString4(cursorQuery.isNull(columnIndexOrThrow45) ? null : cursorQuery.getString(columnIndexOrThrow45));
                    columnIndexOrThrow46 = columnIndexOrThrow46;
                    note.setNoteParmString5(cursorQuery.isNull(columnIndexOrThrow46) ? null : cursorQuery.getString(columnIndexOrThrow46));
                    arrayList.add(note);
                    columnIndexOrThrow11 = i9;
                    columnIndexOrThrow17 = i8;
                    columnIndexOrThrow24 = i16;
                    columnIndexOrThrow41 = i32;
                    columnIndexOrThrow42 = i33;
                    columnIndexOrThrow27 = i19;
                    columnIndexOrThrow2 = i7;
                    columnIndexOrThrow16 = i6;
                    columnIndexOrThrow23 = i15;
                    columnIndexOrThrow12 = i4;
                    columnIndexOrThrow26 = i18;
                    i = i3;
                    columnIndexOrThrow15 = i5;
                    columnIndexOrThrow18 = i10;
                    columnIndexOrThrow = columnIndexOrThrow;
                    columnIndexOrThrow25 = i17;
                    columnIndexOrThrow13 = i2;
                    columnIndexOrThrow33 = i24;
                    columnIndexOrThrow32 = i23;
                }
                cursorQuery.close();
                roomSQLiteQuery.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.zui.notes.data.source.db.dao.NoteDao
    public int getAllCount() {
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT count(*) FROM notes_v2", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            return cursorQuery.moveToFirst() ? cursorQuery.getInt(0) : 0;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    @Override // com.zui.notes.data.source.db.dao.NoteDao
    public List<Note> searchByKeyword(final String text) throws Throwable {
        RoomSQLiteQuery roomSQLiteQuery;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT * FROM notes_v2 where  plain like ? ", 1);
        if (text == null) {
            roomSQLiteQueryAcquire.bindNull(1);
        } else {
            roomSQLiteQueryAcquire.bindString(1, text);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            int columnIndexOrThrow = CursorUtil.getColumnIndexOrThrow(cursorQuery, "_id");
            int columnIndexOrThrow2 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.UUID);
            int columnIndexOrThrow3 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "title");
            int columnIndexOrThrow4 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.SUMMARY);
            int columnIndexOrThrow5 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.PLAIN);
            int columnIndexOrThrow6 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.FIRST_IMG);
            int columnIndexOrThrow7 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "data");
            int columnIndexOrThrow8 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.INK_FOLDER);
            int columnIndexOrThrow9 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.INK_FILES);
            int columnIndexOrThrow10 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "img_folder");
            int columnIndexOrThrow11 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IMG_FILES);
            int columnIndexOrThrow12 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.VOICE_FOLDER);
            int columnIndexOrThrow13 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.VOICE_FILES);
            int columnIndexOrThrow14 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.CREATED_TIME);
            roomSQLiteQuery = roomSQLiteQueryAcquire;
            try {
                int columnIndexOrThrow15 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.MODIFIED_TIME);
                int columnIndexOrThrow16 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.ALERTED_TIME);
                int columnIndexOrThrow17 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.PEN_SIZE);
                int columnIndexOrThrow18 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AUTO_SHAPE_PEN_SIZE);
                int columnIndexOrThrow19 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.WATER_PEN_SIZE);
                int columnIndexOrThrow20 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.PEN_TYPE);
                int columnIndexOrThrow21 = CursorUtil.getColumnIndexOrThrow(cursorQuery, "pen_color");
                int columnIndexOrThrow22 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.WATER_PEN_COLOR);
                int columnIndexOrThrow23 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AUTO_SHAPE_COLOR);
                int columnIndexOrThrow24 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.RUBBER_TYPE);
                int columnIndexOrThrow25 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.RUBBER_SIZE);
                int columnIndexOrThrow26 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IS_DARK);
                int columnIndexOrThrow27 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.FOLDER_ID);
                int columnIndexOrThrow28 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IS_UPLOAD);
                int columnIndexOrThrow29 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_ID);
                int columnIndexOrThrow30 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_TIME);
                int columnIndexOrThrow31 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_TYPE);
                int columnIndexOrThrow32 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_STATUS);
                int columnIndexOrThrow33 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.AI_NOTES_IMAGE);
                int columnIndexOrThrow34 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.IS_MEMO_SOURCE);
                int columnIndexOrThrow35 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_TYPE);
                int columnIndexOrThrow36 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.GRAFFITI_MODE);
                int columnIndexOrThrow37 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_1);
                int columnIndexOrThrow38 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_2);
                int columnIndexOrThrow39 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_3);
                int columnIndexOrThrow40 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_4);
                int columnIndexOrThrow41 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_INT_5);
                int columnIndexOrThrow42 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_1);
                int columnIndexOrThrow43 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_2);
                int columnIndexOrThrow44 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_3);
                int columnIndexOrThrow45 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_4);
                int columnIndexOrThrow46 = CursorUtil.getColumnIndexOrThrow(cursorQuery, Note.Columns.NOTE_PARM_STRING_5);
                int i = columnIndexOrThrow14;
                ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                while (cursorQuery.moveToNext()) {
                    Note note = new Note();
                    note.setId(cursorQuery.isNull(columnIndexOrThrow) ? null : Long.valueOf(cursorQuery.getLong(columnIndexOrThrow)));
                    note.setUuid(cursorQuery.isNull(columnIndexOrThrow2) ? null : cursorQuery.getString(columnIndexOrThrow2));
                    note.setTitle(cursorQuery.isNull(columnIndexOrThrow3) ? null : cursorQuery.getString(columnIndexOrThrow3));
                    note.setSummary(cursorQuery.isNull(columnIndexOrThrow4) ? null : cursorQuery.getString(columnIndexOrThrow4));
                    note.setPlain(cursorQuery.isNull(columnIndexOrThrow5) ? null : cursorQuery.getString(columnIndexOrThrow5));
                    note.setFirstImg(cursorQuery.isNull(columnIndexOrThrow6) ? null : cursorQuery.getString(columnIndexOrThrow6));
                    note.setData(cursorQuery.isNull(columnIndexOrThrow7) ? null : cursorQuery.getString(columnIndexOrThrow7));
                    note.setInkFolder(cursorQuery.isNull(columnIndexOrThrow8) ? null : cursorQuery.getString(columnIndexOrThrow8));
                    note.setInkFiles(cursorQuery.isNull(columnIndexOrThrow9) ? null : cursorQuery.getString(columnIndexOrThrow9));
                    note.setImgFolder(cursorQuery.isNull(columnIndexOrThrow10) ? null : cursorQuery.getString(columnIndexOrThrow10));
                    note.setImgFiles(cursorQuery.isNull(columnIndexOrThrow11) ? null : cursorQuery.getString(columnIndexOrThrow11));
                    note.setVoiceFolder(cursorQuery.isNull(columnIndexOrThrow12) ? null : cursorQuery.getString(columnIndexOrThrow12));
                    note.setVoiceFiles(cursorQuery.isNull(columnIndexOrThrow13) ? null : cursorQuery.getString(columnIndexOrThrow13));
                    int i2 = columnIndexOrThrow12;
                    int i3 = i;
                    int i4 = columnIndexOrThrow11;
                    note.setCreatedTime(cursorQuery.getLong(i3));
                    int i5 = columnIndexOrThrow15;
                    int i6 = columnIndexOrThrow13;
                    note.setModifiedTime(cursorQuery.getLong(i5));
                    int i7 = columnIndexOrThrow2;
                    int i8 = columnIndexOrThrow16;
                    int i9 = columnIndexOrThrow3;
                    note.setAlertedTime(cursorQuery.getLong(i8));
                    int i10 = columnIndexOrThrow17;
                    note.setPenSize(cursorQuery.getInt(i10));
                    int i11 = columnIndexOrThrow18;
                    note.setAutoShapePenSize(cursorQuery.getInt(i11));
                    int i12 = columnIndexOrThrow19;
                    note.setWaterPenSize(cursorQuery.getInt(i12));
                    columnIndexOrThrow19 = i12;
                    int i13 = columnIndexOrThrow20;
                    note.setPenType(cursorQuery.getInt(i13));
                    columnIndexOrThrow20 = i13;
                    int i14 = columnIndexOrThrow21;
                    note.setPenColor(cursorQuery.getInt(i14));
                    columnIndexOrThrow21 = i14;
                    int i15 = columnIndexOrThrow22;
                    note.setWaterPenColor(cursorQuery.getInt(i15));
                    columnIndexOrThrow22 = i15;
                    int i16 = columnIndexOrThrow23;
                    note.setAutoShapeColor(cursorQuery.getInt(i16));
                    int i17 = columnIndexOrThrow24;
                    note.setRubberType(cursorQuery.getLong(i17));
                    int i18 = columnIndexOrThrow25;
                    note.setRubberSize(cursorQuery.getLong(i18));
                    int i19 = columnIndexOrThrow26;
                    note.setDark(cursorQuery.getInt(i19) != 0);
                    int i20 = columnIndexOrThrow27;
                    note.setFolderId(cursorQuery.getInt(i20));
                    int i21 = columnIndexOrThrow28;
                    columnIndexOrThrow28 = i21;
                    note.setUpload(cursorQuery.getInt(i21) != 0);
                    columnIndexOrThrow29 = columnIndexOrThrow29;
                    note.setAiNotesId(cursorQuery.isNull(columnIndexOrThrow29) ? null : cursorQuery.getString(columnIndexOrThrow29));
                    int i22 = columnIndexOrThrow30;
                    note.setAiNotesTime(cursorQuery.getInt(i22));
                    columnIndexOrThrow30 = i22;
                    int i23 = columnIndexOrThrow31;
                    note.setAiNotesType(cursorQuery.getInt(i23));
                    columnIndexOrThrow31 = i23;
                    int i24 = columnIndexOrThrow32;
                    note.setAiNoteStatus(cursorQuery.getInt(i24));
                    int i25 = columnIndexOrThrow33;
                    note.setAiNotesImage(cursorQuery.isNull(i25) ? null : cursorQuery.getString(i25));
                    int i26 = columnIndexOrThrow34;
                    columnIndexOrThrow34 = i26;
                    note.setMemoSource(cursorQuery.getInt(i26) != 0);
                    int i27 = columnIndexOrThrow35;
                    note.setNoteType(cursorQuery.getInt(i27));
                    columnIndexOrThrow35 = i27;
                    int i28 = columnIndexOrThrow36;
                    note.setGraffitiMode(cursorQuery.getInt(i28));
                    columnIndexOrThrow36 = i28;
                    int i29 = columnIndexOrThrow37;
                    note.setNoteParmInt1(cursorQuery.getInt(i29));
                    columnIndexOrThrow37 = i29;
                    int i30 = columnIndexOrThrow38;
                    note.setNoteParmInt2(cursorQuery.getInt(i30));
                    columnIndexOrThrow38 = i30;
                    int i31 = columnIndexOrThrow39;
                    note.setNoteParmInt3(cursorQuery.getInt(i31));
                    columnIndexOrThrow39 = i31;
                    int i32 = columnIndexOrThrow40;
                    note.setNoteParmInt4(cursorQuery.getInt(i32));
                    columnIndexOrThrow40 = i32;
                    int i33 = columnIndexOrThrow41;
                    note.setNoteParmInt5(cursorQuery.getInt(i33));
                    int i34 = columnIndexOrThrow42;
                    note.setNoteParmString1(cursorQuery.isNull(i34) ? null : cursorQuery.getString(i34));
                    columnIndexOrThrow43 = columnIndexOrThrow43;
                    note.setNoteParmString2(cursorQuery.isNull(columnIndexOrThrow43) ? null : cursorQuery.getString(columnIndexOrThrow43));
                    columnIndexOrThrow44 = columnIndexOrThrow44;
                    note.setNoteParmString3(cursorQuery.isNull(columnIndexOrThrow44) ? null : cursorQuery.getString(columnIndexOrThrow44));
                    columnIndexOrThrow45 = columnIndexOrThrow45;
                    note.setNoteParmString4(cursorQuery.isNull(columnIndexOrThrow45) ? null : cursorQuery.getString(columnIndexOrThrow45));
                    columnIndexOrThrow46 = columnIndexOrThrow46;
                    note.setNoteParmString5(cursorQuery.isNull(columnIndexOrThrow46) ? null : cursorQuery.getString(columnIndexOrThrow46));
                    arrayList.add(note);
                    columnIndexOrThrow41 = i33;
                    columnIndexOrThrow = columnIndexOrThrow;
                    columnIndexOrThrow42 = i34;
                    columnIndexOrThrow11 = i4;
                    i = i3;
                    columnIndexOrThrow17 = i10;
                    columnIndexOrThrow13 = i6;
                    columnIndexOrThrow15 = i5;
                    columnIndexOrThrow18 = i11;
                    columnIndexOrThrow25 = i18;
                    columnIndexOrThrow12 = i2;
                    columnIndexOrThrow26 = i19;
                    columnIndexOrThrow2 = i7;
                    columnIndexOrThrow24 = i17;
                    columnIndexOrThrow27 = i20;
                    columnIndexOrThrow3 = i9;
                    columnIndexOrThrow16 = i8;
                    columnIndexOrThrow23 = i16;
                    columnIndexOrThrow33 = i25;
                    columnIndexOrThrow32 = i24;
                }
                cursorQuery.close();
                roomSQLiteQuery.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorQuery.close();
                roomSQLiteQuery.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            roomSQLiteQuery = roomSQLiteQueryAcquire;
        }
    }

    @Override // com.zui.notes.data.source.db.dao.NoteDao
    public int deleteByIds(final List<Long> ids) {
        this.__db.assertNotSuspendingTransaction();
        StringBuilder sbNewStringBuilder = StringUtil.newStringBuilder();
        sbNewStringBuilder.append("DELETE FROM notes_v2 WHERE _id IN (");
        StringUtil.appendPlaceholders(sbNewStringBuilder, ids.size());
        sbNewStringBuilder.append(")");
        SupportSQLiteStatement supportSQLiteStatementCompileStatement = this.__db.compileStatement(sbNewStringBuilder.toString());
        int i = 1;
        for (Long l : ids) {
            if (l == null) {
                supportSQLiteStatementCompileStatement.bindNull(i);
            } else {
                supportSQLiteStatementCompileStatement.bindLong(i, l.longValue());
            }
            i++;
        }
        this.__db.beginTransaction();
        try {
            int iExecuteUpdateDelete = supportSQLiteStatementCompileStatement.executeUpdateDelete();
            this.__db.setTransactionSuccessful();
            return iExecuteUpdateDelete;
        } finally {
            this.__db.endTransaction();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }
}
