package com.zui.notes.utils;

import android.content.Context;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SystemProps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u001f B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0007J\u001a\u0010\n\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u000bH\u0007J\b\u0010\f\u001a\u00020\u0007H\u0007J\u001a\u0010\r\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u000eH\u0007J\b\u0010\u000f\u001a\u00020\u0007H\u0007J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\b\u0010\u0013\u001a\u00020\u000bH\u0007J\b\u0010\u0014\u001a\u00020\u000bH\u0007J\u0012\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0007J\u0010\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\b\u0010\u0017\u001a\u00020\u000bH\u0007J\b\u0010\u0018\u001a\u00020\u000bH\u0007J\b\u0010\u0019\u001a\u00020\u000bH\u0007J\b\u0010\u001a\u001a\u00020\u000bH\u0007J\b\u0010\u001b\u001a\u00020\u000bH\u0007J\u0018\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u0007H\u0007R \u0010\u0003\u001a\u0012\u0012\u0002\b\u0003 \u0005*\b\u0012\u0002\b\u0003\u0018\u00010\u00040\u00048\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/zui/notes/utils/SystemProps;", "", "()V", "clazz", "Ljava/lang/Class;", "kotlin.jvm.PlatformType", "get", "", "key", "def", "getBoolean", "", "getGsn", "getInt", "", "getZuiVersion", "isLand", "context", "Landroid/content/Context;", "isLtePad", "isPCMode", "isPCModeNew", "isPad", "isPadProduct", "isPhone", "isSupportMonet", "isWifiPad", "isZuiRow", "set", "", "value", "Keys", "Values", "lib_utils_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SystemProps {
    public static final SystemProps INSTANCE = new SystemProps();
    private static final Class<?> clazz = Class.forName("android.os.SystemProperties");

    private SystemProps() {
    }

    /* JADX INFO: compiled from: SystemProps.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/zui/notes/utils/SystemProps$Keys;", "", "()V", "PERSIST_SYS_ZUI_PCMODE", "", "PROP_PC_MODE_FLAG", "RO_COM_ZUI_VERSION", "RO_CONFIG_ZUI_DEVICETYPE", "RO_CONFIG_ZUI_REGION", "RO_ODM_LENOVO_GSN", "RO_VENDOR_LENOVO_CAP_PEN_INFO", "lib_utils_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Keys {
        public static final Keys INSTANCE = new Keys();
        public static final String PERSIST_SYS_ZUI_PCMODE = "persist.sys.zui.pcmode";
        public static final String PROP_PC_MODE_FLAG = "zui_pc_mode";
        public static final String RO_COM_ZUI_VERSION = "ro.com.zui.version";
        public static final String RO_CONFIG_ZUI_DEVICETYPE = "ro.config.zui.devicetype";
        public static final String RO_CONFIG_ZUI_REGION = "ro.config.zui.region";
        public static final String RO_ODM_LENOVO_GSN = "ro.odm.lenovo.gsn";
        public static final String RO_VENDOR_LENOVO_CAP_PEN_INFO = "ro.vendor.lenovo.cap_pen_info";

        private Keys() {
        }
    }

    /* JADX INFO: compiled from: SystemProps.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/zui/notes/utils/SystemProps$Values;", "", "()V", "RO_CONFIG_ZUI_REGION_ROW", "", "lib_utils_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Values {
        public static final Values INSTANCE = new Values();
        public static final String RO_CONFIG_ZUI_REGION_ROW = "row";

        private Values() {
        }
    }

    public static /* synthetic */ String get$default(String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = "";
        }
        return get(str, str2);
    }

    @JvmStatic
    public static final String get(String key, String def) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Object objInvoke = clazz.getDeclaredMethod("get", String.class, String.class).invoke(null, key, def);
            if (objInvoke != null) {
                return (String) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        } catch (Exception e) {
            Logger.e("SystemProps get err : " + e.getMessage());
            return "";
        }
    }

    @JvmStatic
    public static final void set(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        try {
            clazz.getDeclaredMethod("set", String.class, String.class).invoke(null, key, value);
        } catch (Exception e) {
            Logger.e("SystemProps set err : " + e.getMessage());
        }
    }

    public static /* synthetic */ int getInt$default(String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return getInt(str, i);
    }

    @JvmStatic
    public static final int getInt(String key, int def) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Object objInvoke = clazz.getDeclaredMethod("getInt", String.class, Integer.TYPE).invoke(null, key, Integer.valueOf(def));
            if (objInvoke != null) {
                return ((Integer) objInvoke).intValue();
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        } catch (Exception e) {
            Logger.e("SystemProps getInt err : " + e.getMessage());
            return 0;
        }
    }

    public static /* synthetic */ boolean getBoolean$default(String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return getBoolean(str, z);
    }

    @JvmStatic
    public static final boolean getBoolean(String key, boolean def) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Object objInvoke = clazz.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE).invoke(null, key, Boolean.valueOf(def));
            if (objInvoke != null) {
                return ((Boolean) objInvoke).booleanValue();
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        } catch (Exception e) {
            Logger.e("SystemProps getBoolean err : " + e.getMessage());
            return false;
        }
    }

    @JvmStatic
    public static final String getGsn() {
        return get$default(Keys.RO_ODM_LENOVO_GSN, null, 2, null);
    }

    @JvmStatic
    public static final boolean isSupportMonet() {
        return Intrinsics.areEqual("monet", get(Keys.RO_VENDOR_LENOVO_CAP_PEN_INFO, ""));
    }

    @JvmStatic
    public static final boolean isZuiRow() {
        return StringsKt.endsWith(Values.RO_CONFIG_ZUI_REGION_ROW, get$default(Keys.RO_CONFIG_ZUI_REGION, null, 2, null), true);
    }

    @JvmStatic
    public static final String getZuiVersion() {
        return get$default(Keys.RO_COM_ZUI_VERSION, null, 2, null);
    }

    @JvmStatic
    public static final boolean isPCModeNew(Context context) {
        if (context != null) {
            return Settings.System.getInt(context.getContentResolver(), Keys.PROP_PC_MODE_FLAG, -1) == 1;
        }
        Logger.w("isPCModeNew context is null,use old method");
        return isPCMode();
    }

    @JvmStatic
    public static final boolean isPCMode() {
        return StringsKt.contains$default((CharSequence) get$default(Keys.PERSIST_SYS_ZUI_PCMODE, null, 2, null), (CharSequence) "1", false, 2, (Object) null);
    }

    @JvmStatic
    public static final boolean isPadProduct() {
        String str = get$default(Keys.RO_CONFIG_ZUI_DEVICETYPE, null, 2, null);
        return StringsKt.contains$default((CharSequence) str, (CharSequence) "PAD", false, 2, (Object) null) || Intrinsics.areEqual("DISPLAY", str);
    }

    @JvmStatic
    public static final boolean isLtePad() {
        return Intrinsics.areEqual(get$default(Keys.RO_CONFIG_ZUI_DEVICETYPE, null, 2, null), "PAD_WITH_SIM");
    }

    @JvmStatic
    public static final boolean isWifiPad() {
        return Intrinsics.areEqual(get$default(Keys.RO_CONFIG_ZUI_DEVICETYPE, null, 2, null), "PAD");
    }

    @JvmStatic
    public static final boolean isPhone() {
        return !isPadProduct();
    }

    @JvmStatic
    public static final boolean isPad(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = (context.getResources().getConfiguration().screenLayout & 15) >= 3;
        Object systemService = context.getSystemService("window");
        Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        double d = 2;
        return z || Math.sqrt(Math.pow((double) (((float) displayMetrics.widthPixels) / displayMetrics.xdpi), d) + Math.pow((double) (((float) displayMetrics.heightPixels) / displayMetrics.ydpi), d)) >= 7.0d;
    }

    @JvmStatic
    public static final boolean isLand(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getConfiguration().orientation == 2;
    }
}
