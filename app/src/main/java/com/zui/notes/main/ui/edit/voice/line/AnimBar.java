package com.zui.notes.main.ui.edit.voice.line;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.utils.Logger;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AnimBar.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ,\u0010\u0016\u001a\u00020\u000b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u00182\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0014\u0010 \u001a\u00020\u001d2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00070\u0018J\b\u0010\"\u001a\u00020\u001dH\u0002R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013¨\u0006#"}, d2 = {"Lcom/zui/notes/main/ui/edit/voice/line/AnimBar;", "Landroid/view/View;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "defStyleAttr", "", "defStyleRes", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "anim", "Landroid/animation/AnimatorSet;", "data", "", "paint", "Landroid/graphics/Paint;", "shader", "Landroid/graphics/LinearGradient;", "getShader", "()Landroid/graphics/LinearGradient;", "shader$delegate", "Lkotlin/Lazy;", "buildAnimator", "new", "", "old", "time", "", "onDraw", "", Constants.CANVAS_NAME, "Landroid/graphics/Canvas;", "setData", "list", "setupBgPaint", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AnimBar extends View {
    private AnimatorSet anim;
    private List<Integer> data;
    private final Paint paint;

    /* JADX INFO: renamed from: shader$delegate, reason: from kotlin metadata */
    private final Lazy shader;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnimBar(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnimBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AnimBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ AnimBar(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnimBar(final Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setStrokeWidth(20.0f);
        paint.setColor(-7829368);
        this.paint = paint;
        this.shader = LazyKt.lazy(new Function0<LinearGradient>() { // from class: com.zui.notes.main.ui.edit.voice.line.AnimBar$shader$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final LinearGradient invoke() {
                Resources resources = context.getResources();
                return new LinearGradient(0.0f, 0.0f, this.getMeasuredWidth(), this.getMeasuredHeight(), new int[]{resources.getColor(R.color.voice_color1), resources.getColor(R.color.voice_color2), resources.getColor(R.color.voice_color3), resources.getColor(R.color.voice_color4), resources.getColor(R.color.voice_color5)}, (float[]) null, Shader.TileMode.CLAMP);
            }
        });
        this.data = new ArrayList();
    }

    private final LinearGradient getShader() {
        return (LinearGradient) this.shader.getValue();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Path path = new Path();
        float measuredWidth = ((getMeasuredWidth() - (this.data.size() * 13)) - 1.0f) / 2;
        float measuredHeight = getMeasuredHeight() / 2.0f;
        int i = 0;
        for (Object obj : this.data) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            float fIntValue = ((((Number) obj).intValue() / 50) * getMeasuredHeight()) / 2.0f;
            float f = measuredWidth + (i * 13);
            path.addRoundRect(f, measuredHeight - fIntValue, f + 4, measuredHeight + fIntValue, 5.0f, 5.0f, Path.Direction.CW);
            i = i2;
        }
        canvas.clipPath(path);
        setupBgPaint();
        canvas.drawPaint(this.paint);
    }

    private final void setupBgPaint() {
        this.paint.setShader(getShader());
    }

    public final void setData(List<Integer> list) {
        ArrayList list2;
        Intrinsics.checkNotNullParameter(list, "list");
        Logger.i("list size: " + list.size());
        if (!list.isEmpty()) {
            List<Integer> list3 = CollectionsKt.toList(list);
            if (this.data.isEmpty()) {
                int size = list3.size();
                ArrayList arrayList = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    arrayList.add(0);
                }
                list2 = arrayList;
            } else {
                list2 = CollectionsKt.toList(this.data);
            }
            int size2 = list3.size();
            ArrayList arrayList2 = new ArrayList(size2);
            for (int i2 = 0; i2 < size2; i2++) {
                arrayList2.add(0);
            }
            this.data = arrayList2;
            AnimatorSet animatorSet = this.anim;
            if (animatorSet == null || !animatorSet.isRunning()) {
                AnimatorSet animatorSetBuildAnimator = buildAnimator(list3, list2, 250L);
                animatorSetBuildAnimator.start();
                Logger.i("Animator start");
                this.anim = animatorSetBuildAnimator;
            }
        }
    }

    private final AnimatorSet buildAnimator(List<Integer> list, final List<Integer> old, long time) {
        AnimatorSet animatorSet = new AnimatorSet();
        int size = list.size();
        for (final int i = 0; i < size; i++) {
            final int iIntValue = list.get(i).intValue() - old.get(i).intValue();
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(old.get(i).intValue(), list.get(i).intValue());
            valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.zui.notes.main.ui.edit.voice.line.AnimBar$$ExternalSyntheticLambda1
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    AnimBar.m277buildAnimator$lambda9$lambda6$lambda5(this.f$0, i, old, iIntValue, valueAnimator);
                }
            });
            animatorSet.play(valueAnimatorOfInt);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.zui.notes.main.ui.edit.voice.line.AnimBar$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                AnimBar.m278buildAnimator$lambda9$lambda8$lambda7(this.f$0, valueAnimator);
            }
        });
        animatorSet.play(valueAnimatorOfFloat);
        animatorSet.setDuration(time);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildAnimator$lambda-9$lambda-6$lambda-5, reason: not valid java name */
    public static final void m277buildAnimator$lambda9$lambda6$lambda5(AnimBar this$0, int i, List old, int i2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(old, "$old");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.data.set(i, Integer.valueOf((int) (((Number) old.get(i)).floatValue() + (i2 * it.getAnimatedFraction()))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: buildAnimator$lambda-9$lambda-8$lambda-7, reason: not valid java name */
    public static final void m278buildAnimator$lambda9$lambda8$lambda7(AnimBar this$0, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "it");
        this$0.invalidate();
    }
}
