package com.zui.notes.main.widget.recycleview;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SwipeMenu {
    private List<SwipeMenuItem> mSwipMenuItems = new ArrayList();

    public int getSwipeMenuCount() {
        List<SwipeMenuItem> list = this.mSwipMenuItems;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public List<SwipeMenuItem> getMenuItems() {
        return this.mSwipMenuItems;
    }

    public void addMenuItem(SwipeMenuItem swipeMenuItem) {
        List<SwipeMenuItem> list = this.mSwipMenuItems;
        if (list != null) {
            list.add(swipeMenuItem);
        }
    }
}
