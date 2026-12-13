package com.zui.notes.common.base;

import android.R;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.appcompat.app.ActionBar;
import androidx.viewbinding.ViewBinding;
import com.zui.notes.main.utils.ApplicationContext;
import com.zui.notes.utils.Logger;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import zui.appcompat.app.AppCompatActivity;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseJavaActivity<T extends ViewBinding> extends AppCompatActivity {
    private static final int REFRESH_FLOAT_UTIL_POSITION = 1;
    protected T binding;
    private final Handler handler;
    private ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
    private View rootView;
    protected int rootViewBottom = 0;

    protected abstract void initData();

    protected abstract void initViews();

    protected void resetFloatPosition(View view) {
    }

    public BaseJavaActivity() {
        this.handler = new Handler(Looper.myLooper() == null ? Looper.getMainLooper() : Looper.myLooper()) { // from class: com.zui.notes.common.base.BaseJavaActivity.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what == 1) {
                    BaseJavaActivity baseJavaActivity = BaseJavaActivity.this;
                    baseJavaActivity.resetFloatPosition(baseJavaActivity.rootView);
                    BaseJavaActivity baseJavaActivity2 = BaseJavaActivity.this;
                    baseJavaActivity2.rootViewBottom = baseJavaActivity2.rootView.getBottom();
                }
            }
        };
    }

    @Override // zui.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.hide();
        }
        Type genericSuperclass = getClass().getGenericSuperclass();
        Class cls = genericSuperclass != null ? (Class) ((ParameterizedType) genericSuperclass).getActualTypeArguments()[0] : null;
        if (cls != null) {
            try {
                T t = (T) cls.getDeclaredMethod("inflate", LayoutInflater.class).invoke(null, getLayoutInflater());
                this.binding = t;
                setContentView(t.getRoot());
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
                Logger.e("BaseJavaActivity onCreate err : " + e.getMessage());
            }
        }
        initViews();
        initData();
        registerLayoutListener();
    }

    private void registerLayoutListener() {
        if (this.rootView == null && getWindow() != null && getWindow().getDecorView() != null) {
            this.rootView = getWindow().getDecorView().findViewById(R.id.content);
        }
        if (this.rootView != null) {
            if (this.onGlobalLayoutListener == null) {
                this.onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.zui.notes.common.base.BaseJavaActivity$$ExternalSyntheticLambda0
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        this.f$0.m95lambda$registerLayoutListener$0$comzuinotescommonbaseBaseJavaActivity();
                    }
                };
            }
            this.rootView.getViewTreeObserver().addOnGlobalLayoutListener(this.onGlobalLayoutListener);
        }
    }

    /* JADX INFO: renamed from: lambda$registerLayoutListener$0$com-zui-notes-common-base-BaseJavaActivity, reason: not valid java name */
    /* synthetic */ void m95lambda$registerLayoutListener$0$comzuinotescommonbaseBaseJavaActivity() {
        if (this.rootViewBottom != this.rootView.getBottom()) {
            Message message = new Message();
            message.what = 1;
            this.handler.sendMessageDelayed(message, 250L);
        }
    }

    protected void setStatusBarBg(int i) {
        if (Build.VERSION.SDK_INT < 19) {
            return;
        }
        getWindow().setStatusBarColor(ApplicationContext.context.getResources().getColor(i));
    }

    protected void setNavigationBar(int i) {
        getWindow().setNavigationBarColor(ApplicationContext.context.getResources().getColor(i));
        setDarkNavigationIcon(true);
    }

    public void setDarkStatusIcon(boolean z) {
        if (getDarkModeStatus(this)) {
            z = false;
        }
        View decorView = getWindow().getDecorView();
        if (decorView != null) {
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z ? systemUiVisibility | 8192 : systemUiVisibility & (-8193));
        }
    }

    public void setDarkNavigationIcon(boolean z) {
        if (getDarkModeStatus(this)) {
            z = false;
        }
        View decorView = getWindow().getDecorView();
        if (decorView != null) {
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z ? systemUiVisibility | 16 : systemUiVisibility & (-17));
        }
    }

    public static boolean getDarkModeStatus(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.onGlobalLayoutListener == null || getWindow() == null || getWindow().getDecorView() == null || getWindow().getDecorView().getViewTreeObserver() == null) {
            return;
        }
        getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(this.onGlobalLayoutListener);
    }
}
