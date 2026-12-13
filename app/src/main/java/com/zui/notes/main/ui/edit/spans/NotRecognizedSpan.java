package com.zui.notes.main.ui.edit.spans;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.ui.MainApplication;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.main.widget.rich.ClickReplacementSpan;
import com.zui.notes.utils.Logger;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: NotRecognizedSpan.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004JP\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\u00062\u0006\u0010F\u001a\u00020\f2\u0006\u0010G\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u00062\u0006\u0010J\u001a\u00020KH\u0016J4\u0010L\u001a\u00020\u00062\u0006\u0010J\u001a\u00020K2\b\u0010B\u001a\u0004\u0018\u00010C2\u0006\u0010D\u001a\u00020\u00062\u0006\u0010E\u001a\u00020\u00062\b\u0010M\u001a\u0004\u0018\u00010NH\u0016J\u0010\u0010O\u001a\u00020?2\u0006\u0010P\u001a\u00020QH\u0016J\u0010\u0010R\u001a\u00020?2\u0006\u0010S\u001a\u00020QH\u0016R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\n\u001a\u0004\b\u0011\u0010\bR\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\n\u001a\u0004\b\u0019\u0010\u000eR\u001b\u0010\u001b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\n\u001a\u0004\b\u001c\u0010\u000eR\u001b\u0010\u001e\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\n\u001a\u0004\b \u0010!R\u001b\u0010#\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\n\u001a\u0004\b$\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001b\u0010(\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\n\u001a\u0004\b)\u0010\bR\u001b\u0010+\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\n\u001a\u0004\b,\u0010\bR\u000e\u0010.\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010/\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010\n\u001a\u0004\b0\u0010\u000eR\u001b\u00102\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\n\u001a\u0004\b3\u0010\bR\u001b\u00105\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\n\u001a\u0004\b6\u0010\u0016R\u001b\u00108\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\n\u001a\u0004\b9\u0010\u000eR\u001b\u0010;\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010\n\u001a\u0004\b<\u0010\u000e¨\u0006T"}, d2 = {"Lcom/zui/notes/main/ui/edit/spans/NotRecognizedSpan;", "Lcom/zui/notes/main/widget/rich/ClickReplacementSpan;", "jsonObject", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "bgColor", "", "getBgColor", "()I", "bgColor$delegate", "Lkotlin/Lazy;", "bgRadius", "", "getBgRadius", "()F", "bgRadius$delegate", "contentColor", "getContentColor", "contentColor$delegate", "contentText", "", "getContentText", "()Ljava/lang/String;", "contentText$delegate", "contentTextMarginBottom", "getContentTextMarginBottom", "contentTextMarginBottom$delegate", "contentTextSize", "getContentTextSize", "contentTextSize$delegate", "drawable1", "Landroid/graphics/drawable/Drawable;", "getDrawable1", "()Landroid/graphics/drawable/Drawable;", "drawable1$delegate", "iconWidth", "getIconWidth", "iconWidth$delegate", "getJsonObject", "()Lorg/json/JSONObject;", "occupyHeight", "getOccupyHeight", "occupyHeight$delegate", "occupyWidth", "getOccupyWidth", "occupyWidth$delegate", "textHeight", "textMarginStart", "getTextMarginStart", "textMarginStart$delegate", "titleColor", "getTitleColor", "titleColor$delegate", "titleText", "getTitleText", "titleText$delegate", "titleTextMarginTop", "getTitleTextMarginTop", "titleTextMarginTop$delegate", "titleTextSize", "getTitleTextSize", "titleTextSize$delegate", "draw", "", Constants.CANVAS_NAME, "Landroid/graphics/Canvas;", "text", "", "start", Constants.LOCATION_END, "x", "top", "y", "bottom", "paint", "Landroid/graphics/Paint;", "getSize", "fm", "Landroid/graphics/Paint$FontMetricsInt;", "onClick", "notesEditText", "Lcom/zui/notes/main/widget/NotesEditText;", "onLongClick", "editText", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NotRecognizedSpan extends ClickReplacementSpan {

    /* JADX INFO: renamed from: bgColor$delegate, reason: from kotlin metadata */
    private final Lazy bgColor;

    /* JADX INFO: renamed from: bgRadius$delegate, reason: from kotlin metadata */
    private final Lazy bgRadius;

    /* JADX INFO: renamed from: contentColor$delegate, reason: from kotlin metadata */
    private final Lazy contentColor;

    /* JADX INFO: renamed from: contentText$delegate, reason: from kotlin metadata */
    private final Lazy contentText;

    /* JADX INFO: renamed from: contentTextMarginBottom$delegate, reason: from kotlin metadata */
    private final Lazy contentTextMarginBottom;

    /* JADX INFO: renamed from: contentTextSize$delegate, reason: from kotlin metadata */
    private final Lazy contentTextSize;

    /* JADX INFO: renamed from: drawable1$delegate, reason: from kotlin metadata */
    private final Lazy drawable1;

    /* JADX INFO: renamed from: iconWidth$delegate, reason: from kotlin metadata */
    private final Lazy iconWidth;
    private final JSONObject jsonObject;

    /* JADX INFO: renamed from: occupyHeight$delegate, reason: from kotlin metadata */
    private final Lazy occupyHeight;

    /* JADX INFO: renamed from: occupyWidth$delegate, reason: from kotlin metadata */
    private final Lazy occupyWidth;
    private int textHeight;

    /* JADX INFO: renamed from: textMarginStart$delegate, reason: from kotlin metadata */
    private final Lazy textMarginStart;

    /* JADX INFO: renamed from: titleColor$delegate, reason: from kotlin metadata */
    private final Lazy titleColor;

    /* JADX INFO: renamed from: titleText$delegate, reason: from kotlin metadata */
    private final Lazy titleText;

    /* JADX INFO: renamed from: titleTextMarginTop$delegate, reason: from kotlin metadata */
    private final Lazy titleTextMarginTop;

    /* JADX INFO: renamed from: titleTextSize$delegate, reason: from kotlin metadata */
    private final Lazy titleTextSize;

    @Override // com.zui.notes.main.widget.rich.SpanClickListener
    public void onClick(NotesEditText notesEditText) {
        Intrinsics.checkNotNullParameter(notesEditText, "notesEditText");
    }

    @Override // com.zui.notes.main.widget.rich.SpanOnLongClickListener
    public void onLongClick(NotesEditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
    }

    public NotRecognizedSpan(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        this.jsonObject = jsonObject;
        this.occupyWidth = LazyKt.lazy(new Function0<Integer>() { // from class: com.zui.notes.main.ui.edit.spans.NotRecognizedSpan$occupyWidth$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf(MainApplication.getInstance().getResources().getDimensionPixelOffset(R.dimen.occupy_bg_width));
            }
        });
        this.occupyHeight = LazyKt.lazy(new Function0<Integer>() { // from class: com.zui.notes.main.ui.edit.spans.NotRecognizedSpan$occupyHeight$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf(MainApplication.getInstance().getResources().getDimensionPixelOffset(R.dimen.occupy_bg_height));
            }
        });
        this.textMarginStart = LazyKt.lazy(new Function0<Float>() { // from class: com.zui.notes.main.ui.edit.spans.NotRecognizedSpan$textMarginStart$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(MainApplication.getInstance().getResources().getDimension(R.dimen.occupy_text_margin_start));
            }
        });
        this.titleTextMarginTop = LazyKt.lazy(new Function0<Float>() { // from class: com.zui.notes.main.ui.edit.spans.NotRecognizedSpan$titleTextMarginTop$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(MainApplication.getInstance().getResources().getDimension(R.dimen.occupy_title_text_margin_top));
            }
        });
        this.contentTextMarginBottom = LazyKt.lazy(new Function0<Float>() { // from class: com.zui.notes.main.ui.edit.spans.NotRecognizedSpan$contentTextMarginBottom$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(MainApplication.getInstance().getResources().getDimension(R.dimen.occupy_content_text_margin_bottom));
            }
        });
        this.iconWidth = LazyKt.lazy(new Function0<Integer>() { // from class: com.zui.notes.main.ui.edit.spans.NotRecognizedSpan$iconWidth$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf(MainApplication.getInstance().getResources().getDimensionPixelOffset(R.dimen.occupy_icon_width));
            }
        });
        this.titleText = LazyKt.lazy(new Function0<String>() { // from class: com.zui.notes.main.ui.edit.spans.NotRecognizedSpan$titleText$2
            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return MainApplication.getInstance().getString(R.string.occupy_title);
            }
        });
        this.titleTextSize = LazyKt.lazy(new Function0<Float>() { // from class: com.zui.notes.main.ui.edit.spans.NotRecognizedSpan$titleTextSize$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(MainApplication.getInstance().getResources().getDimension(R.dimen.occupy_title_text_size));
            }
        });
        this.titleColor = LazyKt.lazy(new Function0<Integer>() { // from class: com.zui.notes.main.ui.edit.spans.NotRecognizedSpan$titleColor$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf(MainApplication.getInstance().getColor(R.color.occupy_title_color));
            }
        });
        this.contentTextSize = LazyKt.lazy(new Function0<Float>() { // from class: com.zui.notes.main.ui.edit.spans.NotRecognizedSpan$contentTextSize$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(MainApplication.getInstance().getResources().getDimension(R.dimen.occupy_content_text_size));
            }
        });
        this.contentColor = LazyKt.lazy(new Function0<Integer>() { // from class: com.zui.notes.main.ui.edit.spans.NotRecognizedSpan$contentColor$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf(MainApplication.getInstance().getColor(R.color.occupy_content_dsp_color));
            }
        });
        this.contentText = LazyKt.lazy(new Function0<String>() { // from class: com.zui.notes.main.ui.edit.spans.NotRecognizedSpan$contentText$2
            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return MainApplication.getInstance().getString(R.string.occupy_content);
            }
        });
        this.bgColor = LazyKt.lazy(new Function0<Integer>() { // from class: com.zui.notes.main.ui.edit.spans.NotRecognizedSpan$bgColor$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Integer invoke() {
                return Integer.valueOf(MainApplication.getInstance().getColor(R.color.color_ffffff));
            }
        });
        this.bgRadius = LazyKt.lazy(new Function0<Float>() { // from class: com.zui.notes.main.ui.edit.spans.NotRecognizedSpan$bgRadius$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Float invoke() {
                return Float.valueOf(MainApplication.getInstance().getResources().getDimension(R.dimen.occupy_bg_radius));
            }
        });
        this.drawable1 = LazyKt.lazy(new Function0<Drawable>() { // from class: com.zui.notes.main.ui.edit.spans.NotRecognizedSpan$drawable1$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Drawable invoke() {
                Drawable drawable = ContextCompat.getDrawable(MainApplication.getInstance(), R.drawable.occupy_icon);
                Intrinsics.checkNotNull(drawable);
                NotRecognizedSpan notRecognizedSpan = this.this$0;
                notRecognizedSpan.setShowWidth(notRecognizedSpan.getOccupyWidth());
                NotRecognizedSpan notRecognizedSpan2 = this.this$0;
                notRecognizedSpan2.setShowHeight(notRecognizedSpan2.getOccupyHeight());
                drawable.setBounds(0, (int) ((this.this$0.getOccupyHeight() - this.this$0.getIconWidth()) / 2.0f), this.this$0.getIconWidth(), (int) ((this.this$0.getOccupyHeight() + this.this$0.getIconWidth()) / 2.0f));
                return drawable;
            }
        });
    }

    public final JSONObject getJsonObject() {
        return this.jsonObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getOccupyWidth() {
        return ((Number) this.occupyWidth.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getOccupyHeight() {
        return ((Number) this.occupyHeight.getValue()).intValue();
    }

    private final float getTextMarginStart() {
        return ((Number) this.textMarginStart.getValue()).floatValue();
    }

    private final float getTitleTextMarginTop() {
        return ((Number) this.titleTextMarginTop.getValue()).floatValue();
    }

    private final float getContentTextMarginBottom() {
        return ((Number) this.contentTextMarginBottom.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getIconWidth() {
        return ((Number) this.iconWidth.getValue()).intValue();
    }

    private final String getTitleText() {
        return (String) this.titleText.getValue();
    }

    private final float getTitleTextSize() {
        return ((Number) this.titleTextSize.getValue()).floatValue();
    }

    private final int getTitleColor() {
        return ((Number) this.titleColor.getValue()).intValue();
    }

    private final float getContentTextSize() {
        return ((Number) this.contentTextSize.getValue()).floatValue();
    }

    private final int getContentColor() {
        return ((Number) this.contentColor.getValue()).intValue();
    }

    private final String getContentText() {
        return (String) this.contentText.getValue();
    }

    private final int getBgColor() {
        return ((Number) this.bgColor.getValue()).intValue();
    }

    private final float getBgRadius() {
        return ((Number) this.bgRadius.getValue()).floatValue();
    }

    private final Drawable getDrawable1() {
        return (Drawable) this.drawable1.getValue();
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence text, int start, int end, Paint.FontMetricsInt fm) {
        Intrinsics.checkNotNullParameter(paint, "paint");
        if (fm != null) {
            fm.ascent = -getOccupyHeight();
            fm.descent = 0;
            fm.top = fm.ascent;
            fm.bottom = 0;
        }
        return getOccupyWidth();
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence text, int start, int end, float x, int top, int y, int bottom, Paint paint) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(paint, "paint");
        canvas.save();
        canvas.translate(x, top);
        float occupyWidth = getOccupyWidth();
        float occupyHeight = getOccupyHeight() - 5.0f;
        float bgRadius = getBgRadius();
        float bgRadius2 = getBgRadius();
        paint.setColor(getBgColor());
        Unit unit = Unit.INSTANCE;
        canvas.drawRoundRect(5.0f, 0.0f, occupyWidth, occupyHeight, bgRadius, bgRadius2, paint);
        getDrawable1().draw(canvas);
        paint.setColor(getTitleColor());
        paint.setTextSize(getTitleTextSize());
        paint.getFontMetrics();
        this.textHeight = bottom - top;
        Logger.d("textHeight:" + this.textHeight + ",bottom:" + bottom + ", top:" + top);
        canvas.drawText(getTitleText(), getTextMarginStart(), getTitleTextMarginTop(), paint);
        String contentText = getContentText();
        float textMarginStart = getTextMarginStart();
        float occupyHeight2 = getOccupyHeight() - getContentTextMarginBottom();
        paint.setColor(getContentColor());
        paint.setTextSize(getContentTextSize());
        Unit unit2 = Unit.INSTANCE;
        canvas.drawText(contentText, textMarginStart, occupyHeight2, paint);
        canvas.restore();
        setTouchX(x);
        setTouchBottom(bottom - paint.getFontMetricsInt().descent);
    }
}
