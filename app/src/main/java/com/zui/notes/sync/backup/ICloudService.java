package com.zui.notes.sync.backup;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public interface ICloudService {
    void destroy(Context context);

    int getSyncStatus(Context context);

    void init(Context context);

    boolean isAutoSyncOn();
}
