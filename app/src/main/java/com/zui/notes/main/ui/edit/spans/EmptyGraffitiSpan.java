package com.zui.notes.main.ui.edit.spans;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import com.lenovo.api.stylusdraw.DoodleConfiguration;
import com.lenovo.api.stylusdraw.data.ContentRepository;
import com.zui.notes.data.utils.DataUtil;
import com.zui.notes.main.R;
import com.zui.notes.main.edit.NoteMode;
import com.zui.notes.main.ui.MainApplication;
import com.zui.notes.main.ui.edit.ImageEditHelper;
import com.zui.notes.main.ui.edit.spans.helper.ImageSpanLoader;
import com.zui.notes.main.ui.viewmodel.NoteGraffitiHelper;
import com.zui.notes.main.utils.DeviceUtils;
import com.zui.notes.main.utils.ImageUtils;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.main.widget.rich.ClickReplacementSpan;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ResUtils;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class EmptyGraffitiSpan extends ClickReplacementSpan implements IImage {
    private static final int CUSTOM_HEIGHT_TYPE = 1;
    public static final String EMPTY_GRAFFITI_SPAN_PLACEHOLDER = "￼";
    private static final String GRAFFITI_DARK_MODE_SUFFIX = "night";
    public static final int GRAFFITI_SPAN_MAX_HEIGHT = 3000;
    private final int cursorWidth;
    private int customViewHeight;
    public final int divisionHeight;
    private String folder;
    private float graffitiContentHeight;
    private String graffitiPath;
    private boolean isDarkMode;
    private boolean isFileExist;
    private boolean isInUsing;
    private int isMemoDataGraffiti;
    private SoftReference<Bitmap> mBitmapWR;
    private float mBottomIncreaseOffsetY;
    private WeakReference<Drawable> mDrawableWR;
    private float mGraffitiContentOffsetY;
    private int mGraffitiSpanHeightType;
    private float mGraffitiTopLineOffsetY;
    private int mIsBottomLineDisplay;
    private int mIsTopLineDisplay;
    private float mMaxScaleBottomIncreaseOffsetY;
    private float mMaxScaleGraffitiContentOffsetY;
    private float mMaxScaleGraffitiTopLineOffsetY;
    private int mMaxSpanHeight;
    private final Rect mRect;
    private int originalHeight;
    private int originalWidth;
    private String partId;
    private final ShapeDrawable rectShape;
    private int scrollDownContentHeight;
    private int scrollUpContentHeight;

    @Override // com.zui.notes.main.ui.edit.spans.IImage
    public boolean isScaling() {
        return false;
    }

    @Override // com.zui.notes.main.widget.rich.SpanOnLongClickListener
    public void onLongClick(NotesEditText notesEditText) {
    }

    public EmptyGraffitiSpan(String str) {
        this(str, ImageEditHelper.getGraffitiMinHeight());
    }

    public EmptyGraffitiSpan(String str, int i) {
        Rect rect = new Rect();
        this.mRect = rect;
        this.isFileExist = true;
        this.mBitmapWR = new SoftReference<>(null);
        this.mDrawableWR = new WeakReference<>(null);
        this.cursorWidth = ResUtils.getDimensionPixelSize(R.dimen.dp_2);
        this.divisionHeight = ResUtils.getDimensionPixelSize(R.dimen.dp_19);
        this.rectShape = new ShapeDrawable();
        this.mIsTopLineDisplay = 0;
        this.mIsBottomLineDisplay = 0;
        this.mMaxSpanHeight = 0;
        this.isMemoDataGraffiti = 0;
        this.scrollUpContentHeight = 0;
        this.scrollDownContentHeight = 0;
        Logger.d("folder:" + str + ", height: " + i);
        rect.set(0, 0, ImageEditHelper.getGraffitiWidth(), i <= 0 ? ImageEditHelper.getGraffitiMinHeight() : i);
        ContentRepository contentRepository = ContentRepository.getInstance();
        contentRepository.setEngineDir(MainApplication.getEngine(), ImageUtils.getRootPathOfNote(str));
        this.partId = contentRepository.createPart(contentRepository.createPackage(str));
        Logger.d("partId: " + this.partId);
        this.folder = str;
        this.graffitiPath = ImageUtils.getGraffitiAbsolutePath(DataUtil.INSTANCE.createIINKName(this.partId), str);
        init();
    }

    public EmptyGraffitiSpan(Bitmap bitmap, int i, int i2) {
        Rect rect = new Rect();
        this.mRect = rect;
        this.isFileExist = true;
        this.mBitmapWR = new SoftReference<>(null);
        this.mDrawableWR = new WeakReference<>(null);
        int dimensionPixelSize = ResUtils.getDimensionPixelSize(R.dimen.dp_2);
        this.cursorWidth = dimensionPixelSize;
        int dimensionPixelSize2 = ResUtils.getDimensionPixelSize(R.dimen.dp_19);
        this.divisionHeight = dimensionPixelSize2;
        this.rectShape = new ShapeDrawable();
        this.mIsTopLineDisplay = 0;
        this.mIsBottomLineDisplay = 0;
        this.mMaxSpanHeight = 0;
        this.isMemoDataGraffiti = 0;
        this.scrollUpContentHeight = 0;
        this.scrollDownContentHeight = 0;
        Logger.d("height = " + i2);
        this.originalWidth = i - (dimensionPixelSize * 2);
        this.originalHeight = i2 - (dimensionPixelSize2 * 2);
        rect.right = i - dimensionPixelSize;
        if (i2 > 0) {
            rect.bottom = i2;
        } else {
            rect.bottom = 1;
        }
        init();
        setDrawable(bitmap);
        Logger.d("width: " + i + "; graffitiWidth: " + ImageEditHelper.getGraffitiWidth());
    }

    private void init() {
        this.rectShape.getPaint().setColor(0);
        this.isDarkMode = DeviceUtils.isNightMode();
    }

    public int getWidth() {
        Rect rect = this.mRect;
        int graffitiWidth = ImageEditHelper.getGraffitiWidth();
        rect.right = graffitiWidth;
        return graffitiWidth;
    }

    public int getHeight() {
        return this.mRect.bottom == 1 ? getCustomViewHeight() : this.mRect.bottom;
    }

    @Override // com.zui.notes.main.ui.edit.spans.IImage
    @Deprecated
    public String getFileName() {
        return this.partId;
    }

    @Override // com.zui.notes.main.ui.edit.spans.IImage
    public void setPath(String str, String str2) {
        Logger.i("setPath: folder: " + str + "; name: " + str2);
        this.partId = str2;
        this.folder = str;
        this.graffitiPath = ImageUtils.getGraffitiAbsolutePath(DataUtil.INSTANCE.createIINKName(str2), str);
    }

    public String getGraffitiPath() {
        return this.graffitiPath;
    }

    public String getPartId() {
        return this.partId;
    }

    @Override // com.zui.notes.main.ui.edit.spans.IImage
    public String getFolder() {
        return this.folder;
    }

    @Override // com.zui.notes.main.ui.edit.spans.IImage
    public int getSizeType() {
        return ImageSpan.ImageSpanSizeType.MAX.getNum();
    }

    @Override // com.zui.notes.main.ui.edit.spans.IImage
    public int getIntrinsicWidth() {
        return getWidth();
    }

    @Override // com.zui.notes.main.ui.edit.spans.IImage
    public int getIntrinsicHeight() {
        return getHeight();
    }

    @Override // com.zui.notes.main.ui.edit.spans.IImage
    public boolean isFileExist() {
        return this.isFileExist;
    }

    @Override // com.zui.notes.main.ui.edit.spans.IImage
    public void setFileExist(boolean z) {
        this.isFileExist = z;
    }

    public void changeOriginSize(int i, int i2) {
        this.originalWidth = i;
        this.originalHeight = i2;
    }

    public void changeDrawable(Bitmap bitmap) {
        ImageSpanLoader.getInstance().cache(getCacheImageKey(), this.folder, bitmap, true);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(Resources.getSystem(), bitmap);
        this.mBitmapWR = new SoftReference<>(bitmap);
        this.mDrawableWR = new WeakReference<>(bitmapDrawable);
    }

    public void changeSize(int i) {
        Logger.d("changeSize::: " + i);
        this.mRect.right = ImageEditHelper.getGraffitiWidth() - this.cursorWidth;
        if (this.mRect.bottom != i) {
            this.mRect.bottom = i;
            NoteGraffitiHelper.getInstance().getEditText().refresh();
            NoteGraffitiHelper.getInstance().getEditText().setSpanSizeChanged(true);
        }
    }

    @Override // com.zui.notes.main.ui.edit.spans.IImage
    public Bitmap getBitmap() {
        Bitmap bitmap;
        SoftReference<Bitmap> softReference = this.mBitmapWR;
        if (softReference != null && (bitmap = softReference.get()) != null) {
            return bitmap;
        }
        Bitmap image = ImageSpanLoader.getInstance().getImage(getCacheImageKey(), this.folder, true);
        this.mBitmapWR = new SoftReference<>(image);
        return image;
    }

    private String getCacheImageKey() {
        if (DeviceUtils.isNightMode()) {
            return this.partId + "night";
        }
        return this.partId;
    }

    public void updateRect() {
        this.mRect.left = this.cursorWidth;
        this.mRect.right = getWidth() - this.cursorWidth;
        setShowWidth(this.mRect.right);
        setShowHeight(this.mRect.bottom);
    }

    public void setDrawable(Bitmap bitmap) {
        this.mBitmapWR = new SoftReference<>(bitmap);
        ImageSpanLoader.getInstance().cache(getCacheImageKey(), this.folder, bitmap, true);
    }

    private Drawable getDrawable() {
        Drawable drawable;
        WeakReference<Drawable> weakReference = this.mDrawableWR;
        if (weakReference != null && (drawable = weakReference.get()) != null) {
            return drawable;
        }
        BitmapDrawable bitmapDrawable = new BitmapDrawable(Resources.getSystem(), getBitmap());
        this.mDrawableWR = new WeakReference<>(bitmapDrawable);
        return bitmapDrawable;
    }

    public void updateHeightWhenSizeChange() {
        int i;
        Logger.d("updateHeightWhenSizeChange......");
        updateRect();
        Logger.d("bottom = " + this.mRect.bottom + ", mMaxSpanHeight = " + this.mMaxSpanHeight + ", mGraffitiSpanHeightType = " + this.mGraffitiSpanHeightType);
        int i2 = this.mGraffitiSpanHeightType;
        if (i2 == 1) {
            if (this.isInUsing || (i = this.originalWidth) == 0) {
                return;
            }
            float f = this.originalHeight / i;
            Logger.d("width: " + this.mRect.width() + "; originalHeight: " + this.originalHeight + "; originalWidth: " + this.originalWidth + "; scale: " + f);
            Rect rect = this.mRect;
            rect.bottom = Math.round(rect.width() * f) + (this.divisionHeight * 2);
            Logger.d("set new span height for short graffiti ============ " + this.mRect.bottom);
            NoteGraffitiHelper.getInstance().getEditText().refresh();
            NoteGraffitiHelper.getInstance().getEditText().setSpanSizeChanged(true);
            return;
        }
        if (i2 == 0) {
            if (this.mMaxSpanHeight != 0) {
                int i3 = this.mRect.bottom;
                int i4 = this.mMaxSpanHeight;
                if (i3 <= i4) {
                    this.mRect.bottom = i4;
                    Logger.d("set new span height for long graffiti ============ " + this.mRect.bottom);
                    NoteGraffitiHelper.getInstance().getEditText().refresh();
                    NoteGraffitiHelper.getInstance().getEditText().setSpanSizeChanged(true);
                    return;
                }
                return;
            }
            int iCalculateGraffitiMaxHeight = NoteGraffitiHelper.getInstance().calculateGraffitiMaxHeight();
            this.mMaxSpanHeight = iCalculateGraffitiMaxHeight;
            this.mRect.bottom = iCalculateGraffitiMaxHeight;
            Logger.d("get view max height, set new span height for long graffiti ============ " + this.mRect.bottom);
            NoteGraffitiHelper.getInstance().getEditText().refresh();
            NoteGraffitiHelper.getInstance().getEditText().setSpanSizeChanged(true);
        }
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        Logger.d("start: " + i + "; end: " + i2 + "; x: " + f + ": top: " + i3 + "; y: " + i4 + "; bottom: " + i5 + "; fontMetric descent: " + paint.getFontMetricsInt().descent + "; leading: " + paint.getFontMetricsInt().leading);
        updateRect();
        canvas.save();
        canvas.translate(f, i3);
        this.rectShape.setBounds(this.mRect.left, 0, this.mRect.right, this.mRect.bottom);
        this.rectShape.draw(canvas);
        Logger.d("isInUsing = " + this.isInUsing);
        if (isShowPreview() && !this.isInUsing) {
            if (isNightModeChange()) {
                changeDrawable(ImageSpanLoader.getInstance().getImage(getCacheImageKey(), this.folder, true));
            }
            Drawable drawable = getDrawable();
            drawable.setBounds(this.mRect.left, this.divisionHeight, this.mRect.right, this.mRect.bottom - this.divisionHeight);
            drawable.draw(canvas);
        }
        Logger.d("rectShapeHeight :::: " + this.rectShape.getBounds().height());
        canvas.restore();
        setTouchX(f);
        setTouchBottom(i5 + paint.getFontMetricsInt().descent);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        updateRect();
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = -this.mRect.bottom;
            fontMetricsInt.descent = 0;
            fontMetricsInt.top = fontMetricsInt.ascent;
            fontMetricsInt.bottom = 0;
            Logger.d("getSize, Paint FontMetricsInt: " + fontMetricsInt);
        }
        return this.mRect.right;
    }

    @Override // com.zui.notes.main.widget.rich.SpanClickListener
    public void onClick(NotesEditText notesEditText) {
        Logger.i("graffiti onClick....::::: mode::::: " + notesEditText.getMode());
        if (notesEditText.getMode() == NoteMode.PEN) {
            notesEditText.setShowSoftInputOnFocus(false);
            notesEditText.clearFocus();
            notesEditText.onShowGraffitiView(this);
        }
    }

    private boolean isNightModeChange() {
        boolean zIsNightMode = DeviceUtils.isNightMode();
        boolean z = this.isDarkMode ^ zIsNightMode;
        if (z) {
            this.isDarkMode = zIsNightMode;
        }
        return z;
    }

    public void setCustomViewHeight(int i) {
        this.customViewHeight = i;
    }

    public int getCustomViewHeight() {
        return this.customViewHeight;
    }

    public int getIsTopLineDisplay() {
        return this.mIsTopLineDisplay;
    }

    public void setIsTopLineDisplay(int i) {
        this.mIsTopLineDisplay = i;
    }

    public int getIsBottomLineDisplay() {
        return this.mIsBottomLineDisplay;
    }

    public void setIsBottomLineDisplay(int i) {
        this.mIsBottomLineDisplay = i;
    }

    public float getGraffitiContentOffsetY() {
        return this.mGraffitiContentOffsetY;
    }

    public void setGraffitiContentOffsetY(float f, boolean z) {
        this.mGraffitiContentOffsetY = f;
        Logger.i("set new mGraffitiContentOffsetY = " + this.mGraffitiContentOffsetY);
        if (z) {
            return;
        }
        this.mMaxScaleGraffitiContentOffsetY = calOffsetForDatabase(f);
        Logger.i("set new mMaxScaleGraffitiContentOffsetY = " + this.mMaxScaleGraffitiContentOffsetY);
    }

    public float getGraffitiTopLineOffsetY() {
        return this.mGraffitiTopLineOffsetY;
    }

    public void setGraffitiTopLineOffsetY(float f, boolean z) {
        this.mGraffitiTopLineOffsetY = f;
        Logger.i("set new mGraffitiTopLineOffsetY = " + this.mGraffitiTopLineOffsetY);
        if (z) {
            return;
        }
        this.mMaxScaleGraffitiTopLineOffsetY = calOffsetForDatabase(f);
        Logger.i("set new mMaxScaleGraffitiTopLineOffsetY = " + this.mMaxScaleGraffitiTopLineOffsetY);
    }

    public float getBottomIncreaseOffsetY() {
        return this.mBottomIncreaseOffsetY;
    }

    public void setBottomIncreaseOffsetY(float f, boolean z) {
        this.mBottomIncreaseOffsetY = f;
        Logger.i("set new mBottomIncreaseOffsetY = " + this.mBottomIncreaseOffsetY);
        if (z) {
            return;
        }
        this.mMaxScaleBottomIncreaseOffsetY = calOffsetForDatabase(f);
        Logger.i("set new mMaxScaleBottomIncreaseOffsetY = " + this.mMaxScaleBottomIncreaseOffsetY);
    }

    private float calOffsetForDatabase(float f) {
        Logger.d("offset = " + f);
        int iWidth = this.mRect.width();
        Logger.i("spanWidth = " + iWidth);
        if (iWidth > 0) {
            return (DoodleConfiguration.getViewMaxWidth() / iWidth) * f;
        }
        return 0.0f;
    }

    private float resumeOffsetFromDatabase(float f) {
        Logger.i("saved offset = " + f);
        int viewMaxWidth = DoodleConfiguration.getViewMaxWidth();
        if (viewMaxWidth <= 0) {
            return 0.0f;
        }
        int iWidth = this.mRect.width();
        Logger.d("resumeOffsetFromDatabase viewMaxWidth: " + viewMaxWidth + ", spanWidth: " + iWidth);
        return (iWidth / viewMaxWidth) * f;
    }

    public float getMaxScaleGraffitiContentOffsetY() {
        return this.mMaxScaleGraffitiContentOffsetY;
    }

    public void setMaxScaleGraffitiContentOffsetY(float f) {
        Logger.d("set new maxScaleGraffitiContentOffsetY && resume offsetY ...");
        this.mMaxScaleGraffitiContentOffsetY = f;
        this.mGraffitiContentOffsetY = resumeOffsetFromDatabase(f);
        Logger.d("resumed mGraffitiContentOffsetY = " + this.mGraffitiContentOffsetY);
    }

    public float getMaxScaleGraffitiTopLineOffsetY() {
        return this.mMaxScaleGraffitiTopLineOffsetY;
    }

    public void setMaxScaleGraffitiTopLineOffsetY(float f) {
        Logger.d("set new maxScaleGraffitiTopLineOffsetY && resume topOffsetY ...");
        this.mMaxScaleGraffitiTopLineOffsetY = f;
        this.mGraffitiTopLineOffsetY = resumeOffsetFromDatabase(f);
        Logger.d("resumed mGraffitiTopLineOffsetY = " + this.mGraffitiTopLineOffsetY);
    }

    public void setMaxScaleBottomIncreaseOffsetY(float f) {
        Logger.d("set new maxScaleBottomIncreaseOffsetY && resume bottomOffsetY ...");
        this.mMaxScaleBottomIncreaseOffsetY = f;
        this.mBottomIncreaseOffsetY = resumeOffsetFromDatabase(f);
        Logger.d("resumed mBottomIncreaseOffsetY = " + this.mBottomIncreaseOffsetY);
    }

    public float getMaxScaleBottomIncreaseOffsetY() {
        return this.mMaxScaleBottomIncreaseOffsetY;
    }

    public int getSpanWidth() {
        int iWidth = this.mRect.width();
        Logger.d("spanWidth = " + iWidth);
        return iWidth;
    }

    public boolean isShowPreview() {
        this.mGraffitiSpanHeightType = 1;
        int scrollViewHeight = NoteGraffitiHelper.getInstance().getScrollViewHeight();
        Logger.d("isShowPreview partId=" + this.partId + " scrollViewHeight=" + scrollViewHeight + " spanHeight=" + getHeight() + " graffitiContentHeight=" + getGraffitiContentHeight());
        if (scrollViewHeight != 0) {
            this.mGraffitiSpanHeightType = getHeight() < scrollViewHeight ? 1 : 0;
        }
        if (NoteGraffitiHelper.getInstance().getEditText() != null) {
            NoteGraffitiHelper.getInstance().getEditText().setSpanSizeChanged(true);
        }
        return this.mGraffitiSpanHeightType == 1;
    }

    public void setMaxSpanHeight(int i) {
        Logger.d("max span height = " + i);
        this.mMaxSpanHeight = i;
    }

    public void setGraffitiContentHeight(float f) {
        this.graffitiContentHeight = f;
    }

    public float getGraffitiContentHeight() {
        return this.graffitiContentHeight;
    }

    public int getGraffitiSpanHeightType() {
        return this.mGraffitiSpanHeightType;
    }

    public void setGraffitiSpanHeightType(int i) {
        this.mGraffitiSpanHeightType = i;
    }

    public boolean isInUsing() {
        return this.isInUsing;
    }

    public void setInUsing(boolean z) {
        this.isInUsing = z;
    }

    public int isMemoDataGraffiti() {
        return this.isMemoDataGraffiti;
    }

    public void setIsMemoDataGraffiti(int i) {
        this.isMemoDataGraffiti = i;
    }

    public int getScrollUpContentHeight() {
        return this.scrollUpContentHeight;
    }

    public void setScrollUpContentHeight(int i) {
        this.scrollUpContentHeight = i;
    }

    public int getScrollDownContentHeight() {
        return this.scrollDownContentHeight;
    }

    public void setScrollDownContentHeight(int i) {
        this.scrollDownContentHeight = i;
    }
}
