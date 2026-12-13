package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import com.zui.notes.main.R;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class ActivityOnePxBinding implements ViewBinding {
    private final ConstraintLayout rootView;

    private ActivityOnePxBinding(ConstraintLayout constraintLayout) {
        this.rootView = constraintLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityOnePxBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityOnePxBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_one_px, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityOnePxBinding bind(View view) {
        Objects.requireNonNull(view, "rootView");
        return new ActivityOnePxBinding((ConstraintLayout) view);
    }
}
