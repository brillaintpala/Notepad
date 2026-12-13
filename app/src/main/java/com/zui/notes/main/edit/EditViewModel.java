package com.zui.notes.main.edit;

import android.content.Context;
import android.content.Intent;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.main.utils.ApplicationContext;
import com.zui.notes.main.utils.MainDataUtils;
import com.zui.notes.main.widget.widget.NotesListWidgetDeal;
import com.zui.notes.utils.Logger;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: EditViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001c\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u000b\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\bJ\u0006\u0010\u0014\u001a\u00020\u000eR\u001d\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/zui/notes/main/edit/EditViewModel;", "Landroidx/lifecycle/ViewModel;", "dbRepository", "Lcom/zui/notes/data/repository/DbRepository;", "(Lcom/zui/notes/data/repository/DbRepository;)V", "allNotesLD", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/zui/notes/data/entity/Note;", "getAllNotesLD", "()Landroidx/lifecycle/MutableLiveData;", "insertNote", "getInsertNote", "deleteNoteByIds", "", "ids", "", "context", "Landroid/content/Context;", "note", "queryAllNote", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class EditViewModel extends ViewModel {
    private final MutableLiveData<List<Note>> allNotesLD;
    private final DbRepository dbRepository;
    private final MutableLiveData<Note> insertNote;

    @Inject
    public EditViewModel(DbRepository dbRepository) {
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        this.dbRepository = dbRepository;
        this.insertNote = new MutableLiveData<>();
        this.allNotesLD = new MutableLiveData<>();
    }

    public final MutableLiveData<Note> getInsertNote() {
        return this.insertNote;
    }

    public final MutableLiveData<List<Note>> getAllNotesLD() {
        return this.allNotesLD;
    }

    /* JADX INFO: renamed from: com.zui.notes.main.edit.EditViewModel$insertNote$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EditViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.edit.EditViewModel$insertNote$1", f = "EditViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00621 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Note $note;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00621(Note note, Continuation<? super C00621> continuation) {
            super(2, continuation);
            this.$note = note;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EditViewModel.this.new C00621(this.$note, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00621) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            long jInsert = EditViewModel.this.dbRepository.insert(this.$note);
            if (jInsert > 0) {
                this.$note.setId(Boxing.boxLong(jInsert));
            } else {
                this.$note.setUuid("");
            }
            EditViewModel.this.getInsertNote().postValue(this.$note);
            return Unit.INSTANCE;
        }
    }

    public final void insertNote(Note note) {
        Intrinsics.checkNotNullParameter(note, "note");
        Logger.d("insertNote note.uuid: " + note.getUuid());
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C00621(note, null), 3, null);
    }

    /* JADX INFO: renamed from: com.zui.notes.main.edit.EditViewModel$queryAllNote$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: EditViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.edit.EditViewModel$queryAllNote$1", f = "EditViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00631 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C00631(Continuation<? super C00631> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EditViewModel.this.new C00631(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00631) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            EditViewModel.this.getAllNotesLD().postValue(MainDataUtils.getAllNotesInfo(EditViewModel.this.dbRepository));
            return Unit.INSTANCE;
        }
    }

    public final void queryAllNote() {
        Logger.d("queryAllNote...");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C00631(null), 3, null);
        NotesListWidgetDeal.sendNotesChangedBroadcast(ApplicationContext.INSTANCE.getContext());
    }

    /* JADX INFO: renamed from: com.zui.notes.main.edit.EditViewModel$deleteNoteByIds$1, reason: invalid class name */
    /* JADX INFO: compiled from: EditViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.edit.EditViewModel$deleteNoteByIds$1", f = "EditViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ List<Long> $ids;
        int label;
        final /* synthetic */ EditViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(List<Long> list, EditViewModel editViewModel, Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$ids = list;
            this.this$0 = editViewModel;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$ids, this.this$0, this.$context, continuation);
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
            if (!this.$ids.isEmpty()) {
                this.this$0.dbRepository.deleteByIds(this.$ids);
                this.$context.sendBroadcast(new Intent("com.zui.notes.UPDATE_LIST"), "com.zui.notes.broadcast_PERMISSION");
            }
            return Unit.INSTANCE;
        }
    }

    public final void deleteNoteByIds(List<Long> ids, Context context) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(ids, this, context, null), 2, null);
        NotesListWidgetDeal.sendNotesChangedBroadcast(ApplicationContext.INSTANCE.getContext());
    }
}
