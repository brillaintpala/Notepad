package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zui.notes.main.R;

/* JADX INFO: loaded from: classes2.dex */
public final class PreviewFragmentActionbarBinding implements ViewBinding {
    public final ImageView backMain;
    public final EditImageBottomBarBinding editActivityBottomImageLl;
    public final EditBottomBarBinding editActivityBottomLl;
    public final ImageView fullScreen;
    public final ImageView ivTitleShowShare;
    public final RelativeLayout previewTitleLayout;
    public final LinearLayout rlTitleShowDateLayout;
    private final RelativeLayout rootView;
    public final TextView tvTitleEditFinish;
    public final TextView tvTitleEditName;
    public final TextView tvTitleShowDate;
    public final TextView tvTitleShowTime;

    private PreviewFragmentActionbarBinding(RelativeLayout relativeLayout, ImageView imageView, EditImageBottomBarBinding editImageBottomBarBinding, EditBottomBarBinding editBottomBarBinding, ImageView imageView2, ImageView imageView3, RelativeLayout relativeLayout2, LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.rootView = relativeLayout;
        this.backMain = imageView;
        this.editActivityBottomImageLl = editImageBottomBarBinding;
        this.editActivityBottomLl = editBottomBarBinding;
        this.fullScreen = imageView2;
        this.ivTitleShowShare = imageView3;
        this.previewTitleLayout = relativeLayout2;
        this.rlTitleShowDateLayout = linearLayout;
        this.tvTitleEditFinish = textView;
        this.tvTitleEditName = textView2;
        this.tvTitleShowDate = textView3;
        this.tvTitleShowTime = textView4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static PreviewFragmentActionbarBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PreviewFragmentActionbarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.preview_fragment_actionbar, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static PreviewFragmentActionbarBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.back_main;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.edit_activity_bottom_image_ll))) != null) {
            EditImageBottomBarBinding editImageBottomBarBindingBind = EditImageBottomBarBinding.bind(viewFindChildViewById);
            i = R.id.edit_activity_bottom_ll;
            View viewFindChildViewById2 = ViewBindings.findChildViewById(view, i);
            if (viewFindChildViewById2 != null) {
                EditBottomBarBinding editBottomBarBindingBind = EditBottomBarBinding.bind(viewFindChildViewById2);
                i = R.id.full_screen;
                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView2 != null) {
                    i = R.id.iv_title_show_share;
                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView3 != null) {
                        RelativeLayout relativeLayout = (RelativeLayout) view;
                        i = R.id.rl_title_show_date_layout;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.tv_title_edit_finish;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.tv_title_edit_name;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    i = R.id.tv_title_show_date;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        i = R.id.tv_title_show_time;
                                        TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                        if (textView4 != null) {
                                            return new PreviewFragmentActionbarBinding(relativeLayout, imageView, editImageBottomBarBindingBind, editBottomBarBindingBind, imageView2, imageView3, relativeLayout, linearLayout, textView, textView2, textView3, textView4);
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
