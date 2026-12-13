package com.zui.notes.main.utils.dragdrop;

import android.text.SpannableStringBuilder;
import com.zui.notes.main.ui.edit.spans.ImageSpan;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public class LocalDragData {
    public static final int IMAGE_AND_OTHER_CONTENT = 3;
    public static final int NOT_START_WITH_IMAGE_FLAG = 0;
    public static final int ONLY_MIN_IMAGE = 1;
    public static final int ONLY_NON_MIN_IMAGE = 2;
    private static boolean isRecycle;
    private static LocalDragData sPool;
    private SpannableStringBuilder contentString;
    private long id;
    private ImageSpan[] imageSpans;
    private boolean isFromTitle;
    private boolean isStartWithTodo;
    private DragBlockHelper.NoteDragShadowBuilder mShadowBuilder;
    private long originId;
    private int selectionEnd;
    private int selectionStart;
    private int startWithImageFlag;

    @Retention(RetentionPolicy.SOURCE)
    public @interface StartWithImageFlag {
    }

    public int getSelectionStart() {
        return this.selectionStart;
    }

    public void setSelectionStart(int i) {
        this.selectionStart = i;
    }

    public int getSelectionEnd() {
        return this.selectionEnd;
    }

    public void setSelectionEnd(int i) {
        this.selectionEnd = i;
    }

    public SpannableStringBuilder getContentString() {
        return this.contentString;
    }

    public void setContentString(SpannableStringBuilder spannableStringBuilder) {
        this.contentString = spannableStringBuilder;
    }

    public long getOriginId() {
        return this.originId;
    }

    public void setOriginId(long j) {
        this.originId = j;
    }

    public long getId() {
        return this.id;
    }

    public void setId(long j) {
        this.id = j;
    }

    public boolean isFromTitle() {
        return this.isFromTitle;
    }

    public void setFromTitle(boolean z) {
        this.isFromTitle = z;
    }

    public int getStartWithImageFlag() {
        return this.startWithImageFlag;
    }

    public void setStartWithImageFlag(int i) {
        this.startWithImageFlag = i;
    }

    public boolean isStartWithTodo() {
        return this.isStartWithTodo;
    }

    public void setStartWithTodo(boolean z) {
        this.isStartWithTodo = z;
    }

    public ImageSpan[] getImageSpans() {
        return this.imageSpans;
    }

    public void setImageSpans(ImageSpan[] imageSpanArr) {
        this.imageSpans = imageSpanArr;
    }

    public DragBlockHelper.NoteDragShadowBuilder getShadowBuilder() {
        return this.mShadowBuilder;
    }

    public void setShadowBuilder(DragBlockHelper.NoteDragShadowBuilder noteDragShadowBuilder) {
        this.mShadowBuilder = noteDragShadowBuilder;
    }

    public boolean isSameNote() {
        return this.id == this.originId;
    }

    public static LocalDragData obtain() {
        LocalDragData localDragData = sPool;
        if (localDragData != null) {
            isRecycle = false;
            return localDragData;
        }
        return new LocalDragData();
    }

    public void recycle() {
        if (isRecycle) {
            return;
        }
        this.selectionStart = 0;
        this.selectionEnd = 0;
        this.startWithImageFlag = 0;
        this.isFromTitle = false;
        this.isStartWithTodo = false;
        this.originId = -1L;
        this.id = -1L;
        this.contentString.clear();
        this.imageSpans = null;
        this.mShadowBuilder = null;
        sPool = this;
        isRecycle = true;
    }

    public String toString() {
        return "LocalDragData{selectionStart=" + this.selectionStart + ", selectionEnd=" + this.selectionEnd + ", startWithImageFlag=" + this.startWithImageFlag + ", contentString=" + ((Object) this.contentString) + ", originId=" + this.originId + ", id=" + this.id + ", isFromTitle=" + this.isFromTitle + ", isStartWithTodo=" + this.isStartWithTodo + '}';
    }
}
