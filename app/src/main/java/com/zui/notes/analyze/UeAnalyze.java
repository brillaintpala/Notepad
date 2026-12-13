package com.zui.notes.analyze;

import android.app.Application;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

/* JADX INFO: loaded from: classes2.dex */
public final class UeAnalyze {
    public static final String KEY_EVENT = "Event";
    public static final String KEY_EVENT_COUNT = "EventCount";
    public static final String KEY_TIMESTAMP = "timestamp";
    private static final String PROPERTY_BACKGROUND_DATA = "persist.sys.backgrounddata";
    private static final String TAG = "UserExperience";
    private static final String UE_APP_URI = "content://com.lenovo.ue.device.provider/app";
    private static final String UE_PLT_URI = "content://com.lenovo.ue.device.provider/platform";
    private static final String UE_SPL_URI = "content://com.lenovo.ue.device.provider/special";
    public static final int UE_SWITCH_FALSE = 0;
    public static final int UE_SWITCH_TRUE = 1;
    private static final String UE_URI = "content://com.lenovo.ue.device.provider";
    private static volatile boolean sDebugCount = false;
    private static int sEventCount = 0;
    private static Handler sHandler = null;
    private static HandlerThread sHandlerThread = null;
    private static volatile boolean sHasInit = false;
    private static volatile UeAnalyze sInstance;
    private static ContentResolver sResolver;

    public interface CallBack {
        void onResult(boolean z);
    }

    public enum DataType {
        APP,
        FW,
        SPL
    }

    private UeAnalyze() {
    }

    public static synchronized void init(Application application) {
        if (!sHasInit) {
            sEventCount = 0;
            sHasInit = true;
            sResolver = application.getContentResolver();
            HandlerThread handlerThread = new HandlerThread("onEvent");
            sHandlerThread = handlerThread;
            handlerThread.start();
            if (sHandlerThread.getLooper() != null) {
                sHandler = new Handler(sHandlerThread.getLooper());
            }
        }
    }

    public static UeAnalyze getInstance() {
        UeAnalyze ueAnalyze;
        synchronized (UeAnalyze.class) {
            if (!sHasInit) {
                throw new RuntimeException("UeAnalyze::Init::Invoke init(context) first!");
            }
            if (sInstance == null) {
                sInstance = new UeAnalyze();
            }
            ueAnalyze = sInstance;
        }
        return ueAnalyze;
    }

    public static int getUESwitch() {
        if (TextUtils.isEmpty(getSystemProps(PROPERTY_BACKGROUND_DATA, ""))) {
            return -1;
        }
        return getSystemPropsBoolean(PROPERTY_BACKGROUND_DATA, false) ? 1 : 0;
    }

    public static synchronized void openDebugCount() {
        sDebugCount = true;
    }

    private static String getSystemProps(String str, String str2) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Method method = cls.getMethod("get", String.class, String.class);
            method.setAccessible(true);
            return (String) method.invoke(cls, str, str2);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            e.printStackTrace();
            return str2;
        }
    }

    private static boolean getSystemPropsBoolean(String str, boolean z) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Method method = cls.getMethod("getBoolean", String.class, Boolean.TYPE);
            method.setAccessible(true);
            Boolean bool = (Boolean) method.invoke(cls, str, Boolean.valueOf(z));
            if (bool == null) {
                return false;
            }
            return bool.booleanValue();
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            e.printStackTrace();
            return z;
        }
    }

    public int getEventCount() {
        return sEventCount;
    }

    /* JADX INFO: renamed from: com.zui.notes.analyze.UeAnalyze$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$zui$notes$analyze$UeAnalyze$DataType;

        static {
            int[] iArr = new int[DataType.values().length];
            $SwitchMap$com$zui$notes$analyze$UeAnalyze$DataType = iArr;
            try {
                iArr[DataType.APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$zui$notes$analyze$UeAnalyze$DataType[DataType.FW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$zui$notes$analyze$UeAnalyze$DataType[DataType.SPL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private boolean onEventInner(DataType dataType, ContentValues contentValues) {
        String str;
        int i = AnonymousClass1.$SwitchMap$com$zui$notes$analyze$UeAnalyze$DataType[dataType.ordinal()];
        if (i == 1) {
            str = UE_APP_URI;
        } else if (i != 2) {
            str = i != 3 ? UE_URI : UE_SPL_URI;
        } else {
            str = UE_PLT_URI;
        }
        try {
            if (sDebugCount) {
                int i2 = sEventCount + 1;
                sEventCount = i2;
                contentValues.put(KEY_EVENT_COUNT, Integer.valueOf(i2));
            }
            if (!contentValues.containsKey(KEY_TIMESTAMP)) {
                contentValues.put(KEY_TIMESTAMP, Long.valueOf(System.currentTimeMillis()));
            }
            Log.d(TAG, "onEventInner value: " + contentValues);
            sResolver.insert(Uri.parse(str), contentValues);
            return true;
        } catch (IllegalArgumentException e) {
            Log.e(TAG, "no UE installed", e);
            return false;
        } catch (SecurityException e2) {
            Log.e(TAG, "no permission", e2);
            return false;
        }
    }

    public void onEvent(final DataType dataType, final ContentValues contentValues, final CallBack callBack) {
        sHandler.post(new Runnable() { // from class: com.zui.notes.analyze.UeAnalyze$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m94lambda$onEvent$0$comzuinotesanalyzeUeAnalyze(dataType, contentValues, callBack);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onEvent$0$com-zui-notes-analyze-UeAnalyze, reason: not valid java name */
    /* synthetic */ void m94lambda$onEvent$0$comzuinotesanalyzeUeAnalyze(DataType dataType, ContentValues contentValues, CallBack callBack) {
        boolean zOnEventInner = onEventInner(dataType, contentValues);
        if (callBack != null) {
            callBack.onResult(zOnEventInner);
        }
    }

    public void onEvent(DataType dataType, String str, Map<String, String> map, CallBack callBack) {
        final ContentValues contentValues = new ContentValues();
        contentValues.put(KEY_EVENT, str);
        map.forEach(new BiConsumer() { // from class: com.zui.notes.analyze.UeAnalyze$$ExternalSyntheticLambda1
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                contentValues.put((String) obj, (String) obj2);
            }
        });
        onEvent(dataType, contentValues, callBack);
    }

    public void onAppEvent(String str, Map<String, String> map, CallBack callBack) {
        onEvent(DataType.APP, str, map, callBack);
    }

    public void onAppEvent(String str, Map<String, String> map) {
        onAppEvent(str, map, null);
    }

    public void onAppEvent(String str) {
        onAppEvent(str, new HashMap(), null);
    }

    public void onFwEvent(String str, Map<String, String> map, CallBack callBack) {
        onEvent(DataType.FW, str, map, callBack);
    }

    public void onFwEvent(String str, Map<String, String> map) {
        onFwEvent(str, map, null);
    }

    public void onSpecialEvent(String str, Map<String, String> map, CallBack callBack) {
        onEvent(DataType.SPL, str, map, callBack);
    }

    public void onSpecialEvent(String str, Map<String, String> map) {
        onSpecialEvent(str, map, null);
    }

    public void destroy() {
        synchronized (UeAnalyze.class) {
            sHasInit = false;
            sEventCount = 0;
            sHandlerThread.quitSafely();
        }
    }
}
