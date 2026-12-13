package com.zui.notes.main.ui.edit.spans.helper;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.zui.notes.data.utils.DataUtil;
import com.zui.notes.main.R;
import com.zui.notes.main.ui.MainApplication;
import com.zui.notes.main.ui.edit.spans.IImage;
import com.zui.notes.main.ui.edit.spans.ImageSpan;
import com.zui.notes.main.utils.CoroutinesHelper;
import com.zui.notes.main.utils.CreateBitmapUtils;
import com.zui.notes.main.utils.DeviceUtils;
import com.zui.notes.main.utils.ImageUtils;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.utils.FileHelper;
import com.zui.notes.utils.IOUtils;
import com.zui.notes.utils.ImageResizer;
import com.zui.notes.utils.Logger;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class SaveImage {
    private static int SMALL_WIDTH = 400;
    private static volatile SaveImage mSaveIImage;
    private final AtomicInteger savingCount = new AtomicInteger(0);

    private SaveImage() {
    }

    public static SaveImage getInstance() {
        if (mSaveIImage == null) {
            synchronized (SaveImage.class) {
                if (mSaveIImage == null) {
                    mSaveIImage = new SaveImage();
                }
            }
        }
        return mSaveIImage;
    }

    public boolean isSaving() {
        return this.savingCount.get() > 0;
    }

    public void saveBitmap(final String str, final String str2, final IImage iImage) {
        CoroutinesHelper.INSTANCE.launch(new Runnable() { // from class: com.zui.notes.main.ui.edit.spans.helper.SaveImage$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m266lambda$saveBitmap$0$comzuinotesmainuieditspanshelperSaveImage(iImage, str, str2);
            }
        });
    }

    /* JADX INFO: renamed from: runSaveBitmap, reason: merged with bridge method [inline-methods] */
    public void m266lambda$saveBitmap$0$comzuinotesmainuieditspanshelperSaveImage(final IImage iImage, final String str, final String str2) {
        final String fileName;
        this.savingCount.incrementAndGet();
        if (TextUtils.isEmpty(iImage.getFileName())) {
            fileName = DataUtil.INSTANCE.createImageName(MainApplication.getInstance().getApplicationContext());
        } else {
            fileName = iImage.getFileName();
        }
        CoroutinesHelper.INSTANCE.launch(new Runnable() { // from class: com.zui.notes.main.ui.edit.spans.helper.SaveImage$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                SaveImage.lambda$runSaveBitmap$1(iImage, fileName, str, str2);
            }
        });
        this.savingCount.decrementAndGet();
    }

    static /* synthetic */ void lambda$runSaveBitmap$1(IImage iImage, String str, String str2, String str3) throws Throwable {
        if (iImage instanceof ImageSpan) {
            FileHelper.copyFile(str3, ImageUtils.getImageAbsolutePath(str, str2));
        } else {
            FileHelper.copyFile(str3, ImageUtils.getGraffitiAbsolutePath(DataUtil.INSTANCE.createIINKName(str), str2));
        }
        iImage.setPath(str2, str);
    }

    public static File saveImage(final Context context, Uri uri, String str) {
        try {
            Cursor cursorQuery = context.getContentResolver().query(uri, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        int columnIndex = cursorQuery.getColumnIndex("_size");
                        if (!cursorQuery.isNull(columnIndex) && cursorQuery.getLong(columnIndex) > ImageUtils.MAX_PICTURE_MEMORY) {
                            CoroutinesHelper.INSTANCE.launchUIThread(new Runnable() { // from class: com.zui.notes.main.ui.edit.spans.helper.SaveImage$$ExternalSyntheticLambda0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    Context context2 = context;
                                    Utils.showToast(context2, context2.getString(R.string.image_too_large));
                                }
                            });
                            Logger.d("saveImage: image size too large!");
                            if (cursorQuery != null) {
                                cursorQuery.close();
                            }
                            return null;
                        }
                    }
                } catch (Throwable th) {
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            File file = new File(ImageUtils.getImageAbsolutePath(DataUtil.INSTANCE.createImageName(MainApplication.getInstance().getApplicationContext()), str));
            boolean zWriteFileFromIS = FileHelper.writeFileFromIS(file, context.getContentResolver().openInputStream(uri), false);
            Logger.d("need save image uri is " + uri + " save file path " + file.getAbsolutePath() + " is successful " + zWriteFileFromIS);
            BitmapFactory.Options optionsDecodeImageOptions = ImageResizer.decodeImageOptions(file.getAbsolutePath());
            if (zWriteFileFromIS) {
                Bitmap.Config config = optionsDecodeImageOptions.outConfig;
                int i = 3;
                if (config == null) {
                    i = 4;
                } else {
                    int i2 = AnonymousClass1.$SwitchMap$android$graphics$Bitmap$Config[config.ordinal()];
                    if (i2 == 1) {
                        i = 1;
                    } else if (i2 != 2) {
                        i = 4;
                    }
                }
                if (optionsDecodeImageOptions.outHeight > (optionsDecodeImageOptions.outWidth / 1308.0f) * 12000.0f) {
                    CoroutinesHelper.INSTANCE.launchUIThread(new Runnable() { // from class: com.zui.notes.main.ui.edit.spans.helper.SaveImage$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            Context context2 = context;
                            Utils.showToast(context2, context2.getString(R.string.too_long_bitmap));
                        }
                    });
                    Logger.w("saveImage: image size too long, delete file:" + file.delete());
                } else {
                    if (((long) optionsDecodeImageOptions.outHeight) * ((long) optionsDecodeImageOptions.outWidth) * ((long) i) < ImageUtils.MAX_PICTURE_MEMORY) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return file;
                    }
                    CoroutinesHelper.INSTANCE.launchUIThread(new Runnable() { // from class: com.zui.notes.main.ui.edit.spans.helper.SaveImage$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            Context context2 = context;
                            Utils.showToast(context2, context2.getString(R.string.image_too_large));
                        }
                    });
                    Logger.w("saveImage: image size too large a, delete file:" + file.delete());
                }
            } else {
                Logger.w("save image from uri failed");
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (FileNotFoundException unused) {
            Logger.e("save image from uri=" + uri + " File Not Found!");
        } catch (SecurityException unused2) {
            Logger.e("save image from uri=" + uri + " can not access by SecurityException!");
        }
        return null;
    }

    /* JADX INFO: renamed from: com.zui.notes.main.ui.edit.spans.helper.SaveImage$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$android$graphics$Bitmap$Config;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            $SwitchMap$android$graphics$Bitmap$Config = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$graphics$Bitmap$Config[Bitmap.Config.ARGB_8888.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public void saveBitmap(Pair<Bitmap, Bitmap> pair, String str, int i, String str2, IImage iImage) throws Throwable {
        runSaveBitmap(pair, iImage, str, str2, i);
    }

    public void runSaveBitmap(Pair<Bitmap, Bitmap> pair, IImage iImage, String str, String str2, int i) throws Throwable {
        String fileName;
        if (pair == null) {
            return;
        }
        boolean z = iImage instanceof ImageSpan;
        this.savingCount.incrementAndGet();
        if (TextUtils.isEmpty(iImage.getFileName())) {
            fileName = DataUtil.INSTANCE.createImageName(MainApplication.getInstance().getApplicationContext());
        } else {
            fileName = iImage.getFileName();
        }
        if (!z) {
            FileHelper.copyFile(str2, ImageUtils.getGraffitiAbsolutePath(DataUtil.INSTANCE.createIINKName(fileName), str));
        }
        CreateBitmapUtils createBitmapUtils = CreateBitmapUtils.INSTANCE;
        Bitmap bitmap = (Bitmap) pair.first;
        Bitmap bitmap2 = (Bitmap) pair.second;
        Logger.d("originBitmap size = " + createBitmapUtils.bitmapSize(bitmap) + "MB ,thumbBitmap size = " + createBitmapUtils.bitmapSize(bitmap2) + "MB");
        boolean zIsNightMode = DeviceUtils.isNightMode();
        String imageAbsolutePaths = z ? ImageUtils.getImageAbsolutePaths(fileName, str, Boolean.valueOf(zIsNightMode)) : DataUtil.INSTANCE.createIINKImgName(ImageUtils.getImageAbsolutePaths(fileName, str, Boolean.valueOf(zIsNightMode)));
        iImage.setPath(str, fileName);
        Logger.d("SaveImage path: " + imageAbsolutePaths + " ,isNightMode: " + zIsNightMode + "; isImage: " + z);
        IOUtils.io(imageAbsolutePaths, bitmap, i);
        String strCreateIINKImgName = DataUtil.INSTANCE.createIINKImgName(ImageUtils.getImageAbsoluteSmallPaths(fileName, str, Boolean.valueOf(zIsNightMode)));
        int i2 = SMALL_WIDTH;
        Bitmap bitmapZoomBitmap = createBitmapUtils.zoomBitmap(bitmap2, i2, i2);
        if (bitmapZoomBitmap != null) {
            Logger.d("SaveImage smallPath: " + strCreateIINKImgName + " ,smallBitmap: " + bitmapZoomBitmap);
            IOUtils.io(strCreateIINKImgName, bitmapZoomBitmap, i);
        }
        Bitmap bitmapColorTransform = createBitmapUtils.colorTransform(bitmap);
        String strCreateIINKImgName2 = DataUtil.INSTANCE.createIINKImgName(ImageUtils.getImageAbsolutePaths(fileName, str, Boolean.valueOf(!zIsNightMode)));
        Logger.d("SaveImage bitmapPath: " + strCreateIINKImgName2);
        IOUtils.io(strCreateIINKImgName2, bitmapColorTransform, i);
        if (bitmapZoomBitmap != null) {
            Bitmap bitmapColorTransform2 = createBitmapUtils.colorTransform(bitmapZoomBitmap);
            int i3 = SMALL_WIDTH;
            Bitmap bitmapZoomBitmap2 = createBitmapUtils.zoomBitmap(bitmapColorTransform2, i3, i3);
            String strCreateIINKImgName3 = DataUtil.INSTANCE.createIINKImgName(ImageUtils.getImageAbsoluteSmallPaths(fileName, str, Boolean.valueOf(!zIsNightMode)));
            Logger.d("SaveImage smallBitmapPath: " + strCreateIINKImgName3);
            if (bitmapZoomBitmap2 != null) {
                IOUtils.io(strCreateIINKImgName3, bitmapZoomBitmap2, i);
            }
            if (bitmapZoomBitmap2 != null && !bitmapZoomBitmap2.isRecycled()) {
                bitmapZoomBitmap2.recycle();
            }
            bitmapZoomBitmap.recycle();
        }
        bitmapColorTransform.recycle();
        bitmap2.recycle();
        this.savingCount.decrementAndGet();
    }
}
