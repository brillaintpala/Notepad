package com.zui.notes.main.ui.edit.voice;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.zui.notes.main.R;
import com.zui.notes.main.ui.edit.voice.line.AnimBar;
import com.zui.notes.main.ui.edit.voice.line.data.Source;
import com.zui.notes.main.ui.edit.voice.line.data.SourceMock;
import com.zui.notes.main.ui.edit.voice.recog.IVoiceIdentify;
import com.zui.notes.main.ui.edit.voice.recog.Recognizer;
import com.zui.notes.main.utils.ApplicationContext;
import com.zui.notes.main.utils.ContextHelper;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.utils.DeviceUtils;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ScreenUtils;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: RecordVoiceButton.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u0000 U2\u00020\u00012\u00020\u0002:\u0002UVB\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\u000bJ\b\u00103\u001a\u000204H\u0002J\b\u00105\u001a\u000204H\u0002J\u000e\u00106\u001a\u00020\r2\u0006\u00107\u001a\u000208J\u0006\u00109\u001a\u00020\u001aJ\u0006\u0010:\u001a\u00020\u0004J\u0010\u0010;\u001a\u0002042\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0010\u0010<\u001a\u0002042\u0006\u0010=\u001a\u00020>H\u0002J\u000e\u0010\f\u001a\u0002042\u0006\u0010\f\u001a\u00020\rJ\b\u0010?\u001a\u000204H\u0016J\u001a\u0010@\u001a\u0002042\b\u0010A\u001a\u0004\u0018\u00010\u001a2\u0006\u0010B\u001a\u00020\tH\u0016J\u0012\u0010C\u001a\u0002042\b\u0010D\u001a\u0004\u0018\u00010\u001aH\u0016J\u0012\u0010E\u001a\u0002042\b\u0010D\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010F\u001a\u000204H\u0016J\u0010\u0010G\u001a\u0002042\u0006\u0010H\u001a\u00020\tH\u0016J\u0006\u0010I\u001a\u000204J\u0006\u0010J\u001a\u000204J\u000e\u0010K\u001a\u0002042\u0006\u0010L\u001a\u00020\u001aJ\u0006\u0010M\u001a\u000204J\u0010\u0010N\u001a\u0002042\b\u0010O\u001a\u0004\u0018\u00010&J\u0016\u0010P\u001a\u0002042\u0006\u0010Q\u001a\u00020\u001a2\u0006\u0010R\u001a\u00020\u001aJ\b\u0010S\u001a\u000204H\u0002J\u0006\u0010T\u001a\u000204R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010,\u001a\b\u0012\u0004\u0012\u00020\t0-X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010.\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006W"}, d2 = {"Lcom/zui/notes/main/ui/edit/voice/RecordVoiceButton;", "Landroid/widget/LinearLayout;", "Lcom/zui/notes/main/ui/edit/voice/recog/IVoiceIdentify;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "isEditActivity", "", "isOneShowTime", "isRecording", "()Z", "setRecording", "(Z)V", "lastRecordTime", "mContext", "mHandler", "Landroid/os/Handler;", "mIvComplete", "Landroid/widget/ImageView;", "mPath", "", "mRecognizer", "Lcom/zui/notes/main/ui/edit/voice/recog/Recognizer;", "mRecordHintTv", "Landroid/widget/TextView;", "mRecordTime", "getMRecordTime", "()I", "setMRecordTime", "(I)V", "mResult", "mStopVoiceListener", "Lcom/zui/notes/main/ui/edit/voice/RecordVoiceButton$StopVoiceListener;", "mTimer", "Ljava/util/Timer;", "mVoiceFilePath", "mVoiceLineView", "Lcom/zui/notes/main/ui/edit/voice/line/AnimBar;", "source", "Lcom/zui/notes/main/ui/edit/voice/line/data/Source;", "strTime", "getStrTime", "()Ljava/lang/String;", "voiceLayout", "Landroid/widget/RelativeLayout;", "clickVoiceButton", "", "deleteOldFile", "dispatchVoiceEvent", "ev", "Landroid/view/MotionEvent;", "getMResult", "getThemeContext", "init", "initView", "view", "Landroid/view/View;", "onEnd", "onError", "message", "code", "onIntermediateResult", "result", "onResult", "onStart", "onVolumeChanged", "volume", "releaseVoice", "resetColor", "setMResult", "str", "setRecordHintTv", "setStopVoiceListener", "mStopVoiceListener2", "startVoice", "voicePath", "voiceFileName", "stop", "stopVoice", "Companion", "StopVoiceListener", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RecordVoiceButton extends LinearLayout implements IVoiceIdentify {
    private static final String DEFAULT_TEXT = "00:00";
    private static final int MAX_RECORD_TIME = 120;
    private static final int MIN_RECORD_TIME = 1;
    private static final String TAG = "RecordVoiceButton";
    private boolean isEditActivity;
    private boolean isOneShowTime;
    private boolean isRecording;
    private int lastRecordTime;
    private Context mContext;
    private final Handler mHandler;
    private ImageView mIvComplete;
    private String mPath;
    private Recognizer mRecognizer;
    private TextView mRecordHintTv;
    private int mRecordTime;
    private String mResult;
    private StopVoiceListener mStopVoiceListener;
    private Timer mTimer;
    private String mVoiceFilePath;
    private AnimBar mVoiceLineView;
    private final Source<Integer> source;
    private RelativeLayout voiceLayout;

    /* JADX INFO: compiled from: RecordVoiceButton.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0012\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\bH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0005H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000eH&¨\u0006\u000f"}, d2 = {"Lcom/zui/notes/main/ui/edit/voice/RecordVoiceButton$StopVoiceListener;", "", "onError", "", "recordTime", "", "onIntermediateResult", "result", "", "onResult", "onStopVoice", "cont", "stopVoice", "stop", "", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface StopVoiceListener {
        void onError(int recordTime);

        void onIntermediateResult(String result);

        void onResult(String result);

        void onStopVoice(int cont);

        void stopVoice(boolean stop);
    }

    /* JADX INFO: renamed from: isRecording, reason: from getter */
    public final boolean getIsRecording() {
        return this.isRecording;
    }

    public final void setRecording(boolean z) {
        this.isRecording = z;
    }

    public final int getMRecordTime() {
        return this.mRecordTime;
    }

    public final void setMRecordTime(int i) {
        this.mRecordTime = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordVoiceButton(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isOneShowTime = true;
        this.mResult = "";
        this.source = new SourceMock();
        final Looper looperMyLooper = Looper.myLooper();
        looperMyLooper = looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper;
        this.mHandler = new Handler(looperMyLooper) { // from class: com.zui.notes.main.ui.edit.voice.RecordVoiceButton$mHandler$1
            @Override // android.os.Handler
            public void handleMessage(Message msg) throws Throwable {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                int i = msg.what;
                if (i == 0) {
                    this.this$0.setRecordHintTv();
                    return;
                }
                if (i == 1) {
                    this.this$0.stopVoice();
                    return;
                }
                if (i == 2) {
                    Locale locale = this.this$0.getResources().getConfiguration().getLocales().get(0);
                    Logger.i("voice time tip: " + locale);
                    Logger.i("voice time tip: " + locale);
                    Utils.showToast(this.this$0.mContext, R.string.voice_time_tip);
                    return;
                }
                if (i != 3) {
                    return;
                }
                this.this$0.setVisibility(8);
                TextView textView = this.this$0.mRecordHintTv;
                if (textView == null) {
                    return;
                }
                textView.setText("00:00");
            }
        };
        init(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordVoiceButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isOneShowTime = true;
        this.mResult = "";
        this.source = new SourceMock();
        final Looper looperMyLooper = Looper.myLooper();
        looperMyLooper = looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper;
        this.mHandler = new Handler(looperMyLooper) { // from class: com.zui.notes.main.ui.edit.voice.RecordVoiceButton$mHandler$1
            @Override // android.os.Handler
            public void handleMessage(Message msg) throws Throwable {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                int i2 = msg.what;
                if (i2 == 0) {
                    this.this$0.setRecordHintTv();
                    return;
                }
                if (i2 == 1) {
                    this.this$0.stopVoice();
                    return;
                }
                if (i2 == 2) {
                    Locale locale = this.this$0.getResources().getConfiguration().getLocales().get(0);
                    Logger.i("voice time tip: " + locale);
                    Logger.i("voice time tip: " + locale);
                    Utils.showToast(this.this$0.mContext, R.string.voice_time_tip);
                    return;
                }
                if (i2 != 3) {
                    return;
                }
                this.this$0.setVisibility(8);
                TextView textView = this.this$0.mRecordHintTv;
                if (textView == null) {
                    return;
                }
                textView.setText("00:00");
            }
        };
        init(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordVoiceButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.isOneShowTime = true;
        this.mResult = "";
        this.source = new SourceMock();
        final Looper looperMyLooper = Looper.myLooper();
        looperMyLooper = looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper;
        this.mHandler = new Handler(looperMyLooper) { // from class: com.zui.notes.main.ui.edit.voice.RecordVoiceButton$mHandler$1
            @Override // android.os.Handler
            public void handleMessage(Message msg) throws Throwable {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                int i2 = msg.what;
                if (i2 == 0) {
                    this.this$0.setRecordHintTv();
                    return;
                }
                if (i2 == 1) {
                    this.this$0.stopVoice();
                    return;
                }
                if (i2 == 2) {
                    Locale locale = this.this$0.getResources().getConfiguration().getLocales().get(0);
                    Logger.i("voice time tip: " + locale);
                    Logger.i("voice time tip: " + locale);
                    Utils.showToast(this.this$0.mContext, R.string.voice_time_tip);
                    return;
                }
                if (i2 != 3) {
                    return;
                }
                this.this$0.setVisibility(8);
                TextView textView = this.this$0.mRecordHintTv;
                if (textView == null) {
                    return;
                }
                textView.setText("00:00");
            }
        };
        init(context);
    }

    public final String getMResult() {
        return this.mResult;
    }

    public final void setMResult(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        this.mResult = str;
    }

    public final boolean dispatchVoiceEvent(MotionEvent ev) throws Throwable {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (ev.getAction() == 1) {
            if (Utils.isTouchPointInView(this.mIvComplete, (int) ev.getRawX(), (int) ev.getRawY())) {
                clickVoiceButton();
                return true;
            }
        } else if (ev.getActionMasked() == 6) {
            if (Utils.isTouchPointInView(this.mIvComplete, (int) ev.getX(ev.getActionIndex()), (int) ev.getY(ev.getActionIndex()))) {
                clickVoiceButton();
                return true;
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    private final void clickVoiceButton() throws Throwable {
        if (DeviceUtils.isVoicing()) {
            if (this.mRecordTime < 1) {
                Utils.showToast(this.mContext, R.string.voice_time_small);
                deleteOldFile();
            } else {
                if (this.mContext != null) {
                    DeviceUtils.isFlagKeepScreenOn(ContextHelper.INSTANCE.getActivityFromView(this), false);
                }
                stopVoice();
            }
        }
    }

    private final void init(Context context) {
        View viewInflate;
        this.mContext = context;
        Logger.d("Float ==== > " + (!ScreenUtils.isHorizontalScreen(this.mContext)));
        if (ScreenUtils.isFloatPad(this.mContext)) {
            viewInflate = LinearLayout.inflate(context, R.layout.dialog_record_voice, this);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(context, R.layou…ialog_record_voice, this)");
        } else if (!ScreenUtils.isHorizontalScreen(this.mContext)) {
            viewInflate = LinearLayout.inflate(context, R.layout.dialog_record_voice, this);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(context, R.layou…ialog_record_voice, this)");
        } else {
            viewInflate = LinearLayout.inflate(context, R.layout.dialog_record_voice_phone, this);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(context, R.layou…record_voice_phone, this)");
        }
        initView(viewInflate);
    }

    private final void initView(View view) {
        this.mVoiceLineView = (AnimBar) view.findViewById(R.id.voiceLine);
        this.mRecordHintTv = (TextView) view.findViewById(R.id.tv_length);
        this.voiceLayout = (RelativeLayout) view.findViewById(R.id.voice_button_layout);
        this.mIvComplete = (ImageView) view.findViewById(R.id.iv_complete);
        TextView textView = this.mRecordHintTv;
        if (textView == null) {
            return;
        }
        textView.setText(DEFAULT_TEXT);
    }

    private final void deleteOldFile() {
        String str = this.mPath;
        if (str != null) {
            new File(str).delete();
        }
        String str2 = this.mVoiceFilePath;
        if (str2 != null) {
            new File(str2).delete();
        }
    }

    public final void stopVoice() throws Throwable {
        Logger.d("voiceNote- stopVoice: 暂停");
        DeviceUtils.setIsVoicing(false);
        Recognizer recognizer = this.mRecognizer;
        if (recognizer != null) {
            recognizer.stop();
        }
        releaseVoice();
    }

    public final void releaseVoice() throws Throwable {
        Logger.d("voiceNote- releaseVoice...");
        Recognizer recognizer = this.mRecognizer;
        if (recognizer != null) {
            recognizer.release();
        }
    }

    public final void setStopVoiceListener(StopVoiceListener mStopVoiceListener2) {
        this.mStopVoiceListener = mStopVoiceListener2;
    }

    public final void setRecordHintTv() {
        TextView textView = this.mRecordHintTv;
        if (textView == null) {
            return;
        }
        textView.setText(getStrTime());
    }

    private final String getStrTime() {
        int i = this.mRecordTime;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.CHINESE, "%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf((i % 3600) / 60), Integer.valueOf(i % 60)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
        return str;
    }

    public final void startVoice(String voicePath, String voiceFileName) {
        Intrinsics.checkNotNullParameter(voicePath, "voicePath");
        Intrinsics.checkNotNullParameter(voiceFileName, "voiceFileName");
        Logger.d("voiceNote- startVoice... ");
        Objects.requireNonNull(this.mContext, "context 为空");
        DeviceUtils.isFlagKeepScreenOn(ContextHelper.INSTANCE.getActivityFromView(this), true);
        this.mPath = voiceFileName;
        this.lastRecordTime = 0;
        this.mVoiceFilePath = voicePath;
        this.mRecognizer = new Recognizer(this.mContext, this);
        Logger.d("voiceNote- startVoice:  Recognizer start");
        Recognizer recognizer = this.mRecognizer;
        if (recognizer != null) {
            recognizer.start(this.mVoiceFilePath, this.mPath);
        }
        this.isRecording = true;
        this.mResult = "";
        Logger.d("voiceNote- voicePath:" + voicePath + "  path:" + voiceFileName);
        this.source.setOnDataFeedListener(new C00781());
    }

    /* JADX INFO: renamed from: com.zui.notes.main.ui.edit.voice.RecordVoiceButton$startVoice$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RecordVoiceButton.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
    static final class C00781 extends Lambda implements Function1<List<? extends Integer>, Unit> {
        C00781() {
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
            final RecordVoiceButton recordVoiceButton = RecordVoiceButton.this;
            recordVoiceButton.post(new Runnable() { // from class: com.zui.notes.main.ui.edit.voice.RecordVoiceButton$startVoice$1$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    RecordVoiceButton.C00781.m275invoke$lambda0(recordVoiceButton, it);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: invoke$lambda-0, reason: not valid java name */
        public static final void m275invoke$lambda0(RecordVoiceButton this$0, List it) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(it, "$it");
            AnimBar animBar = this$0.mVoiceLineView;
            if (animBar != null) {
                animBar.setData(it);
            }
        }
    }

    @Override // com.zui.notes.main.ui.edit.voice.recog.IVoiceIdentify
    public void onStart() {
        Logger.d("voiceNote- onStart... ");
        Timer timer = new Timer();
        this.mTimer = timer;
        timer.schedule(new TimerTask() { // from class: com.zui.notes.main.ui.edit.voice.RecordVoiceButton.onStart.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                RecordVoiceButton recordVoiceButton = RecordVoiceButton.this;
                recordVoiceButton.setMRecordTime(recordVoiceButton.getMRecordTime() + 1);
                RecordVoiceButton.this.mHandler.sendEmptyMessage(0);
                if (RecordVoiceButton.this.getMRecordTime() < 120 && RecordVoiceButton.this.getMRecordTime() >= 110 && RecordVoiceButton.this.isOneShowTime) {
                    RecordVoiceButton.this.isOneShowTime = false;
                    RecordVoiceButton.this.mHandler.sendEmptyMessage(2);
                }
                if (RecordVoiceButton.this.getMRecordTime() >= 120) {
                    RecordVoiceButton.this.mHandler.sendEmptyMessage(1);
                }
            }
        }, 0L, 1000L);
    }

    @Override // com.zui.notes.main.ui.edit.voice.recog.IVoiceIdentify
    public void onEnd() {
        this.isOneShowTime = true;
        Logger.d("voiceNote- onEnd: 结束, recordTime: " + this.mRecordTime);
        this.lastRecordTime = this.mRecordTime;
        stop();
    }

    private final void stop() {
        Logger.d("voiceNote- stop... ");
        if (this.mRecordTime > 0) {
            Logger.d("onEnd: " + this.mRecordTime);
            this.isRecording = false;
            StopVoiceListener stopVoiceListener = this.mStopVoiceListener;
            if (stopVoiceListener != null) {
                stopVoiceListener.onStopVoice(this.mRecordTime);
            }
            this.mHandler.sendEmptyMessage(3);
            Timer timer = this.mTimer;
            if (timer != null) {
                timer.cancel();
            }
            this.mRecordTime = 0;
            this.mResult = "";
        }
    }

    @Override // com.zui.notes.main.ui.edit.voice.recog.IVoiceIdentify
    public void onResult(String result) {
        Logger.d("voiceNote- onResult: " + result);
        StopVoiceListener stopVoiceListener = this.mStopVoiceListener;
        if (stopVoiceListener != null) {
            stopVoiceListener.onIntermediateResult(result);
        }
        StopVoiceListener stopVoiceListener2 = this.mStopVoiceListener;
        if (stopVoiceListener2 != null) {
            stopVoiceListener2.onResult(result);
        }
        if (result == null) {
            result = "";
        }
        this.mResult = result;
    }

    @Override // com.zui.notes.main.ui.edit.voice.recog.IVoiceIdentify
    public void onIntermediateResult(String result) {
        Logger.d("voiceNote- onIntermediateResult: " + result);
        StopVoiceListener stopVoiceListener = this.mStopVoiceListener;
        if (stopVoiceListener != null) {
            stopVoiceListener.onIntermediateResult(result);
        }
        if (result == null) {
            result = "";
        }
        this.mResult = result;
    }

    @Override // com.zui.notes.main.ui.edit.voice.recog.IVoiceIdentify
    public void onError(String message, int code) throws Throwable {
        Logger.d("voiceNote- onError: " + message + "  " + code + " recordTime: " + this.mRecordTime);
        stopVoice();
        stop();
        StopVoiceListener stopVoiceListener = this.mStopVoiceListener;
        if (stopVoiceListener != null) {
            stopVoiceListener.onError(this.lastRecordTime);
        }
    }

    @Override // com.zui.notes.main.ui.edit.voice.recog.IVoiceIdentify
    public void onVolumeChanged(int volume) {
        if (volume < 0) {
            volume = 0;
        }
        this.source.begin(Integer.valueOf(volume));
    }

    public final void isEditActivity(boolean isEditActivity) {
        this.isEditActivity = isEditActivity;
    }

    public final Context getThemeContext() {
        if (!this.isEditActivity) {
            return ApplicationContext.INSTANCE.getContext();
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return context;
    }

    public final void resetColor() {
        View childAt;
        if (getChildCount() > 0 && (childAt = getChildAt(0)) != null) {
            childAt.setBackground(getThemeContext().getResources().getDrawable(R.drawable.voice_rl_bg));
        }
        TextView textView = this.mRecordHintTv;
        if (textView != null) {
            textView.setTextColor(getThemeContext().getResources().getColor(R.color.add_voice_text));
        }
        postInvalidate();
    }
}
