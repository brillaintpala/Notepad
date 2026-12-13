package com.zui.notes.main.ui.edit.voice;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.data.utils.DataUtil;
import com.zui.notes.main.R;
import com.zui.notes.main.converter.olddata.ThreadExecutor;
import com.zui.notes.main.ui.edit.spans.VoiceSpan;
import com.zui.notes.main.ui.edit.voice.line.AnimBar;
import com.zui.notes.main.ui.edit.voice.line.data.Source;
import com.zui.notes.main.ui.edit.voice.line.data.SourceMock;
import com.zui.notes.main.ui.edit.voice.recog.IVoiceIdentify;
import com.zui.notes.main.ui.edit.voice.recog.Recognizer;
import com.zui.notes.main.utils.ApplicationContext;
import com.zui.notes.main.utils.DeviceUtils;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.sync.cloud.IDataSync;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.NetworkUtils;
import com.zui.notes.utils.SystemProps;
import dagger.hilt.android.EntryPointAccessors;
import java.io.File;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: AddVoicePopupWindow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 a2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002abB\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u0006\u0010>\u001a\u00020?J\b\u0010@\u001a\u00020?H\u0002J\b\u0010A\u001a\u00020?H\u0002J\b\u0010B\u001a\u00020?H\u0016J\b\u0010C\u001a\u00020?H\u0016J\u001a\u0010D\u001a\u00020?2\b\u0010E\u001a\u0004\u0018\u0001022\u0006\u0010F\u001a\u00020!H\u0016J\u0012\u0010G\u001a\u00020?2\b\u0010H\u001a\u0004\u0018\u000102H\u0016J\u0012\u0010I\u001a\u00020?2\b\u0010H\u001a\u0004\u0018\u000102H\u0016J\b\u0010J\u001a\u00020?H\u0016J\u0017\u0010K\u001a\u00020?2\b\u0010F\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0002\u0010LJ\u0018\u0010M\u001a\u00020\u00162\u0006\u0010N\u001a\u00020\u00062\u0006\u0010O\u001a\u00020PH\u0017J\u0010\u0010Q\u001a\u00020?2\u0006\u0010R\u001a\u00020!H\u0016J\u0010\u0010S\u001a\u00020?2\u0006\u0010T\u001a\u00020.H\u0002J\u0010\u0010U\u001a\u00020?2\u0006\u0010H\u001a\u000202H\u0002J\u0012\u0010V\u001a\u00020?2\b\u0010W\u001a\u0004\u0018\u00010XH\u0002J&\u0010Y\u001a\u00020?2\u0006\u0010Z\u001a\u00020!2\u0006\u0010[\u001a\u00020!2\u0006\u0010\\\u001a\u00020!2\u0006\u0010]\u001a\u00020!J\b\u0010^\u001a\u00020?H\u0003J\u0006\u0010_\u001a\u00020?J\u0006\u0010`\u001a\u00020?R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010,X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00105\u001a\u0004\u0018\u000106X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00107\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00108\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00109\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010;\u001a\b\u0012\u0004\u0012\u00020!0<X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010=\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006c"}, d2 = {"Lcom/zui/notes/main/ui/edit/voice/AddVoicePopupWindow;", "Landroid/widget/PopupWindow;", "Landroid/view/View$OnTouchListener;", "Landroid/widget/PopupWindow$OnDismissListener;", "Lcom/zui/notes/main/ui/edit/voice/recog/IVoiceIdentify;", "mView", "Landroid/view/View;", "activity", "Landroid/app/Activity;", "(Landroid/view/View;Landroid/app/Activity;)V", "dbRepository", "Lcom/zui/notes/data/repository/DbRepository;", "getDbRepository", "()Lcom/zui/notes/data/repository/DbRepository;", "dbRepository$delegate", "Lkotlin/Lazy;", "iDataSync", "Lcom/zui/notes/sync/cloud/IDataSync;", "getIDataSync", "()Lcom/zui/notes/sync/cloud/IDataSync;", "iDataSync$delegate", "isCanceled", "", "isConnected", "isLongClick", "isOneShowTime", "mContext", "Landroid/content/Context;", "mHandler", "Landroid/os/Handler;", "mJsonArray", "Lorg/json/JSONArray;", "mNavigationBarBottom", "", "mNavigationBarRight", "mNoteInfo", "Lcom/zui/notes/data/entity/Note;", "mPopImgBtn", "Lcom/zui/notes/main/ui/edit/voice/RoundProgressBar;", "mPopImgClose", "Landroid/widget/ImageView;", "mPopTvInfo", "Landroid/widget/TextView;", "mPopVoiceLineView", "Lcom/zui/notes/main/ui/edit/voice/line/AnimBar;", "mRecodeTime", "", "mRecognizer", "Lcom/zui/notes/main/ui/edit/voice/recog/Recognizer;", "mResults", "", "mTimeDown", "", "mTimer", "Ljava/util/Timer;", "mVoiceFilePath", "mVoiceName", "mVoicePath", "maxRecordTimeToStop", "source", "Lcom/zui/notes/main/ui/edit/voice/line/data/Source;", "stopRecord", "clear", "", "deleteOldFile", "initSingleFlow", "onDismiss", "onEnd", "onError", "message", "errorCode", "onIntermediateResult", "result", "onResult", "onStart", "onStopVoice", "(Ljava/lang/Integer;)V", "onTouch", "v", NotificationCompat.CATEGORY_EVENT, "Landroid/view/MotionEvent;", "onVolumeChanged", "volume", "saveData", "recodeTime", "savePlainText", "saveVoiceSpan", "span", "Lcom/zui/notes/main/ui/edit/spans/VoiceSpan;", "setNavigationBarRect", "left", "top", "right", "bottom", "setPadding", "show", "stop", "Companion", "VoiceEntryPoint", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AddVoicePopupWindow extends PopupWindow implements View.OnTouchListener, PopupWindow.OnDismissListener, IVoiceIdentify {
    private static final int MAX_RECORD_TIME = 60;
    private static final int MIN_RECORD_TIME = 2;
    private final Activity activity;

    /* JADX INFO: renamed from: dbRepository$delegate, reason: from kotlin metadata */
    private final Lazy dbRepository;

    /* JADX INFO: renamed from: iDataSync$delegate, reason: from kotlin metadata */
    private final Lazy iDataSync;
    private boolean isCanceled;
    private boolean isConnected;
    private boolean isLongClick;
    private boolean isOneShowTime;
    private final Context mContext;
    private final Handler mHandler;
    private JSONArray mJsonArray;
    private int mNavigationBarBottom;
    private int mNavigationBarRight;
    private Note mNoteInfo;
    private RoundProgressBar mPopImgBtn;
    private ImageView mPopImgClose;
    private TextView mPopTvInfo;
    private AnimBar mPopVoiceLineView;
    private float mRecodeTime;
    private Recognizer mRecognizer;
    private String mResults;
    private long mTimeDown;
    private Timer mTimer;
    private final View mView;
    private String mVoiceFilePath;
    private String mVoiceName;
    private String mVoicePath;
    private boolean maxRecordTimeToStop;
    private final Source<Integer> source;
    private boolean stopRecord;

    /* JADX INFO: compiled from: AddVoicePopupWindow.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/zui/notes/main/ui/edit/voice/AddVoicePopupWindow$VoiceEntryPoint;", "", "dataSync", "Lcom/zui/notes/sync/cloud/IDataSync;", "dbRepository", "Lcom/zui/notes/data/repository/DbRepository;", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface VoiceEntryPoint {
        IDataSync dataSync();

        DbRepository dbRepository();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddVoicePopupWindow(View mView, Activity activity) {
        super(mView, -1, -1);
        Intrinsics.checkNotNullParameter(mView, "mView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.mView = mView;
        this.activity = activity;
        this.isOneShowTime = true;
        this.isConnected = true;
        Context context = mView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "mView.context");
        this.mContext = context;
        this.mResults = "";
        this.mJsonArray = new JSONArray();
        this.source = new SourceMock();
        this.iDataSync = LazyKt.lazy(new Function0<IDataSync>() { // from class: com.zui.notes.main.ui.edit.voice.AddVoicePopupWindow$iDataSync$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final IDataSync invoke() {
                EntryPointAccessors entryPointAccessors = EntryPointAccessors.INSTANCE;
                return ((AddVoicePopupWindow.VoiceEntryPoint) EntryPointAccessors.fromApplication(ApplicationContext.INSTANCE.getContext(), AddVoicePopupWindow.VoiceEntryPoint.class)).dataSync();
            }
        });
        this.dbRepository = LazyKt.lazy(new Function0<DbRepository>() { // from class: com.zui.notes.main.ui.edit.voice.AddVoicePopupWindow$dbRepository$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final DbRepository invoke() {
                EntryPointAccessors entryPointAccessors = EntryPointAccessors.INSTANCE;
                return ((AddVoicePopupWindow.VoiceEntryPoint) EntryPointAccessors.fromApplication(ApplicationContext.INSTANCE.getContext(), AddVoicePopupWindow.VoiceEntryPoint.class)).dbRepository();
            }
        });
        final Looper looperMyLooper = Looper.myLooper();
        looperMyLooper = looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper;
        this.mHandler = new Handler(looperMyLooper) { // from class: com.zui.notes.main.ui.edit.voice.AddVoicePopupWindow$mHandler$1
            @Override // android.os.Handler
            public void handleMessage(Message msg) throws Throwable {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                int i = msg.what;
                if (i == 1) {
                    this.this$0.maxRecordTimeToStop = true;
                    this.this$0.stop();
                } else {
                    if (i != 2) {
                        return;
                    }
                    Utils.showToast(this.this$0.mContext, this.this$0.mContext.getString(R.string.voice_time_tip));
                }
            }
        };
        initSingleFlow();
    }

    private final IDataSync getIDataSync() {
        return (IDataSync) this.iDataSync.getValue();
    }

    private final DbRepository getDbRepository() {
        return (DbRepository) this.dbRepository.getValue();
    }

    private final void initSingleFlow() {
        this.mPopImgBtn = (RoundProgressBar) this.mView.findViewById(R.id.popImgBtn);
        this.mPopImgClose = (ImageView) this.mView.findViewById(R.id.popImgClose);
        this.mPopVoiceLineView = (AnimBar) this.mView.findViewById(R.id.popVoiceLineView);
        this.mPopTvInfo = (TextView) this.mView.findViewById(R.id.popTvInfo);
        this.mView.setOnTouchListener(this);
        setPadding();
        setClippingEnabled(false);
    }

    public final void show() {
        Logger.d("show:mRecodeTime=" + this.mRecodeTime);
        this.maxRecordTimeToStop = false;
        this.mRecodeTime = 0.0f;
        this.stopRecord = false;
        boolean zIsConnected = NetworkUtils.INSTANCE.isConnected(ApplicationContext.INSTANCE.getContext());
        this.isConnected = true;
        if (!zIsConnected) {
            this.isConnected = false;
            Context context = this.mContext;
            Utils.showToast(context, context.getString(R.string.sync_error_network_not_available));
            return;
        }
        setOutsideTouchable(false);
        setFocusable(true);
        setAnimationStyle(R.style.popwin_anim_style);
        showAtLocation(this.mView, 80, 0, 0);
        setOnDismissListener(this);
        this.mNoteInfo = new Note(true);
        this.mVoiceName = DataUtil.INSTANCE.createVoiceName(this.mContext);
        DataUtil dataUtil = DataUtil.INSTANCE;
        Context context2 = this.mContext;
        Note note = this.mNoteInfo;
        this.mVoiceFilePath = dataUtil.getImageFolderPath(context2, note != null ? note.getVoiceFolder() : null);
        this.mVoicePath = this.mVoiceFilePath + File.separator + this.mVoiceName;
        this.mRecognizer = new Recognizer(this.mContext, this);
        RoundProgressBar roundProgressBar = this.mPopImgBtn;
        if (roundProgressBar != null) {
            roundProgressBar.setMax(60);
        }
        Recognizer recognizer = this.mRecognizer;
        if (recognizer != null) {
            recognizer.start(this.mVoiceFilePath, this.mVoiceName);
        }
        this.source.setOnDataFeedListener(new C00771());
    }

    /* JADX INFO: renamed from: com.zui.notes.main.ui.edit.voice.AddVoicePopupWindow$show$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: AddVoicePopupWindow.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    static final class C00771 extends Lambda implements Function1<List<? extends Integer>, Unit> {
        C00771() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends Integer> list) {
            invoke2((List<Integer>) list);
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final List<Integer> it) {
            Intrinsics.checkNotNullParameter(it, "it");
            Activity activity = (Activity) AddVoicePopupWindow.this.mContext;
            final AddVoicePopupWindow addVoicePopupWindow = AddVoicePopupWindow.this;
            activity.runOnUiThread(new Runnable() { // from class: com.zui.notes.main.ui.edit.voice.AddVoicePopupWindow$show$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    AddVoicePopupWindow.C00771.m269invoke$lambda0(addVoicePopupWindow, it);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
        public static final void m269invoke$lambda0(AddVoicePopupWindow this$0, List it) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(it, "$it");
            AnimBar animBar = this$0.mPopVoiceLineView;
            if (animBar != null) {
                animBar.setData(it);
            }
        }
    }

    private final void onStopVoice(Integer errorCode) {
        if (this.isCanceled || !this.isConnected) {
            deleteOldFile();
        } else if (errorCode == null) {
            Logger.d("onStopVoice:mRecodeTime<MIN_RECORD_TIME=" + this.mRecodeTime + "<2,isLongClick=" + this.isLongClick + ",maxRecordTimeToStop=" + this.maxRecordTimeToStop);
            if (this.mRecodeTime < 2.0f && this.isLongClick) {
                Context context = this.mContext;
                Utils.showToast(context, context.getString(R.string.voice_time_small));
                deleteOldFile();
                dismiss();
                return;
            }
        } else if (errorCode.intValue() == 8) {
            Utils.showToast(this.mContext, R.string.sync_error_network_not_available);
        } else {
            Utils.showToast(this.mContext, R.string.network_connection_erro);
        }
        Logger.d("onStopVoice:maxRecordTimeToStop=" + this.maxRecordTimeToStop);
        if (isShowing()) {
            dismiss();
        }
    }

    @Override // com.zui.notes.main.ui.edit.voice.recog.IVoiceIdentify
    public void onStart() {
        Timer timer = new Timer();
        this.mTimer = timer;
        timer.schedule(new TimerTask() { // from class: com.zui.notes.main.ui.edit.voice.AddVoicePopupWindow.onStart.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                AddVoicePopupWindow.this.mRecodeTime += 1.0f;
                RoundProgressBar roundProgressBar = AddVoicePopupWindow.this.mPopImgBtn;
                if (roundProgressBar != null) {
                    roundProgressBar.setProgress((int) AddVoicePopupWindow.this.mRecodeTime);
                }
                if (AddVoicePopupWindow.this.mRecodeTime < 60.0f && AddVoicePopupWindow.this.mRecodeTime >= 50.0f && AddVoicePopupWindow.this.isOneShowTime) {
                    AddVoicePopupWindow.this.isOneShowTime = false;
                    AddVoicePopupWindow.this.mHandler.sendEmptyMessage(2);
                }
                if (AddVoicePopupWindow.this.mRecodeTime >= 60.0f) {
                    AddVoicePopupWindow.this.mHandler.sendEmptyMessage(1);
                    cancel();
                }
            }
        }, 0L, 1000L);
    }

    @Override // com.zui.notes.main.ui.edit.voice.recog.IVoiceIdentify
    public void onEnd() {
        this.isOneShowTime = true;
        onStopVoice(null);
    }

    @Override // com.zui.notes.main.ui.edit.voice.recog.IVoiceIdentify
    public void onResult(String result) {
        Logger.d("onResult:isCanceled=" + this.isCanceled + ",mRecodeTime=" + this.mRecodeTime);
        if (result != null) {
            this.mResults = result;
        }
        if (this.stopRecord) {
            if (!this.isCanceled) {
                float f = this.mRecodeTime;
                if (f >= 2.0f) {
                    saveData(f);
                    return;
                }
            }
            clear();
        }
    }

    @Override // com.zui.notes.main.ui.edit.voice.recog.IVoiceIdentify
    public void onIntermediateResult(String result) {
        if (result != null) {
            this.mResults = result;
        }
    }

    @Override // com.zui.notes.main.ui.edit.voice.recog.IVoiceIdentify
    public void onError(String message, int errorCode) {
        Logger.e("onError: " + message + "  " + errorCode);
        onStopVoice(Integer.valueOf(errorCode));
        clear();
    }

    @Override // com.zui.notes.main.ui.edit.voice.recog.IVoiceIdentify
    public void onVolumeChanged(int volume) {
        if (volume > 0) {
            this.source.begin(Integer.valueOf(volume));
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:61:0x0101  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) throws Throwable {
        RoundProgressBar roundProgressBar;
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        boolean z = false;
        if (action == 0) {
            if (event.getPointerId(event.getActionIndex()) == 0) {
                this.mTimeDown = System.currentTimeMillis();
                this.isLongClick = false;
                roundProgressBar = this.mPopImgBtn;
                if (roundProgressBar != null) {
                    roundProgressBar.setProgress(0);
                }
            }
        } else if (action == 1) {
            if (event.getPointerId(event.getActionIndex()) == 0 && !this.maxRecordTimeToStop) {
                stop();
            }
        } else if (action != 2) {
            if (action == 3) {
                Logger.d("onTouch:ACTION_CANCEL:mRecodeTime=" + this.mRecodeTime);
                stop();
            } else if (action != 5) {
                if (action == 6) {
                    if (event.getPointerId(event.getActionIndex()) == 0) {
                        stop();
                    }
                }
            } else if (event.getPointerId(event.getActionIndex()) == 0) {
                this.mTimeDown = System.currentTimeMillis();
                this.isLongClick = false;
                roundProgressBar = this.mPopImgBtn;
                if (roundProgressBar != null) {
                    roundProgressBar.setProgress(0);
                }
            }
        } else if (System.currentTimeMillis() - this.mTimeDown > 500) {
            this.isLongClick = true;
            Rect rect = new Rect();
            int[] iArr = new int[2];
            ImageView imageView = this.mPopImgClose;
            if (imageView != null) {
                imageView.getFocusedRect(rect);
            }
            ImageView imageView2 = this.mPopImgClose;
            if (imageView2 != null) {
                imageView2.getLocationOnScreen(iArr);
            }
            int i = iArr[0] + rect.left;
            int i2 = iArr[0] + rect.right;
            int rawX = (int) event.getRawX();
            int i3 = iArr[1] + rect.top;
            int i4 = iArr[1] + rect.bottom;
            int rawY = (int) event.getRawY();
            if ((i <= rawX && rawX <= i2) && rawY <= i4 && rawY >= i3) {
                z = true;
            }
            this.isCanceled = z;
            if (z && event.getPointerId(event.getActionIndex()) == 0) {
                TextView textView = this.mPopTvInfo;
                if (textView != null) {
                    textView.setText(this.mContext.getString(R.string.voice_popup_cancel));
                }
                ImageView imageView3 = this.mPopImgClose;
                if (imageView3 != null) {
                    imageView3.setImageResource(R.drawable.cancel_voice);
                }
            } else {
                TextView textView2 = this.mPopTvInfo;
                if (textView2 != null) {
                    textView2.setText(this.mContext.getString(R.string.voice_popup_tip));
                }
                ImageView imageView4 = this.mPopImgClose;
                if (imageView4 != null) {
                    imageView4.setImageResource(R.drawable.cancel_voice_normal);
                }
            }
        } else {
            this.isLongClick = false;
        }
        return true;
    }

    public final void stop() throws Throwable {
        Logger.d("stop:mRecodeTime=" + this.mRecodeTime);
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
        }
        this.stopRecord = true;
        Recognizer recognizer = this.mRecognizer;
        if (recognizer != null) {
            recognizer.stop();
        }
    }

    private final void saveData(float recodeTime) {
        Note note = this.mNoteInfo;
        if (note != null) {
            if (note != null) {
                String string = this.mContext.getString(R.string.voice_title);
                Intrinsics.checkNotNullExpressionValue(string, "mContext.getString(R.string.voice_title)");
                note.setTitle(string);
            }
            Note note2 = this.mNoteInfo;
            if (note2 != null) {
                note2.setSummary(this.mResults);
            }
            Note note3 = this.mNoteInfo;
            if (note3 != null) {
                StringBuilder sb = new StringBuilder();
                Note note4 = this.mNoteInfo;
                note3.setPlain(sb.append(note4 != null ? note4.getTitle() : null).append(this.mResults).toString());
            }
            VoiceSpan voiceSpan = new VoiceSpan();
            voiceSpan.setTimeLength((int) recodeTime);
            Note note5 = this.mNoteInfo;
            voiceSpan.setFolder(note5 != null ? note5.getVoiceFolder() : null);
            voiceSpan.setFileName(this.mVoiceName);
            voiceSpan.setResult(this.mResults);
            saveVoiceSpan(voiceSpan);
            savePlainText(this.mResults);
            Note note6 = this.mNoteInfo;
            if (note6 != null) {
                note6.setVoiceFiles(String.valueOf(this.mVoiceName));
            }
            Note note7 = this.mNoteInfo;
            if (note7 != null) {
                String string2 = this.mJsonArray.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "mJsonArray.toString()");
                note7.setData(string2);
            }
            getIDataSync().doNotesUpdateModifyTimeError(this.mNoteInfo);
            ThreadExecutor.execute(new Runnable() { // from class: com.zui.notes.main.ui.edit.voice.AddVoicePopupWindow$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    AddVoicePopupWindow.m267saveData$lambda2(this.f$0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: saveData$lambda-2, reason: not valid java name */
    public static final void m267saveData$lambda2(final AddVoicePopupWindow this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Note note = this$0.mNoteInfo;
        if (note != null) {
            DbRepository dbRepository = this$0.getDbRepository();
            Note note2 = this$0.mNoteInfo;
            Intrinsics.checkNotNull(note2);
            note.setId(Long.valueOf(dbRepository.insert(note2)));
        }
        ThreadExecutor.runOnUiThread(new Runnable() { // from class: com.zui.notes.main.ui.edit.voice.AddVoicePopupWindow$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AddVoicePopupWindow.m268saveData$lambda2$lambda1(this.f$0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: saveData$lambda-2$lambda-1, reason: not valid java name */
    public static final void m268saveData$lambda2$lambda1(AddVoicePopupWindow this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getIDataSync().autoSync();
        this$0.mJsonArray = new JSONArray();
        this$0.mNoteInfo = null;
        this$0.mContext.sendBroadcast(new Intent("com.zui.notes.UPDATE_LIST"), "com.zui.notes.broadcast_PERMISSION");
        this$0.clear();
    }

    private final void deleteOldFile() {
        String str = this.mVoicePath;
        if (str != null) {
            new File(str).delete();
        }
        String str2 = this.mVoiceFilePath;
        if (str2 != null) {
            new File(str2).delete();
        }
    }

    private final void savePlainText(String result) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 0);
            jSONObject.put("text", result);
            this.mJsonArray.put(jSONObject);
        } catch (JSONException e) {
            Logger.e("JSONException:" + e);
        }
    }

    private final void saveVoiceSpan(VoiceSpan span) {
        if (span != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                String fileName = span.getFileName();
                String folder = span.getFolder();
                if (!TextUtils.isEmpty(fileName) && !TextUtils.isEmpty(folder)) {
                    jSONObject.put("type", 3);
                    jSONObject.put("name", span.getFileName());
                    jSONObject.put("folder", span.getFolder());
                    jSONObject.put("length", span.getTimeLength());
                    jSONObject.put("result", span.getResult());
                    this.mJsonArray.put(jSONObject);
                    return;
                }
                throw new IllegalStateException("voice name or folder can't be null. name " + fileName + ", folder " + folder);
            } catch (JSONException e) {
                Logger.e("JSONException:" + e);
            }
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() throws Throwable {
        Recognizer recognizer = this.mRecognizer;
        if (recognizer != null) {
            recognizer.release();
        }
    }

    public final void clear() {
        Logger.d("clear:mRecodeTime=" + this.mRecodeTime);
        this.mResults = "";
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
        }
        this.isCanceled = false;
        TextView textView = this.mPopTvInfo;
        if (textView != null) {
            textView.setText(this.mContext.getString(R.string.voice_popup_tip));
        }
        ImageView imageView = this.mPopImgClose;
        if (imageView != null) {
            imageView.setImageResource(R.drawable.cancel_voice_normal);
        }
    }

    public final void setNavigationBarRect(int left, int top, int right, int bottom) {
        this.mNavigationBarRight = right;
        this.mNavigationBarBottom = bottom;
        initSingleFlow();
    }

    private final void setPadding() {
        boolean zIsFullScreen = Utils.isFullScreen(this.activity);
        if (SystemProps.isPCMode() && !zIsFullScreen) {
            this.mView.setPadding(0, 0, 0, 0);
            return;
        }
        if (SystemProps.isPCMode() && zIsFullScreen) {
            this.mView.setPadding(0, 0, 0, this.mNavigationBarBottom);
            return;
        }
        if (!SystemProps.isPCMode() && DeviceUtils.isPad()) {
            this.mView.setPadding(0, 0, this.mNavigationBarRight, this.mNavigationBarBottom);
            return;
        }
        if (SystemProps.isPhone() && DeviceUtils.isOrientationLand2(this.activity) && !this.activity.isInMultiWindowMode()) {
            this.mView.setPadding(0, 0, this.mNavigationBarRight, 0);
            return;
        }
        if (SystemProps.isPhone() && DeviceUtils.isOrientationLand2(this.activity) && this.activity.isInMultiWindowMode() && Utils.getSplitScreenOrder(this.activity) == 1) {
            this.mView.setPadding(0, 0, 0, 0);
            return;
        }
        if (SystemProps.isPhone() && DeviceUtils.isOrientationLand2(this.activity) && this.activity.isInMultiWindowMode() && Utils.getSplitScreenOrder(this.activity) == 2) {
            this.mView.setPadding(0, 0, this.mNavigationBarRight, 0);
            return;
        }
        if (SystemProps.isPhone() && !DeviceUtils.isOrientationLand2(this.activity) && !this.activity.isInMultiWindowMode()) {
            this.mView.setPadding(0, 0, 0, this.mNavigationBarBottom);
            return;
        }
        if (SystemProps.isPhone() && !DeviceUtils.isOrientationLand2(this.activity) && this.activity.isInMultiWindowMode() && Utils.getSplitScreenOrder(this.activity) == 1) {
            this.mView.setPadding(0, 0, 0, 0);
            return;
        }
        if (!SystemProps.isPhone() || DeviceUtils.isOrientationLand2(this.activity) || !this.activity.isInMultiWindowMode() || Utils.getSplitScreenOrder(this.activity) != 2) {
            this.mView.setPadding(0, 0, 0, 0);
        } else {
            this.mView.setPadding(0, 0, 0, this.mNavigationBarBottom);
        }
    }
}
