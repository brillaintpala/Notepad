package com.zui.notes.main.widget;

import android.app.Activity;
import android.os.MessageQueue;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import com.zui.notes.main.converter.ConvertSpan2Json;
import com.zui.notes.main.home.MainActivity;
import com.zui.notes.main.utils.ContextHelper;
import com.zui.notes.main.utils.CoroutinesHelper;
import com.zui.notes.main.utils.NoteTaskExecutor;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RichEditTextContentObserver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\u0010\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0005H\u0002J\u0018\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u001aH\u0016R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/zui/notes/main/widget/RichEditTextContentObserver;", "Lcom/zui/notes/main/widget/RichContentChange;", "editText", "Lcom/zui/notes/main/widget/NotesEditText;", "title", "Lcom/zui/notes/main/widget/NoteTitleText;", "(Lcom/zui/notes/main/widget/NotesEditText;Lcom/zui/notes/main/widget/NoteTitleText;)V", "contentIdleHandler", "Landroid/os/MessageQueue$IdleHandler;", "contentReference", "Ljava/lang/ref/WeakReference;", "saveTimeNoteUUD", "", "getSaveTimeNoteUUD", "()Ljava/lang/String;", "setSaveTimeNoteUUD", "(Ljava/lang/String;)V", "titleIdleHandler", "titleReference", "afterContentTextChanged", "", "afterTitleTextChanged", "onContentChanged", "titleChanged", "", "onTitleChanged", "Landroid/text/Editable;", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public class RichEditTextContentObserver implements RichContentChange {
    private final MessageQueue.IdleHandler contentIdleHandler;
    private WeakReference<NotesEditText> contentReference;
    private String saveTimeNoteUUD;
    private final MessageQueue.IdleHandler titleIdleHandler;
    private WeakReference<NoteTitleText> titleReference;

    @Override // com.zui.notes.main.widget.RichContentChange
    public void onTitleChanged(Editable title) {
        Intrinsics.checkNotNullParameter(title, "title");
    }

    public RichEditTextContentObserver(NotesEditText editText, final NoteTitleText title) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(title, "title");
        this.saveTimeNoteUUD = "";
        this.contentReference = new WeakReference<>(editText);
        this.titleReference = new WeakReference<>(title);
        title.addTextChangedListener(new TextWatcher() { // from class: com.zui.notes.main.widget.RichEditTextContentObserver$special$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                this.this$0.afterTitleTextChanged(title);
            }
        });
        editText.addTextChangedListener(new TextWatcher() { // from class: com.zui.notes.main.widget.RichEditTextContentObserver$special$$inlined$addTextChangedListener$default$2
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                this.this$0.afterContentTextChanged();
            }
        });
        this.contentIdleHandler = NoteTaskExecutor.INSTANCE.getIdleHandler(new Runnable() { // from class: com.zui.notes.main.widget.RichEditTextContentObserver$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                RichEditTextContentObserver.m365contentIdleHandler$lambda6(this.f$0);
            }
        });
        this.titleIdleHandler = NoteTaskExecutor.INSTANCE.getIdleHandler(new Runnable() { // from class: com.zui.notes.main.widget.RichEditTextContentObserver$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                RichEditTextContentObserver.m369titleIdleHandler$lambda8(this.f$0);
            }
        });
    }

    public final String getSaveTimeNoteUUD() {
        return this.saveTimeNoteUUD;
    }

    public final void setSaveTimeNoteUUD(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.saveTimeNoteUUD = str;
    }

    @Override // com.zui.notes.main.widget.RichContentChange
    public void onContentChanged(final NotesEditText editText, boolean titleChanged) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        if ((titleChanged || editText.isDataChanged()) && TextUtils.equals(editText.getNoteInfoUUID(), this.saveTimeNoteUUD)) {
            final Activity activityFromView = ContextHelper.INSTANCE.getActivityFromView(editText);
            final NoteTitleText noteTitleText = this.titleReference.get();
            if (!(activityFromView instanceof MainActivity) || noteTitleText == null) {
                return;
            }
            CoroutinesHelper.INSTANCE.launch(new Runnable() { // from class: com.zui.notes.main.widget.RichEditTextContentObserver$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    RichEditTextContentObserver.m366onContentChanged$lambda4(editText, noteTitleText, activityFromView, this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onContentChanged$lambda-4, reason: not valid java name */
    public static final void m366onContentChanged$lambda4(final NotesEditText editText, NoteTitleText noteTitleText, final Activity activity, final RichEditTextContentObserver this$0) {
        Intrinsics.checkNotNullParameter(editText, "$editText");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        final ConvertSpan2Json convertSpan2Json = new ConvertSpan2Json(editText, noteTitleText);
        convertSpan2Json.convert(false);
        CoroutinesHelper.INSTANCE.launchUIThread(new Runnable() { // from class: com.zui.notes.main.widget.RichEditTextContentObserver$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                RichEditTextContentObserver.m367onContentChanged$lambda4$lambda3(editText, activity, this$0, convertSpan2Json);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onContentChanged$lambda-4$lambda-3, reason: not valid java name */
    public static final void m367onContentChanged$lambda4$lambda3(final NotesEditText editText, final Activity activity, final RichEditTextContentObserver this$0, final ConvertSpan2Json converter) {
        Intrinsics.checkNotNullParameter(editText, "$editText");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(converter, "$converter");
        editText.hideMagnifier(editText);
        editText.post(new Runnable() { // from class: com.zui.notes.main.widget.RichEditTextContentObserver$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                RichEditTextContentObserver.m368onContentChanged$lambda4$lambda3$lambda2(activity, this$0, converter, editText);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onContentChanged$lambda-4$lambda-3$lambda-2, reason: not valid java name */
    public static final void m368onContentChanged$lambda4$lambda3$lambda2(Activity activity, RichEditTextContentObserver this$0, ConvertSpan2Json converter, NotesEditText editText) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(converter, "$converter");
        Intrinsics.checkNotNullParameter(editText, "$editText");
        MainActivity mainActivity = (MainActivity) activity;
        mainActivity.saveDataWhenIdle();
        mainActivity.refreshNote(this$0.saveTimeNoteUUD, converter, editText.getNoteID());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: contentIdleHandler$lambda-6, reason: not valid java name */
    public static final void m365contentIdleHandler$lambda6(RichEditTextContentObserver this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        NotesEditText notesEditText = this$0.contentReference.get();
        if (notesEditText != null) {
            this$0.onContentChanged(notesEditText, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: titleIdleHandler$lambda-8, reason: not valid java name */
    public static final void m369titleIdleHandler$lambda8(RichEditTextContentObserver this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        NotesEditText notesEditText = this$0.contentReference.get();
        if (notesEditText != null) {
            this$0.onContentChanged(notesEditText, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void afterContentTextChanged() {
        NotesEditText notesEditText = this.contentReference.get();
        String noteInfoUUID = notesEditText != null ? notesEditText.getNoteInfoUUID() : null;
        if (noteInfoUUID == null) {
            noteInfoUUID = "";
        }
        this.saveTimeNoteUUD = noteInfoUUID;
        NoteTaskExecutor.INSTANCE.removeIdleHandler(this.contentIdleHandler);
        NoteTaskExecutor.INSTANCE.postWhenQueueIdle(this.contentIdleHandler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void afterTitleTextChanged(NoteTitleText title) {
        NotesEditText notesEditText = this.contentReference.get();
        String noteInfoUUID = notesEditText != null ? notesEditText.getNoteInfoUUID() : null;
        if (noteInfoUUID == null) {
            noteInfoUUID = "";
        }
        this.saveTimeNoteUUD = noteInfoUUID;
        NoteTaskExecutor.INSTANCE.removeIdleHandler(this.titleIdleHandler);
        NoteTaskExecutor.INSTANCE.postWhenQueueIdle(this.titleIdleHandler);
    }
}
