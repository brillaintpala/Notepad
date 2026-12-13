package com.zui.notes.utils;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes3.dex */
public class RecyclerViewUtils {
    private RecyclerViewUtils() {
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0053  */
    public static boolean isScrollToTop(RecyclerView recyclerView) {
        int top;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null) {
            return true;
        }
        if (layoutManager.getItemCount() != 0 && (layoutManager instanceof StaggeredGridLayoutManager)) {
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            if (recyclerView.getChildCount() <= 0) {
                top = 0;
            } else {
                View childAt = recyclerView.getChildAt(0);
                if (childAt != null && childAt.getMeasuredHeight() >= recyclerView.getMeasuredHeight()) {
                    return !ViewCompat.canScrollVertically(recyclerView, -1);
                }
                View childAt2 = recyclerView.getChildAt(0);
                if (childAt2 != null) {
                    RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt2.getLayoutParams();
                    top = ((childAt2.getTop() - layoutParams.topMargin) - getRecyclerViewItemInset(layoutParams).top) - recyclerView.getPaddingTop();
                } else {
                    top = 0;
                }
            }
            if (staggeredGridLayoutManager.findFirstCompletelyVisibleItemPositions(null)[0] == 0 && top == 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean isScrollToBottom(ViewGroup viewGroup, RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager != null && layoutManager.getItemCount() != 0 && (layoutManager instanceof StaggeredGridLayoutManager)) {
            View childAt = recyclerView.getChildAt(recyclerView.getChildCount() - 1);
            if (childAt != null && childAt.getMeasuredHeight() >= recyclerView.getMeasuredHeight()) {
                return !ViewCompat.canScrollVertically(recyclerView, 1);
            }
            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
            int[] iArrFindLastCompletelyVisibleItemPositions = staggeredGridLayoutManager.findLastCompletelyVisibleItemPositions(null);
            boolean z = false;
            for (int i : iArrFindLastCompletelyVisibleItemPositions) {
                if (i == staggeredGridLayoutManager.getItemCount() - 1) {
                    z = true;
                }
            }
            if (z) {
                View childAt2 = staggeredGridLayoutManager.getChildAt(iArrFindLastCompletelyVisibleItemPositions[iArrFindLastCompletelyVisibleItemPositions.length - 1]);
                if (childAt2 == null) {
                    Logger.d("scroll to childBottom last null");
                    return true;
                }
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) childAt2.getLayoutParams();
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                childAt2.getLocationInWindow(iArr);
                viewGroup.getLocationInWindow(iArr2);
                if (iArr[1] + childAt2.getMeasuredHeight() + getRecyclerViewItemInset(layoutParams).bottom <= iArr2[1] + viewGroup.getMeasuredHeight()) {
                    return true;
                }
            }
        }
        return false;
    }

    private static Rect getRecyclerViewItemInset(RecyclerView.LayoutParams layoutParams) {
        try {
            Field declaredField = RecyclerView.LayoutParams.class.getDeclaredField("mDecorInsets");
            declaredField.setAccessible(true);
            return (Rect) declaredField.get(layoutParams);
        } catch (Exception e) {
            e.printStackTrace();
            return new Rect(0, 0, 0, 0);
        }
    }
}
