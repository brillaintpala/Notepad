package com.zui.notes.main.utils.dragdrop;

/* JADX INFO: loaded from: classes2.dex */
public class DragChangeFragmentState {
    private static boolean changedFragment = false;

    public static boolean changedFragment() {
        return changedFragment;
    }

    public static void actionDragEnded() {
        changedFragment = false;
    }

    public static void changeNoteWithDrag() {
        changedFragment = true;
    }

    public static void restoreChangedFragment() {
        changedFragment = false;
    }
}
