package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zui.notes.main.R;
import com.zui.notes.main.ui.edit.voice.RoundProgressBar;
import com.zui.notes.main.ui.edit.voice.line.AnimBar;

/* JADX INFO: loaded from: classes2.dex */
public final class LayoutPopupwindowBottomVoiceBinding implements ViewBinding {
    public final RoundProgressBar popImgBtn;
    public final ImageView popImgClose;
    public final TextView popTvInfo;
    public final AnimBar popVoiceLineView;
    private final View rootView;

    private LayoutPopupwindowBottomVoiceBinding(View view, RoundProgressBar roundProgressBar, ImageView imageView, TextView textView, AnimBar animBar) {
        this.rootView = view;
        this.popImgBtn = roundProgressBar;
        this.popImgClose = imageView;
        this.popTvInfo = textView;
        this.popVoiceLineView = animBar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static LayoutPopupwindowBottomVoiceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutPopupwindowBottomVoiceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_popupwindow_bottom_voice, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static LayoutPopupwindowBottomVoiceBinding bind(View view) {
        int i = R.id.popImgBtn;
        RoundProgressBar roundProgressBar = (RoundProgressBar) ViewBindings.findChildViewById(view, i);
        if (roundProgressBar != null) {
            i = R.id.popImgClose;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                i = R.id.popTvInfo;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.popVoiceLineView;
                    AnimBar animBar = (AnimBar) ViewBindings.findChildViewById(view, i);
                    if (animBar != null) {
                        return new LayoutPopupwindowBottomVoiceBinding(view, roundProgressBar, imageView, textView, animBar);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
