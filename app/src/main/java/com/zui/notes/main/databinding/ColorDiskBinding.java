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
import com.zui.notes.main.widget.ColorGridView;

/* JADX INFO: loaded from: classes2.dex */
public final class ColorDiskBinding implements ViewBinding {
    public final RadioButton colorBlack;
    public final RadioButton colorBlue;
    public final RadioButton colorGreen;
    public final View colorLine;
    public final RadioButton colorOrange;
    public final ColorGridView colorPicker;
    public final RadioButton colorRed;
    public final LinearLayout colorSelect;
    public final RadioButton colorYellow;
    public final LinearLayout layoutDisk;
    public final RadioGroup rgPenColor;
    private final LinearLayout rootView;

    private ColorDiskBinding(LinearLayout linearLayout, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, View view, RadioButton radioButton4, ColorGridView colorGridView, RadioButton radioButton5, LinearLayout linearLayout2, RadioButton radioButton6, LinearLayout linearLayout3, RadioGroup radioGroup) {
        this.rootView = linearLayout;
        this.colorBlack = radioButton;
        this.colorBlue = radioButton2;
        this.colorGreen = radioButton3;
        this.colorLine = view;
        this.colorOrange = radioButton4;
        this.colorPicker = colorGridView;
        this.colorRed = radioButton5;
        this.colorSelect = linearLayout2;
        this.colorYellow = radioButton6;
        this.layoutDisk = linearLayout3;
        this.rgPenColor = radioGroup;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ColorDiskBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static ColorDiskBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.color_disk, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static ColorDiskBinding bind(View view) {
        View viewFindChildViewById;
        int i = R.id.color_black;
        RadioButton radioButton = (RadioButton) ViewBindings.findChildViewById(view, i);
        if (radioButton != null) {
            i = R.id.color_blue;
            RadioButton radioButton2 = (RadioButton) ViewBindings.findChildViewById(view, i);
            if (radioButton2 != null) {
                i = R.id.color_green;
                RadioButton radioButton3 = (RadioButton) ViewBindings.findChildViewById(view, i);
                if (radioButton3 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.color_line))) != null) {
                    i = R.id.color_orange;
                    RadioButton radioButton4 = (RadioButton) ViewBindings.findChildViewById(view, i);
                    if (radioButton4 != null) {
                        i = R.id.color_picker;
                        ColorGridView colorGridView = (ColorGridView) ViewBindings.findChildViewById(view, i);
                        if (colorGridView != null) {
                            i = R.id.color_red;
                            RadioButton radioButton5 = (RadioButton) ViewBindings.findChildViewById(view, i);
                            if (radioButton5 != null) {
                                i = R.id.color_select;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                                if (linearLayout != null) {
                                    i = R.id.color_yellow;
                                    RadioButton radioButton6 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                    if (radioButton6 != null) {
                                        LinearLayout linearLayout2 = (LinearLayout) view;
                                        i = R.id.rg_pen_color;
                                        RadioGroup radioGroup = (RadioGroup) ViewBindings.findChildViewById(view, i);
                                        if (radioGroup != null) {
                                            return new ColorDiskBinding(linearLayout2, radioButton, radioButton2, radioButton3, viewFindChildViewById, radioButton4, colorGridView, radioButton5, linearLayout, radioButton6, linearLayout2, radioGroup);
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
