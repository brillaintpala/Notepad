package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zui.notes.main.R;
import com.zui.notes.main.ui.guide.adapter.CircleIndicator;

/* JADX INFO: loaded from: classes2.dex */
public final class ActivityRemoteControlBinding implements ViewBinding {
    public final LinearLayout activityMain;
    public final Button dialogCancel;
    public final CircleIndicator indicator1;
    private final LinearLayout rootView;
    public final View viewPager;

    private ActivityRemoteControlBinding(LinearLayout linearLayout, LinearLayout linearLayout2, Button button, CircleIndicator circleIndicator, View view) {
        this.rootView = linearLayout;
        this.activityMain = linearLayout2;
        this.dialogCancel = button;
        this.indicator1 = circleIndicator;
        this.viewPager = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ActivityRemoteControlBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityRemoteControlBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_remote_control, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityRemoteControlBinding bind(View view) {
        View viewFindChildViewById;
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.dialog_cancel;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.indicator1;
            CircleIndicator circleIndicator = (CircleIndicator) ViewBindings.findChildViewById(view, i);
            if (circleIndicator != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.view_Pager))) != null) {
                return new ActivityRemoteControlBinding(linearLayout, linearLayout, button, circleIndicator, viewFindChildViewById);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
