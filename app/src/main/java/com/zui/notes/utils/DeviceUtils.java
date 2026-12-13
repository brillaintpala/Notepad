package com.zui.notes.utils;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import zui.util.CommonUtils;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceUtils {
    private static final String RO_CONFIG_ZUI_DEVICE_TYPE = "ro.config.zui.devicetype";
    private static final String RO_CONFIG_ZUI_REGION = "ro.config.zui.region";
    private static final String RO_CONFIG_ZUI_REGION_ROW = "row";
    private static final String TAG = "DeviceUtils";
    private static String deleteUuid = "";
    private static boolean isVoicing = false;
    private static boolean mIsFullScreen = false;
    private static ArrayList<String> mUpdateFile = new ArrayList<>();
    private static ArrayList<String> mRecordAddDeleteUpdateUUID = new ArrayList<>();

    private DeviceUtils() {
    }

    public static int[] getScreenHW(Activity activity) {
        DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
        return new int[]{displayMetrics.heightPixels, displayMetrics.widthPixels};
    }

    public static boolean isOrientationLand(Activity activity) {
        if (activity == null) {
            Logger.e("activity is null");
            return false;
        }
        if (SystemProps.isPadProduct()) {
            return activity.getResources().getConfiguration().orientation == 2;
        }
        WindowManager windowManager = activity.getWindowManager();
        if (windowManager == null) {
            Logger.e("windowManager is null");
            return false;
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        if (defaultDisplay == null) {
            Logger.e("defaultDisplay is null");
            return false;
        }
        int rotation = defaultDisplay.getRotation();
        if (Build.VERSION.SDK_INT >= 24) {
            return (rotation == 1 || rotation == 3) && !activity.isInMultiWindowMode();
        }
        return rotation == 1 || rotation == 3;
    }

    public static boolean isOrientationLand2(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    public static void isFlagKeepScreenOn(Activity activity, Boolean bool) {
        if (bool.booleanValue()) {
            activity.getWindow().addFlags(128);
        } else {
            activity.getWindow().clearFlags(128);
        }
    }

    public static boolean isPhoneLandMultiWindow(Activity activity) {
        boolean zIsPhone = SystemProps.isPhone();
        Logger.d("isInMultiWindowMode: " + activity.isInMultiWindowMode() + " isPhone: " + zIsPhone + " isLandMode: " + isOrientationLand2(activity));
        return activity.isInMultiWindowMode() && zIsPhone && isOrientationLand2(activity);
    }

    public static boolean isQOrLater() {
        return Build.VERSION.SDK_INT >= 29;
    }

    public static boolean isWifiPad() {
        String systemProperty = getSystemProperty("ro.config.zui.devicetype");
        if (systemProperty == null) {
            return false;
        }
        Logger.d("isWifiPad:: deviceType: " + systemProperty);
        return systemProperty.equals("PAD");
    }

    public static boolean isPhone() {
        return !CommonUtils.isPadProduct();
    }

    public static String getSystemProperty(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            Logger.e("getSystemProperty Exception: " + e.getMessage());
            return null;
        }
    }

    public static boolean isRegionRow() {
        String systemProperty = getSystemProperty("ro.config.zui.region");
        Logger.d("isRegionRow: region is " + systemProperty);
        if (TextUtils.isEmpty(systemProperty)) {
            return false;
        }
        return "row".equalsIgnoreCase(systemProperty);
    }

    public static void setIsVoicing(boolean z) {
        isVoicing = z;
    }

    public static boolean isVoicing() {
        return isVoicing;
    }

    public static void setIsFullScreen(boolean z) {
        mIsFullScreen = z;
    }

    public static boolean getIsFullScreen() {
        return mIsFullScreen;
    }

    public static void setDeleteUuid(String str) {
        deleteUuid = str;
    }

    public static String getDeleteUuid() {
        return deleteUuid;
    }

    public static void addUpdateFile(String str) {
        String fileName = getFileName(str);
        if (fileName == null || mUpdateFile.contains(fileName)) {
            return;
        }
        Logger.d("addUpdateFile fileName :: " + fileName);
        mUpdateFile.add(fileName);
    }

    public static ArrayList<String> getUpdateFile() {
        return mUpdateFile;
    }

    public static void removeUpdateFile(int i) {
        mUpdateFile.remove(i);
    }

    private static String getFileName(String str) {
        String[] strArrSplit;
        String[] strArrSplit2 = str.split("/");
        if (strArrSplit2 == null || strArrSplit2.length <= 0 || (strArrSplit = strArrSplit2[strArrSplit2.length - 1].split("\\.")) == null || strArrSplit.length <= 0 || !TextUtils.equals(strArrSplit[1], "jpg")) {
            return null;
        }
        if (strArrSplit[0].contains("nightsmall")) {
            return strArrSplit[0].replace("nightsmall", "");
        }
        if (strArrSplit[0].contains(com.zui.notes.main.common.global.Constants.CANVAS_NIGHT_NAME)) {
            return strArrSplit[0].replace(com.zui.notes.main.common.global.Constants.CANVAS_NIGHT_NAME, "");
        }
        if (strArrSplit[0].contains("small")) {
            return strArrSplit[0].replace("small", "");
        }
        return strArrSplit[0];
    }

    public static void dateClear() {
        if (mRecordAddDeleteUpdateUUID.size() > 0) {
            mRecordAddDeleteUpdateUUID.clear();
        }
    }

    public static void setRecordAddDeleteUpdateUUID(String str) {
        Logger.d("setRecordAddDeleteUpdateUUID uuid :: " + str);
        if (mRecordAddDeleteUpdateUUID.contains(str)) {
            return;
        }
        mRecordAddDeleteUpdateUUID.add(str);
    }

    public static ArrayList getRecordAddDeleteUpdateUUID() {
        return mRecordAddDeleteUpdateUUID;
    }
}
