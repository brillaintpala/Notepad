package com.zui.notes.main.memo;

import android.app.AlertDialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.view.ViewGroupKt;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.google.gson.Gson;
import com.ink.data.bean.MemoBean;
import com.lenovo.api.stylusdraw.view.DoodleDragScaleView;
import com.zui.notes.data.entity.MemoNote;
import com.zui.notes.main.R;
import com.zui.notes.main.databinding.ActivityMemoAppDataBinding;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ResUtils;
import com.zui.notes.utils.ToastUtils;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: MemoAppDataActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0012H\u0002J(\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u0012H\u0016J\b\u0010\u001f\u001a\u00020\u0012H\u0014J\b\u0010 \u001a\u00020\u0012H\u0002J\b\u0010!\u001a\u00020\u0012H\u0014J\u0012\u0010\"\u001a\u00020\u00122\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0010\u0010%\u001a\u00020\u00122\u0006\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020\u0012H\u0014J\b\u0010)\u001a\u00020\u0012H\u0014J\b\u0010*\u001a\u00020\u0012H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006+"}, d2 = {"Lcom/zui/notes/main/memo/MemoAppDataActivity;", "Lcom/zui/notes/common/base/BaseJavaActivity;", "Lcom/zui/notes/main/databinding/ActivityMemoAppDataBinding;", "Landroid/view/View$OnClickListener;", "()V", "loadingDialog", "Landroid/app/AlertDialog;", "managerCompat", "Landroidx/core/app/NotificationManagerCompat;", "notificationBuilder", "Landroidx/core/app/NotificationCompat$Builder;", "viewModel", "Lcom/zui/notes/main/memo/MemoAppDataViewModel;", "getViewModel", "()Lcom/zui/notes/main/memo/MemoAppDataViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "addMemoView", "", "memoNote", "Lcom/zui/notes/data/entity/MemoNote;", "createNotification", "doNotify", "total", "", "index", "messageString", "", "onGoing", "", "finish", "initData", "initLoadingDialog", "initViews", "onClick", "p0", "Landroid/view/View;", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onResume", "onStop", "setMemoViewParams", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@AndroidEntryPoint
public final class MemoAppDataActivity extends Hilt_MemoAppDataActivity<ActivityMemoAppDataBinding> implements View.OnClickListener {
    private AlertDialog loadingDialog;
    private NotificationManagerCompat managerCompat;
    private NotificationCompat.Builder notificationBuilder;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    private final Lazy viewModel;

    @Override // android.view.View.OnClickListener
    public void onClick(View p0) {
    }

    public MemoAppDataActivity() {
        final MemoAppDataActivity memoAppDataActivity = this;
        this.viewModel = new ViewModelLazy(Reflection.getOrCreateKotlinClass(MemoAppDataViewModel.class), new Function0<ViewModelStore>() { // from class: com.zui.notes.main.memo.MemoAppDataActivity$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = memoAppDataActivity.getViewModelStore();
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return viewModelStore;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.zui.notes.main.memo.MemoAppDataActivity$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = memoAppDataActivity.getDefaultViewModelProviderFactory();
                Intrinsics.checkNotNullExpressionValue(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MemoAppDataViewModel getViewModel() {
        return (MemoAppDataViewModel) this.viewModel.getValue();
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity
    protected void initData() {
        MemoAppDataActivity memoAppDataActivity = this;
        getViewModel().getListDataLiveData().observe(memoAppDataActivity, new Observer() { // from class: com.zui.notes.main.memo.MemoAppDataActivity$$ExternalSyntheticLambda4
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MemoAppDataActivity.m226initData$lambda0(this.f$0, (List) obj);
            }
        });
        getViewModel().getSingleDataLiveData().observe(memoAppDataActivity, new Observer() { // from class: com.zui.notes.main.memo.MemoAppDataActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MemoAppDataActivity.m227initData$lambda1(this.f$0, (MemoNote) obj);
            }
        });
        getViewModel().getSingleDataStateLiveData().observe(memoAppDataActivity, new Observer() { // from class: com.zui.notes.main.memo.MemoAppDataActivity$$ExternalSyntheticLambda1
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MemoAppDataActivity.m228initData$lambda2(this.f$0, (Boolean) obj);
            }
        });
        getViewModel().getInsertMemoNoteData().observe(memoAppDataActivity, new Observer() { // from class: com.zui.notes.main.memo.MemoAppDataActivity$$ExternalSyntheticLambda3
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MemoAppDataActivity.m229initData$lambda3(this.f$0, (Boolean) obj);
            }
        });
        getViewModel().getInsertDataComplete().observe(memoAppDataActivity, new Observer() { // from class: com.zui.notes.main.memo.MemoAppDataActivity$$ExternalSyntheticLambda2
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MemoAppDataActivity.m230initData$lambda4(this.f$0, (Boolean) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initData$lambda-0, reason: not valid java name */
    public static final void m226initData$lambda0(MemoAppDataActivity this$0, List memoNoteList) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (memoNoteList.isEmpty()) {
            Logger.i("memoNoteList isEmpty");
            return;
        }
        MemoAppDataUtils memoAppDataUtils = MemoAppDataUtils.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(memoNoteList, "memoNoteList");
        memoAppDataUtils.setMemoNoteArrayList(memoNoteList);
        String json = new Gson().toJson(memoNoteList);
        Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(memoNoteList)");
        Utils.save2SharedPreferences(MemoAppDataUtils.MEMO_NOTE_LIST, json);
        Utils.saveIntSharedPreferences(MemoAppDataUtils.MEMO_DATA_IMPORT_TIPS_DIALOG_FLAG, 2);
        Logger.d("listDataLiveData index " + MemoAppDataUtils.INSTANCE.getMemoNoteIndex() + "   " + MemoAppDataUtils.INSTANCE.getMemoNoteArrayList().size() + ' ');
        MemoNote memoNote = (MemoNote) memoNoteList.get(MemoAppDataUtils.INSTANCE.getMemoNoteIndex());
        int size = MemoAppDataUtils.INSTANCE.getMemoNoteArrayList().size();
        String str = MemoAppDataUtils.INSTANCE.getMemoNoteArrayList().get(MemoAppDataUtils.INSTANCE.getMemoNoteIndex()).title;
        Intrinsics.checkNotNullExpressionValue(str, "MemoAppDataUtils.memoNot…tils.memoNoteIndex].title");
        this$0.doNotify(size, 1, str, true);
        this$0.getViewModel().getSingleData(this$0, memoNote);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initData$lambda-1, reason: not valid java name */
    public static final void m227initData$lambda1(MemoAppDataActivity this$0, MemoNote memoNote) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.addMemoView(memoNote);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initData$lambda-2, reason: not valid java name */
    public static final void m228initData$lambda2(MemoAppDataActivity this$0, Boolean bool) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Logger.i("singleDataStateLiveData index " + MemoAppDataUtils.INSTANCE.getMemoNoteIndex() + "   " + MemoAppDataUtils.INSTANCE.getMemoNoteArrayList().size() + ' ');
        this$0.getViewModel().getSingleData(this$0.getApplicationContext(), MemoAppDataUtils.INSTANCE.getMemoNoteArrayList().get(MemoAppDataUtils.INSTANCE.getMemoNoteIndex()));
        int size = MemoAppDataUtils.INSTANCE.getMemoNoteArrayList().size();
        int memoNoteIndex = MemoAppDataUtils.INSTANCE.getMemoNoteIndex();
        String str = MemoAppDataUtils.INSTANCE.getMemoNoteArrayList().get(MemoAppDataUtils.INSTANCE.getMemoNoteIndex()).title;
        Intrinsics.checkNotNullExpressionValue(str, "MemoAppDataUtils.memoNot…tils.memoNoteIndex].title");
        this$0.doNotify(size, memoNoteIndex, str, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initData$lambda-3, reason: not valid java name */
    public static final void m229initData$lambda3(MemoAppDataActivity this$0, Boolean bool) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getViewModel().insertDb();
        Logger.i("has insert memonote index = " + MemoAppDataUtils.INSTANCE.getMemoNoteIndex());
        MemoAppDataUtils memoAppDataUtils = MemoAppDataUtils.INSTANCE;
        memoAppDataUtils.setMemoNoteIndex(memoAppDataUtils.getMemoNoteIndex() + 1);
        if (MemoAppDataUtils.INSTANCE.getMemoNoteIndex() < MemoAppDataUtils.INSTANCE.getMemoNoteArrayList().size()) {
            Utils.saveIntSharedPreferences(MemoAppDataUtils.MEMO_NOTE_IMPORT_INDEX, MemoAppDataUtils.INSTANCE.getMemoNoteIndex());
            this$0.getViewModel().getSingleDataStateLiveData().postValue(true);
        } else {
            this$0.getViewModel().getInsertDataComplete().postValue(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: initData$lambda-4, reason: not valid java name */
    public static final void m230initData$lambda4(MemoAppDataActivity this$0, Boolean bool) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Logger.i("insertDataComplete  finish");
        String string = this$0.getString(R.string.memo_data_notification_finish);
        Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.memo_data_notification_finish)");
        this$0.doNotify(0, 0, string, false);
        ToastUtils.showToast(this$0, R.string.memo_data_import_success);
        MemoAppDataUtils.INSTANCE.setNeedQueryData(true);
        Utils.saveIntSharedPreferences(MemoAppDataUtils.MEMO_DATA_IMPORT_TIPS_DIALOG_FLAG, 1);
        this$0.finish();
    }

    private final void addMemoView(MemoNote memoNote) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        FrameLayout frameLayout3;
        FrameLayout frameLayout4;
        FrameLayout frameLayout5;
        final MemoAppDataView memoAppDataView = new MemoAppDataView(this);
        ActivityMemoAppDataBinding activityMemoAppDataBinding = (ActivityMemoAppDataBinding) this.binding;
        int childCount = (activityMemoAppDataBinding == null || (frameLayout5 = activityMemoAppDataBinding.memoView) == null) ? 0 : frameLayout5.getChildCount();
        if (childCount > 0) {
            ActivityMemoAppDataBinding activityMemoAppDataBinding2 = (ActivityMemoAppDataBinding) this.binding;
            if (((activityMemoAppDataBinding2 == null || (frameLayout4 = activityMemoAppDataBinding2.memoView) == null) ? null : ViewGroupKt.get(frameLayout4, 0)) instanceof MemoAppDataView) {
                for (int i = 0; i < childCount; i++) {
                    ActivityMemoAppDataBinding activityMemoAppDataBinding3 = (ActivityMemoAppDataBinding) this.binding;
                    View view = (activityMemoAppDataBinding3 == null || (frameLayout3 = activityMemoAppDataBinding3.memoView) == null) ? null : ViewGroupKt.get(frameLayout3, i);
                    Objects.requireNonNull(view, "null cannot be cast to non-null type com.zui.notes.main.memo.MemoAppDataView");
                    ((MemoAppDataView) view).destroy();
                }
            }
        }
        ActivityMemoAppDataBinding activityMemoAppDataBinding4 = (ActivityMemoAppDataBinding) this.binding;
        if (activityMemoAppDataBinding4 != null && (frameLayout2 = activityMemoAppDataBinding4.memoView) != null) {
            frameLayout2.removeAllViews();
        }
        ActivityMemoAppDataBinding activityMemoAppDataBinding5 = (ActivityMemoAppDataBinding) this.binding;
        if (activityMemoAppDataBinding5 != null && (frameLayout = activityMemoAppDataBinding5.memoView) != null) {
            frameLayout.addView(memoAppDataView);
        }
        memoAppDataView.drawView(memoNote, getViewModel().getStartTime(), new MemoAppDataView.CallBack() { // from class: com.zui.notes.main.memo.MemoAppDataActivity.addMemoView.1
            /* JADX WARN: Code duplicated, block: B:16:0x0054  */
            @Override // com.zui.notes.main.memo.MemoAppDataView.CallBack
            public void drawingCompletion(MemoNote memoNote2, Long importTime) throws Throwable {
                boolean z;
                MemoBean memoBean;
                String str;
                Logger.i("drawingCompletion importTime : " + importTime + "   startTime : " + MemoAppDataActivity.this.getViewModel().getStartTime());
                if (Intrinsics.areEqual(importTime, MemoAppDataActivity.this.getViewModel().getStartTime())) {
                    if (memoNote2 != null && (memoBean = memoNote2.memoBean) != null && (str = memoBean.myScriptPath) != null) {
                        z = str.length() > 0;
                    }
                    if (z) {
                        Logger.e("drawingCompletion --- tuya");
                        MemoAppDataActivity.this.getViewModel().saveTuYaImage((DoodleDragScaleView) memoAppDataView.findViewById(R.id.stylus_view), memoNote2);
                    }
                    if (importTime != null) {
                        MemoAppDataActivity.this.getViewModel().saveImage(memoAppDataView, memoNote2, importTime.longValue());
                    }
                    Logger.d("singleDataLiveData saveImage index " + MemoAppDataUtils.INSTANCE.getMemoNoteIndex() + "   " + MemoAppDataUtils.INSTANCE.getMemoNoteArrayList().size() + ' ');
                }
            }
        });
    }

    @Override // zui.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (Utils.getIntFromSharedPreferences(MemoAppDataUtils.MEMO_DATA_IMPORT_TIPS_DIALOG_FLAG, 0) == 2) {
            ToastUtils.showToast(this, R.string.memo_data_import_again);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        AlertDialog alertDialog = this.loadingDialog;
        if (alertDialog == null || !alertDialog.isShowing()) {
            return;
        }
        alertDialog.dismiss();
        initLoadingDialog();
    }

    private final void doNotify(int total, int index, String messageString, boolean onGoing) {
        NotificationManagerCompat notificationManagerCompat;
        Logger.i("doNotify total: " + total + " index: " + index + " messageString: " + messageString + " onGoing: " + onGoing);
        if (onGoing) {
            String string = getString(R.string.memo_data_notification_progress);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.memo_…ta_notification_progress)");
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(MemoAppDataUtils.INSTANCE.getMemoNoteIndex()), Integer.valueOf(MemoAppDataUtils.INSTANCE.getMemoNoteArrayList().size())}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
            NotificationCompat.Builder builder = this.notificationBuilder;
            if (builder != null) {
                builder.setContentTitle(messageString);
            }
            NotificationCompat.Builder builder2 = this.notificationBuilder;
            if (builder2 != null) {
                builder2.setContentText(str);
            }
        } else {
            NotificationCompat.Builder builder3 = this.notificationBuilder;
            if (builder3 != null) {
                builder3.setContentTitle(messageString);
            }
            NotificationCompat.Builder builder4 = this.notificationBuilder;
            if (builder4 != null) {
                builder4.setContentText(null);
            }
        }
        NotificationCompat.Builder builder5 = this.notificationBuilder;
        if (builder5 != null) {
            builder5.setProgress(total, index, false);
            builder5.setOngoing(onGoing);
            Notification notificationBuild = builder5.build();
            if (notificationBuild == null || (notificationManagerCompat = this.managerCompat) == null) {
                return;
            }
            notificationManagerCompat.notify(1, notificationBuild);
        }
    }

    private final void initLoadingDialog() {
        WindowManager.LayoutParams attributes;
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_data_import_loading_dialog, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "layoutInflater.inflate(R…ort_loading_dialog, null)");
        MemoAppDataActivity memoAppDataActivity = this;
        AlertDialog alertDialogCreate = new AlertDialog.Builder(memoAppDataActivity).setView(viewInflate).setCancelable(false).create();
        this.loadingDialog = alertDialogCreate;
        if (alertDialogCreate != null) {
            alertDialogCreate.show();
        }
        AlertDialog alertDialog = this.loadingDialog;
        Window window = alertDialog != null ? alertDialog.getWindow() : null;
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.width = 800;
            attributes.height = 600;
        }
        if (getViewModel().getScopeJobIsActive()) {
            return;
        }
        getViewModel().getAllData(memoAppDataActivity);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        Logger.i("finish");
        getViewModel().setScopeJobIsActive(false);
        AlertDialog alertDialog = this.loadingDialog;
        if (alertDialog != null && alertDialog.isShowing()) {
            AlertDialog alertDialog2 = this.loadingDialog;
            if (alertDialog2 != null) {
                alertDialog2.dismiss();
            }
            this.loadingDialog = null;
        }
        if (Utils.getIntFromSharedPreferences(MemoAppDataUtils.MEMO_DATA_IMPORT_TIPS_DIALOG_FLAG, 0) == 1) {
            overridePendingTransition(0, 0);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        Logger.i("onStop");
        if (Utils.getIntFromSharedPreferences(MemoAppDataUtils.MEMO_DATA_IMPORT_TIPS_DIALOG_FLAG, 0) != 1) {
            ToastUtils.showToast(this, R.string.memo_data_import_fail);
            String string = getString(R.string.memo_data_notification_fail);
            Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.memo_data_notification_fail)");
            doNotify(0, 0, string, false);
        }
        finish();
    }

    @Override // com.zui.notes.common.base.BaseJavaActivity
    protected void initViews() {
        setMemoViewParams();
        initLoadingDialog();
        createNotification();
    }

    private final void setMemoViewParams() {
        FrameLayout frameLayout;
        ActivityMemoAppDataBinding activityMemoAppDataBinding = (ActivityMemoAppDataBinding) this.binding;
        ViewGroup.LayoutParams layoutParams = (activityMemoAppDataBinding == null || (frameLayout = activityMemoAppDataBinding.memoView) == null) ? null : frameLayout.getLayoutParams();
        Objects.requireNonNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int dimensionPixelSize = ResUtils.getDimensionPixelSize(R.dimen.notes_horizontal_margin) + ResUtils.getDimensionPixelSize(R.dimen.dp_2);
        layoutParams2.setMargins(dimensionPixelSize, 0, dimensionPixelSize, 0);
        ActivityMemoAppDataBinding activityMemoAppDataBinding2 = (ActivityMemoAppDataBinding) this.binding;
        FrameLayout frameLayout2 = activityMemoAppDataBinding2 != null ? activityMemoAppDataBinding2.memoView : null;
        if (frameLayout2 == null) {
            return;
        }
        frameLayout2.setLayoutParams(layoutParams2);
    }

    private final void createNotification() {
        Notification notificationBuild;
        NotificationManagerCompat notificationManagerCompat;
        Object systemService = getSystemService("notification");
        Objects.requireNonNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).createNotificationChannel(new NotificationChannel("1", MemoAppDataUtils.MEMO_NOTIFICATION_CHANNEL_NAME, 3));
        MemoAppDataActivity memoAppDataActivity = this;
        this.notificationBuilder = new NotificationCompat.Builder(memoAppDataActivity, "1").setSmallIcon(R.mipmap.ic_launcher).setOnlyAlertOnce(true).setOngoing(true);
        this.managerCompat = NotificationManagerCompat.from(memoAppDataActivity);
        NotificationCompat.Builder builder = this.notificationBuilder;
        if (builder == null || (notificationBuild = builder.build()) == null || (notificationManagerCompat = this.managerCompat) == null) {
            return;
        }
        notificationManagerCompat.notify(1, notificationBuild);
    }
}
