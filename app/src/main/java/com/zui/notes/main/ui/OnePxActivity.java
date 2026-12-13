package com.zui.notes.main.ui;

import android.content.ClipData;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;
import androidx.lifecycle.ViewModelProvider;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.utils.DataUtil;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.ConfigManager;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.ui.edit.spans.ImageSpan;
import com.zui.notes.main.ui.edit.spans.helper.SaveImage;
import com.zui.notes.main.ui.viewmodel.OnePxViewModel;
import com.zui.notes.main.utils.ImageUtils;
import com.zui.notes.utils.Logger;
import java.io.File;
import java.io.FileNotFoundException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class OnePxActivity extends Hilt_OnePxActivity {
    private OnePxViewModel onePxViewModel;
    private final JSONArray jsonArray = new JSONArray();
    private final StringBuilder contentBuffer = new StringBuilder();

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.onePxViewModel = (OnePxViewModel) new ViewModelProvider(this).get(OnePxViewModel.class);
        String action = getIntent().getAction();
        Logger.i("action: " + action);
        if (Constants.ACTION_LENOVO_DRAF_EVENT.equals(action)) {
            quickCreateNotes();
            finish();
        }
    }

    private boolean isImageType(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("image/");
    }

    public void quickCreateNotes() {
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            Logger.d("quickCreateNotes error: bundle is null");
            return;
        }
        DragEvent dragEvent = (DragEvent) extras.getParcelable("dragEvent");
        if (dragEvent == null) {
            Logger.d("quickCreateNotes error: dragEvent is null");
            return;
        }
        ClipData clipData = dragEvent.getClipData();
        Logger.d("quickCreate data : " + clipData);
        String mimeType = clipData.getDescription().getMimeType(0);
        Logger.d("quickCreate type : " + mimeType);
        ClipData.Item itemAt = clipData.getItemAt(0);
        Logger.d("quickCreate item : " + itemAt);
        if (itemAt == null) {
            return;
        }
        if ("text/plain".equals(mimeType) || "text/html".equals(mimeType)) {
            CharSequence text = itemAt.getText();
            Logger.d("quickCreate charSequence : " + ((Object) text));
            if (text == null) {
                return;
            }
            String strSubstring = text.toString() + (char) 8203;
            Note note = new Note(true);
            Logger.d("str: " + strSubstring);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", 0);
                jSONObject.put("text", text);
                this.contentBuffer.append(text);
                this.jsonArray.put(jSONObject);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            note.setSummary(strSubstring);
            Logger.d("jsonArray.toString(): " + this.jsonArray.toString());
            note.setData(this.jsonArray.toString());
            if (strSubstring.length() >= 20) {
                strSubstring = strSubstring.substring(0, 20);
            }
            Logger.d("title: " + strSubstring);
            note.setTitle(strSubstring);
            this.onePxViewModel.insertNote(note);
            Logger.d("createTextNote end");
            return;
        }
        if (isImageType(mimeType)) {
            DragAndDropPermissions dragAndDropPermissionsRequestDragAndDropPermissions = requestDragAndDropPermissions(dragEvent);
            Logger.d("quickCreateNote permission: " + dragAndDropPermissionsRequestDragAndDropPermissions);
            if (dragAndDropPermissionsRequestDragAndDropPermissions == null) {
                return;
            }
            Uri uri = itemAt.getUri();
            Logger.d("quickCreateNote uri: " + uri);
            if (uri == null) {
                return;
            }
            Note note2 = new Note(true);
            if (TextUtils.isEmpty(note2.getImgFolder())) {
                note2.setImgFolder(DataUtil.INSTANCE.createFolder());
            }
            File fileSaveImage = SaveImage.saveImage(this, uri, note2.getImgFolder());
            Logger.d("file: " + fileSaveImage);
            if (fileSaveImage == null) {
                return;
            }
            Bitmap bitmapDecodeSampledBitmapFromUri = null;
            try {
                bitmapDecodeSampledBitmapFromUri = ImageUtils.decodeSampledBitmapFromUri(this, uri, ImageUtils.getImageSpanMaxWidth(this, uri), false);
                Logger.d("bitmap: " + bitmapDecodeSampledBitmapFromUri);
            } catch (FileNotFoundException e2) {
                e2.printStackTrace();
            }
            String strCreateImageName = DataUtil.INSTANCE.createImageName(this);
            Logger.d("image: " + strCreateImageName);
            ImageSpan imageSpan = new ImageSpan(bitmapDecodeSampledBitmapFromUri);
            imageSpan.setSizeType(ConfigManager.getInstance(MainApplication.getInstance().getApplicationContext()).getImageSpanSizeType());
            imageSpan.setPath(note2.getImgFolder(), fileSaveImage.getName());
            note2.setFirstImg(strCreateImageName);
            note2.setData(convert2JsonArray(imageSpan).toString());
            note2.setImgFiles(imageSpan.getFileName());
            note2.setTitle(getString(R.string.no_title));
            this.onePxViewModel.insertNote(note2);
        }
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
