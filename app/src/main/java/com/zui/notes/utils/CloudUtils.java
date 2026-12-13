package com.zui.notes.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CloudUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004J\u000e\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/zui/notes/utils/CloudUtils;", "", "()V", "COM_LENOVO_LEOS_CLOUD_SYNC", "", "RO_CONFIG_LGSI_GRAFFITINOTES_CLOUDSERVICE", "isPackageInstalled", "", "context", "Landroid/content/Context;", "pkgName", "isSupportCloud", "lib_utils_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CloudUtils {
    private static final String COM_LENOVO_LEOS_CLOUD_SYNC = "com.lenovo.leos.cloud.sync";
    public static final CloudUtils INSTANCE = new CloudUtils();
    private static final String RO_CONFIG_LGSI_GRAFFITINOTES_CLOUDSERVICE = "ro.config.lgsi.graffitinotes.cloudservice";

    private CloudUtils() {
    }

    public final boolean isSupportCloud(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (SystemProps.getBoolean$default(RO_CONFIG_LGSI_GRAFFITINOTES_CLOUDSERVICE, false, 2, null)) {
            return true;
        }
        return isPackageInstalled(context, "com.lenovo.leos.cloud.sync") && !DeviceUtils.isRegionRow();
    }

    public final boolean isPackageInstalled(Context context, String pkgName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        PackageInfo packageInfo = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                packageInfo = packageManager.getPackageInfo(pkgName, 0);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Logger.e(pkgName + " Name Not Found.");
        }
        return packageInfo != null;
    }
}
