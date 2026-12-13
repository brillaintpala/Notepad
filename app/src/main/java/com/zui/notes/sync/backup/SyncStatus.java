package com.zui.notes.sync.backup;

/* JADX INFO: loaded from: classes3.dex */
public enum SyncStatus {
    SYNC_SWITCH_OFF(0, "自动同步开关关闭"),
    SYNC_SWITCH_ON(1, "账号登录且自动同步开关打开"),
    SYNC_SWITCH_UNKNOWN(-1, "账号id未登录且开关状态未知");

    private int code;
    private String message;

    SyncStatus(int i, String str) {
        this.code = i;
        this.message = str;
    }

    public int getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }
}
