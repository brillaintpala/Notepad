package com.zui.notes.main.widget.recycleview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SwipeMenuView extends LinearLayout {
    private RecyclerView.ViewHolder mAdapterVIewHolder;
    private int mDirection;
    private OnSwipeMenuItemClickListener mItemClickListener;
    private View.OnClickListener mMenuClickListener;
    private SwipeSwitch mSwipeSwitch;

    public SwipeMenuView(Context context) {
        super(context);
        this.mMenuClickListener = new View.OnClickListener() { // from class: com.zui.notes.main.widget.recycleview.SwipeMenuView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (SwipeMenuView.this.mItemClickListener == null || SwipeMenuView.this.mSwipeSwitch == null || !SwipeMenuView.this.mSwipeSwitch.isMenuOpen()) {
                    return;
                }
                SwipeMenuView.this.mItemClickListener.onItemClick(SwipeMenuView.this.mSwipeSwitch, SwipeMenuView.this.mAdapterVIewHolder.getAdapterPosition(), view.getId(), SwipeMenuView.this.mDirection);
            }
        };
    }

    public SwipeMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMenuClickListener = new View.OnClickListener() { // from class: com.zui.notes.main.widget.recycleview.SwipeMenuView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (SwipeMenuView.this.mItemClickListener == null || SwipeMenuView.this.mSwipeSwitch == null || !SwipeMenuView.this.mSwipeSwitch.isMenuOpen()) {
                    return;
                }
                SwipeMenuView.this.mItemClickListener.onItemClick(SwipeMenuView.this.mSwipeSwitch, SwipeMenuView.this.mAdapterVIewHolder.getAdapterPosition(), view.getId(), SwipeMenuView.this.mDirection);
            }
        };
    }

    public SwipeMenuView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mMenuClickListener = new View.OnClickListener() { // from class: com.zui.notes.main.widget.recycleview.SwipeMenuView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (SwipeMenuView.this.mItemClickListener == null || SwipeMenuView.this.mSwipeSwitch == null || !SwipeMenuView.this.mSwipeSwitch.isMenuOpen()) {
                    return;
                }
                SwipeMenuView.this.mItemClickListener.onItemClick(SwipeMenuView.this.mSwipeSwitch, SwipeMenuView.this.mAdapterVIewHolder.getAdapterPosition(), view.getId(), SwipeMenuView.this.mDirection);
            }
        };
    }

    public void bindMenu(SwipeMenu swipeMenu, int i) {
        List<SwipeMenuItem> menuItems;
        this.mDirection = i;
        removeAllViews();
        if (swipeMenu == null || (menuItems = swipeMenu.getMenuItems()) == null) {
            return;
        }
        int i2 = 0;
        Iterator<SwipeMenuItem> it = menuItems.iterator();
        while (it.hasNext()) {
            addItem(it.next(), i2);
            i2++;
        }
    }

    public void bindMenuItemClickListener(OnSwipeMenuItemClickListener onSwipeMenuItemClickListener, SwipeSwitch swipeSwitch) {
        this.mItemClickListener = onSwipeMenuItemClickListener;
        this.mSwipeSwitch = swipeSwitch;
    }

    public void bindAdapterViewHolder(RecyclerView.ViewHolder viewHolder) {
        this.mAdapterVIewHolder = viewHolder;
    }

    private void addItem(SwipeMenuItem swipeMenuItem, int i) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(swipeMenuItem.getWidth(), swipeMenuItem.getHeight());
        layoutParams.weight = swipeMenuItem.getWeight();
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setId(i);
        linearLayout.setGravity(17);
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setBackground(swipeMenuItem.getBackground());
        linearLayout.setOnClickListener(this.mMenuClickListener);
        addView(linearLayout);
        if (swipeMenuItem.getIcon() != null) {
            linearLayout.addView(createIcon(swipeMenuItem));
        }
        if (swipeMenuItem.getText() != null) {
            linearLayout.addView(createText(swipeMenuItem));
        }
    }

    private ImageView createIcon(SwipeMenuItem swipeMenuItem) {
        ImageView imageView = new ImageView(getContext());
        imageView.setImageDrawable(swipeMenuItem.getIcon());
        return imageView;
    }

    private TextView createText(SwipeMenuItem swipeMenuItem) {
        TextView textView = new TextView(getContext());
        textView.setText(swipeMenuItem.getText());
        textView.setGravity(17);
        int textSize = swipeMenuItem.getTextSize();
        if (textSize > 0) {
            textView.setTextSize(textSize);
        }
        ColorStateList textColor = swipeMenuItem.getTextColor();
        if (textColor != null) {
            textView.setTextColor(textColor);
        }
        Typeface textTypeface = swipeMenuItem.getTextTypeface();
        if (textTypeface != null) {
            textView.setTypeface(textTypeface);
        }
        return textView;
    }
}
