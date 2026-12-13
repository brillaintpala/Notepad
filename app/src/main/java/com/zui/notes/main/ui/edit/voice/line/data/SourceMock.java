package com.zui.notes.main.ui.edit.voice.line.data;

import java.util.LinkedList;
import java.util.List;
import java.util.Random;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SourceMock.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0010B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016J\b\u0010\u000e\u001a\u00020\u0007H\u0016J\"\u0010\u000f\u001a\u00020\u00072\u0018\u0010\u0004\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0016R\"\u0010\u0004\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/zui/notes/main/ui/edit/voice/line/data/SourceMock;", "Lcom/zui/notes/main/ui/edit/voice/line/data/Source;", "", "()V", "listener", "Lkotlin/Function1;", "", "", "queue", "Ljava/util/LinkedList;", "random", "Ljava/util/Random;", "begin", "data", "close", "setOnDataFeedListener", "Companion", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SourceMock implements Source<Integer> {
    private static final int LIMIT = 60;
    private Function1<? super List<Integer>, Unit> listener;
    private final LinkedList<Integer> queue;
    private final Random random;

    @Override // com.zui.notes.main.ui.edit.voice.line.data.Source
    public void close() {
    }

    public SourceMock() {
        LinkedList<Integer> linkedList = new LinkedList<>();
        this.queue = linkedList;
        this.random = new Random();
        if (linkedList.isEmpty()) {
            for (int i = 0; i < 60; i++) {
                this.queue.add(Integer.valueOf(this.random.nextInt(30)));
            }
        }
    }

    @Override // com.zui.notes.main.ui.edit.voice.line.data.Source
    public /* bridge */ /* synthetic */ void begin(Integer num) {
        begin(num.intValue());
    }

    public void begin(int data) {
        Number numberValueOf;
        Function1<? super List<Integer>, Unit> function1;
        int i = data - 30;
        if (i > 30) {
            numberValueOf = Double.valueOf(((double) data) * 1.2d);
        } else if (i < 10) {
            numberValueOf = 15;
        } else {
            numberValueOf = Double.valueOf(((double) data) * 1.1d);
        }
        int iIntValue = numberValueOf.intValue();
        if (this.queue.size() > 60) {
            this.queue.clear();
        }
        for (int i2 = 0; i2 < 60; i2++) {
            this.queue.add(Integer.valueOf(this.random.nextInt(iIntValue)));
        }
        if (this.queue.size() != 60 || (function1 = this.listener) == null) {
            return;
        }
        function1.invoke(CollectionsKt.toList(this.queue));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zui.notes.main.ui.edit.voice.line.data.Source
    public void setOnDataFeedListener(Function1<? super List<? extends Integer>, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
    }
}
