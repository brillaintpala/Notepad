package com.zui.notes.share.scene;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.zui.notes.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class WeChatType implements Scene {
    private static final String MOMENTS_NAME = "com.tencent.mm.ui.tools.ShareToTimeLineUI";
    private static final String PACKAGE_NAME = "com.tencent.mm";
    private static final String TAG = "WeChatType";
    private static final String WECHAT_NAME = "com.tencent.mm.ui.tools.ShareImgUI";
    private final Activity mActivity;
    private final Scene.Type mScene;

    public WeChatType(Activity activity, Scene.Type type) {
        this.mActivity = activity;
        this.mScene = type;
    }

    @Override // com.zui.notes.share.scene.Scene
    public void share(Uri uri) {
        String str = this.mScene == Scene.Type.MOMENTS ? "moments" : ConstantsAPI.Token.WX_TOKEN_PLATFORMID_VALUE;
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("image/*");
        intent.setClassName("com.tencent.mm", this.mScene == Scene.Type.MOMENTS ? MOMENTS_NAME : WECHAT_NAME);
        intent.putExtra("android.intent.extra.STREAM", uri);
        intent.addFlags(268435456);
        this.mActivity.startActivity(intent);
        Logger.i("share to " + str + " success");
    }
}
