package com.zui.notes.main.ui.guide.adapter;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import com.zui.notes.main.R;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes2.dex */
public class CircleIndicator extends View {
    private static final int DEFAULT_INDICATOR_COUNT = 3;
    private static final int DEFAULT_INDICATOR_MARGIN = 20;
    private static final int DEFAULT_INDICATOR_NORMAL_COLOR = -7829368;
    private static final int DEFAULT_INDICATOR_RADIUS = 5;
    private static final int DEFAULT_INDICATOR_SELECTED_COLOR = -16777216;
    private static final String TAG = "CircleIndicator";
    private final int DEFAULT_INDICATOR_MODE;
    private final int DEFAULT_INDICATOR_ORIENTATION;
    private int mCount;
    private int mCurrentSelectPosition;
    private float mIndicatorSelectX;
    private float mIndicatorSelectY;
    private float mMargin;
    private Mode mMode;
    private int mNormalColor;
    private Orientation mOrientation;
    private Paint mPaint;
    private Path mPath;
    private float mRadius;
    private int mSelectedColor;
    private int mViewHeight;
    private int mViewWidth;

    public enum Mode {
        INSIDE,
        OUTSIDE,
        SOLO
    }

    public enum Orientation {
        HORIZONTAL,
        VERTICAL
    }

    public CircleIndicator(Context context) {
        super(context);
        int iOrdinal = Mode.SOLO.ordinal();
        this.DEFAULT_INDICATOR_MODE = iOrdinal;
        int iOrdinal2 = Orientation.HORIZONTAL.ordinal();
        this.DEFAULT_INDICATOR_ORIENTATION = iOrdinal2;
        this.mOrientation = Orientation.values()[iOrdinal2];
        this.mMode = Mode.values()[iOrdinal];
        this.mCount = 3;
        this.mRadius = 5.0f;
        this.mMargin = 20.0f;
        this.mNormalColor = DEFAULT_INDICATOR_NORMAL_COLOR;
        this.mSelectedColor = -16777216;
        init(context, null);
    }

