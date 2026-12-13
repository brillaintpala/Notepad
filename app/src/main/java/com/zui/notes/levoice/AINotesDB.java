package com.zui.notes.levoice;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.widget.Toast;
import com.zui.notes.data.entity.Note;
import com.zui.notes.utils.Logger;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: AINotesDB.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0004H\u0007J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0007J*\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u001b0\u001fj\b\u0012\u0004\u0012\u00020\u001b` 2\u0006\u0010\u0017\u001a\u00020\u00182\b\u0010!\u001a\u0004\u0018\u00010\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\r¨\u0006\""}, d2 = {"Lcom/zui/notes/levoice/AINotesDB;", "", "()V", "CONTENT_URI", "", "DB_AUDIO_SCENE", "DB_CREATE_TIME", "DB_FILENAME", "DB_FILE_LENGTH", "DB_ID_COLUMN", "getDB_ID_COLUMN", "()Ljava/lang/String;", "setDB_ID_COLUMN", "(Ljava/lang/String;)V", "DB_IMAGE_URL", "DB_STATES", "DB_SUMMARY", "DB_VOICE_PICTURE", "UUID", "getUUID", "setUUID", "deleteAINotes", "", "context", "Landroid/content/Context;", Note.Columns.UUID, "fillAINoteInfo", "Lcom/zui/notes/data/entity/Note;", "cursor", "Landroid/database/Cursor;", "getAllAINotes", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "keyWords", "lib_levoice_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AINotesDB {
    public static final String CONTENT_URI = "content://com.lenovo.levoice_notes.database.provider/result";
    public static final AINotesDB INSTANCE = new AINotesDB();
    private static String UUID = Note.Columns.UUID;
    private static String DB_ID_COLUMN = "_id";
    private static String DB_FILENAME = "filename";
    private static String DB_CREATE_TIME = "createTime";
    private static String DB_FILE_LENGTH = "fileLength";
    private static String DB_AUDIO_SCENE = "scene";
    private static String DB_STATES = "states";
    private static String DB_SUMMARY = Note.Columns.SUMMARY;
    private static String DB_IMAGE_URL = "url";
    private static String DB_VOICE_PICTURE = "picture";

    private AINotesDB() {
    }

    public final String getUUID() {
        return UUID;
    }

    public final void setUUID(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        UUID = str;
    }

    public final String getDB_ID_COLUMN() {
        return DB_ID_COLUMN;
    }

    public final void setDB_ID_COLUMN(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        DB_ID_COLUMN = str;
    }

    @JvmStatic
    public static final ArrayList<Note> getAllAINotes(Context context, String keyWords) {
        String[] strArr;
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList<Note> arrayList = new ArrayList<>();
        if (keyWords == null) {
            strArr = null;
        } else {
            strArr = new String[]{keyWords};
        }
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse(CONTENT_URI), null, null, strArr, null);
        if (cursorQuery != null) {
            while (cursorQuery.moveToNext()) {
                arrayList.add(fillAINoteInfo(cursorQuery));
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final boolean deleteAINotes(Context context, String uuid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        try {
            Logger.d("delete: " + uuid);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format("%s = '" + uuid + '\'', Arrays.copyOf(new Object[]{UUID}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            int iDelete = context.getContentResolver().delete(Uri.parse(CONTENT_URI), str, null);
            Logger.d("delete result: " + iDelete);
            if (iDelete == 0) {
                Logger.d("delete success");
                return true;
            }
            Logger.d("fail to delete");
            return false;
        } catch (Exception e) {
            Toast.makeText(context, e.getMessage(), 0).show();
            Logger.e("AINotesDB: deleteAINotes exception:" + e.getMessage());
            return false;
        }
    }

    @JvmStatic
    public static final Note fillAINoteInfo(Cursor cursor) {
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Note note = new Note();
        try {
            note.setId(-1L);
            if (cursor.getColumnIndex(UUID) >= 0) {
                String string = cursor.getString(cursor.getColumnIndex(UUID));
                Intrinsics.checkNotNullExpressionValue(string, "cursor.getString(id)");
                note.setAiNotesId(string);
            }
            if (cursor.getColumnIndex(DB_FILENAME) >= 0) {
                String string2 = cursor.getString(cursor.getColumnIndex(DB_FILENAME));
                Intrinsics.checkNotNullExpressionValue(string2, "cursor.getString(fileName)");
                note.setTitle(string2);
            }
            if (cursor.getColumnIndex(DB_CREATE_TIME) >= 0) {
                int columnIndex = cursor.getColumnIndex(DB_CREATE_TIME);
                Logger.d("createTime: " + cursor.getInt(columnIndex));
                note.setCreatedTime(cursor.getLong(columnIndex));
                note.setModifiedTime(cursor.getLong(columnIndex));
            }
            if (cursor.getColumnIndex(DB_FILE_LENGTH) >= 0) {
                note.setAiNotesTime(cursor.getInt(cursor.getColumnIndex(DB_FILE_LENGTH)));
            }
            if (cursor.getColumnIndex(DB_AUDIO_SCENE) >= 0) {
                int columnIndex2 = cursor.getColumnIndex(DB_AUDIO_SCENE);
                Logger.d("type: " + cursor.getInt(columnIndex2));
                note.setAiNotesType(cursor.getInt(columnIndex2));
            }
            if (cursor.getColumnIndex(DB_STATES) >= 0) {
                int columnIndex3 = cursor.getColumnIndex(DB_STATES);
                Logger.d("status: " + cursor.getInt(columnIndex3));
                note.setAiNoteStatus(cursor.getInt(columnIndex3));
            }
            if (cursor.getColumnIndex(DB_SUMMARY) >= 0) {
                int columnIndex4 = cursor.getColumnIndex(DB_SUMMARY);
                Logger.d("summary: " + cursor.getString(columnIndex4));
                String string3 = cursor.getString(columnIndex4);
                Intrinsics.checkNotNullExpressionValue(string3, "cursor.getString(summary)");
                note.setData(string3);
            }
            if (cursor.getColumnIndex(DB_IMAGE_URL) >= 0) {
                String string4 = cursor.getString(cursor.getColumnIndex(DB_IMAGE_URL));
                Intrinsics.checkNotNullExpressionValue(string4, "cursor.getString(imageUrl)");
                note.setAiNotesImage(string4);
            }
            if (cursor.getColumnIndex(DB_VOICE_PICTURE) >= 0) {
                String string5 = cursor.getString(cursor.getColumnIndex(DB_VOICE_PICTURE));
                Intrinsics.checkNotNullExpressionValue(string5, "cursor.getString(voicePicture)");
                note.setAiNotesVoicePicture(string5);
            }
        } catch (Exception e) {
            Logger.e(e.getMessage());
        }
        return note;
    }
}
