package com.zui.notes.main.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.zui.notes.main.R;

/* JADX INFO: loaded from: classes2.dex */
public final class NotesFirstWidgetBinding implements ViewBinding {
    public final FrameLayout background;
    private final FrameLayout rootView;
    public final ImageView widFirstAiState;
    public final ImageView widFirstAiType;
    public final ImageView widFirstIvAudio;
    public final ImageView widFirstIvImage;
    public final LinearLayout widFirstLlNote;
    public final TextView widFirstTvSubtitle;
    public final TextView widFirstTvTitle;
    public final Button widgetFirstBtnAdd;
    public final RelativeLayout widgetFirstRlItem;
    public final TextView widgetFirstTvNoData;
    public final TextView widgetFirstTvNoDataRow;
    public final TextView widgetTvTitle;

    private NotesFirstWidgetBinding(FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, LinearLayout linearLayout, TextView textView, TextView textView2, Button button, RelativeLayout relativeLayout, TextView textView3, TextView textView4, TextView textView5) {
        this.rootView = frameLayout;
        this.background = frameLayout2;
        this.widFirstAiState = imageView;
        this.widFirstAiType = imageView2;
        this.widFirstIvAudio = imageView3;
        this.widFirstIvImage = imageView4;
        this.widFirstLlNote = linearLayout;
        this.widFirstTvSubtitle = textView;
        this.widFirstTvTitle = textView2;
        this.widgetFirstBtnAdd = button;
        this.widgetFirstRlItem = relativeLayout;
        this.widgetFirstTvNoData = textView3;
        this.widgetFirstTvNoDataRow = textView4;
        this.widgetTvTitle = textView5;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static NotesFirstWidgetBinding inflate(LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    public static NotesFirstWidgetBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.notes_first_widget, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    public static NotesFirstWidgetBinding bind(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i = R.id.widFirstAiState;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(view, i);
        if (imageView != null) {
            i = R.id.widFirstAiType;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(view, i);
            if (imageView2 != null) {
                i = R.id.widFirstIvAudio;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(view, i);
                if (imageView3 != null) {
                    i = R.id.widFirstIvImage;
                    ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(view, i);
                    if (imageView4 != null) {
                        i = R.id.widFirstLlNote;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(view, i);
                        if (linearLayout != null) {
                            i = R.id.widFirstTvSubtitle;
                            TextView textView = (TextView) ViewBindings.findChildViewById(view, i);
                            if (textView != null) {
                                i = R.id.widFirstTvTitle;
                                TextView textView2 = (TextView) ViewBindings.findChildViewById(view, i);
                                if (textView2 != null) {
                                    i = R.id.widgetFirstBtnAdd;
                                    Button button = (Button) ViewBindings.findChildViewById(view, i);
                                    if (button != null) {
                                        i = R.id.widgetFirstRlItem;
                                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(view, i);
                                        if (relativeLayout != null) {
                                            i = R.id.widgetFirstTvNoData;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(view, i);
                                            if (textView3 != null) {
                                                i = R.id.widgetFirstTvNoDataRow;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(view, i);
                                                if (textView4 != null) {
                                                    i = R.id.widgetTvTitle;
                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(view, i);
                                                    if (textView5 != null) {
                                                        return new NotesFirstWidgetBinding(frameLayout, frameLayout, imageView, imageView2, imageView3, imageView4, linearLayout, textView, textView2, button, relativeLayout, textView3, textView4, textView5);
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
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }
}
