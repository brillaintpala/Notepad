package com.zui.notes.main.utils;

import android.content.Context;
import android.content.Intent;
import android.text.Editable;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.converter.ConvertSpan2Json;
import com.zui.notes.main.ui.edit.spans.TodoSpan;
import com.zui.notes.main.widget.NoteTitleText;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.sync.cloud.IDataSync;
import com.zui.notes.utils.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SaveDataUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a@\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, d2 = {"saveEditTextData", "", "mEditor", "Lcom/zui/notes/main/widget/NotesEditText;", "mTitleEditor", "Lcom/zui/notes/main/widget/NoteTitleText;", "moldNoteInfo", "Lcom/zui/notes/data/entity/Note;", "isLoadingData", "isAvailableMode", "dataSync", "Lcom/zui/notes/sync/cloud/IDataSync;", "dbRepository", "Lcom/zui/notes/data/repository/DbRepository;", "m_main_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class SaveDataUtilKt {
    /* JADX WARN: Code duplicated, block: B:130:0x0122 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x011f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x011b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0128 A[EDGE_INSN: B:135:0x0128->B:61:0x0128 BREAK  A[LOOP:2: B:46:0x0105->B:136:0x0105], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:47:0x0107 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0109  */
    /* JADX WARN: Code duplicated, block: B:49:0x010b  */
    /* JADX WARN: Code duplicated, block: B:52:0x0116  */
    /* JADX WARN: Code duplicated, block: B:53:0x0118  */
    /* JADX WARN: Code duplicated, block: B:60:0x0125  */
    /* JADX WARN: Code duplicated, block: B:63:0x0139  */
    /* JADX WARN: Code duplicated, block: B:64:0x013b  */
    /* JADX WARN: Code duplicated, block: B:66:0x013e  */
    public static final boolean saveEditTextData(NotesEditText mEditor, NoteTitleText mTitleEditor, Note note, boolean z, boolean z2, IDataSync dataSync, DbRepository dbRepository) {
        String string;
        int length;
        int i;
        boolean z3;
        boolean z4;
        int i2;
        boolean z5;
        Intrinsics.checkNotNullParameter(mEditor, "mEditor");
        Intrinsics.checkNotNullParameter(mTitleEditor, "mTitleEditor");
        Intrinsics.checkNotNullParameter(dataSync, "dataSync");
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        Context context = mEditor.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "mEditor.context");
        Note note2 = note == null ? new Note(true) : note;
        if (Utils.replaceBlank(mEditor.getText().toString()).length() >= 20000) {
            Utils.showToast(context, context.getResources().getString(R.string.note_too_long));
            return false;
        }
        if (!mEditor.isDataChanged()) {
            return true;
        }
        Object[] spans = mEditor.getText().getSpans(0, mEditor.getText().length(), TodoSpan.class);
        Intrinsics.checkNotNullExpressionValue(spans, "mEditor.text.getSpans(\n …odoSpan::class.java\n    )");
        TodoSpan[] todoSpanArr = (TodoSpan[]) spans;
        Logger.v("saveData todoSpans size =" + todoSpanArr.length);
        Editable text = mEditor.getText();
        Intrinsics.checkNotNullExpressionValue(text, "mEditor.text");
        if (!(text.length() == 0)) {
            String string2 = mEditor.getText().toString();
            int length2 = string2.length() - 1;
            int i3 = 0;
            boolean z6 = false;
            while (i3 <= length2) {
                boolean z7 = Intrinsics.compare((int) string2.charAt(!z6 ? i3 : length2), 32) <= 0;
                if (z6) {
                    if (!z7) {
                        break;
                    }
                    length2--;
                } else if (z7) {
                    i3++;
                } else {
                    z6 = true;
                }
            }
            if (string2.subSequence(i3, length2 + 1).toString().length() == 0) {
                if (todoSpanArr.length == 0) {
                    string = mTitleEditor.getText().toString();
                    length = string.length() - 1;
                    i = 0;
                    z3 = false;
                    while (i <= length) {
                        if (z3) {
                            i2 = length;
                        } else {
                            i2 = i;
                        }
                        if (Intrinsics.compare((int) string.charAt(i2), 32) <= 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z3) {
                            if (!z5) {
                                break;
                            }
                            length--;
                        } else if (z5) {
                            i++;
                        } else {
                            z3 = true;
                        }
                    }
                    if (string.subSequence(i, length + 1).toString().length() > 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        mEditor.setText(mTitleEditor.getText());
                    }
                }
            }
        } else {
            string = mTitleEditor.getText().toString();
            length = string.length() - 1;
            i = 0;
            z3 = false;
            while (i <= length) {
                if (z3) {
                    i2 = i;
                } else {
                    i2 = length;
                }
                if (Intrinsics.compare((int) string.charAt(i2), 32) <= 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z3) {
                    if (z5) {
                        z3 = true;
                    } else {
                        i++;
                    }
                } else {
                    if (!z5) {
                        break;
                        break;
                    }
                    length--;
                }
            }
            if (string.subSequence(i, length + 1).toString().length() > 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z4) {
                mEditor.setText(mTitleEditor.getText());
            }
        }
        ConvertSpan2Json convertSpan2Json = new ConvertSpan2Json(mEditor, mTitleEditor);
        convertSpan2Json.convert(false);
        if (!convertSpan2Json.containsImage() && !convertSpan2Json.containsTodoSpan()) {
            String string3 = mEditor.getText().toString();
            int length3 = string3.length() - 1;
            int i4 = 0;
            boolean z8 = false;
            while (i4 <= length3) {
                boolean z9 = Intrinsics.compare((int) string3.charAt(!z8 ? i4 : length3), 32) <= 0;
                if (z8) {
                    if (!z9) {
                        break;
                    }
                    length3--;
                } else if (z9) {
                    i4++;
                } else {
                    z8 = true;
                }
            }
            if (string3.subSequence(i4, length3 + 1).toString().length() == 0) {
                Long id = note2.getId();
                if ((id == null || id.longValue() != -1) && z2 && !z) {
                    dbRepository.deleteById(String.valueOf(note2.getId()));
                    note2.setId(-1L);
                    dataSync.autoSync();
                }
                return true;
            }
        }
        dataSync.doNotesUpdateModifyTimeError(note2);
        convertSpan2Json.updateNoteInfo(note2);
        Long id2 = note2.getId();
        if (id2 != null && id2.longValue() == -1) {
            note2.setId(Long.valueOf(dbRepository.insert(note2)));
        } else {
            dbRepository.update(note2);
        }
        context.sendBroadcast(new Intent(Constants.ACTION_SCROLL_LIST_TO_HEAD), "com.zui.notes.broadcast_PERMISSION");
        context.sendBroadcast(new Intent("com.zui.notes.UPDATE_LIST"), "com.zui.notes.broadcast_PERMISSION");
        mEditor.setDataChanged(false);
        dataSync.autoSync();
        return true;
    }
}
