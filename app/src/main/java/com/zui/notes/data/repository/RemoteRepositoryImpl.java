package com.zui.notes.data.repository;

import com.zui.notes.data.entity.ConfigResponse;
import com.zui.notes.data.source.remote.RemoteService;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RemoteRepositoryImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Singleton
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/zui/notes/data/repository/RemoteRepositoryImpl;", "Lcom/zui/notes/data/repository/RemoteRepository;", "service", "Lcom/zui/notes/data/source/remote/RemoteService;", "(Lcom/zui/notes/data/source/remote/RemoteService;)V", "config", "Lcom/zui/notes/data/entity/ConfigResponse;", "name", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RemoteRepositoryImpl implements RemoteRepository {
    private final RemoteService service;

    @Inject
    public RemoteRepositoryImpl(RemoteService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.service = service;
    }

    @Override // com.zui.notes.data.repository.RemoteRepository
    public Object config(String str, Continuation<? super ConfigResponse> continuation) {
        return this.service.config(str, continuation);
    }
}
