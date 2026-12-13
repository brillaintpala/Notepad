package com.zui.notes.data.source.db.dao;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import com.zui.notes.data.entity.OldNote;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class OldNoteDao_Impl implements OldNoteDao {
    private final RoomDatabase __db;
    private final SharedSQLiteStatement __preparedStmtOfDeleteById;

    public OldNoteDao_Impl(RoomDatabase __db) {
        this.__db = __db;
        this.__preparedStmtOfDeleteById = new SharedSQLiteStatement(__db) { // from class: com.zui.notes.data.source.db.dao.OldNoteDao_Impl.1
            @Override // androidx.room.SharedSQLiteStatement
            public String createQuery() {
                return "DELETE FROM notes WHERE _id=?";
            }
        };
    }

    @Override // com.zui.notes.data.source.db.dao.OldNoteDao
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

    @Override // com.zui.notes.data.source.db.dao.OldNoteDao
    public List<OldNote> getAll() {
        Boolean boolValueOf;
        RoomSQLiteQuery roomSQLiteQueryAcquire = RoomSQLiteQuery.acquire("SELECT `notes`.`_id` AS `_id`, `notes`.`title` AS `title`, `notes`.`body` AS `body`, `notes`.`createdTime` AS `createdTime`, `notes`.`modifiedTime` AS `modifiedTime`, `notes`.`isUpload` AS `isUpload`, `notes`.`firstPicPath` AS `firstPicPath` FROM notes order by modifiedTime desc", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorQuery = DBUtil.query(this.__db, roomSQLiteQueryAcquire, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                OldNote oldNote = new OldNote();
                oldNote.set_id(cursorQuery.getLong(0));
                boolean z = true;
                oldNote.setTitle(cursorQuery.isNull(1) ? null : cursorQuery.getString(1));
                oldNote.setBody(cursorQuery.isNull(2) ? null : cursorQuery.getString(2));
                oldNote.setCreatedTime(cursorQuery.isNull(3) ? null : Long.valueOf(cursorQuery.getLong(3)));
                oldNote.setModifiedTime(cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4)));
                Integer numValueOf = cursorQuery.isNull(5) ? null : Integer.valueOf(cursorQuery.getInt(5));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    if (numValueOf.intValue() == 0) {
                        z = false;
                    }
                    boolValueOf = Boolean.valueOf(z);
                }
                oldNote.setUpload(boolValueOf);
                oldNote.setFirstPicPath(cursorQuery.isNull(6) ? null : cursorQuery.getString(6));
                arrayList.add(oldNote);
            }
            return arrayList;
        } finally {
            cursorQuery.close();
            roomSQLiteQueryAcquire.release();
        }
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.emptyList();
    }
}
