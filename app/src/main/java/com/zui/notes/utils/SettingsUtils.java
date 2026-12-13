package com.zui.notes.utils;

import android.net.Uri;
import android.os.Bundle;
import com.zui.notes.main.utils.ApplicationContext;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SettingsUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0007J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0004H\u0007J\u0018\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/zui/notes/utils/SettingsUtils;", "", "()V", "PEN_SERVICE_URI", "", "setNoteEditContent", "", "key", "value", "", "setNoteFloatViewLocation", "setSecureSettings", "extras", "Landroid/os/Bundle;", "lib_utils_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class SettingsUtils {
    public static final SettingsUtils INSTANCE = new SettingsUtils();
    private static final String PEN_SERVICE_URI = "content://com.lenovo.penservice.provider";

    private SettingsUtils() {
    }

    @JvmStatic
    public static final void setNoteFloatViewLocation(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Bundle bundle = new Bundle();
        bundle.putString(key, value);
        setSecureSettings(key, bundle);
    }

    @JvmStatic
    public static final void setNoteEditContent(String key, int value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundle = new Bundle();
        bundle.putInt(key, value);
        setSecureSettings(key, bundle);
    }

    @JvmStatic
    public static final void setSecureSettings(String key, Bundle extras) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Bundle bundleCall = ApplicationContext.INSTANCE.getContext().getContentResolver().call(Uri.parse(PEN_SERVICE_URI), key, (String) null, extras);
        Logger.d("setSecureSettings extras = " + extras + " containsKey = " + (bundleCall != null ? Boolean.valueOf(bundleCall.containsKey(key)) : null) + " value = " + (bundleCall != null ? Boolean.valueOf(bundleCall.getBoolean(key)) : null));
    }
}
