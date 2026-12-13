package com.zui.notes.data.repository;

import com.zui.notes.data.entity.MemoNote;
import com.zui.notes.data.source.db.dao.MemoNoteDao;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MemoDbRepositoryImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Singleton
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\bR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"Lcom/zui/notes/data/repository/MemoDbRepositoryImpl;", "Lcom/zui/notes/data/repository/MemoDbRepository;", "dao", "Lcom/zui/notes/data/source/db/dao/MemoNoteDao;", "(Lcom/zui/notes/data/source/db/dao/MemoNoteDao;)V", "getAll", "", "Lcom/zui/notes/data/entity/MemoNote;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MemoDbRepositoryImpl implements MemoDbRepository {
    private final MemoNoteDao dao;

    @Inject
    public MemoDbRepositoryImpl(MemoNoteDao memoNoteDao) {
        this.dao = memoNoteDao;
    }

    @Override // com.zui.notes.data.repository.MemoDbRepository
    public Object getAll(Continuation<? super List<? extends MemoNote>> continuation) {
        MemoNoteDao memoNoteDao = this.dao;
        if (memoNoteDao != null) {
            return memoNoteDao.getAll(continuation);
        }
        return null;
    }
}
