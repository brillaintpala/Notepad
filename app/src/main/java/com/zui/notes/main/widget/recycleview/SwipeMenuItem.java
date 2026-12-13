package com.zui.notes.main.widget.recycleview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes2.dex */
public class SwipeMenuItem {
    private Drawable mBackground;
    private Context mContext;
    private int mHeight;
    private Drawable mIcon;
    private Typeface mTextTypeface;
    private String mTitle;
    private ColorStateList mTitleColor;
    private int mTitleSize;
    private int mWeight;
    private int mWidth;

    public SwipeMenuItem(Context context) {
        this.mContext = context;
    }

    public SwipeMenuItem setBackgroundDrawable(Drawable drawable) {
        this.mBackground = drawable;
        return this;
    }

    public SwipeMenuItem setBackgroundDrawable(int i) {
        this.mBackground = this.mContext.getResources().getDrawable(i, null);
        return this;
    }

    public SwipeMenuItem setBackgroundColor(int i) {
        this.mBackground = new ColorDrawable(i);
        return this;
    }

    public Drawable getBackground() {
        return this.mBackground;
    }

    public Drawable getIcon() {
        return this.mIcon;
    }

    public SwipeMenuItem setIcon(Drawable drawable) {
        this.mIcon = drawable;
        return this;
    }

    public String getText() {
        return this.mTitle;
    }

    public SwipeMenuItem setText(String str) {
        this.mTitle = str;
        return this;
    }

    public SwipeMenuItem setText(int i) {
        setText(this.mContext.getString(i));
        return this;
    }

    public ColorStateList getTextColor() {
        return this.mTitleColor;
    }

    public SwipeMenuItem setTextColor(int i) {
        this.mTitleColor = ColorStateList.valueOf(i);
        return this;
    }

    public int getTextSize() {
        return this.mTitleSize;
    }

    public SwipeMenuItem setTextSize(int i) {
        this.mTitleSize = i;
        return this;
    }

    public Typeface getTextTypeface() {
        return this.mTextTypeface;
    }

    public SwipeMenuItem setTextTypeface(Typeface typeface) {
        this.mTextTypeface = typeface;
        return this;
    }

    public int getWidth() {
        return this.mWidth;
    }

    public SwipeMenuItem setWidth(int i) {
        this.mWidth = i;
        return this;
    }

    public int getHeight() {
        return this.mHeight;
    }

    public SwipeMenuItem setHeight(int i) {
        this.mHeight = i;
        return this;
    }

    public int getWeight() {
        return this.mWeight;
    }

    public SwipeMenuItem setWeight(int i) {
        this.mWeight = i;
        return this;
    }
}
