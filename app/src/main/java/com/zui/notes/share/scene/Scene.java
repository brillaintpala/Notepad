package com.zui.notes.share.scene;

import android.net.Uri;

/* JADX INFO: loaded from: classes3.dex */
public interface Scene {

    public enum Type {
        WECHAT,
        MOMENTS,
        WEIBO,
        QQ,
        ALL
    }

    void share(Uri uri);
}
