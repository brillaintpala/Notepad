package com.zui.notes.main.widget.recycleview.slideedit;

import android.animation.Animator;
import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes2.dex */
public class SlideAnimationHelper {
    public static final int STATE_CLOSE = 1;
    public static final int STATE_OPEN = 2;
    private static int mCurrentState = 1;
    private ValueAnimator mValueAnimator;

    public int getState() {
        return mCurrentState;
    }

    public void openAnimation(long j, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        mCurrentState = 2;
        setValueAnimator(j, animatorUpdateListener, null);
    }

    public void closeAnimation(long j, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        mCurrentState = 1;
        setValueAnimator(j, animatorUpdateListener, null);
    }

    private void setValueAnimator(long j, ValueAnimator.AnimatorUpdateListener animatorUpdateListener, Animator.AnimatorListener animatorListener) {
        ValueAnimator animation = getAnimation();
        this.mValueAnimator = animation;
        animation.setDuration(j);
        if (animatorUpdateListener != null) {
            this.mValueAnimator.addUpdateListener(animatorUpdateListener);
        }
        if (animatorListener != null) {
            this.mValueAnimator.addListener(animatorListener);
        }
        start();
    }

    public ValueAnimator getAnimation() {
        if (this.mValueAnimator == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.mValueAnimator = valueAnimator;
            valueAnimator.setFloatValues(0.0f, 1.0f);
        }
        return this.mValueAnimator;
    }

    private void start() {
        ValueAnimator valueAnimator = this.mValueAnimator;
        if (valueAnimator == null || valueAnimator.isRunning()) {
            return;
        }
        this.mValueAnimator.start();
    }
}
