package com.zui.notes.data.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes2.dex */
public class NoteDataEntity implements Parcelable {
    public static final Parcelable.Creator<NoteDataEntity> CREATOR = new Parcelable.Creator<NoteDataEntity>() { // from class: com.zui.notes.data.entity.NoteDataEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NoteDataEntity createFromParcel(Parcel in) {
            return new NoteDataEntity(in);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public NoteDataEntity[] newArray(int size) {
            return new NoteDataEntity[size];
        }
    };
    private String folder;
    private String name;
    private int type;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected NoteDataEntity(Parcel in) {
        this.type = in.readInt();
        this.name = in.readString();
        this.folder = in.readString();
    }

    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFolder() {
        return this.folder;
    }

    public void setFolder(String folder) {
        this.folder = folder;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        parcel.writeString(this.name);
        parcel.writeString(this.folder);
    }

    public String toString() {
        return "NoteDataEntity{type=" + this.type + ", name='" + this.name + "', folder='" + this.folder + "'}";
    }
}
