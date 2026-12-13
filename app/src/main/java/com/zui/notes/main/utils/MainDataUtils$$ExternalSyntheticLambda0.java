package com.zui.notes.main.utils;

import com.zui.notes.data.entity.Note;
import java.util.function.Function;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class MainDataUtils$$ExternalSyntheticLambda0 implements Function {
    public static final /* synthetic */ MainDataUtils$$ExternalSyntheticLambda0 INSTANCE = new MainDataUtils$$ExternalSyntheticLambda0();

    private /* synthetic */ MainDataUtils$$ExternalSyntheticLambda0() {
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        return Long.valueOf(((Note) obj).getModifiedTime());
    }
}
