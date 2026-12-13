package com.zui.notes.main.edit;

/* JADX INFO: loaded from: classes2.dex */
public enum NoteMode {
    ADD(1),
    EDIT(2),
    SHOW(3),
    PEN(4),
    ISIMGSPANDRAG(5),
    T_MODE(6);

    private int value;

    NoteMode(int i) {
        this.value = i;
    }

    public int getValue() {
        return this.value;
    }
}
