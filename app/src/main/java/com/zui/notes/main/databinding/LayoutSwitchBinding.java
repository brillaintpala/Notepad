package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zui.notes.main.R;
import zui.widget.Switch;
import zui.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public final class LayoutSwitchBinding implements ViewBinding {
    public final RelativeLayout layoutSwitch;
    private final RelativeLayout rootView;
    public final TextView switchTitle;
    public final Switch switchWidget;

    private LayoutSwitchBinding(RelativeLayout relativeLayout, RelativeLayout relativeLayout2, TextView textView, Switch r4) {
        this.rootView = relativeLayout;
        this.layoutSwitch = relativeLayout2;
        this.switchTitle = textView;
        this.switchWidget = r4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static LayoutSwitchBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutSwitchBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_switch, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static LayoutSwitchBinding bind(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view;
        int i = R.id.switch_title;
        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
        if (textView != null) {
            i = R.id.switchWidget;
            Switch r3 = (Switch) ViewBindings.findChildViewById(view, i);
            if (r3 != null) {
                return new LayoutSwitchBinding(relativeLayout, relativeLayout, textView, r3);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
