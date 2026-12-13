package com.zui.notes.levoice;

import android.content.ComponentName;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.text.SpannableStringBuilder;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResultLauncher;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import com.google.android.material.timepicker.TimeModel;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.zui.notes.data.entity.Note;
import com.zui.notes.utils.Logger;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import zui.app.MessageDialog;

/* JADX INFO: compiled from: AINotesHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0004H\u0007J \u0010 \u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u000eH\u0007J\u0018\u0010%\u001a\u00020!2\u0006\u0010\"\u001a\u00020&2\u0006\u0010'\u001a\u00020\u000eH\u0007J \u0010(\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u0004H\u0007J\u0010\u0010+\u001a\u00020,2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J&\u0010-\u001a\u0016\u0012\u0004\u0012\u00020/\u0018\u00010.j\n\u0012\u0004\u0012\u00020/\u0018\u0001`02\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004H\u0007J\u0010\u00101\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u0010\u00102\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u0010\u00103\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u001a\u00104\u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010)\u001a\u0004\u0018\u00010\u0004H\u0007R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0012\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0006R\u0014\u0010\u0014\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0006R\u0014\u0010\u0016\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0006R\u001a\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/zui/notes/levoice/AINotesHelper;", "", "()V", "ACTION", "", "getACTION", "()Ljava/lang/String;", "ACTION_SHARE", "getACTION_SHARE", "ACTIVITY_NAME", "getACTIVITY_NAME", "ACTIVITY_SETTING_NAME", "getACTIVITY_SETTING_NAME", "AI_NOTES_DEFAULT_STATU", "", "AI_NOTES_IS_FINISHED", "AI_NOTES_IS_PAUSE", "AI_NOTES_IS_RECORDING", "PACKAGE_NAME", "getPACKAGE_NAME", "SHARE_NOTE_UUID", "getSHARE_NOTE_UUID", "SHARE_TYPE", "getSHARE_TYPE", "aiNoteLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "addAINotesText", "Landroid/text/SpannableStringBuilder;", "context", "Landroid/content/Context;", "data", "addRecordStatus", "", "view", "Landroid/widget/ImageView;", Note.Columns.AI_NOTES_STATUS, "addRecordTime", "Landroid/widget/TextView;", Note.Columns.AI_NOTES_TIME, "intentToAiNoteShare", Note.Columns.UUID, "shareType", "isAINotesInstalled", "", "readAINotesData", "Ljava/util/ArrayList;", "Lcom/zui/notes/levoice/AINotesData;", "Lkotlin/collections/ArrayList;", "showRecordingAlert", "startAINotesApp", "startAINotesSetting", "startAINotesWithID", "lib_levoice_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class AINotesHelper {
    public static int AI_NOTES_IS_PAUSE;
    public static ActivityResultLauncher<Intent> aiNoteLauncher;
    public static final AINotesHelper INSTANCE = new AINotesHelper();
    public static int AI_NOTES_IS_FINISHED = 1;
    public static int AI_NOTES_IS_RECORDING = 2;
    public static int AI_NOTES_DEFAULT_STATU = -1;
    private static final String PACKAGE_NAME = "com.lenovo.levoice_notes";
    private static final String ACTIVITY_NAME = "com.lenovo.levoice_notes.SmartEntryActivity";
    private static final String ACTIVITY_SETTING_NAME = "com.lenovo.levoice_notes.SettingActivity";
    private static final String ACTION = "com.lenovo.levoice_notes.VIEW";
    private static final String ACTION_SHARE = "com.lenovo.levoice_notes.SHARE";
    private static final String SHARE_TYPE = "share_type";
    private static final String SHARE_NOTE_UUID = Note.Columns.UUID;

    private AINotesHelper() {
    }

    public final String getPACKAGE_NAME() {
        return PACKAGE_NAME;
    }

    public final String getACTIVITY_NAME() {
        return ACTIVITY_NAME;
    }

    public final String getACTIVITY_SETTING_NAME() {
        return ACTIVITY_SETTING_NAME;
    }

    public final String getACTION() {
        return ACTION;
    }

    public final String getACTION_SHARE() {
        return ACTION_SHARE;
    }

    public final String getSHARE_TYPE() {
        return SHARE_TYPE;
    }

    public final String getSHARE_NOTE_UUID() {
        return SHARE_NOTE_UUID;
    }

    @JvmStatic
    public static final boolean isAINotesInstalled(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            return context.getPackageManager().getPackageInfo(PACKAGE_NAME, 0) != null;
        } catch (PackageManager.NameNotFoundException e) {
            Logger.i(e.getMessage());
        } catch (Exception e2) {
            Logger.e(e2.getMessage());
        }
    }

    @JvmStatic
    public static final void startAINotesApp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(PACKAGE_NAME, ACTIVITY_NAME));
        intent.setFlags(268435456);
        intent.setAction(ACTION);
        ContextCompat.startActivity(context, intent, null);
    }

    @JvmStatic
    public static final void startAINotesWithID(Context context, String uuid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(PACKAGE_NAME, ACTIVITY_NAME));
        intent.setAction(ACTION);
        intent.putExtra(AINotesDB.INSTANCE.getUUID(), uuid);
        ActivityResultLauncher<Intent> activityResultLauncher = aiNoteLauncher;
        if (activityResultLauncher != null) {
            activityResultLauncher.launch(intent);
        }
    }

    @JvmStatic
    public static final void startAINotesSetting(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(PACKAGE_NAME, ACTIVITY_SETTING_NAME));
        intent.setAction(ACTION);
        try {
            ContextCompat.startActivity(context, intent, null);
        } catch (Exception e) {
            Logger.e("exception = " + e);
        }
    }

    @JvmStatic
    public static final void intentToAiNoteShare(Context context, String uuid, String shareType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        Intent intent = new Intent(ACTION_SHARE);
        intent.setClassName(PACKAGE_NAME, ACTIVITY_NAME);
        intent.putExtra(SHARE_NOTE_UUID, uuid);
        intent.putExtra(SHARE_TYPE, shareType);
        try {
            context.startActivity(intent);
        } catch (Exception e) {
            Logger.e("exception = " + e);
        }
    }

    @JvmStatic
    public static final SpannableStringBuilder addAINotesText(Context context, String data) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        return new AINotesTextHelper().createAINotesText(context, data);
    }

    @JvmStatic
    public static final void addRecordStatus(Context context, ImageView view, int ai_notes_status) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        if (ai_notes_status == AI_NOTES_IS_FINISHED) {
            view.setBackground(ResourcesCompat.getDrawable(context.getResources(), R.drawable.ic_ai_notes_play, null));
        } else if (ai_notes_status == AI_NOTES_IS_PAUSE) {
            view.setBackground(ResourcesCompat.getDrawable(context.getResources(), R.drawable.ic_ai_notes_pause, null));
        } else if (ai_notes_status == AI_NOTES_IS_RECORDING) {
            view.setBackground(ResourcesCompat.getDrawable(context.getResources(), R.drawable.ic_ai_notes_recording, null));
        }
    }

    @JvmStatic
    public static final void addRecordTime(TextView view, int ai_notes_time) {
        Intrinsics.checkNotNullParameter(view, "view");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        int i = ai_notes_time / 60;
        String str = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf((i / 60) / 60)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(format, *args)");
        StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
        String str2 = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i % 60)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(format, *args)");
        StringCompanionObject stringCompanionObject3 = StringCompanionObject.INSTANCE;
        String str3 = String.format(TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(ai_notes_time % 60)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(format, *args)");
        view.setText(str + ':' + str2 + ':' + str3);
    }

    @JvmStatic
    public static final void showRecordingAlert(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        new MessageDialog.Builder(context).setMessageDialogType(0).setCancelable(false).setMessage(R.string.ai_notes_alert_message).setPositiveButton(context.getString(R.string.ai_notes_confirm), (DialogInterface.OnClickListener) null).show();
    }

    @JvmStatic
    public static final ArrayList<AINotesData> readAINotesData(String data) {
        if (data == null) {
            return null;
        }
        try {
            return (ArrayList) new Gson().fromJson(data, new TypeToken<ArrayList<AINotesData>>() { // from class: com.zui.notes.levoice.AINotesHelper$readAINotesData$listType$1
            }.getType());
        } catch (Exception e) {
            Logger.e(e.getMessage());
            return null;
        }
    }
}
