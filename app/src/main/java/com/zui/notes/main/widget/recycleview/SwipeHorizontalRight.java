package com.zui.notes.main.widget.recycleview;

import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public class SwipeHorizontalRight extends SwipeHorizontal {
    public SwipeHorizontalRight(View view) {
        super(-1, view);
    }

    @Override // com.zui.notes.main.widget.recycleview.SwipeHorizontal
    public boolean isMenuOpen(int i) {
        int direction = (-getMenuView().getWidth()) * getDirection();
        return i >= direction && direction != 0;
    }

    @Override // com.zui.notes.main.widget.recycleview.SwipeHorizontal
    public boolean isMenuOpenNotEqual(int i) {
        return i > (-getMenuView().getWidth()) * getDirection();
    }

    @Override // com.zui.notes.main.widget.recycleview.SwipeHorizontal
    public boolean isClickOnContentView(int i, float f) {
        return f < ((float) (i - getMenuView().getWidth()));
    }

    @Override // com.zui.notes.main.widget.recycleview.SwipeHorizontal
    public SwipeHorizontal.Checker checkXY(int i, int i2) {
        this.mChecker.x = i;
        this.mChecker.y = i2;
        this.mChecker.shouldResetSwipe = false;
        if (this.mChecker.x == 0) {
            this.mChecker.shouldResetSwipe = true;
        }
        if (this.mChecker.x < 0) {
            this.mChecker.x = 0;
        }
        if (this.mChecker.x > getMenuView().getWidth()) {
            this.mChecker.x = getMenuView().getWidth();
        }
        return this.mChecker;
    }
}
