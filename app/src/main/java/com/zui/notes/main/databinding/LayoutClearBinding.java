package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zui.notes.main.R;

/* JADX INFO: loaded from: classes2.dex */
public final class LayoutClearBinding implements ViewBinding {
    public final ConstraintLayout layoutRubber;
    public final RadioGroup rgRubberSize;
    public final RadioGroup rgRubberType;
    private final ConstraintLayout rootView;
    public final RadioButton rubberSizeExtralarge;
    public final RadioButton rubberSizeLarge;
    public final RadioButton rubberSizeMiddle;
    public final RadioButton rubberSizeSmall;
    public final CheckBox rubberTypeAll;
    public final RadioButton rubberTypeLine;
    public final RadioButton rubberTypePoint;
    public final View viewClear;

    private LayoutClearBinding(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, RadioGroup radioGroup, RadioGroup radioGroup2, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, RadioButton radioButton4, CheckBox checkBox, RadioButton radioButton5, RadioButton radioButton6, View view) {
        this.rootView = constraintLayout;
        this.layoutRubber = constraintLayout2;
        this.rgRubberSize = radioGroup;
        this.rgRubberType = radioGroup2;
        this.rubberSizeExtralarge = radioButton;
        this.rubberSizeLarge = radioButton2;
        this.rubberSizeMiddle = radioButton3;
        this.rubberSizeSmall = radioButton4;
        this.rubberTypeAll = checkBox;
        this.rubberTypeLine = radioButton5;
        this.rubberTypePoint = radioButton6;
        this.viewClear = view;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static LayoutClearBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static LayoutClearBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.layout_clear, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static LayoutClearBinding bind(View view) {
        View viewFindChildViewById;
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = R.id.rg_rubber_size;
        RadioGroup radioGroup = (RadioGroup) ViewBindings.findChildViewById(view, i);
        if (radioGroup != null) {
            i = R.id.rg_rubber_type;
            RadioGroup radioGroup2 = (RadioGroup) ViewBindings.findChildViewById(view, i);
            if (radioGroup2 != null) {
                i = R.id.rubber_size_extralarge;
                RadioButton radioButton = (RadioButton) ViewBindings.findChildViewById(view, i);
                if (radioButton != null) {
                    i = R.id.rubber_size_large;
                    RadioButton radioButton2 = (RadioButton) ViewBindings.findChildViewById(view, i);
                    if (radioButton2 != null) {
                        i = R.id.rubber_size_middle;
                        RadioButton radioButton3 = (RadioButton) ViewBindings.findChildViewById(view, i);
                        if (radioButton3 != null) {
                            i = R.id.rubber_size_small;
                            RadioButton radioButton4 = (RadioButton) ViewBindings.findChildViewById(view, i);
                            if (radioButton4 != null) {
                                i = R.id.rubber_type_all;
                                CheckBox checkBox = (CheckBox) ViewBindings.findChildViewById(view, i);
                                if (checkBox != null) {
                                    i = R.id.rubber_type_line;
                                    RadioButton radioButton5 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                    if (radioButton5 != null) {
                                        i = R.id.rubber_type_point;
                                        RadioButton radioButton6 = (RadioButton) ViewBindings.findChildViewById(view, i);
                                        if (radioButton6 != null && (viewFindChildViewById = ViewBindings.findChildViewById(view, (i = R.id.view_clear))) != null) {
                                            return new LayoutClearBinding(constraintLayout, constraintLayout, radioGroup, radioGroup2, radioButton, radioButton2, radioButton3, radioButton4, checkBox, radioButton5, radioButton6, viewFindChildViewById);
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
