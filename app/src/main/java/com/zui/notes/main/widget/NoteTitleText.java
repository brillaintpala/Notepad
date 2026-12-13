package com.zui.notes.main.widget;

import android.content.ClipData;
import android.content.Context;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.ContentInfo;
import android.view.DragEvent;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.zui.notes.main.edit.NoteMode;
import com.zui.notes.main.ui.edit.spans.ImageSpan;
import com.zui.notes.main.utils.dragdrop.DragBlockHelper;
import com.zui.notes.main.utils.dragdrop.DragChangeFragmentState;
import com.zui.notes.main.utils.dragdrop.LocalDragData;
import com.zui.notes.main.widget.rich.SpanClickListener;
import com.zui.notes.utils.DeviceUtils;
import com.zui.notes.utils.Logger;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes2.dex */
public class NoteTitleText extends BaseEditText {
    private OnDropFinishListener mDropFinishListener;
    private GestureDetector mGestureDetector;
    private NotesEditText mNotesEditText;
    private NotesEditText.TextChangeListener mTextChangeListener;

    public interface OnDropFinishListener {
        void onDropFinish();

        void onReceiveContent(ClipData clipData);
    }

    public NoteTitleText(Context context) {
        this(context, null);
    }

    public NoteTitleText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NoteTitleText(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public NoteTitleText(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        init(context);
    }

    private void init(Context context) {
        setInputType(655361);
        GestureDetector gestureDetector = new GestureDetector(context, new GestureDetector.OnGestureListener() { // from class: com.zui.notes.main.widget.NoteTitleText.1
            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public void onLongPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public void onShowPress(MotionEvent motionEvent) {
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onDown(MotionEvent motionEvent) {
                NoteTitleText.this.setNoteToEdit();
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public boolean onSingleTapUp(MotionEvent motionEvent) {
                Logger.i("onSingleTapUp: " + NoteTitleText.this.getMode());
                NoteTitleText.this.setNoteToEdit();
                return false;
            }
        });
        this.mGestureDetector = gestureDetector;
        gestureDetector.setOnDoubleTapListener(new GestureDetector.OnDoubleTapListener() { // from class: com.zui.notes.main.widget.NoteTitleText.2
            @Override // android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTap(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public boolean onDoubleTapEvent(MotionEvent motionEvent) {
                return false;
            }

            @Override // android.view.GestureDetector.OnDoubleTapListener
            public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                return false;
            }
        });
        initCustomSelectionActionModeCallback(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setNoteToEdit() {
        if (getMode() == NoteMode.SHOW || getMode() == NoteMode.PEN) {
            setMode(NoteMode.EDIT);
            post(new Runnable() { // from class: com.zui.notes.main.widget.NoteTitleText$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m350lambda$setNoteToEdit$0$comzuinotesmainwidgetNoteTitleText();
                }
            });
        }
    }

    /* JADX INFO: renamed from: lambda$setNoteToEdit$0$com-zui-notes-main-widget-NoteTitleText, reason: not valid java name */
    /* synthetic */ void m350lambda$setNoteToEdit$0$comzuinotesmainwidgetNoteTitleText() {
        requestFocus();
    }

    public void setTextChangeListener(NotesEditText.TextChangeListener textChangeListener) {
        this.mTextChangeListener = textChangeListener;
    }

    public Long getNoteID() {
        NotesEditText.TextChangeListener textChangeListener = this.mTextChangeListener;
        if (textChangeListener == null) {
            return null;
        }
        return textChangeListener.getNoteID();
    }

    @Override // android.widget.TextView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 66) {
            getNotesEditText().setSelection();
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // com.zui.notes.main.widget.BaseEditText, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.mGestureDetector.onTouchEvent(motionEvent);
        if (!isEnabled() && !DeviceUtils.isVoicing()) {
            setEnabled(true);
        }
        return super.onTouchEvent(motionEvent);
    }

    public void allowKeyboardShow(boolean z) {
        if (z) {
            setEnabled(true);
            setInputType(655361);
        } else {
            setEnabled(false);
        }
    }

    @Override // android.view.View
    public ContentInfo performReceiveContent(ContentInfo contentInfo) {
        try {
            contentInfo = new ContentInfo.Builder(ClipData.newPlainText(null, contentInfo.getClip().getItemAt(0).getText().toString().replace("￼", "")), 1).setFlags(1).build();
        } catch (Exception e) {
            Logger.d(e.getMessage());
        }
        return super.performReceiveContent(contentInfo);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean performLongClick() {
        try {
            return this.mDragBlockHelper.performTitleLongClick(new Callable() { // from class: com.zui.notes.main.widget.NoteTitleText$$ExternalSyntheticLambda1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(this.f$0.superPerformLongClick());
                }
            });
        } catch (Exception unused) {
            return superPerformLongClick();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean superPerformLongClick() {
        return super.performLongClick();
    }

    public boolean isInExtractedMode() {
        return DragBlockHelper.isInExtractedMode();
    }

    public void setOnDropFinishListener(OnDropFinishListener onDropFinishListener) {
        this.mDropFinishListener = onDropFinishListener;
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        DragBlockHelper.NoteDragShadowBuilder shadowBuilder;
        if (dragEvent.getAction() == 1) {
            DragBlockHelper.setDragEnd(false);
        } else if (dragEvent.getAction() == 5) {
            if (!isFocused()) {
                setFocusable(true);
                setFocusableInTouchMode(true);
            }
            LocalDragData localDragData = (LocalDragData) dragEvent.getLocalState();
            if (localDragData != null) {
                if (getNoteID() == null) {
                    Logger.w("drag in title noteId is null,return");
                    return false;
                }
                localDragData.setId(getNoteID().longValue());
                DragBlockHelper.NoteDragShadowBuilder shadowBuilder2 = localDragData.getShadowBuilder();
                SpannableStringBuilder contentString = localDragData.getContentString();
                SpanClickListener[] spanClickListenerArr = (SpanClickListener[]) contentString.getSpans(0, contentString.length(), SpanClickListener.class);
                if (!localDragData.isSameNote() && shadowBuilder2 != null && spanClickListenerArr.length == 0) {
                    shadowBuilder2.setCopy(true);
                    updateDragShadow(shadowBuilder2);
                }
            }
        } else if (dragEvent.getAction() == 6) {
            LocalDragData localDragData2 = (LocalDragData) dragEvent.getLocalState();
            if (localDragData2 != null && (shadowBuilder = localDragData2.getShadowBuilder()) != null) {
                shadowBuilder.setCopy(false);
                updateDragShadow(shadowBuilder);
            }
        } else if (dragEvent.getAction() == 3) {
            LocalDragData localDragData3 = (LocalDragData) dragEvent.getLocalState();
            if (localDragData3 != null) {
                return this.mDragBlockHelper.dragToTitle(localDragData3, getNotesEditText());
            }
        } else if (dragEvent.getAction() == 4) {
            LocalDragData localDragData4 = (LocalDragData) dragEvent.getLocalState();
            if (localDragData4 != null) {
                ImageSpan[] imageSpans = localDragData4.getImageSpans();
                if (imageSpans != null) {
                    for (ImageSpan imageSpan : imageSpans) {
                        imageSpan.setTranslucent(false);
                    }
                }
                localDragData4.recycle();
            }
            this.mDragBlockHelper.resetTextColor();
            OnDropFinishListener onDropFinishListener = this.mDropFinishListener;
            if (onDropFinishListener != null) {
                onDropFinishListener.onDropFinish();
            }
            DragBlockHelper.setDragEnd(true);
            setMode(NoteMode.EDIT);
            DragChangeFragmentState.changeNoteWithDrag();
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public ContentInfo onReceiveContent(ContentInfo contentInfo) {
        if (Build.VERSION.SDK_INT >= 31 && this.mDragBlockHelper.fromClipboardOrUri(contentInfo)) {
            Logger.d("title DragBlockHelper fromClipboardOrUri");
            this.mDropFinishListener.onReceiveContent(contentInfo.getClip());
            return null;
        }
        Logger.d("title DragBlockHelper other");
        if (this.mDragBlockHelper.onReceiveContent(contentInfo)) {
            return null;
        }
        return super.onReceiveContent(contentInfo);
    }

    public NotesEditText getNotesEditText() {
        return this.mNotesEditText;
    }

    public void setNotesEditText(NotesEditText notesEditText) {
        this.mNotesEditText = notesEditText;
    }
}
