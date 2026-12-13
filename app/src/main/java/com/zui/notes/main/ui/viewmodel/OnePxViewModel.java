package com.zui.notes.main.ui.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.utils.Logger;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: OnePxViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/zui/notes/main/ui/viewmodel/OnePxViewModel;", "Landroidx/lifecycle/ViewModel;", "dbRepository", "Lcom/zui/notes/data/repository/DbRepository;", "(Lcom/zui/notes/data/repository/DbRepository;)V", "insertUuid", "Landroidx/lifecycle/MutableLiveData;", "", "getInsertUuid", "()Landroidx/lifecycle/MutableLiveData;", "insertNote", "", "note", "Lcom/zui/notes/data/entity/Note;", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class OnePxViewModel extends ViewModel {
    private final DbRepository dbRepository;
    private final MutableLiveData<String> insertUuid;

    @Inject
    public OnePxViewModel(DbRepository dbRepository) {
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        this.dbRepository = dbRepository;
        this.insertUuid = new MutableLiveData<>();
    }

    public final MutableLiveData<String> getInsertUuid() {
        return this.insertUuid;
    }

    /* JADX INFO: renamed from: com.zui.notes.main.ui.viewmodel.OnePxViewModel$insertNote$1, reason: invalid class name */
    /* JADX INFO: compiled from: OnePxViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.ui.viewmodel.OnePxViewModel$insertNote$1", f = "OnePxViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Note $note;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Note note, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$note = note;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OnePxViewModel.this.new AnonymousClass1(this.$note, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            OnePxViewModel.this.getInsertUuid().postValue(OnePxViewModel.this.dbRepository.insert(this.$note) > 0 ? this.$note.getUuid() : "");
            return Unit.INSTANCE;
        }
    }

    public final void insertNote(Note note) {
        Intrinsics.checkNotNullParameter(note, "note");
        Logger.d("insertNote note.uuid: " + note.getUuid());
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(note, null), 3, null);
    }
}
