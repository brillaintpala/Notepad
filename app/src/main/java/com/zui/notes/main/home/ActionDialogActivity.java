package com.zui.notes.main.home;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.Glide;
import com.lenovo.lasf.Constant;
import com.zui.notes.main.R;
import com.zui.notes.main.utils.DeviceUtils;
import com.zui.notes.main.utils.DialogManager;
import com.zui.notes.main.utils.FloatingViewUtils;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ModeNightUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import zui.app.ActionDialog;

/* JADX INFO: compiled from: ActionDialogActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\bH\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010\u0017\u001a\u00020\u0015H\u0002J\u0012\u0010\u0018\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\b\u0010\u001b\u001a\u00020\u0015H\u0014J\b\u0010\u001c\u001a\u00020\u0015H\u0014R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\r\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/zui/notes/main/home/ActionDialogActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "autoShapeGuideView", "Landroid/view/View;", Constant.SPEECH_TYPE_DIALOG, "Lzui/app/ActionDialog;", "dialogKey", "", "guideType", "isDarkMode", "", "negativeStr", "optionList", "", "[Ljava/lang/String;", "positiveStr", "title", "chooseGuideView", "type", "finish", "", "getAutoShapeGuideView", "initValues", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onUserLeaveHint", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ActionDialogActivity extends AppCompatActivity {
    private View autoShapeGuideView;
    private ActionDialog dialog;
    private String dialogKey;
    private String guideType;
    private boolean isDarkMode;
    private String negativeStr;
    private String[] optionList;
    private String positiveStr;
    private String title;

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        this.isDarkMode = ModeNightUtils.isModeNight();
        if (FloatingViewUtils.isEditActivity) {
            getWindow().addFlags(2621440);
            if (DeviceUtils.isNightMode()) {
                getDelegate().setLocalNightMode(2);
            }
        }
        super.onCreate(savedInstanceState);
        initValues();
        ActionDialog actionDialogShow = new ActionDialog.Builder(this).setView(chooseGuideView(this.guideType)).setOptionItems(this.optionList, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.home.ActionDialogActivity$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ActionDialogActivity.m101onCreate$lambda1(this.f$0, dialogInterface, i);
            }
        }).setMessageTitle(this.title).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.zui.notes.main.home.ActionDialogActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                ActionDialogActivity.m102onCreate$lambda3(this.f$0, dialogInterface);
            }
        }).setNegativeButton(this.negativeStr, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.home.ActionDialogActivity$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ActionDialogActivity.m103onCreate$lambda5(this.f$0, dialogInterface, i);
            }
        }).setPositiveButton(this.positiveStr, new DialogInterface.OnClickListener() { // from class: com.zui.notes.main.home.ActionDialogActivity$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ActionDialogActivity.m104onCreate$lambda7(this.f$0, dialogInterface, i);
            }
        }).show();
        this.dialog = actionDialogShow;
        if (actionDialogShow != null) {
            actionDialogShow.setCanceledOnTouchOutside(true);
            actionDialogShow.setCancelableOnOrientation(false);
            String str = this.dialogKey;
            if (str != null) {
                DialogManager.INSTANCE.getInstance().setDialogByKey(str, actionDialogShow);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onCreate$lambda-1, reason: not valid java name */
    public static final void m101onCreate$lambda1(ActionDialogActivity this$0, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String str = this$0.dialogKey;
        if (str != null) {
            DialogManager.DialogListener listenerByKey = DialogManager.INSTANCE.getInstance().getListenerByKey(str);
            if (listenerByKey != null) {
                listenerByKey.onOptionItemsClick(this$0.optionList, this$0.dialog, i);
            }
            this$0.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onCreate$lambda-3, reason: not valid java name */
    public static final void m102onCreate$lambda3(ActionDialogActivity this$0, DialogInterface dialogInterface) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String str = this$0.dialogKey;
        if (str != null) {
            DialogManager.DialogListener listenerByKey = DialogManager.INSTANCE.getInstance().getListenerByKey(str);
            if (listenerByKey != null) {
                listenerByKey.onCancelListener();
            }
            this$0.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onCreate$lambda-5, reason: not valid java name */
    public static final void m103onCreate$lambda5(ActionDialogActivity this$0, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String str = this$0.dialogKey;
        if (str != null) {
            DialogManager.DialogListener listenerByKey = DialogManager.INSTANCE.getInstance().getListenerByKey(str);
            if (listenerByKey != null) {
                listenerByKey.onNegativeClick();
            }
            this$0.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onCreate$lambda-7, reason: not valid java name */
    public static final void m104onCreate$lambda7(ActionDialogActivity this$0, DialogInterface dialogInterface, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        String str = this$0.dialogKey;
        if (str != null) {
            DialogManager.DialogListener listenerByKey = DialogManager.INSTANCE.getInstance().getListenerByKey(str);
            if (listenerByKey != null) {
                listenerByKey.onPositiveClick();
            }
            this$0.finish();
        }
    }

    private final void initValues() {
        Bundle bundleExtra = getIntent().getBundleExtra(DialogManager.INSTANCE.getVALUES());
        if (bundleExtra != null) {
            this.title = bundleExtra.getString(DialogManager.INSTANCE.getTITLE());
            this.negativeStr = bundleExtra.getString(DialogManager.INSTANCE.getNEGATIVE_BUTTON());
            this.positiveStr = bundleExtra.getString(DialogManager.INSTANCE.getPOSITIVE_BUTTON());
            this.guideType = bundleExtra.getString(DialogManager.INSTANCE.getGUIDE_TYPE());
            this.dialogKey = bundleExtra.getString(DialogManager.INSTANCE.getDIALOG_KEY());
            this.optionList = bundleExtra.getStringArray(DialogManager.INSTANCE.getOPTION_LIST());
        }
        Logger.i("dialog title: " + this.title + ", negative: " + this.negativeStr + ", positive: " + this.positiveStr + ", optionList: " + this.optionList + ", guideType: " + this.guideType + ", key: " + this.dialogKey + ", isDarkMode: " + this.isDarkMode + ", isNightMode: " + DeviceUtils.isNightMode());
    }

    private final View chooseGuideView(String type) {
        if (Intrinsics.areEqual(type, DialogManager.INSTANCE.getDIALOG_TYPE_AUTOSHAPE())) {
            return getAutoShapeGuideView();
        }
        return null;
    }

    private final View getAutoShapeGuideView() {
        View view = this.autoShapeGuideView;
        if (view != null) {
            return view;
        }
        View viewInflate = View.inflate(this, R.layout.layout_auto_shape_guide, null);
        this.autoShapeGuideView = viewInflate;
        if (viewInflate == null) {
            return null;
        }
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.iv_auto_shape_guide);
        if (imageView != null) {
            if (ModeNightUtils.isModeNight()) {
                Glide.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.auto_shape_guide_dark)).into(imageView);
            } else {
                Glide.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.auto_shape_guide_light)).into(imageView);
            }
        }
        return viewInflate;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        Logger.d("onDestroy: Activity isFinishing " + isFinishing());
        if (isFinishing()) {
            String str = this.dialogKey;
            if (str != null) {
                DialogManager.INSTANCE.getInstance().removeDialogListener(str);
                DialogManager.INSTANCE.getInstance().removeDialog(str);
            }
            ActionDialog actionDialog = this.dialog;
            if (actionDialog != null) {
                actionDialog.dismiss();
            }
            getDelegate().setLocalNightMode(this.isDarkMode ? 2 : 1);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.fake_anim);
    }

    @Override // android.app.Activity
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        Logger.d("Click home dialog need dismiss.");
        ActionDialog actionDialog = this.dialog;
        if (actionDialog != null) {
            actionDialog.dismiss();
        }
        finish();
    }
}
