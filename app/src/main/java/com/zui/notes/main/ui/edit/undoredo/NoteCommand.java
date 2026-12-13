package com.zui.notes.main.ui.edit.undoredo;

import android.text.Spannable;
import android.text.SpannableString;
import android.widget.EditText;
import com.zui.notes.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class NoteCommand {
    public static final String EDITTEXT_CONTENT = "edittext_content";
    public static final String EDITTEXT_TITLE = "edittext_title";
    private static final String TAG = "NoteCommand";
    private int after;
    private int before;
    private EditText editor;
    private Spannable now;
    private Spannable old;
    private String type;

    public NoteCommand(EditText editText, String str, Spannable spannable, int i, int i2) {
        this.editor = editText;
        this.old = spannable;
        this.before = i;
        this.after = i2;
        this.type = str;
    }

    public void redo() {
        try {
            Spannable spannable = this.now;
            if (spannable != null) {
                this.editor.setText(spannable);
                this.editor.setSelection(this.after);
                if (this.editor.hasFocus()) {
                    return;
                }
                this.editor.requestFocus();
            }
        } catch (Exception e) {
            Logger.e("redo error!!! " + e.getMessage());
        }
    }

    public void undo() {
        try {
            this.now = new SpannableString(this.editor.getText());
            this.editor.setText(this.old);
            this.editor.setSelection(this.before);
            if (this.editor.hasFocus()) {
                return;
            }
            this.editor.requestFocus();
        } catch (Exception e) {
            Logger.e("undo error!!! " + e.getMessage());
        }
    }

    public void updateEditText(EditText editText, String str) {
        this.editor = editText;
        this.type = str;
    }

    public String getType() {
        return this.type;
    }
}
