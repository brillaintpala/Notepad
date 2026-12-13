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
public final class PenpopVerticalStartBinding implements ViewBinding {
    public final LinearLayout lll;
    public final RadioButton penImgOne;
    public final RadioButton penImgTwo;
    public final RadioButton penSizeExtralarge;
    public final RadioButton penSizeExtrasmall;
    public final RadioButton penSizeLarge;
    public final RadioButton penSizeMiddle;
    public final RadioButton penSizeSmall;
    public final RadioGroup rgPenImg;
    public final RadioGroup rgPenSize;
    private final LinearLayout rootView;
    public final LinearLayout tvOneList;
    public final LinearLayout tvTwoList;
    public final View viewClear;

    private PenpopVerticalStartBinding(LinearLayout linearLayout, LinearLayout linearLayout2, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, RadioButton radioButton4, RadioButton radioButton5, RadioButton radioButton6, RadioButton radioButton7, RadioGroup radioGroup, RadioGroup radioGroup2, LinearLayout linearLayout3, LinearLayout linearLayout4, View view) {
        this.rootView = linearLayout;
        this.lll = linearLayout2;
        this.penImgOne = radioButton;
        this.penImgTwo = radioButton2;
        this.penSizeExtralarge = radioButton3;
        this.penSizeExtrasmall = radioButton4;
        this.penSizeLarge = radioButton5;
        this.penSizeMiddle = radioButton6;
        this.penSizeSmall = radioButton7;
        this.rgPenImg = radioGroup;
        this.rgPenSize = radioGroup2;
        this.tvOneList = linearLayout3;
        this.tvTwoList = linearLayout4;
        this.viewClear = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static PenpopVerticalStartBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static PenpopVerticalStartBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.penpop_vertical_start, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static PenpopVerticalStartBinding bind(View view) {
        View viewFindChildViewById;
        LinearLayout linearLayout = (LinearLayout) view;
        int i = R.id.pen_img_one;
        RadioButton radioButton = (RadioButton) ViewBindings.findChildViewById(view, i);
        if (radioButton != null) {
            i = R.id.pen_img_two;
            RadioButton radioButton2 = (RadioButton) ViewBindings.findChildViewById(view, i);
            if (radioButton2 != null) {
                i = R.id.pen_size_extralarge;
                RadioButton radioButton3 = (RadioButton) ViewBindings.findChildViewById(view, i);
                if (radioButton3 != null) {
                    i = R.id.pen_size_extrasmall;
                    RadioButton radioButton4 = (RadioButton) ViewBindings.findChildViewById(view, i);
                    if (radioButton4 != null) {
                        i = R.id.pen_size_large;
                        RadioButton radioButton5 = (RadioButton) ViewBindings.findChildViewById(view, i);
                        if (radioButton5 != null) {
                            i = R.id.pen_size_middle;
                            RadioButton radioButton6 = (RadioButton) ViewBindings.findChildViewById(view, i);
                            if (radioButton6 != null) {
                                i = R.id.pen_size_small;
                                RadioButton radioButton7 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                if (radioButton7 != null) {
                                    i = R.id.rg_pen_img;
                                    RadioGroup radioGroup = (RadioGroup) ViewBindings.findChildViewById(view, i);
                                    if (radioGroup != null) {
                                        i = R.id.rg_pen_size;
                                        RadioGroup radioGroup2 = (RadioGroup) ViewBindings.findChildViewById(view, i);
                                        if (radioGroup2 != null) {
                                            i = R.id.tv_one_list;
                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                            if (linearLayout2 != null) {
                                                i = R.id.tv_two_list;
                                                LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                                if (linearLayout3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.view_clear))) != null) {
                                                    return new PenpopVerticalStartBinding(linearLayout, linearLayout, radioButton, radioButton2, radioButton3, radioButton4, radioButton5, radioButton6, radioButton7, radioGroup, radioGroup2, linearLayout2, linearLayout3, viewFindChildViewById);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
