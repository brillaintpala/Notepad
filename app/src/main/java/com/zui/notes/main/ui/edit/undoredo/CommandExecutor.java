package com.zui.notes.main.ui.edit.undoredo;

import android.util.Log;
import android.widget.EditText;

/* JADX INFO: loaded from: classes2.dex */
public class CommandExecutor {
    private static final String TAG = "CommandExecutor";
    public static final int UNDO_BUFFER_SIZE = 10;
    private CommandStack commandStack = new CommandStack(10);
    private TextChangedInfo info;
    public boolean isUndoOrRedo;

    public void setTextChangedInfo(TextChangedInfo textChangedInfo) {
        this.info = textChangedInfo;
    }

    public void reset() {
        this.isUndoOrRedo = false;
        this.info = null;
        this.commandStack.clear();
    }

    public void updateEditText(EditText editText, String str) {
        for (NoteCommand noteCommand : this.commandStack.getCommandsUndoStack()) {
            if (noteCommand.getType().equals(str)) {
                noteCommand.updateEditText(editText, str);
            }
        }
        for (NoteCommand noteCommand2 : this.commandStack.getCommandsRedoStack()) {
            if (noteCommand2.getType().equals(str)) {
                noteCommand2.updateEditText(editText, str);
            }
        }
    }

    public void executeCommand(NoteCommand noteCommand) {
        this.commandStack.push(noteCommand);
        notifyTextChanged();
    }

    private void notifyTextChanged() {
        TextChangedInfo textChangedInfo = this.info;
        if (textChangedInfo != null) {
            textChangedInfo.textChanged();
        }
    }

    public void undoLastCommand() {
        this.isUndoOrRedo = true;
        NoteCommand lastCommand = this.commandStack.getLastCommand();
        if (lastCommand != null) {
            lastCommand.undo();
        }
        notifyTextChanged();
        this.isUndoOrRedo = false;
    }

    public void redoLastUndoedCommand() {
        this.isUndoOrRedo = true;
        NoteCommand noteCommandRecoverLastGettedCommand = this.commandStack.recoverLastGettedCommand();
        Log.d(TAG, "redo cmd " + noteCommandRecoverLastGettedCommand);
        if (noteCommandRecoverLastGettedCommand != null) {
            noteCommandRecoverLastGettedCommand.redo();
        }
        notifyTextChanged();
        this.isUndoOrRedo = false;
    }

    public boolean isUndoable() {
        return this.commandStack.isUndoable();
    }

    public boolean isRedoable() {
        return this.commandStack.isRedoable();
    }

    public void destroy() {
        this.commandStack.clear();
        this.commandStack = null;
    }
}
