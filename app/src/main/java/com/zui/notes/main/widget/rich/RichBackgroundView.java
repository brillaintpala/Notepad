package com.zui.notes.main.widget.rich;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.edit.NoteMode;
import com.zui.notes.main.ui.viewmodel.NoteGraffitiHelper;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.main.widget.tuya.SdkCustomView;
import com.zui.notes.utils.Logger;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RichBackgroundView extends FrameLayout {
    private boolean mAddGraffitiViewFirstDown;
    private SdkCustomView mCurGraffitiView;
    private int mDiffWidth;
    private boolean mIsDoingMakeUpPoints;
    private boolean mIsInterceptTouchEvent;
    private List<MotionEvent> mMakeUpPointList;
    private NotesEditText mNotesEditText;

    public RichBackgroundView(Context context) {
        super(context);
        this.mDiffWidth = -1;
        this.mMakeUpPointList = new ArrayList();
        this.mAddGraffitiViewFirstDown = false;
        this.mIsDoingMakeUpPoints = false;
        this.mIsInterceptTouchEvent = false;
    }

    public RichBackgroundView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDiffWidth = -1;
        this.mMakeUpPointList = new ArrayList();
        this.mAddGraffitiViewFirstDown = false;
        this.mIsDoingMakeUpPoints = false;
        this.mIsInterceptTouchEvent = false;
    }

    public RichBackgroundView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mDiffWidth = -1;
        this.mMakeUpPointList = new ArrayList();
        this.mAddGraffitiViewFirstDown = false;
        this.mIsDoingMakeUpPoints = false;
        this.mIsInterceptTouchEvent = false;
    }

    public RichBackgroundView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mDiffWidth = -1;
        this.mMakeUpPointList = new ArrayList();
        this.mAddGraffitiViewFirstDown = false;
        this.mIsDoingMakeUpPoints = false;
        this.mIsInterceptTouchEvent = false;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.mNotesEditText = (NotesEditText) findViewById(R.id.edit_content);
    }

    public void setCustomView(SdkCustomView sdkCustomView) {
        this.mCurGraffitiView = sdkCustomView;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i > i3) {
            this.mDiffWidth = i - i3;
        }
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        SdkCustomView sdkCustomView;
        Logger.i("dispatchTouchEvent: action = " + motionEvent.getActionMasked() + " , mIsInterceptTouchEvent = " + this.mIsInterceptTouchEvent);
        if (this.mIsInterceptTouchEvent && motionEvent.getAction() != 3) {
            if ((motionEvent.getAction() == 2 || motionEvent.getAction() == 1) && (sdkCustomView = this.mCurGraffitiView) != null && sdkCustomView.getVisibility() == 0 && this.mCurGraffitiView.isPainting()) {
                Logger.w("Intercept Touch Event, set ACTION_CANCEL to mCurGraffitiView");
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.setAction(3);
                this.mCurGraffitiView.dispatchTouchEvent(motionEventObtain);
            }
            if (motionEvent.getAction() == 1) {
                this.mIsInterceptTouchEvent = false;
            }
            return true;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.mIsInterceptTouchEvent = false;
        }
        return dealWitchAddNewGraffitiViewAndEvent(motionEvent) || super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return isTouchInGraffitiView() || super.onTouchEvent(motionEvent);
    }

    public boolean isTouchInGraffitiView() {
        SdkCustomView sdkCustomView = this.mCurGraffitiView;
        return sdkCustomView != null && sdkCustomView.getVisibility() == 0;
    }

    public boolean dealWitchAddNewGraffitiViewAndEvent(MotionEvent motionEvent) {
        SdkCustomView sdkCustomView;
        if (motionEvent.getActionMasked() == 0) {
            boolean z = motionEvent.getToolType(0) == 2;
            NoteMode mode = this.mNotesEditText.getMode();
            this.mCurGraffitiView = RichUtils.INSTANCE.isTouchInGraffitiView(this, motionEvent);
            Logger.d("DOWN isPenStyle = " + z + " mode = " + mode);
            if (mode == NoteMode.T_MODE) {
                SdkCustomView sdkCustomView2 = this.mCurGraffitiView;
                if (sdkCustomView2 != null && sdkCustomView2.getVisibility() == 0) {
                    NoteGraffitiHelper.getInstance().bindGraffitiView(this.mCurGraffitiView);
                }
                return false;
            }
            SdkCustomView sdkCustomView3 = this.mCurGraffitiView;
            if (sdkCustomView3 != null && sdkCustomView3.getVisibility() == 0) {
                if (z && mode != NoteMode.PEN) {
                    NoteGraffitiHelper.getInstance().setMode(NoteMode.PEN);
                }
                NoteGraffitiHelper.getInstance().bindGraffitiView(this.mCurGraffitiView);
            }
            if ((z || supportFingerGraffit(motionEvent)) && ((sdkCustomView = this.mCurGraffitiView) == null || sdkCustomView.getVisibility() != 0)) {
                SdkCustomView sdkCustomViewOnAddNewGraffitiView = NoteGraffitiHelper.getInstance().onAddNewGraffitiView(motionEvent);
                this.mCurGraffitiView = sdkCustomViewOnAddNewGraffitiView;
                if (sdkCustomViewOnAddNewGraffitiView != null) {
                    if (mode != NoteMode.PEN) {
                        NoteGraffitiHelper.getInstance().setMode(NoteMode.PEN);
                    }
                    this.mCurGraffitiView.updateNewGraffitiTool();
                    NoteGraffitiHelper.getInstance().bindGraffitiView(this.mCurGraffitiView);
                    this.mAddGraffitiViewFirstDown = true;
                    this.mIsDoingMakeUpPoints = false;
                    this.mMakeUpPointList.add(MotionEvent.obtain(motionEvent));
                    return true;
                }
            }
        }
        if ((motionEvent.getAction() == 2 || motionEvent.getAction() == 1 || motionEvent.getActionMasked() == 5) && this.mAddGraffitiViewFirstDown && !this.mIsDoingMakeUpPoints) {
            this.mMakeUpPointList.add(MotionEvent.obtain(motionEvent));
        }
        onDoingMakeUpPointsToGraffitiView(motionEvent);
        if (motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) {
            this.mAddGraffitiViewFirstDown = false;
            this.mMakeUpPointList.clear();
        }
        return false;
    }

    private boolean supportFingerGraffit(MotionEvent motionEvent) {
        boolean z = NoteMode.PEN == this.mNotesEditText.getMode();
        boolean z2 = motionEvent.getToolType(0) != 2;
        boolean zEquals = "1".equals(Utils.getStringFromSharedPreferences(Constants.FINGERPAINTING, "1"));
        Logger.d("supportFingerGraffit: supportMode = " + z + ", supportFinger = " + zEquals + " ,isFingerStyle = " + z2);
        return z && zEquals && z2;
    }

    private void onDoingMakeUpPointsToGraffitiView(MotionEvent motionEvent) {
        int i;
        if (!this.mAddGraffitiViewFirstDown) {
            Logger.w("not make up points to graffitiView");
            return;
        }
        SdkCustomView sdkCustomView = this.mCurGraffitiView;
        if (sdkCustomView == null || sdkCustomView.getVisibility() != 0 || !this.mCurGraffitiView.isViewPrepared()) {
            Logger.w("graffitiView is not prepared");
            return;
        }
        int top = this.mCurGraffitiView.getTop();
        int marginStart = ((ViewGroup.MarginLayoutParams) this.mCurGraffitiView.getLayoutParams()).getMarginStart();
        int size = this.mMakeUpPointList.size();
        if (size > 0 && !this.mIsDoingMakeUpPoints) {
            boolean z = true;
            this.mIsDoingMakeUpPoints = true;
            Logger.d("start make up point to graffitiView");
            if (this.mDiffWidth == -1) {
                i = -1;
                break;
            }
            i = 0;
            float x = 0.0f;
            float f = 0.0f;
            while (true) {
                if (i >= size) {
                    i = -1;
                    break;
                }
                MotionEvent motionEvent2 = this.mMakeUpPointList.get(i);
                float x2 = motionEvent2.getX() - x;
                float fAbs = Math.abs(motionEvent2.getX() - motionEvent2.getRawX());
                Logger.d("makeUpPointToGraffitiView i: " + i + "; isSwipeRight: true; diffRawX: " + fAbs + "; lastDiffRawX: " + f + "; rawX: " + motionEvent2.getRawX());
                if (i > 0 && f != fAbs) {
                    if (x2 > 0.0f) {
                        break;
                    }
                    z = false;
                    break;
                } else {
                    i++;
                    f = fAbs;
                    x = motionEvent2.getX();
                }
            }
            for (int i2 = 0; i2 < size; i2++) {
                MotionEvent motionEvent3 = this.mMakeUpPointList.get(i2);
                if (i2 < i) {
                    int i3 = this.mDiffWidth;
                    if (!z) {
                        i3 = -i3;
                    }
                    motionEvent3.offsetLocation(i3, 0.0f);
                }
                motionEvent3.offsetLocation(-marginStart, -top);
                Logger.d("event:: x: " + motionEvent3.getX() + "; y: " + motionEvent3.getY() + "; action: " + motionEvent3.getAction());
                this.mCurGraffitiView.dispatchTouchEvent(motionEvent3);
                motionEvent3.offsetLocation(marginStart, top);
            }
            Logger.d("end make up point to graffitiView");
            this.mMakeUpPointList.clear();
            this.mDiffWidth = -1;
            return;
        }
        motionEvent.offsetLocation(-marginStart, -top);
        this.mCurGraffitiView.dispatchTouchEvent(motionEvent);
        motionEvent.offsetLocation(marginStart, top);
    }

    public void setIsInterceptTouchEvent(boolean z) {
        this.mIsInterceptTouchEvent = z;
    }
}
