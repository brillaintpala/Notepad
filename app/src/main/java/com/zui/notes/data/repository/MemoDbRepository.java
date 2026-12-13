package com.zui.notes.data.repository;

import com.zui.notes.data.entity.MemoNote;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MemoDbRepository.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006"}, d2 = {"Lcom/zui/notes/data/repository/MemoDbRepository;", "", "getAll", "", "Lcom/zui/notes/data/entity/MemoNote;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface MemoDbRepository {
    Object getAll(Continuation<? super List<? extends MemoNote>> continuation);
}
