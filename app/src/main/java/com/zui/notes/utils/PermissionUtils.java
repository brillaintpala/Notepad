package com.zui.notes.utils;

import android.accounts.AccountManager;
import android.app.Activity;
import android.os.Build;
import androidx.core.app.ActivityCompat;

/* JADX INFO: loaded from: classes3.dex */
public class PermissionUtils {
    public static String[] PERMISSIONS_STORAGE = {"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
    public static final int RECORD_AUDIO = 9;
    public static final int REQUEST_CALL_PHONE_CODE = 8;
    public static final int REQUEST_CODE_CHOOSE_ACCOUNT = 4;
    public static final int REQUEST_CTA_PERMISSION = 10;
    public static final int REQUEST_READ_CONTACTS_CODE = 1;
    public static final int REQUEST_READ_EXTERNAL_STORAGE_CODE = 2;
    public static final int REQUEST_READ_PHONE_STATE = 5;
    public static final int REQUEST_SETTINGS_PERMISSION = 11;
    public static final int REQUEST_WRITE_EXTERNAL_STORAGE_CODE = 3;
    public static final int REQUEST_WRITE_EXTERNAL_STORAGE_CODE_OPEN_CAMERA = 7;
    public static final int REQUEST_WRITE_EXTERNAL_STORAGE_CODE_SAVE_IMAGE = 6;
    private static final String TAG = "PermissionUtils";

    private PermissionUtils() {
    }

    public static boolean requestReadContactsPermission(Activity activity) {
        if (isPermissionGranted(activity, "android.permission.READ_CONTACTS")) {
            return false;
        }
        requestPermission(activity, "android.permission.READ_CONTACTS", 1);
        return true;
    }

    public static boolean requestReadStoragePermission(Activity activity) {
        if (isPermissionGranted(activity, "android.permission.READ_EXTERNAL_STORAGE")) {
            return false;
        }
        requestPermission(activity, "android.permission.READ_EXTERNAL_STORAGE", 2);
        return true;
    }

    public static boolean requestCallPhonePermission(Activity activity) {
        if (isPermissionGranted(activity, "android.permission.CALL_PHONE")) {
            return false;
        }
        Logger.d("request call phone permission");
        requestPermission(activity, "android.permission.CALL_PHONE", 8);
        return true;
    }

    public static boolean requestWriteStoragePermission(Activity activity) {
        if (isPermissionGranted(activity, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            return false;
        }
        requestPermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE", 3);
        return true;
    }

    public static boolean requestWriteStoragePermission(Activity activity, int i) {
        if (isPermissionGranted(activity, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            return false;
        }
        requestPermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE", i);
        return true;
    }

    public static boolean requestAudioPermission(Activity activity, int i) {
        if (isPermissionGranted(activity, "android.permission.RECORD_AUDIO")) {
            return false;
        }
        requestPermission(activity, "android.permission.RECORD_AUDIO", i);
        return true;
    }

    public static boolean requestImageCapturePermission(Activity activity, int i) {
        String[] strArr = {"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"};
        if (hasImageCapturePermission(activity)) {
            return false;
        }
        ActivityCompat.requestPermissions(activity, strArr, i);
        return true;
    }

    public static boolean hasImageCapturePermission(Activity activity) {
        return isPermissionsGranted(activity, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"});
    }

    private static void requestPermission(Activity activity, String str, int i) {
        ActivityCompat.requestPermissions(activity, new String[]{str}, i);
    }

    public static boolean requestAccountPermission(Activity activity, int i) {
        if (Build.VERSION.SDK_INT < 26) {
            return false;
        }
        activity.startActivityForResult(AccountManager.newChooseAccountIntent(null, null, new String[]{"com.lenovo.lsf.account"}, null, "com.zui.notes", null, null), i);
        return true;
    }

    public static boolean requestAccountPermission(Activity activity, int i, boolean z, String str) {
        if (z || Build.VERSION.SDK_INT < 26) {
            return false;
        }
        activity.startActivityForResult(AccountManager.newChooseAccountIntent(null, null, new String[]{"com.lenovo.lsf.account"}, null, str, null, null), i);
        return true;
    }

    public static boolean isPermissionGranted(Activity activity, String str) {
        return Build.VERSION.SDK_INT < 23 || ActivityCompat.checkSelfPermission(activity, str) == 0;
    }

    public static boolean isPermissionsGranted(Activity activity, String[] strArr) {
        for (String str : strArr) {
            if (!isPermissionGranted(activity, str)) {
                return false;
            }
        }
        return true;
    }

    public static boolean requestPhoneStatePermission(Activity activity) {
        if (isPermissionGranted(activity, "android.permission.READ_PHONE_STATE")) {
            return false;
        }
        requestPermission(activity, "android.permission.READ_PHONE_STATE", 5);
        return true;
    }

    public static void verifyStoragePermissions(Activity activity) {
        if (ActivityCompat.checkSelfPermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            ActivityCompat.requestPermissions(activity, PERMISSIONS_STORAGE, 3);
        }
    }
}
