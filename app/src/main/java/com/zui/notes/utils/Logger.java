package com.zui.notes.utils;

import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.alibaba.android.arouter.utils.Consts;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0016\u001a\u00020\u0017H\u0007J\u0014\u0010\u0018\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004H\u0007J\u0014\u0010\u001b\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004H\u0007J\u001c\u0010\u001b\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001c\u001a\u00020\u001dH\u0007J\u0014\u0010\u001e\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004H\u0007J\u0014\u0010\u001f\u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004H\u0007J\u0014\u0010 \u001a\u00020\u00192\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u0011*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/zui/notes/utils/Logger;", "", "()V", "APP_TAG", "", "TYPE_ALL", "", "TYPE_D", "TYPE_E", "TYPE_I", "TYPE_USER", "TYPE_V", "TYPE_W", "VERSION_ENG", "VERSION_USER", "VERSION_USER_DEBUG", "packageName", "kotlin.jvm.PlatformType", RequestParameters.PREFIX, "getPrefix", "()Ljava/lang/String;", "type", "canLogUserVersion", "", "d", "", NotificationCompat.CATEGORY_MESSAGE, "e", "tr", "", "i", "v", "w", "lib_utils_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class Logger {
    private static final String APP_TAG = "Notes";
    private static final int TYPE_ALL = 31;
    private static final int TYPE_D = 2;
    private static final int TYPE_E = 16;
    private static final int TYPE_I = 4;
    private static final int TYPE_USER = 28;
    private static final int TYPE_V = 1;
    private static final int TYPE_W = 8;
    private static final String VERSION_ENG = "eng";
    private static final String VERSION_USER = "user";
    private static final String VERSION_USER_DEBUG = "userdebug";
    private static int type;
    public static final Logger INSTANCE = new Logger();
    private static final String packageName = Logger.class.getName();

    @JvmStatic
    public static final void d() {
        d$default(null, 1, null);
    }

    @JvmStatic
    public static final void e() {
        e$default(null, 1, null);
    }

    @JvmStatic
    public static final void e(Throwable tr) {
        Intrinsics.checkNotNullParameter(tr, "tr");
        e$default(null, tr, 1, null);
    }

    @JvmStatic
    public static final void i() {
        i$default(null, 1, null);
    }

    @JvmStatic
    public static final void v() {
        v$default(null, 1, null);
    }

    @JvmStatic
    public static final void w() {
        w$default(null, 1, null);
    }

    private Logger() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x004b, code lost:
    
        if (r1.equals(com.zui.notes.utils.Logger.VERSION_USER_DEBUG) == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        if (r1.equals(com.zui.notes.utils.Logger.VERSION_ENG) == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
    
        com.zui.notes.utils.Logger.type = 31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:?, code lost:
    
        return;
     */
    static {
        /*
            com.zui.notes.utils.Logger r0 = new com.zui.notes.utils.Logger
            r0.<init>()
            com.zui.notes.utils.Logger.INSTANCE = r0
            java.lang.Class<com.zui.notes.utils.Logger> r0 = com.zui.notes.utils.Logger.class
            java.lang.String r0 = r0.getName()
            com.zui.notes.utils.Logger.packageName = r0
            r0 = 31
            com.zui.notes.utils.Logger.type = r0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "Build.TYPE = "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r2 = android.os.Build.TYPE
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "Notes"
            android.util.Log.i(r2, r1)
            java.lang.String r1 = android.os.Build.TYPE
            if (r1 == 0) goto L68
            int r3 = r1.hashCode()
            r4 = 100574(0x188de, float:1.40934E-40)
            if (r3 == r4) goto L5c
            r4 = 3599307(0x36ebcb, float:5.043703E-39)
            if (r3 == r4) goto L4e
            r4 = 343691624(0x147c5168, float:1.2738803E-26)
            if (r3 == r4) goto L45
            goto L68
        L45:
            java.lang.String r3 = "userdebug"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L65
            goto L68
        L4e:
            java.lang.String r0 = "user"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L57
            goto L68
        L57:
            r0 = 8
            com.zui.notes.utils.Logger.type = r0
            goto L80
        L5c:
            java.lang.String r3 = "eng"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L65
            goto L68
        L65:
            com.zui.notes.utils.Logger.type = r0
            goto L80
        L68:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "unknown build type, type = "
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = android.os.Build.TYPE
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            android.util.Log.e(r2, r0)
        L80:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zui.notes.utils.Logger.<clinit>():void");
    }

    private final String getPrefix() {
        try {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            Intrinsics.checkNotNullExpressionValue(stackTrace, "Throwable().stackTrace");
            for (StackTraceElement stackTraceElement : stackTrace) {
                String className = stackTraceElement.getClassName();
                Intrinsics.checkNotNullExpressionValue(className, "it.className");
                String packageName2 = packageName;
                Intrinsics.checkNotNullExpressionValue(packageName2, "packageName");
                if (!StringsKt.startsWith$default(className, packageName2, false, 2, (Object) null)) {
                    String className2 = stackTraceElement.getClassName();
                    Intrinsics.checkNotNullExpressionValue(className2, "it.className");
                    return StringsKt.substringAfterLast$default(className2, Consts.DOT, (String) null, 2, (Object) null) + "::" + stackTraceElement.getMethodName() + '[' + stackTraceElement.getLineNumber() + ']';
                }
            }
            return "";
        } catch (Exception e) {
            Log.e("Notes", "log failed", e);
            return "";
        }
    }

    public static /* synthetic */ void v$default(String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        v(str);
    }

    @JvmStatic
    public static final void v(String msg) {
        int i = type;
        Logger logger = INSTANCE;
        if (Log.isLoggable("Notes", 2) || ((i & 1) != 0)) {
            Log.v("Notes", logger.getPrefix() + ' ' + msg);
        }
    }

    public static /* synthetic */ void d$default(String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        d(str);
    }

    @JvmStatic
    public static final void d(String msg) {
        int i = type;
        Logger logger = INSTANCE;
        if (((i & 2) != 0) || Log.isLoggable("Notes", 3)) {
            Log.d("Notes", logger.getPrefix() + ' ' + msg);
        }
    }

    public static /* synthetic */ void i$default(String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        i(str);
    }

    @JvmStatic
    public static final void i(String msg) {
        int i = type;
        Logger logger = INSTANCE;
        if (((i & 4) != 0) || Log.isLoggable("Notes", 4)) {
            Log.i("Notes", logger.getPrefix() + ' ' + msg);
        }
    }

    public static /* synthetic */ void w$default(String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        w(str);
    }

    @JvmStatic
    public static final void w(String msg) {
        int i = type;
        Logger logger = INSTANCE;
        if (((i & 8) != 0) || Log.isLoggable("Notes", 5)) {
            Log.w("Notes", logger.getPrefix() + ' ' + msg);
        }
    }

    public static /* synthetic */ void e$default(String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        e(str);
    }

    @JvmStatic
    public static final void e(String msg) {
        int i = type;
        Logger logger = INSTANCE;
        if (((i & 16) != 0) || Log.isLoggable("Notes", 6)) {
            Log.e("Notes", logger.getPrefix() + ' ' + msg);
        }
    }

    public static /* synthetic */ void e$default(String str, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        e(str, th);
    }

    @JvmStatic
    public static final void e(String msg, Throwable tr) {
        Intrinsics.checkNotNullParameter(tr, "tr");
        int i = type;
        Logger logger = INSTANCE;
        if (((i & 16) != 0) || Log.isLoggable("Notes", 6)) {
            Log.e("Notes", logger.getPrefix() + ' ' + msg, tr);
        }
    }

    @JvmStatic
    public static final boolean canLogUserVersion() {
        return type == 28;
    }
}
