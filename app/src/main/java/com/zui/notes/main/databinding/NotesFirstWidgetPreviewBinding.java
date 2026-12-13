package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewbinding.ViewBinding;
import com.zui.notes.main.R;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class NotesFirstWidgetPreviewBinding implements ViewBinding {
    private final ImageView rootView;

    private NotesFirstWidgetPreviewBinding(ImageView imageView) {
        this.rootView = imageView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ImageView getRoot() {
        return this.rootView;
    }

    public static NotesFirstWidgetPreviewBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NotesFirstWidgetPreviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.notes_first_widget_preview, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static NotesFirstWidgetPreviewBinding bind(View view) {
        Objects.requireNonNull(view, "rootView");
        return new NotesFirstWidgetPreviewBinding((ImageView) view);
    }
}
