package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zui.notes.main.R;

/* JADX INFO: loaded from: classes2.dex */
public final class DialogNotesDataImportTipsBinding implements ViewBinding {
    public final Button dialogDataImportButton;
    public final TextView guidePagesTitle;
    private final LinearLayout rootView;
    public final ImageView suibiIcon;

    private DialogNotesDataImportTipsBinding(LinearLayout linearLayout, Button button, TextView textView, ImageView imageView) {
        this.rootView = linearLayout;
        this.dialogDataImportButton = button;
        this.guidePagesTitle = textView;
        this.suibiIcon = imageView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DialogNotesDataImportTipsBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static DialogNotesDataImportTipsBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.dialog_notes_data_import_tips, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static DialogNotesDataImportTipsBinding bind(View view) {
        int i = R.id.dialog_data_import_button;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.guide_pages_title;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.suibi_icon;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView != null) {
                    return new DialogNotesDataImportTipsBinding((LinearLayout) view, button, textView, imageView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
