package com.zui.notes.main.edit;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.lenovo.api.stylusdraw.utils.DarkModeUtils;
import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.analyze.UeAnalyze;
import com.zui.notes.data.entity.Note;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.ConfigManager;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.databinding.ActivityEditBinding;
import com.zui.notes.main.home.PreviewFragment;
import com.zui.notes.main.ui.guide.LockGuideActivity;
import com.zui.notes.main.utils.CoroutinesHelper;
import com.zui.notes.main.utils.DeviceUtils;
import com.zui.notes.main.utils.FloatingViewUtils;
import com.zui.notes.main.utils.SPUtils;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.sync.account.IAccount;
import com.zui.notes.sync.backup.ICloudService;
import com.zui.notes.sync.cloud.IDataSync;
import com.zui.notes.utils.LiveDataBus;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ModeNightUtils;
import com.zui.notes.utils.PermissionUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import javax.inject.Inject;
import okhttp3.HttpUrl;
import zui.app.MessageDialog;

/* JADX INFO: loaded from: classes2.dex */
public class EditActivity extends Hilt_EditActivity<ActivityEditBinding> implements PreviewFragment.onCustomViewEmpty {

    @Inject
    public IAccount account;

    @Inject
    public ICloudService cloudService;

    @Inject
    public IDataSync dataSync;
    private EditViewModel editViewModel;
    private ActivityResultLauncher<Intent> guideLauncher;
    private boolean isDarkMode;
    private HomeReceiver mHomeReceiver;
    private MessageDialog mPermissionDialog;
    private PreviewFragment mPreviewFragment;
    private final String SCREENSTATU = "isScreenOn";
    private boolean isneedSleep = true;
    private boolean isFinsh = false;
    private boolean isCustomViewEmpty = false;

