package com.zui.notes.main.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import dagger.multibindings.IntoSet;
import dagger.multibindings.StringKey;

/* JADX INFO: loaded from: classes2.dex */
public final class PreviewViewModel_HiltModules {
    private PreviewViewModel_HiltModules() {
    }

    @Module
    public static abstract class BindsModule {
        @Binds
        @IntoMap
        @StringKey("com.zui.notes.main.ui.viewmodel.PreviewViewModel")
        public abstract ViewModel binds(PreviewViewModel previewViewModel);

        private BindsModule() {
        }
    }

    @Module
    public static final class KeyModule {
        @Provides
        @IntoSet
        public static String provide() {
            return "com.zui.notes.main.ui.viewmodel.PreviewViewModel";
        }

        private KeyModule() {
        }
    }
}
