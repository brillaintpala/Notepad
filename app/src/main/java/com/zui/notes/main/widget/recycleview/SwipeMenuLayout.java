package com.zui.notes.main.widget.recycleview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import androidx.core.view.ViewCompat;
import com.zui.notes.main.R;

/* JADX INFO: loaded from: classes2.dex */
public class SwipeMenuLayout extends FrameLayout implements SwipeSwitch, View.OnClickListener, View.OnLongClickListener {
    public static final int DEFAULT_SCROLLER_DURATION = 200;
    private CheckBox mCheckBox;
    private ViewGroup mCheckContainerView;
    private int mCheckContainerViewId;
    private int mCheckViewId;
    private View mContentView;
    private int mContentViewId;
    private int mDownX;
    private int mDownY;
    private boolean mDragging;
    private int mLastX;
    private int mLastY;
    private int mLeftViewId;
    private SwipeMenuAdapter.OnItemListener mOnItemListener;
    private float mOpenPercent;
    private int mPosition;
    private int mRightViewId;
    private int mScaledMaximumFlingVelocity;
    private int mScaledMinimumFlingVelocity;
    private int mScaledTouchSlop;
    private OverScroller mScroller;
    private int mScrollerDuration;
    private boolean mShouldResetSwipe;
    private SwipeHorizontal mSwipeHorizontalCurrent;
    private SwipeHorizontalLeft mSwipeHorizontalLeft;
    private SwipeHorizontalRight mSwipeHorizontalRight;
    private VelocityTracker mVelocityTracker;

    public SwipeMenuLayout(Context context) {
        this(context, null);
    }

