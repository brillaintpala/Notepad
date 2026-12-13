package com.zui.notes.data.utils;

import android.content.Context;
import android.os.Environment;
import android.text.TextUtils;
import com.zui.notes.common.utils.CommonPrefsUtils;
import com.zui.notes.data.entity.Note;
import com.zui.notes.main.memo.MemoAppDataUtils;
import com.zui.notes.utils.Logger;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.HttpUrl;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DataUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004J\u0010\u0010\u0007\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bJ\u0012\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0002J\u000e\u0010\u000f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u0010\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bJ\u001e\u0010\u0011\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004J\u001e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004J\u0018\u0010\u0014\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\u001a\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\u001b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u000e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0017\u001a\u00020\u0018¨\u0006\u001f"}, d2 = {"Lcom/zui/notes/data/utils/DataUtil;", "", "()V", "createFolder", "", "createIINKImgName", "head", "createIINKName", "createImageFile", "Ljava/io/File;", "context", "Landroid/content/Context;", "createImageName", "createUniqueFile", "folder", "createVoiceName", "getDefaultGraffitiAbsolutePath", "getGraffitiAbsolutePath", "img", "getImageAbsolutePath", "getImageFolderPath", "getNoteInfoJson", "Lorg/json/JSONObject;", "info", "Lcom/zui/notes/data/entity/Note;", "getOaidString", "getRootPath", "getTmpRootPath", "updateInfoFields", "", "updateVoiceInfoFields", "lib_data_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DataUtil {
    public static final DataUtil INSTANCE = new DataUtil();

    private DataUtil() {
    }

    public final void updateInfoFields(Note info) {
        JSONArray jSONArray;
        Intrinsics.checkNotNullParameter(info, "info");
        Logger.d("updateInfoFields: ");
        try {
            String data = info.getData();
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            if (data.length() == 0) {
                jSONArray = new JSONArray();
            } else {
                jSONArray = new JSONArray(data);
            }
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArray.get(i);
                if (obj instanceof JSONObject) {
                    int i2 = ((JSONObject) obj).getInt("type");
                    if (i2 == 1) {
                        String pic = ((JSONObject) obj).getString("name");
                        if (info.getFirstImg().length() == 0) {
                            Intrinsics.checkNotNullExpressionValue(pic, "pic");
                            info.setFirstImg(pic);
                        }
                        sb.append(pic).append(",");
                    }
                    if (i2 == 4) {
                        String pic2 = ((JSONObject) obj).getString("name");
                        if (info.getFirstImg().length() == 0) {
                            Intrinsics.checkNotNullExpressionValue(pic2, "pic");
                            info.setFirstImg(pic2);
                        }
                        sb.append(pic2).append(",");
                    }
                    if (i2 == 3) {
                        sb2.append(((JSONObject) obj).getString("name")).append(",");
                    }
                } else if (obj instanceof JSONArray) {
                    int length2 = ((JSONArray) obj).length();
                    for (int i3 = 0; i3 < length2; i3++) {
                        JSONObject jSONObject = ((JSONArray) obj).getJSONObject(i3);
                        if (jSONObject.getInt("type") == 1) {
                            String pic3 = jSONObject.getString("name");
                            if (info.getFirstImg().length() == 0) {
                                Intrinsics.checkNotNullExpressionValue(pic3, "pic");
                                info.setFirstImg(pic3);
                            }
                            sb.append(pic3).append(",");
                        }
                    }
                }
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "voiceFiles.toString()");
            info.setVoiceFiles(string);
            String string2 = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string2, "imgFiles.toString()");
            info.setImgFiles(string2);
        } catch (JSONException e) {
            Logger.e("updateInfoFields: update fields error : " + e.getMessage());
        }
    }

    public final void updateVoiceInfoFields(Note info) {
        JSONArray jSONArray;
        Intrinsics.checkNotNullParameter(info, "info");
        Logger.d("updateVoiceInfoFields: ");
        try {
            String data = info.getData();
            StringBuilder sb = new StringBuilder();
            if (data.length() == 0) {
                jSONArray = new JSONArray();
            } else {
                jSONArray = new JSONArray(data);
            }
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArray.get(i);
                if ((obj instanceof JSONObject) && ((JSONObject) obj).getInt("type") == 3) {
                    sb.append(((JSONObject) obj).getString("name")).append(",");
                }
            }
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "voiceFiles.toString()");
            info.setVoiceFiles(string);
        } catch (JSONException e) {
            Logger.e("updateInfoFields: update fields error : " + e.getMessage());
        }
    }

    public final JSONObject getNoteInfoJson(Note info) {
        Intrinsics.checkNotNullParameter(info, "info");
        JSONObject jSONObject = new JSONObject();
        try {
            if (TextUtils.isEmpty(info.getTitle())) {
                boolean z = true;
                if (info.getImgFiles().length() == 0) {
                    if (info.getVoiceFiles().length() != 0) {
                        z = false;
                    }
                    if (z && (TextUtils.isEmpty(info.getData()) || HttpUrl.PATH_SEGMENT_ENCODE_SET_URI.equals(info.getData()))) {
                        Logger.d("This node is empty");
                        return null;
                    }
                }
            }
            jSONObject.put(Note.Columns.CREATED_TIME, info.getCreatedTime());
            jSONObject.put(Note.Columns.MODIFIED_TIME, info.getModifiedTime());
            jSONObject.put("title", info.getTitle());
            jSONObject.put(Note.Columns.SUMMARY, info.getSummary());
            jSONObject.put(Note.Columns.PLAIN, info.getPlain());
            jSONObject.put("data", info.getData());
            jSONObject.put(Note.Columns.FIRST_IMG, info.getFirstImg());
            jSONObject.put("img_folder", info.getImgFolder());
            jSONObject.put(Note.Columns.IMG_FILES, info.getImgFiles());
            jSONObject.put(Note.Columns.VOICE_FILES, info.getVoiceFiles());
            jSONObject.put(Note.Columns.VOICE_FOLDER, info.getVoiceFolder());
            jSONObject.put(Note.Columns.NOTE_TYPE, info.getNoteType());
            jSONObject.put(Note.Columns.GRAFFITI_MODE, info.getGraffitiMode());
            jSONObject.put(Note.Columns.NOTE_PARM_INT_1, info.getNoteParmInt1());
            jSONObject.put(Note.Columns.NOTE_PARM_INT_2, info.getNoteParmInt2());
            jSONObject.put(Note.Columns.NOTE_PARM_INT_3, info.getNoteParmInt3());
            jSONObject.put(Note.Columns.NOTE_PARM_INT_4, info.getNoteParmInt4());
            jSONObject.put(Note.Columns.NOTE_PARM_INT_5, info.getNoteParmInt5());
            jSONObject.put(Note.Columns.NOTE_PARM_STRING_1, info.getNoteParmString1());
            jSONObject.put(Note.Columns.NOTE_PARM_STRING_2, info.getNoteParmString2());
            jSONObject.put(Note.Columns.NOTE_PARM_STRING_3, info.getNoteParmString3());
            jSONObject.put(Note.Columns.NOTE_PARM_STRING_4, info.getNoteParmString4());
            jSONObject.put(Note.Columns.NOTE_PARM_STRING_5, info.getNoteParmString5());
        } catch (JSONException e) {
            Logger.e("getNoteInfoJson: get note info json error : " + e.getMessage());
        }
        return jSONObject;
    }

    public final File createImageFile(Context context) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File fileCreateUniqueFile = createUniqueFile(externalFilesDir);
        if ((externalFilesDir == null || externalFilesDir.exists()) ? false : true) {
            Logger.i("mkdirs:" + externalFilesDir.mkdirs());
        }
        if ((externalFilesDir != null ? externalFilesDir.exists() : false) && fileCreateUniqueFile.createNewFile()) {
            return fileCreateUniqueFile;
        }
        return null;
    }

    private final File createUniqueFile(File folder) {
        return new File(folder + File.separator + new SimpleDateFormat("yyyy_MM_dd_HH_mm_ss", Locale.CHINA).format(new Date()) + ".jpg");
    }

    public final String createImageName(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return "img_" + getOaidString(context) + '_' + new SimpleDateFormat("yyyyMMdd_HHmmss_SSS", Locale.US).format(new Date()) + ".jpg";
    }

    public final String createVoiceName(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return "voice_" + getOaidString(context) + '_' + new SimpleDateFormat("yyyyMMdd_HHmmss_SSS", Locale.US).format(new Date()) + ".wav";
    }

    public final String createIINKName(String head) {
        return head + ".iink";
    }

    public final String createIINKImgName(String head) {
        Intrinsics.checkNotNullParameter(head, "head");
        return head + ".jpg";
    }

    public final String getRootPath(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getFilesDir().toString() + File.separator + MemoAppDataUtils.IMAGEPATH;
    }

    public final String getImageAbsolutePath(Context context, String img, String folder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(img, "img");
        Intrinsics.checkNotNullParameter(folder, "folder");
        return getRootPath(context) + File.separator + folder + File.separator + img;
    }

    public final String getImageFolderPath(Context context, String folder) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getRootPath(context) + File.separator + folder;
    }

    public final String createFolder() {
        return new StringBuilder().append(System.currentTimeMillis()).append((int) ((Math.random() * ((double) 90)) + ((double) 10))).toString();
    }

    private final String getTmpRootPath(Context context) {
        return context.getFilesDir().toString() + File.separator + "tmp";
    }

    public final String getDefaultGraffitiAbsolutePath(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getTmpRootPath(context) + File.separator + "default.iink";
    }

    public final String getGraffitiAbsolutePath(Context context, String img, String folder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(img, "img");
        Intrinsics.checkNotNullParameter(folder, "folder");
        return getRootPath(context) + File.separator + folder + File.separator + img;
    }

    public final String getOaidString(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CommonPrefsUtils companion = CommonPrefsUtils.INSTANCE.getInstance(context);
        String oaid = companion != null ? companion.getOaid() : null;
        Logger.d("OAID===" + oaid);
        return oaid == null ? "" : oaid;
    }
}
