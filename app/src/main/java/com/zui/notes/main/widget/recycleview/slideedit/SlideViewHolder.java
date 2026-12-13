package com.zui.notes.main.widget.recycleview.slideedit;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.zui.notes.main.R;

/* JADX INFO: loaded from: classes2.dex */
public class SlideViewHolder extends RecyclerView.ViewHolder implements ISlide {
    private static final int DURATION_CLOSE = 200;
    private static final int DURATION_OPEN = 200;
    private View mCheckContainer;
    private LinearLayout.LayoutParams mCheckContainerParams;
    private CloseUpdateListener mCloseUpdateListener;
    private int mOffset;
    private OpenUpdateListener mOpenUpdateListener;
    private SlideAnimationHelper mSlideAnimationHelper;

    public SlideViewHolder(View view, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        super(view);
        if (z) {
            View viewFindViewById = view.findViewById(R.id.swipe_checkbox_conainer);
            this.mCheckContainer = viewFindViewById;
            if (viewFindViewById != null && (layoutParams = viewFindViewById.getLayoutParams()) != null) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                this.mCheckContainerParams = layoutParams2;
                this.mOffset = layoutParams2.width;
            }
            this.mSlideAnimationHelper = new SlideAnimationHelper();
        }
    }

    @Override // com.zui.notes.main.widget.recycleview.slideedit.ISlide
    public void slideOpen() {
        if (this.mOpenUpdateListener == null) {
            this.mOpenUpdateListener = new OpenUpdateListener();
        }
        this.mSlideAnimationHelper.openAnimation(200L, this.mOpenUpdateListener);
    }

    @Override // com.zui.notes.main.widget.recycleview.slideedit.ISlide
    public void slideClose() {
        if (this.mCloseUpdateListener == null) {
            this.mCloseUpdateListener = new CloseUpdateListener();
        }
        this.mSlideAnimationHelper.closeAnimation(200L, this.mCloseUpdateListener);
    }

    public void bind() {
        int state = this.mSlideAnimationHelper.getState();
        if (state == 1) {
            setEditViewMargin(-this.mOffset);
        } else {
            if (state != 2) {
                return;
            }
            setEditViewMargin(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEditViewMargin(int i) {
        this.mCheckContainerParams.setMargins(i, 0, 0, 0);
        this.mCheckContainer.setLayoutParams(this.mCheckContainerParams);
    }

    private class OpenUpdateListener implements ValueAnimator.AnimatorUpdateListener {
        private OpenUpdateListener() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SlideViewHolder.this.setEditViewMargin((int) ((-SlideViewHolder.this.mOffset) * (1.0f - valueAnimator.getAnimatedFraction())));
        }
    }

    private class CloseUpdateListener implements ValueAnimator.AnimatorUpdateListener {
        private CloseUpdateListener() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SlideViewHolder.this.setEditViewMargin((int) ((-SlideViewHolder.this.mOffset) * valueAnimator.getAnimatedFraction()));
        }
    }
}
