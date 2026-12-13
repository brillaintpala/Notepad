package com.zui.notes.main.ui.edit.voice.recog;

import android.content.Context;
import com.lenovo.speech.RecognitionListener;
import com.lenovo.speech.VolumeListener;
import com.zui.notes.main.utils.NoteTaskExecutor;
import com.zui.notes.utils.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RecognitionAdapter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u00012\u00020\u0002:\u0001\u0013B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u001a\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\rH\u0016J\u0012\u0010\u0010\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0016J\u0010\u0010\u0011\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u000bH\u0016R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/zui/notes/main/ui/edit/voice/recog/RecognitionAdapter;", "Lcom/lenovo/speech/RecognitionListener;", "Lcom/lenovo/speech/VolumeListener;", "context", "Landroid/content/Context;", "listener", "Lcom/zui/notes/main/ui/edit/voice/recog/IVoiceIdentify;", "(Landroid/content/Context;Lcom/zui/notes/main/ui/edit/voice/recog/IVoiceIdentify;)V", "onError", "", "code", "", "message", "", "onIntermediateResult", "s", "onResult", "onVolumeChanged", "i", "Companion", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class RecognitionAdapter implements RecognitionListener, VolumeListener {
    public static final String FILTER = "<MUSIC>";
    private final Context context;
    private final IVoiceIdentify listener;

    public RecognitionAdapter(Context context, IVoiceIdentify iVoiceIdentify) {
        this.context = context;
        this.listener = iVoiceIdentify;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v15, types: [T, java.lang.String] */
    @Override // com.lenovo.speech.RecognitionListener
    public void onIntermediateResult(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = s;
        if (objectRef.element != 0) {
            if (StringsKt.contains$default((CharSequence) objectRef.element, (CharSequence) FILTER, false, 2, (Object) null)) {
                Logger.d("onIntermediateResult: result is: " + ((String) objectRef.element));
                objectRef.element = StringsKt.replace$default((String) objectRef.element, FILTER, "", false, 4, (Object) null);
                CharSequence charSequence = (CharSequence) objectRef.element;
                if (charSequence == null || charSequence.length() == 0) {
                    return;
                }
            }
        }
        NoteTaskExecutor.INSTANCE.postToMainThread(new Runnable() { // from class: com.zui.notes.main.ui.edit.voice.recog.RecognitionAdapter$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                RecognitionAdapter.m280onIntermediateResult$lambda0(this.f$0, objectRef);
            }
        });
        Logger.d("onIntermediateResult: " + ((String) objectRef.element));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: onIntermediateResult$lambda-0, reason: not valid java name */
    public static final void m280onIntermediateResult$lambda0(RecognitionAdapter this$0, Ref.ObjectRef str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(str, "$str");
        IVoiceIdentify iVoiceIdentify = this$0.listener;
        if (iVoiceIdentify != null) {
            iVoiceIdentify.onIntermediateResult((String) str.element);
        }
    }

    @Override // com.lenovo.speech.RecognitionListener
    public void onResult(final String s) {
        NoteTaskExecutor.INSTANCE.postToMainThread(new Runnable() { // from class: com.zui.notes.main.ui.edit.voice.recog.RecognitionAdapter$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                RecognitionAdapter.m281onResult$lambda1(this.f$0, s);
            }
        });
        if (this.context == null) {
            Logger.i("onResult activity is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onResult$lambda-1, reason: not valid java name */
    public static final void m281onResult$lambda1(RecognitionAdapter this$0, String str) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        IVoiceIdentify iVoiceIdentify = this$0.listener;
        if (iVoiceIdentify != null) {
            iVoiceIdentify.onResult(str);
        }
    }

    @Override // com.lenovo.speech.RecognitionListener
    public void onError(final int code, final String message) {
        Logger.e("onError: code:" + code + "  message:" + message);
        NoteTaskExecutor.INSTANCE.postToMainThread(new Runnable() { // from class: com.zui.notes.main.ui.edit.voice.recog.RecognitionAdapter$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                RecognitionAdapter.m279onError$lambda2(this.f$0, message, code);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onError$lambda-2, reason: not valid java name */
    public static final void m279onError$lambda2(RecognitionAdapter this$0, String str, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        IVoiceIdentify iVoiceIdentify = this$0.listener;
        if (iVoiceIdentify != null) {
            iVoiceIdentify.onError(str, i);
        }
    }

    @Override // com.lenovo.speech.VolumeListener
    public void onVolumeChanged(final int i) {
        NoteTaskExecutor.INSTANCE.postToMainThread(new Runnable() { // from class: com.zui.notes.main.ui.edit.voice.recog.RecognitionAdapter$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                RecognitionAdapter.m282onVolumeChanged$lambda3(this.f$0, i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onVolumeChanged$lambda-3, reason: not valid java name */
    public static final void m282onVolumeChanged$lambda3(RecognitionAdapter this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        IVoiceIdentify iVoiceIdentify = this$0.listener;
        if (iVoiceIdentify != null) {
            iVoiceIdentify.onVolumeChanged(i);
        }
    }
}
