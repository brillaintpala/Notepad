package com.zui.notes.data.repository;

import com.zui.notes.data.entity.ConfigResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: RemoteRepository.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"Lcom/zui/notes/data/repository/RemoteRepository;", "", "config", "Lcom/zui/notes/data/entity/ConfigResponse;", "name", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface RemoteRepository {
    Object config(String str, Continuation<? super ConfigResponse> continuation);
}
