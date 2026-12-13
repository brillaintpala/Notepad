package com.zui.notes.main.widget.rich;

import android.text.Layout;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.method.Touch;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.textclassifier.TextLinks;
import android.widget.TextView;
import com.zui.notes.main.edit.NoteMode;
import com.zui.notes.main.ui.edit.spans.EmptyGraffitiSpan;
import com.zui.notes.main.ui.edit.spans.ImageSpan;
import com.zui.notes.main.ui.edit.spans.TodoSpan;
import com.zui.notes.main.ui.edit.spans.VoiceSpan;
import com.zui.notes.main.utils.NoteTaskExecutor;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.utils.Logger;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public class LongClickLinkMovementMethod extends LinkMovementMethod {
    private int lastY;
    private ClickReplacementSpan mClickReplacementSpan;
    private float mLastX;
    private float mLastY;
    private final NotesEditText mNotesEditText;
    private final int mTouchSlop;
    private final long longPressTime = ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout();
    private int imageSpanStart = -1;
    private boolean mIsShow = false;
    private final Runnable selectRunnable = new Runnable() { // from class: com.zui.notes.main.widget.rich.LongClickLinkMovementMethod.1
        @Override // java.lang.Runnable
        public void run() {
            if (LongClickLinkMovementMethod.this.imageSpanStart < 0 || LongClickLinkMovementMethod.this.imageSpanStart >= LongClickLinkMovementMethod.this.mNotesEditText.length()) {
                return;
            }
            LongClickLinkMovementMethod.this.mNotesEditText.setSelection(LongClickLinkMovementMethod.this.imageSpanStart, LongClickLinkMovementMethod.this.imageSpanStart + 1);
        }
    };
    public boolean mHasPerformedLongPress = false;
    private boolean clickMoved = false;
    private long imageTouchTime = -1;

    public LongClickLinkMovementMethod(NotesEditText notesEditText) {
        this.mNotesEditText = notesEditText;
        this.mTouchSlop = ViewConfiguration.get(notesEditText.getContext()).getScaledTouchSlop();
    }

    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.imageTouchTime = -1L;
            this.imageSpanStart = -1;
            this.clickMoved = false;
            this.lastY = (int) motionEvent.getY();
            this.mHasPerformedLongPress = false;
            this.mIsShow = false;
            this.mLastY = motionEvent.getY();
            this.mLastX = motionEvent.getX();
            ClickReplacementSpan clickReplacementSpan = getClickReplacementSpan(textView, spannable, motionEvent);
            this.mClickReplacementSpan = clickReplacementSpan;
            if (clickReplacementSpan == null) {
                textView.setShowSoftInputOnFocus(true);
            }
            NoteTaskExecutor.INSTANCE.removeCallbacks(this.selectRunnable);
            ClickReplacementSpan clickReplacementSpan2 = this.mClickReplacementSpan;
            if (clickReplacementSpan2 != null && !(clickReplacementSpan2 instanceof VoiceSpan) && textView.getSelectionEnd() == textView.getSelectionStart()) {
                this.imageSpanStart = this.mNotesEditText.getText().getSpanStart(this.mClickReplacementSpan);
                this.imageTouchTime = System.currentTimeMillis();
                NoteTaskExecutor.INSTANCE.postDelayed(this.selectRunnable, this.longPressTime);
            }
            this.mNotesEditText.setEnableLongClick(false);
            if (this.mNotesEditText.getMode() == NoteMode.EDIT && (this.mClickReplacementSpan instanceof VoiceSpan)) {
                this.mNotesEditText.setEnableLongClick(true);
                return false;
            }
            ClickReplacementSpan clickReplacementSpan3 = this.mClickReplacementSpan;
            if ((clickReplacementSpan3 instanceof ImageSpan) || (clickReplacementSpan3 instanceof EmptyGraffitiSpan)) {
                this.mNotesEditText.setEnableLongClick(true);
                return false;
            }
            return Touch.onTouchEvent(textView, spannable, motionEvent);
        }
        if (action == 1) {
            ClickReplacementSpan clickReplacementSpan4 = this.mClickReplacementSpan;
            if (clickReplacementSpan4 != null && !(clickReplacementSpan4 instanceof VoiceSpan) && outOfClickArea(textView, motionEvent)) {
                return Touch.onTouchEvent(textView, spannable, motionEvent);
            }
            if (this.imageTouchTime != -1 && System.currentTimeMillis() - this.imageTouchTime > this.longPressTime) {
                if (this.mClickReplacementSpan != null) {
                    this.mHasPerformedLongPress = true;
                }
            } else {
                NoteTaskExecutor.INSTANCE.removeCallbacks(this.selectRunnable);
            }
            ClickReplacementSpan clickReplacementSpan5 = this.mClickReplacementSpan;
            if (clickReplacementSpan5 != null && !this.mHasPerformedLongPress && !this.clickMoved && (!(clickReplacementSpan5 instanceof ImageSpan) || this.mNotesEditText.getMode() != NoteMode.T_MODE || motionEvent.getToolType(0) != 2)) {
                this.mClickReplacementSpan.onClick(this.mNotesEditText);
            }
            clear();
            return Touch.onTouchEvent(textView, spannable, motionEvent);
        }
        if (action != 2) {
            if (action == 3) {
                clear();
                return Touch.onTouchEvent(textView, spannable, motionEvent);
            }
            return Touch.onTouchEvent(textView, spannable, motionEvent);
        }
        float y = motionEvent.getY();
        int iAbs = Math.abs((int) (this.lastY - y));
        float eventTime = motionEvent.getEventTime() - motionEvent.getDownTime();
        if (iAbs > this.mTouchSlop && eventTime < this.longPressTime) {
            this.imageTouchTime = -1L;
            this.imageSpanStart = -1;
            NoteTaskExecutor.INSTANCE.removeCallbacks(this.selectRunnable);
            this.lastY = (int) y;
            this.clickMoved = true;
        }
        if (this.mNotesEditText.getMode() != NoteMode.SHOW && (this.mClickReplacementSpan instanceof EmptyGraffitiSpan)) {
            this.mNotesEditText.setEnableLongClick(true);
            return false;
        }
        if (!this.mIsShow && isLongPressed(this.mLastX, this.mLastY, motionEvent.getX(), motionEvent.getY(), motionEvent.getDownTime(), motionEvent.getEventTime(), 300L)) {
            VoiceSpan voiceSpanCheckVoiceArea = this.mNotesEditText.checkVoiceArea((int) motionEvent.getX(), (int) motionEvent.getY());
            ImageSpan imageSpanCheckImageArea = this.mNotesEditText.checkImageArea((int) motionEvent.getX(), (int) motionEvent.getY());
            if (this.mNotesEditText.getMode() != NoteMode.SHOW && this.mNotesEditText.longClickActions(voiceSpanCheckVoiceArea, imageSpanCheckImageArea)) {
                this.mIsShow = true;
                return false;
            }
        }
        boolean zOnTouchEvent = Touch.onTouchEvent(textView, spannable, motionEvent);
        Logger.e("LongClickLinkMovementMethod move:" + zOnTouchEvent);
        return zOnTouchEvent;
    }

    public static boolean clickClickableSpan(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 1 || action == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            int totalPaddingLeft = x - textView.getTotalPaddingLeft();
            int totalPaddingTop = y - textView.getTotalPaddingTop();
            int scrollX = totalPaddingLeft + textView.getScrollX();
            int scrollY = totalPaddingTop + textView.getScrollY();
            Layout layout = textView.getLayout();
            int lineForVertical = layout.getLineForVertical(scrollY);
            int offsetForHorizontal = layout.getOffsetForHorizontal(lineForVertical, scrollX);
            if (outOfClickArea(scrollX, scrollY, layout, lineForVertical)) {
                return false;
            }
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            if (clickableSpanArr.length != 0) {
                ClickableSpan clickableSpan = clickableSpanArr[0];
                try {
                    if (action == 1) {
                        if (clickableSpan instanceof TextLinks.TextLinkSpan) {
                            Method declaredMethod = TextLinks.TextLinkSpan.class.getDeclaredMethod("onClick", View.class, Integer.class);
                            declaredMethod.setAccessible(true);
                            declaredMethod.invoke(clickableSpan, textView, 0);
                        } else {
                            clickableSpan.onClick(textView);
                        }
                    } else if (textView.getContext().getApplicationInfo().targetSdkVersion >= 28) {
                        Method declaredMethod2 = TextView.class.getDeclaredMethod("hideFloatingToolbar", Integer.class);
                        declaredMethod2.setAccessible(true);
                        declaredMethod2.invoke(textView, 200);
                    }
                } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
                }
                return true;
            }
        }
        return false;
    }

    private boolean outOfClickArea(TextView textView, MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        int totalPaddingLeft = x - textView.getTotalPaddingLeft();
        int totalPaddingTop = y - textView.getTotalPaddingTop();
        int scrollX = totalPaddingLeft + textView.getScrollX();
        int scrollY = totalPaddingTop + textView.getScrollY();
        Layout layout = textView.getLayout();
        return outOfClickArea(scrollX, scrollY, layout, layout.getLineForVertical(scrollY));
    }

    private static boolean outOfClickArea(int i, int i2, Layout layout, int i3) {
        float f = i;
        return f > layout.getLineRight(i3) || i2 > layout.getLineBottom(i3) || f < layout.getLineLeft(i3);
    }

    private void clear() {
        NoteTaskExecutor.INSTANCE.removeCallbacks(this.selectRunnable);
        this.mHasPerformedLongPress = false;
        this.mClickReplacementSpan = null;
    }

    public ClickReplacementSpan getClickReplacementSpan(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        int x = (((int) motionEvent.getX()) - textView.getTotalPaddingLeft()) + textView.getScrollX();
        int y = (((int) motionEvent.getY()) - textView.getTotalPaddingTop()) + textView.getScrollY();
        Layout layout = textView.getLayout();
        int lineForVertical = layout.getLineForVertical(y);
        for (ClickReplacementSpan clickReplacementSpan : (ClickReplacementSpan[]) spannable.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), ClickReplacementSpan.class)) {
            if (!(clickReplacementSpan instanceof ImageSpan)) {
                return clickReplacementSpan;
            }
            int spanStart = this.mNotesEditText.getText().getSpanStart(clickReplacementSpan);
            int spanEnd = this.mNotesEditText.getText().getSpanEnd(clickReplacementSpan);
            float primaryHorizontal = layout.getPrimaryHorizontal(spanStart);
            float primaryHorizontal2 = layout.getPrimaryHorizontal(spanEnd);
            float f = x;
            if (primaryHorizontal <= f && f <= primaryHorizontal2) {
                return clickReplacementSpan;
            }
        }
        return null;
    }

    public static EmptyGraffitiSpan getEmptyGraffitiSpan(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        int y = (((int) motionEvent.getY()) - textView.getTotalPaddingTop()) + textView.getScrollY();
        Layout layout = textView.getLayout();
        int lineForVertical = layout.getLineForVertical(y);
        EmptyGraffitiSpan[] emptyGraffitiSpanArr = (EmptyGraffitiSpan[]) spannable.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), EmptyGraffitiSpan.class);
        for (EmptyGraffitiSpan emptyGraffitiSpan : emptyGraffitiSpanArr) {
            if (emptyGraffitiSpan != null) {
                return emptyGraffitiSpan;
            }
        }
        return null;
    }

    private boolean positionWithinTag(int i, Spannable spannable, Object obj) {
        return i >= spannable.getSpanStart(obj) && i <= spannable.getSpanEnd(obj);
    }

    private ClickImageSpan getTodoSpan(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        int x = (((int) motionEvent.getX()) - textView.getTotalPaddingLeft()) + textView.getScrollX();
        int y = (((int) motionEvent.getY()) - textView.getTotalPaddingTop()) + textView.getScrollY();
        Layout layout = textView.getLayout();
        int lineForVertical = layout.getLineForVertical(y);
        ClickImageSpan[] clickImageSpanArr = (ClickImageSpan[]) spannable.getSpans(layout.getLineStart(lineForVertical), layout.getLineEnd(lineForVertical), ClickImageSpan.class);
        for (ClickImageSpan clickImageSpan : clickImageSpanArr) {
            if ((clickImageSpan instanceof TodoSpan) && ((TodoSpan) clickImageSpan).isTouchIn(x, y)) {
                return clickImageSpan;
            }
        }
        return null;
    }

    private boolean isLongPressed(float f, float f2, float f3, float f4, long j, long j2, long j3) {
        return Math.abs(f3 - f) <= 10.0f && Math.abs(f4 - f2) <= 10.0f && j2 - j >= j3;
    }
}
