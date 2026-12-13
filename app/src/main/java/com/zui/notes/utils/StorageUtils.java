package com.zui.notes.utils;

import android.content.Context;
import android.os.Environment;
import android.os.storage.StorageManager;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class StorageUtils {
    private StorageUtils() {
    }

    public static boolean isExternalStorageDirectoryOutSd(Context context) {
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        Logger.d("isExternalStorageDirectoryOutSd: defaultPath : " + externalStorageDirectory);
        StorageManager storageManager = (StorageManager) context.getSystemService("storage");
        if (storageManager == null) {
            Logger.e("StorageManager is null");
            return false;
        }
        try {
            Class<?> cls = Class.forName("android.os.storage.VolumeInfo");
            Class<?> cls2 = Class.forName("android.os.storage.DiskInfo");
            Method method = storageManager.getClass().getMethod("getVolumes", new Class[0]);
            Method method2 = cls.getMethod("getPath", new Class[0]);
            Method method3 = cls.getMethod("getDisk", new Class[0]);
            Method method4 = cls2.getMethod("isSd", new Class[0]);
            List list = (List) method.invoke(storageManager, new Object[0]);
            if (list != null) {
                for (int i = 0; i < list.size(); i++) {
                    Object obj = list.get(i);
                    File file = (File) method2.invoke(obj, new Object[0]);
                    if (file != null) {
                        String path = file.getPath();
                        Object objInvoke = method3.invoke(obj, new Object[0]);
                        if (objInvoke != null && ((Boolean) method4.invoke(objInvoke, new Object[0])).booleanValue() && path.equals(externalStorageDirectory.getPath())) {
                            return true;
                        }
                    }
                }
            }
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            e.printStackTrace();
        }
        return false;
    }
}
