package com.zui.notes.main.widget.rich;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import com.zui.notes.main.R;
import com.zui.notes.main.edit.NoteMode;
import com.zui.notes.main.ui.viewmodel.NoteGraffitiHelper;
import com.zui.notes.main.utils.FloatingViewUtils;
import com.zui.notes.main.utils.ImeUtilsKt;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.main.widget.tuya.SdkCustomView;
import com.zui.notes.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class RichScrollView extends NestedScrollView {
    private static final int DELAY_GRAFFITI_HEIGHT_MILLS = 35;
    private static final int DELAY_MILLS = 5;
    private static final int MSG_ADJUST_GRAFFITI_HEIGHT = 2;
    private static final int MSG_RESUME_GRAFFITI_HEIGHT = 3;
    private static final int MSG_SCROLL = 1;
    private static final int SCROLL_STATE_FLING = 2;
    private static final int SCROLL_STATE_IDLE = 0;
    private static final int SCROLL_STATE_SCROLLING = 1;
    private int currentScrollY;
    private final int[] graffitiLocation;
    private boolean isAdjustGraffitiHeight;
    private boolean isDownInGraffiti;
    private boolean isOrientationChanged;
    private boolean isToPen;
    RichBackgroundView mBackgroundView;
    boolean mCanTouchGraffiti;
    private int mCurrState;
    SdkCustomView mGraffitiView;
    private final Handler mHandler;
    private boolean mIsTouched;
    NotesEditText mNotesEditText;
    private OnScrollListener mOnScrollListener;
    private int mState;
    private float preDownY;
    private final int[] scrollLocation;
    private boolean touchByStylusNotOnGraffiti;
    private boolean touchOnGraffiti;
    private boolean transformedTouchPointInView;

    public interface OnScrollListener {
        void onScroll(RichScrollView richScrollView, boolean z, int i, int i2, int i3, int i4);

        void onScrollStateChanged(RichScrollView richScrollView, int i);
    }

    public RichScrollView(Context context) {
        super(context);
        this.isDownInGraffiti = false;
        this.scrollLocation = new int[2];
        this.graffitiLocation = new int[2];
        this.mIsTouched = false;
        this.mCurrState = 0;
        this.mState = 0;
        this.mHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.zui.notes.main.widget.rich.RichScrollView.1
            private int mLastY = Integer.MIN_VALUE;

            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what == 1) {
                    int scrollY = RichScrollView.this.getScrollY();
                    if (!RichScrollView.this.mIsTouched && this.mLastY == scrollY) {
                        this.mLastY = Integer.MIN_VALUE;
                        RichScrollView.this.setScrollState(0);
                    } else {
                        this.mLastY = scrollY;
                        RichScrollView.this.resetMsg();
                    }
                    return true;
                }
                if (message.what == 2) {
                    if (ImeUtilsKt.hasIme(RichScrollView.this) && ImeUtilsKt.getImeHeight(RichScrollView.this) != 0) {
                        RichScrollView.this.mHandler.sendEmptyMessageDelayed(2, 35L);
                    } else {
                        RichScrollView.this.adjustGraffitiHeight();
                    }
                } else if (message.what == 3) {
                    if (RichScrollView.this.mHandler.hasMessages(2)) {
                        RichScrollView.this.mHandler.sendEmptyMessageDelayed(3, 35L);
                    } else {
                        RichScrollView.this.resumeGraffitiHeight();
                    }
                }
                return false;
            }
        });
        this.mCanTouchGraffiti = true;
        this.transformedTouchPointInView = false;
        this.touchOnGraffiti = false;
        this.touchByStylusNotOnGraffiti = false;
    }

    public RichScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.isDownInGraffiti = false;
        this.scrollLocation = new int[2];
        this.graffitiLocation = new int[2];
        this.mIsTouched = false;
        this.mCurrState = 0;
        this.mState = 0;
        this.mHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.zui.notes.main.widget.rich.RichScrollView.1
            private int mLastY = Integer.MIN_VALUE;

            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what == 1) {
                    int scrollY = RichScrollView.this.getScrollY();
                    if (!RichScrollView.this.mIsTouched && this.mLastY == scrollY) {
                        this.mLastY = Integer.MIN_VALUE;
                        RichScrollView.this.setScrollState(0);
                    } else {
                        this.mLastY = scrollY;
                        RichScrollView.this.resetMsg();
                    }
                    return true;
                }
                if (message.what == 2) {
                    if (ImeUtilsKt.hasIme(RichScrollView.this) && ImeUtilsKt.getImeHeight(RichScrollView.this) != 0) {
                        RichScrollView.this.mHandler.sendEmptyMessageDelayed(2, 35L);
                    } else {
                        RichScrollView.this.adjustGraffitiHeight();
                    }
                } else if (message.what == 3) {
                    if (RichScrollView.this.mHandler.hasMessages(2)) {
                        RichScrollView.this.mHandler.sendEmptyMessageDelayed(3, 35L);
                    } else {
                        RichScrollView.this.resumeGraffitiHeight();
                    }
                }
                return false;
            }
        });
        this.mCanTouchGraffiti = true;
        this.transformedTouchPointInView = false;
        this.touchOnGraffiti = false;
        this.touchByStylusNotOnGraffiti = false;
    }

    public RichScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.isDownInGraffiti = false;
        this.scrollLocation = new int[2];
        this.graffitiLocation = new int[2];
        this.mIsTouched = false;
        this.mCurrState = 0;
        this.mState = 0;
        this.mHandler = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.zui.notes.main.widget.rich.RichScrollView.1
            private int mLastY = Integer.MIN_VALUE;

            @Override // android.os.Handler.Callback
            public boolean handleMessage(Message message) {
                if (message.what == 1) {
                    int scrollY = RichScrollView.this.getScrollY();
                    if (!RichScrollView.this.mIsTouched && this.mLastY == scrollY) {
                        this.mLastY = Integer.MIN_VALUE;
                        RichScrollView.this.setScrollState(0);
                    } else {
                        this.mLastY = scrollY;
                        RichScrollView.this.resetMsg();
                    }
                    return true;
                }
                if (message.what == 2) {
                    if (ImeUtilsKt.hasIme(RichScrollView.this) && ImeUtilsKt.getImeHeight(RichScrollView.this) != 0) {
                        RichScrollView.this.mHandler.sendEmptyMessageDelayed(2, 35L);
                    } else {
                        RichScrollView.this.adjustGraffitiHeight();
                    }
                } else if (message.what == 3) {
                    if (RichScrollView.this.mHandler.hasMessages(2)) {
                        RichScrollView.this.mHandler.sendEmptyMessageDelayed(3, 35L);
                    } else {
                        RichScrollView.this.resumeGraffitiHeight();
                    }
                }
                return false;
            }
        });
        this.mCanTouchGraffiti = true;
        this.transformedTouchPointInView = false;
        this.touchOnGraffiti = false;
        this.touchByStylusNotOnGraffiti = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetMsg() {
        this.mHandler.removeMessages(1);
        this.mHandler.sendEmptyMessageDelayed(1, 5L);
    }

    public void setOnScrollListener(OnScrollListener onScrollListener) {
        this.mOnScrollListener = onScrollListener;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mNotesEditText = (NotesEditText) findViewById(R.id.edit_content);
        this.mBackgroundView = (RichBackgroundView) findViewById(R.id.rl_container);
        setOnScrollListener(new OnScrollListener() { // from class: com.zui.notes.main.widget.rich.RichScrollView.2
            @Override // com.zui.notes.main.widget.rich.RichScrollView.OnScrollListener
            public void onScrollStateChanged(RichScrollView richScrollView, int i) {
                Logger.d("onScrollStateChanged state: " + i);
                RichScrollView.this.mState = i;
                if (RichScrollView.this.mState == 0) {
                    Logger.i("onScrollStateChanged openLocalVisibleGraffitiSpan.");
                    NoteGraffitiHelper.getInstance().openLocalVisibleGraffitiSpan();
                }
            }

            @Override // com.zui.notes.main.widget.rich.RichScrollView.OnScrollListener
            public void onScroll(RichScrollView richScrollView, boolean z, int i, int i2, int i3, int i4) {
                Logger.d("onScrollStateChanged y : " + i2 + "  oldy : " + i4);
            }
        });
    }

    public void setTouchGraffiti(boolean z) {
        this.mCanTouchGraffiti = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        Logger.i("dispatchTouchEvent::: " + motionEvent.getActionMasked());
        if (motionEvent.getAction() == 1) {
            Logger.i("setScrollY: " + this.currentScrollY);
            this.currentScrollY = getScrollY();
        }
        if (motionEvent.getToolType(0) == 0 && isDownInShowingGraffiti(motionEvent)) {
            Logger.w("dispatchTouchEvent::: MotionEvent.TOOL_TYPE_UNKNOWN return");
            return true;
        }
        handleEvent(motionEvent);
        if (this.mState != 0 && motionEvent.getAction() == 0) {
            Logger.d("stop fling state");
            smoothScrollBy(0, 0);
            return true;
        }
        boolean zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        if (motionEvent.getAction() == 0) {
            boolean zIsDownInShowingGraffiti = isDownInShowingGraffiti(motionEvent);
            Logger.i("in GraffitiView:: " + zIsDownInShowingGraffiti);
            if (zIsDownInShowingGraffiti && this.isToPen) {
                if (ImeUtilsKt.hasIme(this) && ImeUtilsKt.getImeHeight(this) != 0) {
                    this.mHandler.sendEmptyMessageDelayed(2, 35L);
                } else {
                    adjustGraffitiHeight();
                }
                this.isToPen = false;
            }
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (this.mHandler.hasMessages(2)) {
                this.mHandler.sendEmptyMessageDelayed(3, 35L);
            } else {
                resumeGraffitiHeight();
            }
        }
        return zDispatchTouchEvent;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void computeScroll() {
        NotesEditText notesEditText = this.mNotesEditText;
        if (notesEditText == null || notesEditText.needScrollState()) {
            super.computeScroll();
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        NotesEditText notesEditText;
        Logger.d("RichScrollView onInterceptTouchEvent ev.getAction()" + motionEvent.getActionMasked());
        motionEvent.getX();
        motionEvent.getY();
        boolean z = motionEvent.getToolType(0) == 2;
        if (z && (notesEditText = this.mNotesEditText) != null && notesEditText.getMode() == NoteMode.T_MODE) {
            Logger.d("T_MODE RichScrollView there is no need to intercept events");
            return false;
        }
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (motionEvent.getPointerCount() >= 2) {
            Logger.i("point more than 2");
            this.transformedTouchPointInView = false;
            return true;
        }
        Logger.d("mIsBeingDragged:: " + zOnInterceptTouchEvent);
        if (zOnInterceptTouchEvent && filterMode()) {
            Logger.i("beingDragged intercept!!!!!!");
            return true;
        }
        if (motionEvent.getAction() == 0) {
            this.transformedTouchPointInView = isDownInShowingGraffiti(motionEvent);
            if (motionEvent.getAction() == 0) {
                this.isDownInGraffiti = this.transformedTouchPointInView;
            }
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.transformedTouchPointInView = false;
            this.isDownInGraffiti = false;
        }
        this.touchOnGraffiti = (z || this.mCanTouchGraffiti) && this.transformedTouchPointInView;
        this.touchByStylusNotOnGraffiti = (!z || this.isDownInGraffiti || FloatingViewUtils.getInstance().getFloatView() == null) ? false : true;
        Logger.d("richScrollView filterPenAndEditMode:" + filterPenAndEditMode() + " touchByStylusNotOnGraffiti:" + this.touchByStylusNotOnGraffiti);
        if (filterPenAndEditMode() && this.touchByStylusNotOnGraffiti) {
            Logger.d("don't allow pen to scroll because pen toolbar show now!");
            return false;
        }
        if (this.touchOnGraffiti) {
            Logger.d("RichScrollView onInterceptTouchEvent 11 false");
            return false;
        }
        if (this.mBackgroundView.isTouchInGraffitiView()) {
            return false;
        }
        if (this.transformedTouchPointInView) {
            Logger.i("RichScrollView onInterceptTouchEvent 22 true");
            return true;
        }
        Logger.d("last .... mIsBeingDragged::::: " + zOnInterceptTouchEvent + "; isDownInGraffiti : " + this.isDownInGraffiti);
        if (zOnInterceptTouchEvent && this.isDownInGraffiti) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(1);
            this.mGraffitiView.dispatchTouchEvent(motionEventObtain);
            this.isDownInGraffiti = false;
        }
        return zOnInterceptTouchEvent;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.isOrientationChanged || getScrollY() == this.currentScrollY) {
            return;
        }
        Logger.i("scrollY: " + getScrollX() + "; to resume scrollY: " + this.currentScrollY);
        scrollTo(getScrollX(), this.currentScrollY);
        this.isOrientationChanged = false;
    }

    public void setOrientationChanged(boolean z) {
        this.isOrientationChanged = z;
    }

    public boolean isTouchingOnGraffiti() {
        return this.touchOnGraffiti;
    }

    public void setToPen(boolean z) {
        this.isToPen = z;
    }

    private boolean isDownInShowingGraffiti(MotionEvent motionEvent) {
        SdkCustomView sdkCustomView = this.mGraffitiView;
        return sdkCustomView != null && sdkCustomView.getVisibility() == 0 && RichUtils.INSTANCE.isTransformedTouchPointInView(this, motionEvent.getX(), motionEvent.getY(), this.mGraffitiView);
    }

    private boolean filterMode() {
        NotesEditText notesEditText = this.mNotesEditText;
        if (notesEditText == null) {
            return true;
        }
        return (notesEditText.getMode() == NoteMode.PEN || this.mNotesEditText.getMode() == NoteMode.EDIT) ? false : true;
    }

    private boolean filterPenAndEditMode() {
        NotesEditText notesEditText = this.mNotesEditText;
        return notesEditText == null || notesEditText.getMode() == NoteMode.PEN;
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent2
    public void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        if (this.mGraffitiView == null) {
            Logger.e("graffitiView is null.");
            return;
        }
        if (i2 > 0 && isGraffitiDisableScroll()) {
            Logger.d("cannot scroll.....");
            iArr[1] = i2;
            return;
        }
        Logger.d("onNestedPreScroll mGraffitiView=" + this.mGraffitiView.getEmptyGraffitiSpan().getPartId());
        getLocationInWindow(this.scrollLocation);
        this.mGraffitiView.getLocationInWindow(this.graffitiLocation);
        int i4 = this.scrollLocation[1];
        int i5 = this.graffitiLocation[1];
        Logger.d("topScroll:: " + i4 + "; topGraffiti:: " + i5 + "; graffitiHeight: " + this.mGraffitiView.getHeight() + "; scrollHeight: " + getHeight() + "; divisionViewHeight: " + this.mGraffitiView.divisionViewHeight);
        boolean z = i2 > 0 && (i5 > i4 - this.mGraffitiView.divisionViewHeight || this.mGraffitiView.isInBottom());
        boolean z2 = i2 < 0 && (this.mGraffitiView.getHeight() + i5 < (getHeight() + i4) + this.mGraffitiView.divisionViewHeight || this.mGraffitiView.isInTop());
        Logger.i("onNestedPreScroll isUpScroll: " + z + "; isDownScroll: " + z2);
        SdkCustomView sdkCustomView = this.mGraffitiView;
        sdkCustomView.setScrollUpContentHeight(i5 - (i4 - sdkCustomView.divisionViewHeight));
        SdkCustomView sdkCustomView2 = this.mGraffitiView;
        sdkCustomView2.setScrollDownContentHeight((sdkCustomView2.getHeight() + i5) - ((getHeight() + i4) + this.mGraffitiView.divisionViewHeight));
        if (z || z2) {
            Logger.d("scrollView to scrollBy, dy: " + i2);
            this.mNotesEditText.clearFocusWhenOutVisible();
            if (i2 > 0) {
                if (!this.mGraffitiView.isInBottom() && i2 > i5 - (i4 - this.mGraffitiView.divisionViewHeight)) {
                    iArr[1] = i5 - (i4 - this.mGraffitiView.divisionViewHeight);
                } else {
                    iArr[1] = i2;
                    if (this.mNotesEditText.getMode() == NoteMode.PEN && this.mGraffitiView.isAutoIncrease() && i5 - (i4 - this.mGraffitiView.divisionViewHeight) <= 0) {
                        Logger.i("already in bottom.");
                        return;
                    }
                }
            } else if (!this.mGraffitiView.isInTop() && i2 < (this.mGraffitiView.getHeight() + i5) - ((getHeight() + i4) + this.mGraffitiView.divisionViewHeight)) {
                iArr[1] = (i5 + this.mGraffitiView.getHeight()) - ((i4 + getHeight()) + this.mGraffitiView.divisionViewHeight);
            } else {
                iArr[1] = i2;
            }
            Logger.d("calculate consumed = " + iArr[1]);
            scrollBy(0, iArr[1]);
        }
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent2
    public void onStopNestedScroll(View view, int i) {
        super.onStopNestedScroll(view, i);
        Logger.d("onStopNestedScroll");
        setScrollState(0);
    }

    @Override // androidx.core.widget.NestedScrollView
    public void fling(int i) {
        Logger.d("fling state, velocityY: " + i);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Logger.d("RichScrollView onTouchEvent ev.getAction()" + motionEvent.getAction() + "___mNotesEditText:" + this.mNotesEditText.isFocusableInTouchMode());
        try {
            if (motionEvent.getAction() == 0) {
                this.preDownY = motionEvent.getY();
            } else {
                int y = (int) (motionEvent.getY() - this.preDownY);
                this.preDownY = motionEvent.getY();
                if (y > 0 && isGraffitiDisableScroll()) {
                    Logger.d("last graffitiView end stop scroll.");
                    return true;
                }
            }
            return super.onTouchEvent(motionEvent);
        } catch (Exception e) {
            Logger.e(e);
            return false;
        }
    }

    private boolean isGraffitiDisableScroll() {
        if (this.mGraffitiView == null || this.mNotesEditText == null) {
            return false;
        }
        return this.mNotesEditText.getMode() == NoteMode.PEN && this.mGraffitiView.isAutoIncrease() && this.mGraffitiView.isInBottom() && (getDiffBottom() >= 0);
    }

    public void adjustGraffitiHeight() {
        NotesEditText notesEditText;
        Logger.i("adjustGraffitiHeight");
        SdkCustomView sdkCustomView = this.mGraffitiView;
        if (sdkCustomView == null || !sdkCustomView.isAutoIncrease() || (notesEditText = this.mNotesEditText) == null || notesEditText.getMode() != NoteMode.PEN) {
            return;
        }
        int diffBottom = getDiffBottom();
        if (getDiffBottom() > 0) {
            this.mGraffitiView.updateHeightByDiff(diffBottom);
            this.isAdjustGraffitiHeight = true;
        }
    }

    private int getDiffBottom() {
        getLocationInWindow(this.scrollLocation);
        this.mGraffitiView.getLocationInWindow(this.graffitiLocation);
        int i = this.scrollLocation[1];
        int height = this.graffitiLocation[1] + this.mGraffitiView.getHeight();
        int height2 = i + getHeight() + this.mGraffitiView.divisionViewHeight;
        Logger.i("graffitiBottom: " + height + "; scrollBottom:: " + height2 + "; diffY: " + (height - height2));
        return height2 - height;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resumeGraffitiHeight() {
        SdkCustomView sdkCustomView;
        NotesEditText notesEditText;
        Logger.i("resumeGraffitiHeight...");
        if (this.isAdjustGraffitiHeight && (sdkCustomView = this.mGraffitiView) != null && sdkCustomView.isAutoIncrease() && (notesEditText = this.mNotesEditText) != null && notesEditText.getMode() == NoteMode.PEN) {
            this.isAdjustGraffitiHeight = false;
            int iResumeViewHeight = this.mGraffitiView.resumeViewHeight();
            if (iResumeViewHeight > 0) {
                this.mGraffitiView.updateContentOffsetByDiff(iResumeViewHeight);
                scrollTo(getScrollX(), getScrollY() - iResumeViewHeight);
            }
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (this.mIsTouched) {
            setScrollState(1);
        } else {
            setScrollState(2);
            resetMsg();
        }
        OnScrollListener onScrollListener = this.mOnScrollListener;
        if (onScrollListener != null) {
            onScrollListener.onScroll(this, this.mIsTouched, i, i2, i3, i4);
        }
    }

    private void handleEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            Logger.d("handleEvent: DOWN, PointerCount: " + motionEvent.getPointerCount());
            this.mIsTouched = true;
        } else if (action == 1 || action == 3) {
            this.mIsTouched = false;
            resetMsg();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setScrollState(int i) {
        if (this.mCurrState != i) {
            this.mCurrState = i;
            OnScrollListener onScrollListener = this.mOnScrollListener;
            if (onScrollListener != null) {
                onScrollListener.onScrollStateChanged(this, i);
            }
        }
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        SdkCustomView sdkCustomView;
        super.onSizeChanged(i, i2, i3, i4);
        Logger.d("newW = " + i + ", newH = " + i2);
        Logger.d("oldW = " + i3 + ", oldH = " + i4);
        if (i != i3) {
            Logger.d("sync view size to helper...");
            NoteGraffitiHelper.getInstance().syncScrollViewSize(i3, i4, i, i2);
            if (i3 == 0 || (sdkCustomView = this.mGraffitiView) == null) {
                return;
            }
            sdkCustomView.setOrientationOrSizeChanged(true);
        }
    }

    public void setCustomView(SdkCustomView sdkCustomView) {
        this.mGraffitiView = sdkCustomView;
        this.isAdjustGraffitiHeight = false;
    }

    public SdkCustomView getCustomView() {
        return this.mGraffitiView;
    }

    public void setCurrentScrollY(int i) {
        this.currentScrollY = i;
    }
}
