package com.zui.notes.data.repository;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.source.db.dao.NoteDao;
import com.zui.notes.main.common.global.Constants;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DbRepositoryImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Singleton
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0016\u0010\r\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u0006H\u0016J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\fH\u0016J \u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006H\u0016J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\b2\u0006\u0010\u001c\u001a\u00020\fH\u0016J\n\u0010\u001d\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000fH\u0016J\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000fH\u0016J\u0010\u0010 \u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\bH\u0016J!\u0010!\u001a\u00020\"2\u0012\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0#\"\u00020\bH\u0016¢\u0006\u0002\u0010$J\u0018\u0010%\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f2\u0006\u0010&\u001a\u00020\fH\u0016J\u0010\u0010'\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/zui/notes/data/repository/DbRepositoryImpl;", "Lcom/zui/notes/data/repository/DbRepository;", "dao", "Lcom/zui/notes/data/source/db/dao/NoteDao;", "(Lcom/zui/notes/data/source/db/dao/NoteDao;)V", RequestParameters.SUBRESOURCE_DELETE, "", "note", "Lcom/zui/notes/data/entity/Note;", "deleteAll", "deleteById", NoteBigDataEvent.ID, "", "deleteByIds", "ids", "", "", "deleteByUuid", "getAll", "getAllCount", "getById", "getByKey", "key", "value", "getByLimit", "start", Constants.LOCATION_END, "getByUuid", Note.Columns.UUID, "getLatestNoteInfo", "getLatestTenNoteInfo", "getNoteByUuids", "insert", "insertAll", "", "", "([Lcom/zui/notes/data/entity/Note;)V", "searchByKeyword", "text", "update", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DbRepositoryImpl implements DbRepository {
    private final NoteDao dao;

    @Inject
    public DbRepositoryImpl(NoteDao dao) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        this.dao = dao;
    }

    @Override // com.zui.notes.data.repository.DbRepository
    public long insert(Note note) {
        Intrinsics.checkNotNullParameter(note, "note");
        return this.dao.insert(note);
    }

    @Override // com.zui.notes.data.repository.DbRepository
    public void insertAll(Note... note) {
        Intrinsics.checkNotNullParameter(note, "note");
        this.dao.insertAll((Note[]) Arrays.copyOf(note, note.length));
    }

    @Override // com.zui.notes.data.repository.DbRepository
    public int delete(Note note) {
        Intrinsics.checkNotNullParameter(note, "note");
        return this.dao.delete(note);
    }

    @Override // com.zui.notes.data.repository.DbRepository
    public int deleteById(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.dao.deleteById(id);
    }

    @Override // com.zui.notes.data.repository.DbRepository
    public int deleteByUuid(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.dao.deleteByUuid(id);
    }

    @Override // com.zui.notes.data.repository.DbRepository
    public int deleteAll() {
        return this.dao.deleteAll();
    }

    @Override // com.zui.notes.data.repository.DbRepository
    public int deleteByIds(List<Long> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return this.dao.deleteByIds(ids);
    }

    @Override // com.zui.notes.data.repository.DbRepository
    public int update(Note note) {
        Intrinsics.checkNotNullParameter(note, "note");
        return this.dao.update(note);
    }

    @Override // com.zui.notes.data.repository.DbRepository
    public List<Note> getAll() {
        return this.dao.getAll();
    }

    @Override // com.zui.notes.data.repository.DbRepository
    public List<Note> getNoteByUuids(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return this.dao.getNoteByUuids(ids);
    }

    @Override // com.zui.notes.data.repository.DbRepository
    public Note getById(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.dao.getById(id);
    }

    @Override // com.zui.notes.data.repository.DbRepository
    public Note getByUuid(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return this.dao.getByUuid(uuid);
    }

    @Override // com.zui.notes.data.repository.DbRepository
    public Note getLatestNoteInfo() {
        return this.dao.getLatestNoteInfo();
    }

    @Override // com.zui.notes.data.repository.DbRepository
    public List<Note> getLatestTenNoteInfo() {
        return this.dao.getLatestTenNoteInfo();
    }

    @Override // com.zui.notes.data.repository.DbRepository
    public List<Note> searchByKeyword(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        return this.dao.searchByKeyword("%%" + text + "%%");
    }

    @Override // com.zui.notes.data.repository.DbRepository
    public List<Note> getByLimit(int start, int end) {
        return this.dao.getByLimit(start, end);
    }

    @Override // com.zui.notes.data.repository.DbRepository
    public int getAllCount() {
        return this.dao.getAllCount();
    }

    @Override // com.zui.notes.data.repository.DbRepository
    public Note getByKey(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        return this.dao.getByKey(key, value);
    }
}
