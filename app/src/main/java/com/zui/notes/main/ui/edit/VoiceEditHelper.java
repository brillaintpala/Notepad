package com.zui.notes.main.ui.edit;

import android.text.Editable;
import com.zui.notes.main.ui.edit.spans.VoiceSpan;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.utils.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceEditHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\n¨\u0006\u000b"}, d2 = {"Lcom/zui/notes/main/ui/edit/VoiceEditHelper;", "", "()V", "deleteVoiceSpan", "", "voiceSpan", "Lcom/zui/notes/main/ui/edit/spans/VoiceSpan;", "editor", "Lcom/zui/notes/main/widget/NotesEditText;", "isHasResult", "", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class VoiceEditHelper {
    public static final VoiceEditHelper INSTANCE = new VoiceEditHelper();

    private VoiceEditHelper() {
    }

    public final void deleteVoiceSpan(VoiceSpan voiceSpan, NotesEditText editor, boolean isHasResult) {
        if (voiceSpan == null || editor == null) {
            Logger.e("deleteVoiceSpan: clickedImageSpan or editor is null, delete ImageSpan failed");
            return;
        }
        voiceSpan.setEditing(false);
        String result = voiceSpan.getResult();
        if (result == null) {
            result = "";
        }
        Editable text = editor.getText();
        if (text != null) {
            Intrinsics.checkNotNullExpressionValue(text, "text");
            int spanStart = text.getSpanStart(voiceSpan);
            int spanEnd = text.getSpanEnd(voiceSpan);
            text.removeSpan(voiceSpan);
            text.setSpan(voiceSpan, spanStart, spanEnd, 33);
            if (isHasResult) {
                spanEnd = spanEnd + result.length() + 1;
            }
            text.delete(spanStart, spanEnd);
        }
        editor.setIsImageEditing(false);
    }
}
