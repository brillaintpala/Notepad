package com.zui.notes;

import com.zui.notes.main.ui.MainApplication_MembersInjector;
import com.zui.notes.sync.account.IAccount;
import com.zui.notes.sync.backup.ICloudService;
import com.zui.notes.sync.cloud.IDataSync;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class NotesApplication_MembersInjector implements MembersInjector<NotesApplication> {
    private final Provider<IAccount> accountProvider;
    private final Provider<ICloudService> cloudServiceProvider;
    private final Provider<IDataSync> dataSyncProvider;
    private final Provider<IAccount> iAccountProvider;
    private final Provider<ICloudService> iCloudServiceProvider;
    private final Provider<IDataSync> iDataSyncProvider;

    public NotesApplication_MembersInjector(Provider<IAccount> provider, Provider<IDataSync> provider2, Provider<ICloudService> provider3, Provider<IAccount> provider4, Provider<IDataSync> provider5, Provider<ICloudService> provider6) {
        this.accountProvider = provider;
        this.dataSyncProvider = provider2;
        this.cloudServiceProvider = provider3;
        this.iAccountProvider = provider4;
        this.iDataSyncProvider = provider5;
        this.iCloudServiceProvider = provider6;
    }

    public static MembersInjector<NotesApplication> create(Provider<IAccount> provider, Provider<IDataSync> provider2, Provider<ICloudService> provider3, Provider<IAccount> provider4, Provider<IDataSync> provider5, Provider<ICloudService> provider6) {
        return new NotesApplication_MembersInjector(provider, provider2, provider3, provider4, provider5, provider6);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(NotesApplication notesApplication) {
        MainApplication_MembersInjector.injectAccount(notesApplication, this.accountProvider.get());
        MainApplication_MembersInjector.injectDataSync(notesApplication, this.dataSyncProvider.get());
        MainApplication_MembersInjector.injectCloudService(notesApplication, this.cloudServiceProvider.get());
        injectIAccount(notesApplication, this.iAccountProvider.get());
        injectIDataSync(notesApplication, this.iDataSyncProvider.get());
        injectICloudService(notesApplication, this.iCloudServiceProvider.get());
    }

    public static void injectIAccount(NotesApplication notesApplication, IAccount iAccount) {
        notesApplication.iAccount = iAccount;
    }

    public static void injectIDataSync(NotesApplication notesApplication, IDataSync iDataSync) {
        notesApplication.iDataSync = iDataSync;
    }

    public static void injectICloudService(NotesApplication notesApplication, ICloudService iCloudService) {
        notesApplication.iCloudService = iCloudService;
    }
}
