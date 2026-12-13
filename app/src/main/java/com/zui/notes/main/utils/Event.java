package com.zui.notes.main.utils;

/* JADX INFO: loaded from: classes2.dex */
public class Event {
    public static final int CLICK_FINSH = 0;
    public static final int LANDSCAPE_LIST_AND_NOTE = 0;
    public static final int LANDSCAPE_NOTE_ONLY = 1;
    public static final int NOT_NEED_FINSH = 2;
    public static final int PORTRAIT_LIST_ONLY = 2;
    public static final int PORTRAIT_NOTE_ONLY = 3;
    public static final int TODO_FINSH = 1;
    public int type;

    public Event(int i) {
        this.type = i;
    }
}
