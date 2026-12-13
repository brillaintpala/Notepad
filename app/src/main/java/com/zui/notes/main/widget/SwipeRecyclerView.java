package com.zui.notes.main.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.zui.notes.utils.RecyclerViewUtils;

/* JADX INFO: loaded from: classes2.dex */
public class SwipeRecyclerView extends RecyclerView {
    private static final String TAG = "SwipeRecyclerView";
    private int lasty;
    private int mTouchSlop;

    public SwipeRecyclerView(Context context) {
        this(context, null);
    }

    public SwipeRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SwipeRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        SwipeLayout swipeLayoutFindSwipeLayout;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            this.lasty = (int) motionEvent.getY();
            View viewFindOpenedItem = findOpenedItem();
            if (viewFindOpenedItem != null && viewFindOpenedItem != getTouchItem(x, y) && (swipeLayoutFindSwipeLayout = findSwipeLayout(viewFindOpenedItem)) != null) {
                swipeLayoutFindSwipeLayout.close();
                return false;
            }
        } else if (actionMasked == 5) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.lasty = (int) motionEvent.getY();
        } else if (action == 2) {
            int y = (int) motionEvent.getY();
            if (y - this.lasty > this.mTouchSlop && RecyclerViewUtils.isScrollToTop(this)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                return false;
            }
            if (y - this.lasty < (-this.mTouchSlop) && RecyclerViewUtils.isScrollToBottom((ViewGroup) getParent(), this)) {
                getParent().requestDisallowInterceptTouchEvent(false);
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    private View getTouchItem(int i, int i2) {
        Rect rect = new Rect();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt != null && childAt.getVisibility() == 0) {
                childAt.getHitRect(rect);
                if (rect.contains(i, i2)) {
                    return childAt;
                }
            }
        }
        return null;
    }

    private View findOpenedItem() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            SwipeLayout swipeLayoutFindSwipeLayout = findSwipeLayout(getChildAt(i));
            if (swipeLayoutFindSwipeLayout != null && swipeLayoutFindSwipeLayout.isOpen()) {
                return getChildAt(i);
            }
        }
        return null;
    }

    private SwipeLayout findSwipeLayout(View view) {
        if (view instanceof SwipeLayout) {
            return (SwipeLayout) view;
        }
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            SwipeLayout swipeLayoutFindSwipeLayout = findSwipeLayout(viewGroup.getChildAt(i));
            if (swipeLayoutFindSwipeLayout != null) {
                return swipeLayoutFindSwipeLayout;
            }
        }
        return null;
    }
}
