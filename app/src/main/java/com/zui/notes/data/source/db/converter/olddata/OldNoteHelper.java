package com.zui.notes.data.source.db.converter.olddata;

import android.content.Context;
import android.content.Intent;
import android.os.Environment;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.entity.OldNote;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.data.repository.OldDbRepository;
import com.zui.notes.data.utils.DataUtil;
import com.zui.notes.utils.Logger;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: OldNoteHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fJ\u0016\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\n¨\u0006\u0010"}, d2 = {"Lcom/zui/notes/data/source/db/converter/olddata/OldNoteHelper;", "", "()V", "checkOldNotes", "", "context", "Landroid/content/Context;", "oldDbRepository", "Lcom/zui/notes/data/repository/OldDbRepository;", "dbRepository", "Lcom/zui/notes/data/repository/DbRepository;", "getOldFilePath", "", "name", "updateDbVersion2", "updateDbVersion3", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class OldNoteHelper {
    public static final OldNoteHelper INSTANCE = new OldNoteHelper();

    private OldNoteHelper() {
    }

    public final void checkOldNotes(Context context, OldDbRepository oldDbRepository, DbRepository dbRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(oldDbRepository, "oldDbRepository");
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        Logger.d("checkOldNotes");
        List<OldNote> all = oldDbRepository.getAll();
        if (all == null) {
            return;
        }
        int size = all.size();
        for (int i = 0; i < size; i++) {
            OldNote oldNote = all.get(i);
            Note note = new Note();
            long j = oldNote.get_id();
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            note.setUuid(string);
            String strGenerateFolder = ImageNameGenerator.generateFolder();
            Intrinsics.checkNotNullExpressionValue(strGenerateFolder, "generateFolder()");
            note.setImgFolder(strGenerateFolder);
            Object createdTime = oldNote.getCreatedTime();
            if (createdTime == null) {
                createdTime = Double.valueOf(0.0d);
            }
            note.setCreatedTime(((Long) createdTime).longValue());
            Long modifiedTime = oldNote.getModifiedTime();
            note.setModifiedTime(modifiedTime != null ? modifiedTime.longValue() : 0L);
            note.setData(oldNote.getTitle() + oldNote.getBody());
            new OldNotesHandler(context, note, j, oldDbRepository, dbRepository).run();
        }
    }

    public final void updateDbVersion2(Context context, DbRepository dbRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        List<Note> all = dbRepository.getAll();
        if (all == null) {
            return;
        }
        for (Note note : all) {
            try {
                DataUtil.INSTANCE.updateInfoFields(note);
                dbRepository.update(note);
            } catch (Exception e) {
                Logger.e("updateImageFilesColumn error :: " + e.getMessage());
            }
        }
        context.sendBroadcast(new Intent("com.zui.notes.UPDATE_LIST"), "com.zui.notes.broadcast_PERMISSION");
    }

    public final void updateDbVersion3(Context context, DbRepository dbRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        List<Note> all = dbRepository.getAll();
        if (all == null) {
            return;
        }
        for (Note note : all) {
            try {
                DataUtil.INSTANCE.updateVoiceInfoFields(note);
                dbRepository.update(note);
            } catch (Exception e) {
                Logger.e("updateImageFilesColumn error :: " + e.getMessage());
            }
        }
        context.sendBroadcast(new Intent("com.zui.notes.UPDATE_LIST"), "com.zui.notes.broadcast_PERMISSION");
    }

    public final String getOldFilePath(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        Object[] array = StringsKt.split$default((CharSequence) name, new String[]{"/"}, false, 0, 6, (Object) null).toArray(new String[0]);
        Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        if (((String[]) array).length > 2) {
            return context.getFilesDir().toString() + '/' + name;
        }
        return Environment.getExternalStorageDirectory().toString() + "/Notes/" + name;
    }
}
