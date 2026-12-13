package com.zui.notes.main.home;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.ted.android.smscard.CardBaseType;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.entity.OldNote;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.data.repository.RemoteRepository;
import com.zui.notes.levoice.AINotesDB;
import com.zui.notes.main.utils.ApplicationContext;
import com.zui.notes.main.utils.MainDataUtils;
import com.zui.notes.main.utils.SingleLiveData;
import com.zui.notes.sync.backup.ICloudService;
import com.zui.notes.sync.cloud.IDataSync;
import com.zui.notes.utils.DeviceUtils;
import com.zui.notes.utils.Logger;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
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

/* JADX INFO: compiled from: MainViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001B\u001f\b\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u000e\u00106\u001a\u0002072\u0006\u00108\u001a\u00020\u000fJ*\u00109\u001a\u0002072\f\u0010:\u001a\b\u0012\u0004\u0012\u00020;0\r2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\u000f0\r2\u0006\u0010=\u001a\u00020\fJ\u000e\u0010>\u001a\u0002072\u0006\u0010?\u001a\u00020\fJ\u001a\u00105\u001a\u0002072\b\u0010@\u001a\u0004\u0018\u00010A2\b\u0010B\u001a\u0004\u0018\u00010CJ\u0016\u0010\u0019\u001a\u0002072\u0006\u0010D\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u001cJ\u0006\u0010F\u001a\u000207J\u000e\u0010F\u001a\u0002072\u0006\u0010G\u001a\u00020\fJ\u0016\u0010F\u001a\u0002072\u0006\u0010G\u001a\u00020\f2\u0006\u0010H\u001a\u00020\u000fJ\u0014\u0010I\u001a\u0002072\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000f0\rJ\u0010\u0010J\u001a\u0002072\b\u0010K\u001a\u0004\u0018\u00010\u000fJ\u0006\u0010L\u001a\u000207J\u000e\u0010M\u001a\u0002072\u0006\u0010N\u001a\u00020\fJ\u000e\u0010O\u001a\u0002072\u0006\u0010P\u001a\u00020\fJ\u000e\u0010Q\u001a\u0002072\u0006\u0010R\u001a\u00020\fJ\u000e\u0010S\u001a\u0002072\u0006\u0010?\u001a\u00020\fJ\u000e\u0010T\u001a\u0002072\u0006\u0010U\u001a\u00020\u001cR,\u0010\t\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0004\u0012\u00020\u000f0\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R&\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R,\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000e0\u001b0\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R \u0010!\u001a\b\u0012\u0004\u0012\u00020\f0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0016\"\u0004\b\"\u0010\u0018R \u0010#\u001a\b\u0012\u0004\u0012\u00020\f0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R \u0010%\u001a\b\u0012\u0004\u0012\u00020\f0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0016\"\u0004\b&\u0010\u0018R \u0010'\u001a\b\u0012\u0004\u0012\u00020\f0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0016\"\u0004\b(\u0010\u0018R8\u0010)\u001a \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0004\u0012\u00020\u000f0\u000b0*X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010/\u001a\b\u0012\u0004\u0012\u00020\u001c0\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0016\"\u0004\b1\u0010\u0018R\u001d\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\n¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u0016R\u0017\u00104\u001a\b\u0012\u0004\u0012\u00020\u001c0\n¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u0016¨\u0006V"}, d2 = {"Lcom/zui/notes/main/home/MainViewModel;", "Landroidx/lifecycle/ViewModel;", "dbRepository", "Lcom/zui/notes/data/repository/DbRepository;", "remoteRepository", "Lcom/zui/notes/data/repository/RemoteRepository;", "dataSync", "Lcom/zui/notes/sync/cloud/IDataSync;", "(Lcom/zui/notes/data/repository/DbRepository;Lcom/zui/notes/data/repository/RemoteRepository;Lcom/zui/notes/sync/cloud/IDataSync;)V", "_notes", "Landroidx/lifecycle/MutableLiveData;", "Lkotlin/Triple;", "", "", "Lcom/zui/notes/data/entity/Note;", "", "getDataSync", "()Lcom/zui/notes/sync/cloud/IDataSync;", "getDbRepository", "()Lcom/zui/notes/data/repository/DbRepository;", "deleteNotes", "getDeleteNotes", "()Landroidx/lifecycle/MutableLiveData;", "setDeleteNotes", "(Landroidx/lifecycle/MutableLiveData;)V", "insertNote", "Lcom/zui/notes/main/utils/SingleLiveData;", "Lkotlin/Pair;", "", "getInsertNote", "()Lcom/zui/notes/main/utils/SingleLiveData;", "setInsertNote", "(Lcom/zui/notes/main/utils/SingleLiveData;)V", "isEditState", "setEditState", "isMainShowBothListAndDetail", "setMainShowBothListAndDetail", "isNoteFUllScreen", "setNoteFUllScreen", "isPortraitListState", "setPortraitListState", OldNote.TABLE_NAME, "Landroidx/lifecycle/LiveData;", "getNotes", "()Landroidx/lifecycle/LiveData;", "setNotes", "(Landroidx/lifecycle/LiveData;)V", "screenConfiguration", "getScreenConfiguration", "setScreenConfiguration", "searchNotes", "getSearchNotes", "syncStatus", "getSyncStatus", "config", "", "name", "deleteNoteByIds", "ids", "", "aiNoteIds", "updateList", "forceUpdateIsPortraitListState", "isPortrait", "context", "Landroid/content/Context;", "cloudService", "Lcom/zui/notes/sync/backup/ICloudService;", "note", "insertType", "queryAllNote", "isInsertQuery", Note.Columns.UUID, "queryDelNoteByUuids", "queryViaSearchKey", "queryKey", "syncData", "updateIsEditState", "isEdit", "updateIsMainShowBothListAndDetail", "isShowBoth", "updateIsNoteFUllScreen", "isNoteFull", "updateIsPortraitListState", "updateScreenConfiguration", "configuration", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MainViewModel extends ViewModel {
    private final MutableLiveData<Triple<Boolean, List<Note>, String>> _notes;
    private final IDataSync dataSync;
    private final DbRepository dbRepository;
    private MutableLiveData<List<Note>> deleteNotes;
    private SingleLiveData<Pair<Integer, Note>> insertNote;
    private MutableLiveData<Boolean> isEditState;
    private MutableLiveData<Boolean> isMainShowBothListAndDetail;
    private MutableLiveData<Boolean> isNoteFUllScreen;
    private MutableLiveData<Boolean> isPortraitListState;
    private LiveData<Triple<Boolean, List<Note>, String>> notes;
    private final RemoteRepository remoteRepository;
    private MutableLiveData<Integer> screenConfiguration;
    private final MutableLiveData<List<Note>> searchNotes;
    private final MutableLiveData<Integer> syncStatus;

    public final DbRepository getDbRepository() {
        return this.dbRepository;
    }

    public final IDataSync getDataSync() {
        return this.dataSync;
    }

    @Inject
    public MainViewModel(DbRepository dbRepository, RemoteRepository remoteRepository, IDataSync dataSync) {
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        Intrinsics.checkNotNullParameter(remoteRepository, "remoteRepository");
        Intrinsics.checkNotNullParameter(dataSync, "dataSync");
        this.dbRepository = dbRepository;
        this.remoteRepository = remoteRepository;
        this.dataSync = dataSync;
        MutableLiveData<Triple<Boolean, List<Note>, String>> mutableLiveData = new MutableLiveData<>();
        this._notes = mutableLiveData;
        this.notes = mutableLiveData;
        this.insertNote = new SingleLiveData<>();
        this.deleteNotes = new MutableLiveData<>();
        this.searchNotes = new MutableLiveData<>();
        this.isEditState = new MutableLiveData<>();
        this.isNoteFUllScreen = new MutableLiveData<>();
        this.screenConfiguration = new MutableLiveData<>();
        this.isMainShowBothListAndDetail = new MutableLiveData<>();
        this.isPortraitListState = new MutableLiveData<>();
        this.syncStatus = new MutableLiveData<>();
    }

    public final LiveData<Triple<Boolean, List<Note>, String>> getNotes() {
        return this.notes;
    }

    public final void setNotes(LiveData<Triple<Boolean, List<Note>, String>> liveData) {
        Intrinsics.checkNotNullParameter(liveData, "<set-?>");
        this.notes = liveData;
    }

    public final SingleLiveData<Pair<Integer, Note>> getInsertNote() {
        return this.insertNote;
    }

    public final void setInsertNote(SingleLiveData<Pair<Integer, Note>> singleLiveData) {
        Intrinsics.checkNotNullParameter(singleLiveData, "<set-?>");
        this.insertNote = singleLiveData;
    }

    public final MutableLiveData<List<Note>> getDeleteNotes() {
        return this.deleteNotes;
    }

    public final void setDeleteNotes(MutableLiveData<List<Note>> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.deleteNotes = mutableLiveData;
    }

    public final MutableLiveData<List<Note>> getSearchNotes() {
        return this.searchNotes;
    }

    public final MutableLiveData<Boolean> isEditState() {
        return this.isEditState;
    }

    public final void setEditState(MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.isEditState = mutableLiveData;
    }

    public final MutableLiveData<Boolean> isNoteFUllScreen() {
        return this.isNoteFUllScreen;
    }

    public final void setNoteFUllScreen(MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.isNoteFUllScreen = mutableLiveData;
    }

    public final MutableLiveData<Integer> getScreenConfiguration() {
        return this.screenConfiguration;
    }

    public final void setScreenConfiguration(MutableLiveData<Integer> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.screenConfiguration = mutableLiveData;
    }

    public final MutableLiveData<Boolean> isMainShowBothListAndDetail() {
        return this.isMainShowBothListAndDetail;
    }

    public final void setMainShowBothListAndDetail(MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.isMainShowBothListAndDetail = mutableLiveData;
    }

    public final MutableLiveData<Boolean> isPortraitListState() {
        return this.isPortraitListState;
    }

    public final void setPortraitListState(MutableLiveData<Boolean> mutableLiveData) {
        Intrinsics.checkNotNullParameter(mutableLiveData, "<set-?>");
        this.isPortraitListState = mutableLiveData;
    }

    public final MutableLiveData<Integer> getSyncStatus() {
        return this.syncStatus;
    }

    public final void updateIsEditState(boolean isEdit) {
        Logger.d("updateIsEditState isEdit:" + isEdit);
        if (this.isEditState.getValue() == null || !Intrinsics.areEqual(this.isEditState.getValue(), Boolean.valueOf(isEdit))) {
            this.isEditState.setValue(Boolean.valueOf(isEdit));
            Logger.d("updateIsEditState isEdit:" + isEdit + " changed");
        }
    }

    public final void updateScreenConfiguration(int configuration) {
        Integer value;
        Logger.d("updateScreenConfiguration configuration:" + configuration);
        if (this.screenConfiguration.getValue() == null || (value = this.screenConfiguration.getValue()) == null || value.intValue() != configuration) {
            this.screenConfiguration.setValue(Integer.valueOf(configuration));
            Logger.d("updateScreenConfiguration configuration:" + configuration + " changed");
        }
    }

    public final void updateIsPortraitListState(boolean isPortrait) {
        Logger.d("updateIsPortraitListState isPortrait:" + isPortrait);
        if (this.isPortraitListState.getValue() == null || !Intrinsics.areEqual(this.isPortraitListState.getValue(), Boolean.valueOf(isPortrait))) {
            this.isPortraitListState.setValue(Boolean.valueOf(isPortrait));
            Logger.d("updateIsPortraitListState isPortrait:" + isPortrait + " changed");
        }
    }

    public final void forceUpdateIsPortraitListState(boolean isPortrait) {
        Logger.d("forceUpdateIsPortraitListState isPorttrait: " + isPortrait);
        this.isPortraitListState.postValue(Boolean.valueOf(isPortrait));
    }

    public final void updateIsNoteFUllScreen(boolean isNoteFull) {
        Logger.d("updateIsNoteFUllScreen isNoteFull:" + isNoteFull);
        if (this.isNoteFUllScreen.getValue() == null || !Intrinsics.areEqual(this.isNoteFUllScreen.getValue(), Boolean.valueOf(isNoteFull))) {
            this.isNoteFUllScreen.setValue(Boolean.valueOf(isNoteFull));
            DeviceUtils.setIsFullScreen(isNoteFull);
            Logger.d("updateIsNoteFUllScreen isNoteFull:" + isNoteFull + " changed");
        }
    }

    public final void updateIsMainShowBothListAndDetail(boolean isShowBoth) {
        Logger.d("updateIsMainShowBothListAndDetail isShowBoth:" + isShowBoth);
        if (Intrinsics.areEqual(this.isMainShowBothListAndDetail.getValue(), Boolean.valueOf(isShowBoth))) {
            return;
        }
        this.isMainShowBothListAndDetail.setValue(Boolean.valueOf(isShowBoth));
        Logger.d("updateIsMainShowBothListAndDetail isShowBoth:" + isShowBoth + " changed");
    }

    /* JADX INFO: renamed from: com.zui.notes.main.home.MainViewModel$queryAllNote$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.home.MainViewModel$queryAllNote$1", f = "MainViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00671 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isInsertQuery;
        final /* synthetic */ String $uuid;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ MainViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00671(String str, boolean z, MainViewModel mainViewModel, Continuation<? super C00671> continuation) {
            super(2, continuation);
            this.$uuid = str;
            this.$isInsertQuery = z;
            this.this$0 = mainViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00671 c00671 = new C00671(this.$uuid, this.$isInsertQuery, this.this$0, continuation);
            c00671.L$0 = obj;
            return c00671;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00671) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Logger.v("queryAllNote..........uuid = " + this.$uuid + " , isInsertQuery = " + this.$isInsertQuery);
            List<Note> allNotesInfo = MainDataUtils.getAllNotesInfo(this.this$0.getDbRepository());
            if (this.$uuid.length() > 0) {
                BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new C00211(this.this$0, this.$isInsertQuery, allNotesInfo, this.$uuid, null), 2, null);
            } else {
                this.this$0._notes.postValue(new Triple(Boxing.boxBoolean(this.$isInsertQuery), allNotesInfo, this.$uuid));
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.zui.notes.main.home.MainViewModel$queryAllNote$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: MainViewModel.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.zui.notes.main.home.MainViewModel$queryAllNote$1$1", f = "MainViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00211 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ boolean $isInsertQuery;
            final /* synthetic */ List<Note> $notes;
            final /* synthetic */ String $uuid;
            int label;
            final /* synthetic */ MainViewModel this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00211(MainViewModel mainViewModel, boolean z, List<Note> list, String str, Continuation<? super C00211> continuation) {
                super(2, continuation);
                this.this$0 = mainViewModel;
                this.$isInsertQuery = z;
                this.$notes = list;
                this.$uuid = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00211(this.this$0, this.$isInsertQuery, this.$notes, this.$uuid, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C00211) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0._notes.setValue(new Triple(Boxing.boxBoolean(this.$isInsertQuery), this.$notes, this.$uuid));
                return Unit.INSTANCE;
            }
        }
    }

    public final void queryAllNote(boolean isInsertQuery, String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C00671(uuid, isInsertQuery, this, null), 2, null);
    }

    public final void queryAllNote(boolean isInsertQuery) {
        queryAllNote(isInsertQuery, "");
    }

    public final void queryAllNote() {
        queryAllNote(false);
    }

    /* JADX INFO: renamed from: com.zui.notes.main.home.MainViewModel$config$1, reason: invalid class name */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.home.MainViewModel$config$1", f = "MainViewModel.kt", i = {}, l = {CardBaseType.Bank.RESERVE_REMINDER}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $name;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$name = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new AnonymousClass1(this.$name, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = MainViewModel.this.remoteRepository.config(this.$name, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void config(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(name, null), 3, null);
    }

    /* JADX INFO: renamed from: com.zui.notes.main.home.MainViewModel$insertNote$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.home.MainViewModel$insertNote$1", f = "MainViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00661 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $insertType;
        final /* synthetic */ Note $note;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00661(Note note, int i, Continuation<? super C00661> continuation) {
            super(2, continuation);
            this.$note = note;
            this.$insertType = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C00661(this.$note, this.$insertType, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00661) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Logger.d("insertNote");
            long jInsert = MainViewModel.this.getDbRepository().insert(this.$note);
            if (jInsert > 0) {
                this.$note.setId(Boxing.boxLong(jInsert));
            } else {
                this.$note.setUuid("");
            }
            MainViewModel.this.getInsertNote().postValue(new Pair<>(Boxing.boxInt(this.$insertType), this.$note));
            return Unit.INSTANCE;
        }
    }

    public final void insertNote(Note note, int insertType) {
        Intrinsics.checkNotNullParameter(note, "note");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C00661(note, insertType, null), 2, null);
    }

    /* JADX INFO: renamed from: com.zui.notes.main.home.MainViewModel$queryDelNoteByUuids$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.home.MainViewModel$queryDelNoteByUuids$1", f = "MainViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00681 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $ids;
        int label;
        final /* synthetic */ MainViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00681(List<String> list, MainViewModel mainViewModel, Continuation<? super C00681> continuation) {
            super(2, continuation);
            this.$ids = list;
            this.this$0 = mainViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00681(this.$ids, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00681) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Logger.d("delete ids : " + this.$ids);
            this.this$0.getDeleteNotes().postValue(this.this$0.getDbRepository().getNoteByUuids(this.$ids));
            return Unit.INSTANCE;
        }
    }

    public final void queryDelNoteByUuids(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new C00681(ids, this, null), 3, null);
    }

    /* JADX INFO: renamed from: com.zui.notes.main.home.MainViewModel$deleteNoteByIds$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.home.MainViewModel$deleteNoteByIds$1", f = "MainViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00641 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ List<String> $aiNoteIds;
        final /* synthetic */ List<Long> $ids;
        final /* synthetic */ boolean $updateList;
        int label;
        final /* synthetic */ MainViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00641(List<Long> list, MainViewModel mainViewModel, boolean z, List<String> list2, Continuation<? super C00641> continuation) {
            super(2, continuation);
            this.$ids = list;
            this.this$0 = mainViewModel;
            this.$updateList = z;
            this.$aiNoteIds = list2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00641(this.$ids, this.this$0, this.$updateList, this.$aiNoteIds, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00641) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (!this.$ids.isEmpty()) {
                this.this$0.getDbRepository().deleteByIds(this.$ids);
                if (this.$updateList) {
                    this.this$0.queryAllNote();
                }
            }
            Iterator<String> it = this.$aiNoteIds.iterator();
            while (it.hasNext()) {
                AINotesDB.deleteAINotes(ApplicationContext.INSTANCE.getContext(), it.next());
            }
            return Unit.INSTANCE;
        }
    }

    public final void deleteNoteByIds(List<Long> ids, List<String> aiNoteIds, boolean updateList) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        Intrinsics.checkNotNullParameter(aiNoteIds, "aiNoteIds");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C00641(ids, this, updateList, aiNoteIds, null), 2, null);
    }

    public final void syncData() {
        this.dataSync.autoSync();
    }

    /* JADX INFO: renamed from: com.zui.notes.main.home.MainViewModel$queryViaSearchKey$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.home.MainViewModel$queryViaSearchKey$1", f = "MainViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00691 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $queryKey;
        int label;
        final /* synthetic */ MainViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00691(String str, MainViewModel mainViewModel, Continuation<? super C00691> continuation) {
            super(2, continuation);
            this.$queryKey = str;
            this.this$0 = mainViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00691(this.$queryKey, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00691) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = this.$queryKey;
            if (str != null) {
                MainViewModel mainViewModel = this.this$0;
                Logger.d("queryViaSearchKey key: " + str);
                mainViewModel.getSearchNotes().postValue(MainDataUtils.getSearchNotes(mainViewModel.getDbRepository(), str));
            }
            return Unit.INSTANCE;
        }
    }

    public final void queryViaSearchKey(String queryKey) {
        Logger.d("start queryViaSearchKey");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C00691(queryKey, this, null), 2, null);
    }

    /* JADX INFO: renamed from: com.zui.notes.main.home.MainViewModel$getSyncStatus$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MainViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.home.MainViewModel$getSyncStatus$1", f = "MainViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00651 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ ICloudService $cloudService;
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00651(ICloudService iCloudService, Context context, Continuation<? super C00651> continuation) {
            super(2, continuation);
            this.$cloudService = iCloudService;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MainViewModel.this.new C00651(this.$cloudService, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00651) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MutableLiveData<Integer> syncStatus = MainViewModel.this.getSyncStatus();
            ICloudService iCloudService = this.$cloudService;
            syncStatus.postValue(iCloudService != null ? Boxing.boxInt(iCloudService.getSyncStatus(this.$context)) : null);
            return Unit.INSTANCE;
        }
    }

    public final void getSyncStatus(Context context, ICloudService cloudService) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new C00651(cloudService, context, null), 2, null);
    }
}
