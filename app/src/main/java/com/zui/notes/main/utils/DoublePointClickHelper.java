package com.zui.notes.main.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import android.view.ViewConfiguration;

/* JADX INFO: loaded from: classes2.dex */
public class DoublePointClickHelper {
    private static final int MSG_SINGLE_TAP = 1;
    private static final int TWO_FINGER = 2;
    private boolean doubleClickConfirm;
    private DoublePointClickListener doublePointClickListener;
    private int doubleTapSlop;
    private long doubleTapTime;
    private float downX;
    private float downY;
    private Handler handler;
    private long preEventTime;
    private boolean singleClickConfirm;
    private int singleTapSlop;

    public interface DoublePointClickListener {
        boolean onDoubleClick();

        void onSingleClick();
    }

    private DoublePointClickHelper() {
        this.handler = new Handler(Looper.getMainLooper()) { // from class: com.zui.notes.main.utils.DoublePointClickHelper.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                if (message.what != 1 || DoublePointClickHelper.this.doublePointClickListener == null) {
                    return;
                }
                DoublePointClickHelper.this.doublePointClickListener.onSingleClick();
            }
        };
        this.doubleTapSlop = ViewConfiguration.get(ApplicationContext.context).getScaledDoubleTapSlop();
        this.singleTapSlop = ViewConfiguration.get(ApplicationContext.context).getScaledTouchSlop();
    }

    public static DoublePointClickHelper getInstance() {
        return InstanceHolder.INSTANCE;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        DoublePointClickListener doublePointClickListener;
        if (motionEvent.getPointerCount() == 2) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 5) {
                this.doubleTapTime = motionEvent.getEventTime();
                if (this.handler.hasMessages(1)) {
                    this.handler.removeMessages(1);
                }
                boolean zIsDoubleClickConfirm = isDoubleClickConfirm(motionEvent);
                this.doubleClickConfirm = zIsDoubleClickConfirm;
                this.singleClickConfirm = !zIsDoubleClickConfirm;
            } else if (actionMasked == 6) {
                if (motionEvent.getEventTime() - this.doubleTapTime > ViewConfiguration.getLongPressTimeout()) {
                    this.doubleClickConfirm = false;
                    this.singleClickConfirm = false;
                }
                if (this.doubleClickConfirm && (doublePointClickListener = this.doublePointClickListener) != null) {
                    doublePointClickListener.onDoubleClick();
                }
                if (!this.doubleClickConfirm && this.singleClickConfirm) {
                    int x = (int) (motionEvent.getX() - this.downX);
                    int y = (int) (motionEvent.getY() - this.downY);
                    int i = (x * x) + (y * y);
                    int i2 = this.singleTapSlop;
                    if (i < i2 * i2) {
                        this.handler.sendEmptyMessageDelayed(1, ViewConfiguration.getDoubleTapTimeout());
                    }
                }
            }
        }
        return false;
    }

    private boolean isDoubleClickConfirm(MotionEvent motionEvent) {
        long eventTime = motionEvent.getEventTime() - this.preEventTime;
        boolean z = false;
        if (eventTime < ViewConfiguration.getDoubleTapTimeout() && eventTime > 0) {
            int x = (int) (motionEvent.getX() - this.downX);
            int y = (int) (motionEvent.getY() - this.downY);
            int i = (x * x) + (y * y);
            int i2 = this.doubleTapSlop;
            if (i < i2 * i2) {
                z = true;
            }
        }
        this.preEventTime = motionEvent.getEventTime();
        this.downX = motionEvent.getX();
        this.downY = motionEvent.getY();
        return z;
    }

    public void setDoublePointClickListener(DoublePointClickListener doublePointClickListener) {
        this.doublePointClickListener = doublePointClickListener;
    }

    static class InstanceHolder {
        private static final DoublePointClickHelper INSTANCE = new DoublePointClickHelper();

        InstanceHolder() {
        }
    }
}
