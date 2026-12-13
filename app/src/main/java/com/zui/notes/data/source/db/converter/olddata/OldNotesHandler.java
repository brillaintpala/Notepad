package com.zui.notes.data.source.db.converter.olddata;

import android.content.Context;
import android.text.TextUtils;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.data.repository.OldDbRepository;
import com.zui.notes.data.source.db.converter.ConvertContract;
import com.zui.notes.data.utils.DataUtil;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.utils.FileHelper;
import com.zui.notes.utils.Logger;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: OldNotesHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0010H\u0002J\u0010\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0010H\u0002J\u0018\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u0010H\u0002J\b\u0010\u001c\u001a\u00020\u0015H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00060\u0012j\u0002`\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/zui/notes/data/source/db/converter/olddata/OldNotesHandler;", "Ljava/lang/Runnable;", "context", "Landroid/content/Context;", "mInfo", "Lcom/zui/notes/data/entity/Note;", "oldId", "", "oldDbRepository", "Lcom/zui/notes/data/repository/OldDbRepository;", "dbRepository", "Lcom/zui/notes/data/repository/DbRepository;", "(Landroid/content/Context;Lcom/zui/notes/data/entity/Note;JLcom/zui/notes/data/repository/OldDbRepository;Lcom/zui/notes/data/repository/DbRepository;)V", "mJSONArray", "Lorg/json/JSONArray;", "oldImgFolder", "", "plainText", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "handleImage", "", "path", "handleText", "text", "handleTodo", "isChecked", "", "run", "Companion", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class OldNotesHandler implements Runnable {
    private static final String CHECK_BOX_END = "#check_end#";
    private static final String CHECK_BOX_START = "#check_start#";
    private static final String CHECK_BOX_TXT_END = "#check_txt_end#";
    private static final String CHECK_BOX_TXT_START = "#check_txt_start#";
    private static final String PIC_END = "#pic:end#";
    private static final String PIC_START = "#pic:start#";
    private final Context context;
    private final DbRepository dbRepository;
    private final Note mInfo;
    private JSONArray mJSONArray;
    private final OldDbRepository oldDbRepository;
    private final long oldId;
    private String oldImgFolder;
    private final StringBuilder plainText;

    public OldNotesHandler(Context context, Note mInfo, long j, OldDbRepository oldDbRepository, DbRepository dbRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mInfo, "mInfo");
        Intrinsics.checkNotNullParameter(oldDbRepository, "oldDbRepository");
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        this.context = context;
        this.mInfo = mInfo;
        this.oldId = j;
        this.oldDbRepository = oldDbRepository;
        this.dbRepository = dbRepository;
        this.plainText = new StringBuilder();
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0128  */
    /* JADX WARN: Code duplicated, block: B:47:0x0124 A[SYNTHETIC] */
    @Override // java.lang.Runnable
    public void run() {
        int i;
        int iIndexOf$default;
        int i2;
        int iIndexOf$default2;
        String strSubstring;
        String data = this.mInfo.getData();
        this.mJSONArray = new JSONArray();
        while (true) {
            String str = data;
            if (!(str.length() > 0)) {
                break;
            }
            if (StringsKt.startsWith$default(data, PIC_START, false, 2, (Object) null) && StringsKt.contains$default((CharSequence) str, (CharSequence) PIC_END, false, 2, (Object) null)) {
                strSubstring = data.substring(0, StringsKt.indexOf$default((CharSequence) str, PIC_END, 0, false, 6, (Object) null) + 9);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                String strSubstring2 = StringsKt.replace$default(strSubstring, "-", "/", false, 4, (Object) null).substring(11, strSubstring.length() - 9);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                handleImage(this.context, strSubstring2);
            } else if (StringsKt.startsWith$default(data, CHECK_BOX_START, false, 2, (Object) null) && StringsKt.contains$default((CharSequence) str, (CharSequence) CHECK_BOX_END, false, 2, (Object) null)) {
                String strSubstring3 = data.substring(StringsKt.indexOf$default((CharSequence) str, CHECK_BOX_START, 0, false, 6, (Object) null) + 13, StringsKt.indexOf$default((CharSequence) str, CHECK_BOX_END, 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                boolean z = Boolean.parseBoolean(strSubstring3);
                String strSubstring4 = data.substring(StringsKt.indexOf$default((CharSequence) str, CHECK_BOX_START, 0, false, 6, (Object) null), StringsKt.indexOf$default((CharSequence) str, CHECK_BOX_TXT_END, 0, false, 6, (Object) null) + 15);
                Intrinsics.checkNotNullExpressionValue(strSubstring4, "this as java.lang.String…ing(startIndex, endIndex)");
                String strSubstring5 = data.substring(StringsKt.indexOf$default((CharSequence) str, CHECK_BOX_TXT_START, 0, false, 6, (Object) null) + 17, StringsKt.indexOf$default((CharSequence) str, CHECK_BOX_TXT_END, 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring5, "this as java.lang.String…ing(startIndex, endIndex)");
                handleTodo(z, strSubstring5);
                strSubstring = strSubstring4;
            } else {
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) PIC_START, false, 2, (Object) null) && StringsKt.contains$default((CharSequence) str, (CharSequence) PIC_END, false, 2, (Object) null)) {
                    i = -1;
                    iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, PIC_START, 0, false, 6, (Object) null);
                } else {
                    i = -1;
                    iIndexOf$default = -1;
                }
                if (StringsKt.contains$default((CharSequence) str, (CharSequence) CHECK_BOX_START, false, 2, (Object) null) && StringsKt.contains$default((CharSequence) str, (CharSequence) CHECK_BOX_END, false, 2, (Object) null)) {
                    i2 = iIndexOf$default;
                    if (i2 > StringsKt.indexOf$default((CharSequence) str, CHECK_BOX_START, 0, false, 6, (Object) null) || i2 == i) {
                        iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str, CHECK_BOX_START, 0, false, 6, (Object) null);
                    }
                    if (iIndexOf$default2 == i) {
                        handleText(data);
                        break;
                    } else {
                        strSubstring = data.substring(0, iIndexOf$default2);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                        handleText(strSubstring);
                    }
                } else {
                    i2 = iIndexOf$default;
                }
                iIndexOf$default2 = i2;
                if (iIndexOf$default2 == i) {
                    handleText(data);
                    break;
                } else {
                    strSubstring = data.substring(0, iIndexOf$default2);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                    handleText(strSubstring);
                }
            }
            if (strSubstring.length() == 0) {
                Logger.e("subText.length() <= 0");
                break;
            } else {
                data = data.substring(strSubstring.length());
                Intrinsics.checkNotNullExpressionValue(data, "this as java.lang.String).substring(startIndex)");
            }
        }
        FileHelper.deleteDirectory(this.oldImgFolder);
        this.mInfo.setData(String.valueOf(this.mJSONArray));
        Note note = this.mInfo;
        String string = this.plainText.toString();
        Intrinsics.checkNotNullExpressionValue(string, "plainText.toString()");
        note.setPlain(string);
        this.dbRepository.insertAll(this.mInfo);
        this.oldDbRepository.deleteById(this.oldId + "");
    }

    private final void handleImage(Context context, String path) {
        String str = ConvertContract.TU_YA_NAME;
        boolean zContains$default = StringsKt.contains$default((CharSequence) path, (CharSequence) ConvertContract.TU_YA_NAME, false, 2, (Object) null);
        String oldFilePath = OldNoteHelper.INSTANCE.getOldFilePath(context, path);
        if (this.oldImgFolder == null) {
            String strSubstring = oldFilePath.substring(0, StringsKt.lastIndexOf$default((CharSequence) oldFilePath, "/", 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            this.oldImgFolder = strSubstring;
        }
        StringBuilder sb = new StringBuilder();
        if (!zContains$default) {
            str = "";
        }
        String string = sb.append(str).append(ImageNameGenerator.generate(context)).toString();
        if (FileHelper.copyFile(oldFilePath, DataUtil.INSTANCE.getImageAbsolutePath(context, string, this.mInfo.getImgFolder()))) {
            Logger.d("copy img success");
            if (TextUtils.isEmpty(this.mInfo.getFirstImg())) {
                this.mInfo.setFirstImg(string);
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", zContains$default ? 4 : 1);
                jSONObject.put("name", string);
                jSONObject.put("folder", this.mInfo.getImgFolder());
                jSONObject.put("width", 0);
                jSONObject.put("height", 0);
                JSONArray jSONArray = this.mJSONArray;
                Intrinsics.checkNotNull(jSONArray);
                jSONArray.put(jSONObject);
            } catch (JSONException e) {
                Logger.e("handleImage error :: " + e.getMessage());
            }
        }
    }

    private final void handleTodo(boolean isChecked, String text) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 2);
            jSONObject.put("check", isChecked);
            jSONObject.put("text", text + " \n");
            JSONArray jSONArray = this.mJSONArray;
            if (jSONArray != null) {
                jSONArray.put(jSONObject);
            }
            this.plainText.append(text);
            if (TextUtils.isEmpty(this.mInfo.getTitle())) {
                this.mInfo.setTitle(text);
            } else if (TextUtils.isEmpty(this.mInfo.getSummary())) {
                this.mInfo.setSummary(text);
            }
        } catch (JSONException e) {
            Logger.e("handleTodo error :: " + e.getMessage());
        }
    }

    private final void handleText(String text) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 0);
            jSONObject.put("text", StringsKt.trimIndent("\n     " + text + "\n     \n     "));
            JSONArray jSONArray = this.mJSONArray;
            Intrinsics.checkNotNull(jSONArray);
            jSONArray.put(jSONObject);
            this.plainText.append(text);
            Object[] array = StringsKt.split$default((CharSequence) text, new String[]{Constants.NLINE_CHAR}, false, 0, 6, (Object) null).toArray(new String[0]);
            Intrinsics.checkNotNull(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            for (String str : (String[]) array) {
                if (TextUtils.isEmpty(this.mInfo.getTitle())) {
                    this.mInfo.setTitle(str);
                } else if (TextUtils.isEmpty(this.mInfo.getSummary())) {
                    this.mInfo.setSummary(str);
                }
                if (!TextUtils.isEmpty(this.mInfo.getTitle()) && !TextUtils.isEmpty(this.mInfo.getSummary())) {
                    return;
                }
            }
        } catch (JSONException e) {
            Logger.e("handleText error :: " + e.getMessage());
        }
    }
}
