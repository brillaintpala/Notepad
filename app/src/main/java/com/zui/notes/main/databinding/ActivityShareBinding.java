package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zui.notes.main.R;
import com.zui.notes.main.widget.ShareView;
import com.zui.notes.main.widget.tuya.SdkCustomView;

/* JADX INFO: loaded from: classes2.dex */
public final class ActivityShareBinding implements ViewBinding {
    public final ImageView exitSharePhoto;
    private final LinearLayout rootView;
    public final SdkCustomView sdkCustomView;
    public final LinearLayout shareActivityLayout;
    public final LinearLayout shareLayout;
    public final SharePhotoBottomLayoutBinding sharePhotoBottomBar;
    public final TextView sharePhotoSave;
    public final TextView sharePhotoTitle;
    public final ScrollView shareScrollView;
    public final TextView shareSlogan;
    public final ShareView shareView;
    public final RelativeLayout titleLayout;

    private ActivityShareBinding(LinearLayout linearLayout, ImageView imageView, SdkCustomView sdkCustomView, LinearLayout linearLayout2, LinearLayout linearLayout3, SharePhotoBottomLayoutBinding sharePhotoBottomLayoutBinding, TextView textView, TextView textView2, ScrollView scrollView, TextView textView3, ShareView shareView, RelativeLayout relativeLayout) {
        this.rootView = linearLayout;
        this.exitSharePhoto = imageView;
        this.sdkCustomView = sdkCustomView;
        this.shareActivityLayout = linearLayout2;
        this.shareLayout = linearLayout3;
        this.sharePhotoBottomBar = sharePhotoBottomLayoutBinding;
        this.sharePhotoSave = textView;
        this.sharePhotoTitle = textView2;
        this.shareScrollView = scrollView;
        this.shareSlogan = textView3;
        this.shareView = shareView;
        this.titleLayout = relativeLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ActivityShareBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ActivityShareBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_share, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ActivityShareBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.exit_share_photo;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.sdk_custom_view;
            SdkCustomView sdkCustomView = (SdkCustomView) ViewBindings.findChildViewById(view, i);
            if (sdkCustomView != null) {
                i = R.id.share_activity_layout;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                if (linearLayout != null) {
                    i = R.id.share_layout;
                    LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                    if (linearLayout2 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.share_photo_bottom_bar))) != null) {
                        SharePhotoBottomLayoutBinding sharePhotoBottomLayoutBindingBind = SharePhotoBottomLayoutBinding.bind(viewFindChildViewById);
                        i = R.id.share_photo_save;
                        TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                        if (textView != null) {
                            i = R.id.share_photo_title;
                            TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView2 != null) {
                                i = R.id.share_scroll_view;
                                ScrollView scrollView = (ScrollView) ViewBindings.findChildViewById(view, i);
                                if (scrollView != null) {
                                    i = R.id.share_slogan;
                                    TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                    if (textView3 != null) {
                                        i = R.id.share_view;
                                        ShareView shareView = (ShareView) ViewBindings.findChildViewById(view, i);
                                        if (shareView != null) {
                                            i = R.id.title_layout;
                                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                            if (relativeLayout != null) {
                                                return new ActivityShareBinding((LinearLayout) view, imageView, sdkCustomView, linearLayout, linearLayout2, sharePhotoBottomLayoutBindingBind, textView, textView2, scrollView, textView3, shareView, relativeLayout);
                                            }
                                        }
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
