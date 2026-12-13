package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zui.notes.main.R;
import com.zui.notes.main.widget.SwipeLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class SwipeFullLayoutBinding implements ViewBinding {
    public final ItemFullLayoutBinding itemLayout;
    public final ImageView itemSlideDelete;
    public final RelativeLayout itemSlideDeleteLayout;
    public final View recyclerViewSafeSpace;
    private final LinearLayout rootView;
    public final SwipeLayout swipeLayout;

    private SwipeFullLayoutBinding(LinearLayout linearLayout, ItemFullLayoutBinding itemFullLayoutBinding, ImageView imageView, RelativeLayout relativeLayout, View view, SwipeLayout swipeLayout) {
        this.rootView = linearLayout;
        this.itemLayout = itemFullLayoutBinding;
        this.itemSlideDelete = imageView;
        this.itemSlideDeleteLayout = relativeLayout;
        this.recyclerViewSafeSpace = view;
        this.swipeLayout = swipeLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static SwipeFullLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SwipeFullLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.swipe_full_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static SwipeFullLayoutBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.item_layout;
        View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
        if (viewFindChildViewById2 != null) {
            ItemFullLayoutBinding itemFullLayoutBindingBind = ItemFullLayoutBinding.bind(viewFindChildViewById2);
            i = R.id.item_slide_delete;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.item_slide_delete_layout;
                RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                if (relativeLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.recycler_view_safeSpace))) != null) {
                    i = R.id.swipe_layout;
                    SwipeLayout swipeLayout = (SwipeLayout) ViewBindings.findChildViewById(view, i);
                    if (swipeLayout != null) {
                        return new SwipeFullLayoutBinding((LinearLayout) view, itemFullLayoutBindingBind, imageView, relativeLayout, viewFindChildViewById, swipeLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
