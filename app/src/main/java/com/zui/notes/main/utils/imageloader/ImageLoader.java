package com.zui.notes.main.utils.imageloader;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.util.LruCache;
import android.widget.ImageView;
import androidx.exifinterface.media.ExifInterface;
import com.zui.notes.main.R;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.utils.BitmapFillet;
import com.zui.notes.utils.BitmapUtils;
import com.zui.notes.utils.ImageResizer;
import com.zui.notes.utils.Logger;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.UByte;

/* JADX INFO: loaded from: classes2.dex */
public class ImageLoader {
    private static final int DISK_CACHE_INDEX = 0;
    private static final int DISK_CACHE_SIZE = 41943040;
    private final Context mContext;
    private Bitmap mDefaultBitmap;
    private DiskLruCache mDiskLruCache;
    private final Handler mHandler = new Handler(Looper.getMainLooper());
    private final ExecutorService mExecutorService = Executors.newFixedThreadPool(5);
    private final LruCache<String, Bitmap> mMemoryCache = new LruCache<String, Bitmap>(((int) (Runtime.getRuntime().maxMemory() / 1024)) / 6) { // from class: com.zui.notes.main.utils.imageloader.ImageLoader.1
        @Override // android.util.LruCache
        public int sizeOf(String str, Bitmap bitmap) {
            return (bitmap.getRowBytes() * bitmap.getHeight()) / 1024;
        }
    };

