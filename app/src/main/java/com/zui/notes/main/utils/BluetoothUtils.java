package com.zui.notes.main.utils;

import android.content.Context;
import android.provider.Settings;
import com.lenovo.api.stylusdraw.utils.SystemProps;
import com.lenovo.api.stylusdraw.utils.SystemSettings;
import com.zui.notes.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class BluetoothUtils {
    private static volatile BluetoothUtils bluetoothUtils;
    private BluetoothStatusListener listener;
    private Context mContext;
    private final String LENOVO_PEN_STATUS = SystemSettings.Keys.LENOVO_PEN_STATUS;
    private final String LENOVO_PEN_HAD_FIRST_CLICK = SystemSettings.Keys.LENOVO_PEN_HAD_FIRST_CLICK;

    public interface BluetoothStatusListener {
        void onChange(boolean z);
    }

    public BluetoothUtils(Context context) {
        this.mContext = context;
    }

    public static BluetoothUtils getInstance(Context context) {
        if (bluetoothUtils == null) {
            synchronized (BluetoothUtils.class) {
                if (bluetoothUtils == null) {
                    bluetoothUtils = new BluetoothUtils(context);
                }
            }
        }
        return bluetoothUtils;
    }

    public boolean isSupportBluetoothPen() {
        boolean z = SysProp.get(SystemProps.Keys.RO_ODM_LENOVO_BT_PEN_SUPPORT, 0) == 1;
        boolean z2 = SysProp.get(SystemProps.Keys.RO_LENOVO_BT_PEN_SUPPORT, 0) == 1;
        boolean z3 = SysProp.get("ro.vendor.config.lgsi.pen.bluetooth_key.support", 0) == 1;
        Logger.d("isOdmSupportBluetoothPen:" + z + "isSupportBluetoothPen:" + z2 + "isLgsiUSupportBluetoothPen:" + z3);
        return z || z2 || z3;
    }

    public boolean isBluePenConnect() {
        boolean z = Settings.Global.getInt(this.mContext.getContentResolver(), SystemSettings.Keys.LENOVO_PEN_STATUS, 0) == 1;
        Logger.d("isBluePenConnect isConnect:" + z);
        return z;
    }

    public boolean isNonBluePenConnect() {
        boolean z = Settings.Global.getInt(this.mContext.getContentResolver(), SystemSettings.Keys.LENOVO_PEN_HAD_FIRST_CLICK, 0) == 1;
        Logger.d("isNonBluePenConnect isConnect:" + z);
        return z;
    }

    public boolean isPenConnect() {
        if ((isSupportBluetoothPen() && isBluePenConnect()) || (!isSupportBluetoothPen() && isNonBluePenConnect())) {
            return true;
        }
        if (com.zui.notes.utils.SystemProps.isSupportMonet()) {
            return isNonBluePenConnect() || isBluePenConnect();
        }
        return false;
    }

    public void setBluetoothStatusListener(BluetoothStatusListener bluetoothStatusListener) {
        this.listener = bluetoothStatusListener;
    }
}
