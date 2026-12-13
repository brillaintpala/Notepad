package com.zui.notes.data.service;

import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.data.repository.OldDbRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class NotesService_MembersInjector implements MembersInjector<NotesService> {
    private final Provider<DbRepository> dbRepositoryProvider;
    private final Provider<OldDbRepository> oldDbRepositoryProvider;

    public NotesService_MembersInjector(Provider<OldDbRepository> oldDbRepositoryProvider, Provider<DbRepository> dbRepositoryProvider) {
        this.oldDbRepositoryProvider = oldDbRepositoryProvider;
        this.dbRepositoryProvider = dbRepositoryProvider;
    }

    public static MembersInjector<NotesService> create(Provider<OldDbRepository> oldDbRepositoryProvider, Provider<DbRepository> dbRepositoryProvider) {
        return new NotesService_MembersInjector(oldDbRepositoryProvider, dbRepositoryProvider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(NotesService instance) {
        injectOldDbRepository(instance, this.oldDbRepositoryProvider.get());
        injectDbRepository(instance, this.dbRepositoryProvider.get());
    }

    public static void injectOldDbRepository(NotesService instance, OldDbRepository oldDbRepository) {
        instance.oldDbRepository = oldDbRepository;
    }

    public static void injectDbRepository(NotesService instance, DbRepository dbRepository) {
        instance.dbRepository = dbRepository;
    }
}
