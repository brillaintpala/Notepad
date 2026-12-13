package com.zui.notes.resource;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.lenovo.api.stylusdraw.DoodleConfiguration;
import com.zui.notes.common.utils.CommonPrefsUtils;
import com.zui.notes.utils.Logger;
import com.zui.notes.utils.ZipUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* JADX INFO: compiled from: ResourceSyncManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u0004H\u0002J\u0018\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\"\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\u00132\b\u0010!\u001a\u0004\u0018\u00010\u0004H\u0002J\u0012\u0010\"\u001a\u00020\u00042\b\u0010#\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010$\u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010%\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010&\u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010'\u001a\u00020\u001f2\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\"\u0010(\u001a\u00020\u001f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\u0006\u0010 \u001a\u00020\u00132\b\u0010!\u001a\u0004\u0018\u00010\u0004J\u0006\u0010)\u001a\u00020\u001fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/zui/notes/resource/ResourceSyncManager;", "", "()V", "AUTHORITY", "", "DELETE_FILE", "DELETE_LANGUAGE", "LANGUAGE_INFO", "LANGUAGE_TYPE", "NOTE_FILE_URI", "PACKAGE_NAME", "RECOGNIZE_FILE_DIR", "SUFFIX", "TYPE_OF_BUSINESS", "VERSION_CODES", "applicationScope", "Lkotlinx/coroutines/CoroutineScope;", "mCurrentLanguage", "mVersionCode", "", "asFile", "Ljava/io/File;", "inputStream", "Ljava/io/InputStream;", "context", "Landroid/content/Context;", "checkFile", "", "languageType", "checkVersion", "getCheckInfo", "", "code", "name", "getLanguage", "key", "getLanguagePackage", "getLanguagePath", "getProviderLanguage", "setMyScriptParameter", "start", "stop", "app_release_signatureRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class ResourceSyncManager {
    private static final String AUTHORITY = "com.lenovo.penservice.provider";
    private static final String DELETE_FILE = "delete_file";
    private static final String DELETE_LANGUAGE = "en_US";
    private static final String LANGUAGE_INFO = "language_info";
    public static final String LANGUAGE_TYPE = "language_type";
    private static final String PACKAGE_NAME = "com.lenovo.penservice";
    private static final String SUFFIX = ".zip";
    private static final String TYPE_OF_BUSINESS = "language";
    public static final String VERSION_CODES = "code";
    private static int mVersionCode;
    public static final ResourceSyncManager INSTANCE = new ResourceSyncManager();
    private static final String RECOGNIZE_FILE_DIR = "recognize";
    private static final String NOTE_FILE_URI = "content://com.lenovo.penservice.provider" + File.separator + RECOGNIZE_FILE_DIR + File.separator;
    private static final CoroutineScope applicationScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
    private static String mCurrentLanguage = "";

    private ResourceSyncManager() {
    }

    public final void start(Context context, int code, String name) {
        Logger.d("资源包同步开始");
        if (context == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(applicationScope, null, null, new AnonymousClass1(context, code, name, null), 3, null);
        Logger.d("资源包同步结束");
    }

    /* JADX INFO: renamed from: com.zui.notes.resource.ResourceSyncManager$start$1, reason: invalid class name */
    /* JADX INFO: compiled from: ResourceSyncManager.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.resource.ResourceSyncManager$start$1", f = "ResourceSyncManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $code;
        final /* synthetic */ Context $context;
        final /* synthetic */ String $name;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, int i, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$code = i;
            this.$name = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, this.$code, this.$name, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                ResourceSyncManager.INSTANCE.getCheckInfo(this.$context, this.$code, this.$name);
                boolean zCheckVersion = ResourceSyncManager.INSTANCE.checkVersion(this.$context, ResourceSyncManager.mVersionCode);
                if (ResourceSyncManager.INSTANCE.checkFile(this.$context, ResourceSyncManager.mCurrentLanguage) || zCheckVersion) {
                    ResourceSyncManager.INSTANCE.getLanguagePackage(this.$context);
                }
                ResourceSyncManager.INSTANCE.setMyScriptParameter(this.$context);
                if (zCheckVersion) {
                    CommonPrefsUtils companion = CommonPrefsUtils.INSTANCE.getInstance(this.$context);
                    if (companion != null) {
                        companion.setRecognizePackageVersion(ResourceSyncManager.mVersionCode);
                    }
                    Logger.d("保存语言包版本号");
                }
            } catch (Exception e) {
                Logger.d("语言包同步失败");
                e.printStackTrace();
            }
            return Unit.INSTANCE;
        }
    }

    public final void stop() {
        Logger.d("语言包同步停止");
        CoroutineScopeKt.cancel$default(applicationScope, null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMyScriptParameter(Context context) throws Exception {
        Logger.d("开始给涂鸦设置语言包");
        if (mCurrentLanguage.length() > 0) {
            String str = getLanguagePath(context) + File.separator + "recognize_" + mCurrentLanguage + "/conf/";
            File file = new File(str + mCurrentLanguage + ".conf");
            Logger.d("开始给涂鸦设置语言包 path " + str + " mCurrentLanguage " + mCurrentLanguage);
            String str2 = "zip://" + context.getPackageCodePath() + "!/assets/conf";
            if (file.exists()) {
                DoodleConfiguration.addConfiguration(new String[]{str2, str});
                Logger.d("开始给涂鸦设置语言包成功");
            } else {
                String str3 = context.getPackageManager().getApplicationInfo(PACKAGE_NAME, 0).sourceDir;
                if (new File(str3).exists()) {
                    DoodleConfiguration.addConfiguration(new String[]{str2, "zip://" + str3 + "!/assets/conf"});
                    Logger.d("从全局笔写资源文件目录给涂鸦设置语言包  " + str2 + "     " + str3);
                }
                Logger.d("全局笔写资源文件目录给涂鸦设置语言包结束");
            }
            if (CollectionsKt.listOf((Object[]) new String[]{"ar_AR", "fa_lR", "he_lL", "hi_IN", "th_TH", "ur_PK"}).contains(mCurrentLanguage)) {
                return;
            }
            DoodleConfiguration.setLang(mCurrentLanguage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getCheckInfo(Context context, int code, String name) throws Exception {
        if (code == -1 && name == null) {
            getProviderLanguage(context);
            return;
        }
        mVersionCode = code;
        mCurrentLanguage = getLanguage(name);
        Logger.d("广播来的的数据 mVersionCode " + mVersionCode + " mCurrentLanguage " + mCurrentLanguage);
        if (mVersionCode > 0 || !Intrinsics.areEqual(mCurrentLanguage, "")) {
            return;
        }
        Logger.d("广播来的的数据 可能不准确，二次校验");
        getProviderLanguage(context);
    }

    private final void getProviderLanguage(Context context) throws Exception {
        Bundle bundleCall = context.getContentResolver().call(Uri.parse(NOTE_FILE_URI + LANGUAGE_INFO), LANGUAGE_INFO, "", (Bundle) null);
        if (bundleCall == null) {
            return;
        }
        String string = bundleCall.getString(LANGUAGE_TYPE);
        Logger.d("获取到文件名： languageType:" + string);
        mCurrentLanguage = getLanguage(string);
        int i = bundleCall.getInt("code");
        Logger.d("获取到版本号： versionCode:" + i);
        mVersionCode = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean checkFile(Context context, String languageType) throws Exception {
        Logger.d("文件校验开始");
        if (languageType.length() == 0) {
            Logger.d("获取的语言key异常，拷贝结束 languageType" + languageType + '_');
            return false;
        }
        File file = new File(getLanguagePath(context) + File.separator + "recognize_" + languageType);
        Logger.d("获取到文件路径： languageType:" + file.getPath());
        if (file.isDirectory()) {
            Logger.d("文件已经存在");
            return false;
        }
        Logger.d("文件不存在");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean checkVersion(Context context, int mVersionCode2) throws Exception {
        Logger.d("版本校验开始");
        CommonPrefsUtils companion = CommonPrefsUtils.INSTANCE.getInstance(context);
        int recognizePackageVersion = companion != null ? companion.getRecognizePackageVersion() : 0;
        Logger.d("新老版本： versionCode:" + mVersionCode2 + " oldVersionCode:" + recognizePackageVersion);
        if (mVersionCode2 > recognizePackageVersion) {
            return true;
        }
        Logger.d("版本校验结束");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getLanguagePackage(Context context) throws Exception {
        Logger.d("开始同步数据");
        StringBuilder sb = new StringBuilder();
        String str = NOTE_FILE_URI;
        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(Uri.parse(sb.append(str).append(TYPE_OF_BUSINESS).toString()));
        if (inputStreamOpenInputStream == null) {
            return;
        }
        Logger.d("已同步到流数据");
        File fileAsFile = asFile(inputStreamOpenInputStream, context);
        String str2 = getLanguagePath(context) + SUFFIX;
        new File(str2).mkdirs();
        Logger.d("已同步到文件数据，同步文件解压开始 path:" + str2);
        ZipUtils.unZipFolder(str2, getLanguagePath(context) + File.separator);
        if (fileAsFile.exists()) {
            fileAsFile.delete();
        }
        context.getContentResolver().call(Uri.parse(str + DELETE_FILE), DELETE_FILE, "recognize_" + mCurrentLanguage, (Bundle) null);
        Logger.d("同步文件解压结束");
    }

    private final File asFile(InputStream inputStream, Context context) throws IOException {
        File file = new File(context.getFilesDir(), "recognize.zip");
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        byte[] bArr = new byte[2048];
        while (true) {
            int i = inputStream.read(bArr, 0, 2048);
            if (i != -1) {
                fileOutputStream.write(bArr, 0, i);
            } else {
                inputStream.close();
                fileOutputStream.close();
                return file;
            }
        }
    }

    private final String getLanguagePath(Context context) {
        return context.getFilesDir().getAbsolutePath() + File.separator + RECOGNIZE_FILE_DIR;
    }

    private final String getLanguage(String key) {
        String str = key;
        return str == null || str.length() == 0 ? DELETE_LANGUAGE : key;
    }
}
