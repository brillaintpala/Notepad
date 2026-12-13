package com.zui.notes.main.memo;

import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class MemoAppDataViewModel_HiltModules_KeyModule_ProvideFactory implements Factory<String> {
    @Override // javax.inject.Provider
    public String get() {
        return provide();
    }

    public static MemoAppDataViewModel_HiltModules_KeyModule_ProvideFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static String provide() {
        return (String) Preconditions.checkNotNullFromProvides(MemoAppDataViewModel_HiltModules.KeyModule.provide());
    }

    private static final class InstanceHolder {
        private static final MemoAppDataViewModel_HiltModules_KeyModule_ProvideFactory INSTANCE = new MemoAppDataViewModel_HiltModules_KeyModule_ProvideFactory();

        private InstanceHolder() {
        }
    }
}
