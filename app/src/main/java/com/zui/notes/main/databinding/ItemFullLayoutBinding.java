package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zui.notes.main.R;
import com.zui.notes.main.utils.RadiuImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class ItemFullLayoutBinding implements ViewBinding {
    public final ImageView aiNoteState;
    public final ImageView aiNoteTypeIv;
    public final View firstCheckbox;
    public final CheckBox itemEditCheckbox;
    public final ConstraintLayout itemInfoLayout;
    public final LinearLayout itemInfoLl;
    public final ImageView itemIvVoice;
    public final RadiuImageView itemPictureFirst;
    public final RadiuImageView itemPictureSecond;
    public final RadiuImageView itemPictureThird;
    public final TextView itemTvContentOne;
    public final TextView itemTvContentTwo;
    public final TextView itemTvTime;
    public final TextView itemTvTitle;
    private final ConstraintLayout rootView;
    public final View secondCheckbox;

    private ItemFullLayoutBinding(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, View view, CheckBox checkBox, ConstraintLayout constraintLayout2, LinearLayout linearLayout, ImageView imageView3, RadiuImageView radiuImageView, RadiuImageView radiuImageView2, RadiuImageView radiuImageView3, TextView textView, TextView textView2, TextView textView3, TextView textView4, View view2) {
        this.rootView = constraintLayout;
        this.aiNoteState = imageView;
        this.aiNoteTypeIv = imageView2;
        this.firstCheckbox = view;
        this.itemEditCheckbox = checkBox;
        this.itemInfoLayout = constraintLayout2;
        this.itemInfoLl = linearLayout;
        this.itemIvVoice = imageView3;
        this.itemPictureFirst = radiuImageView;
        this.itemPictureSecond = radiuImageView2;
        this.itemPictureThird = radiuImageView3;
        this.itemTvContentOne = textView;
        this.itemTvContentTwo = textView2;
        this.itemTvTime = textView3;
        this.itemTvTitle = textView4;
        this.secondCheckbox = view2;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemFullLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ItemFullLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.item_full_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ItemFullLayoutBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.ai_note_state;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.ai_note_type_iv;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.firstCheckbox))) != null) {
                i = R.id.item_edit_checkbox;
                CheckBox checkBox = (CheckBox) ViewBindings.findChildViewById(view, i);
                if (checkBox != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) view;
                    i = R.id.item_info_ll;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.item_iv_voice;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView3 != null) {
                            i = R.id.item_picture_first;
                            RadiuImageView radiuImageView = (RadiuImageView) ViewBindings.findChildViewById(view, i);
                            if (radiuImageView != null) {
                                i = R.id.item_picture_second;
                                RadiuImageView radiuImageView2 = (RadiuImageView) ViewBindings.findChildViewById(view, i);
                                if (radiuImageView2 != null) {
                                    i = R.id.item_picture_third;
                                    RadiuImageView radiuImageView3 = (RadiuImageView) ViewBindings.findChildViewById(view, i);
                                    if (radiuImageView3 != null) {
                                        i = R.id.item_tv_content_one;
                                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView != null) {
                                            i = R.id.item_tv_content_two;
                                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView2 != null) {
                                                i = R.id.item_tv_time;
                                                TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView3 != null) {
                                                    i = R.id.item_tv_title;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView4 != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.secondCheckbox))) != null) {
                                                        return new ItemFullLayoutBinding(constraintLayout, imageView, imageView2, viewFindChildViewById, checkBox, constraintLayout, linearLayout, imageView3, radiuImageView, radiuImageView2, radiuImageView3, textView, textView2, textView3, textView4, viewFindChildViewById2);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
