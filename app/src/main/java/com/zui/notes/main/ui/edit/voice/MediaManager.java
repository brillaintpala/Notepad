package com.zui.notes.main.ui.edit.voice;

import android.media.MediaPlayer;
import com.lenovo.speech.util.AudioUtils;
import com.lenovo.speech.util.FileUtils;
import com.zui.notes.data.utils.DataUtil;
import com.zui.notes.main.utils.ApplicationContext;
import com.zui.notes.utils.Logger;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002J\u0016\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\fJ\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u0006\u0010\u0012\u001a\u00020\u0011J\u001a\u0010\u0013\u001a\u00020\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015J\u0006\u0010\u0016\u001a\u00020\u0011J\u0006\u0010\u0017\u001a\u00020\u0011J\u0006\u0010\u0018\u001a\u00020\u0011J\u0010\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\fH\u0002J\u0006\u0010\u001b\u001a\u00020\u0011R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/zui/notes/main/ui/edit/voice/MediaManager;", "", "()V", "isPause", "", "isPlaying", "()Z", "mMediaPlayer", "Landroid/media/MediaPlayer;", "getDuration", "", "filePath", "", "getDurationFromSource", "folder", "name", "initOrReset", "", "pause", "playSound", "onCompletionListener", "Landroid/media/MediaPlayer$OnCompletionListener;", "release", "reset", "resume", "saveVoiceSource", "targetFilePath", "stop", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class MediaManager {
    public static final MediaManager INSTANCE = new MediaManager();
    private static boolean isPause;
    private static MediaPlayer mMediaPlayer;

    private MediaManager() {
    }

    public final void playSound(String filePath, MediaPlayer.OnCompletionListener onCompletionListener) {
        initOrReset();
        try {
            MediaPlayer mediaPlayer = mMediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.setOnCompletionListener(onCompletionListener);
                mediaPlayer.setDataSource(filePath);
                mediaPlayer.prepare();
                mediaPlayer.start();
            }
        } catch (Exception e) {
            Logger.e(e.getMessage());
        }
    }

    private final void saveVoiceSource(String targetFilePath) throws Throwable {
        String str = FileUtils.getSafeCacheDir(ApplicationContext.INSTANCE.getContext()).getAbsolutePath() + "/tmp.pcm";
        Logger.d("pcmFile: " + str + ", targetFile: " + targetFilePath);
        AudioUtils.convertPcmToWav(str, targetFilePath);
    }

    public final int getDurationFromSource(String folder, String name) throws Throwable {
        Intrinsics.checkNotNullParameter(folder, "folder");
        Intrinsics.checkNotNullParameter(name, "name");
        Logger.d("voiceNote---getDurationFromSource...");
        String str = DataUtil.INSTANCE.getImageFolderPath(ApplicationContext.INSTANCE.getContext(), folder) + File.separator + name;
        saveVoiceSource(str);
        return getDuration(str);
    }

    private final int getDuration(String filePath) throws IOException {
        initOrReset();
        MediaPlayer mediaPlayer = mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setDataSource(filePath);
            mediaPlayer.prepare();
            mediaPlayer.getDuration();
        }
        MediaPlayer mediaPlayer2 = mMediaPlayer;
        return (mediaPlayer2 != null ? mediaPlayer2.getDuration() : 0) / 1000;
    }

    private final void initOrReset() {
        MediaPlayer mediaPlayer = mMediaPlayer;
        if (mediaPlayer == null) {
            MediaPlayer mediaPlayer2 = new MediaPlayer();
            mMediaPlayer = mediaPlayer2;
            mediaPlayer2.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.zui.notes.main.ui.edit.voice.MediaManager$$ExternalSyntheticLambda0
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer3, int i, int i2) {
                    return MediaManager.m273initOrReset$lambda2(mediaPlayer3, i, i2);
                }
            });
        } else if (mediaPlayer != null) {
            mediaPlayer.reset();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initOrReset$lambda-2, reason: not valid java name */
    public static final boolean m273initOrReset$lambda2(MediaPlayer mediaPlayer, int i, int i2) {
        Logger.e("what:" + i + "   extra:" + i2);
        MediaPlayer mediaPlayer2 = mMediaPlayer;
        if (mediaPlayer2 == null) {
            return false;
        }
        mediaPlayer2.reset();
        return false;
    }

    public final synchronized void pause() {
        MediaPlayer mediaPlayer = mMediaPlayer;
        if (mediaPlayer != null) {
            boolean z = false;
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                z = true;
            }
            if (z) {
                MediaPlayer mediaPlayer2 = mMediaPlayer;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.pause();
                }
                isPause = true;
            }
        }
    }

    public final synchronized void stop() {
        MediaPlayer mediaPlayer = mMediaPlayer;
        if (mediaPlayer != null) {
            boolean z = true;
            if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
                z = false;
            }
            if (z) {
                MediaPlayer mediaPlayer2 = mMediaPlayer;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.stop();
                }
                isPause = false;
            }
        }
    }

    public final synchronized void resume() {
        MediaPlayer mediaPlayer = mMediaPlayer;
        if (mediaPlayer != null && isPause) {
            if (mediaPlayer != null) {
                mediaPlayer.start();
            }
            isPause = false;
        }
    }

    public final void release() {
        MediaPlayer mediaPlayer = mMediaPlayer;
        if (mediaPlayer != null) {
            isPause = false;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
            }
            MediaPlayer mediaPlayer2 = mMediaPlayer;
            if (mediaPlayer2 != null) {
                mediaPlayer2.release();
            }
            mMediaPlayer = null;
        }
    }

    public final synchronized void reset() {
        MediaPlayer mediaPlayer = mMediaPlayer;
        if (mediaPlayer != null) {
            if (mediaPlayer != null) {
                mediaPlayer.reset();
            }
            isPause = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0015  */
    public final synchronized boolean isPlaying() {
        boolean z;
        MediaPlayer mediaPlayer = mMediaPlayer;
        if (mediaPlayer != null) {
            z = mediaPlayer != null && mediaPlayer.isPlaying();
        }
        return z;
    }

    static {
        MediaPlayer mediaPlayer = new MediaPlayer();
        mMediaPlayer = mediaPlayer;
        mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.zui.notes.main.ui.edit.voice.MediaManager$$ExternalSyntheticLambda1
            @Override // android.media.MediaPlayer.OnErrorListener
            public final boolean onError(MediaPlayer mediaPlayer2, int i, int i2) {
                return MediaManager.m272_init_$lambda3(mediaPlayer2, i, i2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-3, reason: not valid java name */
    public static final boolean m272_init_$lambda3(MediaPlayer mediaPlayer, int i, int i2) {
        Logger.e("what:" + i + "   extra:" + i2);
        MediaPlayer mediaPlayer2 = mMediaPlayer;
        if (mediaPlayer2 == null) {
            return false;
        }
        mediaPlayer2.reset();
        return false;
    }
}
