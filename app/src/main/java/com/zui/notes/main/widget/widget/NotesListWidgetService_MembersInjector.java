package com.zui.notes.main.widget.widget;

import com.zui.notes.data.repository.DbRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class NotesListWidgetService_MembersInjector implements MembersInjector<NotesListWidgetService> {
    private final Provider<DbRepository> dbRepositoryProvider;

    public NotesListWidgetService_MembersInjector(Provider<DbRepository> provider) {
        this.dbRepositoryProvider = provider;
    }

    public static MembersInjector<NotesListWidgetService> create(Provider<DbRepository> provider) {
        return new NotesListWidgetService_MembersInjector(provider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(NotesListWidgetService notesListWidgetService) {
        injectDbRepository(notesListWidgetService, this.dbRepositoryProvider.get());
    }

    public static void injectDbRepository(NotesListWidgetService notesListWidgetService, DbRepository dbRepository) {
        notesListWidgetService.dbRepository = dbRepository;
    }
}
