package com.zui.notes.main.widget.recycleview;

/* JADX INFO: loaded from: classes2.dex */
public class AdvancedRecycleViewManager {
    private static AdvanceRecycleViewState mCurrentState;

    public enum AdvanceRecycleViewState {
        EDITOPEN,
        EDITCLOSE,
        SWIPEDOPEN
    }

    public static AdvanceRecycleViewState getCurrentStat() {
        return mCurrentState;
    }

    public static void setCurrentState(AdvanceRecycleViewState advanceRecycleViewState) {
        mCurrentState = advanceRecycleViewState;
    }
}