    public SwipeMenuLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SwipeMenuLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mLeftViewId = 0;
        this.mRightViewId = 0;
        this.mContentViewId = 0;
        this.mCheckContainerViewId = 0;
        this.mCheckViewId = 0;
        this.mScrollerDuration = 200;
        this.mOpenPercent = 0.5f;
        this.mDragging = false;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.SwipeMenuLayout);
        this.mLeftViewId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SwipeMenuLayout_leftViewId, this.mLeftViewId);
        this.mRightViewId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SwipeMenuLayout_rightViewId, this.mRightViewId);
        this.mContentViewId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SwipeMenuLayout_contentViewId, this.mContentViewId);
        this.mCheckContainerViewId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SwipeMenuLayout_checkContainerViewId, this.mCheckContainerViewId);
        this.mCheckViewId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.SwipeMenuLayout_checkViewId, this.mCheckViewId);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.mScaledTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mScaledMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.mScaledMinimumFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        this.mScroller = new OverScroller(getContext());
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        int i = this.mContentViewId;
        if (i != 0 && this.mContentView == null) {
            this.mContentView = findViewById(i);
        }
        int i2 = this.mRightViewId;
        if (i2 != 0 && this.mSwipeHorizontalRight == null) {
            this.mSwipeHorizontalRight = new SwipeHorizontalRight(findViewById(i2));
        }
        int i3 = this.mLeftViewId;
        if (i3 != 0 && this.mSwipeHorizontalLeft == null) {
            this.mSwipeHorizontalLeft = new SwipeHorizontalLeft(findViewById(i3));
        }
        int i4 = this.mCheckContainerViewId;
        if (i4 != 0 && this.mCheckContainerView == null) {
            this.mCheckContainerView = (ViewGroup) findViewById(i4);
        }
        int i5 = this.mCheckViewId;
        if (i5 != 0 && this.mCheckBox == null) {
            this.mCheckBox = (CheckBox) findViewById(i5);
        }
        setOnClickListener(this);
        setOnLongClickListener(this);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        View view = this.mContentView;
        if (view != null) {
            int measuredWidthAndState = view.getMeasuredWidthAndState();
            int measuredHeightAndState = this.mContentView.getMeasuredHeightAndState();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mContentView.getLayoutParams();
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop() + layoutParams.topMargin;
            this.mContentView.layout(paddingLeft, paddingTop, measuredWidthAndState + paddingLeft, measuredHeightAndState + paddingTop);
        }
        SwipeHorizontalRight swipeHorizontalRight = this.mSwipeHorizontalRight;
        if (swipeHorizontalRight != null) {
            View menuView = swipeHorizontalRight.getMenuView();
            int measuredWidthAndState2 = menuView.getMeasuredWidthAndState();
            int measuredHeightAndState2 = menuView.getMeasuredHeightAndState();
            int paddingTop2 = getPaddingTop() + ((FrameLayout.LayoutParams) menuView.getLayoutParams()).topMargin;
            int measuredWidthAndState3 = getMeasuredWidthAndState();
            menuView.layout(measuredWidthAndState3, paddingTop2, measuredWidthAndState2 + measuredWidthAndState3, measuredHeightAndState2 + paddingTop2);
        }
        SwipeHorizontalLeft swipeHorizontalLeft = this.mSwipeHorizontalLeft;
        if (swipeHorizontalLeft != null) {
            View menuView2 = swipeHorizontalLeft.getMenuView();
            int measuredWidthAndState4 = menuView2.getMeasuredWidthAndState();
            int measuredHeightAndState3 = menuView2.getMeasuredHeightAndState();
            int paddingTop3 = getPaddingTop() + ((FrameLayout.LayoutParams) menuView2.getLayoutParams()).topMargin;
            menuView2.layout(-measuredWidthAndState4, paddingTop3, 0, measuredHeightAndState3 + paddingTop3);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (java.lang.Math.abs(r0) > java.lang.Math.abs(r6)) goto L26;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onInterceptTouchEvent(android.view.MotionEvent r6) {
        /*
            r5 = this;
            boolean r0 = super.onInterceptTouchEvent(r6)
            com.zui.notes.main.widget.recycleview.AdvancedRecycleViewManager$AdvanceRecycleViewState r1 = com.zui.notes.main.widget.recycleview.AdvancedRecycleViewManager.getCurrentStat()
            com.zui.notes.main.widget.recycleview.AdvancedRecycleViewManager$AdvanceRecycleViewState r2 = com.zui.notes.main.widget.recycleview.AdvancedRecycleViewManager.AdvanceRecycleViewState.EDITOPEN
            if (r1 != r2) goto Ld
            return r0
        Ld:
            int r1 = r6.getAction()
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L6e
            if (r1 == r2) goto L51
            r4 = 2
            if (r1 == r4) goto L2c
            r6 = 3
            if (r1 == r6) goto L1e
            goto L7f
        L1e:
            android.widget.OverScroller r6 = r5.mScroller
            boolean r6 = r6.isFinished()
            if (r6 != 0) goto L7e
            android.widget.OverScroller r6 = r5.mScroller
            r6.abortAnimation()
            goto L7e
        L2c:
            float r0 = r6.getX()
            int r1 = r5.mDownX
            float r1 = (float) r1
            float r0 = r0 - r1
            int r0 = (int) r0
            float r6 = r6.getY()
            int r1 = r5.mDownY
            float r1 = (float) r1
            float r6 = r6 - r1
            int r6 = (int) r6
            int r1 = java.lang.Math.abs(r0)
            int r4 = r5.mScaledTouchSlop
            if (r1 <= r4) goto L7e
            int r0 = java.lang.Math.abs(r0)
            int r6 = java.lang.Math.abs(r6)
            if (r0 <= r6) goto L7e
            goto L6c
        L51:
            boolean r0 = r5.isMenuOpen()
            if (r0 == 0) goto L7e
            com.zui.notes.main.widget.recycleview.SwipeHorizontal r0 = r5.mSwipeHorizontalCurrent
            int r1 = r5.getWidth()
            float r6 = r6.getX()
            boolean r6 = r0.isClickOnContentView(r1, r6)
            if (r6 == 0) goto L7e
            int r6 = r5.mScrollerDuration
            r5.smoothCloseMenu(r6)
        L6c:
            r0 = r2
            goto L7f
        L6e:
            float r0 = r6.getX()
            int r0 = (int) r0
            r5.mLastX = r0
            r5.mDownX = r0
            float r6 = r6.getY()
            int r6 = (int) r6
            r5.mDownY = r6
        L7e:
            r0 = r3
        L7f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zui.notes.main.widget.recycleview.SwipeMenuLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (AdvancedRecycleViewManager.getCurrentStat() == AdvancedRecycleViewManager.AdvanceRecycleViewState.EDITOPEN) {
            return super.onTouchEvent(motionEvent);
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mLastX = (int) motionEvent.getX();
            this.mLastY = (int) motionEvent.getY();
        } else if (action == 1) {
            int x = (int) (this.mDownX - motionEvent.getX());
            int y = (int) (this.mDownY - motionEvent.getY());
            this.mDragging = false;
            this.mVelocityTracker.computeCurrentVelocity(1000, this.mScaledMaximumFlingVelocity);
            int xVelocity = (int) this.mVelocityTracker.getXVelocity();
            int iAbs = Math.abs(xVelocity);
            if (iAbs > this.mScaledMinimumFlingVelocity) {
                if (this.mSwipeHorizontalCurrent != null) {
                    int swipeDuration = getSwipeDuration(motionEvent, iAbs);
                    if (this.mSwipeHorizontalCurrent instanceof SwipeHorizontalRight) {
                        if (xVelocity < 0) {
                            smoothOpenMenu(swipeDuration);
                        } else {
                            smoothCloseMenu(swipeDuration);
                        }
                    } else if (xVelocity > 0) {
                        smoothOpenMenu(swipeDuration);
                    } else {
                        smoothCloseMenu(swipeDuration);
                    }
                    ViewCompat.postInvalidateOnAnimation(this);
                }
            } else {
                judgeOpenClose(x, y);
            }
            this.mVelocityTracker.clear();
            this.mVelocityTracker.recycle();
            this.mVelocityTracker = null;
            if (Math.abs(this.mDownX - motionEvent.getX()) > this.mScaledTouchSlop || Math.abs(this.mDownY - motionEvent.getY()) > this.mScaledTouchSlop || isMenuOpen()) {
                motionEvent.setAction(3);
                super.onTouchEvent(motionEvent);
                return true;
            }
        } else if (action == 2) {
            int x2 = (int) (motionEvent.getX() - this.mLastX);
            int y2 = (int) (motionEvent.getY() - this.mLastY);
            if (!this.mDragging && Math.abs(x2) > this.mScaledTouchSlop && Math.abs(x2) > Math.abs(y2)) {
                this.mDragging = true;
            }
            if (this.mDragging) {
                if (this.mSwipeHorizontalCurrent == null || this.mShouldResetSwipe) {
                    if (x2 < 0) {
                        this.mSwipeHorizontalCurrent = this.mSwipeHorizontalRight;
                    } else {
                        this.mSwipeHorizontalCurrent = this.mSwipeHorizontalLeft;
                    }
                }
                scrollBy(-x2, 0);
                this.mLastX = (int) motionEvent.getX();
                this.mLastY = (int) motionEvent.getY();
                this.mShouldResetSwipe = false;
            }
        } else if (action == 3) {
            this.mDragging = false;
            if (!this.mScroller.isFinished()) {
                this.mScroller.abortAnimation();
            } else {
                judgeOpenClose((int) (this.mDownX - motionEvent.getX()), (int) (this.mDownY - motionEvent.getY()));
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        SwipeHorizontal swipeHorizontal = this.mSwipeHorizontalCurrent;
        if (swipeHorizontal == null) {
            super.scrollTo(i, i2);
            return;
        }
        SwipeHorizontal.Checker checkerCheckXY = swipeHorizontal.checkXY(i, i2);
        this.mShouldResetSwipe = checkerCheckXY.shouldResetSwipe;
        if (checkerCheckXY.x != getScrollX()) {
            super.scrollTo(checkerCheckXY.x, checkerCheckXY.y);
        }
    }

    private int getSwipeDuration(MotionEvent motionEvent, int i) {
        int iAbs;
        int x = (int) (motionEvent.getX() - getScrollX());
        int menuWidth = this.mSwipeHorizontalCurrent.getMenuWidth();
        int i2 = menuWidth / 2;
        float f = menuWidth;
        float f2 = i2;
        float fDistanceInfluenceForSnapDuration = f2 + (distanceInfluenceForSnapDuration(Math.min(1.0f, (Math.abs(x) * 1.0f) / f)) * f2);
        if (i > 0) {
            iAbs = Math.round(Math.abs(fDistanceInfluenceForSnapDuration / i) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(x) / f) + 1.0f) * 100.0f);
        }
        return Math.min(iAbs, this.mScrollerDuration);
    }

    float distanceInfluenceForSnapDuration(float f) {
        return (float) Math.sin((float) (((double) (f - 0.5f)) * 0.4712389167638204d));
    }

    private void judgeOpenClose(int i, int i2) {
        if (this.mSwipeHorizontalCurrent == null) {
            return;
        }
        if (Math.abs(getScrollX()) > this.mSwipeHorizontalCurrent.getMenuView().getWidth() * this.mOpenPercent) {
            if (Math.abs(i) > this.mScaledTouchSlop || Math.abs(i2) > this.mScaledTouchSlop) {
                if (isMenuOpenNotEqual()) {
                    smoothCloseMenu(this.mScrollerDuration);
                    return;
                } else {
                    smoothOpenMenu(this.mScrollerDuration);
                    return;
                }
            }
            if (isMenuOpen()) {
                smoothCloseMenu(this.mScrollerDuration);
                return;
            } else {
                smoothOpenMenu(this.mScrollerDuration);
                return;
            }
        }
        smoothCloseMenu(this.mScrollerDuration);
    }

    public boolean isMenuOpenNotEqual() {
        return isLeftMenuOpenNotEqual() || isRightMenuOpenNotEqual();
    }

    public boolean isLeftMenuOpenNotEqual() {
        SwipeHorizontalLeft swipeHorizontalLeft = this.mSwipeHorizontalLeft;
        return swipeHorizontalLeft != null && swipeHorizontalLeft.isMenuOpenNotEqual(getScrollX());
    }

    public boolean isRightMenuOpenNotEqual() {
        SwipeHorizontalRight swipeHorizontalRight = this.mSwipeHorizontalRight;
        return swipeHorizontalRight != null && swipeHorizontalRight.isMenuOpenNotEqual(getScrollX());
    }

    @Override // com.zui.notes.main.widget.recycleview.Openable
    public boolean isMenuOpen() {
        return isLeftMenuOpen() || isRightMenuOpen();
    }

    public boolean isLeftMenuOpen() {
        SwipeHorizontalLeft swipeHorizontalLeft = this.mSwipeHorizontalLeft;
        return swipeHorizontalLeft != null && swipeHorizontalLeft.isMenuOpen(getScrollX());
    }

    public boolean isRightMenuOpen() {
        SwipeHorizontalRight swipeHorizontalRight = this.mSwipeHorizontalRight;
        return swipeHorizontalRight != null && swipeHorizontalRight.isMenuOpen(getScrollX());
    }

    @Override // com.zui.notes.main.widget.recycleview.Closeable
    public void smoothCloseMenu() {
        smoothCloseMenu(this.mScrollerDuration);
    }

    private void smoothOpenMenu(int i) {
        SwipeHorizontal swipeHorizontal = this.mSwipeHorizontalCurrent;
        if (swipeHorizontal != null) {
            swipeHorizontal.autoOpenMenu(this.mScroller, getScrollX(), i);
            invalidate();
        }
    }

    private void smoothCloseMenu(int i) {
        SwipeHorizontal swipeHorizontal = this.mSwipeHorizontalCurrent;
        if (swipeHorizontal != null) {
            swipeHorizontal.autoCloseMenu(this.mScroller, getScrollX(), i);
            invalidate();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        SwipeHorizontal swipeHorizontal;
        if (!this.mScroller.computeScrollOffset() || (swipeHorizontal = this.mSwipeHorizontalCurrent) == null) {
            return;
        }
        if (swipeHorizontal instanceof SwipeHorizontalRight) {
            scrollTo(Math.abs(this.mScroller.getCurrX()), 0);
        } else {
            scrollTo(-Math.abs(this.mScroller.getCurrX()), 0);
        }
        invalidate();
    }

    public void setOnItemClickListener(int i, SwipeMenuAdapter.OnItemListener onItemListener) {
        this.mPosition = i;
        this.mOnItemListener = onItemListener;
    }

    public void setChecked(boolean z) {
        CheckBox checkBox = this.mCheckBox;
        if (checkBox != null) {
            checkBox.setChecked(z);
            SwipeMenuAdapter.OnItemListener onItemListener = this.mOnItemListener;
            if (onItemListener != null) {
                onItemListener.onItemCheckedChanged(this.mPosition, z);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (AdvancedRecycleViewManager.getCurrentStat() == AdvancedRecycleViewManager.AdvanceRecycleViewState.EDITOPEN) {
            setChecked(!this.mCheckBox.isChecked());
            return;
        }
        SwipeMenuAdapter.OnItemListener onItemListener = this.mOnItemListener;
        if (onItemListener != null) {
            onItemListener.onItemClick(this, this.mPosition);
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        if (AdvancedRecycleViewManager.getCurrentStat() != AdvancedRecycleViewManager.AdvanceRecycleViewState.EDITOPEN) {
            SwipeMenuAdapter.OnItemListener onItemListener = this.mOnItemListener;
            if (onItemListener != null) {
                onItemListener.onItemLongClick(this, this.mPosition);
            }
            setChecked(true);
        }
        return true;
    }
}
