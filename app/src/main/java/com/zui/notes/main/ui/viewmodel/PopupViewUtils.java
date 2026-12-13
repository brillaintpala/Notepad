package com.zui.notes.main.ui.viewmodel;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.PopupWindow;
import com.google.android.material.badge.BadgeDrawable;
import com.ted.android.smscard.CardBaseType;
import com.zui.notes.main.R;
import com.zui.notes.main.utils.ApplicationContext;
import com.zui.notes.main.utils.ContextHelper;
import com.zui.notes.main.utils.DialogManager;
import com.zui.notes.main.utils.FloatingViewUtils;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ResUtils;
import com.zui.notes.utils.ScreenUtils;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import zui.app.ActionDialog;

/* JADX INFO: compiled from: PopupViewUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 82\u00020\u0001:\u00018B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u001dJ\u0006\u0010\u001f\u001a\u00020 J\u0006\u0010!\u001a\u00020 J\u0006\u0010\"\u001a\u00020 J&\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020 J\u001e\u0010)\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&J\u001c\u0010*\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020,2\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u001d0.J\u001e\u0010/\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&J&\u00100\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020 J\u000e\u00101\u001a\u00020\u001d2\u0006\u0010+\u001a\u00020,J\u001e\u00101\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020\u00052\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&JF\u00102\u001a\u00020\u001d2\u0006\u00103\u001a\u00020&2\u0006\u00104\u001a\u00020&2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u00105\u001a\u00020&2\u0006\u00106\u001a\u00020&2\u0006\u00107\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\r\u0010\tR\u001b\u0010\u000f\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0010\u0010\tR\u001b\u0010\u0012\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000b\u001a\u0004\b\u0013\u0010\tR\u001b\u0010\u0015\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u000b\u001a\u0004\b\u0016\u0010\tR\u001b\u0010\u0018\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u0019\u0010\tR\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lcom/zui/notes/main/ui/viewmodel/PopupViewUtils;", "", "()V", "deletePopupViewSR", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "mAutoShapeWindow", "Landroid/widget/PopupWindow;", "getMAutoShapeWindow", "()Landroid/widget/PopupWindow;", "mAutoShapeWindow$delegate", "Lkotlin/Lazy;", "mColorPopupWindow", "getMColorPopupWindow", "mColorPopupWindow$delegate", "mPenPopupWindow", "getMPenPopupWindow", "mPenPopupWindow$delegate", "mPopupWindowDelete", "getMPopupWindowDelete", "mPopupWindowDelete$delegate", "mRubberPopupWindow", "getMRubberPopupWindow", "mRubberPopupWindow$delegate", "mSwitchPopupWindow", "getMSwitchPopupWindow", "mSwitchPopupWindow$delegate", "showSwitchViewSR", "dismissPenWin", "", "dismissPop", "isColorPoupShow", "", "isPoupShow", "isSwitchPoupShow", "showAutoShape", "view", "x", "", "y", "isVertical", "showColor", "showDeleteSure", "context", "Landroid/content/Context;", "clearCanvas", "Lkotlin/Function0;", "showEraser", "showPenWin", "showSwitch", "updateToolBarPop", "vertiaclX", "horizontalY", "padX", "padY", "popupWindow", "Companion", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PopupViewUtils {
    private static final int POP_WIN_DEL_HEIGHT = 276;
    private static final int POP_WIN_DEL_WIDTH = 720;

    /* JADX INFO: renamed from: mPopupWindowDelete$delegate, reason: from kotlin metadata */
    private final Lazy mPopupWindowDelete = LazyKt.lazy(new Function0<PopupWindow>() { // from class: com.zui.notes.main.ui.viewmodel.PopupViewUtils$mPopupWindowDelete$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final PopupWindow invoke() {
            PopupWindow popupWindow = new PopupWindow(720, 276);
            popupWindow.setFocusable(true);
            popupWindow.setOutsideTouchable(true);
            popupWindow.setBackgroundDrawable(new ColorDrawable());
            popupWindow.setWindowLayoutType(2038);
            return popupWindow;
        }
    });
    private WeakReference<View> deletePopupViewSR = new WeakReference<>(null);

    /* JADX INFO: renamed from: mRubberPopupWindow$delegate, reason: from kotlin metadata */
    private final Lazy mRubberPopupWindow = LazyKt.lazy(PopupViewUtils$mRubberPopupWindow$2.INSTANCE);

    /* JADX INFO: renamed from: mPenPopupWindow$delegate, reason: from kotlin metadata */
    private final Lazy mPenPopupWindow = LazyKt.lazy(PopupViewUtils$mPenPopupWindow$2.INSTANCE);

    /* JADX INFO: renamed from: mAutoShapeWindow$delegate, reason: from kotlin metadata */
    private final Lazy mAutoShapeWindow = LazyKt.lazy(new Function0<PopupWindow>() { // from class: com.zui.notes.main.ui.viewmodel.PopupViewUtils$mAutoShapeWindow$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final PopupWindow invoke() {
            PopupWindow popupWindow = new PopupWindow(ApplicationContext.INSTANCE.getContext().getResources().getDimensionPixelOffset(R.dimen.dp_240), ApplicationContext.INSTANCE.getContext().getResources().getDimensionPixelOffset(R.dimen.dp_62_5));
            popupWindow.setFocusable(true);
            popupWindow.setOutsideTouchable(false);
            popupWindow.setInputMethodMode(2);
            popupWindow.setBackgroundDrawable(new ColorDrawable());
            return popupWindow;
        }
    });

    /* JADX INFO: renamed from: mSwitchPopupWindow$delegate, reason: from kotlin metadata */
    private final Lazy mSwitchPopupWindow = LazyKt.lazy(new Function0<PopupWindow>() { // from class: com.zui.notes.main.ui.viewmodel.PopupViewUtils$mSwitchPopupWindow$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final PopupWindow invoke() {
            PopupWindow popupWindow = new PopupWindow(ResUtils.getDimensionPixelSize(R.dimen.dp_249_5), ResUtils.getDimensionPixelSize(R.dimen.dp_64));
            popupWindow.setFocusable(true);
            popupWindow.setOutsideTouchable(false);
            popupWindow.setInputMethodMode(2);
            popupWindow.setBackgroundDrawable(new ColorDrawable());
            return popupWindow;
        }
    });
    private WeakReference<View> showSwitchViewSR = new WeakReference<>(null);

    /* JADX INFO: renamed from: mColorPopupWindow$delegate, reason: from kotlin metadata */
    private final Lazy mColorPopupWindow = LazyKt.lazy(new Function0<PopupWindow>() { // from class: com.zui.notes.main.ui.viewmodel.PopupViewUtils$mColorPopupWindow$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final PopupWindow invoke() {
            PopupWindow popupWindow = new PopupWindow(ResUtils.getDimensionPixelSize(R.dimen.dp_223), ResUtils.getDimensionPixelSize(R.dimen.dp_240));
            popupWindow.setFocusable(true);
            popupWindow.setOutsideTouchable(false);
            popupWindow.setInputMethodMode(2);
            popupWindow.setBackgroundDrawable(new ColorDrawable());
            return popupWindow;
        }
    });

    private final PopupWindow getMPopupWindowDelete() {
        return (PopupWindow) this.mPopupWindowDelete.getValue();
    }

    public final void showDeleteSure(Context context, final Function0<Unit> clearCanvas) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clearCanvas, "clearCanvas");
        if (getMPopupWindowDelete().getContentView() == null) {
            String str = hashCode() + DialogManager.INSTANCE.getDIALOG_TYPE_CLEAR_ALL();
            DialogManager.INSTANCE.getInstance().addDialogListener(str, new DialogManager.DialogListener() { // from class: com.zui.notes.main.ui.viewmodel.PopupViewUtils.showDeleteSure.1
                @Override // com.zui.notes.main.utils.DialogManager.DialogListener
                public void onCancelListener() {
                }

                @Override // com.zui.notes.main.utils.DialogManager.DialogListener
                public void onNegativeClick() {
                }

                @Override // com.zui.notes.main.utils.DialogManager.DialogListener
                public void onOptionItemsClick(String[] list, ActionDialog dialog, int which) {
                }

                @Override // com.zui.notes.main.utils.DialogManager.DialogListener
                public void onPositiveClick() {
                    clearCanvas.invoke();
                }
            });
            DialogManager.INSTANCE.getInstance().startActionDialogActivity(context.getString(R.string.are_you_sure_you_want_to_clear), context.getString(R.string.action_cancel), context.getString(R.string.clean_up), str, context);
        }
    }

    private final PopupWindow getMRubberPopupWindow() {
        return (PopupWindow) this.mRubberPopupWindow.getValue();
    }

    public final void showEraser(View view, int x, int y) {
        Intrinsics.checkNotNullParameter(view, "view");
        updateToolBarPop(R.dimen.dp_72, R.dimen.dp_68, x, y, R.dimen.dp_95, R.dimen.rubber_popup_phone, getMRubberPopupWindow(), view);
    }

    private final PopupWindow getMPenPopupWindow() {
        return (PopupWindow) this.mPenPopupWindow.getValue();
    }

    public final void showPenWin(View view, int x, int y, boolean isVertical) {
        Intrinsics.checkNotNullParameter(view, "view");
        Logger.d("nowView showPenWin---> x: " + x + "; y : " + y);
        int dimensionPixelOffset = ApplicationContext.INSTANCE.getContext().getResources().getDimensionPixelOffset(R.dimen.dp_240);
        int dimensionPixelOffset2 = ApplicationContext.INSTANCE.getContext().getResources().getDimensionPixelOffset(R.dimen.dp_138_5);
        if (isVertical) {
            dimensionPixelOffset = ApplicationContext.INSTANCE.getContext().getResources().getDimensionPixelOffset(R.dimen.dp_138_5);
            dimensionPixelOffset2 = ApplicationContext.INSTANCE.getContext().getResources().getDimensionPixelOffset(R.dimen.dp_240);
        }
        getMPenPopupWindow().setWidth(dimensionPixelOffset);
        getMPenPopupWindow().setHeight(dimensionPixelOffset2);
        updateToolBarPop(R.dimen.dp_22, R.dimen.dp_22, x, y, R.dimen.dp_60, R.dimen.pen_popup_phone, getMPenPopupWindow(), view);
    }

    private final PopupWindow getMAutoShapeWindow() {
        return (PopupWindow) this.mAutoShapeWindow.getValue();
    }

    public final void showAutoShape(View view, int x, int y, boolean isVertical) {
        Intrinsics.checkNotNullParameter(view, "view");
        int dimensionPixelOffset = ApplicationContext.INSTANCE.getContext().getResources().getDimensionPixelOffset(R.dimen.dp_240);
        int dimensionPixelOffset2 = ApplicationContext.INSTANCE.getContext().getResources().getDimensionPixelOffset(R.dimen.dp_62_5);
        if (isVertical) {
            dimensionPixelOffset = ApplicationContext.INSTANCE.getContext().getResources().getDimensionPixelOffset(R.dimen.dp_62_5);
            dimensionPixelOffset2 = ApplicationContext.INSTANCE.getContext().getResources().getDimensionPixelOffset(R.dimen.dp_240);
        }
        getMAutoShapeWindow().setWidth(dimensionPixelOffset);
        getMAutoShapeWindow().setHeight(dimensionPixelOffset2);
        updateToolBarPop(R.dimen.dp_100, R.dimen.dp_100, x, y, R.dimen.dp_150, R.dimen.dp_18, getMAutoShapeWindow(), view);
    }

    public final void dismissPenWin() {
        getMPenPopupWindow().dismiss();
    }

    public final boolean isPoupShow() {
        return getMPenPopupWindow().isShowing() || getMRubberPopupWindow().isShowing() || getMSwitchPopupWindow().isShowing() || getMColorPopupWindow().isShowing() || getMAutoShapeWindow().isShowing();
    }

    public final boolean isSwitchPoupShow() {
        return getMSwitchPopupWindow().isShowing();
    }

    public final boolean isColorPoupShow() {
        return getMColorPopupWindow().isShowing();
    }

    private final PopupWindow getMSwitchPopupWindow() {
        return (PopupWindow) this.mSwitchPopupWindow.getValue();
    }

    public final void showSwitch(Context context) {
        View viewInflate;
        Intrinsics.checkNotNullParameter(context, "context");
        if (getMSwitchPopupWindow().getContentView() == null) {
            if (this.deletePopupViewSR.get() == null) {
                viewInflate = View.inflate(context, R.layout.layout_switch, null);
                this.showSwitchViewSR = new WeakReference<>(viewInflate);
                Intrinsics.checkNotNullExpressionValue(viewInflate, "{\n                View.i…          }\n            }");
            } else {
                View view = this.showSwitchViewSR.get();
                Intrinsics.checkNotNull(view);
                Intrinsics.checkNotNullExpressionValue(view, "{\n                showSw…wSR.get()!!\n            }");
                viewInflate = view;
            }
            getMSwitchPopupWindow().setContentView(viewInflate);
        }
        ContextHelper.Companion companion = ContextHelper.INSTANCE;
        View contentView = getMSwitchPopupWindow().getContentView();
        Intrinsics.checkNotNullExpressionValue(contentView, "mSwitchPopupWindow.contentView");
        if (companion.isActivityFromViewRunning(contentView)) {
            getMSwitchPopupWindow().showAtLocation(getMSwitchPopupWindow().getContentView(), BadgeDrawable.TOP_START, 1530, CardBaseType.Movie.TICKET_FAILURE);
        }
    }

    public final void showSwitch(View view, int x, int y) {
        Intrinsics.checkNotNullParameter(view, "view");
        updateToolBarPop(R.dimen.dp_205, R.dimen.dp_10, x, y, R.dimen.dp_205, R.dimen.dp_18, getMSwitchPopupWindow(), view);
    }

    private final PopupWindow getMColorPopupWindow() {
        return (PopupWindow) this.mColorPopupWindow.getValue();
    }

    public final void showColor(View view, int x, int y) {
        Intrinsics.checkNotNullParameter(view, "view");
        updateToolBarPop(R.dimen.dp_103, R.dimen.dp_195, x, y, R.dimen.dp_103, R.dimen.color_popup_phone, getMColorPopupWindow(), view);
    }

    public final void dismissPop() {
        getMRubberPopupWindow().dismiss();
        getMPenPopupWindow().dismiss();
        getMColorPopupWindow().dismiss();
        getMSwitchPopupWindow().dismiss();
        getMAutoShapeWindow().dismiss();
    }

    public final void updateToolBarPop(int vertiaclX, int horizontalY, int x, int y, int padX, int padY, PopupWindow popupWindow, View view) {
        int dimensionPixelSize;
        int dimensionPixelSize2;
        int dimensionPixelSize3;
        int dimensionPixelSize4;
        Intrinsics.checkNotNullParameter(popupWindow, "popupWindow");
        Intrinsics.checkNotNullParameter(view, "view");
        dismissPop();
        popupWindow.setContentView(view);
        Logger.d(" popupWindow.height:  " + popupWindow.getHeight() + " y:" + y + "; ResUtils.getDimensionPixelSize(R.dimen.dp_18): " + ResUtils.getDimensionPixelSize(R.dimen.dp_18));
        int viewGravity = FloatingViewUtils.getInstance().getViewGravity();
        if (viewGravity == 3) {
            dimensionPixelSize = x + ResUtils.getDimensionPixelSize(R.dimen.dp_50);
            dimensionPixelSize2 = ResUtils.getDimensionPixelSize(horizontalY);
        } else {
            if (viewGravity != 5) {
                if (viewGravity == 48) {
                    dimensionPixelSize3 = y + ResUtils.getDimensionPixelSize(R.dimen.dp_50);
                    dimensionPixelSize4 = ResUtils.getDimensionPixelSize(vertiaclX);
                } else if (viewGravity != 80) {
                    dimensionPixelSize = 0;
                    dimensionPixelSize3 = 0;
                } else if (ScreenUtils.isPad(ApplicationContext.INSTANCE.getContext())) {
                    dimensionPixelSize3 = (y - popupWindow.getHeight()) - ResUtils.getDimensionPixelSize(R.dimen.dp_18);
                    dimensionPixelSize4 = ResUtils.getDimensionPixelSize(vertiaclX);
                } else {
                    dimensionPixelSize3 = (y - popupWindow.getHeight()) - ResUtils.getDimensionPixelSize(R.dimen.dp_18);
                    dimensionPixelSize4 = ResUtils.getDimensionPixelSize(padX);
                }
                dimensionPixelSize = x - dimensionPixelSize4;
            } else {
                dimensionPixelSize = (x - popupWindow.getWidth()) - ResUtils.getDimensionPixelSize(R.dimen.dp_20);
                dimensionPixelSize2 = ResUtils.getDimensionPixelSize(horizontalY);
            }
            Logger.d("nowView updateToolBarPop---> x: " + dimensionPixelSize + "; y : " + dimensionPixelSize3);
            popupWindow.showAtLocation(view, 0, dimensionPixelSize, dimensionPixelSize3);
        }
        dimensionPixelSize3 = y - dimensionPixelSize2;
        Logger.d("nowView updateToolBarPop---> x: " + dimensionPixelSize + "; y : " + dimensionPixelSize3);
        popupWindow.showAtLocation(view, 0, dimensionPixelSize, dimensionPixelSize3);
    }
}
