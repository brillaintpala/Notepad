package com.zui.notes.main.ui.guide;

import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.lifecycle.Observer;
import androidx.viewpager.widget.ViewPager;
import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.analyze.UeAnalyze;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.ui.guide.adapter.CircleIndicator;
import com.zui.notes.main.utils.DeviceUtils;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.utils.LiveDataBus;
import com.zui.notes.utils.Logger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LockGuideActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001e\u001fB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u000e\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002J\b\u0010\u0015\u001a\u00020\u0013H\u0016J\u0012\u0010\u0016\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014J\u001a\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0013H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/zui/notes/main/ui/guide/LockGuideActivity;", "Landroidx/fragment/app/FragmentActivity;", "()V", "currentPage", "", "fragments", "", "Landroidx/fragment/app/Fragment;", "isDarkMode", "", "mBtnCancel", "Landroid/widget/Button;", "mCircleIndicator", "Lcom/zui/notes/main/ui/guide/adapter/CircleIndicator;", "mLayout", "Landroid/widget/LinearLayout;", "viewPager", "Landroidx/viewpager/widget/ViewPager;", "finish", "", "getFragments", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onKeyDown", "keyCode", NotificationCompat.CATEGORY_EVENT, "Landroid/view/KeyEvent;", "setWindowAttributes", "Companion", "FragAdapter", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LockGuideActivity extends FragmentActivity {
    private static final int POINT_LENGTH = 3;
    private final int currentPage;
    private List<? extends Fragment> fragments;
    private boolean isDarkMode;
    private Button mBtnCancel;
    private CircleIndicator mCircleIndicator;
    private LinearLayout mLayout;
    private ViewPager viewPager;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        getWindow().setFlags(1024, 1024);
        getWindow().addFlags(2621440);
        Logger.d("doRequestWindowFeature NO_TITLE ");
        if (DeviceUtils.isNightMode()) {
            this.isDarkMode = true;
        }
        setContentView(R.layout.activity_remote_control);
        setWindowAttributes();
        getWindow().setBackgroundDrawableResource(R.drawable.bg_custom_dialog);
        setFinishOnTouchOutside(false);
        View viewFindViewById = findViewById(R.id.activity_main);
        Objects.requireNonNull(viewFindViewById, "null cannot be cast to non-null type android.widget.LinearLayout");
        this.mLayout = (LinearLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.dialog_cancel);
        Objects.requireNonNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.Button");
        this.mBtnCancel = (Button) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.view_Pager);
        Objects.requireNonNull(viewFindViewById3, "null cannot be cast to non-null type androidx.viewpager.widget.ViewPager");
        this.viewPager = (ViewPager) viewFindViewById3;
        this.mCircleIndicator = (CircleIndicator) findViewById(R.id.indicator1);
        if (this.isDarkMode) {
            LinearLayout linearLayout = this.mLayout;
            if (linearLayout != null) {
                linearLayout.setBackgroundResource(R.drawable.bg_custom_dialog_night);
            }
            Button button = this.mBtnCancel;
            if (button != null) {
                button.setTextColor(getColor(R.color.button_text_color_closure_night));
            }
            Button button2 = this.mBtnCancel;
            if (button2 != null) {
                button2.setBackgroundResource(R.drawable.button_background_vertical_night);
            }
            CircleIndicator circleIndicator = this.mCircleIndicator;
            if (circleIndicator != null) {
                circleIndicator.setNormalColor(R.color.circle_normal_color_night);
            }
            getWindow().setBackgroundDrawableResource(R.drawable.bg_custom_dialog_night);
        }
        Button button3 = this.mBtnCancel;
        if (button3 != null) {
            button3.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.main.ui.guide.LockGuideActivity$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    LockGuideActivity.m288onCreate$lambda1(this.f$0, view);
                }
            });
        }
        this.fragments = getFragments();
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "supportFragmentManager");
        FragAdapter fragAdapter = new FragAdapter(supportFragmentManager, this.fragments);
        ViewPager viewPager = this.viewPager;
        if (viewPager != null) {
            viewPager.setAdapter(fragAdapter);
        }
        ViewPager viewPager2 = this.viewPager;
        if (viewPager2 != null) {
            viewPager2.setCurrentItem(this.currentPage, false);
        }
        List<? extends Fragment> list = this.fragments;
        if (list != null) {
            int size = list.size();
            CircleIndicator circleIndicator2 = this.mCircleIndicator;
            if (circleIndicator2 != null) {
                circleIndicator2.setCount(size);
            }
        }
        ViewPager viewPager3 = this.viewPager;
        if (viewPager3 != null) {
            viewPager3.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: com.zui.notes.main.ui.guide.LockGuideActivity.onCreate.3
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrollStateChanged(int pState) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageSelected(int position) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
                    CircleIndicator circleIndicator3 = LockGuideActivity.this.mCircleIndicator;
                    if (circleIndicator3 != null) {
                        circleIndicator3.setPosition(position);
                    }
                }
            });
        }
        LiveDataBus.getInstance(Constants.ACTION_UPDATE_GUIDEACTIVITY_SHOW).observe(this, new Observer() { // from class: com.zui.notes.main.ui.guide.LockGuideActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                LockGuideActivity.m290onCreate$lambda3(this.f$0, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onCreate$lambda-1, reason: not valid java name */
    public static final void m288onCreate$lambda1(final LockGuideActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Button button = this$0.mBtnCancel;
        if (button != null) {
            button.postDelayed(new Runnable() { // from class: com.zui.notes.main.ui.guide.LockGuideActivity$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    LockGuideActivity.m289onCreate$lambda1$lambda0(this.f$0);
                }
            }, 300L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onCreate$lambda-1$lambda-0, reason: not valid java name */
    public static final void m289onCreate$lambda1$lambda0(LockGuideActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Utils.save2SharedPreferences(Constants.LANDING_PAGE_FLAG, "1");
        ViewPager viewPager = this$0.viewPager;
        Intrinsics.checkNotNull(viewPager);
        int currentItem = viewPager.getCurrentItem();
        HashMap map = new HashMap();
        HashMap map2 = map;
        map2.put(NoteBigDataEvent.ID, String.valueOf(currentItem + 1));
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO104, map2);
        Logger.d("notesBigData zno104 guidePager: " + map);
        LiveDataBus.getInstance(Constants.ACTION_UPDATE_GUIDEACTIVITY_SHOW).postValue(null);
        this$0.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onCreate$lambda-3, reason: not valid java name */
    public static final void m290onCreate$lambda3(LockGuideActivity this$0, Object obj) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isFinishing()) {
            return;
        }
        this$0.finish();
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        Logger.d("onBackPressed");
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == 4) {
            return false;
        }
        return super.onKeyDown(keyCode, event);
    }

    private final List<Fragment> getFragments() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FragmentMain(this.isDarkMode));
        arrayList.add(new FragmentGraffiti(this.isDarkMode));
        return arrayList;
    }

    private final void setWindowAttributes() {
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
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
            attributes.width = -2;
            attributes.height = -2;
        } else if (i < getResources().getDimensionPixelOffset(R.dimen.dp_612)) {
            attributes.width = getResources().getDimensionPixelOffset(R.dimen.dp_332);
            attributes.height = getResources().getDimensionPixelOffset(R.dimen.dp_496);
        } else if (i < getResources().getDimensionPixelOffset(R.dimen.dp_715) && DeviceUtils.isOrientationLand(this)) {
            if (DeviceUtils.isPCMode()) {
                attributes.width = (int) (((double) i) * 0.8d);
                attributes.height = (int) (((double) i2) * 0.8d);
            } else {
                attributes.width = -2;
                attributes.height = -2;
            }
        } else {
            attributes.width = getResources().getDimensionPixelOffset(R.dimen.dp_612);
            attributes.height = getResources().getDimensionPixelOffset(R.dimen.dp_440);
        }
        Logger.d("attributes.width = " + attributes.width + " attributes.height = " + attributes.height);
        getWindow().setAttributes(attributes);
    }

    /* JADX INFO: compiled from: LockGuideActivity.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\tH\u0016R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/zui/notes/main/ui/guide/LockGuideActivity$FragAdapter;", "Landroidx/fragment/app/FragmentPagerAdapter;", "fm", "Landroidx/fragment/app/FragmentManager;", "fragments", "", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/FragmentManager;Ljava/util/List;)V", "getCount", "", "getItem", "position", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class FragAdapter extends FragmentPagerAdapter {
        private final List<Fragment> fragments;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public FragAdapter(FragmentManager fm, List<? extends Fragment> list) {
            super(fm);
            Intrinsics.checkNotNullParameter(fm, "fm");
            this.fragments = list;
        }

        @Override // androidx.fragment.app.FragmentPagerAdapter
        public Fragment getItem(int position) {
            List<Fragment> list = this.fragments;
            Intrinsics.checkNotNull(list);
            return list.get(position);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            List<Fragment> list = this.fragments;
            Intrinsics.checkNotNull(list);
            return list.size();
        }
    }
}
