package com.zui.notes.main.ui.viewmodel;

import android.graphics.drawable.ColorDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.PopupWindow;
import com.zui.notes.main.R;
import com.zui.notes.main.utils.ApplicationContext;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: PopupViewUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/widget/PopupWindow;", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 48)
final class PopupViewUtils$mRubberPopupWindow$2 extends Lambda implements Function0<PopupWindow> {
    public static final PopupViewUtils$mRubberPopupWindow$2 INSTANCE = new PopupViewUtils$mRubberPopupWindow$2();

    PopupViewUtils$mRubberPopupWindow$2() {
        super(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: invoke$lambda-1$lambda-0, reason: not valid java name */
    public static final boolean m316invoke$lambda1$lambda0(View view, MotionEvent motionEvent) {
        return false;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final PopupWindow invoke() {
        PopupWindow popupWindow = new PopupWindow(ApplicationContext.INSTANCE.getContext().getResources().getDimensionPixelOffset(R.dimen.dp_165), ApplicationContext.INSTANCE.getContext().getResources().getDimensionPixelOffset(R.dimen.dp_112_5));
        popupWindow.setFocusable(true);
        popupWindow.setOutsideTouchable(false);
        popupWindow.setInputMethodMode(2);
        popupWindow.setBackgroundDrawable(new ColorDrawable());
        popupWindow.setOutsideTouchable(true);
        popupWindow.setTouchInterceptor(new View.OnTouchListener() { // from class: com.zui.notes.main.ui.viewmodel.PopupViewUtils$mRubberPopupWindow$2$$ExternalSyntheticLambda0
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return PopupViewUtils$mRubberPopupWindow$2.m316invoke$lambda1$lambda0(view, motionEvent);
            }
        });
        popupWindow.setFocusable(false);
        return popupWindow;
    }
}
