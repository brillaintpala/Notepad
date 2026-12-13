package com.zui.notes.main.utils;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Environment;
import android.os.storage.StorageManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.zui.notes.main.common.global.ConfigManager;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.ui.MainApplication;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ModeNightUtils;
import com.zui.notes.utils.SystemProps;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import zui.platform.R;
import zui.util.CommonUtils;

/* JADX INFO: loaded from: classes2.dex */
public class DeviceUtils {
    private static final String RO_COM_ZUI_VERSION = "ro.com.zui.version";
    private static final String RO_CONFIG_ZUI_DEVICETYPE = "ro.config.zui.devicetype";
    private static final String RO_CONFIG_ZUI_REGION = "ro.config.zui.region";
    private static final String RO_CONFIG_ZUI_REGION_ROW = "row";
    private static final String RO_CONFIG_ZUK_OPERATOR = "ro.config.zuk.operator";
    private static final String RO_CONFIG_ZUK_OPERATOR_CMCC = "cmcc";
    private static final String RO_CONFIG_ZUK_REGION = "ro.config.zuk.region";
    private static final String RO_CONFIG_ZUK_REGION_ROW = "row";
    private static final String TAG = "DeviceUtils";
    private static final String ZUI_SDAC_CONFIG_TYPE = "zui_sdac_config_type";

    public static boolean canUseNetwork(Context context) {
        return ConfigManager.getInstance(context).getInternetAccess();
    }

    public static boolean canUseNetwork() {
        return ConfigManager.getInstance(MainApplication.getInstance().getApplicationContext()).getInternetAccess();
    }

