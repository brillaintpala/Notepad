package com.zui.notes.utils;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import androidx.core.content.FileProvider;
import java.io.File;

/* JADX INFO: loaded from: classes3.dex */
public class UriUtils {
    private UriUtils() {
    }

    public static Uri getUriFromPath(Context context, String str) {
        return FileProvider.getUriForFile(context, "com.zui.notes.fileprovider", new File(str));
    }

    public static Uri getCurImageUri(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return getUriFromPath(context, str);
        }
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Uri uriWithAppendedId = null;
        Cursor cursorQuery = context.getContentResolver().query(uri, null, "_data=?", new String[]{str}, null);
        if (cursorQuery != null && cursorQuery.moveToFirst()) {
            uriWithAppendedId = ContentUris.withAppendedId(uri, cursorQuery.getLong(cursorQuery.getColumnIndex("_id")));
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return uriWithAppendedId;
    }

    public static Uri getCurVoiceUri(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            return getUriFromPath(context, str);
        }
        Uri uri = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI;
        Uri uriWithAppendedId = null;
        Cursor cursorQuery = context.getContentResolver().query(uri, null, "_data=?", new String[]{str}, null);
        if (cursorQuery != null && cursorQuery.moveToFirst()) {
            uriWithAppendedId = ContentUris.withAppendedId(uri, cursorQuery.getLong(cursorQuery.getColumnIndex("_id")));
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        return uriWithAppendedId;
    }
}
