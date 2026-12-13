package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zui.notes.main.R;
import com.zui.notes.main.ui.edit.voice.line.AnimBar;

/* JADX INFO: loaded from: classes2.dex */
public final class DialogRecordVoiceBinding implements ViewBinding {
    public final ImageView ivComplete;
    private final RelativeLayout rootView;
    public final TextView tvLength;
    public final RelativeLayout voiceButtonLayout;
    public final AnimBar voiceLine;

    private DialogRecordVoiceBinding(RelativeLayout relativeLayout, ImageView imageView, TextView textView, RelativeLayout relativeLayout2, AnimBar animBar) {
        this.rootView = relativeLayout;
        this.ivComplete = imageView;
        this.tvLength = textView;
        this.voiceButtonLayout = relativeLayout2;
        this.voiceLine = animBar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static DialogRecordVoiceBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogRecordVoiceBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_record_voice, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogRecordVoiceBinding bind(View view) {
        int i = R.id.iv_complete;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.tv_length;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                RelativeLayout relativeLayout = (RelativeLayout) view;
                i = R.id.voiceLine;
                AnimBar animBar = (AnimBar) ViewBindings.findChildViewById(view, i);
                if (animBar != null) {
                    return new DialogRecordVoiceBinding(relativeLayout, imageView, textView, relativeLayout, animBar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
