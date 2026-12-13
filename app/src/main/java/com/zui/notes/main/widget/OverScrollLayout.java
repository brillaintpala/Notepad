package com.zui.notes.main.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.LinearLayout;
import android.widget.Scroller;
import androidx.recyclerview.widget.RecyclerView;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.RecyclerViewUtils;

/* JADX INFO: loaded from: classes2.dex */
public class OverScrollLayout extends LinearLayout {
    public static final float SCROLL_FACTOR = 0.4f;
    private static final String TAG = "OverScrollLayout";
    private boolean hasFocus;
    private int lastX;
    private int lastY;
    private View mContentView;
    private Scroller mScroller;
    private int mTouchSlop;
    private boolean overScroll;

    public OverScrollLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public OverScrollLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public OverScrollLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.overScroll = true;
        this.hasFocus = false;
        this.mScroller = new Scroller(context);
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (getChildCount() != 1) {
            throw new RuntimeException(TAG + " have and only have one child");
        }
        this.mContentView = getChildAt(0);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.lastX = (int) motionEvent.getX();
            this.lastY = (int) motionEvent.getY();
        } else if (action == 2) {
            if (!this.overScroll) {
                return false;
            }
            if (this.mContentView instanceof RecyclerView) {
                if (((float) Math.toDegrees(Math.atan(Math.abs((motionEvent.getY() - this.lastY) / (motionEvent.getX() - this.lastX))))) > 60.0f) {
                    if (motionEvent.getY() - this.lastY > this.mTouchSlop && RecyclerViewUtils.isScrollToTop((RecyclerView) this.mContentView)) {
                        Logger.d("recyclerview scroll to top");
                        this.lastY = (int) motionEvent.getY();
                        return true;
                    }
                    if (motionEvent.getY() - this.lastY < (-this.mTouchSlop) && RecyclerViewUtils.isScrollToBottom(this, (RecyclerView) this.mContentView)) {
                        Logger.d("recyclerView scroll to bottom");
                        this.lastY = (int) motionEvent.getY();
                        return true;
                    }
                }
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void setCanOverScroll(boolean z) {
        this.overScroll = z;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1) {
            int scrollY = getScrollY();
            this.mScroller.startScroll(0, scrollY, 0, 0 - scrollY, Math.abs(scrollY));
        } else if (action == 2) {
            if (!this.mScroller.isFinished()) {
                this.mScroller.abortAnimation();
            }
            scrollTo(0, (int) ((this.lastY - motionEvent.getY()) * 0.4f));
        }
        postInvalidate();
        return true;
    }

    @Override // android.view.View
    public void computeScroll() {
        super.computeScroll();
        if (!this.hasFocus) {
            scrollTo(0, 0);
        } else if (this.mScroller.computeScrollOffset()) {
            scrollTo(0, this.mScroller.getCurrY());
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.hasFocus = z;
    }
}
