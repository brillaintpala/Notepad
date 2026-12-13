package com.zui.notes.main.widget.widget;

import com.zui.notes.data.repository.DbRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class NotesFirstWidget_MembersInjector implements MembersInjector<NotesFirstWidget> {
    private final Provider<DbRepository> dbRepositoryProvider;

    public NotesFirstWidget_MembersInjector(Provider<DbRepository> provider) {
        this.dbRepositoryProvider = provider;
    }

    public static MembersInjector<NotesFirstWidget> create(Provider<DbRepository> provider) {
        return new NotesFirstWidget_MembersInjector(provider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(NotesFirstWidget notesFirstWidget) {
        injectDbRepository(notesFirstWidget, this.dbRepositoryProvider.get());
    }

    public static void injectDbRepository(NotesFirstWidget notesFirstWidget, DbRepository dbRepository) {
        notesFirstWidget.dbRepository = dbRepository;
    }
}
