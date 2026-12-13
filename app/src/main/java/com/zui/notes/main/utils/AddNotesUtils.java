package com.zui.notes.main.utils;

import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import android.widget.EditText;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.converter.ConvertSpan2Json;
import com.zui.notes.main.converter.olddata.ThreadExecutor;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.sync.cloud.IDataSync;
import com.zui.notes.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class AddNotesUtils {
    public static void createNotes(Activity activity, ClipData.Item item, IDataSync iDataSync, DbRepository dbRepository) {
        String string;
        Logger.d("CreateNotes");
        Note note = new Note(true);
        NotesEditText notesEditText = new NotesEditText(activity);
        EditText editText = new EditText(activity);
        CharSequence text = item.getText();
        if (text != null) {
            NotesEditText notesEditText2 = (NotesEditText) notesEditText.getEditableText();
            Editable editableText = editText.getEditableText();
            if (notesEditText2 != null && editableText != null) {
                notesEditText2.append(text);
                Logger.d("indexof: " + text.toString().indexOf(Constants.NLINE_CHAR));
                if (text.toString().contains(Constants.NLINE_CHAR)) {
                    string = text.toString().substring(0, text.toString().indexOf(Constants.NLINE_CHAR));
                } else {
                    string = text.toString();
                }
                if (string.length() > 200) {
                    editableText.append((CharSequence) string.substring(0, 200));
                } else {
                    editableText.append((CharSequence) string);
                }
            }
        }
        ConvertSpan2Json convertSpan2Json = new ConvertSpan2Json(notesEditText, editText);
        convertSpan2Json.convert(false);
        convertSpan2Json.updateNoteInfo(note);
        updateNoteData(activity, note, iDataSync, dbRepository);
    }

    private static void updateNoteData(final Context context, final Note note, IDataSync iDataSync, final DbRepository dbRepository) {
        Logger.d("updateNoteData");
        iDataSync.doNotesUpdateModifyTimeError(note);
        iDataSync.autoSync();
        ThreadExecutor.execute(new Runnable() { // from class: com.zui.notes.main.utils.AddNotesUtils$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AddNotesUtils.lambda$updateNoteData$1(dbRepository, note, context);
            }
        });
    }

    static /* synthetic */ void lambda$updateNoteData$1(DbRepository dbRepository, Note note, final Context context) {
        Logger.d("updateNoteData >>> insert result: " + dbRepository.insert(note));
        ThreadExecutor.runOnUiThread(new Runnable() { // from class: com.zui.notes.main.utils.AddNotesUtils$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                context.sendBroadcast(new Intent("com.zui.notes.UPDATE_LIST"), "com.zui.notes.broadcast_PERMISSION");
            }
        });
    }
}
