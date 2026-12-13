package com.zui.notes.common.utils;

import android.content.Context;
import android.content.SharedPreferences;
import com.zui.notes.utils.Logger;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CommonPrefsUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 42\u00020\u0001:\u00014B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010%\u001a\u00020&J\u0006\u0010'\u001a\u00020\u0006J\u0006\u0010(\u001a\u00020\u0006J\b\u0010)\u001a\u0004\u0018\u00010*J\u0006\u0010+\u001a\u00020\u0006J\u000e\u0010,\u001a\u00020&2\u0006\u0010-\u001a\u00020\u0006J\u000e\u0010.\u001a\u00020&2\u0006\u0010/\u001a\u00020\u0006J\u0010\u00100\u001a\u00020&2\b\u00101\u001a\u0004\u0018\u00010*J\u000e\u00102\u001a\u00020&2\u0006\u00103\u001a\u00020\u0006R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\r8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u000f\"\u0004\b\u0018\u0010\u0019R$\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0019R$\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u00065"}, d2 = {"Lcom/zui/notes/common/utils/CommonPrefsUtils;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "hasShow", "", "ctaDialogShow", "getCtaDialogShow", "()I", "setCtaDialogShow", "(I)V", "internetAccess", "", "getInternetAccess", "()Z", "oldCtaDialogShow", "getOldCtaDialogShow", "()Ljava/lang/Boolean;", "preferences", "Landroid/content/SharedPreferences;", "fromCreate", "syncFromCreate", "getSyncFromCreate", "setSyncFromCreate", "(Z)V", "fromLogin", "syncFromLogin", "getSyncFromLogin", "setSyncFromLogin", "time", "", "xlogSyncLastTime", "getXlogSyncLastTime", "()J", "setXlogSyncLastTime", "(J)V", "deleteOldCtaDialogShow", "", "getLoginDialogShow", "getLoginDialogShowed", "getOaid", "", "getRecognizePackageVersion", "setLoginDialogShow", "hasNeedShow", "setLoginDialogShowed", "hasShowed", "setOaid", "imeiValues", "setRecognizePackageVersion", "code", "Companion", "lib_common_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CommonPrefsUtils {
    public static final int CTA_INIT = 0;
    public static final int CTA_NO_PASS = 1;
    public static final int CTA_PASS = 2;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int LOGIN_DIALOG_NEED_SHOW = 1;
    public static final int LOGIN_DIALOG_NO_NEED_SHOW = 0;
    public static final int Login_AREADY_SHOW = 1;
    public static final int Login_NOT_AREADY_SHOW = 0;
    public static final String PREF_KEY_CTA_DIALOG_SHOW = "pref_key_cta_dialog_show";
    public static final String PREF_KEY_CTA_STATUS = "pref_key_cta_status";
    public static final String PREF_KEY_LOGIN_DIALOG_AREADY_SHOW_STATUS = "pref_key_login_dialog_aready_show_status";
    public static final String PREF_KEY_LOGIN_DIALOG_NEED_SHOW_STATUS = "pref_key_login_dialog_need_show_status";
    public static final String PREF_KEY_SYNC_FROM_CREATE = "pref_key_sync_from_create";
    public static final String PREF_KEY_SYNC_FROM_LOGIN = "pref_key_sync_from_login";
    public static final String PREF_KEY_XLOG_SYNC_LAST_TIME = "pref_key_xlog_sync_last_time";
    private static final String PREF_NAME = "notes_pref";
    public static final String RECOGNIZE_LANGUAGE_PACKAGE_VERSION = "pref_key_recognize_language_package_version";
    public static final String SP_KEY_OAID = "sp_key_oaid";
    private static CommonPrefsUtils sInstance;
    private final SharedPreferences preferences;

    public /* synthetic */ CommonPrefsUtils(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    @JvmStatic
    public static final CommonPrefsUtils getInstance(Context context) {
        return INSTANCE.getInstance(context);
    }

    private CommonPrefsUtils(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(PREF_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.applicationConte…ME, Context.MODE_PRIVATE)");
        this.preferences = sharedPreferences;
    }

    /* JADX INFO: compiled from: CommonPrefsUtils.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0019\u001a\u00020\u001aH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\fX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\fX\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/zui/notes/common/utils/CommonPrefsUtils$Companion;", "", "()V", "CTA_INIT", "", "CTA_NO_PASS", "CTA_PASS", "LOGIN_DIALOG_NEED_SHOW", "LOGIN_DIALOG_NO_NEED_SHOW", "Login_AREADY_SHOW", "Login_NOT_AREADY_SHOW", "PREF_KEY_CTA_DIALOG_SHOW", "", "PREF_KEY_CTA_STATUS", "PREF_KEY_LOGIN_DIALOG_AREADY_SHOW_STATUS", "PREF_KEY_LOGIN_DIALOG_NEED_SHOW_STATUS", "PREF_KEY_SYNC_FROM_CREATE", "PREF_KEY_SYNC_FROM_LOGIN", "PREF_KEY_XLOG_SYNC_LAST_TIME", "PREF_NAME", "RECOGNIZE_LANGUAGE_PACKAGE_VERSION", "SP_KEY_OAID", "sInstance", "Lcom/zui/notes/common/utils/CommonPrefsUtils;", "getInstance", "context", "Landroid/content/Context;", "lib_common_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final CommonPrefsUtils getInstance(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (CommonPrefsUtils.sInstance == null) {
                CommonPrefsUtils.sInstance = new CommonPrefsUtils(context, null);
            }
            return CommonPrefsUtils.sInstance;
        }
    }

    public final long getXlogSyncLastTime() {
        return this.preferences.getLong("pref_key_xlog_sync_last_time", 0L);
    }

    public final void setXlogSyncLastTime(long j) {
        SharedPreferences.Editor editor = this.preferences.edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putLong("pref_key_xlog_sync_last_time", j);
        editor.apply();
    }

    public final int getCtaDialogShow() {
        return this.preferences.getInt("pref_key_cta_status", 0);
    }

    public final void setCtaDialogShow(int i) {
        SharedPreferences.Editor editor = this.preferences.edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putInt("pref_key_cta_status", i);
        editor.apply();
    }

    public final Boolean getOldCtaDialogShow() {
        if (this.preferences.contains("pref_key_cta_dialog_show")) {
            return Boolean.valueOf(this.preferences.getBoolean("pref_key_cta_dialog_show", false));
        }
        return null;
    }

    public final void deleteOldCtaDialogShow() {
        try {
            this.preferences.edit().remove("pref_key_cta_dialog_show").apply();
        } catch (Exception unused) {
            Logger.e("fail to remove PREF_KEY_CTA_DIALOG_SHOW");
        }
    }

    public final boolean getInternetAccess() {
        return this.preferences.getInt("pref_key_cta_status", 0) == 2;
    }

    public final void setOaid(String imeiValues) {
        SharedPreferences.Editor editor = this.preferences.edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putString(SP_KEY_OAID, imeiValues);
        editor.apply();
    }

    public final String getOaid() {
        return this.preferences.getString(SP_KEY_OAID, "");
    }

    public final void setLoginDialogShow(int hasNeedShow) {
        SharedPreferences.Editor editor = this.preferences.edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putInt(PREF_KEY_LOGIN_DIALOG_NEED_SHOW_STATUS, hasNeedShow);
        editor.apply();
    }

    public final int getLoginDialogShow() {
        return this.preferences.getInt(PREF_KEY_LOGIN_DIALOG_NEED_SHOW_STATUS, 0);
    }

    public final void setLoginDialogShowed(int hasShowed) {
        SharedPreferences.Editor editor = this.preferences.edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putInt(PREF_KEY_LOGIN_DIALOG_AREADY_SHOW_STATUS, hasShowed);
        editor.apply();
    }

    public final int getLoginDialogShowed() {
        return this.preferences.getInt(PREF_KEY_LOGIN_DIALOG_AREADY_SHOW_STATUS, 0);
    }

    public final void setRecognizePackageVersion(int code) {
        SharedPreferences.Editor editor = this.preferences.edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putInt(RECOGNIZE_LANGUAGE_PACKAGE_VERSION, code);
        editor.apply();
    }

    public final int getRecognizePackageVersion() {
        return this.preferences.getInt(RECOGNIZE_LANGUAGE_PACKAGE_VERSION, 0);
    }

    public final boolean getSyncFromLogin() {
        return this.preferences.getBoolean(PREF_KEY_SYNC_FROM_LOGIN, false);
    }

    public final void setSyncFromLogin(boolean z) {
        SharedPreferences.Editor editor = this.preferences.edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putBoolean(PREF_KEY_SYNC_FROM_LOGIN, z);
        editor.apply();
    }

    public final boolean getSyncFromCreate() {
        return this.preferences.getBoolean(PREF_KEY_SYNC_FROM_CREATE, false);
    }

    public final void setSyncFromCreate(boolean z) {
        SharedPreferences.Editor editor = this.preferences.edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putBoolean(PREF_KEY_SYNC_FROM_CREATE, z);
        editor.apply();
    }
}
