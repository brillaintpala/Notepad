package com.zui.notes.main.ui;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.zui.notes.common.base.BaseJavaActivity;
import com.zui.notes.main.R;
import com.zui.notes.main.databinding.ActivitySplashBinding;

/* JADX INFO: loaded from: classes2.dex */
public class SplashActivity extends BaseJavaActivity<ActivitySplashBinding> implements View.OnClickListener {
    public static final String SPLASH_TRY = "splashTry";
    private static final String TAG = "SplashActivity";
    private ImageView splashImage;

    @Override // com.zui.notes.common.base.BaseJavaActivity
    public void initData() {
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity
    public void initViews() {
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity, zui.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStatusBarBg(R.color.rl_splash_bg);
        setContentView(R.layout.activity_splash);
        ((ActivitySplashBinding) this.binding).tvSplashEnter.setOnClickListener(this);
        ((ActivitySplashBinding) this.binding).tvSplashTry.setOnClickListener(this);
        this.splashImage = ((ActivitySplashBinding) this.binding).ivSplash;
    }

    @Override // zui.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (Build.VERSION.SDK_INT < 24) {
            return;
        }
        if (isInMultiWindowMode()) {
            this.splashImage.setVisibility(8);
        } else {
            this.splashImage.setVisibility(0);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.tv_splash_enter) {
            finish();
        } else {
            int i = R.id.tv_splash_try;
        }
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onMultiWindowModeChanged(boolean z) {
        super.onMultiWindowModeChanged(z);
        if (z) {
            this.splashImage.setVisibility(8);
        } else {
            this.splashImage.setVisibility(0);
        }
    }
}
