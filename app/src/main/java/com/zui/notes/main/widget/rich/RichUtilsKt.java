package com.zui.notes.main.widget.rich;

import android.view.MotionEvent;
import android.view.View;
import com.lenovo.api.stylusdraw.DoodleInputView;
import com.lenovo.api.stylusdraw.touch.InputController;
import com.lenovo.api.stylusdraw.view.EditorView;
import com.zui.notes.main.R;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ResUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RichUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0001\u001a\"\u0010\u0007\u001a\u00020\b*\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b\u001a\u0012\u0010\u000e\u001a\u00020\b*\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010\u001a\u001a\u0010\u000e\u001a\u00020\b*\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000b\u001a\"\u0010\u000e\u001a\u00020\b*\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b¨\u0006\u0011"}, d2 = {"getEditorView", "Lcom/lenovo/api/stylusdraw/view/EditorView;", "doodleInputView", "Lcom/lenovo/api/stylusdraw/DoodleInputView;", "getInputController", "Lcom/lenovo/api/stylusdraw/touch/InputController;", "editorView", "pointInGraffitiView", "", "Landroid/view/View;", "localX", "", "localY", "slop", "pointInView", "ev", "Landroid/view/MotionEvent;", "m_main_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
public final class RichUtilsKt {
    public static final EditorView getEditorView(DoodleInputView doodleInputView) {
        Intrinsics.checkNotNullParameter(doodleInputView, "doodleInputView");
        try {
            Method declaredMethod = DoodleInputView.class.getDeclaredMethod("getDrawingEditorView", new Class[0]);
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
            }
            Object objInvoke = declaredMethod != null ? declaredMethod.invoke(doodleInputView, new Object[0]) : null;
            if (objInvoke != null) {
                return (EditorView) objInvoke;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.lenovo.api.stylusdraw.view.EditorView");
        } catch (Exception unused) {
            return null;
        }
    }

    public static final InputController getInputController(EditorView editorView) throws IllegalAccessException, NoSuchFieldException {
        Intrinsics.checkNotNullParameter(editorView, "editorView");
        Field declaredField = EditorView.class.getDeclaredField("inputController");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(editorView);
        if (obj instanceof InputController) {
            return (InputController) obj;
        }
        return null;
    }

    public static final boolean pointInView(View view, MotionEvent ev, float f) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(ev, "ev");
        float f2 = -f;
        return ev.getX() >= f2 && ev.getY() >= f2 && ev.getX() < ((float) (view.getRight() - view.getLeft())) + f && ev.getY() < ((float) (view.getBottom() - view.getTop())) + f;
    }

    public static final boolean pointInView(View view, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(ev, "ev");
        Logger.i("ev.x: " + ev.getX() + "; ev.y: " + ev.getY() + "; left: " + view.getLeft() + "; top: " + view.getTop() + "; right: " + view.getRight() + "; bottom: " + view.getBottom());
        return ev.getX() >= ((float) view.getLeft()) && ev.getY() >= ((float) view.getTop()) && ev.getX() < ((float) view.getRight()) && ev.getY() < ((float) view.getBottom());
    }

    public static final boolean pointInView(View view, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        float f4 = -f3;
        return f >= f4 && f2 >= f4 && f < ((float) (view.getRight() - view.getLeft())) + f3 && f2 < ((float) (view.getBottom() - view.getTop())) + f3;
    }

    public static final boolean pointInGraffitiView(View view, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        float f4 = -f3;
        return f >= f4 && f2 >= f4 && f < ((float) ((view.getRight() + ResUtils.getDimensionPixelSize(R.dimen.notes_horizontal_margin_end)) - view.getLeft())) + f3 && f2 < ((float) (view.getBottom() - view.getTop())) + f3;
    }
}
