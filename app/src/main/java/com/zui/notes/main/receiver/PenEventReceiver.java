package com.zui.notes.main.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.home.MainActivity;
import com.zui.notes.main.utils.SPUtils;
import com.zui.notes.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class PenEventReceiver extends BroadcastReceiver {
    public static final String ACTION_INPUT_DEVICE_CLICK_STATE_CHANGED = "lenovo.intent.action.INPUT_DEVICE_CLICK_STATE_CHANGED";
    public static final String ACTION_PEN_ATTACH_CHANGED = "lenovo.intent.action.PEN_ATTACH_CHANGED";
    public static final String ACTION_PEN_CREATE_NOTE = "lenovo.intent.odm.action.PEN_CREATE_NOTE";
    public static final String BUNDLE_EXTRA_KEYTIMES_STATE = "lenovo.intent.extra.DEVICE_KEYTIMES_STATE";
    public static final String BUNDLE_EXTRA_LONG_CLICK_STATE = "lenovo.intent.extra.LENOVO_LONGLICK_STATE";
    public static boolean isShowOnScreen = false;

    public static boolean isIsShowOnScreen() {
        return isShowOnScreen;
    }

    public static void setIsShowOnScreen(boolean z) {
        isShowOnScreen = z;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            Logger.e("onReceive : error - bundle is null.");
        }
        Logger.d("PenEventReceiver   onReceive: intent.getAction = " + intent.getAction() + ";   status: " + extras.getInt("status"));
        String action = intent.getAction();
        action.hashCode();
        switch (action) {
            case "lenovo.intent.action.INPUT_DEVICE_CLICK_STATE_CHANGED":
            case "lenovo.intent.odm.action.PEN_CREATE_NOTE":
                longOrShortClick(extras);
                break;
            case "lenovo.intent.action.PEN_SN":
                Bundle extras2 = intent.getExtras();
                if (extras2 != null) {
                    String string = extras2.getString("sn");
                    Logger.d("penSn: " + string);
                    SPUtils.put(context, Constants.PEN_SN, string);
                    break;
                }
                break;
        }
    }

    private void doPenAttachEvent(Context context) {
        if ("1".equals(Settings.Secure.getString(context.getContentResolver(), "pen_set_app_show"))) {
            startLockScreenNote(context);
        }
    }

    private void longOrShortClick(Bundle bundle) {
        if (((Boolean) bundle.get(BUNDLE_EXTRA_LONG_CLICK_STATE)).booleanValue()) {
            return;
        }
        int iIntValue = ((Integer) bundle.get(BUNDLE_EXTRA_KEYTIMES_STATE)).intValue();
        if (iIntValue == 1) {
            Logger.d("pen double click");
            return;
        }
        if (iIntValue == 2) {
            Logger.d("pen triple click");
        } else if (iIntValue == 3) {
            Logger.d("pen long click");
        } else {
            if (iIntValue != 4) {
                return;
            }
            Logger.d("pen long click create note");
        }
    }

    private void startLockScreenNote(Context context) {
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }
}
