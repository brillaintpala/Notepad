package com.zui.notes.settings;

import androidx.lifecycle.ViewModel;
import dagger.Binds;
import dagger.Module;
import dagger.Provides;
import dagger.multibindings.IntoMap;
import dagger.multibindings.IntoSet;
import dagger.multibindings.StringKey;

/* JADX INFO: loaded from: classes3.dex */
public final class SettingsViewModel_HiltModules {
    private SettingsViewModel_HiltModules() {
    }

    @Module
    public static abstract class BindsModule {
        @Binds
        @IntoMap
        @StringKey("com.zui.notes.settings.SettingsViewModel")
        public abstract ViewModel binds(SettingsViewModel settingsViewModel);

        private BindsModule() {
        }
    }

    @Module
    public static final class KeyModule {
        @Provides
        @IntoSet
        public static String provide() {
            return "com.zui.notes.settings.SettingsViewModel";
        }

        private KeyModule() {
        }
    }
}
