package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zui.notes.main.R;

/* JADX INFO: loaded from: classes2.dex */
public final class LayoutAutoshapeVerticalBinding implements ViewBinding {
    public final RadioGroup autoshapeSize;
    public final LinearLayout lll;
    public final RadioButton penSizeExtralarge;
    public final RadioButton penSizeExtrasmall;
    public final RadioButton penSizeLarge;
    public final RadioButton penSizeMiddle;
    public final RadioButton penSizeSmall;
    private final LinearLayout rootView;

    private LayoutAutoshapeVerticalBinding(LinearLayout linearLayout, RadioGroup radioGroup, LinearLayout linearLayout2, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, RadioButton radioButton4, RadioButton radioButton5) {
        this.rootView = linearLayout;
        this.autoshapeSize = radioGroup;
        this.lll = linearLayout2;
        this.penSizeExtralarge = radioButton;
        this.penSizeExtrasmall = radioButton2;
        this.penSizeLarge = radioButton3;
        this.penSizeMiddle = radioButton4;
        this.penSizeSmall = radioButton5;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static LayoutAutoshapeVerticalBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutAutoshapeVerticalBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_autoshape_vertical, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static LayoutAutoshapeVerticalBinding bind(View view) {
        int i = R.id.autoshape_size;
        RadioGroup radioGroup = (RadioGroup) ViewBindings.findChildViewById(view, i);
        if (radioGroup != null) {
            LinearLayout linearLayout = (LinearLayout) view;
            i = R.id.pen_size_extralarge;
            RadioButton radioButton = (RadioButton) ViewBindings.findChildViewById(view, i);
            if (radioButton != null) {
                i = R.id.pen_size_extrasmall;
                RadioButton radioButton2 = (RadioButton) ViewBindings.findChildViewById(view, i);
                if (radioButton2 != null) {
                    i = R.id.pen_size_large;
                    RadioButton radioButton3 = (RadioButton) ViewBindings.findChildViewById(view, i);
                    if (radioButton3 != null) {
                        i = R.id.pen_size_middle;
                        RadioButton radioButton4 = (RadioButton) ViewBindings.findChildViewById(view, i);
                        if (radioButton4 != null) {
                            i = R.id.pen_size_small;
                            RadioButton radioButton5 = (RadioButton) ViewBindings.findChildViewById(view, i);
                            if (radioButton5 != null) {
                                return new LayoutAutoshapeVerticalBinding(linearLayout, radioGroup, linearLayout, radioButton, radioButton2, radioButton3, radioButton4, radioButton5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
