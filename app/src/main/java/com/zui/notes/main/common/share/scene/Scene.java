package com.zui.notes.main.common.share.scene;

import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public interface Scene {

    public enum Type {
        WECHAT,
        MOMENTS,
        WEIBO,
        QQ,
        ALL
    }

    void share(Uri uri, String str);
}
