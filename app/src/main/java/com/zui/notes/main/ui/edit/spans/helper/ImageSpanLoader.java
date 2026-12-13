package com.zui.notes.main.ui.edit.spans.helper;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.LruCache;
import android.util.Pair;
import com.zui.notes.main.utils.ImageUtils;
import com.zui.notes.utils.DeviceUtils;
import com.zui.notes.utils.ImageResizer;
import com.zui.notes.utils.Logger;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class ImageSpanLoader {
    private static volatile ImageSpanLoader imageSpanLoader;
    LruCache<String, Bitmap> cache;

    private ImageSpanLoader() {
        int iMaxMemory = (int) (Runtime.getRuntime().maxMemory() / 3);
        int i = iMaxMemory / 1024;
        Logger.d("ImageSpanLoader getImageTime:___cache kb:" + i + "kb__mb:" + (i / 1024));
        this.cache = new LruCache<String, Bitmap>(iMaxMemory) { // from class: com.zui.notes.main.ui.edit.spans.helper.ImageSpanLoader.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.util.LruCache
            public int sizeOf(String str, Bitmap bitmap) {
                if (bitmap == null || bitmap.isRecycled()) {
                    return 0;
                }
                return bitmap.getByteCount();
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.util.LruCache
            public void entryRemoved(boolean z, String str, Bitmap bitmap, Bitmap bitmap2) {
                super.entryRemoved(z, str, bitmap, bitmap2);
            }
        };
    }

    public static ImageSpanLoader getInstance() {
        if (imageSpanLoader == null) {
            synchronized (ImageSpanLoader.class) {
                if (imageSpanLoader == null) {
                    imageSpanLoader = new ImageSpanLoader();
                }
            }
        }
        return imageSpanLoader;
    }

    public static Bitmap createDefaultBitmap(int i, int i2) {
        return Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
    }

    public synchronized Bitmap getImage(String str, String str2, int i, int i2, boolean z) {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return getImage(z ? ImageUtils.getGraffitiAbsolutePath(str, str2) : ImageUtils.getImageAbsolutePath(str, str2), i, i2, str, z);
    }

    public synchronized Bitmap getImage(String str, String str2, boolean z) {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return getImage(z ? ImageUtils.getGraffitiAbsolutePath(str, str2) : ImageUtils.getImageAbsolutePath(str, str2), 0, 0, str, z);
    }

    public synchronized Bitmap getCache(String str, String str2, boolean z) {
        try {
        } catch (Throwable th) {
            throw th;
        }
        return this.cache.get(z ? ImageUtils.getGraffitiAbsolutePath(str, str2) : ImageUtils.getImageAbsolutePath(str, str2));
    }

    public synchronized Bitmap getImage(String str, int i, int i2, String str2, boolean z) {
        ArrayList<String> updateFile = DeviceUtils.getUpdateFile();
        int i3 = 0;
        if (updateFile != null && updateFile.size() > 0) {
            int i4 = 0;
            while (i3 < updateFile.size()) {
                Logger.d("getImage getUpdateFile lists.get :: " + updateFile.get(i3) + "  img :: " + str2);
                if (TextUtils.equals(updateFile.get(i3), str2)) {
                    DeviceUtils.removeUpdateFile(i3);
                    i4 = 1;
                }
                i3++;
            }
            i3 = i4;
        }
        Bitmap bitmap = this.cache.get(str);
        if (i3 == 0 && bitmap != null && !bitmap.isRecycled()) {
            return bitmap;
        }
        Pair<Bitmap, Boolean> pairRenderObject = renderObject(str, i, i2, z);
        if (((Boolean) pairRenderObject.second).booleanValue()) {
            this.cache.put(str, (Bitmap) pairRenderObject.first);
        }
        return (Bitmap) pairRenderObject.first;
    }

    private synchronized void cache(String str, Bitmap bitmap) {
        if (!TextUtils.isEmpty(str) && bitmap != null && !bitmap.isRecycled()) {
            Logger.d("cache: url: " + str);
            this.cache.put(str, bitmap);
            return;
        }
        Logger.e("url or bitmap is null");
    }

    public void cache(String str, String str2, Bitmap bitmap, boolean z) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        cache(z ? ImageUtils.getGraffitiAbsolutePath(str, str2) : ImageUtils.getImageAbsolutePath(str, str2), bitmap);
    }

    private Pair<Bitmap, Boolean> renderObject(String str, int i, int i2, boolean z) {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            if (!str.endsWith(".jpg") && !str.endsWith(".png") && !str.endsWith(".gif")) {
                str = str + ".jpg";
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            fileInputStream = new FileInputStream(str);
            try {
                Bitmap bitmapDecodeBitmapFromFileDescriptorForWidth = ImageResizer.decodeBitmapFromFileDescriptorForWidth(str, fileInputStream.getFD(), i, i2, z);
                fileInputStream.close();
                if (bitmapDecodeBitmapFromFileDescriptorForWidth != null && !bitmapDecodeBitmapFromFileDescriptorForWidth.isRecycled()) {
                    Logger.d("ImageSpanLoader getImageTime:" + (System.currentTimeMillis() - jCurrentTimeMillis) + "___size:" + (bitmapDecodeBitmapFromFileDescriptorForWidth.getByteCount() / 1024) + "kb");
                    return Pair.create(bitmapDecodeBitmapFromFileDescriptorForWidth, true);
                }
            } catch (Exception e) {
                e = e;
                fileInputStream2 = fileInputStream;
                Logger.e("ImageSpanLoader Unexpected exception: using placeholder image" + e.getMessage());
                fileInputStream = fileInputStream2;
            } catch (OutOfMemoryError e2) {
                e = e2;
                fileInputStream2 = fileInputStream;
                Logger.w("ImageSpanLoader Out of memory: unable to load image, using placeholder instead" + e.getMessage());
                fileInputStream = fileInputStream2;
            }
        } catch (Exception e3) {
            e = e3;
        } catch (OutOfMemoryError e4) {
            e = e4;
        }
        if (fileInputStream != null) {
            try {
                fileInputStream.close();
            } catch (IOException e5) {
                Logger.e("IOException" + e5.getMessage());
            }
        }
        return Pair.create(Bitmap.createBitmap(Math.max(1, i), Math.max(1, i2), Bitmap.Config.ARGB_8888), false);
    }
}
