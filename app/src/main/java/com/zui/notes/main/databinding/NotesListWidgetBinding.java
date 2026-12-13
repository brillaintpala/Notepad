package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zui.notes.main.R;

/* JADX INFO: loaded from: classes2.dex */
public final class NotesListWidgetBinding implements ViewBinding {
    public final FrameLayout background;
    private final FrameLayout rootView;
    public final Button widgetBtnAdd;
    public final TextView widgetListTvNoData;
    public final TextView widgetListTvNoDataRow;
    public final ListView widgetListView;
    public final RelativeLayout widgetRlItem;
    public final TextView widgetTvTitle;

    private NotesListWidgetBinding(FrameLayout frameLayout, FrameLayout frameLayout2, Button button, TextView textView, TextView textView2, ListView listView, RelativeLayout relativeLayout, TextView textView3) {
        this.rootView = frameLayout;
        this.background = frameLayout2;
        this.widgetBtnAdd = button;
        this.widgetListTvNoData = textView;
        this.widgetListTvNoDataRow = textView2;
        this.widgetListView = listView;
        this.widgetRlItem = relativeLayout;
        this.widgetTvTitle = textView3;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static NotesListWidgetBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NotesListWidgetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.notes_list_widget, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static NotesListWidgetBinding bind(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i = R.id.widgetBtnAdd;
        Button button = (Button) ViewBindings.findChildViewById(view, i);
        if (button != null) {
            i = R.id.widgetListTvNoData;
            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
            if (textView != null) {
                i = R.id.widgetListTvNoDataRow;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView2 != null) {
                    i = R.id.widgetListView;
                    ListView listView = (ListView) ViewBindings.findChildViewById(view, i);
                    if (listView != null) {
                        i = R.id.widgetRlItem;
                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                        if (relativeLayout != null) {
                            i = R.id.widgetTvTitle;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView3 != null) {
                                return new NotesListWidgetBinding(frameLayout, frameLayout, button, textView, textView2, listView, relativeLayout, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
