package com.zui.notes.main.ui.edit.spans;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import com.zui.notes.main.R;
import com.zui.notes.main.ui.MainApplication;
import com.zui.notes.main.ui.edit.ImageEditHelper;
import com.zui.notes.main.ui.edit.spans.helper.ImageSpanLoader;
import com.zui.notes.main.utils.ImageUtils;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.main.widget.rich.ClickReplacementSpan;
import com.zui.notes.utils.ImageResizer;
import com.zui.notes.utils.Logger;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class ImageSpan extends ClickReplacementSpan implements IImage {
    private static final int OPAQUE = 255;
    private static final int TRANSLUCENT = 128;
    private SoftReference<Bitmap> bitmapWR;
    private WeakReference<Drawable> drawableWR;
    private String folder;
    private boolean isEditing;
    private boolean isFileExist;
    private boolean isRequirement;
    private boolean isScaling;
    private boolean isTranslucent;
    private final Paint mClickedPaint;
    private final Context mContext;
    private int maxHeight;
    private int maxWidth;
    private String name;
    private int originalHeight;
    private int originalWidth;
    private int sizeType;

    @Override // com.zui.notes.main.widget.rich.SpanClickListener
    public void onClick(NotesEditText notesEditText) {
    }

    public ImageSpan(Bitmap bitmap) {
        Context applicationContext = MainApplication.getInstance().getApplicationContext();
        this.mContext = applicationContext;
        this.isEditing = true;
        this.isFileExist = true;
        this.sizeType = ImageSpanSizeType.MIN.getNum();
        this.bitmapWR = new SoftReference<>(null);
        this.drawableWR = new WeakReference<>(null);
        Paint paint = new Paint();
        this.mClickedPaint = paint;
        paint.setColor(applicationContext.getResources().getColor(R.color.imagespan_edit_mask_color, null));
        paint.setStyle(Paint.Style.FILL);
        if (bitmap != null) {
            this.maxWidth = bitmap.getWidth();
            this.maxHeight = bitmap.getHeight();
        }
        convertDrawable(bitmap);
    }

    @Override // com.zui.notes.main.ui.edit.spans.IImage
    public int getSizeType() {
        return this.sizeType;
    }

    public void setSizeType(int i) {
        this.sizeType = i;
    }

    @Override // com.zui.notes.main.ui.edit.spans.IImage
    public int getIntrinsicWidth() {
        return getDrawable().getIntrinsicWidth();
    }

    @Override // com.zui.notes.main.ui.edit.spans.IImage
    public int getIntrinsicHeight() {
        return getDrawable().getIntrinsicHeight();
    }

    public int getMaxWidth() {
        return this.maxWidth;
    }

    public int getMaxHeight() {
        return this.maxHeight;
    }

    @Override // com.zui.notes.main.ui.edit.spans.IImage
    public String getFileName() {
        return this.name;
    }

    @Override // com.zui.notes.main.ui.edit.spans.IImage
    public String getFolder() {
        return this.folder;
    }

    @Override // com.zui.notes.main.ui.edit.spans.IImage
    public void setPath(String str, String str2) {
        this.folder = str;
        this.name = str2;
        BitmapFactory.Options optionsDecodeImageOptions = ImageResizer.decodeImageOptions(ImageUtils.getImageAbsolutePath(str2, str));
        this.originalWidth = optionsDecodeImageOptions.outWidth;
        this.originalHeight = optionsDecodeImageOptions.outHeight;
        Logger.d(String.format("ImageSpan folder:%s, name:%s, path:%s, originalWidth:%s, originalHeight:%s", str, str2, ImageUtils.getImageAbsolutePath(str2, str), Integer.valueOf(this.originalWidth), Integer.valueOf(this.originalHeight)));
    }

    @Override // com.zui.notes.main.ui.edit.spans.IImage
    public boolean isScaling() {
        return this.isScaling;
    }

    public void setScale(boolean z) {
        this.isScaling = z;
    }

    public boolean isEditing() {
        return this.isEditing;
    }

    @Override // com.zui.notes.main.ui.edit.spans.IImage
    public boolean isFileExist() {
        return this.isFileExist;
    }

    @Override // com.zui.notes.main.ui.edit.spans.IImage
    public void setFileExist(boolean z) {
        this.isFileExist = z;
    }

    private Drawable convertDrawable(Bitmap bitmap) {
        this.bitmapWR = new SoftReference<>(bitmap);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(Resources.getSystem(), bitmap);
        int intrinsicWidth = bitmapDrawable.getIntrinsicWidth();
        bitmapDrawable.setBounds(5, 0, intrinsicWidth > 0 ? intrinsicWidth - 13 : 0, Math.max(bitmapDrawable.getIntrinsicHeight(), 0));
        this.drawableWR = new WeakReference<>(bitmapDrawable);
        return bitmapDrawable;
    }

    public void initShowSize() {
        Drawable bitmapDrawable;
        WeakReference<Drawable> weakReference = this.drawableWR;
        if (weakReference == null || (bitmapDrawable = weakReference.get()) == null || (ImageEditHelper.getImageSpanMax() > this.maxWidth && ImageEditHelper.getImageSpanMax() < this.originalWidth)) {
            bitmapDrawable = new BitmapDrawable(Resources.getSystem(), getBitmap());
            this.drawableWR = new WeakReference<>(bitmapDrawable);
        }
        int imageSpanWidth = ImageUtils.getImageSpanWidth(this.sizeType, this.maxWidth);
        int intrinsicHeight = (bitmapDrawable.getIntrinsicHeight() * imageSpanWidth) / bitmapDrawable.getIntrinsicWidth();
        setShowWidth(imageSpanWidth);
        setShowHeight(intrinsicHeight);
    }

    @Override // com.zui.notes.main.ui.edit.spans.IImage
    public Bitmap getBitmap() {
        Bitmap image;
        SoftReference<Bitmap> softReference = this.bitmapWR;
        if (softReference == null || (image = softReference.get()) == null || (ImageEditHelper.getImageSpanMax() > this.maxWidth && ImageEditHelper.getImageSpanMax() < this.originalWidth)) {
            Object[] objArr = new Object[2];
            objArr[0] = Boolean.valueOf(ImageEditHelper.getImageSpanMax() > this.maxWidth);
            objArr[1] = Boolean.valueOf(ImageEditHelper.getImageSpanMax() < this.originalWidth);
            Logger.d(String.format("ImageSpan getDrawable() ImageEditHelper.getImageSpanMax() > maxWidth:%s, ImageEditHelper.getImageSpanMax() < originalWidth:%s", objArr));
            image = ImageSpanLoader.getInstance().getImage(this.name, this.folder, ImageEditHelper.getImageSpanMax(), (ImageEditHelper.getImageSpanMax() * this.maxHeight) / this.maxWidth, false);
            if (image != null && !image.isRecycled()) {
                this.maxWidth = image.getWidth();
                this.maxHeight = image.getHeight();
            }
            this.bitmapWR = new SoftReference<>(image);
        }
        return image;
    }

    public Drawable getDrawable() {
        Drawable bitmapDrawable;
        WeakReference<Drawable> weakReference = this.drawableWR;
        if (weakReference == null || (bitmapDrawable = weakReference.get()) == null || (ImageEditHelper.getImageSpanMax() > this.maxWidth && ImageEditHelper.getImageSpanMax() < this.originalWidth)) {
            bitmapDrawable = new BitmapDrawable(Resources.getSystem(), getBitmap());
            this.drawableWR = new WeakReference<>(bitmapDrawable);
        }
        int imageSpanWidth = ImageUtils.getImageSpanWidth(this.sizeType, this.maxWidth);
        int intrinsicHeight = (bitmapDrawable.getIntrinsicHeight() * imageSpanWidth) / bitmapDrawable.getIntrinsicWidth();
        setShowWidth(imageSpanWidth);
        setShowHeight(intrinsicHeight);
        bitmapDrawable.setBounds(5, 0, imageSpanWidth > 0 ? imageSpanWidth - 13 : 0, Math.max(intrinsicHeight, 0));
        if (isTranslucent()) {
            bitmapDrawable.setAlpha(128);
        } else {
            bitmapDrawable.setAlpha(255);
        }
        return bitmapDrawable;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Drawable drawable = getDrawable();
        canvas.save();
        canvas.translate(f, i3);
        drawable.draw(canvas);
        canvas.restore();
        setTouchX(f);
        setTouchBottom(i5 - paint.getFontMetricsInt().descent);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        Rect bounds = getDrawable().getBounds();
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = -bounds.bottom;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = fontMetricsInt.ascent;
            fontMetricsInt.bottom = 0;
        }
        return bounds.right;
    }

    public void scale(Spannable spannable) {
        int spanStart = spannable.getSpanStart(this);
        int spanEnd = spannable.getSpanEnd(this);
        this.isScaling = !this.isScaling;
        spannable.removeSpan(this);
        spannable.setSpan(this, spanStart, spanEnd, 33);
    }

    @Override // com.zui.notes.main.widget.rich.SpanOnLongClickListener
    public void onLongClick(NotesEditText notesEditText) {
        notesEditText.longClickActions(null, this);
    }

    public boolean isTranslucent() {
        return this.isTranslucent;
    }

    public void setTranslucent(boolean z) {
        this.isTranslucent = z;
    }

    public boolean isRequirement() {
        return this.isRequirement;
    }

    public void setRequirement(boolean z) {
        this.isRequirement = z;
    }

    public enum ImageSpanSizeType {
        MIN(0),
        DEFAULT(1),
        MAX(2);

        private int num;

        ImageSpanSizeType(int i) {
            this.num = i;
        }

        public static int type2Num(ImageSpanSizeType imageSpanSizeType) {
            if (imageSpanSizeType == null) {
                return MIN.num;
            }
            int i = AnonymousClass1.$SwitchMap$com$zui$notes$main$ui$edit$spans$ImageSpan$ImageSpanSizeType[imageSpanSizeType.ordinal()];
            if (i == 1) {
                return DEFAULT.num;
            }
            if (i == 2) {
                return MAX.num;
            }
            return MIN.num;
        }

        public static ImageSpanSizeType num2Type(int i) {
            for (ImageSpanSizeType imageSpanSizeType : values()) {
                if (imageSpanSizeType.getNum() == i) {
                    return imageSpanSizeType;
                }
            }
            return MIN;
        }

        public int getNum() {
            return this.num;
        }
    }

    /* JADX INFO: renamed from: com.zui.notes.main.ui.edit.spans.ImageSpan$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$zui$notes$main$ui$edit$spans$ImageSpan$ImageSpanSizeType;

        static {
            int[] iArr = new int[ImageSpanSizeType.values().length];
            $SwitchMap$com$zui$notes$main$ui$edit$spans$ImageSpan$ImageSpanSizeType = iArr;
            try {
                iArr[ImageSpanSizeType.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$zui$notes$main$ui$edit$spans$ImageSpan$ImageSpanSizeType[ImageSpanSizeType.MAX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$zui$notes$main$ui$edit$spans$ImageSpan$ImageSpanSizeType[ImageSpanSizeType.MIN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    @Override // com.zui.notes.main.widget.rich.ClickReplacementSpan
    public void resetSpanRange(Spannable spannable, int i, int i2) {
        spannable.setSpan(this, i, i2, spannable.getSpanFlags(this));
    }
}
