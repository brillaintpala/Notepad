package com.zui.notes.main.widget;

import android.text.Editable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RichEditTextContentObserver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"}, d2 = {"Lcom/zui/notes/main/widget/RichContentChange;", "", "onContentChanged", "", "editText", "Lcom/zui/notes/main/widget/NotesEditText;", "titleChanged", "", "onTitleChanged", "title", "Landroid/text/Editable;", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface RichContentChange {

    /* JADX INFO: compiled from: RichEditTextContentObserver.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class DefaultImpls {
        public static void onContentChanged(RichContentChange richContentChange, NotesEditText editText, boolean z) {
            Intrinsics.checkNotNullParameter(editText, "editText");
        }

        public static void onTitleChanged(RichContentChange richContentChange, Editable title) {
            Intrinsics.checkNotNullParameter(title, "title");
        }
    }

    void onContentChanged(NotesEditText editText, boolean titleChanged);

    void onTitleChanged(Editable title);
}
