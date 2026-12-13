package com.zui.notes;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.zui.notes.data.di.DataModule;
import com.zui.notes.data.di.DataModule_ProvideAppDatabaseFactory;
import com.zui.notes.data.di.DataModule_ProvideDbRepositoryFactory;
import com.zui.notes.data.di.DataModule_ProvideHttpLoggingInterceptorFactory;
import com.zui.notes.data.di.DataModule_ProvideNoteDaoFactory;
import com.zui.notes.data.di.DataModule_ProvideOkHttpClientFactory;
import com.zui.notes.data.di.DataModule_ProvideOldDbRepositoryFactory;
import com.zui.notes.data.di.DataModule_ProvideOldNoteDaoFactory;
import com.zui.notes.data.di.DataModule_ProvideRemoteRepositoryFactory;
import com.zui.notes.data.di.DataModule_ProvideRemoteServiceFactory;
import com.zui.notes.data.di.DataModule_ProvideRetrofitFactory;
import com.zui.notes.data.di.MemoDatabaseModule;
import com.zui.notes.data.di.MemoDatabaseModule_ProvideMemoDbRepositoryFactory;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.data.repository.MemoDbRepository;
import com.zui.notes.data.repository.OldDbRepository;
import com.zui.notes.data.repository.RemoteRepository;
import com.zui.notes.data.service.NotesService;
import com.zui.notes.data.service.NotesService_MembersInjector;
import com.zui.notes.data.source.db.MemoNoteDatabase;
import com.zui.notes.data.source.db.NoteDatabase;
import com.zui.notes.data.source.db.dao.MemoNoteDao;
import com.zui.notes.data.source.db.dao.NoteDao;
import com.zui.notes.data.source.db.dao.OldNoteDao;
import com.zui.notes.data.source.remote.RemoteService;
import com.zui.notes.main.edit.EditActivity;
import com.zui.notes.main.edit.EditActivity_MembersInjector;
import com.zui.notes.main.edit.EditViewModel;
import com.zui.notes.main.edit.EditViewModel_HiltModules_KeyModule_ProvideFactory;
import com.zui.notes.main.home.MainActivity;
import com.zui.notes.main.home.MainActivity_MembersInjector;
import com.zui.notes.main.home.MainViewModel;
import com.zui.notes.main.home.MainViewModel_HiltModules_KeyModule_ProvideFactory;
import com.zui.notes.main.home.PreviewFragment;
import com.zui.notes.main.memo.MemoAppDataActivity;
import com.zui.notes.main.memo.MemoAppDataViewModel;
import com.zui.notes.main.memo.MemoAppDataViewModel_HiltModules_KeyModule_ProvideFactory;
import com.zui.notes.main.receiver.NetWorkStateReceiver;
import com.zui.notes.main.receiver.NetWorkStateReceiver_MembersInjector;
import com.zui.notes.main.receiver.SyncDataReceiver;
import com.zui.notes.main.receiver.SyncDataReceiver_MembersInjector;
import com.zui.notes.main.ui.MainApplication_MembersInjector;
import com.zui.notes.main.ui.OnePxActivity;
import com.zui.notes.main.ui.OnePxService;
import com.zui.notes.main.ui.OnePxService_MembersInjector;
import com.zui.notes.main.ui.ShareActivity;
import com.zui.notes.main.ui.viewmodel.OnePxViewModel;
import com.zui.notes.main.ui.viewmodel.OnePxViewModel_HiltModules_KeyModule_ProvideFactory;
import com.zui.notes.main.ui.viewmodel.PreviewViewModel;
import com.zui.notes.main.ui.viewmodel.PreviewViewModel_HiltModules_KeyModule_ProvideFactory;
import com.zui.notes.main.ui.viewmodel.SearchViewModel;
import com.zui.notes.main.ui.viewmodel.SearchViewModel_HiltModules_KeyModule_ProvideFactory;
import com.zui.notes.main.ui.viewmodel.ShareViewModel;
import com.zui.notes.main.ui.viewmodel.ShareViewModel_HiltModules_KeyModule_ProvideFactory;
import com.zui.notes.main.widget.widget.NotesFirstWidget;
import com.zui.notes.main.widget.widget.NotesFirstWidget_MembersInjector;
import com.zui.notes.main.widget.widget.NotesListWidgetService;
import com.zui.notes.main.widget.widget.NotesListWidgetService_MembersInjector;
import com.zui.notes.settings.SettingsActivity;
import com.zui.notes.settings.SettingsActivity_MembersInjector;
import com.zui.notes.settings.SettingsFragment;
import com.zui.notes.settings.SettingsFragment_MembersInjector;
import com.zui.notes.settings.SettingsViewModel;
import com.zui.notes.settings.SettingsViewModel_Factory;
import com.zui.notes.settings.SettingsViewModel_HiltModules_KeyModule_ProvideFactory;
import com.zui.notes.settings.SettingsViewModel_MembersInjector;
import com.zui.notes.sync.account.IAccount;
import com.zui.notes.sync.backup.ICloudService;
import com.zui.notes.sync.cloud.IDataSync;
import com.zui.notes.sync.di.SyncModule;
import com.zui.notes.sync.di.SyncModule_ProvideAccountFactory;
import com.zui.notes.sync.di.SyncModule_ProvideCloudServiceFactory;
import com.zui.notes.sync.di.SyncModule_ProvideDataSyncFactory;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.flags.HiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_Lifecycle_Factory;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideApplicationFactory;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.SetBuilder;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.inject.Provider;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes2.dex */
public final class DaggerNotesApplication_HiltComponents_SingletonC extends NotesApplication_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;
    private final MemoDatabaseModule memoDatabaseModule;
    private Provider<IAccount> provideAccountProvider;
    private Provider<NoteDatabase> provideAppDatabaseProvider;
    private Provider<MemoNoteDatabase> provideAppDatabaseProvider2;
    private Provider<ICloudService> provideCloudServiceProvider;
    private Provider<IDataSync> provideDataSyncProvider;
    private Provider<DbRepository> provideDbRepositoryProvider;
    private Provider<HttpLoggingInterceptor> provideHttpLoggingInterceptorProvider;
    private Provider<MemoDbRepository> provideMemoDbRepositoryProvider;
    private Provider<OkHttpClient> provideOkHttpClientProvider;
    private Provider<OldDbRepository> provideOldDbRepositoryProvider;
    private Provider<RemoteRepository> provideRemoteRepositoryProvider;
    private Provider<RemoteService> provideRemoteServiceProvider;
    private Provider<Retrofit> provideRetrofitProvider;
    private final DaggerNotesApplication_HiltComponents_SingletonC singletonC;

    private DaggerNotesApplication_HiltComponents_SingletonC(ApplicationContextModule applicationContextModuleParam, MemoDatabaseModule memoDatabaseModuleParam) {
        this.singletonC = this;
        this.applicationContextModule = applicationContextModuleParam;
        this.memoDatabaseModule = memoDatabaseModuleParam;
        initialize(applicationContextModuleParam, memoDatabaseModuleParam);
    }

    public static Builder builder() {
        return new Builder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public NoteDao noteDao() {
        return DataModule_ProvideNoteDaoFactory.provideNoteDao(this.provideAppDatabaseProvider.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public MemoNoteDao memoNoteDao() {
        return this.memoDatabaseModule.provideNoteDao(this.provideAppDatabaseProvider2.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public OldNoteDao oldNoteDao() {
        return DataModule_ProvideOldNoteDaoFactory.provideOldNoteDao(this.provideAppDatabaseProvider.get());
    }

    private void initialize(final ApplicationContextModule applicationContextModuleParam, final MemoDatabaseModule memoDatabaseModuleParam) {
        this.provideAppDatabaseProvider = DoubleCheck.provider(new SwitchingProvider(this.singletonC, 2));
        this.provideDbRepositoryProvider = DoubleCheck.provider(new SwitchingProvider(this.singletonC, 1));
        this.provideAccountProvider = DoubleCheck.provider(new SwitchingProvider(this.singletonC, 0));
        this.provideDataSyncProvider = DoubleCheck.provider(new SwitchingProvider(this.singletonC, 3));
        this.provideCloudServiceProvider = DoubleCheck.provider(new SwitchingProvider(this.singletonC, 4));
        this.provideHttpLoggingInterceptorProvider = DoubleCheck.provider(new SwitchingProvider(this.singletonC, 9));
        this.provideOkHttpClientProvider = DoubleCheck.provider(new SwitchingProvider(this.singletonC, 8));
        this.provideRetrofitProvider = DoubleCheck.provider(new SwitchingProvider(this.singletonC, 7));
        this.provideRemoteServiceProvider = DoubleCheck.provider(new SwitchingProvider(this.singletonC, 6));
        this.provideRemoteRepositoryProvider = DoubleCheck.provider(new SwitchingProvider(this.singletonC, 5));
        this.provideAppDatabaseProvider2 = DoubleCheck.provider(new SwitchingProvider(this.singletonC, 11));
        this.provideMemoDbRepositoryProvider = DoubleCheck.provider(new SwitchingProvider(this.singletonC, 10));
        this.provideOldDbRepositoryProvider = DoubleCheck.provider(new SwitchingProvider(this.singletonC, 12));
    }

    @Override // com.zui.notes.NotesApplication_GeneratedInjector
    public void injectNotesApplication(NotesApplication arg0) {
        injectNotesApplication2(arg0);
    }

    @Override // com.zui.notes.main.receiver.NetWorkStateReceiver_GeneratedInjector
    public void injectNetWorkStateReceiver(NetWorkStateReceiver arg0) {
        injectNetWorkStateReceiver2(arg0);
    }

    @Override // com.zui.notes.sync.receiver.NetWorkStateReceiver_GeneratedInjector
    public void injectNetWorkStateReceiver(com.zui.notes.sync.receiver.NetWorkStateReceiver arg0) {
        injectNetWorkStateReceiver3(arg0);
    }

    @Override // com.zui.notes.main.receiver.SyncDataReceiver_GeneratedInjector
    public void injectSyncDataReceiver(SyncDataReceiver arg0) {
        injectSyncDataReceiver2(arg0);
    }

    @Override // com.zui.notes.sync.receiver.SyncDataReceiver_GeneratedInjector
    public void injectSyncDataReceiver(com.zui.notes.sync.receiver.SyncDataReceiver arg0) {
        injectSyncDataReceiver3(arg0);
    }

    @Override // com.zui.notes.main.ui.edit.voice.AddVoicePopupWindow.VoiceEntryPoint
    public DbRepository dbRepository() {
        return this.provideDbRepositoryProvider.get();
    }

    @Override // com.zui.notes.main.ui.edit.voice.AddVoicePopupWindow.VoiceEntryPoint
    public IDataSync dataSync() {
        return this.provideDataSyncProvider.get();
    }

    @Override // com.zui.notes.main.widget.widget.NotesFirstWidget_GeneratedInjector
    public void injectNotesFirstWidget(NotesFirstWidget arg0) {
        injectNotesFirstWidget2(arg0);
    }

    @Override // dagger.hilt.android.flags.FragmentGetContextFix.FragmentGetContextFixEntryPoint
    public Set<Boolean> getDisableFragmentGetContextFix() {
        return Collections.emptySet();
    }

    @Override // dagger.hilt.android.internal.managers.ActivityRetainedComponentManager.ActivityRetainedComponentBuilderEntryPoint
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
        return new ActivityRetainedCBuilder();
    }

    @Override // dagger.hilt.android.internal.managers.ServiceComponentManager.ServiceComponentBuilderEntryPoint
    public ServiceComponentBuilder serviceComponentBuilder() {
        return new ServiceCBuilder();
    }

    private NotesApplication injectNotesApplication2(NotesApplication instance) {
        MainApplication_MembersInjector.injectAccount(instance, this.provideAccountProvider.get());
        MainApplication_MembersInjector.injectDataSync(instance, this.provideDataSyncProvider.get());
        MainApplication_MembersInjector.injectCloudService(instance, this.provideCloudServiceProvider.get());
        NotesApplication_MembersInjector.injectIAccount(instance, this.provideAccountProvider.get());
        NotesApplication_MembersInjector.injectIDataSync(instance, this.provideDataSyncProvider.get());
        NotesApplication_MembersInjector.injectICloudService(instance, this.provideCloudServiceProvider.get());
        return instance;
    }

    private NetWorkStateReceiver injectNetWorkStateReceiver2(NetWorkStateReceiver instance) {
        NetWorkStateReceiver_MembersInjector.injectDataSync(instance, this.provideDataSyncProvider.get());
        return instance;
    }

    private com.zui.notes.sync.receiver.NetWorkStateReceiver injectNetWorkStateReceiver3(com.zui.notes.sync.receiver.NetWorkStateReceiver instance) {
        com.zui.notes.sync.receiver.NetWorkStateReceiver_MembersInjector.injectIDataSync(instance, this.provideDataSyncProvider.get());
        return instance;
    }

    private SyncDataReceiver injectSyncDataReceiver2(SyncDataReceiver instance) {
        SyncDataReceiver_MembersInjector.injectDataSync(instance, this.provideDataSyncProvider.get());
        return instance;
    }

    private com.zui.notes.sync.receiver.SyncDataReceiver injectSyncDataReceiver3(com.zui.notes.sync.receiver.SyncDataReceiver instance) {
        com.zui.notes.sync.receiver.SyncDataReceiver_MembersInjector.injectIDataSync(instance, this.provideDataSyncProvider.get());
        return instance;
    }

    private NotesFirstWidget injectNotesFirstWidget2(NotesFirstWidget instance) {
        NotesFirstWidget_MembersInjector.injectDbRepository(instance, this.provideDbRepositoryProvider.get());
        return instance;
    }

    public static final class Builder {
        private ApplicationContextModule applicationContextModule;
        private MemoDatabaseModule memoDatabaseModule;

        private Builder() {
        }

        public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
            this.applicationContextModule = (ApplicationContextModule) Preconditions.checkNotNull(applicationContextModule);
            return this;
        }

        @Deprecated
        public Builder dataModule(DataModule dataModule) {
            Preconditions.checkNotNull(dataModule);
            return this;
        }

        @Deprecated
        public Builder hiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule(HiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule hiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule) {
            Preconditions.checkNotNull(hiltWrapper_FragmentGetContextFix_FragmentGetContextFixModule);
            return this;
        }

        public Builder memoDatabaseModule(MemoDatabaseModule memoDatabaseModule) {
            this.memoDatabaseModule = (MemoDatabaseModule) Preconditions.checkNotNull(memoDatabaseModule);
            return this;
        }

        @Deprecated
        public Builder syncModule(SyncModule syncModule) {
            Preconditions.checkNotNull(syncModule);
            return this;
        }

        public NotesApplication_HiltComponents.SingletonC build() {
            Preconditions.checkBuilderRequirement(this.applicationContextModule, ApplicationContextModule.class);
            if (this.memoDatabaseModule == null) {
                this.memoDatabaseModule = new MemoDatabaseModule();
            }
            return new DaggerNotesApplication_HiltComponents_SingletonC(this.applicationContextModule, this.memoDatabaseModule);
        }
    }

    private static final class ActivityRetainedCBuilder implements NotesApplication_HiltComponents.ActivityRetainedC.Builder {
        private final DaggerNotesApplication_HiltComponents_SingletonC singletonC;

        private ActivityRetainedCBuilder(DaggerNotesApplication_HiltComponents_SingletonC singletonC) {
            this.singletonC = singletonC;
        }

        @Override // dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder
        public NotesApplication_HiltComponents.ActivityRetainedC build() {
            return new ActivityRetainedCImpl();
        }
    }

    private static final class ActivityCBuilder implements NotesApplication_HiltComponents.ActivityC.Builder {
        private Activity activity;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final DaggerNotesApplication_HiltComponents_SingletonC singletonC;

        private ActivityCBuilder(DaggerNotesApplication_HiltComponents_SingletonC singletonC, ActivityRetainedCImpl activityRetainedCImpl) {
            this.singletonC = singletonC;
            this.activityRetainedCImpl = activityRetainedCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ActivityComponentBuilder
        public ActivityCBuilder activity(Activity activity) {
            this.activity = (Activity) Preconditions.checkNotNull(activity);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ActivityComponentBuilder
        public NotesApplication_HiltComponents.ActivityC build() {
            Preconditions.checkBuilderRequirement(this.activity, Activity.class);
            return new ActivityCImpl(this.activityRetainedCImpl, this.activity);
        }
    }

    private static final class FragmentCBuilder implements NotesApplication_HiltComponents.FragmentC.Builder {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private Fragment fragment;
        private final DaggerNotesApplication_HiltComponents_SingletonC singletonC;

        private FragmentCBuilder(DaggerNotesApplication_HiltComponents_SingletonC singletonC, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
            this.singletonC = singletonC;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.FragmentComponentBuilder
        public FragmentCBuilder fragment(Fragment fragment) {
            this.fragment = (Fragment) Preconditions.checkNotNull(fragment);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.FragmentComponentBuilder
        public NotesApplication_HiltComponents.FragmentC build() {
            Preconditions.checkBuilderRequirement(this.fragment, Fragment.class);
            return new FragmentCImpl(this.activityRetainedCImpl, this.activityCImpl, this.fragment);
        }
    }

    private static final class ViewWithFragmentCBuilder implements NotesApplication_HiltComponents.ViewWithFragmentC.Builder {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final FragmentCImpl fragmentCImpl;
        private final DaggerNotesApplication_HiltComponents_SingletonC singletonC;
        private View view;

        private ViewWithFragmentCBuilder(DaggerNotesApplication_HiltComponents_SingletonC singletonC, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, FragmentCImpl fragmentCImpl) {
            this.singletonC = singletonC;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
            this.fragmentCImpl = fragmentCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder
        public ViewWithFragmentCBuilder view(View view) {
            this.view = (View) Preconditions.checkNotNull(view);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder
        public NotesApplication_HiltComponents.ViewWithFragmentC build() {
            Preconditions.checkBuilderRequirement(this.view, View.class);
            return new ViewWithFragmentCImpl(this.activityRetainedCImpl, this.activityCImpl, this.fragmentCImpl, this.view);
        }
    }

    private static final class ViewCBuilder implements NotesApplication_HiltComponents.ViewC.Builder {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final DaggerNotesApplication_HiltComponents_SingletonC singletonC;
        private View view;

        private ViewCBuilder(DaggerNotesApplication_HiltComponents_SingletonC singletonC, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
            this.singletonC = singletonC;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ViewComponentBuilder
        public ViewCBuilder view(View view) {
            this.view = (View) Preconditions.checkNotNull(view);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ViewComponentBuilder
        public NotesApplication_HiltComponents.ViewC build() {
            Preconditions.checkBuilderRequirement(this.view, View.class);
            return new ViewCImpl(this.activityRetainedCImpl, this.activityCImpl, this.view);
        }
    }

    private static final class ViewModelCBuilder implements NotesApplication_HiltComponents.ViewModelC.Builder {
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private SavedStateHandle savedStateHandle;
        private final DaggerNotesApplication_HiltComponents_SingletonC singletonC;

        private ViewModelCBuilder(DaggerNotesApplication_HiltComponents_SingletonC singletonC, ActivityRetainedCImpl activityRetainedCImpl) {
            this.singletonC = singletonC;
            this.activityRetainedCImpl = activityRetainedCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ViewModelComponentBuilder
        public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
            this.savedStateHandle = (SavedStateHandle) Preconditions.checkNotNull(handle);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ViewModelComponentBuilder
        public NotesApplication_HiltComponents.ViewModelC build() {
            Preconditions.checkBuilderRequirement(this.savedStateHandle, SavedStateHandle.class);
            return new ViewModelCImpl(this.activityRetainedCImpl, this.savedStateHandle);
        }
    }

    private static final class ServiceCBuilder implements NotesApplication_HiltComponents.ServiceC.Builder {
        private Service service;
        private final DaggerNotesApplication_HiltComponents_SingletonC singletonC;

        private ServiceCBuilder(DaggerNotesApplication_HiltComponents_SingletonC singletonC) {
            this.singletonC = singletonC;
        }

        @Override // dagger.hilt.android.internal.builders.ServiceComponentBuilder
        public ServiceCBuilder service(Service service) {
            this.service = (Service) Preconditions.checkNotNull(service);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ServiceComponentBuilder
        public NotesApplication_HiltComponents.ServiceC build() {
            Preconditions.checkBuilderRequirement(this.service, Service.class);
            return new ServiceCImpl(this.service);
        }
    }

    private static final class ViewWithFragmentCImpl extends NotesApplication_HiltComponents.ViewWithFragmentC {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final FragmentCImpl fragmentCImpl;
        private final DaggerNotesApplication_HiltComponents_SingletonC singletonC;
        private final ViewWithFragmentCImpl viewWithFragmentCImpl;

        private ViewWithFragmentCImpl(DaggerNotesApplication_HiltComponents_SingletonC singletonC, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, FragmentCImpl fragmentCImpl, View viewParam) {
            this.viewWithFragmentCImpl = this;
            this.singletonC = singletonC;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
            this.fragmentCImpl = fragmentCImpl;
        }
    }

    private static final class FragmentCImpl extends NotesApplication_HiltComponents.FragmentC {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final FragmentCImpl fragmentCImpl;
        private final DaggerNotesApplication_HiltComponents_SingletonC singletonC;

        @Override // com.zui.notes.main.home.PreviewFragment_GeneratedInjector
        public void injectPreviewFragment(PreviewFragment arg0) {
        }

        private FragmentCImpl(DaggerNotesApplication_HiltComponents_SingletonC singletonC, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, Fragment fragmentParam) {
            this.fragmentCImpl = this;
            this.singletonC = singletonC;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
        }

        @Override // com.zui.notes.settings.SettingsFragment_GeneratedInjector
        public void injectSettingsFragment(SettingsFragment arg0) {
            injectSettingsFragment2(arg0);
        }

        @Override // dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories.FragmentEntryPoint
        public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
            return this.activityCImpl.getHiltInternalFactoryFactory();
        }

        @Override // dagger.hilt.android.internal.managers.ViewComponentManager.ViewWithFragmentComponentBuilderEntryPoint
        public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
            return new ViewWithFragmentCBuilder(this.activityRetainedCImpl, this.activityCImpl, this.fragmentCImpl);
        }

        private SettingsFragment injectSettingsFragment2(SettingsFragment instance) {
            SettingsFragment_MembersInjector.injectIAccount(instance, (IAccount) this.singletonC.provideAccountProvider.get());
            SettingsFragment_MembersInjector.injectIDataSync(instance, (IDataSync) this.singletonC.provideDataSyncProvider.get());
            SettingsFragment_MembersInjector.injectICloudService(instance, (ICloudService) this.singletonC.provideCloudServiceProvider.get());
            return instance;
        }
    }

    private static final class ViewCImpl extends NotesApplication_HiltComponents.ViewC {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final DaggerNotesApplication_HiltComponents_SingletonC singletonC;
        private final ViewCImpl viewCImpl;

        private ViewCImpl(DaggerNotesApplication_HiltComponents_SingletonC singletonC, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, View viewParam) {
            this.viewCImpl = this;
            this.singletonC = singletonC;
            this.activityRetainedCImpl = activityRetainedCImpl;
            this.activityCImpl = activityCImpl;
        }
    }

    private static final class ActivityCImpl extends NotesApplication_HiltComponents.ActivityC {
        private final ActivityCImpl activityCImpl;
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private final DaggerNotesApplication_HiltComponents_SingletonC singletonC;

        @Override // com.zui.notes.main.memo.MemoAppDataActivity_GeneratedInjector
        public void injectMemoAppDataActivity(MemoAppDataActivity arg0) {
        }

        @Override // com.zui.notes.main.ui.OnePxActivity_GeneratedInjector
        public void injectOnePxActivity(OnePxActivity arg0) {
        }

        @Override // com.zui.notes.main.ui.ShareActivity_GeneratedInjector
        public void injectShareActivity(ShareActivity arg0) {
        }

        private ActivityCImpl(DaggerNotesApplication_HiltComponents_SingletonC singletonC, ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
            this.activityCImpl = this;
            this.singletonC = singletonC;
            this.activityRetainedCImpl = activityRetainedCImpl;
        }

        @Override // com.zui.notes.main.edit.EditActivity_GeneratedInjector
        public void injectEditActivity(EditActivity arg0) {
            injectEditActivity2(arg0);
        }

        @Override // com.zui.notes.main.home.MainActivity_GeneratedInjector
        public void injectMainActivity(MainActivity arg0) {
            injectMainActivity2(arg0);
        }

        @Override // com.zui.notes.settings.SettingsActivity_GeneratedInjector
        public void injectSettingsActivity(SettingsActivity arg0) {
            injectSettingsActivity2(arg0);
        }

        @Override // dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories.ActivityEntryPoint
        public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
            return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(ApplicationContextModule_ProvideApplicationFactory.provideApplication(this.singletonC.applicationContextModule), getViewModelKeys(), new ViewModelCBuilder(this.activityRetainedCImpl));
        }

        @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ActivityCreatorEntryPoint
        public Set<String> getViewModelKeys() {
            return SetBuilder.newSetBuilder(8).add(EditViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(MainViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(MemoAppDataViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(OnePxViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(PreviewViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(SearchViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(SettingsViewModel_HiltModules_KeyModule_ProvideFactory.provide()).add(ShareViewModel_HiltModules_KeyModule_ProvideFactory.provide()).build();
        }

        @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ActivityCreatorEntryPoint
        public ViewModelComponentBuilder getViewModelComponentBuilder() {
            return new ViewModelCBuilder(this.activityRetainedCImpl);
        }

        @Override // dagger.hilt.android.internal.managers.FragmentComponentManager.FragmentComponentBuilderEntryPoint
        public FragmentComponentBuilder fragmentComponentBuilder() {
            return new FragmentCBuilder(this.activityRetainedCImpl, this.activityCImpl);
        }

        @Override // dagger.hilt.android.internal.managers.ViewComponentManager.ViewComponentBuilderEntryPoint
        public ViewComponentBuilder viewComponentBuilder() {
            return new ViewCBuilder(this.activityRetainedCImpl, this.activityCImpl);
        }

        private EditActivity injectEditActivity2(EditActivity instance) {
            EditActivity_MembersInjector.injectCloudService(instance, (ICloudService) this.singletonC.provideCloudServiceProvider.get());
            EditActivity_MembersInjector.injectAccount(instance, (IAccount) this.singletonC.provideAccountProvider.get());
            EditActivity_MembersInjector.injectDataSync(instance, (IDataSync) this.singletonC.provideDataSyncProvider.get());
            return instance;
        }

        private MainActivity injectMainActivity2(MainActivity instance) {
            MainActivity_MembersInjector.injectDataSync(instance, (IDataSync) this.singletonC.provideDataSyncProvider.get());
            MainActivity_MembersInjector.injectCloudService(instance, (ICloudService) this.singletonC.provideCloudServiceProvider.get());
            MainActivity_MembersInjector.injectAccount(instance, (IAccount) this.singletonC.provideAccountProvider.get());
            return instance;
        }

        private SettingsActivity injectSettingsActivity2(SettingsActivity instance) {
            SettingsActivity_MembersInjector.injectCloudService(instance, (ICloudService) this.singletonC.provideCloudServiceProvider.get());
            SettingsActivity_MembersInjector.injectAccount(instance, (IAccount) this.singletonC.provideAccountProvider.get());
            return instance;
        }
    }

    private static final class ViewModelCImpl extends NotesApplication_HiltComponents.ViewModelC {
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private Provider<EditViewModel> editViewModelProvider;
        private Provider<MainViewModel> mainViewModelProvider;
        private Provider<MemoAppDataViewModel> memoAppDataViewModelProvider;
        private Provider<OnePxViewModel> onePxViewModelProvider;
        private Provider<PreviewViewModel> previewViewModelProvider;
        private Provider<SearchViewModel> searchViewModelProvider;
        private Provider<SettingsViewModel> settingsViewModelProvider;
        private Provider<ShareViewModel> shareViewModelProvider;
        private final DaggerNotesApplication_HiltComponents_SingletonC singletonC;
        private final ViewModelCImpl viewModelCImpl;

        private ViewModelCImpl(DaggerNotesApplication_HiltComponents_SingletonC singletonC, ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam) {
            this.viewModelCImpl = this;
            this.singletonC = singletonC;
            this.activityRetainedCImpl = activityRetainedCImpl;
            initialize(savedStateHandleParam);
        }

        private void initialize(final SavedStateHandle savedStateHandleParam) {
            this.editViewModelProvider = new SwitchingProvider(this.singletonC, this.activityRetainedCImpl, this.viewModelCImpl, 0);
            this.mainViewModelProvider = new SwitchingProvider(this.singletonC, this.activityRetainedCImpl, this.viewModelCImpl, 1);
            this.memoAppDataViewModelProvider = new SwitchingProvider(this.singletonC, this.activityRetainedCImpl, this.viewModelCImpl, 2);
            this.onePxViewModelProvider = new SwitchingProvider(this.singletonC, this.activityRetainedCImpl, this.viewModelCImpl, 3);
            this.previewViewModelProvider = new SwitchingProvider(this.singletonC, this.activityRetainedCImpl, this.viewModelCImpl, 4);
            this.searchViewModelProvider = new SwitchingProvider(this.singletonC, this.activityRetainedCImpl, this.viewModelCImpl, 5);
            this.settingsViewModelProvider = new SwitchingProvider(this.singletonC, this.activityRetainedCImpl, this.viewModelCImpl, 6);
            this.shareViewModelProvider = new SwitchingProvider(this.singletonC, this.activityRetainedCImpl, this.viewModelCImpl, 7);
        }

        @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ViewModelFactoriesEntryPoint
        public Map<String, Provider<ViewModel>> getHiltViewModelMap() {
            return MapBuilder.newMapBuilder(8).put("com.zui.notes.main.edit.EditViewModel", this.editViewModelProvider).put("com.zui.notes.main.home.MainViewModel", this.mainViewModelProvider).put("com.zui.notes.main.memo.MemoAppDataViewModel", this.memoAppDataViewModelProvider).put("com.zui.notes.main.ui.viewmodel.OnePxViewModel", this.onePxViewModelProvider).put("com.zui.notes.main.ui.viewmodel.PreviewViewModel", this.previewViewModelProvider).put("com.zui.notes.main.ui.viewmodel.SearchViewModel", this.searchViewModelProvider).put("com.zui.notes.settings.SettingsViewModel", this.settingsViewModelProvider).put("com.zui.notes.main.ui.viewmodel.ShareViewModel", this.shareViewModelProvider).build();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public SettingsViewModel injectSettingsViewModel(SettingsViewModel instance) {
            SettingsViewModel_MembersInjector.injectDataSync(instance, (IDataSync) this.singletonC.provideDataSyncProvider.get());
            return instance;
        }

        private static final class SwitchingProvider<T> implements Provider<T> {
            private final ActivityRetainedCImpl activityRetainedCImpl;
            private final int id;
            private final DaggerNotesApplication_HiltComponents_SingletonC singletonC;
            private final ViewModelCImpl viewModelCImpl;

            SwitchingProvider(DaggerNotesApplication_HiltComponents_SingletonC singletonC, ActivityRetainedCImpl activityRetainedCImpl, ViewModelCImpl viewModelCImpl, int id) {
                this.singletonC = singletonC;
                this.activityRetainedCImpl = activityRetainedCImpl;
                this.viewModelCImpl = viewModelCImpl;
                this.id = id;
            }

            @Override // javax.inject.Provider
            public T get() {
                switch (this.id) {
                    case 0:
                        return (T) new EditViewModel((DbRepository) this.singletonC.provideDbRepositoryProvider.get());
                    case 1:
                        return (T) new MainViewModel((DbRepository) this.singletonC.provideDbRepositoryProvider.get(), (RemoteRepository) this.singletonC.provideRemoteRepositoryProvider.get(), (IDataSync) this.singletonC.provideDataSyncProvider.get());
                    case 2:
                        return (T) new MemoAppDataViewModel((MemoDbRepository) this.singletonC.provideMemoDbRepositoryProvider.get(), (DbRepository) this.singletonC.provideDbRepositoryProvider.get());
                    case 3:
                        return (T) new OnePxViewModel((DbRepository) this.singletonC.provideDbRepositoryProvider.get());
                    case 4:
                        return (T) new PreviewViewModel((DbRepository) this.singletonC.provideDbRepositoryProvider.get(), (IDataSync) this.singletonC.provideDataSyncProvider.get());
                    case 5:
                        return (T) new SearchViewModel((DbRepository) this.singletonC.provideDbRepositoryProvider.get());
                    case 6:
                        return (T) this.viewModelCImpl.injectSettingsViewModel(SettingsViewModel_Factory.newInstance());
                    case 7:
                        return (T) new ShareViewModel((DbRepository) this.singletonC.provideDbRepositoryProvider.get());
                    default:
                        throw new AssertionError(this.id);
                }
            }
        }
    }

    private static final class ActivityRetainedCImpl extends NotesApplication_HiltComponents.ActivityRetainedC {
        private final ActivityRetainedCImpl activityRetainedCImpl;
        private Provider lifecycleProvider;
        private final DaggerNotesApplication_HiltComponents_SingletonC singletonC;

        private ActivityRetainedCImpl(DaggerNotesApplication_HiltComponents_SingletonC singletonC) {
            this.activityRetainedCImpl = this;
            this.singletonC = singletonC;
            initialize();
        }

        private void initialize() {
            this.lifecycleProvider = DoubleCheck.provider(new SwitchingProvider(this.singletonC, this.activityRetainedCImpl, 0));
        }

        @Override // dagger.hilt.android.internal.managers.ActivityComponentManager.ActivityComponentBuilderEntryPoint
        public ActivityComponentBuilder activityComponentBuilder() {
            return new ActivityCBuilder(this.activityRetainedCImpl);
        }

        @Override // dagger.hilt.android.internal.managers.ActivityRetainedComponentManager.ActivityRetainedLifecycleEntryPoint
        public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
            return (ActivityRetainedLifecycle) this.lifecycleProvider.get();
        }

        private static final class SwitchingProvider<T> implements Provider<T> {
            private final ActivityRetainedCImpl activityRetainedCImpl;
            private final int id;
            private final DaggerNotesApplication_HiltComponents_SingletonC singletonC;

            SwitchingProvider(DaggerNotesApplication_HiltComponents_SingletonC singletonC, ActivityRetainedCImpl activityRetainedCImpl, int id) {
                this.singletonC = singletonC;
                this.activityRetainedCImpl = activityRetainedCImpl;
                this.id = id;
            }

            @Override // javax.inject.Provider
            public T get() {
                if (this.id == 0) {
                    return (T) ActivityRetainedComponentManager_Lifecycle_Factory.newInstance();
                }
                throw new AssertionError(this.id);
            }
        }
    }

    private static final class ServiceCImpl extends NotesApplication_HiltComponents.ServiceC {
        private final ServiceCImpl serviceCImpl;
        private final DaggerNotesApplication_HiltComponents_SingletonC singletonC;

        private ServiceCImpl(DaggerNotesApplication_HiltComponents_SingletonC singletonC, Service serviceParam) {
            this.serviceCImpl = this;
            this.singletonC = singletonC;
        }

        @Override // com.zui.notes.data.service.NotesService_GeneratedInjector
        public void injectNotesService(NotesService notesService) {
            injectNotesService2(notesService);
        }

        @Override // com.zui.notes.main.ui.OnePxService_GeneratedInjector
        public void injectOnePxService(OnePxService arg0) {
            injectOnePxService2(arg0);
        }

        @Override // com.zui.notes.main.widget.widget.NotesListWidgetService_GeneratedInjector
        public void injectNotesListWidgetService(NotesListWidgetService arg0) {
            injectNotesListWidgetService2(arg0);
        }

        private NotesService injectNotesService2(NotesService instance) {
            NotesService_MembersInjector.injectOldDbRepository(instance, (OldDbRepository) this.singletonC.provideOldDbRepositoryProvider.get());
            NotesService_MembersInjector.injectDbRepository(instance, (DbRepository) this.singletonC.provideDbRepositoryProvider.get());
            return instance;
        }

        private OnePxService injectOnePxService2(OnePxService instance) {
            OnePxService_MembersInjector.injectDbRepository(instance, (DbRepository) this.singletonC.provideDbRepositoryProvider.get());
            return instance;
        }

        private NotesListWidgetService injectNotesListWidgetService2(NotesListWidgetService instance) {
            NotesListWidgetService_MembersInjector.injectDbRepository(instance, (DbRepository) this.singletonC.provideDbRepositoryProvider.get());
            return instance;
        }
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
        private final int id;
        private final DaggerNotesApplication_HiltComponents_SingletonC singletonC;

        SwitchingProvider(DaggerNotesApplication_HiltComponents_SingletonC singletonC, int id) {
            this.singletonC = singletonC;
            this.id = id;
        }

        @Override // javax.inject.Provider
        public T get() {
            switch (this.id) {
                case 0:
                    return (T) SyncModule_ProvideAccountFactory.provideAccount((DbRepository) this.singletonC.provideDbRepositoryProvider.get());
                case 1:
                    return (T) DataModule_ProvideDbRepositoryFactory.provideDbRepository(this.singletonC.noteDao());
                case 2:
                    return (T) DataModule_ProvideAppDatabaseFactory.provideAppDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonC.applicationContextModule));
                case 3:
                    return (T) SyncModule_ProvideDataSyncFactory.provideDataSync(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonC.applicationContextModule), (DbRepository) this.singletonC.provideDbRepositoryProvider.get());
                case 4:
                    return (T) SyncModule_ProvideCloudServiceFactory.provideCloudService((DbRepository) this.singletonC.provideDbRepositoryProvider.get());
                case 5:
                    return (T) DataModule_ProvideRemoteRepositoryFactory.provideRemoteRepository((RemoteService) this.singletonC.provideRemoteServiceProvider.get());
                case 6:
                    return (T) DataModule_ProvideRemoteServiceFactory.provideRemoteService((Retrofit) this.singletonC.provideRetrofitProvider.get());
                case 7:
                    return (T) DataModule_ProvideRetrofitFactory.provideRetrofit((OkHttpClient) this.singletonC.provideOkHttpClientProvider.get());
                case 8:
                    return (T) DataModule_ProvideOkHttpClientFactory.provideOkHttpClient((HttpLoggingInterceptor) this.singletonC.provideHttpLoggingInterceptorProvider.get());
                case 9:
                    return (T) DataModule_ProvideHttpLoggingInterceptorFactory.provideHttpLoggingInterceptor();
                case 10:
                    return (T) MemoDatabaseModule_ProvideMemoDbRepositoryFactory.provideMemoDbRepository(this.singletonC.memoDatabaseModule, this.singletonC.memoNoteDao());
                case 11:
                    return (T) this.singletonC.memoDatabaseModule.provideAppDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(this.singletonC.applicationContextModule));
                case 12:
                    return (T) DataModule_ProvideOldDbRepositoryFactory.provideOldDbRepository(this.singletonC.oldNoteDao());
                default:
                    throw new AssertionError(this.id);
            }
        }
    }
}
