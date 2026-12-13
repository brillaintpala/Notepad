package com.zui.notes.sync.account;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.AsyncTask;
import com.lenovo.lsf.lenovoid.AccountInfo;
import com.lenovo.lsf.lenovoid.LOGIN_STATUS;
import com.lenovo.lsf.lenovoid.LenovoIDApi;
import com.zui.notes.common.utils.CommonPrefsUtils;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.sync.R;
import com.zui.notes.sync.backup.CloudServiceImpl;
import com.zui.notes.sync.cloud.DataSyncImpl;
import com.zui.notes.sync.cloud.IDataSync;
import com.zui.notes.sync.utils.SyncPrefsUtils;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ModeNightUtils;
import com.zui.notes.utils.PermissionUtils;
import java.lang.ref.WeakReference;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import zui.app.MessageDialog;

/* JADX INFO: compiled from: LenovoIdAccount.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 '2\u00020\u0001:\u0003'()B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\u001c\u0010\u0017\u001a\u00020\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0018\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001cH\u0016J\u0012\u0010!\u001a\u00020\u00182\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0016J\u0012\u0010\"\u001a\u00020\u00182\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0010\u0010%\u001a\u00020\u00182\u0006\u0010#\u001a\u00020$H\u0016J\u0010\u0010&\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0016H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001e\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006*"}, d2 = {"Lcom/zui/notes/sync/account/LenovoIdAccount;", "Lcom/zui/notes/sync/account/IAccount;", "dbRepository", "Lcom/zui/notes/data/repository/DbRepository;", "(Lcom/zui/notes/data/repository/DbRepository;)V", "getDbRepository", "()Lcom/zui/notes/data/repository/DbRepository;", "iDataSync", "Lcom/zui/notes/sync/cloud/IDataSync;", "getIDataSync", "()Lcom/zui/notes/sync/cloud/IDataSync;", "setIDataSync", "(Lcom/zui/notes/sync/cloud/IDataSync;)V", "messageDialog", "Lzui/app/MessageDialog;", "getMessageDialog", "()Lzui/app/MessageDialog;", "setMessageDialog", "(Lzui/app/MessageDialog;)V", "canUseNetwork", "", "context", "Landroid/content/Context;", "getUserIdAndLpsust", "", "callBack", "Lcom/zui/notes/sync/account/IAccount$UserIdAndLpsustCallBack;", "getUserName", "", "init", "isLogin", "onLoginStatusChanged", "status", "showAccountPage", "showDarkLoginDialog", "activity", "Landroid/app/Activity;", "showLoginDialog", "showLoginPage", "Companion", "UserIdAsyncTask", "UserInfo", "lib_sync_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class LenovoIdAccount implements IAccount {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile IAccount mInstance;
    private final DbRepository dbRepository;

    @Inject
    public IDataSync iDataSync;
    private MessageDialog messageDialog;

    public LenovoIdAccount(DbRepository dbRepository) {
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        this.dbRepository = dbRepository;
    }

    public final DbRepository getDbRepository() {
        return this.dbRepository;
    }

    public final MessageDialog getMessageDialog() {
        return this.messageDialog;
    }

    public final void setMessageDialog(MessageDialog messageDialog) {
        this.messageDialog = messageDialog;
    }

    private final boolean canUseNetwork(Context context) {
        if (context == null) {
            return false;
        }
        CommonPrefsUtils companion = CommonPrefsUtils.INSTANCE.getInstance(context);
        return !(companion != null ? companion.getInternetAccess() : false);
    }

    @Override // com.zui.notes.sync.account.IAccount
    public void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Logger.i("initSdk");
        if (canUseNetwork(context)) {
            Logger.e("initSdk: can not allowed use net work");
        } else {
            LenovoIDApi.init(context, "com.zui.notes", null);
        }
    }

    @Override // com.zui.notes.sync.account.IAccount
    public boolean isLogin(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (canUseNetwork(context)) {
            Logger.e("isLogined: can not allowed use net work");
            return false;
        }
        Logger.i("isLogined :: Login status is : " + LenovoIDApi.getStatus(context));
        return LenovoIDApi.getStatus(context) == LOGIN_STATUS.ONLINE;
    }

    @Override // com.zui.notes.sync.account.IAccount
    public void showLoginPage(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Logger.i("showAccountPage method called");
        if (canUseNetwork(context)) {
            Logger.e("showLoginPage: can not allowed use net work");
        } else {
            LenovoIDApi.showAccountPage(context, "com.zui.notes", null);
        }
    }

    @Override // com.zui.notes.sync.account.IAccount
    public void showAccountPage(Context context) {
        Logger.i("showSettingPage method called");
        if (canUseNetwork(context)) {
            Logger.e("showAccountSettingPage: can not allowed use net work");
        } else {
            LenovoIDApi.showAccountPage(context, "com.zui.notes", null);
        }
    }

    @Override // com.zui.notes.sync.account.IAccount
    public void showLoginDialog(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Activity activity2 = activity;
        SyncPrefsUtils companion = SyncPrefsUtils.INSTANCE.getInstance(activity2);
        if ((companion == null || companion.getNeedShowSyncDialog()) ? false : true) {
            return;
        }
        boolean zIsLogin = isLogin(activity2);
        if (zIsLogin) {
            Logger.e("Has logined , so not show dialog");
            return;
        }
        ModeNightUtils.isModeNight();
        MessageDialog.Builder builder = new MessageDialog.Builder(activity2);
        builder.setMessageDialogType(0);
        Logger.i("showLoginDialog :: isLogin = " + zIsLogin);
        if (zIsLogin) {
            builder.setTitle(R.string.dialog_sync_prompt_title);
            builder.setMessage(R.string.dialog_sync_prompt_content);
        } else {
            builder.setTitle(R.string.dialog_login_lenovo_title);
            builder.setMessage(R.string.dialog_login_lenovo_content);
        }
        if (zIsLogin) {
            builder.setPositiveButton(R.string.ok, new DialogInterface.OnClickListener() { // from class: com.zui.notes.sync.account.LenovoIdAccount$$ExternalSyntheticLambda1
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    Logger.i("Positive btn clicked");
                }
            });
        } else {
            builder.setPositiveButton(R.string.login, new DialogInterface.OnClickListener() { // from class: com.zui.notes.sync.account.LenovoIdAccount$$ExternalSyntheticLambda0
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    LenovoIdAccount.m391showLoginDialog$lambda1(activity, this, dialogInterface, i);
                }
            });
            builder.setNegativeButton(R.string.cancel, new DialogInterface.OnClickListener() { // from class: com.zui.notes.sync.account.LenovoIdAccount$$ExternalSyntheticLambda2
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    Logger.i("Negative btn clicked");
                }
            });
        }
        MessageDialog messageDialogCreate = builder.setCancelable(false).create();
        this.messageDialog = messageDialogCreate;
        Intrinsics.checkNotNull(messageDialogCreate);
        messageDialogCreate.show();
        SyncPrefsUtils companion2 = SyncPrefsUtils.INSTANCE.getInstance(activity2);
        if (companion2 == null) {
            return;
        }
        companion2.setNeedShowSyncDialog(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: showLoginDialog$lambda-1, reason: not valid java name */
    public static final void m391showLoginDialog$lambda1(Activity activity, LenovoIdAccount this$0, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Logger.i("Positive btn clicked");
        if (PermissionUtils.requestAccountPermission(activity, 4)) {
            return;
        }
        this$0.showLoginPage(activity);
    }

    @Override // com.zui.notes.sync.account.IAccount
    public void showDarkLoginDialog(Activity activity) {
        MessageDialog messageDialog = this.messageDialog;
        if (messageDialog != null) {
            Intrinsics.checkNotNull(messageDialog);
            if (messageDialog.isShowing()) {
                MessageDialog messageDialog2 = this.messageDialog;
                Intrinsics.checkNotNull(messageDialog2);
                messageDialog2.dismiss();
                if (activity != null) {
                    SyncPrefsUtils companion = SyncPrefsUtils.INSTANCE.getInstance(activity);
                    if (companion != null) {
                        companion.setNeedShowSyncDialog(true);
                    }
                    showLoginDialog(activity);
                }
            }
        }
    }

    public final IDataSync getIDataSync() {
        IDataSync iDataSync = this.iDataSync;
        if (iDataSync != null) {
            return iDataSync;
        }
        Intrinsics.throwUninitializedPropertyAccessException("iDataSync");
        return null;
    }

    public final void setIDataSync(IDataSync iDataSync) {
        Intrinsics.checkNotNullParameter(iDataSync, "<set-?>");
        this.iDataSync = iDataSync;
    }

    @Override // com.zui.notes.sync.account.IAccount
    public void onLoginStatusChanged(Context context, String status) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(status, "status");
        Logger.i("onLoginStatusChanged");
        IDataSync iDataSyncInstance = DataSyncImpl.INSTANCE.instance(context, this.dbRepository);
        if (Intrinsics.areEqual(LenovoIDApi.LENOVOUSER_ONLINE, status)) {
            CommonPrefsUtils companion = CommonPrefsUtils.INSTANCE.getInstance(context);
            if (companion != null) {
                companion.setSyncFromLogin(true);
            }
            CloudServiceImpl.INSTANCE.instance(this.dbRepository).init(context);
            return;
        }
        if (iDataSyncInstance.isSync()) {
            iDataSyncInstance.cancelSync(false);
        }
    }

    @Override // com.zui.notes.sync.account.IAccount
    public void getUserIdAndLpsust(Context context, IAccount.UserIdAndLpsustCallBack callBack) {
        if (canUseNetwork(context)) {
            Logger.e("getUserIdAndLpsust: can not allowed use net work");
        } else {
            new UserIdAsyncTask(context, callBack).execute(new Void[0]);
        }
    }

    @Override // com.zui.notes.sync.account.IAccount
    public String getUserName(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (canUseNetwork(context)) {
            Logger.e("getUserName: can not allowed use net work");
            return "";
        }
        String userName = LenovoIDApi.getUserName(context);
        Intrinsics.checkNotNullExpressionValue(userName, "getUserName(context)");
        return userName;
    }

    /* JADX INFO: compiled from: LenovoIdAccount.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0019\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ'\u0010\f\u001a\u0004\u0018\u00010\u00032\u0016\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\u000e\"\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0002\u0010\u000fJ\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u0014R\u0018\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/zui/notes/sync/account/LenovoIdAccount$UserIdAsyncTask;", "Landroid/os/AsyncTask;", "Ljava/lang/Void;", "Lcom/zui/notes/sync/account/LenovoIdAccount$UserInfo;", "context", "Landroid/content/Context;", "callBack", "Lcom/zui/notes/sync/account/IAccount$UserIdAndLpsustCallBack;", "(Landroid/content/Context;Lcom/zui/notes/sync/account/IAccount$UserIdAndLpsustCallBack;)V", "mContext", "Ljava/lang/ref/WeakReference;", "mUserIdAndLpsustCallBack", "doInBackground", "params", "", "([Ljava/lang/Void;)Lcom/zui/notes/sync/account/LenovoIdAccount$UserInfo;", "onPostExecute", "", "result", "lib_sync_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    private static final class UserIdAsyncTask extends AsyncTask<Void, Void, UserInfo> {
        private final WeakReference<Context> mContext;
        private final IAccount.UserIdAndLpsustCallBack mUserIdAndLpsustCallBack;

        public UserIdAsyncTask(Context context, IAccount.UserIdAndLpsustCallBack userIdAndLpsustCallBack) {
            this.mContext = new WeakReference<>(context);
            this.mUserIdAndLpsustCallBack = userIdAndLpsustCallBack;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public UserInfo doInBackground(Void... params) throws Throwable {
            Intrinsics.checkNotNullParameter(params, "params");
            Logger.d("UserIdAsyncTask :: doInBackground : userId is : context");
            WeakReference<Context> weakReference = this.mContext;
            if ((weakReference != null ? weakReference.get() : null) == null) {
                return null;
            }
            String stData = LenovoIDApi.getStData(this.mContext.get(), "com.zui.notes", true);
            Logger.d("UserIdAsyncTask :: doInBackground : userId is : sync getAccountInfo" + stData);
            AccountInfo userId = LenovoIDApi.getUserId(this.mContext.get(), stData, "com.zui.notes");
            Logger.d("UserIdAsyncTask :: doInBackground : userId is : sync getAccountInfo" + userId);
            UserInfo userInfo = new UserInfo();
            if (userId != null) {
                userInfo.setUserId(userId.getUserId());
                Logger.d("UserIdAsyncTask :: doInBackground : userId is : " + userInfo.getUserId());
                userInfo.setUserId(userInfo.getUserId() == null ? "" : userInfo.getUserId());
            }
            userInfo.setLpsust(stData);
            return userInfo;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(UserInfo result) {
            String lpsust;
            if (this.mContext == null) {
                return;
            }
            String userId = "";
            if (result != null) {
                userId = result.getUserId();
                lpsust = result.getLpsust();
            } else {
                lpsust = "";
            }
            IAccount.UserIdAndLpsustCallBack userIdAndLpsustCallBack = this.mUserIdAndLpsustCallBack;
            if (userIdAndLpsustCallBack != null) {
                userIdAndLpsustCallBack.onCallBack(userId, lpsust);
            }
        }
    }

    /* JADX INFO: compiled from: LenovoIdAccount.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\b¨\u0006\f"}, d2 = {"Lcom/zui/notes/sync/account/LenovoIdAccount$UserInfo;", "", "()V", "lpsust", "", "getLpsust", "()Ljava/lang/String;", "setLpsust", "(Ljava/lang/String;)V", "userId", "getUserId", "setUserId", "lib_sync_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class UserInfo {
        private String lpsust;
        private String userId;

        public final String getUserId() {
            return this.userId;
        }

        public final void setUserId(String str) {
            this.userId = str;
        }

        public final String getLpsust() {
            return this.lpsust;
        }

        public final void setLpsust(String str) {
            this.lpsust = str;
        }
    }

    /* JADX INFO: compiled from: LenovoIdAccount.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/zui/notes/sync/account/LenovoIdAccount$Companion;", "", "()V", "mInstance", "Lcom/zui/notes/sync/account/IAccount;", "instance", "dbRepository", "Lcom/zui/notes/data/repository/DbRepository;", "lib_sync_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final IAccount instance(DbRepository dbRepository) {
            Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
            if (LenovoIdAccount.mInstance == null) {
                synchronized (LenovoIdAccount.class) {
                    if (LenovoIdAccount.mInstance == null) {
                        Companion companion = LenovoIdAccount.INSTANCE;
                        LenovoIdAccount.mInstance = new LenovoIdAccount(dbRepository);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
            IAccount iAccount = LenovoIdAccount.mInstance;
            Intrinsics.checkNotNull(iAccount);
            return iAccount;
        }
    }
}
