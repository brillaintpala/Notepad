package com.zui.notes.levoice;

import com.google.gson.annotations.SerializedName;
import com.lenovo.lasf.Constant;
import com.zui.notes.main.converter.ConvertContract;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AINotesData.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\nR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\b\"\u0004\b\u000e\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/zui/notes/levoice/AINotesData;", "", ConvertContract.AINOTE.RAW_TEXT, "", "speaker", "translate", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRawText", "()Ljava/lang/String;", "setRawText", "(Ljava/lang/String;)V", "getSpeaker", "setSpeaker", "getTranslate", "setTranslate", "component1", "component2", "component3", "copy", "equals", "", Constant.SPEECH_TYPE_OTHER, "hashCode", "", "toString", "lib_levoice_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final /* data */ class AINotesData {

    @SerializedName(ConvertContract.AINOTE.RAW_TEXT)
    private String rawText;

    @SerializedName("speaker")
    private String speaker;

    @SerializedName("translate")
    private String translate;

    public AINotesData() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ AINotesData copy$default(AINotesData aINotesData, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = aINotesData.rawText;
        }
        if ((i & 2) != 0) {
            str2 = aINotesData.speaker;
        }
        if ((i & 4) != 0) {
            str3 = aINotesData.translate;
        }
        return aINotesData.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRawText() {
        return this.rawText;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSpeaker() {
        return this.speaker;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTranslate() {
        return this.translate;
    }

    public final AINotesData copy(String rawText, String speaker, String translate) {
        return new AINotesData(rawText, speaker, translate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AINotesData)) {
            return false;
        }
        AINotesData aINotesData = (AINotesData) other;
        return Intrinsics.areEqual(this.rawText, aINotesData.rawText) && Intrinsics.areEqual(this.speaker, aINotesData.speaker) && Intrinsics.areEqual(this.translate, aINotesData.translate);
    }

    public int hashCode() {
        String str = this.rawText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.speaker;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.translate;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "AINotesData(rawText=" + this.rawText + ", speaker=" + this.speaker + ", translate=" + this.translate + ')';
    }

    public AINotesData(String str, String str2, String str3) {
        this.rawText = str;
        this.speaker = str2;
        this.translate = str3;
    }

    public /* synthetic */ AINotesData(String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }

    public final String getRawText() {
        return this.rawText;
    }

    public final void setRawText(String str) {
        this.rawText = str;
    }

    public final String getSpeaker() {
        return this.speaker;
    }

    public final void setSpeaker(String str) {
        this.speaker = str;
    }

    public final String getTranslate() {
        return this.translate;
    }

    public final void setTranslate(String str) {
        this.translate = str;
    }
}
