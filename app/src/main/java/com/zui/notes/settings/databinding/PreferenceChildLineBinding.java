package com.zui.notes.settings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.viewbinding.ViewBinding;
import com.zui.notes.settings.R;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class PreferenceChildLineBinding implements ViewBinding {
    private final View rootView;

    private PreferenceChildLineBinding(View view) {
        this.rootView = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    public View getRoot() {
        return this.rootView;
    }

    public static PreferenceChildLineBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PreferenceChildLineBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.preference_child_line, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static PreferenceChildLineBinding bind(View view) {
        Objects.requireNonNull(view, "rootView");
        return new PreferenceChildLineBinding(view);
    }
}
