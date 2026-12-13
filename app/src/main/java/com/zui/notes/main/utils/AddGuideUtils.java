package com.zui.notes.main.utils;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.data.utils.DataUtil;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.converter.olddata.ThreadExecutor;
import com.zui.notes.main.ui.edit.spans.ImageSpan;
import com.zui.notes.sync.cloud.IDataSync;
import com.zui.notes.utils.IOUtils;
import com.zui.notes.utils.Logger;
import java.io.File;
import java.io.FileOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AddGuideUtils {
    private static final String HAS_BEAN_SAVED = "has_bean_saved";
    public static final AddGuideUtils INSTANCE = new AddGuideUtils();
    private static final String NOT_SAVED = "not_saved";
    private static final String SAVE = "save";

    public static void createGuideNotes(Context context, IDataSync iDataSync, DbRepository dbRepository) throws Throwable {
        if (Utils.getStringFromSharedPreferences(HAS_BEAN_SAVED, NOT_SAVED).equals(SAVE)) {
            return;
        }
        Note note = new Note(true);
        note.setTitle(context.getString(R.string.guide_title));
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.img_guide);
        if (TextUtils.isEmpty(note.getImgFolder())) {
            note.setImgFolder(DataUtil.INSTANCE.createFolder());
        }
        String strCreateImageName = DataUtil.INSTANCE.createImageName(context);
        String imageAbsolutePath = DataUtil.INSTANCE.getImageAbsolutePath(context, strCreateImageName, note.getImgFolder());
        ImageSpan imageSpan = new ImageSpan(bitmapDecodeResource);
        note.setFirstImg(strCreateImageName);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                File file = new File(imageAbsolutePath);
                if (!file.exists()) {
                    File parentFile = file.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    file.createNewFile();
                }
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                try {
                    bitmapDecodeResource.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream2);
                    fileOutputStream2.flush();
                    Logger.i("saveBitmap : image save success");
                    IOUtils.closeQuietly(fileOutputStream2);
                } catch (Exception e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    Logger.e("Exception:" + e);
                    IOUtils.closeQuietly(fileOutputStream);
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    IOUtils.closeQuietly(fileOutputStream);
                    throw th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            imageSpan.setPath(note.getImgFolder(), strCreateImageName);
            note.setData(convert2JsonArray(imageSpan).toString());
            note.setImgFiles(imageSpan.getFileName());
            updateNoteData(context, note, iDataSync, dbRepository);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static void updateNoteData(final Context context, final Note note, final IDataSync iDataSync, final DbRepository dbRepository) {
        iDataSync.doNotesUpdateModifyTimeError(note);
        ThreadExecutor.execute(new Runnable() { // from class: com.zui.notes.main.utils.AddGuideUtils$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                AddGuideUtils.lambda$updateNoteData$1(note, dbRepository, iDataSync, context);
            }
        });
    }

    static /* synthetic */ void lambda$updateNoteData$1(Note note, DbRepository dbRepository, final IDataSync iDataSync, final Context context) {
        note.setId(Long.valueOf(dbRepository.insert(note)));
        ThreadExecutor.runOnUiThread(new Runnable() { // from class: com.zui.notes.main.utils.AddGuideUtils$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                AddGuideUtils.lambda$updateNoteData$0(iDataSync, context);
            }
        });
    }

    static /* synthetic */ void lambda$updateNoteData$0(IDataSync iDataSync, Context context) {
        iDataSync.autoSync();
        context.sendBroadcast(new Intent("com.zui.notes.UPDATE_LIST"), "com.zui.notes.broadcast_PERMISSION");
        Utils.save2SharedPreferences(HAS_BEAN_SAVED, SAVE);
    }

    private static JSONArray convert2JsonArray(ImageSpan imageSpan) {
        JSONArray jSONArray = new JSONArray();
        if (imageSpan != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                String fileName = imageSpan.getFileName();
                String folder = imageSpan.getFolder();
                if (!TextUtils.isEmpty(fileName) && !TextUtils.isEmpty(folder)) {
                    jSONObject.put("type", 0);
                    jSONObject.put("text", Constants.NLINE_CHAR);
                    jSONArray.put(jSONObject);
                    jSONObject2.put("type", 1);
                    jSONObject2.put("name", imageSpan.getFileName());
                    jSONObject2.put("folder", imageSpan.getFolder());
                    jSONObject2.put("width", imageSpan.getDrawable().getIntrinsicWidth());
                    jSONObject2.put("height", imageSpan.getDrawable().getIntrinsicHeight());
                    jSONObject2.put("scale", imageSpan.isScaling());
                    jSONArray.put(jSONObject2);
                } else {
                    throw new IllegalStateException(("image name or folder can't be null. name " + fileName + ", folder " + folder).toString());
                }
            } catch (JSONException e) {
                Logger.e("Exception:" + e);
            }
        }
        return jSONArray;
    }
}
