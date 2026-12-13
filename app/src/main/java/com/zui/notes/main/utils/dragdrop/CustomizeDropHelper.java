package com.zui.notes.main.utils.dragdrop;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipDescription;
import android.os.Build;
import android.view.DragEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.util.Predicate;
import androidx.core.view.ContentInfoCompat;
import androidx.core.view.ViewCompat;
import androidx.draganddrop.DropHelper;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class CustomizeDropHelper {
    public static View.OnDragListener configureView(Activity activity, View view, final String[] strArr, DropHelper.Options options) {
        AffordanceHighlighter.Builder builderForView = AffordanceHighlighter.forView(view, new Predicate() { // from class: com.zui.notes.main.utils.dragdrop.CustomizeDropHelper$$ExternalSyntheticLambda2
            @Override // androidx.core.util.Predicate
            public final boolean test(Object obj) {
                return CustomizeDropHelper.lambda$configureView$0(strArr, (ClipDescription) obj);
            }
        });
        if (options.hasHighlightColor()) {
            builderForView.setHighlightColor(options.getHighlightColor());
        }
        if (options.hasHighlightCornerRadiusPx()) {
            builderForView.setHighlightCornerRadiusPx(options.getHighlightCornerRadiusPx());
        }
        builderForView.shouldAcceptDragsWithLocalState(options.shouldAcceptDragsWithLocalState());
        return setHighlightingAndHandling(view, builderForView.build(), activity);
    }

    static /* synthetic */ boolean lambda$configureView$0(String[] strArr, ClipDescription clipDescription) {
        if (clipDescription == null) {
            return false;
        }
        for (String str : strArr) {
            if (clipDescription.hasMimeType(str)) {
                return true;
            }
        }
        return false;
    }

    private static View.OnDragListener setHighlightingAndHandling(View view, final AffordanceHighlighter affordanceHighlighter, Activity activity) {
        if (Build.VERSION.SDK_INT >= 31 || (view instanceof AppCompatEditText)) {
            Objects.requireNonNull(affordanceHighlighter);
            return new View.OnDragListener() { // from class: com.zui.notes.main.utils.dragdrop.CustomizeDropHelper$$ExternalSyntheticLambda1
                @Override // android.view.View.OnDragListener
                public final boolean onDrag(View view2, DragEvent dragEvent) {
                    return affordanceHighlighter.onDrag(view2, dragEvent);
                }
            };
        }
        return createHighlightingOnDragListener(affordanceHighlighter, activity);
    }

    private static void requestPermissionsIfNeeded(Activity activity, DragEvent dragEvent) throws RuntimeException {
        ClipData clipData = dragEvent.getClipData();
        if (clipData != null && hasUris(clipData) && activity != null && activity.requestDragAndDropPermissions(dragEvent) == null) {
            throw new RuntimeException("Couldn't get DragAndDropPermissions");
        }
    }

    private static boolean hasUris(ClipData clipData) {
        for (int i = 0; i < clipData.getItemCount(); i++) {
            if (clipData.getItemAt(i).getUri() != null) {
                return true;
            }
        }
        return false;
    }

    private static View.OnDragListener createHighlightingOnDragListener(final AffordanceHighlighter affordanceHighlighter, final Activity activity) {
        return new View.OnDragListener() { // from class: com.zui.notes.main.utils.dragdrop.CustomizeDropHelper$$ExternalSyntheticLambda0
            @Override // android.view.View.OnDragListener
            public final boolean onDrag(View view, DragEvent dragEvent) {
                return CustomizeDropHelper.lambda$createHighlightingOnDragListener$1(activity, affordanceHighlighter, view, dragEvent);
            }
        };
    }

    static /* synthetic */ boolean lambda$createHighlightingOnDragListener$1(Activity activity, AffordanceHighlighter affordanceHighlighter, View view, DragEvent dragEvent) {
        if (dragEvent.getAction() == 3) {
            ContentInfoCompat contentInfoCompatBuild = new ContentInfoCompat.Builder(dragEvent.getClipData(), 3).build();
            try {
                requestPermissionsIfNeeded(activity, dragEvent);
                ViewCompat.performReceiveContent(view, contentInfoCompatBuild);
            } catch (Exception unused) {
                return false;
            }
        }
        return affordanceHighlighter.onDrag(view, dragEvent);
    }
}
