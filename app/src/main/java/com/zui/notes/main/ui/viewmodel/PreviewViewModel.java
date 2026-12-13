package com.zui.notes.main.ui.viewmodel;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.Spannable;
import android.widget.EditText;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.analyze.UeAnalyze;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.main.R;
import com.zui.notes.main.converter.ConvertJson2Span;
import com.zui.notes.main.converter.ConvertSpan2Json;
import com.zui.notes.main.edit.NoteMode;
import com.zui.notes.main.utils.ApplicationContext;
import com.zui.notes.main.utils.DialogManager;
import com.zui.notes.main.utils.NoteTaskExecutor;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.sync.cloud.IDataSync;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.PermissionLauncher;
import com.zui.notes.utils.ResUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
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
import zui.app.ActionDialog;

/* JADX INFO: compiled from: PreviewViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u0017\u001a\u00020\u0018J\u0016\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0015J8\u0010\u001c\u001a\u0014\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00150\u00122\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u001fJ\u000e\u0010!\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u0013J\u0006\u0010%\u001a\u00020\u0003J\u0006\u0010&\u001a\u00020\u0005J\u001e\u0010'\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u0015J0\u0010(\u001a\b\u0012\u0004\u0012\u00020#0)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00132\u0006\u0010.\u001a\u00020/H\u0002J\u000e\u00100\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u0013J,\u00101\u001a\u00020\u00182\"\u00102\u001a\u001e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#03j\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#`4H\u0002J8\u00105\u001a\u00020\u00182\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u0010*\u001a\u00020+2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00132\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209J8\u0010:\u001a\u00020\u00182\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u0010*\u001a\u00020+2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00132\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u000209J\u000e\u0010;\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u0013J\u0016\u0010;\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00132\u0006\u0010<\u001a\u00020\u000fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0010R/\u0010\u0011\u001a \u0012\u001c\u0012\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u00120\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010¨\u0006="}, d2 = {"Lcom/zui/notes/main/ui/viewmodel/PreviewViewModel;", "Landroidx/lifecycle/ViewModel;", "dbRepository", "Lcom/zui/notes/data/repository/DbRepository;", "dataSync", "Lcom/zui/notes/sync/cloud/IDataSync;", "(Lcom/zui/notes/data/repository/DbRepository;Lcom/zui/notes/sync/cloud/IDataSync;)V", "actionDialog", "Lzui/app/ActionDialog;", "getActionDialog", "()Lzui/app/ActionDialog;", "setActionDialog", "(Lzui/app/ActionDialog;)V", "isLoadingData", "Landroidx/lifecycle/MutableLiveData;", "", "()Landroidx/lifecycle/MutableLiveData;", "noteInfo", "Lkotlin/Triple;", "Lcom/zui/notes/data/entity/Note;", "Landroid/text/Spannable;", "Lcom/zui/notes/main/edit/NoteMode;", "getNoteInfo", "autoSync", "", "convertAiNoteData", "aiNote", "noteMode", "convertNoteData", "note", "width", "", "viewWidth", "deleteNote", Note.Columns.UUID, "", "doNotesUpdateModifyTimeError", "getDbRepository", "getIDataSync", "getNoteInfoById", "prepareShareItems", "", "editText", "Lcom/zui/notes/main/widget/NotesEditText;", "titleText", "Landroid/widget/EditText;", "activity", "Landroid/app/Activity;", "saveNote", "sendEvent", "shareMenu", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "shareNote", "permissionLauncher", "Lcom/zui/notes/utils/PermissionLauncher;", "context", "Landroid/content/Context;", "showShareDialog", "updateNote", "update", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PreviewViewModel extends ViewModel {
    private ActionDialog actionDialog;
    private final IDataSync dataSync;
    private final DbRepository dbRepository;
    private final MutableLiveData<Boolean> isLoadingData;
    private final MutableLiveData<Triple<Note, Spannable, NoteMode>> noteInfo;

    @Inject
    public PreviewViewModel(DbRepository dbRepository, IDataSync dataSync) {
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        Intrinsics.checkNotNullParameter(dataSync, "dataSync");
        this.dbRepository = dbRepository;
        this.dataSync = dataSync;
        this.noteInfo = new MutableLiveData<>();
        this.isLoadingData = new MutableLiveData<>();
    }

    public final MutableLiveData<Triple<Note, Spannable, NoteMode>> getNoteInfo() {
        return this.noteInfo;
    }

    public final MutableLiveData<Boolean> isLoadingData() {
        return this.isLoadingData;
    }

    /* JADX INFO: renamed from: com.zui.notes.main.ui.viewmodel.PreviewViewModel$getNoteInfoById$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PreviewViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.ui.viewmodel.PreviewViewModel$getNoteInfoById$1", f = "PreviewViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00811 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $uuid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00811(String str, Continuation<? super C00811> continuation) {
            super(2, continuation);
            this.$uuid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PreviewViewModel.this.new C00811(this.$uuid, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00811) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PreviewViewModel.this.isLoadingData().postValue(Boxing.boxBoolean(true));
            Logger.d("getNoteInfoById...");
            Note byUuid = PreviewViewModel.this.dbRepository.getByUuid(this.$uuid);
            if (byUuid != null) {
                byUuid.getData();
            }
            PreviewViewModel.this.isLoadingData().postValue(Boxing.boxBoolean(false));
            return Unit.INSTANCE;
        }
    }

    public final void getNoteInfoById(String uuid, int width, NoteMode noteMode) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(noteMode, "noteMode");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C00811(uuid, null), 2, null);
    }

    public final Triple<Note, Spannable, NoteMode> convertNoteData(Note note, int width, NoteMode noteMode, int viewWidth) {
        Intrinsics.checkNotNullParameter(note, "note");
        Intrinsics.checkNotNullParameter(noteMode, "noteMode");
        this.isLoadingData.postValue(true);
        Spannable spannableConvert = new ConvertJson2Span(note.getData(), width, viewWidth).convert();
        this.isLoadingData.postValue(false);
        return new Triple<>(note, spannableConvert, noteMode);
    }

    public final void convertAiNoteData(Note aiNote, NoteMode noteMode) {
        Intrinsics.checkNotNullParameter(aiNote, "aiNote");
        Intrinsics.checkNotNullParameter(noteMode, "noteMode");
        Logger.d("convertAiNoteData...");
        this.isLoadingData.postValue(true);
        this.noteInfo.postValue(new Triple<>(aiNote, new ConvertJson2Span(aiNote.getData()).convertAiNote(), noteMode));
        this.isLoadingData.postValue(false);
    }

    /* JADX INFO: renamed from: com.zui.notes.main.ui.viewmodel.PreviewViewModel$saveNote$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PreviewViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.ui.viewmodel.PreviewViewModel$saveNote$1", f = "PreviewViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00821 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Note $note;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00821(Note note, Continuation<? super C00821> continuation) {
            super(2, continuation);
            this.$note = note;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PreviewViewModel.this.new C00821(this.$note, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00821) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Logger.d("save note info result: " + PreviewViewModel.this.dbRepository.insert(this.$note));
            return Unit.INSTANCE;
        }
    }

    public final void saveNote(Note note) {
        Intrinsics.checkNotNullParameter(note, "note");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C00821(note, null), 2, null);
    }

    /* JADX INFO: renamed from: com.zui.notes.main.ui.viewmodel.PreviewViewModel$deleteNote$1, reason: invalid class name */
    /* JADX INFO: compiled from: PreviewViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.ui.viewmodel.PreviewViewModel$deleteNote$1", f = "PreviewViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $uuid;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$uuid = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PreviewViewModel.this.new AnonymousClass1(this.$uuid, continuation);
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
            PreviewViewModel.this.dbRepository.deleteByUuid(this.$uuid);
            return Unit.INSTANCE;
        }
    }

    public final void deleteNote(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new AnonymousClass1(uuid, null), 2, null);
    }

    public final void updateNote(Note note) {
        Intrinsics.checkNotNullParameter(note, "note");
        updateNote(note, false);
    }

    /* JADX INFO: renamed from: com.zui.notes.main.ui.viewmodel.PreviewViewModel$updateNote$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PreviewViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.ui.viewmodel.PreviewViewModel$updateNote$1", f = "PreviewViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00841 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Note $note;
        final /* synthetic */ boolean $update;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00841(Note note, boolean z, Continuation<? super C00841> continuation) {
            super(2, continuation);
            this.$note = note;
            this.$update = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return PreviewViewModel.this.new C00841(this.$note, this.$update, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00841) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            int iUpdate = PreviewViewModel.this.dbRepository.update(this.$note);
            if (this.$update) {
                BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(PreviewViewModel.this), Dispatchers.getMain(), null, new C00221(null), 2, null);
            }
            Logger.d("update note result: " + iUpdate);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.zui.notes.main.ui.viewmodel.PreviewViewModel$updateNote$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: PreviewViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.zui.notes.main.ui.viewmodel.PreviewViewModel$updateNote$1$1", f = "PreviewViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00221 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;

            C00221(Continuation<? super C00221> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00221(continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C00221) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ApplicationContext.INSTANCE.getContext().sendBroadcast(new Intent("com.zui.notes.UPDATE_LIST"), "com.zui.notes.broadcast_PERMISSION");
                return Unit.INSTANCE;
            }
        }
    }

    public final void updateNote(Note note, boolean update) {
        Intrinsics.checkNotNullParameter(note, "note");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C00841(note, update, null), 2, null);
    }

    public final void doNotesUpdateModifyTimeError(Note note) {
        Intrinsics.checkNotNullParameter(note, "note");
        this.dataSync.doNotesUpdateModifyTimeError(note);
    }

    public final void autoSync() {
        this.dataSync.autoSync();
    }

    public final DbRepository getDbRepository() {
        return this.dbRepository;
    }

    /* JADX INFO: renamed from: getIDataSync, reason: from getter */
    public final IDataSync getDataSync() {
        return this.dataSync;
    }

    public final ActionDialog getActionDialog() {
        return this.actionDialog;
    }

    public final void setActionDialog(ActionDialog actionDialog) {
        this.actionDialog = actionDialog;
    }

    /* JADX INFO: renamed from: com.zui.notes.main.ui.viewmodel.PreviewViewModel$shareNote$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: PreviewViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.ui.viewmodel.PreviewViewModel$shareNote$1", f = "PreviewViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00831 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ Context $context;
        final /* synthetic */ NotesEditText $editText;
        final /* synthetic */ Note $noteInfo;
        final /* synthetic */ PermissionLauncher $permissionLauncher;
        final /* synthetic */ EditText $titleText;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00831(NotesEditText notesEditText, EditText editText, Note note, Activity activity, Context context, PermissionLauncher permissionLauncher, Continuation<? super C00831> continuation) {
            super(2, continuation);
            this.$editText = notesEditText;
            this.$titleText = editText;
            this.$noteInfo = note;
            this.$activity = activity;
            this.$context = context;
            this.$permissionLauncher = permissionLauncher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00831 c00831 = PreviewViewModel.this.new C00831(this.$editText, this.$titleText, this.$noteInfo, this.$activity, this.$context, this.$permissionLauncher, continuation);
            c00831.L$0 = obj;
            return c00831;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00831) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            final List listPrepareShareItems = PreviewViewModel.this.prepareShareItems(this.$editText, this.$titleText, this.$noteInfo, this.$activity);
            final HashMap map = new HashMap();
            final String str = coroutineScope.hashCode() + DialogManager.INSTANCE.getDIALOG_TYPE_SHARED();
            NoteTaskExecutor noteTaskExecutor = NoteTaskExecutor.INSTANCE;
            final Activity activity = this.$activity;
            final NotesEditText notesEditText = this.$editText;
            final Note note = this.$noteInfo;
            final PreviewViewModel previewViewModel = PreviewViewModel.this;
            final Context context = this.$context;
            final EditText editText = this.$titleText;
            final PermissionLauncher permissionLauncher = this.$permissionLauncher;
            noteTaskExecutor.postToMainThread(new Runnable() { // from class: com.zui.notes.main.ui.viewmodel.PreviewViewModel$shareNote$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PreviewViewModel.C00831.m317invokeSuspend$lambda0(str, activity, listPrepareShareItems, notesEditText, note, map, previewViewModel, context, editText, permissionLauncher);
                }
            });
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invokeSuspend$lambda-0, reason: not valid java name */
        public static final void m317invokeSuspend$lambda0(String str, Activity activity, List list, NotesEditText notesEditText, Note note, HashMap map, PreviewViewModel previewViewModel, Context context, EditText editText, PermissionLauncher permissionLauncher) {
            DialogManager.INSTANCE.getInstance().addDialogListener(str, new PreviewViewModel$shareNote$1$1$1(list, notesEditText, note, map, previewViewModel, activity, context, editText, permissionLauncher));
            DialogManager companion = DialogManager.INSTANCE.getInstance();
            String string = activity.getString(R.string.cancel);
            Object[] array = list.toArray(new String[0]);
            Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            companion.startActionDialogActivity(string, (String[]) array, str, activity);
        }
    }

    public final void shareNote(EditText titleText, Activity activity, NotesEditText editText, Note noteInfo, PermissionLauncher permissionLauncher, Context context) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(permissionLauncher, "permissionLauncher");
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C00831(editText, titleText, noteInfo, activity, context, permissionLauncher, null), 3, null);
    }

    public final void showShareDialog(EditText titleText, Activity activity, NotesEditText editText, Note noteInfo, PermissionLauncher permissionLauncher, Context context) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(permissionLauncher, "permissionLauncher");
        Intrinsics.checkNotNullParameter(context, "context");
        ActionDialog actionDialog = this.actionDialog;
        if (actionDialog != null && actionDialog.isShowing()) {
            ActionDialog actionDialog2 = this.actionDialog;
            Intrinsics.checkNotNull(actionDialog2);
            actionDialog2.dismiss();
            shareNote(titleText, activity, editText, noteInfo, permissionLauncher, context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendEvent(HashMap<String, String> shareMenu) {
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO128, shareMenu);
        Logger.d("notesBigData zno128 shareMenu: " + shareMenu);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<String> prepareShareItems(NotesEditText editText, EditText titleText, Note noteInfo, Activity activity) {
        new ConvertSpan2Json(editText, titleText).convert(false);
        ArrayList arrayList = new ArrayList();
        if (noteInfo != null && !noteInfo.isAiNoteType()) {
            arrayList.add(ResUtils.getString(R.string.share_by_photo));
        }
        arrayList.add(ResUtils.getString(R.string.share_by_text));
        arrayList.add(ResUtils.getString(R.string.share_by_email));
        return arrayList;
    }
}
