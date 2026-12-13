package com.zui.notes.main.ui.guide;

import android.content.Context;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.Fragment;
import com.zui.notes.main.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FragmentGraffiti.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\b\u0010\f\u001a\u00020\rH\u0002J&\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/zui/notes/main/ui/guide/FragmentGraffiti;", "Landroidx/fragment/app/Fragment;", "isDarkMode", "", "(Z)V", "graffitiText", "Landroid/widget/TextView;", "titleText", "initView", "", "view", "Landroid/view/View;", "layoutId", "", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "Companion", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FragmentGraffiti extends Fragment {
    private static final int CH_MAX_LINES = 2;
    private TextView graffitiText;
    private final boolean isDarkMode;
    private TextView titleText;

    public FragmentGraffiti() {
        this(false, 1, null);
    }

    public FragmentGraffiti(boolean z) {
        this.isDarkMode = z;
    }

    public /* synthetic */ FragmentGraffiti(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View view = inflater.inflate(layoutId(), container, false);
        Intrinsics.checkNotNullExpressionValue(view, "view");
        initView(view);
        return view;
    }

    private final int layoutId() {
        return R.layout.layout_dialog_graffiti;
    }

    private final void initView(View view) {
        Context context;
        this.titleText = (TextView) view.findViewById(R.id.dialog_title);
        this.graffitiText = (TextView) view.findViewById(R.id.dialog_title2);
        if (this.isDarkMode && (context = getContext()) != null) {
            TextView textView = this.titleText;
            if (textView != null) {
                textView.setTextColor(context.getColor(R.color.guide_pages_title_night));
            }
            TextView textView2 = this.graffitiText;
            if (textView2 != null) {
                textView2.setTextColor(context.getColor(R.color.guide_pages_content_night));
            }
        }
        TextView textView3 = this.graffitiText;
        if (textView3 != null) {
            textView3.setMovementMethod(ScrollingMovementMethod.getInstance());
        }
        TextView textView4 = this.graffitiText;
        if (textView4 != null) {
            textView4.setText(R.string.graffiti_and_shorthand_summary_phone);
        }
        TextView textView5 = this.graffitiText;
        if (textView5 == null) {
            return;
        }
        textView5.setGravity(GravityCompat.START);
    }
}
