package com.zui.notes.main.widget.tuya;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import com.lenovo.api.stylusdraw.DoodleInputView;
import com.lenovo.api.stylusdraw.IEditorStateListener;
import com.lenovo.api.stylusdraw.view.DoodleDragScaleView;
import com.lenovo.api.stylusdraw.view.EditorView;
import com.myscript.iink.Renderer;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.edit.NoteMode;
import com.zui.notes.main.sdk.EngineImplProxy;
import com.zui.notes.main.ui.edit.spans.EmptyGraffitiSpan;
import com.zui.notes.main.ui.viewmodel.NoteGraffitiHelper;
import com.zui.notes.main.utils.ContextHelperKt;
import com.zui.notes.main.utils.FloatingViewUtils;
import com.zui.notes.main.utils.ImeUtilsKt;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.utils.FastClickUtil;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ScreenUtils;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class SdkCustomView extends DoodleDragScaleView implements NestedScrollingChild3 {
    private static final long DELAY_UPDATE_BOX_BORDER_SIZE_TIME = 200;
    private static final long DOUBLE_FINGER_INTERVAL_TIME = 160;
    private static final float FLOAT_ACCURACY_DIFF = 0.01f;
    private static final float GRAFFITI_ADD_FACTOR = 0.55f;
    private static final int START_INCREASE_DISTANCE = 80;
    private NestedScrollingChildHelper childHelper;
    private float downY;
    private IEditorStateListener editorStateListener;
    private EmptyGraffitiSpan emptyGraffitiSpan;
    WeakReference<EngineImplProxy> engineImplProxyWeakReference;
    private long eventDownTime;
    private boolean isAdjustHeight;
    private boolean isAutoIncrease;
    private boolean isCurrentView;
    private boolean isDownImeShow;
    private boolean isDragBottomLine;
    private boolean isMove;
    private boolean isOrientationOrSizeChanged;
    private boolean isPainting;
    private boolean isStartNestScroll;
    private boolean isStartShow;
    private float lastEventY;
    private CreateNewGraffitiListener mCreateNewGraffitiListener;
    private EdgeLinesDragListener mEdgeLinesDragListener;
    private int mGraffitiMaxHeight;
    private Handler mHandler;
    private boolean mHasSaved;
    private boolean mIsBottomDisplay;
    private boolean mIsDoubleFingerTouch;
    private boolean mIsDownInDrawGraffitiArea;
    private boolean mIsMultiFingerTouch;
    private boolean mIsNotUpdateHeight;
    private boolean mIsTopDisplay;
    private boolean mIsTriggerMaxHeight;
    private long mLastDownTime;
    private MotionEvent mLastMotionEvent;
    private int mLastTop;
    private float mLastX;
    private float mLastY;
    private int mMinTempValue;
    private OnContentScrollListener mOnContentScrollListener;
    View.OnTouchListener mOnTouchListener;
    public int mRedoCount;
    private int mScreenHeight;
    private int mScreenWidth;
    private TouchCurrentCustomViewListener mTouchCurrentCustomViewListener;
    public int mUndoCount;
    private float preEventY;
    private final int[] scrollConsume;
    private final int[] scrollOffset;
    private int scrollPointerId;
    private View.OnTouchListener sdkTouchListener;
    private boolean topLineIsDragging;
    private boolean viewPrepared;
    private int windowHeight;

    public interface CreateNewGraffitiListener {
        void updateCurrentGraffitiTool(SdkCustomView sdkCustomView);
    }

    public interface EdgeLinesDragListener {
        boolean isTopLineInTopLimit();

        void onDragBottomLine(float f);

        void onDragTopLine(float f);

        void onStartDragLine(boolean z);

        void onTouchUpOrCancel();

        void onUpdateGraffitiSpanSize(EmptyGraffitiSpan emptyGraffitiSpan, int i);

        void saveGraffitiTop(SdkCustomView sdkCustomView);
    }

    public interface OnContentScrollListener {
        void onContentScrollOpenGraffitiView(boolean z);
    }

    public interface TouchCurrentCustomViewListener {
        void updateCurrentView(SdkCustomView sdkCustomView);
    }

    public SdkCustomView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mGraffitiMaxHeight = getContext().getApplicationContext().getResources().getDimensionPixelSize(R.dimen.default_sdk_custom_view_height);
        this.mHasSaved = false;
        this.mIsNotUpdateHeight = false;
        this.mScreenHeight = 0;
        this.mScreenWidth = 0;
        this.mIsTriggerMaxHeight = false;
        this.scrollConsume = new int[2];
        this.scrollOffset = new int[2];
        this.mMinTempValue = 0;
        this.mIsMultiFingerTouch = false;
        this.mIsDoubleFingerTouch = false;
        this.mIsDownInDrawGraffitiArea = false;
        this.mIsTopDisplay = false;
        this.mIsBottomDisplay = false;
        this.isDragBottomLine = false;
        this.mLastTop = 0;
        this.isOrientationOrSizeChanged = false;
        this.mHandler = new Handler(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        this.isCurrentView = false;
        this.mUndoCount = 0;
        this.mRedoCount = 0;
        this.engineImplProxyWeakReference = new WeakReference<>(null);
        init();
    }

    public SdkCustomView(Context context) {
        super(context, null);
        this.mGraffitiMaxHeight = getContext().getApplicationContext().getResources().getDimensionPixelSize(R.dimen.default_sdk_custom_view_height);
        this.mHasSaved = false;
        this.mIsNotUpdateHeight = false;
        this.mScreenHeight = 0;
        this.mScreenWidth = 0;
        this.mIsTriggerMaxHeight = false;
        this.scrollConsume = new int[2];
        this.scrollOffset = new int[2];
        this.mMinTempValue = 0;
        this.mIsMultiFingerTouch = false;
        this.mIsDoubleFingerTouch = false;
        this.mIsDownInDrawGraffitiArea = false;
        this.mIsTopDisplay = false;
        this.mIsBottomDisplay = false;
        this.isDragBottomLine = false;
        this.mLastTop = 0;
        this.isOrientationOrSizeChanged = false;
        this.mHandler = new Handler(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper());
        this.isCurrentView = false;
        this.mUndoCount = 0;
        this.mRedoCount = 0;
        this.engineImplProxyWeakReference = new WeakReference<>(null);
        init();
    }

    public void setEmptyGraffitiSpan(EmptyGraffitiSpan emptyGraffitiSpan) {
        this.emptyGraffitiSpan = emptyGraffitiSpan;
        if (emptyGraffitiSpan != null) {
            emptyGraffitiSpan.setInUsing(true);
        }
    }

    public EmptyGraffitiSpan getEmptyGraffitiSpan() {
        return this.emptyGraffitiSpan;
    }

    private void init() {
        NestedScrollingChildHelper nestedScrollingChildHelper = new NestedScrollingChildHelper(this);
        this.childHelper = nestedScrollingChildHelper;
        nestedScrollingChildHelper.setNestedScrollingEnabled(true);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        Logger.d("setVisibility:: " + i);
        this.viewPrepared = false;
        this.isStartShow = i == 0;
    }

    public boolean isViewPrepared() {
        return this.viewPrepared;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        EdgeLinesDragListener edgeLinesDragListener;
        EdgeLinesDragListener edgeLinesDragListener2;
        Logger.i("dispatchTouchEvent.....action: " + motionEvent.getActionMasked() + " hashCode: " + hashCode());
        boolean z = motionEvent.getToolType(0) == 2;
        if (graffitiImeShow(motionEvent, z)) {
            return true;
        }
        if (NoteGraffitiHelper.getInstance().getEditText().getMode() == NoteMode.T_MODE && z) {
            return false;
        }
        if (motionEvent.getActionMasked() == 5) {
            this.mIsMultiFingerTouch = true;
        }
        if (motionEvent.getPointerCount() >= 3) {
            return true;
        }
        if (motionEvent.getActionMasked() == 0) {
            this.isTopDrag = true;
            this.isBottomDrag = true;
            this.topLineIsDragging = getDirection(motionEvent) == 21;
            this.mIsDownInDrawGraffitiArea = isDownInDrawGraffitiArea(motionEvent);
        } else if (motionEvent.getActionMasked() == 2 && this.topLineIsDragging) {
            float y = motionEvent.getY() - this.lastEventY;
            if (!this.isTopDrag && y > 0.0f) {
                this.isTopDrag = true;
            } else if (y < 0.0f && (edgeLinesDragListener = this.mEdgeLinesDragListener) != null && edgeLinesDragListener.isTopLineInTopLimit()) {
                this.isTopDrag = false;
                Logger.i("consume move, return false.");
                return false;
            }
        }
        this.lastEventY = motionEvent.getY();
        handleDoubleFingerEvent(motionEvent);
        if (this.isAutoIncrease && !FastClickUtil.isInTestState()) {
            graffitiAutoIncrease(motionEvent);
        }
        NoteGraffitiHelper.getInstance().fingerTouch(motionEvent, this.downY);
        if (graffitiScroll(motionEvent)) {
            return false;
        }
        View.OnTouchListener onTouchListener = this.sdkTouchListener;
        if (onTouchListener != null) {
            onTouchListener.onTouch(this, motionEvent);
        }
        if (motionEvent.getAction() == 0) {
            this.downY = motionEvent.getY();
            ContextHelperKt.hideInputMethod(getContext(), NoteGraffitiHelper.getInstance().getEditText().getWindowToken());
            TouchCurrentCustomViewListener touchCurrentCustomViewListener = this.mTouchCurrentCustomViewListener;
            if (touchCurrentCustomViewListener != null) {
                touchCurrentCustomViewListener.updateCurrentView(this);
            }
            handleActionDownCountEvent();
            this.isPainting = true;
            if (!this.mIsDownInDrawGraffitiArea && (edgeLinesDragListener2 = this.mEdgeLinesDragListener) != null) {
                edgeLinesDragListener2.onStartDragLine(motionEvent.getY() <= ((float) this.divisionViewHeight));
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            int toolsCurrentChecked = FloatingViewUtils.getInstance().getToolsCurrentChecked();
            this.isPainting = false;
            this.mIsMultiFingerTouch = false;
            this.mIsDownInDrawGraffitiArea = false;
            if (motionEvent.getAction() == 1) {
                this.mHasSaved = false;
            }
            if (motionEvent.getAction() == 3 && toolsCurrentChecked != 3) {
                this.mUndoCount--;
            }
            if (toolsCurrentChecked == 3) {
                this.mUndoCount++;
            }
            EdgeLinesDragListener edgeLinesDragListener3 = this.mEdgeLinesDragListener;
            if (edgeLinesDragListener3 != null) {
                edgeLinesDragListener3.onTouchUpOrCancel();
            }
            if (this.isDownImeShow) {
                this.isDownImeShow = false;
            }
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (IllegalStateException e) {
            Logger.e("action: " + motionEvent.getActionMasked() + "dispatchTouchEvent exception: " + e.getMessage());
            return false;
        }
    }

    private boolean graffitiImeShow(MotionEvent motionEvent, boolean z) {
        if (z && ImeUtilsKt.hasIme(this)) {
            if (motionEvent.getAction() == 0) {
                Logger.i("ime showing, block event.");
                this.isDownImeShow = true;
            }
            return true;
        }
        if (this.isDownImeShow && motionEvent.getAction() == 2) {
            this.isDownImeShow = false;
            Logger.i("ime show hide, trans action down.");
            motionEvent.setAction(0);
        }
        return false;
    }

    public int resumeViewHeight() {
        int iCalculateGraffitiMaxHeight = NoteGraffitiHelper.getInstance().calculateGraffitiMaxHeight();
        int height = getHeight() - iCalculateGraffitiMaxHeight;
        if (height > 0) {
            setGraffitiMaxHeight(iCalculateGraffitiMaxHeight);
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            Logger.w("setDefaultMaxHeight: " + iCalculateGraffitiMaxHeight);
            if (layoutParams != null) {
                layoutParams.height = iCalculateGraffitiMaxHeight;
                setLayoutParams(layoutParams);
                this.isAdjustHeight = true;
            }
        }
        return height;
    }

    private void handleActionDownCountEvent() {
        if (NoteGraffitiHelper.getInstance().getEditText().getMode() != NoteMode.PEN) {
            Logger.d("handleDownEvent : current mode not PEN, return");
            return;
        }
        boolean zIsSelection = getEngine().isSelection(this);
        int toolsCurrentChecked = FloatingViewUtils.getInstance().getToolsCurrentChecked();
        if (this.mIsDoubleFingerTouch) {
            this.mUndoCount++;
            this.mIsDoubleFingerTouch = false;
        } else if (toolsCurrentChecked == 2 && !zIsSelection) {
            Logger.d("handleDownEvent : graffiti tool type is selector and is selection false, so return.");
        } else if (toolsCurrentChecked == 4) {
            Logger.d("handleDownEvent : graffiti tool type is wright, so return.");
        } else {
            this.mUndoCount++;
        }
    }

    private void handleDoubleFingerEvent(MotionEvent motionEvent) {
        Logger.i("handleDoubleFingerEvent");
        if (motionEvent.getPointerCount() == 2 && motionEvent.getActionMasked() == 5) {
            DoodleInputView doodleInputView = getDoodleInputView();
            if (doodleInputView != null) {
                if (this.isMove && motionEvent.getEventTime() - this.mLastDownTime > DOUBLE_FINGER_INTERVAL_TIME) {
                    this.mLastMotionEvent.setAction(1);
                } else {
                    Logger.w("graffiti cancel event for double point down in a short time!");
                    this.mLastMotionEvent.setAction(3);
                }
                this.mUndoCount--;
                this.mIsDoubleFingerTouch = true;
                doodleInputView.dispatchTouchEvent(this.mLastMotionEvent);
            }
        } else if (motionEvent.getPointerCount() == 1 && motionEvent.getAction() != 3 && motionEvent.getAction() != 1) {
            this.mLastMotionEvent = MotionEvent.obtain(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mLastX = motionEvent.getX();
            this.mLastY = motionEvent.getY();
            this.mLastDownTime = motionEvent.getDownTime();
            return;
        }
        if (action != 1) {
            if (action == 2) {
                if (Math.abs(this.mLastX - motionEvent.getX()) > 8.0f || Math.abs(this.mLastY - motionEvent.getY()) > 8.0f) {
                    this.isMove = true;
                    return;
                }
                return;
            }
            if (action != 3) {
                return;
            }
        }
        this.isMove = false;
    }

    private boolean supportSingleFingerScroll(MotionEvent motionEvent) {
        return "2".equals(Utils.getStringFromSharedPreferences(Constants.GRAFFITISTATE, "1")) && "0".equals(Utils.getStringFromSharedPreferences(Constants.FINGERPAINTING, "1")) && motionEvent.getToolType(0) != 2;
    }

    private boolean graffitiScroll(MotionEvent motionEvent) {
        DoodleInputView doodleInputView;
        if (motionEvent.getAction() == 0) {
            getParent().requestDisallowInterceptTouchEvent(true);
            this.scrollPointerId = motionEvent.getPointerId(0);
            this.preEventY = motionEvent.getY(motionEvent.getActionIndex()) + 0.5f;
            this.isStartNestScroll = true;
            startNestedScroll(2, 0);
        } else if ((1 == motionEvent.getAction() || 3 == motionEvent.getAction()) && this.isStartNestScroll) {
            this.isStartNestScroll = false;
            stopNestedScroll(0);
            if (1 == motionEvent.getAction() && NoteGraffitiHelper.getInstance().getEditText().getMode() != NoteMode.PEN && (doodleInputView = getDoodleInputView()) != null) {
                Logger.w("click graffiti view, remove pre trace.");
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.setAction(3);
                doodleInputView.dispatchTouchEvent(motionEventObtain);
            }
        } else if (motionEvent.getPointerCount() >= 2 || "1".equals(Utils.getStringFromSharedPreferences(Constants.GRAFFITISTATE, "1")) || supportSingleFingerScroll(motionEvent)) {
            if (motionEvent.getActionMasked() == 2) {
                DoodleInputView doodleInputView2 = getDoodleInputView();
                if (doodleInputView2 != null) {
                    Logger.w("graffiti scroll, tow point down, remove pre trace.");
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                    motionEventObtain2.setAction(3);
                    doodleInputView2.dispatchTouchEvent(motionEventObtain2);
                }
                int iFindPointerIndex = motionEvent.findPointerIndex(this.scrollPointerId);
                if (iFindPointerIndex < 0) {
                    Logger.e("error process scroll, pointer index for id: " + this.scrollPointerId + " not found!");
                    return true;
                }
                float y = motionEvent.getY(iFindPointerIndex) + 0.5f;
                float f = this.preEventY - y;
                Logger.d("preEventY: " + this.preEventY + "; touchY: " + y + "; tempY: " + f);
                if (f > 0.0f && f < 1.0f) {
                    f = 1.0f;
                } else if (f < 0.0f && f > -1.0f) {
                    f = -1.0f;
                }
                int[] iArr = this.scrollConsume;
                iArr[0] = 0;
                iArr[1] = 0;
                if (!dispatchNestedPreScroll(0, (int) f, iArr, this.scrollOffset, 0)) {
                    contentScroll(f, motionEvent.getDownTime());
                }
                if (getEngine().isSelection(this)) {
                    getEngine().clearSelection(this);
                }
                this.preEventY = y - this.scrollOffset[1];
            }
            return true;
        }
        return false;
    }

    private void setGraffitiContentOffsetYForSpan(float f, boolean z) {
        EmptyGraffitiSpan emptyGraffitiSpan = this.emptyGraffitiSpan;
        if (emptyGraffitiSpan != null) {
            emptyGraffitiSpan.setGraffitiContentOffsetY(f, z);
        }
    }

    private void setGraffitiTopLineOffsetYForSpan(float f, boolean z) {
        EmptyGraffitiSpan emptyGraffitiSpan = this.emptyGraffitiSpan;
        if (emptyGraffitiSpan != null) {
            emptyGraffitiSpan.setGraffitiTopLineOffsetY(f, z);
        }
    }

    private void setBottomIncreaseOffsetYForSpan(float f, boolean z) {
        EmptyGraffitiSpan emptyGraffitiSpan = this.emptyGraffitiSpan;
        if (emptyGraffitiSpan != null) {
            emptyGraffitiSpan.setBottomIncreaseOffsetY(f, z);
        }
    }

    private float getGraffitiContentOffsetYFromSpan() {
        EmptyGraffitiSpan emptyGraffitiSpan = this.emptyGraffitiSpan;
        if (emptyGraffitiSpan != null) {
            return emptyGraffitiSpan.getGraffitiContentOffsetY();
        }
        return 0.0f;
    }

    private float getGraffitiTopLineOffsetYFromSpan() {
        EmptyGraffitiSpan emptyGraffitiSpan = this.emptyGraffitiSpan;
        if (emptyGraffitiSpan != null) {
            return emptyGraffitiSpan.getGraffitiTopLineOffsetY();
        }
        return 0.0f;
    }

    private float getBottomIncreaseOffsetYFromSpan() {
        EmptyGraffitiSpan emptyGraffitiSpan = this.emptyGraffitiSpan;
        if (emptyGraffitiSpan != null) {
            return emptyGraffitiSpan.getBottomIncreaseOffsetY();
        }
        return 0.0f;
    }

    public void refreshUndoRedoCount(boolean z) {
        if (z) {
            int i = this.mUndoCount;
            if (i > 0) {
                this.mUndoCount = i - 1;
                this.mRedoCount++;
                return;
            }
            return;
        }
        int i2 = this.mRedoCount;
        if (i2 > 0) {
            this.mUndoCount++;
            this.mRedoCount = i2 - 1;
        }
    }

    public void clearUndoRedoCount() {
        this.mUndoCount = 0;
        this.mRedoCount = 0;
    }

    public void resetLineDisplay() {
        this.mIsTopDisplay = false;
        this.mIsBottomDisplay = false;
    }

    public void contentScroll(float f) {
        contentScroll(f, -1L);
    }

    public void contentScroll(float f, long j) {
        if (NoteGraffitiHelper.getInstance().isNullOrClose(getDoodleInputView())) {
            return;
        }
        if (this.mEdgeLinesDragListener != null && j != -1 && isInTop() && j != this.eventDownTime) {
            Logger.d("contentScroll in top, save top bitmap!");
            this.eventDownTime = j;
            this.mEdgeLinesDragListener.saveGraffitiTop(this);
        }
        float graffitiContentOffsetYFromSpan = getGraffitiContentOffsetYFromSpan() + f;
        if (graffitiContentOffsetYFromSpan < getGraffitiTopLineOffsetYFromSpan()) {
            setGraffitiContentOffsetYForSpan(getGraffitiTopLineOffsetYFromSpan(), f == 0.0f);
            Logger.i("scroll to top.");
        } else {
            setGraffitiContentOffsetYForSpan(graffitiContentOffsetYFromSpan, f == 0.0f);
        }
        Logger.d("contentScroll offsetY::: " + getGraffitiContentOffsetYFromSpan());
        clamView(getGraffitiContentOffsetYFromSpan());
        float bottomIncreaseOffsetYFromSpan = getBottomIncreaseOffsetYFromSpan() - f;
        float fM370lambda$onSizeChanged$0$comzuinotesmainwidgettuyaSdkCustomView = m370lambda$onSizeChanged$0$comzuinotesmainwidgettuyaSdkCustomView();
        Logger.d("contentScroll sdkCustomView=" + this.emptyGraffitiSpan.getPartId() + " diffY=" + f + " contentOffsetY=" + getGraffitiContentOffsetYFromSpan() + " calculateY=" + graffitiContentOffsetYFromSpan + " bottomIncreaseOffsetY=" + getBottomIncreaseOffsetYFromSpan() + " diffBottomY=" + bottomIncreaseOffsetYFromSpan + " graffitiContentHeight=" + fM370lambda$onSizeChanged$0$comzuinotesmainwidgettuyaSdkCustomView + " contentHeight=" + this.contentHeight);
        if (this.mOnContentScrollListener != null) {
            float f2 = fM370lambda$onSizeChanged$0$comzuinotesmainwidgettuyaSdkCustomView / 2.0f;
            if (getGraffitiContentOffsetYFromSpan() > f2) {
                this.mOnContentScrollListener.onContentScrollOpenGraffitiView(false);
            } else if (getGraffitiContentOffsetYFromSpan() < f2) {
                this.mOnContentScrollListener.onContentScrollOpenGraffitiView(true);
            }
        }
        Logger.i("diffBottomY: " + bottomIncreaseOffsetYFromSpan);
        setBottomIncreaseOffsetYForSpan(bottomIncreaseOffsetYFromSpan, f == 0.0f);
    }

    public void scrollToContentTop() {
        if (getEmptyGraffitiSpan().isShowPreview() || isInTop()) {
            return;
        }
        setGraffitiContentOffsetYForSpan(getGraffitiTopLineOffsetYFromSpan(), false);
        clamView(getGraffitiTopLineOffsetYFromSpan());
    }

    public void scrollToContentBottom() {
        if (getEmptyGraffitiSpan().isShowPreview() || isInBottom()) {
            return;
        }
        float realGraffitiContentHeightFromDoodleEditor = (getRealGraffitiContentHeightFromDoodleEditor() - getHeight()) + (this.divisionViewHeight * 2);
        setGraffitiContentOffsetYForSpan(realGraffitiContentHeightFromDoodleEditor, false);
        clamView(realGraffitiContentHeightFromDoodleEditor);
    }

    public boolean isInTop() {
        float graffitiContentOffsetYFromSpan = getGraffitiContentOffsetYFromSpan();
        float graffitiTopLineOffsetYFromSpan = getGraffitiTopLineOffsetYFromSpan();
        Logger.d("view=" + getEmptyGraffitiSpan().getPartId() + " contentOffsetY: " + graffitiContentOffsetYFromSpan + "; TopLineOffsetY: " + graffitiTopLineOffsetYFromSpan);
        return graffitiContentOffsetYFromSpan - graffitiTopLineOffsetYFromSpan < FLOAT_ACCURACY_DIFF;
    }

    public boolean isInBottom() {
        DoodleInputView doodleInputView = getDoodleInputView();
        if (NoteGraffitiHelper.getInstance().isNullOrClose(doodleInputView) || doodleInputView == null) {
            return true;
        }
        float graffitiContentOffsetYFromSpan = getGraffitiContentOffsetYFromSpan();
        if (this.isAutoIncrease && !this.isDragBottomLine) {
            float fIntValue = ((Integer) doodleInputView.getBoxBorder().first).intValue();
            float fIntValue2 = ((Integer) doodleInputView.getBoxBorder().second).intValue();
            Logger.d("view=" + getEmptyGraffitiSpan().getPartId() + " second=" + fIntValue2 + " contentHeight: " + (Math.abs(fIntValue2) + Math.abs(fIntValue)) + "; graffitiContentOffsetY: " + graffitiContentOffsetYFromSpan);
            int height = (int) (getHeight() * GRAFFITI_ADD_FACTOR);
            Logger.i("halfWindow:: " + height);
            return fIntValue2 < ((float) height);
        }
        float graffitiContentHeight = getGraffitiContentHeight();
        Logger.d("view=" + getEmptyGraffitiSpan().getPartId() + " contentHeight=" + graffitiContentHeight + " graffitiContentOffsetY=" + graffitiContentOffsetYFromSpan);
        boolean z = this.emptyGraffitiSpan.getGraffitiSpanHeightType() == 1;
        boolean z2 = ((float) (this.divisionViewHeight * 2)) + graffitiContentHeight >= ((float) getHeight());
        boolean z3 = ((graffitiContentHeight + ((float) (this.divisionViewHeight * 2))) - ((float) getHeight())) - graffitiContentOffsetYFromSpan < FLOAT_ACCURACY_DIFF;
        Logger.d("isShortGraffiti = " + z + ", !isContentOutOfView = " + (!z2) + ", isExtraContentAlreadyShow = " + z3);
        return z || !z2 || z3;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        if (NoteGraffitiHelper.getInstance().isNullOrClose(getDoodleInputView())) {
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override // com.lenovo.api.stylusdraw.view.DragScaleView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.isStartShow) {
            this.isStartShow = false;
            this.viewPrepared = true;
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        checkEditViewHeightIsRight();
        if (this.isAdjustHeight) {
            this.isAdjustHeight = false;
            Logger.i("adjust height return...");
            return;
        }
        this.mIsTriggerMaxHeight = i4 == this.mGraffitiMaxHeight;
        Logger.d("onSizeChanged: newW = " + i + " , newH = " + i2 + " , oldW = " + i3 + " , oldH = " + i4 + " , mGraffitiMaxHeight = " + this.mGraffitiMaxHeight + " , mIsNotUpdateHeight = " + this.mIsNotUpdateHeight + " , isAutoIncrease = " + this.isAutoIncrease + ", mIsTriggerMaxHeight = " + this.mIsTriggerMaxHeight);
        if (this.emptyGraffitiSpan != null) {
            this.isAutoIncrease = NoteGraffitiHelper.getInstance().getGraffitiLocationType(this.emptyGraffitiSpan) == -2;
        }
        if (i != i3) {
            this.windowHeight = ScreenUtils.getScreenHeight(getContext());
        }
        setGraffitiMaxHeight(NoteGraffitiHelper.getInstance().calculateGraffitiMaxHeight());
        checkHeightForBottomLine();
        if (getVisibility() == 0 && !this.mIsNotUpdateHeight && i3 > 0 && i3 != i) {
            updateHeightBySizeChanged(i, i2, i4, i3);
            if (this.emptyGraffitiSpan != null) {
                updateOffset(i3, i);
            }
        }
        if (getVisibility() == 0 && ((i3 == 0 || i3 == i) && i2 > this.mGraffitiMaxHeight)) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams == null) {
                return;
            }
            layoutParams.height = this.mGraffitiMaxHeight;
            Logger.d("set view height: " + this.mGraffitiMaxHeight);
            setLayoutParams(layoutParams);
            EdgeLinesDragListener edgeLinesDragListener = this.mEdgeLinesDragListener;
            if (edgeLinesDragListener != null) {
                edgeLinesDragListener.onUpdateGraffitiSpanSize(getEmptyGraffitiSpan(), this.mGraffitiMaxHeight);
            }
        }
        this.mIsNotUpdateHeight = false;
        if (this.emptyGraffitiSpan != null) {
            if (i == i3 && i2 == i4) {
                return;
            }
            resetOffsetYWhenShowAllContent(i3, i, i2);
            this.mHandler.removeCallbacksAndMessages(null);
            this.mHandler.postDelayed(new Runnable() { // from class: com.zui.notes.main.widget.tuya.SdkCustomView$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m370lambda$onSizeChanged$0$comzuinotesmainwidgettuyaSdkCustomView();
                }
            }, DELAY_UPDATE_BOX_BORDER_SIZE_TIME);
        }
    }

    public void resetOffsetYWhenShowAllContent(int i, int i2, int i3) {
        Logger.d("isDragBottomLine = " + this.isDragBottomLine);
        if (this.isDragBottomLine) {
            return;
        }
        float graffitiContentHeight = getGraffitiContentHeight();
        Logger.d("scaleGraffitiContentHeight = " + graffitiContentHeight + "; contentOffsetY: " + getGraffitiContentOffsetYFromSpan());
        if (graffitiContentHeight != 0.0f) {
            if (i != 0 && i2 != i) {
                graffitiContentHeight *= i2 / i;
                setContentHeightForSpan(graffitiContentHeight);
            }
            Logger.d("scrollUpContentHeight = " + getScrollUpContentHeight() + ", scrollDownContentHeight = " + getScrollDownContentHeight() + "; curHeight: " + i3);
            if (this.emptyGraffitiSpan.getGraffitiSpanHeightType() != 0 || getScrollUpContentHeight() >= 0 || getScrollDownContentHeight() >= 0) {
                return;
            }
            float f = graffitiContentHeight - (i3 - (this.divisionViewHeight * 2));
            Logger.i("newContentOffsetY: " + f);
            float graffitiContentOffsetYFromSpan = f >= 0.0f ? f : 0.0f;
            if (graffitiContentOffsetYFromSpan < getGraffitiContentOffsetYFromSpan()) {
                graffitiContentOffsetYFromSpan = getGraffitiContentOffsetYFromSpan();
            }
            Logger.d("scaleGraffitiContentHeight = " + graffitiContentHeight + ", newContentOffsetY = " + graffitiContentOffsetYFromSpan);
            setGraffitiContentOffsetYForSpan(graffitiContentOffsetYFromSpan, true);
            clamView(graffitiContentOffsetYFromSpan);
        }
    }

    @Override // com.lenovo.api.stylusdraw.view.DoodleDragScaleView, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        Logger.d("isOrientationOrSizeChanged = " + this.isOrientationOrSizeChanged + ", changed = " + z + ", top = " + i2);
        Logger.d("mLastTop = " + this.mLastTop);
        if (getGraffitiContentOffsetYFromSpan() > 0.0f && this.isOrientationOrSizeChanged && z && i2 != (i5 = this.mLastTop)) {
            if (i5 == 0) {
                this.mLastTop = i2;
                return;
            }
            Logger.d("marginTop = " + i2 + ", scrollUpContentHeight = " + getScrollUpContentHeight());
            if (getScrollUpContentHeight() < 0) {
                i2 -= getScrollUpContentHeight();
            }
            NoteGraffitiHelper.getInstance().setScrollViewScrollY(this, i2 + this.divisionViewHeight);
            this.isOrientationOrSizeChanged = false;
            this.mLastTop = 0;
        }
    }

    private void updateOffset(int i, int i2) {
        if (this.emptyGraffitiSpan.getSpanWidth() != i2) {
            float graffitiContentOffsetYFromSpan = getGraffitiContentOffsetYFromSpan();
            float f = i2 / i;
            float f2 = f * graffitiContentOffsetYFromSpan;
            float graffitiTopLineOffsetYFromSpan = getGraffitiTopLineOffsetYFromSpan() * f;
            float bottomIncreaseOffsetYFromSpan = f * getBottomIncreaseOffsetYFromSpan();
            setGraffitiContentOffsetYForSpan(f2, true);
            setGraffitiTopLineOffsetYForSpan(graffitiTopLineOffsetYFromSpan, true);
            setBottomIncreaseOffsetYForSpan(bottomIncreaseOffsetYFromSpan, true);
            Logger.i("update old offsetY: " + graffitiContentOffsetYFromSpan + ", newOffsetY: " + getGraffitiContentOffsetYFromSpan());
        }
        contentScroll(0.0f);
    }

    public void setGraffitiMaxHeight(int i) {
        Logger.d("graffitiMaxHeight = " + i);
        this.mScreenHeight = ScreenUtils.getScreenHeight(getContext().getApplicationContext());
        this.mScreenWidth = ScreenUtils.getScreenWidth(getContext().getApplicationContext());
        Logger.d("mScreenHeight = " + this.mScreenHeight);
        this.mGraffitiMaxHeight = i;
        setMaxHeight(i);
    }

    public void setOrientationOrSizeChanged(boolean z) {
        this.isOrientationOrSizeChanged = z;
    }

    public void notifyConfigurationChanged() {
        if (getVisibility() == 0 && this.mScreenHeight != ScreenUtils.getScreenHeight(getContext().getApplicationContext()) && this.mScreenWidth == ScreenUtils.getScreenWidth(getContext().getApplicationContext())) {
            Logger.d("screen height has changed!");
            this.mIsTriggerMaxHeight = getHeight() == this.mGraffitiMaxHeight;
            setGraffitiMaxHeight(NoteGraffitiHelper.getInstance().calculateGraffitiMaxHeight());
            if (getHeight() >= this.mGraffitiMaxHeight || (getHeight() < this.mGraffitiMaxHeight && this.mIsTriggerMaxHeight)) {
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = this.mGraffitiMaxHeight;
                    EdgeLinesDragListener edgeLinesDragListener = this.mEdgeLinesDragListener;
                    if (edgeLinesDragListener != null) {
                        edgeLinesDragListener.onUpdateGraffitiSpanSize(getEmptyGraffitiSpan(), this.mGraffitiMaxHeight);
                    }
                }
                setLayoutParams(layoutParams);
                DoodleInputView doodleInputView = getDoodleInputView();
                if (NoteGraffitiHelper.getInstance().isNullOrClose(doodleInputView)) {
                    return;
                }
                doodleInputView.upEditorViewHeight(this.mGraffitiMaxHeight);
            }
        }
    }

    private void updateHeightBySizeChanged(int i, int i2, int i3, int i4) {
        int i5;
        int iRound = Math.round(i * ((i3 - (this.divisionViewHeight * 2)) / i4)) + (this.divisionViewHeight * 2);
        int i6 = this.mGraffitiMaxHeight;
        if (iRound > i6 || (this.mIsTriggerMaxHeight && iRound < i6)) {
            iRound = i6;
        }
        EmptyGraffitiSpan emptyGraffitiSpan = this.emptyGraffitiSpan;
        if (emptyGraffitiSpan != null && emptyGraffitiSpan.getGraffitiSpanHeightType() == 0 && iRound < (i5 = this.mGraffitiMaxHeight)) {
            iRound = i5;
        }
        Logger.d("newCalculateHeight: " + iRound + "; mGraffitiMaxHeight: " + this.mGraffitiMaxHeight);
        if (iRound == i2) {
            Logger.w("not to updateHeight, return");
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        layoutParams.height = iRound;
        setLayoutParams(layoutParams);
        EdgeLinesDragListener edgeLinesDragListener = this.mEdgeLinesDragListener;
        if (edgeLinesDragListener != null) {
            edgeLinesDragListener.onUpdateGraffitiSpanSize(getEmptyGraffitiSpan(), iRound);
        }
    }

    public Pair<Bitmap, Bitmap> getGraffitiViewBitmap(int i) {
        return new Pair<>(getGraffitiViewBitmap(i, true, false), getGraffitiViewBitmap(i, true, true));
    }

    public Bitmap getGraffitiViewBitmap(int i, boolean z, boolean z2) {
        DoodleInputView doodleInputView = getDoodleInputView();
        if (doodleInputView != null && doodleInputView.getDrawingEditorView() != null && doodleInputView.getDrawingEditorView().getRenderer() != null) {
            Renderer renderer = doodleInputView.getDrawingEditorView().getRenderer();
            if (renderer == null) {
                Logger.e("renderer is null.");
                return null;
            }
            if (renderer.isClosed()) {
                Logger.e("renderer is closed.");
                return null;
            }
            int height = doodleInputView.getHeight();
            int width = doodleInputView.getWidth();
            if (height <= 0 || width <= 0) {
                Logger.e("height error, return null.");
                return null;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, z2 ? width : height, Bitmap.Config.ARGB_8888);
            doodleInputView.getLayerView().draw(new Canvas(bitmapCreateBitmap));
            if (z2) {
                height = width;
            }
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap2.eraseColor(i);
            new Canvas(bitmapCreateBitmap2).drawBitmap(bitmapCreateBitmap, 0.0f, 0.0f, (Paint) null);
            if (z) {
                Bitmap bitmapCopy = bitmapCreateBitmap2.copy(Bitmap.Config.ARGB_8888, false);
                bitmapCreateBitmap.recycle();
                bitmapCreateBitmap2.recycle();
                return bitmapCopy;
            }
            bitmapCreateBitmap.recycle();
            return bitmapCreateBitmap2;
        }
        Logger.e("view is null..");
        return null;
    }

    private void graffitiAutoIncrease(MotionEvent motionEvent) {
        Pair<Integer, Integer> boxBorder;
        if (this.mIsMultiFingerTouch || !this.mIsDownInDrawGraffitiArea) {
            return;
        }
        if (motionEvent.getActionMasked() == 0) {
            if (NoteGraffitiHelper.getInstance().isNullOrClose(getDoodleInputView()) || (boxBorder = getDoodleInputView().getBoxBorder()) == null || boxBorder.second == null) {
                return;
            }
            this.mMinTempValue = ((Integer) boxBorder.second).intValue();
            Logger.d("ACTION_DOWN second = " + this.mMinTempValue + " , downY = " + motionEvent.getY() + " , height = " + getHeight() + " , divisionViewHeight = " + this.divisionViewHeight);
            return;
        }
        if (motionEvent.getActionMasked() == 2 || motionEvent.getActionMasked() == 1) {
            int height = (int) ((getHeight() - this.divisionViewHeight) - motionEvent.getY());
            if (motionEvent.getY() > this.mMinTempValue) {
                this.mMinTempValue = (int) motionEvent.getY();
            }
            if (height <= 80 || motionEvent.getAction() == 1) {
                if (this.windowHeight == 0) {
                    this.windowHeight = ScreenUtils.getScreenHeight(getContext());
                }
                int height2 = getHeight() - this.mMinTempValue;
                int i = this.windowHeight;
                if (height2 < i / 2) {
                    int i2 = (int) (i * GRAFFITI_ADD_FACTOR);
                    if (getHeight() < this.mGraffitiMaxHeight) {
                        if (this.mIsBottomDisplay) {
                            return;
                        }
                        int height3 = i2 + getHeight();
                        int i3 = this.mGraffitiMaxHeight;
                        if (height3 > i3) {
                            height3 = i3;
                        }
                        Logger.d("view increase newHeight = " + height3);
                        ViewGroup.LayoutParams layoutParams = getLayoutParams();
                        layoutParams.height = height3;
                        setLayoutParams(layoutParams);
                        EdgeLinesDragListener edgeLinesDragListener = this.mEdgeLinesDragListener;
                        if (edgeLinesDragListener != null) {
                            edgeLinesDragListener.onUpdateGraffitiSpanSize(getEmptyGraffitiSpan(), height3);
                            return;
                        }
                        return;
                    }
                    float bottomIncreaseOffsetYFromSpan = getBottomIncreaseOffsetYFromSpan() + i2;
                    Logger.d("canvas increase newIncreaseOffsetY = " + bottomIncreaseOffsetYFromSpan);
                    setBottomIncreaseOffsetYForSpan(bottomIncreaseOffsetYFromSpan, false);
                }
            }
        }
    }

    private boolean isDownInDrawGraffitiArea(MotionEvent motionEvent) {
        if (this.emptyGraffitiSpan == null) {
            return false;
        }
        float y = motionEvent.getY();
        return y > ((float) this.divisionViewHeight) && y < ((float) (getHeight() - this.divisionViewHeight));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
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
    @Override // com.lenovo.api.stylusdraw.view.DragScaleView
    public void edgeLineDisplay(boolean z, boolean z2) {
        ?? r4;
        if (FastClickUtil.isInTestState()) {
            super.edgeLineDisplay(true, true);
            return;
        }
        if (this.isAutoIncrease) {
            r4 = z2;
            r4 = 0;
        }
        r4 = z2;
        super.edgeLineDisplay(z, r4);
        if (this.mIsTopDisplay == z && this.mIsBottomDisplay == r4) {
            return;
        }
        this.mIsTopDisplay = z;
        this.mIsBottomDisplay = r4;
        Logger.i("edgeLineDisplay - isTopDisplay: " + z + " isBottomDisplay = " + ((boolean) r4));
        if (this.emptyGraffitiSpan != null) {
            if (z || r4 != 0) {
                Logger.d("edgeLineDisplay : save state into emptyGraffitiSpan");
                this.emptyGraffitiSpan.setIsTopLineDisplay(z ? 1 : 0);
                this.emptyGraffitiSpan.setIsBottomLineDisplay(r4);
                return;
            }
            m370lambda$onSizeChanged$0$comzuinotesmainwidgettuyaSdkCustomView();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: updateGraffitiContentHeightForSpan, reason: merged with bridge method [inline-methods] */
    public float m370lambda$onSizeChanged$0$comzuinotesmainwidgettuyaSdkCustomView() {
        float graffitiContentOffsetYFromSpan;
        DoodleInputView doodleInputView = getDoodleInputView();
        if (NoteGraffitiHelper.getInstance().isNullOrClose(doodleInputView)) {
            return 0.0f;
        }
        float fIntValue = ((Integer) doodleInputView.getBoxBorder().first).intValue();
        float fIntValue2 = ((Integer) doodleInputView.getBoxBorder().second).intValue();
        Logger.d("first = " + fIntValue + ", second = " + fIntValue2 + ", getGraffitiContentOffsetYFromSpan = " + getGraffitiContentOffsetYFromSpan());
        if (fIntValue < 0.0f && fIntValue2 < 0.0f) {
            graffitiContentOffsetYFromSpan = getGraffitiContentOffsetYFromSpan() - Math.abs(fIntValue2);
        } else {
            float graffitiContentOffsetYFromSpan2 = getGraffitiContentOffsetYFromSpan();
            graffitiContentOffsetYFromSpan = fIntValue2 + graffitiContentOffsetYFromSpan2;
        }
        if (graffitiContentOffsetYFromSpan > 0.0f) {
            Logger.d("set content height for span ====== " + graffitiContentOffsetYFromSpan);
            this.emptyGraffitiSpan.setGraffitiContentHeight(graffitiContentOffsetYFromSpan);
        }
        return graffitiContentOffsetYFromSpan;
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        Logger.i("params height = " + layoutParams.height + ", width = " + layoutParams.width);
        if (FastClickUtil.isInTestState() && getWidth() > 0) {
            edgeLineDisplay(true, true);
            layoutParams.height = getWidth() + (this.divisionViewHeight * 2);
            EmptyGraffitiSpan emptyGraffitiSpan = getEmptyGraffitiSpan();
            EdgeLinesDragListener edgeLinesDragListener = this.mEdgeLinesDragListener;
            if (edgeLinesDragListener != null && emptyGraffitiSpan != null) {
                edgeLinesDragListener.onUpdateGraffitiSpanSize(emptyGraffitiSpan, layoutParams.height);
            }
        } else if (layoutParams.height < getMinimumHeight()) {
            Logger.i("params height less than MinimumHeight(" + getMinimumHeight() + "), modify to minimum height.");
            layoutParams.height = getMinimumHeight();
        }
        super.setLayoutParams(layoutParams);
    }

    public void updateHeightForTest() {
        setAutoIncrease(false);
        setLayoutParams(getLayoutParams());
    }

    private void checkHeightForBottomLine() {
        if (this.emptyGraffitiSpan == null || NoteGraffitiHelper.getInstance().getMode() != NoteMode.PEN) {
            Logger.w("current mode is not pen or emptyGraffitiSpan is null");
            return;
        }
        Logger.d("checkHeightForBottomLine : getHeight = " + getHeight() + " , mGraffitiMaxHeight = " + this.mGraffitiMaxHeight);
        boolean zIsHeightMax = isHeightMax();
        if (zIsHeightMax) {
            this.isDragBottomLine = false;
        }
        if (this.isCurrentView && zIsHeightMax && this.emptyGraffitiSpan.getIsBottomLineDisplay() == 0) {
            Logger.d("checkHeightForBottomLine : height trigger bottom line display!");
            edgeLineDisplay(this.emptyGraffitiSpan.getIsTopLineDisplay() == 1, true);
        }
    }

    public void updateEdgeLineState(int i) {
        EmptyGraffitiSpan emptyGraffitiSpan = this.emptyGraffitiSpan;
        if (emptyGraffitiSpan == null) {
            return;
        }
        boolean z = true;
        this.isAutoIncrease = i == -2;
        boolean z2 = emptyGraffitiSpan.getIsTopLineDisplay() == 1;
        boolean z3 = this.emptyGraffitiSpan.getIsBottomLineDisplay() == 1;
        if (z2 || z3) {
            Logger.d("Last setting edge line status： " + this.emptyGraffitiSpan.getIsTopLineDisplay() + ", " + this.emptyGraffitiSpan.getIsBottomLineDisplay());
            if (i != -3) {
                if (i != -2) {
                    if (i != -1) {
                        Logger.e("locationType value is error!");
                        return;
                    }
                    boolean z4 = z2 ? false : z2;
                    if (!z3) {
                        z3 = true;
                    }
                    z = z4;
                } else if (z2) {
                }
            } else if (!z2 || !z3) {
                z3 = true;
            }
            z = z2;
        } else {
            Logger.d("init view edge line state...s");
            if (i == -2) {
                if (isHeightMax() && this.emptyGraffitiSpan.isMemoDataGraffiti() == 1) {
                    Logger.d("show bottom edge line for long graffiti...");
                }
            } else if (i == -1) {
                z3 = true;
                z = z2;
            } else if (i != -3) {
                Logger.e("Init locationType value is error!");
                return;
            }
            z3 = true;
        }
        edgeLineDisplay(z, z3);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Logger.d("SdkCustomView onTouchEvent ev.getAction()" + motionEvent.getAction());
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent) {
            requestDisallowInterceptTouchEvent(true);
        }
        if (motionEvent.getAction() == 3 || motionEvent.getAction() == 1) {
            requestDisallowInterceptTouchEvent(false);
        }
        return zOnTouchEvent;
    }

    public void setSdkTouchListener(View.OnTouchListener onTouchListener) {
        this.sdkTouchListener = onTouchListener;
    }

    public void setTouchCurrentCustomViewListener(TouchCurrentCustomViewListener touchCurrentCustomViewListener) {
        this.mTouchCurrentCustomViewListener = touchCurrentCustomViewListener;
    }

    public void setCreateNewGraffitiListener(CreateNewGraffitiListener createNewGraffitiListener) {
        this.mCreateNewGraffitiListener = createNewGraffitiListener;
    }

    public void updateNewGraffitiTool() {
        CreateNewGraffitiListener createNewGraffitiListener = this.mCreateNewGraffitiListener;
        if (createNewGraffitiListener != null) {
            createNewGraffitiListener.updateCurrentGraffitiTool(this);
        }
    }

    public EditorView getEditorView() {
        return (EditorView) findViewById(R.id.editor_view);
    }

    public void setAutoIncrease(boolean z) {
        this.isAutoIncrease = z;
    }

    public boolean isAutoIncrease() {
        return this.isAutoIncrease;
    }

    public void updateContentOffsetByDiff(float f) {
        Logger.i("contentOffsetY: " + getGraffitiContentOffsetYFromSpan() + "; diff: " + f);
        float graffitiContentOffsetYFromSpan = getGraffitiContentOffsetYFromSpan() + f;
        setGraffitiContentOffsetYForSpan(graffitiContentOffsetYFromSpan, false);
        clamView(graffitiContentOffsetYFromSpan);
    }

    public void updateHeightByDiff(int i) {
        Logger.i("diffHeight ::: " + i);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            int i2 = layoutParams.height + i;
            if (i2 > this.maxHeight) {
                this.mGraffitiMaxHeight = i2;
                setMaxHeight(i2);
                Logger.d("result height:: " + i2);
            }
            layoutParams.height = i2;
            setLayoutParams(layoutParams);
            this.isAdjustHeight = true;
        }
    }

    public void setEdgeLinesDragListener(EdgeLinesDragListener edgeLinesDragListener) {
        this.mEdgeLinesDragListener = edgeLinesDragListener;
    }

    public void setLineColor() {
        setLineColor(R.color.dynamic_u_color_accent1_600);
    }

    @Override // com.lenovo.api.stylusdraw.view.DoodleDragScaleView, com.lenovo.api.stylusdraw.view.DragScaleView
    protected void dragTop(float f, float f2, float f3) {
        Logger.i("dragTop::: height: " + f + "; offsetY: " + f2 + "; dy: " + f3);
        super.dragTop(f, f2, f3);
        EdgeLinesDragListener edgeLinesDragListener = this.mEdgeLinesDragListener;
        if (edgeLinesDragListener != null) {
            edgeLinesDragListener.onUpdateGraffitiSpanSize(getEmptyGraffitiSpan(), (int) f);
        }
    }

    @Override // com.lenovo.api.stylusdraw.view.DoodleDragScaleView, com.lenovo.api.stylusdraw.view.DragScaleView
    protected void dragBottom(float f, float f2, float f3) {
        Logger.i("dragBottom:::::: offsetY: " + f2 + "; height: " + f + "; dy: " + f3);
        super.dragBottom(f, f2, f3);
        EdgeLinesDragListener edgeLinesDragListener = this.mEdgeLinesDragListener;
        if (edgeLinesDragListener != null) {
            edgeLinesDragListener.onUpdateGraffitiSpanSize(getEmptyGraffitiSpan(), (int) f);
        }
        draggedBottomLine();
    }

    @Override // com.lenovo.api.stylusdraw.view.DoodleDragScaleView, com.lenovo.api.stylusdraw.view.DragScaleView
    protected void upwardOffset(float f, float f2) {
        Logger.i("upwardOffset: " + f + "; dy: " + f2);
        super.upwardOffset(f, f2);
        if (getHeight() >= this.mGraffitiMaxHeight) {
            updateBottomIncreaseOffsetY(f);
        }
        setGraffitiContentOffsetYForSpan(f, false);
        Logger.d("topLineOffsetY: " + getGraffitiTopLineOffsetYFromSpan());
        setGraffitiTopLineOffsetYForSpan(f, false);
        EdgeLinesDragListener edgeLinesDragListener = this.mEdgeLinesDragListener;
        if (edgeLinesDragListener != null) {
            edgeLinesDragListener.onDragTopLine(f2);
        }
    }

    @Override // com.lenovo.api.stylusdraw.view.DoodleDragScaleView, com.lenovo.api.stylusdraw.view.DragScaleView
    protected void downwardOffset(float f, float f2) {
        Logger.i("downwardOffset: " + f + "; dy: " + f2);
        super.downwardOffset(f, f2);
        updateBottomIncreaseOffsetY(f);
        setGraffitiContentOffsetYForSpan(f, false);
        draggedBottomLine();
        EdgeLinesDragListener edgeLinesDragListener = this.mEdgeLinesDragListener;
        if (edgeLinesDragListener != null) {
            edgeLinesDragListener.onDragBottomLine(f2);
        }
    }

    @Override // com.lenovo.api.stylusdraw.view.DoodleDragScaleView, com.lenovo.api.stylusdraw.view.DragScaleView
    public void showPosition(int i, int i2) {
        super.showPosition(i, i2);
        NoteGraffitiHelper.getInstance().refreshOpenedGraffitiViewLocation();
    }

    @Override // com.lenovo.api.stylusdraw.view.DragScaleView, android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        View.OnTouchListener onTouchListener = this.mOnTouchListener;
        if (onTouchListener != null) {
            onTouchListener.onTouch(view, motionEvent);
        }
        return super.onTouch(view, motionEvent);
    }

    public boolean isPainting() {
        return this.isPainting;
    }

    public void setHasSaved(boolean z) {
        this.mHasSaved = z;
    }

    public void setIsNotUpdateHeight(boolean z) {
        this.mIsNotUpdateHeight = z;
    }

    public void addOnTouchListener(View.OnTouchListener onTouchListener) {
        this.mOnTouchListener = onTouchListener;
    }

    public void setEngine(EngineImplProxy engineImplProxy) {
        this.engineImplProxyWeakReference = new WeakReference<>(engineImplProxy);
    }

    public EngineImplProxy getEngine() {
        return this.engineImplProxyWeakReference.get();
    }

    public void clamView(float f) {
        DoodleInputView doodleInputView = getDoodleInputView();
        if (NoteGraffitiHelper.getInstance().isNullOrClose(doodleInputView)) {
            return;
        }
        doodleInputView.clampView(f);
    }

    public boolean isCanSaveGraffiti() {
        return !this.isPainting;
    }

    private void updateBottomIncreaseOffsetY(float f) {
        float graffitiContentOffsetYFromSpan = f - getGraffitiContentOffsetYFromSpan();
        float bottomIncreaseOffsetYFromSpan = getBottomIncreaseOffsetYFromSpan() - graffitiContentOffsetYFromSpan;
        Logger.d("newBottomOffsetY: " + bottomIncreaseOffsetYFromSpan);
        setBottomIncreaseOffsetYForSpan(bottomIncreaseOffsetYFromSpan, graffitiContentOffsetYFromSpan == 0.0f);
    }

    @Override // androidx.core.view.NestedScrollingChild3
    public void dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        this.childHelper.dispatchNestedScroll(i, i2, i3, i4, iArr, i5, iArr2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean startNestedScroll(int i, int i2) {
        return this.childHelper.startNestedScroll(i, i2);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public void stopNestedScroll(int i) {
        this.childHelper.stopNestedScroll(i);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean hasNestedScrollingParent(int i) {
        return this.childHelper.hasNestedScrollingParent(i);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr, int i5) {
        return this.childHelper.dispatchNestedScroll(i, i2, i3, i4, iArr, i5);
    }

    @Override // androidx.core.view.NestedScrollingChild2
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        Logger.i("dispatchNestedPreScroll");
        return this.childHelper.dispatchNestedPreScroll(i, i2, iArr, iArr2, i3);
    }

    public void setScrollUpContentHeight(int i) {
        EmptyGraffitiSpan emptyGraffitiSpan = this.emptyGraffitiSpan;
        if (emptyGraffitiSpan != null) {
            emptyGraffitiSpan.setScrollUpContentHeight(i);
        }
    }

    public int getScrollUpContentHeight() {
        EmptyGraffitiSpan emptyGraffitiSpan = this.emptyGraffitiSpan;
        if (emptyGraffitiSpan != null) {
            return emptyGraffitiSpan.getScrollUpContentHeight();
        }
        return 0;
    }

    public void setScrollDownContentHeight(int i) {
        EmptyGraffitiSpan emptyGraffitiSpan = this.emptyGraffitiSpan;
        if (emptyGraffitiSpan != null) {
            emptyGraffitiSpan.setScrollDownContentHeight(i);
        }
    }

    public int getScrollDownContentHeight() {
        EmptyGraffitiSpan emptyGraffitiSpan = this.emptyGraffitiSpan;
        if (emptyGraffitiSpan != null) {
            return emptyGraffitiSpan.getScrollDownContentHeight();
        }
        return 0;
    }

    public void setOnContentScrollListener(OnContentScrollListener onContentScrollListener) {
        this.mOnContentScrollListener = onContentScrollListener;
    }

    public IEditorStateListener getEditorStateListener() {
        return this.editorStateListener;
    }

    public void setEditorStateListener(IEditorStateListener iEditorStateListener) {
        this.editorStateListener = iEditorStateListener;
    }

    private float getRealGraffitiContentHeightFromDoodleEditor() {
        float f;
        DoodleInputView doodleInputView = getDoodleInputView();
        float fIntValue = 0.0f;
        if (NoteGraffitiHelper.getInstance().isNullOrClose(doodleInputView)) {
            return 0.0f;
        }
        if (doodleInputView != null) {
            float fIntValue2 = ((Integer) doodleInputView.getBoxBorder().first).intValue();
            fIntValue = ((Integer) doodleInputView.getBoxBorder().second).intValue();
            f = fIntValue2;
        } else {
            f = 0.0f;
        }
        float fAbs = Math.abs(fIntValue);
        float fAbs2 = Math.abs(f);
        Logger.w("toTop: " + fAbs2 + "; toBottom: " + fAbs + "; originTop: " + f + "; oroginBottom: " + fIntValue);
        return fAbs + fAbs2;
    }

    public float getGraffitiContentTop() {
        DoodleInputView doodleInputView = getDoodleInputView();
        float fIntValue = !NoteGraffitiHelper.getInstance().isNullOrClose(doodleInputView) ? ((Integer) doodleInputView.getBoxBorder().first).intValue() : 0.0f;
        Logger.d("getGraffitiContentTop: " + fIntValue);
        return fIntValue;
    }

    public boolean isTopDisplay() {
        return this.mIsTopDisplay;
    }

    public boolean isIsBottomDisplay() {
        return this.mIsBottomDisplay;
    }

    public int getMarginTop() {
        return ((ViewGroup.MarginLayoutParams) getLayoutParams()).topMargin;
    }

    private void setContentHeightForSpan(float f) {
        Logger.i("setContentHeight   height: " + f);
        EmptyGraffitiSpan emptyGraffitiSpan = this.emptyGraffitiSpan;
        if (emptyGraffitiSpan != null) {
            emptyGraffitiSpan.setGraffitiContentHeight(f);
        }
    }

    private float getGraffitiContentHeight() {
        EmptyGraffitiSpan emptyGraffitiSpan = this.emptyGraffitiSpan;
        if (emptyGraffitiSpan != null) {
            return emptyGraffitiSpan.getGraffitiContentHeight();
        }
        return 0.0f;
    }

    private boolean isHeightMax() {
        return this.mGraffitiMaxHeight - getHeight() < 3;
    }

    private void draggedBottomLine() {
        if (isHeightMax()) {
            return;
        }
        this.isDragBottomLine = true;
        setContentHeightForSpan(0.0f);
    }

    public void unUsingForSpan() {
        EmptyGraffitiSpan emptyGraffitiSpan = this.emptyGraffitiSpan;
        if (emptyGraffitiSpan != null) {
            emptyGraffitiSpan.setInUsing(false);
        }
    }

    private void checkEditViewHeightIsRight() {
        EditorView editorView = getEditorView();
        if (editorView == null || editorView.getLayoutParams() == null || editorView.getLayoutParams().height == -1) {
            return;
        }
        Logger.i("EditorView height is error, should update right");
        ViewGroup.LayoutParams layoutParams = editorView.getLayoutParams();
        layoutParams.height = -1;
        editorView.setLayoutParams(layoutParams);
    }

    public void setIsCurSdkCustomView(boolean z) {
        this.isCurrentView = z;
    }

    public void enableHardwareType(boolean z) {
        if (z) {
            getDoodleInputView().getDrawingEditorView().setLayerType(2, null);
            getDoodleInputView().getLayerView().setLayerType(2, null);
        } else {
            getDoodleInputView().getDrawingEditorView().setLayerType(1, null);
            getDoodleInputView().getLayerView().setLayerType(1, null);
        }
    }
}