    static /* synthetic */ boolean lambda$permissionDialog$2(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        return i == 4;
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity, zui.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        LiveDataBus.getInstance(Constants.CREATE_NOTE_SCREEN_OFF).setValue(new Object());
        FloatingViewUtils.isEditActivity = true;
        FloatingViewUtils.getInstance().setScreenOffEditActivity(isScreenOff());
        super.onCreate(bundle);
        Logger.i("EditActivity onCreate");
        this.guideLauncher = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() { // from class: com.zui.notes.main.edit.EditActivity.1
            @Override // androidx.activity.result.ActivityResultCallback
            public void onActivityResult(ActivityResult activityResult) {
                Logger.e("guideLauncher result: " + activityResult.getResultCode());
            }
        });
        registerHomeReceiver();
        if (!DeviceUtils.isRegionRow()) {
            showCtaPromptDialog();
        }
        if (ConfigManager.getInstance(this).getCtaDialogShow() != 0) {
            showGuide(this, null);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Logger.i("EditActivity onNewIntent");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        MessageDialog messageDialog;
        super.onConfigurationChanged(configuration);
        if (!DeviceUtils.isRegionRow() && (messageDialog = this.mPermissionDialog) != null && messageDialog.isShowing()) {
            this.mPermissionDialog.dismiss();
            this.mPermissionDialog = null;
            showCtaPromptDialog();
        }
        boolean zIsModeNight = ModeNightUtils.isModeNight();
        Logger.d("EditActivity onConfiguration changed isFromScreen : " + isScreenOff() + " isDark:" + zIsModeNight);
        if (isScreenOff() || zIsModeNight) {
            setStatusBarBg(R.color.color_000000);
            setDarkStatusIcon(false);
            setNavigationBar(R.color.color_000000);
        } else {
            setStatusBarBg(R.color.edit_activity_background);
            setDarkStatusIcon(!zIsModeNight);
            setNavigationBar(R.color.color_system_grey);
        }
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity
    protected void initViews() {
        this.isDarkMode = ModeNightUtils.isModeNight();
        getWindow().addFlags(2621440);
        Logger.i("initViews isDarkMode " + this.isDarkMode);
        if (this.mPreviewFragment == null) {
            this.mPreviewFragment = (PreviewFragment) getSupportFragmentManager().findFragmentById(R.id.edit_fragment);
        }
        if (this.mPreviewFragment == null) {
            return;
        }
        if (isNeedToNightMode()) {
            DarkModeUtils.setForcedDark(true);
            SPUtils.put(this, Constants.IS_CREATE_FROM_OFF_SCREEN, true);
            getDelegate().setLocalNightMode(2);
            this.mPreviewFragment.resetVoiceLayoutColor();
        } else if (this.isDarkMode) {
            setNavigationBar(R.color.color_000000);
        } else {
            setNavigationBar(R.color.color_system_grey);
        }
        this.mPreviewFragment.showEmpty(false);
        this.mPreviewFragment.setClickedFinish(false);
        this.mPreviewFragment.mNoteModeManager.setStylusPenType(true);
        Log.d("EditActivity", "getStylusPenType: " + this.mPreviewFragment.mNoteModeManager.getStylusPenType() + " getMode: " + this.mPreviewFragment.mNoteModeManager.getMode());
        this.mPreviewFragment.isEditActivity(true);
    }

    protected void showCtaPromptDialog() {
        ConfigManager configManager = ConfigManager.getInstance(this);
        Logger.d("getCtaDialogShow : " + configManager.getCtaDialogShow());
        if (configManager.getCtaDialogShow() == 0) {
            MessageDialog messageDialog = this.mPermissionDialog;
            if (messageDialog != null) {
                messageDialog.show();
            } else {
                permissionDialog(configManager);
            }
        }
    }

    protected void permissionDialog(final ConfigManager configManager) {
        Logger.i("permissionDialog: ");
        final HashMap map = new HashMap();
        MessageDialog.Builder builder = new MessageDialog.Builder(this);
        builder.setMessageDialogType(3).setTitle(R.string.permission_title).addGroup(R.string.permission_group_1, 0).setCancelable(false).addPairedItem2Group(0, getString(R.string.permission_group_1_title_1), getString(R.string.permission_group_1_text_1), ContextCompat.getDrawable(this, R.drawable.ic_mic_new)).addPairedItem2Group(0, getString(R.string.permission_group_1_title_2), getString(R.string.permission_group_1_text_2), ContextCompat.getDrawable(this, R.drawable.ic_network_new)).addPairedItem2Group(0, getString(R.string.permission_group_1_title_3), getString(R.string.permission_group_1_text_3), ContextCompat.getDrawable(this, R.drawable.ic_sms_new));
        builder.setPositiveButton(R.string.permissionAgree, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.edit.EditActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m98lambda$permissionDialog$0$comzuinotesmaineditEditActivity(configManager, map, dialogInterface, i);
            }
        });
        builder.setNegativeButton(R.string.permissionDisagree, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.edit.EditActivity$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                this.f$0.m99lambda$permissionDialog$1$comzuinotesmaineditEditActivity(configManager, map, dialogInterface, i);
            }
        });
        builder.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.zui.notes.main.edit.EditActivity$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return EditActivity.lambda$permissionDialog$2(dialogInterface, i, keyEvent);
            }
        });
        MessageDialog messageDialogCreate = builder.create();
        this.mPermissionDialog = messageDialogCreate;
        messageDialogCreate.show();
    }

    /* JADX INFO: renamed from: lambda$permissionDialog$0$com-zui-notes-main-edit-EditActivity, reason: not valid java name */
    /* synthetic */ void m98lambda$permissionDialog$0$comzuinotesmaineditEditActivity(ConfigManager configManager, HashMap map, DialogInterface dialogInterface, int i) {
        showGuide(this, null);
        acceptCta(configManager);
        map.put("status", "1");
        sendEvent(map);
        this.mPermissionDialog = null;
    }

    /* JADX INFO: renamed from: lambda$permissionDialog$1$com-zui-notes-main-edit-EditActivity, reason: not valid java name */
    /* synthetic */ void m99lambda$permissionDialog$1$comzuinotesmaineditEditActivity(ConfigManager configManager, HashMap map, DialogInterface dialogInterface, int i) {
        showGuide(this, null);
        configManager.setCtaDialogShow(1);
        map.put("status", "0");
        sendEvent(map);
        this.mPermissionDialog = null;
    }

    public void showGuide(Context context, Boolean bool) {
        if (Objects.equals(Utils.getStringFromSharedPreferences(Constants.LANDING_PAGE_FLAG, "0"), "0") || Boolean.TRUE.equals(bool)) {
            Intent intent = new Intent(context, (Class<?>) LockGuideActivity.class);
            ActivityResultLauncher<Intent> activityResultLauncher = this.guideLauncher;
            if (activityResultLauncher != null) {
                activityResultLauncher.launch(intent);
            }
        }
    }

    public void acceptCta(ConfigManager configManager) {
        configManager.setCtaDialogShow(2);
        if (PermissionUtils.requestPhoneStatePermission(this)) {
            return;
        }
        initSync();
    }

    protected void initSync() {
        Logger.i("initSync");
        CoroutinesHelper.INSTANCE.launch(this, new Runnable() { // from class: com.zui.notes.main.edit.EditActivity.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    EditActivity.this.cloudService.init(EditActivity.this.getApplicationContext());
                    EditActivity.this.account.init(EditActivity.this.getApplicationContext());
                    EditActivity.this.dataSync.init();
                } catch (Exception e) {
                    Logger.e(e.getMessage());
                }
            }
        });
    }

    private void sendEvent(HashMap<String, String> map) {
        UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO126, map);
        Logger.d("notesBigData zno126 permission: " + map);
    }

    public boolean isScreenOff() {
        boolean z = getIntent().getIntExtra("isScreenOn", 0) == 0;
        Logger.d("isScreenOff: " + z);
        return z;
    }

    private boolean isNeedToNightMode() {
        return isScreenOff();
    }

    @Override // com.zui.notes.main.home.PreviewFragment.onCustomViewEmpty
    public void setCustomViewEmpty(boolean z) {
        this.isCustomViewEmpty = z;
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity
    public void initData() {
        Logger.i("initData");
        this.editViewModel = (EditViewModel) new ViewModelProvider(this).get(EditViewModel.class);
        this.mPreviewFragment.setScreenLockCreateFinshListener(new PreviewFragment.screenLockCreateFinshListener() { // from class: com.zui.notes.main.edit.EditActivity.3
            @Override // com.zui.notes.main.home.PreviewFragment.screenLockCreateFinshListener
            public void clickFinsh(boolean z) {
                Logger.d("setScreenLockCreateFinshListener clickFinsh");
                if (z) {
                    EditActivity.this.setScreenOff();
                } else {
                    EditActivity.this.finish();
                }
            }
        });
        this.editViewModel.getAllNotesLD().observe(this, new Observer() { // from class: com.zui.notes.main.edit.EditActivity$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m96lambda$initData$3$comzuinotesmaineditEditActivity((List) obj);
            }
        });
        this.editViewModel.getInsertNote().observe(this, new Observer() { // from class: com.zui.notes.main.edit.EditActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m97lambda$initData$4$comzuinotesmaineditEditActivity((Note) obj);
            }
        });
        if (getIntent().getIntExtra("isScreenOn", 0) == 0 && ModeNightUtils.isModeNight()) {
            this.editViewModel.queryAllNote();
        } else {
            this.mPreviewFragment.setDataId(new Note(true), true, NoteMode.PEN);
        }
    }

    /* JADX INFO: renamed from: lambda$initData$3$com-zui-notes-main-edit-EditActivity, reason: not valid java name */
    /* synthetic */ void m96lambda$initData$3$comzuinotesmaineditEditActivity(List list) {
        Logger.i("getAllNotes notes : " + list.size());
        removeEmptyNotes(list);
        if (this.isFinsh) {
            return;
        }
        this.editViewModel.insertNote(new Note(true));
    }

    /* JADX INFO: renamed from: lambda$initData$4$com-zui-notes-main-edit-EditActivity, reason: not valid java name */
    /* synthetic */ void m97lambda$initData$4$comzuinotesmaineditEditActivity(Note note) {
        Logger.d("insert Note result: " + note);
        if (note == null || TextUtils.isEmpty(note.getUuid())) {
            return;
        }
        this.mPreviewFragment.setDataId(note, true, NoteMode.PEN);
    }

    private void removeEmptyNotes(List<Note> list) {
        ArrayList arrayList = new ArrayList();
        for (int size = list.size() - 1; size >= 0; size--) {
            Note note = list.get(size);
            if (!note.isAiNoteType() && ((TextUtils.isEmpty(note.getData()) || HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(note.getData()) || "".equals(note.getPlain().replaceAll(Constants.NLINE_CHAR, "").replaceAll(" ", "")) || this.isCustomViewEmpty) && TextUtils.isEmpty(note.getTitle()))) {
                arrayList.add(note.getId());
            }
        }
        this.editViewModel.deleteNoteByIds(arrayList, this);
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity
    protected void resetFloatPosition(View view) {
        if (NoteMode.PEN == this.mPreviewFragment.mNoteModeManager.getMode()) {
            Logger.i("view changed ,need refresh floatutil's position");
            this.mPreviewFragment.refreshFloatPosition();
        }
    }

    private void checkShare(Intent intent) {
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        String type = intent.getType();
        if (!"android.intent.action.SEND".equals(action) || type == null) {
            return;
        }
        this.mPreviewFragment.setIntentFromShare(intent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.mPreviewFragment.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // zui.appcompat.app.AppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (this.mPreviewFragment.dispatchKeyEvent(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public boolean isHasEmptyNotes(List<Note> list) {
        if (list != null && !list.isEmpty()) {
            for (Note note : list) {
                if (!note.isAiNoteType() && (TextUtils.isEmpty(note.getData()) || HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(note.getData()) || "".equals(note.getPlain().replaceAll(Constants.NLINE_CHAR, "").replaceAll(" ", "")) || this.isCustomViewEmpty)) {
                    if (TextUtils.isEmpty(note.getTitle())) {
                        this.mPreviewFragment.setDataId(note, true, null);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public void setScreenOff() {
        this.mPreviewFragment.resetPenColor();
        this.mPreviewFragment.mainSaveData(false);
        this.isFinsh = true;
        this.editViewModel.queryAllNote();
        finishActivity(2000);
        finishActivity(Constants.REQUEST_ALBUM_CODE);
        finishAndRemoveTask();
    }

    @Override // zui.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        FloatingViewUtils.isEditActivity = true;
        Logger.d("onResume");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        Logger.d("onPause");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        FloatingViewUtils.isEditActivity = false;
        Logger.d("onStop");
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        restoreLocalNightMode();
        FloatingViewUtils.isEditActivity = true;
        super.onDestroy();
        FloatingViewUtils.isEditActivity = false;
        FloatingViewUtils.getInstance().setScreenOffEditActivity(false);
        Logger.i("onDestroy");
        this.isneedSleep = true;
        unregisterHomeReceiver();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            this.mPreviewFragment.stopVoice();
            Logger.d("keyCode: " + i);
            setScreenOff();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    private void restoreLocalNightMode() {
        DarkModeUtils.setForcedDark(false);
        SPUtils.put(this, Constants.IS_CREATE_FROM_OFF_SCREEN, false);
        getDelegate().setLocalNightMode(this.isDarkMode ? 2 : 1);
    }

    private void registerHomeReceiver() {
        if (this.mHomeReceiver == null) {
            this.mHomeReceiver = new HomeReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
            intentFilter.addAction("android.intent.action.SCREEN_OFF");
            registerReceiver(this.mHomeReceiver, intentFilter);
        }
    }

    private void unregisterHomeReceiver() {
        HomeReceiver homeReceiver = this.mHomeReceiver;
        if (homeReceiver != null) {
            unregisterReceiver(homeReceiver);
            this.mHomeReceiver = null;
        }
    }

    public class HomeReceiver extends BroadcastReceiver {
        private HomeReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(intent.getAction())) {
                String stringExtra = intent.getStringExtra(Constants.SYSTEM_DIALOG_REASON_KEY);
                if (Constants.HOME_KEY.equals(stringExtra) || Constants.RECENT_KEY.equals(stringExtra)) {
                    Logger.d("EditActivity -> HomeReceiver onReceive::press home or recents");
                    EditActivity.this.mPreviewFragment.stopVoice();
                    EditActivity.this.setScreenOff();
                    return;
                }
                return;
            }
            if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                Logger.d("EditActivity -> HomeReceiver onReceive::screen off");
                EditActivity.this.mPreviewFragment.stopVoice();
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        PreviewFragment previewFragment = this.mPreviewFragment;
        if (previewFragment != null) {
            previewFragment.onActivityResult(i, i2, intent);
        }
    }
}
