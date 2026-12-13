package com.zui.notes.main.widget.recycleview.slideedit;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SlideHelper {
    private List<ISlide> mISlides = new ArrayList();

    public void add(ISlide iSlide) {
        this.mISlides.add(iSlide);
    }

    public void remove(ISlide iSlide) {
        this.mISlides.remove(iSlide);
    }

    public void clear() {
        this.mISlides.clear();
    }

    public List<ISlide> getISlideList() {
        return this.mISlides;
    }

    public void slideOpen() {
        Iterator<ISlide> it = this.mISlides.iterator();
        while (it.hasNext()) {
            it.next().slideOpen();
        }
    }

    public void slideClose() {
        Iterator<ISlide> it = this.mISlides.iterator();
        while (it.hasNext()) {
            it.next().slideClose();
        }
    }
}
