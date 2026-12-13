package com.zui.notes.main.utils;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.lenovo.lasf.Constant;
import com.zui.notes.main.home.ActionDialogActivity;
import com.zui.notes.utils.Logger;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import zui.app.ActionDialog;

/* JADX INFO: compiled from: DialogManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001f2\u00020\u0001:\u0002\u001f B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\tJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u0005J\u0010\u0010\u000f\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005J\u0016\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0006J5\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00172\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0002\u0010\u001aJ*\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019JS\u0010\u0014\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u00052\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00172\b\u0010\u001b\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019¢\u0006\u0002\u0010\u001eJ4\u0010\u0014\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0019R*\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\b\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t`\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/zui/notes/main/utils/DialogManager;", "", "()V", "dialogs", "Ljava/util/HashMap;", "", "Lzui/app/ActionDialog;", "Lkotlin/collections/HashMap;", "listeners", "Lcom/zui/notes/main/utils/DialogManager$DialogListener;", "addDialogListener", "", "key", "listener", "getDialogByKey", "getListenerByKey", "removeDialog", "removeDialogListener", "setDialogByKey", Constant.SPEECH_TYPE_DIALOG, "startActionDialogActivity", "negativeString", "option", "", "context", "Landroid/content/Context;", "(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", "guideType", "title", "positiveString", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", "Companion", "DialogListener", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class DialogManager {
    private final HashMap<String, ActionDialog> dialogs;
    private final HashMap<String, DialogListener> listeners;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<DialogManager> instance$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<DialogManager>() { // from class: com.zui.notes.main.utils.DialogManager$Companion$instance$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final DialogManager invoke() {
            return new DialogManager(null);
        }
    });
    private static final String VALUES = "values";
    private static final String TITLE = "title";
    private static final String NEGATIVE_BUTTON = "negative_button";
    private static final String POSITIVE_BUTTON = "positive_button";
    private static final String OPTION_LIST = "option_list";
    private static final String GUIDE_TYPE = "guide_type";
    private static final String DIALOG_KEY = "dialog_key";
    private static final String DIALOG_TYPE_DELETE = RequestParameters.SUBRESOURCE_DELETE;
    private static final String DIALOG_TYPE_SHARED = "shared";
    private static final String DIALOG_TYPE_PICTURE = "picture";
    private static final String DIALOG_TYPE_AUTOSHAPE = "auto_shape";
    private static final String DIALOG_TYPE_CLEAR_ALL = "clear_all";

    /* JADX INFO: compiled from: DialogManager.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J/\u0010\u0005\u001a\u00020\u00032\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH&¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u0003H&¨\u0006\u000f"}, d2 = {"Lcom/zui/notes/main/utils/DialogManager$DialogListener;", "", "onCancelListener", "", "onNegativeClick", "onOptionItemsClick", "list", "", "", Constant.SPEECH_TYPE_DIALOG, "Lzui/app/ActionDialog;", "which", "", "([Ljava/lang/String;Lzui/app/ActionDialog;I)V", "onPositiveClick", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface DialogListener {
        void onCancelListener();

        void onNegativeClick();

        void onOptionItemsClick(String[] list, ActionDialog dialog, int which);

        void onPositiveClick();
    }

    public /* synthetic */ DialogManager(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private DialogManager() {
        this.listeners = new HashMap<>();
        this.dialogs = new HashMap<>();
    }

    public final ActionDialog getDialogByKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.dialogs.get(key);
    }

    public final void setDialogByKey(String key, ActionDialog dialog) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.dialogs.put(key, dialog);
    }

    public final void removeDialog(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.dialogs.remove(key);
    }

    public final void addDialogListener(String key, DialogListener listener) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listeners.put(key, listener);
    }

    public final void removeDialogListener(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.listeners.remove(key);
    }

    public final DialogListener getListenerByKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.listeners.get(key);
    }

    public final void startActionDialogActivity(String title, String negativeString, String positiveString, String[] option, String guideType, String key, Context context) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(context, "context");
        ActionDialog dialogByKey = getDialogByKey(key);
        if (dialogByKey != null && dialogByKey.isShowing()) {
            Logger.d(" key = " + key + " --- dialog isShowing return");
            return;
        }
        Intent intent = new Intent(context, (Class<?>) ActionDialogActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString(TITLE, title);
        bundle.putString(NEGATIVE_BUTTON, negativeString);
        bundle.putString(POSITIVE_BUTTON, positiveString);
        bundle.putStringArray(OPTION_LIST, option);
        bundle.putString(GUIDE_TYPE, guideType);
        bundle.putString(DIALOG_KEY, key);
        intent.putExtra(VALUES, bundle);
        context.startActivity(intent);
    }

    public final void startActionDialogActivity(String title, String negativeString, String positiveString, String key, Context context) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(context, "context");
        startActionDialogActivity(title, negativeString, positiveString, null, null, key, context);
    }

    public final void startActionDialogActivity(String negativeString, String[] option, String key, Context context) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(context, "context");
        startActionDialogActivity(null, negativeString, null, option, null, key, context);
    }

    public final void startActionDialogActivity(String negativeString, String guideType, String key, Context context) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(context, "context");
        startActionDialogActivity(null, negativeString, null, null, guideType, key, context);
    }

    /* JADX INFO: compiled from: DialogManager.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u0014\u0010\t\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0006R\u0014\u0010\u000f\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0006R\u0014\u0010\u0013\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0006R\u0014\u0010\u0015\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0006R\u0014\u0010\u0017\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0006R\u0014\u0010\u0019\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0006R\u0014\u0010\u001b\u001a\u00020\u0004X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0006R\u001b\u0010\u001d\u001a\u00020\u001e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001f\u0010 ¨\u0006#"}, d2 = {"Lcom/zui/notes/main/utils/DialogManager$Companion;", "", "()V", "DIALOG_KEY", "", "getDIALOG_KEY", "()Ljava/lang/String;", "DIALOG_TYPE_AUTOSHAPE", "getDIALOG_TYPE_AUTOSHAPE", "DIALOG_TYPE_CLEAR_ALL", "getDIALOG_TYPE_CLEAR_ALL", "DIALOG_TYPE_DELETE", "getDIALOG_TYPE_DELETE", "DIALOG_TYPE_PICTURE", "getDIALOG_TYPE_PICTURE", "DIALOG_TYPE_SHARED", "getDIALOG_TYPE_SHARED", "GUIDE_TYPE", "getGUIDE_TYPE", "NEGATIVE_BUTTON", "getNEGATIVE_BUTTON", "OPTION_LIST", "getOPTION_LIST", "POSITIVE_BUTTON", "getPOSITIVE_BUTTON", "TITLE", "getTITLE", "VALUES", "getVALUES", "instance", "Lcom/zui/notes/main/utils/DialogManager;", "getInstance", "()Lcom/zui/notes/main/utils/DialogManager;", "instance$delegate", "Lkotlin/Lazy;", "m_main_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final DialogManager getInstance() {
            return (DialogManager) DialogManager.instance$delegate.getValue();
        }

        public final String getVALUES() {
            return DialogManager.VALUES;
        }

        public final String getTITLE() {
            return DialogManager.TITLE;
        }

        public final String getNEGATIVE_BUTTON() {
            return DialogManager.NEGATIVE_BUTTON;
        }

        public final String getPOSITIVE_BUTTON() {
            return DialogManager.POSITIVE_BUTTON;
        }

        public final String getOPTION_LIST() {
            return DialogManager.OPTION_LIST;
        }

        public final String getGUIDE_TYPE() {
            return DialogManager.GUIDE_TYPE;
        }

        public final String getDIALOG_KEY() {
            return DialogManager.DIALOG_KEY;
        }

        public final String getDIALOG_TYPE_DELETE() {
            return DialogManager.DIALOG_TYPE_DELETE;
        }

        public final String getDIALOG_TYPE_SHARED() {
            return DialogManager.DIALOG_TYPE_SHARED;
        }

        public final String getDIALOG_TYPE_PICTURE() {
            return DialogManager.DIALOG_TYPE_PICTURE;
        }

        public final String getDIALOG_TYPE_AUTOSHAPE() {
            return DialogManager.DIALOG_TYPE_AUTOSHAPE;
        }

        public final String getDIALOG_TYPE_CLEAR_ALL() {
            return DialogManager.DIALOG_TYPE_CLEAR_ALL;
        }
    }
}
