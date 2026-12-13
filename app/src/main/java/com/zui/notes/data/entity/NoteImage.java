package com.zui.notes.data.entity;

import com.lenovo.lasf.Constant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoteImage.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/zui/notes/data/entity/NoteImage;", "", "type", "", "path", "", "(ILjava/lang/String;)V", "getPath", "()Ljava/lang/String;", "getType", "()I", "component1", "component2", "copy", "equals", "", Constant.SPEECH_TYPE_OTHER, "hashCode", "toString", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class NoteImage {
    private final String path;
    private final int type;

    public static /* synthetic */ NoteImage copy$default(NoteImage noteImage, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = noteImage.type;
        }
        if ((i2 & 2) != 0) {
            str = noteImage.path;
        }
        return noteImage.copy(i, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    public final NoteImage copy(int type, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return new NoteImage(type, path);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NoteImage)) {
            return false;
        }
        NoteImage noteImage = (NoteImage) other;
        return this.type == noteImage.type && Intrinsics.areEqual(this.path, noteImage.path);
    }

    public int hashCode() {
        return (Integer.hashCode(this.type) * 31) + this.path.hashCode();
    }

    public String toString() {
        return "NoteImage(type=" + this.type + ", path=" + this.path + ')';
    }

    public NoteImage(int i, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.type = i;
        this.path = path;
    }

    public final String getPath() {
        return this.path;
    }

    public final int getType() {
        return this.type;
    }
}
