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
public final class LayoutToolbarBinding implements ViewBinding {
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
    public final View spacerIconFive;
    public final View spacerIconFour;
    public final View spacerIconOne;
    public final View spacerIconSix;
    public final View spacerIconThree;
    public final View spacerIconTwo;
    public final View spacerLineFive;
    public final View spacerLineFour;
    public final View spacerLineOne;
    public final View spacerLineSix;
    public final View spacerLineThree;
    public final View spacerLineTwo;
    public final CheckBox toolbarPen;
    public final CheckBox toolbarRubber;
    public final CheckBox writing;

    private LayoutToolbarBinding(LinearLayout linearLayout, CheckBox checkBox, CheckBox checkBox2, View view, View view2, View view3, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout2, View view4, CheckBox checkBox3, View view5, View view6, View view7, View view8, View view9, View view10, View view11, View view12, View view13, View view14, View view15, View view16, CheckBox checkBox4, CheckBox checkBox5, CheckBox checkBox6) {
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
        this.spacerIconFive = view5;
        this.spacerIconFour = view6;
        this.spacerIconOne = view7;
        this.spacerIconSix = view8;
        this.spacerIconThree = view9;
        this.spacerIconTwo = view10;
        this.spacerLineFive = view11;
        this.spacerLineFour = view12;
        this.spacerLineOne = view13;
        this.spacerLineSix = view14;
        this.spacerLineThree = view15;
        this.spacerLineTwo = view16;
        this.toolbarPen = checkBox4;
        this.toolbarRubber = checkBox5;
        this.writing = checkBox6;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static LayoutToolbarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutToolbarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_toolbar, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static LayoutToolbarBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewFindChildViewById5;
        View viewFindChildViewById6;
        View viewFindChildViewById7;
        View viewFindChildViewById8;
        View viewFindChildViewById9;
        View viewFindChildViewById10;
        View viewFindChildViewById11;
        View viewFindChildViewById12;
        View viewFindChildViewById13;
        View viewFindChildViewById14;
        View viewFindChildViewById15;
        View viewFindChildViewById16;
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
                                    if (checkBox3 != null && (viewFindChildViewById5 = ViewBindings.findChildViewById(view, (i = R.id.spacer_icon_five))) != null && (viewFindChildViewById6 = ViewBindings.findChildViewById(view, (i = R.id.spacer_icon_four))) != null && (viewFindChildViewById7 = ViewBindings.findChildViewById(view, (i = R.id.spacer_icon_one))) != null && (viewFindChildViewById8 = ViewBindings.findChildViewById(view, (i = R.id.spacer_icon_six))) != null && (viewFindChildViewById9 = ViewBindings.findChildViewById(view, (i = R.id.spacer_icon_three))) != null && (viewFindChildViewById10 = ViewBindings.findChildViewById(view, (i = R.id.spacer_icon_two))) != null && (viewFindChildViewById11 = ViewBindings.findChildViewById(view, (i = R.id.spacer_line_five))) != null && (viewFindChildViewById12 = ViewBindings.findChildViewById(view, (i = R.id.spacer_line_four))) != null && (viewFindChildViewById13 = ViewBindings.findChildViewById(view, (i = R.id.spacer_line_one))) != null && (viewFindChildViewById14 = ViewBindings.findChildViewById(view, (i = R.id.spacer_line_six))) != null && (viewFindChildViewById15 = ViewBindings.findChildViewById(view, (i = R.id.spacer_line_three))) != null && (viewFindChildViewById16 = ViewBindings.findChildViewById(view, (i = R.id.spacer_line_two))) != null) {
                                        i = R.id.toolbar_pen;
                                        CheckBox checkBox4 = (CheckBox) ViewBindings.findChildViewById(view, i);
                                        if (checkBox4 != null) {
                                            i = R.id.toolbar_rubber;
                                            CheckBox checkBox5 = (CheckBox) ViewBindings.findChildViewById(view, i);
                                            if (checkBox5 != null) {
                                                i = R.id.writing;
                                                CheckBox checkBox6 = (CheckBox) ViewBindings.findChildViewById(view, i);
                                                if (checkBox6 != null) {
                                                    return new LayoutToolbarBinding((LinearLayout) view, checkBox, checkBox2, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, imageView, imageView2, imageView3, imageView4, linearLayout, viewFindChildViewById4, checkBox3, viewFindChildViewById5, viewFindChildViewById6, viewFindChildViewById7, viewFindChildViewById8, viewFindChildViewById9, viewFindChildViewById10, viewFindChildViewById11, viewFindChildViewById12, viewFindChildViewById13, viewFindChildViewById14, viewFindChildViewById15, viewFindChildViewById16, checkBox4, checkBox5, checkBox6);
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
