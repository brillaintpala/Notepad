package com.zui.notes.main.utils;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.zui.notes.utils.SystemProps;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class SystemPropertiesUtil {
    private static final String TAG = "SystemPropertiesUtil";
    private static Class<?> mClassType;
    private static Method mGetMethod;

    private SystemPropertiesUtil() {
    }

    private static void init() {
        try {
            if (mClassType == null) {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                mClassType = cls;
                mGetMethod = cls.getDeclaredMethod("get", String.class);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String get(String str) {
        init();
        try {
            return (String) mGetMethod.invoke(mClassType, str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getSn() {
        String str = get(SystemProps.Keys.RO_ODM_LENOVO_GSN);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Log.e(TAG, "getSn: sn = " + str);
        return str;
    }

    public static int getStatusBarHeight(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static boolean isPrc() {
        String str = get(com.lenovo.api.stylusdraw.utils.SystemProps.Keys.RO_ODM_LENOVO_REGION);
        if (!str.equals("prc") && str.equals("unknow")) {
            return get(com.lenovo.api.stylusdraw.utils.SystemProps.Keys.RO_LENOVO_REGION).equals("prc");
        }
        return true;
    }
}