    private ImageLoader(Context context) {
        this.mContext = context;
        File diskCacheDir = getDiskCacheDir(context);
        if (diskCacheDir != null) {
            if (!diskCacheDir.exists()) {
                diskCacheDir.mkdirs();
            }
            if (getUsableSpace(diskCacheDir) > 41943040) {
                try {
                    this.mDiskLruCache = DiskLruCache.open(diskCacheDir, 1, 1, 41943040L);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static ImageLoader build(Context context) {
        return new ImageLoader(context);
    }

    public void setDefaultBitmap(Drawable drawable) {
        if (drawable != null) {
            this.mDefaultBitmap = ((BitmapDrawable) drawable).getBitmap();
        }
    }

    public void bindBitmap(ImageView imageView, String str) {
        int i;
        int i2 = 0;
        if (imageView.getLayoutParams() != null) {
            i2 = imageView.getLayoutParams().width;
            i = imageView.getLayoutParams().height;
        } else {
            i = 0;
        }
        bindBitmap(imageView, str, i2, i);
    }

    public Bitmap getRoundBitmapToPath(String str, int i, int i2) {
        Bitmap bitmapLoadBitmapFromMemoryCache = loadBitmapFromMemoryCache(str);
        if (bitmapLoadBitmapFromMemoryCache != null) {
            Logger.w("bindBitmap:缓存中的图片");
            return bitmapLoadBitmapFromMemoryCache;
        }
        if (this.mDefaultBitmap != null) {
            Logger.w("bindBitmap:默认图片");
            return this.mDefaultBitmap;
        }
        Bitmap bitmapLoadBitmap = loadBitmap(str, i, i2);
        Logger.w("bindBitmap:当前图片 reqWidth:" + i);
        if (bitmapLoadBitmap == null) {
            Logger.w("bindBitmap:bitmap加载失败，这里加载默认图");
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.outWidth = i;
            options.outHeight = i2;
            bitmapLoadBitmap = BitmapFactory.decodeResource(this.mContext.getResources(), R.drawable.ic_image, options);
        }
        return BitmapFillet.INSTANCE.fillet(bitmapLoadBitmap, 12, 15);
    }

    public void bindBitmap(final ImageView imageView, final String str, final int i, final int i2) {
        Bitmap bitmapLoadBitmapFromMemoryCache = loadBitmapFromMemoryCache(str);
        if (bitmapLoadBitmapFromMemoryCache != null) {
            imageView.setImageDrawable(Utils.bitmap2RadiusDrawable(imageView, bitmapLoadBitmapFromMemoryCache));
            return;
        }
        Bitmap bitmap = this.mDefaultBitmap;
        if (bitmap != null) {
            imageView.setImageDrawable(Utils.bitmap2RadiusDrawable(imageView, bitmap));
        }
        imageView.setTag(str);
        this.mExecutorService.execute(new Runnable() { // from class: com.zui.notes.main.utils.imageloader.ImageLoader$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m349lambda$bindBitmap$0$comzuinotesmainutilsimageloaderImageLoader(str, i, i2, imageView);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$bindBitmap$0$com-zui-notes-main-utils-imageloader-ImageLoader, reason: not valid java name */
    /* synthetic */ void m349lambda$bindBitmap$0$comzuinotesmainutilsimageloaderImageLoader(String str, int i, int i2, ImageView imageView) {
        Bitmap bitmapLoadBitmap = loadBitmap(str, i, i2);
        if (bitmapLoadBitmap != null) {
            this.mHandler.post(new BitmapDisplayer(new LoaderResult(imageView, str, bitmapLoadBitmap)));
        }
    }

    public Bitmap loadBitmap(String str, int i, int i2) {
        Bitmap bitmapLoadBitmapFromMemoryCache = loadBitmapFromMemoryCache(str);
        if (bitmapLoadBitmapFromMemoryCache != null) {
            return bitmapLoadBitmapFromMemoryCache;
        }
        try {
            bitmapLoadBitmapFromMemoryCache = loadBitmapFromDiskCache(str, i, i2);
            return bitmapLoadBitmapFromMemoryCache != null ? bitmapLoadBitmapFromMemoryCache : loadBitmapFromDisk(str, i, i2);
        } catch (Exception e) {
            e.printStackTrace();
            return bitmapLoadBitmapFromMemoryCache;
        }
    }

    private Bitmap loadBitmapFromMemoryCache(String str) {
        return getBitmapFromMemoryCache(hashKeyFromPath(str));
    }

    private Bitmap loadBitmapFromDiskCache(String str, int i, int i2) throws IOException {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            Logger.w("load bitmap from UI Thread, it's not recommended!");
        }
        Bitmap bitmapDecodeBitmapFromFileDescriptor = null;
        if (this.mDiskLruCache == null) {
            return null;
        }
        String strHashKeyFromPath = hashKeyFromPath(str);
        DiskLruCache.Snapshot snapshot = this.mDiskLruCache.get(strHashKeyFromPath);
        if (snapshot != null) {
            bitmapDecodeBitmapFromFileDescriptor = ImageResizer.decodeBitmapFromFileDescriptor(((FileInputStream) snapshot.getInputStream(0)).getFD(), i, i2);
            if (bitmapDecodeBitmapFromFileDescriptor != null) {
                addBitmapToMemoryCache(strHashKeyFromPath, bitmapDecodeBitmapFromFileDescriptor);
            }
            snapshot.close();
        }
        return bitmapDecodeBitmapFromFileDescriptor;
    }

    private Bitmap loadBitmapFromDisk(String str, int i, int i2) throws IOException {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            Logger.w("load bitmap from UI Thread, it's not recommended!");
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            int i3 = 0;
            try {
                try {
                    String attribute = new ExifInterface(str).getAttribute(ExifInterface.TAG_ORIENTATION);
                    if (attribute != null) {
                        int i4 = Integer.parseInt(attribute);
                        if (i4 == 3) {
                            i3 = 180;
                        } else if (i4 == 6) {
                            i3 = 90;
                        } else if (i4 == 8) {
                            i3 = 270;
                        }
                    }
                    Logger.d("jpeg orientation " + attribute);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Exception unused) {
                Logger.e("load exif info error");
            }
            Bitmap bitmapDecodeBitmapFromFileDescriptor = ImageResizer.decodeBitmapFromFileDescriptor(fileInputStream.getFD(), i, i2);
            if (i3 != 0) {
                bitmapDecodeBitmapFromFileDescriptor = BitmapUtils.rotateBitmap(bitmapDecodeBitmapFromFileDescriptor, i3, true);
            }
            if (bitmapDecodeBitmapFromFileDescriptor == null) {
                fileInputStream.close();
                return null;
            }
            String strHashKeyFromPath = hashKeyFromPath(str);
            Bitmap bitmapCrop = BitmapUtils.crop(bitmapDecodeBitmapFromFileDescriptor, i, i2, 0.0f, 0.0f);
            bitmapDecodeBitmapFromFileDescriptor.recycle();
            addBitmapToDiskCache(strHashKeyFromPath, bitmapCrop);
            addBitmapToMemoryCache(strHashKeyFromPath, bitmapCrop);
            fileInputStream.close();
            return bitmapCrop;
        } catch (IOException e) {
            Logger.e("loadBitmapFromDisk error");
            e.printStackTrace();
            return null;
        }
        Logger.e("loadBitmapFromDisk error");
        e.printStackTrace();
        return null;
    }

    private Bitmap getBitmapFromMemoryCache(String str) {
        return this.mMemoryCache.get(str);
    }

    private void addBitmapToMemoryCache(String str, Bitmap bitmap) {
        if (getBitmapFromMemoryCache(str) == null) {
            this.mMemoryCache.put(str, bitmap);
        }
    }

    private void addBitmapToDiskCache(String str, Bitmap bitmap) throws IOException {
        DiskLruCache.Editor editorEdit;
        DiskLruCache diskLruCache = this.mDiskLruCache;
        if (diskLruCache == null || (editorEdit = diskLruCache.edit(str)) == null) {
            return;
        }
        OutputStream outputStreamNewOutputStream = editorEdit.newOutputStream(0);
        if (bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamNewOutputStream)) {
            editorEdit.commit();
        } else {
            editorEdit.abort();
        }
        outputStreamNewOutputStream.close();
        this.mDiskLruCache.flush();
    }

    private File getDiskCacheDir(Context context) {
        String path;
        try {
            if (Environment.getExternalStorageState().equals("mounted")) {
                path = context.getExternalCacheDir().getPath();
                Logger.d("cachePath 1 " + path);
            } else {
                path = context.getCacheDir().getPath();
                Logger.d("cachePath 2 " + path);
            }
            return new File(path + File.separator + "bitmap");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private long getUsableSpace(File file) {
        return file.getUsableSpace();
    }

    private String hashKeyFromPath(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return bytesToHexString(messageDigest.digest());
        } catch (Exception unused) {
            return String.valueOf(str.hashCode());
        }
    }

    private String bytesToHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & UByte.MAX_VALUE);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    private static class BitmapDisplayer implements Runnable {
        LoaderResult loaderResult;

        public BitmapDisplayer(LoaderResult loaderResult) {
            this.loaderResult = loaderResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageView imageView = this.loaderResult.imageView;
            String str = (String) imageView.getTag();
            if (str == null || !str.equals(this.loaderResult.path)) {
                Logger.w("set image bitmap, but image has been reused!");
            } else {
                imageView.setImageDrawable(Utils.bitmap2RadiusDrawable(imageView, this.loaderResult.bitmap));
            }
        }
    }

    private static class LoaderResult {
        public Bitmap bitmap;
        public ImageView imageView;
        public String path;

        public LoaderResult(ImageView imageView, String str, Bitmap bitmap) {
            this.imageView = imageView;
            this.path = str;
            this.bitmap = bitmap;
        }
    }
}
