package com.zui.notes.main.edit;

import androidx.lifecycle.ViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import dagger.multibindings.IntoSet;
import dagger.multibindings.StringKey;

/* JADX INFO: loaded from: classes2.dex */
public final class EditViewModel_HiltModules {
    private EditViewModel_HiltModules() {
    }

    @Module
    public static abstract class BindsModule {
        @Binds
        @IntoMap
        @StringKey("com.zui.notes.main.edit.EditViewModel")
        public abstract ViewModel binds(EditViewModel editViewModel);

        private BindsModule() {
        }
    }

    @Module
    public static final class KeyModule {
        @Provides
        @IntoSet
        public static String provide() {
            return "com.zui.notes.main.edit.EditViewModel";
        }

        private KeyModule() {
        }
    }
}
