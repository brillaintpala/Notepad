package com.zui.notes.main.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.zui.notes.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class SwipeLayout extends FrameLayout {
    private static final String TAG = "SwipeLayout";
    private Rect hitSurfaceRect;
    private View mBottomView;
    private final ViewDragHelper mDragHelper;
    private int mDragRange;
    private final GestureDetector mGestureDetector;
    private boolean mIsBeingDragged;
    private boolean mIsOpen;
    private boolean mSwipeEnabled;
    private final int mTouchSlop;
    private float sX;
    private float sY;

    private enum Status {
        Open,
        Close,
        Middle
    }

    public SwipeLayout(Context context) {
        this(context, null);
    }

    public SwipeLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SwipeLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public SwipeLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mGestureDetector = new GestureDetector(getContext(), new SwipeDetector());
        this.mSwipeEnabled = true;
        this.sX = -1.0f;
        this.sY = -1.0f;
        this.mIsBeingDragged = false;
        this.mDragHelper = ViewDragHelper.create(this, 1.0f, new ViewDragHelper.Callback() { // from class: com.zui.notes.main.widget.SwipeLayout.1
            boolean isCloseBeforeDragged;

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public boolean tryCaptureView(View view, int i3) {
                boolean z = view == SwipeLayout.this.getSurfaceView() || view == SwipeLayout.this.getBottomView();
                if (z) {
                    this.isCloseBeforeDragged = SwipeLayout.this.getDragStatus() == Status.Close;
                }
                return z;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public int clampViewPositionHorizontal(View view, int i3, int i4) {
                if (view != SwipeLayout.this.getSurfaceView()) {
                    if (view == SwipeLayout.this.getBottomView() && i3 < SwipeLayout.this.getMeasuredWidth() - SwipeLayout.this.mBottomView.getMeasuredWidth()) {
                        return SwipeLayout.this.getMeasuredWidth() - SwipeLayout.this.mBottomView.getMeasuredWidth();
                    }
                } else {
                    if (i3 > SwipeLayout.this.getPaddingLeft()) {
                        return SwipeLayout.this.getPaddingLeft();
                    }
                    if (i3 < SwipeLayout.this.getPaddingLeft() - SwipeLayout.this.mBottomView.getWidth()) {
                        return SwipeLayout.this.getPaddingLeft() - SwipeLayout.this.mBottomView.getWidth();
                    }
                }
                return i3;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public void onViewReleased(View view, float f, float f2) {
                super.onViewReleased(view, f, f2);
                SwipeLayout.this.processHandRelease(f, this.isCloseBeforeDragged);
                SwipeLayout.this.invalidate();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public void onViewPositionChanged(View view, int i3, int i4, int i5, int i6) {
                super.onViewPositionChanged(view, i3, i4, i5, i6);
                View surfaceView = SwipeLayout.this.getSurfaceView();
                View bottomView = SwipeLayout.this.getBottomView();
                if (surfaceView == null || bottomView == null) {
                    return;
                }
                if (view == surfaceView) {
                    bottomView.offsetLeftAndRight(i5);
                } else if (view == bottomView) {
                    surfaceView.offsetLeftAndRight(i5);
                }
                SwipeLayout.this.invalidate();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public int getViewHorizontalDragRange(View view) {
                Log.d(SwipeLayout.TAG, "getViewHorizontalDragRange");
                return SwipeLayout.this.mDragRange;
            }
        });
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.mBottomView = getBottomView();
    }

    public boolean isOpen() {
        return this.mIsOpen;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processHandRelease(float f, boolean z) {
        float minVelocity = this.mDragHelper.getMinVelocity();
        View surfaceView = getSurfaceView();
        if (surfaceView == null) {
            return;
        }
        float f2 = z ? 0.25f : 0.75f;
        if (f > minVelocity) {
            close();
            return;
        }
        if (f < (-minVelocity)) {
            open();
        } else if (((-surfaceView.getLeft()) / this.mDragRange) * 1.0f > f2) {
            open();
        } else {
            close();
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        int iIntValue;
        try {
            iIntValue = ((Integer) layoutParams.getClass().getField("gravity").get(layoutParams)).intValue();
        } catch (IllegalAccessException | NoSuchFieldException e) {
            e.printStackTrace();
            iIntValue = 0;
        }
        if (iIntValue > 0 && (GravityCompat.getAbsoluteGravity(iIntValue, ViewCompat.getLayoutDirection(this)) & 5) == 5) {
            this.mBottomView = view;
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        layoutBottomView();
    }

    private Rect computeSurfaceLayoutArea(boolean z) {
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        if (z) {
            paddingLeft = getPaddingLeft() - this.mDragRange;
        }
        return new Rect(paddingLeft, paddingTop, getMeasuredWidth() + paddingLeft, getMeasuredHeight() + paddingTop);
    }

    private void layoutBottomView() {
        Rect rectComputeBottomLayoutAreaViaSurface = computeBottomLayoutAreaViaSurface(computeSurfaceLayoutArea(false));
        this.mDragRange = this.mBottomView.getMeasuredWidth();
        this.mBottomView.layout(rectComputeBottomLayoutAreaViaSurface.left, rectComputeBottomLayoutAreaViaSurface.top, rectComputeBottomLayoutAreaViaSurface.right, rectComputeBottomLayoutAreaViaSurface.bottom);
    }

    private Rect computeBottomLayoutAreaViaSurface(Rect rect) {
        View bottomView = getBottomView();
        int i = rect.top;
        int i2 = rect.bottom;
        int i3 = rect.right;
        return new Rect(i3, i, (bottomView == null ? 0 : bottomView.getMeasuredWidth()) + i3, i2);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x003e  */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!isSwipeEnabled()) {
            return false;
        }
        if (getDragStatus() == Status.Open && isTouchOnSurface(motionEvent)) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            processEvent(motionEvent);
            this.mIsBeingDragged = false;
            this.sX = motionEvent.getRawX();
            this.sY = motionEvent.getRawY();
            if (getDragStatus() == Status.Middle) {
                this.mIsBeingDragged = true;
            }
        } else if (action == 1) {
            this.mIsBeingDragged = false;
            processEvent(motionEvent);
        } else if (action == 2) {
            boolean z = this.mIsBeingDragged;
            checkCanDrag(motionEvent);
            if (this.mIsBeingDragged) {
                getParent().requestDisallowInterceptTouchEvent(true);
            }
            if (!z && this.mIsBeingDragged) {
                return false;
            }
        } else if (action == 3) {
            this.mIsBeingDragged = false;
            processEvent(motionEvent);
        }
        return this.mIsBeingDragged;
    }

    private void processEvent(MotionEvent motionEvent) {
        try {
            this.mDragHelper.processTouchEvent(motionEvent);
        } catch (Exception e) {
            Logger.e("process event exception ", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isSwipeEnabled()) {
            return super.onTouchEvent(motionEvent);
        }
        this.mGestureDetector.onTouchEvent(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            processEvent(motionEvent);
            this.sX = motionEvent.getRawX();
            this.sY = motionEvent.getRawY();
        } else if (actionMasked == 1) {
            this.mIsBeingDragged = false;
            processEvent(motionEvent);
        } else if (actionMasked == 2) {
            checkCanDrag(motionEvent);
            if (this.mIsBeingDragged) {
                getParent().requestDisallowInterceptTouchEvent(true);
                processEvent(motionEvent);
            }
        } else if (actionMasked == 3) {
            this.mIsBeingDragged = false;
            processEvent(motionEvent);
        } else {
            processEvent(motionEvent);
        }
        return super.onTouchEvent(motionEvent) || this.mIsBeingDragged || actionMasked == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Status getDragStatus() {
        View surfaceView = getSurfaceView();
        View bottomView = getBottomView();
        if (surfaceView == null || bottomView == null) {
            return Status.Close;
        }
        int left = surfaceView.getLeft();
        int top = surfaceView.getTop();
        if (left == getPaddingLeft() && top == getPaddingTop()) {
            return Status.Close;
        }
        return left == getPaddingLeft() - bottomView.getMeasuredWidth() ? Status.Open : Status.Middle;
    }

    private void checkCanDrag(MotionEvent motionEvent) {
        if (this.mIsBeingDragged) {
            return;
        }
        if (getDragStatus() == Status.Middle) {
            this.mIsBeingDragged = true;
            return;
        }
        Status dragStatus = getDragStatus();
        float rawX = motionEvent.getRawX() - this.sX;
        this.mIsBeingDragged = !(((float) Math.toDegrees(Math.atan((double) Math.abs((motionEvent.getRawY() - this.sY) / rawX)))) > 30.0f || !(((dragStatus == Status.Open && (rawX > ((float) this.mTouchSlop) ? 1 : (rawX == ((float) this.mTouchSlop) ? 0 : -1)) > 0) || (dragStatus == Status.Close && (rawX > ((float) (-this.mTouchSlop)) ? 1 : (rawX == ((float) (-this.mTouchSlop)) ? 0 : -1)) < 0)) || dragStatus == Status.Middle));
    }

    public void open() {
        View surfaceView = getSurfaceView();
        if (surfaceView == null) {
            this.mIsOpen = true;
            return;
        }
        Rect rectComputeSurfaceLayoutArea = computeSurfaceLayoutArea(true);
        this.mDragHelper.smoothSlideViewTo(surfaceView, rectComputeSurfaceLayoutArea.left, rectComputeSurfaceLayoutArea.top);
        this.mIsOpen = true;
        invalidate();
    }

    public void close() {
        View surfaceView = getSurfaceView();
        if (surfaceView == null) {
            this.mIsOpen = false;
            return;
        }
        this.mDragHelper.smoothSlideViewTo(surfaceView, getPaddingLeft(), getPaddingTop());
        this.mIsOpen = false;
        invalidate();
    }

    public void toggle() {
        if (getDragStatus() == Status.Open) {
            close();
        } else if (getDragStatus() == Status.Close) {
            open();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (this.mDragHelper.continueSettling(true)) {
            invalidate();
        }
    }

    public View getSurfaceView() {
        if (getChildCount() == 0) {
            return null;
        }
        return getChildAt(getChildCount() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View getBottomView() {
        if (getChildCount() == 0) {
            return null;
        }
        return getChildAt(0);
    }

    public boolean isSwipeEnabled() {
        return this.mSwipeEnabled;
    }

    public void setSwipeEnabled(boolean z) {
        this.mSwipeEnabled = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isTouchOnSurface(MotionEvent motionEvent) {
        View surfaceView = getSurfaceView();
        if (surfaceView == null) {
            return false;
        }
        if (this.hitSurfaceRect == null) {
            this.hitSurfaceRect = new Rect();
        }
        surfaceView.getHitRect(this.hitSurfaceRect);
        return this.hitSurfaceRect.contains((int) motionEvent.getX(), (int) motionEvent.getY());
    }

    private class SwipeDetector extends GestureDetector.SimpleOnGestureListener {
        private SwipeDetector() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            if (SwipeLayout.this.isTouchOnSurface(motionEvent)) {
                SwipeLayout.this.close();
            }
            return super.onSingleTapUp(motionEvent);
        }
    }
}
