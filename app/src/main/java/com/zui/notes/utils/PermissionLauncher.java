package com.zui.notes.utils;

import android.app.Activity;
import android.os.Build;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultCaller;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.app.ActivityCompat;
import com.lenovo.lasf.Constant;
import com.zui.notes.main.utils.NoteTaskExecutor;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PermissionLauncher.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0002\u0015\u0016B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J'\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\r0\f2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\u0014R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/zui/notes/utils/PermissionLauncher;", "", "caller", "Landroidx/activity/result/ActivityResultCaller;", "(Landroidx/activity/result/ActivityResultCaller;)V", "callback", "Landroidx/activity/result/ActivityResultCallback;", "Lcom/zui/notes/utils/PermissionLauncher$Result;", "delayedToast", "", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "", "", "mRunnable", "Ljava/lang/Runnable;", "multiPermission", "launch", "", "permissions", "([Ljava/lang/String;Landroidx/activity/result/ActivityResultCallback;)V", "Companion", "Result", "lib_utils_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class PermissionLauncher {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String[] permissionsCamera = {"android.permission.CAMERA"};
    private static final String[] permissionsImage;
    private static final String[] permissionsNotification;
    private static final String[] permissionsRecordAudio;
    private static final String[] premissionsReadContacts;
    private ActivityResultCallback<Result> callback;
    private boolean delayedToast;
    private ActivityResultLauncher<String[]> launcher;
    private Runnable mRunnable;
    private boolean multiPermission;

    public PermissionLauncher(ActivityResultCaller caller) {
        Intrinsics.checkNotNullParameter(caller, "caller");
        ActivityResultLauncher<String[]> activityResultLauncherRegisterForActivityResult = caller.registerForActivityResult(new ActivityResultContracts.RequestMultiplePermissions(), new ActivityResultCallback() { // from class: com.zui.notes.utils.PermissionLauncher$$ExternalSyntheticLambda0
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                PermissionLauncher.m402_init_$lambda0(this.f$0, (Map) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(activityResultLauncherRegisterForActivityResult, "caller.registerForActivi…}\n            )\n        }");
        this.launcher = activityResultLauncherRegisterForActivityResult;
    }

    /* JADX INFO: compiled from: PermissionLauncher.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J#\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\u0010\u0016R\u0019\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0019\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0019\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0019\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcom/zui/notes/utils/PermissionLauncher$Companion;", "", "()V", "permissionsCamera", "", "", "getPermissionsCamera", "()[Ljava/lang/String;", "[Ljava/lang/String;", "permissionsImage", "getPermissionsImage", "permissionsNotification", "getPermissionsNotification", "permissionsRecordAudio", "getPermissionsRecordAudio", "premissionsReadContacts", "getPremissionsReadContacts", "isPermissionsGranted", "", "activity", "Landroid/app/Activity;", "permissions", "(Landroid/app/Activity;[Ljava/lang/String;)Z", "lib_utils_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final String[] getPermissionsCamera() {
            return PermissionLauncher.permissionsCamera;
        }

        public final String[] getPermissionsImage() {
            return PermissionLauncher.permissionsImage;
        }

        public final String[] getPermissionsRecordAudio() {
            return PermissionLauncher.permissionsRecordAudio;
        }

        public final String[] getPermissionsNotification() {
            return PermissionLauncher.permissionsNotification;
        }

        public final String[] getPremissionsReadContacts() {
            return PermissionLauncher.premissionsReadContacts;
        }

        public final boolean isPermissionsGranted(Activity activity, String[] permissions) {
            Intrinsics.checkNotNullParameter(permissions, "permissions");
            if (activity == null) {
                return true;
            }
            for (String str : permissions) {
                if (ActivityCompat.checkSelfPermission(activity, str) != 0) {
                    return false;
                }
            }
            return true;
        }
    }

    static {
        String[] strArr;
        if (Build.VERSION.SDK_INT >= 33) {
            strArr = new String[]{"android.permission.READ_MEDIA_IMAGES"};
        } else {
            strArr = new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"};
        }
        permissionsImage = strArr;
        permissionsRecordAudio = new String[]{"android.permission.RECORD_AUDIO"};
        permissionsNotification = new String[]{"android.permission.POST_NOTIFICATIONS"};
        premissionsReadContacts = new String[]{"android.permission.READ_CONTACTS"};
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: _init_$lambda-0, reason: not valid java name */
    public static final void m402_init_$lambda0(PermissionLauncher this$0, Map map) {
        Result result;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityResultCallback<Result> activityResultCallback = this$0.callback;
        if (activityResultCallback == null) {
            return;
        }
        Runnable runnable = null;
        if (activityResultCallback == null) {
            Intrinsics.throwUninitializedPropertyAccessException("callback");
            activityResultCallback = null;
        }
        String str = "";
        if (this$0.multiPermission) {
            if (!map.values().contains(false)) {
                result = new Result(true, "");
            } else {
                for (Map.Entry entry : map.entrySet()) {
                    if (!((Boolean) entry.getValue()).booleanValue()) {
                        str = (String) entry.getKey();
                        break;
                    }
                }
                result = new Result(false, str);
            }
        } else {
            NoteTaskExecutor noteTaskExecutor = NoteTaskExecutor.INSTANCE;
            Runnable runnable2 = this$0.mRunnable;
            if (runnable2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRunnable");
            } else {
                runnable = runnable2;
            }
            noteTaskExecutor.removeCallbacks(runnable);
            if (map.values().isEmpty()) {
                return;
            }
            if (this$0.delayedToast && !((Boolean) CollectionsKt.first(map.values())).booleanValue()) {
                result = new Result(false, Constants.DELAYED_FOR_CAMERA_PERMISSION);
            } else if (((Boolean) CollectionsKt.first(map.values())).booleanValue()) {
                result = new Result(true, "");
            } else {
                result = new Result(false, "");
            }
        }
        activityResultCallback.onActivityResult(result);
    }

    public final void launch(String[] permissions, ActivityResultCallback<Result> callback) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.mRunnable = new Runnable() { // from class: com.zui.notes.utils.PermissionLauncher$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                PermissionLauncher.m403launch$lambda1(this.f$0);
            }
        };
        if (!DeviceUtils.isRegionRow() && Arrays.equals(permissions, permissionsCamera)) {
            NoteTaskExecutor noteTaskExecutor = NoteTaskExecutor.INSTANCE;
            Runnable runnable = this.mRunnable;
            if (runnable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRunnable");
                runnable = null;
            }
            noteTaskExecutor.postDelayed(runnable, Constants.TOAST_DELAYED_FOR_CAMERA_PERMISSION);
        }
        this.delayedToast = false;
        this.callback = callback;
        this.multiPermission = permissions.length > 1;
        this.launcher.launch(permissions);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: launch$lambda-1, reason: not valid java name */
    public static final void m403launch$lambda1(PermissionLauncher this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.delayedToast = true;
    }

    /* JADX INFO: compiled from: PermissionLauncher.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00032\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u0016"}, d2 = {"Lcom/zui/notes/utils/PermissionLauncher$Result;", "", "isGrantedAll", "", "notGrantedPermission", "", "(ZLjava/lang/String;)V", "()Z", "setGrantedAll", "(Z)V", "getNotGrantedPermission", "()Ljava/lang/String;", "setNotGrantedPermission", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", Constant.SPEECH_TYPE_OTHER, "hashCode", "", "toString", "lib_utils_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final /* data */ class Result {
        private boolean isGrantedAll;
        private String notGrantedPermission;

        public static /* synthetic */ Result copy$default(Result result, boolean z, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                z = result.isGrantedAll;
            }
            if ((i & 2) != 0) {
                str = result.notGrantedPermission;
            }
            return result.copy(z, str);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final boolean getIsGrantedAll() {
            return this.isGrantedAll;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getNotGrantedPermission() {
            return this.notGrantedPermission;
        }

        public final Result copy(boolean isGrantedAll, String notGrantedPermission) {
            Intrinsics.checkNotNullParameter(notGrantedPermission, "notGrantedPermission");
            return new Result(isGrantedAll, notGrantedPermission);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Result)) {
                return false;
            }
            Result result = (Result) other;
            return this.isGrantedAll == result.isGrantedAll && Intrinsics.areEqual(this.notGrantedPermission, result.notGrantedPermission);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean z = this.isGrantedAll;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            return (r0 * 31) + this.notGrantedPermission.hashCode();
        }

        public String toString() {
            return "Result(isGrantedAll=" + this.isGrantedAll + ", notGrantedPermission=" + this.notGrantedPermission + ')';
        }

        public Result(boolean z, String notGrantedPermission) {
            Intrinsics.checkNotNullParameter(notGrantedPermission, "notGrantedPermission");
            this.isGrantedAll = z;
            this.notGrantedPermission = notGrantedPermission;
        }

        public final String getNotGrantedPermission() {
            return this.notGrantedPermission;
        }

        public final boolean isGrantedAll() {
            return this.isGrantedAll;
        }

        public final void setGrantedAll(boolean z) {
            this.isGrantedAll = z;
        }

        public final void setNotGrantedPermission(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.notGrantedPermission = str;
        }
    }
}
