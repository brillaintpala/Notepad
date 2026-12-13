package com.zui.notes.main.ui.edit.paragraph;

import android.text.SpannableStringBuilder;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.widget.NotesEditText;

/* JADX INFO: loaded from: classes2.dex */
public class Paragraph extends Selection {
    private static final long serialVersionUID = 2475227150049924994L;
    private final boolean mIsFirst;
    private final boolean mIsLast;

    public Paragraph(int i, int i2, boolean z, boolean z2) {
        super(i, i2);
        this.mIsFirst = z;
        this.mIsLast = z2;
    }

    public static SpannableStringBuilder matchParagraph(NotesEditText notesEditText, SpannableStringBuilder spannableStringBuilder, Selection selection, boolean z) {
        Paragraph paragraphForOffset = notesEditText.getParagraphLayout().getParagraphForOffset(selection.start());
        Paragraph paragraphForOffset2 = notesEditText.getParagraphLayout().getParagraphForOffset(selection.end());
        String str = "";
        CharSequence charSequence = (!notesEditText.paragraphIsTodoSpan(paragraphForOffset) && (!paragraphForOffset.isEmpty() ? paragraphForOffset.start() != selection.start() : !(!paragraphForOffset.isFirst() || z))) ? "" : Constants.NLINE_CHAR;
        if (notesEditText.paragraphIsTodoSpan(paragraphForOffset2) || (!paragraphForOffset2.isEmpty() ? paragraphForOffset2.isLast() || selection.end() != paragraphForOffset2.end() - 1 : paragraphForOffset2.isLast() || (z && selection.start() == -1 && selection.end() == -1))) {
            str = Constants.NLINE_CHAR;
        }
        return spannableStringBuilder.insert(0, charSequence).append((CharSequence) str);
    }

    public boolean isFirst() {
        return this.mIsFirst;
    }

    public boolean isLast() {
        return this.mIsLast;
    }

    @Override // com.zui.notes.main.ui.edit.paragraph.Selection
    public boolean isEmpty() {
        if (this.mIsLast && start() == end()) {
            return true;
        }
        return !this.mIsLast && end() - 1 == start();
    }

    public int length() {
        return end() - start();
    }

    public boolean isSelected(Selection selection) {
        if (selection == null) {
            return false;
        }
        if (selection.isEmpty()) {
            return (selection.start() >= start() && selection.end() < end()) || ((selection.start() >= start() && selection.end() <= end()) && this.mIsLast);
        }
        return Math.max(start(), selection.start()) < Math.min(end(), selection.end());
    }
}
