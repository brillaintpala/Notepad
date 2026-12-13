package com.zui.notes.main.memo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.net.Uri;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ink.data.MemoParsingUtil;
import com.ink.data.bean.ImageBean;
import com.ink.data.bean.MemoBean;
import com.ink.data.bean.MemoListBean;
import com.lenovo.api.stylusdraw.DoodleConfiguration;
import com.lenovo.api.stylusdraw.DoodleEditor;
import com.lenovo.api.stylusdraw.view.DoodleDragScaleView;
import com.ted.android.smscard.CardPlaneTicket;
import com.zui.notes.data.entity.MemoNote;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.data.repository.MemoDbRepository;
import com.zui.notes.data.utils.DataUtil;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.converter.ConvertContract;
import com.zui.notes.main.utils.CreateBitmapUtils;
import com.zui.notes.main.utils.ImageUtils;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.utils.FileHelper;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ModeNightUtils;
import com.zui.notes.utils.UriUtils;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MemoAppDataViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u0085\u00012\u00020\u0001:\u0002\u0085\u0001B\u0019\b\u0007\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0012\u0010C\u001a\u00020D2\b\u0010E\u001a\u0004\u0018\u00010\u0015H\u0002J\u001a\u0010F\u001a\u00020D2\b\u0010G\u001a\u0004\u0018\u00010H2\u0006\u0010I\u001a\u00020<H\u0002J\u0012\u0010J\u001a\u00020D2\b\u0010G\u001a\u0004\u0018\u00010HH\u0002J\u001a\u0010K\u001a\u00020D2\b\u0010L\u001a\u0004\u0018\u00010\t2\u0006\u0010M\u001a\u00020%H\u0002J*\u0010N\u001a\u00020D2\u0006\u0010O\u001a\u00020P2\b\u0010G\u001a\u0004\u0018\u00010H2\u0006\u0010Q\u001a\u00020\t2\u0006\u0010R\u001a\u00020\tH\u0002J\u0010\u0010S\u001a\u00020D2\b\u0010G\u001a\u0004\u0018\u00010HJ*\u0010T\u001a\u0004\u0018\u00010P2\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020\u00132\u0006\u0010X\u001a\u00020Y2\u0006\u0010Z\u001a\u00020\u0013H\u0002J\u0012\u0010[\u001a\u0004\u0018\u00010\t2\u0006\u0010\\\u001a\u00020\tH\u0002J\u0012\u0010]\u001a\u0004\u0018\u00010\t2\u0006\u0010\\\u001a\u00020\tH\u0002J\u001a\u0010^\u001a\u00020D2\b\u0010G\u001a\u0004\u0018\u00010H2\b\u0010M\u001a\u0004\u0018\u00010%J;\u0010_\u001a\u00020D2\u0006\u0010U\u001a\u00020`2\b\u0010M\u001a\u0004\u0018\u00010%2\u0006\u0010a\u001a\u00020\u00132\u0006\u0010X\u001a\u00020Y2\u0006\u0010I\u001a\u00020<H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010bJ\u0006\u0010c\u001a\u00020DJ;\u0010d\u001a\u00020D2\u0006\u0010e\u001a\u00020f2\u0006\u0010U\u001a\u00020`2\b\u0010M\u001a\u0004\u0018\u00010%2\u0006\u0010I\u001a\u00020<2\u0006\u0010g\u001a\u00020YH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010hJC\u0010i\u001a\u00020D2\u0006\u0010e\u001a\u00020f2\u0006\u0010U\u001a\u00020`2\b\u0010M\u001a\u0004\u0018\u00010%2\u0006\u0010I\u001a\u00020<2\u0006\u0010j\u001a\u00020\u00132\u0006\u0010a\u001a\u00020\u0013H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010kJ;\u0010l\u001a\u00020D2\u0006\u0010U\u001a\u00020`2\b\u0010M\u001a\u0004\u0018\u00010%2\u0006\u0010I\u001a\u00020<2\u0006\u0010m\u001a\u00020Y2\u0006\u0010n\u001a\u00020YH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010oJ\u0018\u0010p\u001a\u00020D2\u0006\u0010q\u001a\u00020r2\u0006\u0010M\u001a\u00020%H\u0002J\u0010\u0010s\u001a\u00020D2\u0006\u0010L\u001a\u00020\tH\u0002J\u001a\u0010t\u001a\u00020D2\b\u0010u\u001a\u0004\u0018\u00010P2\u0006\u0010\\\u001a\u00020\tH\u0002J\"\u0010v\u001a\u00020D2\b\u0010e\u001a\u0004\u0018\u00010f2\b\u0010M\u001a\u0004\u0018\u00010%2\u0006\u0010I\u001a\u00020<J\u0018\u0010w\u001a\u00020D2\b\u0010U\u001a\u0004\u0018\u00010x2\u0006\u0010M\u001a\u00020%J\u0018\u0010y\u001a\u00020D2\u0006\u0010z\u001a\u00020{2\u0006\u0010M\u001a\u00020%H\u0002J\"\u0010|\u001a\u00020D2\b\u0010G\u001a\u0004\u0018\u00010H2\u0006\u0010q\u001a\u00020r2\u0006\u0010M\u001a\u00020%H\u0002J \u0010}\u001a\u00020D2\u0006\u0010G\u001a\u00020H2\u0006\u0010M\u001a\u00020%2\u0006\u0010I\u001a\u00020<H\u0002J\u0018\u0010~\u001a\u00020D2\u0006\u0010q\u001a\u00020r2\u0006\u0010M\u001a\u00020%H\u0002J\u0012\u0010\u007f\u001a\u00020D2\b\u0010\u0080\u0001\u001a\u00030\u0081\u0001H\u0002J#\u0010\u0082\u0001\u001a\u00020D2\u0006\u0010\\\u001a\u00020\t2\u0007\u0010\u0083\u0001\u001a\u00020P2\u0007\u0010\u0084\u0001\u001a\u00020YH\u0002R.\u0010\u0007\u001a\u0016\u0012\u0004\u0012\u00020\t\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\t\u0018\u0001`\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0016\u0010\u000f\u001a\n \u0011*\u0004\u0018\u00010\u00100\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R.\u0010\u0014\u001a\u0016\u0012\u0004\u0012\u00020\u0015\u0018\u00010\bj\n\u0012\u0004\u0012\u00020\u0015\u0018\u0001`\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR!\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR!\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b \u0010\u001cR\u000e\u0010\"\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R'\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u001e\u001a\u0004\b&\u0010\u001cR\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010/\u001a\u00020\u001aX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R#\u00104\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010%0\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b6\u0010\u001e\u001a\u0004\b5\u0010\u001cR!\u00107\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\u001e\u001a\u0004\b8\u0010\u001cR\u000e\u0010:\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010;\u001a\u0004\u0018\u00010<X\u0086\u000e¢\u0006\u0010\n\u0002\u0010A\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u000e\u0010B\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0086\u0001"}, d2 = {"Lcom/zui/notes/main/memo/MemoAppDataViewModel;", "Landroidx/lifecycle/ViewModel;", "memoNoRepository", "Lcom/zui/notes/data/repository/MemoDbRepository;", "noteRepository", "Lcom/zui/notes/data/repository/DbRepository;", "(Lcom/zui/notes/data/repository/MemoDbRepository;Lcom/zui/notes/data/repository/DbRepository;)V", "compressImageList", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getCompressImageList", "()Ljava/util/ArrayList;", "setCompressImageList", "(Ljava/util/ArrayList;)V", "constants", "Ljava/util/concurrent/locks/Condition;", "kotlin.jvm.PlatformType", "imageCount", "", "insertDBDataList", "Lcom/zui/notes/data/entity/Note;", "getInsertDBDataList", "setInsertDBDataList", "insertDataComplete", "Landroidx/lifecycle/MutableLiveData;", "", "getInsertDataComplete", "()Landroidx/lifecycle/MutableLiveData;", "insertDataComplete$delegate", "Lkotlin/Lazy;", "insertMemoNoteData", "getInsertMemoNoteData", "insertMemoNoteData$delegate", "isLastData", "listDataLiveData", "", "Lcom/zui/notes/data/entity/MemoNote;", "getListDataLiveData", "listDataLiveData$delegate", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "newNote", "newNoteJsonArray", "Lorg/json/JSONArray;", "scopeJob", "Lkotlinx/coroutines/CoroutineScope;", "scopeJobIsActive", "getScopeJobIsActive", "()Z", "setScopeJobIsActive", "(Z)V", "singleDataLiveData", "getSingleDataLiveData", "singleDataLiveData$delegate", "singleDataStateLiveData", "getSingleDataStateLiveData", "singleDataStateLiveData$delegate", "splitCount", CardPlaneTicket.PlaneInfo.KEY_START_TIME, "", "getStartTime", "()Ljava/lang/Long;", "setStartTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "textNumber", "addNoteToList", "", "note", "compressBigImage", "context", "Landroid/content/Context;", "importTime", "copyFolder", "generateNewTextNote", "textString", "memoNote", "generateNightModeBitmap", "bitmap", "Landroid/graphics/Bitmap;", "partId", "folder", "getAllData", "getBitmapFromView", "view", "Landroid/view/View;", "height", "y", "", TypedValues.Custom.S_COLOR, "getImageFolder", "path", "getImageName", "getSingleData", "getSingleImage", "Landroid/widget/FrameLayout;", "singleHeight", "(Landroid/widget/FrameLayout;Lcom/zui/notes/data/entity/MemoNote;IFJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "insertDb", "longDoodleToImg", "memoAppView", "Lcom/zui/notes/main/memo/MemoAppDataView;", "doodleScale", "(Lcom/zui/notes/main/memo/MemoAppDataView;Landroid/widget/FrameLayout;Lcom/zui/notes/data/entity/MemoNote;JFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "moveDoodleSaveImg", "doodleOff", "(Lcom/zui/notes/main/memo/MemoAppDataView;Landroid/widget/FrameLayout;Lcom/zui/notes/data/entity/MemoNote;JIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "noteToImg", "currHeight", "maxHeight", "(Landroid/widget/FrameLayout;Lcom/zui/notes/data/entity/MemoNote;JFFLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "putImageToJson", "memoListBean", "Lcom/ink/data/bean/MemoListBean;", "putTextToJson", "saveBitmapAsJPG", "bmp", "saveImage", "saveTuYaImage", "Lcom/lenovo/api/stylusdraw/view/DoodleDragScaleView;", "splitCaptureImage", "imageBean", "Lcom/ink/data/bean/ImageBean;", "splitImage", "splitMemoBean", "splitText", "splitTuYa", "memoBean", "Lcom/ink/data/bean/MemoBean;", "zoomBitmapByHeight", "oldBitmap", "newHeight", "Companion", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MemoAppDataViewModel extends ViewModel {
    public static final int TYPE_BITMAP = 1;
    public static final int TYPE_TEXT = 2;
    private ArrayList<String> compressImageList;
    private final Condition constants;
    private int imageCount;
    private ArrayList<Note> insertDBDataList;

    /* JADX INFO: renamed from: insertDataComplete$delegate, reason: from kotlin metadata */
    private final Lazy insertDataComplete;

    /* JADX INFO: renamed from: insertMemoNoteData$delegate, reason: from kotlin metadata */
    private final Lazy insertMemoNoteData;
    private boolean isLastData;

    /* JADX INFO: renamed from: listDataLiveData$delegate, reason: from kotlin metadata */
    private final Lazy listDataLiveData;
    private final ReentrantLock lock;
    private final MemoDbRepository memoNoRepository;
    private Note newNote;
    private JSONArray newNoteJsonArray;
    private final DbRepository noteRepository;
    private final CoroutineScope scopeJob;
    private boolean scopeJobIsActive;

    /* JADX INFO: renamed from: singleDataLiveData$delegate, reason: from kotlin metadata */
    private final Lazy singleDataLiveData;

    /* JADX INFO: renamed from: singleDataStateLiveData$delegate, reason: from kotlin metadata */
    private final Lazy singleDataStateLiveData;
    private int splitCount;
    private Long startTime;
    private int textNumber;

    /* JADX INFO: renamed from: com.zui.notes.main.memo.MemoAppDataViewModel$getSingleImage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MemoAppDataViewModel.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.memo.MemoAppDataViewModel", f = "MemoAppDataViewModel.kt", i = {0, 0, 0, 0, 0, 0}, l = {390}, m = "getSingleImage", n = {"this", "view", "memoNote", "bitmap", "singleHeight", "time"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "J$0"})
    static final class C00711 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00711(Continuation<? super C00711> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MemoAppDataViewModel.this.getSingleImage(null, null, 0, 0.0f, 0L, this);
        }
    }

    /* JADX INFO: renamed from: com.zui.notes.main.memo.MemoAppDataViewModel$longDoodleToImg$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MemoAppDataViewModel.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.memo.MemoAppDataViewModel", f = "MemoAppDataViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {315, 323, 338}, m = "longDoodleToImg", n = {"this", "memoAppView", "view", "memoNote", "importTime", "singleImgMaxHeight", "noteMaxHeight", "imageCount", "this", "memoAppView", "view", "memoNote", "importTime", "singleImgMaxHeight", "noteMaxHeight", "imageCount", "i"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "I$0", "F$0", "F$1", "L$0", "L$1", "L$2", "L$3", "J$0", "I$0", "F$0", "F$1", "I$1"})
    static final class C00721 extends ContinuationImpl {
        float F$0;
        float F$1;
        int I$0;
        int I$1;
        int I$2;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C00721(Continuation<? super C00721> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MemoAppDataViewModel.this.longDoodleToImg(null, null, null, 0L, 0.0f, this);
        }
    }

    /* JADX INFO: renamed from: com.zui.notes.main.memo.MemoAppDataViewModel$moveDoodleSaveImg$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MemoAppDataViewModel.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.memo.MemoAppDataViewModel", f = "MemoAppDataViewModel.kt", i = {0, 0, 0, 0, 0}, l = {360, 363}, m = "moveDoodleSaveImg", n = {"this", "view", "memoNote", "importTime", "singleHeight"}, s = {"L$0", "L$1", "L$2", "J$0", "I$0"})
    static final class C00731 extends ContinuationImpl {
        int I$0;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00731(Continuation<? super C00731> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MemoAppDataViewModel.this.moveDoodleSaveImg(null, null, null, 0L, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.zui.notes.main.memo.MemoAppDataViewModel$noteToImg$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MemoAppDataViewModel.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.memo.MemoAppDataViewModel", f = "MemoAppDataViewModel.kt", i = {1, 1, 1, 1, 1, 1, 1, 1}, l = {281, 287, 292}, m = "noteToImg", n = {"this", "view", "memoNote", "importTime", "currHeight", "maxHeight", "imageCount", "i"}, s = {"L$0", "L$1", "L$2", "J$0", "F$0", "F$1", "F$2", "I$0"})
    static final class C00751 extends ContinuationImpl {
        float F$0;
        float F$1;
        float F$2;
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        C00751(Continuation<? super C00751> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MemoAppDataViewModel.this.noteToImg(null, null, 0L, 0.0f, 0.0f, this);
        }
    }

    @Inject
    public MemoAppDataViewModel(MemoDbRepository memoDbRepository, DbRepository noteRepository) {
        Intrinsics.checkNotNullParameter(noteRepository, "noteRepository");
        this.memoNoRepository = memoDbRepository;
        this.noteRepository = noteRepository;
        this.listDataLiveData = LazyKt.lazy(new Function0<MutableLiveData<List<? extends MemoNote>>>() { // from class: com.zui.notes.main.memo.MemoAppDataViewModel$listDataLiveData$2
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<List<? extends MemoNote>> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.singleDataLiveData = LazyKt.lazy(new Function0<MutableLiveData<MemoNote>>() { // from class: com.zui.notes.main.memo.MemoAppDataViewModel$singleDataLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<MemoNote> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.singleDataStateLiveData = LazyKt.lazy(new Function0<MutableLiveData<Boolean>>() { // from class: com.zui.notes.main.memo.MemoAppDataViewModel$singleDataStateLiveData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.insertDataComplete = LazyKt.lazy(new Function0<MutableLiveData<Boolean>>() { // from class: com.zui.notes.main.memo.MemoAppDataViewModel$insertDataComplete$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.insertMemoNoteData = LazyKt.lazy(new Function0<MutableLiveData<Boolean>>() { // from class: com.zui.notes.main.memo.MemoAppDataViewModel$insertMemoNoteData$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final MutableLiveData<Boolean> invoke() {
                return new MutableLiveData<>();
            }
        });
        this.scopeJob = CoroutineScopeKt.CoroutineScope(Dispatchers.getIO());
        ReentrantLock reentrantLock = new ReentrantLock();
        this.lock = reentrantLock;
        this.constants = reentrantLock.newCondition();
    }

    public final MutableLiveData<List<MemoNote>> getListDataLiveData() {
        return (MutableLiveData) this.listDataLiveData.getValue();
    }

    public final MutableLiveData<MemoNote> getSingleDataLiveData() {
        return (MutableLiveData) this.singleDataLiveData.getValue();
    }

    public final MutableLiveData<Boolean> getSingleDataStateLiveData() {
        return (MutableLiveData) this.singleDataStateLiveData.getValue();
    }

    public final MutableLiveData<Boolean> getInsertDataComplete() {
        return (MutableLiveData) this.insertDataComplete.getValue();
    }

    public final MutableLiveData<Boolean> getInsertMemoNoteData() {
        return (MutableLiveData) this.insertMemoNoteData.getValue();
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final void setStartTime(Long l) {
        this.startTime = l;
    }

    public final boolean getScopeJobIsActive() {
        return this.scopeJobIsActive;
    }

    public final void setScopeJobIsActive(boolean z) {
        this.scopeJobIsActive = z;
    }

    public final ArrayList<Note> getInsertDBDataList() {
        return this.insertDBDataList;
    }

    public final void setInsertDBDataList(ArrayList<Note> arrayList) {
        this.insertDBDataList = arrayList;
    }

    public final ArrayList<String> getCompressImageList() {
        return this.compressImageList;
    }

    public final void setCompressImageList(ArrayList<String> arrayList) {
        this.compressImageList = arrayList;
    }

    public final void getAllData(Context context) {
        if (context == null) {
            return;
        }
        this.insertDBDataList = new ArrayList<>();
        this.compressImageList = new ArrayList<>();
        this.scopeJobIsActive = true;
        BuildersKt__Builders_commonKt.launch$default(this.scopeJob, null, null, new AnonymousClass1(context, null), 3, null);
    }

    /* JADX INFO: renamed from: com.zui.notes.main.memo.MemoAppDataViewModel$getAllData$1, reason: invalid class name */
    /* JADX INFO: compiled from: MemoAppDataViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.memo.MemoAppDataViewModel$getAllData$1", f = "MemoAppDataViewModel.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MemoAppDataViewModel.this.new AnonymousClass1(this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:23:0x00c7  */
        /* JADX WARN: Code duplicated, block: B:25:0x00ca  */
        /* JADX WARN: Code duplicated, block: B:27:0x00d9  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            List<MemoNote> list;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            List<MemoNote> list2 = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (MemoAppDataViewModel.this.getScopeJobIsActive()) {
                    if (Utils.getIntFromSharedPreferences(MemoAppDataUtils.MEMO_DATA_IMPORT_TIPS_DIALOG_FLAG, 0) == 2) {
                        Logger.i("get memo data from sp");
                        String stringFromSharedPreferences = Utils.getStringFromSharedPreferences(MemoAppDataUtils.MEMO_NOTE_LIST, null);
                        Gson gson = new Gson();
                        Type type = new TypeToken<List<? extends MemoNote>>() { // from class: com.zui.notes.main.memo.MemoAppDataViewModel$getAllData$1$type$1
                        }.getType();
                        MemoAppDataUtils memoAppDataUtils = MemoAppDataUtils.INSTANCE;
                        Object objFromJson = gson.fromJson(stringFromSharedPreferences, type);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "gson.fromJson(json, type)");
                        memoAppDataUtils.setMemoNoteArrayList((List) objFromJson);
                        MemoAppDataUtils.INSTANCE.setMemoNoteIndex(Utils.getIntFromSharedPreferences(MemoAppDataUtils.MEMO_NOTE_IMPORT_INDEX, 0));
                        Logger.i("dataImportFlag.memoNoteIndex =  " + MemoAppDataUtils.INSTANCE.getMemoNoteIndex() + "  memoAppDataUtils.memoNoteArrayList.size =  " + MemoAppDataUtils.INSTANCE.getMemoNoteArrayList().size());
                        MemoAppDataViewModel.this.getSingleDataStateLiveData().postValue(Boxing.boxBoolean(true));
                    } else {
                        Logger.i("get memo data start");
                        MemoDbRepository memoDbRepository = MemoAppDataViewModel.this.memoNoRepository;
                        if (memoDbRepository != null) {
                            this.label = 1;
                            obj = memoDbRepository.getAll(this);
                            if (obj == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            list = list2;
                            if (list != null || list.isEmpty()) {
                                MemoAppDataViewModel.this.getInsertDataComplete().postValue(Boxing.boxBoolean(true));
                            }
                            if (list2 != null) {
                                MemoAppDataViewModel memoAppDataViewModel = MemoAppDataViewModel.this;
                                memoAppDataViewModel.copyFolder(this.$context);
                                Logger.i("get memo data list size ：" + list2.size());
                                memoAppDataViewModel.getListDataLiveData().postValue(list2);
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            list2 = (List) obj;
            list = list2;
            if (list != null || list.isEmpty()) {
                MemoAppDataViewModel.this.getInsertDataComplete().postValue(Boxing.boxBoolean(true));
            }
            if (list2 != null) {
                MemoAppDataViewModel memoAppDataViewModel2 = MemoAppDataViewModel.this;
                memoAppDataViewModel2.copyFolder(this.$context);
                Logger.i("get memo data list size ：" + list2.size());
                memoAppDataViewModel2.getListDataLiveData().postValue(list2);
            }
            return Unit.INSTANCE;
        }
    }

    public final void getSingleData(Context context, MemoNote memoNote) {
        if (context == null || memoNote == null) {
            return;
        }
        this.startTime = Long.valueOf(System.currentTimeMillis());
        Logger.i("startTime = " + this.startTime);
        BuildersKt__Builders_commonKt.launch$default(this.scopeJob, null, null, new C00701(memoNote, context, null), 3, null);
    }

    /* JADX INFO: renamed from: com.zui.notes.main.memo.MemoAppDataViewModel$getSingleData$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MemoAppDataViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.memo.MemoAppDataViewModel$getSingleData$1", f = "MemoAppDataViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00701 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ MemoNote $memoNote;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00701(MemoNote memoNote, Context context, Continuation<? super C00701> continuation) {
            super(2, continuation);
            this.$memoNote = memoNote;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MemoAppDataViewModel.this.new C00701(this.$memoNote, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00701) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (MemoAppDataViewModel.this.getScopeJobIsActive()) {
                if (Intrinsics.compare(this.$memoNote.updateTime, 0L) == 0) {
                    MemoNote memoNote = this.$memoNote;
                    memoNote.updateTime = memoNote.createTime;
                }
                String entPath = this.$memoNote.entPath;
                Logger.i("entPath:" + entPath);
                Intrinsics.checkNotNullExpressionValue(entPath, "entPath");
                String str = entPath;
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) MemoAppDataUtils.OLDFOLDER, false, 2, (Object) null)) {
                    String strSubstring = entPath.substring(StringsKt.indexOf$default((CharSequence) str, MemoAppDataUtils.OLDFOLDER, 0, false, 6, (Object) null) + 17, entPath.length() - 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    MemoBean data = new MemoParsingUtil().getData(this.$context, strSubstring);
                    Intrinsics.checkNotNullExpressionValue(data, "MemoParsingUtil().getData(context, key)");
                    this.$memoNote.memoBean = data;
                    data.myScriptPath = "";
                    MemoAppDataViewModel.this.getSingleDataLiveData().postValue(this.$memoNote);
                    Logger.i("get one data, to draw");
                }
            }
            return Unit.INSTANCE;
        }
    }

    public final void saveTuYaImage(DoodleDragScaleView view, MemoNote memoNote) throws Throwable {
        Intrinsics.checkNotNullParameter(memoNote, "memoNote");
        Bitmap bitmapFromView = view != null ? getBitmapFromView(view, view.getHeight(), 0.0f, R.color.main_activity_bg) : null;
        String folder = memoNote.memoBean.myScriptPath;
        String partId = memoNote.memoBean.myScriptThumbImgPath;
        if (bitmapFromView != null) {
            memoNote.memoBean.graffitiViewHeight = bitmapFromView.getHeight();
        }
        if (bitmapFromView != null) {
            memoNote.memoBean.graffitiViewWidth = bitmapFromView.getWidth();
        }
        Logger.i("memoNote.memoBean.graffitiViewWidth = " + memoNote.memoBean.graffitiViewWidth + " memoNote.memoBean.graffitiViewHeight = " + memoNote.memoBean.graffitiViewHeight);
        if (bitmapFromView != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(partId, "partId");
            Intrinsics.checkNotNullExpressionValue(folder, "folder");
            generateNightModeBitmap(bitmapFromView, context, partId, folder);
        }
        if (bitmapFromView != null) {
            bitmapFromView.recycle();
        }
    }

    private final void generateNightModeBitmap(Bitmap bitmap, Context context, String partId, String folder) throws Throwable {
        String strCreateIINKImgName;
        String strCreateIINKImgName2;
        boolean zIsModeNight = ModeNightUtils.isModeNight();
        CreateBitmapUtils createBitmapUtils = CreateBitmapUtils.INSTANCE;
        boolean zBitmapBackground = createBitmapUtils.bitmapBackground(bitmap);
        Logger.i("bitmapBackground = " + zBitmapBackground + " modeNight = " + zIsModeNight);
        DataUtil dataUtil = DataUtil.INSTANCE;
        String imageAbsolutePaths = ImageUtils.getImageAbsolutePaths(partId, folder, Boolean.valueOf(zBitmapBackground));
        Intrinsics.checkNotNullExpressionValue(imageAbsolutePaths, "getImageAbsolutePaths(pa…folder, bitmapBackground)");
        String strCreateIINKImgName3 = dataUtil.createIINKImgName(imageAbsolutePaths);
        Logger.i("path: " + strCreateIINKImgName3);
        saveBitmapAsJPG(bitmap, strCreateIINKImgName3);
        DataUtil dataUtil2 = DataUtil.INSTANCE;
        String imageAbsoluteSmallPaths = ImageUtils.getImageAbsoluteSmallPaths(partId, folder, Boolean.valueOf(zBitmapBackground));
        Intrinsics.checkNotNullExpressionValue(imageAbsoluteSmallPaths, "getImageAbsoluteSmallPat…folder, bitmapBackground)");
        String strCreateIINKImgName4 = dataUtil2.createIINKImgName(imageAbsoluteSmallPaths);
        Bitmap bitmapZoomBitmap = createBitmapUtils.zoomBitmap(bitmap, MemoAppDataUtils.SMALL_WIDTH, MemoAppDataUtils.SMALL_WIDTH);
        Logger.i("smallPath: " + strCreateIINKImgName4);
        saveBitmapAsJPG(bitmapZoomBitmap, strCreateIINKImgName4);
        if (bitmapZoomBitmap != null) {
            bitmapZoomBitmap.recycle();
        }
        Bitmap bitmapColorTransform = createBitmapUtils.colorTransform(bitmap);
        if (zIsModeNight) {
            DataUtil dataUtil3 = DataUtil.INSTANCE;
            String imageAbsolutePaths2 = ImageUtils.getImageAbsolutePaths(partId, folder, false);
            Intrinsics.checkNotNullExpressionValue(imageAbsolutePaths2, "getImageAbsolutePaths(partId, folder, false)");
            strCreateIINKImgName = dataUtil3.createIINKImgName(imageAbsolutePaths2);
        } else {
            DataUtil dataUtil4 = DataUtil.INSTANCE;
            String imageAbsolutePaths3 = ImageUtils.getImageAbsolutePaths(partId, folder, true);
            Intrinsics.checkNotNullExpressionValue(imageAbsolutePaths3, "getImageAbsolutePaths(partId, folder, true)");
            strCreateIINKImgName = dataUtil4.createIINKImgName(imageAbsolutePaths3);
        }
        Logger.i("bitmapPath: " + strCreateIINKImgName);
        saveBitmapAsJPG(bitmapColorTransform, strCreateIINKImgName);
        Bitmap bitmapZoomBitmap2 = bitmapColorTransform != null ? createBitmapUtils.zoomBitmap(bitmapColorTransform, MemoAppDataUtils.SMALL_WIDTH, MemoAppDataUtils.SMALL_WIDTH) : null;
        if (zIsModeNight) {
            DataUtil dataUtil5 = DataUtil.INSTANCE;
            String imageAbsoluteSmallPaths2 = ImageUtils.getImageAbsoluteSmallPaths(partId, folder, false);
            Intrinsics.checkNotNullExpressionValue(imageAbsoluteSmallPaths2, "getImageAbsoluteSmallPaths(partId, folder, false)");
            strCreateIINKImgName2 = dataUtil5.createIINKImgName(imageAbsoluteSmallPaths2);
        } else {
            DataUtil dataUtil6 = DataUtil.INSTANCE;
            String imageAbsoluteSmallPaths3 = ImageUtils.getImageAbsoluteSmallPaths(partId, folder, true);
            Intrinsics.checkNotNullExpressionValue(imageAbsoluteSmallPaths3, "getImageAbsoluteSmallPaths(partId, folder, true)");
            strCreateIINKImgName2 = dataUtil6.createIINKImgName(imageAbsoluteSmallPaths3);
        }
        Logger.i("smallBitmapPath: " + strCreateIINKImgName2);
        saveBitmapAsJPG(bitmapZoomBitmap2, strCreateIINKImgName2);
        if (bitmapColorTransform != null) {
            bitmapColorTransform.recycle();
        }
        if (bitmapZoomBitmap2 != null) {
            bitmapZoomBitmap2.recycle();
        }
    }

    public final void saveImage(MemoAppDataView memoAppView, MemoNote memoNote, long importTime) {
        FrameLayout frameLayout = memoAppView != null ? (FrameLayout) memoAppView.findViewById(R.id.root) : null;
        if (frameLayout == null) {
            return;
        }
        if (frameLayout.getWidth() <= 0) {
            Logger.i("view || view.width error " + frameLayout.getWidth());
            return;
        }
        float width = ((frameLayout.getWidth() * 1.0f) / Constants.IMAGE_BASE_WIDTH) * 12000;
        float width2 = 3.145728E7f / frameLayout.getWidth();
        float fMin = Math.min(width, width2);
        if (fMin <= 0.0f) {
            Logger.i("view || maxHeight error " + fMin + "  " + frameLayout.getWidth());
        } else {
            Logger.i("memoryMaxHeight:" + width2 + " physicsMaxHeight:" + width + " maxHeight:" + fMin + ' ' + frameLayout.getWidth() + ' ' + frameLayout.getHeight() + ' ');
            BuildersKt__Builders_commonKt.launch$default(this.scopeJob, null, null, new C00761(memoAppView, memoNote, frameLayout, this, importTime, fMin, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: com.zui.notes.main.memo.MemoAppDataViewModel$saveImage$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MemoAppDataViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.memo.MemoAppDataViewModel$saveImage$1", f = "MemoAppDataViewModel.kt", i = {}, l = {251, 255}, m = "invokeSuspend", n = {}, s = {})
    static final class C00761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $importTime;
        final /* synthetic */ float $maxHeight;
        final /* synthetic */ MemoAppDataView $memoAppView;
        final /* synthetic */ MemoNote $memoNote;
        final /* synthetic */ FrameLayout $view;
        int label;
        final /* synthetic */ MemoAppDataViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00761(MemoAppDataView memoAppDataView, MemoNote memoNote, FrameLayout frameLayout, MemoAppDataViewModel memoAppDataViewModel, long j, float f, Continuation<? super C00761> continuation) {
            super(2, continuation);
            this.$memoAppView = memoAppDataView;
            this.$memoNote = memoNote;
            this.$view = frameLayout;
            this.this$0 = memoAppDataViewModel;
            this.$importTime = j;
            this.$maxHeight = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00761(this.$memoAppView, this.$memoNote, this.$view, this.this$0, this.$importTime, this.$maxHeight, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00761) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            MemoBean memoBean;
            MemoBean memoBean2;
            List<ImageBean> list;
            List<ImageBean> list2;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                DoodleEditor doodleEditor = this.$memoAppView.getDoodleEditor();
                if (doodleEditor != null) {
                    doodleEditor.saveFile();
                }
                MemoNote memoNote = this.$memoNote;
                if (memoNote != null && (memoBean2 = memoNote.memoBean) != null && (list = memoBean2.memoDataImage) != null) {
                    list.clear();
                }
                float width = (this.$view.getWidth() * 1.0f) / DoodleConfiguration.getViewMaxWidth();
                MemoNote memoNote2 = this.$memoNote;
                if (((memoNote2 == null || (memoBean = memoNote2.memoBean) == null) ? 0 : memoBean.graffitiViewMaxHeight) > 0) {
                    this.label = 1;
                    if (this.this$0.longDoodleToImg(this.$memoAppView, this.$view, this.$memoNote, this.$importTime, width, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    float height = (this.$view.getHeight() * width) + 40;
                    Logger.i(" maxHeight : " + this.$maxHeight + "  currHeight:" + height);
                    this.label = 2;
                    if (this.this$0.noteToImg(this.$view, this.$memoNote, this.$importTime, height, this.$maxHeight, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (i == 1 || i == 2) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            MemoNote memoNote3 = this.$memoNote;
            if (memoNote3 != null && memoNote3.loading) {
                this.$memoNote.loading = false;
                MemoBean memoBean3 = this.$memoNote.memoBean;
                if (memoBean3 != null && (list2 = memoBean3.memoDataImage) != null) {
                    list2.clear();
                }
                this.this$0.saveImage(this.$memoAppView, this.$memoNote, this.$importTime);
                return Unit.INSTANCE;
            }
            MemoNote memoNote4 = this.$memoNote;
            if (memoNote4 != null) {
                memoNote4.loading = false;
            }
            MemoNote memoNote5 = this.$memoNote;
            if (memoNote5 != null) {
                MemoAppDataViewModel memoAppDataViewModel = this.this$0;
                FrameLayout frameLayout = this.$view;
                long j = this.$importTime;
                Context context = frameLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "view.context");
                memoAppDataViewModel.splitMemoBean(context, memoNote5, j);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:30:0x00e9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00ea -> B:32:0x00f0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object noteToImg(android.widget.FrameLayout r26, com.zui.notes.data.entity.MemoNote r27, long r28, float r30, float r31, kotlin.coroutines.Continuation<? super kotlin.Unit> r32) {
        /*
            Method dump skipped, instruction units count: 315
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zui.notes.main.memo.MemoAppDataViewModel.noteToImg(android.widget.FrameLayout, com.zui.notes.data.entity.MemoNote, long, float, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:48:0x016d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:50:0x0170  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x016b -> B:49:0x016e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object longDoodleToImg(com.zui.notes.main.memo.MemoAppDataView r26, android.widget.FrameLayout r27, com.zui.notes.data.entity.MemoNote r28, long r29, float r31, kotlin.coroutines.Continuation<? super kotlin.Unit> r32) {
        /*
            Method dump skipped, instruction units count: 486
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zui.notes.main.memo.MemoAppDataViewModel.longDoodleToImg(com.zui.notes.main.memo.MemoAppDataView, android.widget.FrameLayout, com.zui.notes.data.entity.MemoNote, long, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object moveDoodleSaveImg(MemoAppDataView memoAppDataView, FrameLayout frameLayout, MemoNote memoNote, long j, int i, int i2, Continuation<? super Unit> continuation) {
        C00731 c00731;
        FrameLayout frameLayout2;
        MemoNote memoNote2;
        int i3;
        long j2;
        MemoAppDataViewModel memoAppDataViewModel;
        if (continuation instanceof C00731) {
            c00731 = (C00731) continuation;
            if ((c00731.label & Integer.MIN_VALUE) != 0) {
                c00731.label -= Integer.MIN_VALUE;
            } else {
                c00731 = new C00731(continuation);
            }
        } else {
            c00731 = new C00731(continuation);
        }
        Object obj = c00731.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c00731.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            MainCoroutineDispatcher main = Dispatchers.getMain();
            C00742 c00742 = new C00742(memoAppDataView, i, null);
            c00731.L$0 = this;
            frameLayout2 = frameLayout;
            c00731.L$1 = frameLayout2;
            memoNote2 = memoNote;
            c00731.L$2 = memoNote2;
            c00731.J$0 = j;
            i3 = i2;
            c00731.I$0 = i3;
            c00731.label = 1;
            if (BuildersKt.withContext(main, c00742, c00731) == coroutine_suspended) {
                return coroutine_suspended;
            }
            j2 = j;
            memoAppDataViewModel = this;
        } else {
            if (i4 == 1) {
                int i5 = c00731.I$0;
                long j3 = c00731.J$0;
                MemoNote memoNote3 = (MemoNote) c00731.L$2;
                FrameLayout frameLayout3 = (FrameLayout) c00731.L$1;
                memoAppDataViewModel = (MemoAppDataViewModel) c00731.L$0;
                ResultKt.throwOnFailure(obj);
                i3 = i5;
                j2 = j3;
                frameLayout2 = frameLayout3;
                memoNote2 = memoNote3;
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
        CoroutineDispatcher io2 = Dispatchers.getIO();
        AnonymousClass3 anonymousClass3 = memoAppDataViewModel.new AnonymousClass3(frameLayout2, memoNote2, i3, j2, null);
        c00731.L$0 = null;
        c00731.L$1 = null;
        c00731.L$2 = null;
        c00731.label = 2;
        if (BuildersKt.withContext(io2, anonymousClass3, c00731) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.zui.notes.main.memo.MemoAppDataViewModel$moveDoodleSaveImg$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: MemoAppDataViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.memo.MemoAppDataViewModel$moveDoodleSaveImg$2", f = "MemoAppDataViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00742 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $doodleOff;
        final /* synthetic */ MemoAppDataView $memoAppView;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00742(MemoAppDataView memoAppDataView, int i, Continuation<? super C00742> continuation) {
            super(2, continuation);
            this.$memoAppView = memoAppDataView;
            this.$doodleOff = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C00742(this.$memoAppView, this.$doodleOff, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00742) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$memoAppView.setViewOffset(this.$doodleOff);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.zui.notes.main.memo.MemoAppDataViewModel$moveDoodleSaveImg$3, reason: invalid class name */
    /* JADX INFO: compiled from: MemoAppDataViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.memo.MemoAppDataViewModel$moveDoodleSaveImg$3", f = "MemoAppDataViewModel.kt", i = {}, l = {365, 366}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ long $importTime;
        final /* synthetic */ MemoNote $memoNote;
        final /* synthetic */ int $singleHeight;
        final /* synthetic */ FrameLayout $view;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(FrameLayout frameLayout, MemoNote memoNote, int i, long j, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$view = frameLayout;
            this.$memoNote = memoNote;
            this.$singleHeight = i;
            this.$importTime = j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MemoAppDataViewModel.this.new AnonymousClass3(this.$view, this.$memoNote, this.$singleHeight, this.$importTime, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(500L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            this.label = 2;
            if (MemoAppDataViewModel.this.getSingleImage(this.$view, this.$memoNote, this.$singleHeight, 0.0f, this.$importTime, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object getSingleImage(FrameLayout frameLayout, MemoNote memoNote, int i, float f, long j, Continuation<? super Unit> continuation) throws Throwable {
        C00711 c00711;
        Long l;
        long jCurrentTimeMillis;
        int i2;
        FrameLayout frameLayout2;
        int i3;
        MemoAppDataViewModel memoAppDataViewModel;
        Ref.ObjectRef objectRef;
        MemoBean memoBean;
        List<ImageBean> list;
        MemoNote memoNote2 = memoNote;
        if (continuation instanceof C00711) {
            c00711 = (C00711) continuation;
            if ((c00711.label & Integer.MIN_VALUE) != 0) {
                c00711.label -= Integer.MIN_VALUE;
            } else {
                c00711 = new C00711(continuation);
            }
        } else {
            c00711 = new C00711(continuation);
        }
        C00711 c00712 = c00711;
        Object obj = c00712.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c00712.label;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.scopeJobIsActive || (l = this.startTime) == null || j != l.longValue()) {
                Logger.i("scopeJobIsActive is false or importTime error");
                return Unit.INSTANCE;
            }
            jCurrentTimeMillis = System.currentTimeMillis();
            boolean z = false;
            if (memoNote2 != null && memoNote2.darkMode) {
                z = true;
            }
            if (z) {
                i2 = R.color.color_000000;
            } else {
                i2 = R.color.color_ffffff;
            }
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(objectRef2, this, frameLayout, i, f, i2, null);
            c00712.L$0 = this;
            frameLayout2 = frameLayout;
            c00712.L$1 = frameLayout2;
            c00712.L$2 = memoNote2;
            c00712.L$3 = objectRef2;
            i3 = i;
            c00712.I$0 = i3;
            c00712.J$0 = jCurrentTimeMillis;
            c00712.label = 1;
            if (BuildersKt.withContext(main, anonymousClass2, c00712) == coroutine_suspended) {
                return coroutine_suspended;
            }
            memoAppDataViewModel = this;
            objectRef = objectRef2;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long j2 = c00712.J$0;
            int i5 = c00712.I$0;
            objectRef = (Ref.ObjectRef) c00712.L$3;
            MemoNote memoNote3 = (MemoNote) c00712.L$2;
            FrameLayout frameLayout3 = (FrameLayout) c00712.L$1;
            memoAppDataViewModel = (MemoAppDataViewModel) c00712.L$0;
            ResultKt.throwOnFailure(obj);
            jCurrentTimeMillis = j2;
            i3 = i5;
            memoNote2 = memoNote3;
            frameLayout2 = frameLayout3;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        String str = frameLayout2.getContext().getFilesDir().getAbsolutePath() + File.separator + MemoAppDataUtils.IMAGEPATH + File.separator + jCurrentTimeMillis2 + File.separator + jCurrentTimeMillis2 + ".jpg";
        memoAppDataViewModel.saveBitmapAsJPG((Bitmap) objectRef.element, str);
        ImageBean imageBean = new ImageBean(String.valueOf(jCurrentTimeMillis2), String.valueOf(jCurrentTimeMillis2), frameLayout2.getWidth(), i3);
        if (memoNote2 != null && (memoBean = memoNote2.memoBean) != null && (list = memoBean.memoDataImage) != null) {
            Boxing.boxBoolean(list.add(imageBean));
        }
        Bitmap bitmap = (Bitmap) objectRef.element;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Logger.i("image path:" + jCurrentTimeMillis2 + "  path: " + str + "   width:" + frameLayout2.getWidth() + " singleHeight:" + i3 + "  time:" + (System.currentTimeMillis() - jCurrentTimeMillis) + ' ');
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.zui.notes.main.memo.MemoAppDataViewModel$getSingleImage$2, reason: invalid class name */
    /* JADX INFO: compiled from: MemoAppDataViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.main.memo.MemoAppDataViewModel$getSingleImage$2", f = "MemoAppDataViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Ref.ObjectRef<Bitmap> $bitmap;
        final /* synthetic */ int $imageBgColor;
        final /* synthetic */ int $singleHeight;
        final /* synthetic */ FrameLayout $view;
        final /* synthetic */ float $y;
        int label;
        final /* synthetic */ MemoAppDataViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Ref.ObjectRef<Bitmap> objectRef, MemoAppDataViewModel memoAppDataViewModel, FrameLayout frameLayout, int i, float f, int i2, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$bitmap = objectRef;
            this.this$0 = memoAppDataViewModel;
            this.$view = frameLayout;
            this.$singleHeight = i;
            this.$y = f;
            this.$imageBgColor = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$bitmap, this.this$0, this.$view, this.$singleHeight, this.$y, this.$imageBgColor, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r0v3, types: [T, android.graphics.Bitmap] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            this.$bitmap.element = this.this$0.getBitmapFromView(this.$view, this.$singleHeight, this.$y, this.$imageBgColor);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Bitmap getBitmapFromView(View view, int height, float y, int color) {
        Bitmap bitmapCreateBitmap = null;
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), height, Bitmap.Config.RGB_565);
            bitmapCreateBitmap.eraseColor(ContextCompat.getColor(view.getContext(), color));
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.translate(0.0f, -y);
            view.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Exception e) {
            Logger.e(e.getMessage());
            return bitmapCreateBitmap;
        }
    }

    private final void saveBitmapAsJPG(Bitmap bmp, String path) throws Throwable {
        File parentFile;
        FileOutputStream fileOutputStream = null;
        FileOutputStream fileOutputStream2 = null;
        fileOutputStream = null;
        try {
            try {
                File file = new File(path);
                File parentFile2 = file.getParentFile();
                boolean z = true;
                if (parentFile2 == null || !parentFile2.exists()) {
                    z = false;
                }
                if (!z && (parentFile = file.getParentFile()) != null) {
                    parentFile.mkdirs();
                }
                file.createNewFile();
                FileOutputStream fileOutputStream3 = new FileOutputStream(file);
                if (bmp != null) {
                    try {
                        bmp.compress(Bitmap.CompressFormat.JPEG, 75, fileOutputStream3);
                    } catch (FileNotFoundException e) {
                        e = e;
                        fileOutputStream = fileOutputStream3;
                        Logger.e("FileNotFoundException" + e.getMessage());
                        if (fileOutputStream == null) {
                            return;
                        }
                        fileOutputStream.close();
                        return;
                    } catch (IOException e2) {
                        e = e2;
                        fileOutputStream = fileOutputStream3;
                        Logger.e("IOException" + e.getMessage());
                        if (fileOutputStream == null) {
                            return;
                        }
                        fileOutputStream.close();
                        return;
                    } catch (Throwable th) {
                        th = th;
                        fileOutputStream2 = fileOutputStream3;
                        if (fileOutputStream2 != null) {
                            fileOutputStream2.close();
                        }
                        throw th;
                    }
                }
                Logger.i("saveBitmapAsJPG bmp.bytecount = " + (bmp != null ? Integer.valueOf(bmp.getByteCount()) : null) + "  bmp.height = " + (bmp != null ? Integer.valueOf(bmp.getHeight()) : null));
                if (bmp != null && bmp.getByteCount() > ImageUtils.MAX_PICTURE_MEMORY) {
                    Logger.i("saveTuYaImage byteCount: " + bmp.getByteCount());
                    ArrayList<String> arrayList = this.compressImageList;
                    if (arrayList != null) {
                        arrayList.add(path);
                    }
                }
                fileOutputStream3.flush();
                fileOutputStream3.close();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException e3) {
            e = e3;
        } catch (IOException e4) {
            e = e4;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void splitMemoBean(Context context, MemoNote memoNote, long importTime) throws JSONException {
        Long l;
        List<MemoListBean> list;
        Long l2;
        Logger.i("splitMemoBean-start importTime = " + importTime + "  startTime = " + this.startTime);
        if (!this.scopeJobIsActive || (l = this.startTime) == null || importTime != l.longValue()) {
            Logger.i("scopeJobIsActive is false or importTime error");
            return;
        }
        this.splitCount = 0;
        this.imageCount = 0;
        this.isLastData = false;
        ArrayList<Note> arrayList = this.insertDBDataList;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList<String> arrayList2 = this.compressImageList;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        MemoBean memoBean = memoNote.memoBean;
        this.newNote = new Note(memoNote);
        this.newNoteJsonArray = new JSONArray();
        List<ImageBean> list2 = memoBean != null ? memoBean.memoDataImage : null;
        if (list2 != null) {
            for (ImageBean it : list2) {
                Intrinsics.checkNotNullExpressionValue(it, "it");
                splitCaptureImage(it, memoNote);
            }
        }
        if (memoBean != null && (list = memoBean.listInk) != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                MemoListBean inkValue = (MemoListBean) obj;
                if (!this.scopeJobIsActive || (l2 = this.startTime) == null || importTime != l2.longValue()) {
                    Logger.i("scopeJobIsActive is false or importTime error");
                    return;
                }
                if (i == memoBean.listInk.size() - 1) {
                    String str = memoBean.myScriptPath;
                    Intrinsics.checkNotNullExpressionValue(str, "memoBean.myScriptPath");
                    if (str.length() == 0) {
                        this.isLastData = true;
                    }
                }
                Logger.i("memoBean?.listInk?.forEach type = " + inkValue.type + "  isLastData = " + this.isLastData);
                int i3 = inkValue.type;
                if (i3 == 1) {
                    Intrinsics.checkNotNullExpressionValue(inkValue, "inkValue");
                    splitImage(context, inkValue, memoNote);
                } else if (i3 == 2) {
                    Intrinsics.checkNotNullExpressionValue(inkValue, "inkValue");
                    splitText(inkValue, memoNote);
                }
                i = i2;
            }
        }
        StringBuilder sbAppend = new StringBuilder().append("memoBean.myScriptPath.isNotEmpty() = ");
        String str2 = memoBean.myScriptPath;
        Intrinsics.checkNotNullExpressionValue(str2, "memoBean.myScriptPath");
        Logger.i(sbAppend.append(str2.length() > 0).append(" memoBean.myScriptThumbImgPath = ").append(memoBean.myScriptThumbImgPath).append(" memoBean.myScriptPath = ").append(memoBean.myScriptPath).toString());
        String str3 = memoBean.myScriptPath;
        Intrinsics.checkNotNullExpressionValue(str3, "memoBean.myScriptPath");
        if (str3.length() > 0) {
            Logger.i("splitTuYa");
            Intrinsics.checkNotNullExpressionValue(memoBean, "memoBean");
            splitTuYa(memoBean);
        }
        Logger.i("splitMemoBean-end");
        compressBigImage(context, importTime);
    }

    private final void splitTuYa(MemoBean memoBean) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 4);
        jSONObject.put("name", memoBean.myScriptThumbImgPath);
        jSONObject.put("folder", memoBean.myScriptPath);
        jSONObject.put("width", memoBean.graffitiViewWidth);
        jSONObject.put("height", memoBean.graffitiViewHeight);
        jSONObject.put(ConvertContract.GRAFFITI.TOP_LINE, 0);
        jSONObject.put(ConvertContract.GRAFFITI.BOTTOM_LINE, 0);
        jSONObject.put(ConvertContract.GRAFFITI.OFFSET_Y, 0);
        jSONObject.put(ConvertContract.GRAFFITI.TOP_OFFSET_Y, 0);
        jSONObject.put(ConvertContract.GRAFFITI.BOTTOM_OFFSET_Y, 0);
        jSONObject.put(ConvertContract.GRAFFITI.CONTENT_HEIGHT, 0);
        jSONObject.put(ConvertContract.GRAFFITI.SPAN_HEIGHT_TYPE, 0);
        jSONObject.put(ConvertContract.GRAFFITI.MEMO_DATA_GRAFFITI, 1);
        JSONArray jSONArray = this.newNoteJsonArray;
        if (jSONArray != null) {
            jSONArray.put(jSONObject);
        }
        Note note = this.newNote;
        if (note != null) {
            note.setData(String.valueOf(this.newNoteJsonArray));
        }
        addNoteToList(this.newNote);
    }

    private final void splitCaptureImage(ImageBean imageBean, MemoNote memoNote) throws JSONException {
        this.imageCount++;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 1);
        jSONObject.put("name", imageBean.name + ".jpg");
        jSONObject.put("folder", imageBean.folder);
        jSONObject.put("sizeType", 2);
        jSONObject.put("width", Float.valueOf(imageBean.width));
        jSONObject.put("height", Float.valueOf(imageBean.height));
        jSONObject.put("scale", false);
        JSONArray jSONArray = this.newNoteJsonArray;
        if (jSONArray != null) {
            jSONArray.put(jSONObject);
        }
        Logger.i("splitCaptureImage imageCount = " + this.imageCount + "   name = " + imageBean.name + "  it.folder = " + imageBean.folder + ' ');
        if (this.imageCount == 10) {
            addNoteToList(this.newNote);
            this.splitCount++;
            Note note = new Note(memoNote);
            this.newNote = note;
            StringBuilder sb = new StringBuilder();
            Note note2 = this.newNote;
            note.setTitle(sb.append(note2 != null ? note2.getTitle() : null).append('-').append(this.splitCount).toString());
        }
    }

    private final void putImageToJson(MemoListBean memoListBean, MemoNote memoNote) throws JSONException {
        this.imageCount++;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 1);
        String str = memoListBean.path;
        Intrinsics.checkNotNullExpressionValue(str, "memoListBean.path");
        jSONObject.put("name", getImageName(str));
        String str2 = memoListBean.path;
        Intrinsics.checkNotNullExpressionValue(str2, "memoListBean.path");
        jSONObject.put("folder", getImageFolder(str2));
        jSONObject.put("sizeType", 2);
        jSONObject.put("width", Float.valueOf(memoListBean.width));
        jSONObject.put("height", Float.valueOf(memoListBean.height));
        jSONObject.put("scale", false);
        JSONArray jSONArray = this.newNoteJsonArray;
        if (jSONArray != null) {
            jSONArray.put(jSONObject);
        }
        Logger.i("putImageToJson imageCount = " + this.imageCount + "   image.path = " + memoListBean.path);
        if (this.imageCount == 10 || this.isLastData) {
            addNoteToList(this.newNote);
            if (this.isLastData) {
                return;
            }
            this.splitCount++;
            Note note = new Note(memoNote);
            this.newNote = note;
            StringBuilder sb = new StringBuilder();
            Note note2 = this.newNote;
            note.setTitle(sb.append(note2 != null ? note2.getTitle() : null).append('-').append(this.splitCount).toString());
        }
    }

    private final void splitImage(Context context, MemoListBean memoListBean, MemoNote memoNote) throws JSONException {
        String str = memoListBean.path;
        Intrinsics.checkNotNullExpressionValue(str, "memoListBean.path");
        String imageName = getImageName(str);
        String str2 = memoListBean.path;
        Intrinsics.checkNotNullExpressionValue(str2, "memoListBean.path");
        final String str3 = (context != null ? context.getFilesDir() : null) + File.separator + MemoAppDataUtils.IMAGEPATH + File.separator + getImageFolder(str2) + File.separator + imageName;
        Uri uriFromPath = UriUtils.getUriFromPath(context, str3);
        File file = new File(StringsKt.trim((CharSequence) str3).toString());
        Logger.i("bitmap path = " + str3 + "  uri = " + uriFromPath + "  imageFile.length = " + file.length());
        if (file.length() > ImageUtils.MAX_PICTURE_MEMORY) {
            ArrayList<String> arrayList = this.compressImageList;
            if (arrayList != null) {
                arrayList.add(str3);
                return;
            }
            return;
        }
        ReentrantLock reentrantLock = this.lock;
        reentrantLock.lock();
        if (context != null) {
            try {
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        this.constants.await();
        Unit unit = Unit.INSTANCE;
        reentrantLock.unlock();
        putImageToJson(memoListBean, memoNote);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zoomBitmapByHeight(String path, Bitmap oldBitmap, float newHeight) {
        File file = new File(StringsKt.trim((CharSequence) path).toString());
        int height = oldBitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(1.0f, newHeight / height);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(oldBitmap, 0, 0, oldBitmap.getWidth(), height, matrix, true);
        Logger.i("newBitmap.height = " + bitmapCreateBitmap.getHeight() + " width = " + bitmapCreateBitmap.getWidth());
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        FileHelper.writeFileFromIS(file, new ByteArrayInputStream(byteArrayOutputStream.toByteArray()), false);
    }

    private final void compressBigImage(Context context, long importTime) {
        Long l;
        Logger.i("compressBigImage importTime = " + importTime + "  startTime = " + this.startTime);
        if (!this.scopeJobIsActive || (l = this.startTime) == null || importTime != l.longValue()) {
            Logger.i("scopeJobIsActive is false or importTime error");
            return;
        }
        ArrayList<String> arrayList = this.compressImageList;
        if (arrayList != null) {
            int i = 0;
            for (Object obj : arrayList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                Logger.i("compressBigImage " + i);
                MemoAppDataUtils.INSTANCE.compressImage(context, (String) obj);
                i = i2;
            }
        }
        Logger.i("compressBigImage end and time = " + importTime + "  startTime = " + this.startTime);
        Long l2 = this.startTime;
        if (l2 != null && importTime == l2.longValue()) {
            getInsertMemoNoteData().postValue(true);
        }
    }

    private final void splitText(MemoListBean memoListBean, MemoNote memoNote) throws JSONException {
        String str = memoListBean.text;
        Intrinsics.checkNotNullExpressionValue(str, "memoListBean.text");
        String strReplace = new Regex("￼").replace(str, "");
        int i = 1;
        int length = strReplace.length() - 1;
        int i2 = 0;
        boolean z = false;
        while (i2 <= length) {
            boolean z2 = Intrinsics.compare((int) strReplace.charAt(!z ? i2 : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i2++;
            } else {
                z = true;
            }
        }
        String strReplaceBlank = Utils.replaceBlank(strReplace.subSequence(i2, length + 1).toString());
        Logger.i("splitText textString.length = " + str.length() + "  str.length = " + strReplaceBlank.length());
        int length2 = this.textNumber + strReplaceBlank.length();
        int i3 = 20000;
        if (length2 <= 20000) {
            putTextToJson(str);
            this.textNumber = length2;
            return;
        }
        if (this.textNumber > 0) {
            addNoteToList(this.newNote);
            this.splitCount++;
            Note note = new Note(memoNote);
            this.newNote = note;
            StringBuilder sb = new StringBuilder();
            Note note2 = this.newNote;
            note.setTitle(sb.append(note2 != null ? note2.getTitle() : null).append('-').append(this.splitCount).toString());
        }
        if (strReplaceBlank.length() < 20000) {
            putTextToJson(str);
            this.textNumber = strReplaceBlank.length();
            return;
        }
        int length3 = strReplaceBlank.length() / 20000;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < length3) {
            Logger.i("splitTextCount: " + length3 + "  i: " + i4);
            i5 += 20000;
            int i7 = i;
            while (i7 > 0) {
                Logger.i("textStartIndex: " + i6 + "  textEndIndex : " + i5);
                String strSubstring = str.substring(i6, i5);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                String strReplace2 = new Regex("￼").replace(strSubstring, "");
                int length4 = strReplace2.length() - i;
                int i8 = 0;
                boolean z3 = false;
                while (true) {
                    i6 = i6;
                    if (i8 > length4) {
                        break;
                    }
                    boolean z4 = Intrinsics.compare((int) strReplace2.charAt(!z3 ? i8 : length4), 32) <= 0;
                    if (z3) {
                        if (!z4) {
                            break;
                        } else {
                            length4--;
                        }
                    } else if (z4) {
                        i8++;
                    } else {
                        z3 = true;
                    }
                }
                int length5 = Utils.replaceBlank(strReplace2.subSequence(i8, length4 + 1).toString()).length();
                i3 = 20000;
                i7 = 20000 - length5;
                if (i7 > 0) {
                    i5 += i7;
                    i6 = i6;
                } else {
                    generateNewTextNote(strSubstring, memoNote);
                    i6 = i5;
                }
                i = 1;
            }
            i4++;
            i = 1;
        }
        if (strReplaceBlank.length() - (length3 * i3) > 0) {
            String strSubstring2 = str.substring(i5, str.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
            String strReplace3 = new Regex("￼").replace(strSubstring2.toString(), "");
            int length6 = strReplace3.length() - 1;
            boolean z5 = false;
            int i9 = 0;
            while (i9 <= length6) {
                boolean z6 = Intrinsics.compare((int) strReplace3.charAt(!z5 ? i9 : length6), 32) <= 0;
                if (z5) {
                    if (!z6) {
                        break;
                    } else {
                        length6--;
                    }
                } else if (z6) {
                    i9++;
                } else {
                    z5 = true;
                }
            }
            String strReplaceBlank2 = Utils.replaceBlank(strReplace3.subSequence(i9, length6 + 1).toString());
            Logger.i("temStr.length = " + strReplaceBlank2.length());
            putTextToJson(strSubstring2);
            this.textNumber = strReplaceBlank2.length();
        }
    }

    private final void putTextToJson(String textString) throws JSONException {
        String str = textString;
        if (str.length() > 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 0);
            jSONObject.put("text", textString + '\n');
            JSONArray jSONArray = this.newNoteJsonArray;
            if (jSONArray != null) {
                jSONArray.put(jSONObject);
            }
        }
        StringBuilder sbAppend = new StringBuilder().append("textString.isNotEmpty() = ").append(str.length() > 0).append("  newNoteJsonArray.length = ");
        JSONArray jSONArray2 = this.newNoteJsonArray;
        Logger.i(sbAppend.append(jSONArray2 != null ? Integer.valueOf(jSONArray2.length()) : null).toString());
        if (this.isLastData) {
            JSONArray jSONArray3 = this.newNoteJsonArray;
            if ((jSONArray3 != null ? jSONArray3.length() : 0) > 0) {
                Logger.i("putTextToJson add to list");
                addNoteToList(this.newNote);
            }
        }
    }

    private final void generateNewTextNote(String textString, MemoNote memoNote) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 0);
        jSONObject.put("text", textString);
        JSONArray jSONArray = this.newNoteJsonArray;
        if (jSONArray != null) {
            jSONArray.put(jSONObject);
        }
        addNoteToList(this.newNote);
        this.splitCount++;
        Note note = new Note(memoNote);
        this.newNote = note;
        StringBuilder sb = new StringBuilder();
        Note note2 = this.newNote;
        note.setTitle(sb.append(note2 != null ? note2.getTitle() : null).append('-').append(this.splitCount).toString());
    }

    public final void insertDb() {
        Note[] noteArr;
        ArrayList<Note> arrayList = this.insertDBDataList;
        if (arrayList != null) {
            Object[] array = arrayList.toArray(new Note[0]);
            Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            noteArr = (Note[]) array;
        } else {
            noteArr = null;
        }
        Logger.i("insertDb noteArray.size =  " + (noteArr != null ? Integer.valueOf(noteArr.length) : null));
        if (noteArr != null) {
            this.noteRepository.insertAll((Note[]) Arrays.copyOf(noteArr, noteArr.length));
        }
    }

    private final void addNoteToList(Note note) {
        ArrayList<Note> arrayList;
        this.imageCount = 0;
        this.textNumber = 0;
        if (note != null) {
            note.setData(String.valueOf(this.newNoteJsonArray));
        }
        if (note != null && (arrayList = this.insertDBDataList) != null) {
            arrayList.add(note);
        }
        StringBuilder sbAppend = new StringBuilder().append("addNoteToList size = ");
        ArrayList<Note> arrayList2 = this.insertDBDataList;
        Logger.i(sbAppend.append(arrayList2 != null ? Integer.valueOf(arrayList2.size()) : null).append("  note.title = ").append(note != null ? note.getTitle() : null).toString());
        this.newNoteJsonArray = new JSONArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void copyFolder(Context context) throws Throwable {
        FileHelper.copyFolder((context != null ? context.getDataDir() : null) + MemoAppDataUtils.OLDDIRPATH, ImageUtils.getImageRootPath());
    }

    private final String getImageName(String path) {
        String name = new File(StringsKt.trim((CharSequence) path).toString()).getName();
        Logger.i("getImageName imageName = " + name);
        return name;
    }

    private final String getImageFolder(String path) {
        String parent = new File(StringsKt.trim((CharSequence) path).toString()).getParent();
        if (parent == null) {
            return null;
        }
        String str = parent;
        if (!StringsKt.contains$default((CharSequence) str, (CharSequence) MemoAppDataUtils.OLDFOLDER, false, 2, (Object) null)) {
            return null;
        }
        String strSubstring = parent.substring(StringsKt.indexOf$default((CharSequence) str, MemoAppDataUtils.OLDFOLDER, 0, false, 6, (Object) null) + 17 + 1, parent.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        Logger.i("imageFolder = " + strSubstring + ' ');
        return strSubstring;
    }
}
