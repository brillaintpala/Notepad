package com.zui.notes.sync.cloud;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.zui.notes.common.utils.CommonPrefsUtils;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.sync.R;
import com.zui.notes.sync.account.IAccount;
import com.zui.notes.sync.account.LenovoIdAccount;
import com.zui.notes.sync.backup.CloudServiceImpl;
import com.zui.notes.sync.receiver.NetWorkStateReceiver;
import com.zui.notes.sync.utils.SyncPrefsUtils;
import com.zui.notes.utils.CloudUtils;
import com.zui.notes.utils.DeviceUtils;
import com.zui.notes.utils.LiveDataBus;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.NetworkUtils;
import com.zui.notes.utils.SystemProps;
import com.zui.notes.utils.TimeUtils;
import com.zui.opendeviceidlibrary.OpenDeviceId;
import com.zui.sync.api.XUISyncApi;
import java.util.Arrays;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import zui.app.MessageDialog;

/* JADX INFO: compiled from: DataSyncImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\u0018\u0000 '2\u00020\u0001:\u0001'B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0012\u0010\u000e\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0010H\u0016J\u0010\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\nH\u0016J\u0012\u0010\u0017\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0002J\b\u0010\u001a\u001a\u00020\rH\u0016J\u0018\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0015H\u0016J\u0010\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u0003H\u0002J\u0010\u0010 \u001a\u00020\n2\u0006\u0010!\u001a\u00020\rH\u0002J\u0010\u0010\"\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u0003H\u0002J\u0018\u0010\"\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010#\u001a\u00020\rH\u0016J\u0010\u0010$\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u0015H\u0002J\b\u0010&\u001a\u00020\nH\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006("}, d2 = {"Lcom/zui/notes/sync/cloud/DataSyncImpl;", "Lcom/zui/notes/sync/cloud/IDataSync;", "mContext", "Landroid/content/Context;", "dbRepository", "Lcom/zui/notes/data/repository/DbRepository;", "(Landroid/content/Context;Lcom/zui/notes/data/repository/DbRepository;)V", "dataAccessProxyImpl", "Lcom/zui/notes/sync/cloud/DataAccessProxyImpl;", "autoSync", "", "cancelSync", "needReSync", "", "currentShowNote", "note", "Lcom/zui/notes/data/entity/Note;", "doNotesUpdateModifyTimeError", "info", "doSyncError", "errCode", "", "init", "isNullOrEmpty", "s", "", "isSync", "onSyncResult", "state", "errcode", "registerNetWorkStateReceiver", "context", "sendSyncResultBroadcast", "result", "showServerFullDialog", "needCheck", "showToast", "textId", "syncData", "Companion", "lib_sync_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DataSyncImpl implements IDataSync {
    private static final int SYNCING = 1;
    private static final int SYNC_CANCELED = 4;
    private static final int SYNC_FAILED = 3;
    private static final int SYNC_START = 0;
    private static final int SYNC_SUCCESS = 2;
    private static volatile IDataSync mInstance;
    private static boolean needAutoSync;
    private DataAccessProxyImpl dataAccessProxyImpl;
    private final DbRepository dbRepository;
    private final Context mContext;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Handler mMainHandler = new Handler(Looper.getMainLooper());

    public DataSyncImpl(Context mContext, DbRepository dbRepository) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        this.mContext = mContext;
        this.dbRepository = dbRepository;
    }

    @Override // com.zui.notes.sync.cloud.IDataSync
    public void init() throws Throwable {
        Logger.i("initSyncSdk");
        CommonPrefsUtils companion = CommonPrefsUtils.INSTANCE.getInstance(this.mContext);
        boolean z = false;
        if (companion != null && !companion.getInternetAccess()) {
            z = true;
        }
        if (z) {
            Logger.e("initSyncSdk: can not allowed use net work");
            return;
        }
        final XUISyncApi xUISyncApi = XUISyncApi.getInstance();
        this.dataAccessProxyImpl = new DataAccessProxyImpl(this.mContext, this.dbRepository);
        if (DeviceUtils.isQOrLater()) {
            int iInit = new OpenDeviceId().init(this.mContext.getApplicationContext(), new OpenDeviceId.CallBack() { // from class: com.zui.notes.sync.cloud.DataSyncImpl$$ExternalSyntheticLambda1
                @Override // com.zui.opendeviceidlibrary.OpenDeviceId.CallBack
                public final void serviceConnected(Object obj, OpenDeviceId openDeviceId) throws Throwable {
                    DataSyncImpl.m396init$lambda0(xUISyncApi, this, (String) obj, openDeviceId);
                }
            });
            if (iInit < 0) {
                Logger.i("initSyncSdk: ret = " + iInit);
                String gsn = SystemProps.getGsn();
                Logger.i("initSyncSdk: sn = " + gsn);
                xUISyncApi.init(this.mContext, "", this.dataAccessProxyImpl, gsn);
            }
        } else {
            xUISyncApi.init(this.mContext, "", this.dataAccessProxyImpl, null);
        }
        xUISyncApi.saveDebugLog(true ^ Logger.canLogUserVersion());
        registerNetWorkStateReceiver(this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: init$lambda-0, reason: not valid java name */
    public static final void m396init$lambda0(XUISyncApi xUISyncApi, DataSyncImpl this$0, String s, OpenDeviceId openDeviceId) throws Throwable {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(s, "s");
        Intrinsics.checkNotNullParameter(openDeviceId, "openDeviceId");
        Logger.i("initSyncSdk: s = " + s);
        String oaid = openDeviceId.getOAID();
        Logger.i("serviceConnected: oaid = " + oaid);
        xUISyncApi.init(this$0.mContext, "", this$0.dataAccessProxyImpl, oaid);
    }

    private final void registerNetWorkStateReceiver(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        context.registerReceiver(new NetWorkStateReceiver(), intentFilter);
    }

    @Override // com.zui.notes.sync.cloud.IDataSync
    public void syncData() throws Throwable {
        CommonPrefsUtils companion = CommonPrefsUtils.INSTANCE.getInstance(this.mContext);
        boolean z = false;
        if (companion != null && !companion.getInternetAccess()) {
            z = true;
        }
        if (z) {
            Logger.i("syncData: can not allowed use net work");
            return;
        }
        IAccount iAccountInstance = LenovoIdAccount.INSTANCE.instance(this.dbRepository);
        if (!iAccountInstance.isLogin(this.mContext)) {
            Logger.i("syncData :: not logined ");
            return;
        }
        if (!NetworkUtils.isNetworkConnected(this.mContext)) {
            Logger.i("syncData :: network is not connected");
            mMainHandler.post(new Runnable() { // from class: com.zui.notes.sync.cloud.DataSyncImpl$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    DataSyncImpl.m398syncData$lambda1(this.f$0);
                }
            });
            return;
        }
        Logger.i("syncData :: is Sync : " + isSync());
        if (isSync()) {
            needAutoSync = true;
            Logger.i("needAutoSync");
            cancelSync(true);
            return;
        }
        iAccountInstance.getUserIdAndLpsust(this.mContext, new IAccount.UserIdAndLpsustCallBack() { // from class: com.zui.notes.sync.cloud.DataSyncImpl$$ExternalSyntheticLambda0
            @Override // com.zui.notes.sync.account.IAccount.UserIdAndLpsustCallBack
            public final void onCallBack(String str, String str2) {
                DataSyncImpl.m399syncData$lambda2(this.f$0, str, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: syncData$lambda-1, reason: not valid java name */
    public static final void m398syncData$lambda1(DataSyncImpl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showToast(R.string.sync_error_network_not_available);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: syncData$lambda-2, reason: not valid java name */
    public static final void m399syncData$lambda2(DataSyncImpl this$0, String str, String str2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Logger.i("syncData :: have userid: " + (!this$0.isNullOrEmpty(str)) + " have lpsust: " + (!this$0.isNullOrEmpty(str2)));
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str3 = String.format("syncData :: userid is %s , lpsust is %s", Arrays.copyOf(new Object[]{str, str2}, 2));
        Intrinsics.checkNotNullExpressionValue(str3, "format(format, *args)");
        Logger.d(str3);
        if (!XUISyncApi.getInstance().sync(str, str2, "")) {
            this$0.sendSyncResultBroadcast(false);
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.zui.notes.SYNCING");
        this$0.mContext.sendBroadcast(intent);
    }

    @Override // com.zui.notes.sync.cloud.IDataSync
    public void cancelSync(boolean needReSync) throws Throwable {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("cancelSync :: needResync %s", Arrays.copyOf(new Object[]{String.valueOf(needReSync)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        Logger.i(str);
        SyncPrefsUtils companion = SyncPrefsUtils.INSTANCE.getInstance(this.mContext);
        if (companion != null) {
            companion.setCancelNeedResync(needReSync);
        }
        XUISyncApi.getInstance().cancelSync();
    }

    @Override // com.zui.notes.sync.cloud.IDataSync
    public boolean isSync() {
        CommonPrefsUtils companion = CommonPrefsUtils.INSTANCE.getInstance(this.mContext);
        if ((companion == null || companion.getInternetAccess()) ? false : true) {
            Logger.e("isSync: can not allowed use net work");
            return false;
        }
        return XUISyncApi.getInstance().isSync();
    }

    @Override // com.zui.notes.sync.cloud.IDataSync
    public void autoSync() throws Throwable {
        if (!CloudUtils.INSTANCE.isSupportCloud(this.mContext)) {
            Logger.i("syncData :: not support cloud sync");
            return;
        }
        if (!LenovoIdAccount.INSTANCE.instance(this.dbRepository).isLogin(this.mContext)) {
            Logger.i("syncData :: not logined ");
            return;
        }
        if (!NetworkUtils.isNetworkConnected(this.mContext)) {
            Logger.i("syncData :: network is not connected");
            mMainHandler.post(new Runnable() { // from class: com.zui.notes.sync.cloud.DataSyncImpl$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    DataSyncImpl.m395autoSync$lambda3(this.f$0);
                }
            });
            return;
        }
        SyncPrefsUtils companion = SyncPrefsUtils.INSTANCE.getInstance(this.mContext);
        boolean zIsAutoSyncOn = CloudServiceImpl.INSTANCE.instance(this.dbRepository).isAutoSyncOn();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Object[] objArr = new Object[3];
        objArr[0] = Boolean.valueOf(zIsAutoSyncOn);
        objArr[1] = companion != null ? Boolean.valueOf(companion.getAutoSyncOnlyWlan()) : null;
        objArr[2] = Boolean.valueOf(NetworkUtils.isWifiConnected(this.mContext));
        String str = String.format("autoSync :: auto is alow: %s, only wlan : %s, is wifi connectted : %s ", Arrays.copyOf(objArr, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        Logger.d(str);
        if (zIsAutoSyncOn) {
            if (!(companion != null && companion.getAutoSyncOnlyWlan()) || NetworkUtils.isWifiConnected(this.mContext)) {
                SyncPrefsUtils companion2 = SyncPrefsUtils.INSTANCE.getInstance(this.mContext);
                if (companion2 != null) {
                    companion2.setAutoSync(true);
                }
                syncData();
                return;
            }
        }
        Logger.i("autoSync :: is Sync : " + isSync());
        if (isSync()) {
            cancelSync(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: autoSync$lambda-3, reason: not valid java name */
    public static final void m395autoSync$lambda3(DataSyncImpl this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.showToast(R.string.sync_error_network_not_available);
    }

    @Override // com.zui.notes.sync.cloud.IDataSync
    public void onSyncResult(int state, int errcode) throws Throwable {
        SyncPrefsUtils companion = SyncPrefsUtils.INSTANCE.getInstance(this.mContext);
        boolean z = true;
        if (state != 2) {
            if (state == 3) {
                if (companion != null) {
                    companion.setSyncErrorCode(errcode);
                }
                if (errcode == 1301) {
                    return;
                }
                doSyncError(errcode);
                Logger.d("state:" + state + "  errcode:" + errcode + "  sync failed");
            } else {
                if (state != 4) {
                    return;
                }
                if ((companion == null || companion.getCancelNeedResync()) ? false : true) {
                    autoSync();
                    Logger.d("state:" + state + "  errcode:" + errcode + "  sync canceled");
                }
            }
            z = false;
        } else {
            if (companion != null) {
                companion.setLastSyncTime(TimeUtils.getNowTime(this.mContext));
            }
            LiveDataBus.getInstance("com.zui.notes.SYNC_UPDATE_LIST").postValue(true);
            this.mContext.sendBroadcast(new Intent("com.zui.notes.UPDATE_LIST"), "com.zui.notes.broadcast_PERMISSION");
            Logger.d("state:" + state + "  errcode:" + errcode + "  sync success");
        }
        sendSyncResultBroadcast(z);
        if (needAutoSync) {
            autoSync();
            needAutoSync = false;
        }
    }

    private final void sendSyncResultBroadcast(boolean result) {
        Intent intent = new Intent();
        intent.setAction("com.zui.notes.SYNC_DATA_END");
        intent.putExtra("sync_data_result", result);
        this.mContext.sendBroadcast(intent);
    }

    @Override // com.zui.notes.sync.cloud.IDataSync
    public void showServerFullDialog(Context context, boolean needCheck) {
        Intrinsics.checkNotNullParameter(context, "context");
        SyncPrefsUtils companion = SyncPrefsUtils.INSTANCE.getInstance(context);
        Integer numValueOf = companion != null ? Integer.valueOf(companion.getSyncErrorCode()) : null;
        if (numValueOf != null && numValueOf.intValue() == 1301) {
            if (needCheck) {
                long lastServerFullShowTime = companion.getLastServerFullShowTime();
                if (lastServerFullShowTime <= 0 || System.currentTimeMillis() - lastServerFullShowTime >= TimeUtils.ONE_WEEK_TIME) {
                    showServerFullDialog(context);
                    companion.setLastServerFullShowTime(System.currentTimeMillis());
                    return;
                }
                return;
            }
            showServerFullDialog(context);
        }
    }

    @Override // com.zui.notes.sync.cloud.IDataSync
    public void doNotesUpdateModifyTimeError(Note info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (System.currentTimeMillis() < info.getModifiedTime()) {
            info.setCreatedTime(System.currentTimeMillis());
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            info.setUuid(string);
            info.setId(-1L);
        }
    }

    @Override // com.zui.notes.sync.cloud.IDataSync
    public void currentShowNote(Note note) {
        DataAccessProxyImpl dataAccessProxyImpl = this.dataAccessProxyImpl;
        if (dataAccessProxyImpl != null) {
            dataAccessProxyImpl.currentShowNote(note);
        }
    }

    private final void showServerFullDialog(Context context) {
        Logger.i("showServerFullDialog");
        MessageDialog.Builder builder = new MessageDialog.Builder(context);
        builder.setMessageDialogType(0);
        builder.setTitle(R.string.dialog_sync_server_memory_full_title);
        builder.setMessage(R.string.dialog_sync_server_memory_full_content);
        builder.setPositiveButton(R.string.ok, (DialogInterface.OnClickListener) null).create();
        builder.show();
    }

    private final void doSyncError(int errCode) {
        Logger.e("doSyncError: " + errCode);
        if (errCode == 1001) {
            showToast(R.string.sync_error_network_not_available);
            return;
        }
        if (errCode == 1205) {
            showToast(R.string.sync_error_syncing_other_device);
        } else if (errCode == 1902) {
            showToast(R.string.sync_error_version_update);
        } else {
            showToast(R.string.sync_error_retry_later);
        }
    }

    private final void showToast(final int textId) {
        mMainHandler.post(new Runnable() { // from class: com.zui.notes.sync.cloud.DataSyncImpl$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                DataSyncImpl.m397showToast$lambda4(this.f$0, textId);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showToast$lambda-4, reason: not valid java name */
    public static final void m397showToast$lambda4(DataSyncImpl this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Toast.makeText(this$0.mContext, i, 0).show();
    }

    private final boolean isNullOrEmpty(String s) {
        return s == null || s.length() == 0;
    }

    /* JADX INFO: compiled from: DataSyncImpl.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/zui/notes/sync/cloud/DataSyncImpl$Companion;", "", "()V", "SYNCING", "", "SYNC_CANCELED", "SYNC_FAILED", "SYNC_START", "SYNC_SUCCESS", "mInstance", "Lcom/zui/notes/sync/cloud/IDataSync;", "mMainHandler", "Landroid/os/Handler;", "needAutoSync", "", "instance", "context", "Landroid/content/Context;", "dbRepository", "Lcom/zui/notes/data/repository/DbRepository;", "lib_sync_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final IDataSync instance(Context context, DbRepository dbRepository) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
            if (DataSyncImpl.mInstance == null) {
                synchronized (DataSyncImpl.class) {
                    if (DataSyncImpl.mInstance == null) {
                        Companion companion = DataSyncImpl.INSTANCE;
                        DataSyncImpl.mInstance = new DataSyncImpl(context, dbRepository);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
            IDataSync iDataSync = DataSyncImpl.mInstance;
            Intrinsics.checkNotNull(iDataSync);
            return iDataSync;
        }
    }
}
