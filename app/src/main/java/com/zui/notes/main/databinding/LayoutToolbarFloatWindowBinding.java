package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zui.notes.main.R;

/* JADX INFO: loaded from: classes2.dex */
public final class LayoutToolbarFloatWindowBinding implements ViewBinding {
    public final CheckBox autoshape;
    public final CheckBox colorNormal;
    public final View dividerColorLeft;
    public final View dividerColorRight;
    public final View dividerNextRight;
    public final ImageView noteBack;
    public final ImageView noteKeyboard;
    public final ImageView noteMore;
    public final ImageView noteNext;
    public final LinearLayout noteToolbar;
    public final View noteToolbarDragView;
    private final LinearLayout rootView;
    public final CheckBox selectLoop;
    public final CheckBox toolbarPen;
    public final CheckBox toolbarRubber;
    public final CheckBox writing;

    private LayoutToolbarFloatWindowBinding(LinearLayout linearLayout, CheckBox checkBox, CheckBox checkBox2, View view, View view2, View view3, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout2, View view4, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, CheckBox checkBox6) {
        this.rootView = linearLayout;
        this.autoshape = checkBox;
        this.colorNormal = checkBox2;
        this.dividerColorLeft = view;
        this.dividerColorRight = view2;
        this.dividerNextRight = view3;
        this.noteBack = imageView;
        this.noteKeyboard = imageView2;
        this.noteMore = imageView3;
        this.noteNext = imageView4;
        this.noteToolbar = linearLayout2;
        this.noteToolbarDragView = view4;
        this.selectLoop = checkBox3;
        this.toolbarPen = checkBox4;
        this.toolbarRubber = checkBox5;
        this.writing = checkBox6;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static LayoutToolbarFloatWindowBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutToolbarFloatWindowBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_toolbar_float_window, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static LayoutToolbarFloatWindowBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        int i = R.id.autoshape;
        CheckBox checkBox = (CheckBox) ViewBindings.findChildViewById(view, i);
        if (checkBox != null) {
            i = R.id.color_normal;
            CheckBox checkBox2 = (CheckBox) ViewBindings.findChildViewById(view, i);
            if (checkBox2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.divider_color_left))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.divider_color_right))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.divider_next_right))) != null) {
                i = R.id.note_back;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    i = R.id.note_keyboard;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView2 != null) {
                        i = R.id.note_more;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView3 != null) {
                            i = R.id.note_next;
                            ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView4 != null) {
                                i = R.id.note_toolbar;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.note_toolbar_drag_view))) != null) {
                                    i = R.id.select_loop;
                                    CheckBox checkBox3 = (CheckBox) ViewBindings.findChildViewById(view, i);
                                    if (checkBox3 != null) {
                                        i = R.id.toolbar_pen;
                                        CheckBox checkBox4 = (CheckBox) ViewBindings.findChildViewById(view, i);
                                        if (checkBox4 != null) {
                                            i = R.id.toolbar_rubber;
                                            CheckBox checkBox5 = (CheckBox) ViewBindings.findChildViewById(view, i);
                                            if (checkBox5 != null) {
                                                i = R.id.writing;
                                                CheckBox checkBox6 = (CheckBox) ViewBindings.findChildViewById(view, i);
                                                if (checkBox6 != null) {
                                                    return new LayoutToolbarFloatWindowBinding((LinearLayout) view, checkBox, checkBox2, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, imageView, imageView2, imageView3, imageView4, linearLayout, viewFindChildViewById4, checkBox3, checkBox4, checkBox5, checkBox6);
                                                }
                                            }
                                        }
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
