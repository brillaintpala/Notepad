package com.zui.notes.main.ui.edit.voice.line.data;

import androidx.exifinterface.media.ExifInterface;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Source.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00028\u0000H&¢\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\u0004H&J\"\u0010\b\u001a\u00020\u00042\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0004\u0012\u00020\u00040\nH&¨\u0006\f"}, d2 = {"Lcom/zui/notes/main/ui/edit/voice/line/data/Source;", ExifInterface.GPS_DIRECTION_TRUE, "", "begin", "", "t", "(Ljava/lang/Object;)V", "close", "setOnDataFeedListener", "listener", "Lkotlin/Function1;", "", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public interface Source<T> {
    void begin(T t);

    void close();

    void setOnDataFeedListener(Function1<? super List<? extends T>, Unit> listener);
}
