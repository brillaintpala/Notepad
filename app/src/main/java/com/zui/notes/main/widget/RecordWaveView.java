package com.zui.notes.main.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.zui.notes.main.R;
import com.zui.notes.utils.Logger;

/* JADX INFO: loaded from: classes2.dex */
public class RecordWaveView extends SurfaceView implements SurfaceHolder.Callback, Runnable {
    private static int PICTURE_BUFFER_SIZE = 300;
    private static final int TIME_IN_FRAME = 30;
    private static final float WIDTH_PER_POINT = 6.0f;
    public static int mCacheCount = 1000;
    public static int mFrameCount;
    private static final Object mViewHolderLock = new Object();
    public static int oldFrameCount;
    private int axisY;
    private int curPos;
    private int mBgColor;
    private float[] mBuffer;
    private Canvas mCanvas;
    private Thread mDrawingThread;
    private float mHeightFactor;
    private boolean mIsDrawing;
    private int mLastIndex;
    private Paint mPaintWave;
    private SurfaceHolder mViewHolder;
    private int mWinHeight;
    private int mWinWidth;
    private Surface surface;

    public RecordWaveView(Context context) {
        super(context);
        this.surface = null;
        this.mBgColor = 0;
        initView();
    }

    public RecordWaveView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.surface = null;
        this.mBgColor = 0;
        initView();
    }

    public RecordWaveView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.surface = null;
        this.mBgColor = 0;
        initView();
    }

    public void onVolumeChanged(float f) {
        synchronized (RecordWaveView.class) {
            try {
                float[] fArr = this.mBuffer;
                int i = this.mLastIndex;
                fArr[i % mFrameCount] = f;
                this.mLastIndex = i + 1;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void setDataAndShow(float[] fArr) {
        if (fArr == null || fArr.length <= 0) {
            Logger.e("setVolumeData, data is empty!");
            return;
        }
        for (float f : fArr) {
            onVolumeChanged(f);
        }
        draw();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        Logger.d("surfaceCreated: ");
        this.surface = surfaceHolder.getSurface();
        this.mViewHolder = surfaceHolder;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        synchronized (RecordWaveView.class) {
            Logger.d("width[" + i2 + "], height[" + i3 + "]");
            this.mWinWidth = i2;
            this.mWinHeight = i3;
            this.mHeightFactor = (i3 / 3.0f) / 5000.0f;
            Logger.d("height factor: " + this.mHeightFactor);
            mFrameCount = (int) (this.mWinWidth / WIDTH_PER_POINT);
            Logger.e("w[" + this.mWinWidth + "], h[" + this.mWinHeight + "], frame count: " + mFrameCount);
            this.mBuffer = new float[mFrameCount];
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.mIsDrawing = false;
        if (this.surface != null) {
            Logger.d("surfaceDestroyed(): releasing surface");
            this.surface.release();
        }
        this.mViewHolder = null;
        clean();
        Logger.i("surface destroyed");
    }

    @Override // java.lang.Runnable
    public void run() {
        while (this.mIsDrawing) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (mViewHolderLock) {
                this.mCanvas = this.mViewHolder.lockCanvas();
                draw();
                try {
                    this.mViewHolder.unlockCanvasAndPost(this.mCanvas);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
            if (iCurrentTimeMillis < 30) {
                try {
                    Thread.sleep(30 - iCurrentTimeMillis);
                } catch (InterruptedException e2) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public void draw() {
        SurfaceHolder surfaceHolder = this.mViewHolder;
        if (surfaceHolder == null) {
            Logger.e("mViewHolder is null!");
            return;
        }
        Canvas canvasLockCanvas = surfaceHolder.lockCanvas();
        this.mCanvas = canvasLockCanvas;
        if (canvasLockCanvas == null) {
            Logger.e("error: null canvas");
            return;
        }
        int color = getResources().getColor(R.color.wave_view_bg_color);
        this.mBgColor = color;
        this.mCanvas.drawColor(color);
        synchronized (RecordWaveView.class) {
            this.curPos = this.mLastIndex % mFrameCount;
            this.axisY = this.mWinHeight / 2;
            for (int i = 0; i < mFrameCount; i++) {
                drawFrame(i);
            }
        }
        try {
            this.mViewHolder.unlockCanvasAndPost(this.mCanvas);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void drawFrame(int i) {
        float f = i * WIDTH_PER_POINT;
        try {
            float f2 = this.mBuffer[this.curPos] * this.mHeightFactor;
            Canvas canvas = this.mCanvas;
            int i2 = this.axisY;
            canvas.drawLine(f, i2 - f2, f, i2 + f2, this.mPaintWave);
        } catch (Exception e) {
            e.printStackTrace();
        }
        int i3 = this.curPos + 1;
        this.curPos = i3;
        if (i3 >= mFrameCount) {
            this.curPos = 0;
        }
    }

    private void initView() {
        Logger.d("initView");
        initDraw();
        getHolder().addCallback(this);
        setFocusable(true);
        setFocusableInTouchMode(true);
        setKeepScreenOn(true);
    }

    private void initDraw() {
        Paint paint = new Paint();
        this.mPaintWave = paint;
        paint.setColor(getResources().getColor(R.color.wave_view_wave_color));
        this.mPaintWave.setStrokeWidth(3.0f);
        this.mPaintWave.setStyle(Paint.Style.STROKE);
        this.mPaintWave.setAntiAlias(true);
    }

    private void clean() {
        Logger.d("clean()");
        Thread thread = this.mDrawingThread;
        if (thread != null) {
            try {
                try {
                    thread.join();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } finally {
                this.mDrawingThread = null;
            }
        }
    }
}
