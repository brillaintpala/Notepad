package com.zui.notes.sync.utils;

import kotlin.Metadata;

/* JADX INFO: compiled from: Constants.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/zui/notes/sync/utils/Constants;", "", "()V", "ACTION_AUTO_SYNC_STATUS_CHAGNED", "", "ACTION_LOGIN_CHANGE", "ACTION_LOGIN_STATUS_CHANGED", "ACTION_NOTES_BROADCAST_PERMISSION", "ACTION_ON_SYNC_DATA_END", "ACTION_START_SYNC", "ACTION_SYNC_DELETE_NOTE", "ACTION_SYNC_UPDATE_LIST", "ACTION_UPDATE_LIST", "APPKEY", "EXTRA_KEY_LOGIN_STATUS", "ID_LINK_DATA_MESSAGE", "", "KEY_SYNC_DELETE_UUID", "LENOVO_RID", "SETTING_RUN_AI_NOTES", "SYNC_DATA_RESULT", "lib_sync_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Constants {
    public static final String ACTION_AUTO_SYNC_STATUS_CHAGNED = "com.zui.notes.AUTO_SYNC_STATUS_CHAGNED";
    public static final String ACTION_LOGIN_CHANGE = "com.lenovo.lsf.action.LENOVOUSER_STATUS";
    public static final String ACTION_LOGIN_STATUS_CHANGED = "com.zui.notes.LOGIN_STATUS_CHANGE";
    public static final String ACTION_NOTES_BROADCAST_PERMISSION = "com.zui.notes.broadcast_PERMISSION";
    public static final String ACTION_ON_SYNC_DATA_END = "com.zui.notes.SYNC_DATA_END";
    public static final String ACTION_START_SYNC = "com.zui.notes.SYNCING";
    public static final String ACTION_SYNC_DELETE_NOTE = "com.zui.notes.SYNC_DELETE_NOTE";
    public static final String ACTION_SYNC_UPDATE_LIST = "com.zui.notes.SYNC_UPDATE_LIST";
    public static final String ACTION_UPDATE_LIST = "com.zui.notes.UPDATE_LIST";
    public static final String APPKEY = "";
    public static final String EXTRA_KEY_LOGIN_STATUS = "status";
    public static final int ID_LINK_DATA_MESSAGE = 1;
    public static final Constants INSTANCE = new Constants();
    public static final String KEY_SYNC_DELETE_UUID = "sync_delete_uuid";
    public static final String LENOVO_RID = "com.zui.notes";
    public static final String SETTING_RUN_AI_NOTES = "settings_first_run_ai_notes";
    public static final String SYNC_DATA_RESULT = "sync_data_result";

    private Constants() {
    }
}
