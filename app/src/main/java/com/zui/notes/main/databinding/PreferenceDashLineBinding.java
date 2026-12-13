package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import com.zui.notes.main.R;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class PreferenceDashLineBinding implements ViewBinding {
    private final LinearLayout rootView;

    private PreferenceDashLineBinding(LinearLayout linearLayout) {
        this.rootView = linearLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static PreferenceDashLineBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PreferenceDashLineBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.preference_dash_line, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static PreferenceDashLineBinding bind(View view) {
        Objects.requireNonNull(view, "rootView");
        return new PreferenceDashLineBinding((LinearLayout) view);
    }
}
