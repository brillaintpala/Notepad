package com.zui.notes.main.widget.recycleview;

import android.view.View;
import android.widget.OverScroller;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SwipeHorizontal {
    private int direction;
    protected Checker mChecker = new Checker();
    private View menuView;

    public static final class Checker {
        public boolean shouldResetSwipe;
        public int x;
        public int y;
    }

    public abstract Checker checkXY(int i, int i2);

    public abstract boolean isClickOnContentView(int i, float f);

    public abstract boolean isMenuOpen(int i);

    public abstract boolean isMenuOpenNotEqual(int i);

    public SwipeHorizontal(int i, View view) {
        this.direction = i;
        this.menuView = view;
    }

    public View getMenuView() {
        return this.menuView;
    }

    public void autoCloseMenu(OverScroller overScroller, int i, int i2) {
        overScroller.startScroll(-Math.abs(i), 0, Math.abs(i), 0, i2);
    }

    public void autoOpenMenu(OverScroller overScroller, int i, int i2) {
        overScroller.startScroll(Math.abs(i), 0, getMenuView().getWidth() - Math.abs(i), 0, i2);
    }

    public int getDirection() {
        return this.direction;
    }

    public int getMenuWidth() {
        return this.menuView.getWidth();
    }
}
