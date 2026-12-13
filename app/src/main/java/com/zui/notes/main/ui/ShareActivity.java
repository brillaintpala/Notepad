package com.zui.notes.main.ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultCallback;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.analyze.UeAnalyze;
import com.zui.notes.data.entity.Note;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.common.share.ShareMethodFactory;
import com.zui.notes.main.common.share.scene.Scene;
import com.zui.notes.main.databinding.ActivityShareBinding;
import com.zui.notes.main.sdk.EngineImplProxy;
import com.zui.notes.main.sdk.LenovoEngineImpl;
import com.zui.notes.main.ui.viewmodel.GraffitiViewUtil;
import com.zui.notes.main.ui.viewmodel.ShareViewModel;
import com.zui.notes.main.utils.CoroutinesHelper;
import com.zui.notes.main.utils.ImageUtils;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.main.widget.ShareView;
import com.zui.notes.utils.DeviceUtils;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ModeNightUtils;
import com.zui.notes.utils.PermissionLauncher;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import zui.app.ProgressDialogX;

/* JADX INFO: loaded from: classes2.dex */
public class ShareActivity extends Hilt_ShareActivity<ActivityShareBinding> implements View.OnClickListener {
    private static final int FAST_CLICK_DELAY_TIME = 1000;
    private static final int SHOW_TOAST = 1;
    private static final String TAG = "com.zui.notes.main.ui.ShareActivity";
    private ImageView QQ;
    private int currentScreenLayout;
    private EngineImplProxy engineImplProxy;
    private boolean isCancelGraffiti;
    private boolean isLoaded;
    private GraffitiViewUtil mGraffitiViewUtil;
    private boolean mModeNight;
    private Note mNote;
    private ProgressDialogX mProgressDialogX;
    private LinearLayout mShareLayout;
    private ShareView mShareView;
    private ImageView moments;
    private TextView shareFrom;
    private ShareViewModel shareViewModel;
    private ImageView weChat;
    private ImageView weiBo;
    private boolean isSaving = false;
    private long mLastClickTime = 0;
    private Uri mSharedFile = null;
    private Handler mHandler = new Handler() { // from class: com.zui.notes.main.ui.ShareActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1) {
                Utils.showNewToast(ShareActivity.this, (String) message.obj);
            }
        }
    };
    private PermissionLauncher permissionLauncher = new PermissionLauncher(this);
    private final ActivityResultCallback<PermissionLauncher.Result> permissionCallBack = new ActivityResultCallback() { // from class: com.zui.notes.main.ui.ShareActivity$$ExternalSyntheticLambda1
        @Override // androidx.activity.result.ActivityResultCallback
        public final void onActivityResult(Object obj) {
            this.f$0.m257lambda$new$4$comzuinotesmainuiShareActivity((PermissionLauncher.Result) obj);
        }
    };

    @Override // com.zui.notes.common.base.BaseJavaActivity, zui.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Logger.i("onCreate");
        super.onCreate(bundle);
        setDarkStatusIcon(true);
        setStatusBarBg(R.color.setting_title_bar_color);
        setNavigationBar(R.color.main_activity_bg);
        if (!PermissionLauncher.INSTANCE.isPermissionsGranted(this, PermissionLauncher.INSTANCE.getPermissionsImage())) {
            this.permissionLauncher.launch(PermissionLauncher.INSTANCE.getPermissionsImage(), this.permissionCallBack);
        }
        initData();
        initListener();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Logger.d("onNewIntent");
        initData();
        this.mSharedFile = null;
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity
    public void initViews() {
        this.moments = ((ActivityShareBinding) this.binding).sharePhotoBottomBar.moments;
        this.weiBo = ((ActivityShareBinding) this.binding).sharePhotoBottomBar.weibo;
        this.weChat = ((ActivityShareBinding) this.binding).sharePhotoBottomBar.wechat;
        this.QQ = ((ActivityShareBinding) this.binding).sharePhotoBottomBar.qq;
        this.mShareView = ((ActivityShareBinding) this.binding).shareView;
        this.mShareLayout = ((ActivityShareBinding) this.binding).shareLayout;
        this.shareFrom = ((ActivityShareBinding) this.binding).shareSlogan;
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity
    public void initData() {
        ProgressDialogX progressDialogX = new ProgressDialogX(this);
        this.mProgressDialogX = progressDialogX;
        progressDialogX.setMessage(R.string.loading);
        this.mProgressDialogX.setCanceledOnTouchOutside(false);
        this.mProgressDialogX.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.zui.notes.main.ui.ShareActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return this.f$0.m255lambda$initData$0$comzuinotesmainuiShareActivity(dialogInterface, i, keyEvent);
            }
        });
        if (DeviceUtils.isRegionRow()) {
            ((ActivityShareBinding) this.binding).shareSlogan.setText(getString(R.string.from_notepad));
        }
        this.mGraffitiViewUtil = new GraffitiViewUtil();
        this.mModeNight = ModeNightUtils.isModeNight();
        this.shareViewModel = (ShareViewModel) new ViewModelProvider(this).get(ShareViewModel.class);
        final int longExtra = (int) getIntent().getLongExtra(Constants.KEY_SHARE_CONTENT, -1L);
        this.shareViewModel.queryNoteById(longExtra);
        this.shareViewModel.getNoteInfoLD().observe(this, new Observer() { // from class: com.zui.notes.main.ui.ShareActivity$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m256lambda$initData$1$comzuinotesmainuiShareActivity(longExtra, (Note) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initData$0$com-zui-notes-main-ui-ShareActivity, reason: not valid java name */
    /* synthetic */ boolean m255lambda$initData$0$comzuinotesmainuiShareActivity(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        boolean z = false;
        if (i != 4) {
            return false;
        }
        ProgressDialogX progressDialogX = this.mProgressDialogX;
        if (progressDialogX != null && progressDialogX.isShowing()) {
            z = true;
        }
        this.isCancelGraffiti = z;
        Logger.w("back pressed, isShowing: " + this.isCancelGraffiti);
        return this.isCancelGraffiti;
    }

    /* JADX INFO: renamed from: lambda$initData$1$com-zui-notes-main-ui-ShareActivity, reason: not valid java name */
    /* synthetic */ void m256lambda$initData$1$comzuinotesmainuiShareActivity(int i, Note note) {
        if (note == null) {
            Logger.e("get note info null. id " + i);
            finish();
        } else {
            if (this.mNote == note) {
                return;
            }
            this.mNote = note;
            saveCanvasAndRefreshLayout(note);
        }
    }

    private void initListener() {
        ((ActivityShareBinding) this.binding).sharePhotoBottomBar.more.setOnClickListener(this);
        ((ActivityShareBinding) this.binding).sharePhotoSave.setOnClickListener(this);
        ((ActivityShareBinding) this.binding).exitSharePhoto.setOnClickListener(this);
        if (Utils.isPackageInstalled(this, "com.tencent.mm")) {
            if (Utils.getPkgInfo(this, "com.tencent.mm") == null) {
                Logger.e("com.tencent.mm is null");
                return;
            }
            this.weChat.setVisibility(0);
            this.weChat.setOnClickListener(this);
            this.moments.setVisibility(0);
            this.moments.setOnClickListener(this);
        }
        if (Utils.isPackageInstalled(this, Constants.WEIBO_PKG_NAME)) {
            if (Utils.getPkgInfo(this, Constants.WEIBO_PKG_NAME) == null) {
                Logger.e("com.sina.weibo is null");
                return;
            } else {
                this.weiBo.setVisibility(0);
                this.weiBo.setOnClickListener(this);
            }
        }
        if (Utils.isPackageInstalled(this, Constants.QQ_PKG_NAME)) {
            if (Utils.getPkgInfo(this, Constants.QQ_PKG_NAME) == null) {
                Logger.e("com.tencent.mobileqq is null");
            } else {
                this.QQ.setVisibility(0);
                this.QQ.setOnClickListener(this);
            }
        }
    }

    private void saveCanvasAndRefreshLayout(Note note) {
        Logger.i("changeDir imgFolder-ContentId: " + note.getImgFolder());
        LenovoEngineImpl lenovoEngineImpl = new LenovoEngineImpl(this);
        EngineImplProxy engineImplProxy = new EngineImplProxy();
        this.engineImplProxy = engineImplProxy;
        engineImplProxy.engineImplProxy(lenovoEngineImpl);
        this.engineImplProxy.initValue(((ActivityShareBinding) this.binding).sdkCustomView);
        ((ActivityShareBinding) this.binding).sdkCustomView.setEngine(this.engineImplProxy);
        this.engineImplProxy.createPackage(note);
        this.engineImplProxy.deleteViews(null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(((ActivityShareBinding) this.binding).sdkCustomView);
        this.engineImplProxy.addViews(arrayList);
        this.isCancelGraffiti = false;
        saveCanvasByNote(note);
    }

    private void saveCanvasByNote(final Note note) {
        if (note == null) {
            Logger.d("note is null");
            return;
        }
        if (this.mGraffitiViewUtil == null) {
            Logger.d("mGraffitiViewUtil is null");
            return;
        }
        Logger.d("note data = " + note.getData());
        final ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(note.getData());
            for (int i = 0; i < jSONArray.length(); i++) {
                Object obj = jSONArray.get(i);
                if (obj instanceof JSONObject) {
                    JSONObject jSONObject = (JSONObject) obj;
                    if (jSONObject.getInt("type") == 4) {
                        arrayList.add(jSONObject.getString("name"));
                    } else {
                        continue;
                    }
                }
            }
        } catch (JSONException e) {
            Logger.e(e.getMessage());
        }
        if (arrayList.size() > 0) {
            showProgressDialogX();
            this.mGraffitiViewUtil.getSaveCanvasData().observe(this, new Observer() { // from class: com.zui.notes.main.ui.ShareActivity$$ExternalSyntheticLambda3
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    this.f$0.m259lambda$saveCanvasByNote$2$comzuinotesmainuiShareActivity(note, arrayList, (Integer) obj2);
                }
            });
            saveGraffitiCanvas(this.mGraffitiViewUtil, note.getImgFolder(), (String) arrayList.get(0), 0);
            return;
        }
        refreshLayout();
    }

    /* JADX INFO: renamed from: lambda$saveCanvasByNote$2$com-zui-notes-main-ui-ShareActivity, reason: not valid java name */
    /* synthetic */ void m259lambda$saveCanvasByNote$2$comzuinotesmainuiShareActivity(Note note, List list, Integer num) {
        saveGraffitiCanvasCallback(note.getImgFolder(), list, this.mGraffitiViewUtil, num);
    }

    private void saveGraffitiCanvasCallback(String str, List<String> list, GraffitiViewUtil graffitiViewUtil, Integer num) {
        if (num.intValue() - 1 >= 0 && num.intValue() - 1 < list.size()) {
            String str2 = list.get(num.intValue() - 1);
            Logger.d("need release part: " + str2 + " position = " + (num.intValue() - 1));
            this.engineImplProxy.releaseOpenedPart(str2);
        }
        if (num.intValue() == -1 || this.isCancelGraffiti) {
            refreshLayout();
        } else {
            if (list.size() > num.intValue()) {
                saveGraffitiCanvas(graffitiViewUtil, str, list.get(num.intValue()), num.intValue());
                return;
            }
            this.isLoaded = true;
            Logger.d(" all canvas saved");
            refreshLayout();
        }
    }

    private void saveGraffitiCanvas(GraffitiViewUtil graffitiViewUtil, String str, String str2, int i) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        this.engineImplProxy.openPart(arrayList);
        graffitiViewUtil.saveGraffitiCanvas(((ActivityShareBinding) this.binding).sdkCustomView, this.engineImplProxy, str, str2, i);
    }

    private void refreshLayout() {
        dismissProgressDialogX();
        if (this.mNote != null) {
            this.mShareView.post(new Runnable() { // from class: com.zui.notes.main.ui.ShareActivity$$ExternalSyntheticLambda4
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m258lambda$refreshLayout$3$comzuinotesmainuiShareActivity();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$refreshLayout$3$com-zui-notes-main-ui-ShareActivity, reason: not valid java name */
    /* synthetic */ void m258lambda$refreshLayout$3$comzuinotesmainuiShareActivity() {
        this.mShareView.setData(this.mNote.getTitle(), this.mNote.getData(), (this.mShareView.getMeasuredWidth() - this.mShareView.getPaddingStart()) - this.mShareView.getPaddingEnd());
    }

    private void dismissProgressDialogX() {
        ProgressDialogX progressDialogX = this.mProgressDialogX;
        if (progressDialogX == null || !progressDialogX.isShowing()) {
            return;
        }
        this.mProgressDialogX.dismiss();
    }

    private void showProgressDialogX() {
        ProgressDialogX progressDialogX = this.mProgressDialogX;
        if (progressDialogX != null) {
            progressDialogX.show();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        boolean zIsModeNight = ModeNightUtils.isModeNight();
        if (this.mModeNight != zIsModeNight) {
            setDarkModeOrBrightMode();
        }
        this.mModeNight = zIsModeNight;
        if (this.currentScreenLayout != configuration.screenLayout) {
            Logger.i("currentScreenLayout: " + this.currentScreenLayout + "; newScreenLayout: " + configuration.screenLayout);
            refreshLayout();
            this.currentScreenLayout = configuration.screenLayout;
        }
    }

    private void setDarkModeOrBrightMode() {
        ((ActivityShareBinding) this.binding).shareActivityLayout.setBackgroundColor(getAppResources().getColor(R.color.share_photo_bg));
        ((ActivityShareBinding) this.binding).titleLayout.setBackgroundColor(getAppResources().getColor(R.color.setting_title_bar_color));
        ((ActivityShareBinding) this.binding).exitSharePhoto.setImageDrawable(getAppResources().getDrawable(R.drawable.cancel_share));
        ((ActivityShareBinding) this.binding).sharePhotoTitle.setTextColor(getAppResources().getColor(R.color.title_text_black_color));
        ((ActivityShareBinding) this.binding).sharePhotoSave.setTextColor(getAppResources().getColor(R.color.btn_edit_activity_finish));
        if (Build.VERSION.SDK_INT >= 29) {
            ((ActivityShareBinding) this.binding).shareScrollView.setVerticalScrollbarThumbDrawable(new ColorDrawable(getAppResources().getColor(R.color.scroll_bar_color)));
        }
        ((ActivityShareBinding) this.binding).shareLayout.setBackground(getAppResources().getDrawable(R.drawable.cow_bg));
        ((ActivityShareBinding) this.binding).shareView.setBackground(getAppResources().getDrawable(R.drawable.frame_share));
        ((ActivityShareBinding) this.binding).shareSlogan.setTextColor(getAppResources().getColor(R.color.share_photo_slogan_color));
        ((ActivityShareBinding) this.binding).sharePhotoBottomBar.shareBgLineView.setBackgroundColor(getAppResources().getColor(R.color.share_bg_line));
        ((ActivityShareBinding) this.binding).sharePhotoBottomBar.more.setImageDrawable(getAppResources().getDrawable(R.drawable.icon_more));
        ((ActivityShareBinding) this.binding).sharePhotoBottomBar.getRoot().setBackgroundColor(getAppResources().getColor(R.color.share_bg_c));
        boolean zIsModeNight = ModeNightUtils.isModeNight();
        setStatusBarBg(R.color.edit_activity_background);
        setDarkStatusIcon(!zIsModeNight);
        this.mShareView.setTitleTextColor(getAppResources().getColor(R.color.share_text_color));
        if (this.isLoaded) {
            refreshLayout();
        }
    }

    private Resources getAppResources() {
        return getApplication().getResources();
    }

    /* JADX INFO: renamed from: lambda$new$4$com-zui-notes-main-ui-ShareActivity, reason: not valid java name */
    /* synthetic */ void m257lambda$new$4$comzuinotesmainuiShareActivity(PermissionLauncher.Result result) {
        if (result.isGrantedAll()) {
            return;
        }
        showToast(getString(R.string.pls_open_permission));
        finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        overridePendingTransition(0, R.anim.activity_push_out);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (System.currentTimeMillis() - this.mLastClickTime < 1000) {
            return;
        }
        this.mLastClickTime = System.currentTimeMillis();
        HashMap map = new HashMap();
        int id = view.getId();
        if (id == R.id.exit_share_photo) {
            finish();
            overridePendingTransition(0, R.anim.activity_push_out);
        } else if (id == R.id.moments) {
            Logger.v("share to moments now");
            map.put(getPackageName(), String.valueOf(Scene.Type.MOMENTS));
            shareTo(ShareMethodFactory.getShareMethodWithType(this, Scene.Type.MOMENTS));
        } else if (id == R.id.more) {
            Logger.v("share to more now");
            map.put("type", "2");
            shareTo(ShareMethodFactory.getShareMethodWithType(this, Scene.Type.ALL));
        } else if (id == R.id.qq) {
            Logger.v("share to qq now");
            map.put(getPackageName(), String.valueOf(Scene.Type.QQ));
            shareTo(ShareMethodFactory.getShareMethodWithType(this, Scene.Type.QQ));
        } else if (id == R.id.share_photo_save) {
            Logger.v("save to photo now");
            map.put("type", "1");
            saveToSdCard(getBitmap(this.mShareLayout));
            finish();
            overridePendingTransition(0, R.anim.activity_push_out);
        } else if (id == R.id.wechat) {
            Logger.v("share to wechat now");
            map.put(getPackageName(), String.valueOf(Scene.Type.WECHAT));
            shareTo(ShareMethodFactory.getShareMethodWithType(this, Scene.Type.WECHAT));
        } else if (id == R.id.weibo) {
            Logger.v("share to weibo now");
            map.put(getPackageName(), String.valueOf(Scene.Type.WEIBO));
            shareTo(ShareMethodFactory.getShareMethodWithType(this, Scene.Type.WEIBO));
        }
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO129, map);
        Logger.d("notesBigData zno129 sharePage: " + map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Bitmap getBitmap(View view) {
        try {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            view.draw(new Canvas(bitmapCreateBitmap));
            return bitmapCreateBitmap;
        } catch (Exception e) {
            Logger.e("get bitmap error!!! " + e.getMessage());
            return null;
        }
    }

    private void saveToSdCard(Bitmap bitmap) {
        HashMap map = new HashMap();
        if (com.zui.notes.main.utils.DeviceUtils.isExternalStorageDirectoryOutSd(this)) {
            Toast.makeText(this, R.string.save_outsd_failed, 0).show();
            map.put("status", "2");
        } else {
            CoroutinesHelper.INSTANCE.launch(new SaveImage(bitmap));
            map.put("status", "1");
        }
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO130, map);
        Logger.d("notesBigData zno130 savePic: " + map);
    }

    private void shareTo(Scene scene) {
        CoroutinesHelper.INSTANCE.launch(new ShareImage(scene));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showToast(String str) {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(1, str));
        } else {
            Logger.e("handler is null !");
            Utils.showToast(this, str);
        }
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Logger.i("onDestroy");
        dismissProgressDialogX();
    }

    public class SaveImage implements Runnable {
        private Bitmap bitmap;

        SaveImage(Bitmap bitmap) {
            this.bitmap = bitmap;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!ShareActivity.this.isSaving) {
                ShareActivity.this.isSaving = true;
                if (ImageUtils.savePhotoBitmap(ShareActivity.this, this.bitmap) != null) {
                    Logger.i("save Image success!");
                    ShareActivity shareActivity = ShareActivity.this;
                    shareActivity.showToast(shareActivity.getString(R.string.already_save_success).replace(ImageUtils.PHOTO_NAME, Environment.DIRECTORY_DCIM + "/Notes"));
                } else {
                    ShareActivity shareActivity2 = ShareActivity.this;
                    shareActivity2.showToast(shareActivity2.getString(R.string.save_failed));
                }
                ShareActivity.this.isSaving = false;
                return;
            }
            ShareActivity shareActivity3 = ShareActivity.this;
            shareActivity3.showToast(shareActivity3.getString(R.string.task_is_running_toast));
        }
    }

    public class ShareImage implements Runnable {
        private Bitmap bitmap;
        private Scene scene;

        ShareImage(Scene scene) {
            if (ShareActivity.this.mSharedFile == null) {
                this.bitmap = ShareActivity.this.getBitmap(ShareActivity.this.mShareLayout);
            }
            this.scene = scene;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ShareActivity.this.mSharedFile != null) {
                this.scene.share(ShareActivity.this.mSharedFile, ShareActivity.this.getResources().getString(R.string.share_dialog_title));
                return;
            }
            if (!ShareActivity.this.isSaving) {
                ShareActivity.this.isSaving = true;
                ShareActivity shareActivity = ShareActivity.this;
                shareActivity.mSharedFile = ImageUtils.saveCachedBitmap(shareActivity, this.bitmap);
                if (ShareActivity.this.mSharedFile != null) {
                    Logger.d("ShareImage:: shared file: " + ShareActivity.this.mSharedFile);
                    this.scene.share(ShareActivity.this.mSharedFile, ShareActivity.this.getResources().getString(R.string.share_dialog_title));
                } else {
                    ShareActivity shareActivity2 = ShareActivity.this;
                    shareActivity2.showToast(shareActivity2.getString(R.string.share_failed));
                }
                ShareActivity.this.isSaving = false;
                return;
            }
            ShareActivity shareActivity3 = ShareActivity.this;
            shareActivity3.showToast(shareActivity3.getString(R.string.task_is_running_toast));
        }
    }
}
