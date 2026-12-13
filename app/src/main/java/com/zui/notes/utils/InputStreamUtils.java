package com.zui.notes.utils;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public class InputStreamUtils {
    private InputStreamUtils() {
    }

    public static String inputStream2Byte(InputStream inputStream) throws IOException {
        Logger.v("inputStream2Byte");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
        byteArrayOutputStream.close();
        String string = byteArrayOutputStream.toString("GBK");
        if (!string.contains("�")) {
            return string;
        }
        Logger.v("inputStream2Byte ::: string is not GBK");
        return byteArrayOutputStream.toString("UTF-8");
    }
}
