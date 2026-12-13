package com.zui.notes.main.utils;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.Point;
import android.view.Display;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.zui.notes.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class KeyboardChangeListener implements ViewTreeObserver.OnGlobalLayoutListener {
    public static final int MIN_KEYBOARD_HEIGHT = 300;
    private static final String TAG = "KeyboardChangeListener";
    private View mContentView;
    private KeyboardListener mKeyboardListener;
    private boolean mShowFlag = false;
    private Window mWindow;

    public interface KeyboardListener {
        void onKeyboardChange(boolean z, int i);
    }

    public void setKeyboardListener(KeyboardListener keyboardListener) {
        this.mKeyboardListener = keyboardListener;
    }

    public static KeyboardChangeListener create(Activity activity) {
        return new KeyboardChangeListener(activity);
    }

    public static KeyboardChangeListener create(Dialog dialog) {
        return new KeyboardChangeListener(dialog);
    }

    private KeyboardChangeListener(Object obj) {
        if (obj == null) {
            Logger.d("contextObj is null");
            return;
        }
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            this.mContentView = findContentView(activity);
            this.mWindow = activity.getWindow();
        } else if (obj instanceof Dialog) {
            Dialog dialog = (Dialog) obj;
            this.mContentView = findContentView(dialog);
            this.mWindow = dialog.getWindow();
        }
        if (this.mContentView == null || this.mWindow == null) {
            return;
        }
        addContentTreeObserver();
    }

    private View findContentView(Activity activity) {
        return activity.findViewById(R.id.content);
    }

    private View findContentView(Dialog dialog) {
        return dialog.findViewById(R.id.content);
    }

    private void addContentTreeObserver() {
        this.mContentView.getViewTreeObserver().addOnGlobalLayoutListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        Window window;
        if (this.mContentView == null || (window = this.mWindow) == null || window.getDecorView() == null) {
            return;
        }
        if (this.mContentView.getHeight() == 0) {
            Logger.d("currHeight is 0");
            return;
        }
        int height = this.mWindow.getDecorView().getHeight();
        int height2 = this.mContentView.getHeight();
        int i = height - height2;
        Logger.d("onGlobalLayout() called  decorViewHeight " + height + " contentViewHeight " + height2);
        Logger.d("onGlobalLayout() called  keyboardHeight " + i);
        KeyboardListener keyboardListener = this.mKeyboardListener;
        if (keyboardListener != null) {
            boolean z = i > 300;
            if (this.mShowFlag != z) {
                this.mShowFlag = z;
                keyboardListener.onKeyboardChange(z, i);
            }
        }
    }

    private int getScreenHeight() {
        Display defaultDisplay = this.mWindow.getWindowManager().getDefaultDisplay();
        if (defaultDisplay == null) {
            return 0;
        }
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        return point.y;
    }

    public void destroy() {
        View view = this.mContentView;
        if (view != null) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
    }
}
