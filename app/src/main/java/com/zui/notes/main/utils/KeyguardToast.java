package com.zui.notes.main.utils;

import android.app.Activity;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import com.zui.notes.main.R;
import com.zui.notes.main.ui.viewmodel.GraffitiViewUtil;
import com.zui.notes.utils.ScreenUtils;

/* JADX INFO: loaded from: classes2.dex */
public class KeyguardToast {
    private static KeyguardToast sKeyguardToast;
    private WindowManager mWindowManager = null;

    private KeyguardToast() {
    }

    public static KeyguardToast getInstance() {
        if (sKeyguardToast == null) {
            sKeyguardToast = new KeyguardToast();
        }
        return sKeyguardToast;
    }

    public void showToastbyWindowManager(final Activity activity, int i) {
        final View viewInflate = LayoutInflater.from(activity).inflate(R.layout.toast_view, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.toast_content);
        if (textView != null) {
            textView.setText(i);
        }
        if (this.mWindowManager != null) {
            return;
        }
        this.mWindowManager = (WindowManager) activity.getSystemService("window");
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        layoutParams.flags = 56;
        layoutParams.format = -3;
        layoutParams.width = -2;
        layoutParams.height = -2;
        layoutParams.gravity = 80;
        if (ScreenUtils.isHorizontalScreen(activity)) {
            layoutParams.y = 120;
        } else {
            layoutParams.y = 240;
        }
        if (this.mWindowManager != null && !activity.isFinishing() && !activity.isDestroyed()) {
            this.mWindowManager.addView(viewInflate, layoutParams);
        }
        new Handler().postDelayed(new Runnable() { // from class: com.zui.notes.main.utils.KeyguardToast.1
            @Override // java.lang.Runnable
            public void run() {
                if (KeyguardToast.this.mWindowManager != null && !activity.isFinishing() && !activity.isDestroyed()) {
                    KeyguardToast.this.mWindowManager.removeViewImmediate(viewInflate);
                }
                KeyguardToast.this.mWindowManager = null;
            }
        }, GraffitiViewUtil.GRAFFITI_SAVE_DELAY);
    }
}
