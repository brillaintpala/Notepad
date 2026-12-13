package com.zui.notes.main.ui.edit;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Environment;
import android.util.DisplayMetrics;
import android.widget.ImageView;
import android.widget.Toast;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.ui.MainApplication;
import com.zui.notes.main.ui.PhotoViewActivity;
import com.zui.notes.main.ui.edit.spans.ImageSpan;
import com.zui.notes.main.utils.ImageUtils;
import com.zui.notes.main.utils.KeyboardChangeListener;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.utils.FileHelper;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.SystemProps;
import java.io.File;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class ImageEditHelper {
    private static int IMAGE_SPAN_MAX = 600;
    public static final int MAX_VALUE = 600;
    private static int GRAFFITI_MIN_HEIGHT = 600 / 3;
    private static boolean mIsLongCLickPopSave = false;
    private static int IMAGE_SPAN_MIN = KeyboardChangeListener.MIN_KEYBOARD_HEIGHT;

    public static int getImageSpanMax() {
        return IMAGE_SPAN_MAX;
    }

    public static int getImageSpanMin() {
        return IMAGE_SPAN_MIN;
    }

    public static int getGraffitiWidth() {
        return IMAGE_SPAN_MAX;
    }

    public static int getGraffitiMinHeight() {
        return GRAFFITI_MIN_HEIGHT;
    }

    public static void updateImageSpanMaxMin(int i, Context context) {
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        IMAGE_SPAN_MAX = i;
        GRAFFITI_MIN_HEIGHT = i / 3;
        if (SystemProps.isPad(context)) {
            IMAGE_SPAN_MIN = SystemProps.isLand(context) ? i2 / 10 : i3 / 10;
        } else {
            IMAGE_SPAN_MIN = SystemProps.isLand(context) ? i3 / 4 : i2 / 4;
        }
    }

    public static boolean onImageLongClicked(ImageSpan imageSpan, NotesEditText notesEditText) {
        if (imageSpan != null && notesEditText != null) {
            return !imageSpan.isEditing();
        }
        Logger.e("onImageLongClicked: perform imagespan long click failed");
        return false;
    }

    public static boolean onImageEditCancel(ImageSpan imageSpan, NotesEditText notesEditText) {
        if (notesEditText == null || imageSpan == null || !imageSpan.isEditing()) {
            return false;
        }
        int spanStart = notesEditText.getText().getSpanStart(imageSpan);
        int spanEnd = notesEditText.getText().getSpanEnd(imageSpan);
        notesEditText.getText().removeSpan(imageSpan);
        notesEditText.getText().setSpan(imageSpan, spanStart, spanEnd, 33);
        notesEditText.setSelection(spanEnd);
        notesEditText.setIsImageEditing(false);
        return true;
    }

    public static void showImage(Activity activity, ImageSpan imageSpan) {
        String imageAbsolutePath = ImageUtils.getImageAbsolutePath(imageSpan.getFileName(), imageSpan.getFolder());
        Intent intent = new Intent(activity, (Class<?>) PhotoViewActivity.class);
        intent.putExtra(Constants.CLICK_PHOTO_PATH, imageAbsolutePath);
        activity.startActivity(intent);
        if (activity.isInMultiWindowMode()) {
            return;
        }
        activity.overridePendingTransition(R.anim.center_zoom_in, 0);
    }

    public static void scaleImageSpan(ImageSpan imageSpan, NotesEditText notesEditText) {
        if (imageSpan == null || notesEditText == null) {
            Logger.e("deleteImageSpan: clickedImageSpan or eidtor is null, scale ImageSpan failed");
        } else if (imageSpan.isEditing()) {
            imageSpan.scale(notesEditText.getText());
            notesEditText.setSelection(notesEditText.getText().getSpanStart(imageSpan));
            notesEditText.setDataChanged(true);
        }
    }

    public static void deleteImageSpan(ImageSpan imageSpan, NotesEditText notesEditText) {
        if (imageSpan == null || notesEditText == null) {
            Logger.e("deleteImageSpan: clickedImageSpan or eidtor is null, delete ImageSpan failed");
            return;
        }
        int spanStart = notesEditText.getText().getSpanStart(imageSpan);
        int spanEnd = notesEditText.getText().getSpanEnd(imageSpan);
        notesEditText.getText().removeSpan(imageSpan);
        notesEditText.getText().setSpan(imageSpan, spanStart, spanEnd, 33);
        notesEditText.getText().delete(spanStart, spanEnd);
        notesEditText.setIsImageEditing(false);
    }

    public static void saveImage(Context context, String str, ImageView imageView) {
        mIsLongCLickPopSave = false;
        new SaveImageAsyncTask(context, imageView == null ? null : ImageUtils.drawableToBitmap(imageView.getDrawable())).execute(getImageSavePath());
    }

    public static boolean saveImage(ImageSpan imageSpan) throws Throwable {
        if (imageSpan == null) {
            Logger.e("saveImage: imagespan is null, save image failed");
            return false;
        }
        String imageAbsolutePath = ImageUtils.getImageAbsolutePath(imageSpan.getFileName(), imageSpan.getFolder());
        String imageSavePath = getImageSavePath();
        boolean zCopyFile = FileHelper.copyFile(imageAbsolutePath, imageSavePath);
        if (zCopyFile) {
            savePhoto2Gallery(MainApplication.getInstance(), imageSavePath);
        }
        return zCopyFile;
    }

    public static void saveImage(Context context, ImageSpan imageSpan) {
        if (imageSpan == null) {
            Logger.e("saveImage: imagespan is null, save image failed");
            return;
        }
        String imageSavePath = getImageSavePath();
        mIsLongCLickPopSave = true;
        new SaveImageAsyncTask(context, imageSpan.getBitmap()).execute(imageSavePath);
    }

    private static String getImageSavePath() {
        return Environment.getExternalStorageDirectory() + "/" + ImageUtils.PHOTO_NAME + "/" + ImageUtils.generatePhotoName();
    }

    public static void savePhoto2Gallery(Context context, String str) {
        File file = new File(str);
        if (!file.exists()) {
            Logger.e("savePhoto2Gallery file not exists");
        } else {
            context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file)));
        }
    }

    public static class SaveImageAsyncTask extends AsyncTask<String, Void, Integer> {
        Bitmap bitmap;
        private final WeakReference<Context> contextWeakReference;
        private final WeakReference<Bitmap> drawableWeakReference;
        String newPath;

        public SaveImageAsyncTask(Context context, Bitmap bitmap) {
            this.contextWeakReference = new WeakReference<>(context);
            this.drawableWeakReference = new WeakReference<>(bitmap);
        }

        @Override // android.os.AsyncTask
        public void onPreExecute() {
            super.onPreExecute();
        }

        @Override // android.os.AsyncTask
        public Integer doInBackground(String... strArr) {
            this.newPath = strArr[0];
            Bitmap bitmap = this.drawableWeakReference.get();
            Context context = this.contextWeakReference.get();
            if (bitmap == null || context == null) {
                Logger.e("save image fail!");
                return -1;
            }
            BitmapDrawable bitmapDrawable = new BitmapDrawable(Resources.getSystem(), bitmap);
            int intrinsicWidth = bitmapDrawable.getIntrinsicWidth();
            int intrinsicHeight = bitmapDrawable.getIntrinsicHeight();
            this.bitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(this.bitmap);
            bitmapDrawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
            bitmapDrawable.draw(canvas);
            ImageUtils.savePhotoBitmap(context, this.bitmap);
            return 1;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(Integer num) {
            super.onPostExecute(num);
            Context context = this.contextWeakReference.get();
            if (context != null) {
                if (num.intValue() == 1) {
                    ImageEditHelper.savePhoto2Gallery(context, this.newPath);
                    if (ImageEditHelper.mIsLongCLickPopSave) {
                        Toast.makeText(context, context.getString(R.string.save_success).replace(ImageUtils.PHOTO_NAME, Environment.DIRECTORY_DCIM + "/Notes"), 0).show();
                    } else {
                        Toast.makeText(context, context.getString(R.string.already_save_success).replace(ImageUtils.PHOTO_NAME, Environment.DIRECTORY_DCIM + "/Notes"), 0).show();
                    }
                } else {
                    Toast.makeText(context, R.string.save_failed, 0).show();
                }
            }
            Bitmap bitmap = this.bitmap;
            if (bitmap == null || bitmap.isRecycled()) {
                return;
            }
            this.bitmap.recycle();
        }
    }
}
