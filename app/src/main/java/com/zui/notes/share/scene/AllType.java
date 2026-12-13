package com.zui.notes.share.scene;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.zui.notes.share.R;
import com.zui.notes.utils.Logger;

/* JADX INFO: loaded from: classes3.dex */
public class AllType implements Scene {
    private static final String TAG = "AllType";
    private final Activity mActivity;

    public AllType(Activity activity) {
        this.mActivity = activity;
    }

    @Override // com.zui.notes.share.scene.Scene
    public void share(Uri uri) {
        shareOthers(uri);
        Logger.i("share to more success");
    }

    private void shareOthers(Uri uri) {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.STREAM", uri);
        intent.setType("image/*");
        Intent intentCreateChooser = Intent.createChooser(intent, this.mActivity.getResources().getString(R.string.share_dialog_title));
        intentCreateChooser.addFlags(268435456);
        this.mActivity.startActivity(intentCreateChooser);
    }
}