    public CircleIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        int iOrdinal = Mode.SOLO.ordinal();
        this.DEFAULT_INDICATOR_MODE = iOrdinal;
        int iOrdinal2 = Orientation.HORIZONTAL.ordinal();
        this.DEFAULT_INDICATOR_ORIENTATION = iOrdinal2;
        this.mOrientation = Orientation.values()[iOrdinal2];
        this.mMode = Mode.values()[iOrdinal];
        this.mCount = 3;
        this.mRadius = 5.0f;
        this.mMargin = 20.0f;
        this.mNormalColor = DEFAULT_INDICATOR_NORMAL_COLOR;
        this.mSelectedColor = -16777216;
        init(context, attributeSet);
    }

    public CircleIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int iOrdinal = Mode.SOLO.ordinal();
        this.DEFAULT_INDICATOR_MODE = iOrdinal;
        int iOrdinal2 = Orientation.HORIZONTAL.ordinal();
        this.DEFAULT_INDICATOR_ORIENTATION = iOrdinal2;
        this.mOrientation = Orientation.values()[iOrdinal2];
        this.mMode = Mode.values()[iOrdinal];
        this.mCount = 3;
        this.mRadius = 5.0f;
        this.mMargin = 20.0f;
        this.mNormalColor = DEFAULT_INDICATOR_NORMAL_COLOR;
        this.mSelectedColor = -16777216;
        init(context, attributeSet);
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i2);
        if (mode == 1073741824) {
            this.mViewWidth = size;
        } else {
            this.mViewWidth = getWidth();
        }
        if (mode2 == 1073741824) {
            this.mViewHeight = size2;
        } else {
            this.mViewHeight = getHeight();
        }
        setMeasuredDimension(this.mViewWidth, this.mViewHeight);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        drawIndicators(canvas);
        drawSelectIndicator(canvas);
        canvas.restore();
    }

    private void init(Context context, AttributeSet attributeSet) {
        this.mPaint = new Paint(1);
        this.mPath = new Path();
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.CircleIndicator);
        this.mMode = Mode.values()[typedArrayObtainStyledAttributes.getInt(R.styleable.CircleIndicator_ci_mode, this.DEFAULT_INDICATOR_MODE)];
        this.mOrientation = Orientation.values()[typedArrayObtainStyledAttributes.getInt(R.styleable.CircleIndicator_ci_orientation, this.DEFAULT_INDICATOR_ORIENTATION)];
        this.mCount = typedArrayObtainStyledAttributes.getInt(R.styleable.CircleIndicator_ci_count, 3);
        this.mRadius = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CircleIndicator_ci_radius, 5);
        this.mMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.CircleIndicator_ci_margin, 20);
        this.mNormalColor = typedArrayObtainStyledAttributes.getColor(R.styleable.CircleIndicator_ci_normalColor, DEFAULT_INDICATOR_NORMAL_COLOR);
        this.mSelectedColor = typedArrayObtainStyledAttributes.getColor(R.styleable.CircleIndicator_ci_selectedColor, -16777216);
        typedArrayObtainStyledAttributes.recycle();
    }

    private void drawIndicators(Canvas canvas) {
        canvas.save();
        this.mPaint.setColor(this.mNormalColor);
        float f = this.mViewWidth >> 1;
        float f2 = this.mViewHeight >> 1;
        for (int i = 0; i < this.mCount; i++) {
            if (Orientation.HORIZONTAL == this.mOrientation) {
                canvas.drawCircle(calculateIndicatorX(i), f2, this.mRadius, this.mPaint);
            } else {
                canvas.drawCircle(f, calculateIndicatorY(i), this.mRadius, this.mPaint);
            }
        }
        canvas.restore();
    }

    private void drawSelectIndicator(Canvas canvas) {
        canvas.save();
        this.mPaint.setColor(this.mSelectedColor);
        float f = this.mViewWidth >> 1;
        float f2 = this.mViewHeight >> 1;
        if (Mode.INSIDE == this.mMode) {
            this.mPath.reset();
            for (int i = 0; i < this.mCount; i++) {
                if (Orientation.HORIZONTAL == this.mOrientation) {
                    this.mPath.addCircle(calculateIndicatorX(i), f2, this.mRadius, Path.Direction.CW);
                } else {
                    this.mPath.addCircle(f, calculateIndicatorY(i), this.mRadius, Path.Direction.CW);
                }
            }
            canvas.clipPath(this.mPath);
        }
        if (0.0f == this.mIndicatorSelectX || 0.0f == this.mIndicatorSelectY) {
            if (Orientation.HORIZONTAL == this.mOrientation) {
                this.mIndicatorSelectX = calculateIndicatorX(this.mCurrentSelectPosition);
                this.mIndicatorSelectY = f2;
            } else {
                this.mIndicatorSelectX = f;
                this.mIndicatorSelectY = calculateIndicatorY(this.mCurrentSelectPosition);
            }
        }
        canvas.drawCircle(this.mIndicatorSelectX, this.mIndicatorSelectY, this.mRadius, this.mPaint);
        canvas.restore();
    }

    private float calculateIndicatorX(int i) {
        int i2 = this.mCount;
        float f = this.mRadius;
        float f2 = this.mMargin;
        float f3 = i;
        return ((this.mViewWidth >> 1) - ((((i2 * f) * 2.0f) + ((i2 - 1) * f2)) / 2.0f)) + f + (f2 * f3) + (f3 * f * 2.0f);
    }

    private float calculateIndicatorY(int i) {
        int i2 = this.mCount;
        float f = this.mRadius;
        float f2 = this.mMargin;
        float f3 = i;
        return ((this.mViewHeight >> 1) - ((((i2 * f) * 2.0f) + ((i2 - 1) * f2)) / 2.0f)) + f + (f2 * f3) + (f3 * f * 2.0f);
    }

    public void setPosition(int i) {
        this.mCurrentSelectPosition = i;
        if (Orientation.HORIZONTAL == this.mOrientation) {
            float fCalculateIndicatorX = calculateIndicatorX(i);
            if (isFloatEqualsAnother(fCalculateIndicatorX, this.mIndicatorSelectX)) {
                return;
            }
            this.mIndicatorSelectX = fCalculateIndicatorX;
            invalidate();
            return;
        }
        float fCalculateIndicatorY = calculateIndicatorY(i);
        if (isFloatEqualsAnother(fCalculateIndicatorY, this.mIndicatorSelectY)) {
            return;
        }
        this.mIndicatorSelectY = fCalculateIndicatorY;
        invalidate();
    }

    private boolean isFloatEqualsAnother(float f, float f2) {
        return new BigDecimal(String.valueOf(f)).compareTo(new BigDecimal(String.valueOf(f2))) == 0;
    }

    public void setPosition(int i, float f) {
        if (0.0f >= f) {
            this.mCurrentSelectPosition = i;
        }
        if (this.mMode == Mode.SOLO) {
            setPosition(this.mCurrentSelectPosition);
        } else if (Orientation.HORIZONTAL == this.mOrientation) {
            this.mIndicatorSelectX = calculateIndicatorX(i) + (f * ((this.mRadius * 2.0f) + this.mMargin));
            invalidate();
        } else {
            this.mIndicatorSelectY = calculateIndicatorY(i) + (f * ((this.mRadius * 2.0f) + this.mMargin));
            invalidate();
        }
    }

    public Orientation getOrientation() {
        return this.mOrientation;
    }

    public void setOrientation(Orientation orientation) {
        if (orientation != Orientation.HORIZONTAL && orientation != Orientation.VERTICAL) {
            throw new IllegalArgumentException("invalid orientation:" + orientation);
        }
        if (orientation == this.mOrientation) {
            return;
        }
        this.mOrientation = orientation;
        invalidate();
    }

    public void setMode(Mode mode) {
        if (mode != this.mMode) {
            this.mMode = mode;
            invalidate();
        }
    }

    public void setCount(int i) {
        if (i <= 0) {
            throw new RuntimeException("ERROR: invalid count.");
        }
        if (i != this.mCount) {
            this.mCount = i;
            invalidate();
        }
    }

    public void setRadius(float f) {
        if (f != this.mRadius) {
            this.mRadius = f;
            invalidate();
        }
    }

    public void setMargin(float f) {
        if (f != this.mMargin) {
            this.mMargin = f;
            invalidate();
        }
    }

    public void setNormalColor(int i) {
        if (i != this.mNormalColor) {
            this.mNormalColor = i;
            invalidate();
        }
    }

    public void setSelectedColor(int i) {
        if (i != this.mSelectedColor) {
            this.mSelectedColor = i;
            invalidate();
        }
    }
}
