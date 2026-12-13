package com.zui.notes.share.scene;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.zui.notes.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class QQType implements Scene {
    private static final String CLASS_NAME = "com.tencent.mobileqq.activity.JumpActivity";
    private static final String PACKAGE_NAME = "com.tencent.mobileqq";
    private static final String TAG = "QQType";
    private final Activity mActivity;

    public QQType(Activity activity) {
        this.mActivity = activity;
    }

    @Override // com.zui.notes.share.scene.Scene
    public void share(Uri uri) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("image/*");
        intent.setClassName("com.tencent.mobileqq", CLASS_NAME);
        intent.putExtra("android.intent.extra.STREAM", uri);
        intent.addFlags(268435456);
        this.mActivity.startActivity(intent);
        Logger.i("share to QQ success");
    }
}
