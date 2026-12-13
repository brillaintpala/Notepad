package com.zui.notes.main.ui.edit.spans;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.Spannable;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.analyze.UeAnalyze;
import com.zui.notes.main.R;
import com.zui.notes.main.ui.MainApplication;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.main.widget.rich.ClickImageSpan;
import com.zui.notes.main.widget.rich.SpanClickListener;
import com.zui.notes.utils.Logger;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class TodoSpan extends ClickImageSpan implements SpanClickListener {
    private static final int DEFAULT_PADDING = 20;
    private ForegroundColorSpan mColorSpan;
    private boolean mIsChecked;

    @Override // com.zui.notes.main.widget.rich.SpanOnLongClickListener
    public void onLongClick(NotesEditText notesEditText) {
    }

    public TodoSpan(boolean z) {
        this(z, MainApplication.getInstance().getApplicationContext());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TodoSpan(boolean z, Context context) {
        Drawable drawable;
        if (z) {
            drawable = context.getDrawable(R.drawable.checkbox_pressed);
        } else {
            drawable = context.getDrawable(R.drawable.checkbox_normal);
        }
        super(drawable, 20);
        this.mIsChecked = z;
        this.mColorSpan = getColorSpan();
        if (z) {
            HashMap map = new HashMap();
            UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO125, map);
            Logger.d("notesBigData zno125 toDoSpan: " + map);
        }
    }

    public void resetTodoColors(Spannable spannable, int i, int i2, Context context) {
        super.setDefaultDrawable(isChecked() ? context.getDrawable(R.drawable.checkbox_pressed) : context.getDrawable(R.drawable.checkbox_normal));
        spannable.removeSpan(this.mColorSpan);
        spannable.setSpan(getColorSpan(), i, i2, spannable.getSpanFlags(this));
    }

    public boolean isChecked() {
        return this.mIsChecked;
    }

    public Spannable set(Spannable spannable, int i, int i2, int i3) {
        spannable.setSpan(this, i, i2, i3);
        if (this.mIsChecked) {
            spannable.setSpan(this.mColorSpan, i, i2, i3);
        }
        return spannable;
    }

    public void remove(Spannable spannable) {
        spannable.removeSpan(this);
        spannable.removeSpan(this.mColorSpan);
    }

    public void resetSpanRange(Spannable spannable, int i, int i2) {
        if (i2 > spannable.length()) {
            i2 = spannable.length();
        }
        spannable.setSpan(this, i, i2, spannable.getSpanFlags(this));
        if (this.mIsChecked) {
            spannable.setSpan(this.mColorSpan, i, i2, spannable.getSpanFlags(this));
        }
    }

    public ForegroundColorSpan getColorSpan() {
        int i;
        if (isChecked()) {
            i = R.color.ev_edit_activity_check_text_color;
        } else {
            i = R.color.edit_content_text_color;
        }
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(MainApplication.getInstance().getApplicationContext().getColor(i));
        this.mColorSpan = foregroundColorSpan;
        return foregroundColorSpan;
    }

    public boolean isTouchInDrawable(float f, float f2) {
        if (Utils.isRTL()) {
            if (f <= this.mRight && f >= this.mRight - getShowWidth()) {
                return true;
            }
        } else if (f >= this.mLeft && f <= this.mLeft + getShowWidth() && f2 >= this.mTop && f2 <= this.mTop + getShowHeight()) {
            return true;
        }
        return false;
    }

    @Override // com.zui.notes.main.widget.rich.ZuiDrawableSpan, android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
        super.drawLeadingMargin(canvas, paint, i, i2, i3, i4, i5, charSequence, i6, i7, z, layout);
        setTouchX(i);
        setTouchBottom(i5 - paint.getFontMetricsInt().descent);
        setShowWidth(this.mDrawableWidth);
        setShowHeight(this.mDrawableHeight);
    }

    @Override // com.zui.notes.main.widget.rich.SpanClickListener
    public void onClick(NotesEditText notesEditText) {
        notesEditText.onCheckChanged(this);
        for (TextWatcher textWatcher : (TextWatcher[]) notesEditText.getText().getSpans(0, notesEditText.getText().length(), TextWatcher.class)) {
            textWatcher.afterTextChanged(notesEditText.getText());
        }
    }
}
