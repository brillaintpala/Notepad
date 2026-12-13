package com.zui.notes.sync.utils;

import com.zui.notes.data.entity.Note;
import com.zui.notes.data.utils.DataUtil;
import com.zui.sync.msg.JsonHelper;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: SyncUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b¨\u0006\t"}, d2 = {"Lcom/zui/notes/sync/utils/SyncUtil;", "", "()V", "getNoteInfoByJson", "Lcom/zui/notes/data/entity/Note;", "jsonObject", "Lorg/json/JSONObject;", Note.Columns.UUID, "", "lib_sync_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SyncUtil {
    public static final SyncUtil INSTANCE = new SyncUtil();

    private SyncUtil() {
    }

    public final Note getNoteInfoByJson(JSONObject jsonObject, String uuid) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Note note = new Note();
        note.setCreatedTime(JsonHelper.getLong(jsonObject, Note.Columns.CREATED_TIME));
        note.setModifiedTime(JsonHelper.getLong(jsonObject, Note.Columns.MODIFIED_TIME));
        String string = JsonHelper.getString(jsonObject, "title");
        Intrinsics.checkNotNullExpressionValue(string, "getString(jsonObject, Note.Columns.TITLE)");
        note.setTitle(string);
        String string2 = JsonHelper.getString(jsonObject, Note.Columns.SUMMARY);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(jsonObject, Note.Columns.SUMMARY)");
        note.setSummary(string2);
        String string3 = JsonHelper.getString(jsonObject, Note.Columns.PLAIN);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(jsonObject, Note.Columns.PLAIN)");
        note.setPlain(string3);
        String string4 = JsonHelper.getString(jsonObject, "data");
        Intrinsics.checkNotNullExpressionValue(string4, "getString(jsonObject, Note.Columns.DATA)");
        note.setData(string4);
        String string5 = JsonHelper.getString(jsonObject, Note.Columns.FIRST_IMG);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(jsonObject, Note.Columns.FIRST_IMG)");
        note.setFirstImg(string5);
        String string6 = JsonHelper.getString(jsonObject, "img_folder");
        Intrinsics.checkNotNullExpressionValue(string6, "getString(jsonObject, Note.Columns.IMG_FOLDER)");
        note.setImgFolder(string6);
        String string7 = JsonHelper.getString(jsonObject, Note.Columns.INK_FOLDER);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(jsonObject, Note.Columns.INK_FOLDER)");
        note.setInkFolder(string7);
        String string8 = JsonHelper.getString(jsonObject, Note.Columns.VOICE_FOLDER);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(jsonObject, Note.Columns.VOICE_FOLDER)");
        note.setVoiceFolder(string8);
        String str = uuid;
        if (str == null || str.length() == 0) {
            String string9 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string9, "randomUUID().toString()");
            note.setUuid(string9);
        } else {
            note.setUuid(uuid);
        }
        if (jsonObject.has(Note.Columns.IMG_FILES)) {
            String string10 = JsonHelper.getString(jsonObject, Note.Columns.IMG_FILES);
            Intrinsics.checkNotNullExpressionValue(string10, "getString(jsonObject, Note.Columns.IMG_FILES)");
            note.setImgFiles(string10);
        } else {
            DataUtil.INSTANCE.updateInfoFields(note);
        }
        if (jsonObject.has(Note.Columns.VOICE_FILES)) {
            String string11 = JsonHelper.getString(jsonObject, Note.Columns.VOICE_FILES);
            Intrinsics.checkNotNullExpressionValue(string11, "getString(jsonObject, Note.Columns.VOICE_FILES)");
            note.setVoiceFiles(string11);
        } else {
            DataUtil.INSTANCE.updateVoiceInfoFields(note);
        }
        if (jsonObject.has(Note.Columns.INK_FILES)) {
            String string12 = JsonHelper.getString(jsonObject, Note.Columns.INK_FILES);
            Intrinsics.checkNotNullExpressionValue(string12, "getString(jsonObject, Note.Columns.INK_FILES)");
            note.setInkFiles(string12);
        } else {
            DataUtil.INSTANCE.updateVoiceInfoFields(note);
        }
        if (jsonObject.has(Note.Columns.NOTE_TYPE)) {
            note.setNoteType(JsonHelper.getInt(jsonObject, Note.Columns.NOTE_TYPE));
        }
        if (jsonObject.has(Note.Columns.GRAFFITI_MODE)) {
            note.setGraffitiMode(JsonHelper.getInt(jsonObject, Note.Columns.GRAFFITI_MODE));
        }
        if (jsonObject.has(Note.Columns.NOTE_PARM_INT_1)) {
            note.setNoteParmInt1(JsonHelper.getInt(jsonObject, Note.Columns.NOTE_PARM_INT_1));
        }
        if (jsonObject.has(Note.Columns.NOTE_PARM_INT_2)) {
            note.setNoteParmInt2(JsonHelper.getInt(jsonObject, Note.Columns.NOTE_PARM_INT_2));
        }
        if (jsonObject.has(Note.Columns.NOTE_PARM_INT_3)) {
            note.setNoteParmInt3(JsonHelper.getInt(jsonObject, Note.Columns.NOTE_PARM_INT_3));
        }
        if (jsonObject.has(Note.Columns.NOTE_PARM_INT_4)) {
            note.setNoteParmInt4(JsonHelper.getInt(jsonObject, Note.Columns.NOTE_PARM_INT_4));
        }
        if (jsonObject.has(Note.Columns.NOTE_PARM_INT_5)) {
            note.setNoteParmInt5(JsonHelper.getInt(jsonObject, Note.Columns.NOTE_PARM_INT_5));
        }
        if (jsonObject.has(Note.Columns.NOTE_PARM_STRING_1)) {
            String string13 = JsonHelper.getString(jsonObject, Note.Columns.NOTE_PARM_STRING_1);
            Intrinsics.checkNotNullExpressionValue(string13, "getString(jsonObject, No…lumns.NOTE_PARM_STRING_1)");
            note.setNoteParmString1(string13);
        }
        if (jsonObject.has(Note.Columns.NOTE_PARM_STRING_2)) {
            String string14 = JsonHelper.getString(jsonObject, Note.Columns.NOTE_PARM_STRING_2);
            Intrinsics.checkNotNullExpressionValue(string14, "getString(jsonObject, No…lumns.NOTE_PARM_STRING_2)");
            note.setNoteParmString2(string14);
        }
        if (jsonObject.has(Note.Columns.NOTE_PARM_STRING_3)) {
            String string15 = JsonHelper.getString(jsonObject, Note.Columns.NOTE_PARM_STRING_3);
            Intrinsics.checkNotNullExpressionValue(string15, "getString(jsonObject, No…lumns.NOTE_PARM_STRING_3)");
            note.setNoteParmString3(string15);
        }
        if (jsonObject.has(Note.Columns.NOTE_PARM_STRING_4)) {
            String string16 = JsonHelper.getString(jsonObject, Note.Columns.NOTE_PARM_STRING_4);
            Intrinsics.checkNotNullExpressionValue(string16, "getString(jsonObject, No…lumns.NOTE_PARM_STRING_4)");
            note.setNoteParmString4(string16);
        }
        if (jsonObject.has(Note.Columns.NOTE_PARM_STRING_5)) {
            String string17 = JsonHelper.getString(jsonObject, Note.Columns.NOTE_PARM_STRING_5);
            Intrinsics.checkNotNullExpressionValue(string17, "getString(jsonObject, No…lumns.NOTE_PARM_STRING_5)");
            note.setNoteParmString5(string17);
        }
        return note;
    }
}
