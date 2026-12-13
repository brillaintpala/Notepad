package com.zui.notes.main.common.global;

import android.content.Context;
import android.content.SharedPreferences;
import com.zui.notes.main.ui.edit.spans.ImageSpan;
import com.zui.notes.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class ConfigManager {
    public static final int CTA_INIT = 0;
    public static final int CTA_NO_PASS = 1;
    public static final int CTA_PASS = 2;
    public static final String PREF_KEY_AUTO_SYNC_NOTES = "pref_key_auto_sync_notes";
    public static final String PREF_KEY_AUTO_SYNC_ONLY_WLAN = "pref_key_auto_sync_only_wlan";
    public static final String PREF_KEY_CANCEL_NEED_RESYNC = "pref_key_cancel_need_resync";
    public static final String PREF_KEY_CTA_DIALOG_SHOW = "pref_key_cta_dialog_show";
    public static final String PREF_KEY_CTA_STATUS = "pref_key_cta_status";
    public static final String PREF_KEY_IMAGESPAN_SIZE_TYPE = "PREF_KEY_IMAGESPAN_SIZE_TYPE";
    public static final String PREF_KEY_IS_AUTO_SYNC = "pref_key_is_auto_sync";
    public static final String PREF_KEY_LAST_SERVER_FULL_SHOW_TIME = "pref_key_last_server_full_show_time";
    public static final String PREF_KEY_LAST_SYNC_TIME = "pref_key_last_sync_time";
    public static final String PREF_KEY_NEED_SHOW_SYNC_DIALOG = "pref_key_need_show_sync_dialog";
    public static final String PREF_KEY_SYNC_ERROR_CODE = "pref_key_sync_error_code";
    public static final String PREF_KEY_XLOG_SYNC_LAST_TIME = "pref_key_xlog_sync_last_time";
    private static final String PREF_NAME = "notes_pref";
    private static ConfigManager mInstance;
    private final SharedPreferences mSp;

    public ConfigManager(Context context) {
        this.mSp = context.getApplicationContext().getSharedPreferences(PREF_NAME, 0);
    }

    public static ConfigManager getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new ConfigManager(context);
        }
        return mInstance;
    }

    public int getImageSpanSizeType() {
        return this.mSp.getInt(PREF_KEY_IMAGESPAN_SIZE_TYPE, ImageSpan.ImageSpanSizeType.type2Num(ImageSpan.ImageSpanSizeType.DEFAULT));
    }

    public void setImageSpanSizeType(int i) {
        SharedPreferences.Editor editorEdit = this.mSp.edit();
        editorEdit.putInt(PREF_KEY_IMAGESPAN_SIZE_TYPE, i);
        editorEdit.apply();
    }

    public boolean getNeedShowSyncDialog() {
        return this.mSp.getBoolean("pref_key_need_show_sync_dialog", true);
    }

    public void setNeedShowSyncDialog(boolean z) {
        SharedPreferences.Editor editorEdit = this.mSp.edit();
        editorEdit.putBoolean("pref_key_need_show_sync_dialog", z);
        editorEdit.apply();
    }

    public void setAutoSyncNotes(boolean z) {
        SharedPreferences.Editor editorEdit = this.mSp.edit();
        editorEdit.putBoolean("pref_key_auto_sync_notes", z);
        editorEdit.apply();
    }

    public boolean getAutoSyncOnlyWlan() {
        return this.mSp.getBoolean("pref_key_auto_sync_only_wlan", true);
    }

    public void setAutoSyncOnlyWlan(boolean z) {
        SharedPreferences.Editor editorEdit = this.mSp.edit();
        editorEdit.putBoolean("pref_key_auto_sync_only_wlan", z);
        editorEdit.apply();
    }

    public void setLastSyncTime(String str) {
        SharedPreferences.Editor editorEdit = this.mSp.edit();
        editorEdit.putString("pref_key_last_sync_time", str);
        editorEdit.apply();
    }

    public String getLastSycnTime() {
        return this.mSp.getString("pref_key_last_sync_time", "");
    }

    public long getLastServerFullShowTime() {
        return this.mSp.getLong("pref_key_last_server_full_show_time", 0L);
    }

    public void setLastServerFullShowTime(long j) {
        SharedPreferences.Editor editorEdit = this.mSp.edit();
        editorEdit.putLong("pref_key_last_server_full_show_time", j);
        editorEdit.apply();
    }

    public int getSyncErrorCode() {
        return this.mSp.getInt("pref_key_sync_error_code", 0);
    }

    public void setSyncErrorCode(int i) {
        SharedPreferences.Editor editorEdit = this.mSp.edit();
        editorEdit.putInt("pref_key_sync_error_code", i);
        editorEdit.apply();
    }

    public boolean getIsAutoSync() {
        return this.mSp.getBoolean("pref_key_is_auto_sync", true);
    }

    public void setIsAutoSync(boolean z) {
        SharedPreferences.Editor editorEdit = this.mSp.edit();
        editorEdit.putBoolean("pref_key_is_auto_sync", z);
        editorEdit.apply();
    }

    public int getCtaDialogShow() {
        return this.mSp.getInt("pref_key_cta_status", 0);
    }

    public void setCtaDialogShow(int i) {
        SharedPreferences.Editor editorEdit = this.mSp.edit();
        editorEdit.putInt("pref_key_cta_status", i);
        editorEdit.apply();
    }

    public Boolean getOldCtaDialogShow() {
        if (this.mSp.contains("pref_key_cta_dialog_show")) {
            return Boolean.valueOf(this.mSp.getBoolean("pref_key_cta_dialog_show", false));
        }
        return null;
    }

    public void deleteOldCtaDialogShow() {
        try {
            this.mSp.edit().remove("pref_key_cta_dialog_show").apply();
        } catch (Exception unused) {
            Logger.e("fail to remove PREF_KEY_CTA_DIALOG_SHOW");
        }
    }

    public boolean getCancelNeedResync() {
        return this.mSp.getBoolean("pref_key_cancel_need_resync", false);
    }

    public void setCancelNeedResync(boolean z) {
        SharedPreferences.Editor editorEdit = this.mSp.edit();
        editorEdit.putBoolean("pref_key_cancel_need_resync", z);
        editorEdit.apply();
    }

    public long getXlogSyncLastTime() {
        return this.mSp.getLong("pref_key_xlog_sync_last_time", 0L);
    }

    public void setXlogSyncLastTime(long j) {
        SharedPreferences.Editor editorEdit = this.mSp.edit();
        editorEdit.putLong("pref_key_xlog_sync_last_time", j);
        editorEdit.apply();
    }

    public boolean getInternetAccess() {
        return this.mSp.getInt("pref_key_cta_status", 0) == 2;
    }
}
