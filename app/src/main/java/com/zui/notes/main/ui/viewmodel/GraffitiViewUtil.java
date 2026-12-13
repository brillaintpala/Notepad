package com.zui.notes.main.ui.viewmodel;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.MutableLiveData;
import com.zui.notes.data.entity.Note;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.converter.olddata.ThreadExecutor;
import com.zui.notes.main.edit.EditActivity;
import com.zui.notes.main.sdk.EngineImplProxy;
import com.zui.notes.main.ui.edit.ImageEditHelper;
import com.zui.notes.main.ui.edit.spans.EmptyGraffitiSpan;
import com.zui.notes.main.ui.edit.spans.helper.SaveImage;
import com.zui.notes.main.utils.ApplicationContext;
import com.zui.notes.main.utils.ContextHelper;
import com.zui.notes.main.utils.CoroutinesHelper;
import com.zui.notes.main.utils.DeviceUtils;
import com.zui.notes.main.utils.ImageUtils;
import com.zui.notes.main.utils.SPUtils;
import com.zui.notes.main.utils.dragdrop.DragDropUtils;
import com.zui.notes.main.widget.NoteTitleText;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.main.widget.tuya.SdkCustomView;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ResUtils;
import com.zui.notes.utils.ScreenUtils;
import dagger.hilt.android.internal.managers.ViewComponentManager;
import java.io.File;
import java.io.IOException;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: GraffitiViewUtil.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0015\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 g2\u00020\u0001:\u0002gcB\u0005¢\u0006\u0002\u0010\u0002J \u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.J\b\u0010/\u001a\u00020(H\u0002J\u001e\u00100\u001a\u00020\u00062\u000e\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u000103022\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u0006J\u0006\u00107\u001a\u000208J\u0010\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020:H\u0002J\u0010\u0010<\u001a\u00020\u00112\u0006\u0010=\u001a\u00020>H\u0002J\u0010\u0010?\u001a\u00020\u00112\u0006\u0010)\u001a\u00020*H\u0002JØ\u0001\u0010@\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010A\u001a\u00020B2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020,022\u0006\u0010-\u001a\u00020.2\u000e\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u000103022u\u0010D\u001aq\u0012\u0013\u0012\u00110\u0011¢\u0006\f\bF\u0012\b\bG\u0012\u0004\b\b(H\u0012\u0013\u0012\u00110\u0011¢\u0006\f\bF\u0012\b\bG\u0012\u0004\b\b(\u0010\u0012\u0013\u0012\u001108¢\u0006\f\bF\u0012\b\bG\u0012\u0004\b\b(I\u0012\u0013\u0012\u00110\u0006¢\u0006\f\bF\u0012\b\bG\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0011¢\u0006\f\bF\u0012\b\bG\u0012\u0004\b\b(J\u0012\u0004\u0012\u00020(0E2#\u0010K\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010M¢\u0006\f\bF\u0012\b\bG\u0012\u0004\b\b(N\u0012\u0004\u0012\u00020(0LJ\u0010\u0010O\u001a\u0002082\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010P\u001a\u0002082\u0006\u0010)\u001a\u00020*H\u0002J\u0006\u0010Q\u001a\u00020(J \u0010R\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010S\u001a\u00020\u00112\u0006\u0010T\u001a\u00020\u0011H\u0002J(\u0010U\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010V\u001a\u00020\u00062\b\b\u0002\u0010W\u001a\u000208J \u0010X\u001a\u00020(2\u0006\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010Y\u001a\u00020ZJ0\u0010[\u001a\u00020(2\u0006\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010\\\u001a\u00020M2\u0006\u0010G\u001a\u00020M2\u0006\u0010]\u001a\u00020\u0011J4\u0010^\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.2\b\b\u0002\u0010W\u001a\u0002082\b\b\u0002\u0010_\u001a\u000208J,\u0010`\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020(022\u000e\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010302J\u000e\u0010b\u001a\u00020(2\u0006\u0010c\u001a\u00020\u0013J,\u0010d\u001a\u00020(2\u0006\u0010e\u001a\u00020f2\f\u0010a\u001a\b\u0012\u0004\u0012\u00020(022\u000e\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010302R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0014\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0016\"\u0004\b\u001e\u0010\u001fR\u000e\u0010 \u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0011X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010#\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0016\"\u0004\b%\u0010\u001fR\u000e\u0010&\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006h"}, d2 = {"Lcom/zui/notes/main/ui/viewmodel/GraffitiViewUtil;", "", "()V", "bottomDiff", "", "emptyGraffitiSpan", "Lcom/zui/notes/main/ui/edit/spans/EmptyGraffitiSpan;", "getEmptyGraffitiSpan", "()Lcom/zui/notes/main/ui/edit/spans/EmptyGraffitiSpan;", "setEmptyGraffitiSpan", "(Lcom/zui/notes/main/ui/edit/spans/EmptyGraffitiSpan;)V", "graffitiLocation", "", "graffitiRefreshHandler", "Landroid/os/Handler;", "graffitiSaveHandler", "height", "", "mOnCustomViewEmpty", "Lcom/zui/notes/main/ui/viewmodel/GraffitiViewUtil$onCustomViewEmpty;", "padding", "getPadding", "()I", "saveCanvasData", "Landroidx/lifecycle/MutableLiveData;", "getSaveCanvasData", "()Landroidx/lifecycle/MutableLiveData;", "scrollLocation", "spanEnd", "getSpanEnd", "setSpanEnd", "(I)V", "spanHeight", "spanMaxHeight", "spanMinHeight", "spanStart", "getSpanStart", "setSpanStart", "topDiff", "changeToRichEdit", "", "editText", "Lcom/zui/notes/main/widget/NotesEditText;", "customView", "Lcom/zui/notes/main/widget/tuya/SdkCustomView;", "engineImplProxy", "Lcom/zui/notes/main/sdk/EngineImplProxy;", "clearEmptyGraffitiSpan", "createEmptyGraffitiSpan", "getNoteInfo", "Lkotlin/Function0;", "Lcom/zui/notes/data/entity/Note;", "createSpannableStringBuilder", "Landroid/text/SpannableStringBuilder;", "graffitiSpan", "emptyGraffitiSpanIsEmpty", "", "getContext", "Landroid/content/Context;", "context", "getGraffitiBgColor", "view", "Landroid/view/View;", "getGraffitiLocationType", "initRichScroll", "scrollView", "Landroidx/core/widget/NestedScrollView;", "getCustomView", "showIn", "Lkotlin/Function5;", "Lkotlin/ParameterName;", "name", "top", "isBottom", "graffitiLocationType", "hitSpan", "Lkotlin/Function1;", "", "partId", "isInsertEnd", "isInsertStart", "removeGraffitiSaveMessage", "resetRefreshSpan", "start", Constants.LOCATION_END, "saveEmptyGraffitiSpan", "localEmptyGraffitiSpan", "isUpdateEdit", "saveGraffiti", "delayed", "", "saveGraffitiCanvas", "folder", "position", "saveOldEmptyGraffitiSpan", "savePackage", "setEditDragFinishListener", "save", "setOnCustomViewEmpty", "onCustomViewEmpty", "setTitleDragFinishListener", "titleText", "Lcom/zui/notes/main/widget/NoteTitleText;", "Companion", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class GraffitiViewUtil {
    public static final long GRAFFITI_SAVE_DELAY = 2000;
    private float bottomDiff;
    private EmptyGraffitiSpan emptyGraffitiSpan;
    private int height;
    private onCustomViewEmpty mOnCustomViewEmpty;
    private int spanEnd;
    private int spanHeight;
    private int spanStart;
    private float topDiff;
    private Handler graffitiSaveHandler = new Handler(Looper.getMainLooper());
    private final int spanMaxHeight = TypedValues.Custom.TYPE_INT;
    private final int spanMinHeight = 800;
    private final Handler graffitiRefreshHandler = new Handler(Looper.getMainLooper());
    private final MutableLiveData<Integer> saveCanvasData = new MutableLiveData<>();
    private final int[] scrollLocation = new int[2];
    private final int[] graffitiLocation = new int[2];
    private final int padding = ResUtils.getDimensionPixelSize(R.dimen.notes_horizontal_margin) + ResUtils.getDimensionPixelSize(R.dimen.notes_horizontal_margin_end);

    /* JADX INFO: compiled from: GraffitiViewUtil.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/zui/notes/main/ui/viewmodel/GraffitiViewUtil$onCustomViewEmpty;", "", "setCustomViewEmpty", "", "empty", "", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface onCustomViewEmpty {
        void setCustomViewEmpty(boolean empty);
    }

    public final EmptyGraffitiSpan getEmptyGraffitiSpan() {
        return this.emptyGraffitiSpan;
    }

    public final void setEmptyGraffitiSpan(EmptyGraffitiSpan emptyGraffitiSpan) {
        this.emptyGraffitiSpan = emptyGraffitiSpan;
    }

    public final int getSpanStart() {
        return this.spanStart;
    }

    public final void setSpanStart(int i) {
        this.spanStart = i;
    }

    public final int getSpanEnd() {
        return this.spanEnd;
    }

    public final void setSpanEnd(int i) {
        this.spanEnd = i;
    }

    public final MutableLiveData<Integer> getSaveCanvasData() {
        return this.saveCanvasData;
    }

    public final boolean emptyGraffitiSpanIsEmpty() {
        return this.emptyGraffitiSpan == null;
    }

    public final int getPadding() {
        return this.padding;
    }

    private final void clearEmptyGraffitiSpan() {
        this.emptyGraffitiSpan = null;
    }

    /* JADX INFO: renamed from: com.zui.notes.main.ui.viewmodel.GraffitiViewUtil$initRichScroll$1, reason: invalid class name */
    /* JADX INFO: compiled from: GraffitiViewUtil.kt */
    @Metadata(d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0016J\u0010\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0006H\u0016J\u0010\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\nH\u0016J\u0018\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0003H\u0016J\u0006\u0010\u0015\u001a\u00020\nJ\u0006\u0010\u0016\u001a\u00020\nJ\u0010\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u000e\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u0003J\u000e\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"com/zui/notes/main/ui/viewmodel/GraffitiViewUtil$initRichScroll$1", "Lcom/zui/notes/main/widget/tuya/SdkCustomView$EdgeLinesDragListener;", "dragScrollY", "", "paddingBottom", "paddingTop", "", "isTopLineInTopLimit", "", "onDragBottomLine", "", "dy", "onDragTopLine", "dragDy", "onStartDragLine", "isDragTop", "onTouchUpOrCancel", "onUpdateGraffitiSpanSize", "span", "Lcom/zui/notes/main/ui/edit/spans/EmptyGraffitiSpan;", "height", "resetScrollViewPaddingBottomByAnim", "resetScrollViewPaddingTopByAnim", "saveGraffitiTop", "customView", "Lcom/zui/notes/main/widget/tuya/SdkCustomView;", "updateScrollViewPaddingBottom", "updateScrollViewPaddingTop", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AnonymousClass1 implements SdkCustomView.EdgeLinesDragListener {
        final /* synthetic */ SdkCustomView $customView;
        final /* synthetic */ NotesEditText $editText;
        final /* synthetic */ NestedScrollView $scrollView;
        private int dragScrollY;
        private int paddingBottom;
        private float paddingTop;
        final /* synthetic */ GraffitiViewUtil this$0;

        AnonymousClass1(NestedScrollView nestedScrollView, GraffitiViewUtil graffitiViewUtil, SdkCustomView sdkCustomView, NotesEditText notesEditText) {
            this.$scrollView = nestedScrollView;
            this.this$0 = graffitiViewUtil;
            this.$customView = sdkCustomView;
            this.$editText = notesEditText;
        }

        @Override // com.zui.notes.main.widget.tuya.SdkCustomView.EdgeLinesDragListener
        public void onStartDragLine(boolean isDragTop) {
            if (isDragTop) {
                return;
            }
            this.dragScrollY = this.$scrollView.getScrollY();
        }

        @Override // com.zui.notes.main.widget.tuya.SdkCustomView.EdgeLinesDragListener
        public void onDragTopLine(float dragDy) {
            float fAbs;
            this.this$0.graffitiSaveHandler.removeCallbacksAndMessages(null);
            if (this.this$0.getEmptyGraffitiSpan() != null) {
                EmptyGraffitiSpan emptyGraffitiSpan = this.this$0.getEmptyGraffitiSpan();
                Intrinsics.checkNotNull(emptyGraffitiSpan);
                if (emptyGraffitiSpan.getHeight() - dragDy < 1.0f) {
                    return;
                }
            }
            if (dragDy < 0.0f) {
                this.$customView.getLocationInWindow(this.this$0.graffitiLocation);
                this.$scrollView.getLocationInWindow(this.this$0.scrollLocation);
                float f = (this.this$0.scrollLocation[1] - (this.this$0.graffitiLocation[1] + dragDy)) - this.$customView.divisionViewHeight;
                if (f >= 0.0f) {
                    this.$customView.isTopDrag = false;
                    dragDy += f;
                    Logger.i("drag top stop!!! " + dragDy);
                    if (dragDy > 0.0f) {
                        return;
                    }
                }
            }
            if (this.$scrollView.getPaddingTop() == 0) {
                float f2 = dragDy < 0.0f ? dragDy - 0.5f : dragDy + 0.5f;
                fAbs = StrictMath.abs(f2) > ((float) this.$scrollView.getScrollY()) ? StrictMath.abs(f2) - this.$scrollView.getScrollY() : 0.0f;
                this.$scrollView.scrollBy(0, -((int) f2));
            } else {
                fAbs = 0.0f;
            }
            if (this.$scrollView.getScrollY() == 0) {
                float fAbs2 = StrictMath.abs(dragDy) > this.paddingTop ? StrictMath.abs(dragDy) - this.paddingTop : 0.0f;
                float f3 = this.paddingTop;
                if (this.$scrollView.getPaddingTop() == 0 && fAbs > 0.0f) {
                    dragDy = fAbs;
                }
                float f4 = f3 + dragDy;
                this.paddingTop = f4;
                if (f4 < 0.0f) {
                    f4 = 0.0f;
                }
                this.paddingTop = f4;
                updateScrollViewPaddingTop((int) f4);
                if (this.$scrollView.getPaddingTop() != 0 || fAbs2 <= 0.0f) {
                    return;
                }
                this.$scrollView.scrollBy(0, (int) fAbs2);
            }
        }

        @Override // com.zui.notes.main.widget.tuya.SdkCustomView.EdgeLinesDragListener
        public void onDragBottomLine(float dy) {
            int scrollY;
            this.this$0.graffitiSaveHandler.removeCallbacksAndMessages(null);
            Logger.d("onDragBottomLine dy = " + dy + " , height = " + this.$customView.getHeight() + " , maxHeight = " + this.$customView.maxHeight + " , scrollY = " + this.$scrollView.getScrollY() + " , dragScrollY = " + this.dragScrollY);
            if (this.$scrollView.getPaddingBottom() == 0) {
                if (this.$customView.getHeight() >= this.$customView.maxHeight - 3) {
                    this.dragScrollY += -StrictMath.round(dy);
                    this.$scrollView.scrollBy(0, -StrictMath.round(dy));
                }
                scrollY = this.dragScrollY - this.$scrollView.getScrollY();
                if (scrollY > 0) {
                    Logger.d("start set paddingBottom");
                }
            } else {
                scrollY = 0;
            }
            if (scrollY > 0 || this.$scrollView.getPaddingBottom() > 0) {
                if (scrollY <= 0) {
                    scrollY = -StrictMath.round(dy);
                }
                int i = this.paddingBottom + scrollY;
                this.paddingBottom = i;
                if (i < 0) {
                    i = 0;
                }
                this.paddingBottom = i;
                updateScrollViewPaddingBottom(i);
                if (dy >= 0.0f || this.$customView.getHeight() < this.$customView.maxHeight - 3) {
                    return;
                }
                this.$scrollView.scrollBy(0, scrollY);
            }
        }

        @Override // com.zui.notes.main.widget.tuya.SdkCustomView.EdgeLinesDragListener
        public void onTouchUpOrCancel() {
            if (this.$scrollView.getPaddingTop() > 0) {
                resetScrollViewPaddingTopByAnim();
                this.paddingTop = 0.0f;
            }
            if (this.$scrollView.getPaddingBottom() > 0) {
                resetScrollViewPaddingBottomByAnim();
                this.paddingBottom = 0;
            }
        }

        @Override // com.zui.notes.main.widget.tuya.SdkCustomView.EdgeLinesDragListener
        public void onUpdateGraffitiSpanSize(EmptyGraffitiSpan span, int height) {
            Intrinsics.checkNotNullParameter(span, "span");
            Logger.d("height = " + height + " , maxHeight = " + this.$customView.maxHeight);
            span.changeSize(height);
            GraffitiViewUtil graffitiViewUtil = this.this$0;
            graffitiViewUtil.resetRefreshSpan(this.$editText, graffitiViewUtil.getSpanStart(), this.this$0.getSpanEnd());
        }

        @Override // com.zui.notes.main.widget.tuya.SdkCustomView.EdgeLinesDragListener
        public void saveGraffitiTop(final SdkCustomView customView) {
            Intrinsics.checkNotNullParameter(customView, "customView");
            this.this$0.graffitiSaveHandler.removeCallbacksAndMessages(null);
            Logger.d("saveGraffitiTop...");
            if (!NoteGraffitiHelper.getInstance().needSaveBitmap(customView)) {
                Logger.w("no need to save! return");
                return;
            }
            EngineImplProxy engine = customView.getEngine();
            if (engine == null || !engine.isEmpty(customView, customView.getEmptyGraffitiSpan().getPartId())) {
                Handler handler = this.this$0.graffitiRefreshHandler;
                final GraffitiViewUtil graffitiViewUtil = this.this$0;
                handler.post(new Runnable() { // from class: com.zui.notes.main.ui.viewmodel.GraffitiViewUtil$initRichScroll$1$$ExternalSyntheticLambda3
                    @Override // java.lang.Runnable
                    public final void run() {
                        GraffitiViewUtil.AnonymousClass1.m308saveGraffitiTop$lambda3(customView, graffitiViewUtil);
                    }
                });
                return;
            }
            Logger.w("graffiti content is empty! return");
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: saveGraffitiTop$lambda-3, reason: not valid java name */
        public static final void m308saveGraffitiTop$lambda3(final SdkCustomView customView, GraffitiViewUtil this$0) {
            Intrinsics.checkNotNullParameter(customView, "$customView");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            final Pair<Bitmap, Bitmap> graffitiViewBitmap = customView.getGraffitiViewBitmap(this$0.getGraffitiBgColor(customView));
            CoroutinesHelper.INSTANCE.launchIOThread(new Runnable() { // from class: com.zui.notes.main.ui.viewmodel.GraffitiViewUtil$initRichScroll$1$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    GraffitiViewUtil.AnonymousClass1.m309saveGraffitiTop$lambda3$lambda2(customView, graffitiViewBitmap);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: saveGraffitiTop$lambda-3$lambda-2, reason: not valid java name */
        public static final void m309saveGraffitiTop$lambda3$lambda2(SdkCustomView customView, Pair pair) throws Throwable {
            Intrinsics.checkNotNullParameter(customView, "$customView");
            EmptyGraffitiSpan emptyGraffitiSpan = customView.getEmptyGraffitiSpan();
            if (emptyGraffitiSpan != null) {
                SaveImage saveImage = SaveImage.getInstance();
                EmptyGraffitiSpan emptyGraffitiSpan2 = emptyGraffitiSpan;
                String folder = emptyGraffitiSpan.getFolder();
                String graffitiPath = emptyGraffitiSpan.getGraffitiPath();
                if (graffitiPath == null) {
                    graffitiPath = "";
                } else {
                    Intrinsics.checkNotNullExpressionValue(graffitiPath, "it.graffitiPath ?: \"\"");
                }
                saveImage.runSaveBitmap(pair, emptyGraffitiSpan2, folder, graffitiPath, 100);
                customView.getContext().sendBroadcast(new Intent("com.zui.notes.UPDATE_LIST"), "com.zui.notes.broadcast_PERMISSION");
            }
        }

        @Override // com.zui.notes.main.widget.tuya.SdkCustomView.EdgeLinesDragListener
        public boolean isTopLineInTopLimit() {
            this.$customView.getLocationInWindow(this.this$0.graffitiLocation);
            this.$scrollView.getLocationInWindow(this.this$0.scrollLocation);
            return this.this$0.scrollLocation[1] - this.this$0.graffitiLocation[1] >= this.$customView.divisionViewHeight;
        }

        public final void updateScrollViewPaddingTop(int paddingTop) {
            NestedScrollView nestedScrollView = this.$scrollView;
            nestedScrollView.setPadding(nestedScrollView.getPaddingLeft(), paddingTop, this.$scrollView.getPaddingRight(), this.$scrollView.getPaddingBottom());
        }

        public final void updateScrollViewPaddingBottom(int paddingBottom) {
            NestedScrollView nestedScrollView = this.$scrollView;
            nestedScrollView.setPadding(nestedScrollView.getPaddingLeft(), this.$scrollView.getPaddingTop(), this.$scrollView.getPaddingRight(), paddingBottom);
        }

        public final void resetScrollViewPaddingTopByAnim() {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.$scrollView.getPaddingTop(), 0);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.zui.notes.main.ui.viewmodel.GraffitiViewUtil$initRichScroll$1$$ExternalSyntheticLambda1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    GraffitiViewUtil.AnonymousClass1.m307resetScrollViewPaddingTopByAnim$lambda4(this.f$0, valueAnimator);
                }
            });
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: resetScrollViewPaddingTopByAnim$lambda-4, reason: not valid java name */
        public static final void m307resetScrollViewPaddingTopByAnim$lambda4(AnonymousClass1 this$0, ValueAnimator it) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(it, "it");
            Object animatedValue = it.getAnimatedValue();
            Objects.requireNonNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            this$0.updateScrollViewPaddingTop(((Integer) animatedValue).intValue());
        }

        public final void resetScrollViewPaddingBottomByAnim() {
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.$scrollView.getPaddingBottom(), 0);
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.zui.notes.main.ui.viewmodel.GraffitiViewUtil$initRichScroll$1$$ExternalSyntheticLambda0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    GraffitiViewUtil.AnonymousClass1.m306resetScrollViewPaddingBottomByAnim$lambda5(this.f$0, valueAnimator);
                }
            });
            valueAnimatorOfInt.setDuration(200L);
            valueAnimatorOfInt.start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: resetScrollViewPaddingBottomByAnim$lambda-5, reason: not valid java name */
        public static final void m306resetScrollViewPaddingBottomByAnim$lambda5(AnonymousClass1 this$0, ValueAnimator it) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(it, "it");
            Object animatedValue = it.getAnimatedValue();
            Objects.requireNonNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            this$0.updateScrollViewPaddingBottom(((Integer) animatedValue).intValue());
        }
    }

    public final void initRichScroll(NotesEditText editText, NestedScrollView scrollView, Function0<? extends SdkCustomView> getCustomView, EngineImplProxy engineImplProxy, Function0<Note> getNoteInfo, Function5<? super Integer, ? super Integer, ? super Boolean, ? super EmptyGraffitiSpan, ? super Integer, Unit> showIn, Function1<? super String, Unit> hitSpan) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        Intrinsics.checkNotNullParameter(getCustomView, "getCustomView");
        Intrinsics.checkNotNullParameter(engineImplProxy, "engineImplProxy");
        Intrinsics.checkNotNullParameter(getNoteInfo, "getNoteInfo");
        Intrinsics.checkNotNullParameter(showIn, "showIn");
        Intrinsics.checkNotNullParameter(hitSpan, "hitSpan");
        SdkCustomView sdkCustomViewInvoke = getCustomView.invoke();
        sdkCustomViewInvoke.setEdgeLinesDragListener(new AnonymousClass1(scrollView, this, sdkCustomViewInvoke, editText));
        editText.setGraffitiListener(new AnonymousClass2(hitSpan, this, editText, scrollView, getNoteInfo, showIn, sdkCustomViewInvoke, engineImplProxy));
    }

    /* JADX INFO: renamed from: com.zui.notes.main.ui.viewmodel.GraffitiViewUtil$initRichScroll$2, reason: invalid class name */
    /* JADX INFO: compiled from: GraffitiViewUtil.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\b\u0010\n\u001a\u00020\u0003H\u0016J\u001c\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016¨\u0006\u0010"}, d2 = {"com/zui/notes/main/ui/viewmodel/GraffitiViewUtil$initRichScroll$2", "Lcom/zui/notes/main/widget/NotesEditText$GraffitiListener;", "onShowGraffitiView", "", "top", "", "bottom", "pos", "tySpan", "Lcom/zui/notes/main/ui/edit/spans/EmptyGraffitiSpan;", "penModelToEditModel", "updateGraffitiTop", "editable", "Landroid/text/Editable;", "layout", "Landroid/text/Layout;", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class AnonymousClass2 implements NotesEditText.GraffitiListener {
        final /* synthetic */ SdkCustomView $customView;
        final /* synthetic */ NotesEditText $editText;
        final /* synthetic */ EngineImplProxy $engineImplProxy;
        final /* synthetic */ Function0<Note> $getNoteInfo;
        final /* synthetic */ Function1<String, Unit> $hitSpan;
        final /* synthetic */ NestedScrollView $scrollView;
        final /* synthetic */ Function5<Integer, Integer, Boolean, EmptyGraffitiSpan, Integer, Unit> $showIn;
        final /* synthetic */ GraffitiViewUtil this$0;

        @Override // com.zui.notes.main.widget.NotesEditText.GraffitiListener
        public void penModelToEditModel() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(Function1<? super String, Unit> function1, GraffitiViewUtil graffitiViewUtil, NotesEditText notesEditText, NestedScrollView nestedScrollView, Function0<Note> function0, Function5<? super Integer, ? super Integer, ? super Boolean, ? super EmptyGraffitiSpan, ? super Integer, Unit> function5, SdkCustomView sdkCustomView, EngineImplProxy engineImplProxy) {
            this.$hitSpan = function1;
            this.this$0 = graffitiViewUtil;
            this.$editText = notesEditText;
            this.$scrollView = nestedScrollView;
            this.$getNoteInfo = function0;
            this.$showIn = function5;
            this.$customView = sdkCustomView;
            this.$engineImplProxy = engineImplProxy;
        }

        @Override // com.zui.notes.main.widget.NotesEditText.GraffitiListener
        public void onShowGraffitiView(int top, int bottom, int pos, EmptyGraffitiSpan tySpan) throws Throwable {
            Logger.d("onShowGraffitiView......top: " + top + ", bottom: " + bottom + ", pos: " + pos + ", ");
            if (tySpan != null) {
                this.$hitSpan.invoke(tySpan.getPartId());
                return;
            }
            if (this.this$0.getEmptyGraffitiSpan() != null) {
                GraffitiViewUtil.saveOldEmptyGraffitiSpan$default(this.this$0, this.$editText, this.$customView, this.$engineImplProxy, false, false, 24, null);
            }
            if (bottom == Integer.MIN_VALUE) {
                StringBuilder sbAppend = new StringBuilder().append("editText.height: ");
                ViewParent parent = this.$editText.getParent();
                Objects.requireNonNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                Logger.i(sbAppend.append(((ViewGroup) parent).getHeight()).toString());
                if (pos == -1) {
                    GraffitiViewUtil graffitiViewUtil = this.this$0;
                    ViewParent parent2 = this.$editText.getParent();
                    Objects.requireNonNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                    graffitiViewUtil.spanHeight = (((ViewGroup) parent2).getHeight() - top) + ResUtils.getDimensionPixelSize(R.dimen.dp_48);
                    int screenHeight = (ScreenUtils.getScreenHeight(this.$editText.getContext()) - this.$scrollView.getTop()) - ResUtils.getDimensionPixelSize(R.dimen.dp_48);
                    if (this.this$0.spanHeight < screenHeight) {
                        this.this$0.spanHeight = screenHeight;
                    }
                } else {
                    int lineHeight = this.$editText.getLineHeight() * 10;
                    if (lineHeight < ImageEditHelper.getGraffitiMinHeight()) {
                        lineHeight = ImageEditHelper.getGraffitiMinHeight();
                    }
                    this.this$0.spanHeight = lineHeight;
                }
                int i = this.this$0.spanMinHeight + 1;
                int i2 = this.this$0.spanMaxHeight;
                int i3 = this.this$0.spanHeight;
                if (i <= i3 && i3 < i2) {
                    this.this$0.spanHeight += ImageEditHelper.getGraffitiMinHeight();
                }
                if (this.this$0.spanHeight > 3000) {
                    this.this$0.spanHeight = 3000;
                }
                GraffitiViewUtil graffitiViewUtil2 = this.this$0;
                EmptyGraffitiSpan emptyGraffitiSpanCreateEmptyGraffitiSpan = graffitiViewUtil2.createEmptyGraffitiSpan(this.$getNoteInfo, graffitiViewUtil2.spanHeight);
                this.this$0.setEmptyGraffitiSpan(emptyGraffitiSpanCreateEmptyGraffitiSpan);
                SpannableStringBuilder spannableStringBuilderCreateSpannableStringBuilder = this.this$0.createSpannableStringBuilder(emptyGraffitiSpanCreateEmptyGraffitiSpan);
                if (pos == -1) {
                    this.$editText.append(Constants.NLINE_CHAR);
                    this.$editText.append(spannableStringBuilderCreateSpannableStringBuilder);
                    this.$editText.append(Constants.NLINE_CHAR);
                } else {
                    this.$editText.getText().insert(pos, Constants.NLINE_CHAR);
                    this.$editText.getText().insert(pos + 1, spannableStringBuilderCreateSpannableStringBuilder);
                    this.$editText.getText().insert(pos + 2, Constants.NLINE_CHAR);
                }
                this.this$0.setSpanStart(this.$editText.getEditableText().getSpanStart(emptyGraffitiSpanCreateEmptyGraffitiSpan));
                this.this$0.setSpanEnd(this.$editText.getEditableText().getSpanEnd(emptyGraffitiSpanCreateEmptyGraffitiSpan));
                Logger.i("spaneStart: " + this.this$0.getSpanStart() + "; spanEnd: " + this.this$0.getSpanEnd() + "; spanHeight: " + this.this$0.spanHeight + "; length: " + this.$editText.getEditableText().length());
                this.$showIn.invoke(Integer.valueOf(top), Integer.valueOf(this.this$0.spanHeight), Boolean.valueOf(pos == -1), emptyGraffitiSpanCreateEmptyGraffitiSpan, Integer.valueOf(this.this$0.getGraffitiLocationType(this.$editText)));
                GraffitiViewUtil graffitiViewUtil3 = this.this$0;
                graffitiViewUtil3.resetRefreshSpan(this.$editText, graffitiViewUtil3.getSpanStart(), this.this$0.getSpanEnd());
            } else {
                this.this$0.setEmptyGraffitiSpan(tySpan);
                this.this$0.setSpanStart(this.$editText.getEditableText().getSpanStart(tySpan));
                this.this$0.setSpanEnd(this.$editText.getEditableText().getSpanEnd(tySpan));
                final int dimensionPixelSize = ((bottom - top) - ResUtils.getDimensionPixelSize(R.dimen.dp_8)) - this.$editText.getPaint().getFontMetricsInt().descent;
                Logger.i("spanHeight: " + this.this$0.spanHeight + ", height: " + dimensionPixelSize);
                Function5<Integer, Integer, Boolean, EmptyGraffitiSpan, Integer, Unit> function5 = this.$showIn;
                Integer numValueOf = Integer.valueOf(top);
                Integer numValueOf2 = Integer.valueOf(dimensionPixelSize);
                Intrinsics.checkNotNull(tySpan);
                function5.invoke(numValueOf, numValueOf2, false, tySpan, Integer.valueOf(this.this$0.getGraffitiLocationType(this.$editText)));
                this.this$0.graffitiRefreshHandler.removeCallbacksAndMessages(null);
                Handler handler = this.this$0.graffitiRefreshHandler;
                final SdkCustomView sdkCustomView = this.$customView;
                final GraffitiViewUtil graffitiViewUtil4 = this.this$0;
                final NotesEditText notesEditText = this.$editText;
                handler.postDelayed(new Runnable() { // from class: com.zui.notes.main.ui.viewmodel.GraffitiViewUtil$initRichScroll$2$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        GraffitiViewUtil.AnonymousClass2.m311onShowGraffitiView$lambda2(sdkCustomView, dimensionPixelSize, graffitiViewUtil4, notesEditText);
                    }
                }, 1000L);
            }
            this.this$0.bottomDiff = 0.0f;
            this.this$0.topDiff = 0.0f;
            GraffitiViewUtil graffitiViewUtil5 = this.this$0;
            EmptyGraffitiSpan emptyGraffitiSpan = graffitiViewUtil5.getEmptyGraffitiSpan();
            Intrinsics.checkNotNull(emptyGraffitiSpan);
            graffitiViewUtil5.height = emptyGraffitiSpan.getHeight();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: onShowGraffitiView$lambda-2, reason: not valid java name */
        public static final void m311onShowGraffitiView$lambda2(SdkCustomView customView, int i, GraffitiViewUtil this$0, NotesEditText editText) {
            Intrinsics.checkNotNullParameter(customView, "$customView");
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(editText, "$editText");
            EmptyGraffitiSpan emptyGraffitiSpan = customView.getEmptyGraffitiSpan();
            if (emptyGraffitiSpan != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                emptyGraffitiSpan.changeSize(i);
                this$0.resetRefreshSpan(editText, this$0.getSpanStart(), this$0.getSpanEnd());
                Logger.d("show Empty::: " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        }

        @Override // com.zui.notes.main.widget.NotesEditText.GraffitiListener
        public void updateGraffitiTop(Editable editable, Layout layout) {
            NoteGraffitiHelper.getInstance().refreshOpenedGraffitiViewLocation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getGraffitiLocationType(NotesEditText editText) {
        if (isInsertEnd(editText)) {
            return -2;
        }
        return isInsertStart(editText) ? -1 : -3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void resetRefreshSpan(NotesEditText editText, int start, int end) {
        this.graffitiRefreshHandler.removeCallbacksAndMessages(null);
        editText.resetRefreshSpan(start, end);
    }

    private final boolean isInsertStart(NotesEditText editText) {
        String string = editText.getEditableText().toString();
        if (this.spanStart <= 0 || TextUtils.isEmpty(string)) {
            return true;
        }
        if (this.spanStart > string.length()) {
            return false;
        }
        String strSubstring = string.substring(0, this.spanStart);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        if (TextUtils.isEmpty(strSubstring)) {
            return true;
        }
        return TextUtils.isEmpty(StringsKt.trim((CharSequence) StringsKt.replace$default(strSubstring, Constants.NLINE_CHAR, "", false, 4, (Object) null)).toString());
    }

    private final boolean isInsertEnd(NotesEditText editText) {
        String string = editText.getEditableText().toString();
        int i = this.spanEnd;
        if (i < 0) {
            return false;
        }
        if (i > string.length()) {
            return true;
        }
        String strSubstring = string.substring(this.spanEnd);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
        if (TextUtils.isEmpty(strSubstring)) {
            return true;
        }
        return TextUtils.isEmpty(StringsKt.trim((CharSequence) StringsKt.replace$default(strSubstring, Constants.NLINE_CHAR, "", false, 4, (Object) null)).toString());
    }

    public final EmptyGraffitiSpan createEmptyGraffitiSpan(Function0<Note> getNoteInfo, int height) {
        Intrinsics.checkNotNullParameter(getNoteInfo, "getNoteInfo");
        Note noteInvoke = getNoteInfo.invoke();
        return new EmptyGraffitiSpan(noteInvoke != null ? noteInvoke.getImgFolder() : null, height);
    }

    public final SpannableStringBuilder createSpannableStringBuilder(EmptyGraffitiSpan graffitiSpan) {
        Intrinsics.checkNotNullParameter(graffitiSpan, "graffitiSpan");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("￼");
        spannableStringBuilder.setSpan(graffitiSpan, 0, 1, 33);
        return spannableStringBuilder;
    }

    public static /* synthetic */ void saveOldEmptyGraffitiSpan$default(GraffitiViewUtil graffitiViewUtil, NotesEditText notesEditText, SdkCustomView sdkCustomView, EngineImplProxy engineImplProxy, boolean z, boolean z2, int i, Object obj) throws Throwable {
        if ((i & 8) != 0) {
            z = true;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            z2 = false;
        }
        graffitiViewUtil.saveOldEmptyGraffitiSpan(notesEditText, sdkCustomView, engineImplProxy, z3, z2);
    }

    public final void saveOldEmptyGraffitiSpan(final NotesEditText editText, final SdkCustomView customView, final EngineImplProxy engineImplProxy, final boolean isUpdateEdit, boolean savePackage) throws Throwable {
        onCustomViewEmpty oncustomviewempty;
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(customView, "customView");
        if (engineImplProxy == null) {
            return;
        }
        if (savePackage) {
            engineImplProxy.saveFile(customView);
        }
        final EmptyGraffitiSpan emptyGraffitiSpan = customView.getEmptyGraffitiSpan();
        if (emptyGraffitiSpan == null || customView.getVisibility() != 0 || customView.getDoodleInputView().getWidth() == 0 || customView.getDoodleInputView().getHeight() == 0) {
            return;
        }
        if (!TextUtils.isEmpty(customView.getEmptyGraffitiSpan().getPartId()) && (oncustomviewempty = this.mOnCustomViewEmpty) != null) {
            oncustomviewempty.setCustomViewEmpty(customView.getEngine().isEmpty(customView, customView.getEmptyGraffitiSpan().getPartId()));
        }
        this.graffitiSaveHandler.removeCallbacksAndMessages(null);
        Logger.d("saveOldEmptyGraffitiSpan isUpdateEdit:" + isUpdateEdit);
        SdkCustomView sdkCustomView = customView;
        if (engineImplProxy.isSelection(sdkCustomView)) {
            customView.getEngine().clearSelection(sdkCustomView);
            CoroutinesHelper.INSTANCE.launchIOThread(new Runnable() { // from class: com.zui.notes.main.ui.viewmodel.GraffitiViewUtil$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    GraffitiViewUtil.m303saveOldEmptyGraffitiSpan$lambda1(engineImplProxy, customView, this, editText, emptyGraffitiSpan, isUpdateEdit);
                }
            });
        } else {
            saveEmptyGraffitiSpan(editText, customView, emptyGraffitiSpan, isUpdateEdit);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: saveOldEmptyGraffitiSpan$lambda-1, reason: not valid java name */
    public static final void m303saveOldEmptyGraffitiSpan$lambda1(EngineImplProxy engineImplProxy, final SdkCustomView customView, final GraffitiViewUtil this$0, final NotesEditText editText, final EmptyGraffitiSpan localEmptyGraffitiSpan, final boolean z) {
        Intrinsics.checkNotNullParameter(customView, "$customView");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(editText, "$editText");
        Intrinsics.checkNotNullParameter(localEmptyGraffitiSpan, "$localEmptyGraffitiSpan");
        engineImplProxy.waitForIdle(customView);
        CoroutinesHelper.INSTANCE.launchUIThread(new Runnable() { // from class: com.zui.notes.main.ui.viewmodel.GraffitiViewUtil$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                GraffitiViewUtil.m304saveOldEmptyGraffitiSpan$lambda1$lambda0(this.f$0, editText, customView, localEmptyGraffitiSpan, z);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: saveOldEmptyGraffitiSpan$lambda-1$lambda-0, reason: not valid java name */
    public static final void m304saveOldEmptyGraffitiSpan$lambda1$lambda0(GraffitiViewUtil this$0, NotesEditText editText, SdkCustomView customView, EmptyGraffitiSpan localEmptyGraffitiSpan, boolean z) throws Throwable {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(editText, "$editText");
        Intrinsics.checkNotNullParameter(customView, "$customView");
        Intrinsics.checkNotNullParameter(localEmptyGraffitiSpan, "$localEmptyGraffitiSpan");
        this$0.saveEmptyGraffitiSpan(editText, customView, localEmptyGraffitiSpan, z);
    }

    public static /* synthetic */ void saveEmptyGraffitiSpan$default(GraffitiViewUtil graffitiViewUtil, NotesEditText notesEditText, SdkCustomView sdkCustomView, EmptyGraffitiSpan emptyGraffitiSpan, boolean z, int i, Object obj) throws Throwable {
        if ((i & 8) != 0) {
            z = true;
        }
        graffitiViewUtil.saveEmptyGraffitiSpan(notesEditText, sdkCustomView, emptyGraffitiSpan, z);
    }

    public final void saveEmptyGraffitiSpan(NotesEditText editText, SdkCustomView customView, EmptyGraffitiSpan localEmptyGraffitiSpan, boolean isUpdateEdit) throws Throwable {
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(customView, "customView");
        Intrinsics.checkNotNullParameter(localEmptyGraffitiSpan, "localEmptyGraffitiSpan");
        if (NoteGraffitiHelper.getInstance().needSaveBitmap(customView)) {
            Pair<Bitmap, Bitmap> graffitiViewBitmap = customView.getGraffitiViewBitmap(getGraffitiBgColor(customView));
            if ((graffitiViewBitmap != null ? (Bitmap) graffitiViewBitmap.first : null) != null) {
                localEmptyGraffitiSpan.changeDrawable((Bitmap) graffitiViewBitmap.first);
                localEmptyGraffitiSpan.changeOriginSize(((Bitmap) graffitiViewBitmap.first).getWidth(), ((Bitmap) graffitiViewBitmap.first).getHeight());
                Logger.d("saveEmptyGraffiti, folder: " + localEmptyGraffitiSpan.getFolder() + "; partId: " + localEmptyGraffitiSpan.getPartId());
                SaveImage saveImage = SaveImage.getInstance();
                String folder = localEmptyGraffitiSpan.getFolder();
                String graffitiPath = localEmptyGraffitiSpan.getGraffitiPath();
                if (graffitiPath == null) {
                    graffitiPath = "";
                }
                saveImage.saveBitmap(graffitiViewBitmap, folder, 100, graffitiPath, localEmptyGraffitiSpan);
            } else {
                Logger.w("saveEmptyGraffitiSpan bitmap is null : return");
                return;
            }
        }
        if (editText.getText() == null) {
            Logger.w("editText.text is null , return now ... ");
            return;
        }
        Editable text = editText.getText();
        Intrinsics.checkNotNullExpressionValue(text, "editText.text");
        int spanStart = text.getSpanStart(localEmptyGraffitiSpan);
        int spanEnd = text.getSpanEnd(localEmptyGraffitiSpan);
        if (spanStart == -1) {
            return;
        }
        if (NoteGraffitiHelper.getInstance().getGraffitiLocationType(localEmptyGraffitiSpan) == -2) {
            if (customView.getEngine() != null && editText.isPenToEdit() && customView.getEngine().isEmpty(customView, localEmptyGraffitiSpan.getPartId())) {
                Logger.i("delete empty content graffiti at the bottom...");
                editText.getText().delete(RangesKt.coerceAtLeast(0, spanStart - 1), text.length());
                editText.getExecutor().reset();
                customView.getEngine().releaseOpenedPart(localEmptyGraffitiSpan.getPartId());
            } else {
                customView.getEmptyGraffitiSpan().changeSize(customView.getHeight());
                resetRefreshSpan(editText, RangesKt.coerceAtLeast(0, spanStart - 1), spanEnd);
            }
        } else if (isUpdateEdit) {
            resetRefreshSpan(editText, spanStart, spanEnd);
        }
        clearEmptyGraffitiSpan();
    }

    public final void saveGraffiti(final SdkCustomView customView, final EngineImplProxy engineImplProxy, long delayed) {
        Intrinsics.checkNotNullParameter(customView, "customView");
        Logger.d("saveGraffiti delayed " + delayed);
        final EmptyGraffitiSpan emptyGraffitiSpan = customView.getEmptyGraffitiSpan();
        this.graffitiSaveHandler.removeCallbacksAndMessages(null);
        this.graffitiSaveHandler.postDelayed(new Runnable() { // from class: com.zui.notes.main.ui.viewmodel.GraffitiViewUtil$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                GraffitiViewUtil.m300saveGraffiti$lambda3(emptyGraffitiSpan, customView, engineImplProxy, this);
            }
        }, delayed);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: saveGraffiti$lambda-3, reason: not valid java name */
    public static final void m300saveGraffiti$lambda3(final EmptyGraffitiSpan emptyGraffitiSpan, final SdkCustomView customView, EngineImplProxy engineImplProxy, GraffitiViewUtil this$0) {
        Intrinsics.checkNotNullParameter(customView, "$customView");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Logger.i("saveGraffiti start....");
        if (emptyGraffitiSpan == null) {
            Logger.w("saveGraffiti emptyGraffitiSpan is null : return");
            return;
        }
        if (!customView.isCanSaveGraffiti()) {
            Logger.w("saveGraffiti do not save graffiti : return");
            return;
        }
        if (engineImplProxy == null) {
            Logger.w("saveGraffiti engineImplProxy is null : return");
            return;
        }
        if (engineImplProxy.hasDestroy()) {
            Logger.w("saveGraffiti engineImplProxy has destroyed : return");
            return;
        }
        if (customView.getDoodleInputView().getWidth() == 0 || customView.getDoodleInputView().getHeight() == 0) {
            Logger.w("saveGraffiti doodleInputView width or height is zero : return");
            return;
        }
        SdkCustomView sdkCustomView = customView;
        engineImplProxy.saveFile(sdkCustomView);
        if (engineImplProxy.isSelection(sdkCustomView)) {
            Logger.w("saveGraffiti graffiti has Selection rect : return");
            return;
        }
        if (NoteGraffitiHelper.getInstance().needSaveBitmap(customView)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            final Pair<Bitmap, Bitmap> graffitiViewBitmap = customView.getGraffitiViewBitmap(this$0.getGraffitiBgColor(sdkCustomView));
            Logger.i("getGraffitiViewBitmap time = " + (System.currentTimeMillis() - jCurrentTimeMillis));
            CoroutinesHelper.INSTANCE.launchIOThread(new Runnable() { // from class: com.zui.notes.main.ui.viewmodel.GraffitiViewUtil$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    GraffitiViewUtil.m301saveGraffiti$lambda3$lambda2(graffitiViewBitmap, emptyGraffitiSpan, customView);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: saveGraffiti$lambda-3$lambda-2, reason: not valid java name */
    public static final void m301saveGraffiti$lambda3$lambda2(Pair pair, EmptyGraffitiSpan emptyGraffitiSpan, SdkCustomView customView) throws Throwable {
        Intrinsics.checkNotNullParameter(customView, "$customView");
        if ((pair != null ? (Bitmap) pair.first : null) == null || ((Bitmap) pair.first).isRecycled()) {
            Logger.e("targetBitmap is null or recycled.");
            return;
        }
        Logger.d("autoSave, folder: " + emptyGraffitiSpan.getFolder() + "; partId: " + emptyGraffitiSpan.getPartId());
        SaveImage saveImage = SaveImage.getInstance();
        String folder = emptyGraffitiSpan.getFolder();
        String graffitiPath = emptyGraffitiSpan.getGraffitiPath();
        if (graffitiPath == null) {
            graffitiPath = "";
        }
        saveImage.saveBitmap(pair, folder, 100, graffitiPath, emptyGraffitiSpan);
        customView.setHasSaved(true);
        Logger.d("saveGraffiti end....");
        customView.getContext().sendBroadcast(new Intent("com.zui.notes.UPDATE_LIST"), "com.zui.notes.broadcast_PERMISSION");
    }

    private final Context getContext(Context context) {
        if (context instanceof EditActivity) {
            Logger.i("EditActivity:::context");
            return context;
        }
        if (context instanceof ViewComponentManager.FragmentContextWrapper) {
            Logger.i("FragmentContextWrapper:::context");
            if (((ViewComponentManager.FragmentContextWrapper) context).getBaseContext() instanceof EditActivity) {
                Logger.i("FragmentContextWrapper-EditActivity-context");
                return context;
            }
            return ApplicationContext.INSTANCE.getContext();
        }
        Logger.i("application context.");
        return ApplicationContext.INSTANCE.getContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getGraffitiBgColor(View view) {
        Object obj = SPUtils.get(ApplicationContext.INSTANCE.getContext(), Constants.IS_CREATE_FROM_OFF_SCREEN, false);
        Objects.requireNonNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) obj).booleanValue() && DeviceUtils.isPCMode()) {
            return Color.parseColor("#171717");
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "view.context");
        return getContext(context).getColor(R.color.graffiti_board_bg_no_alpha_color);
    }

    public final void setEditDragFinishListener(final NotesEditText editText, final Function0<Unit> save, final Function0<Note> getNoteInfo) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(save, "save");
        Intrinsics.checkNotNullParameter(getNoteInfo, "getNoteInfo");
        editText.setOnDropFinishListener(new NotesEditText.OnDropFinishListener() { // from class: com.zui.notes.main.ui.viewmodel.GraffitiViewUtil.setEditDragFinishListener.1
            @Override // com.zui.notes.main.widget.NotesEditText.OnDropFinishListener
            public void onDropFinish() {
                save.invoke();
            }

            @Override // com.zui.notes.main.widget.NotesEditText.OnDropFinishListener
            public void onReceiveContent(ClipData.Item item, boolean isTextPlain) throws IOException {
                Intrinsics.checkNotNullParameter(item, "item");
                Activity activityFromView = ContextHelper.INSTANCE.getActivityFromView(editText);
                if (isTextPlain) {
                    DragDropUtils.handlePlainTextDrop(activityFromView, item, editText);
                } else {
                    DragDropUtils.handleOtherDrop(activityFromView, item);
                }
            }

            @Override // com.zui.notes.main.widget.NotesEditText.OnDropFinishListener
            public String getGraffitiFolder() {
                String imgFolder;
                Note noteInvoke = getNoteInfo.invoke();
                return (noteInvoke == null || (imgFolder = noteInvoke.getImgFolder()) == null) ? "" : imgFolder;
            }

            @Override // com.zui.notes.main.widget.NotesEditText.OnDropFinishListener
            public String getVoiceFolder() {
                String voiceFolder;
                Note noteInvoke = getNoteInfo.invoke();
                return (noteInvoke == null || (voiceFolder = noteInvoke.getVoiceFolder()) == null) ? "" : voiceFolder;
            }
        });
    }

    public final void setTitleDragFinishListener(final NoteTitleText titleText, final Function0<Unit> save, Function0<Note> getNoteInfo) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        Intrinsics.checkNotNullParameter(save, "save");
        Intrinsics.checkNotNullParameter(getNoteInfo, "getNoteInfo");
        titleText.setOnDropFinishListener(new NoteTitleText.OnDropFinishListener() { // from class: com.zui.notes.main.ui.viewmodel.GraffitiViewUtil.setTitleDragFinishListener.1
            @Override // com.zui.notes.main.widget.NoteTitleText.OnDropFinishListener
            public void onDropFinish() {
                save.invoke();
            }

            @Override // com.zui.notes.main.widget.NoteTitleText.OnDropFinishListener
            public void onReceiveContent(ClipData clipData) throws IOException {
                Intrinsics.checkNotNullParameter(clipData, "clipData");
                Activity activityFromView = ContextHelper.INSTANCE.getActivityFromView(titleText);
                ClipDescription description = clipData.getDescription();
                if (description != null) {
                    NoteTitleText noteTitleText = titleText;
                    if (description.getMimeTypeCount() > 0) {
                        ClipData.Item itemAt = clipData.getItemAt(0);
                        String mimeType = description.getMimeType(0);
                        Intrinsics.checkNotNullExpressionValue(mimeType, "mimeType");
                        if (StringsKt.startsWith$default(mimeType, "text/plain", false, 2, (Object) null)) {
                            DragDropUtils.handlePlainTextDrop(activityFromView, itemAt, noteTitleText);
                            return;
                        } else {
                            Logger.w("mimeType is not support type " + mimeType + " only show label " + description.getLabel().toString());
                            return;
                        }
                    }
                    Logger.w("clipData.description.mimeTypeCount is 0");
                }
            }
        });
    }

    public final void changeToRichEdit(NotesEditText editText, SdkCustomView customView, EngineImplProxy engineImplProxy) throws Throwable {
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(customView, "customView");
        if (customView.getVisibility() != 0 || engineImplProxy == null) {
            return;
        }
        Logger.i("changeToRichEdit");
        saveOldEmptyGraffitiSpan$default(this, editText, customView, engineImplProxy, true, false, 16, null);
        editText.requestLayout();
    }

    public final void removeGraffitiSaveMessage() {
        Logger.d("remove graffiti save message");
        this.graffitiSaveHandler.removeCallbacksAndMessages(null);
    }

    public final void saveGraffitiCanvas(final SdkCustomView customView, final EngineImplProxy engineImplProxy, final String folder, final String name, final int position) {
        Intrinsics.checkNotNullParameter(customView, "customView");
        Intrinsics.checkNotNullParameter(folder, "folder");
        Intrinsics.checkNotNullParameter(name, "name");
        Logger.d("start graffiti canvas save");
        if (engineImplProxy != null) {
            SdkCustomView sdkCustomView = customView;
            if (!engineImplProxy.isSelection(sdkCustomView)) {
                if (engineImplProxy.hasDestroy()) {
                    this.saveCanvasData.postValue(-1);
                    Logger.w("saveGraffiti engineImplProxy has destroyed : return");
                    return;
                } else if (engineImplProxy.isEmpty(sdkCustomView, name)) {
                    this.saveCanvasData.postValue(Integer.valueOf(position + 1));
                    Logger.w("saveGraffiti name is empty skip current position = " + position + " , name = " + name + ", return");
                    return;
                } else {
                    ThreadExecutor.execute(new Runnable() { // from class: com.zui.notes.main.ui.viewmodel.GraffitiViewUtil$$ExternalSyntheticLambda4
                        @Override // java.lang.Runnable
                        public final void run() {
                            GraffitiViewUtil.m302saveGraffitiCanvas$lambda4(folder, name, engineImplProxy, customView, this, position);
                        }
                    });
                    return;
                }
            }
        }
        this.saveCanvasData.postValue(-1);
        Logger.w("saveGraffiti graffiti has Selection rect : return");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: saveGraffitiCanvas$lambda-4, reason: not valid java name */
    public static final void m302saveGraffitiCanvas$lambda4(String folder, String name, EngineImplProxy engineImplProxy, SdkCustomView customView, GraffitiViewUtil this$0, int i) {
        Intrinsics.checkNotNullParameter(folder, "$folder");
        Intrinsics.checkNotNullParameter(name, "$name");
        Intrinsics.checkNotNullParameter(customView, "$customView");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String imageCanvasAbsoluteFolder = ImageUtils.getImageCanvasAbsoluteFolder(folder);
        String imageCanvasName = ImageUtils.getImageCanvasName(name);
        File file = new File(imageCanvasAbsoluteFolder);
        if (!file.exists()) {
            Logger.d("file mkdirs is result : " + file.mkdirs() + " folder " + folder);
        }
        String strExportImageFile = engineImplProxy.exportImageFile(customView, file, imageCanvasName);
        if (TextUtils.isEmpty(strExportImageFile)) {
            this$0.saveCanvasData.postValue(-1);
        } else {
            this$0.saveCanvasData.postValue(Integer.valueOf(i + 1));
        }
        Logger.d("end graffiti canvas save result = " + strExportImageFile + " curr pos = " + i);
    }

    public final void setOnCustomViewEmpty(onCustomViewEmpty onCustomViewEmpty2) {
        Intrinsics.checkNotNullParameter(onCustomViewEmpty2, "onCustomViewEmpty");
        this.mOnCustomViewEmpty = onCustomViewEmpty2;
    }
}
