package com.zui.notes.main.widget;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.ArrowKeyMovementMethod;
import android.text.style.LineHeightSpan;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.ContentInfo;
import android.view.DragEvent;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewTreeObserver;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import android.widget.TextView;
import androidx.draganddrop.DropHelper;
import com.lenovo.api.stylusdraw.DoodleInputView;
import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.analyze.UeAnalyze;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.edit.NoteMode;
import com.zui.notes.main.ui.MainApplication;
import com.zui.notes.main.ui.edit.ImageEditHelper;
import com.zui.notes.main.ui.edit.paragraph.Paragraph;
import com.zui.notes.main.ui.edit.paragraph.ParagraphLayout;
import com.zui.notes.main.ui.edit.paragraph.Selection;
import com.zui.notes.main.ui.edit.spans.EmptyGraffitiSpan;
import com.zui.notes.main.ui.edit.spans.ImageSpan;
import com.zui.notes.main.ui.edit.spans.NotRecognizedSpan;
import com.zui.notes.main.ui.edit.spans.RefreshSpan;
import com.zui.notes.main.ui.edit.spans.TodoSpan;
import com.zui.notes.main.ui.edit.spans.VoiceSpan;
import com.zui.notes.main.ui.edit.undoredo.NoteCommand;
import com.zui.notes.main.ui.viewmodel.NoteGraffitiHelper;
import com.zui.notes.main.utils.ContextHelper;
import com.zui.notes.main.utils.ContextHelperKt;
import com.zui.notes.main.utils.EditTextLengthFilter;
import com.zui.notes.main.utils.FloatingViewUtils;
import com.zui.notes.main.utils.ImeUtilsKt;
import com.zui.notes.main.utils.KeyguardToast;
import com.zui.notes.main.utils.SystemPropertiesUtil;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.main.utils.dragdrop.CustomizeDropHelper;
import com.zui.notes.main.utils.dragdrop.DragBlockHelper;
import com.zui.notes.main.utils.dragdrop.DragChangeFragmentState;
import com.zui.notes.main.utils.dragdrop.LocalDragData;
import com.zui.notes.main.widget.rich.ClickImageSpan;
import com.zui.notes.main.widget.rich.ClickReplacementSpan;
import com.zui.notes.main.widget.rich.LongClickLinkMovementMethod;
import com.zui.notes.main.widget.rich.SpanClickListener;
import com.zui.notes.main.widget.rich.TodoSpanClickListener;
import com.zui.notes.main.widget.tuya.SdkCustomView;
import com.zui.notes.utils.DeviceUtils;
import com.zui.notes.utils.FastClickUtil;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ResUtils;
import com.zui.notes.utils.VibratorHelper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes2.dex */
public class NotesEditText extends BaseEditText implements KeyEvent.Callback, TodoSpanClickListener {
    private static final String ENTER = "\n";
    private WeakReference<Activity> activityWeakReference;
    private boolean allowEdit;
    private boolean alreadyPerformLongClick;
    private boolean appendSpaceHolder;
    private ImageSpan[] currentImageSpans;
    private boolean deleteIllegalText;
    private int editParagraphIndex;
    private boolean enableLongClick;
    private HashMap<String, String> exportMap;
    private boolean fromOut;
    public boolean ignoreTextChanged;
    private int imeHeight;
    private int index;
    private boolean isCut;
    private boolean isDeleteContent;
    private boolean isDragging;
    private boolean isEditGraffitiLeft;
    private boolean isEditGraffitiRight;
    private boolean isEditImageLeft;
    private boolean isEditImageRight;
    private boolean isEditMultiText;
    private boolean isEditTodoSpan;
    private boolean isEditTodoSpanChecked;
    private boolean isIllegalText;
    private boolean isLongClickDrag;
    private boolean isLongClickNotRecognizedSpan;
    private boolean isPaste;
    private boolean isShowVoiceText;
    private boolean isVoiceText;
    private final ArrowKeyMovementMethod keyMovementMethod;
    private long lastDownTime;
    private long lastUpdateStateTime;
    private final ViewTreeObserver.OnGlobalLayoutListener listener;
    private int longPressEnd;
    private int longPressStart;
    private int mAddMinHeight;
    private NotesEditTextContentLineChangedListener mContentChangedListener;
    private int mCurContentLine;
    private int mCurTextLength;
    private boolean mDataChanged;
    private OnDropFinishListener mDropFinishListener;
    private NoteEditImageListener mEditImageListener;
    private GestureDetector mGestureDetector;
    private GraffitiListener mGraffitiListener;
    private NotesEditTextGraffitiSpanListener mGraffitiSpanListener;
    private boolean mHasSelection;
    private int mHeight;
    private boolean mIsImageEditing;
    private boolean mIsLongClicking;
    private boolean mIsMoving;
    private float mLastX;
    private float mLastY;
    private ImageSpan mLongClickImageSpan;
    private VoiceSpan mLongClickVoiceSpan;
    private boolean mNeedScrollState;
    private NoteEditVoiceListener mNoteEditVoiceListener;
    private NoteTitleText mNoteTitleText;
    private int mOriginalMinHeight;
    private PicLongClickPop mPicLongClickPop;
    private EmptyGraffitiSpan[] mSelectionGraffitiSpans;
    private ClickReplacementSpan[] mSelectionSpans;
    private boolean mSpanSizeChanged;
    private TextChangeListener mTextChangeListener;
    private final TextWatcher mTextWatcher;
    private TodoSpan mTodoSpan;
    private AtomicInteger modifyByProgramCounter;
    private final LongClickLinkMovementMethod movement;
    private View.OnDragListener onDragListener;
    private Integer preInputStart;
    private boolean removeBehindSpaceHolder;
    private boolean removeFrontSpaceHolder;
    private boolean removeVoiceSpan;
    private boolean removeVoiceSpanProcess;
    private boolean startVoiceText;
    private int voiceX;
    private int voiceY;
    private int x;
    private int y;

    public interface GraffitiListener {
        public static final int ERROR = Integer.MIN_VALUE;
        public static final int POSBOTTOM = -1;

        void onShowGraffitiView(int i, int i2, int i3, EmptyGraffitiSpan emptyGraffitiSpan);

        void penModelToEditModel();

        void updateGraffitiTop(Editable editable, Layout layout);
    }

    public interface NoteEditImageListener {
        void onCheckChanged(TodoSpan todoSpan);

        void onImageClicked(ImageSpan imageSpan);

        void onImageEditCancel();

        void onImageLongClicked(ImageSpan imageSpan);
    }

    public interface NoteEditVoiceListener {
        void dismissVoicePop();

        void onVoiceClicked(VoiceSpan voiceSpan, NotesEditText notesEditText);

        void onVoiceLongClicked(VoiceSpan voiceSpan, NotesEditText notesEditText, float f, float f2);

        void stopCurrentVoice();

        void stopRecordVoice();
    }

    public interface NotesEditTextContentLineChangedListener {
        void onContentLineChanged(int i, int i2);
    }

    public interface NotesEditTextGraffitiSpanListener {
        void onDeleteGraffitiView(int i);

        void onSectionGraffitiSpans(EmptyGraffitiSpan[] emptyGraffitiSpanArr);
    }

    public interface OnDropFinishListener {
        String getGraffitiFolder();

        String getVoiceFolder();

        void onDropFinish();

        void onReceiveContent(ClipData.Item item, boolean z);
    }

    public interface TextChangeListener {
        Long getNoteID();

        String getNoteInfoUUID();

        void onTextChanged();
    }

    static /* synthetic */ void lambda$init$1(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
    }

    @Override // com.zui.notes.main.widget.rich.TodoSpanClickListener
    public void onClick(TodoSpan todoSpan) {
    }

    public void setExportString(String str, String str2) {
        Logger.d("setExportString: " + str2);
        this.exportMap.put(str, str2);
    }

    public String getExportString() {
        StringBuilder sb = new StringBuilder();
        Iterator<Map.Entry<String, String>> it = this.exportMap.entrySet().iterator();
        while (it.hasNext()) {
            sb.append(it.next().getValue());
        }
        Logger.d("getExportString: " + ((Object) sb));
        return sb.toString();
    }

    public void releaseExportMap() {
        this.exportMap.clear();
        Logger.d("releaseExportString: ");
    }

    /* JADX INFO: renamed from: lambda$new$0$com-zui-notes-main-widget-NotesEditText, reason: not valid java name */
    /* synthetic */ void m351lambda$new$0$comzuinotesmainwidgetNotesEditText() {
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = getHeight();
        boolean z = width != ImageEditHelper.getImageSpanMax();
        boolean z2 = height != this.mHeight;
        if (width > 0 && z) {
            Logger.d(".........GlobalLayout..........");
            ImageEditHelper.updateImageSpanMaxMin(width, getActivity());
            updateEmptySpanHeight();
            requestLayout();
        }
        if ((width <= 0 || !z) && (height <= 0 || !z2)) {
            return;
        }
        this.mHeight = height;
        post(new Runnable() { // from class: com.zui.notes.main.widget.NotesEditText.1
            @Override // java.lang.Runnable
            public void run() {
                if (NotesEditText.this.mGraffitiListener != null) {
                    NotesEditText.this.mGraffitiListener.updateGraffitiTop(NotesEditText.this.getEditableText(), NotesEditText.this.getLayout());
                }
            }
        });
    }

    public void updateEmptySpanHeight() {
        EmptyGraffitiSpan[] emptyGraffitiSpanArr = (EmptyGraffitiSpan[]) getText().getSpans(0, getText().length(), EmptyGraffitiSpan.class);
        if (emptyGraffitiSpanArr == null || emptyGraffitiSpanArr.length < 1) {
            return;
        }
        for (EmptyGraffitiSpan emptyGraffitiSpan : emptyGraffitiSpanArr) {
            emptyGraffitiSpan.updateHeightWhenSizeChange();
        }
    }

    public void updateEmptySpanHeight(int i, int i2, int i3, int i4) {
        EmptyGraffitiSpan[] emptyGraffitiSpanArr = (EmptyGraffitiSpan[]) getText().getSpans(0, getText().length(), EmptyGraffitiSpan.class);
        if (emptyGraffitiSpanArr == null || emptyGraffitiSpanArr.length < 1) {
            return;
        }
        Logger.d("newW = " + i3 + ", newH = " + i4);
        Logger.d("oldW = " + i + ", oldH = " + i2);
        for (EmptyGraffitiSpan emptyGraffitiSpan : emptyGraffitiSpanArr) {
            if (emptyGraffitiSpan.getGraffitiSpanHeightType() == 1) {
                if (!emptyGraffitiSpan.isInUsing() && i != 0) {
                    int iRound = Math.round(((emptyGraffitiSpan.getHeight() - (emptyGraffitiSpan.divisionHeight * 2)) * i3) / i) + (emptyGraffitiSpan.divisionHeight * 2);
                    Logger.d("new SpanHeight = " + iRound);
                    emptyGraffitiSpan.changeSize(iRound);
                }
            } else if (emptyGraffitiSpan.getGraffitiSpanHeightType() == 0) {
                emptyGraffitiSpan.setMaxSpanHeight(i4);
                emptyGraffitiSpan.updateHeightWhenSizeChange();
            }
        }
    }

    public NotesEditText(Context context) {
        this(context, null);
    }

