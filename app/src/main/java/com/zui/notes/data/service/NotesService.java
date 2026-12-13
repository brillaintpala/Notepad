package com.zui.notes.data.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.data.repository.OldDbRepository;
import com.zui.notes.data.source.db.converter.olddata.OldNoteHelper;
import com.zui.notes.data.utils.DataUtil;
import com.zui.notes.utils.FileHelper;
import com.zui.notes.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import javax.inject.Inject;

/* JADX INFO: loaded from: classes2.dex */
public class NotesService extends Hilt_NotesService {
    public static final int ACTION_CONVERT_OLD_DATAS = 4;
    public static final int ACTION_DELETE_EXTRA_IMAGES = 1;
    public static final int ACTION_DELETE_IMAGE_FOLDERS = 2;
    public static final int ACTION_DELETE_VOICE_FOLDERS = 3;
    public static final int ACTION_INVALID = 0;
    public static final String ACTION_NAME = "action_name";
    public static final String ACTION_PARAM_IMAGE_FOLDER = "img_folder";
    public static final String ACTION_PARAM_IMAGE_FOLDERS = "img_folders";
    public static final String ACTION_PARAM_IMAGE_NAMES = "img_name";
    public static final String ACTION_PARAM_VOICE_FOLDERS = "voice_folders";
    public static final int ACTION_UPDATE_DATA_VERSION_2 = 5;
    public static final int ACTION_UPDATE_DATA_VERSION_3 = 6;
    private static final String TAG = "NotesService";
    private static final int notificationId = 9999;

    @Inject
    DbRepository dbRepository;
    private NotificationManager notificationManager;

    @Inject
    OldDbRepository oldDbRepository;

    @Override // com.zui.notes.data.service.Hilt_NotesService, android.app.IntentService, android.app.Service
    public void onCreate() {
        super.onCreate();
        startForeground();
    }

    private void startForeground() {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel = new NotificationChannel(getPackageName(), TAG, 3);
            NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
            this.notificationManager = notificationManager;
            notificationManager.createNotificationChannel(notificationChannel);
            startForeground(notificationId, new Notification.Builder(this, getPackageName()).build());
        }
    }

    @Override // android.app.IntentService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        NotificationManager notificationManager = this.notificationManager;
        if (notificationManager != null) {
            notificationManager.cancel(notificationId);
        }
    }

    public NotesService(String name) {
        super(name);
    }

    public NotesService() {
        this(TAG);
    }

    @Override // android.app.IntentService
    protected void onHandleIntent(Intent intent) {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null || !extras.containsKey(ACTION_NAME)) {
            return;
        }
        switch (extras.getInt(ACTION_NAME, 0)) {
            case 1:
                deleteExtraImages(extras);
                return;
            case 2:
                deleteImageFolders(extras);
                return;
            case 3:
                deleteVoiceFolders(extras);
                return;
            case 4:
                OldNoteHelper.INSTANCE.checkOldNotes(this, this.oldDbRepository, this.dbRepository);
                return;
            case 5:
                OldNoteHelper.INSTANCE.updateDbVersion2(this, this.dbRepository);
                return;
            case 6:
                OldNoteHelper.INSTANCE.updateDbVersion3(this, this.dbRepository);
                return;
            default:
                throw new IllegalArgumentException("invalid action " + extras.getInt(ACTION_NAME, 0));
        }
    }

    private void deleteExtraImages(Bundle bundle) {
        String string = bundle.getString("img_folder");
        ArrayList<String> stringArrayList = bundle.getStringArrayList(ACTION_PARAM_IMAGE_NAMES);
        if (stringArrayList == null || stringArrayList.size() <= 0) {
            return;
        }
        FileHelper.deleteExtraFile(DataUtil.INSTANCE.getImageFolderPath(this, string), stringArrayList);
    }

    private void deleteImageFolders(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList(ACTION_PARAM_IMAGE_FOLDERS);
        int i = 0;
        if (stringArrayList != null && stringArrayList.size() > 0) {
            Iterator<String> it = stringArrayList.iterator();
            while (it.hasNext()) {
                if (FileHelper.deleteDirectory(DataUtil.INSTANCE.getImageFolderPath(this, it.next()))) {
                    i++;
                }
            }
        }
        Logger.i("deleteImageFolders :: delete " + i + " folders successfully!");
    }

    private void deleteVoiceFolders(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList(ACTION_PARAM_VOICE_FOLDERS);
        int i = 0;
        if (stringArrayList != null && stringArrayList.size() > 0) {
            Iterator<String> it = stringArrayList.iterator();
            while (it.hasNext()) {
                if (FileHelper.deleteDirectory(DataUtil.INSTANCE.getImageFolderPath(this, it.next()))) {
                    i++;
                }
            }
        }
        Logger.i("deleteVoiceFolders :: delete " + i + " folders successfully!");
    }
}
