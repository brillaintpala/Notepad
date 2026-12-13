package com.zui.notes.main.ui;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ClipData;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.DragEvent;
import androidx.core.app.NotificationCompat;
import com.zui.notes.data.entity.Note;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.data.utils.DataUtil;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.ConfigManager;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.ui.edit.spans.ImageSpan;
import com.zui.notes.main.ui.edit.spans.helper.SaveImage;
import com.zui.notes.main.ui.viewmodel.OnePxModel;
import com.zui.notes.main.utils.ImageUtils;
import com.zui.notes.main.widget.widget.NotesListWidgetDeal;
import com.zui.notes.utils.LiveDataBus;
import com.zui.notes.utils.Logger;
import java.io.File;
import java.io.FileNotFoundException;
import javax.inject.Inject;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class OnePxService extends Hilt_OnePxService {

    @Inject
    public DbRepository dbRepository;
    private OnePxModel onePxModel;
    private final JSONArray jsonArray = new JSONArray();
    private final StringBuilder contentBuffer = new StringBuilder();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // com.zui.notes.main.ui.Hilt_OnePxService, android.app.Service
    public void onCreate() {
        super.onCreate();
        this.onePxModel = new OnePxModel(this.dbRepository);
        startForegroundShow();
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i) {
        super.onStart(intent, i);
        if (intent == null) {
            Logger.i("onStart intent is null");
            return;
        }
        String action = intent.getAction();
        Logger.i("onStart intent" + intent);
        if (Constants.ACTION_LENOVO_DRAF_ACTION.equals(action)) {
            quickCreateNotes(intent);
        }
        stopSelf();
    }

    private void startForegroundShow() {
        NotificationCompat.Builder builder;
        NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel("com.zui.notes", "Channel One", 4);
            notificationChannel.enableLights(true);
            notificationChannel.setShowBadge(true);
            notificationChannel.setLockscreenVisibility(1);
            notificationManager.createNotificationChannel(notificationChannel);
            builder = new NotificationCompat.Builder(this).setChannelId("com.zui.notes");
        } else {
            builder = new NotificationCompat.Builder(this);
        }
        builder.setContentTitle("This is Content Title").setContentText("This is Content Text").setWhen(System.currentTimeMillis()).setSmallIcon(R.mipmap.ic_launcher).setLargeIcon(BitmapFactory.decodeResource(getResources(), R.mipmap.ic_launcher)).build();
        startForeground(1, builder.build());
    }

    public void quickCreateNotes(Intent intent) {
        Bundle extras = intent.getExtras();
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
            LiveDataBus.getInstance(Constants.ACTION_SAVE_DATA).setValue(true);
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
            this.onePxModel.insertNote(note);
            Logger.d("createTextNote end");
            updateListAndWidget();
            return;
        }
        if (isImageType(mimeType)) {
            try {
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
                this.onePxModel.insertNote(note2);
                updateListAndWidget();
            } catch (Exception e3) {
                Logger.e("permission denial " + e3.getMessage());
            }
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

    private boolean isImageType(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("image/");
    }

    private void updateListAndWidget() {
        sendBroadcast(new Intent(Constants.ACTION_SCROLL_LIST_TO_HEAD));
        sendBroadcast(new Intent("com.zui.notes.UPDATE_LIST"), "com.zui.notes.broadcast_PERMISSION");
        NotesListWidgetDeal.sendNotesChangedBroadcast(this);
    }
}
