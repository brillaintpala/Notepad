package com.zui.notes.main.ui.viewmodel;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.result.ActivityResultCallback;
import com.lenovo.lasf.Constant;
import com.zui.notes.analyze.NoteBigDataEvent;
import com.zui.notes.analyze.UeAnalyze;
import com.zui.notes.data.entity.Note;
import com.zui.notes.levoice.AINotesHelper;
import com.zui.notes.main.R;
import com.zui.notes.main.common.global.Constants;
import com.zui.notes.main.common.share.ShareUtils;
import com.zui.notes.main.ui.ShareActivity;
import com.zui.notes.main.utils.ApplicationContext;
import com.zui.notes.main.utils.DialogManager;
import com.zui.notes.main.utils.Utils;
import com.zui.notes.main.widget.NotesEditText;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.PermissionLauncher;
import com.zui.notes.utils.ResUtils;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import zui.app.ActionDialog;

/* JADX INFO: compiled from: PreviewViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016J/\u0010\u0005\u001a\u00020\u00032\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0016¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u0003H\u0016¨\u0006\u000f"}, d2 = {"com/zui/notes/main/ui/viewmodel/PreviewViewModel$shareNote$1$1$1", "Lcom/zui/notes/main/utils/DialogManager$DialogListener;", "onCancelListener", "", "onNegativeClick", "onOptionItemsClick", "list", "", "", Constant.SPEECH_TYPE_DIALOG, "Lzui/app/ActionDialog;", "which", "", "([Ljava/lang/String;Lzui/app/ActionDialog;I)V", "onPositiveClick", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PreviewViewModel$shareNote$1$1$1 implements DialogManager.DialogListener {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ Context $context;
    final /* synthetic */ NotesEditText $editText;
    final /* synthetic */ Note $noteInfo;
    final /* synthetic */ PermissionLauncher $permissionLauncher;
    final /* synthetic */ List<String> $shareItems;
    final /* synthetic */ HashMap<String, String> $shareMenu;
    final /* synthetic */ EditText $titleText;
    final /* synthetic */ PreviewViewModel this$0;

    @Override // com.zui.notes.main.utils.DialogManager.DialogListener
    public void onCancelListener() {
    }

    @Override // com.zui.notes.main.utils.DialogManager.DialogListener
    public void onPositiveClick() {
    }

    PreviewViewModel$shareNote$1$1$1(List<String> list, NotesEditText notesEditText, Note note, HashMap<String, String> map, PreviewViewModel previewViewModel, Activity activity, Context context, EditText editText, PermissionLauncher permissionLauncher) {
        this.$shareItems = list;
        this.$editText = notesEditText;
        this.$noteInfo = note;
        this.$shareMenu = map;
        this.this$0 = previewViewModel;
        this.$activity = activity;
        this.$context = context;
        this.$titleText = editText;
        this.$permissionLauncher = permissionLauncher;
    }

    @Override // com.zui.notes.main.utils.DialogManager.DialogListener
    public void onOptionItemsClick(String[] list, ActionDialog dialog, int which) {
        if (Intrinsics.areEqual(ResUtils.getString(R.string.share_by_photo), this.$shareItems.get(which))) {
            if (this.$editText.getMeasuredHeight() > Utils.dp2px(ApplicationContext.INSTANCE.getContext(), 12000.0f)) {
                Utils.showToast(ApplicationContext.INSTANCE.getContext(), R.string.too_long_content);
                HashMap map = new HashMap();
                UeAnalyze.getInstance().onAppEvent(NoteBigDataEvent.EVENT_ZNO131, map);
                Logger.d("notesBigData zno131 shareFail: " + map);
                return;
            }
            if (this.$noteInfo == null) {
                Logger.e("into ShareActivity note info is null");
                return;
            }
            this.$shareMenu.put("type", "1");
            this.this$0.sendEvent(this.$shareMenu);
            Intent intent = new Intent(this.$activity, (Class<?>) ShareActivity.class);
            intent.putExtra(Constants.KEY_SHARE_CONTENT, this.$noteInfo.getId());
            this.$activity.startActivity(intent);
            this.$activity.overridePendingTransition(R.anim.activity_push_in, R.anim.fake_anim);
            return;
        }
        if (Intrinsics.areEqual(ResUtils.getString(R.string.share_by_text), this.$shareItems.get(which))) {
            Note note = this.$noteInfo;
            if (note == null) {
                Logger.e("send text note info is null");
                onOptionItemsClick(list, dialog, which);
                return;
            }
            if (note.isAiNoteType()) {
                AINotesHelper.intentToAiNoteShare(this.$context, this.$noteInfo.getUuid(), "text");
            } else {
                String string = StringsKt.trim((CharSequence) StringsKt.replace$default(this.$titleText.getText().toString(), " ", "", false, 4, (Object) null)).toString();
                String string2 = StringsKt.trim((CharSequence) StringsKt.replace$default(this.$editText.getText().toString(), "￼", "", false, 4, (Object) null)).toString();
                Logger.d("title: " + string + ";  text: " + string2);
                ShareUtils.shareText(this.$activity, string + '\n' + string2);
            }
            this.$shareMenu.put("type", "2");
            this.this$0.sendEvent(this.$shareMenu);
            return;
        }
        if (Intrinsics.areEqual(ResUtils.getString(R.string.share_by_email), this.$shareItems.get(which))) {
            Note note2 = this.$noteInfo;
            if (note2 == null) {
                Logger.e("send email note info is null");
                onOptionItemsClick(list, dialog, which);
                return;
            }
            if (!ShareUtils.isNeedSendEmail(this.$activity, note2)) {
                Toast.makeText(this.$context, R.string.not_found_mail_app, 0).show();
                return;
            }
            if (this.$noteInfo.isAiNoteType()) {
                AINotesHelper.intentToAiNoteShare(this.$context, this.$noteInfo.getUuid(), "email");
                return;
            }
            PermissionLauncher permissionLauncher = this.$permissionLauncher;
            String[] permissionsImage = PermissionLauncher.INSTANCE.getPermissionsImage();
            final HashMap<String, String> map2 = this.$shareMenu;
            final PreviewViewModel previewViewModel = this.this$0;
            final Activity activity = this.$activity;
            permissionLauncher.launch(permissionsImage, new ActivityResultCallback() { // from class: com.zui.notes.main.ui.viewmodel.PreviewViewModel$shareNote$1$1$1$$ExternalSyntheticLambda0
                @Override // androidx.activity.result.ActivityResultCallback
                public final void onActivityResult(Object obj) {
                    PreviewViewModel$shareNote$1$1$1.m319onOptionItemsClick$lambda0(map2, previewViewModel, activity, (PermissionLauncher.Result) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onOptionItemsClick$lambda-0, reason: not valid java name */
    public static final void m319onOptionItemsClick$lambda0(HashMap shareMenu, PreviewViewModel this$0, Activity activity, PermissionLauncher.Result result) {
        Intrinsics.checkNotNullParameter(shareMenu, "$shareMenu");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Intrinsics.checkNotNullParameter(result, "<name for destructuring parameter 0>");
        if (result.getIsGrantedAll()) {
            shareMenu.put("type", "4");
            this$0.sendEvent(shareMenu);
            ShareUtils.sendEmail(activity);
            return;
        }
        Utils.showToast(Utils.getContext(), Utils.getContext().getString(R.string.pls_open_permission));
    }

    @Override // com.zui.notes.main.utils.DialogManager.DialogListener
    public void onNegativeClick() {
        this.$shareMenu.put("type", "5");
        this.this$0.sendEvent(this.$shareMenu);
    }
}
