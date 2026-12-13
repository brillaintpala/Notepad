package com.zui.notes.main.utils;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class SingleLiveData<T> extends MutableLiveData<T> {
    private final HashMap<Observer<? super T>, AtomicBoolean> mPendingMap = new HashMap<>();

    @Override // androidx.lifecycle.LiveData
    public void observe(LifecycleOwner lifecycleOwner, final Observer<? super T> observer) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        this.mPendingMap.put(observer, new AtomicBoolean(false));
        lifecycle.addObserver(new LifecycleEventObserver() { // from class: com.zui.notes.main.utils.SingleLiveData$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                this.f$0.m344lambda$observe$0$comzuinotesmainutilsSingleLiveData(observer, lifecycleOwner2, event);
            }
        });
        super.observe(lifecycleOwner, new Observer() { // from class: com.zui.notes.main.utils.SingleLiveData$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f$0.m345lambda$observe$1$comzuinotesmainutilsSingleLiveData(observer, obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$observe$0$com-zui-notes-main-utils-SingleLiveData, reason: not valid java name */
    /* synthetic */ void m344lambda$observe$0$comzuinotesmainutilsSingleLiveData(Observer observer, LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            this.mPendingMap.remove(observer);
        }
    }

    /* JADX INFO: renamed from: lambda$observe$1$com-zui-notes-main-utils-SingleLiveData, reason: not valid java name */
    /* synthetic */ void m345lambda$observe$1$comzuinotesmainutilsSingleLiveData(Observer observer, Object obj) {
        AtomicBoolean atomicBoolean = this.mPendingMap.get(observer);
        if (atomicBoolean == null || !atomicBoolean.compareAndSet(true, false)) {
            return;
        }
        observer.onChanged(obj);
    }

    @Override // androidx.lifecycle.LiveData
    public void observeForever(Observer<? super T> observer) {
        this.mPendingMap.put(observer, new AtomicBoolean(false));
        super.observeForever(observer);
    }

    @Override // androidx.lifecycle.LiveData
    public void removeObserver(Observer<? super T> observer) {
        this.mPendingMap.remove(observer);
        super.removeObserver(observer);
    }

    @Override // androidx.lifecycle.LiveData
    public void removeObservers(LifecycleOwner lifecycleOwner) {
        this.mPendingMap.clear();
        super.removeObservers(lifecycleOwner);
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public void setValue(T t) {
        Iterator<AtomicBoolean> it = this.mPendingMap.values().iterator();
        while (it.hasNext()) {
            it.next().set(true);
        }
        super.setValue(t);
    }
}
