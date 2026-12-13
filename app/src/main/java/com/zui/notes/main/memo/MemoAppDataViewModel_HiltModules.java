package com.zui.notes.main.memo;

import androidx.lifecycle.ViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import dagger.multibindings.IntoSet;
import dagger.multibindings.StringKey;

/* JADX INFO: loaded from: classes2.dex */
public final class MemoAppDataViewModel_HiltModules {
    private MemoAppDataViewModel_HiltModules() {
    }

    @Module
    public static abstract class BindsModule {
        @Binds
        @IntoMap
        @StringKey("com.zui.notes.main.memo.MemoAppDataViewModel")
        public abstract ViewModel binds(MemoAppDataViewModel memoAppDataViewModel);

        private BindsModule() {
        }
    }

    @Module
    public static final class KeyModule {
        @Provides
        @IntoSet
        public static String provide() {
            return "com.zui.notes.main.memo.MemoAppDataViewModel";
        }

        private KeyModule() {
        }
    }
}
