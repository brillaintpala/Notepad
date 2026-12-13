package com.zui.notes.main.utils;

import android.graphics.Bitmap;
import android.graphics.Color;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.graphics.ColorUtils;
import com.zui.notes.utils.Logger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: CreateBitmapUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fJ\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0002\u0010\u0011J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u0004J \u0010\u0016\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\b\u001a\u0004\b\n\u0010\u0006¨\u0006\u0019"}, d2 = {"Lcom/zui/notes/main/utils/CreateBitmapUtils;", "", "()V", "lightBgColor", "", "getLightBgColor", "()I", "lightBgColor$delegate", "Lkotlin/Lazy;", "nightBgColor", "getNightBgColor", "nightBgColor$delegate", "bitmapBackground", "", "bitmap", "Landroid/graphics/Bitmap;", "bitmapSize", "(Landroid/graphics/Bitmap;)Ljava/lang/Integer;", "colorTransform", "colorTransparent", "invertRGBA", TypedValues.Custom.S_COLOR, "zoomBitmap", "targetWidthPx", "targetHeightPx", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CreateBitmapUtils {
    public static final CreateBitmapUtils INSTANCE = new CreateBitmapUtils();

    /* JADX INFO: renamed from: lightBgColor$delegate, reason: from kotlin metadata */
    private static final Lazy lightBgColor = LazyKt.lazy(new Function0<Integer>() { // from class: com.zui.notes.main.utils.CreateBitmapUtils$lightBgColor$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(Color.parseColor("#f3f3f3"));
        }
    });

    /* JADX INFO: renamed from: nightBgColor$delegate, reason: from kotlin metadata */
    private static final Lazy nightBgColor = LazyKt.lazy(new Function0<Integer>() { // from class: com.zui.notes.main.utils.CreateBitmapUtils$nightBgColor$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(Color.parseColor("#171717"));
        }
    });

    private CreateBitmapUtils() {
    }

    private final int getLightBgColor() {
        return ((Number) lightBgColor.getValue()).intValue();
    }

    private final int getNightBgColor() {
        return ((Number) nightBgColor.getValue()).intValue();
    }

    public final Bitmap colorTransform(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width * height;
        int[] iArr = new int[i];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i2 = 0; i2 < i; i2++) {
            if (iArr[i2] == -16777216) {
                iArr[i2] = -1;
            } else if (iArr[i2] == -1) {
                iArr[i2] = -16777216;
            } else if (iArr[i2] == getLightBgColor()) {
                iArr[i2] = getNightBgColor();
            } else if (iArr[i2] == getNightBgColor()) {
                iArr[i2] = getLightBgColor();
            } else {
                iArr[i2] = invertRGBA(iArr[i2]);
            }
        }
        Logger.d(String.valueOf(bitmap));
        Bitmap newBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        newBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        Intrinsics.checkNotNullExpressionValue(newBitmap, "newBitmap");
        return newBitmap;
    }

    public final int invertRGBA(int color) {
        float[] fArr = new float[3];
        ColorUtils.RGBToHSL((color >> 16) & 255, (color >> 8) & 255, color & 255, fArr);
        fArr[2] = 1.0f - fArr[2];
        return ColorUtils.HSLToColor(fArr);
    }

    public final boolean bitmapBackground(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight() * width;
        int[] iArr = new int[height];
        bitmap.getPixels(iArr, 0, width, 0, 0, 1, 1);
        for (int i = 0; i < height; i++) {
            if (iArr[0] == -16777216) {
                return true;
            }
            if (iArr[0] == -1) {
                return false;
            }
        }
        return false;
    }

    public final Bitmap colorTransparent(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i = width * height;
        int[] iArr = new int[i];
        bitmap.getPixels(iArr, 0, width, 0, 0, width, height);
        for (int i2 = 0; i2 < i; i2++) {
            iArr[i2] = 0;
        }
        Logger.d(String.valueOf(bitmap));
        Bitmap newBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        newBitmap.setPixels(iArr, 0, width, 0, 0, width, height);
        Intrinsics.checkNotNullExpressionValue(newBitmap, "newBitmap");
        return newBitmap;
    }

    public final Bitmap zoomBitmap(Bitmap bitmap, int targetWidthPx, int targetHeightPx) {
        Bitmap bitmapCreateScaledBitmap;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Logger.d("targetWidthPx: " + targetWidthPx + ",height" + targetWidthPx);
        if (targetWidthPx <= 0 || targetHeightPx <= 0) {
            return null;
        }
        if (bitmap.getWidth() == targetWidthPx && bitmap.getHeight() == targetHeightPx) {
            return bitmap;
        }
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, Math.min(bitmap.getWidth(), bitmap.getHeight()));
        if (width / 2 > targetWidthPx && height / 2 > targetHeightPx) {
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(Bitmap.createScaledBitmap(bitmapCreateBitmap, targetWidthPx * 2, targetHeightPx * 2, true), targetWidthPx, targetHeightPx, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "{\n            //大图标压缩为小图…HeightPx, true)\n        }");
        } else {
            bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapCreateBitmap, targetWidthPx, targetHeightPx, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "{\n            Bitmap.cre…HeightPx, true)\n        }");
        }
        if (!bitmapCreateBitmap.isRecycled()) {
            bitmapCreateBitmap.recycle();
        }
        return bitmapCreateScaledBitmap;
    }

    public final Integer bitmapSize(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return Integer.valueOf(bitmap.getByteCount() / 1048576);
    }
}
