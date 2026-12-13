package com.zui.notes.sync.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import com.zui.notes.utils.Logger;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CloudServiceHelper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0002J\u0014\u0010\u0011\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00072\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J\u001a\u0010\u0013\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0015\u001a\u00020\u0004H\u0002J\u0012\u0010\u0016\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u0012\u0010\u0017\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u0010H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\f\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/zui/notes/sync/utils/CloudServiceHelper;", "", "()V", "CLOUD_SERVICE_PACKAGE_NAME_LENOVO", "", "CLOUD_SERVICE_PACKAGE_NAME_ZUI", "URI_CLOUD_INTENT_LENOVO", "Landroid/net/Uri;", "kotlin.jvm.PlatformType", "URI_CLOUD_INTENT_ZUI", "URI_CLOUD_SERVICE_SYNC_STATUS_OBSERVER_LENOVO", "URI_CLOUD_SERVICE_SYNC_STATUS_OBSERVER_ZUI", "URI_CLOUD_SERVICE_SYNC_SWITCH_LENOVO", "URI_CLOUD_SERVICE_SYNC_SWITCH_ZUI", "getCloudServiceSyncIntentURI", "context", "Landroid/content/Context;", "getCloudServiceSyncStatus", "getCloudServiceSyncSwitch", "isCloudAvailable", "", "packageName", "isLenovoCloudAvailable", "isZUICloudAvailable", "jumpToCloudService", "", "lib_sync_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CloudServiceHelper {
    public static final String CLOUD_SERVICE_PACKAGE_NAME_LENOVO = "com.lenovo.leos.cloud.sync";
    public static final String CLOUD_SERVICE_PACKAGE_NAME_ZUI = "com.zui.cloudservice";
    public static final CloudServiceHelper INSTANCE = new CloudServiceHelper();
    private static final Uri URI_CLOUD_SERVICE_SYNC_SWITCH_ZUI = Uri.parse("content://com.zui.cloudservice.option/dialect_toggle/com.zui.notes");
    private static final Uri URI_CLOUD_SERVICE_SYNC_STATUS_OBSERVER_ZUI = Uri.parse("content://com.zui.cloudservice.option/dialect_toggle");
    private static final Uri URI_CLOUD_INTENT_ZUI = Uri.parse("lecloudsrv://ptn/backup_d_setting.do?entry=com.zui.notes");
    private static final Uri URI_CLOUD_SERVICE_SYNC_SWITCH_LENOVO = Uri.parse("content://com.lenovo.leos.cloud.sync.option/dialect_toggle/com.zui.notes");
    private static final Uri URI_CLOUD_SERVICE_SYNC_STATUS_OBSERVER_LENOVO = Uri.parse("content://com.lenovo.leos.cloud.sync.option/dialect_toggle");
    private static final Uri URI_CLOUD_INTENT_LENOVO = Uri.parse("lesync://ptn/backup_d_setting.do?entry=com.zui.notes");

    private CloudServiceHelper() {
    }

    @JvmStatic
    public static final void jumpToCloudService(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Intent intent = new Intent("android.intent.action.VIEW", INSTANCE.getCloudServiceSyncIntentURI(context));
            intent.addFlags(268435456);
            context.startActivity(intent);
        } catch (Exception e) {
            Logger.e("jumpToCloudService error :: " + e.getMessage());
        }
    }

    private final Uri getCloudServiceSyncIntentURI(Context context) {
        if (isLenovoCloudAvailable(context)) {
            return URI_CLOUD_INTENT_LENOVO;
        }
        if (isZUICloudAvailable(context)) {
            return URI_CLOUD_INTENT_ZUI;
        }
        return null;
    }

    @JvmStatic
    public static final Uri getCloudServiceSyncSwitch(Context context) {
        CloudServiceHelper cloudServiceHelper = INSTANCE;
        if (cloudServiceHelper.isLenovoCloudAvailable(context)) {
            return URI_CLOUD_SERVICE_SYNC_SWITCH_LENOVO;
        }
        if (cloudServiceHelper.isZUICloudAvailable(context)) {
            return URI_CLOUD_SERVICE_SYNC_SWITCH_ZUI;
        }
        return null;
    }

    @JvmStatic
    public static final Uri getCloudServiceSyncStatus(Context context) {
        CloudServiceHelper cloudServiceHelper = INSTANCE;
        if (cloudServiceHelper.isLenovoCloudAvailable(context)) {
            return URI_CLOUD_SERVICE_SYNC_STATUS_OBSERVER_LENOVO;
        }
        if (cloudServiceHelper.isZUICloudAvailable(context)) {
            return URI_CLOUD_SERVICE_SYNC_STATUS_OBSERVER_ZUI;
        }
        return null;
    }

    private final boolean isCloudAvailable(Context context, String packageName) {
        PackageManager packageManager;
        if (context != null) {
            try {
                packageManager = context.getPackageManager();
            } catch (PackageManager.NameNotFoundException unused) {
                Logger.e("Package name not found: " + packageName);
                return false;
            }
        } else {
            packageManager = null;
        }
        if (packageManager != null) {
            packageManager.getPackageInfo(packageName, 4);
        }
        return true;
    }

    private final boolean isLenovoCloudAvailable(Context context) {
        return isCloudAvailable(context, CLOUD_SERVICE_PACKAGE_NAME_LENOVO);
    }

    private final boolean isZUICloudAvailable(Context context) {
        return isCloudAvailable(context, CLOUD_SERVICE_PACKAGE_NAME_ZUI);
    }
}
