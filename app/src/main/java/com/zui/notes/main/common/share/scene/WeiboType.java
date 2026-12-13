package com.zui.notes.main.common.share.scene;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.zui.notes.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class WeiboType implements Scene {
    private static final String CLASS_NAME = "com.sina.weibo.composerinde.ComposerDispatchActivity";
    private static final String PACKAGE_NAME = "com.sina.weibo";
    private static final String TAG = "WeiboType";
    private final Activity mActivity;

    public WeiboType(Activity activity) {
        this.mActivity = activity;
    }

    @Override // com.zui.notes.main.common.share.scene.Scene
    public void share(Uri uri, String str) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("image/*");
        intent.setClassName("com.sina.weibo", CLASS_NAME);
        intent.putExtra("android.intent.extra.STREAM", uri);
        intent.addFlags(268435456);
        this.mActivity.startActivity(intent);
        Logger.i("share to weibo success");
    }
}
