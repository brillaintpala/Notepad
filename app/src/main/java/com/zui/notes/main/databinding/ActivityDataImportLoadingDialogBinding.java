package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import com.zui.notes.main.R;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class ActivityDataImportLoadingDialogBinding implements ViewBinding {
    private final LinearLayout rootView;

    private ActivityDataImportLoadingDialogBinding(LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ActivityDataImportLoadingDialogBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityDataImportLoadingDialogBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_data_import_loading_dialog, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityDataImportLoadingDialogBinding bind(View view) {
        Objects.requireNonNull(view, "rootView");
        return new ActivityDataImportLoadingDialogBinding((LinearLayout) view);
    }
}
