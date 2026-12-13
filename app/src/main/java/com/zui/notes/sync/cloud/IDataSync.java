package com.zui.notes.sync.cloud;

import android.content.Context;
import com.zui.notes.data.entity.Note;

/* JADX INFO: loaded from: classes3.dex */
public interface IDataSync {
    void autoSync();

    void cancelSync(boolean z);

    void currentShowNote(Note note);

    void doNotesUpdateModifyTimeError(Note note);

    void init();

    boolean isSync();

    void onSyncResult(int i, int i2);

    void showServerFullDialog(Context context, boolean z);

    void syncData();
}
