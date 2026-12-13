package com.zui.notes;

import android.content.IntentFilter;
import com.alibaba.android.arouter.launcher.ARouter;
import com.lenovo.api.stylusdraw.utils.DarkModeUtils;
import com.lenovo.lsf.lenovoid.LenovoIDApi;
import com.zui.notes.analyze.UeAnalyze;
import com.zui.notes.common.utils.CommonPrefsUtils;
import com.zui.notes.main.utils.TedSdkHelper;
import com.zui.notes.resource.ResourceSyncManager;
import com.zui.notes.resource.ResourceSyncReceiver;
import com.zui.notes.sync.account.IAccount;
import com.zui.notes.sync.backup.ICloudService;
import com.zui.notes.sync.cloud.IDataSync;
import com.zui.notes.utils.Logger;
import dagger.hilt.android.HiltAndroidApp;
import java.util.Objects;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes2.dex */
@HiltAndroidApp
public class NotesApplication extends Hilt_NotesApplication {

    @Inject
    IAccount iAccount;

    @Inject
    ICloudService iCloudService;

    @Inject
    IDataSync iDataSync;
    private ResourceSyncReceiver resourceSyncReceiver;

    @Override // com.zui.notes.Hilt_NotesApplication, com.zui.notes.main.ui.MainApplication, android.app.Application
    public void onCreate() {
        super.onCreate();
        DarkModeUtils.isDarkModeActive = true;
        DarkModeUtils.uiModeContext = this;
        Logger.v("onCreate::");
        initARouter();
        initUeAnalyze();
        TedSdkHelper.initTedSdk(this);
        ResourceSyncManager.INSTANCE.start(this, -1, null);
        registerReceiver();
    }

    private void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter("lenovo.intent.action.LANGUAGE_PACKAGE_STATUS");
        ResourceSyncReceiver resourceSyncReceiver = new ResourceSyncReceiver();
        this.resourceSyncReceiver = resourceSyncReceiver;
        registerReceiver(resourceSyncReceiver, intentFilter, "com.lenovo.penservice.permission.LANGUAGE_CHANGED", null);
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
        ARouter.getInstance().destroy();
        UeAnalyze.getInstance().destroy();
        this.iCloudService.destroy(this);
    }

    private void initARouter() {
        ARouter.init(this);
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        ResourceSyncManager.INSTANCE.stop();
        ResourceSyncReceiver resourceSyncReceiver = this.resourceSyncReceiver;
        if (resourceSyncReceiver != null) {
            unregisterReceiver(resourceSyncReceiver);
            this.resourceSyncReceiver = null;
        }
    }

    private void initUeAnalyze() {
        UeAnalyze.init(this);
    }

    private void initSync() {
        LenovoIDApi.removeLog(true);
        if (((CommonPrefsUtils) Objects.requireNonNull(CommonPrefsUtils.getInstance(this))).getInternetAccess()) {
            this.iAccount.init(this);
            this.iDataSync.init();
            this.iCloudService.init(this);
        }
    }
}
