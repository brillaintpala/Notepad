package com.zui.notes.main.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import com.zui.notes.utils.Logger;
import okio.Utf8;

/* JADX INFO: loaded from: classes2.dex */
public class ScaledTextView extends TextView {
    private static final String TAG = "ScaledTextView";
    private float mLineY;
    private int mViewWidth;

    public ScaledTextView(Context context) {
        super(context);
    }

    public ScaledTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ScaledTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public ScaledTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        Layout layout = getLayout();
        if (layout == null) {
            Logger.e("layout is null");
            return;
        }
        this.mViewWidth = (getMeasuredWidth() - getPaddingRight()) - getPaddingLeft();
        String string = getText().toString();
        TextPaint paint = getPaint();
        paint.setColor(getCurrentTextColor());
        paint.drawableState = getDrawableState();
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        this.mLineY = fontMetrics.descent - fontMetrics.ascent;
        float lineHeight = getLineHeight();
        Logger.d("textHeight " + lineHeight);
        for (int i = 0; i < layout.getLineCount(); i++) {
            String strSubstring = string.substring(layout.getLineStart(i), layout.getLineEnd(i));
            float fMeasureText = paint.measureText(strSubstring);
            if (needScale(strSubstring, fMeasureText) && !containsEmoji(strSubstring)) {
                drawScaledText(canvas, strSubstring, fMeasureText);
            } else {
                canvas.drawText(strSubstring, 0.0f, this.mLineY, paint);
            }
            this.mLineY += lineHeight;
        }
    }

    private void drawScaledText(Canvas canvas, String str, float f) {
        int i;
        int i2 = 0;
        float fCodePointCount = (this.mViewWidth - f) / (str.codePointCount(0, str.length()) - 1);
        int length = str.length();
        float f2 = 0.0f;
        while (i2 < length) {
            if (Character.isHighSurrogate(str.charAt(i2)) && (i = i2 + 1) < length && Character.isLowSurrogate(str.charAt(i))) {
                CharSequence charSequenceSubSequence = str.subSequence(i2, i2 + 2);
                float fMeasureText = getPaint().measureText(charSequenceSubSequence.toString());
                canvas.drawText(charSequenceSubSequence, 0, charSequenceSubSequence.length(), f2, this.mLineY, getPaint());
                f2 += fMeasureText + fCodePointCount;
                i2 = i;
            } else {
                String strValueOf = String.valueOf(str.charAt(i2));
                float fMeasureText2 = getPaint().measureText(strValueOf);
                canvas.drawText(strValueOf, f2, this.mLineY, getPaint());
                f2 += fMeasureText2 + fCodePointCount;
            }
            i2++;
        }
    }

    private boolean needScale(String str, float f) {
        return str.length() != 0 && ((float) this.mViewWidth) - f < 70.0f;
    }

    public boolean containsEmoji(String str) {
        int iCharAt;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (55296 <= cCharAt && cCharAt <= 56319) {
                int i2 = i + 1;
                if (length > i2 && 118784 <= (iCharAt = ((cCharAt - 55296) * 1024) + (str.charAt(i2) - Utf8.LOG_SURROGATE_HEADER) + 65536) && iCharAt <= 128895) {
                    return true;
                }
            } else {
                if (8448 <= cCharAt && cCharAt <= 10239 && cCharAt != 9787) {
                    return true;
                }
                if (11013 <= cCharAt && cCharAt <= 11015) {
                    return true;
                }
                if (10548 <= cCharAt && cCharAt <= 10549) {
                    return true;
                }
                if ((12951 <= cCharAt && cCharAt <= 12953) || cCharAt == 169 || cCharAt == 174 || cCharAt == 12349 || cCharAt == 12336 || cCharAt == 11093 || cCharAt == 11036 || cCharAt == 11035 || cCharAt == 11088 || cCharAt == 8986) {
                    return true;
                }
                int i3 = i + 1;
                if (length > i3 && str.charAt(i3) == 8419) {
                    return true;
                }
            }
        }
        return false;
    }
}
