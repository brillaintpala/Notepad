package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zui.notes.main.R;

/* JADX INFO: loaded from: classes2.dex */
public final class SharePhotoBottomLayoutBinding implements ViewBinding {
    public final ImageView moments;
    public final ImageView more;
    public final ImageView qq;
    private final LinearLayout rootView;
    public final View shareBgLineView;
    public final LinearLayout shareBtnContainer;
    public final ImageView wechat;
    public final ImageView weibo;

    private SharePhotoBottomLayoutBinding(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, View view, LinearLayout linearLayout2, ImageView imageView4, ImageView imageView5) {
        this.rootView = linearLayout;
        this.moments = imageView;
        this.more = imageView2;
        this.qq = imageView3;
        this.shareBgLineView = view;
        this.shareBtnContainer = linearLayout2;
        this.wechat = imageView4;
        this.weibo = imageView5;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static SharePhotoBottomLayoutBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static SharePhotoBottomLayoutBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.share_photo_bottom_layout, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static SharePhotoBottomLayoutBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.moments;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.more;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView2 != null) {
                i = R.id.qq;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.share_bg_line_view))) != null) {
                    i = R.id.share_btn_container;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout != null) {
                        i = R.id.wechat;
                        ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                        if (imageView4 != null) {
                            i = R.id.weibo;
                            ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(view, i);
                            if (imageView5 != null) {
                                return new SharePhotoBottomLayoutBinding((LinearLayout) view, imageView, imageView2, imageView3, viewFindChildViewById, linearLayout, imageView4, imageView5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
