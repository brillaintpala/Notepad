package com.zui.notes.main.ui.edit.spans;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Spannable;
import android.text.TextUtils;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.ui.MainApplication;
import com.zui.notes.main.utils.NoteTaskExecutor;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.main.widget.rich.ClickReplacementSpan;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: VoiceSpan.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JP\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00122\u0006\u0010?\u001a\u00020\u00122\u0006\u00104\u001a\u00020@2\u0006\u0010A\u001a\u00020\u00122\u0006\u00106\u001a\u00020\u00122\u0006\u0010B\u001a\u00020\u00122\u0006\u0010C\u001a\u00020\u0015H\u0016J(\u0010D\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010E\u001a\u00020\u00122\u0006\u00104\u001a\u00020@2\u0006\u0010A\u001a\u00020\u0012H\u0002J(\u0010F\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010E\u001a\u00020\u00122\u0006\u00104\u001a\u00020@2\u0006\u0010A\u001a\u00020\u0012H\u0002J(\u0010G\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010E\u001a\u00020\u00122\u0006\u00104\u001a\u00020@2\u0006\u0010A\u001a\u00020\u0012H\u0002J2\u0010H\u001a\u00020\u00122\u0006\u0010C\u001a\u00020\u00152\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\u00122\u0006\u0010?\u001a\u00020\u00122\b\u0010I\u001a\u0004\u0018\u00010JH\u0016J\u0010\u0010K\u001a\u0002092\u0006\u0010L\u001a\u00020\"H\u0016J\u0010\u0010M\u001a\u0002092\u0006\u0010N\u001a\u00020\"H\u0016J \u0010O\u001a\u0002092\u0006\u0010P\u001a\u00020Q2\u0006\u0010>\u001a\u00020\u00122\u0006\u0010?\u001a\u00020\u0012H\u0016J\u0010\u0010R\u001a\u0002092\b\u0010N\u001a\u0004\u0018\u00010\"J\u0010\u0010S\u001a\u0002092\b\u0010N\u001a\u0004\u0018\u00010\"J\u0010\u0010T\u001a\u0002092\b\u0010N\u001a\u0004\u0018\u00010\"J\u0006\u0010U\u001a\u000209R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010'\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001e\"\u0004\b)\u0010 R\u000e\u0010*\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010+\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0006\"\u0004\b-\u0010\bR\u001a\u0010.\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001e\"\u0004\b0\u0010 R\u0014\u00101\u001a\u00020\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0006R\u001e\u00104\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b5\u0010\u001eR\u001e\u00106\u001a\u00020\u00122\u0006\u00103\u001a\u00020\u0012@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b7\u0010\u001e¨\u0006V"}, d2 = {"Lcom/zui/notes/main/ui/edit/spans/VoiceSpan;", "Lcom/zui/notes/main/widget/rich/ClickReplacementSpan;", "()V", "fileName", "", "getFileName", "()Ljava/lang/String;", "setFileName", "(Ljava/lang/String;)V", "folder", "getFolder", "setFolder", "isEditing", "", "()Z", "setEditing", "(Z)V", "lengthScale", "", "mAnimalRunning", "mBubblePaint", "Landroid/graphics/Paint;", "mClickedPaint", "mContext", "Landroid/content/Context;", "mImgArray", "", "mImgClickArray", "mLongClickState", "getMLongClickState", "()I", "setMLongClickState", "(I)V", "mNotes", "Lcom/zui/notes/main/widget/NotesEditText;", "mRunnable", "Ljava/lang/Runnable;", "mVoiceArray", "mVoiceItemPaint", "mVoiceLength", "getMVoiceLength", "setMVoiceLength", "mVoiceTextColorArray", "result", "getResult", "setResult", "timeLength", "getTimeLength", "setTimeLength", "timeText", "getTimeText", "<set-?>", "x", "getX", "y", "getY", "draw", "", Constants.CANVAS_NAME, "Landroid/graphics/Canvas;", "text", "", "start", Constants.LOCATION_END, "", "top", "bottom", "paint", "drawVoiceBubble", "width", "drawVoiceIcon", "drawVoiceText", "getSize", "fm", "Landroid/graphics/Paint$FontMetricsInt;", "onClick", "notesEditText", "onLongClick", "editText", "resetSpanRange", "spannable", "Landroid/text/Spannable;", "startLongClick", "startVoiceAnim", "stopLongClick", "stopVoiceAnim", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class VoiceSpan extends ClickReplacementSpan {
    private String fileName;
    private String folder;
    private boolean isEditing;
    private final int lengthScale = 4;
    private int mAnimalRunning;
    private final Paint mBubblePaint;
    private final Paint mClickedPaint;
    private final Context mContext;
    private final int[] mImgArray;
    private final int[] mImgClickArray;
    private int mLongClickState;
    private NotesEditText mNotes;
    private Runnable mRunnable;
    private final int[] mVoiceArray;
    private final Paint mVoiceItemPaint;
    private int mVoiceLength;
    private final int[] mVoiceTextColorArray;
    private String result;
    private int timeLength;
    private int x;
    private int y;

    public VoiceSpan() {
        Paint paint = new Paint();
        this.mBubblePaint = paint;
        Paint paint2 = new Paint();
        this.mClickedPaint = paint2;
        Paint paint3 = new Paint();
        this.mVoiceItemPaint = paint3;
        Context applicationContext = MainApplication.getInstance().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getInstance().applicationContext");
        this.mContext = applicationContext;
        this.mImgArray = new int[]{R.drawable.audio_icon1, R.drawable.audio_icon2};
        this.mImgClickArray = new int[]{R.drawable.audio_click_icon1, R.drawable.audio_click_icon2};
        this.mVoiceArray = new int[]{R.drawable.voice_bubble1, R.drawable.voice_bubble2, R.drawable.voice_bubble3, R.drawable.voice_bubble4};
        this.mVoiceTextColorArray = new int[]{R.color.voice_item_text, R.color.voice_item_text_click};
        this.result = "";
        paint2.setColor(applicationContext.getResources().getColor(R.color.imagespan_edit_mask_color, null));
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        paint.setAntiAlias(true);
        paint.setColor(applicationContext.getResources().getColor(R.color.com_lenovo_lsf_transparent_color, null));
        paint3.setColor(applicationContext.getResources().getColor(R.color.dynamic_u_color_accent1_200, null));
        paint3.setStyle(Paint.Style.FILL);
    }

    public final String getFileName() {
        return this.fileName;
    }

    public final void setFileName(String str) {
        this.fileName = str;
    }

    public final String getFolder() {
        return this.folder;
    }

    public final void setFolder(String str) {
        this.folder = str;
    }

    /* JADX INFO: renamed from: isEditing, reason: from getter */
    public final boolean getIsEditing() {
        return this.isEditing;
    }

    public final void setEditing(boolean z) {
        this.isEditing = z;
    }

    public final int getTimeLength() {
        return this.timeLength;
    }

    public final void setTimeLength(int i) {
        this.timeLength = i;
    }

    public final int getMLongClickState() {
        return this.mLongClickState;
    }

    public final void setMLongClickState(int i) {
        this.mLongClickState = i;
    }

    public final int getMVoiceLength() {
        return this.mVoiceLength;
    }

    public final void setMVoiceLength(int i) {
        this.mVoiceLength = i;
    }

    public final String getResult() {
        return this.result;
    }

    public final void setResult(String str) {
        this.result = str;
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence text, int start, int end, float x, int top, int y, int bottom, Paint paint) {
        int iDp2px;
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(paint, "paint");
        int i2 = this.timeLength;
        if (i2 < 60) {
            iDp2px = Utils.dp2px(this.mContext, i2);
            i = this.lengthScale;
        } else {
            iDp2px = Utils.dp2px(this.mContext, 60.0f);
            i = this.lengthScale;
        }
        int i3 = iDp2px * i;
        int i4 = this.timeLength;
        if (i4 < 10) {
            this.mVoiceLength = 0;
        } else if (i4 >= 10 && i4 < 25) {
            this.mVoiceLength = 1;
        } else if (i4 >= 25 && i4 < 40) {
            this.mVoiceLength = 2;
        } else {
            this.mVoiceLength = 3;
        }
        drawVoiceBubble(canvas, i3, x, top);
        drawVoiceText(canvas, i3, x, top);
        drawVoiceIcon(canvas, i3, x, top);
    }

    private final void drawVoiceIcon(Canvas canvas, int width, float x, int top) {
        int i;
        int i2 = (int) x;
        Rect rect = new Rect(Utils.dp2px(this.mContext, 14.0f) + i2, Utils.dp2px(this.mContext, 20.0f) + top, (Utils.dp2px(this.mContext, 15.0f) * 2) + i2, Utils.dp2px(this.mContext, 35.0f) + top);
        if (this.mLongClickState == 0) {
            i = this.mImgArray[this.mAnimalRunning % 2];
        } else {
            i = this.mImgClickArray[this.mAnimalRunning % 2];
        }
        canvas.drawBitmap(Utils.getBitmapFromDrawable(this.mContext, i), (Rect) null, rect, this.mClickedPaint);
        this.x = (Utils.dp2px(this.mContext, 67.0f) + width) / 2;
        this.y = top;
    }

    private final void drawVoiceText(Canvas canvas, int width, float x, int top) {
        int i = (int) x;
        Rect rect = new Rect(i, Utils.dp2px(this.mContext, 10.0f) + top, Utils.dp2px(this.mContext, 67.0f) + width + i, Utils.dp2px(this.mContext, 44.0f) + top);
        String timeText = getTimeText();
        int iDp2px = Utils.dp2px(this.mContext, 14.0f);
        if (!Intrinsics.areEqual(timeText, "") && !TextUtils.isEmpty(timeText)) {
            canvas.drawBitmap(Utils.getBitmapFromDrawable(this.mContext, this.mVoiceArray[this.mVoiceLength]), (Rect) null, rect, this.mVoiceItemPaint);
            this.mClickedPaint.setTextSize(iDp2px);
            this.mClickedPaint.setColor(this.mContext.getResources().getColor(this.mVoiceTextColorArray[this.mLongClickState], null));
            canvas.drawText(timeText, i + Utils.dp2px(this.mContext, 40.0f), Utils.dp2px(this.mContext, 33.0f) + top, this.mClickedPaint);
            return;
        }
        canvas.drawBitmap(Utils.getBitmapFromDrawable(this.mContext, R.drawable.voice_bubble), (Rect) null, rect, this.mVoiceItemPaint);
    }

    private final void drawVoiceBubble(Canvas canvas, int width, float x, int top) {
        int i = (int) x;
        canvas.drawRect(new Rect(i, top, Utils.dp2px(this.mContext, 67.0f) + width + i, Utils.dp2px(this.mContext, 54.0f) + top), this.mBubblePaint);
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence text, int start, int end, Paint.FontMetricsInt fm) {
        int iDp2px;
        int i;
        Intrinsics.checkNotNullParameter(paint, "paint");
        Intrinsics.checkNotNullParameter(text, "text");
        if (fm != null) {
            fm.ascent = -Utils.dp2px(this.mContext, 50.0f);
            fm.descent = 0;
            fm.top = fm.ascent;
            fm.bottom = 0;
        }
        int i2 = this.timeLength;
        if (i2 < 60) {
            iDp2px = Utils.dp2px(this.mContext, i2);
            i = this.lengthScale;
        } else {
            iDp2px = Utils.dp2px(this.mContext, 60.0f);
            i = this.lengthScale;
        }
        return Utils.dp2px(this.mContext, 67.0f) + (iDp2px * i);
    }

    private final String getTimeText() {
        int i = this.timeLength;
        if (i == 0) {
            return "";
        }
        int i2 = i / 60;
        int i3 = i % 60 != 0 ? i % 60 : 0;
        StringBuilder sb = new StringBuilder();
        if (i2 > 0) {
            sb.append(i2);
            sb.append("'");
        }
        sb.append(i3);
        sb.append("\"");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    public final void startVoiceAnim(final NotesEditText editText) {
        if (editText != null) {
            this.mNotes = editText;
            this.mAnimalRunning = 0;
            if (this.mRunnable == null) {
                this.mRunnable = new Runnable() { // from class: com.zui.notes.main.ui.edit.spans.VoiceSpan.startVoiceAnim.2
                    @Override // java.lang.Runnable
                    public void run() {
                        NoteTaskExecutor.INSTANCE.postDelayed(this, 200L);
                        editText.refresh();
                        this.mAnimalRunning++;
                    }
                };
            }
            NoteTaskExecutor noteTaskExecutor = NoteTaskExecutor.INSTANCE;
            Runnable runnable = this.mRunnable;
            Runnable runnable2 = null;
            if (runnable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRunnable");
                runnable = null;
            }
            noteTaskExecutor.removeCallbacks(runnable);
            NoteTaskExecutor noteTaskExecutor2 = NoteTaskExecutor.INSTANCE;
            Runnable runnable3 = this.mRunnable;
            if (runnable3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRunnable");
            } else {
                runnable2 = runnable3;
            }
            noteTaskExecutor2.postDelayed(runnable2, 200L);
        }
    }

    public final void stopVoiceAnim() {
        NotesEditText notesEditText = this.mNotes;
        if (notesEditText != null) {
            this.mAnimalRunning = 0;
            if (notesEditText != null) {
                notesEditText.refresh();
            }
        }
        if (this.mRunnable != null) {
            NoteTaskExecutor noteTaskExecutor = NoteTaskExecutor.INSTANCE;
            Runnable runnable = this.mRunnable;
            if (runnable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRunnable");
                runnable = null;
            }
            noteTaskExecutor.removeCallbacks(runnable);
        }
    }

    public final void startLongClick(NotesEditText editText) {
        this.mLongClickState = 1;
        if (editText != null) {
            editText.refresh();
        }
    }

    public final void stopLongClick(NotesEditText editText) {
        this.mLongClickState = 0;
        if (editText != null) {
            editText.refresh();
        }
    }

    @Override // com.zui.notes.main.widget.rich.SpanOnLongClickListener
    public void onLongClick(NotesEditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        editText.longClickActions(this, null);
        this.mLongClickState = 1;
        editText.refresh();
    }

    @Override // com.zui.notes.main.widget.rich.SpanClickListener
    public void onClick(NotesEditText notesEditText) {
        Intrinsics.checkNotNullParameter(notesEditText, "notesEditText");
        notesEditText.onVoiceClicked(this);
    }

    @Override // com.zui.notes.main.widget.rich.ClickReplacementSpan
    public void resetSpanRange(Spannable spannable, int start, int end) {
        Intrinsics.checkNotNullParameter(spannable, "spannable");
        spannable.setSpan(this, start, end, spannable.getSpanFlags(this));
    }
}
