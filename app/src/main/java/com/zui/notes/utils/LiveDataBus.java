package com.zui.notes.utils;

import androidx.lifecycle.MutableLiveData;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class LiveDataBus {
    private final Map<String, MutableLiveData<Object>> bus;

    private LiveDataBus() {
        this.bus = new HashMap();
    }

    public static <T> MutableLiveData<T> getInstance(String str) {
        return InstanceHolder.INSTANCE.with(str);
    }

    private <T> MutableLiveData<T> with(String str) {
        if (!this.bus.containsKey(str)) {
            this.bus.put(str, new MutableLiveData<>());
        }
        return (MutableLiveData) this.bus.get(str);
    }

    public void doNotSendAnymore(String str) {
        this.bus.remove(str);
    }

    private static class InstanceHolder {
        static final LiveDataBus INSTANCE = new LiveDataBus();

        private InstanceHolder() {
        }
    }
}
