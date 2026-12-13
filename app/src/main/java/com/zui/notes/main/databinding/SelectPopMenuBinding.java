package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zui.notes.main.R;
import com.zui.notes.main.ui.TriangleView;

/* JADX INFO: loaded from: classes2.dex */
public final class SelectPopMenuBinding implements ViewBinding {
    public final ImageView ivPopMenu;
    private final LinearLayout rootView;
    public final TextView selectCopy;
    public final TextView selectCopyText;
    public final TextView selectDelete;
    public final TextView selectSave;
    public final TextView selectShare;
    public final LinearLayout textLinear;
    public final TriangleView triangleView;
    public final View viewLeftCopy;
    public final View viewLeftDelete;
    public final View viewLeftSave;
    public final View viewLeftShare;

    private SelectPopMenuBinding(LinearLayout linearLayout, ImageView imageView, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, LinearLayout linearLayout2, TriangleView triangleView, View view, View view2, View view3, View view4) {
        this.rootView = linearLayout;
        this.ivPopMenu = imageView;
        this.selectCopy = textView;
        this.selectCopyText = textView2;
        this.selectDelete = textView3;
        this.selectSave = textView4;
        this.selectShare = textView5;
        this.textLinear = linearLayout2;
        this.triangleView = triangleView;
        this.viewLeftCopy = view;
        this.viewLeftDelete = view2;
        this.viewLeftSave = view3;
        this.viewLeftShare = view4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static SelectPopMenuBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SelectPopMenuBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.select_pop_menu, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static SelectPopMenuBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        int i = R.id.iv_pop_menu;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.select_copy;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.select_copy_text;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.select_delete;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView3 != null) {
                        i = R.id.select_save;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView4 != null) {
                            i = R.id.select_share;
                            TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView5 != null) {
                                i = R.id.text_linear;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout != null) {
                                    i = R.id.triangle_view;
                                    TriangleView triangleView = (TriangleView) ViewBindings.findChildViewById(view, i);
                                    if (triangleView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.view_left_copy))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.view_left_delete))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.view_left_save))) != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.view_left_share))) != null) {
                                        return new SelectPopMenuBinding((LinearLayout) view, imageView, textView, textView2, textView3, textView4, textView5, linearLayout, triangleView, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
