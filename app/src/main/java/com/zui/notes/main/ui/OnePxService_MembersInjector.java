package com.zui.notes.main.ui;

import com.zui.notes.data.repository.DbRepository;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class OnePxService_MembersInjector implements MembersInjector<OnePxService> {
    private final Provider<DbRepository> dbRepositoryProvider;

    public OnePxService_MembersInjector(Provider<DbRepository> provider) {
        this.dbRepositoryProvider = provider;
    }

    public static MembersInjector<OnePxService> create(Provider<DbRepository> provider) {
        return new OnePxService_MembersInjector(provider);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(OnePxService onePxService) {
        injectDbRepository(onePxService, this.dbRepositoryProvider.get());
    }

    public static void injectDbRepository(OnePxService onePxService, DbRepository dbRepository) {
        onePxService.dbRepository = dbRepository;
    }
}
