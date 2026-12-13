package com.zui.notes.main.home;

import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.Editable;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.LineHeightSpan;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.Switch;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultCallback;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.bumptech.glide.Glide;
import com.google.android.material.badge.BadgeDrawable;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.lenovo.api.stylusdraw.DoodlePaint;
import com.lenovo.api.stylusdraw.IEditorStateListener;
import com.lenovo.api.stylusdraw.data.ContentRepository;
import com.lenovo.api.stylusdraw.data.DoodleUEAnalyze;
import com.lenovo.api.stylusdraw.data.DoodleUEData;
import com.lenovo.api.stylusdraw.data.DoodleUEListener;
import com.lenovo.api.stylusdraw.data.MenuAction;
import com.lenovo.api.stylusdraw.data.MenuItemListener;
import com.lenovo.api.stylusdraw.utils.DarkModeUtils;
import com.lenovo.api.stylusdraw.view.StrokeView;
import com.myscript.iink.ContentSelection;
import com.myscript.iink.PointerTool;
import com.ted.android.data.BubbleEntity;
import com.ted.android.data.bubbleAction.ActionBase;
import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.analyze.UeAnalyze;
import com.zui.notes.common.utils.CommonPrefsUtils;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.utils.DataUtil;
import com.zui.notes.levoice.AINotesHelper;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.ConfigManager;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.common.share.Share2NoteParser;
import com.zui.notes.main.converter.ConvertSpan2Json;
import com.zui.notes.main.databinding.FragmentPreviewBinding;
import com.zui.notes.main.databinding.PreviewFragmentActionbarBinding;
import com.zui.notes.main.edit.EditActivity;
import com.zui.notes.main.edit.NoteMode;
import com.zui.notes.main.edit.NoteModeListener;
import com.zui.notes.main.edit.NoteModeManager;
import com.zui.notes.main.receiver.PenEventReceiver;
import com.zui.notes.main.sdk.EngineImplProxy;
import com.zui.notes.main.sdk.LenovoEngineImpl;
import com.zui.notes.main.ui.MainApplication;
import com.zui.notes.main.ui.edit.ImageEditHelper;
import com.zui.notes.main.ui.edit.LinkManager;
import com.zui.notes.main.ui.edit.paragraph.Selection;
import com.zui.notes.main.ui.edit.spans.EmptyGraffitiSpan;
import com.zui.notes.main.ui.edit.spans.ImageSpan;
import com.zui.notes.main.ui.edit.spans.TodoSpan;
import com.zui.notes.main.ui.edit.spans.helper.SaveImage;
import com.zui.notes.main.ui.edit.undoredo.CommandExecutor;
import com.zui.notes.main.ui.edit.undoredo.NoteCommand;
import com.zui.notes.main.ui.edit.voice.VoiceClickListener;
import com.zui.notes.main.ui.viewmodel.GraffitiViewUtil;
import com.zui.notes.main.ui.viewmodel.NoteGraffitiHelper;
import com.zui.notes.main.ui.viewmodel.PopupViewUtils;
import com.zui.notes.main.ui.viewmodel.PreviewViewModel;
import com.zui.notes.main.ui.viewmodel.VoiceViewModel;
import com.zui.notes.main.utils.ApplicationContext;
import com.zui.notes.main.utils.BluetoothUtils;
import com.zui.notes.main.utils.ContextHelperKt;
import com.zui.notes.main.utils.CoroutinesHelper;
import com.zui.notes.main.utils.DialogManager;
import com.zui.notes.main.utils.DoublePointClickHelper;
import com.zui.notes.main.utils.FloatingViewUtils;
import com.zui.notes.main.utils.ImageUtils;
import com.zui.notes.main.utils.ImeUtilsKt;
import com.zui.notes.main.utils.KeyboardChangeListener;
import com.zui.notes.main.utils.KeyguardToast;
import com.zui.notes.main.utils.NoteTaskExecutor;
import com.zui.notes.main.utils.SPUtils;
import com.zui.notes.main.utils.SaveDataUtilKt;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.main.utils.dragdrop.DragBlockHelper;
import com.zui.notes.main.utils.dragdrop.DragChangeFragmentState;
import com.zui.notes.main.widget.ColorAdpter;
import com.zui.notes.main.widget.ColorGridView;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.main.widget.PicLongClickPop;
import com.zui.notes.main.widget.RichEditTextContentObserver;
import com.zui.notes.main.widget.rich.SpanClickListener;
import com.zui.notes.main.widget.tuya.GraffitiHelper;
import com.zui.notes.main.widget.tuya.SdkCustomView;
import com.zui.notes.main.widget.tuya.SelectPopupWindow;
import com.zui.notes.main.widget.widget.NotesListWidgetDeal;
import com.zui.notes.utils.DeviceUtils;
import com.zui.notes.utils.DisplayUtils;
import com.zui.notes.utils.FastClickUtil;
import com.zui.notes.utils.FileHelper;
import com.zui.notes.utils.LiveDataBus;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ModeNightUtils;
import com.zui.notes.utils.PermissionLauncher;
import com.zui.notes.utils.ResUtils;
import com.zui.notes.utils.ScreenUtils;
import com.zui.notes.utils.SettingsUtils;
import com.zui.notes.utils.TimeUtils;
import com.zui.notes.utils.VibratorHelper;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.Job;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import zui.app.ActionDialog;
import zui.app.MessageDialog;
import zui.app.ProgressDialogX;

/* JADX INFO: loaded from: classes2.dex */
public class PreviewFragment extends Hilt_PreviewFragment<FragmentPreviewBinding> implements NoteModeListener, View.OnClickListener, NotesEditText.NoteEditImageListener, NotesEditText.TextChangeListener, View.OnFocusChangeListener, VoiceViewModel.StopVoiceInterface, GraffitiViewUtil.onCustomViewEmpty, KeyboardChangeListener.KeyboardListener, DoublePointClickHelper.DoublePointClickListener {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final int DELAY_GRAFFITI_REOPEN = 0;
    private static final long DOODLE_UE_TIME = 60000;
    private static final String EMPTY_TEMP_FOLDER = "empty_graffiti";
    private static final int INVALID_MODE = -1;
    private static final String KEY_NOTE_MODE = "key_note_mode";
    private static final int MODE_ADD = 1;
    private static final int MODE_EDIT = 2;
    private static final int MODE_PEN = 4;
    private static final int MODE_SHOW = 3;
    private static boolean colorChangeFloatOrPadSwitch = false;
    private final String EDITACTIVITY;
    private final String EMPTYACTIVITY;
    private final String MAINACTIVITY;
    private int autoShapeCheckId;
    private int autoShapeColorId;
    private View autoShapeInflater;
    private RadioGroup autoShapeSize;
    private String before_text_change;
    private String before_title_change;
    private boolean callFinish;
    private View colorInflater;
    private View colorLine;
    private RadioButton colorPickBlack;
    private RadioButton colorPickBlue;
    private RadioButton colorPickGreen;
    private RadioButton colorPickOrange;
    private RadioButton colorPickRed;
    private RadioButton colorPickYellow;
    private GridView colorPicker;
    private ActionDialog confirmSaveDeletedNoteDialog;
    private String currentContentId;
    private String currentPartId;
    private int currentScreenWidth;
    private int currentSelectColorDisk;
    private long doodleUeTime;
    private final int editBottomHeight;
    private EngineImplProxy engineImplProxy;
    private View eraserInflater;
    private Drawable fluextralarge;
    private Drawable fluextrasmall;
    private Drawable flularge;
    private Drawable flumiddle;
    private RadioButton fluplaextralarge;
    private RadioButton fluplaextrasmall;
    private RadioButton fluplalarge;
    private RadioButton fluplamidlle;
    private RadioButton fluplasmall;
    private Drawable flusmall;
    private ColorGridView gridview;
    private boolean importPic;
    private boolean isAiNoteType;
    private boolean isChange;
    private boolean isClickedFinish;
    private boolean isConfigChanged;
    private boolean isDataPrepared;
    public boolean isEditActivity;
    private boolean isGraffitiContentChanged;
    private boolean isHideKeyboardByMode;
    public boolean isNeedCursorVisible;
    private boolean isPadMode;
    private boolean isQuicktoRubber;
    private boolean isRefreshNoteWhenSelect;
    public boolean isVoicing;
    private KeyboardChangeListener keyboardChangeListener;
    private int lastTimeColorDisk;
    private LinearLayout layoutDisk;
    private ViewGroup.LayoutParams layoutParams;
    private ConstraintLayout layoutRubber;
    private RelativeLayout layoutSwitch;
    private Job linkSpanJob;
    private ContentObserver mAccessibilityContentObserver;
    private String mAutoShapeColor;
    private MessageDialog mAutoShapeDialog;
    private int mAutoShapePenSize;
    private ImageSpan mClickedImageSpan;
    private ColorAdpter mColorAdapter;
    private Context mContext;
    private boolean mCustomEmpty;
    private SdkCustomView mCustomView;
    private List<SdkCustomView> mCustomViews;
    private DoodleUEListener mDoodleUEListener;
    private OnDropFinishListener mDropFinishListener;
    private final TextView.OnEditorActionListener mEditActionListener;
    private List<BubbleEntity> mEntities;
    private GotoRecentsReceiver mGotoRecentsReceiver;
    private final Handler mHandler;
    private int mLastOrientation;
    private LinkManager mLinkManager;
    ProgressDialogX mLoadView;
    private boolean mModeNight;
    private MessageDialog mNetWorkDialog;
    private NoteGraffitiHelper mNoteGraffitiHelper;
    private Note mNoteInfo;
    public NoteModeManager mNoteModeManager;
    private final SdkCustomView.OnContentScrollListener mOnContentScrollListener;
    public onCustomViewEmpty mOnCustomViewEmpty;
    public onStopRecordVoice mOnStopVoice;
    private PenClickReceiver mPenClickReceiver;
    private String mPenColor;
    private int mPenSize;
    private int mPenType;
    private PicLongClickPop mPicLongClickPop;
    private PopupViewUtils mPopupViewUtils;
    private ContentSelection mPreMenuContentSelection;
    private Rect mPreMenuRect;
    private int mRubberSize;
    private int mRubberType;
    private ShutDownReceiver mShutDownReceiver;
    private final TextWatcher mTitleWatcher;
    private VoiceClickListener mVoiceClickListener;
    private String mWaterPenColor;
    private int mWaterPenSize;
    private MainViewModel mainViewModel;
    private boolean needHideKeyBoard;
    private boolean newSetPen;
    private final View.OnTouchListener onTextTouchListener;
    private int penCheckId;
    private int penColorId;
    private Map<Integer, Integer> penColorMap;
    private View penInflater;
    private PreviewViewModel previewViewModel;
    private RadioGroup rgAutoShapeSize;
    private RadioGroup rgPenColor;
    private RadioGroup rgPenImg;
    private RadioGroup rgPenSize;
    private RadioGroup rgRubberSize;
    private RadioGroup rgRubberType;
    private RadioButton rubberSizeExtralarge;
    private RadioButton rubberSizeLarge;
    private RadioButton rubberSizeMiddle;
    private RadioButton rubberSizeSmall;
    private CheckBox rubberTypeAll;
    private RadioButton rubberTypeLine;
    private RadioButton rubberTypePoint;
    int screenHeight;
    private screenLockCreateFinshListener screenLockCreateFinshListener;
    int screenWidth;
    private String selectCopy;
    private String selectCopyText;
    private String selectDelete;
    private String selectMove;
    private SelectPopupWindow selectPopupWindow;
    private String selectRotate;
    private String selectScale;
    int showX;
    int showY;
    private View switchInflater;
    private TextView switchTitle;
    private Switch switchWidget;
    boolean system24Hour;
    private View titileDisplayView;
    private View viewClear;
    private VoiceViewModel voiceViewModel;
    private int waterPenCheckId;
    private int waterPenColorId;
    private Drawable watextralarge;
    private Drawable watextrasmall;
    private Drawable watlarge;
    private Drawable watmiddle;
    private RadioButton watplaextralarge;
    private RadioButton watplaextrasmall;
    private RadioButton watplalarge;
    private RadioButton watplamiddle;
    private RadioButton watplasmall;
    private Drawable watsamll;
    private int x;
    private int y;
    private final int INPUT_TYPE_PEN = 0;
    private final int DEFAULT_PEN_SIZE = 0;
    private final int INPUT_TYPE_HIGHLIGHTER = 1;
    private final CommandExecutor mCommandExecutor = new CommandExecutor();
    private boolean isLoadingData = false;
    private boolean isVertical = false;
    private String mId = "";
    private String dialogKey = "";
    private long mLastClickTime = 0;
    private boolean isCheck = false;
    private boolean isClickedImage = false;
    private boolean mShortCutsVoiceFlag = false;
    private boolean syncDeleteFromOther = false;
    private Share2NoteParser shareParser = null;
    private Map<SdkCustomView, GraffitiViewUtil> mGraffitiViewUtilMap = new HashMap();
    private int mPenColorId = 0;
    private int mWaterPenColorId = 0;
    private int mAutoShapeColorId = 0;
    private int mSaveNoteMode = -1;
    private int[] location = new int[2];
    private Intent intent = null;
    private boolean mIsPicOrPhoto = false;
    private boolean mAutoShape = false;
    private int mFloatBarMenuFlag = 1;
    private boolean mFirstRestore = false;
    private final PermissionLauncher permissionLauncher = new PermissionLauncher(this);
    private boolean isBackList = false;
    private final Handler graffitiReopenHandler = new Handler(Looper.getMainLooper());

    public interface OnDropFinishListener {
        void onDropFinish(Note note);
    }

    public interface onCustomViewEmpty {
        void setCustomViewEmpty(boolean z);
    }

    public interface onStopRecordVoice {
        void onStopVoice(boolean z);
    }

    public interface screenLockCreateFinshListener {
        void clickFinsh(boolean z);
    }

    static /* synthetic */ SdkCustomView lambda$initGraffitiListener$12(SdkCustomView sdkCustomView) {
        return sdkCustomView;
    }

    static /* synthetic */ void lambda$showNetworkPremissionDialog$54(DialogInterface dialogInterface, int i) {
    }

    static /* synthetic */ void lambda$showSpannable$27(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
    }

    public PreviewFragment() {
        this.mHandler = new Handler(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper()) { // from class: com.zui.notes.main.home.PreviewFragment.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what == 1) {
                    PreviewFragment.this.mEntities = (List) message.obj;
                    PreviewFragment previewFragment = PreviewFragment.this;
                    previewFragment.spanEditText(previewFragment.mEntities);
                }
            }
        };
        this.needHideKeyBoard = true;
        this.currentScreenWidth = 0;
        this.isAiNoteType = false;
        this.isClickedFinish = true;
        this.isVoicing = false;
        this.isEditActivity = false;
        this.currentContentId = "";
        this.currentPartId = "";
        this.selectCopy = "0";
        this.selectDelete = "0";
        this.selectCopyText = "0";
        this.selectRotate = "0";
        this.selectScale = "0";
        this.selectMove = "0";
        this.isRefreshNoteWhenSelect = false;
        this.EDITACTIVITY = "EditActivity";
        this.MAINACTIVITY = "MainActivity";
        this.EMPTYACTIVITY = "EmptyActivity";
        this.editBottomHeight = ResUtils.getDimensionPixelSize(R.dimen.dp_400);
        this.isConfigChanged = false;
        this.isNeedCursorVisible = false;
        this.mLastOrientation = 0;
        this.isGraffitiContentChanged = false;
        this.callFinish = false;
        this.mEditActionListener = new TextView.OnEditorActionListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda14
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return this.f$0.m175lambda$new$0$comzuinotesmainhomePreviewFragment(textView, i, keyEvent);
            }
        };
        this.mTitleWatcher = new AnonymousClass2();
        this.isQuicktoRubber = false;
        this.onTextTouchListener = new View.OnTouchListener() { // from class: com.zui.notes.main.home.PreviewFragment.6
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (view.getId() != R.id.edit_content || motionEvent.getAction() != 1) {
                    return false;
                }
                ((FragmentPreviewBinding) PreviewFragment.this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvCheck.setEnabled(true);
                ((FragmentPreviewBinding) PreviewFragment.this.binding).editBottomBarPortrait.editActivityIvCheck.setEnabled(true);
                ((FragmentPreviewBinding) PreviewFragment.this.binding).editBottomBarPhone.editActivityIvCheck.setEnabled(true);
                return false;
            }
        };
        this.mDoodleUEListener = new DoodleUEListener() { // from class: com.zui.notes.main.home.PreviewFragment.9
            @Override // com.lenovo.api.stylusdraw.data.DoodleUEListener
            public void doodleCallback(String str, HashMap map) {
                if ("ZSL102".equals(str)) {
                    PreviewFragment previewFragment = PreviewFragment.this;
                    previewFragment.setRubberSize(previewFragment.mRubberSize, map);
                    if (PreviewFragment.this.mRubberType != R.id.rubber_type_point) {
                        if (PreviewFragment.this.mRubberType == R.id.rubber_type_line) {
                            map.put("option", "2");
                        }
                    } else {
                        map.put("option", "1");
                    }
                    PreviewFragment.this.fingerOrPen(map);
                    UeAnalyze.getInstance().onAppEvent("ZSL102", map);
                } else if ("ZSL103".equals(str)) {
                    UeAnalyze.getInstance().onAppEvent("ZSL103", map);
                } else if ("ZSL104".equals(str)) {
                    PreviewFragment.this.fingerOrPen(map);
                    UeAnalyze.getInstance().onAppEvent("ZSL104", map);
                } else if ("ZSL106".equals(str)) {
                    PreviewFragment.this.fingerOrPen(map);
                    if (FloatingViewUtils.getInstance().isPenFlag()) {
                        map.put("state", "1");
                    } else if (FloatingViewUtils.getInstance().isRubberFlag()) {
                        map.put("state", "2");
                    }
                    UeAnalyze.getInstance().onAppEvent("ZSL106", map);
                } else if (!"ZSL107".equals(str) && !"ZSL108".equals(str)) {
                    if ("ZSL112".equals(str)) {
                        UeAnalyze.getInstance().onAppEvent("ZSL112", map);
                    } else if ("ZSL101".equals(str)) {
                        Long lValueOf = Long.valueOf(System.currentTimeMillis());
                        if (lValueOf.longValue() - PreviewFragment.this.doodleUeTime > 60000) {
                            if (PreviewFragment.this.mPenType == 0) {
                                if (PreviewFragment.this.penColorId == 0) {
                                    PreviewFragment.this.initPenColorId();
                                }
                                map.put(DoodleUEData.COLOUR, PreviewFragment.this.getResources().getString(PreviewFragment.this.penColorId));
                                PreviewFragment previewFragment2 = PreviewFragment.this;
                                previewFragment2.setThickness(previewFragment2.mNoteInfo.getPenSize(), map);
                            } else if (PreviewFragment.this.mPenType == 1) {
                                if (PreviewFragment.this.waterPenColorId == 0) {
                                    PreviewFragment.this.initWaterPenColorId();
                                }
                                map.put(DoodleUEData.COLOUR, PreviewFragment.this.getResources().getString(PreviewFragment.this.waterPenColorId));
                                PreviewFragment previewFragment3 = PreviewFragment.this;
                                previewFragment3.setThickness(previewFragment3.mNoteInfo.getWaterPenSize(), map);
                            }
                            PreviewFragment.this.fingerOrPen(map);
                            UeAnalyze.getInstance().onAppEvent("ZSL101", map);
                            PreviewFragment.this.doodleUeTime = lValueOf.longValue();
                        }
                    }
                }
                Logger.d("DoodleUEAnalyze s: " + str + ";  hashMap: " + map);
            }
        };
        this.mCustomEmpty = true;
        this.mOnContentScrollListener = new SdkCustomView.OnContentScrollListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda35
            @Override // com.zui.notes.main.widget.tuya.SdkCustomView.OnContentScrollListener
            public final void onContentScrollOpenGraffitiView(boolean z) {
                this.f$0.m176lambda$new$83$comzuinotesmainhomePreviewFragment(z);
            }
        };
    }

    /* JADX INFO: renamed from: lambda$new$0$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ boolean m175lambda$new$0$comzuinotesmainhomePreviewFragment(TextView textView, int i, KeyEvent keyEvent) {
        int selectionStart = ((FragmentPreviewBinding) this.binding).noteTitle.getSelectionStart();
        int selectionEnd = ((FragmentPreviewBinding) this.binding).noteTitle.getSelectionEnd();
        if (selectionStart != selectionEnd || selectionEnd < 0 || selectionStart != ((FragmentPreviewBinding) this.binding).noteTitle.length()) {
            return false;
        }
        this.voiceViewModel.setIgnoreTitleEditorChanged(true);
        return false;
    }

    /* JADX INFO: renamed from: com.zui.notes.main.home.PreviewFragment$2, reason: invalid class name */
    class AnonymousClass2 implements TextWatcher {
        AnonymousClass2() {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            ((FragmentPreviewBinding) PreviewFragment.this.binding).editContent.setDataChanged(true);
            if (PreviewFragment.this.voiceViewModel.getIgnoreTitleEditorChanged() || ((FragmentPreviewBinding) PreviewFragment.this.binding).noteTitle.getExecutor().isUndoOrRedo) {
                return;
            }
            PreviewFragment.this.mCommandExecutor.executeCommand(new NoteCommand(((FragmentPreviewBinding) PreviewFragment.this.binding).noteTitle, NoteCommand.EDITTEXT_TITLE, new SpannableStringBuilder(((FragmentPreviewBinding) PreviewFragment.this.binding).noteTitle.getText()), i + i2, i + i3));
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            Logger.d("onTextChanged :: " + ((Object) charSequence) + "; mNoteModeManager.getMode() = " + PreviewFragment.this.mNoteModeManager.getMode() + " isNeedCursorVisible = " + PreviewFragment.this.isNeedCursorVisible);
            if (charSequence.length() == 0) {
                PreviewFragment.this.mNoteModeManager.getMode();
                NoteMode noteMode = NoteMode.ADD;
            }
            if (PreviewFragment.this.mNoteModeManager.getMode() == NoteMode.ADD && PreviewFragment.this.isNeedCursorVisible) {
                ((FragmentPreviewBinding) PreviewFragment.this.binding).editContent.disableMovement();
                ((FragmentPreviewBinding) PreviewFragment.this.binding).editContent.setFocusable(true);
                ((FragmentPreviewBinding) PreviewFragment.this.binding).editContent.setFocusableInTouchMode(true);
                ((FragmentPreviewBinding) PreviewFragment.this.binding).editContent.requestFocus();
                ((FragmentPreviewBinding) PreviewFragment.this.binding).editContent.setCursorVisible(true);
                if (!PreviewFragment.this.mNoteModeManager.getStylusPenType()) {
                    ((FragmentPreviewBinding) PreviewFragment.this.binding).editContent.postDelayed(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$2$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m220lambda$onTextChanged$0$comzuinotesmainhomePreviewFragment$2();
                        }
                    }, 300L);
                }
                PreviewFragment.this.isNeedCursorVisible = false;
            } else if (PreviewFragment.this.mNoteModeManager.getMode() != NoteMode.ADD) {
                ((FragmentPreviewBinding) PreviewFragment.this.binding).editContent.enableMovement();
            }
            Logger.d("movement =" + ((FragmentPreviewBinding) PreviewFragment.this.binding).editContent.getMovementMethod());
            if (i3 == 1 && Utils.isNextLineChar(charSequence.subSequence(i, i + i3).toString())) {
                PreviewFragment.this.handleEnterInput(charSequence.toString(), i);
            } else if (charSequence.length() > 200) {
                PreviewFragment.this.handleBeyondLength(charSequence.toString(), i, i3);
            }
        }

        /* JADX INFO: renamed from: lambda$onTextChanged$0$com-zui-notes-main-home-PreviewFragment$2, reason: not valid java name */
        /* synthetic */ void m220lambda$onTextChanged$0$comzuinotesmainhomePreviewFragment$2() {
            PreviewFragment.this.showInputMethod();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            PreviewFragment.this.onTextChanged();
        }
    }

    public boolean ismIsPicOrPhoto() {
        return this.mIsPicOrPhoto;
    }

    public void setmIsPicOrPhoto(boolean z) {
        this.mIsPicOrPhoto = z;
    }

    public boolean isImportPic() {
        return this.importPic;
    }

    public void setImportPic(boolean z) {
        this.importPic = z;
    }

    public void setClickedFinish(boolean z) {
        this.isClickedFinish = z;
    }

    public void setDialogKey(String str) {
        this.dialogKey = str;
    }

    private Context getThemeContext() {
        if (this.isEditActivity && !ModeNightUtils.isModeNight() && getActivity() != null && (getActivity() instanceof EditActivity) && ((EditActivity) getActivity()).isScreenOff()) {
            return Utils.getDarkContext(this.mContext);
        }
        if (this.isEditActivity) {
            return this.mContext;
        }
        return ApplicationContext.context;
    }

    /* JADX INFO: renamed from: com.zui.notes.main.home.PreviewFragment$3, reason: invalid class name */
    class AnonymousClass3 implements IEditorStateListener {
        final /* synthetic */ SdkCustomView val$sdkCustomView;

        AnonymousClass3(SdkCustomView sdkCustomView) {
            this.val$sdkCustomView = sdkCustomView;
        }

        @Override // com.lenovo.api.stylusdraw.IEditorStateListener
        public void partChanged() {
            Logger.d("partChanged...");
            if (PreviewFragment.this.mNoteGraffitiHelper != null) {
                PreviewFragment.this.mNoteGraffitiHelper.removeGraffitiSaveMessage(this.val$sdkCustomView);
            }
            this.val$sdkCustomView.postDelayed(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$3$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m222lambda$partChanged$0$comzuinotesmainhomePreviewFragment$3();
                }
            }, 300L);
        }

        /* JADX INFO: renamed from: lambda$partChanged$0$com-zui-notes-main-home-PreviewFragment$3, reason: not valid java name */
        /* synthetic */ void m222lambda$partChanged$0$comzuinotesmainhomePreviewFragment$3() {
            PreviewFragment.this.updateUndoRedoState();
            PreviewFragment.this.checkIvUndoRedoUpdateState();
        }

        @Override // com.lenovo.api.stylusdraw.IEditorStateListener
        public void contentChanged() {
            Logger.d("contentChanged...");
            if (PreviewFragment.this.mNoteModeManager != null && PreviewFragment.this.mNoteModeManager.getMode() != NoteMode.SHOW) {
                Logger.d("set isGraffitiContentChanged = " + PreviewFragment.this.isGraffitiContentChanged);
                PreviewFragment.this.isGraffitiContentChanged = true;
                if (PreviewFragment.this.engineImplProxy != null) {
                    PreviewFragment.this.engineImplProxy.setContentChanged(true);
                }
            }
            final SdkCustomView sdkCustomView = this.val$sdkCustomView;
            sdkCustomView.post(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$3$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m221lambda$contentChanged$1$comzuinotesmainhomePreviewFragment$3(sdkCustomView);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$contentChanged$1$com-zui-notes-main-home-PreviewFragment$3, reason: not valid java name */
        /* synthetic */ void m221lambda$contentChanged$1$comzuinotesmainhomePreviewFragment$3(SdkCustomView sdkCustomView) {
            PreviewFragment.this.updateUndoRedoState();
            PreviewFragment.this.checkIvUndoRedoUpdateState();
            if (PreviewFragment.this.mNoteGraffitiHelper != null) {
                sdkCustomView.setEngine(PreviewFragment.this.engineImplProxy);
                Logger.i("contentChange to save; saveGraffiti...");
                PreviewFragment.this.mNoteGraffitiHelper.saveGraffiti(sdkCustomView, PreviewFragment.this.engineImplProxy, GraffitiViewUtil.GRAFFITI_SAVE_DELAY);
                PreviewFragment.this.updateDbNoteInfo();
            }
        }
    }

    private void updateStateListener(SdkCustomView sdkCustomView) {
        sdkCustomView.setEditorStateListener(new AnonymousClass3(sdkCustomView));
    }

    private void onClick() {
        DeviceUtils.setDeleteUuid("");
        this.syncDeleteFromOther = false;
        Note note = this.mNoteInfo;
        if (note != null && !TextUtils.isEmpty(note.getUuid())) {
            this.previewViewModel.deleteNote(this.mNoteInfo.getUuid());
        }
        this.mContext.sendBroadcast(new Intent("com.zui.notes.UPDATE_LIST"), "com.zui.notes.broadcast_PERMISSION");
    }

    public static void focusEditText(EditText editText, boolean z) {
        if (z) {
            editText.requestFocus();
        } else {
            editText.clearFocus();
        }
    }

    public static void focusAbleEditText(EditText editText, boolean z) {
        editText.setFocusable(z);
        editText.setFocusableInTouchMode(z);
        editText.setCursorVisible(z);
    }

    private void initSdkCustomViews() {
        this.mCustomViews = new ArrayList();
        int lineHeight = ((FragmentPreviewBinding) this.binding).editContent.getLineHeight() * 3;
        for (int i = 0; i < 3; i++) {
            SdkCustomView sdkCustomView = new SdkCustomView(getContext());
            sdkCustomView.setVisibility(4);
            ((FragmentPreviewBinding) this.binding).rlContainer.addView(sdkCustomView, new ViewGroup.LayoutParams(-1, lineHeight));
            Logger.i("add new SdkCustomView -> " + sdkCustomView.hashCode());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) sdkCustomView.getLayoutParams();
            marginLayoutParams.setMarginStart(ResUtils.getDimensionPixelSize(R.dimen.dp_2));
            marginLayoutParams.setMarginEnd(ResUtils.getDimensionPixelSize(R.dimen.dp_2));
            sdkCustomView.setLayoutParams(marginLayoutParams);
            if (!FastClickUtil.isInTestState()) {
                sdkCustomView.setBackgroundColor(getThemeContext().getResources().getColor(R.color.graffiti_board_bg_no_alpha_color));
            }
            sdkCustomView.setMinHeight(lineHeight);
            sdkCustomView.setMinimumHeight(lineHeight);
            sdkCustomView.setLineColor();
            sdkCustomView.edgeLineDisplay(false, false);
            sdkCustomView.setEngine(this.engineImplProxy);
            initGraffitiListener(sdkCustomView);
            this.engineImplProxy.addMenuItemListener(sdkCustomView, new MenuItemListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda30
                @Override // com.lenovo.api.stylusdraw.data.MenuItemListener
                public final void onMenuItems(List list, ContentSelection contentSelection, Rect rect) {
                    this.f$0.m169lambda$initSdkCustomViews$2$comzuinotesmainhomePreviewFragment(list, contentSelection, rect);
                }
            });
            this.mCustomViews.add(sdkCustomView);
        }
        SdkCustomView sdkCustomView2 = this.mCustomViews.get(0);
        this.mCustomView = sdkCustomView2;
        sdkCustomView2.setOnContentScrollListener(this.mOnContentScrollListener);
        ((FragmentPreviewBinding) this.binding).scrollView.setCustomView(this.mCustomView);
    }

    /* JADX INFO: renamed from: lambda$initSdkCustomViews$2$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m169lambda$initSdkCustomViews$2$comzuinotesmainhomePreviewFragment(final List list, final ContentSelection contentSelection, final Rect rect) {
        boolean z = Looper.getMainLooper() == Looper.myLooper();
        if (this.mNoteInfo != null) {
            if (z) {
                m168lambda$initSdkCustomViews$1$comzuinotesmainhomePreviewFragment(rect, contentSelection, list);
            } else {
                this.mHandler.post(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda61
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m168lambda$initSdkCustomViews$1$comzuinotesmainhomePreviewFragment(rect, contentSelection, list);
                    }
                });
            }
        }
    }

    @Override // com.zui.notes.common.base.BaseJavaFragment
    public void initData() {
        EngineImplProxy engineImplProxy = new EngineImplProxy();
        this.engineImplProxy = engineImplProxy;
        engineImplProxy.engineImplProxy(new LenovoEngineImpl(this.mContext));
        NoteGraffitiHelper noteGraffitiHelper = NoteGraffitiHelper.getInstance();
        this.mNoteGraffitiHelper = noteGraffitiHelper;
        noteGraffitiHelper.updateInfo(((FragmentPreviewBinding) this.binding).scrollView, ((FragmentPreviewBinding) this.binding).editContent, this.engineImplProxy, this.mGraffitiViewUtilMap);
        this.mNoteGraffitiHelper.setSwitchWidget(this.switchWidget);
        this.mNoteGraffitiHelper.setNoteGraffitiViewChangedListener(new NoteGraffitiHelper.NoteGraffitiViewChangedListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda32
            @Override // com.zui.notes.main.ui.viewmodel.NoteGraffitiHelper.NoteGraffitiViewChangedListener
            public final void onBindGraffitiView(SdkCustomView sdkCustomView) {
                this.f$0.m154lambda$initData$3$comzuinotesmainhomePreviewFragment(sdkCustomView);
            }
        });
        initSdkCustomViews();
        this.mainViewModel = (MainViewModel) new ViewModelProvider(getActivity()).get(MainViewModel.class);
        Logger.e("PreviewFragment :: initData >> " + hashCode());
        this.system24Hour = Utils.isSystem24Hour();
        this.mPopupViewUtils = new PopupViewUtils();
        ViewModelProvider viewModelProvider = new ViewModelProvider(this);
        this.previewViewModel = (PreviewViewModel) viewModelProvider.get(PreviewViewModel.class);
        VoiceViewModel voiceViewModel = (VoiceViewModel) viewModelProvider.get(VoiceViewModel.class);
        this.voiceViewModel = voiceViewModel;
        voiceViewModel.init(requireContext(), (FragmentPreviewBinding) this.binding);
        this.voiceViewModel.setStopVoice(this);
        this.voiceViewModel.setIgnoreTitleEditorChanged(true);
        NotesEditText notesEditText = ((FragmentPreviewBinding) this.binding).editContent;
        VoiceClickListener voiceClickListener = new VoiceClickListener(this.mContext, this.voiceViewModel);
        this.mVoiceClickListener = voiceClickListener;
        notesEditText.setNoteEditVoiceListener(voiceClickListener);
        ((FragmentPreviewBinding) this.binding).editActivityBottomRecordVoice.setStopVoiceListener(this.voiceViewModel.getStopVoiceListener());
        this.previewViewModel.getNoteInfo().observe(getViewLifecycleOwner(), new Observer() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda25
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.showData((Triple) obj);
            }
        });
        this.previewViewModel.isLoadingData().observe(getViewLifecycleOwner(), new Observer() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda23
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m156lambda$initData$5$comzuinotesmainhomePreviewFragment((Boolean) obj);
            }
        });
        registerShutDownReceiver();
        registerSaveNoteReceiver();
        registerPenClickReceiver();
        LiveDataBus.getInstance("com.zui.notes.SYNC_DELETE_NOTE").observe(getViewLifecycleOwner(), new Observer() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda26
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m157lambda$initData$6$comzuinotesmainhomePreviewFragment(obj);
            }
        });
        LiveDataBus.getInstance(CommonPrefsUtils.PREF_KEY_SYNC_FROM_CREATE).observe(getViewLifecycleOwner(), new Observer() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda27
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m158lambda$initData$7$comzuinotesmainhomePreviewFragment(obj);
            }
        });
        LiveDataBus.getInstance("com.zui.notes.SYNC_UPDATE_LIST").observe(getViewLifecycleOwner(), new Observer() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda28
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m159lambda$initData$8$comzuinotesmainhomePreviewFragment(obj);
            }
        });
        new RichEditTextContentObserver(((FragmentPreviewBinding) this.binding).editContent, ((FragmentPreviewBinding) this.binding).noteTitle);
        if (getForegroundActivity().contains("MainActivity")) {
            Boolean value = this.mainViewModel.isNoteFUllScreen().getValue();
            Integer value2 = this.mainViewModel.getScreenConfiguration().getValue();
            Boolean value3 = this.mainViewModel.isMainShowBothListAndDetail().getValue();
            int iIntValue = value2 != null ? value2.intValue() : 1;
            boolean zBooleanValue = value != null ? value.booleanValue() : false;
            boolean zBooleanValue2 = value3 != null ? value3.booleanValue() : false;
            if (iIntValue != 2 || !zBooleanValue2) {
                setBackMainAutoVisible();
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.fullScreen.setVisibility(4);
            } else if (zBooleanValue) {
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.fullScreen.setImageDrawable(getThemeContext().getDrawable(R.drawable.drawable_zoom_out));
            } else {
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.fullScreen.setImageDrawable(getThemeContext().getDrawable(R.drawable.drawable_zoom_in));
            }
            initConfigurationObserver();
        }
        initListener();
        initAutoShapeColor();
        initHoverStateListener();
        this.mModeNight = ModeNightUtils.isModeNight();
        Logger.d("mModeNight: " + this.mModeNight);
    }

    /* JADX INFO: renamed from: lambda$initData$3$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m154lambda$initData$3$comzuinotesmainhomePreviewFragment(SdkCustomView sdkCustomView) {
        Logger.i("bind graffitiView change..... hashCode: " + sdkCustomView.hashCode());
        updateCurrentSdkCustomView(sdkCustomView);
        NoteModeManager noteModeManager = this.mNoteModeManager;
        if (noteModeManager != null) {
            updateEditBottomPadding(sdkCustomView, noteModeManager.getMode() == NoteMode.PEN);
        }
    }

    /* JADX INFO: renamed from: lambda$initData$5$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m156lambda$initData$5$comzuinotesmainhomePreviewFragment(Boolean bool) {
        this.isLoadingData = bool.booleanValue();
        if (bool.booleanValue()) {
            NoteTaskExecutor.INSTANCE.postToMainThread(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda38
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m155lambda$initData$4$comzuinotesmainhomePreviewFragment();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$initData$4$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m155lambda$initData$4$comzuinotesmainhomePreviewFragment() {
        if (this.mNoteModeManager.getMode() != NoteMode.ADD) {
            ImeUtilsKt.hideIme(this, ((FragmentPreviewBinding) this.binding).editContent);
        } else {
            Logger.d("PJ --> intercept");
        }
    }

    /* JADX INFO: renamed from: lambda$initData$6$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m157lambda$initData$6$comzuinotesmainhomePreviewFragment(Object obj) {
        Note note = this.mNoteInfo;
        if (note == null || !note.getUuid().equals(obj)) {
            return;
        }
        this.syncDeleteFromOther = true;
        confirmSaveDeletedNote();
    }

    /* JADX INFO: renamed from: lambda$initData$7$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m158lambda$initData$7$comzuinotesmainhomePreviewFragment(Object obj) {
        if (CommonPrefsUtils.getInstance(ApplicationContext.context).getSyncFromCreate()) {
            CommonPrefsUtils.getInstance(ApplicationContext.context).setSyncFromCreate(false);
            this.previewViewModel.autoSync();
        }
    }

    /* JADX INFO: renamed from: lambda$initData$8$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m159lambda$initData$8$comzuinotesmainhomePreviewFragment(Object obj) {
        if (this.mNoteModeManager.getMode() != NoteMode.SHOW) {
            if (!TextUtils.isEmpty(this.mId) && !DeviceUtils.getRecordAddDeleteUpdateUUID().contains(this.mId)) {
                this.isRefreshNoteWhenSelect = false;
                return;
            }
            SdkCustomView sdkCustomView = this.mCustomView;
            if (sdkCustomView != null) {
                EmptyGraffitiSpan emptyGraffitiSpan = sdkCustomView.getEmptyGraffitiSpan();
                if (emptyGraffitiSpan != null && emptyGraffitiSpan.isInUsing()) {
                    this.isRefreshNoteWhenSelect = false;
                    saveDataWhenIdle();
                    return;
                } else {
                    this.isRefreshNoteWhenSelect = ((Boolean) obj).booleanValue();
                    return;
                }
            }
            if (getEditText().isFocused()) {
                this.isRefreshNoteWhenSelect = false;
                return;
            } else {
                this.isRefreshNoteWhenSelect = ((Boolean) obj).booleanValue();
                return;
            }
        }
        this.isRefreshNoteWhenSelect = ((Boolean) obj).booleanValue();
    }

    private void initGraffitiListener(final SdkCustomView sdkCustomView) {
        sdkCustomView.setSdkTouchListener(new View.OnTouchListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return this.f$0.m166lambda$initGraffitiListener$9$comzuinotesmainhomePreviewFragment(view, motionEvent);
            }
        });
        sdkCustomView.setTouchCurrentCustomViewListener(new SdkCustomView.TouchCurrentCustomViewListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda36
            @Override // com.zui.notes.main.widget.tuya.SdkCustomView.TouchCurrentCustomViewListener
            public final void updateCurrentView(SdkCustomView sdkCustomView2) {
                this.f$0.m160lambda$initGraffitiListener$10$comzuinotesmainhomePreviewFragment(sdkCustomView2);
            }
        });
        sdkCustomView.setCreateNewGraffitiListener(new SdkCustomView.CreateNewGraffitiListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda34
            @Override // com.zui.notes.main.widget.tuya.SdkCustomView.CreateNewGraffitiListener
            public final void updateCurrentGraffitiTool(SdkCustomView sdkCustomView2) {
                this.f$0.m161lambda$initGraffitiListener$11$comzuinotesmainhomePreviewFragment(sdkCustomView2);
            }
        });
        int lineHeight = ((FragmentPreviewBinding) this.binding).editContent.getLineHeight() * 3;
        Logger.i("setMinHeight  :" + lineHeight);
        sdkCustomView.setMinHeight(lineHeight);
        sdkCustomView.setMinimumHeight(lineHeight);
        GraffitiViewUtil graffitiViewUtil = new GraffitiViewUtil();
        graffitiViewUtil.setOnCustomViewEmpty(this);
        graffitiViewUtil.initRichScroll(((FragmentPreviewBinding) this.binding).editContent, ((FragmentPreviewBinding) this.binding).scrollView, new Function0() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda84
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PreviewFragment.lambda$initGraffitiListener$12(sdkCustomView);
            }
        }, this.engineImplProxy, new PreviewFragment$$ExternalSyntheticLambda83(this), new Function5() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda87
            @Override // kotlin.jvm.functions.Function5
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                return this.f$0.m162lambda$initGraffitiListener$13$comzuinotesmainhomePreviewFragment((Integer) obj, (Integer) obj2, (Boolean) obj3, (EmptyGraffitiSpan) obj4, (Integer) obj5);
            }
        }, new Function1() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda86
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.m163lambda$initGraffitiListener$14$comzuinotesmainhomePreviewFragment((String) obj);
            }
        });
        graffitiViewUtil.setEditDragFinishListener(((FragmentPreviewBinding) this.binding).editContent, new Function0() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda74
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.m164lambda$initGraffitiListener$15$comzuinotesmainhomePreviewFragment();
            }
        }, new PreviewFragment$$ExternalSyntheticLambda83(this));
        graffitiViewUtil.setTitleDragFinishListener(((FragmentPreviewBinding) this.binding).noteTitle, new Function0() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda75
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.m165lambda$initGraffitiListener$16$comzuinotesmainhomePreviewFragment();
            }
        }, new PreviewFragment$$ExternalSyntheticLambda83(this));
        this.mNoteGraffitiHelper.putGraffitiViewUtil(sdkCustomView, graffitiViewUtil);
        updateStateListener(sdkCustomView);
    }

    /* JADX INFO: renamed from: lambda$initGraffitiListener$9$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ boolean m166lambda$initGraffitiListener$9$comzuinotesmainhomePreviewFragment(View view, MotionEvent motionEvent) {
        SelectPopupWindow selectPopupWindow = this.selectPopupWindow;
        if (selectPopupWindow != null && selectPopupWindow.isShowing()) {
            EngineImplProxy engineImplProxy = this.engineImplProxy;
            this.selectPopupWindow.setMoveAlpha(motionEvent, engineImplProxy != null && engineImplProxy.isSelection(this.mCustomView));
        }
        FloatingViewUtils.getInstance().dealPenInWhenGraffiti(motionEvent);
        return false;
    }

    /* JADX INFO: renamed from: lambda$initGraffitiListener$10$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m160lambda$initGraffitiListener$10$comzuinotesmainhomePreviewFragment(SdkCustomView sdkCustomView) {
        Logger.d("TouchCurrentCustomView... " + sdkCustomView);
        updateCurrentSdkCustomView(sdkCustomView);
    }

    /* JADX INFO: renamed from: lambda$initGraffitiListener$11$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m161lambda$initGraffitiListener$11$comzuinotesmainhomePreviewFragment(SdkCustomView sdkCustomView) {
        setPenSelect();
    }

    /* JADX INFO: renamed from: lambda$initGraffitiListener$13$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ Unit m162lambda$initGraffitiListener$13$comzuinotesmainhomePreviewFragment(Integer num, Integer num2, Boolean bool, EmptyGraffitiSpan emptyGraffitiSpan, Integer num3) {
        showIn(num.intValue(), num2.intValue(), bool, emptyGraffitiSpan, num3.intValue());
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: lambda$initGraffitiListener$14$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ Unit m163lambda$initGraffitiListener$14$comzuinotesmainhomePreviewFragment(String str) {
        hitSpan(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: lambda$initGraffitiListener$15$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ Unit m164lambda$initGraffitiListener$15$comzuinotesmainhomePreviewFragment() {
        OnDropFinishListener onDropFinishListener;
        if (SaveDataUtilKt.saveEditTextData(((FragmentPreviewBinding) this.binding).editContent, ((FragmentPreviewBinding) this.binding).noteTitle, this.mNoteInfo, false, true, this.previewViewModel.getDataSync(), this.previewViewModel.getDbRepository()) && (onDropFinishListener = this.mDropFinishListener) != null) {
            onDropFinishListener.onDropFinish(this.mNoteInfo);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: lambda$initGraffitiListener$16$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ Unit m165lambda$initGraffitiListener$16$comzuinotesmainhomePreviewFragment() {
        OnDropFinishListener onDropFinishListener;
        if (SaveDataUtilKt.saveEditTextData(((FragmentPreviewBinding) this.binding).editContent, ((FragmentPreviewBinding) this.binding).noteTitle, this.mNoteInfo, false, true, this.previewViewModel.getDataSync(), this.previewViewModel.getDbRepository()) && (onDropFinishListener = this.mDropFinishListener) != null) {
            onDropFinishListener.onDropFinish(this.mNoteInfo);
        }
        return Unit.INSTANCE;
    }

    private void updateTitileVisibility() {
        if (this.titileDisplayView == null) {
            return;
        }
        new Handler().postDelayed(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda54
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m219lambda$updateTitileVisibility$17$comzuinotesmainhomePreviewFragment();
            }
        }, 100L);
    }

    /* JADX INFO: renamed from: lambda$updateTitileVisibility$17$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m219lambda$updateTitileVisibility$17$comzuinotesmainhomePreviewFragment() {
        Logger.d("updateTitileVisibility editActivityBottomLl.getVisibility:" + (((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.getRoot().getVisibility() == 0) + " ; text toolbar width:" + ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.getRoot().getMeasuredWidth() + " ;width:" + (this.titileDisplayView.getMeasuredWidth() + this.titileDisplayView.getLeft()) + " ;left:" + ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.getRoot().getLeft());
        if (((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.getRoot().getVisibility() == 0 && ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.getRoot().getMeasuredWidth() > 0 && this.titileDisplayView.getMeasuredWidth() + this.titileDisplayView.getLeft() > ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.getRoot().getLeft()) {
            this.titileDisplayView.setVisibility(4);
            return;
        }
        if (((FragmentPreviewBinding) this.binding).titleActivityEditLayout.ivTitleShowShare.getVisibility() == 0 && ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.ivTitleShowShare.getMeasuredWidth() > 0 && this.titileDisplayView.getMeasuredWidth() + this.titileDisplayView.getLeft() > ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.ivTitleShowShare.getLeft()) {
            this.titileDisplayView.setVisibility(4);
        } else if (this.titileDisplayView.getVisibility() != 0) {
            this.titileDisplayView.setVisibility(0);
        }
    }

    private void initConfigurationObserver() {
        this.mainViewModel.isNoteFUllScreen().observe(this, new Observer() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda19
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m150lambda$initConfigurationObserver$18$comzuinotesmainhomePreviewFragment((Boolean) obj);
            }
        });
        this.mainViewModel.getScreenConfiguration().observe(this, new Observer() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda24
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m151lambda$initConfigurationObserver$19$comzuinotesmainhomePreviewFragment((Integer) obj);
            }
        });
        this.mainViewModel.isMainShowBothListAndDetail().observe(this, new Observer() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda20
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m152lambda$initConfigurationObserver$20$comzuinotesmainhomePreviewFragment((Boolean) obj);
            }
        });
        this.mainViewModel.isPortraitListState().observe(this, new Observer() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda21
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m153lambda$initConfigurationObserver$21$comzuinotesmainhomePreviewFragment((Boolean) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initConfigurationObserver$18$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m150lambda$initConfigurationObserver$18$comzuinotesmainhomePreviewFragment(Boolean bool) {
        updateConfigurationUI();
    }

    /* JADX INFO: renamed from: lambda$initConfigurationObserver$19$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m151lambda$initConfigurationObserver$19$comzuinotesmainhomePreviewFragment(Integer num) {
        updateConfigurationUI();
    }

    /* JADX INFO: renamed from: lambda$initConfigurationObserver$20$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m152lambda$initConfigurationObserver$20$comzuinotesmainhomePreviewFragment(Boolean bool) {
        updateConfigurationUI();
    }

    /* JADX INFO: renamed from: lambda$initConfigurationObserver$21$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m153lambda$initConfigurationObserver$21$comzuinotesmainhomePreviewFragment(Boolean bool) {
        updateConfigurationUI();
    }

    private void updateConfigurationUI() {
        this.isConfigChanged = true;
        resetBackMainAndFullScreen();
        EngineImplProxy engineImplProxy = this.engineImplProxy;
        if (engineImplProxy == null || this.mFloatBarMenuFlag != 3) {
            return;
        }
        engineImplProxy.refreshBoxSelectDisplay(this.mCustomView, true);
    }

    private void resetBackMainAndFullScreen() {
        final boolean zEquals = Boolean.TRUE.equals(this.mainViewModel.isNoteFUllScreen().getValue());
        final int i = getResources().getConfiguration().orientation;
        final boolean zIsMainShowBothListAndDetail = ScreenUtils.isMainShowBothListAndDetail(this.mContext);
        ((FragmentPreviewBinding) this.binding).noteTitle.post(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda58
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m186lambda$resetBackMainAndFullScreen$22$comzuinotesmainhomePreviewFragment(i, zIsMainShowBothListAndDetail, zEquals);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$resetBackMainAndFullScreen$22$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m186lambda$resetBackMainAndFullScreen$22$comzuinotesmainhomePreviewFragment(int i, boolean z, boolean z2) {
        if (i != 2) {
            setBackMainAutoVisible();
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.fullScreen.setVisibility(4);
        } else {
            if (z) {
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.backMain.setVisibility(4);
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.fullScreen.setVisibility(0);
                if (z2) {
                    ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.fullScreen.setImageDrawable(getThemeContext().getDrawable(R.drawable.drawable_zoom_out));
                    return;
                } else {
                    ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.fullScreen.setImageDrawable(getThemeContext().getDrawable(R.drawable.drawable_zoom_in));
                    return;
                }
            }
            setBackMainAutoVisible();
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.fullScreen.setVisibility(4);
        }
    }

    @Override // com.zui.notes.common.base.BaseJavaFragment
    public void initViews() {
        Context contextRequireContext = requireContext();
        this.mContext = contextRequireContext;
        this.isPadMode = ScreenUtils.isLargeScreenMode(contextRequireContext);
        initView();
    }

    public NotesEditText getEditText() {
        return ((FragmentPreviewBinding) this.binding).editContent;
    }

    public EditText getTitle() {
        return ((FragmentPreviewBinding) this.binding).noteTitle;
    }

    public void setOnDropFinishListener(OnDropFinishListener onDropFinishListener) {
        this.mDropFinishListener = onDropFinishListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void spanEditText(final List<BubbleEntity> list) {
        if (!this.mNoteInfo.isAiNoteType() && this.mNoteModeManager.getMode() == NoteMode.SHOW) {
            this.mLinkManager.setOnSpanTextListener(new LinkManager.onSpanTextListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda31
                @Override // com.zui.notes.main.ui.edit.LinkManager.onSpanTextListener
                public final void onSpanTextListener(SpannableStringBuilder spannableStringBuilder) {
                    this.f$0.m211lambda$spanEditText$24$comzuinotesmainhomePreviewFragment(spannableStringBuilder);
                }
            });
            Job job = this.linkSpanJob;
            if (job != null && job.isActive()) {
                this.linkSpanJob.cancel((CancellationException) null);
            }
            this.linkSpanJob = CoroutinesHelper.INSTANCE.launch(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda70
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m212lambda$spanEditText$25$comzuinotesmainhomePreviewFragment(list);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$spanEditText$24$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m211lambda$spanEditText$24$comzuinotesmainhomePreviewFragment(final SpannableStringBuilder spannableStringBuilder) {
        if (getActivity() != null) {
            getActivity().runOnUiThread(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda63
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m210lambda$spanEditText$23$comzuinotesmainhomePreviewFragment(spannableStringBuilder);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$spanEditText$23$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m210lambda$spanEditText$23$comzuinotesmainhomePreviewFragment(SpannableStringBuilder spannableStringBuilder) {
        boolean zIsDataChanged = ((FragmentPreviewBinding) this.binding).editContent.isDataChanged();
        ((FragmentPreviewBinding) this.binding).editContent.ignoreTextChanged = true;
        ((FragmentPreviewBinding) this.binding).editContent.setText(spannableStringBuilder);
        ((FragmentPreviewBinding) this.binding).editContent.ignoreTextChanged = false;
        ((FragmentPreviewBinding) this.binding).editContent.setDataChanged(zIsDataChanged);
    }

    /* JADX INFO: renamed from: lambda$spanEditText$25$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m212lambda$spanEditText$25$comzuinotesmainhomePreviewFragment(List list) {
        this.mLinkManager.spanText(getActivity(), ((FragmentPreviewBinding) this.binding).editContent.getText(), list);
    }

    public void updateBluetoothStatus() {
        boolean zIsPenConnect = BluetoothUtils.getInstance(this.mContext).isPenConnect();
        Switch r1 = this.switchWidget;
        if (r1 != null) {
            if (!zIsPenConnect && !r1.isChecked()) {
                this.switchWidget.setChecked(true);
            }
            if (this.switchWidget.isChecked()) {
                this.switchWidget.setEnabled(zIsPenConnect);
            }
        }
    }

    private void showSpannable(Spannable spannable, NoteMode noteMode) {
        ((FragmentPreviewBinding) this.binding).editContent.setVisibility(0);
        if (spannable == null) {
            Logger.e("setTextByJson :: json is empty!");
            ((FragmentPreviewBinding) this.binding).editContent.setText("");
            ((FragmentPreviewBinding) this.binding).noteTitle.setText("");
            return;
        }
        if (this.mNoteInfo == null) {
            Logger.e("mNoteInfo, binding.editContent or binding.noteTitle is null");
            return;
        }
        ((FragmentPreviewBinding) this.binding).editContent.resetToOriginalMinHeight();
        ((FragmentPreviewBinding) this.binding).editContent.ignoreTextChanged = true;
        this.voiceViewModel.setIgnoreTitleEditorChanged(true);
        if (this.isAiNoteType) {
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.fullScreen.setVisibility(4);
            ((FragmentPreviewBinding) this.binding).noteTitle.setVisibility(8);
            ((FragmentPreviewBinding) this.binding).aiNoteTitleContainer.setVisibility(0);
            ((FragmentPreviewBinding) this.binding).aiNoteTitle.setText(this.mNoteInfo.getTitle());
            ((FragmentPreviewBinding) this.binding).aiNoteVoiceDuration.setText(TimeUtils.formatSeconds(this.mNoteInfo.getAiNotesTime()));
            dealAiVoiceImage(this.mNoteInfo.getAiNotesVoicePicture());
            if (TextUtils.isEmpty(this.mNoteInfo.getData()) || HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(this.mNoteInfo.getData())) {
                ((FragmentPreviewBinding) this.binding).editContent.setHint("");
            }
        } else {
            ((FragmentPreviewBinding) this.binding).noteTitle.setVisibility(0);
            ((FragmentPreviewBinding) this.binding).aiNoteTitleContainer.setVisibility(8);
            ((FragmentPreviewBinding) this.binding).noteTitle.setText(this.mNoteInfo.getTitle());
        }
        this.voiceViewModel.setIgnoreTitleEditorChanged(false);
        this.before_text_change = String.valueOf(spannable);
        if (!this.isVoicing) {
            ((FragmentPreviewBinding) this.binding).editContent.setText(spannable);
            ((FragmentPreviewBinding) this.binding).editContent.post(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda49
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m208lambda$showSpannable$26$comzuinotesmainhomePreviewFragment();
                }
            });
        }
        if (this.isAiNoteType) {
            return;
        }
        ((FragmentPreviewBinding) this.binding).editContent.getText().setSpan(new LineHeightSpan() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda77
            @Override // android.text.style.LineHeightSpan
            public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
                PreviewFragment.lambda$showSpannable$27(charSequence, i, i2, i3, i4, fontMetricsInt);
            }
        }, 0, ((FragmentPreviewBinding) this.binding).editContent.getText().length(), 18);
        ((FragmentPreviewBinding) this.binding).editContent.setDataChanged(false);
        ((FragmentPreviewBinding) this.binding).editContent.ignoreTextChanged = false;
        int i = this.mSaveNoteMode;
        if (i != -1) {
            if (i != this.mNoteModeManager.getMode().getValue()) {
                this.mSaveNoteMode = this.mNoteModeManager.getMode().getValue();
            }
            if (this.mFirstRestore) {
                this.mFirstRestore = false;
            } else {
                this.mSaveNoteMode = -1;
            }
        } else if (!this.mNoteModeManager.getStylusPenType()) {
            if (noteMode == NoteMode.EDIT && this.mNoteModeManager.getMode() == NoteMode.EDIT) {
                this.mNoteModeManager.setPreviewMode(NoteMode.EDIT);
            } else if (this.mNoteModeManager.getMode() != NoteMode.ADD) {
                if (!DragBlockHelper.isDragEnd()) {
                    NoteModeManager noteModeManager = this.mNoteModeManager;
                    noteModeManager.setPreviewMode(noteModeManager.getMode());
                } else if (GraffitiHelper.PEN_MODE && this.mNoteModeManager.getMode() == NoteMode.PEN) {
                    this.mNoteModeManager.setMode(NoteMode.PEN);
                }
            }
        }
        ((FragmentPreviewBinding) this.binding).editContent.post(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda50
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m209lambda$showSpannable$28$comzuinotesmainhomePreviewFragment();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$showSpannable$26$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m208lambda$showSpannable$26$comzuinotesmainhomePreviewFragment() {
        Editable editableText = ((FragmentPreviewBinding) this.binding).editContent.getEditableText();
        Layout layout = ((FragmentPreviewBinding) this.binding).editContent.getLayout();
        if (editableText != null && layout != null) {
            for (ImageSpan imageSpan : (ImageSpan[]) editableText.getSpans(0, editableText.length() - 1, ImageSpan.class)) {
                if (imageSpan.isRequirement()) {
                    int spanStart = editableText.getSpanStart(imageSpan);
                    if (layout.getWidth() - layout.getLineWidth(layout.getLineForOffset(spanStart) - 1) > imageSpan.getShowWidth()) {
                        editableText.delete(spanStart - 1, spanStart);
                    }
                }
            }
        }
        Logger.i("start to open part & show......");
        if (this.mCustomView.getVisibility() == 0) {
            Logger.d("sdkView is Visible....");
            this.mCustomView.setVisibility(8);
        }
        this.mNoteGraffitiHelper.resetGraffitiWhenNoteChange();
        this.mNoteGraffitiHelper.openLocalVisibleGraffitiSpan();
    }

    /* JADX INFO: renamed from: lambda$showSpannable$28$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m209lambda$showSpannable$28$comzuinotesmainhomePreviewFragment() {
        if (((FragmentPreviewBinding) this.binding).editContent.getHeight() < ((FragmentPreviewBinding) this.binding).scrollView.getHeight()) {
            Logger.i("update edit height.");
            ((FragmentPreviewBinding) this.binding).editContent.setMinimumHeight(((FragmentPreviewBinding) this.binding).scrollView.getHeight());
        }
    }

    private void restoreNoteMode(int i) {
        if (i == 1) {
            this.mNoteModeManager.setPreviewMode(NoteMode.ADD);
            return;
        }
        if (i == 2) {
            this.mNoteModeManager.setPreviewMode(NoteMode.EDIT);
            return;
        }
        if (i == 3) {
            this.mNoteModeManager.setPreviewMode(NoteMode.SHOW);
        } else if (i == 4) {
            this.mNoteModeManager.setPreviewMode(NoteMode.PEN);
        } else {
            this.mNoteModeManager.setPreviewMode(NoteMode.SHOW);
        }
    }

    private void dealAiVoiceImage(final String str) {
        if (TextUtils.isEmpty(str)) {
            Logger.e("dealAiVoiceImage voicePicData isEmpty!");
        } else {
            ((FragmentPreviewBinding) this.binding).aiNoteVoicePicture.post(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda69
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m148lambda$dealAiVoiceImage$29$comzuinotesmainhomePreviewFragment(str);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$dealAiVoiceImage$29$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m148lambda$dealAiVoiceImage$29$comzuinotesmainhomePreviewFragment(String str) {
        try {
            ((FragmentPreviewBinding) this.binding).aiNoteVoicePicture.setDataAndShow((float[]) new Gson().fromJson(str, float[].class));
        } catch (JsonSyntaxException e) {
            Logger.e("convert ai note voice pic data error: " + e.getMessage());
        }
    }

    private void initView() {
        this.mLinkManager = new LinkManager(requireContext().getApplicationContext());
        ((FragmentPreviewBinding) this.binding).editContent.setExecutor(this.mCommandExecutor);
        ((FragmentPreviewBinding) this.binding).noteTitle.setExecutor(this.mCommandExecutor);
        this.mNoteModeManager = new NoteModeManager();
        ((FragmentPreviewBinding) this.binding).editContent.setNoteModeManager(this.mNoteModeManager);
        ((FragmentPreviewBinding) this.binding).editContent.setNoteTitleText(((FragmentPreviewBinding) this.binding).noteTitle);
        ((FragmentPreviewBinding) this.binding).noteTitle.setNoteModeManager(this.mNoteModeManager);
        ((FragmentPreviewBinding) this.binding).noteTitle.setNotesEditText(((FragmentPreviewBinding) this.binding).editContent);
        ((FragmentPreviewBinding) this.binding).noteTitle.setTextChangeListener(this);
        this.mNoteModeManager.setNoteModeListener(this);
        ((FragmentPreviewBinding) this.binding).editContent.setNoteEditListener(this);
        ((FragmentPreviewBinding) this.binding).editContent.setTextChangeListener(this);
        ((FragmentPreviewBinding) this.binding).editContent.setOnFocusChangeListener(this);
        ((FragmentPreviewBinding) this.binding).editContent.setExecutor(this.mCommandExecutor);
        ((FragmentPreviewBinding) this.binding).editContent.setOnTouchListener(this.onTextTouchListener);
        this.mCommandExecutor.updateEditText(((FragmentPreviewBinding) this.binding).editContent, NoteCommand.EDITTEXT_CONTENT);
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleEditFinish.setOnClickListener(this);
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.ivTitleShowShare.setOnClickListener(this);
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.ivTitleShowShare.setOnKeyListener(new View.OnKeyListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return PreviewFragment.lambda$initView$30(view, i, keyEvent);
            }
        });
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.ivTitleShowShare.setVisibility(0);
        ((FragmentPreviewBinding) this.binding).noteTitle.addTextChangedListener(this.mTitleWatcher);
        ((FragmentPreviewBinding) this.binding).noteTitle.setOnEditorActionListener(this.mEditActionListener);
        ((FragmentPreviewBinding) this.binding).noteTitle.setOnFocusChangeListener(this);
        this.mCommandExecutor.updateEditText(((FragmentPreviewBinding) this.binding).noteTitle, NoteCommand.EDITTEXT_TITLE);
        setEditTitleMargin();
        if (com.zui.notes.main.utils.DeviceUtils.isPhoneLandMultiWindow(requireActivity())) {
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvVoice.setVisibility(8);
            LinearLayout root = ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.getRoot();
            if (root != null) {
                for (int i = 0; i < root.getChildCount() - 1; i++) {
                    if (root.getChildAt(i) != null) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) root.getChildAt(i).getLayoutParams();
                        layoutParams.setMarginStart(getResources().getDimensionPixelSize(R.dimen.edit_bar_icon_marin_land_split_window));
                        root.getChildAt(i).setLayoutParams(layoutParams);
                    }
                }
            }
        } else if (!com.zui.notes.main.utils.DeviceUtils.isPCMode() && ScreenUtils.isPad(this.mContext)) {
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvVoice.setVisibility(0);
        } else {
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvVoice.setVisibility(8);
        }
        if (com.zui.notes.main.utils.DeviceUtils.isOrientationLand(getActivity())) {
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.fullScreen.setVisibility(0);
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.backMain.setVisibility(8);
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.fullScreen.setImageResource(getForegroundActivity().contains("EditActivity") ? R.drawable.drawable_zoom_out : R.drawable.drawable_zoom_in);
        } else {
            setBackMainAutoVisible();
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.fullScreen.setVisibility(4);
        }
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvUndo.setOnClickListener(this);
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvRedo.setOnClickListener(this);
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvPic.setOnClickListener(this);
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvCheck.setOnClickListener(this);
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvVoice.setOnClickListener(this);
        FloatingViewUtils.getInstance().setBottomLlEditActivityIvCheck(((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvCheck);
        ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.editActivityIvUndo.setOnClickListener(this);
        ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.editActivityIvRedo.setOnClickListener(this);
        ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.editActivityIvPic.setOnClickListener(this);
        ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.editActivityIvCheck.setOnClickListener(this);
        ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.editActivityIvVoice.setOnClickListener(this);
        FloatingViewUtils.getInstance().setPortraitEditActivityIvCheck(((FragmentPreviewBinding) this.binding).editBottomBarPortrait.editActivityIvCheck);
        ((FragmentPreviewBinding) this.binding).editBottomBarPhone.editActivityIvPic.setOnClickListener(this);
        ((FragmentPreviewBinding) this.binding).editBottomBarPhone.editActivityIvCheck.setOnClickListener(this);
        ((FragmentPreviewBinding) this.binding).editBottomBarPhone.editActivityIvVoice.setOnClickListener(this);
        FloatingViewUtils.getInstance().setPhoneEditActivityIvCheck(((FragmentPreviewBinding) this.binding).editBottomBarPhone.editActivityIvCheck);
        initEditBottom();
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomImageLl.editActivityIvPicScale.setOnClickListener(this);
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomImageLl.editActivityIvPicDelete.setOnClickListener(this);
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomImageLl.editActivityIvPicSave.setOnClickListener(this);
        this.layoutParams = ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.previewTitleLayout.getLayoutParams();
        this.penInflater = View.inflate(getContext(), R.layout.penpop, null);
        this.autoShapeInflater = View.inflate(getContext(), R.layout.layout_autoshape, null);
        this.isVertical = false;
        this.eraserInflater = View.inflate(getContext(), R.layout.layout_clear, null);
        this.colorInflater = View.inflate(getContext(), R.layout.color_disk, null);
        View viewInflate = View.inflate(getContext(), R.layout.layout_switch, null);
        this.switchInflater = viewInflate;
        Switch r0 = (Switch) viewInflate.findViewById(R.id.switchWidget);
        this.switchWidget = r0;
        if (r0 != null) {
            String stringFromSharedPreferences = Utils.getStringFromSharedPreferences(Constants.FINGERPAINTING, "1");
            boolean zEquals = Utils.getStringFromSharedPreferences(Constants.FIRSTCREATEDOODLE, "0").equals("0");
            boolean zIsPenConnect = BluetoothUtils.getInstance(this.mContext).isPenConnect();
            Logger.d("current FINGERPAINTINGON value " + stringFromSharedPreferences + " is first " + zEquals + " penConection " + zIsPenConnect);
            if (!zEquals) {
                this.switchWidget.setChecked("1".equals(Utils.getStringFromSharedPreferences(Constants.FINGERPAINTING, "1")));
            } else if (zIsPenConnect) {
                this.switchWidget.setChecked(false);
            }
            this.switchWidget.setEnabled(zIsPenConnect);
        }
        this.rgPenImg = (RadioGroup) this.penInflater.findViewById(R.id.rg_pen_img);
        this.rgPenSize = (RadioGroup) this.penInflater.findViewById(R.id.rg_pen_size);
        this.autoShapeSize = (RadioGroup) this.autoShapeInflater.findViewById(R.id.autoshape_size);
        this.rgRubberSize = (RadioGroup) this.eraserInflater.findViewById(R.id.rg_rubber_size);
        this.rgRubberType = (RadioGroup) this.eraserInflater.findViewById(R.id.rg_rubber_type);
        this.layoutRubber = (ConstraintLayout) this.eraserInflater.findViewById(R.id.layout_rubber);
        this.rubberSizeSmall = (RadioButton) this.eraserInflater.findViewById(R.id.rubber_size_small);
        this.rubberSizeMiddle = (RadioButton) this.eraserInflater.findViewById(R.id.rubber_size_middle);
        this.rubberSizeLarge = (RadioButton) this.eraserInflater.findViewById(R.id.rubber_size_large);
        this.rubberSizeExtralarge = (RadioButton) this.eraserInflater.findViewById(R.id.rubber_size_extralarge);
        this.viewClear = this.eraserInflater.findViewById(R.id.view_clear);
        this.rubberTypePoint = (RadioButton) this.eraserInflater.findViewById(R.id.rubber_type_point);
        this.rubberTypeLine = (RadioButton) this.eraserInflater.findViewById(R.id.rubber_type_line);
        this.rubberTypeAll = (CheckBox) this.eraserInflater.findViewById(R.id.rubber_type_all);
        this.colorPicker = (GridView) this.colorInflater.findViewById(R.id.color_picker);
        this.rgPenColor = (RadioGroup) this.colorInflater.findViewById(R.id.rg_pen_color);
        this.layoutDisk = (LinearLayout) this.colorInflater.findViewById(R.id.layout_disk);
        this.colorLine = this.colorInflater.findViewById(R.id.color_line);
        this.colorPickBlue = (RadioButton) this.colorInflater.findViewById(R.id.color_blue);
        this.colorPickRed = (RadioButton) this.colorInflater.findViewById(R.id.color_red);
        this.colorPickOrange = (RadioButton) this.colorInflater.findViewById(R.id.color_orange);
        this.colorPickYellow = (RadioButton) this.colorInflater.findViewById(R.id.color_yellow);
        this.colorPickGreen = (RadioButton) this.colorInflater.findViewById(R.id.color_green);
        this.colorPickBlack = (RadioButton) this.colorInflater.findViewById(R.id.color_black);
        this.layoutSwitch = (RelativeLayout) this.switchInflater.findViewById(R.id.layout_switch);
        this.switchTitle = (TextView) this.switchInflater.findViewById(R.id.switch_title);
        this.fluextrasmall = getHeightLightDrawable(R.drawable.brushc1);
        this.flusmall = getHeightLightDrawable(R.drawable.brushc2);
        this.flumiddle = getHeightLightDrawable(R.drawable.brushc3);
        this.flularge = getHeightLightDrawable(R.drawable.brushc4);
        this.fluextralarge = getHeightLightDrawable(R.drawable.brushc5);
        this.watextrasmall = getResources().getDrawable(R.drawable.brusha1);
        this.watsamll = getResources().getDrawable(R.drawable.brusha2);
        this.watmiddle = getResources().getDrawable(R.drawable.brusha3);
        this.watlarge = getResources().getDrawable(R.drawable.brusha4);
        this.watextralarge = getResources().getDrawable(R.drawable.brusha5);
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.fullScreen.setOnClickListener(this);
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.backMain.setOnClickListener(this);
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.fullScreen.setContentDescription(getResources().getString(R.string.cvaa_full_screen));
        this.gridview = (ColorGridView) this.colorInflater.findViewById(R.id.color_picker);
        Context context = this.mContext;
        this.mColorAdapter = new ColorAdpter(context, ColorAdpter.getResourcesId(context, R.array.penColor));
        View.OnTouchListener onTouchListener = new View.OnTouchListener() { // from class: com.zui.notes.main.home.PreviewFragment.4
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if (motionEvent.getAction() != 0) {
                    return false;
                }
                if (Utils.getStringFromSharedPreferences(Constants.FIRSTCREATEDOODLE, "0").equals("0")) {
                    boolean zIsPenConnect2 = BluetoothUtils.getInstance(PreviewFragment.this.mContext).isPenConnect();
                    if (zIsPenConnect2) {
                        PreviewFragment.this.switchWidget.setChecked(false);
                    } else {
                        PreviewFragment.this.switchWidget.setChecked(true);
                    }
                    PreviewFragment.this.switchWidget.setEnabled(zIsPenConnect2);
                }
                Utils.save2SharedPreferences(Constants.FIRSTCREATEDOODLE, "1");
                HashMap map = new HashMap();
                map.put("type", NoteBigDataEvent.SIX);
                PreviewFragment.focusEditText(((FragmentPreviewBinding) PreviewFragment.this.binding).editContent, false);
                EmptyGraffitiSpan[] emptyGraffitiSpanArr = (EmptyGraffitiSpan[]) ((FragmentPreviewBinding) PreviewFragment.this.binding).editContent.getText().getSpans(0, ((FragmentPreviewBinding) PreviewFragment.this.binding).editContent.length() - 1, EmptyGraffitiSpan.class);
                if (emptyGraffitiSpanArr == null || emptyGraffitiSpanArr.length == 0) {
                    NoteGraffitiHelper.getInstance().onInsertNewGraffitiView();
                }
                PreviewFragment.this.mNoteModeManager.setMode(NoteMode.PEN);
                UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO119, map);
                return true;
            }
        };
        ((FragmentPreviewBinding) this.binding).editBottomBarPhone.editActivityIvPen.setOnTouchListener(onTouchListener);
        ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.editActivityIvPen.setOnTouchListener(onTouchListener);
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvPen.setOnTouchListener(onTouchListener);
    }

    static /* synthetic */ boolean lambda$initView$30(View view, int i, KeyEvent keyEvent) {
        return keyEvent.getKeyCode() == 66 && keyEvent.getAction() == 0;
    }

    private Drawable getHeightLightDrawable(int i) {
        return DisplayUtils.png2Drawable(getThemeContext(), i, getResources().getDimension(R.dimen.dp_32));
    }

    private void noteRedo() {
        if (this.isVoicing) {
            return;
        }
        Logger.i("note Redo...: Mode: " + this.mNoteModeManager.getMode());
        if (this.mNoteModeManager.getMode() == NoteMode.ADD || this.mNoteModeManager.getMode() == NoteMode.EDIT) {
            reDoClickListener();
            return;
        }
        if (this.mNoteModeManager.getMode() == NoteMode.PEN && this.mCustomView.getVisibility() == 0 && this.mCustomView.mRedoCount > 0) {
            this.engineImplProxy.reDo(this.mCustomView);
            this.mCustomView.refreshUndoRedoCount(false);
            if (this.mPopupViewUtils.isPoupShow()) {
                this.mPopupViewUtils.dismissPop();
            }
        }
    }

    private void noteUndo() {
        if (this.isVoicing) {
            return;
        }
        Logger.i("note Undo..., mode: " + this.mNoteModeManager.getMode());
        if (this.mNoteModeManager.getMode() == NoteMode.ADD || this.mNoteModeManager.getMode() == NoteMode.EDIT) {
            unDoClickListener();
            return;
        }
        if (this.mNoteModeManager.getMode() == NoteMode.PEN && this.mCustomView.getVisibility() == 0 && this.mCustomView.mUndoCount > 0) {
            this.engineImplProxy.unDo(this.mCustomView);
            this.mCustomView.refreshUndoRedoCount(true);
            if (this.mPopupViewUtils.isPoupShow()) {
                this.mPopupViewUtils.dismissPop();
            }
        }
    }

    private void setEditTitleMargin() {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) ((FragmentPreviewBinding) this.binding).noteTitle.getLayoutParams();
        if (ScreenUtils.isPad(this.mContext)) {
            layoutParams.setMargins(0, this.mContext.getResources().getDimensionPixelOffset(R.dimen.dp_25), 0, 0);
        }
        ((FragmentPreviewBinding) this.binding).noteTitle.setLayoutParams(layoutParams);
    }

    private void initEditBottom() {
        boolean zIsPad = ScreenUtils.isPad(this.mContext);
        Logger.d("isPad: " + zIsPad);
        if (zIsPad) {
            if (com.zui.notes.main.utils.DeviceUtils.isOrientationLand(getActivity())) {
                setEditLayoutActionBarVisible(0);
                ((FragmentPreviewBinding) this.binding).editBottomBarPhone.getRoot().setVisibility(8);
                return;
            }
            return;
        }
        setBottomEditBarShow(8);
        setEditLayoutActionBarVisible(8);
    }

    private void setEditLayoutActionBarVisible(int i) {
        Logger.i("setEditLayoutActionBarVisible visible = " + i);
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvPic.setVisibility(i);
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvCheck.setVisibility(i);
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvVoice.setVisibility(i);
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvPen.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showEditBottomBarIsPad() {
        if (ScreenUtils.isPad(this.mContext)) {
            if (com.zui.notes.main.utils.DeviceUtils.isOrientationLand(getActivity())) {
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.getRoot().setVisibility(0);
            } else {
                setBottomEditBarShow(0);
            }
        }
    }

    public void hideEditBottomBarIsPad() {
        if (ScreenUtils.isPad(this.mContext)) {
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.getRoot().setVisibility(8);
        }
        setBottomEditBarShow(8);
    }

    public static void hideEditBottomBarLand(LinearLayout linearLayout, LinearLayout linearLayout2, Context context) {
        if (ScreenUtils.isPad(context)) {
            if (context.getResources().getConfiguration().orientation == 1) {
                linearLayout.setVisibility(8);
                linearLayout2.setVisibility(0);
            } else {
                linearLayout2.setVisibility(8);
                linearLayout.setVisibility(0);
            }
        }
    }

    public void showEditBottomBarFloat() {
        if (ScreenUtils.isPad(this.mContext)) {
            return;
        }
        ((FragmentPreviewBinding) this.binding).editBottomBarPhone.getRoot().setVisibility(0);
    }

    public void showBottomBarFloat() {
        if (ScreenUtils.isPad(this.mContext)) {
            return;
        }
        if (this.mNoteModeManager.getStylusPenType()) {
            setFloatViewUtils(ScreenUtils.isPad(this.mContext));
        } else {
            ((FragmentPreviewBinding) this.binding).editBottomBarPhone.getRoot().setVisibility(0);
        }
    }

    public void hideEditBottomBarFloat() {
        ((FragmentPreviewBinding) this.binding).editBottomBarPhone.getRoot().setVisibility(8);
    }

    private void initListener() {
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleEditName.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda88
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.m167lambda$initListener$31$comzuinotesmainhomePreviewFragment(view);
            }
        });
        KeyboardChangeListener keyboardChangeListenerCreate = KeyboardChangeListener.create(getActivity());
        this.keyboardChangeListener = keyboardChangeListenerCreate;
        keyboardChangeListenerCreate.setKeyboardListener(this);
        this.mAccessibilityContentObserver = new ContentObserver(this.mHandler) { // from class: com.zui.notes.main.home.PreviewFragment.5
            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                if (FloatingViewUtils.getInstance().isCreatFloatWindow()) {
                    if (Utils.isWritingEnable(PreviewFragment.this.mContext)) {
                        FloatingViewUtils.getInstance().setWritingEnable(true);
                    } else {
                        FloatingViewUtils.getInstance().setWritingChecked(false);
                        FloatingViewUtils.getInstance().setWritingEnable(false);
                    }
                }
            }
        };
        this.mContext.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("enabled_accessibility_services"), false, this.mAccessibilityContentObserver);
    }

    /* JADX INFO: renamed from: lambda$initListener$31$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m167lambda$initListener$31$comzuinotesmainhomePreviewFragment(View view) {
        if (((FragmentPreviewBinding) this.binding).scrollView == null || !FastClickUtil.isShowTestBtn()) {
            return;
        }
        if (((FragmentPreviewBinding) this.binding).scrollView.getBackground() != null) {
            ((FragmentPreviewBinding) this.binding).graffiti.setVisibility(8);
            return;
        }
        ((FragmentPreviewBinding) this.binding).graffiti.setVisibility(0);
        Context context = this.mContext;
        if (context != null && ScreenUtils.isHorizontalScreen(context)) {
            ((FragmentPreviewBinding) this.binding).graffiti.setImageResource(R.drawable.graffiti_background);
        } else {
            ((FragmentPreviewBinding) this.binding).graffiti.setImageResource(R.drawable.graffit_vertical_background);
        }
        List<SdkCustomView> list = this.mCustomViews;
        if (list != null) {
            Iterator<SdkCustomView> it = list.iterator();
            while (it.hasNext()) {
                it.next().setBackground(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initAutoShapeColor() {
        if (this.mNoteInfo == null) {
            setNoteInfo(new Note(true));
        }
        this.autoShapeColorId = this.mNoteInfo.getAutoShapeColor();
        initAutoShapeColorId();
        this.mAutoShapeColor = getResources().getString(this.autoShapeColorId);
    }

    private void initAutoShapeColorId() {
        if (this.autoShapeColorId == 0) {
            if (ModeNightUtils.isModeNight() || com.zui.notes.main.utils.DeviceUtils.isNightMode()) {
                this.autoShapeColorId = R.color.pen_color_black_eight;
            } else {
                this.autoShapeColorId = R.color.color_000000;
            }
        }
    }

    public void showIn(int i, int i2, Boolean bool, EmptyGraffitiSpan emptyGraffitiSpan, int i3) {
        String str;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Logger.d("showIn.mPenColor: " + this.mPenColor + " ,mPenSize: " + this.mPenSize);
            if (this.isConfigChanged || (str = this.currentContentId) == null || !str.equals(getContentId())) {
                Logger.i("openPart::::::: contentId: " + getContentId() + "; partId: " + emptyGraffitiSpan.getPartId());
                this.isConfigChanged = false;
                this.currentContentId = getContentId();
                this.currentPartId = emptyGraffitiSpan.getPartId();
            } else {
                String str2 = this.currentPartId;
                if (str2 == null || !str2.equals(emptyGraffitiSpan.getPartId())) {
                    Logger.i("openPart--------- contentId: " + getContentId() + "; partId: " + emptyGraffitiSpan.getPartId());
                    this.currentPartId = emptyGraffitiSpan.getPartId();
                }
            }
            Logger.i("openParConsume:: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            showNewPosition(i, i2, bool, emptyGraffitiSpan, i3);
            Logger.d("contentID: " + getContentId() + "; partId: " + emptyGraffitiSpan.getPartId());
        } catch (Exception e) {
            Logger.e("exception: " + e.getMessage());
        }
        updateBluetoothStatus();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void showNewPosition(int i, int i2, Boolean bool, EmptyGraffitiSpan emptyGraffitiSpan, int i3) {
        Logger.d("showNewPosition showIn   top :" + i + "  height:" + i2 + " partId " + emptyGraffitiSpan.getPartId());
        SdkCustomView openedViewById = this.engineImplProxy.getOpenedViewById(emptyGraffitiSpan.getPartId());
        openedViewById.setEmptyGraffitiSpan(emptyGraffitiSpan);
        openedViewById.edgeLineDisplay(false, false);
        this.mNoteGraffitiHelper.updateGraffitiUtilInfo(emptyGraffitiSpan, openedViewById);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) openedViewById.getLayoutParams();
        layoutParams.height = i2;
        layoutParams.setMargins(0, i, 0, (((FragmentPreviewBinding) this.binding).rlContainer.getHeight() - i) - i2);
        openedViewById.setLayoutParams(layoutParams);
        emptyGraffitiSpan.setCustomViewHeight(i2);
        openedViewById.setVisibility(0);
    }

    private StrokeView getStrokeView() {
        if (this.mCustomView.getDoodleInputView() == null || this.mCustomView.getDoodleInputView().getStrokeView() == null) {
            return null;
        }
        return this.mCustomView.getDoodleInputView().getStrokeView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Note getNoteInfo() {
        if (this.mNoteInfo == null) {
            Logger.d("new Note");
            setNoteInfo(new Note(true));
        }
        return this.mNoteInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNoteInfo(Note note) {
        this.isDataPrepared = true;
        this.mNoteInfo = note;
        this.previewViewModel.getDataSync().currentShowNote(note);
    }

    private void initPenStatu() {
        boolean z;
        EmptyGraffitiSpan emptyGraffitiSpan;
        Logger.d("initPenStatu engineImplProxy: " + this.engineImplProxy);
        if (this.mNoteInfo == null) {
            Logger.d("initPenStatu mNoteInfo is null ");
            setNoteInfo(new Note(true));
        }
        if (this.engineImplProxy == null) {
            Logger.w("engineImplProxy is null");
            EngineImplProxy engine = this.mCustomView.getEngine();
            this.engineImplProxy = engine;
            if (engine == null) {
                this.engineImplProxy = this.mNoteGraffitiHelper.getEngine();
            }
        }
        SdkCustomView sdkCustomView = this.mCustomView;
        if (sdkCustomView == null || (emptyGraffitiSpan = sdkCustomView.getEmptyGraffitiSpan()) == null || emptyGraffitiSpan.isMemoDataGraffiti() != 2) {
            z = false;
        } else {
            Logger.i("Current note data is from ota upgrade");
            z = true;
        }
        if (this.mNoteInfo.getPenColor() == 0 || z) {
            this.mFloatBarMenuFlag = 1;
            this.newSetPen = true;
            this.penColorId = 0;
            this.mPenColorId = 0;
            this.mWaterPenColorId = 0;
            this.mAutoShapeColorId = 0;
            initPenColorId();
            this.mPenColor = getResources().getString(this.penColorId);
            this.mPenSize = R.id.pen_size_middle;
            this.waterPenColorId = this.mNoteInfo.getWaterPenColor();
            initWaterPenColorId();
            this.mWaterPenColor = getResources().getString(this.waterPenColorId);
            this.mWaterPenSize = R.id.pen_size_middle;
            initAutoShapeColor();
            this.mAutoShapePenSize = R.id.pen_size_middle;
            int penType = this.mNoteInfo.getPenType();
            this.mPenType = penType;
            if (penType == 0) {
                this.mPenType = 0;
            }
            this.mRubberType = R.id.rubber_type_point;
            this.mRubberSize = R.id.rubber_size_middle;
            FloatingViewUtils.getInstance().setRubberBackground(getThemeContext().getResources().getDrawable(R.drawable.rubber_pen_ischeck1));
            Logger.d("initPenStatu.mPenColor: " + this.mPenColor + " ,mPenSize: " + this.mPenSize);
            this.engineImplProxy.setPenType(false, this.mCustomView, DoodlePaint.InputType.PEN);
            setPenStyle(this.mPenColor, this.mPenSize);
            for (EmptyGraffitiSpan emptyGraffitiSpan2 : (EmptyGraffitiSpan[]) ((FragmentPreviewBinding) this.binding).editContent.getText().getSpans(0, ((FragmentPreviewBinding) this.binding).editContent.getText().length(), EmptyGraffitiSpan.class)) {
                if (emptyGraffitiSpan2.isMemoDataGraffiti() == 2) {
                    emptyGraffitiSpan2.setIsMemoDataGraffiti(0);
                }
            }
            this.engineImplProxy.oneStrokeForming(this.mCustomView, false);
            this.mNoteInfo.setRubberType(this.mRubberType);
            this.mNoteInfo.setRubberSize(this.mRubberSize);
            this.mNoteInfo.setPenSize(this.mPenSize);
            this.mNoteInfo.setWaterPenSize(this.mWaterPenSize);
            this.mNoteInfo.setAutoShapePenSize(this.mAutoShapePenSize);
            this.mNoteInfo.setPenColor(this.penColorId);
            this.mNoteInfo.setWaterPenColor(this.waterPenColorId);
            this.mNoteInfo.setAutoShapeColor(this.autoShapeColorId);
            return;
        }
        this.newSetPen = false;
        this.mPenType = this.mNoteInfo.getPenType();
        this.mRubberType = (int) this.mNoteInfo.getRubberType();
        this.mRubberSize = (int) this.mNoteInfo.getRubberSize();
        if (this.mRubberType == R.id.rubber_type_point) {
            FloatingViewUtils.getInstance().setRubberBackground(getThemeContext().getResources().getDrawable(R.drawable.rubber_pen_ischeck1));
        } else {
            FloatingViewUtils.getInstance().setRubberBackground(getThemeContext().getResources().getDrawable(R.drawable.rubber_pen_ischeck2));
        }
        this.mPenSize = this.mNoteInfo.getPenSize();
        this.mWaterPenSize = this.mNoteInfo.getWaterPenSize();
        this.mAutoShapePenSize = this.mNoteInfo.getAutoShapePenSize();
        FloatingViewUtils.getInstance().selectToolbar(R.id.toolbar_pen);
        this.mAutoShape = false;
        initAutoShapeColor();
        initPenColorIdAndWaterPenId();
        if (ModeNightUtils.isModeNight()) {
            colorChangeFloatOrPadSwitch = true;
        } else {
            colorChangeFloatOrPadSwitch = false;
        }
        setFloatBarDarkModeOrBrightMode();
        if (this.mPenType == 0) {
            if (this.mNoteInfo.getPenColor() != 0) {
                this.penColorId = this.mNoteInfo.getPenColor();
                this.mPenColor = getResources().getString(this.penColorId);
            }
            if (this.mPenSize == 0) {
                this.mPenSize = R.id.pen_size_middle;
            }
            Logger.d("initPenStatu.mPenColor: " + this.mPenColor + " ,mPenSize: " + this.mPenSize);
            this.engineImplProxy.setPenType(false, this.mCustomView, DoodlePaint.InputType.PEN);
            setPenStyle(this.mPenColor, this.mPenSize);
            return;
        }
        if (this.mNoteInfo.getWaterPenColor() != 0) {
            this.waterPenColorId = this.mNoteInfo.getWaterPenColor();
            this.mWaterPenColor = getResources().getString(this.waterPenColorId);
        }
        this.engineImplProxy.setPenType(false, this.mCustomView, DoodlePaint.InputType.HIGHLIGHTER);
        setHighLighterPenStyle(this.mWaterPenColor, this.mWaterPenSize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initWaterPenColorId() {
        if (this.waterPenColorId == 0) {
            this.waterPenColorId = R.color.color_FF9800;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initPenColorId() {
        if (this.penColorId == 0) {
            if (ModeNightUtils.isModeNight() || com.zui.notes.main.utils.DeviceUtils.isNightMode()) {
                this.penColorId = R.color.pen_color_black_eight;
            } else {
                this.penColorId = R.color.color_000000;
            }
        }
    }

    private void initPenColorIdAndWaterPenId() {
        if (this.penColorId == 0 || this.waterPenColorId == 0) {
            this.penColorId = this.mNoteInfo.getPenColor();
            this.waterPenColorId = this.mNoteInfo.getWaterPenColor();
            this.mPenColor = getResources().getString(this.penColorId);
            this.mWaterPenColor = getResources().getString(this.waterPenColorId);
        }
    }

    private void initToolbarClickListener() {
        this.screenWidth = this.mContext.getResources().getDisplayMetrics().widthPixels;
        this.screenHeight = this.mContext.getResources().getDisplayMetrics().heightPixels;
        FloatingViewUtils.getInstance().setOnItemClickListener(new FloatingViewUtils.OnToolbarListener() { // from class: com.zui.notes.main.home.PreviewFragment.7
            @Override // com.zui.notes.main.utils.FloatingViewUtils.OnToolbarListener
            public void onPenClickListener(View view, boolean z) {
                view.setContentDescription(PreviewFragment.this.getResources().getString(R.string.cvaa_pen));
                FloatingViewUtils.getInstance().selectToolbar(R.id.toolbar_pen);
                PreviewFragment.this.mAutoShape = false;
                Logger.i("onPenClickListener.mPenColor: " + PreviewFragment.this.mPenColor + " ,mPenSize: " + PreviewFragment.this.mPenSize);
                if (PreviewFragment.this.mPenType == 0) {
                    PreviewFragment previewFragment = PreviewFragment.this;
                    previewFragment.mPenColor = previewFragment.getResources().getString(PreviewFragment.this.penColorId);
                    PreviewFragment previewFragment2 = PreviewFragment.this;
                    previewFragment2.setPenStyle(previewFragment2.mPenColor, PreviewFragment.this.mPenSize);
                    PreviewFragment.this.engineImplProxy.setPenType(false, PreviewFragment.this.mCustomView, DoodlePaint.InputType.PEN);
                    PreviewFragment.this.mNoteInfo.setPenColor(PreviewFragment.this.penColorId);
                    PreviewFragment.this.mNoteInfo.setPenSize(PreviewFragment.this.mPenSize);
                    PreviewFragment previewFragment3 = PreviewFragment.this;
                    previewFragment3.updateToolBarColor(previewFragment3.penColorId);
                } else {
                    PreviewFragment previewFragment4 = PreviewFragment.this;
                    previewFragment4.mWaterPenColor = previewFragment4.getResources().getString(PreviewFragment.this.waterPenColorId);
                    PreviewFragment previewFragment5 = PreviewFragment.this;
                    previewFragment5.setPenStyle(previewFragment5.mWaterPenColor, PreviewFragment.this.mWaterPenSize);
                    PreviewFragment previewFragment6 = PreviewFragment.this;
                    previewFragment6.setHighLighterPenStyle(previewFragment6.mWaterPenColor, PreviewFragment.this.mWaterPenSize);
                    PreviewFragment.this.engineImplProxy.setPenType(false, PreviewFragment.this.mCustomView, DoodlePaint.InputType.HIGHLIGHTER);
                    PreviewFragment.this.mNoteInfo.setWaterPenColor(PreviewFragment.this.waterPenColorId);
                    if (PreviewFragment.this.mWaterPenSize == 0) {
                        PreviewFragment.this.mWaterPenSize = R.id.pen_size_middle;
                    }
                    PreviewFragment.this.mNoteInfo.setWaterPenSize(PreviewFragment.this.mWaterPenSize);
                    PreviewFragment previewFragment7 = PreviewFragment.this;
                    previewFragment7.updateToolBarColor(previewFragment7.waterPenColorId);
                }
                PreviewFragment.this.engineImplProxy.clearSelection(PreviewFragment.this.mCustomView);
                PreviewFragment.this.mNoteInfo.setPenType(PreviewFragment.this.mPenType);
                PreviewFragment.this.nowView(view);
                if (PreviewFragment.this.mPopupViewUtils.isPoupShow()) {
                    PreviewFragment.this.mPopupViewUtils.dismissPop();
                    PreviewFragment.this.mFloatBarMenuFlag = 1;
                } else if (PreviewFragment.this.mFloatBarMenuFlag != 1 || !z) {
                    PreviewFragment.this.mFloatBarMenuFlag = 1;
                } else {
                    PreviewFragment.this.showPenWin();
                }
                PreviewFragment.this.dismissSelectPop();
            }

            @Override // com.zui.notes.main.utils.FloatingViewUtils.OnToolbarListener
            public void onAutoShapeClickListener(View view, boolean z) {
                view.setContentDescription(PreviewFragment.this.getResources().getString(R.string.cvaa_pen_shape));
                FloatingViewUtils.getInstance().selectToolbar(R.id.autoshape);
                if ("0".equals(Utils.getStringFromSharedPreferences(Constants.AUTO_SHAPE_GUIDE_DIALOG_FLAG, "0"))) {
                    PreviewFragment.this.showAutoShapeGuideMessageDialog();
                }
                PreviewFragment.this.nowView(view);
                PreviewFragment previewFragment = PreviewFragment.this;
                previewFragment.mAutoShapeColor = previewFragment.getResources().getString(PreviewFragment.this.autoShapeColorId);
                Logger.i("onAutoShapeClickListener.mAutoShapeColor: " + PreviewFragment.this.mAutoShapeColor + " ,mAutoShapePenSize: " + PreviewFragment.this.mAutoShapePenSize);
                if (PreviewFragment.this.mAutoShapePenSize == 0) {
                    PreviewFragment.this.mAutoShapePenSize = R.id.pen_size_middle;
                    Logger.w("mAutoShapePenSize is 0 set to default ");
                }
                PreviewFragment previewFragment2 = PreviewFragment.this;
                previewFragment2.setPenStyle(previewFragment2.mAutoShapeColor, PreviewFragment.this.mAutoShapePenSize);
                if (PreviewFragment.this.mPopupViewUtils.isPoupShow()) {
                    PreviewFragment.this.mPopupViewUtils.dismissPop();
                    PreviewFragment.this.mFloatBarMenuFlag = 4;
                } else if (PreviewFragment.this.mFloatBarMenuFlag != 4 || !z) {
                    PreviewFragment.this.mFloatBarMenuFlag = 4;
                } else {
                    PreviewFragment.this.showAutoShape();
                }
                PreviewFragment.this.mAutoShape = true;
                PreviewFragment previewFragment3 = PreviewFragment.this;
                previewFragment3.updateToolBarColor(previewFragment3.autoShapeColorId);
                PreviewFragment.this.engineImplProxy.clearSelection(PreviewFragment.this.mCustomView);
                PreviewFragment.this.dismissSelectPop();
            }

            @Override // com.zui.notes.main.utils.FloatingViewUtils.OnToolbarListener
            public void onRubberClickListener(View view, boolean z) {
                Logger.i("rubber click");
                view.setContentDescription(PreviewFragment.this.getResources().getString(R.string.cvaa_rubber));
                FloatingViewUtils.getInstance().selectToolbar(R.id.toolbar_rubber);
                PreviewFragment.this.engineImplProxy.setPenType(false, PreviewFragment.this.mCustomView, DoodlePaint.InputType.ERASER);
                PreviewFragment.this.engineImplProxy.setEraserSize(PreviewFragment.this.mCustomView, PreviewFragment.this.mRubberSize);
                PreviewFragment.this.rgRubberType.check(PreviewFragment.this.mRubberType);
                if (PreviewFragment.this.mRubberType == R.id.rubber_type_point) {
                    PreviewFragment.this.rgRubberSize.check(PreviewFragment.this.mRubberSize);
                } else {
                    PreviewFragment.this.engineImplProxy.setEraserLineMode(PreviewFragment.this.mCustomView, PreviewFragment.this.mRubberSize);
                }
                PreviewFragment.this.nowView(view);
                if (PreviewFragment.this.mPopupViewUtils.isPoupShow()) {
                    PreviewFragment.this.mPopupViewUtils.dismissPop();
                    PreviewFragment.this.mFloatBarMenuFlag = 2;
                } else if (PreviewFragment.this.mFloatBarMenuFlag != 2 || !z) {
                    PreviewFragment.this.mFloatBarMenuFlag = 2;
                } else {
                    PreviewFragment.this.showEraser();
                }
                PreviewFragment.this.engineImplProxy.clearSelection(PreviewFragment.this.mCustomView);
                PreviewFragment.this.dismissSelectPop();
            }

            @Override // com.zui.notes.main.utils.FloatingViewUtils.OnToolbarListener
            public void onMoreClickListener(View view) {
                boolean zIsPenConnect = BluetoothUtils.getInstance(PreviewFragment.this.mContext).isPenConnect();
                Logger.i("more click isConnect " + zIsPenConnect);
                if (PreviewFragment.this.switchWidget != null) {
                    if (PreviewFragment.this.switchWidget.isChecked()) {
                        PreviewFragment.this.switchWidget.setEnabled(zIsPenConnect);
                    } else if (!zIsPenConnect) {
                        PreviewFragment.this.switchWidget.setChecked(true);
                        PreviewFragment.this.switchWidget.setEnabled(false);
                    }
                }
                PreviewFragment.this.nowView(view);
                if (PreviewFragment.this.mPopupViewUtils.isSwitchPoupShow()) {
                    PreviewFragment.this.mPopupViewUtils.dismissPop();
                } else {
                    PreviewFragment.this.showSwitch();
                }
            }

            @Override // com.zui.notes.main.utils.FloatingViewUtils.OnToolbarListener
            public void onColorClickListener(View view) {
                Logger.i("color click");
                view.setContentDescription(PreviewFragment.this.getResources().getString(R.string.cvaa_show_more_color));
                ((CheckBox) view).setChecked(true);
                PreviewFragment.this.nowView(view);
                if (PreviewFragment.this.mPopupViewUtils.isColorPoupShow()) {
                    PreviewFragment.this.mPopupViewUtils.dismissPop();
                } else {
                    PreviewFragment.this.showColor();
                }
                PreviewFragment.this.engineImplProxy.clearSelection(PreviewFragment.this.mCustomView);
                PreviewFragment.this.dismissSelectPop();
            }

            @Override // com.zui.notes.main.utils.FloatingViewUtils.OnToolbarListener
            public void onBackClickListener(View view) {
                Logger.i("undo click: " + PreviewFragment.this.engineImplProxy.canUndo(PreviewFragment.this.mCustomView));
                PreviewFragment.this.engineImplProxy.unDo(PreviewFragment.this.mCustomView);
                PreviewFragment.this.mCustomView.refreshUndoRedoCount(true);
                PreviewFragment.this.dismissPop();
            }

            @Override // com.zui.notes.main.utils.FloatingViewUtils.OnToolbarListener
            public void onNextClickListener(View view) {
                Logger.i("redo click: " + PreviewFragment.this.engineImplProxy.canRedo(PreviewFragment.this.mCustomView));
                PreviewFragment.this.engineImplProxy.reDo(PreviewFragment.this.mCustomView);
                PreviewFragment.this.mCustomView.refreshUndoRedoCount(false);
                PreviewFragment.this.dismissPop();
            }

            @Override // com.zui.notes.main.utils.FloatingViewUtils.OnToolbarListener
            public void onLoopClickListener(View view) {
                Logger.i("Loop click");
                view.setContentDescription(PreviewFragment.this.getResources().getString(R.string.cvaa_lasso));
                FloatingViewUtils.getInstance().selectToolbar(R.id.select_loop);
                PreviewFragment.this.mFloatBarMenuFlag = 3;
                PreviewFragment.this.engineImplProxy.setPenType(false, PreviewFragment.this.mCustomView, DoodlePaint.InputType.LASSO);
                if (PreviewFragment.this.mPopupViewUtils.isPoupShow()) {
                    PreviewFragment.this.mPopupViewUtils.dismissPop();
                }
            }

            @Override // com.zui.notes.main.utils.FloatingViewUtils.OnToolbarListener
            public void onWritingListener(View view) {
                Logger.i("writing click");
                view.setContentDescription(PreviewFragment.this.getResources().getString(R.string.cvaa_pen_write));
                PreviewFragment.this.engineImplProxy.clearSelection(PreviewFragment.this.mCustomView);
                PreviewFragment.this.dismissPop();
            }

            @Override // com.zui.notes.main.utils.FloatingViewUtils.OnToolbarListener
            public void onKeyboardListener(View view) {
                Logger.i("keyboard click");
                if (FastClickUtil.isFastClickKeyboard()) {
                    return;
                }
                if (PreviewFragment.this.mPopupViewUtils.isPoupShow()) {
                    PreviewFragment.this.mPopupViewUtils.dismissPop();
                }
                if (!((FragmentPreviewBinding) PreviewFragment.this.binding).noteTitle.isEnabled()) {
                    ((FragmentPreviewBinding) PreviewFragment.this.binding).noteTitle.setEnabled(true);
                }
                if (!((FragmentPreviewBinding) PreviewFragment.this.binding).editContent.isEnabled()) {
                    ((FragmentPreviewBinding) PreviewFragment.this.binding).editContent.setEnabled(true);
                }
                view.setContentDescription(PreviewFragment.this.getResources().getString(R.string.cvaa_show_keyboard));
                PreviewFragment.this.mNoteModeManager.setCanChangeMode(true);
                PreviewFragment.this.mNoteGraffitiHelper.saveOldEmptyGraffitiSpan(((FragmentPreviewBinding) PreviewFragment.this.binding).editContent, PreviewFragment.this.mCustomView, PreviewFragment.this.engineImplProxy, true, true);
                FloatingViewUtils.getInstance().unInit();
                PreviewFragment.this.dismissPop();
                PreviewFragment.this.showEditBottomBarIsPad();
                PreviewFragment.this.showEditBottomBarFloat();
                if (!ScreenUtils.isPad(PreviewFragment.this.mContext)) {
                    PreviewFragment.this.setBottomEditBarShow(8);
                }
                if (PreviewFragment.this.mNoteModeManager.getMode() == NoteMode.T_MODE) {
                    PreviewFragment.this.isHideKeyboardByMode = true;
                }
                PreviewFragment.this.mNoteModeManager.setMode(NoteMode.EDIT);
                PreviewFragment.this.getEditText().onInsertEditTextView(PreviewFragment.this.mCustomView);
            }

            @Override // com.zui.notes.main.utils.FloatingViewUtils.OnToolbarListener
            public void onAutoShapeChangeListener(View view, boolean z) {
                Logger.i("auto shape change mNoteInfo isn't null " + (PreviewFragment.this.mNoteInfo != null));
                if (PreviewFragment.this.mNoteInfo != null) {
                    PreviewFragment.this.initAutoShapeColor();
                    PreviewFragment.this.mNoteInfo.setAutoShapeColor(PreviewFragment.this.autoShapeColorId);
                    PreviewFragment.this.mNoteInfo.setAutoShapePenSize(PreviewFragment.this.mAutoShapePenSize);
                    PreviewFragment.this.engineImplProxy.setPenType(false, PreviewFragment.this.mCustomView, DoodlePaint.InputType.PEN);
                    PreviewFragment.this.engineImplProxy.oneStrokeForming(PreviewFragment.this.mCustomView, z);
                }
                PreviewFragment.this.engineImplProxy.clearSelection(PreviewFragment.this.mCustomView);
            }

            @Override // com.zui.notes.main.utils.FloatingViewUtils.OnToolbarListener
            public void onWritingChangeListener(View view, boolean z) {
                Logger.i("onWritingChangeListener isChecked: " + z + ";  isCheck: " + PreviewFragment.this.isCheck);
                PreviewFragment.this.isCheck = z;
                if (PreviewFragment.this.isCheck) {
                    if (PreviewFragment.this.mNoteModeManager.getMode() != NoteMode.T_MODE) {
                        PreviewFragment.this.mNoteModeManager.setMode(NoteMode.T_MODE);
                    }
                    if (PreviewFragment.this.getContext() != null) {
                        SettingsUtils.setNoteEditContent("note_edit_content", 1);
                        Rect floatViewRect = FloatingViewUtils.getInstance().getFloatViewRect();
                        Logger.d("onWritingChangeListener rect: " + floatViewRect.flattenToString());
                        SettingsUtils.setNoteFloatViewLocation(Constants.NOTE_FLOAT_VIEW_LOCATION, floatViewRect.flattenToString());
                    }
                    PreviewFragment.this.mFloatBarMenuFlag = 5;
                    return;
                }
                if (PreviewFragment.this.mNoteModeManager.getMode() == NoteMode.T_MODE) {
                    PreviewFragment.this.mNoteModeManager.setCanChangeMode(true);
                    PreviewFragment.this.mNoteModeManager.setMode(NoteMode.PEN);
                }
                if (PreviewFragment.this.getContext() != null) {
                    SettingsUtils.setNoteEditContent("note_edit_content", 0);
                }
            }
        });
        FloatingViewUtils.getInstance().setOnTouchClickListener(new FloatingViewUtils.OnTouchCallBack() { // from class: com.zui.notes.main.home.PreviewFragment.8
            @Override // com.zui.notes.main.utils.FloatingViewUtils.OnTouchCallBack
            public void selectLoop() {
            }

            @Override // com.zui.notes.main.utils.FloatingViewUtils.OnTouchCallBack
            public void onToolbarTouch() {
                PreviewFragment.this.mPopupViewUtils.dismissPop();
            }
        });
        setPenCheckedChangeListener();
        setEraserCheckedChangeListener();
        setColorPickerListener();
        setMoreSwitchListener();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setThickness(int i, HashMap<String, String> map) {
        if (i == R.id.pen_size_extrasmall) {
            map.put(DoodleUEData.THICKNESS, "1");
            return;
        }
        if (i == R.id.pen_size_small) {
            map.put(DoodleUEData.THICKNESS, "2");
            return;
        }
        if (i == R.id.pen_size_middle) {
            map.put(DoodleUEData.THICKNESS, "3");
        } else if (i == R.id.pen_size_large) {
            map.put(DoodleUEData.THICKNESS, "4");
        } else if (i == R.id.pen_size_extralarge) {
            map.put(DoodleUEData.THICKNESS, "5");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAutoShapeGuideMessageDialog() {
        MessageDialog messageDialog = this.mAutoShapeDialog;
        if (messageDialog != null && messageDialog.isShowing()) {
            Logger.i("AutoShapeDialog is showing, return");
            return;
        }
        if (getActivity() == null) {
            Logger.w("getActivity is null, return");
            return;
        }
        View autoShapeGuideView = getAutoShapeGuideView(ModeNightUtils.isModeNight());
        if (autoShapeGuideView == null) {
            Logger.w("autoShapeGuideView is null, return");
            return;
        }
        MessageDialog.Builder builder = new MessageDialog.Builder(getActivity());
        builder.setView(autoShapeGuideView).setCancelable(true).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda66
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                Utils.save2SharedPreferences(Constants.AUTO_SHAPE_GUIDE_DIALOG_FLAG, "1");
            }
        }).setNegativeButton(getString(R.string.memo_data_tips_dialog_button), new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda44
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PreviewFragment.lambda$showAutoShapeGuideMessageDialog$33(dialogInterface, i);
            }
        });
        MessageDialog messageDialogCreate = builder.create();
        this.mAutoShapeDialog = messageDialogCreate;
        messageDialogCreate.disableHeightRestrictions(true);
        this.mAutoShapeDialog.show();
    }

    static /* synthetic */ void lambda$showAutoShapeGuideMessageDialog$33(DialogInterface dialogInterface, int i) {
        Logger.i("set auto_shape_dialog_flag is 1");
        Utils.save2SharedPreferences(Constants.AUTO_SHAPE_GUIDE_DIALOG_FLAG, "1");
        dialogInterface.dismiss();
    }

    private View getAutoShapeGuideView(boolean z) {
        View viewInflate = View.inflate(getActivity(), R.layout.layout_auto_shape_guide, null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.iv_auto_shape_guide);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tv_auto_shape_guide_title);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tv_auto_shape_guide_summary);
        if (textView != null) {
            textView.setTextColor(getThemeContext().getResources().getColor(R.color.guide_pages_title));
        }
        if (textView2 != null) {
            textView2.setTextColor(getThemeContext().getResources().getColor(R.color.guide_pages_content));
        }
        if (imageView == null) {
            return null;
        }
        if (z) {
            Glide.with(this).asGif().load(Integer.valueOf(R.drawable.auto_shape_guide_dark)).into(imageView);
        } else {
            Glide.with(this).asGif().load(Integer.valueOf(R.drawable.auto_shape_guide_light)).into(imageView);
        }
        return viewInflate;
    }

    private void selectActionClickListener(final ContentSelection contentSelection, MenuAction menuAction, float f, float f2) {
        EngineImplProxy engineImplProxy;
        Context context;
        screenLockCreateFinshListener screenlockcreatefinshlistener;
        int i = AnonymousClass18.$SwitchMap$com$lenovo$api$stylusdraw$data$MenuAction[menuAction.ordinal()];
        if (i == 1) {
            EngineImplProxy engineImplProxy2 = this.engineImplProxy;
            if (engineImplProxy2 != null) {
                engineImplProxy2.copyBlock(this.mCustomView, contentSelection, f, f2);
                this.mCustomView.mUndoCount++;
                this.selectCopy = "1";
                return;
            }
            return;
        }
        if (i == 2) {
            if (this.engineImplProxy != null) {
                final ReentrantLock reentrantLock = new ReentrantLock();
                final Condition conditionNewCondition = reentrantLock.newCondition();
                final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                new Thread(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda71
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m193lambda$selectActionClickListener$34$comzuinotesmainhomePreviewFragment(reentrantLock, contentSelection, atomicBoolean, conditionNewCondition);
                    }
                }).start();
                try {
                    try {
                        if (reentrantLock.tryLock(3L, TimeUnit.SECONDS)) {
                            if (!atomicBoolean.get()) {
                                conditionNewCondition.await();
                            }
                            this.engineImplProxy.clearSelection(this.mCustomView);
                        }
                    } catch (Exception e) {
                        Logger.e("waitingLock exception", e);
                    }
                    return;
                } finally {
                    reentrantLock.unlock();
                }
            }
            return;
        }
        if (i == 3) {
            EngineImplProxy engineImplProxy3 = this.engineImplProxy;
            if (engineImplProxy3 != null) {
                engineImplProxy3.deleteBlock(this.mCustomView, contentSelection);
                this.selectDelete = "1";
                return;
            }
            return;
        }
        if (i == 4) {
            EngineImplProxy engineImplProxy4 = this.engineImplProxy;
            if (engineImplProxy4 != null) {
                if (engineImplProxy4.isSelection(this.mCustomView)) {
                    this.engineImplProxy.clearSelection(this.mCustomView);
                }
                NoteTaskExecutor.INSTANCE.postDelayed(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda64
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m194lambda$selectActionClickListener$35$comzuinotesmainhomePreviewFragment(contentSelection);
                    }
                }, 50L);
                return;
            }
            return;
        }
        if (i != 5 || (engineImplProxy = this.engineImplProxy) == null || (context = this.mContext) == null) {
            return;
        }
        engineImplProxy.sharePictures(context, this.mCustomView, contentSelection);
        sendEvent();
        if (this.isEditActivity) {
            if (this.engineImplProxy.isSelection(this.mCustomView)) {
                this.engineImplProxy.clearSelection(this.mCustomView);
            }
            resetPenColor();
        }
        saveData(true);
        if (!this.isEditActivity || (screenlockcreatefinshlistener = this.screenLockCreateFinshListener) == null) {
            return;
        }
        screenlockcreatefinshlistener.clickFinsh(false);
    }

    /* JADX INFO: renamed from: lambda$selectActionClickListener$34$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m193lambda$selectActionClickListener$34$comzuinotesmainhomePreviewFragment(Lock lock, ContentSelection contentSelection, AtomicBoolean atomicBoolean, Condition condition) {
        lock.lock();
        try {
            try {
                selectCopyText(this.engineImplProxy.exportString(this.mCustomView, contentSelection));
                this.selectCopyText = "1";
                atomicBoolean.set(true);
                condition.signal();
            } catch (Exception e) {
                Logger.e("waiting engineImplProxy.exportString exception", e);
            }
        } finally {
            lock.unlock();
        }
    }

    /* JADX INFO: renamed from: lambda$selectActionClickListener$35$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m194lambda$selectActionClickListener$35$comzuinotesmainhomePreviewFragment(ContentSelection contentSelection) {
        String strSaveBitmap = this.engineImplProxy.saveBitmap(getContext(), this.mCustomView, contentSelection);
        if (strSaveBitmap != null) {
            Logger.i("saveBitmap path:" + strSaveBitmap);
            if (getActivity() != null) {
                Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                intent.setData(Uri.fromFile(new File(strSaveBitmap)));
                ApplicationContext.context.sendBroadcast(intent);
                KeyguardToast.getInstance().showToastbyWindowManager(getActivity(), R.string.already_save_success);
            }
            sendEvent();
            return;
        }
        Logger.e("saveBitmap path is null");
    }

    private void selectCopyText(String str) {
        Logger.d("selectCopyText: " + str);
        if ("".equals(str)) {
            return;
        }
        Object systemService = this.mContext.getSystemService("clipboard");
        if (systemService instanceof ClipboardManager) {
            ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Label", str));
        }
    }

    private void sendEvent() {
        HashMap map = new HashMap();
        map.put("function1", this.selectCopy);
        map.put("function2", this.selectDelete);
        map.put("function3", this.selectCopyText);
        map.put("function4", this.selectRotate);
        map.put("function5", this.selectScale);
        map.put("function6", this.selectMove);
        UeAnalyze.getInstance().onAppEvent("ZSL108", map);
        Logger.d("UeAnalyze ZSL108 selectionMap: " + map);
    }

    private void setMoreSwitchListener() {
        Utils.save2SharedPreferences(Constants.FINGERPAINTING, this.switchWidget.isChecked() ? "1" : "0");
        this.switchWidget.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda7
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                this.f$0.m201lambda$setMoreSwitchListener$36$comzuinotesmainhomePreviewFragment(compoundButton, z);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setMoreSwitchListener$36$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m201lambda$setMoreSwitchListener$36$comzuinotesmainhomePreviewFragment(CompoundButton compoundButton, boolean z) {
        Utils.save2SharedPreferences(Constants.FINGERPAINTING, z ? "1" : "0");
        this.engineImplProxy.onFingerScribbles(this.mCustomView, z);
        ((FragmentPreviewBinding) this.binding).scrollView.setTouchGraffiti(z);
    }

    private void setColorPickerListener() {
        int[] iArr = {R.id.color_blue, R.id.color_red, R.id.color_orange, R.id.color_yellow, R.id.color_green, R.id.color_black};
        int[] iArr2 = {R.color.color_0E98FF, R.color.color_F44336, R.color.color_FF9800, R.color.color_FFFF33, R.color.color_127215, R.color.color_000000};
        this.penColorMap = new HashMap();
        for (int i = 0; i < 6; i++) {
            this.penColorMap.put(Integer.valueOf(iArr[i]), Integer.valueOf(iArr2[i]));
        }
        this.colorPickBlue.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.fixColorSelect(view);
            }
        });
        this.colorPickRed.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.fixColorSelect(view);
            }
        });
        this.colorPickOrange.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.fixColorSelect(view);
            }
        });
        this.colorPickYellow.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.fixColorSelect(view);
            }
        });
        this.colorPickGreen.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.fixColorSelect(view);
            }
        });
        this.colorPickBlack.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f$0.fixColorSelect(view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fixColorSelect(View view) {
        if (this.mAutoShape) {
            int id = view.getId();
            this.autoShapeCheckId = id;
            this.autoShapeColorId = this.penColorMap.get(Integer.valueOf(id)).intValue();
            String string = getResources().getString(this.autoShapeColorId);
            this.mAutoShapeColor = string;
            setPenStyle(string, this.mAutoShapePenSize);
            this.mNoteInfo.setAutoShapeColor(this.autoShapeColorId);
            this.mNoteInfo.setAutoShapePenSize(this.mAutoShapePenSize);
            updateToolBarColor(this.autoShapeColorId);
            this.rgPenColor.check(this.autoShapeCheckId);
            FloatingViewUtils.getInstance().selectToolbar(R.id.autoshape);
        } else {
            if (this.mPenType == 0) {
                int id2 = view.getId();
                this.penCheckId = id2;
                this.penColorId = this.penColorMap.get(Integer.valueOf(id2)).intValue();
                String string2 = getResources().getString(this.penColorId);
                this.mPenColor = string2;
                setPenStyle(string2, this.mPenSize);
                this.engineImplProxy.setPenType(false, this.mCustomView, DoodlePaint.InputType.PEN);
                this.mNoteInfo.setPenColor(this.penColorId);
                this.mNoteInfo.setPenSize(this.mPenSize);
                updateToolBarColor(this.penColorId);
                this.rgPenColor.check(this.penCheckId);
            } else {
                int id3 = view.getId();
                this.waterPenCheckId = id3;
                this.waterPenColorId = this.penColorMap.get(Integer.valueOf(id3)).intValue();
                String string3 = getResources().getString(this.waterPenColorId);
                this.mWaterPenColor = string3;
                setHighLighterPenStyle(string3, this.mWaterPenSize);
                this.engineImplProxy.setPenType(false, this.mCustomView, DoodlePaint.InputType.HIGHLIGHTER);
                this.mNoteInfo.setWaterPenColor(this.waterPenColorId);
                this.mNoteInfo.setWaterPenSize(this.mWaterPenSize);
                updateToolBarColor(this.waterPenColorId);
                this.rgPenColor.check(this.waterPenCheckId);
            }
            this.mNoteInfo.setPenType(this.mPenType);
            FloatingViewUtils.getInstance().setPenSelected();
            this.mFloatBarMenuFlag = 1;
        }
        this.mColorAdapter.setmLastSelectColor(this.currentSelectColorDisk);
        this.mColorAdapter.freshSelectColor(-1);
    }

    public void updateToolBarColor(int i) {
        Drawable drawable = this.mContext.getDrawable(R.drawable.color_center);
        if (drawable != null) {
            drawable.mutate();
            drawable.setTint(ContextCompat.getColor(this.mContext, i));
        }
        Drawable drawable2 = getThemeContext().getDrawable(R.drawable.color_select);
        if (drawable2 != null) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable2;
            layerDrawable.setDrawableByLayerId(R.id.center_color, drawable);
            FloatingViewUtils.getInstance().setColorBackground(layerDrawable);
        }
    }

    public void updatePenSizeCheck(int i) {
        if (i == 0) {
            updatePen(this.watextrasmall, this.watplaextrasmall, R.drawable.brusha1, R.id.pen_size_extrasmall);
            updatePen(this.watsamll, this.watplasmall, R.drawable.brusha2, R.id.pen_size_small);
            updatePen(this.watmiddle, this.watplamiddle, R.drawable.brusha3, R.id.pen_size_middle);
            updatePen(this.watlarge, this.watplalarge, R.drawable.brusha4, R.id.pen_size_large);
            updatePen(this.watextralarge, this.watplaextralarge, R.drawable.brusha5, R.id.pen_size_extralarge);
            return;
        }
        if (i == 1) {
            updateHeightLightPen(this.fluextrasmall, this.fluplaextrasmall, getHeightLightDrawable(R.drawable.brushc1), R.id.pen_size_extrasmall);
            updateHeightLightPen(this.flusmall, this.fluplasmall, getHeightLightDrawable(R.drawable.brushc2), R.id.pen_size_small);
            updateHeightLightPen(this.flumiddle, this.fluplamidlle, getHeightLightDrawable(R.drawable.brushc3), R.id.pen_size_middle);
            updateHeightLightPen(this.flularge, this.fluplalarge, getHeightLightDrawable(R.drawable.brushc4), R.id.pen_size_large);
            updateHeightLightPen(this.fluextralarge, this.fluplaextralarge, getHeightLightDrawable(R.drawable.brushc5), R.id.pen_size_extralarge);
        }
    }

    private void setPenCheckedChangeListener() {
        this.rgPenSize.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda13
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                this.f$0.m202lambda$setPenCheckedChangeListener$37$comzuinotesmainhomePreviewFragment(radioGroup, i);
            }
        });
        RadioButton radioButton = (RadioButton) this.penInflater.findViewById(R.id.pen_img_one);
        if (radioButton != null) {
            radioButton.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m203lambda$setPenCheckedChangeListener$38$comzuinotesmainhomePreviewFragment(view);
                }
            });
        }
        RadioButton radioButton2 = (RadioButton) this.penInflater.findViewById(R.id.pen_img_two);
        if (radioButton2 != null) {
            radioButton2.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m204lambda$setPenCheckedChangeListener$39$comzuinotesmainhomePreviewFragment(view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$setPenCheckedChangeListener$37$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m202lambda$setPenCheckedChangeListener$37$comzuinotesmainhomePreviewFragment(RadioGroup radioGroup, int i) {
        if (this.mAutoShape) {
            this.mAutoShapePenSize = i;
            this.mNoteInfo.setAutoShapePenSize(i);
            setPenStyle(this.mAutoShapeColor, this.mAutoShapePenSize);
        } else if (this.mPenType == 0) {
            this.mPenSize = i;
            this.mNoteInfo.setPenSize(i);
            setPenStyle(this.mPenColor, this.mPenSize);
        } else {
            this.mWaterPenSize = i;
            this.mNoteInfo.setPenSize(i);
            String str = this.mWaterPenColor;
            if (str != null) {
                setHighLighterPenStyle(str, this.mWaterPenSize);
            }
        }
    }

    /* JADX INFO: renamed from: lambda$setPenCheckedChangeListener$38$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m203lambda$setPenCheckedChangeListener$38$comzuinotesmainhomePreviewFragment(View view) {
        int i;
        if (this.mPenSize == 0) {
            this.mPenSize = R.id.pen_size_middle;
        }
        if (!ColorAdpter.getResourcesId(this.mContext, R.array.penColor).contains(Integer.valueOf(this.penColorId)) && (i = this.penCheckId) != 0) {
            this.rgPenColor.check(i);
        } else {
            this.rgPenColor.clearCheck();
        }
        updatePenSizeCheck(0);
        this.mPenType = 0;
        this.rgPenSize.check(this.mPenSize);
        this.mPenColor = getResources().getString(this.penColorId);
        this.mNoteInfo.setPenColor(this.penColorId);
        this.mNoteInfo.setPenSize(this.mPenSize);
        this.mNoteInfo.setPenType(this.mPenType);
        updateToolBarColor(this.penColorId);
        FloatingViewUtils.getInstance().selectToolbar(R.id.toolbar_pen);
        this.engineImplProxy.setPenType(false, this.mCustomView, DoodlePaint.InputType.PEN);
        setPenStyle(this.mPenColor, this.mPenSize);
        FloatingViewUtils.getInstance().setPenBackground(getThemeContext().getDrawable(R.drawable.pen_ischeck_toolbar));
    }

    /* JADX INFO: renamed from: lambda$setPenCheckedChangeListener$39$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m204lambda$setPenCheckedChangeListener$39$comzuinotesmainhomePreviewFragment(View view) {
        int i;
        if (this.mWaterPenSize == 0) {
            this.mWaterPenSize = R.id.pen_size_middle;
        }
        if (!ColorAdpter.getResourcesId(this.mContext, R.array.penColor).contains(Integer.valueOf(this.waterPenColorId)) && (i = this.waterPenCheckId) != 0) {
            this.rgPenColor.check(i);
        } else {
            this.rgPenColor.clearCheck();
        }
        updatePenSizeCheck(1);
        this.mPenType = 1;
        this.rgPenSize.check(this.mWaterPenSize);
        this.mWaterPenColor = getThemeContext().getResources().getString(this.waterPenColorId);
        updateToolBarColor(this.waterPenColorId);
        this.mNoteInfo.setWaterPenColor(this.waterPenColorId);
        this.mNoteInfo.setWaterPenSize(this.mWaterPenSize);
        this.mNoteInfo.setPenType(this.mPenType);
        FloatingViewUtils.getInstance().selectToolbar(R.id.toolbar_pen);
        this.engineImplProxy.setPenType(false, this.mCustomView, DoodlePaint.InputType.HIGHLIGHTER);
        setHighLighterPenStyle(this.mWaterPenColor, this.mWaterPenSize);
        FloatingViewUtils.getInstance().setPenBackground(getThemeContext().getDrawable(R.drawable.marker_pen_ischeck_toolbar));
    }

    public void resetPenColor() {
        if (ModeNightUtils.isModeNight() || !TextUtils.equals(getThemeContext().getResources().getString(R.color.pen_color_black_eight), getResources().getString(this.penColorId))) {
            return;
        }
        this.penColorId = R.color.color_000000;
        if (this.mNoteInfo != null) {
            Logger.d("if is light mode,reset pencolor to black");
            this.mNoteInfo.setPenColor(this.penColorId);
        }
    }

    private void updateHeightLightPen(Drawable drawable, RadioButton radioButton, Drawable drawable2, int i) {
        RadioButton radioButton2;
        View view = this.penInflater;
        if (view == null || (radioButton2 = (RadioButton) view.findViewById(i)) == null) {
            return;
        }
        radioButton2.setBackground(getThemeContext().getResources().getDrawable(R.drawable.radio_pen_ischeck));
        radioButton2.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    private void updatePen(Drawable drawable, RadioButton radioButton, int i, int i2) {
        RadioButton radioButton2;
        Drawable drawable2 = getThemeContext().getResources().getDrawable(i);
        View view = this.penInflater;
        if (view == null || (radioButton2 = (RadioButton) view.findViewById(i2)) == null) {
            return;
        }
        radioButton2.setBackground(getThemeContext().getResources().getDrawable(R.drawable.radio_pen_ischeck));
        radioButton2.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    private void updateAutoShapeResources(Drawable drawable, RadioButton radioButton, int i, int i2) {
        RadioButton radioButton2;
        Drawable drawable2 = getThemeContext().getResources().getDrawable(i);
        View view = this.autoShapeInflater;
        if (view == null || (radioButton2 = (RadioButton) view.findViewById(i2)) == null) {
            return;
        }
        radioButton2.setBackground(getThemeContext().getResources().getDrawable(R.drawable.radio_pen_ischeck));
        radioButton2.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    private void setEraserCheckedChangeListener() {
        this.rgRubberSize.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda10
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                this.f$0.m197lambda$setEraserCheckedChangeListener$40$comzuinotesmainhomePreviewFragment(radioGroup, i);
            }
        });
        this.rgRubberType.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda12
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                this.f$0.m198lambda$setEraserCheckedChangeListener$41$comzuinotesmainhomePreviewFragment(radioGroup, i);
            }
        });
        CheckBox checkBox = this.rubberTypeAll;
        if (checkBox != null) {
            checkBox.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda89
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m199lambda$setEraserCheckedChangeListener$42$comzuinotesmainhomePreviewFragment(view);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$setEraserCheckedChangeListener$40$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m197lambda$setEraserCheckedChangeListener$40$comzuinotesmainhomePreviewFragment(RadioGroup radioGroup, int i) {
        if (i == -1) {
            return;
        }
        this.mRubberSize = i;
        this.engineImplProxy.setEraserSize(this.mCustomView, i);
    }

    /* JADX INFO: renamed from: lambda$setEraserCheckedChangeListener$41$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m198lambda$setEraserCheckedChangeListener$41$comzuinotesmainhomePreviewFragment(RadioGroup radioGroup, int i) {
        if (i == R.id.rubber_type_point) {
            setRadioBtnEnable(this.rgRubberSize, true);
            this.rgRubberSize.setAlpha(1.0f);
            this.mRubberType = R.id.rubber_type_point;
            this.engineImplProxy.setEraserSize(this.mCustomView, this.mRubberSize);
            this.rgRubberSize.check(this.mRubberSize);
            FloatingViewUtils.getInstance().setRubberBackground(getThemeContext().getDrawable(R.drawable.rubber_pen_ischeck1));
        } else if (i == R.id.rubber_type_line) {
            this.mRubberType = R.id.rubber_type_line;
            FloatingViewUtils.getInstance().setRubberBackground(getThemeContext().getDrawable(R.drawable.rubber_pen_ischeck2));
            setRadioBtnEnable(this.rgRubberSize, false);
            this.rgRubberSize.setAlpha(0.2f);
            this.engineImplProxy.setEraserLineMode(this.mCustomView, this.mRubberSize);
        }
        Note note = this.mNoteInfo;
        if (note != null) {
            note.setRubberType(this.mRubberType);
        }
    }

    /* JADX INFO: renamed from: lambda$setEraserCheckedChangeListener$42$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m199lambda$setEraserCheckedChangeListener$42$comzuinotesmainhomePreviewFragment(View view) {
        showDeleteSure();
    }

    private void setRadioBtnEnable(RadioGroup radioGroup, boolean z) {
        if (radioGroup == null) {
            return;
        }
        for (int i = 0; i < radioGroup.getChildCount(); i++) {
            RadioButton radioButton = (RadioButton) radioGroup.getChildAt(i);
            if (radioButton != null && radioButton.isEnabled() != z) {
                radioButton.setEnabled(z);
            }
        }
        if (z) {
            return;
        }
        radioGroup.clearCheck();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setRubberSize(int i, HashMap<String, String> map) {
        if (i == R.id.rubber_size_small) {
            map.put("range", "1");
            return;
        }
        if (i == R.id.rubber_size_middle) {
            map.put("range", "2");
        } else if (i == R.id.rubber_size_large) {
            map.put("range", "3");
        } else if (i == R.id.rubber_size_extralarge) {
            map.put("range", "4");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateColorAdapteSelect(int i) {
        int i2 = this.currentSelectColorDisk;
        if (i2 != i && i != -1) {
            this.lastTimeColorDisk = i2;
            this.currentSelectColorDisk = i;
        }
        this.gridview.setCurrentPosition(this.currentSelectColorDisk);
        this.mColorAdapter.freshSelectColor(this.currentSelectColorDisk);
        this.mColorAdapter.setmLastSelectColor(this.lastTimeColorDisk);
    }

    private void updateCurrentGraffitiTools() {
        Note note = this.mNoteInfo;
        if (note == null) {
            Logger.w("Note is null, return");
            return;
        }
        if (note.getPenColor() == 0) {
            Logger.w("getPenColor is 0, return");
            return;
        }
        EngineImplProxy engineImplProxy = this.engineImplProxy;
        if (engineImplProxy == null) {
            Logger.w("engineImplProxy is null, return");
            return;
        }
        Switch r1 = this.switchWidget;
        if (r1 != null) {
            engineImplProxy.onFingerScribbles(this.mCustomView, r1.isChecked());
        }
        int toolsCurrentChecked = FloatingViewUtils.getInstance().getToolsCurrentChecked();
        Logger.d("updateCurrentGraffitiTools currentIndex = " + toolsCurrentChecked);
        if (toolsCurrentChecked == 0) {
            if (this.mNoteInfo.getPenType() == 0) {
                this.engineImplProxy.setPenType(false, this.mCustomView, DoodlePaint.InputType.PEN);
                setPenStyle(getResources().getString(this.mNoteInfo.getPenColor()), this.mNoteInfo.getPenSize());
                return;
            } else {
                this.engineImplProxy.setPenType(false, this.mCustomView, DoodlePaint.InputType.HIGHLIGHTER);
                setHighLighterPenStyle(getResources().getString(this.mNoteInfo.getWaterPenColor()), this.mNoteInfo.getWaterPenSize());
                return;
            }
        }
        if (toolsCurrentChecked == 1) {
            if (this.mNoteInfo.getRubberType() == R.id.rubber_type_point) {
                FloatingViewUtils.getInstance().setRubberBackground(getThemeContext().getDrawable(R.drawable.rubber_pen_ischeck1));
            } else {
                FloatingViewUtils.getInstance().setRubberBackground(getThemeContext().getDrawable(R.drawable.rubber_pen_ischeck2));
            }
            this.engineImplProxy.setPenType(false, this.mCustomView, DoodlePaint.InputType.ERASER);
            return;
        }
        if (toolsCurrentChecked == 2) {
            this.engineImplProxy.setPenType(false, this.mCustomView, DoodlePaint.InputType.LASSO);
        } else {
            if (toolsCurrentChecked != 3) {
                return;
            }
            setPenStyle(getResources().getString(this.mNoteInfo.getAutoShapeColor()), this.mNoteInfo.getAutoShapePenSize());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPenSelect() {
        this.mFloatBarMenuFlag = 1;
        FloatingViewUtils.getInstance().setPenSelect(this.newSetPen);
        this.mAutoShape = false;
        int i = this.mPenType;
        if (i == 0) {
            FloatingViewUtils.getInstance().selectToolbar(R.id.toolbar_pen);
            updatePenSizeCheck(0);
            Logger.d("www---> penColorId" + this.penColorId + "; R.color.color_black_float: " + R.color.color_000000);
            if (this.penColorId != 0) {
                setFloatBarDarkModeOrBrightMode();
            }
            updateToolBarColor(this.penColorId);
            String string = getResources().getString(this.penColorId);
            this.mPenColor = string;
            if (this.engineImplProxy != null) {
                setPenStyle(string, this.mPenSize);
            }
            FloatingViewUtils.getInstance().setPenBackground(getThemeContext().getResources().getDrawable(R.drawable.pen_ischeck_toolbar));
            EngineImplProxy engineImplProxy = this.engineImplProxy;
            if (engineImplProxy != null) {
                engineImplProxy.setPenType(false, this.mCustomView, DoodlePaint.InputType.PEN);
                this.engineImplProxy.oneStrokeForming(this.mCustomView, false);
                return;
            }
            return;
        }
        if (i != 1) {
            return;
        }
        FloatingViewUtils.getInstance().selectToolbar(R.id.toolbar_pen);
        if (this.mWaterPenColorId != 0) {
            if (TextUtils.equals(getResources().getString(R.color.color_000000), getResources().getString(this.mWaterPenColorId))) {
                this.waterPenColorId = R.color.pen_color_black_eight;
            } else if (TextUtils.equals(getResources().getString(R.color.pen_color_black_eight), getResources().getString(this.mWaterPenColorId))) {
                this.waterPenColorId = R.color.color_000000;
            }
        }
        updateToolBarColor(this.waterPenColorId);
        updatePenSizeCheck(1);
        FloatingViewUtils.getInstance().setPenBackground(getThemeContext().getResources().getDrawable(R.drawable.marker_pen_ischeck_toolbar));
        String string2 = getResources().getString(this.waterPenColorId);
        this.mWaterPenColor = string2;
        setHighLighterPenStyle(string2, this.mWaterPenSize);
        EngineImplProxy engineImplProxy2 = this.engineImplProxy;
        if (engineImplProxy2 != null) {
            engineImplProxy2.setPenType(false, this.mCustomView, DoodlePaint.InputType.HIGHLIGHTER);
            this.engineImplProxy.oneStrokeForming(this.mCustomView, false);
        }
    }

    private void setFloatBarDarkModeOrBrightMode() {
        if (ModeNightUtils.isModeNight() || isEditActivityAndDarkMode()) {
            if (TextUtils.equals(getThemeContext().getResources().getString(R.color.color_000000), getResources().getString(this.penColorId)) && colorChangeFloatOrPadSwitch) {
                this.penColorId = R.color.pen_color_black_eight;
                this.mNoteInfo.setPenColor(R.color.pen_color_black_eight);
            }
            if (TextUtils.equals(getThemeContext().getResources().getString(R.color.color_000000), getResources().getString(this.autoShapeColorId)) && colorChangeFloatOrPadSwitch) {
                this.autoShapeColorId = R.color.pen_color_black_eight;
                this.mNoteInfo.setAutoShapeColor(R.color.pen_color_black_eight);
            }
            if (TextUtils.equals(getThemeContext().getResources().getString(R.color.color_000000), getResources().getString(this.waterPenColorId)) && colorChangeFloatOrPadSwitch) {
                this.waterPenColorId = R.color.pen_color_black_eight;
                this.mNoteInfo.setAutoShapeColor(R.color.pen_color_black_eight);
            }
            colorChangeFloatOrPadSwitch = false;
            return;
        }
        if (TextUtils.equals(getThemeContext().getResources().getString(R.color.pen_color_black_eight), getResources().getString(this.penColorId)) && !colorChangeFloatOrPadSwitch) {
            this.penColorId = R.color.color_000000;
            this.mNoteInfo.setPenColor(R.color.color_000000);
        }
        if (TextUtils.equals(getThemeContext().getResources().getString(R.color.pen_color_black_eight), getResources().getString(this.autoShapeColorId)) && !colorChangeFloatOrPadSwitch) {
            this.autoShapeColorId = R.color.color_000000;
            this.mNoteInfo.setAutoShapeColor(R.color.color_000000);
        }
        if (TextUtils.equals(getThemeContext().getResources().getString(R.color.pen_color_black_eight), getResources().getString(this.waterPenColorId)) && !colorChangeFloatOrPadSwitch) {
            this.waterPenColorId = R.color.color_000000;
            this.mNoteInfo.setAutoShapeColor(R.color.color_000000);
        }
        colorChangeFloatOrPadSwitch = true;
    }

    private void showDeleteSure() {
        this.mPopupViewUtils.showDeleteSure(requireContext(), new Function0() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda80
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.m205lambda$showDeleteSure$43$comzuinotesmainhomePreviewFragment();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$showDeleteSure$43$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ Unit m205lambda$showDeleteSure$43$comzuinotesmainhomePreviewFragment() {
        clearCanvas();
        NoteGraffitiHelper.getInstance().saveOldEmptyGraffitiSpan(((FragmentPreviewBinding) this.binding).editContent, this.mCustomView, this.engineImplProxy, true, true);
        updateRubberTypeAllStatus();
        return Unit.INSTANCE;
    }

    private void clearCanvas() {
        this.engineImplProxy.clear(this.mCustomView);
        this.mPopupViewUtils.dismissPop();
        this.newSetPen = false;
        FloatingViewUtils.getInstance().setRubberCheck(false);
        setPenSelect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showColor() {
        if (FloatingViewUtils.getInstance().getViewGravity() == 48 || FloatingViewUtils.getInstance().getViewGravity() == 80) {
            this.mPopupViewUtils.showColor(this.colorInflater, this.x + 10, this.y);
        } else {
            this.mPopupViewUtils.showColor(this.colorInflater, this.x, this.y);
        }
        Iterator<Integer> it = this.penColorMap.keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            getResources().getString(this.penColorMap.get(Integer.valueOf(iIntValue)).intValue());
            if (this.mAutoShape && this.autoShapeColorId == this.penColorMap.get(Integer.valueOf(iIntValue)).intValue()) {
                this.autoShapeCheckId = iIntValue;
                this.autoShapeColorId = this.penColorMap.get(Integer.valueOf(iIntValue)).intValue();
                this.mAutoShapeColor = getResources().getString(this.autoShapeColorId);
            } else if (!this.mAutoShape && this.mPenType == 0 && this.penColorId == this.penColorMap.get(Integer.valueOf(iIntValue)).intValue()) {
                this.penCheckId = iIntValue;
                this.penColorId = this.penColorMap.get(Integer.valueOf(iIntValue)).intValue();
                this.mPenColor = getResources().getString(this.penColorId);
            } else if (this.mPenType == 1 && this.waterPenColorId == this.penColorMap.get(Integer.valueOf(iIntValue)).intValue()) {
                this.waterPenCheckId = iIntValue;
                this.waterPenColorId = this.penColorMap.get(Integer.valueOf(iIntValue)).intValue();
                this.mWaterPenColor = getResources().getString(this.waterPenCheckId);
            }
        }
        this.gridview.setAdapter((ListAdapter) this.mColorAdapter);
        if ((ColorAdpter.getResourcesId(this.mContext, R.array.penColor).contains(Integer.valueOf(this.penColorId)) && this.mPenType == 0 && !this.mAutoShape) || ((ColorAdpter.getResourcesId(this.mContext, R.array.penColor).contains(Integer.valueOf(this.waterPenColorId)) && !this.mAutoShape && this.mPenType == 1) || (ColorAdpter.getResourcesId(this.mContext, R.array.penColor).contains(Integer.valueOf(this.autoShapeColorId)) && this.mAutoShape))) {
            if (this.mAutoShape) {
                updateColorAdapteSelect(ColorAdpter.getResourcesId(this.mContext, R.array.penColor).indexOf(Integer.valueOf(this.autoShapeColorId)));
            } else if (this.mPenType == 0) {
                updateColorAdapteSelect(ColorAdpter.getResourcesId(this.mContext, R.array.penColor).indexOf(Integer.valueOf(this.penColorId)));
            } else {
                updateColorAdapteSelect(ColorAdpter.getResourcesId(this.mContext, R.array.penColor).indexOf(Integer.valueOf(this.waterPenColorId)));
            }
            this.rgPenColor.clearCheck();
        } else {
            this.mColorAdapter.setmLastSelectColor(this.currentSelectColorDisk);
            this.mColorAdapter.freshSelectColor(-1);
            if (this.mAutoShape) {
                this.rgPenColor.check(this.autoShapeCheckId);
            } else if (this.mPenType == 0) {
                this.rgPenColor.check(this.penCheckId);
            } else {
                this.rgPenColor.check(this.waterPenCheckId);
            }
        }
        this.gridview.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.zui.notes.main.home.PreviewFragment.10
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                PreviewFragment.this.mAutoShapeColorId = 0;
                PreviewFragment.this.mPenColorId = 0;
                PreviewFragment.this.mWaterPenColorId = 0;
                PreviewFragment.this.setPenAndAutoShapeColor(i);
                PreviewFragment.this.updateColorAdapteSelect(i);
            }
        });
        this.gridview.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.zui.notes.main.home.PreviewFragment.11
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
                PreviewFragment.this.gridview.setCurrentPosition(i);
                ((ColorAdpter) PreviewFragment.this.gridview.getAdapter()).freshSelectColor(i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPenAndAutoShapeColor(int i) {
        this.rgPenColor.clearCheck();
        updateToolBarColor(((Integer) this.mColorAdapter.getItem(i)).intValue());
        if (this.mAutoShape) {
            int iIntValue = ((Integer) this.mColorAdapter.getItem(i)).intValue();
            this.autoShapeColorId = iIntValue;
            this.mNoteInfo.setAutoShapeColor(iIntValue);
            this.mNoteInfo.setAutoShapePenSize(this.mAutoShapePenSize);
            String string = getResources().getString(((Integer) this.mColorAdapter.getItem(i)).intValue());
            this.mAutoShapeColor = string;
            setPenStyle(string, this.mAutoShapePenSize);
            FloatingViewUtils.getInstance().selectToolbar(R.id.autoshape);
            this.mFloatBarMenuFlag = 4;
            return;
        }
        int i2 = this.mPenType;
        if (i2 == 0) {
            int iIntValue2 = ((Integer) this.mColorAdapter.getItem(i)).intValue();
            this.penColorId = iIntValue2;
            this.mNoteInfo.setPenColor(iIntValue2);
            this.mNoteInfo.setPenSize(this.mPenSize);
            String string2 = getResources().getString(((Integer) this.mColorAdapter.getItem(i)).intValue());
            this.mPenColor = string2;
            setPenStyle(string2, this.mPenSize);
            this.engineImplProxy.setPenType(false, this.mCustomView, DoodlePaint.InputType.PEN);
        } else if (i2 == 1) {
            int iIntValue3 = ((Integer) this.mColorAdapter.getItem(i)).intValue();
            this.waterPenColorId = iIntValue3;
            this.mNoteInfo.setWaterPenColor(iIntValue3);
            this.mNoteInfo.setWaterPenSize(this.mWaterPenSize);
            String string3 = getResources().getString(((Integer) this.mColorAdapter.getItem(i)).intValue());
            this.mWaterPenColor = string3;
            setHighLighterPenStyle(string3, this.mWaterPenSize);
            this.engineImplProxy.setPenType(false, this.mCustomView, DoodlePaint.InputType.HIGHLIGHTER);
        }
        this.mNoteInfo.setPenType(this.mPenType);
        FloatingViewUtils.getInstance().setPenSelected();
        this.mFloatBarMenuFlag = 1;
    }

    private String setPenColor(String str) {
        Logger.d("penColor: " + str);
        if (ModeNightUtils.isModeNight()) {
            if ("#fffefffe".equals(str)) {
                return "#ff000000";
            }
            if ("#ff000000".equals(str)) {
                return "#fffefffe";
            }
        }
        return str;
    }

    private void updateToolBarPop() {
        int viewGravity = FloatingViewUtils.getInstance().getViewGravity();
        if (viewGravity == 3) {
            this.autoShapeInflater = View.inflate(getContext(), R.layout.layout_autoshape_vertical, null);
            this.isVertical = true;
            this.penInflater = View.inflate(getContext(), R.layout.penpop_vertical_end, null);
        } else if (viewGravity == 5) {
            this.autoShapeInflater = View.inflate(getContext(), R.layout.layout_autoshape_vertical, null);
            this.isVertical = true;
            this.penInflater = View.inflate(getContext(), R.layout.penpop_vertical_start, null);
        } else if (viewGravity == 80) {
            this.penInflater = View.inflate(getContext(), R.layout.penpop, null);
            this.autoShapeInflater = View.inflate(getContext(), R.layout.layout_autoshape, null);
            this.isVertical = false;
        } else {
            this.penInflater = View.inflate(getContext(), R.layout.penpop, null);
            this.autoShapeInflater = View.inflate(getContext(), R.layout.layout_autoshape, null);
            this.isVertical = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showEraser() {
        updateToolBarPop();
        updateRubberTypeAllStatus();
        if (FloatingViewUtils.getInstance().getViewGravity() == 48 || FloatingViewUtils.getInstance().getViewGravity() == 80) {
            this.mPopupViewUtils.showEraser(this.eraserInflater, this.x + 10, this.y);
        } else {
            this.mPopupViewUtils.showEraser(this.eraserInflater, this.x, this.y);
        }
    }

    private void updateRubberTypeAllStatus() {
        if (this.engineImplProxy.isEmpty(this.mCustomView, this.currentPartId)) {
            this.rubberTypeAll.setAlpha(0.2f);
            this.rubberTypeAll.setEnabled(false);
            this.rubberTypeAll.setClickable(false);
        } else {
            this.rubberTypeAll.setAlpha(1.0f);
            this.rubberTypeAll.setEnabled(true);
            this.rubberTypeAll.setClickable(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSwitch() {
        updateToolBarPop();
        this.mPopupViewUtils.showSwitch(this.switchInflater, this.x, this.y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAutoShape() {
        updateToolBarPop();
        View view = this.autoShapeInflater;
        if (view != null) {
            safeSetBackground(view, R.id.lll, R.drawable.popup_background);
            updateAutoShapeResources(this.watextrasmall, this.watplaextrasmall, R.drawable.brusha1, R.id.pen_size_extrasmall);
            updateAutoShapeResources(this.watsamll, this.watplasmall, R.drawable.brusha2, R.id.pen_size_small);
            updateAutoShapeResources(this.watmiddle, this.watplamiddle, R.drawable.brusha3, R.id.pen_size_middle);
            updateAutoShapeResources(this.watlarge, this.watplalarge, R.drawable.brusha4, R.id.pen_size_large);
            updateAutoShapeResources(this.watextralarge, this.watplaextralarge, R.drawable.brusha5, R.id.pen_size_extralarge);
            this.mPopupViewUtils.showAutoShape(this.autoShapeInflater, this.x, this.y, this.isVertical);
            RadioGroup radioGroup = (RadioGroup) this.autoShapeInflater.findViewById(R.id.autoshape_size);
            this.rgAutoShapeSize = radioGroup;
            if (radioGroup != null) {
                radioGroup.check(this.mAutoShapePenSize);
            }
        }
        setAutoShapeChangeListener();
    }

    private void setAutoShapeChangeListener() {
        RadioGroup radioGroup = this.rgAutoShapeSize;
        if (radioGroup != null) {
            radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda9
                @Override // android.widget.RadioGroup.OnCheckedChangeListener
                public final void onCheckedChanged(RadioGroup radioGroup2, int i) {
                    this.f$0.m195lambda$setAutoShapeChangeListener$44$comzuinotesmainhomePreviewFragment(radioGroup2, i);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$setAutoShapeChangeListener$44$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m195lambda$setAutoShapeChangeListener$44$comzuinotesmainhomePreviewFragment(RadioGroup radioGroup, int i) {
        this.mAutoShapePenSize = i;
        this.mNoteInfo.setAutoShapePenSize(i);
        setPenStyle(this.mAutoShapeColor, this.mAutoShapePenSize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showPenWin() {
        updateToolBarPop();
        View view = this.penInflater;
        if (view != null) {
            this.rgPenImg = (RadioGroup) view.findViewById(R.id.rg_pen_img);
            this.rgPenSize = (RadioGroup) this.penInflater.findViewById(R.id.rg_pen_size);
            safeSetBackground(this.penInflater, R.id.lll, R.drawable.popup_background);
            safeSetBackground(this.penInflater, R.id.view_clear, R.color.clear_line_color);
            if (FloatingViewUtils.getInstance().getViewGravity() == 3) {
                safeSetBackground(this.penInflater, R.id.pen_img_one, R.drawable.pen1_ischeck_left);
                safeSetBackground(this.penInflater, R.id.pen_img_two, R.drawable.pen2_ischeck_left);
            } else if (FloatingViewUtils.getInstance().getViewGravity() == 5) {
                safeSetBackground(this.penInflater, R.id.pen_img_one, R.drawable.pen1_ischeck_right);
                safeSetBackground(this.penInflater, R.id.pen_img_two, R.drawable.pen2_ischeck_right);
            } else {
                safeSetBackground(this.penInflater, R.id.pen_img_one, R.drawable.pen1_ischeck);
                safeSetBackground(this.penInflater, R.id.pen_img_two, R.drawable.pen2_ischeck);
            }
            if (this.rgPenSize != null) {
                setPenCheckedChangeListener();
            }
            Logger.d("nowView showPenWin---> x: " + this.x + "; y : " + this.y);
            this.mPopupViewUtils.showPenWin(this.penInflater, this.x, this.y, this.isVertical);
            if (this.mPenType == 0) {
                RadioGroup radioGroup = this.rgPenSize;
                if (radioGroup != null) {
                    radioGroup.check(this.mPenSize);
                }
                RadioGroup radioGroup2 = this.rgPenImg;
                if (radioGroup2 != null) {
                    radioGroup2.check(R.id.pen_img_one);
                }
                updatePenSizeCheck(0);
                return;
            }
            RadioGroup radioGroup3 = this.rgPenSize;
            if (radioGroup3 != null) {
                radioGroup3.check(this.mWaterPenSize);
            }
            RadioGroup radioGroup4 = this.rgPenImg;
            if (radioGroup4 != null) {
                radioGroup4.check(R.id.pen_img_two);
            }
            updatePenSizeCheck(1);
        }
    }

    private void safeSetBackground(View view, int i, int i2) {
        if (view == null) {
            Logger.e(view + " is null return.");
            return;
        }
        View viewFindViewById = view.findViewById(i);
        if (viewFindViewById != null) {
            viewFindViewById.setBackground(getThemeContext().getResources().getDrawable(i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nowView(View view) {
        int[] iArr = new int[2];
        FragmentActivity activity = getActivity();
        if (activity != null && activity.getWindow() != null && activity.getWindow().getDecorView() != null) {
            activity.getWindow().getDecorView().getLocationOnScreen(iArr);
        }
        view.getLocationOnScreen(this.location);
        int[] iArr2 = this.location;
        this.x = iArr2[0] - iArr[0];
        this.y = iArr2[1] - iArr[1];
        Logger.d("tws nowView---> x: " + this.x + "; y : " + this.y + " ;viewX:" + this.location[0] + " ;viewY:" + this.location[1] + " ;WindowX:" + iArr[0] + " ;WindowY:" + iArr[1]);
    }

    public String getContentId() {
        return getNoteInfo().getImgFolder();
    }

    public static void changeDir(Note note) {
        ContentRepository.getInstance().setEngineDir(MainApplication.getEngine(), ImageUtils.getRootPathOfNote(note.getImgFolder()));
        ContentRepository.getInstance().createPart(ContentRepository.getInstance().createPackage(note.getImgFolder()));
        Logger.i("changeDir imgFolder-ContentId: " + note.getImgFolder());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showSelectWindow, reason: merged with bridge method [inline-methods] */
    public void m168lambda$initSdkCustomViews$1$comzuinotesmainhomePreviewFragment(final Rect rect, ContentSelection contentSelection, List<MenuAction> list) {
        Logger.i("showSelectWindow rect = " + rect + " contentSelection = " + contentSelection + " list = " + list);
        if (rect == null || this.mCustomView == null) {
            Logger.e("rect or CustomView is null");
            dismissSelectPop();
            return;
        }
        if (rect.top > this.mCustomView.getHeight() - this.mCustomView.divisionViewHeight || rect.left > this.mCustomView.getWidth()) {
            Logger.i("pop is beyond bottom boundary!");
            dismissSelectPop();
            return;
        }
        int[] iArr = new int[2];
        this.mCustomView.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        ((FragmentPreviewBinding) this.binding).svEditContent.getLocationInWindow(iArr2);
        int[] iArr3 = new int[2];
        ((FragmentPreviewBinding) this.binding).noteTitle.getLocationInWindow(iArr3);
        Rect rect2 = new Rect();
        if (rect.top < 0) {
            if (rect.top + iArr[1] < iArr3[1]) {
                rect2.top = iArr3[1];
            } else {
                rect2.top = iArr[1] + rect.top;
            }
        } else {
            rect2.top = (rect.top + iArr[1]) - ((int) ApplicationContext.context.getResources().getDimension(R.dimen.select_loop_poup_height));
        }
        rect2.bottom = rect.bottom + iArr[1];
        if (this.selectPopupWindow == null) {
            SelectPopupWindow selectPopupWindow = new SelectPopupWindow(this.mContext);
            this.selectPopupWindow = selectPopupWindow;
            selectPopupWindow.setAnimationStyle(R.style.select_pop_style);
        }
        this.selectPopupWindow.setActionClickListener(new SelectPopupWindow.OnActionClickListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda37
            @Override // com.zui.notes.main.widget.tuya.SelectPopupWindow.OnActionClickListener
            public final void onActionClick(MenuAction menuAction, boolean z) {
                this.f$0.m207lambda$showSelectWindow$45$comzuinotesmainhomePreviewFragment(rect, menuAction, z);
            }
        });
        this.selectPopupWindow.updatePopMenu(list);
        this.selectPopupWindow.getContentView().measure(0, 0);
        int measuredWidth = this.selectPopupWindow.getContentView().getMeasuredWidth();
        int i = ((rect.right + rect.left) / 2) + iArr[0];
        int i2 = measuredWidth / 2;
        if (i < iArr2[0] + i2) {
            rect2.left = iArr2[0];
        } else if (i + i2 > iArr2[0] + ((FragmentPreviewBinding) this.binding).svEditContent.getWidth()) {
            rect2.left = (iArr[0] + this.mCustomView.getWidth()) - i2;
        } else {
            rect2.left = i - i2;
        }
        Logger.i("rectCenter: " + i + "; popWidth: " + measuredWidth + "; contentLeft: " + iArr2[0] + "; sdkCustomViewLeft: " + iArr[0]);
        if (rect2.left < iArr2[0]) {
            rect2.left = iArr2[0];
        }
        this.mPreMenuContentSelection = contentSelection;
        if (this.mPreMenuRect != null && this.selectPopupWindow.isShowing() && this.mPreMenuRect.equals(rect2)) {
            Logger.i("selectPopupWindow already show");
        } else {
            dismissSelectPop();
            this.selectPopupWindow.showAtLocation(this.mCustomView, BadgeDrawable.TOP_START, rect2.left, rect2.top);
        }
        this.mPreMenuRect = rect2;
    }

    /* JADX INFO: renamed from: lambda$showSelectWindow$45$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m207lambda$showSelectWindow$45$comzuinotesmainhomePreviewFragment(Rect rect, MenuAction menuAction, boolean z) {
        selectActionClickListener(this.mPreMenuContentSelection, menuAction, rect.left + (rect.width() / 2), rect.top + (rect.height() / 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateUndoRedoState() {
        EngineImplProxy engineImplProxy;
        SdkCustomView sdkCustomView = this.mCustomView;
        if (sdkCustomView == null || (engineImplProxy = this.engineImplProxy) == null) {
            return;
        }
        boolean zCanUndo = engineImplProxy.canUndo(sdkCustomView);
        boolean zCanRedo = this.engineImplProxy.canRedo(this.mCustomView);
        if (this.mCustomView.mUndoCount > 0) {
            FloatingViewUtils.getInstance().setBackEnable(zCanUndo);
        } else {
            FloatingViewUtils.getInstance().setBackEnable(false);
        }
        if (this.mCustomView.mRedoCount > 0) {
            FloatingViewUtils.getInstance().setNextEnable(zCanRedo);
        } else {
            FloatingViewUtils.getInstance().setNextEnable(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showData(Triple<Note, Spannable, NoteMode> triple) {
        Logger.d("showData....");
        if (this.engineImplProxy == null) {
            Logger.w("showData, engineImplProxy is null, so init.");
            this.engineImplProxy = this.mNoteGraffitiHelper.getEngine();
        }
        Note first = triple.getFirst();
        if (first != null) {
            Logger.d("showData, id: " + first.getId());
            setNoteInfo(first);
            first = getNoteInfo();
            this.mNoteGraffitiHelper.updateNoteInfo(first);
            this.engineImplProxy.releaseOpenedPartList();
            this.engineImplProxy.createPackage(first);
            this.engineImplProxy.deleteViews(null);
            this.engineImplProxy.addViews(this.mCustomViews);
            getEditText().releaseExportMap();
        }
        boolean z = false;
        if (first != null && first.getData().length() > 0) {
            this.isChange = false;
            setNoteTitleTime();
            this.before_title_change = first.getTitle();
            try {
                JSONArray jSONArray = new JSONArray(this.mNoteInfo.getData());
                for (int i = 0; i < jSONArray.length(); i++) {
                    Object obj = jSONArray.get(i);
                    if (obj instanceof JSONObject) {
                        this.before_text_change = ((JSONObject) obj).getString("text");
                    }
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        if (this.mNoteModeManager.getMode() == NoteMode.ADD && this.mNoteModeManager.getStylusPenType()) {
            z = true;
        }
        showSpannable(triple.getSecond(), triple.getThird());
        if (((FragmentPreviewBinding) this.binding).editContent.length() == 0 && z) {
            this.mNoteModeManager.setMode(NoteMode.PEN);
        } else {
            this.mNoteModeManager.getStylusPenType();
        }
        fetchNoteFromShare();
        linkNoteData();
    }

    public void updateTime() {
        String yearMonthDayHourMinuteIn12Hour;
        if (this.mNoteInfo == null) {
            Logger.w("updateTime current NoteInfo is null !");
            return;
        }
        if (Utils.isSystem24Hour()) {
            yearMonthDayHourMinuteIn12Hour = Utils.getYearMonthDayHourMinute(this.mNoteInfo.getModifiedTime());
        } else {
            yearMonthDayHourMinuteIn12Hour = Utils.getYearMonthDayHourMinuteIn12Hour(this.mNoteInfo.getModifiedTime());
        }
        if (Utils.isChinese()) {
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleShowDate.setText(yearMonthDayHourMinuteIn12Hour.substring(0, yearMonthDayHourMinuteIn12Hour.indexOf(" ")).trim());
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleShowTime.setText(yearMonthDayHourMinuteIn12Hour.substring(yearMonthDayHourMinuteIn12Hour.indexOf(" ")).trim());
        } else {
            int iLastIndexOf = yearMonthDayHourMinuteIn12Hour.lastIndexOf(",");
            if (iLastIndexOf != -1) {
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleShowDate.setText(yearMonthDayHourMinuteIn12Hour.substring(0, iLastIndexOf).trim());
            }
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleShowTime.setText(yearMonthDayHourMinuteIn12Hour.substring(iLastIndexOf + 1).trim());
        }
    }

    private void setNoteTitleTime() {
        String yearMonthDayHourMinuteIn12Hour;
        View view;
        if (Utils.isSystem24Hour()) {
            yearMonthDayHourMinuteIn12Hour = Utils.getYearMonthDayHourMinute(this.mNoteInfo.getModifiedTime());
        } else {
            yearMonthDayHourMinuteIn12Hour = Utils.getYearMonthDayHourMinuteIn12Hour(this.mNoteInfo.getModifiedTime());
        }
        this.isClickedFinish = true;
        if (this.mNoteModeManager.getMode() == NoteMode.SHOW) {
            view = ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.rlTitleShowDateLayout;
        } else {
            view = ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleEditName;
        }
        this.titileDisplayView = view;
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.rlTitleShowDateLayout.setVisibility(this.mNoteModeManager.getMode() == NoteMode.SHOW ? 4 : 8);
        if (this.mNoteModeManager.getMode() == NoteMode.SHOW) {
            updateTitileVisibility();
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleEditName.setVisibility(4);
        }
        if (Utils.isChinese()) {
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleShowDate.setText(yearMonthDayHourMinuteIn12Hour.substring(0, yearMonthDayHourMinuteIn12Hour.indexOf(" ")).trim());
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleShowTime.setText(yearMonthDayHourMinuteIn12Hour.substring(yearMonthDayHourMinuteIn12Hour.indexOf(" ")).trim());
        } else {
            int iLastIndexOf = yearMonthDayHourMinuteIn12Hour.lastIndexOf(",");
            if (iLastIndexOf != -1) {
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleShowDate.setText(yearMonthDayHourMinuteIn12Hour.substring(0, iLastIndexOf).trim());
            }
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleShowTime.setText(yearMonthDayHourMinuteIn12Hour.substring(iLastIndexOf + 1).trim());
        }
    }

    public void linkNoteData() {
        final NotesEditText notesEditText = ((FragmentPreviewBinding) this.binding).editContent;
        if (notesEditText != null) {
            notesEditText.post(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda68
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m173lambda$linkNoteData$46$comzuinotesmainhomePreviewFragment(notesEditText);
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$linkNoteData$46$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m173lambda$linkNoteData$46$comzuinotesmainhomePreviewFragment(NotesEditText notesEditText) {
        if (TextUtils.isEmpty(notesEditText.getText().toString()) || this.mNoteInfo == null) {
            return;
        }
        this.mLinkManager.analyze(notesEditText.getText().toString(), this.mNoteInfo.getModifiedTime(), this.mHandler.obtainMessage());
    }

    public void showEmpty(boolean z) {
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.getRoot().setVisibility(z ? 8 : 0);
        ((FragmentPreviewBinding) this.binding).noteTitle.setVisibility(z ? 8 : 0);
        ((FragmentPreviewBinding) this.binding).scrollView.setVisibility(z ? 8 : 0);
        if (z && com.zui.notes.main.utils.DeviceUtils.isOrientationLand(getActivity())) {
            ((FragmentPreviewBinding) this.binding).emptyPreview.setVisibility(0);
        } else {
            ((FragmentPreviewBinding) this.binding).emptyPreview.setVisibility(8);
        }
        ((FragmentPreviewBinding) this.binding).emptyPreview.setText(R.string.show_empty_preview_row);
        if (z) {
            ((FragmentPreviewBinding) this.binding).aiNoteCover.setClickable(false);
            ((FragmentPreviewBinding) this.binding).aiNoteCover.setVisibility(8);
            FloatingViewUtils.getInstance().hideFloatWindow();
            dismissPop();
            this.mNoteInfo = null;
            this.mNoteModeManager.setMode(NoteMode.SHOW);
            this.mainViewModel.forceUpdateIsPortraitListState(true);
        }
    }

    public void isEditActivity(boolean z) {
        this.isEditActivity = z;
        ((FragmentPreviewBinding) this.binding).editActivityBottomRecordVoice.isEditActivity(z);
    }

    public void setRefreshNoteWhenSelect(boolean z) {
        this.isRefreshNoteWhenSelect = z;
    }

    public void setDataId(final Note note, boolean z, NoteMode noteMode) {
        NoteGraffitiHelper noteGraffitiHelper = this.mNoteGraffitiHelper;
        if (noteGraffitiHelper != null) {
            noteGraffitiHelper.updateInfo(((FragmentPreviewBinding) this.binding).scrollView, ((FragmentPreviewBinding) this.binding).editContent, this.engineImplProxy, this.mGraffitiViewUtilMap);
        }
        if (noteMode == null) {
            noteMode = NoteMode.SHOW;
        }
        if (!checkNoteNoteNull(note)) {
            Logger.e("note is null");
            return;
        }
        this.isAiNoteType = note.isAiNoteType();
        Logger.d("setDataId mId: " + this.mId + "; uuid: " + note.getUuid() + "; isAiNoteType: " + this.isAiNoteType + "; isRefreshNoteWhenSelect: " + this.isRefreshNoteWhenSelect);
        ((FragmentPreviewBinding) this.binding).noteTitle.setVisibility(this.isAiNoteType ? 8 : 0);
        if (!TextUtils.isEmpty(this.mId) && this.mId.equals(note.getUuid()) && !this.isAiNoteType) {
            if (this.isRefreshNoteWhenSelect) {
                this.isRefreshNoteWhenSelect = false;
                updatePenStateToNote(note);
            } else {
                if (this.mNoteModeManager.getMode() == NoteMode.SHOW) {
                    FloatingViewUtils.getInstance().hideFloatWindow();
                    return;
                }
                return;
            }
        } else {
            if (this.isRefreshNoteWhenSelect) {
                this.isRefreshNoteWhenSelect = false;
            }
            setDefaultPenStateToNote(note);
        }
        this.mAutoShape = false;
        if (Settings.Secure.getInt(this.mContext.getContentResolver(), "note_edit_content", 0) == 1) {
            SettingsUtils.setNoteEditContent("note_edit_content", 0);
        }
        this.mCommandExecutor.reset();
        this.mNoteModeManager.setCanChangeMode(true);
        if (z) {
            this.mNoteModeManager.setMode(NoteMode.ADD);
        } else if (!DragBlockHelper.isDragEnd()) {
            NoteModeManager noteModeManager = this.mNoteModeManager;
            noteModeManager.setMode(noteModeManager.getMode());
        } else if (!TextUtils.equals(this.mId, note.getUuid()) && noteMode == NoteMode.SHOW) {
            this.mNoteModeManager.setMode(noteMode);
        }
        if (TextUtils.isEmpty(this.mId) || !this.mId.equals(note.getUuid())) {
            Logger.d("open new note, scroll to top...");
            ((FragmentPreviewBinding) this.binding).scrollView.scrollTo(0, 0);
            this.mId = note.getUuid();
        }
        if (this.mCustomView.getVisibility() == 0) {
            Logger.d("sdkView is Visible....");
            this.mCustomView.setVisibility(8);
        }
        NoteGraffitiHelper noteGraffitiHelper2 = this.mNoteGraffitiHelper;
        if (noteGraffitiHelper2 != null) {
            noteGraffitiHelper2.resetGraffitiWhenNoteChange();
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) ((FragmentPreviewBinding) this.binding).editContent.getLayoutParams();
        if (this.isAiNoteType) {
            this.mNoteModeManager.setMode(NoteMode.SHOW);
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.ivTitleShowShare.setVisibility(note.getAiNoteStatus() != AINotesHelper.AI_NOTES_IS_RECORDING ? 0 : 8);
            ((FragmentPreviewBinding) this.binding).aiNoteCover.setVisibility(0);
            ((FragmentPreviewBinding) this.binding).aiNoteCover.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.f$0.m196lambda$setDataId$47$comzuinotesmainhomePreviewFragment(note, view);
                }
            });
            this.previewViewModel.convertAiNoteData(note, noteMode);
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.fullScreen.setVisibility(4);
            layoutParams.setMargins(0, this.mContext.getResources().getDimensionPixelOffset(R.dimen.dp_200), 0, 0);
        } else {
            ((FragmentPreviewBinding) this.binding).editContent.setHint(R.string.note_body_edit_hint);
            this.isDataPrepared = false;
            ((FragmentPreviewBinding) this.binding).editContent.setVisibility(4);
            ((FragmentPreviewBinding) this.binding).aiNoteCover.setVisibility(8);
            layoutParams.setMargins(0, 0, 0, 0);
            showData(this.previewViewModel.convertNoteData(note, ImageUtils.getImageWidthLandPreview(getActivity()), noteMode, ((FragmentPreviewBinding) this.binding).editContent.getWidth()));
        }
        ((FragmentPreviewBinding) this.binding).editContent.setLayoutParams(layoutParams);
        DragChangeFragmentState.changeNoteWithDrag();
    }

    /* JADX INFO: renamed from: lambda$setDataId$47$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m196lambda$setDataId$47$comzuinotesmainhomePreviewFragment(Note note, View view) {
        AINotesHelper.startAINotesWithID(getContext(), note.getUuid());
    }

    private boolean checkNoteNoteNull(Note note) {
        return (note == null || TextUtils.isEmpty(note.getUuid())) ? false : true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        Logger.d("onSaveInstanceState");
        super.onSaveInstanceState(bundle);
        bundle.putInt("penColorId", this.penColorId);
        bundle.putInt("waterPenColorId", this.waterPenColorId);
        bundle.putInt("autoShapeColorId", this.autoShapeColorId);
        bundle.putInt(KEY_NOTE_MODE, this.mNoteModeManager.getMode().getValue());
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        super.onViewStateRestored(bundle);
        Logger.d("onViewStateRestored");
        if (bundle != null) {
            this.mPenColorId = bundle.getInt("penColorId");
            this.mWaterPenColorId = bundle.getInt("waterPenColorId");
            this.mAutoShapeColorId = bundle.getInt("autoShapeColorId");
            this.mSaveNoteMode = bundle.getInt(KEY_NOTE_MODE, -1);
            this.mFirstRestore = true;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        Note note;
        super.onResume();
        this.mNoteGraffitiHelper.updateInfo(((FragmentPreviewBinding) this.binding).scrollView, ((FragmentPreviewBinding) this.binding).editContent, this.engineImplProxy, this.mGraffitiViewUtilMap);
        DoodleUEAnalyze.getInstance().addListener(this.mDoodleUEListener);
        updateGraffitiState();
        setEditTitleMargin();
        registerGotoRecentsReceiver();
        initEditBottom();
        if (ScreenUtils.isPad(this.mContext)) {
            hideEditBottomBarFloat();
        }
        DoublePointClickHelper.getInstance().setDoublePointClickListener(this);
        Logger.d("isCreatFloatWindow: " + FloatingViewUtils.getInstance().isCreatFloatWindow());
        if (FloatingViewUtils.getInstance().isCreatFloatWindow()) {
            if (Utils.isWritingEnable(this.mContext)) {
                FloatingViewUtils.getInstance().setWritingEnable(true);
            } else {
                FloatingViewUtils.getInstance().setWritingChecked(false);
                FloatingViewUtils.getInstance().setWritingEnable(false);
            }
        }
        if (this.isAiNoteType && (note = this.mNoteInfo) != null) {
            dealAiVoiceImage(note.getAiNotesVoicePicture());
        }
        if (this.mCustomView.getVisibility() == 8) {
            dismissSelectPop();
        }
        updateTitileVisibility();
        NoteModeManager noteModeManager = this.mNoteModeManager;
        if (noteModeManager != null && noteModeManager.getMode() == NoteMode.SHOW) {
            ((FragmentPreviewBinding) this.binding).editContent.clearFocus();
        }
        this.mCustomView.post(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda45
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m183lambda$onResume$48$comzuinotesmainhomePreviewFragment();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onResume$48$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m183lambda$onResume$48$comzuinotesmainhomePreviewFragment() {
        if (getActivity() == null || getActivity().isInMultiWindowMode()) {
            return;
        }
        this.mCustomView.enableHardwareType(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        PicLongClickPop picLongClickPop = this.mPicLongClickPop;
        if (picLongClickPop != null && picLongClickPop.isShowing()) {
            if (this.mPicLongClickPop.mPopupMenu != null) {
                this.mPicLongClickPop.mPopupMenu.dismiss();
            }
            this.mPicLongClickPop.dismiss();
        }
        dismissSelectPop();
        Job job = this.linkSpanJob;
        if (job != null && job.isActive()) {
            this.linkSpanJob.cancel((CancellationException) null);
        }
        Logger.d("onPause---> removeFloatView ");
        if (!((FragmentPreviewBinding) this.binding).editContent.isEnabled()) {
            ((FragmentPreviewBinding) this.binding).editContent.setEnabled(true);
        }
        hideInputMethod();
        unregisterGotoRecentsReceiver();
        this.mCustomView.enableHardwareType(false);
    }

    public void stopVoice() {
        if (((FragmentPreviewBinding) this.binding).editActivityBottomRecordVoice.getIsRecording()) {
            this.voiceViewModel.stopVoice(new Function0() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda82
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return this.f$0.m215lambda$stopVoice$49$comzuinotesmainhomePreviewFragment();
                }
            });
            saveData();
        }
        this.isVoicing = false;
        DeviceUtils.setIsVoicing(false);
    }

    /* JADX INFO: renamed from: lambda$stopVoice$49$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ VoiceClickListener m215lambda$stopVoice$49$comzuinotesmainhomePreviewFragment() {
        return this.mVoiceClickListener;
    }

    public void setCallFinish(boolean z) {
        this.callFinish = z;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        Logger.d("onDestroyView......");
        super.onDestroyView();
        if (this.callFinish) {
            this.callFinish = false;
            Logger.i("noteRelease already called...");
        } else {
            noteRelease();
        }
    }

    public void noteRelease() {
        Logger.i("noteRelease......");
        DoublePointClickHelper.getInstance().setDoublePointClickListener(null);
        EngineImplProxy engineImplProxy = this.engineImplProxy;
        if (engineImplProxy != null) {
            engineImplProxy.releaseOpenedPartList();
            this.engineImplProxy = null;
        }
        this.mGraffitiViewUtilMap.clear();
        this.mLinkManager.stopLoad();
        Job job = this.linkSpanJob;
        if (job != null && job.isActive()) {
            this.linkSpanJob.cancel((CancellationException) null);
        }
        unregisterShutDownReceiver();
        unRegisterPenClickReceiver();
        hideInputMethod();
        FloatingViewUtils.getInstance().unInit();
        dismissPop();
        KeyboardChangeListener keyboardChangeListener = this.keyboardChangeListener;
        if (keyboardChangeListener != null) {
            keyboardChangeListener.destroy();
        }
        if (this.mAccessibilityContentObserver != null) {
            this.mContext.getContentResolver().unregisterContentObserver(this.mAccessibilityContentObserver);
        }
        this.mNoteGraffitiHelper.releaseInfo();
    }

    public void setIntentFromShare(Intent intent) {
        this.intent = intent;
    }

    public void fetchNoteFromShare() {
        String data;
        Intent intent = this.intent;
        if (intent == null) {
            return;
        }
        String type = intent.getType();
        Logger.d("parse type " + type);
        if (type == null) {
            return;
        }
        final Share2NoteParser share2NoteParser = new Share2NoteParser(getActivity(), this.intent);
        this.shareParser = share2NoteParser;
        if (type.equals("text/x-vcard")) {
            if (!PermissionLauncher.INSTANCE.isPermissionsGranted(getActivity(), PermissionLauncher.INSTANCE.getPremissionsReadContacts())) {
                this.permissionLauncher.launch(PermissionLauncher.INSTANCE.getPremissionsReadContacts(), new ActivityResultCallback() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda17
                    @Override // androidx.activity.result.ActivityResultCallback
                    public final void onActivityResult(Object obj) {
                        this.f$0.m149lambda$fetchNoteFromShare$50$comzuinotesmainhomePreviewFragment(share2NoteParser, (PermissionLauncher.Result) obj);
                    }
                });
                return;
            } else {
                if (!share2NoteParser.parse() || this.shareParser.getData() == null) {
                    return;
                }
                ((FragmentPreviewBinding) this.binding).editContent.getText().insert(0, this.shareParser.getData());
                this.intent = null;
                return;
            }
        }
        if (!share2NoteParser.parse() || (data = this.shareParser.getData()) == null) {
            return;
        }
        if (this.shareParser.isImage()) {
            ((FragmentPreviewBinding) this.binding).scrollView.setCustomView(null);
            insertImage(Uri.parse(data));
        } else {
            ((FragmentPreviewBinding) this.binding).editContent.getText().insert(0, data);
        }
        this.intent = null;
    }

    /* JADX INFO: renamed from: lambda$fetchNoteFromShare$50$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m149lambda$fetchNoteFromShare$50$comzuinotesmainhomePreviewFragment(Share2NoteParser share2NoteParser, PermissionLauncher.Result result) {
        Logger.d("contacts permission result.isGrantedAll() = " + result.isGrantedAll());
        if (!result.isGrantedAll()) {
            showToastByActivity(R.string.app_permission_denied);
        } else {
            if (!share2NoteParser.parse() || this.shareParser.getData() == null) {
                return;
            }
            ((FragmentPreviewBinding) this.binding).editContent.getText().insert(0, this.shareParser.getData());
            this.intent = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleEnterInput(String str, int i) {
        try {
            this.voiceViewModel.setIgnoreTitleEditorChanged(true);
            ((FragmentPreviewBinding) this.binding).noteTitle.setText(str.substring(0, i));
            if (((FragmentPreviewBinding) this.binding).noteTitle.hasFocus()) {
                String strSubstring = str.substring(i);
                ((FragmentPreviewBinding) this.binding).editContent.getText().insert(0, strSubstring.trim());
                ((FragmentPreviewBinding) this.binding).editContent.setEnabled(true);
                focusEditText(((FragmentPreviewBinding) this.binding).editContent, true);
                ((FragmentPreviewBinding) this.binding).editContent.setSelection(strSubstring.trim().length());
                this.voiceViewModel.setIgnoreTitleEditorChanged(false);
            }
        } catch (Exception e) {
            Logger.e("handleEnterInput error :: " + e);
        }
    }

    private void updateGraffitiState() {
        if (FloatingViewUtils.isEditActivity) {
            Logger.i("editActivity showing.");
            return;
        }
        NoteModeManager noteModeManager = this.mNoteModeManager;
        if (noteModeManager != null && noteModeManager.getMode() == NoteMode.PEN) {
            Utils.save2SharedPreferences(Constants.GRAFFITISTATE, "2");
        } else {
            Utils.save2SharedPreferences(Constants.GRAFFITISTATE, "1");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleBeyondLength(String str, int i, int i2) {
        int i3;
        try {
            StringBuilder sb = new StringBuilder(str);
            int length = 200 - (str.length() - i2);
            int i4 = i2 + i;
            String string = str.subSequence(i, i4).toString();
            if (length <= 0 || !Character.isHighSurrogate(string.charAt(length - 1)) || !Character.isLowSurrogate(string.charAt(length))) {
                i3 = i + length;
                sb.delete(i3, i4);
            } else {
                i3 = (i + length) - 1;
                sb.delete(i3, i4);
            }
            this.voiceViewModel.setIgnoreTitleEditorChanged(true);
            ((FragmentPreviewBinding) this.binding).noteTitle.setText(sb);
            ((FragmentPreviewBinding) this.binding).noteTitle.setSelection(i3);
            this.voiceViewModel.setIgnoreTitleEditorChanged(false);
        } catch (Exception e) {
            Logger.e("handleBeyondLength error :: " + e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        Share2NoteParser share2NoteParser;
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 1 && iArr.length > 0 && iArr[0] == 0 && (share2NoteParser = this.shareParser) != null) {
            share2NoteParser.parse();
            Logger.d("request read contact");
            String data = this.shareParser.getData();
            if (data != null) {
                Logger.d("onRequestPermission " + data);
                if (this.shareParser.isImage()) {
                    insertImage(Uri.parse(data));
                } else {
                    ((FragmentPreviewBinding) this.binding).editContent.getText().insert(0, data);
                }
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ActionDialog dialogByKey;
        if (FastClickUtil.isFastClick()) {
            return;
        }
        this.needHideKeyBoard = true;
        this.mLastClickTime = System.currentTimeMillis();
        int id = view.getId();
        HashMap map = new HashMap();
        if (id == R.id.edit_activity_iv_check) {
            map.put("type", "4");
            Selection selection = new Selection(((FragmentPreviewBinding) this.binding).editContent);
            if (!((FragmentPreviewBinding) this.binding).editContent.checkForVoiceSide(selection.start()) && !((FragmentPreviewBinding) this.binding).editContent.checkForImageSide(selection.start(), selection.end() - selection.start())) {
                NotesEditText notesEditText = ((FragmentPreviewBinding) this.binding).editContent;
                notesEditText.addHistory(notesEditText.clone(notesEditText.getText()), selection.start(), selection.end());
            }
            ((FragmentPreviewBinding) this.binding).editContent.setIllegalText(true);
            ((FragmentPreviewBinding) this.binding).editContent.batchUpdateTodoSpans();
            ((FragmentPreviewBinding) this.binding).editContent.refresh();
            onTextChanged();
            ((FragmentPreviewBinding) this.binding).editContent.setDataChanged(true);
            this.needHideKeyBoard = false;
            if (!this.isEditActivity) {
                saveData();
            }
        } else if (id == R.id.edit_activity_iv_pic) {
            Editable text = ((FragmentPreviewBinding) this.binding).editContent.getText();
            if (!TextUtils.isEmpty(text) && text.length() >= 20000) {
                showToastByActivity(R.string.can_not_add_images);
                addFailType(new HashMap<>(), "type", "2");
            } else {
                map.put("type", "3");
                if (((FragmentPreviewBinding) this.binding).editContent.getImageCount() < 10) {
                    hideInputMethod();
                    ((FragmentPreviewBinding) this.binding).editContent.setSelection();
                    showPicDialog();
                } else {
                    HashMap map2 = new HashMap();
                    map2.put("type", "1");
                    UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO121, map2);
                    Logger.d("notesBigData zno121 insertImgFaail: " + map2);
                    Utils.showNewToast(getContext(), getResources().getString(R.string.too_many_pics_can_not_add));
                }
            }
        } else if (id == R.id.edit_activity_iv_pic_delete) {
            ImageEditHelper.deleteImageSpan(this.mClickedImageSpan, ((FragmentPreviewBinding) this.binding).editContent);
            this.mClickedImageSpan = null;
            updateBottomView(false);
        } else if (id == R.id.edit_activity_iv_pic_save) {
            saveImage(this.mContext, this.mClickedImageSpan);
        } else if (id == R.id.edit_activity_iv_pic_scale) {
            ImageEditHelper.scaleImageSpan(this.mClickedImageSpan, ((FragmentPreviewBinding) this.binding).editContent);
            updateScaleBtn();
        } else if (id == R.id.edit_activity_iv_redo) {
            map.put("type", "2");
            Logger.i("redo button clicked");
            noteRedo();
        } else if (id == R.id.edit_activity_iv_undo) {
            map.put("type", "1");
            Logger.i("undo button clicked");
            noteUndo();
        } else if (id == R.id.edit_activity_iv_voice) {
            if (((FragmentPreviewBinding) this.binding).editContent.length() >= 20000) {
                showToastByActivity(R.string.text_too_long_can_not_add_voice);
                addFailType(new HashMap<>(), "type", "1");
            } else {
                map.put("type", "5");
                addVoiceRecord();
            }
        } else if (id == R.id.iv_title_show_share) {
            if (this.mNoteInfo.isAiNoteType()) {
                this.previewViewModel.shareNote(((FragmentPreviewBinding) this.binding).noteTitle, requireActivity(), ((FragmentPreviewBinding) this.binding).editContent, this.mNoteInfo, this.permissionLauncher, this.mContext);
            } else if (Utils.replaceBlank(((FragmentPreviewBinding) this.binding).editContent.getText().toString().replaceAll("￼", "").trim()).length() >= 20000) {
                showToastByActivity(R.string.can_not_share_more_text);
                addFailType(new HashMap<>(), "type", "4");
            } else {
                HashMap map3 = new HashMap();
                UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO127, map3);
                Logger.d("notesBigData zno127 share: " + map3);
                this.voiceViewModel.stopVoice(new Function0() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda79
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return this.f$0.m177lambda$onClick$51$comzuinotesmainhomePreviewFragment();
                    }
                });
                this.isVoicing = false;
                DeviceUtils.setIsVoicing(false);
                if (this.syncDeleteFromOther) {
                    confirmSaveDeletedNote();
                } else {
                    saveData();
                    this.previewViewModel.shareNote(((FragmentPreviewBinding) this.binding).noteTitle, requireActivity(), ((FragmentPreviewBinding) this.binding).editContent, this.mNoteInfo, this.permissionLauncher, this.mContext);
                }
            }
        } else if (id == R.id.tv_title_edit_finish) {
            ((FragmentPreviewBinding) this.binding).editContent.setSelection(0, 0);
            if (getForegroundActivity().contains("EditActivity")) {
                Logger.i("edit click finish");
                screenLockCreateFinshListener screenlockcreatefinshlistener = this.screenLockCreateFinshListener;
                if (screenlockcreatefinshlistener != null) {
                    screenlockcreatefinshlistener.clickFinsh(true);
                }
            } else {
                Logger.i("main click finish");
                this.isClickedFinish = true;
                mainSaveData();
            }
        } else if (id == R.id.full_screen) {
            if (this.dialogKey != null && (dialogByKey = DialogManager.INSTANCE.getInstance().getDialogByKey(this.dialogKey)) != null && dialogByKey.isShowing()) {
                setDialogKey(null);
                return;
            } else if (getForegroundActivity().contains("EditActivity")) {
                screenLockCreateFinshListener screenlockcreatefinshlistener2 = this.screenLockCreateFinshListener;
                if (screenlockcreatefinshlistener2 != null) {
                    screenlockcreatefinshlistener2.clickFinsh(true);
                }
            } else {
                resetFocus();
                this.mainViewModel.updateIsNoteFUllScreen(true ^ this.mainViewModel.isNoteFUllScreen().getValue().booleanValue());
            }
        } else if (id == R.id.back_main) {
            if (!this.isGraffitiContentChanged && this.mNoteModeManager.getMode() == NoteMode.PEN) {
                EmptyGraffitiSpan[] emptyGraffitiSpanArr = (EmptyGraffitiSpan[]) ((FragmentPreviewBinding) this.binding).editContent.getText().getSpans(0, ((FragmentPreviewBinding) this.binding).editContent.getText().length(), EmptyGraffitiSpan.class);
                Logger.v("graffitiSpans size = " + emptyGraffitiSpanArr.length);
                EngineImplProxy engineImplProxy = this.engineImplProxy;
                if (engineImplProxy != null && emptyGraffitiSpanArr.length > 0) {
                    engineImplProxy.setContentChanged(true);
                    getEditText().setDataChanged(true);
                }
            }
            backMainList();
        }
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO119, map);
        Logger.d("notesBigData zno119 editToolbar: " + map);
    }

    /* JADX INFO: renamed from: lambda$onClick$51$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ VoiceClickListener m177lambda$onClick$51$comzuinotesmainhomePreviewFragment() {
        return this.mVoiceClickListener;
    }

    private void showToastByActivity(int i) {
        if (this.isEditActivity) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                KeyguardToast.getInstance().showToastbyWindowManager(activity, i);
                return;
            }
            return;
        }
        Utils.showToast(this.mContext, getResources().getString(i));
    }

    private void resetFocus() {
        if (((FragmentPreviewBinding) this.binding).editContent.hasFocus()) {
            int selectionStart = ((FragmentPreviewBinding) this.binding).editContent.getSelectionStart();
            int selectionEnd = ((FragmentPreviewBinding) this.binding).editContent.getSelectionEnd();
            if (selectionStart < 0 || selectionEnd < 0) {
                return;
            }
            ((FragmentPreviewBinding) this.binding).editContent.clearFocus();
            ((FragmentPreviewBinding) this.binding).editContent.requestFocus();
            ((FragmentPreviewBinding) this.binding).editContent.setSelection(selectionStart);
        }
    }

    public boolean isBackFromNewNote() {
        return ((FragmentPreviewBinding) this.binding).noteTitle.getText().toString().isEmpty() && ((FragmentPreviewBinding) this.binding).editContent.getText().toString().isEmpty() && !this.isClickedFinish && getActivity() != null && (getActivity() instanceof MainActivity) && ((MainActivity) getActivity()).getDataCount() > 0;
    }

    public void backMainList() {
        if (isBackFromNewNote()) {
            this.isBackList = true;
            ((MainActivity) getActivity()).setOriginPos();
        }
        Logger.d("backMainList...");
        this.voiceViewModel.stopVoice(new Function0() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda73
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.m144lambda$backMainList$52$comzuinotesmainhomePreviewFragment();
            }
        });
        this.isVoicing = false;
        DeviceUtils.setIsVoicing(false);
        if (!((FragmentPreviewBinding) this.binding).editContent.isEnabled()) {
            ((FragmentPreviewBinding) this.binding).editContent.setEnabled(true);
        }
        hideEditBottomBarFloat();
        FloatingViewUtils.getInstance().unInit();
        dismissPop();
        if (getForegroundActivity().contains("EditActivity")) {
            if (this.mNoteInfo.getData().equals(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI) || this.mNoteInfo.getData().isEmpty()) {
                Logger.d("saveData -----************--- null");
            } else if (this.syncDeleteFromOther) {
                confirmSaveDeletedNote();
            } else {
                saveData();
            }
            screenLockCreateFinshListener screenlockcreatefinshlistener = this.screenLockCreateFinshListener;
            if (screenlockcreatefinshlistener != null) {
                screenlockcreatefinshlistener.clickFinsh(true);
                return;
            }
            return;
        }
        if (this.syncDeleteFromOther) {
            confirmSaveDeletedNote();
        } else {
            saveData();
        }
        NoteModeManager noteModeManager = this.mNoteModeManager;
        if (noteModeManager != null) {
            noteModeManager.setMode(NoteMode.SHOW);
        }
        this.mainViewModel.updateIsNoteFUllScreen(false);
        this.mainViewModel.forceUpdateIsPortraitListState(true);
    }

    /* JADX INFO: renamed from: lambda$backMainList$52$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ VoiceClickListener m144lambda$backMainList$52$comzuinotesmainhomePreviewFragment() {
        return this.mVoiceClickListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFailType(HashMap<String, String> map, String str, String str2) {
        map.put(str, str2);
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO132, map);
        Logger.d("notesBigData zno132 addMap: " + map);
    }

    public void dispatchTouchEvent(MotionEvent motionEvent) {
        if (((FragmentPreviewBinding) this.binding).editActivityBottomRecordVoice.getVisibility() == 0 && ((FragmentPreviewBinding) this.binding).editActivityBottomRecordVoice.dispatchVoiceEvent(motionEvent)) {
            Logger.i("event in recordVoice.");
        } else {
            DoublePointClickHelper.getInstance().onTouchEvent(motionEvent);
        }
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        Logger.d("dispatchKeyEvent  event: " + keyEvent);
        if (keyEvent.getAction() == 0 && keyEvent.getKeyCode() == 54 && keyEvent.isCtrlPressed() && !keyEvent.isAltPressed()) {
            noteUndo();
            return true;
        }
        if (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 54 || !keyEvent.isCtrlPressed() || !keyEvent.isAltPressed()) {
            return false;
        }
        noteRedo();
        return true;
    }

    private void unDoClickListener() {
        Logger.d("unDoClickListener");
        this.mCommandExecutor.undoLastCommand();
        ((FragmentPreviewBinding) this.binding).editContent.setDataChanged(true);
        ((FragmentPreviewBinding) this.binding).editContent.resetDragColorText();
        onTextChanged();
        this.mNoteGraffitiHelper.refreshOpenedGraffitiViewLocation();
    }

    private void reDoClickListener() {
        Logger.d("reDoClickListener");
        this.mCommandExecutor.redoLastUndoedCommand();
        ((FragmentPreviewBinding) this.binding).editContent.setDataChanged(true);
        onTextChanged();
        this.mNoteGraffitiHelper.openLocalVisibleGraffitiSpan();
        this.mNoteGraffitiHelper.refreshOpenedGraffitiViewLocation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void appendComma(StringBuffer stringBuffer) {
        stringBuffer.append(",");
    }

    public void showNetworkPremissionDialog() {
        MessageDialog.Builder builder;
        if (getActivity() == null) {
            return;
        }
        final ConfigManager configManager = new ConfigManager(getActivity());
        if (ModeNightUtils.isModeNight()) {
            builder = new MessageDialog.Builder(getActivity(), R.style.Theme_Zui_MessageDialog_Dark);
        } else {
            builder = new MessageDialog.Builder(getActivity());
        }
        builder.setMessageDialogType(0).setCancelable(false).setTitle(R.string.permission_group_1_title_2).setMessage(R.string.permission_group_1_text_1).setPositiveButton(R.string.permissionAgree, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda33
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m206lambda$showNetworkPremissionDialog$53$comzuinotesmainhomePreviewFragment(configManager, dialogInterface, i);
            }
        }).setNegativeButton(R.string.permissionDisagree, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda55
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PreviewFragment.lambda$showNetworkPremissionDialog$54(dialogInterface, i);
            }
        });
        this.mNetWorkDialog = builder.show();
        builder.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.zui.notes.main.home.PreviewFragment.12
            @Override // android.content.DialogInterface.OnKeyListener
            public boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getAction() != 4) {
                    return false;
                }
                PreviewFragment.this.mNetWorkDialog.dismiss();
                return false;
            }
        });
    }

    /* JADX INFO: renamed from: lambda$showNetworkPremissionDialog$53$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m206lambda$showNetworkPremissionDialog$53$comzuinotesmainhomePreviewFragment(ConfigManager configManager, DialogInterface dialogInterface, int i) {
        configManager.setCtaDialogShow(2);
        startVoiceRecord();
    }

    public void startVoiceRecord() {
        Logger.d("voiceNote- addMainVoiceRecord... ");
        if (!isConnected(ApplicationContext.context) && !com.zui.notes.main.utils.DeviceUtils.isRegionRow()) {
            showToastByActivity(R.string.sync_error_network_not_available);
            return;
        }
        this.isVoicing = true;
        ((FragmentPreviewBinding) this.binding).editContent.setPadding(0, 0, 0, ResUtils.getDimensionPixelSize(R.dimen.dp_400));
        this.voiceViewModel.addVoice(requireActivity(), new PreviewFragment$$ExternalSyntheticLambda83(this), new Function0() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda81
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.m213lambda$startVoiceRecord$55$comzuinotesmainhomePreviewFragment();
            }
        }, ((FragmentPreviewBinding) this.binding).editContent, new Function1() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda85
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.f$0.m214lambda$startVoiceRecord$56$comzuinotesmainhomePreviewFragment((Note) obj);
            }
        });
        DeviceUtils.setIsVoicing(true);
        ((FragmentPreviewBinding) this.binding).editContent.setEnabled(false);
    }

    /* JADX INFO: renamed from: lambda$startVoiceRecord$55$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ VoiceClickListener m213lambda$startVoiceRecord$55$comzuinotesmainhomePreviewFragment() {
        return this.mVoiceClickListener;
    }

    /* JADX INFO: renamed from: lambda$startVoiceRecord$56$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ Unit m214lambda$startVoiceRecord$56$comzuinotesmainhomePreviewFragment(Note note) {
        this.mNoteInfo = note;
        return Unit.INSTANCE;
    }

    public void addVoiceRecord() {
        Logger.d("voiceNote- addVoiceRecord... ");
        if (getActivity() != null && !PermissionLauncher.INSTANCE.isPermissionsGranted(getActivity(), PermissionLauncher.INSTANCE.getPermissionsRecordAudio())) {
            this.permissionLauncher.launch(PermissionLauncher.INSTANCE.getPermissionsRecordAudio(), new ActivityResultCallback() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda16
                @Override // androidx.activity.result.ActivityResultCallback
                public final void onActivityResult(Object obj) {
                    this.f$0.m143lambda$addVoiceRecord$57$comzuinotesmainhomePreviewFragment((PermissionLauncher.Result) obj);
                }
            });
        } else if (getActivity() != null && !com.zui.notes.main.utils.DeviceUtils.isRegionRow() && ConfigManager.getInstance(getActivity()).getCtaDialogShow() != 2) {
            showNetworkPremissionDialog();
        } else {
            startVoiceRecord();
        }
    }

    /* JADX INFO: renamed from: lambda$addVoiceRecord$57$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m143lambda$addVoiceRecord$57$comzuinotesmainhomePreviewFragment(PermissionLauncher.Result result) {
        if (result.isGrantedAll()) {
            ConfigManager configManager = ConfigManager.getInstance(requireActivity());
            int ctaDialogShow = configManager != null ? configManager.getCtaDialogShow() : -1;
            if (!com.zui.notes.main.utils.DeviceUtils.isRegionRow() && ctaDialogShow != 2) {
                showNetworkPremissionDialog();
                return;
            } else {
                startVoiceRecord();
                return;
            }
        }
        Utils.showNewToast(requireActivity(), getResources().getString(R.string.voice_record_permission_denied));
    }

    private boolean isConnected(Context context) {
        NetworkInfo activeNetworkInfo = getActiveNetworkInfo(context);
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    private NetworkInfo getActiveNetworkInfo(Context context) {
        if (context == null || context.getSystemService("connectivity") == null) {
            return null;
        }
        return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
    }

    private void showPicDialog() {
        final String[] strArr = (com.zui.notes.main.utils.DeviceUtils.isLock(this.mContext) && this.isEditActivity) ? new String[]{getString(R.string.img_take_pictures)} : new String[]{getString(R.string.img_take_pictures), getString(R.string.img_select_pictures)};
        String str = hashCode() + DialogManager.INSTANCE.getDIALOG_TYPE_PICTURE();
        DialogManager.INSTANCE.getInstance().addDialogListener(str, new DialogManager.DialogListener() { // from class: com.zui.notes.main.home.PreviewFragment.13
            @Override // com.zui.notes.main.utils.DialogManager.DialogListener
            public void onPositiveClick() {
            }

            @Override // com.zui.notes.main.utils.DialogManager.DialogListener
            public void onCancelListener() {
                PreviewFragment.focusEditText(((FragmentPreviewBinding) PreviewFragment.this.binding).editContent, true);
            }

            @Override // com.zui.notes.main.utils.DialogManager.DialogListener
            public void onNegativeClick() {
                ((FragmentPreviewBinding) PreviewFragment.this.binding).editContent.requestFocus();
            }

            @Override // com.zui.notes.main.utils.DialogManager.DialogListener
            public void onOptionItemsClick(String[] strArr2, ActionDialog actionDialog, int i) {
                if (Utils.replaceBlank(((FragmentPreviewBinding) PreviewFragment.this.binding).editContent.getText().toString().replaceAll("￼", "").trim()).length() > 20000) {
                    Logger.v("add pic from camera error: 文本过长");
                    Toast.makeText(PreviewFragment.this.mContext, R.string.can_not_add_images, 0).show();
                    PreviewFragment.this.addFailType(new HashMap(), "type", "2");
                    return;
                }
                if (PreviewFragment.this.getString(R.string.img_take_pictures).equals(strArr[i])) {
                    PreviewFragment.this.addImageFromCamera();
                } else if (PreviewFragment.this.getString(R.string.img_select_pictures).equals(strArr[i])) {
                    PreviewFragment.this.addImageFromPic();
                }
                PreviewFragment.this.importPic = true;
                if (ScreenUtils.isPad(PreviewFragment.this.mContext)) {
                    return;
                }
                PreviewFragment.this.mIsPicOrPhoto = true;
            }
        });
        DialogManager.INSTANCE.getInstance().startActionDialogActivity(getString(R.string.cancel), strArr, str, this.mContext);
    }

    public void keyBack() {
        this.voiceViewModel.stopVoice(new Function0() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda76
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.m172lambda$keyBack$58$comzuinotesmainhomePreviewFragment();
            }
        });
        this.isVoicing = false;
        DeviceUtils.setIsVoicing(false);
        if (!((FragmentPreviewBinding) this.binding).editContent.isEnabled()) {
            ((FragmentPreviewBinding) this.binding).editContent.setEnabled(true);
        }
        saveData();
    }

    /* JADX INFO: renamed from: lambda$keyBack$58$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ VoiceClickListener m172lambda$keyBack$58$comzuinotesmainhomePreviewFragment() {
        return this.mVoiceClickListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addImageFromPic() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        if (!Environment.isExternalStorageManager()) {
            Intent intent = new Intent("android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
            intent.setData(Uri.parse("package:" + activity.getPackageName()));
            startActivityForResult(intent, Constants.REQUEST_FILE_PERMISSION_CODE);
            return;
        }
        doPick();
    }

    private void doPick() {
        try {
            if (!com.zui.notes.main.utils.DeviceUtils.isRegionRow() && !Utils.isAppInstalled(ApplicationContext.context, Utils.PACKAGE_ZUI_GALLERY)) {
                Logger.d("gallery not installed start install");
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.putExtra("extraDataType", 6);
                intent.putExtra("extraDataValue", "com,zui.gallery/,main.ui.activity.MainActivity");
                getActivity().startActivity(intent);
                return;
            }
            Intent intent2 = new Intent("android.intent.action.PICK");
            intent2.setDataAndType(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, "image/*");
            if (getActivity() != null) {
                getActivity().startActivityForResult(intent2, Constants.REQUEST_ALBUM_CODE);
            }
        } catch (ActivityNotFoundException e) {
            Toast.makeText(this.mContext, R.string.no_application_response, 0).show();
            Logger.e("addImageFromPic :: " + e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addImageFromCamera() {
        if (!PermissionLauncher.INSTANCE.isPermissionsGranted(getActivity(), PermissionLauncher.INSTANCE.getPermissionsCamera())) {
            this.permissionLauncher.launch(PermissionLauncher.INSTANCE.getPermissionsCamera(), new ActivityResultCallback() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda15
                @Override // androidx.activity.result.ActivityResultCallback
                public final void onActivityResult(Object obj) {
                    this.f$0.m142lambda$addImageFromCamera$59$comzuinotesmainhomePreviewFragment((PermissionLauncher.Result) obj);
                }
            });
        } else {
            addImageFromCameraIfPrepared();
        }
    }

    /* JADX INFO: renamed from: lambda$addImageFromCamera$59$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m142lambda$addImageFromCamera$59$comzuinotesmainhomePreviewFragment(PermissionLauncher.Result result) {
        if (result.isGrantedAll()) {
            addImageFromCameraIfPrepared();
            return;
        }
        if (result.getNotGrantedPermission().equals(com.zui.notes.utils.Constants.DELAYED_FOR_CAMERA_PERMISSION)) {
            showToastByActivity(R.string.pls_camera_permission);
            return;
        }
        if (result.getNotGrantedPermission().equals("android.permission.WRITE_EXTERNAL_STORAGE") || result.getNotGrantedPermission().equals("android.permission.READ_INPUT_STATE")) {
            showToastByActivity(R.string.pls_open_permission);
        } else if (result.getNotGrantedPermission().equals("android.permission.CAMERA")) {
            showToastByActivity(R.string.pls_camera_permission);
        } else {
            showToastByActivity(R.string.pls_camera_permission);
        }
    }

    public void saveDataWhenIdle() {
        if (this.isBackList) {
            this.isBackList = false;
            NotesListWidgetDeal.sendNotesChangedBroadcast(ApplicationContext.context);
        } else {
            if (this.isAiNoteType) {
                Logger.d("is AiNote Type, not save");
                return;
            }
            Logger.d("saveDataWhenIdle");
            if (Utils.replaceBlank(((FragmentPreviewBinding) this.binding).editContent.getText().toString().replaceAll("￼", "").trim()).length() >= 20000) {
                return;
            }
            CoroutinesHelper.INSTANCE.launch(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda47
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m188lambda$saveDataWhenIdle$61$comzuinotesmainhomePreviewFragment();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$saveDataWhenIdle$61$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m188lambda$saveDataWhenIdle$61$comzuinotesmainhomePreviewFragment() {
        SdkCustomView sdkCustomView;
        EngineImplProxy engineImplProxy;
        if (this.mNoteInfo == null) {
            return;
        }
        ConvertSpan2Json convertSpan2Json = new ConvertSpan2Json(((FragmentPreviewBinding) this.binding).editContent, ((FragmentPreviewBinding) this.binding).noteTitle);
        convertSpan2Json.convert(false);
        Long id = this.mNoteInfo.getId();
        Logger.d("dataId: " + id);
        if (convertSpan2Json.containsImage() || convertSpan2Json.containsTodoSpan() || !((FragmentPreviewBinding) this.binding).editContent.getText().toString().trim().isEmpty()) {
            if (this.mNoteModeManager.getMode() != NoteMode.SHOW && DragBlockHelper.isDragEnd()) {
                convertSpan2Json.updateNoteInfo(this.mNoteInfo);
            }
            if (id == null) {
                this.previewViewModel.saveNote(this.mNoteInfo);
            } else {
                this.previewViewModel.updateNote(this.mNoteInfo, true);
            }
            if (this.mNoteModeManager.getMode() == NoteMode.PEN && (sdkCustomView = this.mCustomView) != null && sdkCustomView.getVisibility() == 0 && (engineImplProxy = this.engineImplProxy) != null) {
                engineImplProxy.setContentChanged(true);
                this.engineImplProxy.saveFile(this.mCustomView);
            }
            if (this.mNoteModeManager.getMode() != NoteMode.SHOW) {
                CoroutinesHelper.INSTANCE.launchUIThread(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda46
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m187lambda$saveDataWhenIdle$60$comzuinotesmainhomePreviewFragment();
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: lambda$saveDataWhenIdle$60$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m187lambda$saveDataWhenIdle$60$comzuinotesmainhomePreviewFragment() {
        this.mContext.sendBroadcast(new Intent(Constants.ACTION_SCROLL_LIST_TO_HEAD));
    }

    public void mainSaveData() {
        mainSaveData(true);
    }

    public void mainSaveData(boolean z) {
        if (!this.isGraffitiContentChanged) {
            EmptyGraffitiSpan[] emptyGraffitiSpanArr = (EmptyGraffitiSpan[]) ((FragmentPreviewBinding) this.binding).editContent.getText().getSpans(0, ((FragmentPreviewBinding) this.binding).editContent.getText().length(), EmptyGraffitiSpan.class);
            Logger.v("mainSaveData ::: graffitiSpans size = " + emptyGraffitiSpanArr.length);
            EngineImplProxy engineImplProxy = this.engineImplProxy;
            if (engineImplProxy != null && emptyGraffitiSpanArr.length > 0) {
                engineImplProxy.setContentChanged(true);
            }
        }
        this.voiceViewModel.setEditFinish(true);
        this.voiceViewModel.stopVoice(new Function0() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda78
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.m174lambda$mainSaveData$62$comzuinotesmainhomePreviewFragment();
            }
        });
        this.isVoicing = false;
        DeviceUtils.setIsVoicing(false);
        if (!((FragmentPreviewBinding) this.binding).editContent.isEnabled()) {
            ((FragmentPreviewBinding) this.binding).editContent.setEnabled(true);
        }
        if (this.syncDeleteFromOther) {
            confirmSaveDeletedNote();
        } else if (saveData()) {
            this.selectCopy = "0";
            this.selectDelete = "0";
            this.selectCopyText = "0";
            this.selectRotate = "0";
            this.selectScale = "0";
            this.selectMove = "0";
            if (z) {
                this.mNoteModeManager.setMode(NoteMode.SHOW);
            }
            Logger.d("tv_title_edit_finish  .setMode(NoteMode.SHOW); ");
            this.mHandler.postDelayed(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment.14
                @Override // java.lang.Runnable
                public void run() {
                    if (PreviewFragment.this.mNoteInfo == null) {
                        return;
                    }
                    String imgFiles = PreviewFragment.this.mNoteInfo.getImgFiles();
                    String voiceFiles = PreviewFragment.this.mNoteInfo.getVoiceFiles();
                    String inkFiles = PreviewFragment.this.mNoteInfo.getInkFiles();
                    int size = PreviewFragment.this.mEntities != null ? PreviewFragment.this.mEntities.size() : 0;
                    Logger.d("imgFiles: " + imgFiles + ";  voiceFiles: " + voiceFiles + ";  inkFiles: " + inkFiles + ";  size: " + size);
                    HashMap map = new HashMap();
                    if (imgFiles != null) {
                        map.put(NoteBigDataEvent.STATUS_ONE, "1");
                    } else {
                        map.put(NoteBigDataEvent.STATUS_ONE, "0");
                    }
                    try {
                        JSONArray jSONArray = new JSONArray(PreviewFragment.this.mNoteInfo.getData());
                        for (int i = 0; i < jSONArray.length(); i++) {
                            Object obj = jSONArray.get(i);
                            if (obj instanceof JSONObject) {
                                if (((JSONObject) obj).getInt("type") == 2) {
                                    map.put(NoteBigDataEvent.STATUS_TWO, "1");
                                } else {
                                    map.put(NoteBigDataEvent.STATUS_TWO, "0");
                                }
                            } else if (obj instanceof JSONArray) {
                                JSONArray jSONArray2 = (JSONArray) obj;
                                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                                    if (jSONArray2.getJSONObject(i2).getInt("type") == 1) {
                                        map.put(NoteBigDataEvent.STATUS_TWO, "0");
                                    }
                                }
                            }
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    if (voiceFiles != null) {
                        map.put(NoteBigDataEvent.STATUS_THREE, "1");
                    } else {
                        map.put(NoteBigDataEvent.STATUS_THREE, "0");
                    }
                    if (inkFiles != null) {
                        map.put(NoteBigDataEvent.STATUS_FOUR, "1");
                    } else {
                        map.put(NoteBigDataEvent.STATUS_FOUR, "0");
                    }
                    StringBuffer stringBuffer = new StringBuffer();
                    if (size > 0) {
                        for (int i3 = 0; i3 < PreviewFragment.this.mEntities.size(); i3++) {
                            List<ActionBase> actions = ((BubbleEntity) PreviewFragment.this.mEntities.get(i3)).getActions();
                            if (actions != null && actions.size() == 1) {
                                ActionBase actionBase = actions.get(0);
                                if (actionBase.action == 21) {
                                    if (stringBuffer.length() != 0) {
                                        PreviewFragment.this.appendComma(stringBuffer);
                                    }
                                    stringBuffer.append("1");
                                } else if (actionBase.action == 22) {
                                    if (stringBuffer.length() != 0) {
                                        PreviewFragment.this.appendComma(stringBuffer);
                                    }
                                    stringBuffer.append("2");
                                } else if (actionBase.action == 3) {
                                    if (stringBuffer.length() != 0) {
                                        PreviewFragment.this.appendComma(stringBuffer);
                                    }
                                    stringBuffer.append("3");
                                } else if (actionBase.action == 9) {
                                    if (stringBuffer.length() != 0) {
                                        PreviewFragment.this.appendComma(stringBuffer);
                                    }
                                    stringBuffer.append("4");
                                }
                            }
                        }
                        Logger.d("stringBuffer: " + stringBuffer.toString());
                        if (stringBuffer.length() != 0) {
                            map.put(NoteBigDataEvent.STATUS_FIVE, stringBuffer.toString());
                        } else {
                            map.put(NoteBigDataEvent.STATUS_FIVE, "0");
                        }
                    } else {
                        map.put(NoteBigDataEvent.STATUS_FIVE, "0");
                    }
                    if (PreviewFragment.this.isAiNoteType) {
                        map.put(NoteBigDataEvent.STATUS_SIX, "1");
                    } else {
                        map.put(NoteBigDataEvent.STATUS_SIX, "0");
                    }
                    UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO114, map);
                    Logger.d("notesBigData zno114 setModeNote: " + map);
                }
            }, 500L);
        }
        ConfigManager.getInstance(MainApplication.getInstance()).setImageSpanSizeType(ImageSpan.ImageSpanSizeType.type2Num(ImageSpan.ImageSpanSizeType.DEFAULT));
        this.mCommandExecutor.reset();
        this.mCustomView.clearUndoRedoCount();
        onImageEditCancel();
    }

    /* JADX INFO: renamed from: lambda$mainSaveData$62$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ VoiceClickListener m174lambda$mainSaveData$62$comzuinotesmainhomePreviewFragment() {
        return this.mVoiceClickListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDbNoteInfo() {
        if (this.mNoteInfo == null) {
            Logger.d("mNoteInfo is null return.");
            return;
        }
        ConvertSpan2Json convertSpan2Json = new ConvertSpan2Json(((FragmentPreviewBinding) this.binding).editContent, ((FragmentPreviewBinding) this.binding).noteTitle);
        convertSpan2Json.convert(true);
        Long id = this.mNoteInfo.getId();
        Logger.d("saveData, id: " + id);
        boolean zIsDataChanged = getEditText().isDataChanged();
        boolean zIsSpanSizeChanged = getEditText().isSpanSizeChanged();
        if ((this.mNoteModeManager.getMode() != NoteMode.SHOW && zIsDataChanged) || zIsSpanSizeChanged) {
            Logger.d("isDataChanged = " + zIsDataChanged + ", spanSizeChanged = " + zIsSpanSizeChanged);
            convertSpan2Json.updateNoteInfo(this.mNoteInfo, zIsDataChanged);
        }
        if (id == null && !this.isEditActivity) {
            this.previewViewModel.saveNote(this.mNoteInfo);
        } else if (zIsDataChanged || zIsSpanSizeChanged) {
            this.previewViewModel.updateNote(this.mNoteInfo);
        }
        LiveDataBus.getInstance(Constants.ACTION_UPDATE_LIST_ITEM).postValue(this.mNoteInfo);
    }

    public boolean saveData() {
        return saveData(true);
    }

    public boolean saveData(boolean z) {
        Note note = this.mNoteInfo;
        if (note == null) {
            return false;
        }
        if (this.syncDeleteFromOther) {
            note.setUuid(UUID.randomUUID().toString());
        }
        this.mPenColorId = 0;
        this.mWaterPenColorId = 0;
        this.mAutoShapeColorId = 0;
        if (this.engineImplProxy == null) {
            return false;
        }
        if (!((FragmentPreviewBinding) this.binding).editContent.isEnabled()) {
            ((FragmentPreviewBinding) this.binding).editContent.setEnabled(true);
        }
        if (this.isAiNoteType) {
            return false;
        }
        if (Utils.replaceBlank(((FragmentPreviewBinding) this.binding).editContent.getText().toString().replaceAll("￼", "").trim()).length() > 20000) {
            showToastByActivity(R.string.note_too_long);
            addFailType(new HashMap<>(), "type", "3");
            return false;
        }
        if (this.mCustomView.getVisibility() == 0) {
            Logger.i("graffiti content changed, save graffiti span...");
            if (this.engineImplProxy.isSelection(this.mCustomView)) {
                this.engineImplProxy.clearSelection(this.mCustomView);
            }
            this.mNoteGraffitiHelper.saveOldEmptyGraffitiSpan(((FragmentPreviewBinding) this.binding).editContent, this.mCustomView, this.engineImplProxy, true, false);
            if (this.isGraffitiContentChanged) {
                getEditText().setDataChanged(true);
                ((FragmentPreviewBinding) this.binding).editContent.requestLayout();
                this.isGraffitiContentChanged = false;
            }
        }
        if (!isPreviewNotEmpty()) {
            hideInputMethod();
            return false;
        }
        Logger.v("saveData ::: todoSpans size = " + ((TodoSpan[]) ((FragmentPreviewBinding) this.binding).editContent.getText().getSpans(0, ((FragmentPreviewBinding) this.binding).editContent.getText().length(), TodoSpan.class)).length);
        EngineImplProxy engineImplProxy = this.engineImplProxy;
        if (engineImplProxy != null) {
            engineImplProxy.saveFile(this.mCustomView);
        }
        ConvertSpan2Json convertSpan2Json = new ConvertSpan2Json(((FragmentPreviewBinding) this.binding).editContent, ((FragmentPreviewBinding) this.binding).noteTitle);
        convertSpan2Json.convert(true);
        Note note2 = this.mNoteInfo;
        if (note2 == null) {
            return false;
        }
        Long id = note2.getId();
        updatePenStateToNote(this.mNoteInfo);
        Logger.d("saveData, id: " + id);
        if (!((FragmentPreviewBinding) this.binding).noteTitle.getText().toString().trim().isEmpty() || !((FragmentPreviewBinding) this.binding).editContent.getText().toString().trim().isEmpty()) {
            boolean zIsDataChanged = getEditText().isDataChanged();
            boolean zIsSpanSizeChanged = getEditText().isSpanSizeChanged();
            if ((this.mNoteModeManager.getMode() != NoteMode.SHOW && zIsDataChanged) || zIsSpanSizeChanged) {
                Logger.d("isDataChanged = " + zIsDataChanged + ", spanSizeChanged = " + zIsSpanSizeChanged);
                convertSpan2Json.updateNoteInfo(this.mNoteInfo, zIsDataChanged);
            }
            if (id == null) {
                this.previewViewModel.saveNote(this.mNoteInfo);
            } else {
                Logger.d("mCustomEmpty: " + this.mCustomEmpty);
                if (!this.mCustomEmpty) {
                    this.mCustomEmpty = true;
                }
                if (zIsDataChanged || zIsSpanSizeChanged) {
                    this.previewViewModel.updateNote(this.mNoteInfo);
                }
            }
            LiveDataBus.getInstance(Constants.ACTION_UPDATE_LIST_ITEM).postValue(this.mNoteInfo);
            if (z && zIsDataChanged) {
                Logger.i("saveData autoSync start.");
                this.previewViewModel.autoSync();
            }
            ((FragmentPreviewBinding) this.binding).editContent.setDataChanged(false);
            if (this.mNoteModeManager.getMode() != NoteMode.SHOW && zIsDataChanged) {
                this.mContext.sendBroadcast(new Intent(Constants.ACTION_SCROLL_LIST_TO_HEAD));
                this.mContext.sendBroadcast(new Intent("com.zui.notes.UPDATE_LIST"), "com.zui.notes.broadcast_PERMISSION");
            }
            if (this.needHideKeyBoard) {
                hideInputMethod();
            }
        }
        return true;
    }

    private void updatePenStateToNote(Note note) {
        note.setPenColor(this.penColorId);
        note.setWaterPenColor(this.waterPenColorId);
        note.setAutoShapeColor(this.autoShapeColorId);
        int i = this.mPenSize;
        if (i != 0) {
            note.setPenSize(i);
        }
        int i2 = this.mWaterPenSize;
        if (i2 != 0) {
            note.setWaterPenSize(i2);
        }
        note.setPenType(this.mPenType);
        note.setRubberType(this.mRubberType);
        note.setRubberSize(this.mRubberSize);
        int i3 = this.mAutoShapePenSize;
        if (i3 != 0) {
            note.setAutoShapePenSize(i3);
        }
    }

    private void setDefaultPenStateToNote(Note note) {
        if (note != null) {
            this.penColorId = note.getPenColor();
            this.waterPenColorId = note.getWaterPenColor();
            this.autoShapeColorId = note.getAutoShapeColor();
            Logger.d("penColorId = " + this.penColorId + " waterPenColorId = " + this.waterPenColorId + " autoShapeColorId = " + this.autoShapeColorId);
        }
        initPenColorId();
        initWaterPenColorId();
        initAutoShapeColorId();
        this.mPenSize = 0;
        this.mWaterPenSize = 0;
        this.mAutoShapePenSize = 0;
        this.mPenType = 0;
        this.mRubberType = R.id.rubber_type_point;
        this.mRubberSize = R.id.rubber_size_middle;
    }

    public boolean isPreviewNotEmpty() {
        TodoSpan[] todoSpanArr;
        Editable text = ((FragmentPreviewBinding) this.binding).editContent.getText();
        return (text.toString().trim().isEmpty() && ((FragmentPreviewBinding) this.binding).noteTitle.getText().toString().trim().isEmpty() && ((todoSpanArr = (TodoSpan[]) text.getSpans(0, text.length(), TodoSpan.class)) == null || todoSpanArr.length == 0)) ? false : true;
    }

    public boolean handleBackPressed() {
        Note note = this.mNoteInfo;
        if (note == null || note.isAiNoteType() || !((FragmentPreviewBinding) this.binding).editContent.isDataChanged()) {
            return false;
        }
        Logger.d("handleBackPressed, uuid: " + this.mNoteInfo.getUuid());
        confirmSaveLongNote();
        return true;
    }

    private void confirmSaveLongNote() {
        new ActionDialog.Builder(this.mContext).setMessageTitle(R.string.confirm_not_save_notes).setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda22
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m147lambda$confirmSaveLongNote$63$comzuinotesmainhomePreviewFragment(dialogInterface, i);
            }
        }).setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null).show();
    }

    /* JADX INFO: renamed from: lambda$confirmSaveLongNote$63$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m147lambda$confirmSaveLongNote$63$comzuinotesmainhomePreviewFragment(DialogInterface dialogInterface, int i) {
        requireActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPenStyle(String str, int i) {
        if (this.engineImplProxy != null) {
            if (i == 0) {
                i = R.id.pen_size_middle;
            }
            if (com.zui.notes.main.utils.DeviceUtils.isNightMode()) {
                String string = getThemeContext().getResources().getString(R.color.color_000000);
                String string2 = getThemeContext().getResources().getString(R.color.pen_color_black_eight);
                if (string.equalsIgnoreCase(str) || string2.equalsIgnoreCase(str)) {
                    str = DarkModeUtils.invertColorARGB(str);
                    Logger.i("setPenStyle: is nightMode color = " + str);
                }
            }
            this.engineImplProxy.setPenStyle(this.mCustomView, str, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHighLighterPenStyle(String str, int i) {
        if (this.engineImplProxy != null) {
            if (com.zui.notes.main.utils.DeviceUtils.isNightMode()) {
                String string = getThemeContext().getResources().getString(R.color.color_000000);
                String string2 = getThemeContext().getResources().getString(R.color.pen_color_black_eight);
                if (string.equalsIgnoreCase(str) || string2.equalsIgnoreCase(str)) {
                    str = DarkModeUtils.invertColorARGB(str);
                    Logger.i("setHighLighterPenStyle: is nightMode color = " + str);
                }
            }
            this.engineImplProxy.setHighLighterPenStyle(this.mCustomView, str, i);
        }
    }

    public void confirmSaveDeletedNote() {
        ActionDialog actionDialog = this.confirmSaveDeletedNoteDialog;
        if (actionDialog == null) {
            ActionDialog actionDialogShow = new ActionDialog.Builder(this.mContext).setMessageTitle(R.string.confirm_save_deleted_note).setCancelable(false).setPositiveButton(R.string.confirm_save, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.f$0.m145lambda$confirmSaveDeletedNote$64$comzuinotesmainhomePreviewFragment(dialogInterface, i);
                }
            }).setNegativeButton(R.string.cancel_save, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda11
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.f$0.m146lambda$confirmSaveDeletedNote$65$comzuinotesmainhomePreviewFragment(dialogInterface, i);
                }
            }).show();
            this.confirmSaveDeletedNoteDialog = actionDialogShow;
            actionDialogShow.setCanceledOnTouchOutside(false);
        } else {
            if (actionDialog.isShowing()) {
                return;
            }
            this.confirmSaveDeletedNoteDialog.show();
        }
    }

    /* JADX INFO: renamed from: lambda$confirmSaveDeletedNote$64$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m145lambda$confirmSaveDeletedNote$64$comzuinotesmainhomePreviewFragment(DialogInterface dialogInterface, int i) {
        saveDeletedNote();
    }

    /* JADX INFO: renamed from: lambda$confirmSaveDeletedNote$65$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m146lambda$confirmSaveDeletedNote$65$comzuinotesmainhomePreviewFragment(DialogInterface dialogInterface, int i) {
        onClick();
    }

    private void saveDeletedNote() {
        DeviceUtils.setDeleteUuid("");
        final ProgressDialogX progressDialogX = new ProgressDialogX(this.mContext);
        progressDialogX.setMessage(R.string.saving_photo);
        progressDialogX.show();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        setNoteInfo(new Note(true));
        CoroutinesHelper.INSTANCE.launch(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda60
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m190lambda$saveDeletedNote$67$comzuinotesmainhomePreviewFragment(jCurrentTimeMillis, progressDialogX);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$saveDeletedNote$67$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m190lambda$saveDeletedNote$67$comzuinotesmainhomePreviewFragment(final long j, final ProgressDialogX progressDialogX) {
        saveDeletedImages(this.mNoteInfo.getImgFolder());
        NoteTaskExecutor.INSTANCE.postToMainThread(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda59
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m189lambda$saveDeletedNote$66$comzuinotesmainhomePreviewFragment(j, progressDialogX);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$saveDeletedNote$66$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m189lambda$saveDeletedNote$66$comzuinotesmainhomePreviewFragment(long j, final ProgressDialogX progressDialogX) {
        Logger.d("ZAR--->onPostExecute");
        ((FragmentPreviewBinding) this.binding).editContent.setDataChanged(true);
        if (this.mNoteModeManager.getMode() == NoteMode.SHOW) {
            this.mNoteModeManager.setMode(NoteMode.EDIT);
        }
        saveData();
        this.mNoteModeManager.setMode(NoteMode.SHOW);
        Logger.d("ZAR--->onPostExecute  .setMode(NoteMode.SHOW ");
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (jCurrentTimeMillis >= 800) {
            progressDialogX.dismiss();
        } else {
            Handler handler = this.mHandler;
            Objects.requireNonNull(progressDialogX);
            handler.postDelayed(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda72
                @Override // java.lang.Runnable
                public final void run() {
                    progressDialogX.dismiss();
                }
            }, 800 - jCurrentTimeMillis);
        }
        this.mContext.sendBroadcast(new Intent("com.zui.notes.UPDATE_LIST"), "com.zui.notes.broadcast_PERMISSION");
        this.syncDeleteFromOther = false;
    }

    private void saveDeletedImages(String str) {
        ImageSpan[] imageSpanArr = (ImageSpan[]) ((FragmentPreviewBinding) this.binding).editContent.getText().getSpans(0, ((FragmentPreviewBinding) this.binding).editContent.length(), ImageSpan.class);
        if (imageSpanArr == null || imageSpanArr.length <= 0) {
            return;
        }
        try {
            for (ImageSpan imageSpan : imageSpanArr) {
                SaveImage.getInstance().m266lambda$saveBitmap$0$comzuinotesmainuieditspanshelperSaveImage(imageSpan, str, ImageUtils.getImageAbsolutePath(imageSpan.getFileName(), imageSpan.getFolder()));
            }
        } catch (Exception e) {
            Logger.e("saveDeletedImages error ::");
            e.printStackTrace();
        }
    }

    private void addImageFromCameraIfPrepared() {
        Intent intent;
        File fileCreateImageFile;
        hideInputMethod();
        if (this.isEditActivity) {
            intent = new Intent("android.media.action.IMAGE_CAPTURE_SECURE");
        } else {
            intent = new Intent("android.media.action.IMAGE_CAPTURE");
        }
        Context context = this.mContext;
        if (context != null && context.getPackageManager() != null && intent.resolveActivity(this.mContext.getPackageManager()) == null) {
            Logger.w("addImageFromCameraIfPrepared:there are no activities that satisfy all of these conditions");
            Toast.makeText(this.mContext, R.string.no_application_response, 0).show();
            return;
        }
        try {
            fileCreateImageFile = this.mContext != null ? DataUtil.INSTANCE.createImageFile(this.mContext) : null;
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (fileCreateImageFile == null) {
            Logger.w("imageFile==null");
            return;
        }
        if (!Utils.save2SharedPreferences(Constants.KEY_TAKE_PICTURE_FILE, fileCreateImageFile.getAbsolutePath())) {
            Logger.w("Utils.save2SharedPreferences not saved");
            return;
        }
        Context context2 = this.mContext;
        intent.putExtra("output", context2 != null ? FileProvider.getUriForFile(context2, this.mContext.getPackageName() + ".fileprovider", fileCreateImageFile) : null);
        if (getActivity() != null) {
            getActivity().startActivityForResult(intent, 2000);
        }
    }

    public void insertImage(Uri uri) {
        Logger.d("insertImage: ");
        if (uri == null) {
            Logger.e("insertImage uri is null");
        } else {
            insertImageIfPrepared(uri);
        }
    }

    private void insertImageIfPrepared(final Uri uri) {
        if (this.mLoadView == null) {
            ProgressDialogX progressDialogX = new ProgressDialogX(this.mContext);
            this.mLoadView = progressDialogX;
            progressDialogX.setMessage(R.string.loading);
        }
        this.mLoadView.show();
        CoroutinesHelper.INSTANCE.launchIOThread(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda62
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m171lambda$insertImageIfPrepared$69$comzuinotesmainhomePreviewFragment(uri);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$insertImageIfPrepared$69$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m171lambda$insertImageIfPrepared$69$comzuinotesmainhomePreviewFragment(Uri uri) {
        Bitmap bitmapDecodeSampledBitmapFromUri;
        if (this.mNoteInfo == null) {
            setNoteInfo(new Note(true));
        }
        if (TextUtils.isEmpty(this.mNoteInfo.getImgFolder())) {
            this.mNoteInfo.setImgFolder(DataUtil.INSTANCE.createFolder());
        }
        File fileSaveImage = getContext() != null ? SaveImage.saveImage(getContext(), uri, this.mNoteInfo.getImgFolder()) : null;
        if (fileSaveImage == null) {
            Logger.e("saved file is null ");
            this.mHandler.post(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda39
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m170lambda$insertImageIfPrepared$68$comzuinotesmainhomePreviewFragment();
                }
            });
        } else {
            try {
                bitmapDecodeSampledBitmapFromUri = ImageUtils.decodeSampledBitmapFromUri(this.mContext, uri, ImageUtils.getImageSpanMaxWidth(this.mContext, uri), false);
            } catch (FileNotFoundException unused) {
                Logger.e("decodeSampledBitmapFromUri fail, FileNotFoundException");
                bitmapDecodeSampledBitmapFromUri = null;
            }
            this.mHandler.post(new SetImageSpanRunnable(bitmapDecodeSampledBitmapFromUri, fileSaveImage));
        }
    }

    /* JADX INFO: renamed from: lambda$insertImageIfPrepared$68$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m170lambda$insertImageIfPrepared$68$comzuinotesmainhomePreviewFragment() {
        this.mLoadView.dismiss();
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
        Logger.d("onFocusChange getTalkBackState:   + " + getTalkBackState());
        Logger.d("PJ --> hasFocus: " + z + " View: " + view);
        if (getTalkBackState()) {
            ((FragmentPreviewBinding) this.binding).editContent.setTextIsSelectable(false);
        }
        if (!this.isVoicing) {
            if (view == ((FragmentPreviewBinding) this.binding).editContent && z) {
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvCheck.setEnabled(true);
                ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.editActivityIvCheck.setEnabled(true);
                ((FragmentPreviewBinding) this.binding).editBottomBarPhone.editActivityIvCheck.setEnabled(true);
            }
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvUndo.setEnabled(this.mCommandExecutor.isUndoable());
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvRedo.setEnabled(this.mCommandExecutor.isRedoable());
            ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.editActivityIvUndo.setEnabled(this.mCommandExecutor.isUndoable());
            ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.editActivityIvRedo.setEnabled(this.mCommandExecutor.isRedoable());
        } else {
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvUndo.setEnabled(false);
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvRedo.setEnabled(false);
            ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.editActivityIvUndo.setEnabled(false);
            ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.editActivityIvRedo.setEnabled(false);
        }
        if (view == ((FragmentPreviewBinding) this.binding).noteTitle && z) {
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvCheck.setEnabled(false);
            ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.editActivityIvCheck.setEnabled(false);
            ((FragmentPreviewBinding) this.binding).editBottomBarPhone.editActivityIvCheck.setEnabled(false);
            onImageEditCancel();
        }
    }

    @Override // com.zui.notes.main.widget.NotesEditText.NoteEditImageListener
    public void onCheckChanged(TodoSpan todoSpan) {
        Logger.d("ZAR--->onCheckChanged");
        NotesEditText notesEditText = ((FragmentPreviewBinding) this.binding).editContent;
        int spanStart = notesEditText.getText().getSpanStart(todoSpan);
        int spanEnd = notesEditText.getText().getSpanEnd(todoSpan);
        if (spanStart == -1 || spanEnd == -1) {
            return;
        }
        notesEditText.addHistory(notesEditText.clone(notesEditText.getText()), notesEditText.getSelectionStart(), notesEditText.getSelectionStart());
        todoSpan.remove(notesEditText.getText());
        new TodoSpan(!todoSpan.isChecked(), getThemeContext()).set(notesEditText.getText(), spanStart, spanEnd, 17);
        notesEditText.setDataChanged(true);
        onFocusChange(notesEditText, true);
        this.mNoteModeManager.setMode(NoteMode.EDIT);
    }

    public void resetTodoSpanColor() {
        Editable text;
        NotesEditText notesEditText = ((FragmentPreviewBinding) this.binding).editContent;
        TodoSpan[] todoSpanArr = (TodoSpan[]) notesEditText.getText().getSpans(0, notesEditText.getText().toString().length(), TodoSpan.class);
        if (todoSpanArr == null || todoSpanArr.length == 0 || (text = notesEditText.getText()) == null) {
            return;
        }
        for (TodoSpan todoSpan : todoSpanArr) {
            todoSpan.resetTodoColors(text, text.getSpanStart(todoSpan), text.getSpanEnd(todoSpan), getThemeContext());
        }
    }

    @Override // com.zui.notes.main.widget.NotesEditText.NoteEditImageListener
    public void onImageClicked(ImageSpan imageSpan) {
        if (SaveImage.getInstance().isSaving()) {
            Toast.makeText(this.mContext, R.string.saving_data, 0).show();
        } else {
            if (imageSpan == null || !imageSpan.isFileExist()) {
                return;
            }
            ImageEditHelper.showImage(getActivity(), imageSpan);
            this.isClickedImage = true;
            hideInputMethod();
        }
    }

    @Override // com.zui.notes.main.widget.NotesEditText.NoteEditImageListener
    public void onImageLongClicked(final ImageSpan imageSpan) {
        Logger.d("onImageLongClicked: ");
        if (((FragmentPreviewBinding) this.binding).editContent.hasFocus()) {
            hideInputMethod();
            if (ImageEditHelper.onImageLongClicked(imageSpan, ((FragmentPreviewBinding) this.binding).editContent)) {
                this.mClickedImageSpan = imageSpan;
                updateBottomView(true);
                setImageBtnState();
                return;
            }
            if (imageSpan != null) {
                popImageMenu(((FragmentPreviewBinding) this.binding).editContent, imageSpan);
                VibratorHelper.INSTANCE.doOneShot(((FragmentPreviewBinding) this.binding).editContent.getContext());
                int sizeType = imageSpan.getSizeType();
                Logger.d("sizeType: " + sizeType);
                HashMap<String, String> map = new HashMap<>();
                imgSize(sizeType, map);
                UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO133, map);
                Logger.d("notesBigData zno133 imgLongClick: " + map);
            }
            this.mHandler.post(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda65
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m180lambda$onImageLongClicked$70$comzuinotesmainhomePreviewFragment(imageSpan);
                }
            });
        }
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvCheck.setEnabled(false);
        ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.editActivityIvCheck.setEnabled(false);
        ((FragmentPreviewBinding) this.binding).editBottomBarPhone.editActivityIvCheck.setEnabled(false);
    }

    /* JADX INFO: renamed from: lambda$onImageLongClicked$70$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m180lambda$onImageLongClicked$70$comzuinotesmainhomePreviewFragment(ImageSpan imageSpan) {
        int spanStart = ((FragmentPreviewBinding) this.binding).editContent.getText().getSpanStart(imageSpan);
        if (spanStart != -1) {
            ((FragmentPreviewBinding) this.binding).editContent.setSelection(spanStart, spanStart + 1);
        }
    }

    private void imgSize(int i, HashMap<String, String> map) {
        if (i == 0) {
            map.put("type", "1");
        } else if (i == 1) {
            map.put("type", "2");
        } else {
            map.put("type", "3");
        }
    }

    @Override // com.zui.notes.main.widget.NotesEditText.NoteEditImageListener
    public void onImageEditCancel() {
        if (ImageEditHelper.onImageEditCancel(this.mClickedImageSpan, ((FragmentPreviewBinding) this.binding).editContent)) {
            hideInputMethod();
            updateBottomView(false);
        }
    }

    private void popImageMenu(final NotesEditText notesEditText, final ImageSpan imageSpan) {
        ((FragmentPreviewBinding) this.binding).editContent.invalidCustomSelectionActionModeCallback();
        PicLongClickPop picLongClickPop = new PicLongClickPop(getContext(), imageSpan.getSizeType());
        this.mPicLongClickPop = picLongClickPop;
        picLongClickPop.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda8
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                this.f$0.m184lambda$popImageMenu$71$comzuinotesmainhomePreviewFragment();
            }
        });
        ((FragmentPreviewBinding) this.binding).editContent.setPicLongClickPop(this.mPicLongClickPop);
        Layout layout = ((FragmentPreviewBinding) this.binding).editContent.getLayout();
        int spanStart = ((FragmentPreviewBinding) this.binding).editContent.getText().getSpanStart(imageSpan);
        int[] iArr = new int[2];
        notesEditText.getLocationInWindow(iArr);
        int lineTop = ((layout.getLineTop(layout.getLineForOffset(spanStart)) + iArr[1]) - this.mPicLongClickPop.getmHeight()) - 10;
        Rect rect = new Rect();
        notesEditText.getGlobalVisibleRect(rect);
        if (lineTop < (rect.top - this.mPicLongClickPop.getmHeight()) - 10) {
            lineTop = (rect.top - this.mPicLongClickPop.getmHeight()) - 10;
        }
        if (lineTop <= 0) {
            lineTop = 0;
        }
        int primaryHorizontal = ((int) layout.getPrimaryHorizontal(spanStart)) + ((FragmentPreviewBinding) this.binding).editContent.getTotalPaddingLeft() + iArr[0] + ((imageSpan.getShowWidth() - this.mPicLongClickPop.getmWidth()) / 2);
        if (this.mPicLongClickPop.getmWidth() + primaryHorizontal > getResources().getDisplayMetrics().widthPixels) {
            primaryHorizontal = (getResources().getDisplayMetrics().widthPixels - this.mPicLongClickPop.getmWidth()) - 10;
        }
        this.mPicLongClickPop.showAtLocation(((FragmentPreviewBinding) this.binding).editContent, 0, primaryHorizontal, lineTop);
        int sizeType = imageSpan.getSizeType();
        final HashMap<String, String> map = new HashMap<>();
        imgSize(sizeType, map);
        this.mPicLongClickPop.setOnPopClickListener(new PicLongClickPop.PopClickListener() { // from class: com.zui.notes.main.home.PreviewFragment.15
            @Override // com.zui.notes.main.widget.PicLongClickPop.PopClickListener
            public void onSaveClick() {
                PreviewFragment previewFragment = PreviewFragment.this;
                previewFragment.saveImage(previewFragment.mContext, imageSpan);
                map.put("function", "1");
                PreviewFragment.this.sendEvent(map);
            }

            @Override // com.zui.notes.main.widget.PicLongClickPop.PopClickListener
            public void onBigImgClick() {
                PreviewFragment.this.resizeImage(imageSpan, ImageSpan.ImageSpanSizeType.MAX);
                map.put("function", "3");
                PreviewFragment.this.sendEvent(map);
                PreviewFragment.this.saveImgSizeType();
            }

            @Override // com.zui.notes.main.widget.PicLongClickPop.PopClickListener
            public void onSmallImgClick() {
                PreviewFragment.this.resizeImage(imageSpan, ImageSpan.ImageSpanSizeType.MIN);
                map.put("function", "2");
                PreviewFragment.this.sendEvent(map);
                PreviewFragment.this.saveImgSizeType();
            }

            @Override // com.zui.notes.main.widget.PicLongClickPop.PopClickListener
            public void onOriImgClick() {
                PreviewFragment.this.resizeImage(imageSpan, ImageSpan.ImageSpanSizeType.DEFAULT);
                map.put("function", "4");
                PreviewFragment.this.sendEvent(map);
                PreviewFragment.this.saveImgSizeType();
            }

            @Override // com.zui.notes.main.widget.PicLongClickPop.PopClickListener
            public void onDeleteClick() {
                int spanStart2 = notesEditText.getText().getSpanStart(imageSpan);
                notesEditText.getText().delete(spanStart2, spanStart2 + 1);
                notesEditText.requestLayout();
                NoteGraffitiHelper.getInstance().refreshOpenedGraffitiViewLocation();
                map.put("function", "5");
                PreviewFragment.this.sendEvent(map);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$popImageMenu$71$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m184lambda$popImageMenu$71$comzuinotesmainhomePreviewFragment() {
        ((FragmentPreviewBinding) this.binding).editContent.initCustomSelectionActionModeCallback(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveImgSizeType() {
        ConvertSpan2Json convertSpan2Json = new ConvertSpan2Json(((FragmentPreviewBinding) this.binding).editContent, ((FragmentPreviewBinding) this.binding).noteTitle);
        convertSpan2Json.convert(false);
        if (this.mNoteModeManager.getMode() != NoteMode.SHOW) {
            convertSpan2Json.updateNoteInfo(this.mNoteInfo);
        }
        this.previewViewModel.updateNote(this.mNoteInfo);
        LiveDataBus.getInstance(Constants.ACTION_UPDATE_LIST_ITEM).postValue(this.mNoteInfo);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEvent(HashMap<String, String> map) {
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO134, map);
        Logger.d("notesBigData zno134 imgLongMenu: " + map);
    }

    public void saveImage(Context context, final ImageSpan imageSpan) {
        if (!PermissionLauncher.INSTANCE.isPermissionsGranted(getActivity(), PermissionLauncher.INSTANCE.getPermissionsImage())) {
            this.permissionLauncher.launch(PermissionLauncher.INSTANCE.getPermissionsImage(), new ActivityResultCallback() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda18
                @Override // androidx.activity.result.ActivityResultCallback
                public final void onActivityResult(Object obj) {
                    this.f$0.m192lambda$saveImage$73$comzuinotesmainhomePreviewFragment(imageSpan, (PermissionLauncher.Result) obj);
                }
            });
        } else {
            ImageEditHelper.saveImage(getContext(), imageSpan);
        }
    }

    /* JADX INFO: renamed from: lambda$saveImage$73$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m192lambda$saveImage$73$comzuinotesmainhomePreviewFragment(final ImageSpan imageSpan, PermissionLauncher.Result result) {
        if (result.isGrantedAll()) {
            CoroutinesHelper.INSTANCE.launch(this, new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda67
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m191lambda$saveImage$72$comzuinotesmainhomePreviewFragment(imageSpan);
                }
            });
        } else {
            showToastByActivity(R.string.pls_open_permission);
        }
    }

    /* JADX INFO: renamed from: lambda$saveImage$72$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m191lambda$saveImage$72$comzuinotesmainhomePreviewFragment(ImageSpan imageSpan) {
        ImageEditHelper.saveImage(getContext(), imageSpan);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resizeImage(ImageSpan imageSpan, ImageSpan.ImageSpanSizeType imageSpanSizeType) {
        ConfigManager.getInstance(MainApplication.getInstance()).setImageSpanSizeType(imageSpanSizeType.getNum());
        imageSpan.setSizeType(imageSpanSizeType.getNum());
        int spanStart = ((FragmentPreviewBinding) this.binding).editContent.getText().getSpanStart(imageSpan);
        ((FragmentPreviewBinding) this.binding).editContent.getText().setSpan(imageSpan, spanStart, spanStart + 1, 33);
        ((FragmentPreviewBinding) this.binding).editContent.requestLayout();
    }

    public void updateBottomView(boolean z) {
        LinearLayout root = ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.getRoot();
        LinearLayout root2 = ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.getRoot();
        if (z) {
            ((FragmentPreviewBinding) this.binding).svEditContent.setVisibility(0);
            root.setVisibility(8);
            root2.setVisibility(8);
            updateScaleBtn();
            return;
        }
        ((FragmentPreviewBinding) this.binding).svEditContent.setVisibility(8);
        if (this.mNoteModeManager.getMode() == NoteMode.SHOW) {
            root.setVisibility(8);
            root2.setVisibility(8);
        } else {
            if (com.zui.notes.main.utils.DeviceUtils.isOrientationLand(getActivity())) {
                root.setVisibility(0);
            } else {
                root2.setVisibility(0);
            }
            ((FragmentPreviewBinding) this.binding).editContent.requestFocus();
        }
    }

    private void setImageBtnState() {
        ImageSpan imageSpan = this.mClickedImageSpan;
        if (imageSpan != null) {
            if (imageSpan.isFileExist()) {
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomImageLl.editActivityIvPicSave.setEnabled(true);
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomImageLl.editActivityIvPicScale.setEnabled(true);
            } else {
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomImageLl.editActivityIvPicSave.setEnabled(false);
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomImageLl.editActivityIvPicScale.setEnabled(false);
            }
        }
    }

    private void updateScaleBtn() {
        ImageSpan imageSpan = this.mClickedImageSpan;
        if (imageSpan != null) {
            if (imageSpan.isScaling()) {
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomImageLl.editActivityIvPicScale.setImageDrawable(getThemeContext().getDrawable(R.drawable.drawable_zoom_in));
            } else {
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomImageLl.editActivityIvPicScale.setImageDrawable(getThemeContext().getDrawable(R.drawable.drawable_zoom_out));
            }
        }
    }

    private void removeLink() {
        this.mLinkManager.removeLink(((FragmentPreviewBinding) this.binding).editContent.getText());
    }

    @Override // com.zui.notes.main.edit.NoteModeListener
    public void onNoteModeChanged() {
        String yearMonthDayHourMinuteIn12Hour;
        FragmentActivity activity;
        NoteGraffitiHelper noteGraffitiHelper;
        if (getActivity() == null) {
            return;
        }
        boolean zIsLargeScreenMode = ScreenUtils.isLargeScreenMode(getActivity());
        Logger.i("onNoteModeChanged :: " + this.mNoteModeManager.getMode());
        if (this.mNoteModeManager.getMode() != NoteMode.PEN) {
            Utils.save2SharedPreferences(Constants.GRAFFITISTATE, "1");
            updateEditBottomPadding(this.mCustomView, false);
        } else {
            Utils.save2SharedPreferences(Constants.GRAFFITISTATE, "2");
        }
        setKeyboardEnableByMode();
        if (this.mNoteModeManager.isExitTMode() && FloatingViewUtils.getInstance().isWritingChecked()) {
            FloatingViewUtils.getInstance().setWritingChecked(false);
        }
        switch (AnonymousClass18.$SwitchMap$com$zui$notes$main$edit$NoteMode[this.mNoteModeManager.getMode().ordinal()]) {
            case 1:
                this.mainViewModel.updateIsEditState(true);
                if (!this.mNoteModeManager.getStylusPenType()) {
                    ((FragmentPreviewBinding) this.binding).editContent.requestFocus();
                    ((FragmentPreviewBinding) this.binding).editContent.setCursorVisible(true);
                    FloatingViewUtils.getInstance().hideFloatWindow();
                    showInputMethod();
                    GraffitiHelper.PEN_MODE = false;
                    this.mCustomView.setVisibility(8);
                    if (getResources().getConfiguration().orientation == 1) {
                        if (ScreenUtils.isPad(this.mContext)) {
                            setBottomEditBarShow(0);
                        }
                    } else {
                        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.getRoot().setVisibility(0);
                    }
                }
                dismissPop();
                updateViewByMode(false);
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleEditName.setText(getResources().getText(R.string.new_note));
                Logger.d("tvTitleEditName:R.string.new_note");
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleEditFinish.setVisibility(0);
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.ivTitleShowShare.setVisibility(8);
                if (!zIsLargeScreenMode) {
                    ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.getRoot().setVisibility(0);
                    if (((FragmentPreviewBinding) this.binding).editBottomBarPhone.getRoot().getVisibility() != 0) {
                        ((FragmentPreviewBinding) this.binding).editBottomBarPhone.getRoot().setVisibility(0);
                    }
                }
                if (!this.mNoteModeManager.getStylusPenType()) {
                    focusAbleEditText(((FragmentPreviewBinding) this.binding).noteTitle, true);
                    focusAbleEditText(((FragmentPreviewBinding) this.binding).editContent, true);
                    focusEditText(((FragmentPreviewBinding) this.binding).noteTitle, true);
                    focusEditText(((FragmentPreviewBinding) this.binding).editContent, !this.mShortCutsVoiceFlag);
                } else {
                    ((FragmentPreviewBinding) this.binding).noteTitle.setEnabled(false);
                    ((FragmentPreviewBinding) this.binding).editContent.setEnabled(false);
                }
                this.isClickedFinish = false;
                Logger.d("PJ --> ADD Focus: " + ((FragmentPreviewBinding) this.binding).editContent.isFocused());
                break;
            case 2:
                ((FragmentPreviewBinding) this.binding).scrollView.setToPen(true);
                this.mainViewModel.updateIsEditState(true);
                hideEditBottomBarIsPad();
                updateViewByMode(false);
                hideEditBottomBarFloat();
                removeLink();
                GraffitiHelper.PEN_MODE = true;
                hideInputMethod();
                updateBluetoothStatus();
                focusAbleEditText(((FragmentPreviewBinding) this.binding).editContent, false);
                focusAbleEditText(((FragmentPreviewBinding) this.binding).noteTitle, false);
                if (!this.mNoteModeManager.isTModeToPen()) {
                    ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleEditName.setText(getResources().getText(this.isClickedFinish ? R.string.edit_note : R.string.new_note));
                    setFloatViewUtils(zIsLargeScreenMode);
                    this.currentScreenWidth = this.screenWidth;
                    initPenStatu();
                    this.mCustomView.post(new PreviewFragment$$ExternalSyntheticLambda57(this));
                    FloatingViewUtils.getInstance().setPenSelected();
                    this.mFloatBarMenuFlag = 1;
                }
                break;
            case 3:
                this.mainViewModel.updateIsEditState(false);
                hideEditBottomBarFloat();
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleEditName.setVisibility(4);
                Note note = this.mNoteInfo;
                if (note == null) {
                    return;
                }
                if (this.system24Hour) {
                    yearMonthDayHourMinuteIn12Hour = Utils.getYearMonthDayHourMinute(note.getModifiedTime());
                } else {
                    yearMonthDayHourMinuteIn12Hour = Utils.getYearMonthDayHourMinuteIn12Hour(note.getModifiedTime());
                }
                try {
                    if (Utils.isChinese()) {
                        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleShowDate.setText(yearMonthDayHourMinuteIn12Hour.substring(0, yearMonthDayHourMinuteIn12Hour.indexOf(" ")).trim());
                        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleShowTime.setText(yearMonthDayHourMinuteIn12Hour.substring(yearMonthDayHourMinuteIn12Hour.indexOf(" ")).trim());
                    } else {
                        int iLastIndexOf = yearMonthDayHourMinuteIn12Hour.lastIndexOf(",");
                        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleShowDate.setText(yearMonthDayHourMinuteIn12Hour.substring(0, iLastIndexOf).trim());
                        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleShowTime.setText(yearMonthDayHourMinuteIn12Hour.substring(iLastIndexOf + 1).trim());
                    }
                } catch (Exception e) {
                    Logger.e("exception " + e.getMessage());
                }
                focusEditText(((FragmentPreviewBinding) this.binding).editContent, false);
                focusEditText(((FragmentPreviewBinding) this.binding).noteTitle, false);
                focusAbleEditText(((FragmentPreviewBinding) this.binding).editContent, false);
                focusAbleEditText(((FragmentPreviewBinding) this.binding).noteTitle, false);
                linkNoteData();
                updateViewByMode(true);
                hideInputMethod();
                GraffitiHelper.PEN_MODE = false;
                FloatingViewUtils.getInstance().hideFloatWindow();
                dismissPop();
                ((FragmentPreviewBinding) this.binding).editContent.resetToOriginalMinHeight();
                break;
            case 4:
                this.mainViewModel.updateIsEditState(true);
                showEditBottomBarFloat();
                if (!zIsLargeScreenMode) {
                    setBottomEditBarShow(8);
                }
                Logger.i("isPenToEdit = " + this.mNoteModeManager.isPenToEdit());
                if (this.mNoteModeManager.isPenToEdit() && (noteGraffitiHelper = this.mNoteGraffitiHelper) != null) {
                    noteGraffitiHelper.saveOldEmptyGraffitiSpan(((FragmentPreviewBinding) this.binding).editContent, this.mCustomView, this.engineImplProxy, true, true);
                }
                focusAbleEditText(((FragmentPreviewBinding) this.binding).editContent, true);
                focusAbleEditText(((FragmentPreviewBinding) this.binding).noteTitle, true);
                if (!((FragmentPreviewBinding) this.binding).noteTitle.hasFocus() && !((FragmentPreviewBinding) this.binding).editContent.hasFocus()) {
                    focusEditText(((FragmentPreviewBinding) this.binding).noteTitle, true);
                    focusEditText(((FragmentPreviewBinding) this.binding).editContent, true);
                }
                ((FragmentPreviewBinding) this.binding).editContent.enableMovement();
                if (((FragmentPreviewBinding) this.binding).editContent.length() == 0) {
                    ((FragmentPreviewBinding) this.binding).editContent.setSelection(0);
                }
                Logger.d("ZAR--->isClickedFinish: " + this.isClickedFinish);
                if (this.isClickedFinish) {
                    ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleEditName.setText(getResources().getText(R.string.edit_note));
                    Logger.d("ZAR--->tvTitleEditName:R.string.edit_note");
                } else {
                    ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleEditName.setText(getResources().getText(R.string.new_note));
                    Logger.d("ZAR--->tvTitleEditName:R.string.new_note");
                }
                removeLink();
                updateViewByMode(false);
                this.isClickedImage = false;
                GraffitiHelper.PEN_MODE = false;
                FloatingViewUtils.getInstance().unInit();
                dismissPop();
                if (!FloatingViewUtils.getInstance().getIsPerformLongClick() && (activity = getActivity()) != null) {
                    if (this.isHideKeyboardByMode && this.mNoteModeManager.isExitTMode()) {
                        Logger.d("floatingView keyboard click");
                    } else {
                        ImeUtilsKt.showIme(activity, ((FragmentPreviewBinding) this.binding).noteTitle.hasFocus() ? ((FragmentPreviewBinding) this.binding).noteTitle : ((FragmentPreviewBinding) this.binding).editContent);
                    }
                }
                ((FragmentPreviewBinding) this.binding).editContent.resetToOriginalMinHeight();
                ((FragmentPreviewBinding) this.binding).noteTitle.postDelayed(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda42
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m181lambda$onNoteModeChanged$74$comzuinotesmainhomePreviewFragment();
                    }
                }, 100L);
                ((FragmentPreviewBinding) this.binding).editContent.postDelayed(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda43
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m182lambda$onNoteModeChanged$75$comzuinotesmainhomePreviewFragment();
                    }
                }, 100L);
                break;
            case 5:
                this.mainViewModel.updateIsEditState(false);
                focusAbleEditText(((FragmentPreviewBinding) this.binding).editContent, true);
                focusAbleEditText(((FragmentPreviewBinding) this.binding).noteTitle, false);
                focusEditText(((FragmentPreviewBinding) this.binding).noteTitle, false);
                focusEditText(((FragmentPreviewBinding) this.binding).editContent, true);
                break;
            case 6:
                this.mNoteGraffitiHelper.saveOldEmptyGraffitiSpan(((FragmentPreviewBinding) this.binding).editContent, this.mCustomView, this.engineImplProxy, true, true);
                focusAbleEditText(((FragmentPreviewBinding) this.binding).noteTitle, true);
                focusAbleEditText(((FragmentPreviewBinding) this.binding).editContent, true);
                break;
        }
        this.isHideKeyboardByMode = false;
        this.mNoteGraffitiHelper.checkGraffitiViewEdgeLineIsHideIfNeed(this.mNoteModeManager.getMode());
        changeTitleEditUndoRedoImg();
        if (this.isEditActivity) {
            return;
        }
        resetBackMainAndFullScreen();
    }

    /* JADX INFO: renamed from: com.zui.notes.main.home.PreviewFragment$18, reason: invalid class name */
    static /* synthetic */ class AnonymousClass18 {
        static final /* synthetic */ int[] $SwitchMap$com$lenovo$api$stylusdraw$data$MenuAction;
        static final /* synthetic */ int[] $SwitchMap$com$zui$notes$main$edit$NoteMode;

        static {
            int[] iArr = new int[NoteMode.values().length];
            $SwitchMap$com$zui$notes$main$edit$NoteMode = iArr;
            try {
                iArr[NoteMode.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$zui$notes$main$edit$NoteMode[NoteMode.PEN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$zui$notes$main$edit$NoteMode[NoteMode.SHOW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$zui$notes$main$edit$NoteMode[NoteMode.EDIT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$zui$notes$main$edit$NoteMode[NoteMode.ISIMGSPANDRAG.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$zui$notes$main$edit$NoteMode[NoteMode.T_MODE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[MenuAction.values().length];
            $SwitchMap$com$lenovo$api$stylusdraw$data$MenuAction = iArr2;
            try {
                iArr2[MenuAction.COPY.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$lenovo$api$stylusdraw$data$MenuAction[MenuAction.CONVERSION.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$lenovo$api$stylusdraw$data$MenuAction[MenuAction.DELETE.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$lenovo$api$stylusdraw$data$MenuAction[MenuAction.SAVE.ordinal()] = 4;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$lenovo$api$stylusdraw$data$MenuAction[MenuAction.SHARE.ordinal()] = 5;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    /* JADX INFO: renamed from: lambda$onNoteModeChanged$74$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m181lambda$onNoteModeChanged$74$comzuinotesmainhomePreviewFragment() {
        ((InputMethodManager) getActivity().getSystemService("input_method")).showSoftInput(((FragmentPreviewBinding) this.binding).noteTitle, 2);
    }

    /* JADX INFO: renamed from: lambda$onNoteModeChanged$75$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m182lambda$onNoteModeChanged$75$comzuinotesmainhomePreviewFragment() {
        ((InputMethodManager) getActivity().getSystemService("input_method")).showSoftInput(((FragmentPreviewBinding) this.binding).editContent, 2);
    }

    public void setKeyboardEnableByMode() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        if (this.mNoteModeManager.getMode() == NoteMode.SHOW || this.mNoteModeManager.getMode() == NoteMode.PEN) {
            activity.getWindow().addFlags(131072);
        } else {
            activity.getWindow().clearFlags(131072);
        }
    }

    private void updateEditBottomPadding(SdkCustomView sdkCustomView, boolean z) {
        if (sdkCustomView == null || this.mNoteModeManager == null) {
            Logger.e("updatePaddingByMode return");
            return;
        }
        int paddingBottom = ((FragmentPreviewBinding) this.binding).editContent.getPaddingBottom();
        Logger.i("updateEditBottomPadding: " + paddingBottom + "; isAutoIncrease: " + sdkCustomView.isAutoIncrease() + "; isPenMode: " + z);
        if (sdkCustomView.isAutoIncrease() && z) {
            Logger.i("padding bottom 0");
            ((FragmentPreviewBinding) this.binding).editContent.setPadding(0, 0, 0, 0);
        } else {
            if (paddingBottom == this.editBottomHeight || ImeUtilsKt.hasIme(((FragmentPreviewBinding) this.binding).editContent)) {
                return;
            }
            Logger.i("set padding bottom default.");
            ((FragmentPreviewBinding) this.binding).editContent.setPadding(0, 0, 0, this.editBottomHeight);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissPop() {
        if (this.mPopupViewUtils.isPoupShow()) {
            this.mPopupViewUtils.dismissPop();
        }
        MessageDialog messageDialog = this.mAutoShapeDialog;
        if (messageDialog != null && messageDialog.isShowing()) {
            Utils.save2SharedPreferences(Constants.AUTO_SHAPE_GUIDE_DIALOG_FLAG, "1");
            this.mAutoShapeDialog.dismiss();
        }
        dismissSelectPop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissSelectPop() {
        SelectPopupWindow selectPopupWindow = this.selectPopupWindow;
        if (selectPopupWindow == null || !selectPopupWindow.isShowing()) {
            return;
        }
        Logger.i("Dismiss selectPopupWindow ... ");
        this.selectPopupWindow.dismiss();
    }

    public void setFloatViewUtils(boolean z) {
        this.isPadMode = z;
        if (getActivity() == null) {
            return;
        }
        FloatingViewUtils.getInstance().init(getActivity());
        updateUndoRedoState();
        FloatingViewUtils.getInstance().showFloatingWindow();
        FloatingViewUtils.getInstance().setShowWrite(!getForegroundActivity().contains("EditActivity"));
        FloatingViewUtils.getInstance().setWriteVisibility(FloatingViewUtils.getInstance().isShowWrite() ? 0 : 8);
        if (!FloatingViewUtils.getInstance().isShowWrite()) {
            SettingsUtils.setNoteEditContent("note_edit_content", 0);
        } else {
            FloatingViewUtils.getInstance().setWritingEnable(Utils.isWritingEnable(getActivity()));
        }
        initToolbarClickListener();
        this.mCustomView.post(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda48
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m200lambda$setFloatViewUtils$76$comzuinotesmainhomePreviewFragment();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setFloatViewUtils$76$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m200lambda$setFloatViewUtils$76$comzuinotesmainhomePreviewFragment() {
        Note note = this.mNoteInfo;
        if (note != null) {
            this.mPenType = note.getPenType();
            this.mPenColorId = this.mNoteInfo.getPenColor();
            this.mWaterPenColorId = this.mNoteInfo.getWaterPenColor();
            this.mAutoShapeColorId = this.mNoteInfo.getAutoShapeColor();
        }
        FloatingViewUtils.getInstance().setDarkModeOrBrightMode(this.mPenType, this.mPenColorId, this.mWaterPenColorId, this.mAutoShapeColorId, this.mFloatBarMenuFlag, this.mRubberType);
    }

    private void updateViewByMode(boolean z) {
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleEditFinish.setVisibility(z ? 8 : 0);
        if (this.isEditActivity) {
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.ivTitleShowShare.setVisibility(8);
        } else {
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.ivTitleShowShare.setVisibility(z ? 0 : 8);
        }
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.rlTitleShowDateLayout.setVisibility(z ? 4 : 8);
        PreviewFragmentActionbarBinding previewFragmentActionbarBinding = ((FragmentPreviewBinding) this.binding).titleActivityEditLayout;
        this.titileDisplayView = z ? previewFragmentActionbarBinding.rlTitleShowDateLayout : previewFragmentActionbarBinding.tvTitleEditName;
        boolean zIsRecording = ((FragmentPreviewBinding) this.binding).editActivityBottomRecordVoice.getIsRecording();
        Logger.d("updateViewByMode:(!showMode && !recordVoice)=" + ((z || zIsRecording) ? false : true));
        if (getResources().getConfiguration().orientation == 1) {
            setBottomEditBarShow((z || this.mNoteModeManager.getMode().equals(NoteMode.PEN) || zIsRecording || !ScreenUtils.isPad(this.mContext)) ? 8 : 0);
        } else if (!this.mNoteModeManager.getMode().equals(NoteMode.PEN)) {
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.getRoot().setVisibility((z || zIsRecording) ? 8 : 0);
        }
        if (!ScreenUtils.isPad(this.mContext)) {
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.getRoot().setVisibility((z || zIsRecording) ? 8 : 0);
        }
        if (((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleEditFinish.getVisibility() == 0) {
            checkTitleEditFinishState();
        }
        updateTitileVisibility();
    }

    private void hideInputMethod() {
        ContextHelperKt.hideInputMethod(getContext(), getEditText().getWindowToken());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showInputMethod() {
        if (((FragmentPreviewBinding) this.binding).noteTitle != null && ((FragmentPreviewBinding) this.binding).noteTitle.hasFocus()) {
            ContextHelperKt.showInputMethod(getContext(), ((FragmentPreviewBinding) this.binding).noteTitle);
        } else {
            ContextHelperKt.showInputMethod(getContext(), getEditText());
        }
    }

    @Override // com.zui.notes.main.widget.NotesEditText.TextChangeListener
    public void onTextChanged() {
        checkTitleEditFinishState();
        if (this.isVoicing) {
            return;
        }
        checkIvUndoRedoUpdateState();
        Editable text = ((FragmentPreviewBinding) this.binding).editContent.getText();
        String string = ((FragmentPreviewBinding) this.binding).noteTitle.getText().toString();
        if (!text.toString().equals(this.before_text_change) || !string.equals(this.before_title_change)) {
            this.isChange = true;
        } else {
            this.isChange = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkIvUndoRedoUpdateState() {
        boolean zIsUndoable;
        boolean zIsRedoable = false;
        if (this.mNoteModeManager.getMode() == NoteMode.PEN && this.mCustomView.getVisibility() == 0) {
            zIsUndoable = this.mCustomView.mUndoCount > 0 ? this.engineImplProxy.canUndo(this.mCustomView) : false;
            if (this.mCustomView.mRedoCount > 0) {
                zIsRedoable = this.engineImplProxy.canRedo(this.mCustomView);
            }
        } else {
            zIsUndoable = this.mCommandExecutor.isUndoable();
            zIsRedoable = this.mCommandExecutor.isRedoable();
        }
        Logger.d("checkIvUndoRedoUpdateState, isUndo " + zIsUndoable + "; isRedo: " + zIsRedoable);
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvUndo.setEnabled(zIsUndoable);
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvRedo.setEnabled(zIsRedoable);
        ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.editActivityIvUndo.setEnabled(zIsUndoable);
        ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.editActivityIvRedo.setEnabled(zIsRedoable);
    }

    @Override // com.zui.notes.main.widget.NotesEditText.TextChangeListener
    public String getNoteInfoUUID() {
        if (this.mNoteInfo == null) {
            return null;
        }
        return getNoteInfo().getUuid();
    }

    @Override // com.zui.notes.main.widget.NotesEditText.TextChangeListener
    public Long getNoteID() {
        return getNoteInfo().getId();
    }

    private void registerGotoRecentsReceiver() {
        if (this.mGotoRecentsReceiver == null) {
            GotoRecentsReceiver gotoRecentsReceiver = new GotoRecentsReceiver();
            this.mGotoRecentsReceiver = gotoRecentsReceiver;
            this.mContext.registerReceiver(gotoRecentsReceiver, new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
        }
    }

    private void unregisterGotoRecentsReceiver() {
        GotoRecentsReceiver gotoRecentsReceiver = this.mGotoRecentsReceiver;
        if (gotoRecentsReceiver != null) {
            this.mContext.unregisterReceiver(gotoRecentsReceiver);
            this.mGotoRecentsReceiver = null;
        }
    }

    private void registerShutDownReceiver() {
        if (this.mShutDownReceiver == null) {
            this.mShutDownReceiver = new ShutDownReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.ACTION_SHUTDOWN");
            this.mContext.registerReceiver(this.mShutDownReceiver, intentFilter);
        }
    }

    private void unregisterShutDownReceiver() {
        ShutDownReceiver shutDownReceiver = this.mShutDownReceiver;
        if (shutDownReceiver != null) {
            this.mContext.unregisterReceiver(shutDownReceiver);
            this.mShutDownReceiver = null;
        }
    }

    private void registerSaveNoteReceiver() {
        LiveDataBus.getInstance(Constants.ACTION_SAVE_DATA).observe(this, new Observer() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda29
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m185lambda$registerSaveNoteReceiver$77$comzuinotesmainhomePreviewFragment(obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$registerSaveNoteReceiver$77$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m185lambda$registerSaveNoteReceiver$77$comzuinotesmainhomePreviewFragment(Object obj) {
        NoteModeManager noteModeManager = this.mNoteModeManager;
        if (noteModeManager == null || noteModeManager.getMode() == NoteMode.SHOW) {
            return;
        }
        saveData();
    }

    private void registerPenClickReceiver() {
        if (this.mPenClickReceiver == null) {
            this.mPenClickReceiver = new PenClickReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(PenEventReceiver.ACTION_INPUT_DEVICE_CLICK_STATE_CHANGED);
            this.mContext.registerReceiver(this.mPenClickReceiver, intentFilter);
        }
    }

    private void unRegisterPenClickReceiver() {
        PenClickReceiver penClickReceiver = this.mPenClickReceiver;
        if (penClickReceiver != null) {
            this.mContext.unregisterReceiver(penClickReceiver);
            this.mPenClickReceiver = null;
        }
    }

    @Override // com.zui.notes.main.ui.viewmodel.VoiceViewModel.StopVoiceInterface
    public void stop(boolean z) {
        ((FragmentPreviewBinding) this.binding).editContent.setEnabled(true);
        if (this.mOnStopVoice != null) {
            Logger.d("stop ===> " + z);
            this.mOnStopVoice.onStopVoice(z);
        }
        this.isVoicing = false;
        if (!this.isEditActivity) {
            saveData();
        }
        if (FloatingViewUtils.getInstance().isCreatFloatWindow() && Utils.isWritingEnable(this.mContext)) {
            FloatingViewUtils.getInstance().setWritingEnable(true);
        }
    }

    public void setOnStopVoice(onStopRecordVoice onstoprecordvoice) {
        this.mOnStopVoice = onstoprecordvoice;
    }

    @Override // com.zui.notes.main.ui.viewmodel.GraffitiViewUtil.onCustomViewEmpty
    public void setCustomViewEmpty(boolean z) {
        this.mCustomEmpty = z;
        onCustomViewEmpty oncustomviewempty = this.mOnCustomViewEmpty;
        if (oncustomviewempty != null) {
            oncustomviewempty.setCustomViewEmpty(z);
        }
    }

    @Override // com.zui.notes.main.utils.KeyboardChangeListener.KeyboardListener
    public void onKeyboardChange(boolean z, int i) {
        Logger.i("onKeyboardChange isShow: " + z);
        if (z && ImeUtilsKt.hasIme(((FragmentPreviewBinding) this.binding).editContent)) {
            ((FragmentPreviewBinding) this.binding).editContent.setImeHeight(ImeUtilsKt.getImeHeight(((FragmentPreviewBinding) this.binding).editContent));
        }
        NoteModeManager noteModeManager = this.mNoteModeManager;
        if (noteModeManager == null || noteModeManager.getMode() == NoteMode.PEN) {
            return;
        }
        ((FragmentPreviewBinding) this.binding).editContent.setPadding(0, 0, 0, z ? 0 : this.editBottomHeight);
    }

    @Override // com.zui.notes.main.utils.DoublePointClickHelper.DoublePointClickListener
    public void onSingleClick() {
        Logger.d("onSingleClick.....");
        noteUndo();
    }

    @Override // com.zui.notes.main.utils.DoublePointClickHelper.DoublePointClickListener
    public boolean onDoubleClick() {
        Logger.d("onDoubleClick.....");
        noteRedo();
        return true;
    }

    public void onCustomViewEmpty(onCustomViewEmpty oncustomviewempty) {
        this.mOnCustomViewEmpty = oncustomviewempty;
    }

    private class SetImageSpanRunnable implements Runnable {
        private final Bitmap bitmap;
        private File file;

        private SetImageSpanRunnable(Bitmap bitmap, File file) {
            this.bitmap = bitmap;
            this.file = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            PreviewFragment.this.mLoadView.dismiss();
            if (ImageUtils.checkBitmap(this.bitmap)) {
                if (PreviewFragment.this.mNoteInfo == null) {
                    Logger.w("mNoteInfo is null");
                    PreviewFragment.this.setNoteInfo(new Note(true));
                }
                ImageSpan imageSpan = new ImageSpan(this.bitmap);
                imageSpan.setSizeType(ConfigManager.getInstance(MainApplication.getInstance().getApplicationContext()).getImageSpanSizeType());
                imageSpan.setPath(PreviewFragment.this.mNoteInfo.getImgFolder(), this.file.getName());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼\n");
                spannableStringBuilder.setSpan(imageSpan, 0, 1, 33);
                Selection selection = new Selection(((FragmentPreviewBinding) PreviewFragment.this.binding).editContent);
                Editable editableText = ((FragmentPreviewBinding) PreviewFragment.this.binding).editContent.getEditableText();
                if (editableText != null) {
                    if (!selection.isEmpty()) {
                        editableText.replace(selection.start(), selection.end(), spannableStringBuilder);
                        ((FragmentPreviewBinding) PreviewFragment.this.binding).editContent.setSelection(selection.start() + spannableStringBuilder.length());
                    } else if (selection.start() < 0) {
                        editableText.append((CharSequence) spannableStringBuilder);
                    } else {
                        insertImageSpan(imageSpan, spannableStringBuilder, selection, editableText);
                    }
                }
            }
        }

        /* JADX WARN: Code duplicated, block: B:41:0x00f2  */
        /* JADX WARN: Code duplicated, block: B:59:0x0140  */
        /* JADX WARN: Code duplicated, block: B:61:0x0145  */
        /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
        private void insertImageSpan(ImageSpan imageSpan, SpannableStringBuilder spannableStringBuilder, Selection selection, Editable editable) {
            int i;
            int iStart = selection.start();
            Layout layout = ((FragmentPreviewBinding) PreviewFragment.this.binding).editContent.getLayout();
            int selectionEnd = android.text.Selection.getSelectionEnd(editable);
            int lineForOffset = layout.getLineForOffset(selectionEnd);
            int lineStart = layout.getLineStart(lineForOffset);
            int lineEnd = layout.getLineEnd(lineForOffset);
            TodoSpan[] todoSpanArr = (TodoSpan[]) editable.getSpans(lineStart, lineEnd, TodoSpan.class);
            boolean z = false;
            boolean z2 = true;
            boolean z3 = todoSpanArr != null && todoSpanArr.length > 0;
            if (z3) {
                TodoSpan todoSpan = todoSpanArr[0];
                int spanStart = editable.getSpanStart(todoSpan);
                int spanEnd = editable.getSpanEnd(todoSpan);
                int i2 = spanEnd - 1;
                if (!Utils.isNextLineChar(editable.subSequence(i2, spanEnd).toString())) {
                    i2 = spanEnd;
                }
                ((FragmentPreviewBinding) PreviewFragment.this.binding).editContent.ignoreTextChanged = true;
                editable.insert(i2, Constants.NLINE_CHAR);
                todoSpan.resetSpanRange(editable, spanStart, spanEnd);
                i = i2 + 1;
            } else {
                int length = ((ImageSpan[]) editable.getSpans(lineStart, lineEnd, ImageSpan.class)).length;
                int lineCount = layout.getLineCount();
                if (length > 0) {
                    imageSpan.initShowSize();
                    if (layout.getWidth() - layout.getLineWidth(lineForOffset) <= imageSpan.getShowWidth()) {
                        z = true;
                    } else if (selectionEnd == lineStart) {
                        if (((ImageSpan[]) editable.getSpans(selectionEnd, selectionEnd + 1, ImageSpan.class))[0].getShowHeight() > imageSpan.getShowHeight()) {
                            z = true;
                        }
                    } else {
                        ImageSpan[] imageSpanArr = (ImageSpan[]) editable.getSpans(lineStart, selectionEnd, ImageSpan.class);
                        if (imageSpanArr.length <= 0 || imageSpanArr[0].getShowHeight() >= imageSpan.getShowHeight()) {
                            ImageSpan[] imageSpanArr2 = (ImageSpan[]) editable.getSpans(selectionEnd, selectionEnd + 1, ImageSpan.class);
                            if ((imageSpanArr2 != null && imageSpanArr2.length > 0) && imageSpanArr2[0].getShowHeight() > imageSpan.getShowHeight()) {
                                z = true;
                            }
                        } else {
                            z = true;
                        }
                    }
                } else if (((SpanClickListener[]) editable.getSpans(lineStart, lineEnd, SpanClickListener.class)).length > 0) {
                    z = true;
                } else if (lineEnd - lineStart == 1 && Utils.isNextLineChar(editable.subSequence(lineStart, lineEnd).toString())) {
                    iStart = lineStart;
                } else if (iStart != lineStart) {
                    editable.insert(iStart, Constants.NLINE_CHAR);
                    iStart++;
                }
                if (z) {
                    if (lineForOffset == lineCount - 1) {
                        lineEnd++;
                    }
                    editable.insert(lineEnd - 1, Constants.NLINE_CHAR);
                    i = lineEnd;
                } else {
                    if (length != 0) {
                        spannableStringBuilder.delete(1, 2);
                    }
                    i = iStart;
                }
                Logger.d("where:" + i);
                if (i <= 20000) {
                    editable.insert(i, spannableStringBuilder);
                    if (z2) {
                        ((FragmentPreviewBinding) PreviewFragment.this.binding).editContent.setSelection(i + spannableStringBuilder.length());
                    }
                }
            }
            z2 = z3;
            Logger.d("where:" + i);
            if (i <= 20000) {
                editable.insert(i, spannableStringBuilder);
                if (z2) {
                    ((FragmentPreviewBinding) PreviewFragment.this.binding).editContent.setSelection(i + spannableStringBuilder.length());
                }
            }
        }
    }

    private class SaveBigPicturePath implements Runnable {
        private final Bitmap bitmap;
        private File file;

        private SaveBigPicturePath(Bitmap bitmap, File file) {
            this.bitmap = bitmap;
            this.file = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(this.file.getPath());
            if (bitmapDecodeFile != null) {
                Logger.e("SaveBigPicturePath bitmap " + this.bitmap);
                Logger.i("SaveBigPicturePath bitmap width = " + this.bitmap.getWidth() + " ,originBitmap width = " + bitmapDecodeFile.getWidth());
                if (this.bitmap.getWidth() < bitmapDecodeFile.getWidth()) {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        this.bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                        Logger.i("SaveBigPicturePath success = " + FileHelper.writeFileFromIS(this.file, new ByteArrayInputStream(byteArrayOutputStream.toByteArray()), false));
                    } catch (Exception e) {
                        Logger.e("SaveBigPicturePath e = " + e.getMessage());
                    }
                }
            }
        }
    }

    public class GotoRecentsReceiver extends BroadcastReceiver {
        public GotoRecentsReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent.getAction()) && Constants.RECENT_KEY.equals(intent.getStringExtra(Constants.SYSTEM_DIALOG_REASON_KEY))) {
                Logger.i("GotoRecentsReceiver onReceive:: saveGraffiti");
                if (PreviewFragment.this.engineImplProxy != null) {
                    PreviewFragment.this.engineImplProxy.setContentChanged(true);
                }
                PreviewFragment.this.mNoteGraffitiHelper.saveOldEmptyGraffitiSpan(((FragmentPreviewBinding) PreviewFragment.this.binding).editContent, PreviewFragment.this.mCustomView, PreviewFragment.this.engineImplProxy, true, true);
            }
        }
    }

    public class ShutDownReceiver extends BroadcastReceiver {
        private ShutDownReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (!intent.getAction().equals("android.intent.action.ACTION_SHUTDOWN") || PreviewFragment.this.mNoteModeManager.getMode() == NoteMode.SHOW) {
                return;
            }
            PreviewFragment.this.saveData();
        }
    }

    public class PenClickReceiver extends BroadcastReceiver {
        private PenClickReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || intent.getExtras() == null) {
                return;
            }
            boolean zBooleanValue = ((Boolean) intent.getExtras().get(PenEventReceiver.BUNDLE_EXTRA_LONG_CLICK_STATE)).booleanValue();
            int iIntValue = ((Integer) intent.getExtras().get(PenEventReceiver.BUNDLE_EXTRA_KEYTIMES_STATE)).intValue();
            Logger.d("PenClickReceiver intent.getAction: " + intent.getAction() + ";  isLongClick: " + zBooleanValue + ";  keyTimesState: " + iIntValue);
            if (PenEventReceiver.ACTION_INPUT_DEVICE_CLICK_STATE_CHANGED.equals(intent.getAction()) && !zBooleanValue && iIntValue == 1 && PreviewFragment.this.getActivity() != null && PreviewFragment.this.getForegroundActivity().contains(PreviewFragment.this.getActivity().getLocalClassName())) {
                PreviewFragment.this.brushShortcuts();
            }
        }
    }

    public void refreshTuYa(boolean z) {
        if (this.mModeNight == z || this.mCustomView.getVisibility() != 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.mCustomView.getLayoutParams();
        if (z) {
            layoutParams.height = this.mCustomView.getHeight() + 1;
        } else {
            layoutParams.height = this.mCustomView.getHeight() - 1;
        }
        this.engineImplProxy.openPart(this.mCustomView, getContentId(), this.currentPartId);
        this.mCustomView.setLayoutParams(layoutParams);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        MessageDialog messageDialog;
        super.onConfigurationChanged(configuration);
        NoteGraffitiHelper noteGraffitiHelper = this.mNoteGraffitiHelper;
        if (noteGraffitiHelper != null) {
            noteGraffitiHelper.updateInfo(((FragmentPreviewBinding) this.binding).scrollView, ((FragmentPreviewBinding) this.binding).editContent, this.engineImplProxy, this.mGraffitiViewUtilMap);
        }
        if (!com.zui.notes.main.utils.DeviceUtils.isRegionRow() && (messageDialog = this.mNetWorkDialog) != null && messageDialog.isShowing() && ConfigManager.getInstance(getActivity()).getCtaDialogShow() != 2) {
            this.mNetWorkDialog.dismiss();
            this.mNetWorkDialog = null;
            showNetworkPremissionDialog();
        }
        dismissSelectPop();
        this.engineImplProxy.clearSelection(this.mCustomView);
        this.isConfigChanged = true;
        Logger.d("PreviewFragment onConfigurationChanged newConfig ");
        boolean zIsModeNight = ModeNightUtils.isModeNight();
        Logger.d("modeNight: " + zIsModeNight + " ,mModeNight: " + this.mModeNight + " ,visibility: " + this.mCustomView.getVisibility());
        if (this.mModeNight != zIsModeNight && this.mCustomView.getVisibility() == 8) {
            this.isRefreshNoteWhenSelect = true;
        }
        if (this.mNoteGraffitiHelper != null && this.mModeNight != zIsModeNight) {
            this.mCommandExecutor.reset();
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvUndo.setEnabled(this.mCommandExecutor.isUndoable());
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvRedo.setEnabled(this.mCommandExecutor.isRedoable());
            boolean z = (getActivity() instanceof EditActivity) && ((EditActivity) getActivity()).isScreenOff();
            Logger.i("mode night config change start reCreate and reOpen graffiti: isInEditScreenOff = " + z);
            if (!z) {
                if (((FragmentPreviewBinding) this.binding).editContent != null) {
                    NoteGraffitiHelper.getInstance().setCachedEditTextLayout(((FragmentPreviewBinding) this.binding).editContent.getLayout());
                }
                this.graffitiReopenHandler.removeCallbacksAndMessages(null);
                this.graffitiReopenHandler.postDelayed(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda56
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.onReOpenPartByNightModeChanged();
                    }
                }, 0L);
            }
        }
        PicLongClickPop picLongClickPop = this.mPicLongClickPop;
        if (picLongClickPop != null) {
            picLongClickPop.mPopupMenu.dismiss();
            this.mPicLongClickPop.dismiss();
        }
        this.mModeNight = zIsModeNight;
        MessageDialog messageDialog2 = this.mAutoShapeDialog;
        if (messageDialog2 != null && messageDialog2.isShowing()) {
            this.mAutoShapeDialog.dismiss();
            showAutoShapeGuideMessageDialog();
        }
        for (SdkCustomView sdkCustomView : this.engineImplProxy.getOpenedViewMap().values()) {
            if (sdkCustomView != null && sdkCustomView.getVisibility() == 0) {
                sdkCustomView.notifyConfigurationChanged();
            }
        }
        ViewGroup.LayoutParams layoutParams = this.layoutParams;
        if (layoutParams != null) {
            layoutParams.height = getResources().getDimensionPixelOffset(R.dimen.dp_70);
        }
        this.mPopupViewUtils.dismissPop();
        this.mVoiceClickListener.dismissVoicePop();
        this.screenWidth = this.mContext.getResources().getDisplayMetrics().widthPixels;
        this.screenHeight = this.mContext.getResources().getDisplayMetrics().heightPixels;
        FloatingViewUtils.getInstance().setContext(getActivity());
        refreshFloatPosition();
        if (this.titileDisplayView == null && ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleEditName != null) {
            this.titileDisplayView = ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleEditName;
        }
        setDarkModeOrBrightMode();
        initEditBottom();
        if (getForegroundActivity().contains("EditActivity")) {
            if (com.zui.notes.main.utils.DeviceUtils.isOrientationLand(getActivity())) {
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.fullScreen.setVisibility(0);
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.backMain.setVisibility(8);
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.fullScreen.setImageDrawable(getThemeContext().getDrawable(R.drawable.drawable_zoom_out));
            } else {
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.fullScreen.setVisibility(4);
                setBackMainAutoVisible();
            }
        }
        if (getResources().getConfiguration().orientation == 1) {
            if (ScreenUtils.isPad(this.mContext) && (this.mNoteModeManager.getMode() == NoteMode.EDIT || this.mNoteModeManager.getMode() == NoteMode.ADD)) {
                setBottomEditBarShow(0);
            } else {
                setBottomEditBarShow(8);
            }
            hideEditBottomBarFloat();
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.getRoot().setVisibility(8);
        } else {
            if (ScreenUtils.isPad(this.mContext) && (this.mNoteModeManager.getMode() == NoteMode.EDIT || this.mNoteModeManager.getMode() == NoteMode.ADD || this.mNoteModeManager.getMode() == NoteMode.ISIMGSPANDRAG)) {
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.getRoot().setVisibility(0);
            } else {
                ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.getRoot().setVisibility(8);
            }
            setBottomEditBarShow(8);
        }
        if (this.mLastOrientation != configuration.orientation) {
            ((FragmentPreviewBinding) this.binding).editContent.resetToOriginalMinHeight();
            if (ImeUtilsKt.hasIme(((FragmentPreviewBinding) this.binding).editContent)) {
                ((FragmentPreviewBinding) this.binding).editContent.post(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda40
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m178lambda$onConfigurationChanged$78$comzuinotesmainhomePreviewFragment();
                    }
                });
            }
            this.mLastOrientation = configuration.orientation;
            ((FragmentPreviewBinding) this.binding).scrollView.setOrientationChanged(true);
        }
        if (!ScreenUtils.isPad(this.mContext) && this.mNoteModeManager.getMode() != NoteMode.SHOW) {
            if (this.mNoteModeManager.getMode() != NoteMode.PEN) {
                ((FragmentPreviewBinding) this.binding).editBottomBarPhone.getRoot().setVisibility(0);
                setEditLayoutActionBarVisible(8);
            }
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.getRoot().setVisibility(0);
        }
        if (this.isVoicing) {
            setBottomEditBarShow(8);
            hideEditBottomBarFloat();
        }
        updateTitileVisibility();
        setScrollViewMargin();
        setTitlePadding();
        if (!this.isEditActivity) {
            resetBackMainAndFullScreen();
        }
        ((FragmentPreviewBinding) this.binding).scrollView.post(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda41
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m179lambda$onConfigurationChanged$79$comzuinotesmainhomePreviewFragment();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onConfigurationChanged$78$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m178lambda$onConfigurationChanged$78$comzuinotesmainhomePreviewFragment() {
        ((FragmentPreviewBinding) this.binding).editContent.resetToAdaptedMinHeight();
        if (getActivity() != null) {
            if (((FragmentPreviewBinding) this.binding).editContent.isFocused() && !ImeUtilsKt.hasIme(((FragmentPreviewBinding) this.binding).editContent)) {
                ImeUtilsKt.showIme(this, ((FragmentPreviewBinding) this.binding).editContent);
            } else {
                if (!((FragmentPreviewBinding) this.binding).noteTitle.isFocused() || ImeUtilsKt.hasIme(((FragmentPreviewBinding) this.binding).noteTitle)) {
                    return;
                }
                ImeUtilsKt.showIme(this, ((FragmentPreviewBinding) this.binding).noteTitle);
            }
        }
    }

    /* JADX INFO: renamed from: lambda$onConfigurationChanged$79$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m179lambda$onConfigurationChanged$79$comzuinotesmainhomePreviewFragment() {
        ((FragmentPreviewBinding) this.binding).editContent.setMinimumHeight(((FragmentPreviewBinding) this.binding).scrollView.getHeight());
    }

    private void setScrollViewMargin() {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) ((FragmentPreviewBinding) this.binding).scrollView.getLayoutParams();
        marginLayoutParams.setMarginStart(getResources().getDimensionPixelSize(R.dimen.notes_horizontal_margin));
        marginLayoutParams.setMarginEnd(getResources().getDimensionPixelSize(R.dimen.notes_horizontal_margin_end));
        ((FragmentPreviewBinding) this.binding).scrollView.setLayoutParams(marginLayoutParams);
    }

    private void setTitlePadding() {
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.notes_horizontal_margin);
        ((FragmentPreviewBinding) this.binding).noteTitle.setPadding(dimensionPixelSize, ((FragmentPreviewBinding) this.binding).noteTitle.getPaddingTop(), dimensionPixelSize, ((FragmentPreviewBinding) this.binding).noteTitle.getPaddingBottom());
    }

    public void refreshFloatPosition() {
        boolean zIsLargeScreenMode = getActivity() != null ? ScreenUtils.isLargeScreenMode(getActivity()) : false;
        if (FloatingViewUtils.getInstance().isCreatFloatWindow()) {
            FloatingViewUtils.getInstance().setContext(getActivity());
            Logger.d("onConfigurationChanged largeScreenMode:" + zIsLargeScreenMode + " ;isPadMode:" + this.isPadMode + "  screenWidth " + this.screenWidth + " currentScreenWidth:" + this.currentScreenWidth);
            boolean z = this.isPadMode;
            if (z != zIsLargeScreenMode || (this.currentScreenWidth != this.screenWidth && zIsLargeScreenMode)) {
                this.currentScreenWidth = this.screenWidth;
                Logger.d("refreshFloatPosition ,need reInit floatingview");
                FloatingViewUtils.getInstance().unInit();
                if (this.mCustomView != null) {
                    setFloatViewUtils(zIsLargeScreenMode);
                }
                this.isPadMode = zIsLargeScreenMode;
            } else if (z) {
                FloatingViewUtils.getInstance().updateViewPosition(true);
            } else {
                FloatingViewUtils.getInstance().updateToolbarWidth(this.screenWidth);
            }
            Logger.d("onConfigurationChanged isPadMode:" + this.isPadMode);
            return;
        }
        if (this.isPadMode != zIsLargeScreenMode) {
            FloatingViewUtils.getInstance().unInit();
            this.isPadMode = zIsLargeScreenMode;
        }
    }

    private void changeTitleEditUndoRedoImg() {
        NoteModeManager noteModeManager = this.mNoteModeManager;
        if (noteModeManager == null) {
            return;
        }
        if (noteModeManager.getMode() != NoteMode.T_MODE) {
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvUndo.setVisibility(0);
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvRedo.setVisibility(0);
        }
        if (this.mNoteModeManager.getMode() == NoteMode.T_MODE) {
            Logger.d("T_MODE hide button");
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvUndo.setVisibility(4);
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvRedo.setVisibility(4);
        } else {
            Logger.d("button show drawable_undo");
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvUndo.setImageDrawable(getThemeContext().getDrawable(R.drawable.drawable_undo));
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvRedo.setImageDrawable(getThemeContext().getDrawable(R.drawable.drawable_redo));
        }
    }

    private void setDarkModeOrBrightMode() {
        Note note;
        resetTodoSpanColor();
        resetVoiceLayoutColor();
        ((FragmentPreviewBinding) this.binding).svEditContent.setBackgroundColor(getThemeContext().getResources().getColor(R.color.edit_activity_background));
        ((FragmentPreviewBinding) this.binding).emptyPreview.setTextColor(getThemeContext().getResources().getColor(R.color.empty_preview));
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.getRoot().setBackgroundColor(getThemeContext().getResources().getColor(R.color.edit_activity_background));
        if (!this.isEditActivity) {
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.fullScreen.setImageDrawable(getThemeContext().getDrawable(Boolean.TRUE.equals(this.mainViewModel.isNoteFUllScreen().getValue()) ? R.drawable.drawable_zoom_out : R.drawable.drawable_zoom_in));
        }
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.backMain.setImageDrawable(getThemeContext().getDrawable(R.drawable.ic_ab_back_zui));
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleShowDate.setTextColor(getThemeContext().getResources().getColor(R.color.title_text_black_color));
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleShowTime.setTextColor(getThemeContext().getResources().getColor(R.color.edit_activity_tv_date_text_color));
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.ivTitleShowShare.setImageDrawable(getThemeContext().getDrawable(R.drawable.icon_share_note));
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleEditName.setTextColor(getThemeContext().getResources().getColor(R.color.title_text_black_color));
        checkTitleEditFinishState();
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.getRoot().setBackgroundColor(getThemeContext().getResources().getColor(R.color.edit_activity_background));
        changeTitleEditUndoRedoImg();
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvPic.setImageDrawable(getThemeContext().getDrawable(R.drawable.iv_edit_activity_pic));
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvCheck.setImageDrawable(getThemeContext().getDrawable(R.drawable.iv_edit_activity_radio));
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvVoice.setImageDrawable(getThemeContext().getDrawable(R.drawable.iv_edit_activity_voice));
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.editActivityIvPen.setImageDrawable(getThemeContext().getDrawable(R.drawable.ic_graffiti));
        ((FragmentPreviewBinding) this.binding).noteTitle.setBackgroundColor(getThemeContext().getResources().getColor(R.color.edit_activity_background));
        ((FragmentPreviewBinding) this.binding).noteTitle.setTextColor(getThemeContext().getResources().getColor(R.color.edit_title_text_color));
        ((FragmentPreviewBinding) this.binding).noteTitle.setHintTextColor(getThemeContext().getResources().getColor(R.color.edit_title_text_color));
        ((FragmentPreviewBinding) this.binding).noteTitle.setHighlightColor(getThemeContext().getResources().getColor(R.color.text_selection_zui));
        ((FragmentPreviewBinding) this.binding).aiNoteVoiceDuration.setTextColor(getThemeContext().getResources().getColor(R.color.item_title_text_color));
        ((FragmentPreviewBinding) this.binding).aiNoteDividerLine.setBackgroundColor(getThemeContext().getResources().getColor(R.color.list_item_line));
        ((FragmentPreviewBinding) this.binding).aiNoteTitle.setTextColor(getThemeContext().getResources().getColor(R.color.item_title_text_color));
        if (this.isAiNoteType && (note = this.mNoteInfo) != null) {
            dealAiVoiceImage(note.getAiNotesVoicePicture());
        }
        ((FragmentPreviewBinding) this.binding).editContent.setTextColor(getThemeContext().getResources().getColor(R.color.edit_content_text_color));
        ((FragmentPreviewBinding) this.binding).editContent.setHintTextColor(getThemeContext().getResources().getColor(R.color.note_hint_text_color));
        ((FragmentPreviewBinding) this.binding).editContent.setHighlightColor(getThemeContext().getResources().getColor(R.color.text_selection_zui));
        ((FragmentPreviewBinding) this.binding).editBottomBarPhone.getRoot().setBackgroundColor(getThemeContext().getResources().getColor(R.color.edit_activity_background));
        ((FragmentPreviewBinding) this.binding).editBottomBarPhone.editActivityIvPic.setImageDrawable(getThemeContext().getDrawable(R.drawable.iv_edit_activity_pic));
        ((FragmentPreviewBinding) this.binding).editBottomBarPhone.editActivityIvCheck.setImageDrawable(getThemeContext().getDrawable(R.drawable.iv_edit_activity_radio));
        ((FragmentPreviewBinding) this.binding).editBottomBarPhone.editActivityIvVoice.setImageDrawable(getThemeContext().getDrawable(R.drawable.iv_edit_activity_voice));
        ((FragmentPreviewBinding) this.binding).editBottomBarPhone.editActivityIvPen.setImageDrawable(getThemeContext().getDrawable(R.drawable.ic_graffiti));
        ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.getRoot().setBackgroundColor(getThemeContext().getResources().getColor(R.color.edit_activity_background));
        ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.editActivityIvUndo.setImageDrawable(getThemeContext().getDrawable(R.drawable.drawable_undo));
        ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.editActivityIvRedo.setImageDrawable(getThemeContext().getDrawable(R.drawable.drawable_redo));
        ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.editActivityIvPic.setImageDrawable(getThemeContext().getDrawable(R.drawable.iv_edit_activity_pic));
        ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.editActivityIvCheck.setImageDrawable(getThemeContext().getDrawable(R.drawable.iv_edit_activity_radio));
        ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.editActivityIvVoice.setImageDrawable(getThemeContext().getDrawable(R.drawable.iv_edit_activity_voice));
        ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.editActivityIvPen.setImageDrawable(getThemeContext().getDrawable(R.drawable.ic_graffiti));
        this.layoutRubber.setBackground(getResources().getDrawable(R.drawable.popup_background));
        this.rubberSizeSmall.setBackground(getResources().getDrawable(R.drawable.rubber_very_small_size_check));
        this.rubberSizeMiddle.setBackground(getResources().getDrawable(R.drawable.rubber_small_size_check));
        this.rubberSizeLarge.setBackground(getResources().getDrawable(R.drawable.rubber_middle_size_check));
        this.rubberSizeExtralarge.setBackground(getResources().getDrawable(R.drawable.rubber_big_size_check));
        this.viewClear.setBackground(getResources().getDrawable(R.color.clear_line_color));
        this.rubberTypePoint.setBackground(getResources().getDrawable(R.drawable.rubber_pen_ischeck1));
        this.rubberTypeLine.setBackground(getResources().getDrawable(R.drawable.rubber_pen_ischeck2));
        this.rubberTypeAll.setBackground(getResources().getDrawable(R.drawable.rubber3));
        this.layoutRubber.setBackground(getThemeContext().getResources().getDrawable(R.drawable.popup_background));
        this.rubberSizeSmall.setBackground(getThemeContext().getResources().getDrawable(R.drawable.rubber_very_small_size_check));
        this.rubberSizeMiddle.setBackground(getThemeContext().getResources().getDrawable(R.drawable.rubber_small_size_check));
        this.rubberSizeLarge.setBackground(getThemeContext().getResources().getDrawable(R.drawable.rubber_middle_size_check));
        this.rubberSizeExtralarge.setBackground(getThemeContext().getResources().getDrawable(R.drawable.rubber_big_size_check));
        this.viewClear.setBackground(getThemeContext().getResources().getDrawable(R.color.clear_line_color));
        this.rubberTypePoint.setBackground(getThemeContext().getResources().getDrawable(R.drawable.rubber_pen_ischeck1));
        this.rubberTypeLine.setBackground(getThemeContext().getResources().getDrawable(R.drawable.rubber_pen_ischeck2));
        this.rubberTypeAll.setBackground(getThemeContext().getResources().getDrawable(R.drawable.rubber3));
        this.layoutDisk.setBackground(getResources().getDrawable(R.drawable.popup_background));
        this.colorLine.setBackground(getResources().getDrawable(R.color.clear_line_color));
        this.layoutDisk.setBackground(getThemeContext().getResources().getDrawable(R.drawable.popup_background));
        this.colorLine.setBackground(getThemeContext().getResources().getDrawable(R.color.clear_line_color));
        this.layoutSwitch.setBackground(getResources().getDrawable(R.drawable.popup_background));
        this.switchTitle.setTextColor(getResources().getColor(R.color.voice_view_text));
        this.layoutSwitch.setBackground(getThemeContext().getResources().getDrawable(R.drawable.popup_background));
        this.switchTitle.setTextColor(getThemeContext().getResources().getColor(R.color.voice_view_text));
        for (SdkCustomView sdkCustomView : this.mCustomViews) {
            if (!FastClickUtil.isInTestState()) {
                sdkCustomView.setBackgroundColor(getThemeContext().getResources().getColor(R.color.graffiti_board_bg_no_alpha_color));
            }
        }
    }

    private void updateFloatToolState() {
        SdkCustomView sdkCustomView = this.mCustomView;
        if (sdkCustomView == null) {
            Logger.e("customView is null.");
            return;
        }
        if (this.mNoteInfo != null) {
            if (this.penColorId != 0) {
                setFloatBarDarkModeOrBrightMode();
            }
            this.mCustomView.post(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda51
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m216lambda$updateFloatToolState$80$comzuinotesmainhomePreviewFragment();
                }
            });
            if (this.mNoteInfo.getPenColor() == 0 || this.mNoteInfo.getWaterPenColor() == 0 || this.mNoteInfo.getAutoShapeColor() == 0 || this.penColorId == 0) {
                return;
            }
            int i = this.mFloatBarMenuFlag;
            if (i == 4 && this.mAutoShape) {
                updateToolBarColor(this.autoShapeColorId);
                this.mAutoShapeColor = getResources().getString(this.autoShapeColorId);
                this.mCustomView.post(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda52
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m217lambda$updateFloatToolState$81$comzuinotesmainhomePreviewFragment();
                    }
                });
                return;
            } else {
                if (i == 1) {
                    this.mCustomView.post(new PreviewFragment$$ExternalSyntheticLambda57(this));
                    return;
                }
                return;
            }
        }
        sdkCustomView.post(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment$$ExternalSyntheticLambda53
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m218lambda$updateFloatToolState$82$comzuinotesmainhomePreviewFragment();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$updateFloatToolState$80$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m216lambda$updateFloatToolState$80$comzuinotesmainhomePreviewFragment() {
        if (this.mNoteInfo != null) {
            FloatingViewUtils.getInstance().setDarkModeOrBrightMode(this.mNoteInfo.getPenType(), this.mNoteInfo.getPenColor(), this.mNoteInfo.getWaterPenColor(), this.mNoteInfo.getAutoShapeColor(), this.mFloatBarMenuFlag, (int) this.mNoteInfo.getRubberType());
        }
    }

    /* JADX INFO: renamed from: lambda$updateFloatToolState$81$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m217lambda$updateFloatToolState$81$comzuinotesmainhomePreviewFragment() {
        setPenStyle(this.mAutoShapeColor, this.mAutoShapePenSize);
    }

    /* JADX INFO: renamed from: lambda$updateFloatToolState$82$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m218lambda$updateFloatToolState$82$comzuinotesmainhomePreviewFragment() {
        FloatingViewUtils.getInstance().setDarkModeOrBrightMode(this.mPenType, this.mPenColorId, this.mWaterPenColorId, this.mAutoShapeColorId, this.mFloatBarMenuFlag, this.mRubberType);
    }

    public void emptyPreview(boolean z) {
        ((FragmentPreviewBinding) this.binding).emptyPreview.setVisibility(z ? 0 : 8);
    }

    public void addContentData(String str) {
        ((FragmentPreviewBinding) this.binding).editContent.append(str);
    }

    public static boolean getTalkBackState() {
        AccessibilityManager accessibilityManager = (AccessibilityManager) Utils.getContext().getSystemService("accessibility");
        if (accessibilityManager != null) {
            return accessibilityManager.isTouchExplorationEnabled();
        }
        return false;
    }

    public String getForegroundActivity() {
        ActivityManager activityManager;
        List<ActivityManager.RunningTaskInfo> runningTasks;
        if (getActivity() == null || (activityManager = (ActivityManager) this.mContext.getSystemService("activity")) == null || (runningTasks = activityManager.getRunningTasks(1)) == null || runningTasks.size() <= 0) {
            return "EmptyActivity";
        }
        ComponentName componentName = runningTasks.get(0).topActivity;
        if (componentName == null) {
            Logger.d("componentName is null");
            return this.isEditActivity ? "EditActivity" : "MainActivity";
        }
        Logger.d("componentName: " + componentName.getClassName());
        return componentName.getClassName();
    }

    public void brushShortcuts() {
        isEnterRubber(!FloatingViewUtils.getInstance().isRubberFlag());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void isEnterRubber(boolean z) {
        HashMap<String, String> map = new HashMap<>();
        fingerOrPen(map);
        Logger.d("engineImplProxy: " + this.engineImplProxy);
        if (z) {
            Logger.d("penFlag: " + FloatingViewUtils.getInstance().isPenFlag() + ";  rubberFlag: " + FloatingViewUtils.getInstance().isRubberFlag());
            if (!FloatingViewUtils.getInstance().isPenFlag() || FloatingViewUtils.getInstance().isRubberFlag()) {
                return;
            }
            this.mFloatBarMenuFlag = 2;
            if (this.mRubberType == R.id.rubber_type_point) {
                setRadioBtnEnable(this.rgRubberSize, true);
                this.rgRubberSize.setAlpha(1.0f);
                this.mRubberType = R.id.rubber_type_point;
                this.engineImplProxy.setEraserSize(this.mCustomView, this.mRubberSize);
                this.rgRubberSize.check(this.mRubberSize);
                FloatingViewUtils.getInstance().setRubberBackground(getThemeContext().getDrawable(R.drawable.rubber_pen_ischeck1));
            } else if (this.mRubberType == R.id.rubber_type_line) {
                FloatingViewUtils.getInstance().setRubberBackground(getThemeContext().getDrawable(R.drawable.rubber_pen_ischeck2));
                setRadioBtnEnable(this.rgRubberSize, false);
                this.rgRubberSize.setAlpha(0.2f);
                this.engineImplProxy.setEraserLineMode(this.mCustomView, this.mRubberSize);
            }
            this.engineImplProxy.setPenType(false, this.mCustomView, DoodlePaint.InputType.ERASER);
            Logger.d("enterRubbergetDoodleType: " + this.engineImplProxy.getDoodleType(this.mCustomView));
            if (this.engineImplProxy.getDoodleType(this.mCustomView) == PointerTool.ERASER) {
                FloatingViewUtils.getInstance().selectToolbar(R.id.toolbar_rubber);
                setEraserCheckedChangeListener();
            }
            map.put("state", "2");
        } else {
            Logger.d("penFlag: " + FloatingViewUtils.getInstance().isPenFlag() + ";  rubberFlag: " + FloatingViewUtils.getInstance().isRubberFlag());
            if (!FloatingViewUtils.getInstance().isRubberFlag() || FloatingViewUtils.getInstance().isPenFlag()) {
                return;
            }
            this.mFloatBarMenuFlag = 1;
            if (this.mPenType == 0) {
                this.engineImplProxy.setPenType(false, this.mCustomView, DoodlePaint.InputType.PEN);
                String string = getResources().getString(this.penColorId);
                this.mPenColor = string;
                setPenStyle(string, this.mPenSize);
                this.mNoteInfo.setPenColor(this.penColorId);
                this.mNoteInfo.setPenSize(this.mPenSize);
                updateToolBarColor(this.penColorId);
            } else {
                this.engineImplProxy.setPenType(false, this.mCustomView, DoodlePaint.InputType.HIGHLIGHTER);
                String string2 = getResources().getString(this.waterPenColorId);
                this.mWaterPenColor = string2;
                setPenStyle(string2, this.mWaterPenSize);
                setHighLighterPenStyle(this.mWaterPenColor, this.mWaterPenSize);
                this.mNoteInfo.setWaterPenColor(this.waterPenColorId);
                if (this.mWaterPenSize == 0) {
                    this.mWaterPenSize = R.id.pen_size_middle;
                }
                this.mNoteInfo.setWaterPenSize(this.mWaterPenSize);
                updateToolBarColor(this.waterPenColorId);
            }
            Logger.d("enterPen getDoodleType : " + this.engineImplProxy.getDoodleType(this.mCustomView));
            if (this.engineImplProxy.getDoodleType(this.mCustomView) == PointerTool.PEN || this.engineImplProxy.getDoodleType(this.mCustomView) == PointerTool.HIGHLIGHTER) {
                FloatingViewUtils.getInstance().selectToolbar(R.id.toolbar_pen);
                setPenCheckedChangeListener();
            }
            map.put("state", "1");
        }
        if (this.mPopupViewUtils.isPoupShow()) {
            this.mPopupViewUtils.dismissPop();
        }
        UeAnalyze.getInstance().onAppEvent("ZSL106", map);
        Logger.d("UeAnalyze ZSL106 switchRubber: " + map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fingerOrPen(HashMap<String, String> map) {
        if (!this.mNoteModeManager.getStylusPenType()) {
            map.put("trigger", "1");
            map.put("sn", NoteBigDataEvent.PEN_NA);
            map.put("name", NoteBigDataEvent.PEN_NA);
        } else {
            map.put("trigger", "2");
            map.put("sn", (String) SPUtils.get(ApplicationContext.context, Constants.PEN_SN, "sn"));
            map.put("name", Constants.PEN_NAME);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBottomEditBarShow(int i) {
        Logger.i("setBottomEditBarShow:: " + i);
        ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.getRoot().setVisibility(i);
    }

    public void setScreenLockCreateFinshListener(screenLockCreateFinshListener screenlockcreatefinshlistener) {
        this.screenLockCreateFinshListener = screenlockcreatefinshlistener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initHoverStateListener() {
        SdkCustomView sdkCustomView = this.mCustomView;
        if (sdkCustomView != null) {
            sdkCustomView.setOnHoverListener(new View.OnHoverListener() { // from class: com.zui.notes.main.home.PreviewFragment.16
                @Override // android.view.View.OnHoverListener
                public boolean onHover(View view, MotionEvent motionEvent) {
                    int action = motionEvent.getAction();
                    int buttonState = motionEvent.getButtonState();
                    Logger.d("motionEvent.getAction(): " + action + "; motionEvent.getButtonState(): " + buttonState);
                    if (action != 7) {
                        if (action == 10 && buttonState == 0 && PreviewFragment.this.isQuicktoRubber) {
                            PreviewFragment.this.isQuicktoRubber = false;
                            PreviewFragment.this.isEnterRubber(false);
                        }
                    } else if (buttonState != 32 || PreviewFragment.this.isQuicktoRubber) {
                        if (buttonState == 0 && PreviewFragment.this.isQuicktoRubber) {
                            PreviewFragment.this.isQuicktoRubber = false;
                            PreviewFragment.this.isEnterRubber(false);
                        }
                    } else {
                        PreviewFragment.this.isQuicktoRubber = true;
                        PreviewFragment.this.isEnterRubber(true);
                    }
                    return false;
                }
            });
        }
    }

    void checkTitleEditFinishState() {
        Editable text = ((FragmentPreviewBinding) this.binding).editContent.getText();
        String string = ((FragmentPreviewBinding) this.binding).noteTitle.getText().toString();
        boolean z = false;
        TodoSpan[] todoSpanArr = new TodoSpan[0];
        boolean z2 = !text.toString().trim().isEmpty();
        boolean z3 = (!z2 && string.trim().isEmpty() && ((todoSpanArr = (TodoSpan[]) text.getSpans(0, text.length(), TodoSpan.class)) == null || todoSpanArr.length == 0)) ? false : true;
        Logger.d("checkTitleEditFinishState :: content : " + z2 + "; title : " + (!string.trim().isEmpty()) + "; spans : " + Arrays.toString(todoSpanArr) + "; spans.length : " + todoSpanArr.length);
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleEditFinish.setEnabled(z3);
        if ((getActivity() instanceof EditActivity) && ((EditActivity) getActivity()).isScreenOff()) {
            z = true;
        }
        if (z) {
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleEditFinish.setTextColor(getThemeContext().getResources().getColor(R.color.title_tv_cancel_text_color_enabled_night));
        } else {
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleEditFinish.setTextColor(getThemeContext().getResources().getColor(R.color.edit_title_text_color_u));
        }
        ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.tvTitleEditFinish.setAlpha(z3 ? 1.0f : 0.4f);
    }

    public void resetVoiceLayoutColor() {
        ((FragmentPreviewBinding) this.binding).editActivityBottomRecordVoice.resetColor();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        Uri data;
        super.onActivityResult(i, i2, intent);
        Logger.d("requestCode = " + i + "resultCode = " + i2);
        if (i2 != -1) {
            Logger.e("onActivityResult resultCode is not ok ,code is = " + i2);
        } else if (i == 2000) {
            Uri uriFromFile = Uri.fromFile(new File(Utils.getStringFromSharedPreferences(Constants.KEY_TAKE_PICTURE_FILE, null)));
            if (uriFromFile != null) {
                insertImage(uriFromFile);
            } else {
                Logger.e("get uri from sharedPreperences is null");
            }
            focusEditText(((FragmentPreviewBinding) this.binding).editContent, true);
            LinearLayout root = ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.getRoot();
            LinearLayout root2 = ((FragmentPreviewBinding) this.binding).editBottomBarPortrait.getRoot();
            if (com.zui.notes.main.utils.DeviceUtils.isOrientationLand(getActivity())) {
                root.setVisibility(0);
            } else {
                root2.setVisibility(0);
            }
        } else if (i == 2001 && intent != null && (data = intent.getData()) != null) {
            insertImage(data);
            HashMap map = new HashMap();
            UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO120, map);
            Logger.d("notesBigData zno120 insertImg: " + map);
        }
        if (i == 2002) {
            if (Environment.isExternalStorageManager()) {
                doPick();
            } else {
                showToastByActivity(R.string.pls_open_permission);
            }
        }
    }

    public void setSyncDeleteFromOther(boolean z) {
        this.syncDeleteFromOther = z;
    }

    private void hitSpan(String str) {
        if (str == null) {
            Logger.e("partId must not be null!!!");
            return;
        }
        SdkCustomView openedViewById = this.engineImplProxy.getOpenedViewById(str);
        if (openedViewById == null) {
            Logger.e("hit span sdkCustomView is null...");
        } else {
            openedViewById.edgeLineDisplay(true, true);
            ((FragmentPreviewBinding) this.binding).rlContainer.setCustomView(openedViewById);
        }
    }

    /* JADX INFO: renamed from: lambda$new$83$com-zui-notes-main-home-PreviewFragment, reason: not valid java name */
    /* synthetic */ void m176lambda$new$83$comzuinotesmainhomePreviewFragment(boolean z) {
        Logger.i("onContentScrollOpenGraffitiView needOpenUpView=" + z);
        if (this.mCustomView == null) {
            Logger.i("onContentScrollOpenGraffitiView current graffiti view is null.");
        } else {
            Logger.i("onContentScrollOpenGraffitiView mCustomView=" + this.mCustomView.hashCode() + " currentPartId=" + this.mCustomView.getEmptyGraffitiSpan().getPartId());
            NoteGraffitiHelper.getInstance().openUpAndDownGraffitiViewByCurrent(this.mCustomView.getEmptyGraffitiSpan());
        }
    }

    private void releasePreSdkCustomViews() {
        Logger.i("releasePreSdkCustomViews---");
        this.mCustomView = null;
        ((FragmentPreviewBinding) this.binding).scrollView.setCustomView(null);
        this.engineImplProxy.clearMenuItemListener();
        Note note = this.mNoteInfo;
        if (note != null) {
            this.engineImplProxy.createPackage(note);
        }
        this.engineImplProxy.getAvailableViews().clear();
        this.mGraffitiViewUtilMap.clear();
        for (SdkCustomView sdkCustomView : this.mCustomViews) {
            sdkCustomView.setEngine(null);
            sdkCustomView.setEmptyGraffitiSpan(null);
            ((FragmentPreviewBinding) this.binding).rlContainer.removeView(sdkCustomView);
            Logger.i("remove SdkCustomView -> " + sdkCustomView.hashCode());
        }
        this.mCustomViews.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onReOpenPartByNightModeChanged() {
        Logger.i("onReOpenPartByNightModeChanged---");
        SdkCustomView sdkCustomView = this.mCustomView;
        if (sdkCustomView != null && sdkCustomView.getEmptyGraffitiSpan() != null) {
            this.currentPartId = this.mCustomView.getEmptyGraffitiSpan().getPartId();
            Logger.i("currentPartId = " + this.currentPartId);
        }
        if (this.engineImplProxy == null) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.engineImplProxy.getOpenedViewMap().keySet());
        releasePreSdkCustomViews();
        initSdkCustomViews();
        this.engineImplProxy.addViews(this.mCustomViews);
        final HashMap map = new HashMap();
        for (EmptyGraffitiSpan emptyGraffitiSpan : (EmptyGraffitiSpan[]) ((FragmentPreviewBinding) this.binding).editContent.getText().getSpans(0, ((FragmentPreviewBinding) this.binding).editContent.length(), EmptyGraffitiSpan.class)) {
            String partId = emptyGraffitiSpan.getPartId();
            if (arrayList.contains(partId)) {
                map.put(partId, emptyGraffitiSpan);
            }
        }
        this.mCustomView.post(new Runnable() { // from class: com.zui.notes.main.home.PreviewFragment.17
            @Override // java.lang.Runnable
            public void run() {
                NoteGraffitiHelper.getInstance().openOldPart(map);
                for (SdkCustomView sdkCustomView2 : PreviewFragment.this.engineImplProxy.getOpenedViewMap().values()) {
                    if (sdkCustomView2 != null) {
                        EmptyGraffitiSpan emptyGraffitiSpan2 = sdkCustomView2.getEmptyGraffitiSpan();
                        if (emptyGraffitiSpan2 != null && emptyGraffitiSpan2.getGraffitiContentOffsetY() != 0.0f) {
                            Logger.i("offsetY = " + emptyGraffitiSpan2.getGraffitiContentOffsetY() + " hashcode = " + sdkCustomView2.hashCode());
                            sdkCustomView2.clamView(emptyGraffitiSpan2.getGraffitiContentOffsetY());
                        }
                        if (PreviewFragment.this.mNoteModeManager.getMode() == NoteMode.PEN && emptyGraffitiSpan2 != null && emptyGraffitiSpan2.getPartId().equals(PreviewFragment.this.currentPartId)) {
                            Logger.i("onReOpenPartByNightModeChanged: view -> " + sdkCustomView2.hashCode());
                            sdkCustomView2.updateEdgeLineState(NoteGraffitiHelper.getInstance().getGraffitiLocationType(emptyGraffitiSpan2));
                            PreviewFragment.this.mCustomView = sdkCustomView2;
                            PreviewFragment.this.initHoverStateListener();
                            NoteGraffitiHelper.getInstance().bindGraffitiView(sdkCustomView2);
                            ((FragmentPreviewBinding) PreviewFragment.this.binding).scrollView.setCustomView(sdkCustomView2);
                        }
                    }
                }
            }
        });
        updateFloatToolState();
    }

    public void setInterceptTouchEventIfQuickCreateNewNotes(boolean z) {
        if (this.binding == 0 || ((FragmentPreviewBinding) this.binding).rlContainer == null) {
            return;
        }
        ((FragmentPreviewBinding) this.binding).rlContainer.setIsInterceptTouchEvent(z);
    }

    private void updateCurrentSdkCustomView(SdkCustomView sdkCustomView) {
        if (sdkCustomView == null) {
            Logger.i("updateCurrentView sdkCustomView is null.");
            return;
        }
        if (sdkCustomView.equals(((FragmentPreviewBinding) this.binding).scrollView.getCustomView())) {
            Logger.i("updateCurrentView already set.");
            return;
        }
        if (this.mNoteGraffitiHelper != null && this.mNoteModeManager.getMode() == NoteMode.PEN) {
            this.mNoteGraffitiHelper.saveEmptyGraffitiSpanBeforeRelease(this.mCustomView, true);
        }
        this.mCustomView = sdkCustomView;
        initHoverStateListener();
        this.mCustomView.setOnContentScrollListener(this.mOnContentScrollListener);
        Logger.i("onUseGraffitiViewChanged mCustomView=" + this.mCustomView.hashCode() + " partId=" + this.mCustomView.getEmptyGraffitiSpan().getPartId());
        ((FragmentPreviewBinding) this.binding).scrollView.setCustomView(this.mCustomView);
        updateCurrentGraffitiTools();
    }

    public boolean modeNeedSave() {
        NoteModeManager noteModeManager = this.mNoteModeManager;
        return (noteModeManager == null || noteModeManager.getMode() == NoteMode.SHOW) ? false : true;
    }

    public boolean hasNoteChanged() {
        if (this.mNoteModeManager.getMode() != NoteMode.SHOW) {
            return getEditText().isDataChanged() || getEditText().isSpanSizeChanged() || getEditText().isFocused() || this.isGraffitiContentChanged;
        }
        return false;
    }

    private void setBackMainAutoVisible() {
        int right = ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.backMain.getRight();
        int left = ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.getRoot().getLeft();
        Logger.d("backMainRight = " + right + " unDoLeft = " + left);
        if (right > left && ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.editActivityBottomLl.getRoot().getVisibility() == 0) {
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.backMain.setVisibility(4);
        } else {
            ((FragmentPreviewBinding) this.binding).titleActivityEditLayout.backMain.setVisibility(0);
        }
    }

    boolean endEditing() {
        if (getView() == null) {
            return false;
        }
        View viewFindViewById = getView().findViewById(R.id.tv_title_edit_finish);
        if (viewFindViewById.getVisibility() != 0) {
            return false;
        }
        viewFindViewById.performClick();
        return true;
    }

    protected boolean isEditActivityAndDarkMode() {
        return (getActivity() instanceof EditActivity) && ((EditActivity) getActivity()).getDelegate().getLocalNightMode() == 2;
    }
}
