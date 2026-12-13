package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zui.notes.main.R;
import com.zui.notes.main.ui.TriangleView;

/* JADX INFO: loaded from: classes2.dex */
public final class PopWindowPictureLongClickBinding implements ViewBinding {
    public final LinearLayout popTextLinear;
    private final LinearLayout rootView;
    public final TriangleView triangleView;
    public final TextView tvBigPic;
    public final TextView tvOriginPic;
    public final TextView tvPicDelete;
    public final TextView tvPicSave;
    public final ImageView tvPopMenu;
    public final TextView tvSmallPic;
    public final View viewLeftBig;
    public final View viewLeftDelete;
    public final View viewLeftOrigin;
    public final View viewLeftSmall;

    private PopWindowPictureLongClickBinding(LinearLayout linearLayout, LinearLayout linearLayout2, TriangleView triangleView, TextView textView, TextView textView2, TextView textView3, TextView textView4, ImageView imageView, TextView textView5, View view, View view2, View view3, View view4) {
        this.rootView = linearLayout;
        this.popTextLinear = linearLayout2;
        this.triangleView = triangleView;
        this.tvBigPic = textView;
        this.tvOriginPic = textView2;
        this.tvPicDelete = textView3;
        this.tvPicSave = textView4;
        this.tvPopMenu = imageView;
        this.tvSmallPic = textView5;
        this.viewLeftBig = view;
        this.viewLeftDelete = view2;
        this.viewLeftOrigin = view3;
        this.viewLeftSmall = view4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static PopWindowPictureLongClickBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PopWindowPictureLongClickBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.pop_window_picture_long_click, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static PopWindowPictureLongClickBinding bind(View view) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        int i = R.id.pop_text_linear;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
        if (linearLayout != null) {
            i = R.id.triangle_view;
            TriangleView triangleView = (TriangleView) ViewBindings.findChildViewById(view, i);
            if (triangleView != null) {
                i = R.id.tv_big_pic;
                TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                if (textView != null) {
                    i = R.id.tv_origin_pic;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                    if (textView2 != null) {
                        i = R.id.tv_pic_delete;
                        TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView3 != null) {
                            i = R.id.tv_pic_save;
                            TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView4 != null) {
                                i = R.id.tv_pop_menu;
                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
                                if (imageView != null) {
                                    i = R.id.tv_small_pic;
                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView5 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.view_left_big))) != null && (viewFindChildViewById2 = ViewBindings.findChildViewById(view, (i = R.id.view_left_delete))) != null && (viewFindChildViewById3 = ViewBindings.findChildViewById(view, (i = R.id.view_left_origin))) != null && (viewFindChildViewById4 = ViewBindings.findChildViewById(view, (i = R.id.view_left_small))) != null) {
                                        return new PopWindowPictureLongClickBinding((LinearLayout) view, linearLayout, triangleView, textView, textView2, textView3, textView4, imageView, textView5, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
