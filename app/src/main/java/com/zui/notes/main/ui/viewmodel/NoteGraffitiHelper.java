package com.zui.notes.main.ui.viewmodel;

import android.graphics.Rect;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.Switch;
import com.lenovo.api.stylusdraw.DoodleInputView;
import com.zui.notes.data.entity.Note;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.edit.NoteMode;
import com.zui.notes.main.sdk.EngineImplProxy;
import com.zui.notes.main.ui.edit.ImageEditHelper;
import com.zui.notes.main.ui.edit.spans.EmptyGraffitiSpan;
import com.zui.notes.main.ui.edit.spans.ImageSpan;
import com.zui.notes.main.ui.edit.spans.TodoSpan;
import com.zui.notes.main.utils.ApplicationContext;
import com.zui.notes.main.utils.BluetoothUtils;
import com.zui.notes.main.utils.CoroutinesHelper;
import com.zui.notes.main.utils.FloatingViewUtils;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.main.utils.dragdrop.DragBlockHelper;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.main.widget.rich.RichScrollView;
import com.zui.notes.main.widget.tuya.SdkCustomView;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ResUtils;
import com.zui.notes.utils.ScreenUtils;
import com.zui.notes.utils.SystemProps;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class NoteGraffitiHelper {
    private static final int DEFAULT_VISIBLE_VIEW_HEIGHT = 1600;
    public static final int INVALID_HEIGHT = 0;
    private static final int MAX_VIEW_CACHES = 3;
    private static volatile NoteGraffitiHelper sEditInstance;
    private static volatile NoteGraffitiHelper sMainInstance;
    private Layout cachedEditTextLayoutBeforeOnConfiguration;
    private NotesEditText mEditText;
    private EngineImplProxy mEngine;
    private NoteGraffitiViewChangedListener mGraffitiViewChangedListener;
    private Note mNote;
    private RichScrollView mScrollView;
    private Switch mSwitchWidget;
    public final int divisionHeight = ResUtils.getDimensionPixelSize(R.dimen.dp_19);
    private List<String> mOpenFailPartList = new ArrayList();
    private SdkCustomView mCurGraffitiView = null;
    private Map<SdkCustomView, GraffitiViewUtil> mGraffitiViewUtilMap = null;
    private final int[] mScrollViewLocation = new int[2];
    private final NotesEditText.NotesEditTextContentLineChangedListener mContentChangedListener = new NotesEditText.NotesEditTextContentLineChangedListener() { // from class: com.zui.notes.main.ui.viewmodel.NoteGraffitiHelper$$ExternalSyntheticLambda0
        @Override // com.zui.notes.main.widget.NotesEditText.NotesEditTextContentLineChangedListener
        public final void onContentLineChanged(int i, int i2) {
            this.f$0.m313lambda$new$0$comzuinotesmainuiviewmodelNoteGraffitiHelper(i, i2);
        }
    };
    private final NotesEditText.NotesEditTextGraffitiSpanListener mGraffitiSpanListener = new NotesEditText.NotesEditTextGraffitiSpanListener() { // from class: com.zui.notes.main.ui.viewmodel.NoteGraffitiHelper.1
        private boolean isDeleteGraffitiSpan = false;
        private EmptyGraffitiSpan[] selectionSpans;

        @Override // com.zui.notes.main.widget.NotesEditText.NotesEditTextGraffitiSpanListener
        public void onSectionGraffitiSpans(EmptyGraffitiSpan[] emptyGraffitiSpanArr) {
            this.isDeleteGraffitiSpan = emptyGraffitiSpanArr != null && emptyGraffitiSpanArr.length > 0;
            this.selectionSpans = emptyGraffitiSpanArr;
            if (emptyGraffitiSpanArr != null) {
                Logger.d("onSectionGraffitiSpans size = " + this.selectionSpans.length);
            }
        }

        @Override // com.zui.notes.main.widget.NotesEditText.NotesEditTextGraffitiSpanListener
        public void onDeleteGraffitiView(int i) {
            if (this.isDeleteGraffitiSpan) {
                NoteGraffitiHelper.this.deleteEmptyGraffitiView(i, this.selectionSpans);
            }
        }
    };

    public interface NoteGraffitiViewChangedListener {
        void onBindGraffitiView(SdkCustomView sdkCustomView);
    }

    private NoteGraffitiHelper() {
    }

    public static NoteGraffitiHelper getInstance() {
        if (FloatingViewUtils.isEditActivity) {
            return getEditInstance();
        }
        return getMainInstance();
    }

    public static NoteGraffitiHelper getMainInstance() {
        if (sMainInstance == null) {
            synchronized (NoteGraffitiHelper.class) {
                if (sMainInstance == null) {
                    sMainInstance = new NoteGraffitiHelper();
                }
            }
        }
        return sMainInstance;
    }

    public static NoteGraffitiHelper getEditInstance() {
        if (sEditInstance == null) {
            synchronized (NoteGraffitiHelper.class) {
                if (sEditInstance == null) {
                    sEditInstance = new NoteGraffitiHelper();
                }
            }
        }
        return sEditInstance;
    }

    public void setCachedEditTextLayout(Layout layout) {
        Logger.d("setCachedEditTextLayout " + (layout == null));
        this.cachedEditTextLayoutBeforeOnConfiguration = layout;
    }

    public int getLocationY() {
        RichScrollView richScrollView = this.mScrollView;
        if (richScrollView != null) {
            int[] iArr = this.mScrollViewLocation;
            if (iArr[1] <= 0) {
                richScrollView.getLocationInWindow(iArr);
            }
        }
        return this.mScrollViewLocation[1];
    }

    /* JADX INFO: renamed from: lambda$new$0$com-zui-notes-main-ui-viewmodel-NoteGraffitiHelper, reason: not valid java name */
    /* synthetic */ void m313lambda$new$0$comzuinotesmainuiviewmodelNoteGraffitiHelper(int i, int i2) {
        Logger.d("contentChangedListener newLine = " + i + " , oldLine = " + i2);
        if (!DragBlockHelper.isDragEnd() || FloatingViewUtils.getInstance().isWritingChecked() || this.mEditText.getMode() == NoteMode.EDIT) {
            refreshOpenedGraffitiViewLocation();
        }
    }

    public void setSwitchWidget(Switch r1) {
        this.mSwitchWidget = r1;
    }

    public void updateInfo(RichScrollView richScrollView, NotesEditText notesEditText, EngineImplProxy engineImplProxy, Map<SdkCustomView, GraffitiViewUtil> map) {
        Logger.w("updateInfo---");
        if (this.mScrollView != richScrollView) {
            this.mScrollView = richScrollView;
            if (richScrollView != null) {
                Logger.i("update RichScrollView: new -> " + richScrollView.hashCode());
            }
        }
        if (this.mEditText != notesEditText) {
            this.mEditText = notesEditText;
            if (notesEditText != null) {
                Logger.i("update NotesEditText: new -> " + notesEditText.hashCode());
                this.mEditText.setNotesEditTextContentLineChangedListener(this.mContentChangedListener);
                this.mEditText.setNotesEditTextGraffitiSpanListener(this.mGraffitiSpanListener);
            }
        }
        if (this.mEngine != engineImplProxy) {
            this.mEngine = engineImplProxy;
            if (engineImplProxy != null) {
                Logger.i("update EngineImplProxy: new -> " + engineImplProxy.hashCode());
            }
        }
        if (this.mGraffitiViewUtilMap != map) {
            this.mGraffitiViewUtilMap = map;
            if (map != null) {
                Logger.i("update graffitiViewUtilMap: new -> " + map.hashCode() + " , size = " + map.size());
            }
        }
    }

    public void updateNoteInfo(Note note) {
        Logger.w("updateNoteInfo--");
        this.mNote = note;
        if (note != null) {
            Logger.i("update Note: id = " + this.mNote.getId() + " , imageFolder = " + this.mNote.getImgFolder());
        }
    }

    public void releaseInfo() {
        Logger.w("releaseInfo--");
        this.mCurGraffitiView = null;
    }

    public void fingerTouch(MotionEvent motionEvent, float f) {
        Logger.d("fingerTouch: event = " + motionEvent.getAction() + " -- " + motionEvent.getY() + " ,downY = " + f);
        if (motionEvent.getAction() == 1 && motionEvent.getY() == f) {
            this.mEditText.onFingerTouchCustomView(this.mCurGraffitiView, motionEvent);
        }
    }

    public void bindGraffitiView(SdkCustomView sdkCustomView) {
        sdkCustomView.setAutoIncrease(getGraffitiLocationType(sdkCustomView.getEmptyGraffitiSpan()) == -2);
        SdkCustomView sdkCustomView2 = this.mCurGraffitiView;
        if (sdkCustomView2 != sdkCustomView) {
            if (sdkCustomView2 != null) {
                Logger.d("bindGraffitiView old hasCode = " + this.mCurGraffitiView.hashCode());
                this.mCurGraffitiView.setIsCurSdkCustomView(false);
                if (getMode() == NoteMode.PEN) {
                    this.mCurGraffitiView.edgeLineDisplay(false, false);
                }
            }
            this.mCurGraffitiView = sdkCustomView;
            Logger.d("bindGraffitiView new hasCode = " + this.mCurGraffitiView.hashCode());
            if (this.mEditText.getMode() == NoteMode.PEN) {
                this.mCurGraffitiView.setIsCurSdkCustomView(true);
                SdkCustomView sdkCustomView3 = this.mCurGraffitiView;
                sdkCustomView3.updateEdgeLineState(getGraffitiLocationType(sdkCustomView3.getEmptyGraffitiSpan()));
            }
        } else if (this.mEditText.getMode() == NoteMode.PEN && !this.mCurGraffitiView.isTopDisplay() && !this.mCurGraffitiView.isIsBottomDisplay()) {
            SdkCustomView sdkCustomView4 = this.mCurGraffitiView;
            sdkCustomView4.updateEdgeLineState(getGraffitiLocationType(sdkCustomView4.getEmptyGraffitiSpan()));
        }
        int screenHeight = ScreenUtils.getScreenHeight(this.mEditText.getContext());
        if (this.mCurGraffitiView != null && this.mEditText.getMinHeight() < screenHeight) {
            this.mEditText.changeMinHeight(-screenHeight);
        }
        NoteGraffitiViewChangedListener noteGraffitiViewChangedListener = this.mGraffitiViewChangedListener;
        if (noteGraffitiViewChangedListener != null) {
            noteGraffitiViewChangedListener.onBindGraffitiView(this.mCurGraffitiView);
        }
    }

    public void setMode(NoteMode noteMode) {
        this.mEditText.setMode(noteMode);
    }

    public NoteMode getMode() {
        return this.mEditText.getMode();
    }

    public EngineImplProxy getEngine() {
        return this.mEngine;
    }

    public SdkCustomView onAddNewGraffitiView(MotionEvent motionEvent) {
        EngineImplProxy engineImplProxy;
        Switch r1;
        if (Utils.getStringFromSharedPreferences(Constants.FIRSTCREATEDOODLE, "0").equals("0") && (r1 = this.mSwitchWidget) != null) {
            r1.setChecked(!BluetoothUtils.getInstance(r1.getContext()).isPenConnect());
            Switch r2 = this.mSwitchWidget;
            r2.setEnabled(BluetoothUtils.getInstance(r2.getContext()).isPenConnect());
        }
        Utils.save2SharedPreferences(Constants.FIRSTCREATEDOODLE, "1");
        NotesEditText notesEditText = this.mEditText;
        if (notesEditText == null) {
            Logger.w("onAddNewGraffitiView edit text is null.");
            return null;
        }
        Editable editableText = notesEditText.getEditableText();
        if (editableText == null) {
            Logger.w("onAddNewGraffitiView edit text editable is null.");
            return null;
        }
        Layout layout = this.mEditText.getLayout();
        if (layout == null) {
            Logger.w("onAddNewGraffitiView edit text layout is null.");
            return null;
        }
        if (motionEvent.getY() <= layout.getHeight() + this.mEditText.getTotalPaddingTop()) {
            Logger.w("onAddNewGraffitiView: touch in content return");
            EmptyGraffitiSpan emptyGraffitiSpanCheckGraffitiSpan = this.mEditText.checkGraffitiSpan((int) motionEvent.getY());
            if (emptyGraffitiSpanCheckGraffitiSpan == null) {
                return null;
            }
            openUpAndDownGraffitiViewByCurrent(emptyGraffitiSpanCheckGraffitiSpan);
            return this.mEngine.getOpenedViewById(emptyGraffitiSpanCheckGraffitiSpan.getPartId());
        }
        this.mEditText.clearFocus();
        this.mEditText.setFocusable(false);
        int measuredHeight = this.mScrollView.getMeasuredHeight();
        int screenHeight = ScreenUtils.getScreenHeight(ApplicationContext.context) - this.mScrollView.getTop();
        if (measuredHeight < screenHeight) {
            measuredHeight = screenHeight;
        }
        EmptyGraffitiSpan emptyGraffitiSpan = new EmptyGraffitiSpan(this.mNote.getImgFolder(), measuredHeight);
        SpannableStringBuilder spannableStringBuilderCreateGraffitiSpannableStringBuilder = createGraffitiSpannableStringBuilder(emptyGraffitiSpan);
        int lineForOffset = layout.getLineForOffset(this.mEditText.getSelectionStart());
        if (((TodoSpan[]) editableText.getSpans(layout.getLineStart(lineForOffset), layout.getLineEnd(lineForOffset), TodoSpan.class)).length > 0) {
            this.mEditText.ignoreTextChanged = true;
            this.mEditText.append(Constants.NLINE_CHAR);
        }
        this.mEditText.append(spannableStringBuilderCreateGraffitiSpannableStringBuilder);
        this.mEditText.append(Constants.NLINE_CHAR);
        int spanStart = editableText.getSpanStart(emptyGraffitiSpan);
        int spanEnd = editableText.getSpanEnd(emptyGraffitiSpan);
        this.mEditText.resetRefreshSpan(spanStart, spanEnd);
        int lineTop = layout.getLineTop(layout.getLineForOffset(spanStart));
        SdkCustomView sdkCustomViewOpenNewCreatePart = openNewCreatePart(emptyGraffitiSpan, lineTop, measuredHeight, -2, spanStart, spanEnd);
        if (sdkCustomViewOpenNewCreatePart != null) {
            Logger.d("onAddNewGraffitiView: spanTop = " + lineTop + " , spanHeight = " + measuredHeight + ", new hasCode = " + sdkCustomViewOpenNewCreatePart.hashCode());
            if (SystemProps.isPCMode() && this.mEditText.getMode() == NoteMode.PEN && (engineImplProxy = this.mEngine) != null) {
                engineImplProxy.setContentChanged(true);
                this.mEngine.saveFile(sdkCustomViewOpenNewCreatePart);
            }
        }
        return sdkCustomViewOpenNewCreatePart;
    }

    public void onInsertNewGraffitiView() {
        EmptyGraffitiSpan[] emptyGraffitiSpanArr;
        EmptyGraffitiSpan[] emptyGraffitiSpanArr2;
        boolean z;
        boolean z2;
        boolean z3;
        EmptyGraffitiSpan[] emptyGraffitiSpanArr3;
        Switch r1;
        if (Utils.getStringFromSharedPreferences(Constants.FIRSTCREATEDOODLE, "0").equals("0") && (r1 = this.mSwitchWidget) != null) {
            r1.setChecked(!BluetoothUtils.getInstance(r1.getContext()).isPenConnect());
            Switch r2 = this.mSwitchWidget;
            r2.setEnabled(BluetoothUtils.getInstance(r2.getContext()).isPenConnect());
        }
        Utils.save2SharedPreferences(Constants.FIRSTCREATEDOODLE, "1");
        int selectionStart = this.mEditText.getSelectionStart();
        if (selectionStart == -1) {
            Logger.w("index is -1, there is no selection or cursor.");
            return;
        }
        NotesEditText notesEditText = this.mEditText;
        if (notesEditText == null) {
            Logger.d("mEditText is null");
            return;
        }
        if (selectionStart < notesEditText.length()) {
            this.mEditText.getText().insert(selectionStart, Constants.NLINE_CHAR);
        }
        Layout layout = this.mEditText.getLayout();
        if (layout == null) {
            Logger.e("layout is null!");
            return;
        }
        int lineCount = layout.getLineCount();
        int lineForOffset = layout.getLineForOffset(selectionStart);
        int lineEnd = layout.getLineEnd(lineForOffset);
        int lineStart = layout.getLineStart(lineForOffset);
        Editable editableText = this.mEditText.getEditableText();
        TodoSpan[] todoSpanArr = editableText != null ? (TodoSpan[]) editableText.getSpans(lineStart, lineEnd, TodoSpan.class) : null;
        if (todoSpanArr != null && todoSpanArr.length > 0) {
            TodoSpan todoSpan = todoSpanArr[0];
            int spanStart = this.mEditText.getEditableText().getSpanStart(todoSpan);
            int spanEnd = this.mEditText.getEditableText().getSpanEnd(todoSpan);
            Logger.i("onInsertNewGraffitiView: spanStart = " + spanStart + " , spanEnd = " + spanEnd);
            if (spanEnd == 0) {
                spanEnd++;
            }
            int i = spanEnd - 1;
            boolean zIsNextLineChar = Utils.isNextLineChar(this.mEditText.getEditableText().subSequence(i, spanEnd).toString());
            if (!zIsNextLineChar) {
                i = spanEnd;
            }
            Logger.i("onInsertNewGraffitiView: isNextLineChar = " + zIsNextLineChar + " newIndex = " + i);
            this.mEditText.ignoreTextChanged = true;
            this.mEditText.getEditableText().insert(i, Constants.NLINE_CHAR);
            todoSpan.resetSpanRange(this.mEditText.getEditableText(), spanStart, spanEnd);
            selectionStart = i + 1;
            lineCount = layout.getLineCount();
            lineForOffset = layout.getLineForOffset(selectionStart);
            lineEnd = layout.getLineEnd(lineForOffset);
        }
        ImageSpan[] imageSpanArr = editableText != null ? (ImageSpan[]) editableText.getSpans(lineStart, lineEnd, ImageSpan.class) : null;
        if (imageSpanArr != null && imageSpanArr.length > 0) {
            ImageSpan imageSpan = imageSpanArr[0];
            int spanStart2 = this.mEditText.getEditableText().getSpanStart(imageSpan);
            int spanEnd2 = this.mEditText.getEditableText().getSpanEnd(imageSpan);
            Logger.i("Found imageSpan, onInsertNewGraffitiView: spanStart = " + spanStart2 + " , spanEnd = " + spanEnd2);
            if (spanEnd2 == 0) {
                spanEnd2++;
            }
            int i2 = spanEnd2 - 1;
            boolean zIsNextLineChar2 = Utils.isNextLineChar(this.mEditText.getEditableText().subSequence(i2, spanEnd2).toString());
            if (!zIsNextLineChar2) {
                i2 = spanEnd2;
            }
            Logger.i("Found imageSpan, onInsertNewGraffitiView: isNextLineChar = " + zIsNextLineChar2 + " newIndex = " + i2);
            this.mEditText.ignoreTextChanged = true;
            this.mEditText.getEditableText().insert(i2, Constants.NLINE_CHAR);
            imageSpan.resetSpanRange(this.mEditText.getEditableText(), spanStart2, spanEnd2);
            selectionStart = i2 + 1;
            lineCount = layout.getLineCount();
            lineForOffset = layout.getLineForOffset(selectionStart);
            lineEnd = layout.getLineEnd(lineForOffset);
        }
        boolean z4 = lineForOffset == lineCount + (-1) && selectionStart == lineEnd;
        Logger.i("onInsertNewGraffitiView: index = " + selectionStart + " line = " + lineForOffset + " lineCount = " + lineCount + " lineEnd = " + lineEnd + " , isInsertEnd = " + z4);
        int lineHeight = this.mEditText.getLineHeight() * 10;
        if (z4) {
            lineHeight = ScreenUtils.getScreenHeight(ApplicationContext.context) - getLocationY();
        }
        if (lineHeight < ImageEditHelper.getGraffitiMinHeight()) {
            lineHeight = ImageEditHelper.getGraffitiMinHeight();
        }
        int i3 = lineHeight;
        EmptyGraffitiSpan emptyGraffitiSpan = new EmptyGraffitiSpan(this.mNote.getImgFolder(), i3);
        SpannableStringBuilder spannableStringBuilderCreateGraffitiSpannableStringBuilder = createGraffitiSpannableStringBuilder(emptyGraffitiSpan);
        int i4 = selectionStart + 1;
        int lineForOffset2 = layout.getLineForOffset(i4);
        int lineStart2 = layout.getLineStart(lineForOffset2);
        int lineEnd2 = layout.getLineEnd(lineForOffset2);
        int lineForOffset3 = layout.getLineForOffset(selectionStart - 1);
        int lineStart3 = layout.getLineStart(lineForOffset3);
        int lineEnd3 = layout.getLineEnd(lineForOffset3);
        if (editableText != null) {
            emptyGraffitiSpanArr3 = (EmptyGraffitiSpan[]) editableText.getSpans(lineStart2, lineEnd2, EmptyGraffitiSpan.class);
            emptyGraffitiSpanArr = (EmptyGraffitiSpan[]) editableText.getSpans(lineStart3, lineEnd3, EmptyGraffitiSpan.class);
        } else {
            emptyGraffitiSpanArr = null;
            emptyGraffitiSpanArr2 = null;
        }
        if (emptyGraffitiSpanArr2 == null || emptyGraffitiSpanArr2.length <= 0) {
            emptyGraffitiSpanArr2 = emptyGraffitiSpanArr3;
            emptyGraffitiSpanArr2 = emptyGraffitiSpanArr3;
            z = false;
        } else {
            z = true;
        }
        if (emptyGraffitiSpanArr == null || emptyGraffitiSpanArr.length <= 0) {
            emptyGraffitiSpanArr2 = emptyGraffitiSpanArr3;
            emptyGraffitiSpanArr2 = emptyGraffitiSpanArr3;
            z2 = false;
        } else {
            z2 = true;
        }
        if (lineStart2 == lineStart3 && lineEnd2 == lineEnd3) {
            z3 = true;
        } else {
            emptyGraffitiSpanArr2 = emptyGraffitiSpanArr3;
            z3 = false;
        }
        if (z3 || z || z2 || z4) {
            this.mEditText.getText().append((CharSequence) Constants.NLINE_CHAR).append((CharSequence) spannableStringBuilderCreateGraffitiSpannableStringBuilder).append((CharSequence) Constants.NLINE_CHAR);
        } else {
            int lineForOffset4 = layout.getLineForOffset(selectionStart);
            int selectionEnd = this.mEditText.getSelectionEnd();
            Logger.i("tws currentLineIndex = " + lineForOffset4 + " lastLine = " + lineForOffset3 + " nextLine " + lineForOffset2 + " cursorPosition = " + selectionEnd);
            if (lineForOffset4 == lineForOffset3 && lineForOffset4 != lineForOffset2 && !TextUtils.equals(String.valueOf(this.mEditText.getText().charAt(selectionEnd)), "￼")) {
                this.mEditText.getText().insert(selectionStart, Constants.NLINE_CHAR);
                this.mEditText.getText().insert(i4, spannableStringBuilderCreateGraffitiSpannableStringBuilder);
            } else if (lineForOffset4 != lineForOffset3 && lineForOffset4 == lineForOffset2 && !TextUtils.equals(String.valueOf(this.mEditText.getText().charAt(selectionEnd)), "￼")) {
                this.mEditText.getText().insert(selectionStart, spannableStringBuilderCreateGraffitiSpannableStringBuilder);
                this.mEditText.getText().insert(i4, Constants.NLINE_CHAR);
            } else {
                this.mEditText.getText().insert(selectionStart, spannableStringBuilderCreateGraffitiSpannableStringBuilder);
            }
        }
        int spanStart3 = this.mEditText.getEditableText().getSpanStart(emptyGraffitiSpan);
        int spanEnd3 = this.mEditText.getEditableText().getSpanEnd(emptyGraffitiSpan);
        this.mEditText.resetRefreshSpan(spanStart3, spanEnd3);
        int lineTop = layout.getLineTop(layout.getLineForOffset(spanStart3));
        SdkCustomView sdkCustomViewOpenNewCreatePart = openNewCreatePart(emptyGraffitiSpan, lineTop, i3, getGraffitiLocationType(emptyGraffitiSpan), spanStart3, spanEnd3);
        Logger.i("onInsertNewGraffitiView: spanTop = " + lineTop + " , spanHeight = " + i3);
        if (sdkCustomViewOpenNewCreatePart != null) {
            bindGraffitiView(sdkCustomViewOpenNewCreatePart);
        }
        this.mEditText.setCanChangeMode(true);
        this.mEditText.setMode(NoteMode.PEN);
    }

    public void openLocalVisibleGraffitiSpan() {
        HashMap map = new HashMap();
        NotesEditText notesEditText = this.mEditText;
        if (notesEditText == null) {
            Logger.d("mEditText is null");
            return;
        }
        Layout layout = notesEditText.getLayout();
        if (layout == null) {
            Logger.w("layout is null");
            return;
        }
        Rect rect = new Rect();
        this.mScrollView.getLocalVisibleRect(rect);
        int lineForVertical = layout.getLineForVertical(rect.top);
        int lineForVertical2 = layout.getLineForVertical(rect.bottom);
        int lineStart = layout.getLineStart(lineForVertical);
        int lineEnd = layout.getLineEnd(lineForVertical2);
        Editable text = this.mEditText.getText();
        if (text == null) {
            Logger.w("openLocalVisibleGraffitiSpan current editable is null.");
            return;
        }
        for (EmptyGraffitiSpan emptyGraffitiSpan : (EmptyGraffitiSpan[]) text.getSpans(lineStart, lineEnd, EmptyGraffitiSpan.class)) {
            if (!emptyGraffitiSpan.isShowPreview()) {
                map.put(emptyGraffitiSpan.getPartId(), emptyGraffitiSpan);
            }
        }
        if (map.isEmpty()) {
            EmptyGraffitiSpan[] emptyGraffitiSpanArr = (EmptyGraffitiSpan[]) text.getSpans(0, text.length(), EmptyGraffitiSpan.class);
            for (EmptyGraffitiSpan emptyGraffitiSpan2 : emptyGraffitiSpanArr) {
                if (!emptyGraffitiSpan2.isShowPreview()) {
                    map.put(emptyGraffitiSpan2.getPartId(), emptyGraffitiSpan2);
                    break;
                }
            }
            if (map.isEmpty()) {
                for (EmptyGraffitiSpan emptyGraffitiSpan3 : emptyGraffitiSpanArr) {
                    if (emptyGraffitiSpan3.isShowPreview() && map.size() < 3) {
                        map.put(emptyGraffitiSpan3.getPartId(), emptyGraffitiSpan3);
                    }
                }
            }
        }
        Logger.i("openLocalVisibleGraffitiSpan open parts size =" + map.size());
        openOldPart(map);
    }

    public void openOldPart(Map<String, EmptyGraffitiSpan> map) {
        ArrayList arrayList = new ArrayList(map.keySet());
        if (arrayList.size() > 3) {
            Logger.e("openOldPart error MAX VIEW CACHES!");
            return;
        }
        List<String> listOpenPart = this.mEngine.openPart(arrayList);
        this.mOpenFailPartList.clear();
        for (String str : listOpenPart) {
            Logger.d("real opened partId = " + str);
            SdkCustomView openedViewById = this.mEngine.getOpenedViewById(str);
            EmptyGraffitiSpan emptyGraffitiSpan = map.get(str);
            if (openedViewById == null || emptyGraffitiSpan == null) {
                Logger.w("openOldPart partId=" + str + "'s view is null or span is null");
            } else {
                openedViewById.setEmptyGraffitiSpan(emptyGraffitiSpan);
                float graffitiTopLineOffsetY = emptyGraffitiSpan.getGraffitiTopLineOffsetY();
                Logger.i("openOldPart: id = " + str + " , topOffsetY = " + graffitiTopLineOffsetY);
                openedViewById.getDoodleInputView().clampView(graffitiTopLineOffsetY);
                calculateViewLocationWhenOpen(openedViewById);
                NotesEditText notesEditText = this.mEditText;
                if (notesEditText == null) {
                    Logger.d("mEditText is null");
                } else {
                    Layout layout = notesEditText.getLayout();
                    if (layout == null && this.cachedEditTextLayoutBeforeOnConfiguration != null) {
                        Logger.w("layout is null use cached");
                        layout = this.cachedEditTextLayoutBeforeOnConfiguration;
                    }
                    Editable text = this.mEditText.getText();
                    if (layout == null || text == null) {
                        Logger.e("layout or text is null!");
                        this.mOpenFailPartList.add(str);
                    } else {
                        emptyGraffitiSpan.changeSize(emptyGraffitiSpan.getHeight());
                        refreshGraffitiSpan(emptyGraffitiSpan);
                        int lineForOffset = layout.getLineForOffset(text.getSpanStart(emptyGraffitiSpan));
                        int lineTop = layout.getLineTop(lineForOffset);
                        int lineBottom = ((layout.getLineBottom(lineForOffset) - lineTop) - ResUtils.getDimensionPixelSize(R.dimen.dp_8)) - this.mEditText.getPaint().getFontMetricsInt().descent;
                        Logger.i("top = " + lineTop + " , height = " + lineBottom + " ,spanHeight = " + emptyGraffitiSpan.getHeight());
                        onLayoutGraffitiView(openedViewById, lineTop, lineBottom, 0);
                    }
                }
            }
        }
    }

    public void checkOpenedPartGraffitiViewIsVisible() {
        if (this.mOpenFailPartList.size() == 0 || this.mEngine == null || this.mEditText == null) {
            return;
        }
        Logger.i("checkOpenedPartGraffitiViewIsVisible---");
        final HashMap map = new HashMap();
        EmptyGraffitiSpan[] emptyGraffitiSpanArr = (EmptyGraffitiSpan[]) this.mEditText.getEditableText().getSpans(0, this.mEditText.length() - 1, EmptyGraffitiSpan.class);
        for (int i = 0; i <= emptyGraffitiSpanArr.length - 1; i++) {
            map.put(emptyGraffitiSpanArr[i].getPartId(), emptyGraffitiSpanArr[i]);
        }
        final Map<String, SdkCustomView> openedViewMap = this.mEngine.getOpenedViewMap();
        this.mEditText.post(new Runnable() { // from class: com.zui.notes.main.ui.viewmodel.NoteGraffitiHelper$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m312lambda$checkOpenedPartGraffitiViewIsVisible$1$comzuinotesmainuiviewmodelNoteGraffitiHelper(openedViewMap, map);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$checkOpenedPartGraffitiViewIsVisible$1$com-zui-notes-main-ui-viewmodel-NoteGraffitiHelper, reason: not valid java name */
    /* synthetic */ void m312lambda$checkOpenedPartGraffitiViewIsVisible$1$comzuinotesmainuiviewmodelNoteGraffitiHelper(Map map, Map map2) {
        for (String str : this.mOpenFailPartList) {
            SdkCustomView sdkCustomView = (SdkCustomView) map.get(str);
            EmptyGraffitiSpan emptyGraffitiSpan = (EmptyGraffitiSpan) map2.get(str);
            if (sdkCustomView != null && sdkCustomView.getVisibility() != 0 && emptyGraffitiSpan != null) {
                sdkCustomView.setEmptyGraffitiSpan(emptyGraffitiSpan);
                sdkCustomView.getDoodleInputView().clampView(emptyGraffitiSpan.getGraffitiTopLineOffsetY());
                calculateViewLocationWhenOpen(sdkCustomView);
                Layout layout = this.mEditText.getLayout();
                Editable text = this.mEditText.getText();
                if (this.mEditText == null || layout == null || text == null) {
                    Logger.e("editText or layout or text is null!");
                } else {
                    emptyGraffitiSpan.changeSize(emptyGraffitiSpan.getHeight());
                    refreshGraffitiSpan(emptyGraffitiSpan);
                    int lineForOffset = layout.getLineForOffset(text.getSpanStart(emptyGraffitiSpan));
                    int lineTop = layout.getLineTop(lineForOffset);
                    int lineBottom = ((layout.getLineBottom(lineForOffset) - lineTop) - ResUtils.getDimensionPixelSize(R.dimen.dp_8)) - this.mEditText.getPaint().getFontMetricsInt().descent;
                    Logger.i("top = " + lineTop + " , height = " + lineBottom + " ,spanHeight = " + emptyGraffitiSpan.getHeight());
                    onLayoutGraffitiView(sdkCustomView, lineTop, lineBottom, 0);
                }
            }
        }
        this.mOpenFailPartList.clear();
    }

    private void calculateViewLocationWhenOpen(SdkCustomView sdkCustomView) {
        if (sdkCustomView == null || this.mScrollView == null) {
            Logger.w("SdkCustomView or ScrollView is null, SdkCustomView = " + sdkCustomView + ", mScrollView = " + this.mScrollView);
            return;
        }
        EmptyGraffitiSpan emptyGraffitiSpan = sdkCustomView.getEmptyGraffitiSpan();
        if (emptyGraffitiSpan == null) {
            Logger.w("graffitiSpan is null.");
            return;
        }
        int iCalculateSpanLocationInWindow = calculateSpanLocationInWindow(emptyGraffitiSpan);
        if (iCalculateSpanLocationInWindow == Integer.MIN_VALUE) {
            return;
        }
        Logger.d("topGraffiti = " + iCalculateSpanLocationInWindow);
        int[] iArr = new int[2];
        this.mScrollView.getLocationInWindow(iArr);
        int i = iArr[1];
        sdkCustomView.setScrollUpContentHeight(iCalculateSpanLocationInWindow - (i - sdkCustomView.divisionViewHeight));
        sdkCustomView.setScrollDownContentHeight((iCalculateSpanLocationInWindow + sdkCustomView.getHeight()) - ((i + this.mScrollView.getHeight()) + sdkCustomView.divisionViewHeight));
        Logger.d("getScrollUpContentHeight = " + sdkCustomView.getScrollUpContentHeight() + ", getScrollDownContentHeight = " + sdkCustomView.getScrollDownContentHeight());
        int width = sdkCustomView.getWidth();
        sdkCustomView.resetOffsetYWhenShowAllContent(width, width, sdkCustomView.getHeight());
    }

    private int calculateSpanLocationInWindow(Object obj) {
        NotesEditText notesEditText = this.mEditText;
        if (notesEditText == null || obj == null) {
            Logger.w("editText or span is null, mEditText = " + this.mEditText + ", span = " + obj);
            return Integer.MIN_VALUE;
        }
        Layout layout = notesEditText.getLayout();
        if (layout == null) {
            Logger.w("layout is null. try cached layout");
            Layout layout2 = this.cachedEditTextLayoutBeforeOnConfiguration;
            if (layout2 != null) {
                layout = layout2;
            }
            if (layout == null) {
                Logger.w("cached layout is null too!");
                return Integer.MIN_VALUE;
            }
        }
        Editable text = this.mEditText.getText();
        if (text == null) {
            Logger.w("Editable is null.");
            return Integer.MIN_VALUE;
        }
        int lineTop = layout.getLineTop(layout.getLineForOffset(text.getSpanStart(obj)));
        Logger.i(" span top  = " + lineTop);
        int[] iArr = new int[2];
        this.mEditText.getLocationInWindow(iArr);
        Logger.d("editTextLocation ------  = " + iArr[1]);
        return lineTop + iArr[1];
    }

    private SdkCustomView openNewCreatePart(EmptyGraffitiSpan emptyGraffitiSpan, int i, int i2, int i3, int i4, int i5) {
        int length = this.mEditText.getText().length();
        Logger.v("partId = " + emptyGraffitiSpan.getPartId() + " start = " + i4 + " , end = " + i5 + " , length = " + length);
        ArrayList arrayList = new ArrayList();
        List<EmptyGraffitiSpan> longGraffitiSpans = getLongGraffitiSpans((EmptyGraffitiSpan[]) this.mEditText.getText().getSpans(0, i4, EmptyGraffitiSpan.class));
        List<EmptyGraffitiSpan> longGraffitiSpans2 = getLongGraffitiSpans((EmptyGraffitiSpan[]) this.mEditText.getText().getSpans(i5 + 1, length, EmptyGraffitiSpan.class));
        int size = longGraffitiSpans.size();
        int size2 = longGraffitiSpans2.size();
        if (size == 1 && size2 == 0) {
            arrayList.add(longGraffitiSpans.get(size - 1).getPartId());
        } else if (size > 1 && size2 == 0) {
            arrayList.add(longGraffitiSpans.get(size - 1).getPartId());
            arrayList.add(longGraffitiSpans.get(size - 2).getPartId());
        } else if (size == 0 && size2 == 1) {
            arrayList.add(longGraffitiSpans2.get(0).getPartId());
        } else if (size == 0 && size2 > 1) {
            arrayList.add(longGraffitiSpans2.get(0).getPartId());
            arrayList.add(longGraffitiSpans2.get(1).getPartId());
        } else if (size >= 1 && size2 >= 1) {
            arrayList.add(longGraffitiSpans.get(size - 1).getPartId());
            arrayList.add(longGraffitiSpans2.get(0).getPartId());
        }
        arrayList.add(emptyGraffitiSpan.getPartId());
        Logger.v("toSpanSize = " + size + " , bottomSpanSize = " + size2 + " partIds size = " + arrayList.size());
        this.mEngine.openPart(arrayList);
        SdkCustomView openedViewById = this.mEngine.getOpenedViewById(emptyGraffitiSpan.getPartId());
        if (openedViewById == null) {
            Logger.w("getOpenedView is null");
            return null;
        }
        openedViewById.setEmptyGraffitiSpan(emptyGraffitiSpan);
        updateGraffitiUtilInfo(emptyGraffitiSpan, openedViewById);
        Logger.i("partId = " + emptyGraffitiSpan.getPartId() + " hashCode = " + openedViewById.hashCode());
        onLayoutGraffitiView(openedViewById, i, i2, i3);
        return openedViewById;
    }

    public void deleteEmptyGraffitiView(int i, EmptyGraffitiSpan[] emptyGraffitiSpanArr) {
        Logger.d("deleteEmptyGraffitiSpan start = " + i);
        int length = this.mEditText.getText().length();
        List<EmptyGraffitiSpan> longGraffitiSpans = getLongGraffitiSpans((EmptyGraffitiSpan[]) this.mEditText.getText().getSpans(0, i, EmptyGraffitiSpan.class));
        List<EmptyGraffitiSpan> longGraffitiSpans2 = getLongGraffitiSpans((EmptyGraffitiSpan[]) this.mEditText.getText().getSpans(i + 1, length, EmptyGraffitiSpan.class));
        int size = longGraffitiSpans.size();
        int size2 = longGraffitiSpans2.size();
        if (size + size2 >= 3) {
            HashMap map = new HashMap();
            if (size == 0 && size2 >= 3) {
                map.put(longGraffitiSpans2.get(0).getPartId(), longGraffitiSpans2.get(0));
                map.put(longGraffitiSpans2.get(1).getPartId(), longGraffitiSpans2.get(1));
                map.put(longGraffitiSpans2.get(2).getPartId(), longGraffitiSpans2.get(2));
            } else if (size >= 3 && size2 == 0) {
                int i2 = size - 1;
                map.put(longGraffitiSpans.get(i2).getPartId(), longGraffitiSpans.get(i2));
                int i3 = size - 2;
                map.put(longGraffitiSpans.get(i3).getPartId(), longGraffitiSpans.get(i3));
                int i4 = size - 3;
                map.put(longGraffitiSpans.get(i4).getPartId(), longGraffitiSpans.get(i4));
            } else if (size >= 1 && size2 >= 2) {
                int i5 = size - 1;
                map.put(longGraffitiSpans.get(i5).getPartId(), longGraffitiSpans.get(i5));
                map.put(longGraffitiSpans2.get(0).getPartId(), longGraffitiSpans2.get(0));
                map.put(longGraffitiSpans2.get(1).getPartId(), longGraffitiSpans2.get(1));
            } else if (size >= 2 && size2 >= 1) {
                int i6 = size - 1;
                map.put(longGraffitiSpans.get(i6).getPartId(), longGraffitiSpans.get(i6));
                int i7 = size - 2;
                map.put(longGraffitiSpans.get(i7).getPartId(), longGraffitiSpans.get(i7));
                map.put(longGraffitiSpans2.get(0).getPartId(), longGraffitiSpans2.get(0));
            }
            openOldPart(map);
            return;
        }
        for (EmptyGraffitiSpan emptyGraffitiSpan : emptyGraffitiSpanArr) {
            Logger.d("releaseOpenedPart " + emptyGraffitiSpan.getPartId());
            this.mEngine.releaseOpenedPart(emptyGraffitiSpan.getPartId());
        }
    }

    public void updateGraffitiUtilInfo(EmptyGraffitiSpan emptyGraffitiSpan, SdkCustomView sdkCustomView) {
        NotesEditText notesEditText;
        Map<SdkCustomView, GraffitiViewUtil> map = this.mGraffitiViewUtilMap;
        if (map == null) {
            Logger.w("mGraffitiViewUtilMap is null");
            return;
        }
        GraffitiViewUtil graffitiViewUtil = map.get(sdkCustomView);
        if (graffitiViewUtil != null && (notesEditText = this.mEditText) != null && notesEditText.getEditableText() != null) {
            graffitiViewUtil.setEmptyGraffitiSpan(emptyGraffitiSpan);
            int spanStart = this.mEditText.getEditableText().getSpanStart(emptyGraffitiSpan);
            int spanEnd = this.mEditText.getEditableText().getSpanEnd(emptyGraffitiSpan);
            graffitiViewUtil.setSpanStart(spanStart);
            graffitiViewUtil.setSpanEnd(spanEnd);
            Logger.i("spanStart:: " + spanStart + "; spanEnd:: " + spanEnd);
        }
        this.mScrollView.getLocationInWindow(this.mScrollViewLocation);
    }

    private void onLayoutGraffitiView(final SdkCustomView sdkCustomView, int i, final int i2, int i3) {
        if (sdkCustomView == null) {
            Logger.w("view is null");
            return;
        }
        sdkCustomView.setGraffitiMaxHeight(calculateGraffitiMaxHeight());
        sdkCustomView.setIsNotUpdateHeight(sdkCustomView.getHeight() != i2);
        if (i2 == sdkCustomView.getMinimumHeight()) {
            i2++;
        }
        final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) sdkCustomView.getLayoutParams();
        marginLayoutParams.width = -1;
        marginLayoutParams.topMargin = i;
        sdkCustomView.resetLineDisplay();
        if (i3 == 0) {
            sdkCustomView.edgeLineDisplay(false, false);
        } else {
            sdkCustomView.updateEdgeLineState(i3);
        }
        sdkCustomView.setAutoIncrease(getGraffitiLocationType(sdkCustomView.getEmptyGraffitiSpan()) == -2);
        sdkCustomView.post(new Runnable() { // from class: com.zui.notes.main.ui.viewmodel.NoteGraffitiHelper$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                NoteGraffitiHelper.lambda$onLayoutGraffitiView$2(i2, sdkCustomView, marginLayoutParams);
            }
        });
    }

    static /* synthetic */ void lambda$onLayoutGraffitiView$2(int i, SdkCustomView sdkCustomView, ViewGroup.MarginLayoutParams marginLayoutParams) {
        Logger.i("newHeight = " + i + " , oldHeight = " + sdkCustomView.getHeight() + " hashCode = " + sdkCustomView.hashCode());
        marginLayoutParams.height = i;
        sdkCustomView.setLayoutParams(marginLayoutParams);
        sdkCustomView.setVisibility(0);
    }

    private SpannableStringBuilder createGraffitiSpannableStringBuilder(EmptyGraffitiSpan emptyGraffitiSpan) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼\n");
        spannableStringBuilder.setSpan(emptyGraffitiSpan, 0, 1, 33);
        return spannableStringBuilder;
    }

    public void refreshOpenedGraffitiViewLocation() {
        NotesEditText notesEditText = this.mEditText;
        if (notesEditText == null) {
            Logger.w("mEditText is null");
            return;
        }
        Layout layout = notesEditText.getLayout();
        if (layout == null) {
            Logger.w("layout is null.");
            return;
        }
        if (this.mEngine.getOpenedViewMap() == null) {
            Logger.w("SdkCustomView map is null.");
            return;
        }
        for (SdkCustomView sdkCustomView : this.mEngine.getOpenedViewMap().values()) {
            if (sdkCustomView == null || sdkCustomView.getVisibility() != 0) {
                Logger.w("view is null or is not using");
            } else {
                EmptyGraffitiSpan emptyGraffitiSpan = sdkCustomView.getEmptyGraffitiSpan();
                if (emptyGraffitiSpan == null) {
                    Logger.w("bind span is null");
                } else {
                    int lineTop = layout.getLineTop(layout.getLineForOffset(this.mEditText.getText().getSpanStart(emptyGraffitiSpan)));
                    Logger.i("new top = " + lineTop + " viewTop = " + sdkCustomView.getTop());
                    if (lineTop != sdkCustomView.getTop()) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) sdkCustomView.getLayoutParams();
                        marginLayoutParams.topMargin = lineTop;
                        sdkCustomView.setLayoutParams(marginLayoutParams);
                    }
                }
            }
        }
    }

    private void refreshGraffitiSpan(EmptyGraffitiSpan emptyGraffitiSpan) {
        NotesEditText notesEditText = this.mEditText;
        if (notesEditText == null) {
            Logger.w("refreshGraffitiSpan edit text is null.");
            return;
        }
        Editable editableText = notesEditText.getEditableText();
        if (editableText == null) {
            Logger.w("refreshGraffitiSpan edit text editable is null.");
            return;
        }
        this.mEditText.resetRefreshSpan(editableText.getSpanStart(emptyGraffitiSpan), editableText.getSpanEnd(emptyGraffitiSpan));
    }

    public void putGraffitiViewUtil(SdkCustomView sdkCustomView, GraffitiViewUtil graffitiViewUtil) {
        Map<SdkCustomView, GraffitiViewUtil> map = this.mGraffitiViewUtilMap;
        if (map != null) {
            map.put(sdkCustomView, graffitiViewUtil);
        }
    }

    public void saveOldEmptyGraffitiSpan(final NotesEditText notesEditText, final SdkCustomView sdkCustomView, final EngineImplProxy engineImplProxy, boolean z, Boolean bool) {
        Map<SdkCustomView, GraffitiViewUtil> map = this.mGraffitiViewUtilMap;
        if (map == null) {
            Logger.d("mGraffitiViewUtilMap is null");
            return;
        }
        GraffitiViewUtil graffitiViewUtil = map.get(sdkCustomView);
        if (graffitiViewUtil != null) {
            CoroutinesHelper.INSTANCE.launchIOThread(new Runnable() { // from class: com.zui.notes.main.ui.viewmodel.NoteGraffitiHelper$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    NoteGraffitiHelper.lambda$saveOldEmptyGraffitiSpan$3(sdkCustomView, notesEditText, engineImplProxy);
                }
            });
            graffitiViewUtil.saveOldEmptyGraffitiSpan(notesEditText, sdkCustomView, engineImplProxy, z, bool.booleanValue());
        }
    }

    static /* synthetic */ void lambda$saveOldEmptyGraffitiSpan$3(SdkCustomView sdkCustomView, NotesEditText notesEditText, EngineImplProxy engineImplProxy) {
        if (sdkCustomView == null || sdkCustomView.getEmptyGraffitiSpan() == null) {
            return;
        }
        notesEditText.setExportString(sdkCustomView.getEmptyGraffitiSpan().getPartId(), engineImplProxy.exportString(sdkCustomView));
    }

    public void saveEmptyGraffitiSpanBeforeRelease(final SdkCustomView sdkCustomView, boolean z) {
        if (sdkCustomView == null) {
            Logger.w("saveEmptyGraffitiSpanBeforeRelease error graffiti view is null.");
            return;
        }
        EmptyGraffitiSpan emptyGraffitiSpan = sdkCustomView.getEmptyGraffitiSpan();
        if (emptyGraffitiSpan == null) {
            Logger.w("saveEmptyGraffitiSpanBeforeRelease error graffiti span is null.");
            return;
        }
        Map<SdkCustomView, GraffitiViewUtil> map = this.mGraffitiViewUtilMap;
        if (map == null) {
            Logger.w("saveEmptyGraffitiSpanBeforeRelease error mGraffitiViewUtilMap is null.");
            return;
        }
        GraffitiViewUtil graffitiViewUtil = map.get(sdkCustomView);
        if (graffitiViewUtil != null) {
            if (z) {
                CoroutinesHelper.INSTANCE.launchIOThread(new Runnable() { // from class: com.zui.notes.main.ui.viewmodel.NoteGraffitiHelper$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m314lambda$saveEmptyGraffitiSpanBeforeRelease$4$comzuinotesmainuiviewmodelNoteGraffitiHelper(sdkCustomView);
                    }
                });
            }
            graffitiViewUtil.saveEmptyGraffitiSpan(this.mEditText, sdkCustomView, emptyGraffitiSpan, true);
        }
    }

    /* JADX INFO: renamed from: lambda$saveEmptyGraffitiSpanBeforeRelease$4$com-zui-notes-main-ui-viewmodel-NoteGraffitiHelper, reason: not valid java name */
    /* synthetic */ void m314lambda$saveEmptyGraffitiSpanBeforeRelease$4$comzuinotesmainuiviewmodelNoteGraffitiHelper(SdkCustomView sdkCustomView) {
        if (sdkCustomView.getEmptyGraffitiSpan() == null || this.mEngine == null) {
            return;
        }
        this.mEditText.setExportString(sdkCustomView.getEmptyGraffitiSpan().getPartId(), this.mEngine.exportString(sdkCustomView));
    }

    public void saveGraffiti(SdkCustomView sdkCustomView, EngineImplProxy engineImplProxy, long j) {
        Map<SdkCustomView, GraffitiViewUtil> map = this.mGraffitiViewUtilMap;
        if (map == null) {
            Logger.w("mGraffitiViewUtilMap is null");
            return;
        }
        GraffitiViewUtil graffitiViewUtil = map.get(sdkCustomView);
        if (graffitiViewUtil != null) {
            graffitiViewUtil.saveGraffiti(sdkCustomView, engineImplProxy, j);
        }
    }

    public int getScrollViewHeight() {
        RichScrollView richScrollView = this.mScrollView;
        if (richScrollView == null) {
            return 0;
        }
        return richScrollView.getHeight();
    }

    public void openUpAndDownGraffitiViewByCurrent(EmptyGraffitiSpan emptyGraffitiSpan) {
        if (emptyGraffitiSpan == null) {
            Logger.i("openUpAndDownGraffitiViewByCurrent current span is null.");
            return;
        }
        String partId = emptyGraffitiSpan.getPartId();
        if (TextUtils.isEmpty(partId)) {
            Logger.i("openUpAndDownGraffitiViewByCurrent current partId is empty.");
            return;
        }
        NotesEditText notesEditText = this.mEditText;
        if (notesEditText == null) {
            Logger.i("openUpAndDownGraffitiViewByCurrent edit text is null.");
            return;
        }
        Editable text = notesEditText.getText();
        if (text == null) {
            Logger.i("openUpAndDownGraffitiViewByCurrent editable is null.");
            return;
        }
        EmptyGraffitiSpan[] emptyGraffitiSpanArr = (EmptyGraffitiSpan[]) text.getSpans(0, text.length(), EmptyGraffitiSpan.class);
        if (emptyGraffitiSpanArr == null) {
            Logger.i("openUpAndDownGraffitiViewByCurrent emptyGraffitiSpans is null.");
            return;
        }
        if (emptyGraffitiSpanArr.length == 1 && !emptyGraffitiSpan.isShowPreview()) {
            Logger.i("openUpAndDownGraffitiViewByCurrent only one limitless graffiti view no need handle.");
            return;
        }
        HashMap map = new HashMap();
        map.put(partId, emptyGraffitiSpan);
        int spanStart = text.getSpanStart(emptyGraffitiSpan);
        int spanEnd = text.getSpanEnd(emptyGraffitiSpan);
        Logger.i("currentSpanStart: " + spanStart + "; currentSpanEnd: " + spanEnd + "; currentPartId: " + emptyGraffitiSpan.getPartId());
        EmptyGraffitiSpan[] emptyGraffitiSpanArr2 = (EmptyGraffitiSpan[]) text.getSpans(0, spanStart, EmptyGraffitiSpan.class);
        EmptyGraffitiSpan emptyGraffitiSpan2 = null;
        if (emptyGraffitiSpanArr2 != null && emptyGraffitiSpanArr2.length > 0) {
            EmptyGraffitiSpan emptyGraffitiSpan3 = null;
            int i = -1;
            for (EmptyGraffitiSpan emptyGraffitiSpan4 : emptyGraffitiSpanArr2) {
                int spanEnd2 = text.getSpanEnd(emptyGraffitiSpan4);
                Logger.i("upSpans partId: " + emptyGraffitiSpan4.getPartId() + "; isShowPreview:: " + emptyGraffitiSpan4.isShowPreview() + "; spanEnd: " + spanEnd2);
                if (spanEnd2 > i) {
                    emptyGraffitiSpan3 = emptyGraffitiSpan4;
                    i = spanEnd2;
                }
            }
            if (emptyGraffitiSpan3 != null && !emptyGraffitiSpan3.isShowPreview()) {
                map.put(emptyGraffitiSpan3.getPartId(), emptyGraffitiSpan3);
            }
        }
        EmptyGraffitiSpan[] emptyGraffitiSpanArr3 = (EmptyGraffitiSpan[]) text.getSpans(spanEnd + 1, text.length(), EmptyGraffitiSpan.class);
        if (emptyGraffitiSpanArr3 != null && emptyGraffitiSpanArr3.length > 0) {
            int i2 = -1;
            for (EmptyGraffitiSpan emptyGraffitiSpan5 : emptyGraffitiSpanArr3) {
                int spanStart2 = text.getSpanStart(emptyGraffitiSpan5);
                Logger.i("downSpans partId: " + emptyGraffitiSpan5.getPartId() + "; isShowPreview:: " + emptyGraffitiSpan5.isShowPreview() + "; spanStart: " + spanStart2);
                if (i2 < 0 || spanStart2 < i2) {
                    emptyGraffitiSpan2 = emptyGraffitiSpan5;
                    i2 = spanStart2;
                }
            }
            if (emptyGraffitiSpan2 != null && !emptyGraffitiSpan2.isShowPreview()) {
                map.put(emptyGraffitiSpan2.getPartId(), emptyGraffitiSpan2);
            }
        }
        Logger.d("openUpAndDownGraffitiViewByCurrent needOpenSpans=" + new ArrayList(map.keySet()));
        openOldPart(map);
    }

    public int getGraffitiLocationType(EmptyGraffitiSpan emptyGraffitiSpan) {
        int i;
        if (emptyGraffitiSpan == null) {
            i = 0;
        } else if (isInsertEnd(emptyGraffitiSpan)) {
            i = -2;
        } else {
            i = isInsertStart(emptyGraffitiSpan) ? -1 : -3;
        }
        Logger.d("getGraffitiLocationType locationType = " + i);
        return i;
    }

    private boolean isInsertStart(EmptyGraffitiSpan emptyGraffitiSpan) {
        NotesEditText notesEditText = this.mEditText;
        if (notesEditText == null) {
            Logger.w("isInsertStart edit text is null.");
            return false;
        }
        Editable editableText = notesEditText.getEditableText();
        if (editableText == null) {
            Logger.w("isInsertStart edit text editable is null.");
            return false;
        }
        String string = editableText.toString();
        int spanStart = editableText.getSpanStart(emptyGraffitiSpan);
        TodoSpan[] todoSpanArr = (TodoSpan[]) editableText.getSpans(0, spanStart, TodoSpan.class);
        if (spanStart <= 0 || TextUtils.isEmpty(string)) {
            return true;
        }
        if (spanStart > string.length()) {
            return false;
        }
        if (todoSpanArr != null && todoSpanArr.length > 0) {
            return false;
        }
        String strSubstring = string.substring(0, spanStart);
        if (TextUtils.isEmpty(strSubstring)) {
            return true;
        }
        return TextUtils.isEmpty(strSubstring.replace(Constants.NLINE_CHAR, "").trim());
    }

    private boolean isInsertEnd(EmptyGraffitiSpan emptyGraffitiSpan) {
        NotesEditText notesEditText = this.mEditText;
        if (notesEditText == null) {
            Logger.w("isInsertEnd edit text is null.");
            return false;
        }
        Editable editableText = notesEditText.getEditableText();
        if (editableText == null) {
            Logger.w("isInsertEnd edit text editable is null.");
            return false;
        }
        String string = editableText.toString();
        int spanEnd = editableText.getSpanEnd(emptyGraffitiSpan);
        TodoSpan[] todoSpanArr = (TodoSpan[]) editableText.getSpans(spanEnd, string.length(), TodoSpan.class);
        if (spanEnd < 0) {
            return false;
        }
        if (spanEnd > string.length()) {
            return true;
        }
        if (todoSpanArr != null && todoSpanArr.length > 0) {
            return false;
        }
        String strSubstring = string.substring(spanEnd);
        if (TextUtils.isEmpty(strSubstring)) {
            return true;
        }
        return TextUtils.isEmpty(strSubstring.replace(Constants.NLINE_CHAR, "").trim());
    }

    public boolean needSaveBitmap(SdkCustomView sdkCustomView) {
        EmptyGraffitiSpan emptyGraffitiSpan = sdkCustomView.getEmptyGraffitiSpan();
        if (emptyGraffitiSpan == null || this.mEditText == null) {
            Logger.d("needSaveBitmap span or edit text is null.");
            return false;
        }
        String partId = emptyGraffitiSpan.getPartId();
        if (TextUtils.isEmpty(partId)) {
            Logger.d("needSaveBitmap partId is empty.");
            return false;
        }
        if (emptyGraffitiSpan.isShowPreview()) {
            return true;
        }
        Editable text = this.mEditText.getText();
        if (text == null) {
            Logger.d("needSaveBitmap editable is null.");
            return false;
        }
        EmptyGraffitiSpan[] emptyGraffitiSpanArr = (EmptyGraffitiSpan[]) text.getSpans(0, text.length(), EmptyGraffitiSpan.class);
        if (emptyGraffitiSpanArr == null) {
            return false;
        }
        if (emptyGraffitiSpanArr.length < 3) {
            return sdkCustomView.isInTop();
        }
        for (int i = 0; i < 3; i++) {
            if (partId.equals(emptyGraffitiSpanArr[i].getPartId())) {
                return sdkCustomView.isInTop();
            }
        }
        Logger.d("needSaveBitmap graffiti view=" + partId + " is not the top three one");
        return false;
    }

    public List<EmptyGraffitiSpan> getLongGraffitiSpans(EmptyGraffitiSpan[] emptyGraffitiSpanArr) {
        ArrayList arrayList = new ArrayList();
        for (EmptyGraffitiSpan emptyGraffitiSpan : emptyGraffitiSpanArr) {
            if (!emptyGraffitiSpan.isShowPreview()) {
                arrayList.add(emptyGraffitiSpan);
            }
        }
        return arrayList;
    }

    public NotesEditText getEditText() {
        return this.mEditText;
    }

    public void checkGraffitiViewEdgeLineIsHideIfNeed(NoteMode noteMode) {
        if (noteMode != NoteMode.PEN) {
            for (SdkCustomView sdkCustomView : this.mEngine.getOpenedViewMap().values()) {
                if (sdkCustomView != null && sdkCustomView.getVisibility() == 0 && (sdkCustomView.isTopDisplay() || sdkCustomView.isIsBottomDisplay())) {
                    sdkCustomView.edgeLineDisplay(false, false);
                }
            }
        }
    }

    public void setNoteGraffitiViewChangedListener(NoteGraffitiViewChangedListener noteGraffitiViewChangedListener) {
        this.mGraffitiViewChangedListener = noteGraffitiViewChangedListener;
    }

    public void syncScrollViewSize(int i, int i2, int i3, int i4) {
        NotesEditText notesEditText = this.mEditText;
        if (notesEditText != null) {
            notesEditText.updateEmptySpanHeight(i, i2, i3, i4);
        }
    }

    public boolean isNullOrClose(DoodleInputView doodleInputView) {
        if (doodleInputView != null && doodleInputView.getDrawingEditorView().getEditor() != null && !doodleInputView.getDrawingEditorView().getEditor().isClosed()) {
            return false;
        }
        Logger.d("isNullOrClose doodleInputView is null or editor closed!");
        return true;
    }

    public void resetGraffitiWhenNoteChange() {
        GraffitiViewUtil graffitiViewUtil;
        EngineImplProxy engineImplProxy = this.mEngine;
        if (engineImplProxy != null) {
            for (SdkCustomView sdkCustomView : engineImplProxy.getOpenedViewMap().values()) {
                sdkCustomView.setVisibility(8);
                Map<SdkCustomView, GraffitiViewUtil> map = this.mGraffitiViewUtilMap;
                if (map != null && (graffitiViewUtil = map.get(sdkCustomView)) != null) {
                    graffitiViewUtil.removeGraffitiSaveMessage();
                }
            }
        }
    }

    public void removeGraffitiSaveMessage(SdkCustomView sdkCustomView) {
        Logger.d("removeGraffitiSaveMessage");
        Map<SdkCustomView, GraffitiViewUtil> map = this.mGraffitiViewUtilMap;
        if (map == null) {
            Logger.d("mGraffitiViewUtilMap is null");
            return;
        }
        GraffitiViewUtil graffitiViewUtil = map.get(sdkCustomView);
        if (graffitiViewUtil != null) {
            graffitiViewUtil.removeGraffitiSaveMessage();
        }
    }

    public int calculateGraffitiMaxHeight() {
        Logger.d("topMarginHeight = " + getLocationY());
        int screenHeight = ScreenUtils.getScreenHeight(ApplicationContext.context);
        Logger.d("screenHeight = " + screenHeight);
        int locationY = (screenHeight - getLocationY()) + (this.divisionHeight * 2);
        Logger.d("visibleViewMaxHeight = " + locationY);
        if (locationY < 0) {
            locationY = DEFAULT_VISIBLE_VIEW_HEIGHT;
        }
        Logger.d("calculate graffitiMaxHeight :::: " + locationY);
        return locationY;
    }

    public void setScrollViewScrollY(SdkCustomView sdkCustomView, int i) {
        if (this.mScrollView == null || this.mCurGraffitiView != sdkCustomView) {
            return;
        }
        Logger.d("getScrollY : " + this.mScrollView.getScrollY() + " ---> scrollY : " + i);
        RichScrollView richScrollView = this.mScrollView;
        richScrollView.scrollTo(richScrollView.getScrollX(), i);
        this.mScrollView.setCurrentScrollY(i);
    }

    public void scrollToContentTop() {
        SdkCustomView sdkCustomView = this.mCurGraffitiView;
        if (sdkCustomView != null) {
            sdkCustomView.scrollToContentTop();
        }
    }

    public void scrollToContentBottom() {
        SdkCustomView sdkCustomView = this.mCurGraffitiView;
        if (sdkCustomView != null) {
            sdkCustomView.scrollToContentBottom();
        }
    }
}