    public static String getVersion(Context context) {
        if (context == null) {
            Logger.e("context is null");
            return "";
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            Logger.e("packageManager is null");
            return "";
        }
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            return packageInfo != null ? packageInfo.versionName : "";
        } catch (PackageManager.NameNotFoundException e) {
            Logger.e(e.getMessage());
            return "";
        }
    }

    public static int getVersionCode(Context context) {
        if (context == null) {
            Logger.e("context is null");
            return 0;
        }
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            Logger.e("packageManager is null");
            return 0;
        }
        try {
            PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
            return 0;
        } catch (PackageManager.NameNotFoundException e) {
            Logger.e(e.getMessage());
            return 0;
        }
    }

    public static boolean isExternalStorageDirectoryOutSd(Context context) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        Logger.d("isExternalStorageDirectoryOutSd: defaultPath : " + externalStorageDirectory);
        StorageManager storageManager = (StorageManager) context.getSystemService("storage");
        if (storageManager == null) {
            Logger.e("StorageManager is null");
            return false;
        }
        try {
            Class<?> cls = Class.forName("android.os.storage.VolumeInfo");
            Class<?> cls2 = Class.forName("android.os.storage.DiskInfo");
            Method method = storageManager.getClass().getMethod("getVolumes", new Class[0]);
            Method method2 = cls.getMethod("getPath", new Class[0]);
            Method method3 = cls.getMethod("getDisk", new Class[0]);
            Method method4 = cls2.getMethod("isSd", new Class[0]);
            List list = (List) method.invoke(storageManager, new Object[0]);
            if (list == null) {
                return false;
            }
            for (int i = 0; i < list.size(); i++) {
                Object obj = list.get(i);
                File file = (File) method2.invoke(obj, new Object[0]);
                if (file != null) {
                    String path = file.getPath();
                    Object objInvoke = method3.invoke(obj, new Object[0]);
                    if (objInvoke != null && ((Boolean) method4.invoke(objInvoke, new Object[0])).booleanValue() && path.equals(externalStorageDirectory.getPath())) {
                        return true;
                    }
                }
            }
            return false;
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static String getSystemProperty(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getMethod("get", String.class).invoke(cls, str);
        } catch (Exception e) {
            Logger.d("getSystemProperty Exception: " + e.getMessage());
            return null;
        }
    }

    public static boolean isLtePad() {
        String systemProperty = getSystemProperty("ro.config.zui.devicetype");
        if (systemProperty == null) {
            return false;
        }
        Logger.d("isLtePad :: deviceType = " + systemProperty);
        return systemProperty.equals("PAD_WITH_SIM");
    }

    public static boolean isWifiPad() {
        String systemProperty = getSystemProperty("ro.config.zui.devicetype");
        if (systemProperty == null) {
            return false;
        }
        Logger.d("isWifiPad :: deviceType = " + systemProperty);
        return systemProperty.equals("PAD");
    }

    public static void printScreenInfo(Activity activity) {
        String str;
        Configuration configuration = activity.getResources().getConfiguration();
        if (configuration != null) {
            int i = configuration.screenWidthDp;
            int i2 = configuration.screenHeightDp;
            int i3 = configuration.orientation;
            if (i3 != 1) {
                str = i3 != 2 ? "" : "land";
            } else {
                str = "port";
            }
            DisplayMetrics displayMetrics = activity.getResources().getDisplayMetrics();
            Logger.d("printScreenInfo :: Physical size: w" + displayMetrics.widthPixels + "xh" + displayMetrics.heightPixels);
            Logger.d(String.format("printScreenInfo :: Current screen: values-w%1$ddp-h%2$ddp-%3$s , inMultiWindowMode = %4$s", Integer.valueOf(i), Integer.valueOf(i2), str, Boolean.valueOf(activity.isInMultiWindowMode())));
        }
    }

    public static boolean isQOrLater() {
        return Build.VERSION.SDK_INT >= 29;
    }

    public static boolean isNOrLater() {
        return Build.VERSION.SDK_INT >= 24;
    }

    public static boolean isOrientationLand(Activity activity) {
        if (activity == null) {
            Logger.e("activity is null");
            return false;
        }
        if (isPad()) {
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
        if (isNOrLater()) {
            if ((rotation != 1 && rotation != 3) || activity.isInMultiWindowMode()) {
                return false;
            }
        } else if (rotation != 1 && rotation != 3) {
            return false;
        }
        return true;
    }

    public static boolean isOrientationLand2(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    public static void setLandTheme(Activity activity) {
        if (isOrientationLand(activity)) {
            activity.setTheme(R.style.Theme_Zui_Horizontal);
        } else {
            activity.setTheme(R.style.Theme_Zui);
        }
    }

    public static boolean isPad() {
        return CommonUtils.isPadProduct();
    }

    public static boolean isPhone() {
        return !CommonUtils.isPadProduct();
    }

    public static boolean isPCMode() {
        return CommonUtils.isPCMode();
    }

    public static String getZuiVersion() {
        return CommonUtils.getSystemProperties("ro.com.zui.version");
    }

    public static void isFlagKeepScreenOn(Activity activity, Boolean bool) {
        if (bool.booleanValue()) {
            activity.getWindow().addFlags(128);
        } else {
            activity.getWindow().clearFlags(128);
        }
    }

    public static boolean isPhoneLandMultiWindow(Activity activity) {
        Logger.d("isInMultiWindowMode: " + activity.isInMultiWindowMode() + " isPhone: " + isPhone() + " isLandMode: " + isOrientationLand2(activity));
        return activity.isInMultiWindowMode() && isPhone() && isOrientationLand2(activity);
    }

    public static boolean isRegionRow() {
        String systemProperty = getSystemProperty("ro.config.zui.region");
        Logger.d("isRegionRow: region is " + systemProperty);
        if (TextUtils.isEmpty(systemProperty)) {
            return false;
        }
        return SystemProps.Values.RO_CONFIG_ZUI_REGION_ROW.equalsIgnoreCase(systemProperty);
    }

    public static void getAndroidScreenProperty(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            Logger.e("WindowManager is null");
            return;
        }
        Display defaultDisplay = windowManager.getDefaultDisplay();
        if (defaultDisplay == null) {
            Logger.e("defaultDisplay is null");
            return;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        float f = displayMetrics.density;
        int i3 = displayMetrics.densityDpi;
        Logger.d("屏幕宽度（像素）：" + i);
        Logger.d("屏幕高度（像素）：" + i2);
        Logger.d("屏幕密度（0.75 / 1.0 / 1.5）：" + f);
        Logger.d("屏幕密度dpi（120 / 160 / 240）：" + i3);
        Logger.d("屏幕宽度（dp）：" + ((int) (i / f)));
        Logger.d("屏幕高度（dp）：" + ((int) (i2 / f)));
    }

    public static boolean isNightMode() {
        Boolean bool = (Boolean) SPUtils.get(ApplicationContext.context, Constants.IS_CREATE_FROM_OFF_SCREEN, false);
        Logger.i("isFromOffScreen::: " + bool);
        boolean zIsModeNight = Boolean.TRUE.equals(bool) ? true : ModeNightUtils.isModeNight();
        Logger.i("modeNight::: " + zIsModeNight);
        return zIsModeNight;
    }

    public static boolean isLock(Context context) {
        boolean zIsDeviceLocked = ((KeyguardManager) context.getSystemService("keyguard")).isDeviceLocked();
        Logger.d("keyguardManager isLock = " + zIsDeviceLocked);
        return zIsDeviceLocked;
    }
}
