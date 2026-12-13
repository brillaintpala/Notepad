package com.zui.notes.main.ui.edit.undoredo;

import java.util.Deque;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public class CommandStack {
    private int maxUndoSize;
    private final Deque<NoteCommand> undoList = new LinkedList();
    private final Deque<NoteCommand> redoList = new LinkedList();

    CommandStack(int i) {
        this.maxUndoSize = i;
    }

    public Deque<NoteCommand> getCommandsUndoStack() {
        return this.undoList;
    }

    public Deque<NoteCommand> getCommandsRedoStack() {
        return this.redoList;
    }

    public boolean isUndoable() {
        return this.undoList.size() > 0;
    }

    public boolean isRedoable() {
        return this.redoList.size() > 0;
    }

    public void push(NoteCommand noteCommand) {
        if (this.redoList.size() > 0) {
            this.redoList.clear();
        }
        this.undoList.add(noteCommand);
        fitUndoListMaxSize();
    }

    public void fitUndoListMaxSize() {
        if (this.undoList.size() > this.maxUndoSize) {
            this.undoList.pollFirst();
        }
    }

    public NoteCommand getLastCommand() {
        if (this.undoList.size() <= 0) {
            return null;
        }
        NoteCommand last = this.undoList.getLast();
        this.redoList.add(last);
        this.undoList.remove(last);
        return last;
    }

    public NoteCommand recoverLastGettedCommand() {
        if (this.redoList.size() <= 0) {
            return null;
        }
        NoteCommand last = this.redoList.getLast();
        this.undoList.add(last);
        this.redoList.remove(last);
        return last;
    }

    public void clear() {
        this.redoList.clear();
        this.undoList.clear();
    }
}
