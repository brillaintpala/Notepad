package com.zui.notes.sync.utils;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SyncPrefsUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u0000 /2\u00020\u0001:\u0001/B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010-\u001a\u00020.2\u0006\u0010\u0010\u001a\u00020\u0006R$\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR$\u0010\r\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR$\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\t\"\u0004\b\u0012\u0010\u000bR$\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00148F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R(\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0013\u001a\u0004\u0018\u00010\u001a8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010!\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00068F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010\t\"\u0004\b#\u0010\u000bR\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020'8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u00060"}, d2 = {"Lcom/zui/notes/sync/utils/SyncPrefsUtils;", "", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "onlyWlan", "", "autoSyncOnlyWlan", "getAutoSyncOnlyWlan", "()Z", "setAutoSyncOnlyWlan", "(Z)V", "needResync", "cancelNeedResync", "getCancelNeedResync", "setCancelNeedResync", "isAuto", "isAutoSync", "setAutoSync", "time", "", "lastServerFullShowTime", "getLastServerFullShowTime", "()J", "setLastServerFullShowTime", "(J)V", "", "lastSyncTime", "getLastSyncTime", "()Ljava/lang/String;", "setLastSyncTime", "(Ljava/lang/String;)V", "needShow", "needShowSyncDialog", "getNeedShowSyncDialog", "setNeedShowSyncDialog", "preferences", "Landroid/content/SharedPreferences;", "errCode", "", "syncErrorCode", "getSyncErrorCode", "()I", "setSyncErrorCode", "(I)V", "setAutoSyncNotes", "", "Companion", "lib_sync_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SyncPrefsUtils {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String PREF_KEY_AUTO_SYNC_NOTES = "pref_key_auto_sync_notes";
    public static final String PREF_KEY_AUTO_SYNC_ONLY_WLAN = "pref_key_auto_sync_only_wlan";
    public static final String PREF_KEY_CANCEL_NEED_RESYNC = "pref_key_cancel_need_resync";
    public static final String PREF_KEY_IS_AUTO_SYNC = "pref_key_is_auto_sync";
    public static final String PREF_KEY_LAST_SERVER_FULL_SHOW_TIME = "pref_key_last_server_full_show_time";
    public static final String PREF_KEY_LAST_SYNC_TIME = "pref_key_last_sync_time";
    public static final String PREF_KEY_NEED_SHOW_SYNC_DIALOG = "pref_key_need_show_sync_dialog";
    public static final String PREF_KEY_SYNC_ERROR_CODE = "pref_key_sync_error_code";
    private static final String PREF_NAME = "notes_pref";
    private static SyncPrefsUtils sInstance;
    private final SharedPreferences preferences;

    public /* synthetic */ SyncPrefsUtils(Context context, DefaultConstructorMarker defaultConstructorMarker) {
        this(context);
    }

    @JvmStatic
    public static final SyncPrefsUtils getInstance(Context context) {
        return INSTANCE.getInstance(context);
    }

    private SyncPrefsUtils(Context context) {
        SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences(PREF_NAME, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.applicationConte…ME, Context.MODE_PRIVATE)");
        this.preferences = sharedPreferences;
    }

    /* JADX INFO: compiled from: SyncPrefsUtils.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/zui/notes/sync/utils/SyncPrefsUtils$Companion;", "", "()V", "PREF_KEY_AUTO_SYNC_NOTES", "", "PREF_KEY_AUTO_SYNC_ONLY_WLAN", "PREF_KEY_CANCEL_NEED_RESYNC", "PREF_KEY_IS_AUTO_SYNC", "PREF_KEY_LAST_SERVER_FULL_SHOW_TIME", "PREF_KEY_LAST_SYNC_TIME", "PREF_KEY_NEED_SHOW_SYNC_DIALOG", "PREF_KEY_SYNC_ERROR_CODE", "PREF_NAME", "sInstance", "Lcom/zui/notes/sync/utils/SyncPrefsUtils;", "getInstance", "context", "Landroid/content/Context;", "lib_sync_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @JvmStatic
        public final SyncPrefsUtils getInstance(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (SyncPrefsUtils.sInstance == null) {
                SyncPrefsUtils.sInstance = new SyncPrefsUtils(context, null);
            }
            return SyncPrefsUtils.sInstance;
        }
    }

    public final boolean getNeedShowSyncDialog() {
        return this.preferences.getBoolean("pref_key_need_show_sync_dialog", true);
    }

    public final void setNeedShowSyncDialog(boolean z) {
        SharedPreferences.Editor editor = this.preferences.edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putBoolean("pref_key_need_show_sync_dialog", z);
        editor.apply();
    }

    public final void setAutoSyncNotes(boolean isAuto) {
        SharedPreferences.Editor editor = this.preferences.edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putBoolean("pref_key_auto_sync_notes", isAuto);
        editor.apply();
    }

    public final boolean getAutoSyncOnlyWlan() {
        return this.preferences.getBoolean("pref_key_auto_sync_only_wlan", true);
    }

    public final void setAutoSyncOnlyWlan(boolean z) {
        SharedPreferences.Editor editor = this.preferences.edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putBoolean("pref_key_auto_sync_only_wlan", z);
        editor.apply();
    }

    public final String getLastSyncTime() {
        return this.preferences.getString("pref_key_last_sync_time", "");
    }

    public final void setLastSyncTime(String str) {
        SharedPreferences.Editor editor = this.preferences.edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putString("pref_key_last_sync_time", str);
        editor.apply();
    }

    public final long getLastServerFullShowTime() {
        return this.preferences.getLong("pref_key_last_server_full_show_time", 0L);
    }

    public final void setLastServerFullShowTime(long j) {
        SharedPreferences.Editor editor = this.preferences.edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putLong("pref_key_last_server_full_show_time", j);
        editor.apply();
    }

    public final int getSyncErrorCode() {
        return this.preferences.getInt("pref_key_sync_error_code", 0);
    }

    public final void setSyncErrorCode(int i) {
        SharedPreferences.Editor editor = this.preferences.edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putInt("pref_key_sync_error_code", i);
        editor.apply();
    }

    public final boolean isAutoSync() {
        return this.preferences.getBoolean("pref_key_is_auto_sync", true);
    }

    public final void setAutoSync(boolean z) {
        SharedPreferences.Editor editor = this.preferences.edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putBoolean("pref_key_is_auto_sync", z);
        editor.apply();
    }

    public final boolean getCancelNeedResync() {
        return this.preferences.getBoolean("pref_key_cancel_need_resync", false);
    }

    public final void setCancelNeedResync(boolean z) {
        SharedPreferences.Editor editor = this.preferences.edit();
        Intrinsics.checkNotNullExpressionValue(editor, "editor");
        editor.putBoolean("pref_key_cancel_need_resync", z);
        editor.apply();
    }
}
