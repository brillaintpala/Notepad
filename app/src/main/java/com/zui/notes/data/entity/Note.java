package com.zui.notes.data.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.lenovo.lasf.Constant;
import com.zui.notes.analyze.NoteBigDataEvent;
import java.util.Objects;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Note.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000M\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\t\n\u0003\b\u0083\u0001\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 ±\u00012\u00020\u0001:\u0004°\u0001±\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u000f\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bB\u000f\b\u0016\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\t\u0010¥\u0001\u001a\u00020\u0013H\u0002J\t\u0010¦\u0001\u001a\u00020\rH\u0016J\u0016\u0010§\u0001\u001a\u00020\u00042\n\u0010¨\u0001\u001a\u0005\u0018\u00010©\u0001H\u0096\u0002J\t\u0010ª\u0001\u001a\u00020\rH\u0016J\u0007\u0010«\u0001\u001a\u00020\u0004J\u001c\u0010¬\u0001\u001a\u00030\u00ad\u00012\u0007\u0010®\u0001\u001a\u00020\n2\u0007\u0010¯\u0001\u001a\u00020\rH\u0016R\u001e\u0010\f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0018\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\u001e\u0010\u001b\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u000f\"\u0004\b\u001d\u0010\u0011R\u001e\u0010\u001e\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u000f\"\u0004\b \u0010\u0011R\u001e\u0010!\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R\u001e\u0010$\u001a\u00020%8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001e\u0010*\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u000f\"\u0004\b,\u0010\u0011R\u001e\u0010-\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u000f\"\u0004\b/\u0010\u0011R\u001e\u00100\u001a\u00020%8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010'\"\u0004\b2\u0010)R\u001e\u00103\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0015\"\u0004\b5\u0010\u0017R\u001e\u00106\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0015\"\u0004\b8\u0010\u0017R\u001e\u00109\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u000f\"\u0004\b;\u0010\u0011R\u001e\u0010<\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u000f\"\u0004\b>\u0010\u0011R\"\u0010?\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010D\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001e\u0010E\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u0015\"\u0004\bG\u0010\u0017R&\u0010I\u001a\u00020\u00132\u0006\u0010H\u001a\u00020\u00138\u0006@FX\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u0015\"\u0004\bK\u0010\u0017R\u001e\u0010L\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010\u0015\"\u0004\bN\u0010\u0017R\u001e\u0010O\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010\u0015\"\u0004\bQ\u0010\u0017R\u001e\u0010R\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010\u0005R\u001e\u0010U\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bU\u0010S\"\u0004\bV\u0010\u0005R\u001e\u0010W\u001a\u00020%8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u0010'\"\u0004\bY\u0010)R\u001e\u0010Z\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b[\u0010\u000f\"\u0004\b\\\u0010\u0011R\u001e\u0010]\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u0010\u000f\"\u0004\b_\u0010\u0011R\u001e\u0010`\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\ba\u0010\u000f\"\u0004\bb\u0010\u0011R\u001e\u0010c\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010\u000f\"\u0004\be\u0010\u0011R\u001e\u0010f\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bg\u0010\u000f\"\u0004\bh\u0010\u0011R\u001e\u0010i\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010\u0015\"\u0004\bk\u0010\u0017R\u001e\u0010l\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bm\u0010\u0015\"\u0004\bn\u0010\u0017R\u001e\u0010o\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010\u0015\"\u0004\bq\u0010\u0017R\u001e\u0010r\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bs\u0010\u0015\"\u0004\bt\u0010\u0017R\u001e\u0010u\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010\u0015\"\u0004\bw\u0010\u0017R\u001e\u0010x\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\by\u0010\u000f\"\u0004\bz\u0010\u0011R\u001e\u0010{\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010\u000f\"\u0004\b}\u0010\u0011R\u001f\u0010~\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000f\n\u0000\u001a\u0004\b\u007f\u0010\u000f\"\u0005\b\u0080\u0001\u0010\u0011R!\u0010\u0081\u0001\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0082\u0001\u0010\u000f\"\u0005\b\u0083\u0001\u0010\u0011R!\u0010\u0084\u0001\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0085\u0001\u0010\u0015\"\u0005\b\u0086\u0001\u0010\u0017R!\u0010\u0087\u0001\u001a\u00020%8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0088\u0001\u0010'\"\u0005\b\u0089\u0001\u0010)R!\u0010\u008a\u0001\u001a\u00020%8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008b\u0001\u0010'\"\u0005\b\u008c\u0001\u0010)R!\u0010\u008d\u0001\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008e\u0001\u0010\u0015\"\u0005\b\u008f\u0001\u0010\u0017R!\u0010\u0090\u0001\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0091\u0001\u0010\u0015\"\u0005\b\u0092\u0001\u0010\u0017R!\u0010\u0093\u0001\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0094\u0001\u0010S\"\u0005\b\u0095\u0001\u0010\u0005R!\u0010\u0096\u0001\u001a\u00020\u00138F@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0097\u0001\u0010\u0015\"\u0005\b\u0098\u0001\u0010\u0017R!\u0010\u0099\u0001\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009a\u0001\u0010\u0015\"\u0005\b\u009b\u0001\u0010\u0017R!\u0010\u009c\u0001\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009d\u0001\u0010\u0015\"\u0005\b\u009e\u0001\u0010\u0017R!\u0010\u009f\u0001\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b \u0001\u0010\u000f\"\u0005\b¡\u0001\u0010\u0011R!\u0010¢\u0001\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b£\u0001\u0010\u000f\"\u0005\b¤\u0001\u0010\u0011¨\u0006²\u0001"}, d2 = {"Lcom/zui/notes/data/entity/Note;", "Landroid/os/Parcelable;", "()V", "needCreate", "", "(Z)V", "memoNote", "Lcom/zui/notes/data/entity/MemoNote;", "(Lcom/zui/notes/data/entity/MemoNote;)V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "aiNoteStatus", "", "getAiNoteStatus", "()I", "setAiNoteStatus", "(I)V", "aiNotesId", "", "getAiNotesId", "()Ljava/lang/String;", "setAiNotesId", "(Ljava/lang/String;)V", "aiNotesImage", "getAiNotesImage", "setAiNotesImage", "aiNotesTime", "getAiNotesTime", "setAiNotesTime", "aiNotesType", "getAiNotesType", "setAiNotesType", "aiNotesVoicePicture", "getAiNotesVoicePicture", "setAiNotesVoicePicture", "alertedTime", "", "getAlertedTime", "()J", "setAlertedTime", "(J)V", "autoShapeColor", "getAutoShapeColor", "setAutoShapeColor", "autoShapePenSize", "getAutoShapePenSize", "setAutoShapePenSize", OldNote.Columns.CREATE_TIME, "getCreatedTime", "setCreatedTime", "data", "getData", "setData", "firstImg", "getFirstImg", "setFirstImg", "folderId", "getFolderId", "setFolderId", "graffitiMode", "getGraffitiMode", "setGraffitiMode", NoteBigDataEvent.ID, "getId", "()Ljava/lang/Long;", "setId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "imgFiles", "getImgFiles", "setImgFiles", "value", "imgFolder", "getImgFolder", "setImgFolder", "inkFiles", "getInkFiles", "setInkFiles", "inkFolder", "getInkFolder", "setInkFolder", "isDark", "()Z", "setDark", "isMemoSource", "setMemoSource", OldNote.Columns.MODIFIED_TIME, "getModifiedTime", "setModifiedTime", "noteParmInt1", "getNoteParmInt1", "setNoteParmInt1", "noteParmInt2", "getNoteParmInt2", "setNoteParmInt2", "noteParmInt3", "getNoteParmInt3", "setNoteParmInt3", "noteParmInt4", "getNoteParmInt4", "setNoteParmInt4", "noteParmInt5", "getNoteParmInt5", "setNoteParmInt5", "noteParmString1", "getNoteParmString1", "setNoteParmString1", "noteParmString2", "getNoteParmString2", "setNoteParmString2", "noteParmString3", "getNoteParmString3", "setNoteParmString3", "noteParmString4", "getNoteParmString4", "setNoteParmString4", "noteParmString5", "getNoteParmString5", "setNoteParmString5", "noteType", "getNoteType", "setNoteType", "penColor", "getPenColor", "setPenColor", "penSize", "getPenSize", "setPenSize", "penType", "getPenType", "setPenType", Columns.PLAIN, "getPlain", "setPlain", "rubberSize", "getRubberSize", "setRubberSize", "rubberType", "getRubberType", "setRubberType", Columns.SUMMARY, "getSummary", "setSummary", "title", "getTitle", "setTitle", "upload", "getUpload", "setUpload", Columns.UUID, "getUuid", "setUuid", "voiceFiles", "getVoiceFiles", "setVoiceFiles", "voiceFolder", "getVoiceFolder", "setVoiceFolder", "waterPenColor", "getWaterPenColor", "setWaterPenColor", "waterPenSize", "getWaterPenSize", "setWaterPenSize", "createImageFolder", "describeContents", "equals", Constant.SPEECH_TYPE_OTHER, "", "hashCode", "isAiNoteType", "writeToParcel", "", "dest", "flags", "Columns", "Companion", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Note implements Parcelable {
    public static final String TABLE_NAME = "notes_v2";
    public static final String TEMP_TABLE_BACKUP_NAME = "note_v2_backup";
    public static final String TEMP_TABLE_NAME = "note_v2_temp";
    private int aiNoteStatus;
    private String aiNotesId;
    private String aiNotesImage;
    private int aiNotesTime;
    private int aiNotesType;
    private String aiNotesVoicePicture;
    private long alertedTime;
    private int autoShapeColor;
    private int autoShapePenSize;
    private long createdTime;
    private String data;
    private String firstImg;
    private int folderId;
    private int graffitiMode;
    private Long id;
    private String imgFiles;
    private String imgFolder;
    private String inkFiles;
    private String inkFolder;
    private boolean isDark;
    private boolean isMemoSource;
    private long modifiedTime;
    private int noteParmInt1;
    private int noteParmInt2;
    private int noteParmInt3;
    private int noteParmInt4;
    private int noteParmInt5;
    private String noteParmString1;
    private String noteParmString2;
    private String noteParmString3;
    private String noteParmString4;
    private String noteParmString5;
    private int noteType;
    private int penColor;
    private int penSize;
    private int penType;
    private String plain;
    private long rubberSize;
    private long rubberType;
    private String summary;
    private String title;
    private boolean upload;
    private String uuid;
    private String voiceFiles;
    private String voiceFolder;
    private int waterPenColor;
    private int waterPenSize;
    public static final Parcelable.Creator<Note> CREATOR = new Parcelable.Creator<Note>() { // from class: com.zui.notes.data.entity.Note$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Note createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Note(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Note[] newArray(int size) {
            return new Note[size];
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Note() {
        this.uuid = "";
        this.title = "";
        this.summary = "";
        this.plain = "";
        this.firstImg = "";
        this.data = "";
        this.inkFolder = "";
        this.inkFiles = "";
        this.imgFolder = "";
        this.imgFiles = "";
        this.voiceFolder = "";
        this.voiceFiles = "";
        this.aiNotesId = "";
        this.aiNotesTime = -1;
        this.aiNotesType = -1;
        this.aiNoteStatus = -1;
        this.aiNotesImage = "";
        this.aiNotesVoicePicture = "";
        this.noteParmString1 = "";
        this.noteParmString2 = "";
        this.noteParmString3 = "";
        this.noteParmString4 = "";
        this.noteParmString5 = "";
    }

    public Note(boolean z) {
        this();
        if (z) {
            this.createdTime = System.currentTimeMillis();
            this.modifiedTime = System.currentTimeMillis();
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
            this.uuid = string;
            setImgFolder(createImageFolder());
            this.voiceFolder = createImageFolder();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Note(MemoNote memoNote) {
        this();
        Intrinsics.checkNotNullParameter(memoNote, "memoNote");
        String str = memoNote.title;
        Intrinsics.checkNotNullExpressionValue(str, "memoNote.title");
        this.title = str;
        this.createdTime = memoNote.createTime;
        this.modifiedTime = memoNote.updateTime;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        this.uuid = string;
        String str2 = memoNote.memoBean.myScriptPath;
        Intrinsics.checkNotNullExpressionValue(str2, "memoNote.memoBean.myScriptPath");
        this.inkFolder = str2;
        String str3 = memoNote.memoBean.myScriptPath;
        Intrinsics.checkNotNullExpressionValue(str3, "memoNote.memoBean.myScriptPath");
        setImgFolder(str3);
        if (this.imgFolder.length() == 0) {
            setImgFolder(createImageFolder());
        }
        this.alertedTime = 0L;
    }

    private final String createImageFolder() {
        return new StringBuilder().append(System.currentTimeMillis()).append((int) ((Math.random() * 90.0d) + 10.0d)).toString();
    }

    public final Long getId() {
        return this.id;
    }

    public final void setId(Long l) {
        this.id = l;
    }

    public final void setUuid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uuid = str;
    }

    public final String getUuid() {
        if (isAiNoteType()) {
            return this.aiNotesId;
        }
        return this.uuid;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final void setSummary(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.summary = str;
    }

    public final String getPlain() {
        return this.plain;
    }

    public final void setPlain(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.plain = str;
    }

    public final String getFirstImg() {
        return this.firstImg;
    }

    public final void setFirstImg(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.firstImg = str;
    }

    public final String getData() {
        return this.data;
    }

    public final void setData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.data = str;
    }

    public final String getInkFolder() {
        return this.inkFolder;
    }

    public final void setInkFolder(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.inkFolder = str;
    }

    public final String getInkFiles() {
        return this.inkFiles;
    }

    public final void setInkFiles(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.inkFiles = str;
    }

    public final String getImgFolder() {
        return this.imgFolder;
    }

    public final void setImgFolder(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.inkFolder = value;
        this.imgFolder = value;
    }

    public final String getImgFiles() {
        return this.imgFiles;
    }

    public final void setImgFiles(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.imgFiles = str;
    }

    public final String getVoiceFolder() {
        return this.voiceFolder;
    }

    public final void setVoiceFolder(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.voiceFolder = str;
    }

    public final String getVoiceFiles() {
        return this.voiceFiles;
    }

    public final void setVoiceFiles(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.voiceFiles = str;
    }

    public final long getCreatedTime() {
        return this.createdTime;
    }

    public final void setCreatedTime(long j) {
        this.createdTime = j;
    }

    public final long getModifiedTime() {
        return this.modifiedTime;
    }

    public final void setModifiedTime(long j) {
        this.modifiedTime = j;
    }

    public final long getAlertedTime() {
        return this.alertedTime;
    }

    public final void setAlertedTime(long j) {
        this.alertedTime = j;
    }

    public final int getPenSize() {
        return this.penSize;
    }

    public final void setPenSize(int i) {
        this.penSize = i;
    }

    public final int getAutoShapePenSize() {
        return this.autoShapePenSize;
    }

    public final void setAutoShapePenSize(int i) {
        this.autoShapePenSize = i;
    }

    public final int getWaterPenSize() {
        return this.waterPenSize;
    }

    public final void setWaterPenSize(int i) {
        this.waterPenSize = i;
    }

    public final int getPenType() {
        return this.penType;
    }

    public final void setPenType(int i) {
        this.penType = i;
    }

    public final int getPenColor() {
        return this.penColor;
    }

    public final void setPenColor(int i) {
        this.penColor = i;
    }

    public final int getWaterPenColor() {
        return this.waterPenColor;
    }

    public final void setWaterPenColor(int i) {
        this.waterPenColor = i;
    }

    public final int getAutoShapeColor() {
        return this.autoShapeColor;
    }

    public final void setAutoShapeColor(int i) {
        this.autoShapeColor = i;
    }

    public final long getRubberType() {
        return this.rubberType;
    }

    public final void setRubberType(long j) {
        this.rubberType = j;
    }

    public final long getRubberSize() {
        return this.rubberSize;
    }

    public final void setRubberSize(long j) {
        this.rubberSize = j;
    }

    /* JADX INFO: renamed from: isDark, reason: from getter */
    public final boolean getIsDark() {
        return this.isDark;
    }

    public final void setDark(boolean z) {
        this.isDark = z;
    }

    public final int getFolderId() {
        return this.folderId;
    }

    public final void setFolderId(int i) {
        this.folderId = i;
    }

    public final boolean getUpload() {
        return this.upload;
    }

    public final void setUpload(boolean z) {
        this.upload = z;
    }

    public final String getAiNotesId() {
        return this.aiNotesId;
    }

    public final void setAiNotesId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.aiNotesId = str;
    }

    public final int getAiNotesTime() {
        return this.aiNotesTime;
    }

    public final void setAiNotesTime(int i) {
        this.aiNotesTime = i;
    }

    public final int getAiNotesType() {
        return this.aiNotesType;
    }

    public final void setAiNotesType(int i) {
        this.aiNotesType = i;
    }

    public final int getAiNoteStatus() {
        return this.aiNoteStatus;
    }

    public final void setAiNoteStatus(int i) {
        this.aiNoteStatus = i;
    }

    public final String getAiNotesImage() {
        return this.aiNotesImage;
    }

    public final void setAiNotesImage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.aiNotesImage = str;
    }

    public final String getAiNotesVoicePicture() {
        return this.aiNotesVoicePicture;
    }

    public final void setAiNotesVoicePicture(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.aiNotesVoicePicture = str;
    }

    /* JADX INFO: renamed from: isMemoSource, reason: from getter */
    public final boolean getIsMemoSource() {
        return this.isMemoSource;
    }

    public final void setMemoSource(boolean z) {
        this.isMemoSource = z;
    }

    public final int getNoteType() {
        return this.noteType;
    }

    public final void setNoteType(int i) {
        this.noteType = i;
    }

    public final int getGraffitiMode() {
        return this.graffitiMode;
    }

    public final void setGraffitiMode(int i) {
        this.graffitiMode = i;
    }

    public final int getNoteParmInt1() {
        return this.noteParmInt1;
    }

    public final void setNoteParmInt1(int i) {
        this.noteParmInt1 = i;
    }

    public final int getNoteParmInt2() {
        return this.noteParmInt2;
    }

    public final void setNoteParmInt2(int i) {
        this.noteParmInt2 = i;
    }

    public final int getNoteParmInt3() {
        return this.noteParmInt3;
    }

    public final void setNoteParmInt3(int i) {
        this.noteParmInt3 = i;
    }

    public final int getNoteParmInt4() {
        return this.noteParmInt4;
    }

    public final void setNoteParmInt4(int i) {
        this.noteParmInt4 = i;
    }

    public final int getNoteParmInt5() {
        return this.noteParmInt5;
    }

    public final void setNoteParmInt5(int i) {
        this.noteParmInt5 = i;
    }

    public final String getNoteParmString1() {
        return this.noteParmString1;
    }

    public final void setNoteParmString1(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.noteParmString1 = str;
    }

    public final String getNoteParmString2() {
        return this.noteParmString2;
    }

    public final void setNoteParmString2(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.noteParmString2 = str;
    }

    public final String getNoteParmString3() {
        return this.noteParmString3;
    }

    public final void setNoteParmString3(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.noteParmString3 = str;
    }

    public final String getNoteParmString4() {
        return this.noteParmString4;
    }

    public final void setNoteParmString4(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.noteParmString4 = str;
    }

    public final String getNoteParmString5() {
        return this.noteParmString5;
    }

    public final void setNoteParmString5(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.noteParmString5 = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Note(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.id = Long.valueOf(parcel.readLong());
        this.uuid = String.valueOf(parcel.readString());
        this.title = String.valueOf(parcel.readString());
        this.summary = String.valueOf(parcel.readString());
        this.plain = String.valueOf(parcel.readString());
        this.firstImg = String.valueOf(parcel.readString());
        this.data = String.valueOf(parcel.readString());
        this.inkFolder = String.valueOf(parcel.readString());
        this.inkFiles = String.valueOf(parcel.readString());
        setImgFolder(String.valueOf(parcel.readString()));
        this.imgFiles = String.valueOf(parcel.readString());
        this.voiceFolder = String.valueOf(parcel.readString());
        this.voiceFiles = String.valueOf(parcel.readString());
        this.createdTime = parcel.readLong();
        this.modifiedTime = parcel.readLong();
        this.alertedTime = parcel.readLong();
        this.penSize = parcel.readInt();
        this.waterPenSize = parcel.readInt();
        this.autoShapePenSize = parcel.readInt();
        this.penType = parcel.readInt();
        this.penColor = parcel.readInt();
        this.waterPenColor = parcel.readInt();
        this.autoShapeColor = parcel.readInt();
        this.rubberType = parcel.readLong();
        this.rubberSize = parcel.readLong();
        this.isDark = parcel.readInt() > 0;
        this.folderId = parcel.readInt();
        this.upload = parcel.readInt() > 0;
        this.aiNotesId = String.valueOf(parcel.readString());
        this.aiNotesTime = parcel.readInt();
        this.aiNotesType = parcel.readInt();
        this.aiNoteStatus = parcel.readInt();
        this.aiNotesImage = String.valueOf(parcel.readString());
        this.aiNotesVoicePicture = String.valueOf(parcel.readString());
        this.isMemoSource = parcel.readInt() > 0;
        this.noteType = parcel.readInt();
        this.graffitiMode = parcel.readInt();
        this.noteParmInt1 = parcel.readInt();
        this.noteParmInt2 = parcel.readInt();
        this.noteParmInt3 = parcel.readInt();
        this.noteParmInt4 = parcel.readInt();
        this.noteParmInt5 = parcel.readInt();
        this.noteParmString1 = String.valueOf(parcel.readString());
        this.noteParmString2 = String.valueOf(parcel.readString());
        this.noteParmString3 = String.valueOf(parcel.readString());
        this.noteParmString4 = String.valueOf(parcel.readString());
        this.noteParmString5 = String.valueOf(parcel.readString());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Long l = this.id;
        if (l != null) {
            dest.writeLong(l.longValue());
        }
        dest.writeString(getUuid());
        dest.writeString(this.title);
        dest.writeString(this.summary);
        dest.writeString(this.plain);
        dest.writeString(this.firstImg);
        dest.writeString(this.data);
        dest.writeString(this.inkFolder);
        dest.writeString(this.inkFiles);
        dest.writeString(this.imgFolder);
        dest.writeString(this.imgFiles);
        dest.writeString(this.voiceFolder);
        dest.writeString(this.voiceFiles);
        dest.writeLong(this.createdTime);
        dest.writeLong(this.modifiedTime);
        dest.writeLong(this.alertedTime);
        dest.writeInt(this.penSize);
        dest.writeInt(this.waterPenSize);
        dest.writeInt(this.autoShapePenSize);
        dest.writeInt(this.penType);
        dest.writeInt(this.penColor);
        dest.writeInt(this.waterPenColor);
        dest.writeInt(this.autoShapeColor);
        dest.writeLong(this.rubberType);
        dest.writeLong(this.rubberSize);
        dest.writeInt(this.isDark ? 1 : 0);
        dest.writeInt(this.folderId);
        dest.writeInt(this.upload ? 1 : 0);
        dest.writeString(this.aiNotesId);
        dest.writeInt(this.aiNotesTime);
        dest.writeInt(this.aiNotesType);
        dest.writeInt(this.aiNoteStatus);
        dest.writeString(this.aiNotesImage);
        dest.writeString(this.aiNotesVoicePicture);
        dest.writeInt(this.isMemoSource ? 1 : 0);
        dest.writeInt(this.noteType);
        dest.writeInt(this.graffitiMode);
        dest.writeInt(this.noteParmInt1);
        dest.writeInt(this.noteParmInt2);
        dest.writeInt(this.noteParmInt3);
        dest.writeInt(this.noteParmInt4);
        dest.writeInt(this.noteParmInt5);
        dest.writeString(this.noteParmString1);
        dest.writeString(this.noteParmString2);
        dest.writeString(this.noteParmString3);
        dest.writeString(this.noteParmString4);
        dest.writeString(this.noteParmString5);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
            return false;
        }
        Objects.requireNonNull(other, "null cannot be cast to non-null type com.zui.notes.data.entity.Note");
        return Intrinsics.areEqual(getUuid(), ((Note) other).getUuid());
    }

    public int hashCode() {
        return getUuid().hashCode();
    }

    public final boolean isAiNoteType() {
        return this.aiNotesType != -1;
    }

    /* JADX INFO: compiled from: Note.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b.\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00100\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u00062"}, d2 = {"Lcom/zui/notes/data/entity/Note$Columns;", "", "()V", "AI_NOTES_ID", "", "AI_NOTES_IMAGE", "AI_NOTES_STATUS", "AI_NOTES_TIME", "AI_NOTES_TYPE", "ALERTED_TIME", "AUTO_SHAPE_COLOR", "AUTO_SHAPE_PEN_SIZE", "CREATED_TIME", "DATA", "FIRST_IMG", "FOLDER_ID", "GRAFFITI_MODE", "ID", "IMG_FILES", "IMG_FOLDER", "INK_FILES", "INK_FOLDER", "IS_DARK", "IS_MEMO_SOURCE", "IS_UPLOAD", "MODIFIED_TIME", "NOTE_PARM_INT_1", "NOTE_PARM_INT_2", "NOTE_PARM_INT_3", "NOTE_PARM_INT_4", "NOTE_PARM_INT_5", "NOTE_PARM_STRING_1", "NOTE_PARM_STRING_2", "NOTE_PARM_STRING_3", "NOTE_PARM_STRING_4", "NOTE_PARM_STRING_5", "NOTE_TYPE", "PEN_COLOR", "PEN_SIZE", "PEN_TYPE", "PLAIN", "RUBBER_SIZE", "RUBBER_TYPE", "SUMMARY", "TITLE", "UUID", "VOICE_FILES", "VOICE_FOLDER", "WATER_PEN_COLOR", "WATER_PEN_SIZE", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Columns {
        public static final String AI_NOTES_ID = "ai_notes_id";
        public static final String AI_NOTES_IMAGE = "ai_notes_image";
        public static final String AI_NOTES_STATUS = "ai_notes_status";
        public static final String AI_NOTES_TIME = "ai_notes_time";
        public static final String AI_NOTES_TYPE = "ai_notes_type";
        public static final String ALERTED_TIME = "alerted_time";
        public static final String AUTO_SHAPE_COLOR = "auto_shape_color";
        public static final String AUTO_SHAPE_PEN_SIZE = "auto_shape_pen_size";
        public static final String CREATED_TIME = "created_time";
        public static final String DATA = "data";
        public static final String FIRST_IMG = "first_img";
        public static final String FOLDER_ID = "folder_id";
        public static final String GRAFFITI_MODE = "graffiti_mode";
        public static final String ID = "_id";
        public static final String IMG_FILES = "img_files";
        public static final String IMG_FOLDER = "img_folder";
        public static final String INK_FILES = "ink_files";
        public static final String INK_FOLDER = "ink_folder";
        public static final Columns INSTANCE = new Columns();
        public static final String IS_DARK = "is_dark";
        public static final String IS_MEMO_SOURCE = "is_memo_source";
        public static final String IS_UPLOAD = "is_upload";
        public static final String MODIFIED_TIME = "modified_time";
        public static final String NOTE_PARM_INT_1 = "note_int_1";
        public static final String NOTE_PARM_INT_2 = "note_int_2";
        public static final String NOTE_PARM_INT_3 = "note_int_3";
        public static final String NOTE_PARM_INT_4 = "note_int_4";
        public static final String NOTE_PARM_INT_5 = "note_int_5";
        public static final String NOTE_PARM_STRING_1 = "note_string_1";
        public static final String NOTE_PARM_STRING_2 = "note_string_2";
        public static final String NOTE_PARM_STRING_3 = "note_string_3";
        public static final String NOTE_PARM_STRING_4 = "note_string_4";
        public static final String NOTE_PARM_STRING_5 = "note_string_5";
        public static final String NOTE_TYPE = "note_type";
        public static final String PEN_COLOR = "pen_color";
        public static final String PEN_SIZE = "pen_size";
        public static final String PEN_TYPE = "pen_type";
        public static final String PLAIN = "plain";
        public static final String RUBBER_SIZE = "rubber_size";
        public static final String RUBBER_TYPE = "rubber_type";
        public static final String SUMMARY = "summary";
        public static final String TITLE = "title";
        public static final String UUID = "uuid";
        public static final String VOICE_FILES = "voice_files";
        public static final String VOICE_FOLDER = "voice_folder";
        public static final String WATER_PEN_COLOR = "water_pen_color";
        public static final String WATER_PEN_SIZE = "water_pen_size";

        private Columns() {
        }
    }
}
