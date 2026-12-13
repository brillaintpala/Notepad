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

/* JADX INFO: loaded from: classes2.dex */
public final class LayoutDialogAiBinding implements ViewBinding {
    public final TextView dialogTitle;
    public final TextView dialogTitle2;
    public final TextView graffitiAndShorthand;
    public final ImageView imgAi;
    private final LinearLayout rootView;

    private LayoutDialogAiBinding(LinearLayout linearLayout, TextView textView, TextView textView2, TextView textView3, ImageView imageView) {
        this.rootView = linearLayout;
        this.dialogTitle = textView;
        this.dialogTitle2 = textView2;
        this.graffitiAndShorthand = textView3;
        this.imgAi = imageView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static LayoutDialogAiBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutDialogAiBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_dialog_ai, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static LayoutDialogAiBinding bind(View view) {
        TextView textView = (TextView) ViewBindings.findChildViewById(view, R.id.dialog_title);
        int i = R.id.dialog_title2;
        TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView2 != null) {
            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, R.id.graffiti_and_shorthand);
            i = R.id.img_ai;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView != null) {
                return new LayoutDialogAiBinding((LinearLayout) view, textView, textView2, textView3, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
