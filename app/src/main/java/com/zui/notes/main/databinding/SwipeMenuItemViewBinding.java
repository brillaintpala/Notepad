package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zui.notes.main.R;
import com.zui.notes.main.widget.recycleview.SwipeMenuLayout;
import com.zui.notes.main.widget.recycleview.SwipeMenuView;

/* JADX INFO: loaded from: classes2.dex */
public final class SwipeMenuItemViewBinding implements ViewBinding {
    private final SwipeMenuLayout rootView;
    public final CheckBox swipeCheckbox;
    public final LinearLayout swipeCheckboxConainer;
    public final FrameLayout swipeContent;
    public final LinearLayout swipeContentContainer;
    public final SwipeMenuView swipeLeft;
    public final SwipeMenuView swipeRight;

    private SwipeMenuItemViewBinding(SwipeMenuLayout swipeMenuLayout, CheckBox checkBox, LinearLayout linearLayout, FrameLayout frameLayout, LinearLayout linearLayout2, SwipeMenuView swipeMenuView, SwipeMenuView swipeMenuView2) {
        this.rootView = swipeMenuLayout;
        this.swipeCheckbox = checkBox;
        this.swipeCheckboxConainer = linearLayout;
        this.swipeContent = frameLayout;
        this.swipeContentContainer = linearLayout2;
        this.swipeLeft = swipeMenuView;
        this.swipeRight = swipeMenuView2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public SwipeMenuLayout getRoot() {
        return this.rootView;
    }

    public static SwipeMenuItemViewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SwipeMenuItemViewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.swipe_menu_item_view, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static SwipeMenuItemViewBinding bind(View view) {
        int i = R.id.swipe_checkbox;
        CheckBox checkBox = (CheckBox) ViewBindings.findChildViewById(view, i);
        if (checkBox != null) {
            i = R.id.swipe_checkbox_conainer;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
            if (linearLayout != null) {
                i = R.id.swipe_content;
                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
                if (frameLayout != null) {
                    i = R.id.swipe_content_container;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout2 != null) {
                        i = R.id.swipe_left;
                        SwipeMenuView swipeMenuView = (SwipeMenuView) ViewBindings.findChildViewById(view, i);
                        if (swipeMenuView != null) {
                            i = R.id.swipe_right;
                            SwipeMenuView swipeMenuView2 = (SwipeMenuView) ViewBindings.findChildViewById(view, i);
                            if (swipeMenuView2 != null) {
                                return new SwipeMenuItemViewBinding((SwipeMenuLayout) view, checkBox, linearLayout, frameLayout, linearLayout2, swipeMenuView, swipeMenuView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