    public NotesEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.ignoreTextChanged = false;
        this.lastUpdateStateTime = 0L;
        this.isCut = false;
        this.isPaste = false;
        this.preInputStart = null;
        this.allowEdit = true;
        this.deleteIllegalText = false;
        this.isIllegalText = false;
        this.isVoiceText = false;
        this.startVoiceText = false;
        this.isShowVoiceText = false;
        this.removeVoiceSpan = false;
        this.removeVoiceSpanProcess = false;
        this.modifyByProgramCounter = new AtomicInteger(0);
        this.mIsLongClicking = false;
        this.enableLongClick = false;
        this.fromOut = false;
        this.alreadyPerformLongClick = false;
        this.mOriginalMinHeight = 0;
        this.mAddMinHeight = 0;
        this.mCurContentLine = -1;
        this.mCurTextLength = 0;
        this.mSelectionGraffitiSpans = null;
        this.index = -1;
        this.imeHeight = 876;
        this.mHeight = 0;
        this.exportMap = new HashMap<>();
        this.mHasSelection = false;
        this.isDragging = false;
        this.listener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.zui.notes.main.widget.NotesEditText$$ExternalSyntheticLambda1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f$0.m351lambda$new$0$comzuinotesmainwidgetNotesEditText();
            }
        };
        this.movement = new LongClickLinkMovementMethod(this);
        this.keyMovementMethod = new ArrowKeyMovementMethod();
        this.mNeedScrollState = true;
        this.isDeleteContent = false;
        this.mTextWatcher = new TextWatcher() { // from class: com.zui.notes.main.widget.NotesEditText.6
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                Logger.d("Start: " + i + " after: " + i3 + " count: " + i2);
                if (i3 == 0 && i2 > 0) {
                    NotesEditText.this.isDeleteContent = true;
                }
                NotesEditText.this.sectionGraffitiSpans(false);
                Logger.d("beforeTextChanged modifyByProgramCounter.get():" + NotesEditText.this.modifyByProgramCounter.get());
                if (NotesEditText.this.getExecutor() == null || NotesEditText.this.getExecutor().isUndoOrRedo || NotesEditText.this.ignoreTextChanged || !NotesEditText.this.allowEdit) {
                    return;
                }
                NotesEditText.this.checkForEditImageSide(i, i2);
                NotesEditText.this.checkForGraffitiSide(i, i2);
                boolean z = (NotesEditText.this.startVoiceText || NotesEditText.this.deleteIllegalText || NotesEditText.this.isIllegalText || NotesEditText.this.removeVoiceSpanProcess) ? false : true;
                Logger.d("startVoiceText: " + NotesEditText.this.startVoiceText + " deleteIllegalText: " + NotesEditText.this.deleteIllegalText + " isIllegalText: " + NotesEditText.this.isIllegalText + " removeVoiceSpanProcess: " + NotesEditText.this.removeVoiceSpanProcess);
                Logger.d("allowHistory: " + z);
                if (NotesEditText.this.isEditImageRight && z && i2 == 0) {
                    NotesEditText notesEditText = NotesEditText.this;
                    notesEditText.addHistory(notesEditText.clone(notesEditText.getText()), i + i2, i + i3 + 1);
                } else if (z) {
                    NotesEditText notesEditText2 = NotesEditText.this;
                    notesEditText2.addHistory(notesEditText2.clone(notesEditText2.getText()), i + i2, i + i3);
                }
                NotesEditText.this.removeTodoSpanForSelectedParagraphs(i, i2 + i, i3 == 0);
                NotesEditText.this.mLayoutChanged = true;
                NotesEditText.this.mDataChanged = true;
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (NotesEditText.this.modifyByProgramCounter != null) {
                    NotesEditText.this.modifyByProgramCounter.getAndIncrement();
                }
                if (!NotesEditText.this.isVoiceText) {
                    NotesEditText.this.inputBlocker(i, i2, i3, charSequence.toString());
                }
                if (NotesEditText.this.mNoteEditVoiceListener != null) {
                    NotesEditText.this.mNoteEditVoiceListener.stopCurrentVoice();
                }
                if (NotesEditText.this.allowEdit) {
                    if (DragBlockHelper.isDragEnd()) {
                        if (NotesEditText.this.isEditTodoSpan) {
                            NotesEditText.this.isEditTodoSpan = false;
                            NotesEditText.this.updateTodoSpan(charSequence, i, i3 + i);
                        } else if (NotesEditText.this.isEditImageRight || NotesEditText.this.isEditGraffitiRight) {
                            NotesEditText.this.dealImageRightChange(charSequence, i, i3);
                            NotesEditText.this.isEditImageRight = false;
                            NotesEditText.this.isEditGraffitiRight = false;
                        } else if (NotesEditText.this.isEditImageLeft || NotesEditText.this.isEditGraffitiLeft) {
                            NotesEditText.this.dealImageLeftChange(charSequence, i, i3);
                            NotesEditText.this.isEditImageLeft = false;
                            NotesEditText.this.isEditGraffitiLeft = false;
                        }
                    } else {
                        Logger.d("onTextChanged isDragImageStart skip");
                    }
                    if (NotesEditText.this.mTextChangeListener != null) {
                        NotesEditText.this.mTextChangeListener.onTextChanged();
                    }
                    NotesEditText.this.mLayoutChanged = true;
                    NotesEditText.this.mDataChanged = true;
                }
                if (NotesEditText.this.modifyByProgramCounter != null) {
                    NotesEditText.this.modifyByProgramCounter.getAndDecrement();
                }
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                boolean z;
                Editable editableText = NotesEditText.this.getEditableText();
                if (editableText != null && NotesEditText.this.mSelectionSpans != null && NotesEditText.this.mSelectionSpans.length > 0 && NotesEditText.this.mHasSelection) {
                    editableText.removeSpan(NotesEditText.this.mSelectionSpans[0]);
                    NotesEditText.this.mHasSelection = false;
                    NotesEditText.this.mSelectionSpans = null;
                }
                if (NotesEditText.this.getMode() == NoteMode.T_MODE) {
                    NotesEditText.this.mNeedScrollState = false;
                }
                if (!TextUtils.isEmpty(editable) && NotesEditText.this.getMovementMethod() == NotesEditText.this.keyMovementMethod) {
                    NotesEditText.this.enableMovement();
                }
                int selectionStart = NotesEditText.this.getSelectionStart();
                int selectionEnd = NotesEditText.this.getSelectionEnd();
                int length = NotesEditText.this.getText().length();
                if (length < NotesEditText.this.mCurTextLength && NotesEditText.this.mGraffitiSpanListener != null) {
                    NotesEditText.this.mGraffitiSpanListener.onDeleteGraffitiView(selectionStart);
                    NotesEditText.this.mCurTextLength = length;
                }
                int lineCount = NotesEditText.this.getLineCount();
                if (NotesEditText.this.mCurContentLine != lineCount) {
                    if (NotesEditText.this.mContentChangedListener != null) {
                        NotesEditText.this.mContentChangedListener.onContentLineChanged(lineCount, NotesEditText.this.mCurContentLine);
                    }
                    if (NotesEditText.this.mCurContentLine != -1 && ImeUtilsKt.hasIme(NotesEditText.this)) {
                        NotesEditText notesEditText = NotesEditText.this;
                        notesEditText.changeMinHeight((notesEditText.mCurContentLine - lineCount) * NotesEditText.this.getLineHeight());
                    }
                    NotesEditText.this.mCurContentLine = lineCount;
                }
                if (NotesEditText.this.isDeleteContent) {
                    Logger.i("delete do not need to calculate");
                    editable.toString();
                    NotesEditText.this.isDeleteContent = false;
                    z = false;
                } else {
                    Logger.i("need to calculate");
                    String strReplaceBlank = Utils.replaceBlank(editable.toString().replaceAll("￼", "").trim());
                    z = strReplaceBlank.length() > 20000;
                    int length2 = strReplaceBlank.length() - 20000;
                    Logger.d("s.length(): " + editable.length() + " ,str: " + strReplaceBlank.length() + " ,textOverLength: " + z);
                    if (z && !NotesEditText.this.getExecutor().isUndoOrRedo && selectionStart != -1 && selectionEnd != -1) {
                        if (FloatingViewUtils.isEditActivity) {
                            KeyguardToast.getInstance().showToastbyWindowManager(NotesEditText.this.getActivity(), R.string.note_too_long);
                        } else {
                            Utils.showToast(NotesEditText.this.getContext(), NotesEditText.this.getResources().getString(R.string.note_too_long));
                        }
                        editable.delete(selectionStart - length2, selectionEnd);
                        NotesEditText.this.setSelection(editable.length());
                        HashMap map = new HashMap();
                        map.put("type", "3");
                        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO132, map);
                        Logger.d("notesBigData zno132 textToolLong: " + map);
                    }
                }
                if (z || (!NotesEditText.this.allowEdit && !NotesEditText.this.isShowVoiceText)) {
                    NotesEditText.this.allowEdit = true;
                    if (NotesEditText.this.mNoteEditVoiceListener != null) {
                        NotesEditText.this.mNoteEditVoiceListener.stopRecordVoice();
                    }
                    NotesEditText.this.setDataChanged(true);
                    if (NotesEditText.this.mTextChangeListener != null) {
                        NotesEditText.this.mTextChangeListener.onTextChanged();
                    }
                    NotesEditText.this.deleteIllegalText = false;
                }
                if (NotesEditText.this.removeVoiceSpan) {
                    NotesEditText.this.removeVoiceSpan = false;
                    NotesEditText.this.removeVoiceSpanProcess = true;
                    editable.replace(NotesEditText.this.preInputStart.intValue() - 1, NotesEditText.this.preInputStart.intValue(), "");
                    NotesEditText.this.removeVoiceSpanProcess = false;
                }
                if (NotesEditText.this.isPaste && NotesEditText.this.getSelectionStart() != NotesEditText.this.getSelectionEnd()) {
                    NotesEditText notesEditText2 = NotesEditText.this;
                    notesEditText2.setSelection(notesEditText2.getSelectionEnd());
                }
                NotesEditText.this.isIllegalText = false;
                NotesEditText.this.isCut = false;
                NotesEditText.this.isPaste = false;
                NotesEditText.this.isShowVoiceText = false;
                NotesEditText.this.isEditImageLeft = false;
                NotesEditText.this.isEditImageRight = false;
                NotesEditText.this.isEditGraffitiLeft = false;
                NotesEditText.this.isEditGraffitiRight = false;
                NotesEditText.this.isEditMultiText = false;
                NotesEditText.this.isEditTodoSpan = false;
                NotesEditText.this.isEditTodoSpanChecked = false;
                NotesEditText.this.mLayoutChanged = true;
                NotesEditText.this.mDataChanged = true;
                NotesEditText.this.ignoreTextChanged = false;
            }
        };
        init();
    }

    public NotesEditText(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public NotesEditText(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.ignoreTextChanged = false;
        this.lastUpdateStateTime = 0L;
        this.isCut = false;
        this.isPaste = false;
        this.preInputStart = null;
        this.allowEdit = true;
        this.deleteIllegalText = false;
        this.isIllegalText = false;
        this.isVoiceText = false;
        this.startVoiceText = false;
        this.isShowVoiceText = false;
        this.removeVoiceSpan = false;
        this.removeVoiceSpanProcess = false;
        this.modifyByProgramCounter = new AtomicInteger(0);
        this.mIsLongClicking = false;
        this.enableLongClick = false;
        this.fromOut = false;
        this.alreadyPerformLongClick = false;
        this.mOriginalMinHeight = 0;
        this.mAddMinHeight = 0;
        this.mCurContentLine = -1;
        this.mCurTextLength = 0;
        this.mSelectionGraffitiSpans = null;
        this.index = -1;
        this.imeHeight = 876;
        this.mHeight = 0;
        this.exportMap = new HashMap<>();
        this.mHasSelection = false;
        this.isDragging = false;
        this.listener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.zui.notes.main.widget.NotesEditText$$ExternalSyntheticLambda1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.f$0.m351lambda$new$0$comzuinotesmainwidgetNotesEditText();
            }
        };
        this.movement = new LongClickLinkMovementMethod(this);
        this.keyMovementMethod = new ArrowKeyMovementMethod();
        this.mNeedScrollState = true;
        this.isDeleteContent = false;
        this.mTextWatcher = new TextWatcher() { // from class: com.zui.notes.main.widget.NotesEditText.6
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
                Logger.d("Start: " + i3 + " after: " + i5 + " count: " + i4);
                if (i5 == 0 && i4 > 0) {
                    NotesEditText.this.isDeleteContent = true;
                }
                NotesEditText.this.sectionGraffitiSpans(false);
                Logger.d("beforeTextChanged modifyByProgramCounter.get():" + NotesEditText.this.modifyByProgramCounter.get());
                if (NotesEditText.this.getExecutor() == null || NotesEditText.this.getExecutor().isUndoOrRedo || NotesEditText.this.ignoreTextChanged || !NotesEditText.this.allowEdit) {
                    return;
                }
                NotesEditText.this.checkForEditImageSide(i3, i4);
                NotesEditText.this.checkForGraffitiSide(i3, i4);
                boolean z = (NotesEditText.this.startVoiceText || NotesEditText.this.deleteIllegalText || NotesEditText.this.isIllegalText || NotesEditText.this.removeVoiceSpanProcess) ? false : true;
                Logger.d("startVoiceText: " + NotesEditText.this.startVoiceText + " deleteIllegalText: " + NotesEditText.this.deleteIllegalText + " isIllegalText: " + NotesEditText.this.isIllegalText + " removeVoiceSpanProcess: " + NotesEditText.this.removeVoiceSpanProcess);
                Logger.d("allowHistory: " + z);
                if (NotesEditText.this.isEditImageRight && z && i4 == 0) {
                    NotesEditText notesEditText = NotesEditText.this;
                    notesEditText.addHistory(notesEditText.clone(notesEditText.getText()), i3 + i4, i3 + i5 + 1);
                } else if (z) {
                    NotesEditText notesEditText2 = NotesEditText.this;
                    notesEditText2.addHistory(notesEditText2.clone(notesEditText2.getText()), i3 + i4, i3 + i5);
                }
                NotesEditText.this.removeTodoSpanForSelectedParagraphs(i3, i4 + i3, i5 == 0);
                NotesEditText.this.mLayoutChanged = true;
                NotesEditText.this.mDataChanged = true;
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence charSequence, int i3, int i4, int i5) {
                if (NotesEditText.this.modifyByProgramCounter != null) {
                    NotesEditText.this.modifyByProgramCounter.getAndIncrement();
                }
                if (!NotesEditText.this.isVoiceText) {
                    NotesEditText.this.inputBlocker(i3, i4, i5, charSequence.toString());
                }
                if (NotesEditText.this.mNoteEditVoiceListener != null) {
                    NotesEditText.this.mNoteEditVoiceListener.stopCurrentVoice();
                }
                if (NotesEditText.this.allowEdit) {
                    if (DragBlockHelper.isDragEnd()) {
                        if (NotesEditText.this.isEditTodoSpan) {
                            NotesEditText.this.isEditTodoSpan = false;
                            NotesEditText.this.updateTodoSpan(charSequence, i3, i5 + i3);
                        } else if (NotesEditText.this.isEditImageRight || NotesEditText.this.isEditGraffitiRight) {
                            NotesEditText.this.dealImageRightChange(charSequence, i3, i5);
                            NotesEditText.this.isEditImageRight = false;
                            NotesEditText.this.isEditGraffitiRight = false;
                        } else if (NotesEditText.this.isEditImageLeft || NotesEditText.this.isEditGraffitiLeft) {
                            NotesEditText.this.dealImageLeftChange(charSequence, i3, i5);
                            NotesEditText.this.isEditImageLeft = false;
                            NotesEditText.this.isEditGraffitiLeft = false;
                        }
                    } else {
                        Logger.d("onTextChanged isDragImageStart skip");
                    }
                    if (NotesEditText.this.mTextChangeListener != null) {
                        NotesEditText.this.mTextChangeListener.onTextChanged();
                    }
                    NotesEditText.this.mLayoutChanged = true;
                    NotesEditText.this.mDataChanged = true;
                }
                if (NotesEditText.this.modifyByProgramCounter != null) {
                    NotesEditText.this.modifyByProgramCounter.getAndDecrement();
                }
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                boolean z;
                Editable editableText = NotesEditText.this.getEditableText();
                if (editableText != null && NotesEditText.this.mSelectionSpans != null && NotesEditText.this.mSelectionSpans.length > 0 && NotesEditText.this.mHasSelection) {
                    editableText.removeSpan(NotesEditText.this.mSelectionSpans[0]);
                    NotesEditText.this.mHasSelection = false;
                    NotesEditText.this.mSelectionSpans = null;
                }
                if (NotesEditText.this.getMode() == NoteMode.T_MODE) {
                    NotesEditText.this.mNeedScrollState = false;
                }
                if (!TextUtils.isEmpty(editable) && NotesEditText.this.getMovementMethod() == NotesEditText.this.keyMovementMethod) {
                    NotesEditText.this.enableMovement();
                }
                int selectionStart = NotesEditText.this.getSelectionStart();
                int selectionEnd = NotesEditText.this.getSelectionEnd();
                int length = NotesEditText.this.getText().length();
                if (length < NotesEditText.this.mCurTextLength && NotesEditText.this.mGraffitiSpanListener != null) {
                    NotesEditText.this.mGraffitiSpanListener.onDeleteGraffitiView(selectionStart);
                    NotesEditText.this.mCurTextLength = length;
                }
                int lineCount = NotesEditText.this.getLineCount();
                if (NotesEditText.this.mCurContentLine != lineCount) {
                    if (NotesEditText.this.mContentChangedListener != null) {
                        NotesEditText.this.mContentChangedListener.onContentLineChanged(lineCount, NotesEditText.this.mCurContentLine);
                    }
                    if (NotesEditText.this.mCurContentLine != -1 && ImeUtilsKt.hasIme(NotesEditText.this)) {
                        NotesEditText notesEditText = NotesEditText.this;
                        notesEditText.changeMinHeight((notesEditText.mCurContentLine - lineCount) * NotesEditText.this.getLineHeight());
                    }
                    NotesEditText.this.mCurContentLine = lineCount;
                }
                if (NotesEditText.this.isDeleteContent) {
                    Logger.i("delete do not need to calculate");
                    editable.toString();
                    NotesEditText.this.isDeleteContent = false;
                    z = false;
                } else {
                    Logger.i("need to calculate");
                    String strReplaceBlank = Utils.replaceBlank(editable.toString().replaceAll("￼", "").trim());
                    z = strReplaceBlank.length() > 20000;
                    int length2 = strReplaceBlank.length() - 20000;
                    Logger.d("s.length(): " + editable.length() + " ,str: " + strReplaceBlank.length() + " ,textOverLength: " + z);
                    if (z && !NotesEditText.this.getExecutor().isUndoOrRedo && selectionStart != -1 && selectionEnd != -1) {
                        if (FloatingViewUtils.isEditActivity) {
                            KeyguardToast.getInstance().showToastbyWindowManager(NotesEditText.this.getActivity(), R.string.note_too_long);
                        } else {
                            Utils.showToast(NotesEditText.this.getContext(), NotesEditText.this.getResources().getString(R.string.note_too_long));
                        }
                        editable.delete(selectionStart - length2, selectionEnd);
                        NotesEditText.this.setSelection(editable.length());
                        HashMap map = new HashMap();
                        map.put("type", "3");
                        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO132, map);
                        Logger.d("notesBigData zno132 textToolLong: " + map);
                    }
                }
                if (z || (!NotesEditText.this.allowEdit && !NotesEditText.this.isShowVoiceText)) {
                    NotesEditText.this.allowEdit = true;
                    if (NotesEditText.this.mNoteEditVoiceListener != null) {
                        NotesEditText.this.mNoteEditVoiceListener.stopRecordVoice();
                    }
                    NotesEditText.this.setDataChanged(true);
                    if (NotesEditText.this.mTextChangeListener != null) {
                        NotesEditText.this.mTextChangeListener.onTextChanged();
                    }
                    NotesEditText.this.deleteIllegalText = false;
                }
                if (NotesEditText.this.removeVoiceSpan) {
                    NotesEditText.this.removeVoiceSpan = false;
                    NotesEditText.this.removeVoiceSpanProcess = true;
                    editable.replace(NotesEditText.this.preInputStart.intValue() - 1, NotesEditText.this.preInputStart.intValue(), "");
                    NotesEditText.this.removeVoiceSpanProcess = false;
                }
                if (NotesEditText.this.isPaste && NotesEditText.this.getSelectionStart() != NotesEditText.this.getSelectionEnd()) {
                    NotesEditText notesEditText2 = NotesEditText.this;
                    notesEditText2.setSelection(notesEditText2.getSelectionEnd());
                }
                NotesEditText.this.isIllegalText = false;
                NotesEditText.this.isCut = false;
                NotesEditText.this.isPaste = false;
                NotesEditText.this.isShowVoiceText = false;
                NotesEditText.this.isEditImageLeft = false;
                NotesEditText.this.isEditImageRight = false;
                NotesEditText.this.isEditGraffitiLeft = false;
                NotesEditText.this.isEditGraffitiRight = false;
                NotesEditText.this.isEditMultiText = false;
                NotesEditText.this.isEditTodoSpan = false;
                NotesEditText.this.isEditTodoSpanChecked = false;
                NotesEditText.this.mLayoutChanged = true;
                NotesEditText.this.mDataChanged = true;
                NotesEditText.this.ignoreTextChanged = false;
            }
        };
        init();
    }

    public void setOnDropFinishListener(OnDropFinishListener onDropFinishListener) {
        this.mDropFinishListener = onDropFinishListener;
    }

    public void onShowGraffitiView(EmptyGraffitiSpan emptyGraffitiSpan) {
        Logger.i("onShowGraffitiView...");
        Editable editableText = getEditableText();
        if (editableText != null) {
            int spanStart = editableText.getSpanStart(emptyGraffitiSpan);
            Layout layout = getLayout();
            if (layout == null) {
                Logger.w("layout is null");
                return;
            }
            int lineForOffset = layout.getLineForOffset(spanStart);
            int lineTop = layout.getLineTop(lineForOffset);
            int lineBottom = layout.getLineBottom(lineForOffset);
            GraffitiListener graffitiListener = this.mGraffitiListener;
            if (graffitiListener != null) {
                graffitiListener.onShowGraffitiView(lineTop, lineBottom, -1, emptyGraffitiSpan);
            }
        }
    }

    public void resetRefreshSpan(int i, int i2) {
        Logger.d("resetRefreshSpan, start: " + i + "; end: " + i2);
        if (i2 < i || i < 0 || i2 > length()) {
            return;
        }
        Editable text = getText();
        for (RefreshSpan refreshSpan : (RefreshSpan[]) text.getSpans(0, text.length(), RefreshSpan.class)) {
            text.removeSpan(refreshSpan);
        }
        text.setSpan(new RefreshSpan(), i, i2, 33);
    }

    public void setGraffitiListener(GraffitiListener graffitiListener) {
        this.mGraffitiListener = graffitiListener;
    }

    public void setNoteEditListener(NoteEditImageListener noteEditImageListener) {
        this.mEditImageListener = noteEditImageListener;
    }

    public void setTextChangeListener(TextChangeListener textChangeListener) {
        this.mTextChangeListener = textChangeListener;
    }

    public void setNoteEditVoiceListener(NoteEditVoiceListener noteEditVoiceListener) {
        this.mNoteEditVoiceListener = noteEditVoiceListener;
    }

    public void setIllegalText(boolean z) {
        this.isIllegalText = z;
    }

    public void isShowVoiceText(boolean z) {
        this.isShowVoiceText = z;
    }

    public void setVoiceText(boolean z) {
        this.isVoiceText = z;
    }

    public void setStartVoiceText(boolean z) {
        this.startVoiceText = z;
    }

    private void init() {
        setInputType(655361);
        setLineSpacing(getResources().getDimensionPixelSize(R.dimen.tv_line_spacing_extra_edit_activity), 1.0f);
        Editable text = getText();
        text.setSpan(new LineHeightSpan() { // from class: com.zui.notes.main.widget.NotesEditText$$ExternalSyntheticLambda0
            @Override // android.text.style.LineHeightSpan
            public final void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
                NotesEditText.lambda$init$1(charSequence, i, i2, i3, i4, fontMetricsInt);
            }
        }, 0, text.length(), 18);
        initListener();
        initCallback();
    }

    /* JADX INFO: renamed from: com.zui.notes.main.widget.NotesEditText$2, reason: invalid class name */
    class AnonymousClass2 implements GestureDetector.OnGestureListener {
        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onShowPress(MotionEvent motionEvent) {
        }

        AnonymousClass2() {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onDown(MotionEvent motionEvent) {
            if (!NotesEditText.this.isEnabled() && !DeviceUtils.isVoicing()) {
                NotesEditText.this.setEnabled(true);
            }
            if (NotesEditText.this.getMode() != NoteMode.SHOW || Build.VERSION.SDK_INT < 28) {
                return false;
            }
            NotesEditText notesEditText = NotesEditText.this;
            LongClickLinkMovementMethod.clickClickableSpan(notesEditText, notesEditText.getText(), motionEvent);
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            if (NotesEditText.this.getMode() == NoteMode.SHOW) {
                if (Build.VERSION.SDK_INT >= 28) {
                    NotesEditText notesEditText = NotesEditText.this;
                    if (LongClickLinkMovementMethod.clickClickableSpan(notesEditText, notesEditText.getText(), motionEvent)) {
                        NotesEditText.this.clearFocus();
                        return true;
                    }
                }
                NotesEditText.this.setMode(NoteMode.EDIT);
                return false;
            }
            if ((NotesEditText.this.getMode() == NoteMode.EDIT || NotesEditText.this.getMode() == NoteMode.ADD) && !NotesEditText.this.isFocusable()) {
                NotesEditText.this.post(new Runnable() { // from class: com.zui.notes.main.widget.NotesEditText$2$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m359lambda$onSingleTapUp$0$comzuinotesmainwidgetNotesEditText$2();
                    }
                });
            }
            NotesEditText.this.penModelTouchGraffiti(motionEvent);
            return false;
        }

        /* JADX INFO: renamed from: lambda$onSingleTapUp$0$com-zui-notes-main-widget-NotesEditText$2, reason: not valid java name */
        /* synthetic */ void m359lambda$onSingleTapUp$0$comzuinotesmainwidgetNotesEditText$2() {
            NotesEditText.this.requestFocus();
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public void onLongPress(MotionEvent motionEvent) {
            if (NotesEditText.this.getMode() == NoteMode.SHOW) {
                NotesEditText.this.setEnabled(false);
                return;
            }
            NotesEditText.this.setShowSoftInputOnFocus(false);
            NotesEditText notesEditText = NotesEditText.this;
            notesEditText.longPressStart = notesEditText.getSelectionStart();
            NotesEditText notesEditText2 = NotesEditText.this;
            notesEditText2.longPressEnd = notesEditText2.getSelectionEnd();
            Logger.d("start drag start==" + NotesEditText.this.longPressStart + "   end===" + NotesEditText.this.longPressEnd);
            if (NotesEditText.this.getMode() != NoteMode.T_MODE || motionEvent.getToolType(0) == 2) {
                return;
            }
            NotesEditText.this.setCanChangeMode(true);
            NotesEditText.this.setMode(NoteMode.EDIT);
        }
    }

    private void initGestureDetectorListener() {
        GestureDetector gestureDetector = new GestureDetector(getContext(), new AnonymousClass2());
        this.mGestureDetector = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new GestureDetector.OnDoubleTapListener() { // from class: com.zui.notes.main.widget.NotesEditText.3
            @Override // android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTapEvent(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                if (!NotesEditText.this.isSelected()) {
                    return false;
                }
                VibratorHelper.INSTANCE.doOneShot(NotesEditText.this.getContext());
                return false;
            }
        });
    }

    private void initCallback() {
        initCustomSelectionActionModeCallback(true);
        initCustomInsertionActionModeCallback();
        setFilters();
    }

    private void setFilters() {
        setFilters(new InputFilter[]{new EditTextLengthFilter(getContext(), 20000)});
    }

    private void initCustomInsertionActionModeCallback() {
        setCustomInsertionActionModeCallback(new ActionMode.Callback() { // from class: com.zui.notes.main.widget.NotesEditText.4
            @Override // android.view.ActionMode.Callback
            public void onDestroyActionMode(ActionMode actionMode) {
            }

            @Override // android.view.ActionMode.Callback
            public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
                if (NotesEditText.this.mNoteEditVoiceListener != null) {
                    NotesEditText.this.mNoteEditVoiceListener.dismissVoicePop();
                }
                Logger.d("no check single cursor");
                NotesEditText.this.editCursorStatus(new HashMap<>(), "1");
                menu.add(0, R.id.menu_insert_graffiti, 200, NotesEditText.this.getContext().getString(R.string.insert_drawing));
                return true;
            }

            @Override // android.view.ActionMode.Callback
            public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
                HashMap map = new HashMap();
                map.put("type", "1");
                if (menuItem.getItemId() == R.id.menu_insert_graffiti) {
                    NoteGraffitiHelper.getInstance().onInsertNewGraffitiView();
                }
                int itemId = menuItem.getItemId();
                if (itemId != 16908337) {
                    switch (itemId) {
                        case android.R.id.selectAll:
                            map.put("function", "1");
                            break;
                        case android.R.id.cut:
                            map.put("function", "2");
                            break;
                        case android.R.id.copy:
                            map.put("function", "3");
                            break;
                        case android.R.id.paste:
                            map.put("function", "5");
                            break;
                    }
                } else {
                    map.put("function", NoteBigDataEvent.SIX);
                }
                UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO118, map);
                Logger.d("notesBigData zno118 sgCursor: " + map);
                return false;
            }
        });
    }

    private void initListener() {
        addTextChangedListener(this.mTextWatcher);
        initGestureDetectorListener();
    }

    public void invalidCustomSelectionActionModeCallback() {
        setCustomSelectionActionModeCallback(new ActionMode.Callback() { // from class: com.zui.notes.main.widget.NotesEditText.5
            @Override // android.view.ActionMode.Callback
            public boolean onActionItemClicked(ActionMode actionMode, MenuItem menuItem) {
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public boolean onCreateActionMode(ActionMode actionMode, Menu menu) {
                return false;
            }

            @Override // android.view.ActionMode.Callback
            public void onDestroyActionMode(ActionMode actionMode) {
            }

            @Override // android.view.ActionMode.Callback
            public boolean onPrepareActionMode(ActionMode actionMode, Menu menu) {
                return false;
            }
        });
    }

    public void enableMovement() {
        setMovementMethod(this.movement);
    }

    public void disableMovement() {
        setMovementMethod(this.keyMovementMethod);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.onDragListener = CustomizeDropHelper.configureView(getActivity(), this, new String[]{"text/plain", "image/*", "application/x-arc-uri-list"}, new DropHelper.Options.Builder().setHighlightColor(getResources().getColor(R.color.transparent, getContext().getTheme())).build());
        setTextClassifier(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Activity getActivity() {
        Activity activity;
        WeakReference<Activity> weakReference = this.activityWeakReference;
        if (weakReference != null && (activity = weakReference.get()) != null) {
            return activity;
        }
        Activity activityFromView = ContextHelper.INSTANCE.getActivityFromView(this);
        this.activityWeakReference = new WeakReference<>(activityFromView);
        return activityFromView;
    }

    public boolean isDataChanged() {
        return this.mDataChanged;
    }

    public void setDataChanged(boolean z) {
        this.mDataChanged = z;
    }

    public boolean isSpanSizeChanged() {
        return this.mSpanSizeChanged;
    }

    public void setSpanSizeChanged(boolean z) {
        this.mSpanSizeChanged = z;
    }

    private boolean copyFilterObj(boolean z) {
        Editable editableText;
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        if (selectionStart < 0 || selectionEnd < 0 || (editableText = getEditableText()) == null) {
            return false;
        }
        Utils.copyString2Clipboard(getContext(), editableText.subSequence(selectionStart, selectionEnd).toString().replaceAll("￼", "").replaceAll("(?m)^\\s*$(\\n|\\r\\n)", ""));
        if (z) {
            if (((TodoSpan[]) editableText.getSpans(selectionStart, selectionEnd, TodoSpan.class)).length > 0) {
                cutTodoSpans(editableText, getLayout(), selectionStart, selectionEnd);
            } else {
                editableText.delete(selectionStart, selectionEnd);
            }
        }
        if (z) {
            return true;
        }
        setSelection(selectionEnd);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x004f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x005a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0085  */
    /* JADX WARN: Code duplicated, block: B:44:0x014c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0165  */
    public void cutTodoSpans(Editable editable, Layout layout, int i, int i2) {
        int spanStart;
        boolean z;
        int i3;
        boolean z2;
        int spanEnd;
        TodoSpan[] todoSpanArr;
        int length;
        int i4;
        int i5;
        int i6;
        boolean z3;
        NotesEditText notesEditText;
        TodoSpan todoSpan;
        int spanStart2;
        int lineForOffset = layout.getLineForOffset(i);
        int lineForOffset2 = layout.getLineForOffset(i2);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        int lineStart2 = layout.getLineStart(lineForOffset2);
        int lineEnd2 = layout.getLineEnd(lineForOffset2);
        int lineCount = layout.getLineCount();
        Object[] objArr = (TodoSpan[]) editable.getSpans(lineStart, lineEnd, TodoSpan.class);
        Object[] objArr2 = (TodoSpan[]) editable.getSpans(lineStart2, lineEnd2, TodoSpan.class);
        if (objArr.length > 0) {
            spanStart = editable.getSpanStart(objArr[0]);
            if (spanStart != i) {
                spanStart = i;
                z = false;
            }
            if (lineForOffset == lineForOffset2 || z) {
                if (objArr2.length > 0) {
                    spanEnd = editable.getSpanEnd(objArr2[0]);
                    if (spanEnd != i2 || (spanEnd - i2 == 1 && Utils.isNextLineChar(editable.subSequence(spanEnd - 1, spanEnd).toString()))) {
                        i3 = spanEnd;
                    } else {
                        i3 = i2;
                        z2 = false;
                    }
                } else {
                    i3 = i2;
                }
                z2 = true;
            } else {
                z2 = false;
                i3 = i2;
            }
            todoSpanArr = (TodoSpan[]) editable.getSpans(lineStart, lineEnd2, TodoSpan.class);
            length = todoSpanArr.length;
            i4 = i3;
            i5 = 0;
            while (i5 < length) {
                int i7 = length;
                todoSpan = todoSpanArr[i5];
                TodoSpan[] todoSpanArr2 = todoSpanArr;
                spanStart2 = editable.getSpanStart(todoSpan);
                if ((lineStart == spanStart2 || z) && (lineStart2 != spanStart2 || z2)) {
                    todoSpan.remove(editable);
                }
                i5++;
                length = i7;
                todoSpanArr = todoSpanArr2;
            }
            Logger.d("cutTodoSpans startLine = " + lineForOffset + " endLine = " + lineForOffset2 + " sLineStart = " + lineStart + " sLineEnd = " + lineEnd + " eLineStart = " + lineStart2 + " eLineEnd = " + lineEnd2 + " lineCount = " + lineCount + " deleteSelectionStart = " + i + " deleteSelectionEnd = " + i2 + " deleteStart = " + spanStart + " deleteEnd = " + i4 + " isDeleteStartTodoSpan = " + z + " isDeleteEndTodoSpan = " + z2);
            if (spanStart != lineStart && lineEnd2 - i4 == 1 && Utils.isNextLineChar(editable.subSequence(lineEnd2 - 1, lineEnd2).toString())) {
                i6 = lineEnd2;
            } else {
                i6 = i4;
            }
            if (spanStart == lineStart && lineForOffset != lineForOffset2) {
                z3 = true;
                if (i6 != lineEnd2 || lineForOffset2 != lineCount - 1) {
                    notesEditText = this;
                    notesEditText.ignoreTextChanged = true;
                    editable.insert(spanStart, "\n");
                    spanStart++;
                    i6++;
                }
                notesEditText.ignoreTextChanged = z3;
                editable.delete(spanStart, i6);
            }
            z3 = true;
            notesEditText = this;
            notesEditText.ignoreTextChanged = z3;
            editable.delete(spanStart, i6);
        }
        spanStart = i;
        z = true;
        if (lineForOffset == lineForOffset2) {
            if (objArr2.length > 0) {
                spanEnd = editable.getSpanEnd(objArr2[0]);
                if (spanEnd != i2) {
                }
                i3 = spanEnd;
            } else {
                i3 = i2;
            }
            z2 = true;
        } else {
            if (objArr2.length > 0) {
                spanEnd = editable.getSpanEnd(objArr2[0]);
                if (spanEnd != i2) {
                }
                i3 = spanEnd;
            } else {
                i3 = i2;
            }
            z2 = true;
        }
        todoSpanArr = (TodoSpan[]) editable.getSpans(lineStart, lineEnd2, TodoSpan.class);
        length = todoSpanArr.length;
        i4 = i3;
        i5 = 0;
        while (i5 < length) {
            int i8 = length;
            todoSpan = todoSpanArr[i5];
            TodoSpan[] todoSpanArr3 = todoSpanArr;
            spanStart2 = editable.getSpanStart(todoSpan);
            if (lineStart == spanStart2) {
                todoSpan.remove(editable);
            } else {
                todoSpan.remove(editable);
            }
            i5++;
            length = i8;
            todoSpanArr = todoSpanArr3;
        }
        Logger.d("cutTodoSpans startLine = " + lineForOffset + " endLine = " + lineForOffset2 + " sLineStart = " + lineStart + " sLineEnd = " + lineEnd + " eLineStart = " + lineStart2 + " eLineEnd = " + lineEnd2 + " lineCount = " + lineCount + " deleteSelectionStart = " + i + " deleteSelectionEnd = " + i2 + " deleteStart = " + spanStart + " deleteEnd = " + i4 + " isDeleteStartTodoSpan = " + z + " isDeleteEndTodoSpan = " + z2);
        if (spanStart != lineStart) {
            i6 = i4;
        } else {
            i6 = i4;
        }
        if (spanStart == lineStart) {
            z3 = true;
            notesEditText = this;
        } else {
            z3 = true;
            notesEditText = this;
        }
        notesEditText.ignoreTextChanged = z3;
        editable.delete(spanStart, i6);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i) {
        switch (i) {
            case android.R.id.cut:
                this.isCut = true;
                if (copyFilterObj(true)) {
                    return true;
                }
                sectionGraffitiSpans(false);
                break;
            case android.R.id.copy:
                if (copyFilterObj(false)) {
                    return true;
                }
                break;
            case android.R.id.paste:
                this.isPaste = true;
                break;
        }
        boolean zOnTextContextMenuItem = super.onTextContextMenuItem(i);
        if (i == 16908319) {
            sectionGraffitiSpans(false);
        }
        return zOnTextContextMenuItem;
    }

    @Override // android.view.View
    public ContentInfo performReceiveContent(ContentInfo contentInfo) {
        try {
            contentInfo = new ContentInfo.Builder(ClipData.newPlainText(null, contentInfo.getClip().getItemAt(0).getText().toString()), contentInfo.getSource()).setFlags(1).build();
        } catch (Exception e) {
            Logger.d(e.getMessage());
        }
        return super.performReceiveContent(contentInfo);
    }

    @Override // android.widget.TextView
    public void onBeginBatchEdit() {
        super.onBeginBatchEdit();
        Editable text = getText();
        if (text == null) {
            Logger.w("getText is null.");
            return;
        }
        this.mSelectionSpans = (ClickReplacementSpan[]) text.getSpans(getSelectionStart(), getSelectionEnd(), ClickReplacementSpan.class);
        if (hasSelection()) {
            this.mHasSelection = true;
        } else {
            this.mHasSelection = false;
        }
    }

    public boolean needScrollState() {
        return this.mNeedScrollState;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void inputBlocker(int i, int i2, int i3, String str) {
        if (!DragBlockHelper.isDragEnd()) {
            Logger.i("inputBlocker isDragImageStart return");
            return;
        }
        this.preInputStart = Integer.valueOf(i);
        int i4 = i3 + i;
        try {
            Editable editableText = getEditableText();
            if (editableText != null) {
                if (i == 0) {
                    if (((VoiceSpan[]) editableText.getSpans(i4, i4 + 1, VoiceSpan.class)).length == 0 || i2 != 0 || str.substring(i4 - 1, i4).contains("\n")) {
                        return;
                    }
                    getText().insert(i4, "\n");
                    setSelection(i4);
                    return;
                }
                if (((VoiceSpan[]) editableText.getSpans(i - 1, i, VoiceSpan.class)).length != 0 && str.length() > i && !str.substring(i, i + 1).contains("\n")) {
                    getText().insert(i, "\n");
                }
                int selectionStart = getSelectionStart();
                if (((VoiceSpan[]) editableText.getSpans(selectionStart, selectionStart + 1, VoiceSpan.class)).length == 0 || str.substring(selectionStart - 1, selectionStart).contains("\n")) {
                    return;
                }
                getText().insert(selectionStart, "\n");
                setSelection(selectionStart);
            }
        } catch (Exception e) {
            Logger.e(e.getMessage());
        }
    }

    public boolean paragraphIsTodoSpan(Paragraph paragraph) {
        TodoSpan[] todoSpanArr = (TodoSpan[]) getText().getSpans(paragraph.start(), paragraph.end(), TodoSpan.class);
        return todoSpanArr != null && todoSpanArr.length > 0;
    }

    private boolean cursorAtTodoParagraph(int i) {
        ParagraphLayout paragraphLayout = getParagraphLayout();
        return paragraphIsTodoSpan(paragraphLayout.getParagraph(paragraphLayout.getLineForOffset(i)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeTodoSpanForSelectedParagraphs(int i, int i2, boolean z) {
        if (!DragBlockHelper.isDragEnd()) {
            Logger.d("removeTodoSpanForSelectedParagraphs isDragImageStart return");
            return;
        }
        ParagraphLayout paragraphLayout = getParagraphLayout();
        int lineForOffset = paragraphLayout.getLineForOffset(i);
        int lineForOffset2 = paragraphLayout.getLineForOffset(i2);
        this.editParagraphIndex = lineForOffset;
        for (int i3 = lineForOffset; i3 <= lineForOffset2; i3++) {
            Paragraph paragraph = paragraphLayout.getParagraph(i3);
            TodoSpan[] todoSpanArr = (TodoSpan[]) getText().getSpans(paragraph.start(), paragraph.end(), TodoSpan.class);
            if (todoSpanArr != null && todoSpanArr.length > 0) {
                if (i3 == lineForOffset) {
                    if (this.isLongClickDrag && this.isDragging) {
                        this.isEditTodoSpan = false;
                    } else {
                        this.isEditTodoSpan = true;
                    }
                    this.isEditTodoSpanChecked = todoSpanArr[0].isChecked();
                }
                if (!this.isLongClickDrag || !this.isDragging) {
                    for (TodoSpan todoSpan : todoSpanArr) {
                        todoSpan.remove(getText());
                    }
                }
                if (this.appendSpaceHolder && paragraph.isLast() && paragraph.length() == 1 && getText().charAt(length() - 1) == ' ') {
                    if (z) {
                        this.removeBehindSpaceHolder = false;
                        return;
                    } else if (i2 == length() - 1) {
                        this.removeBehindSpaceHolder = true;
                    } else if (i2 == length()) {
                        this.removeFrontSpaceHolder = true;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:65:0x0184 A[Catch: Exception -> 0x01cf, TryCatch #0 {Exception -> 0x01cf, blocks: (B:3:0x0002, B:5:0x000b, B:6:0x0010, B:8:0x001c, B:12:0x0022, B:15:0x0037, B:17:0x003b, B:18:0x003d, B:20:0x0062, B:23:0x007c, B:25:0x007f, B:27:0x0085, B:29:0x008b, B:63:0x017e, B:65:0x0184, B:67:0x0192, B:73:0x01cb, B:68:0x01a0, B:70:0x01a4, B:72:0x01b5, B:30:0x00ac, B:32:0x00b0, B:34:0x00b4, B:36:0x00b7, B:37:0x00d1, B:39:0x00d5, B:40:0x00f9, B:42:0x00ff, B:44:0x0105, B:46:0x0109, B:48:0x0135, B:50:0x0140, B:53:0x014b, B:54:0x0154, B:56:0x0158, B:59:0x0160, B:61:0x0163), top: B:78:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0192 A[Catch: Exception -> 0x01cf, TryCatch #0 {Exception -> 0x01cf, blocks: (B:3:0x0002, B:5:0x000b, B:6:0x0010, B:8:0x001c, B:12:0x0022, B:15:0x0037, B:17:0x003b, B:18:0x003d, B:20:0x0062, B:23:0x007c, B:25:0x007f, B:27:0x0085, B:29:0x008b, B:63:0x017e, B:65:0x0184, B:67:0x0192, B:73:0x01cb, B:68:0x01a0, B:70:0x01a4, B:72:0x01b5, B:30:0x00ac, B:32:0x00b0, B:34:0x00b4, B:36:0x00b7, B:37:0x00d1, B:39:0x00d5, B:40:0x00f9, B:42:0x00ff, B:44:0x0105, B:46:0x0109, B:48:0x0135, B:50:0x0140, B:53:0x014b, B:54:0x0154, B:56:0x0158, B:59:0x0160, B:61:0x0163), top: B:78:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01a0 A[Catch: Exception -> 0x01cf, TryCatch #0 {Exception -> 0x01cf, blocks: (B:3:0x0002, B:5:0x000b, B:6:0x0010, B:8:0x001c, B:12:0x0022, B:15:0x0037, B:17:0x003b, B:18:0x003d, B:20:0x0062, B:23:0x007c, B:25:0x007f, B:27:0x0085, B:29:0x008b, B:63:0x017e, B:65:0x0184, B:67:0x0192, B:73:0x01cb, B:68:0x01a0, B:70:0x01a4, B:72:0x01b5, B:30:0x00ac, B:32:0x00b0, B:34:0x00b4, B:36:0x00b7, B:37:0x00d1, B:39:0x00d5, B:40:0x00f9, B:42:0x00ff, B:44:0x0105, B:46:0x0109, B:48:0x0135, B:50:0x0140, B:53:0x014b, B:54:0x0154, B:56:0x0158, B:59:0x0160, B:61:0x0163), top: B:78:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01a4 A[Catch: Exception -> 0x01cf, TryCatch #0 {Exception -> 0x01cf, blocks: (B:3:0x0002, B:5:0x000b, B:6:0x0010, B:8:0x001c, B:12:0x0022, B:15:0x0037, B:17:0x003b, B:18:0x003d, B:20:0x0062, B:23:0x007c, B:25:0x007f, B:27:0x0085, B:29:0x008b, B:63:0x017e, B:65:0x0184, B:67:0x0192, B:73:0x01cb, B:68:0x01a0, B:70:0x01a4, B:72:0x01b5, B:30:0x00ac, B:32:0x00b0, B:34:0x00b4, B:36:0x00b7, B:37:0x00d1, B:39:0x00d5, B:40:0x00f9, B:42:0x00ff, B:44:0x0105, B:46:0x0109, B:48:0x0135, B:50:0x0140, B:53:0x014b, B:54:0x0154, B:56:0x0158, B:59:0x0160, B:61:0x0163), top: B:78:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01b5 A[Catch: Exception -> 0x01cf, TryCatch #0 {Exception -> 0x01cf, blocks: (B:3:0x0002, B:5:0x000b, B:6:0x0010, B:8:0x001c, B:12:0x0022, B:15:0x0037, B:17:0x003b, B:18:0x003d, B:20:0x0062, B:23:0x007c, B:25:0x007f, B:27:0x0085, B:29:0x008b, B:63:0x017e, B:65:0x0184, B:67:0x0192, B:73:0x01cb, B:68:0x01a0, B:70:0x01a4, B:72:0x01b5, B:30:0x00ac, B:32:0x00b0, B:34:0x00b4, B:36:0x00b7, B:37:0x00d1, B:39:0x00d5, B:40:0x00f9, B:42:0x00ff, B:44:0x0105, B:46:0x0109, B:48:0x0135, B:50:0x0140, B:53:0x014b, B:54:0x0154, B:56:0x0158, B:59:0x0160, B:61:0x0163), top: B:78:0x0002 }] */
    public void updateTodoSpan(CharSequence charSequence, int i, int i2) {
        int i3;
        boolean z;
        int i4;
        try {
            ParagraphLayout paragraphLayout = getParagraphLayout();
            if (this.isVoiceText) {
                this.editParagraphIndex++;
            }
            Paragraph paragraph = paragraphLayout.getParagraph(this.editParagraphIndex);
            if (i2 - i <= 1 || (i3 = i2 - 1) <= 0) {
                i3 = i;
            }
            Editable editableText = getEditableText();
            if (charSequence.subSequence(i3, i2).toString().equals("\n")) {
                if (this.removeBehindSpaceHolder) {
                    this.removeBehindSpaceHolder = false;
                }
                new TodoSpan(this.isEditTodoSpanChecked, getThemeContext()).set(getText(), paragraph.start(), paragraph.end(), 17);
                this.ignoreTextChanged = true;
                Paragraph paragraph2 = paragraphLayout.getParagraph(this.editParagraphIndex + 1);
                if (editableText != null) {
                    int i5 = i2 + 1;
                    VoiceSpan[] voiceSpanArr = (VoiceSpan[]) editableText.getSpans(i, i5, VoiceSpan.class);
                    ImageSpan[] imageSpanArr = (ImageSpan[]) editableText.getSpans(i, i5, ImageSpan.class);
                    if (!DragBlockHelper.isDragEnd() || (imageSpanArr != null && imageSpanArr.length == 0)) {
                        if (paragraph2.isLast() && paragraph2.isEmpty()) {
                            getText().append((CharSequence) new TodoSpan(false, getThemeContext()).set(new SpannableStringBuilder(" "), 0, 1, 17));
                            setSelection(i2);
                            this.appendSpaceHolder = true;
                            z = true;
                        } else if (!this.isEditImageLeft && !this.isEditGraffitiLeft && voiceSpanArr.length == 0) {
                            new TodoSpan(false, getThemeContext()).set(getText(), paragraph2.start(), paragraph2.end(), 17);
                        }
                    }
                }
                if (this.removeFrontSpaceHolder) {
                    this.removeFrontSpaceHolder = false;
                    i4 = i - 1;
                    if (getText().charAt(i4) == ' ') {
                        this.ignoreTextChanged = true;
                        getText().delete(i4, i);
                        this.ignoreTextChanged = false;
                        this.appendSpaceHolder = z;
                    }
                } else if (this.removeBehindSpaceHolder) {
                    this.removeBehindSpaceHolder = false;
                    if (getText().charAt(length() - 1) == ' ') {
                        this.ignoreTextChanged = true;
                        getText().delete(length() - 1, length());
                        this.ignoreTextChanged = false;
                        this.appendSpaceHolder = z;
                    }
                }
                refresh();
            }
            if (this.isEditImageLeft) {
                this.ignoreTextChanged = true;
                getText().insert(i2, "\n");
                new TodoSpan(this.isEditTodoSpanChecked, getThemeContext()).set(getText(), paragraph.start(), i2 + 1, 17);
                this.ignoreTextChanged = false;
            } else if (paragraph.isLast() && paragraph.isEmpty() && !this.isCut) {
                this.ignoreTextChanged = true;
                getText().append((CharSequence) new TodoSpan(this.isEditTodoSpanChecked, getThemeContext()).set(new SpannableStringBuilder(" "), 0, 1, 17));
                setSelection(length() - 1);
                this.appendSpaceHolder = true;
                this.ignoreTextChanged = false;
            } else if (editableText != null && ((EmptyGraffitiSpan[]) editableText.getSpans(i, i2, EmptyGraffitiSpan.class)).length > 0) {
                getText().insert(i, "\n");
            } else {
                ImageSpan[] imageSpanArr2 = editableText != null ? (ImageSpan[]) editableText.getSpans(i, i2 + 1, ImageSpan.class) : null;
                if (!this.isCut && (!DragBlockHelper.isDragEnd() || (imageSpanArr2 != null && imageSpanArr2.length == 0))) {
                    new TodoSpan(this.isEditTodoSpanChecked, getThemeContext()).set(getText(), paragraph.start(), paragraph.end(), 17);
                }
            }
            z = false;
            if (this.removeFrontSpaceHolder) {
                this.removeFrontSpaceHolder = false;
                i4 = i - 1;
                if (getText().charAt(i4) == ' ') {
                    this.ignoreTextChanged = true;
                    getText().delete(i4, i);
                    this.ignoreTextChanged = false;
                    this.appendSpaceHolder = z;
                }
            } else if (this.removeBehindSpaceHolder) {
                this.removeBehindSpaceHolder = false;
                if (getText().charAt(length() - 1) == ' ') {
                    this.ignoreTextChanged = true;
                    getText().delete(length() - 1, length());
                    this.ignoreTextChanged = false;
                    this.appendSpaceHolder = z;
                }
            }
            refresh();
        } catch (Exception e) {
            Logger.e("updateTodoSpan error :: ");
            e.printStackTrace();
        }
    }

    private boolean isVoiceText(Paragraph paragraph) {
        String result;
        VoiceSpan[] voiceSpanArr = (VoiceSpan[]) getText().getSpans(paragraph.start() - 2, paragraph.start(), VoiceSpan.class);
        if (voiceSpanArr.length <= 0 || (result = voiceSpanArr[0].getResult()) == null || "".equals(result) || paragraph.start() + result.length() > getText().toString().length()) {
            return false;
        }
        String strSubstring = getText().toString().substring(paragraph.start(), paragraph.end());
        if (strSubstring.endsWith("\n")) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        return strSubstring.equals(result);
    }

    private boolean deleteFromTodoParagraphUntilEnd(Selection selection) {
        if (selection.end() != length()) {
            return false;
        }
        if (selection.start() != 0 && getText().charAt(selection.start() - 1) != '\n') {
            return false;
        }
        Paragraph paragraphForOffset = getParagraphLayout().getParagraphForOffset(selection.start());
        TodoSpan[] todoSpanArr = (TodoSpan[]) getText().getSpans(paragraphForOffset.start(), paragraphForOffset.end(), TodoSpan.class);
        if (todoSpanArr == null || todoSpanArr.length <= 0 || paragraphForOffset.start() != selection.start()) {
            return false;
        }
        getText().replace(selection.start(), selection.end(), " ");
        setSelection(selection.start());
        this.appendSpaceHolder = true;
        Logger.i("deleteFromTodoParagraphUntilEnd success !");
        return true;
    }

    private void addTodoSpans(ArrayList<Paragraph> arrayList) {
        for (Paragraph paragraph : arrayList) {
            if (((VoiceSpan[]) getText().getSpans(paragraph.start(), paragraph.end(), VoiceSpan.class)).length == 0 && !isVoiceText(paragraph)) {
                if (!paragraph.isLast() || !paragraph.isEmpty()) {
                    if (paragraph.start() >= 2 && isVoiceSpan(paragraph.start() - 2, paragraph.start())) {
                        append(" ");
                    }
                    new TodoSpan(false, getThemeContext()).set(getText(), paragraph.start(), paragraph.end(), 17);
                } else {
                    getText().append((CharSequence) new TodoSpan(false, getThemeContext()).set(new SpannableStringBuilder(" "), 0, 1, 17));
                    this.appendSpaceHolder = true;
                }
            }
        }
    }

    private void removeTodoSpans(ArrayList<TodoSpan> arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        Iterator<TodoSpan> it = arrayList.iterator();
        while (it.hasNext()) {
            it.next().remove(getText());
        }
    }

    public void batchUpdateTodoSpans() {
        this.isLongClickDrag = false;
        ParagraphLayout paragraphLayout = getParagraphLayout();
        Selection selection = new Selection(this);
        int lineForOffset = paragraphLayout.getLineForOffset(selection.start());
        boolean z = true;
        int lineForOffset2 = !selection.isEmpty() ? paragraphLayout.getLineForOffset(selection.end() - 1) : lineForOffset;
        ArrayList<Paragraph> arrayList = new ArrayList<>((lineForOffset2 - lineForOffset) + 1);
        ArrayList<TodoSpan> arrayList2 = new ArrayList<>();
        while (lineForOffset <= lineForOffset2) {
            Paragraph paragraph = paragraphLayout.getParagraph(lineForOffset);
            ImageSpan[] imageSpanArr = (ImageSpan[]) getText().getSpans(paragraph.start(), paragraph.end(), ImageSpan.class);
            EmptyGraffitiSpan[] emptyGraffitiSpanArr = (EmptyGraffitiSpan[]) getText().getSpans(paragraph.start(), paragraph.end(), EmptyGraffitiSpan.class);
            if ((imageSpanArr == null || imageSpanArr.length <= 0) && (emptyGraffitiSpanArr == null || emptyGraffitiSpanArr.length <= 0)) {
                TodoSpan[] todoSpanArr = (TodoSpan[]) getText().getSpans(paragraph.start(), paragraph.end(), TodoSpan.class);
                if (todoSpanArr == null || todoSpanArr.length <= 0) {
                    z = false;
                } else {
                    Collections.addAll(arrayList2, todoSpanArr);
                }
                arrayList.add(paragraph);
            }
            lineForOffset++;
        }
        removeTodoSpans(arrayList2);
        if (!z) {
            addTodoSpans(arrayList);
        }
        setSelection(getSelectionEnd());
    }

    private boolean isGraffitiSpan(int i, int i2) {
        EmptyGraffitiSpan[] emptyGraffitiSpanArr = (EmptyGraffitiSpan[]) getText().getSpans(i, i2, EmptyGraffitiSpan.class);
        return emptyGraffitiSpanArr != null && emptyGraffitiSpanArr.length > 0;
    }

    public int getImageCount() {
        Editable text = getText();
        ImageSpan[] imageSpanArr = (ImageSpan[]) text.getSpans(0, text.length(), ImageSpan.class);
        if (imageSpanArr == null) {
            return 0;
        }
        return imageSpanArr.length;
    }

    private boolean cursorAtImageLeft(int i) {
        return i >= 0 && length() > i && getText().charAt(i) == 65532 && isImageSpan(i, i + 1);
    }

    private boolean cursorAtGraffitiLeft(int i) {
        return i >= 0 && length() > i && getText().charAt(i) == 65532 && isGraffitiSpan(i, i + 1);
    }

    private boolean cursorAtImageRight(int i) {
        if (i <= 0) {
            return false;
        }
        try {
            int i2 = i - 1;
            return length() > i2 && getText().charAt(i2) == 65532 && isImageSpan(i2, i);
        } catch (Exception e) {
            Logger.e("cursorAtImageRight error !!! " + e.getMessage());
            return false;
        }
    }

    private boolean cursorAtGraffitiRight(int i) {
        if (i <= 0) {
            return false;
        }
        try {
            int i2 = i - 1;
            return length() > i2 && getText().charAt(i2) == 65532 && isGraffitiSpan(i2, i);
        } catch (Exception e) {
            Logger.e("cursorAtGraffitiRight error !!! " + e.getMessage());
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkForEditImageSide(int i, int i2) {
        if (cursorAtImageRight(i)) {
            this.isEditImageRight = true;
            if (i2 > 0) {
                this.isEditMultiText = true;
                return;
            }
            return;
        }
        if (cursorAtImageLeft(i + i2)) {
            this.isEditImageLeft = true;
            if (i2 > 0) {
                this.isEditMultiText = true;
            }
        }
    }

    public boolean checkForImageSide(int i, int i2) {
        return cursorAtImageLeft(i2 + i) || cursorAtImageRight(i);
    }

    public boolean checkForVoiceSide(int i) {
        boolean z;
        try {
            z = length() > i && getText().charAt(i) == 65532 && isVoiceSpan(i, i + 1);
        } catch (Exception e) {
            Logger.e("cursorAtVoiceLeft error !!! " + e.getMessage());
        }
        if (z) {
            return true;
        }
        if (i <= 0) {
            return false;
        }
        try {
            int i2 = i - 1;
            return length() > i2 && getText().charAt(i2) == 65532 && isVoiceSpan(i2, i);
        } catch (Exception e2) {
            Logger.e("cursorAtVoiceRight error !!! " + e2.getMessage());
            return false;
        }
    }

    public void checkForGraffitiSide(int i, int i2) {
        if (cursorAtGraffitiRight(i)) {
            this.isEditGraffitiRight = true;
            if (i2 > 0) {
                this.isEditMultiText = true;
                return;
            }
            return;
        }
        if (cursorAtGraffitiLeft(i + i2)) {
            this.isEditGraffitiLeft = true;
            if (i2 > 0) {
                this.isEditMultiText = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealImageLeftChange(CharSequence charSequence, int i, int i2) {
        int i3 = i2 + i;
        if ("\n".equals(charSequence.subSequence(i, i3).toString())) {
            return;
        }
        this.ignoreTextChanged = true;
        try {
            if (isVoiceSpan(i, i3)) {
                setSelection(i3);
            } else if (this.isEditGraffitiLeft) {
                getText().insert(i3, "\n");
                setSelection(i3);
            } else if (!isImageSpan(i, i3)) {
                if (this.isEditMultiText) {
                    getText().insert(i3, "\n");
                    setSelection(i3);
                } else {
                    getText().insert(i3, "\n");
                    setSelection(i3);
                }
            }
        } catch (Exception e) {
            Logger.e("dealImageLeftChange error!!! " + e.getMessage());
        }
        this.ignoreTextChanged = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0090 A[Catch: Exception -> 0x009c, TRY_LEAVE, TryCatch #0 {Exception -> 0x009c, blocks: (B:5:0x0014, B:8:0x001c, B:10:0x0020, B:11:0x002d, B:13:0x0031, B:14:0x003e, B:16:0x0044, B:18:0x0054, B:20:0x005a, B:21:0x006e, B:23:0x0074, B:24:0x007f, B:26:0x0085, B:27:0x008c, B:28:0x0090), top: B:34:0x0014 }] */
    public void dealImageRightChange(CharSequence charSequence, int i, int i2) {
        int i3 = i2 + i;
        if ("\n".equals(charSequence.subSequence(i, i3).toString())) {
            return;
        }
        this.ignoreTextChanged = true;
        try {
            if (!isImageSpan(i, i3)) {
                if (this.isEditGraffitiRight || this.isEditMultiText || i3 >= length()) {
                    getText().insert(i, "\n");
                    setSelection(i3 + 1);
                } else {
                    int i4 = i3 + 1;
                    if (!"\n".equals(charSequence.subSequence(i3, i4).toString())) {
                        if (cursorAtImageLeft(i3)) {
                            getText().insert(i, "\n");
                            this.ignoreTextChanged = true;
                            getText().insert(i4, "\n");
                            setSelection(i4);
                        } else if (cursorAtTodoParagraph(i4)) {
                            getText().insert(i, "\n");
                            setSelection(i4);
                        } else {
                            if (!isVoiceSpan(i, i3)) {
                                getText().insert(i, "\n");
                            }
                            setSelection(i4);
                        }
                    } else {
                        getText().insert(i, "\n");
                        setSelection(i3 + 1);
                    }
                }
            }
        } catch (Exception e) {
            Logger.e("dealImageRightChange error!!! " + e.getMessage());
        }
        this.ignoreTextChanged = false;
    }

    private boolean move(int i) {
        int lineStart;
        int lineStart2;
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        Layout layout = getLayout();
        if (layout == null) {
            return false;
        }
        if (selectionStart != selectionEnd) {
            int iMin = Math.min(selectionStart, selectionEnd);
            int iMax = Math.max(selectionStart, selectionEnd);
            if (i == 0) {
                setSelection(iMin);
            } else {
                setSelection(iMax);
            }
            if (iMin == 0) {
                length();
            }
        } else {
            int lineForOffset = layout.getLineForOffset(selectionEnd);
            if (i == 0) {
                if (lineForOffset > 0) {
                    int paragraphDirection = layout.getParagraphDirection(lineForOffset);
                    int i2 = lineForOffset - 1;
                    if (paragraphDirection == layout.getParagraphDirection(i2)) {
                        lineStart2 = layout.getOffsetForHorizontal(i2, layout.getPrimaryHorizontal(selectionEnd));
                    } else {
                        lineStart2 = layout.getLineStart(i2);
                    }
                    setSelection(lineStart2);
                }
            } else if (lineForOffset < layout.getLineCount() - 1) {
                int paragraphDirection2 = layout.getParagraphDirection(lineForOffset);
                int i3 = lineForOffset + 1;
                if (paragraphDirection2 == layout.getParagraphDirection(i3)) {
                    lineStart = layout.getOffsetForHorizontal(i3, layout.getPrimaryHorizontal(selectionEnd));
                } else {
                    lineStart = layout.getLineStart(i3);
                }
                setSelection(lineStart);
            }
        }
        return true;
    }

    private boolean moveSelection(int i) {
        int selectionStart = getSelectionStart();
        if (getLayout() == null) {
            return false;
        }
        if (i == 0) {
            int i2 = selectionStart - 1;
            if (i2 >= 0) {
                setSelection(i2);
            }
        } else {
            int i3 = selectionStart + 1;
            if (i3 <= length()) {
                setSelection(i3);
            }
        }
        return true;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        if (inputConnectionOnCreateInputConnection != null) {
            return new BackspaceInputConnection(inputConnectionOnCreateInputConnection, true);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        sectionGraffitiSpans(i == 67);
        Selection selection = new Selection(this);
        if (i != 67) {
            if (i != 112) {
                switch (i) {
                    case 19:
                        if (move(0)) {
                            return true;
                        }
                        break;
                    case 20:
                        if (move(1)) {
                            return true;
                        }
                        break;
                    case 21:
                        if (moveSelection(0)) {
                            return true;
                        }
                        break;
                    case 22:
                        if (moveSelection(1)) {
                            return true;
                        }
                        break;
                }
            } else {
                Editable editableText = getEditableText();
                if (editableText != null && selection.isEmpty() && selection.start() == editableText.length()) {
                    return true;
                }
            }
        } else if (deleteVoiceSpanAround(selection.start()) || deleteImageSpanAround(selection.start()) || deleteNotRecognizedSpanAround(selection.start()) || deleteKeyAction(selection)) {
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a6, code lost:
    
        if (r2.getSpanStart(r3[0]) == r13) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean deleteImageSpanAround(int r13) {
        /*
            Method dump skipped, instruction units count: 215
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zui.notes.main.widget.NotesEditText.deleteImageSpanAround(int):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean deleteNotRecognizedSpanAround(int i) {
        if (i > 1) {
            Editable editableText = getEditableText();
            Layout layout = getLayout();
            if (layout == null) {
                Logger.d("layout is null");
                return false;
            }
            int lineStart = layout.getLineStart(layout.getLineForOffset(i));
            if (editableText != null && i == lineStart) {
                NotRecognizedSpan[] notRecognizedSpanArr = (NotRecognizedSpan[]) editableText.getSpans(i, i + 1, NotRecognizedSpan.class);
                int i2 = i - 2;
                int i3 = i - 1;
                NotRecognizedSpan[] notRecognizedSpanArr2 = (NotRecognizedSpan[]) editableText.getSpans(i2, i3, NotRecognizedSpan.class);
                if (notRecognizedSpanArr.length != 0 || notRecognizedSpanArr2.length != 0) {
                    setSelection(i3);
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0072, code lost:
    
        if (hasSelection() != false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean deleteVoiceSpanAround(int r10) {
        /*
            r9 = this;
            r0 = 0
            r1 = 1
            if (r10 <= r1) goto L97
            android.text.Editable r2 = r9.getEditableText()
            if (r2 == 0) goto L97
            int r3 = r10 + 1
            java.lang.Class<com.zui.notes.main.ui.edit.spans.VoiceSpan> r4 = com.zui.notes.main.ui.edit.spans.VoiceSpan.class
            java.lang.Object[] r3 = r2.getSpans(r10, r3, r4)
            com.zui.notes.main.ui.edit.spans.VoiceSpan[] r3 = (com.zui.notes.main.ui.edit.spans.VoiceSpan[]) r3
            int r4 = r10 + (-2)
            int r5 = r10 + (-1)
            java.lang.Class<com.zui.notes.main.ui.edit.spans.VoiceSpan> r6 = com.zui.notes.main.ui.edit.spans.VoiceSpan.class
            java.lang.Object[] r4 = r2.getSpans(r4, r5, r6)
            com.zui.notes.main.ui.edit.spans.VoiceSpan[] r4 = (com.zui.notes.main.ui.edit.spans.VoiceSpan[]) r4
            int r3 = r3.length
            if (r3 == 0) goto L25
            r3 = r1
            goto L26
        L25:
            r3 = r0
        L26:
            int r4 = r4.length
            if (r4 == 0) goto L2b
            r4 = r1
            goto L2c
        L2b:
            r4 = r0
        L2c:
            if (r3 != 0) goto L30
            if (r4 == 0) goto L97
        L30:
            r3 = r3 ^ r4
            if (r3 == 0) goto L93
            android.text.Layout r3 = r9.getLayout()
            int r6 = r3.getLineForOffset(r10)
            int r7 = r3.getLineStart(r6)
            int r8 = r3.getLineEnd(r6)
            if (r4 == 0) goto L75
            if (r7 == r8) goto L74
            int r3 = r8 - r7
            if (r3 != r1) goto L5a
            java.lang.CharSequence r3 = r2.subSequence(r7, r8)
            java.lang.String r3 = r3.toString()
            boolean r3 = com.zui.notes.main.utils.Utils.isNextLineChar(r3)
            if (r3 == 0) goto L5a
            goto L74
        L5a:
            java.lang.Class<com.zui.notes.main.ui.edit.spans.TodoSpan> r3 = com.zui.notes.main.ui.edit.spans.TodoSpan.class
            java.lang.Object[] r3 = r2.getSpans(r7, r8, r3)
            com.zui.notes.main.ui.edit.spans.TodoSpan[] r3 = (com.zui.notes.main.ui.edit.spans.TodoSpan[]) r3
            int r4 = r3.length
            if (r4 == 0) goto L6e
            r3 = r3[r0]
            int r2 = r2.getSpanStart(r3)
            if (r2 != r10) goto L6e
            return r0
        L6e:
            boolean r10 = r9.hasSelection()
            if (r10 == 0) goto L93
        L74:
            return r0
        L75:
            if (r6 <= r1) goto L93
            int r6 = r6 - r1
            int r10 = r3.getLineStart(r6)
            int r3 = r3.getLineEnd(r6)
            int r4 = r3 - r10
            if (r4 != r1) goto L93
            java.lang.CharSequence r10 = r2.subSequence(r10, r3)
            java.lang.String r10 = r10.toString()
            boolean r10 = com.zui.notes.main.utils.Utils.isNextLineChar(r10)
            if (r10 == 0) goto L93
            return r0
        L93:
            r9.setSelection(r5)
            return r1
        L97:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zui.notes.main.widget.NotesEditText.deleteVoiceSpanAround(int):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean deleteKeyAction(Selection selection) {
        TodoSpan[] todoSpanArr;
        TodoSpan[] todoSpanArr2;
        try {
            if (length() > 0 && length() == selection.start() && getText().charAt(length() - 1) == ' ' && this.appendSpaceHolder && ((length() == 1 || getText().charAt(length() - 2) == '\n') && (todoSpanArr2 = (TodoSpan[]) getText().getSpans(length() - 1, length(), TodoSpan.class)) != null && todoSpanArr2.length > 0)) {
                setSelection(length() - 1);
                return true;
            }
            Paragraph paragraphForOffset = getParagraphLayout().getParagraphForOffset(selection.start());
            if (paragraphForOffset != getParagraphLayout().getParagraphForOffset(selection.end())) {
                this.isCut = true;
            }
            if (paragraphForOffset.start() == selection.start()) {
                boolean zIsEmpty = selection.isEmpty();
                boolean z = selection.start() == 0 && selection.end() == length();
                boolean z2 = paragraphForOffset.start() == paragraphForOffset.end();
                if ((zIsEmpty || z) && !z2 && (todoSpanArr = (TodoSpan[]) getText().getSpans(paragraphForOffset.start(), paragraphForOffset.end(), TodoSpan.class)) != null && todoSpanArr.length > 0) {
                    addHistory(new SpannableStringBuilder(getText()), selection.start(), selection.start());
                    todoSpanArr[0].remove(getText());
                    TextChangeListener textChangeListener = this.mTextChangeListener;
                    if (textChangeListener != null) {
                        textChangeListener.onTextChanged();
                    }
                    for (TextWatcher textWatcher : (TextWatcher[]) getText().getSpans(0, length(), TextWatcher.class)) {
                        if (textWatcher != this.mTextWatcher) {
                            textWatcher.afterTextChanged(getText());
                        }
                    }
                    refresh();
                    this.mDataChanged = true;
                    Logger.i("KEYCODE_DEL remove todoSpan");
                    return zIsEmpty;
                }
            }
            if (cursorAtGraffitiLeft(selection.start())) {
                Editable editableText = getEditableText();
                Layout layout = getLayout();
                int lineForOffset = layout.getLineForOffset(selection.start());
                if (lineForOffset >= 1) {
                    int i = lineForOffset - 1;
                    int lineStart = layout.getLineStart(i);
                    int lineEnd = layout.getLineEnd(i);
                    if (lineEnd - lineStart == 1 && Utils.isNextLineChar(editableText.subSequence(lineStart, lineEnd).toString())) {
                        this.ignoreTextChanged = true;
                        return false;
                    }
                }
                addHistory(clone(getText()), selection.start(), selection.start() - 1);
                setSelection(selection.start() - 1);
                return true;
            }
            if (selection.start() > 0 && cursorAtGraffitiRight(selection.start() - 1) && getText().charAt(selection.start() - 1) == '\n') {
                this.ignoreTextChanged = true;
                addHistory(clone(getText()), selection.start(), selection.start() - 1);
                if (getParagraphLayout().getParagraphForOffset(selection.start()).isEmpty()) {
                    getText().delete(selection.start() - 1, selection.start());
                } else {
                    getText().delete(selection.start(), selection.end());
                }
                setSelection(selection.start() - 1);
                this.ignoreTextChanged = false;
                return true;
            }
            if (selection.start() > 0 && (cursorAtImageRight(selection.start()) || cursorAtGraffitiRight(selection.start()))) {
                changeMinHeight(((ClickReplacementSpan[]) getText().getSpans(selection.start() - 1, selection.start(), ClickReplacementSpan.class))[0].getShowHeight());
            }
            return false;
        } catch (Exception e) {
            this.ignoreTextChanged = false;
            Logger.e("KEYCODE_DEL error!!! " + e.getMessage());
            return false;
        }
    }

    public void addHistory(Spannable spannable, int i, int i2) {
        if (this.modifyByProgramCounter.get() == 0) {
            getExecutor().executeCommand(new NoteCommand(this, NoteCommand.EDITTEXT_CONTENT, spannable, i, i2));
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ImageSpan[] imageSpanArr;
        if (ImeUtilsKt.hasIme(this)) {
            setImeHeight(ImeUtilsKt.getImeHeight(this));
        }
        if (motionEvent.getAction() == 0) {
            this.lastDownTime = motionEvent.getEventTime();
            this.x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            this.y = y;
            this.currentImageSpans = getImageSpans(this.x, y);
        }
        if (motionEvent.getAction() == 1 && motionEvent.getEventTime() - this.lastDownTime < ViewConfiguration.getLongPressTimeout() && (imageSpanArr = this.currentImageSpans) != null && imageSpanArr.length > 0) {
            Logger.d("Click imageSpan[0]: " + this.currentImageSpans[0]);
            if (DragBlockHelper.isDragEnd()) {
                onImageClicked(this.currentImageSpans[0]);
            }
            return true;
        }
        boolean z = motionEvent.getToolType(0) == 2;
        if (motionEvent.getAction() == 0 && z && getMode() == NoteMode.T_MODE) {
            checkEventOnTargetSpan(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    private void checkEventOnTargetSpan(MotionEvent motionEvent) {
        int y = (int) motionEvent.getY();
        Layout layout = getLayout();
        int lineForVertical = layout.getLineForVertical(y);
        int lineEnd = layout.getLineEnd(lineForVertical);
        int lineStart = layout.getLineStart(lineForVertical);
        EmptyGraffitiSpan[] emptyGraffitiSpanArr = (EmptyGraffitiSpan[]) getText().getSpans(lineStart, lineEnd, EmptyGraffitiSpan.class);
        if (emptyGraffitiSpanArr != null && emptyGraffitiSpanArr.length > 0) {
            updateCursorBySpan(y, layout, lineForVertical, emptyGraffitiSpanArr[0]);
            return;
        }
        ImageSpan[] imageSpanArr = (ImageSpan[]) getText().getSpans(lineStart, lineEnd, ImageSpan.class);
        if (imageSpanArr == null || imageSpanArr.length <= 0) {
            return;
        }
        updateCursorBySpan(y, layout, lineForVertical, imageSpanArr[0]);
    }

    private void updateCursorBySpan(int i, Layout layout, int i2, ClickReplacementSpan clickReplacementSpan) {
        boolean z = i < layout.getLineTop(i2) + (clickReplacementSpan.getShowHeight() / 2);
        Editable editableText = getEditableText();
        if (editableText != null) {
            int spanStart = editableText.getSpanStart(clickReplacementSpan);
            int spanEnd = editableText.getSpanEnd(clickReplacementSpan);
            if (z) {
                int i3 = i2 - 1;
                if (i3 >= 0) {
                    int lineStart = layout.getLineStart(i3);
                    int lineEnd = layout.getLineEnd(i3);
                    if (((ClickReplacementSpan[]) getText().getSpans(lineStart, lineEnd, ClickReplacementSpan.class)).length > 0) {
                        this.index = spanStart;
                    } else {
                        this.index = lineEnd - 1;
                    }
                } else {
                    this.index = spanStart;
                }
            } else {
                int lineCount = layout.getLineCount() - 1;
                if (i2 == lineCount) {
                    this.index = spanEnd;
                } else {
                    int i4 = i2 + 1;
                    int lineStart2 = layout.getLineStart(i4);
                    int lineEnd2 = layout.getLineEnd(i4);
                    if (((ClickReplacementSpan[]) getText().getSpans(lineStart2, lineEnd2, ClickReplacementSpan.class)).length > 0) {
                        this.index = spanEnd;
                    } else {
                        if (i4 != lineCount) {
                            lineEnd2--;
                        }
                        this.index = lineEnd2;
                    }
                }
            }
            Logger.d("isDownTop: " + z + "; line: " + i2 + "; index: " + this.index + " spanStart = " + spanStart + " spanEnd = " + spanEnd);
            if (!hasFocus()) {
                requestFocus();
            }
            if ((clickReplacementSpan instanceof EmptyGraffitiSpan) && !((EmptyGraffitiSpan) clickReplacementSpan).isShowPreview()) {
                if (z) {
                    NoteGraffitiHelper.getInstance().scrollToContentTop();
                } else {
                    NoteGraffitiHelper.getInstance().scrollToContentBottom();
                }
            }
            setSelection(this.index);
        }
    }

    @Override // android.widget.TextView
    public int getOffsetForPosition(float f, float f2) {
        int i = this.index;
        return i != -1 ? i : super.getOffsetForPosition(f, f2);
    }

    public void allowKeyboardShow(boolean z) {
        setEnabled(z);
    }

    @Override // com.zui.notes.main.widget.BaseEditText, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Logger.d("NotesEditText onTouchEvent ev.getAction()" + motionEvent.getAction());
        if (!isEnabled() && !DeviceUtils.isVoicing()) {
            setEnabled(true);
        }
        this.mNeedScrollState = true;
        if (motionEvent.getButtonState() == 2) {
            this.mLongClickVoiceSpan = checkVoiceArea((int) motionEvent.getX(), (int) motionEvent.getY());
            ImageSpan imageSpanCheckImageArea = checkImageArea((int) motionEvent.getX(), (int) motionEvent.getY());
            this.mLongClickImageSpan = imageSpanCheckImageArea;
            if (longClickActions(this.mLongClickVoiceSpan, imageSpanCheckImageArea)) {
                return true;
            }
            if (this.mLongClickImageSpan != null || this.mLongClickVoiceSpan != null) {
                performLongClick();
                return true;
            }
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            if (!isEnabled() && !DeviceUtils.isVoicing()) {
                setEnabled(true);
            }
            this.alreadyPerformLongClick = false;
            this.mLastY = motionEvent.getY();
            this.mLastX = motionEvent.getX();
            this.mLongClickImageSpan = checkImageArea((int) motionEvent.getX(), (int) motionEvent.getY());
            this.isLongClickNotRecognizedSpan = checkNotRecognizedArea((int) motionEvent.getX(), (int) motionEvent.getY()) != null;
            this.isLongClickDrag = false;
            TodoSpan todoSpan = getTodoSpan((int) this.mLastX, (int) this.mLastY);
            this.mTodoSpan = todoSpan;
            if (todoSpan != null && todoSpan.isTouchInDrawable(this.mLastX, this.mLastY)) {
                this.mTodoSpan.onClick(this);
                this.mTodoSpan = null;
                return true;
            }
        } else if (action == 1) {
            if (getMode() == NoteMode.ISIMGSPANDRAG) {
                setMode(NoteMode.EDIT);
            }
            sectionGraffitiSpans(false);
        } else if (action == 2) {
            boolean zIsLongPressAndMove = isLongPressAndMove(this.mLastX, this.mLastY, motionEvent.getX(), motionEvent.getY(), motionEvent.getDownTime(), motionEvent.getEventTime(), 300L);
            if ((this.mLongClickImageSpan != null || this.isLongClickNotRecognizedSpan) && zIsLongPressAndMove) {
                this.enableLongClick = false;
                if (!this.alreadyPerformLongClick) {
                    performLongClick();
                }
                this.alreadyPerformLongClick = true;
                PicLongClickPop picLongClickPop = this.mPicLongClickPop;
                if (picLongClickPop != null && picLongClickPop.isShowing()) {
                    this.mPicLongClickPop.dismiss();
                }
                return true;
            }
        }
        boolean z = this.mGestureDetector.onTouchEvent(motionEvent) || super.onTouchEvent(motionEvent);
        if (motionEvent.getAction() == 3) {
            ImageSpan[] imageSpanArr = (ImageSpan[]) getText().getSpans(getSelectionStart(), getSelectionEnd(), ImageSpan.class);
            if (getSelectionStart() != getSelectionEnd() && imageSpanArr != null && imageSpanArr.length > 0) {
                hideMagnifier(this);
            }
        }
        if ((motionEvent.getAction() == 1 || motionEvent.getAction() == 3) && getMode() == NoteMode.T_MODE) {
            this.index = -1;
        }
        return z;
    }

    public void hideMagnifier(EditText editText) {
        Logger.i("hideMagnifier");
        try {
            Field declaredField = TextView.class.getDeclaredField("mEditor");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(editText);
            Field declaredField2 = obj.getClass().getDeclaredField("mMagnifierAnimator");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            Method declaredMethod = obj2.getClass().getDeclaredMethod("dismiss", new Class[0]);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(obj2, new Object[0]);
        } catch (Exception e) {
            Logger.i("Exception:" + e.getMessage());
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sectionGraffitiSpans(boolean z) {
        if (hasSelection() || z || getExecutor().isUndoOrRedo) {
            this.mCurTextLength = getText().length();
            if (this.mGraffitiSpanListener != null) {
                this.mSelectionGraffitiSpans = (EmptyGraffitiSpan[]) getText().getSpans(0, getExecutor().isUndoOrRedo ? this.mCurTextLength - 1 : getSelectionEnd(), EmptyGraffitiSpan.class);
                if (z && !hasSelection()) {
                    for (EmptyGraffitiSpan emptyGraffitiSpan : this.mSelectionGraffitiSpans) {
                        if (getText().getSpanStart(emptyGraffitiSpan) == getSelectionEnd()) {
                            return;
                        }
                    }
                }
                this.mGraffitiSpanListener.onSectionGraffitiSpans(this.mSelectionGraffitiSpans);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void penModelTouchGraffiti(MotionEvent motionEvent) {
        Logger.d("penModelTouchGraffiti........");
        int y = (((int) motionEvent.getY()) - getTotalPaddingTop()) + getScrollY();
        Layout layout = getLayout();
        int lineForVertical = layout.getLineForVertical(y);
        int lineEnd = layout.getLineEnd(lineForVertical);
        int lineStart = layout.getLineStart(lineForVertical);
        setSelection(lineStart);
        if (getMode() == NoteMode.PEN) {
            int x = (((int) motionEvent.getX()) - getTotalPaddingLeft()) + getScrollX();
            int i = (lineEnd <= 0 || getText().charAt(lineEnd + (-1)) != Constants.N_CHAR.charValue()) ? lineEnd : lineEnd - 1;
            if (lineStart < i) {
                float f = x;
                if (f < layout.getPrimaryHorizontal(i)) {
                    int i2 = 0;
                    while (i2 < i - lineStart) {
                        float primaryHorizontal = layout.getPrimaryHorizontal(i2);
                        int i3 = i2 + 1;
                        float primaryHorizontal2 = layout.getPrimaryHorizontal(i3);
                        if (f != primaryHorizontal) {
                            if (f != primaryHorizontal2) {
                                if (f > primaryHorizontal && f < primaryHorizontal2) {
                                    if (Math.abs(f - primaryHorizontal) > Math.abs(f - primaryHorizontal2)) {
                                        setSelection(i2 + lineStart + 1);
                                        break;
                                    } else {
                                        setSelection(i2 + lineStart);
                                        break;
                                    }
                                }
                                i2 = i3;
                            } else {
                                setSelection(i2 + lineStart + 1);
                                break;
                            }
                        } else {
                            setSelection(i2 + lineStart);
                            break;
                        }
                    }
                } else {
                    setSelection(i);
                }
            }
        }
        EmptyGraffitiSpan[] emptyGraffitiSpanArr = (EmptyGraffitiSpan[]) getText().getSpans(lineStart, lineEnd, EmptyGraffitiSpan.class);
        Logger.d("line: " + lineForVertical + "; lineStart: " + lineStart + "; lineEnd: " + lineEnd + "; graffitiSpan: " + Arrays.toString(emptyGraffitiSpanArr));
        if (emptyGraffitiSpanArr != null) {
            Logger.d("graffitiSpan size: " + emptyGraffitiSpanArr.length);
        }
        if (getMode() == NoteMode.PEN) {
            if (emptyGraffitiSpanArr == null || emptyGraffitiSpanArr.length == 0 || (emptyGraffitiSpanArr.length == 1 && !emptyGraffitiSpanArr[0].isTouchIn(motionEvent.getX(), motionEvent.getY()))) {
                Logger.i("penModelTouchGraffiti  to edit....");
                this.mGraffitiListener.penModelToEditModel();
                setMode(NoteMode.EDIT);
            }
        }
    }

    public boolean checkPaddingBottomDrawGraffiti(MotionEvent motionEvent) {
        Logger.d("checkPaddingBottomDrawGraffiti");
        if (getMode() != NoteMode.SHOW) {
            float height = getLayout().getHeight() + getTotalPaddingTop();
            if (height < motionEvent.getY()) {
                Editable text = getText();
                int length = text.length();
                EmptyGraffitiSpan[] emptyGraffitiSpanArr = (EmptyGraffitiSpan[]) text.getSpans(text.toString().endsWith("\n") ? Math.max(length - 1, 0) : length, length, EmptyGraffitiSpan.class);
                if (emptyGraffitiSpanArr == null || emptyGraffitiSpanArr.length == 0) {
                    if (getMode() == NoteMode.PEN || motionEvent.getToolType(0) == 2) {
                        if (this.mGraffitiListener == null) {
                            return true;
                        }
                        this.mGraffitiListener.onShowGraffitiView((int) (height + getLineSpacingExtra()), Integer.MIN_VALUE, -1, null);
                        return true;
                    }
                } else if (getMode() == NoteMode.EDIT) {
                    EmptyGraffitiSpan emptyGraffitiSpan = emptyGraffitiSpanArr[0];
                    boolean zIsTouchIn = emptyGraffitiSpan.isTouchIn(motionEvent.getX(), motionEvent.getY());
                    if (zIsTouchIn) {
                        onShowGraffitiView(emptyGraffitiSpan);
                    }
                    return zIsTouchIn;
                }
            }
        }
        return false;
    }

    public void insertGraffitiView(int i, int i2, int i3) {
        GraffitiListener graffitiListener = this.mGraffitiListener;
        if (graffitiListener != null) {
            graffitiListener.onShowGraffitiView(i, i2, i3, null);
        }
    }

    public VoiceSpan checkVoiceArea(int i, int i2) {
        Logger.d("checkVoiceArea");
        int totalPaddingLeft = (i - getTotalPaddingLeft()) + getScrollX();
        int totalPaddingTop = (i2 - getTotalPaddingTop()) + getScrollY();
        VoiceSpan[] voiceSpans = getVoiceSpans(totalPaddingLeft, totalPaddingTop);
        int lineForVertical = getLayout().getLineForVertical(totalPaddingTop);
        if (voiceSpans == null || voiceSpans.length != 1 || !inImageBound(totalPaddingLeft, totalPaddingTop, lineForVertical)) {
            return null;
        }
        Logger.d("touch area voiceSpans");
        VoiceSpan voiceSpan = voiceSpans[0];
        this.voiceX = voiceSpan.getX();
        this.voiceY = ((voiceSpan.getY() - getTotalPaddingTop()) - getScrollY()) + ((int) getY()) + SystemPropertiesUtil.getStatusBarHeight(getContext());
        return voiceSpans[0];
    }

    public ImageSpan checkImageArea(int i, int i2) {
        Logger.d("checkImageArea");
        int totalPaddingLeft = (i - getTotalPaddingLeft()) + getScrollX();
        int totalPaddingTop = (i2 - getTotalPaddingTop()) + getScrollY();
        ImageSpan[] imageSpans = getImageSpans(totalPaddingLeft, totalPaddingTop);
        int lineForVertical = getLayout().getLineForVertical(totalPaddingTop);
        if (imageSpans == null || imageSpans.length != 1 || !inImageBound(totalPaddingLeft, totalPaddingTop, lineForVertical)) {
            return null;
        }
        Logger.d("touch area imageSpan");
        return imageSpans[0];
    }

    public NotRecognizedSpan checkNotRecognizedArea(int i, int i2) {
        Logger.d("checkImageArea");
        int totalPaddingLeft = (i - getTotalPaddingLeft()) + getScrollX();
        int totalPaddingTop = (i2 - getTotalPaddingTop()) + getScrollY();
        NotRecognizedSpan[] notRecognizedSpans = getNotRecognizedSpans(totalPaddingLeft, totalPaddingTop);
        int lineForVertical = getLayout().getLineForVertical(totalPaddingTop);
        if (notRecognizedSpans == null || notRecognizedSpans.length != 1 || !inImageBound(totalPaddingLeft, totalPaddingTop, lineForVertical)) {
            return null;
        }
        Logger.d("touch area notRecognizedSpan");
        return notRecognizedSpans[0];
    }

    public EmptyGraffitiSpan checkGraffitiSpan(int i) {
        int totalPaddingTop = (i - getTotalPaddingTop()) + getScrollY();
        Layout layout = getLayout();
        Editable text = getText();
        if (layout == null || text == null) {
            Logger.e("layout or editable is null.");
            return null;
        }
        int lineForVertical = layout.getLineForVertical(totalPaddingTop);
        EmptyGraffitiSpan[] emptyGraffitiSpanArr = (EmptyGraffitiSpan[]) text.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), EmptyGraffitiSpan.class);
        if (emptyGraffitiSpanArr == null || emptyGraffitiSpanArr.length <= 0) {
            return null;
        }
        return emptyGraffitiSpanArr[0];
    }

    public boolean longClickActions(VoiceSpan voiceSpan, ImageSpan imageSpan) {
        if (voiceSpan == null || getMode() == NoteMode.SHOW) {
            if (imageSpan == null) {
                return false;
            }
            Logger.d("image long click triggered ");
            NoteEditImageListener noteEditImageListener = this.mEditImageListener;
            if (noteEditImageListener != null) {
                noteEditImageListener.onImageLongClicked(imageSpan);
                this.movement.mHasPerformedLongPress = true;
                this.mIsImageEditing = true;
            }
            return true;
        }
        Logger.d("voice long click triggered ");
        NoteEditVoiceListener noteEditVoiceListener = this.mNoteEditVoiceListener;
        if (noteEditVoiceListener != null) {
            Layout layout = getLayout();
            int spanStart = getText().getSpanStart(voiceSpan);
            int[] iArr = new int[2];
            getLocationInWindow(iArr);
            int iDp2px = Utils.dp2px(getContext(), 50.0f);
            int lineTop = ((layout.getLineTop(layout.getLineForOffset(spanStart)) + iArr[1]) - iDp2px) - 5;
            Rect rect = new Rect();
            getGlobalVisibleRect(rect);
            if (lineTop < (rect.top - iDp2px) - 5) {
                lineTop = (rect.top - iDp2px) - 5;
            }
            if (lineTop <= 0) {
                lineTop = 0;
            }
            noteEditVoiceListener.onVoiceLongClicked(voiceSpan, this, ((int) layout.getPrimaryHorizontal(spanStart)) + getTotalPaddingLeft() + iArr[0], lineTop);
            this.movement.mHasPerformedLongPress = true;
        }
        return true;
    }

    public VoiceSpan[] getVoiceSpans(int i, int i2) {
        Layout layout = getLayout();
        Editable text = getText();
        if (layout == null) {
            return null;
        }
        int lineForVertical = layout.getLineForVertical(i2);
        int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, i);
        boolean zIsHaftRight = isHaftRight(i, lineForVertical);
        int i3 = 0;
        if (zIsHaftRight) {
            if (offsetForHorizontal > 0) {
                i3 = offsetForHorizontal - 1;
            } else {
                offsetForHorizontal = 1;
            }
            return (VoiceSpan[]) text.getSpans(i3, offsetForHorizontal, VoiceSpan.class);
        }
        return (VoiceSpan[]) text.getSpans(Math.max(offsetForHorizontal, 0), offsetForHorizontal > 0 ? 1 + offsetForHorizontal : 1, VoiceSpan.class);
    }

    public ImageSpan[] getImageSpans(int i, int i2) {
        Layout layout = getLayout();
        Editable text = getText();
        if (layout == null) {
            return null;
        }
        int lineForVertical = layout.getLineForVertical(i2);
        for (ImageSpan imageSpan : (ImageSpan[]) text.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), ImageSpan.class)) {
            int spanStart = text.getSpanStart(imageSpan);
            int spanEnd = text.getSpanEnd(imageSpan);
            float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
            float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
            float f = i;
            if (primaryHorizontal <= f && f <= primaryHorizontal2) {
                return new ImageSpan[]{imageSpan};
            }
        }
        return null;
    }

    private NotRecognizedSpan[] getNotRecognizedSpans(int i, int i2) {
        Layout layout = getLayout();
        Editable text = getText();
        if (layout == null) {
            return null;
        }
        int lineForVertical = layout.getLineForVertical(i2);
        for (NotRecognizedSpan notRecognizedSpan : (NotRecognizedSpan[]) text.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), NotRecognizedSpan.class)) {
            int spanStart = text.getSpanStart(notRecognizedSpan);
            int spanEnd = text.getSpanEnd(notRecognizedSpan);
            float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
            float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
            float f = i;
            if (primaryHorizontal <= f && f <= primaryHorizontal2) {
                return new NotRecognizedSpan[]{notRecognizedSpan};
            }
        }
        return null;
    }

    private boolean isHaftRight(int i, int i2) {
        return getLayout() != null && ((float) i) > getLayout().getLineRight(i2) / 2.0f;
    }

    public void setIsImageEditing(boolean z) {
        this.mIsImageEditing = z;
    }

    public boolean getIsImageEditIng() {
        return this.mIsImageEditing;
    }

    public void refresh() {
        if (getMode() != NoteMode.SHOW) {
            if (TextUtils.isEmpty(getText().toString())) {
                setHint(R.string.note_body_edit_hint);
            } else {
                setHint("");
            }
        }
    }

    private boolean inImageBound(int i, int i2, int i3) {
        if (i2 > getLayout().getLineTop(i3) && i2 < getLayout().getLineBottom(i3)) {
            float f = i;
            if (f > getLayout().getLineLeft(i3) && f < getLayout().getLineRight(i3)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        LocalDragData localDragData;
        DragBlockHelper.NoteDragShadowBuilder shadowBuilder;
        boolean z = true;
        if (dragEvent.getAction() == 1) {
            this.isDragging = true;
            this.mDragBlockHelper.setExecuteDragDrop(false);
            DragBlockHelper.setDragEnd(false);
            ContextHelperKt.hideInputMethod(getContext(), getWindowToken());
            Logger.w("onDragEvent " + dragEvent.getAction() + " " + getMode());
        } else if (dragEvent.getAction() == 5) {
            LocalDragData localDragData2 = (LocalDragData) dragEvent.getLocalState();
            if (localDragData2 != null) {
                if (getNoteID() == null) {
                    Logger.w("drag in edittext noteId is null,return");
                    return false;
                }
                localDragData2.setId(getNoteID().longValue());
                this.fromOut = !localDragData2.isSameNote();
                DragBlockHelper.NoteDragShadowBuilder shadowBuilder2 = localDragData2.getShadowBuilder();
                if (this.fromOut && shadowBuilder2 != null) {
                    shadowBuilder2.setCopy(true);
                    updateDragShadow(shadowBuilder2);
                }
            }
        } else if (dragEvent.getAction() == 6 && (localDragData = (LocalDragData) dragEvent.getLocalState()) != null && (shadowBuilder = localDragData.getShadowBuilder()) != null) {
            shadowBuilder.setCopy(false);
            updateDragShadow(shadowBuilder);
        }
        if (this.fromOut) {
            this.onDragListener.onDrag(this, dragEvent);
        }
        if (dragEvent.getAction() == 2 && (getMode() == NoteMode.EDIT || getMode() == NoteMode.ISIMGSPANDRAG)) {
            Rect rect = new Rect();
            getLocalVisibleRect(rect);
            int y = (int) dragEvent.getY();
            int height = getHeight();
            int lineHeight = getLineHeight();
            Layout layout = getLayout();
            int lineCount = layout.getLineCount();
            int lineForVertical = layout.getLineForVertical(y);
            if (lineForVertical == lineCount - 1) {
                int lineStart = layout.getLineStart(lineForVertical);
                int lineEnd = layout.getLineEnd(lineForVertical);
                Editable editableText = getEditableText();
                if (editableText != null) {
                    String strTrim = editableText.subSequence(lineStart, lineEnd).toString().trim();
                    SpanClickListener[] spanClickListenerArr = (SpanClickListener[]) editableText.getSpans(lineStart, lineEnd, SpanClickListener.class);
                    if (lineStart != lineEnd && (!Utils.isBlankLine(strTrim) || spanClickListenerArr.length != 0)) {
                        z = false;
                    }
                    if (!z) {
                        editableText.append("\n");
                    }
                }
            }
            if (y <= rect.top + lineHeight && rect.top > 0) {
                if (!FastClickUtil.isCallFast(30)) {
                    scrollBy(0, -lineHeight);
                }
            } else if (y >= rect.bottom - lineHeight && rect.bottom < height && !FastClickUtil.isCallFast(30)) {
                scrollBy(0, lineHeight);
            }
        } else if (dragEvent.getAction() == 3) {
            LocalDragData localDragData3 = (LocalDragData) dragEvent.getLocalState();
            if (localDragData3 != null) {
                this.mDragBlockHelper.setExecuteDragDrop(true);
                Logger.w("onDragEvent " + dragEvent.getAction() + " " + getMode() + "   " + localDragData3);
                return this.mDragBlockHelper.dragToContent(new Function0() { // from class: com.zui.notes.main.widget.NotesEditText$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return this.f$0.m352lambda$onDragEvent$2$comzuinotesmainwidgetNotesEditText();
                    }
                }, new Function0() { // from class: com.zui.notes.main.widget.NotesEditText$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return this.f$0.m353lambda$onDragEvent$3$comzuinotesmainwidgetNotesEditText();
                    }
                }, localDragData3, getNoteTitleText());
            }
        } else if (dragEvent.getAction() == 4) {
            this.isDragging = false;
            LocalDragData localDragData4 = (LocalDragData) dragEvent.getLocalState();
            if (localDragData4 != null) {
                if (!this.mDragBlockHelper.isExecuteDragDrop()) {
                    this.mDragBlockHelper.dragToContent(new Function0() { // from class: com.zui.notes.main.widget.NotesEditText$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return this.f$0.m354lambda$onDragEvent$4$comzuinotesmainwidgetNotesEditText();
                        }
                    }, new Function0() { // from class: com.zui.notes.main.widget.NotesEditText$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return this.f$0.m355lambda$onDragEvent$5$comzuinotesmainwidgetNotesEditText();
                        }
                    }, localDragData4, getNoteTitleText());
                }
                Logger.w("onDragEvent " + dragEvent.getAction() + " " + getMode() + "   " + localDragData4 + " " + this.mDragBlockHelper.isExecuteDragDrop());
                ImageSpan[] imageSpans = localDragData4.getImageSpans();
                if (imageSpans != null) {
                    for (ImageSpan imageSpan : imageSpans) {
                        imageSpan.setTranslucent(false);
                    }
                }
                localDragData4.recycle();
            }
            this.mDragBlockHelper.setExecuteDragDrop(false);
            this.mDragBlockHelper.resetTextColor();
            OnDropFinishListener onDropFinishListener = this.mDropFinishListener;
            if (onDropFinishListener != null) {
                onDropFinishListener.onDropFinish();
            }
            this.fromOut = false;
            DragBlockHelper.setDragEnd(true);
            setMode(NoteMode.EDIT);
            DragChangeFragmentState.changeNoteWithDrag();
        }
        return super.onDragEvent(dragEvent);
    }

    /* JADX INFO: renamed from: lambda$onDragEvent$2$com-zui-notes-main-widget-NotesEditText, reason: not valid java name */
    /* synthetic */ String m352lambda$onDragEvent$2$comzuinotesmainwidgetNotesEditText() {
        return this.mDropFinishListener.getGraffitiFolder();
    }

    /* JADX INFO: renamed from: lambda$onDragEvent$3$com-zui-notes-main-widget-NotesEditText, reason: not valid java name */
    /* synthetic */ String m353lambda$onDragEvent$3$comzuinotesmainwidgetNotesEditText() {
        return this.mDropFinishListener.getVoiceFolder();
    }

    /* JADX INFO: renamed from: lambda$onDragEvent$4$com-zui-notes-main-widget-NotesEditText, reason: not valid java name */
    /* synthetic */ String m354lambda$onDragEvent$4$comzuinotesmainwidgetNotesEditText() {
        return this.mDropFinishListener.getGraffitiFolder();
    }

    /* JADX INFO: renamed from: lambda$onDragEvent$5$com-zui-notes-main-widget-NotesEditText, reason: not valid java name */
    /* synthetic */ String m355lambda$onDragEvent$5$comzuinotesmainwidgetNotesEditText() {
        return this.mDropFinishListener.getVoiceFolder();
    }

    @Override // android.widget.TextView, android.view.View
    public ContentInfo onReceiveContent(ContentInfo contentInfo) {
        if (Build.VERSION.SDK_INT >= 31 && this.mDragBlockHelper.fromClipboardOrUri(contentInfo)) {
            Logger.d("DragBlockHelper fromClipboardOrUri");
            ClipData.Item itemAt = contentInfo.getClip().getItemAt(0);
            if (itemAt != null && itemAt.getUri() != null) {
                String type = getContext().getContentResolver().getType(itemAt.getUri());
                Logger.w("ClipData type is " + type);
                if (type != null && !type.startsWith("image/")) {
                    return null;
                }
            }
            boolean zHasMimeType = contentInfo.getClip().getDescription().hasMimeType("text/plain");
            if (!zHasMimeType && itemAt.getUri() != null && getImageCount() == 10) {
                Utils.showNewToast(getContext(), getResources().getString(R.string.too_many_pics_can_not_add));
            } else {
                this.mDropFinishListener.onReceiveContent(itemAt, zHasMimeType);
            }
            return null;
        }
        Logger.d("DragBlockHelper other");
        if (this.mDragBlockHelper.onReceiveContent(new Function0() { // from class: com.zui.notes.main.widget.NotesEditText$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.m356lambda$onReceiveContent$6$comzuinotesmainwidgetNotesEditText();
            }
        }, new Function0() { // from class: com.zui.notes.main.widget.NotesEditText$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f$0.m357lambda$onReceiveContent$7$comzuinotesmainwidgetNotesEditText();
            }
        }, contentInfo)) {
            return null;
        }
        return super.onReceiveContent(contentInfo);
    }

    /* JADX INFO: renamed from: lambda$onReceiveContent$6$com-zui-notes-main-widget-NotesEditText, reason: not valid java name */
    /* synthetic */ String m356lambda$onReceiveContent$6$comzuinotesmainwidgetNotesEditText() {
        return this.mDropFinishListener.getGraffitiFolder();
    }

    /* JADX INFO: renamed from: lambda$onReceiveContent$7$com-zui-notes-main-widget-NotesEditText, reason: not valid java name */
    /* synthetic */ String m357lambda$onReceiveContent$7$comzuinotesmainwidgetNotesEditText() {
        return this.mDropFinishListener.getVoiceFolder();
    }

    public Editable clone(Editable editable) {
        return new SpannableStringBuilder(editable);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean performLongClick() {
        try {
            if (this.enableLongClick) {
                return false;
            }
            this.isLongClickDrag = true;
            return this.mDragBlockHelper.performLongClick(new Callable() { // from class: com.zui.notes.main.widget.NotesEditText$$ExternalSyntheticLambda3
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(this.f$0.superPerformLongClick());
                }
            }, this.longPressStart, this.longPressEnd);
        } catch (Exception unused) {
            return superPerformLongClick();
        }
    }

    public void setEnableLongClick(boolean z) {
        this.enableLongClick = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean superPerformLongClick() {
        return super.performLongClick();
    }

    public boolean isInExtractedMode() {
        return DragBlockHelper.isInExtractedMode();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnGlobalLayoutListener(this.listener);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.listener);
    }

    public void onVoiceClicked(VoiceSpan voiceSpan) {
        NoteEditVoiceListener noteEditVoiceListener = this.mNoteEditVoiceListener;
        if (noteEditVoiceListener != null) {
            noteEditVoiceListener.onVoiceClicked(voiceSpan, this);
        }
    }

    public void onImageClicked(ImageSpan imageSpan) {
        Logger.d("onImageClicked and open imageActivity");
        NoteEditImageListener noteEditImageListener = this.mEditImageListener;
        if (noteEditImageListener != null) {
            noteEditImageListener.onImageClicked(imageSpan);
        }
    }

    public void onFingerTouchCustomView(SdkCustomView sdkCustomView, MotionEvent motionEvent) {
        if (sdkCustomView == null) {
            Logger.d("sdkCustomView is null return.");
            return;
        }
        float y = motionEvent.getY();
        int toolType = motionEvent.getToolType(0);
        Logger.d("y = " + y + " ,toolType = " + toolType + " ,mode = " + getMode());
        if (1 == toolType && NoteMode.EDIT == getMode()) {
            DoodleInputView doodleInputView = sdkCustomView.getDoodleInputView();
            if (NoteGraffitiHelper.getInstance().isNullOrClose(doodleInputView)) {
                return;
            }
            float fIntValue = ((Integer) doodleInputView.getBoxBorder().second).intValue();
            Logger.d("customBottom = " + fIntValue);
            if (y > fIntValue) {
                onInsertEditTextView(sdkCustomView);
            }
        }
    }

    public void onInsertEditTextView(SdkCustomView sdkCustomView) {
        if (this.mNoteTitleText.hasFocus()) {
            Logger.d("NoteTitleText hasFocus return!");
            return;
        }
        if (sdkCustomView == null || sdkCustomView.getEmptyGraffitiSpan() == null) {
            return;
        }
        Editable editableText = getEditableText();
        if (editableText == null) {
            setSelection(0);
            postShowInputMethod();
            Logger.w("editable is null return setSelection: 0");
            return;
        }
        Layout layout = getLayout();
        if (layout == null) {
            setSelection(editableText.length());
            postShowInputMethod();
            Logger.w("layout is null return setSelection: " + editableText.length());
            return;
        }
        int spanEnd = editableText.getSpanEnd(sdkCustomView.getEmptyGraffitiSpan());
        if (spanEnd < 0) {
            setSelection(editableText.length());
            postShowInputMethod();
            Logger.w("currentSpanIndex = -1 return setSelection: " + editableText.length());
            return;
        }
        int i = spanEnd + 1;
        int lineForOffset = layout.getLineForOffset(i);
        int lineStart = layout.getLineStart(lineForOffset);
        int lineEnd = layout.getLineEnd(lineForOffset);
        Logger.d("currentSpanIndex = " + spanEnd + " ,isExistSpan = " + isExistSpan(i) + " ,line = " + lineForOffset + " ,lineEnd = " + lineEnd + " ,lineStart = " + lineStart);
        if (!hasFocus()) {
            requestFocus();
        }
        if (isExistSpan(i)) {
            this.ignoreTextChanged = true;
            getText().insert(spanEnd, "\n");
            setSelection(i);
        } else if (lineStart == lineEnd) {
            setSelection(i);
        } else {
            int i2 = 0;
            int i3 = lineStart;
            while (i3 <= length() && !isExistSpan(i3)) {
                int i4 = i3;
                i3++;
                i2 = i4;
            }
            Logger.d("select = " + i2);
            setSelection(i2);
        }
        postShowInputMethod();
    }

    private void postShowInputMethod() {
        post(new Runnable() { // from class: com.zui.notes.main.widget.NotesEditText$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m358lambda$postShowInputMethod$8$comzuinotesmainwidgetNotesEditText();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$postShowInputMethod$8$com-zui-notes-main-widget-NotesEditText, reason: not valid java name */
    /* synthetic */ void m358lambda$postShowInputMethod$8$comzuinotesmainwidgetNotesEditText() {
        ContextHelperKt.showInputMethod(getContext(), this);
    }

    private boolean isExistSpan(int i) {
        Editable editableText = getEditableText();
        if (editableText == null) {
            return false;
        }
        return ((TodoSpan[]) editableText.getSpans(i, i, TodoSpan.class)).length > 0 || ((ClickReplacementSpan[]) editableText.getSpans(i, i, ClickReplacementSpan.class)).length > 0;
    }

    public void onCheckChanged(TodoSpan todoSpan) {
        NoteEditImageListener noteEditImageListener = this.mEditImageListener;
        if (noteEditImageListener != null) {
            noteEditImageListener.onCheckChanged(todoSpan);
        }
    }

    public NoteTitleText getNoteTitleText() {
        return this.mNoteTitleText;
    }

    public void setNoteTitleText(NoteTitleText noteTitleText) {
        this.mNoteTitleText = noteTitleText;
    }

    public String getNoteInfoUUID() {
        TextChangeListener textChangeListener = this.mTextChangeListener;
        return textChangeListener == null ? "" : textChangeListener.getNoteInfoUUID();
    }

    public Long getNoteID() {
        TextChangeListener textChangeListener = this.mTextChangeListener;
        if (textChangeListener == null) {
            return null;
        }
        return textChangeListener.getNoteID();
    }

    private class BackspaceInputConnection extends InputConnectionWrapper {
        public BackspaceInputConnection(InputConnection inputConnection, boolean z) {
            super(inputConnection, z);
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean commitText(CharSequence charSequence, int i) {
            int selectionStart = NotesEditText.this.getSelectionStart();
            int selectionEnd = NotesEditText.this.getSelectionEnd();
            if (Math.abs(selectionStart - selectionEnd) == 1 && NotesEditText.this.checkVoiceSpanInLine(selectionStart) && NotesEditText.this.checkVoiceSpanInLine(selectionEnd)) {
                Logger.d("Select voice span!!");
                return false;
            }
            return super.commitText(charSequence, i);
        }

        @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
        public boolean deleteSurroundingText(int i, int i2) {
            NotesEditText.this.sectionGraffitiSpans(true);
            NotesEditText notesEditText = NotesEditText.this;
            if (notesEditText.deleteVoiceSpanAround(notesEditText.getSelectionStart())) {
                return true;
            }
            NotesEditText notesEditText2 = NotesEditText.this;
            if (notesEditText2.deleteImageSpanAround(notesEditText2.getSelectionStart())) {
                return true;
            }
            NotesEditText notesEditText3 = NotesEditText.this;
            if (notesEditText3.deleteNotRecognizedSpanAround(notesEditText3.getSelectionStart())) {
                return true;
            }
            if (!NotesEditText.this.deleteKeyAction(new Selection(NotesEditText.this)) || FloatingViewUtils.getInstance().getWritingIsChecked()) {
                return super.deleteSurroundingText(i, i2);
            }
            return true;
        }
    }

    public boolean isLongPressAndMove(float f, float f2, float f3, float f4, long j, long j2, long j3) {
        return (Math.abs(f3 - f) > 20.0f || Math.abs(f4 - f2) > 20.0f) && j2 - j >= j3;
    }

    public void setPicLongClickPop(PicLongClickPop picLongClickPop) {
        this.mPicLongClickPop = picLongClickPop;
    }

    public void setSelection() {
        android.text.Selection.setSelection(getText(), new Selection(this).end());
    }

    private TodoSpan getTodoSpan(int i, int i2) {
        getTotalPaddingLeft();
        getScrollX();
        int totalPaddingTop = (i2 - getTotalPaddingTop()) + getScrollY();
        Layout layout = getLayout();
        int lineForVertical = layout.getLineForVertical(totalPaddingTop);
        ClickImageSpan[] clickImageSpanArr = (ClickImageSpan[]) getText().getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), ClickImageSpan.class);
        for (ClickImageSpan clickImageSpan : clickImageSpanArr) {
            if (clickImageSpan instanceof TodoSpan) {
                return (TodoSpan) clickImageSpan;
            }
        }
        return null;
    }

    public void changeMinHeight(int i) {
        setMinHeight(getMinHeight() - i);
    }

    public void resetToAdaptedMinHeight() {
        if (getMinHeight() == getHeight()) {
            return;
        }
        setMinHeight(getHeight() + (getImeHeight() / 3) + getLineHeight());
    }

    public void clearFocusWhenOutVisible() {
        if (hasFocus()) {
            Layout layout = getLayout();
            int selectionStart = getSelectionStart();
            if (layout == null || selectionStart < 0) {
                return;
            }
            int lineTop = layout.getLineTop(layout.getLineForOffset(selectionStart) + 1);
            Rect rect = new Rect();
            getLocalVisibleRect(rect);
            Logger.i("lineTop: " + lineTop + "; visibleTop: " + rect.top + "; visibleBottom: " + rect.bottom);
            if (lineTop < rect.top || lineTop > rect.bottom) {
                Logger.i("clear focus!");
                clearFocus();
            }
        }
    }

    public void resetToOriginalMinHeight() {
        setMinHeight(ResUtils.getDimensionPixelSize(R.dimen.dp_400));
    }

    public void setNotesEditTextContentLineChangedListener(NotesEditTextContentLineChangedListener notesEditTextContentLineChangedListener) {
        this.mContentChangedListener = notesEditTextContentLineChangedListener;
    }

    public void setNotesEditTextGraffitiSpanListener(NotesEditTextGraffitiSpanListener notesEditTextGraffitiSpanListener) {
        this.mGraffitiSpanListener = notesEditTextGraffitiSpanListener;
    }

    @Override // android.widget.TextView
    public void setMinHeight(int i) {
        if (i == getMinHeight()) {
            return;
        }
        super.setMinHeight(i);
    }

    public int getImeHeight() {
        return this.imeHeight;
    }

    public void setImeHeight(int i) {
        if (i == this.imeHeight) {
            return;
        }
        this.imeHeight = i;
    }

    private Context getThemeContext() {
        return FloatingViewUtils.getInstance().isScreenOffEditActivity() ? getContext() : MainApplication.getInstance().getApplicationContext();
    }
}
