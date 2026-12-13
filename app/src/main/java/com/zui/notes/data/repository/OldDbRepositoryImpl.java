package com.zui.notes.data.repository;

import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.data.entity.OldNote;
import com.zui.notes.data.source.db.dao.OldNoteDao;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OldDbRepositoryImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Singleton
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/zui/notes/data/repository/OldDbRepositoryImpl;", "Lcom/zui/notes/data/repository/OldDbRepository;", "dao", "Lcom/zui/notes/data/source/db/dao/OldNoteDao;", "(Lcom/zui/notes/data/source/db/dao/OldNoteDao;)V", "deleteById", "", NoteBigDataEvent.ID, "", "getAll", "", "Lcom/zui/notes/data/entity/OldNote;", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class OldDbRepositoryImpl implements OldDbRepository {
    private final OldNoteDao dao;

    @Inject
    public OldDbRepositoryImpl(OldNoteDao dao) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        this.dao = dao;
    }

    @Override // com.zui.notes.data.repository.OldDbRepository
    public int deleteById(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.dao.deleteById(id);
    }

    @Override // com.zui.notes.data.repository.OldDbRepository
    public List<OldNote> getAll() {
        return this.dao.getAll();
    }
}
