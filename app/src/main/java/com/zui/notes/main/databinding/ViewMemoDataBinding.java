package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.ink.data.MemoView;
import com.lenovo.api.stylusdraw.view.DoodleDragScaleView;
import com.zui.notes.main.R;

/* JADX INFO: loaded from: classes2.dex */
public final class ViewMemoDataBinding implements ViewBinding {
    public final NestedScrollView memoList;
    public final MemoView memoView;
    public final FrameLayout root;
    private final NestedScrollView rootView;
    public final DoodleDragScaleView stylusView;

    private ViewMemoDataBinding(NestedScrollView nestedScrollView, NestedScrollView nestedScrollView2, MemoView memoView, FrameLayout frameLayout, DoodleDragScaleView doodleDragScaleView) {
        this.rootView = nestedScrollView;
        this.memoList = nestedScrollView2;
        this.memoView = memoView;
        this.root = frameLayout;
        this.stylusView = doodleDragScaleView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public NestedScrollView getRoot() {
        return this.rootView;
    }

    public static ViewMemoDataBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ViewMemoDataBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.view_memo_data, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ViewMemoDataBinding bind(View view) {
        NestedScrollView nestedScrollView = (NestedScrollView) view;
        int i = R.id.memo_view;
        MemoView memoView = (MemoView) ViewBindings.findChildViewById(view, i);
        if (memoView != null) {
            i = R.id.root;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(view, i);
            if (frameLayout != null) {
                i = R.id.stylus_view;
                DoodleDragScaleView doodleDragScaleView = (DoodleDragScaleView) ViewBindings.findChildViewById(view, i);
                if (doodleDragScaleView != null) {
                    return new ViewMemoDataBinding(nestedScrollView, nestedScrollView, memoView, frameLayout, doodleDragScaleView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
