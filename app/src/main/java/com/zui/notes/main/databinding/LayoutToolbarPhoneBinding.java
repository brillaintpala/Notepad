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
public final class LayoutToolbarPhoneBinding implements ViewBinding {
    public final CheckBox autoshape;
    public final CheckBox colorNormal;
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
    public final View viewLeft;
    public final View viewRight;
    public final View viewTh;
    public final CheckBox writing;

    private LayoutToolbarPhoneBinding(LinearLayout linearLayout, CheckBox checkBox, CheckBox checkBox2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout2, View view, CheckBox checkBox3, CheckBox checkBox4, CheckBox checkBox5, View view2, View view3, View view4, CheckBox checkBox6) {
        this.rootView = linearLayout;
        this.autoshape = checkBox;
        this.colorNormal = checkBox2;
        this.noteBack = imageView;
        this.noteKeyboard = imageView2;
        this.noteMore = imageView3;
        this.noteNext = imageView4;
        this.noteToolbar = linearLayout2;
        this.noteToolbarDragView = view;
        this.selectLoop = checkBox3;
        this.toolbarPen = checkBox4;
        this.toolbarRubber = checkBox5;
        this.viewLeft = view2;
        this.viewRight = view3;
        this.viewTh = view4;
        this.writing = checkBox6;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static LayoutToolbarPhoneBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutToolbarPhoneBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_toolbar_phone, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static LayoutToolbarPhoneBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        int i = R.id.autoshape;
        CheckBox checkBox = (CheckBox) ViewBindings.findChildViewById(view, i);
        if (checkBox != null) {
            i = R.id.color_normal;
            CheckBox checkBox2 = (CheckBox) ViewBindings.findChildViewById(view, i);
            if (checkBox2 != null) {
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
                                if (linearLayout != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.note_toolbar_drag_view))) != null) {
                                    i = R.id.select_loop;
                                    CheckBox checkBox3 = (CheckBox) ViewBindings.findChildViewById(view, i);
                                    if (checkBox3 != null) {
                                        i = R.id.toolbar_pen;
                                        CheckBox checkBox4 = (CheckBox) ViewBindings.findChildViewById(view, i);
                                        if (checkBox4 != null) {
                                            i = R.id.toolbar_rubber;
                                            CheckBox checkBox5 = (CheckBox) ViewBindings.findChildViewById(view, i);
                                            if (checkBox5 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.view_left))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.view_right))) != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.view_th))) != null) {
                                                i = R.id.writing;
                                                CheckBox checkBox6 = (CheckBox) ViewBindings.findChildViewById(view, i);
                                                if (checkBox6 != null) {
                                                    return new LayoutToolbarPhoneBinding((LinearLayout) view, checkBox, checkBox2, imageView, imageView2, imageView3, imageView4, linearLayout, viewFindChildViewById, checkBox3, checkBox4, checkBox5, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4, checkBox6);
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
