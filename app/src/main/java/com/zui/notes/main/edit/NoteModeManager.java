package com.zui.notes.main.edit;

import com.zui.notes.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class NoteModeManager {
    private boolean mIsStylusType;
    private NoteModeListener mNoteModeListener;
    private NoteMode mMode = NoteMode.SHOW;
    private NoteMode preMode = NoteMode.SHOW;
    private boolean isCanChangeMode = true;

    public NoteMode getMode() {
        return this.mMode;
    }

    public void setMode(NoteMode noteMode) {
        if (canChange(noteMode)) {
            if (this.mMode != noteMode || noteMode == NoteMode.ADD) {
                this.preMode = this.mMode;
                this.mMode = noteMode;
                Logger.i("setMode -> preMode: " + this.preMode + "; curMode: " + this.mMode);
                NoteModeListener noteModeListener = this.mNoteModeListener;
                if (noteModeListener != null) {
                    noteModeListener.onNoteModeChanged();
                }
            }
        }
    }

    public void setStylusPenType(boolean z) {
        this.mIsStylusType = z;
    }

    public boolean getStylusPenType() {
        return this.mIsStylusType;
    }

    public void setCanChangeMode(boolean z) {
        this.isCanChangeMode = z;
    }

    public void setPreviewMode(NoteMode noteMode) {
        if (canChange(noteMode)) {
            this.preMode = this.mMode;
            this.mMode = noteMode;
            Logger.i("setPreviewMode -> preMode: " + this.preMode + "; curMode: " + this.mMode);
            NoteModeListener noteModeListener = this.mNoteModeListener;
            if (noteModeListener != null) {
                noteModeListener.onNoteModeChanged();
            }
        }
    }

    private boolean canChange(NoteMode noteMode) {
        if (noteMode == NoteMode.SHOW) {
            this.isCanChangeMode = true;
        }
        if (noteMode == NoteMode.T_MODE) {
            this.isCanChangeMode = false;
            return true;
        }
        return this.isCanChangeMode;
    }

    public void setNoteModeListener(NoteModeListener noteModeListener) {
        this.mNoteModeListener = noteModeListener;
    }

    public boolean isPenToEdit() {
        return NoteMode.PEN == this.preMode && this.mMode == NoteMode.EDIT;
    }

    public boolean isEditToPen() {
        return (NoteMode.EDIT == this.preMode || NoteMode.ADD == this.preMode) && NoteMode.PEN == this.mMode;
    }

    public boolean isTModeToPen() {
        return NoteMode.T_MODE == this.preMode && NoteMode.PEN == this.mMode;
    }

    public boolean isExitTMode() {
        return NoteMode.T_MODE == this.preMode && NoteMode.T_MODE != this.mMode;
    }
}
