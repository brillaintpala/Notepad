package com.zui.notes.data.source.db.dao;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.data.entity.Note;
import com.zui.notes.main.common.global.Constants;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: NoteDao.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\b\u0010\u0006\u001a\u00020\u0003H'J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH'J\u0016\u0010\n\u001a\u00020\u00032\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH'J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\tH'J\u0010\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fH'J\b\u0010\u0011\u001a\u00020\u0003H'J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\tH'J\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\tH'J \u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f2\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u0003H'J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\tH'J\n\u0010\u001a\u001a\u0004\u0018\u00010\u0005H'J\u0010\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fH'J\u001e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\fH'J\u0010\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u0005H'J!\u0010\u001e\u001a\u00020\u001f2\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050 \"\u00020\u0005H'¢\u0006\u0002\u0010!J\u0018\u0010\"\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f2\u0006\u0010#\u001a\u00020\tH'J!\u0010$\u001a\u00020\u00032\u0012\u0010\u0004\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050 \"\u00020\u0005H'¢\u0006\u0002\u0010%¨\u0006&"}, d2 = {"Lcom/zui/notes/data/source/db/dao/NoteDao;", "", RequestParameters.SUBRESOURCE_DELETE, "", "note", "Lcom/zui/notes/data/entity/Note;", "deleteAll", "deleteById", NoteBigDataEvent.ID, "", "deleteByIds", "ids", "", "", "deleteByUuid", Note.Columns.UUID, "getAll", "getAllCount", "getById", "getByKey", "key", "value", "getByLimit", "start", Constants.LOCATION_END, "getByUuid", "getLatestNoteInfo", "getLatestTenNoteInfo", "getNoteByUuids", "insert", "insertAll", "", "", "([Lcom/zui/notes/data/entity/Note;)V", "searchByKeyword", "text", "update", "([Lcom/zui/notes/data/entity/Note;)I", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface NoteDao {
    int delete(Note note);

    int deleteAll();

    int deleteById(String id);

    int deleteByIds(List<Long> ids);

    int deleteByUuid(String uuid);

    List<Note> getAll();

    int getAllCount();

    Note getById(String id);

    Note getByKey(String key, String value);

    List<Note> getByLimit(int start, int end);

    Note getByUuid(String uuid);

    Note getLatestNoteInfo();

    List<Note> getLatestTenNoteInfo();

    List<Note> getNoteByUuids(List<String> ids);

    long insert(Note note);

    void insertAll(Note... note);

    List<Note> searchByKeyword(String text);

    int update(Note... note);
}
