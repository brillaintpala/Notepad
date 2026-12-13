package com.zui.notes.data.source.db.dao;

import android.database.Cursor;
import androidx.room.CoroutinesRoom;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.DBUtil;
import com.zui.notes.data.entity.MemoNote;
import com.zui.notes.data.source.db.converter.MemoNoteTypeConverter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes2.dex */
public final class MemoNoteDao_Impl implements MemoNoteDao {
    private final RoomDatabase __db;

    public MemoNoteDao_Impl(RoomDatabase __db) {
        this.__db = __db;
    }

    @Override // com.zui.notes.data.source.db.dao.MemoNoteDao
    public Object getAll(final Continuation<? super List<? extends MemoNote>> continuation) {
        final RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT `note`.`note_id` AS `note_id`, `note`.`note_title` AS `note_title`, `note`.`note_text` AS `note_text`, `note`.`thumb_path` AS `thumb_path`, `note`.`is_pinned` AS `is_pinned`, `note`.`pen_write` AS `pen_write`, `note`.`ent_path` AS `ent_path`, `note`.`is_deleted` AS `is_deleted`, `note`.`is_synced` AS `is_synced`, `note`.`image_path` AS `image_path`, `note`.`show_rect` AS `show_rect`, `note`.`create_time` AS `create_time`, `note`.`update_time` AS `update_time`, `note`.`screen_ori` AS `screen_ori`, `note`.`has_hover` AS `has_hover`, `note`.`prcogniton_graffiti` AS `prcogniton_graffiti`, `note`.`is_darkmode` AS `is_darkmode`, `note`.`note_hovertext` AS `note_hovertext`, `note`.`note_pentype` AS `note_pentype`, `note`.`note_pensize` AS `note_pensize`, `note`.`note_pencolor` AS `note_pencolor`, `note`.`note_marksize` AS `note_marksize`, `note`.`note_markcolor` AS `note_markcolor`, `note`.`note_rubbertype` AS `note_rubbertype`, `note`.`note_rubbersize` AS `note_rubbersize`, `note`.`auto_save` AS `auto_save`, `note`.`all_text` AS `all_text` FROM note  WHERE is_deleted=0 ORDER BY is_pinned DESC,MAX(create_time,update_time) DESC", 0);
        return CoroutinesRoom.execute(this.__db, false, DBUtil.createCancellationSignal(), new Callable<List<? extends MemoNote>>() { // from class: com.zui.notes.data.source.db.dao.MemoNoteDao_Impl.1
            @Override // java.util.concurrent.Callable
            public List<? extends MemoNote> call() throws Exception {
                Cursor cursorQuery = DBUtil.query(MemoNoteDao_Impl.this.__db, roomSQLiteQueryAcquire, false, null);
                try {
                    ArrayList arrayList = new ArrayList(cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        MemoNote memoNote = new MemoNote();
                        memoNote.uid = cursorQuery.getLong(0);
                        boolean z = true;
                        if (cursorQuery.isNull(1)) {
                            memoNote.title = null;
                        } else {
                            memoNote.title = cursorQuery.getString(1);
                        }
                        if (cursorQuery.isNull(2)) {
                            memoNote.textContent = null;
                        } else {
                            memoNote.textContent = cursorQuery.getString(2);
                        }
                        if (cursorQuery.isNull(3)) {
                            memoNote.thumbPath = null;
                        } else {
                            memoNote.thumbPath = cursorQuery.getString(3);
                        }
                        memoNote.isPinned = cursorQuery.getInt(4) != 0;
                        if (cursorQuery.isNull(5)) {
                            memoNote.penWrite = null;
                        } else {
                            memoNote.penWrite = cursorQuery.getString(5);
                        }
                        if (cursorQuery.isNull(6)) {
                            memoNote.entPath = null;
                        } else {
                            memoNote.entPath = cursorQuery.getString(6);
                        }
                        memoNote.isDeleted = cursorQuery.getInt(7) != 0;
                        memoNote.isSynced = cursorQuery.getInt(8) != 0;
                        if (cursorQuery.isNull(9)) {
                            memoNote.imagePath = null;
                        } else {
                            memoNote.imagePath = cursorQuery.getString(9);
                        }
                        memoNote.showRect = MemoNoteTypeConverter.stringToRect(cursorQuery.isNull(10) ? null : cursorQuery.getString(10));
                        memoNote.createTime = cursorQuery.getLong(11);
                        memoNote.updateTime = cursorQuery.getLong(12);
                        memoNote.screenOri = cursorQuery.getInt(13);
                        memoNote.hasHover = cursorQuery.getInt(14) != 0;
                        if (cursorQuery.isNull(15)) {
                            memoNote.textGraffiti = null;
                        } else {
                            memoNote.textGraffiti = cursorQuery.getString(15);
                        }
                        memoNote.darkMode = cursorQuery.getInt(16) != 0;
                        if (cursorQuery.isNull(17)) {
                            memoNote.hoverText = null;
                        } else {
                            memoNote.hoverText = cursorQuery.getString(17);
                        }
                        memoNote.penType = cursorQuery.getInt(18);
                        memoNote.penSize = cursorQuery.getInt(19);
                        memoNote.penColor = cursorQuery.getInt(20);
                        memoNote.markSize = cursorQuery.getInt(21);
                        memoNote.markColor = cursorQuery.getInt(22);
                        memoNote.rubberType = cursorQuery.getInt(23);
                        memoNote.rubberSize = cursorQuery.getInt(24);
                        if (cursorQuery.getInt(25) == 0) {
                            z = false;
                        }
                        memoNote.autoSave = z;
                        if (cursorQuery.isNull(26)) {
                            memoNote.allText = null;
                        } else {
                            memoNote.allText = cursorQuery.getString(26);
                        }
                        arrayList.add(memoNote);
                    }
                    return arrayList;
                } finally {
                    cursorQuery.close();
                    roomSQLiteQueryAcquire.release();
                }
            }
        }, continuation);
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }
}
