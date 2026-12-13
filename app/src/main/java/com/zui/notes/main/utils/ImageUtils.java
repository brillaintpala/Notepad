package com.zui.notes.main.utils;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.Toast;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import com.bumptech.glide.signature.ObjectKey;
import com.zui.notes.data.utils.DataUtil;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.ConfigManager;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.memo.MemoAppDataUtils;
import com.zui.notes.main.ui.MainApplication;
import com.zui.notes.main.ui.edit.ImageEditHelper;
import com.zui.notes.main.ui.edit.spans.ImageSpan;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.utils.IOUtils;
import com.zui.notes.utils.ImageResizer;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ScreenUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public class ImageUtils {
    public static final String CACHE_NAME = "Notes/cache";
    public static final long MAX_PICTURE_MEMORY = 62914560;
    public static final String PHOTO_NAME = "Notes";
    public static final String SHARED_FILE_URI = "sharedCacheFileUri";

    public static String generateCacheName() {
        return "note_share.jpg";
    }

    public static boolean checkBitmap(Bitmap bitmap) {
        if (bitmap == null || bitmap.isRecycled()) {
            Logger.e("checkBitmap :: bitmap is null");
            Toast.makeText(Utils.getContext(), R.string.image_too_large, 0).show();
            return false;
        }
        if (bitmap.getHeight() <= (bitmap.getWidth() / 1308.0f) * 12000.0f) {
            return true;
        }
        Logger.e("checkBitmap :: bitmap height is too long " + bitmap.getHeight());
        bitmap.recycle();
        Toast.makeText(Utils.getContext(), R.string.too_long_bitmap, 0).show();
        return false;
    }

    public static int getImageSpanMaxWidth(Context context, Uri uri) {
        int imageSpanMax = ImageEditHelper.getImageSpanMax();
        int screenWidth2 = ScreenUtils.getScreenWidth2(context);
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream.close();
            }
            imageSpanMax = options.outWidth;
            if (options.outWidth > screenWidth2) {
                return screenWidth2;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return imageSpanMax;
    }

    public static int getImageSpanWidth(Context context, Uri uri) {
        int imageSpanMin = ImageEditHelper.getImageSpanMin();
        int i = AnonymousClass4.$SwitchMap$com$zui$notes$main$ui$edit$spans$ImageSpan$ImageSpanSizeType[ImageSpan.ImageSpanSizeType.num2Type(ConfigManager.getInstance(MainApplication.getInstance().getApplicationContext()).getImageSpanSizeType()).ordinal()];
        if (i != 1) {
            if (i == 2) {
                return ImageEditHelper.getImageSpanMax();
            }
            return ImageEditHelper.getImageSpanMin();
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream.close();
            }
            imageSpanMin = options.outWidth;
            if (options.outWidth > ImageEditHelper.getImageSpanMax()) {
                return ImageEditHelper.getImageSpanMax();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return imageSpanMin;
    }

    /* JADX INFO: renamed from: com.zui.notes.main.utils.ImageUtils$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$zui$notes$main$ui$edit$spans$ImageSpan$ImageSpanSizeType;

        static {
            int[] iArr = new int[ImageSpan.ImageSpanSizeType.values().length];
            $SwitchMap$com$zui$notes$main$ui$edit$spans$ImageSpan$ImageSpanSizeType = iArr;
            try {
                iArr[ImageSpan.ImageSpanSizeType.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$zui$notes$main$ui$edit$spans$ImageSpan$ImageSpanSizeType[ImageSpan.ImageSpanSizeType.MAX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$zui$notes$main$ui$edit$spans$ImageSpan$ImageSpanSizeType[ImageSpan.ImageSpanSizeType.MIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public static int getImageSpanWidth(int i, int i2) {
        int i3 = AnonymousClass4.$SwitchMap$com$zui$notes$main$ui$edit$spans$ImageSpan$ImageSpanSizeType[ImageSpan.ImageSpanSizeType.num2Type(i).ordinal()];
        if (i3 == 1) {
            if (i2 > ImageEditHelper.getImageSpanMax()) {
                return ImageEditHelper.getImageSpanMax();
            }
            return i2 < ImageEditHelper.getImageSpanMin() ? ImageEditHelper.getImageSpanMin() : i2;
        }
        if (i3 == 2) {
            return ImageEditHelper.getImageSpanMax();
        }
        if (i3 == 3) {
            boolean isFullScreen = com.zui.notes.utils.DeviceUtils.getIsFullScreen();
            Logger.d("isFullScreen: " + isFullScreen);
            if (!isFullScreen) {
                return ImageEditHelper.getImageSpanMax() / 10;
            }
            return displayWidth() / 10;
        }
        return ImageEditHelper.getImageSpanMin();
    }

    public static int displayWidth() {
        Display defaultDisplay;
        Object systemService = ApplicationContext.context.getSystemService("window");
        if (systemService == null || (defaultDisplay = ((WindowManager) systemService).getDefaultDisplay()) == null) {
            return 0;
        }
        return defaultDisplay.getWidth();
    }

    public static int getImageWidth(Activity activity, NotesEditText notesEditText) {
        WindowManager windowManager;
        Display defaultDisplay;
        if (activity == null || (windowManager = activity.getWindowManager()) == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return 0;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        boolean zIsOrientationLand = com.zui.notes.utils.DeviceUtils.isOrientationLand(activity);
        boolean z = i > i2;
        Logger.d("Current orientation isLand = " + zIsOrientationLand + ", isWidthBigger = " + z);
        if ((!zIsOrientationLand && z) || (zIsOrientationLand && !z)) {
            Logger.d("Orientation is mismatch the width&height value,so exchange it");
            i = displayMetrics.heightPixels;
        }
        return (i - notesEditText.getPaddingLeft()) - notesEditText.getPaddingRight();
    }

    public static int getImageWidthLandPreview(Activity activity) {
        WindowManager windowManager;
        Display defaultDisplay;
        if (activity == null || (windowManager = activity.getWindowManager()) == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) {
            return 0;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        return (int) ((displayMetrics.widthPixels / 2) - (displayMetrics.density * 100.0f));
    }

    public static String getCacheDirPath(Context context) {
        return context != null ? context.getExternalCacheDir() + "/" + CACHE_NAME : "";
    }

    public static String generateCachePath(Context context) {
        return context != null ? context.getExternalCacheDir() + "/" + CACHE_NAME + "/" + generateCacheName() : "";
    }

    public static String generatePhotoName() {
        return "Notes_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()) + ".jpg";
    }

    public static String generatePhotoPath() {
        return Environment.getExternalStorageDirectory() + "/" + PHOTO_NAME + "/" + generatePhotoName();
    }

    public static String getOldFilePath(String str) {
        if (str.split("/").length > 2) {
            return MainApplication.getInstance().getFilesDir() + "/" + str;
        }
        return Environment.getExternalStorageDirectory() + "/" + PHOTO_NAME + "/" + str;
    }

    public static Bitmap decodeSampledBitmapFromUri(Context context, Uri uri, int i, Boolean bool) throws FileNotFoundException {
        Bitmap bitmap;
        InputStream inputStream = null;
        try {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                if (inputStreamOpenInputStream != null) {
                    inputStreamOpenInputStream.close();
                }
                InputStream inputStreamOpenInputStream2 = context.getContentResolver().openInputStream(uri);
                if (inputStreamOpenInputStream2 == null) {
                    IOUtils.closeQuietly(inputStreamOpenInputStream2);
                    return null;
                }
                try {
                    try {
                        if (inputStreamOpenInputStream2.available() > MAX_PICTURE_MEMORY && !bool.booleanValue()) {
                            inputStreamOpenInputStream2.close();
                            IOUtils.closeQuietly(inputStreamOpenInputStream2);
                            return null;
                        }
                        options.inSampleSize = calculateInSampleSize(options, i, (options.outHeight * i) / options.outWidth);
                        options.inJustDecodeBounds = false;
                        if (options.inPreferredConfig == Bitmap.Config.ARGB_8888) {
                            options.inPreferredConfig = Bitmap.Config.RGB_565;
                        }
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream2, null, options);
                        if (bitmapDecodeStream == null) {
                            IOUtils.closeQuietly(inputStreamOpenInputStream2);
                            return null;
                        }
                        Bitmap bitmapZoomImageByWidth = ImageResizer.zoomImageByWidth(bitmapDecodeStream, i, readPictureDegree(context, uri));
                        if (bitmapZoomImageByWidth != null) {
                            try {
                                if (bitmapZoomImageByWidth.getByteCount() > MAX_PICTURE_MEMORY) {
                                    Logger.e("Image oversize: " + bitmapZoomImageByWidth.getByteCount() + "Bytes");
                                    inputStreamOpenInputStream2.close();
                                    IOUtils.closeQuietly(inputStreamOpenInputStream2);
                                    return null;
                                }
                            } catch (IOException e) {
                                inputStream = inputStreamOpenInputStream2;
                                bitmap = bitmapZoomImageByWidth;
                                e = e;
                                e.printStackTrace();
                                IOUtils.closeQuietly(inputStream);
                                return bitmap;
                            }
                        }
                        IOUtils.closeQuietly(inputStreamOpenInputStream2);
                        return bitmapZoomImageByWidth;
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStreamOpenInputStream2;
                        IOUtils.closeQuietly(inputStream);
                        throw th;
                    }
                } catch (IOException e2) {
                    e = e2;
                    bitmap = null;
                    inputStream = inputStreamOpenInputStream2;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e3) {
            e = e3;
            bitmap = null;
        }
    }

    private static int calculateInSampleSize(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outWidth;
        int i4 = options.outHeight;
        int i5 = 1;
        if (i4 > i2 || i3 > i) {
            int i6 = i4 / 2;
            int i7 = i3 / 2;
            while (i6 / i5 > i2 && i7 / i5 > i) {
                i5 *= 2;
            }
        }
        return i5;
    }

    public static Bitmap getFixedSizeBitmap(Context context, Uri uri, int i) {
        try {
            return ImageResizer.zoomImageByWidth(MediaStore.Images.Media.getBitmap(context.getContentResolver(), uri), i, readPictureDegree(context, uri));
        } catch (Exception e) {
            Logger.e("getFixedSizeBitmap :: " + e);
            return null;
        } catch (OutOfMemoryError e2) {
            Logger.e("getFixedSizeBitmap :: OutOfMemoryError,  e = " + Log.getStackTraceString(e2));
            return null;
        }
    }

    public static String getImageRootPath() {
        return MainApplication.getInstance().getApplicationContext().getFilesDir() + File.separator + MemoAppDataUtils.IMAGEPATH;
    }

    public static String getImageAbsolutePath(String str, String str2) {
        return getImageRootPath() + File.separator + str2 + File.separator + str;
    }

    public static String getImageAbsolutePaths(String str, String str2, Boolean bool) {
        if (bool.booleanValue()) {
            return getImageRootPath() + File.separator + str2 + File.separator + str + Constants.CANVAS_NIGHT_NAME;
        }
        return getImageRootPath() + File.separator + str2 + File.separator + str;
    }

    public static String getImageAbsoluteSmallPaths(String str, String str2, Boolean bool) {
        if (bool.booleanValue()) {
            return getImageRootPath() + File.separator + str2 + File.separator + str + "nightsmall";
        }
        return getImageRootPath() + File.separator + str2 + File.separator + str + "small";
    }

    public static String getRootPathOfNote(String str) {
        return getImageRootPath() + File.separator + str;
    }

    public static String getGraffitiAbsolutePath(String str, String str2) {
        return getImageRootPath() + File.separator + str2 + File.separator + str;
    }

    public static String getImageCanvasAbsoluteFolder(String str) {
        return getImageRootPath() + File.separator + str + File.separator;
    }

    public static String getImageCanvasName(String str) {
        if (TextUtils.isEmpty(str)) {
            str = DataUtil.INSTANCE.createImageName(MainApplication.getInstance().getApplicationContext());
        }
        return str + Constants.CANVAS_NAME;
    }

    private static int readPictureDegree(Context context, Uri uri) {
        try {
            int attributeInt = new ExifInterface(context.getContentResolver().openInputStream(uri)).getAttributeInt(androidx.exifinterface.media.ExifInterface.TAG_ORIENTATION, 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt != 6) {
                return attributeInt != 8 ? 0 : 270;
            }
            return 90;
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }

    private static Uri saveBitmap(Context context, Bitmap bitmap, String str, String str2, String str3) {
        OutputStream outputStreamOpenOutputStream = null;
        if (bitmap == null) {
            return null;
        }
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str3);
        contentValues.put("mime_type", "image/jpeg");
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("relative_path", Environment.DIRECTORY_DCIM + "/" + str2);
        } else {
            contentValues.put("_data", str);
            File parentFile = new File(str).getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                Logger.d("saveBitmap parentMkdir: " + parentFile.mkdirs());
            }
        }
        Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert == null) {
            return null;
        }
        try {
            try {
                outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                bitmap.compress(Bitmap.CompressFormat.JPEG, 85, outputStreamOpenOutputStream);
                bitmap.recycle();
                try {
                    if (outputStreamOpenOutputStream != null) {
                        try {
                            outputStreamOpenOutputStream.flush();
                            IOUtils.closeQuietly(outputStreamOpenOutputStream);
                        } catch (IOException e) {
                            e.printStackTrace();
                            IOUtils.closeQuietly(outputStreamOpenOutputStream);
                        }
                    }
                } catch (Throwable th) {
                    IOUtils.closeQuietly(outputStreamOpenOutputStream);
                    throw th;
                }
            } catch (IOException e2) {
                e2.printStackTrace();
                if (outputStreamOpenOutputStream != null) {
                    try {
                        try {
                            outputStreamOpenOutputStream.flush();
                            IOUtils.closeQuietly(outputStreamOpenOutputStream);
                        } catch (IOException e3) {
                            e3.printStackTrace();
                            IOUtils.closeQuietly(outputStreamOpenOutputStream);
                        }
                    } catch (Throwable th2) {
                        IOUtils.closeQuietly(outputStreamOpenOutputStream);
                        throw th2;
                    }
                }
            }
            return uriInsert;
        } catch (Throwable th3) {
            try {
                if (outputStreamOpenOutputStream != null) {
                    try {
                        outputStreamOpenOutputStream.flush();
                        IOUtils.closeQuietly(outputStreamOpenOutputStream);
                    } catch (IOException e4) {
                        e4.printStackTrace();
                        IOUtils.closeQuietly(outputStreamOpenOutputStream);
                    }
                }
                throw th3;
            } catch (Throwable th4) {
                IOUtils.closeQuietly(outputStreamOpenOutputStream);
                throw th4;
            }
        }
    }

    public static Uri saveCachedBitmap(Context context, Bitmap bitmap) throws Throwable {
        clearCacheFolder(context);
        Uri uriSaveShareBitmap = saveShareBitmap(bitmap, getCacheDirPath(context), generateCacheName());
        if (uriSaveShareBitmap != null) {
            Utils.save2SharedPreferences(SHARED_FILE_URI, uriSaveShareBitmap.toString());
        }
        return uriSaveShareBitmap;
    }

    private static Uri saveShareBitmap(Bitmap bitmap, String str, String str2) throws Throwable {
        OutputStream outputStream = null;
        FileOutputStream fileOutputStream = null;
        if (bitmap == null) {
            return null;
        }
        File file = new File(str);
        if (!file.exists()) {
            try {
                file.mkdirs();
            } catch (Throwable th) {
                Logger.e("The dir create failed : " + th.getMessage());
            }
        }
        File file2 = new File(str, str2);
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                try {
                    Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                    bitmap.compress(compressFormat, 85, fileOutputStream2);
                    bitmap.recycle();
                    IOUtils.closeQuietly(fileOutputStream2);
                    outputStream = compressFormat;
                } catch (IOException e) {
                    e = e;
                    fileOutputStream = fileOutputStream2;
                    Logger.e("io error:" + e.getMessage());
                    IOUtils.closeQuietly(fileOutputStream);
                    outputStream = fileOutputStream;
                } catch (Throwable th2) {
                    th = th2;
                    outputStream = fileOutputStream2;
                    IOUtils.closeQuietly(outputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e2) {
            e = e2;
        }
        return Utils.getCurImageUri(file2.getAbsolutePath());
    }

    public static Uri savePhotoBitmap(Context context, Bitmap bitmap) {
        return saveBitmap(context, bitmap, generatePhotoPath(), PHOTO_NAME, generatePhotoName());
    }

    private static void clearCacheFolder(Context context) {
        try {
            Uri uri = Uri.parse(Utils.getStringFromSharedPreferences(SHARED_FILE_URI, null));
            Logger.d("Load undeleted share image from shared preferences: " + uri.toString());
            Logger.d("Delete cached share image, deleteRows: " + context.getContentResolver().delete(uri, null, null));
        } catch (Exception e) {
            Logger.d("Failed to clean cache folder: " + e);
        }
    }

    public static void glideErrorGone(Context context, String str, Drawable drawable, final ImageView imageView, int i) {
        File file = new File(str);
        if (!file.exists()) {
            Logger.e("path is note exit!");
        } else {
            Glide.with(context).load(str).transform(new RoundedCorners(i)).signature(new ObjectKey(String.valueOf(file.lastModified()))).placeholder(drawable).listener(new RequestListener() { // from class: com.zui.notes.main.utils.ImageUtils.2
                @Override // com.bumptech.glide.request.RequestListener
                public boolean onResourceReady(Object obj, Object obj2, Target target, DataSource dataSource, boolean z) {
                    return false;
                }

                @Override // com.bumptech.glide.request.RequestListener
                public boolean onLoadFailed(GlideException glideException, Object obj, Target target, boolean z) {
                    if (glideException == null) {
                        return false;
                    }
                    imageView.setVisibility(8);
                    Logger.e("Load failed" + glideException.getMessage());
                    return false;
                }
            }).into(new SimpleTarget() { // from class: com.zui.notes.main.utils.ImageUtils.1
                @Override // com.bumptech.glide.request.target.Target
                public void onResourceReady(Object obj, Transition transition) {
                    imageView.setImageDrawable((Drawable) obj);
                }
            });
        }
    }

    public static void glideImage(Context context, String str, Drawable drawable, ImageView imageView, int i) {
        Glide.with(context).load(str).transform(new CenterCrop(), new RoundedCorners(i)).placeholder(drawable).listener(new RequestListener() { // from class: com.zui.notes.main.utils.ImageUtils.3
            @Override // com.bumptech.glide.request.RequestListener
            public boolean onResourceReady(Object obj, Object obj2, Target target, DataSource dataSource, boolean z) {
                return false;
            }

            @Override // com.bumptech.glide.request.RequestListener
            public boolean onLoadFailed(GlideException glideException, Object obj, Target target, boolean z) {
                if (glideException == null) {
                    return false;
                }
                Logger.e("Load failed" + glideException.getMessage());
                return false;
            }
        }).into(imageView);
    }

    public static Bitmap drawableToBitmap(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static Bitmap loadBitmapFromView(View view) {
        int width = view.getWidth();
        int height = view.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        view.layout(0, 0, width, height);
        view.draw(canvas);
        return bitmapCreateBitmap;
    }

    public static BitmapFactory.Options getImageOptions(String str, Context context) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(Utils.getUriFromPath(str));
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
            if (inputStreamOpenInputStream != null) {
                inputStreamOpenInputStream.close();
            }
        } catch (IOException e) {
            Logger.e("io " + e.getMessage());
        }
        return options;
    }
}
