package com.zui.notes.main.ui.guide;

import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.zui.notes.common.base.BaseJavaActivity;
import com.zui.notes.main.R;
import com.zui.notes.main.databinding.ActivityFeaturesBinding;
import com.zui.notes.main.ui.guide.adapter.FunctionAdapter;
import com.zui.notes.main.utils.DeviceUtils;
import com.zui.notes.utils.Logger;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FunctionActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\bH\u0016J\u0012\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u000fH\u0016J\b\u0010\u0017\u001a\u00020\u000fH\u0016J\b\u0010\u0018\u001a\u00020\u000fH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/zui/notes/main/ui/guide/FunctionActivity;", "Lcom/zui/notes/common/base/BaseJavaActivity;", "Lcom/zui/notes/main/databinding/ActivityFeaturesBinding;", "Landroid/view/View$OnClickListener;", "()V", "aiText", "Landroid/widget/TextView;", "aiView", "Landroid/view/View;", "graffitiText", "graffitiView", "mainText", "mainView", "textView", "initData", "", "initViews", "onClick", "v", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onResume", "setLayoutParams", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FunctionActivity extends BaseJavaActivity<ActivityFeaturesBinding> implements View.OnClickListener {
    private TextView aiText;
    private View aiView;
    private TextView graffitiText;
    private View graffitiView;
    private TextView mainText;
    private View mainView;
    private TextView textView;

    @Override // com.zui.notes.common.base.BaseJavaActivity
    public void initData() {
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity
    public void initViews() {
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity, zui.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Logger.d("onCreate: ");
        setDarkStatusIcon(true);
        setStatusBarBg(R.color.setting_title_bar_color);
        setNavigationBar(R.color.main_activity_bg);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this);
        View viewFindViewById = findViewById(R.id.setting_back);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(this);
        }
        setLayoutParams();
        this.textView = (TextView) findViewById(R.id.pointText);
        this.mainView = layoutInflaterFrom.inflate(R.layout.layout_dialog_main, (ViewGroup) null);
        this.graffitiView = layoutInflaterFrom.inflate(R.layout.layout_dialog_graffiti, (ViewGroup) null);
        this.aiView = layoutInflaterFrom.inflate(R.layout.layout_dialog_ai, (ViewGroup) null);
        View view = this.mainView;
        this.mainText = view != null ? (TextView) view.findViewById(R.id.dialog_title2) : null;
        View view2 = this.graffitiView;
        this.graffitiText = view2 != null ? (TextView) view2.findViewById(R.id.dialog_title2) : null;
        View view3 = this.aiView;
        this.aiText = view3 != null ? (TextView) view3.findViewById(R.id.dialog_title2) : null;
        TextView textView = this.mainText;
        if (textView != null) {
            textView.setMovementMethod(ScrollingMovementMethod.getInstance());
        }
        TextView textView2 = this.graffitiText;
        if (textView2 != null) {
            textView2.setMovementMethod(ScrollingMovementMethod.getInstance());
        }
        TextView textView3 = this.aiText;
        if (textView3 != null) {
            textView3.setMovementMethod(ScrollingMovementMethod.getInstance());
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.mainView);
        arrayList.add(this.graffitiView);
        TextView textView4 = this.textView;
        if (textView4 != null) {
            textView4.setText("1/2");
        }
        ViewPager viewPager = (ViewPager) findViewById(R.id.view_Pager);
        FunctionAdapter functionAdapter = new FunctionAdapter(arrayList);
        if (viewPager != null) {
            viewPager.setAdapter(functionAdapter);
        }
        if (viewPager != null) {
            viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.zui.notes.main.ui.guide.FunctionActivity.onCreate.1
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrollStateChanged(int pState) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageSelected(int position) {
                    Logger.d("ZAR--->position: " + position);
                    TextView textView5 = FunctionActivity.this.textView;
                    if (textView5 == null) {
                        return;
                    }
                    textView5.setText((position + 1) + "/2");
                }
            });
        }
    }

    private final void setLayoutParams() {
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.linear_top);
        LinearLayout linearLayout2 = (LinearLayout) findViewById(R.id.linear_bottom);
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = getWindowManager().getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getRealMetrics(displayMetrics);
        }
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        Logger.d("dmWidth = " + i + " dmHeight = " + i2);
        if (i < getResources().getDimensionPixelOffset(R.dimen.dp_332) || i2 < getResources().getDimensionPixelOffset(R.dimen.dp_514)) {
            if (linearLayout != null) {
                linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 0.4f));
            }
            if (linearLayout2 == null) {
                return;
            }
            linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 0.8f));
            return;
        }
        if (i < getResources().getDimensionPixelOffset(R.dimen.dp_612) || i2 < getResources().getDimensionPixelOffset(R.dimen.dp_614)) {
            if (linearLayout != null) {
                linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 0.5f));
            }
            if (linearLayout2 == null) {
                return;
            }
            linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.5f));
            return;
        }
        if (i < getResources().getDimensionPixelOffset(R.dimen.dp_715) || i2 < getResources().getDimensionPixelOffset(R.dimen.dp_730)) {
            if (linearLayout != null) {
                linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 3.0f));
            }
            if (linearLayout2 == null) {
                return;
            }
            linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 6.0f));
            return;
        }
        if (DeviceUtils.isOrientationLand(this)) {
            return;
        }
        if (linearLayout != null) {
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 10.0f));
        }
        if (linearLayout2 == null) {
            return;
        }
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 20.0f));
    }

    @Override // zui.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        Logger.d("onResume: ");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (v.getId() == R.id.setting_back) {
            finish();
        }
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }
}
