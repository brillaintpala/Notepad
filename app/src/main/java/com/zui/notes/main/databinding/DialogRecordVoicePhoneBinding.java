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
public final class DialogRecordVoicePhoneBinding implements ViewBinding {
    public final ImageView ivComplete;
    private final RelativeLayout rootView;
    public final TextView tvLength;
    public final AnimBar voiceLine;

    private DialogRecordVoicePhoneBinding(RelativeLayout relativeLayout, ImageView imageView, TextView textView, AnimBar animBar) {
        this.rootView = relativeLayout;
        this.ivComplete = imageView;
        this.tvLength = textView;
        this.voiceLine = animBar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static DialogRecordVoicePhoneBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogRecordVoicePhoneBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_record_voice_phone, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogRecordVoicePhoneBinding bind(View view) {
        int i = R.id.iv_complete;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.tv_length;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.voiceLine;
                AnimBar animBar = (AnimBar) ViewBindings.findChildViewById(view, i);
                if (animBar != null) {
                    return new DialogRecordVoicePhoneBinding((RelativeLayout) view, imageView, textView, animBar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
