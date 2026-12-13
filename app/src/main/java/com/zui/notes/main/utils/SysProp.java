package com.zui.notes.main.utils;

import com.zui.notes.utils.Logger;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class SysProp {
    private static final String TAG = "SysProp";
    private static final int ZUI_14 = 14;
    private static Method sysPropGet;
    private static Method sysPropSet;

    private SysProp() {
    }

    static {
        try {
            for (Method method : Class.forName("android.os.SystemProperties").getMethods()) {
                String name = method.getName();
                if (name.equalsIgnoreCase("get")) {
                    sysPropGet = method;
                } else if (name.equalsIgnoreCase("set")) {
                    sysPropSet = method;
                }
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static String get(String str, String str2) {
        try {
            return (String) sysPropGet.invoke(null, str, str2);
        } catch (IllegalAccessException e) {
            Logger.e("IllegalAccessException = " + e.getMessage());
            return str2;
        } catch (IllegalArgumentException e2) {
            Logger.e("IllegalArgumentException = " + e2.getMessage());
            return str2;
        } catch (InvocationTargetException e3) {
            Logger.e("InvocationTargetException = " + e3.getMessage());
            return str2;
        }
    }

    public static int get(String str, int i) {
        try {
            return Integer.valueOf((String) sysPropGet.invoke(null, str, i + "")).intValue();
        } catch (IllegalAccessException e) {
            Logger.e("IllegalAccessException = " + e.getMessage());
            return i;
        } catch (IllegalArgumentException e2) {
            Logger.e("IllegalArgumentException = " + e2.getMessage());
            return i;
        } catch (InvocationTargetException e3) {
            Logger.e("InvocationTargetException = " + e3.getMessage());
            return i;
        }
    }

    public static boolean get(String str, boolean z) {
        try {
            return Boolean.valueOf((String) sysPropGet.invoke(null, str, z + "")).booleanValue();
        } catch (IllegalAccessException e) {
            Logger.e("IllegalAccessException = " + e.getMessage());
            return z;
        } catch (IllegalArgumentException e2) {
            Logger.e("IllegalArgumentException = " + e2.getMessage());
            return z;
        } catch (InvocationTargetException e3) {
            Logger.e("InvocationTargetException = " + e3.getMessage());
            return z;
        }
    }

    public static void set(String str, String str2) {
        try {
            sysPropSet.invoke(null, str, str2);
        } catch (IllegalAccessException e) {
            Logger.e("IllegalAccessException = " + e.getMessage());
        } catch (IllegalArgumentException e2) {
            Logger.e("IllegalArgumentException = " + e2.getMessage());
        } catch (InvocationTargetException e3) {
            Logger.e("InvocationTargetException = " + e3.getMessage());
        }
    }
}
