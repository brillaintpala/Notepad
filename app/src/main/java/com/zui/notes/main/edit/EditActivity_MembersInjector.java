package com.zui.notes.main.edit;

import com.zui.notes.sync.account.IAccount;
import com.zui.notes.sync.backup.ICloudService;
import com.zui.notes.sync.cloud.IDataSync;
import dagger.MembersInjector;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class EditActivity_MembersInjector implements MembersInjector<EditActivity> {
    private final Provider<IAccount> accountProvider;
    private final Provider<ICloudService> cloudServiceProvider;
    private final Provider<IDataSync> dataSyncProvider;

    public EditActivity_MembersInjector(Provider<ICloudService> provider, Provider<IAccount> provider2, Provider<IDataSync> provider3) {
        this.cloudServiceProvider = provider;
        this.accountProvider = provider2;
        this.dataSyncProvider = provider3;
    }

    public static MembersInjector<EditActivity> create(Provider<ICloudService> provider, Provider<IAccount> provider2, Provider<IDataSync> provider3) {
        return new EditActivity_MembersInjector(provider, provider2, provider3);
    }

    @Override // dagger.MembersInjector
    public void injectMembers(EditActivity editActivity) {
        injectCloudService(editActivity, this.cloudServiceProvider.get());
        injectAccount(editActivity, this.accountProvider.get());
        injectDataSync(editActivity, this.dataSyncProvider.get());
    }

    public static void injectCloudService(EditActivity editActivity, ICloudService iCloudService) {
        editActivity.cloudService = iCloudService;
    }

    public static void injectAccount(EditActivity editActivity, IAccount iAccount) {
        editActivity.account = iAccount;
    }

    public static void injectDataSync(EditActivity editActivity, IDataSync iDataSync) {
        editActivity.dataSync = iDataSync;
    }
}
