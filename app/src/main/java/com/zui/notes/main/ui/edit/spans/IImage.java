package com.zui.notes.main.ui.edit.spans;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public interface IImage {
    Bitmap getBitmap();

    String getFileName();

    String getFolder();

    int getIntrinsicHeight();

    int getIntrinsicWidth();

    int getSizeType();

    boolean isFileExist();

    boolean isScaling();

    void setFileExist(boolean z);

    void setPath(String str, String str2);
}
