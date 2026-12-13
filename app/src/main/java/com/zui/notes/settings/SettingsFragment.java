package com.zui.notes.settings;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import com.zui.notes.common.utils.CommonPrefsUtils;
import com.zui.notes.levoice.AINotesHelper;
import com.zui.notes.settings.databinding.FragmentSettingsBinding;
import com.zui.notes.sync.account.IAccount;
import com.zui.notes.sync.backup.ICloudService;
import com.zui.notes.sync.cloud.IDataSync;
import com.zui.notes.utils.ToastUtils;
import dagger.hilt.android.AndroidEntryPoint;
import javax.inject.Inject;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: SettingsFragment.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 /2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002./B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010)\u001a\u00020*H\u0016J\b\u0010+\u001a\u00020*H\u0016J\b\u0010,\u001a\u00020*H\u0016J\b\u0010-\u001a\u00020*H\u0002RL\u0010\u0004\u001a:\u0012\u0004\u0012\u00020\u0006\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00020\u00058TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00108\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\u0015\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001e\u0010\u001b\u001a\u00020\u001c8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010#\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b%\u0010&¨\u00060"}, d2 = {"Lcom/zui/notes/settings/SettingsFragment;", "Lcom/zui/notes/common/base/BaseFragment;", "Lcom/zui/notes/settings/databinding/FragmentSettingsBinding;", "()V", "bindingInflate", "Lkotlin/Function3;", "Landroid/view/LayoutInflater;", "Landroid/view/ViewGroup;", "Lkotlin/ParameterName;", "name", "container", "", "attachToRoot", "getBindingInflate", "()Lkotlin/jvm/functions/Function3;", "iAccount", "Lcom/zui/notes/sync/account/IAccount;", "getIAccount", "()Lcom/zui/notes/sync/account/IAccount;", "setIAccount", "(Lcom/zui/notes/sync/account/IAccount;)V", "iCloudService", "Lcom/zui/notes/sync/backup/ICloudService;", "getICloudService", "()Lcom/zui/notes/sync/backup/ICloudService;", "setICloudService", "(Lcom/zui/notes/sync/backup/ICloudService;)V", "iDataSync", "Lcom/zui/notes/sync/cloud/IDataSync;", "getIDataSync", "()Lcom/zui/notes/sync/cloud/IDataSync;", "setIDataSync", "(Lcom/zui/notes/sync/cloud/IDataSync;)V", "mChangeDataReceiver", "Lcom/zui/notes/settings/SettingsFragment$ChangeDataReceiver;", "viewModel", "Lcom/zui/notes/settings/SettingsViewModel;", "getViewModel", "()Lcom/zui/notes/settings/SettingsViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "initData", "", "initViews", "onDestroyView", "registerReceiver", "ChangeDataReceiver", "Companion", "m_settings_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@AndroidEntryPoint
public final class SettingsFragment extends Hilt_SettingsFragment<FragmentSettingsBinding> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @Inject
    public IAccount iAccount;

    @Inject
    public ICloudService iCloudService;

    @Inject
    public IDataSync iDataSync;
    private ChangeDataReceiver mChangeDataReceiver;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    public SettingsFragment() {
        final SettingsFragment settingsFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.zui.notes.settings.SettingsFragment$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return settingsFragment;
            }
        };
        this.viewModel = FragmentViewModelLazyKt.createViewModelLazy(settingsFragment, Reflection.getOrCreateKotlinClass(SettingsViewModel.class), new Function0<ViewModelStore>() { // from class: com.zui.notes.settings.SettingsFragment$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function0.invoke()).getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zui.notes.settings.SettingsFragment$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                Object objInvoke = function0.invoke();
                HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = objInvoke instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) objInvoke : null;
                ViewModelProvider.Factory defaultViewModelProviderFactory = hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelProviderFactory() : null;
                if (defaultViewModelProviderFactory == null) {
                    defaultViewModelProviderFactory = settingsFragment.getDefaultViewModelProviderFactory();
                }
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "(ownerProducer() as? Has…tViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    private final SettingsViewModel getViewModel() {
        return (SettingsViewModel) this.viewModel.getValue();
    }

    public final IAccount getIAccount() {
        IAccount iAccount = this.iAccount;
        if (iAccount != null) {
            return iAccount;
        }
        Intrinsics.throwUninitializedPropertyAccessException("iAccount");
        return null;
    }

    public final void setIAccount(IAccount iAccount) {
        Intrinsics.checkNotNullParameter(iAccount, "<set-?>");
        this.iAccount = iAccount;
    }

    public final IDataSync getIDataSync() {
        IDataSync iDataSync = this.iDataSync;
        if (iDataSync != null) {
            return iDataSync;
        }
        Intrinsics.throwUninitializedPropertyAccessException("iDataSync");
        return null;
    }

    public final void setIDataSync(IDataSync iDataSync) {
        Intrinsics.checkNotNullParameter(iDataSync, "<set-?>");
        this.iDataSync = iDataSync;
    }

    public final ICloudService getICloudService() {
        ICloudService iCloudService = this.iCloudService;
        if (iCloudService != null) {
            return iCloudService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("iCloudService");
        return null;
    }

    public final void setICloudService(ICloudService iCloudService) {
        Intrinsics.checkNotNullParameter(iCloudService, "<set-?>");
        this.iCloudService = iCloudService;
    }

    @Override // com.zui.notes.common.base.BaseFragment
    protected Function3<LayoutInflater, ViewGroup, Boolean, FragmentSettingsBinding> getBindingInflate() {
        return SettingsFragment$bindingInflate$1.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.zui.notes.common.base.BaseFragment
    public void initViews() {
        FragmentSettingsBinding fragmentSettingsBinding = (FragmentSettingsBinding) getBinding();
        fragmentSettingsBinding.settingsAiNotes.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.settings.SettingsFragment$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsFragment.m387initViews$lambda2$lambda0(this.f$0, view);
            }
        });
        fragmentSettingsBinding.settingsSync.setOnClickListener(new View.OnClickListener() { // from class: com.zui.notes.settings.SettingsFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsFragment.m388initViews$lambda2$lambda1(this.f$0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initViews$lambda-2$lambda-0, reason: not valid java name */
    public static final void m387initViews$lambda2$lambda0(SettingsFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Context contextRequireContext = this$0.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext()");
        if (AINotesHelper.isAINotesInstalled(contextRequireContext)) {
            Context contextRequireContext2 = this$0.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext()");
            AINotesHelper.startAINotesSetting(contextRequireContext2);
            return;
        }
        Toast.makeText(this$0.requireContext(), "Package com.lenovo.levoice_notes not install!", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initViews$lambda-2$lambda-1, reason: not valid java name */
    public static final void m388initViews$lambda2$lambda1(SettingsFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!this$0.getIAccount().isLogin(view.getContext())) {
            CommonPrefsUtils.Companion companion = CommonPrefsUtils.INSTANCE;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "it.context");
            CommonPrefsUtils companion2 = companion.getInstance(context);
            if (companion2 != null) {
                companion2.setCtaDialogShow(2);
            }
            this$0.getIAccount().init(view.getContext());
            this$0.getIDataSync().init();
            this$0.getICloudService().init(view.getContext());
            this$0.getIAccount().showLoginDialog(this$0.getActivity());
            return;
        }
        ToastUtils.showToast(this$0.getContext(), "sync start");
        this$0.getIDataSync().syncData();
    }

    @Override // com.zui.notes.common.base.BaseFragment
    public void initData() {
        registerReceiver();
    }

    /* JADX INFO: compiled from: SettingsFragment.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"Lcom/zui/notes/settings/SettingsFragment$Companion;", "", "()V", "newInstance", "Lcom/zui/notes/settings/SettingsFragment;", "m_settings_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SettingsFragment newInstance() {
            return new SettingsFragment();
        }
    }

    private final void registerReceiver() {
        if (this.mChangeDataReceiver != null) {
            return;
        }
        this.mChangeDataReceiver = new ChangeDataReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("com.zui.notes.SYNC_DATA_END");
        Context context = getContext();
        if (context != null) {
            context.registerReceiver(this.mChangeDataReceiver, intentFilter);
        }
    }

    /* JADX INFO: compiled from: SettingsFragment.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/zui/notes/settings/SettingsFragment$ChangeDataReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "m_settings_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    private static final class ChangeDataReceiver extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            ToastUtils.showToast(context, "state:" + (intent.getBooleanExtra("sync_data_result", false) ? "sync success" : "sync err"));
        }
    }

    @Override // com.zui.notes.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Context context = getContext();
        if (context != null) {
            context.unregisterReceiver(this.mChangeDataReceiver);
        }
    }
}
