package com.zui.notes.settings;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.alibaba.android.arouter.launcher.ARouter;
import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.analyze.UeAnalyze;
import com.zui.notes.common.ARouterPath;
import com.zui.notes.common.utils.CommonPrefsUtils;
import com.zui.notes.levoice.AINotesHelper;
import com.zui.notes.settings.databinding.ActivitySettingsBinding;
import com.zui.notes.sync.account.IAccount;
import com.zui.notes.sync.backup.ICloudService;
import com.zui.notes.sync.backup.SyncStatus;
import com.zui.notes.sync.utils.CloudServiceHelper;
import com.zui.notes.sync.utils.SyncPrefsUtils;
import com.zui.notes.utils.CloudUtils;
import com.zui.notes.utils.DeviceUtils;
import com.zui.notes.utils.LiveDataBus;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.NetworkUtils;
import com.zui.notes.utils.PermissionUtils;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.inject.Inject;
import zui.app.MessageDialog;

/* JADX INFO: loaded from: classes3.dex */
public class SettingsActivity extends Hilt_SettingsActivity<ActivitySettingsBinding> implements View.OnClickListener {
    private static final int ACCOUNT_REQUEST_CODE = 1001;
    private static final double INDENT_SCALE = 0.125d;
    private static final int ITEM_TITLE_MAX_LINES = 3;
    private static final String STATUS_CODE = "0";
    private static final int SYNC_STATUS_TEXT_MAX_EMS = 2;
    private static final int USER_ID_TEXT_MAX_EMS = 3;

    @Inject
    public IAccount account;

