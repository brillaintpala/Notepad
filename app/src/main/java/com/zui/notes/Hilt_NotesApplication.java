package com.zui.notes;

import com.zui.notes.main.ui.MainApplication;
import dagger.hilt.android.internal.managers.ApplicationComponentManager;
import dagger.hilt.android.internal.managers.ComponentSupplier;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.internal.GeneratedComponentManagerHolder;
import dagger.hilt.internal.UnsafeCasts;

/* JADX INFO: loaded from: classes2.dex */
abstract class Hilt_NotesApplication extends MainApplication implements GeneratedComponentManagerHolder {
    private final ApplicationComponentManager componentManager = new ApplicationComponentManager(new ComponentSupplier() { // from class: com.zui.notes.Hilt_NotesApplication.1
        @Override // dagger.hilt.android.internal.managers.ComponentSupplier
        public Object get() {
            return DaggerNotesApplication_HiltComponents_SingletonC.builder().applicationContextModule(new ApplicationContextModule(Hilt_NotesApplication.this)).build();
        }
    });

    Hilt_NotesApplication() {
    }

    @Override // dagger.hilt.internal.GeneratedComponentManagerHolder
    public final ApplicationComponentManager componentManager() {
        return this.componentManager;
    }

    @Override // dagger.hilt.internal.GeneratedComponentManager
    public final Object generatedComponent() {
        return componentManager().generatedComponent();
    }

    @Override // com.zui.notes.main.ui.MainApplication, android.app.Application
    public void onCreate() {
        ((NotesApplication_GeneratedInjector) generatedComponent()).injectNotesApplication((NotesApplication) UnsafeCasts.unsafeCast(this));
        super.onCreate();
    }
}
