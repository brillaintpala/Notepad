package com.zui.notes.main.widget.recycleview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.zui.notes.main.widget.recycleview.overscroll.IOverScrollDecor;
import com.zui.notes.main.widget.recycleview.overscroll.RecyclerViewOverScrollDecorAdapter;
import com.zui.notes.main.widget.recycleview.overscroll.VerticalOverScrollBounceEffectDecorator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class AdvancedRecycleView extends RecyclerView {
    private static final int INVALID_POSITION = -1;
    public static final int LEFT_DIRECTION = 1;
    public static final int RIGHT_DIRECTION = -1;
    private int mDownX;
    private int mDownY;
    protected SwipeMenuLayout mOldSwipedLayout;
    protected int mOldTouchedPosition;
    private SwipeMenuCreator mSwipeMenuCreator;
    private OnSwipeMenuItemClickListener mSwipeMenuItemClickListener;
    private final IOverScrollDecor mVertOverScrollEffect;
    protected ViewConfiguration mViewConfig;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DirectionMode {
    }

    public void selectItemAll() {
    }

    public AdvancedRecycleView(Context context) {
        this(context, null);
    }

    public AdvancedRecycleView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AdvancedRecycleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mOldTouchedPosition = -1;
        this.mViewConfig = ViewConfiguration.get(getContext());
        this.mVertOverScrollEffect = new VerticalOverScrollBounceEffectDecorator(new RecyclerViewOverScrollDecorAdapter(this));
    }

    public void setSwipeMenuItemClickListener(OnSwipeMenuItemClickListener onSwipeMenuItemClickListener) {
        this.mSwipeMenuItemClickListener = onSwipeMenuItemClickListener;
    }

    public void setSwipeMenuCreator(SwipeMenuCreator swipeMenuCreator) {
        this.mSwipeMenuCreator = swipeMenuCreator;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setAdapter(RecyclerView.Adapter adapter) {
        if (adapter instanceof SwipeMenuAdapter) {
            SwipeMenuAdapter swipeMenuAdapter = (SwipeMenuAdapter) adapter;
            swipeMenuAdapter.setSwipeMenuCreator(this.mSwipeMenuCreator);
            swipeMenuAdapter.setSwipeMenuItemClickListener(this.mSwipeMenuItemClickListener);
        }
        super.setAdapter(adapter);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        SwipeMenuLayout swipeMenuLayout;
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (motionEvent.getPointerCount() > 1) {
            return true;
        }
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mDownX = x;
            this.mDownY = y;
            boolean z = false;
            int childAdapterPosition = getChildAdapterPosition((View) Objects.requireNonNull(findChildViewUnder(x, y)));
            if (childAdapterPosition != this.mOldTouchedPosition && (swipeMenuLayout = this.mOldSwipedLayout) != null && swipeMenuLayout.isMenuOpen()) {
                this.mOldSwipedLayout.smoothCloseMenu();
                z = true;
            }
            if (z) {
                this.mOldSwipedLayout = null;
                this.mOldTouchedPosition = -1;
            } else {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(childAdapterPosition);
                if (viewHolderFindViewHolderForAdapterPosition != null) {
                    View swipeMenuView = getSwipeMenuView(viewHolderFindViewHolderForAdapterPosition.itemView);
                    if (swipeMenuView instanceof SwipeMenuLayout) {
                        this.mOldSwipedLayout = (SwipeMenuLayout) swipeMenuView;
                        this.mOldTouchedPosition = childAdapterPosition;
                    }
                }
            }
            return z;
        }
        if (action != 1) {
            if (action == 2) {
                boolean zHandleUnDown = handleUnDown(x, y, zOnInterceptTouchEvent);
                ViewParent parent = getParent();
                if (parent == null) {
                    return zHandleUnDown;
                }
                parent.requestDisallowInterceptTouchEvent(!zHandleUnDown);
                return zHandleUnDown;
            }
            if (action != 3) {
                return zOnInterceptTouchEvent;
            }
        }
        return handleUnDown(x, y, zOnInterceptTouchEvent);
    }

    private View getSwipeMenuView(View view) {
        if (view instanceof SwipeMenuLayout) {
            return view;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        while (!arrayList.isEmpty()) {
            View view2 = (View) arrayList.remove(0);
            if (view2 instanceof ViewGroup) {
                if (view2 instanceof SwipeMenuLayout) {
                    return view2;
                }
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    arrayList.add(viewGroup.getChildAt(i));
                }
            }
        }
        return view;
    }

    private boolean handleUnDown(int i, int i2, boolean z) {
        int i3 = this.mDownX - i;
        int i4 = this.mDownY - i2;
        if (Math.abs(i3) > this.mViewConfig.getScaledTouchSlop() && Math.abs(i3) > Math.abs(i4)) {
            z = false;
        }
        if (Math.abs(i4) >= this.mViewConfig.getScaledTouchSlop() || Math.abs(i3) >= this.mViewConfig.getScaledTouchSlop()) {
            return z;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        SwipeMenuLayout swipeMenuLayout;
        if (motionEvent.getAction() == 2 && (swipeMenuLayout = this.mOldSwipedLayout) != null && swipeMenuLayout.isMenuOpen()) {
            this.mOldSwipedLayout.smoothCloseMenu();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setOverScrollEnabled(boolean z) {
        IOverScrollDecor iOverScrollDecor = this.mVertOverScrollEffect;
        if (iOverScrollDecor != null) {
            if (z) {
                iOverScrollDecor.attach();
            } else {
                iOverScrollDecor.detach();
            }
        }
    }

    public boolean getEditMode() {
        return AdvancedRecycleViewManager.getCurrentStat() == AdvancedRecycleViewManager.AdvanceRecycleViewState.EDITOPEN;
    }

    public void setEditMode(boolean z) {
        SwipeMenuLayout swipeMenuLayout = this.mOldSwipedLayout;
        if (swipeMenuLayout != null) {
            swipeMenuLayout.smoothCloseMenu();
        }
        if (getAdapter() instanceof SwipeMenuAdapter) {
            SwipeMenuAdapter swipeMenuAdapter = (SwipeMenuAdapter) getAdapter();
            setOverScrollEnabled(!z);
            if (z) {
                AdvancedRecycleViewManager.setCurrentState(AdvancedRecycleViewManager.AdvanceRecycleViewState.EDITOPEN);
                swipeMenuAdapter.slideOpen();
                return;
            }
            AdvancedRecycleViewManager.setCurrentState(AdvancedRecycleViewManager.AdvanceRecycleViewState.EDITCLOSE);
            ArrayList<Integer> checkItem = swipeMenuAdapter.getCheckItem();
            for (int i = 0; i < checkItem.size(); i++) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = findViewHolderForAdapterPosition(swipeMenuAdapter.getPosWithHeader(checkItem.get(i).intValue()));
                if (viewHolderFindViewHolderForAdapterPosition != null && (viewHolderFindViewHolderForAdapterPosition.itemView instanceof SwipeMenuLayout)) {
                    ((SwipeMenuLayout) viewHolderFindViewHolderForAdapterPosition.itemView).setChecked(false);
                }
            }
            swipeMenuAdapter.slideClose();
        }
    }
}
