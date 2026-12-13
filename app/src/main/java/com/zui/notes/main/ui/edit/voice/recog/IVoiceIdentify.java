package com.zui.notes.main.ui.edit.voice.recog;

import kotlin.Metadata;

/* JADX INFO: compiled from: IVoiceIdentify.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u001a\u0010\u0004\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH&J\u0012\u0010\t\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\u0012\u0010\n\u001a\u00020\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\b\u0010\u000b\u001a\u00020\u0003H&J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\r"}, d2 = {"Lcom/zui/notes/main/ui/edit/voice/recog/IVoiceIdentify;", "", "onEnd", "", "onError", "str", "", "i", "", "onIntermediateResult", "onResult", "onStart", "onVolumeChanged", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface IVoiceIdentify {
    void onEnd();

    void onError(String str, int i);

    void onIntermediateResult(String str);

    void onResult(String str);

    void onStart();

    void onVolumeChanged(int i);
}
