package com.zui.notes.data.entity;

import android.graphics.Rect;
import com.ink.data.bean.MemoBean;

/* JADX INFO: loaded from: classes2.dex */
public class MemoNote {
    public static final String COLUMN_ALL_TEXT = "all_text";
    public static final String COLUMN_AUTO_SAVE = "auto_save";
    public static final String COLUMN_NOTE_CREATE_TIME = "create_time";
    public static final String COLUMN_NOTE_DELETED = "is_deleted";
    public static final String COLUMN_NOTE_ENT_PATH = "ent_path";
    public static final String COLUMN_NOTE_HAS_HOVER = "has_hover";
    public static final String COLUMN_NOTE_HOVERTEXT = "note_hovertext";
    public static final String COLUMN_NOTE_ID = "note_id";
    public static final String COLUMN_NOTE_IMAGE_PATH = "image_path";
    public static final String COLUMN_NOTE_ISDARkMODE = "is_darkmode";
    public static final String COLUMN_NOTE_MARK_COLOR = "note_markcolor";
    public static final String COLUMN_NOTE_MARK_SIZE = "note_marksize";
    public static final String COLUMN_NOTE_PEN_COLOR = "note_pencolor";
    public static final String COLUMN_NOTE_PEN_SIZE = "note_pensize";
    public static final String COLUMN_NOTE_PEN_TYPE = "note_pentype";
    public static final String COLUMN_NOTE_PEN_WRITE = "pen_write";
    public static final String COLUMN_NOTE_PINNED = "is_pinned";
    public static final String COLUMN_NOTE_RECOGNITON_GRAFFITI = "prcogniton_graffiti";
    public static final String COLUMN_NOTE_RUBBER_SIZE = "note_rubbersize";
    public static final String COLUMN_NOTE_RUBBER_TYPE = "note_rubbertype";
    public static final String COLUMN_NOTE_SCREEN_ORI = "screen_ori";
    public static final String COLUMN_NOTE_SHOW_RECT = "show_rect";
    public static final String COLUMN_NOTE_SYNCED = "is_synced";
    public static final String COLUMN_NOTE_TEXT = "note_text";
    public static final String COLUMN_NOTE_THUMB_PATH = "thumb_path";
    public static final String COLUMN_NOTE_TITLE = "note_title";
    public static final String COLUMN_NOTE_UPDATE_TIME = "update_time";
    public String allText;
    public boolean autoSave;
    public long createTime;
    public boolean darkMode;
    public String entPath;
    public boolean hasHover;
    public String hoverText;
    public String imagePath;
    public boolean isDeleted;
    public boolean isPinned;
    public boolean isSynced;
    public boolean loading;
    public int markColor;
    public int markSize;
    public MemoBean memoBean;
    public int penColor;
    public int penSize;
    public int penType;
    public String penWrite;
    public int rubberSize;
    public int rubberType;
    public int screenOri;
    public Rect showRect;
    public String textContent;
    public String textGraffiti;
    public String thumbPath;
    public String title;
    public long uid;
    public long updateTime;

    public MemoNote() {
    }

    public MemoNote(String title, String textContent, String penWrite, long createTime, long updateTime) {
        this.title = title;
        this.textContent = textContent;
        this.penWrite = penWrite;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    public MemoNote(long uid, String title, String textContent, String thumbPath, boolean isPinned, String penWrite, String entPath, boolean isDeleted, boolean isSynced, String imagePath, Rect rect, long createTime, long updateTime) {
        this.uid = uid;
        this.title = title;
        this.textContent = textContent;
        this.thumbPath = thumbPath;
        this.isPinned = isPinned;
        this.penWrite = penWrite;
        this.entPath = entPath;
        this.isDeleted = isDeleted;
        this.isSynced = isSynced;
        this.imagePath = imagePath;
        this.showRect = rect;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    public MemoNote(String title, String textContent, String thumbPath, boolean isPinned, String penWrite, String entPath, boolean isDeleted, boolean isSynced, String imagePath, Rect rect, long createTime, long updateTime) {
        this.title = title;
        this.textContent = textContent;
        this.thumbPath = thumbPath;
        this.isPinned = isPinned;
        this.penWrite = penWrite;
        this.entPath = entPath;
        this.isDeleted = isDeleted;
        this.isSynced = isSynced;
        this.imagePath = imagePath;
        this.showRect = rect;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    public String toString() {
        return "Note{id=" + this.uid + ", title=" + this.title + ", textContent='" + this.textContent + "', thumbPath=" + this.thumbPath + ", isPinned=" + this.isPinned + ", penWrite=" + this.penWrite + ", entPath=" + this.entPath + ", isDeleted=" + this.isDeleted + ", isSynced=" + this.isSynced + ", imagePath=" + this.imagePath + ", showRect=" + this.showRect + ", createTime=" + this.createTime + ", updateTime=" + this.updateTime + ", screenOri=" + this.screenOri + ", hasHover=" + this.hasHover + ", textGraffiti=" + this.textGraffiti + ", darkMode=" + this.darkMode + ", hoverText=" + this.hoverText + ", penType=" + this.penType + ", penSize=" + this.penSize + ", penColor=" + this.penColor + ", markSize=" + this.markSize + ", markColor=" + this.markColor + ", rubberType=" + this.rubberType + ", rubberSize=" + this.rubberSize + ", autoSave=" + this.autoSave + ", allText=" + this.allText + '}';
    }
}
