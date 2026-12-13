package com.zui.notes.main.ui.edit.voice.recog;

import android.content.Context;
import com.lenovo.speech.OnlineEngine;
import com.zui.notes.utils.DeviceUtils;
import com.zui.notes.utils.Logger;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: compiled from: Recognizer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0006\u0010\r\u001a\u00020\nJ\u001a\u0010\u000e\u001a\u00020\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\fJ\u0006\u0010\u0011\u001a\u00020\nR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/zui/notes/main/ui/edit/voice/recog/Recognizer;", "", "context", "Landroid/content/Context;", "iVoiceIdentify", "Lcom/zui/notes/main/ui/edit/voice/recog/IVoiceIdentify;", "(Landroid/content/Context;Lcom/zui/notes/main/ui/edit/voice/recog/IVoiceIdentify;)V", "onlineEngine", "Lcom/lenovo/speech/OnlineEngine;", "fileMkdir", "", "filePath", "", "release", "start", "voicePath", "voiceName", "stop", "Companion", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Recognizer {
    private static final String LENOVO_VOICE_AK = "LENOVO-VOICE-4a817cab3p9b7bf8fzaf790";
    private static final String LENOVO_VOICE_SK = "DE6DE3C66DA70B095C551647FAB1C216";
    private static volatile boolean isInitialed;
    private IVoiceIdentify iVoiceIdentify;
    private OnlineEngine onlineEngine;

    public Recognizer(Context context, IVoiceIdentify iVoiceIdentify) throws Throwable {
        Logger.d("voiceNote- init... ");
        if (isInitialed) {
            release();
            Logger.e("还未调用release()，请勿新建一个新类");
        }
        isInitialed = true;
        this.iVoiceIdentify = iVoiceIdentify;
        OnlineEngine onlineEngine = OnlineEngine.getInstance();
        this.onlineEngine = onlineEngine;
        if (onlineEngine != null) {
            onlineEngine.init(context);
        }
        RecognitionAdapter recognitionAdapter = new RecognitionAdapter(context, iVoiceIdentify);
        OnlineEngine onlineEngine2 = this.onlineEngine;
        if (onlineEngine2 != null) {
            onlineEngine2.setListener(recognitionAdapter);
        }
        OnlineEngine onlineEngine3 = this.onlineEngine;
        if (onlineEngine3 != null) {
            onlineEngine3.setVolumeListener(recognitionAdapter);
        }
        OnlineEngine onlineEngine4 = this.onlineEngine;
        if (onlineEngine4 != null) {
            onlineEngine4.setAuthority(LENOVO_VOICE_AK, LENOVO_VOICE_SK);
        }
    }

    public final void start(String voicePath, String voiceName) {
        Logger.d("voiceNote- start... ");
        if (voicePath == null || voiceName == null) {
            throw new NullPointerException("voicePath " + voicePath + " 或 voiceName " + voiceName + " 为空");
        }
        if (!isInitialed) {
            throw new RuntimeException("release() was called");
        }
        Logger.d("voiceNote- voicePath: " + voicePath + "  voiceName:" + voiceName);
        fileMkdir(voicePath);
        OnlineEngine onlineEngine = this.onlineEngine;
        if (onlineEngine != null) {
            onlineEngine.setAudioFilePath(voicePath, voiceName);
        }
        IVoiceIdentify iVoiceIdentify = this.iVoiceIdentify;
        if (iVoiceIdentify != null) {
            iVoiceIdentify.onStart();
        }
        if (DeviceUtils.isRegionRow()) {
            OnlineEngine onlineEngine2 = this.onlineEngine;
            if (onlineEngine2 != null) {
                onlineEngine2.startRecord();
                return;
            }
            return;
        }
        OnlineEngine onlineEngine3 = this.onlineEngine;
        if (onlineEngine3 != null) {
            onlineEngine3.start();
        }
    }

    private final void fileMkdir(String filePath) {
        File file = new File(filePath);
        if (file.exists()) {
            return;
        }
        Logger.e("fileIsExist: " + file.mkdirs());
    }

    public final void stop() throws Throwable {
        try {
            if (DeviceUtils.isRegionRow()) {
                OnlineEngine onlineEngine = this.onlineEngine;
                if (onlineEngine != null) {
                    onlineEngine.stopRecord();
                }
            } else {
                OnlineEngine onlineEngine2 = this.onlineEngine;
                if (onlineEngine2 != null) {
                    onlineEngine2.stop();
                }
            }
        } catch (Exception e) {
            Logger.e("stop: onlineEngine stop fail:" + e);
        }
        IVoiceIdentify iVoiceIdentify = this.iVoiceIdentify;
        if (iVoiceIdentify != null) {
            iVoiceIdentify.onEnd();
        }
    }

    public final void release() throws Throwable {
        try {
            OnlineEngine onlineEngine = this.onlineEngine;
            if (onlineEngine != null) {
                onlineEngine.release();
            }
        } catch (Exception e) {
            Logger.e("release: onlineEngine release fail:" + e);
        }
        OnlineEngine onlineEngine2 = this.onlineEngine;
        if (onlineEngine2 != null) {
            onlineEngine2.setListener(null);
        }
        OnlineEngine onlineEngine3 = this.onlineEngine;
        if (onlineEngine3 != null) {
            onlineEngine3.setVolumeListener(null);
        }
        this.onlineEngine = null;
        isInitialed = false;
        this.iVoiceIdentify = null;
    }
}