    @Inject
    public ICloudService cloudService;
    private HashMap<String, String> loginOrOut;
    private ExecutorService mLoadDataService;
    private SettingsViewModel settingsViewModel;
    private final BroadcastReceiver syncDataReceiver = new BroadcastReceiver() { // from class: com.zui.notes.settings.SettingsActivity.1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                Logger.e("intent is null");
            }
            Logger.d("receive action: " + intent.getAction());
            String action = intent.getAction();
            action.hashCode();
            switch (action) {
                case "com.zui.notes.AUTO_SYNC_STATUS_CHAGNED":
                    SettingsActivity.this.updateView();
                    break;
                case "com.zui.notes.SYNCING":
                    SettingsActivity.this.setSyncView(true);
                    break;
                case "com.zui.notes.SYNC_DATA_END":
                    SettingsActivity.this.settingsViewModel.showServerFullDialog(SettingsActivity.this, false);
                    SettingsActivity.this.setSyncView(false);
                    boolean booleanExtra = intent.getBooleanExtra("sync_data_result", false);
                    Logger.d("syncResult: " + booleanExtra);
                    if (booleanExtra) {
                        SettingsActivity.this.setLastSyncTime();
                        break;
                    }
                    break;
            }
        }
    };
    private int syncStatus;

    @Override // com.zui.notes.common.base.BaseJavaActivity
    protected void initViews() {
        setDarkStatusIcon(true);
        setStatusBarBg(R.color.setting_title_bar_color);
        setNavigationBar(R.color.setting_main_page_bg);
        registerReceiver();
        ((ActivitySettingsBinding) this.binding).settingBack.setOnClickListener(this);
        ((ActivitySettingsBinding) this.binding).features.setOnClickListener(this);
        if (!CloudUtils.INSTANCE.isSupportCloud(this)) {
            ((ActivitySettingsBinding) this.binding).accountSetting.setVisibility(8);
            ((ActivitySettingsBinding) this.binding).layoutSyncStatus.setVisibility(8);
            ((ActivitySettingsBinding) this.binding).switchAutoSyncWlan.setVisibility(8);
            ((ActivitySettingsBinding) this.binding).layoutSyncNotes.setVisibility(8);
            ((ActivitySettingsBinding) this.binding).wlanSyncDivider.getRoot().setVisibility(8);
            ((ActivitySettingsBinding) this.binding).syncStateDivider.getRoot().setVisibility(8);
            ((ActivitySettingsBinding) this.binding).syncNotesDivider.setVisibility(8);
            return;
        }
        ((ActivitySettingsBinding) this.binding).accountSetting.setOnClickListener(this);
        ((ActivitySettingsBinding) this.binding).layoutSyncStatus.setOnClickListener(this);
        ((ActivitySettingsBinding) this.binding).switchAutoSyncWlan.setOnClickListener(this);
        ((ActivitySettingsBinding) this.binding).layoutSyncNotes.setOnClickListener(this);
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity
    public void initData() {
        this.mLoadDataService = Executors.newFixedThreadPool(1);
        this.settingsViewModel = (SettingsViewModel) new ViewModelProvider(this).get(SettingsViewModel.class);
        final CommonPrefsUtils commonPrefsUtils = CommonPrefsUtils.getInstance(this);
        commonPrefsUtils.setLoginDialogShow(1);
        LiveDataBus.getInstance(CommonPrefsUtils.PREF_KEY_SYNC_FROM_LOGIN).observe(this, new Observer() { // from class: com.zui.notes.settings.SettingsActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m380lambda$initData$0$comzuinotessettingsSettingsActivity(commonPrefsUtils, obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$initData$0$com-zui-notes-settings-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m380lambda$initData$0$comzuinotessettingsSettingsActivity(CommonPrefsUtils commonPrefsUtils, Object obj) {
        if (!commonPrefsUtils.getSyncFromLogin() || this.settingsViewModel.isSync()) {
            return;
        }
        commonPrefsUtils.setSyncFromLogin(false);
        this.settingsViewModel.autoSync();
    }

    @Override // zui.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        updateView();
        updateItemTextView();
    }

    private void updateItemTextView() {
        ((ActivitySettingsBinding) this.binding).tvUserIdTitle.post(new Runnable() { // from class: com.zui.notes.settings.SettingsActivity$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m383lambda$updateItemTextView$1$comzuinotessettingsSettingsActivity();
            }
        });
        ((ActivitySettingsBinding) this.binding).tvSyncStatusTitle.post(new Runnable() { // from class: com.zui.notes.settings.SettingsActivity$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m384lambda$updateItemTextView$2$comzuinotessettingsSettingsActivity();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$updateItemTextView$1$com-zui-notes-settings-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m383lambda$updateItemTextView$1$comzuinotessettingsSettingsActivity() {
        Logger.i("tvUserIdTitle.getLineCount = " + ((ActivitySettingsBinding) this.binding).tvUserIdTitle.getLineCount());
        if (((ActivitySettingsBinding) this.binding).tvUserIdTitle.getLineCount() >= 3) {
            ((ActivitySettingsBinding) this.binding).tvUserId.setMaxEms(3);
            ((ActivitySettingsBinding) this.binding).tvUserId.setSingleLine();
            ((ActivitySettingsBinding) this.binding).tvUserId.setEllipsize(TextUtils.TruncateAt.END);
        }
    }

    /* JADX INFO: renamed from: lambda$updateItemTextView$2$com-zui-notes-settings-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m384lambda$updateItemTextView$2$comzuinotessettingsSettingsActivity() {
        Logger.i("tvSyncStatusTitle.getLineCount = " + ((ActivitySettingsBinding) this.binding).tvSyncStatusTitle.getLineCount());
        if (((ActivitySettingsBinding) this.binding).tvSyncStatusTitle.getLineCount() >= 3) {
            ((ActivitySettingsBinding) this.binding).tvSyncStatus.setMaxEms(2);
            ((ActivitySettingsBinding) this.binding).tvSyncStatus.setSingleLine();
            ((ActivitySettingsBinding) this.binding).tvSyncStatus.setEllipsize(TextUtils.TruncateAt.END);
        }
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ExecutorService executorService = this.mLoadDataService;
        if (executorService != null) {
            executorService.shutdownNow();
        }
        unregisterReceiver(this.syncDataReceiver);
    }

    private void setSettingsPadding() {
        if (DeviceUtils.isOrientationLand(this)) {
            int i = (int) (((double) DeviceUtils.getScreenHW(this)[0]) * INDENT_SCALE);
            ((ActivitySettingsBinding) this.binding).settingsScroll.setPadding(i, 0, i, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateView() {
        this.loginOrOut = new HashMap<>();
        if (this.account.isLogin(this)) {
            this.loginOrOut.put("type", "1");
            ((ActivitySettingsBinding) this.binding).tvUserId.setText(this.account.getUserName(this));
            this.mLoadDataService.execute(new Runnable() { // from class: com.zui.notes.settings.SettingsActivity$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m386lambda$updateView$4$comzuinotessettingsSettingsActivity();
                }
            });
        } else {
            this.loginOrOut.put("type", "2");
            ((ActivitySettingsBinding) this.binding).tvUserId.setText(getString(R.string.setting_not_login));
            disableSyncItems();
            UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO108, this.loginOrOut);
            Logger.d("notesBigData zno108 loginOrOut: " + this.loginOrOut);
        }
    }

    /* JADX INFO: renamed from: lambda$updateView$4$com-zui-notes-settings-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m386lambda$updateView$4$comzuinotessettingsSettingsActivity() {
        this.syncStatus = this.cloudService.getSyncStatus(this);
        runOnUiThread(new Runnable() { // from class: com.zui.notes.settings.SettingsActivity$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m385lambda$updateView$3$comzuinotessettingsSettingsActivity();
            }
        });
    }

    /* JADX INFO: renamed from: lambda$updateView$3$com-zui-notes-settings-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m385lambda$updateView$3$comzuinotessettingsSettingsActivity() {
        Logger.d("updateView syncStatus: " + this.syncStatus);
        if (this.syncStatus == SyncStatus.SYNC_SWITCH_UNKNOWN.getCode()) {
            disableSyncItems();
        } else {
            enableSyncItems();
        }
        if (this.syncStatus == SyncStatus.SYNC_SWITCH_OFF.getCode()) {
            cancelSync();
        }
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO108, this.loginOrOut);
        Logger.d("notesBigData zno108 loginOrOut: " + this.loginOrOut);
    }

    private void enableSyncItems() {
        boolean zIsAutoSyncOn = this.cloudService.isAutoSyncOn();
        Logger.d("enableSyncItems isAutoSyncOn: " + zIsAutoSyncOn);
        setWLANLayoutVisibility(zIsAutoSyncOn);
        if (zIsAutoSyncOn) {
            HashMap map = new HashMap();
            UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO111, map);
            Logger.d("notesBigData zno111 isAutoSyncStatus: " + map);
            ((ActivitySettingsBinding) this.binding).tvSyncStatus.setText(getString(R.string.setting_turn_on));
        } else {
            ((ActivitySettingsBinding) this.binding).tvSyncStatus.setText(getString(R.string.setting_turn_off));
        }
        ((ActivitySettingsBinding) this.binding).layoutSyncStatus.setClickable(true);
        ((ActivitySettingsBinding) this.binding).layoutSyncNotes.setClickable(true);
        ((ActivitySettingsBinding) this.binding).layoutSyncStatus.setAlpha(1.0f);
        ((ActivitySettingsBinding) this.binding).layoutSyncNotes.setAlpha(1.0f);
        setLastSyncTime();
        setSyncView(this.settingsViewModel.isSync());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLastSyncTime() {
        String lastSyncTime = SyncPrefsUtils.getInstance(this).getLastSyncTime();
        Logger.d("setLastSyncTime : " + lastSyncTime);
        if (TextUtils.isEmpty(lastSyncTime)) {
            ((ActivitySettingsBinding) this.binding).lastSyncText.setVisibility(8);
            ((ActivitySettingsBinding) this.binding).lastSyncTime.setVisibility(8);
        } else {
            ((ActivitySettingsBinding) this.binding).lastSyncText.setVisibility(0);
            ((ActivitySettingsBinding) this.binding).lastSyncTime.setVisibility(0);
            ((ActivitySettingsBinding) this.binding).lastSyncTime.setText(lastSyncTime);
        }
    }

    private void disableSyncItems() {
        Logger.d("disableSyncItems");
        ((ActivitySettingsBinding) this.binding).tvSyncStatus.setText(getString(R.string.setting_turn_off));
        ((ActivitySettingsBinding) this.binding).layoutSyncStatus.setClickable(false);
        ((ActivitySettingsBinding) this.binding).layoutSyncNotes.setClickable(false);
        ((ActivitySettingsBinding) this.binding).layoutSyncStatus.setAlpha(0.4f);
        ((ActivitySettingsBinding) this.binding).layoutSyncNotes.setAlpha(0.4f);
        ((ActivitySettingsBinding) this.binding).lastSyncText.setVisibility(8);
        ((ActivitySettingsBinding) this.binding).lastSyncTime.setVisibility(8);
        setWLANLayoutVisibility(false);
    }

    private void setWLANLayoutVisibility(boolean z) {
        if (DeviceUtils.isWifiPad()) {
            ((ActivitySettingsBinding) this.binding).wlanSync.setVisibility(8);
            ((ActivitySettingsBinding) this.binding).wlanSyncDivider.getRoot().setVisibility(8);
            return;
        }
        if (z) {
            ((ActivitySettingsBinding) this.binding).wlanSync.setVisibility(0);
            ((ActivitySettingsBinding) this.binding).wlanSyncDivider.getRoot().setVisibility(0);
            ((ActivitySettingsBinding) this.binding).switchAutoSyncWlan.setChecked(SyncPrefsUtils.getInstance(this).getAutoSyncOnlyWlan());
        } else {
            ((ActivitySettingsBinding) this.binding).wlanSync.setVisibility(8);
            ((ActivitySettingsBinding) this.binding).wlanSyncDivider.getRoot().setVisibility(8);
        }
        if (DeviceUtils.isPhone()) {
            ((ActivitySettingsBinding) this.binding).syncStateDivider.getRoot().setVisibility(8);
            ((ActivitySettingsBinding) this.binding).wlanSyncDivider.getRoot().setVisibility(8);
        }
    }

    private void registerReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.zui.notes.SYNC_DATA_END");
        intentFilter.addAction("com.zui.notes.SYNCING");
        intentFilter.addAction("com.zui.notes.AUTO_SYNC_STATUS_CHAGNED");
        registerReceiver(this.syncDataReceiver, intentFilter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSyncView(boolean z) {
        Logger.d("setSyncView, isSyncing: " + z);
        if (z) {
            ((ActivitySettingsBinding) this.binding).layoutSyncNotes.setClickable(false);
            ((ActivitySettingsBinding) this.binding).syncNotes.setText(R.string.setting_syncing);
            ((ActivitySettingsBinding) this.binding).syncNotes.setTextColor(getColor(R.color.setting_note_syncing_tv_color));
            ((ActivitySettingsBinding) this.binding).syncLoading.startAnimation();
            return;
        }
        ((ActivitySettingsBinding) this.binding).syncNotes.setText(R.string.setting_sync_notes);
        ((ActivitySettingsBinding) this.binding).syncNotes.setTextColor(getColor(R.color.setting_item_title_color));
        ((ActivitySettingsBinding) this.binding).syncLoading.stopAnimation();
        ((ActivitySettingsBinding) this.binding).layoutSyncNotes.setClickable(true);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.ai_record) {
            Logger.d("ai record item click");
            if (AINotesHelper.isAINotesInstalled(this)) {
                AINotesHelper.startAINotesSetting(this);
            } else {
                Toast.makeText(this, "Package com.lenovo.levoice_notes not install!", 0).show();
            }
            settingPageClick(new HashMap<>(), "2");
            return;
        }
        if (id == R.id.setting_back) {
            finish();
            return;
        }
        if (id == R.id.layout_sync_notes) {
            Logger.d("sync note item click");
            if (PermissionUtils.requestPhoneStatePermission(this)) {
                return;
            }
            doSyncData();
            return;
        }
        if (id == R.id.layout_sync_status) {
            Logger.d("sync status item click");
            CloudServiceHelper.jumpToCloudService(this);
            return;
        }
        if (id == R.id.account_setting) {
            this.account.showLoginPage(this);
            settingPageClick(new HashMap<>(), "1");
            return;
        }
        if (id == R.id.switch_auto_sync_wlan) {
            final SyncPrefsUtils syncPrefsUtils = SyncPrefsUtils.getInstance(this);
            final HashMap<String, String> map = new HashMap<>();
            if (syncPrefsUtils.getAutoSyncOnlyWlan()) {
                showDataFlowDialog(R.string.dialog_data_flow_wlan_turn_off_content, new DialogInterface.OnClickListener() { // from class: com.zui.notes.settings.SettingsActivity$$ExternalSyntheticLambda2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        this.f$0.m381lambda$onClick$5$comzuinotessettingsSettingsActivity(map, syncPrefsUtils, dialogInterface, i);
                    }
                }, new DialogInterface.OnClickListener() { // from class: com.zui.notes.settings.SettingsActivity$$ExternalSyntheticLambda1
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        this.f$0.m382lambda$onClick$6$comzuinotessettingsSettingsActivity(syncPrefsUtils, dialogInterface, i);
                    }
                });
                return;
            }
            map.put("status", "1");
            ((ActivitySettingsBinding) this.binding).switchAutoSyncWlan.setChecked(true);
            syncPrefsUtils.setAutoSyncOnlyWlan(true);
            sendEvent(map);
            return;
        }
        if (id == R.id.features) {
            ARouter.getInstance().build(ARouterPath.MAIN_FUNCTION).navigation();
            Logger.d("features item clicked");
            settingPageClick(new HashMap<>(), "3");
        }
    }

    /* JADX INFO: renamed from: lambda$onClick$5$com-zui-notes-settings-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m381lambda$onClick$5$comzuinotessettingsSettingsActivity(HashMap map, SyncPrefsUtils syncPrefsUtils, DialogInterface dialogInterface, int i) {
        map.put("status", "0");
        Logger.d("turn only wlan sync switch off!");
        cancelSync();
        ((ActivitySettingsBinding) this.binding).switchAutoSyncWlan.setChecked(false);
        syncPrefsUtils.setAutoSyncOnlyWlan(false);
        sendEvent(map);
    }

    /* JADX INFO: renamed from: lambda$onClick$6$com-zui-notes-settings-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m382lambda$onClick$6$comzuinotessettingsSettingsActivity(SyncPrefsUtils syncPrefsUtils, DialogInterface dialogInterface, int i) {
        ((ActivitySettingsBinding) this.binding).switchAutoSyncWlan.setChecked(true);
        syncPrefsUtils.setAutoSyncOnlyWlan(true);
    }

    private void sendEvent(HashMap<String, String> map) {
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO109, map);
        Logger.d("notesBigData zno109 switchButton: " + map);
    }

    private void settingPageClick(HashMap<String, String> map, String str) {
        map.put("type", str);
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO107, map);
        Logger.d("notesBigData zno107 settingPageClick --> setClick: " + map);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 == -1 && i == 1001) {
            updateView();
            Logger.d("onActivityResult success");
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (i == 5 && iArr.length == 1 && iArr[0] == 0) {
            doSyncData();
        } else {
            super.onRequestPermissionsResult(i, strArr, iArr);
        }
    }

    private void doSyncData() {
        if (!NetworkUtils.isNetworkConnected(this)) {
            Toast.makeText(this, getString(R.string.sync_error_network_not_available), 0).show();
        } else if (NetworkUtils.isWifiConnected(this)) {
            startSync();
        } else {
            showDataFlowDialog(R.string.dialog_data_flow_content, new DialogInterface.OnClickListener() { // from class: com.zui.notes.settings.SettingsActivity$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    this.f$0.m379lambda$doSyncData$7$comzuinotessettingsSettingsActivity(dialogInterface, i);
                }
            }, null);
        }
    }

    /* JADX INFO: renamed from: lambda$doSyncData$7$com-zui-notes-settings-SettingsActivity, reason: not valid java name */
    /* synthetic */ void m379lambda$doSyncData$7$comzuinotessettingsSettingsActivity(DialogInterface dialogInterface, int i) {
        startSync();
    }

    private void showDataFlowDialog(int i, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2) {
        MessageDialog.Builder builder = new MessageDialog.Builder(this);
        builder.setMessageDialogType(0);
        builder.setTitle(R.string.dialog_data_flow_title);
        builder.setMessage(i);
        builder.setPositiveButton(R.string.ok, onClickListener);
        builder.setNegativeButton(R.string.cancel, onClickListener2).create();
        builder.show();
    }

    private void startSync() {
        setSyncView(true);
        SyncPrefsUtils.getInstance(this).setAutoSync(false);
        this.settingsViewModel.startSync();
    }

    private void cancelSync() {
        if (this.settingsViewModel.isSync() && SyncPrefsUtils.getInstance(this).isAutoSync()) {
            this.settingsViewModel.cancelSync();
        }
    }
}
