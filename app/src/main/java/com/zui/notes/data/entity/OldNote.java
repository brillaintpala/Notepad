package com.zui.notes.data.entity;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OldNote.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 ,2\u00020\u0001:\u0002+,B\u0005¢\u0006\u0002\u0010\u0002J\t\u0010$\u001a\u00020%HÖ\u0001J\u0019\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020%HÖ\u0001R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u000f\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0015\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000eR\"\u0010\u0018\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u001f\u0010\u0011\"\u0004\b \u0010\u0013R \u0010!\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\f\"\u0004\b#\u0010\u000e¨\u0006-"}, d2 = {"Lcom/zui/notes/data/entity/OldNote;", "Landroid/os/Parcelable;", "()V", "_id", "", "get_id", "()J", "set_id", "(J)V", Columns.BODY, "", "getBody", "()Ljava/lang/String;", "setBody", "(Ljava/lang/String;)V", Columns.CREATE_TIME, "getCreatedTime", "()Ljava/lang/Long;", "setCreatedTime", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", Columns.FIRST_PIC_PATH, "getFirstPicPath", "setFirstPicPath", Columns.IS_UPLOAD, "", "()Ljava/lang/Boolean;", "setUpload", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", Columns.MODIFIED_TIME, "getModifiedTime", "setModifiedTime", "title", "getTitle", "setTitle", "describeContents", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "Columns", "Companion", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class OldNote implements Parcelable {
    public static final String TABLE_NAME = "notes";
    private long _id;
    public static final Parcelable.Creator<OldNote> CREATOR = new Creator();
    private String title = "";
    private String body = "";
    private Long createdTime = 0L;
    private Long modifiedTime = 0L;
    private Boolean isUpload = false;
    private String firstPicPath = "";

    /* JADX INFO: compiled from: OldNote.kt */
    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public static final class Creator implements Parcelable.Creator<OldNote> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OldNote createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new OldNote();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final OldNote[] newArray(int i) {
            return new OldNote[i];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int flags) {
        Intrinsics.checkNotNullParameter(parcel, "out");
        parcel.writeInt(1);
    }

    public final long get_id() {
        return this._id;
    }

    public final void set_id(long j) {
        this._id = j;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final String getBody() {
        return this.body;
    }

    public final void setBody(String str) {
        this.body = str;
    }

    public final Long getCreatedTime() {
        return this.createdTime;
    }

    public final void setCreatedTime(Long l) {
        this.createdTime = l;
    }

    public final Long getModifiedTime() {
        return this.modifiedTime;
    }

    public final void setModifiedTime(Long l) {
        this.modifiedTime = l;
    }

    /* JADX INFO: renamed from: isUpload, reason: from getter */
    public final Boolean getIsUpload() {
        return this.isUpload;
    }

    public final void setUpload(Boolean bool) {
        this.isUpload = bool;
    }

    public final String getFirstPicPath() {
        return this.firstPicPath;
    }

    public final void setFirstPicPath(String str) {
        this.firstPicPath = str;
    }

    /* JADX INFO: compiled from: OldNote.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/zui/notes/data/entity/OldNote$Columns;", "", "()V", "BODY", "", "CREATE_TIME", "FIRST_PIC_PATH", "ID", "IS_UPLOAD", "MODIFIED_TIME", "TITLE", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Columns {
        public static final String BODY = "body";
        public static final String CREATE_TIME = "createdTime";
        public static final String FIRST_PIC_PATH = "firstPicPath";
        public static final String ID = "_id";
        public static final Columns INSTANCE = new Columns();
        public static final String IS_UPLOAD = "isUpload";
        public static final String MODIFIED_TIME = "modifiedTime";
        public static final String TITLE = "title";

        private Columns() {
        }
    }
}
