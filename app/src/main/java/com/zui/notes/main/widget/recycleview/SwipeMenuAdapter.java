package com.zui.notes.main.widget.recycleview;

import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.zui.notes.main.R;
import com.zui.notes.main.widget.recycleview.slideedit.ISlide;
import com.zui.notes.main.widget.recycleview.slideedit.SlideHelper;
import com.zui.notes.main.widget.recycleview.slideedit.SlideViewHolder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SwipeMenuAdapter<VH extends RecyclerView.ViewHolder> extends RecyclerView.Adapter<VH> {
    public static final int TYPE_HEADER = 1;
    public static final int TYPE_NORMAL = 0;
    private View mHeaderView;
    private int mHeaderViewCount;
    private OnItemListener mOnItemListener;
    private int mSize;
    private SwipeMenuCreator mSwipeMenuCreator;
    private OnSwipeMenuItemClickListener mSwipeMenuItemClickListener;
    private SlideHelper mSlideHelper = new SlideHelper();
    private ArrayList<Integer> mCheckedItem = new ArrayList<>();
    private OnItemListener mItemListener = new OnItemListener() { // from class: com.zui.notes.main.widget.recycleview.SwipeMenuAdapter.1
        @Override // com.zui.notes.main.widget.recycleview.SwipeMenuAdapter.OnItemListener
        public void onItemClick(View view, int i) {
            if (SwipeMenuAdapter.this.mOnItemListener != null) {
                SwipeMenuAdapter.this.mOnItemListener.onItemClick(view, i);
            }
        }

        @Override // com.zui.notes.main.widget.recycleview.SwipeMenuAdapter.OnItemListener
        public void onItemLongClick(View view, int i) {
            if (SwipeMenuAdapter.this.mOnItemListener != null) {
                SwipeMenuAdapter.this.mOnItemListener.onItemLongClick(view, i);
            }
        }

        @Override // com.zui.notes.main.widget.recycleview.SwipeMenuAdapter.OnItemListener
        public void onItemCheckedChanged(int i, boolean z) {
            if (SwipeMenuAdapter.this.mOnItemListener != null) {
                SwipeMenuAdapter.this.mOnItemListener.onItemCheckedChanged(i, z);
            }
            SwipeMenuAdapter.this.mItemCheckedMap.put(i, z);
            if (z) {
                SwipeMenuAdapter.this.mCheckedItem.add(Integer.valueOf(i));
            }
        }
    };
    private SparseBooleanArray mItemCheckedMap = new SparseBooleanArray();

    public interface OnItemListener {
        void onItemCheckedChanged(int i, boolean z);

        void onItemClick(View view, int i);

        void onItemLongClick(View view, int i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(VH vh, int i) {
    }

    public abstract VH onCompatCreateViewHolder(View view, int i, boolean z);

    public abstract View onCreateContentView(ViewGroup viewGroup, int i);

    public SwipeMenuAdapter(int i) {
        this.mSize = i;
        initCheckData(this.mSize);
    }

    private void initCheckData(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            this.mItemCheckedMap.put(i2, false);
        }
    }

    public void setHeaderView(View view) {
        this.mHeaderView = view;
        notifyItemInserted(0);
        this.mHeaderViewCount = 1;
    }

    public int getHeaderViewCount() {
        return this.mHeaderViewCount;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return (this.mHeaderView == null || i != 0) ? 0 : 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public VH onCreateViewHolder(ViewGroup viewGroup, int i) {
        SwipeMenuView swipeMenuView;
        SwipeMenuView swipeMenuView2;
        View view = this.mHeaderView;
        if (view != null && i == 1) {
            return (VH) onCompatCreateViewHolder(view, i, false);
        }
        View viewOnCreateContentView = onCreateContentView(viewGroup, i);
        if (this.mSwipeMenuCreator != null) {
            SwipeMenuLayout swipeMenuLayout = (SwipeMenuLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.swipe_menu_item_view, viewGroup, false);
            SwipeMenu swipeMenu = new SwipeMenu();
            SwipeMenu swipeMenu2 = new SwipeMenu();
            this.mSwipeMenuCreator.onCreateMenu(swipeMenu2, swipeMenu);
            int swipeMenuCount = swipeMenu2.getSwipeMenuCount();
            if (swipeMenuCount > 0 && (swipeMenuView2 = (SwipeMenuView) swipeMenuLayout.findViewById(R.id.swipe_left)) != null) {
                swipeMenuView2.setVisibility(0);
                swipeMenuView2.bindMenuItemClickListener(this.mSwipeMenuItemClickListener, swipeMenuLayout);
                swipeMenuView2.bindMenu(swipeMenu2, 1);
            }
            int swipeMenuCount2 = swipeMenu.getSwipeMenuCount();
            if (swipeMenuCount2 > 0 && (swipeMenuView = (SwipeMenuView) swipeMenuLayout.findViewById(R.id.swipe_right)) != null) {
                swipeMenuView.setVisibility(0);
                swipeMenuView.bindMenuItemClickListener(this.mSwipeMenuItemClickListener, swipeMenuLayout);
                swipeMenuView.bindMenu(swipeMenu, -1);
            }
            if (swipeMenuCount2 > 0 || swipeMenuCount > 0) {
                ViewGroup viewGroup2 = (ViewGroup) swipeMenuLayout.findViewById(R.id.swipe_content);
                if (viewGroup2 != null) {
                    viewGroup2.addView(viewOnCreateContentView);
                }
                viewOnCreateContentView = swipeMenuLayout;
            }
        }
        VH vh = (VH) onCompatCreateViewHolder(viewOnCreateContentView, i, true);
        if (vh instanceof ISlide) {
            this.mSlideHelper.add((ISlide) vh);
        }
        return vh;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(VH vh, int i, List<Object> list) {
        if (getItemViewType(i) == 1) {
            return;
        }
        if (vh instanceof SlideViewHolder) {
            ((SlideViewHolder) vh).bind();
        }
        View view = vh.itemView;
        if (view instanceof SwipeMenuLayout) {
            SwipeMenuLayout swipeMenuLayout = (SwipeMenuLayout) view;
            int childCount = swipeMenuLayout.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = swipeMenuLayout.getChildAt(i2);
                if (childAt instanceof SwipeMenuView) {
                    ((SwipeMenuView) childAt).bindAdapterViewHolder(vh);
                }
            }
            swipeMenuLayout.setOnItemClickListener(getRealPosition(vh), this.mItemListener);
            swipeMenuLayout.setChecked(this.mItemCheckedMap.get(getRealPosition(vh)));
        }
        super.onBindViewHolder(vh, i, list);
    }

    public void setItemChecked(int i) {
        this.mItemCheckedMap.put(i, true);
    }

    private int getRealPosition(RecyclerView.ViewHolder viewHolder) {
        int layoutPosition = viewHolder.getLayoutPosition();
        return this.mHeaderView == null ? layoutPosition : layoutPosition - 1;
    }

    public int getPosWithHeader(int i) {
        return this.mHeaderView == null ? i : i + 1;
    }

    public void setSwipeMenuCreator(SwipeMenuCreator swipeMenuCreator) {
        this.mSwipeMenuCreator = swipeMenuCreator;
    }

    public void setSwipeMenuItemClickListener(OnSwipeMenuItemClickListener onSwipeMenuItemClickListener) {
        this.mSwipeMenuItemClickListener = onSwipeMenuItemClickListener;
    }

    public void slideOpen() {
        this.mSlideHelper.slideOpen();
    }

    public void slideClose() {
        this.mSlideHelper.slideClose();
        resetCheckData();
    }

    private void resetCheckData() {
        for (int i = 0; i < this.mCheckedItem.size(); i++) {
            if (this.mItemCheckedMap.get(this.mCheckedItem.get(i).intValue())) {
                this.mItemCheckedMap.put(this.mCheckedItem.get(i).intValue(), false);
            }
        }
        this.mCheckedItem.clear();
    }

    public ArrayList<Integer> getCheckItem() {
        return this.mCheckedItem;
    }

    public void setOnItemClickListener(OnItemListener onItemListener) {
        this.mOnItemListener = onItemListener;
    }
}
