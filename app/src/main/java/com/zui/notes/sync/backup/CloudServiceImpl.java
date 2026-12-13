package com.zui.notes.sync.backup;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import com.zui.notes.common.utils.CommonPrefsUtils;
import com.zui.notes.data.repository.DbRepository;
import com.zui.notes.sync.cloud.DataSyncImpl;
import com.zui.notes.sync.cloud.IDataSync;
import com.zui.notes.sync.utils.CloudServiceHelper;
import com.zui.notes.utils.IOUtils;
import com.zui.notes.utils.LiveDataBus;
import com.zui.notes.utils.Logger;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: CloudServiceImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001c\u001dB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u0012\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0002J\u0012\u0010\u0012\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0016J\u0012\u0010\u0015\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0002J\u0012\u0010\u0019\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u000eH\u0002J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\nH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0018\u00010\fR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/zui/notes/sync/backup/CloudServiceImpl;", "Lcom/zui/notes/sync/backup/ICloudService;", "dbRepository", "Lcom/zui/notes/data/repository/DbRepository;", "(Lcom/zui/notes/data/repository/DbRepository;)V", "getDbRepository", "()Lcom/zui/notes/data/repository/DbRepository;", "launch", "Lkotlinx/coroutines/Job;", "mSwitchStatus", "", "mSyncStatusContentObserver", "Lcom/zui/notes/sync/backup/CloudServiceImpl$SyncStatusContentObserver;", "myContext", "Landroid/content/Context;", "destroy", "", "context", "getSyncStatus", "contentResolver", "Landroid/content/ContentResolver;", "init", "isAutoSyncOn", "", "registerContentObserver", "sendStatusChangeBroadcast", "setSwitchStatus", "status", "Companion", "SyncStatusContentObserver", "lib_sync_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class CloudServiceImpl implements ICloudService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static volatile ICloudService mInstance;
    private final DbRepository dbRepository;
    private Job launch;
    private int mSwitchStatus;
    private SyncStatusContentObserver mSyncStatusContentObserver;
    private Context myContext;

    public CloudServiceImpl(DbRepository dbRepository) {
        Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
        this.dbRepository = dbRepository;
        this.mSwitchStatus = SyncStatus.SYNC_SWITCH_UNKNOWN.getCode();
    }

    public final DbRepository getDbRepository() {
        return this.dbRepository;
    }

    @Override // com.zui.notes.sync.backup.ICloudService
    public void init(Context context) {
        if (context == null) {
            return;
        }
        Logger.i("cloud service init");
        this.myContext = context;
        try {
            this.launch = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new AnonymousClass1(context, null), 3, null);
        } catch (Exception e) {
            Logger.e("cloud service init err :: " + e.getMessage());
            Job job = this.launch;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
        }
    }

    /* JADX INFO: renamed from: com.zui.notes.sync.backup.CloudServiceImpl$init$1, reason: invalid class name */
    /* JADX INFO: compiled from: CloudServiceImpl.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.zui.notes.sync.backup.CloudServiceImpl$init$1", f = "CloudServiceImpl.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CloudServiceImpl.this.new AnonymousClass1(this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CloudServiceImpl.this.registerContentObserver(this.$context);
                CloudServiceImpl cloudServiceImpl = CloudServiceImpl.this;
                cloudServiceImpl.mSwitchStatus = cloudServiceImpl.getSyncStatus(this.$context.getContentResolver());
                this.label = 1;
                if (BuildersKt.withContext(Dispatchers.getMain(), new C00231(CloudServiceImpl.this, this.$context, null), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.zui.notes.sync.backup.CloudServiceImpl$init$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: CloudServiceImpl.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
        @DebugMetadata(c = "com.zui.notes.sync.backup.CloudServiceImpl$init$1$1", f = "CloudServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        static final class C00231 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ Context $context;
            int label;
            final /* synthetic */ CloudServiceImpl this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C00231(CloudServiceImpl cloudServiceImpl, Context context, Continuation<? super C00231> continuation) {
                super(2, continuation);
                this.this$0 = cloudServiceImpl;
                this.$context = context;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00231(this.this$0, this.$context, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C00231) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.sendStatusChangeBroadcast(this.$context);
                return Unit.INSTANCE;
            }
        }
    }

    @Override // com.zui.notes.sync.backup.ICloudService
    public int getSyncStatus(Context context) {
        Context context2 = this.myContext;
        this.mSwitchStatus = getSyncStatus(context2 != null ? context2.getContentResolver() : null);
        if (this.myContext == null) {
            Logger.e("Sync Status: error context is null");
        }
        Logger.i("Sync Status: " + this.mSwitchStatus);
        return this.mSwitchStatus;
    }

    @Override // com.zui.notes.sync.backup.ICloudService
    public boolean isAutoSyncOn() {
        return this.mSwitchStatus == SyncStatus.SYNC_SWITCH_ON.getCode();
    }

    private final void setSwitchStatus(int status) {
        this.mSwitchStatus = status;
    }

    @Override // com.zui.notes.sync.backup.ICloudService
    public void destroy(Context context) {
        ContentResolver contentResolver;
        SyncStatusContentObserver syncStatusContentObserver = this.mSyncStatusContentObserver;
        if (syncStatusContentObserver != null) {
            if (context != null && (contentResolver = context.getContentResolver()) != null) {
                contentResolver.unregisterContentObserver(syncStatusContentObserver);
            }
            this.mSyncStatusContentObserver = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSyncStatus(ContentResolver contentResolver) throws Throwable {
        Cursor cursor;
        boolean zAreEqual;
        int code = SyncStatus.SYNC_SWITCH_UNKNOWN.getCode();
        boolean zAreEqual2 = false;
        Cursor cursor2 = null;
        try {
            Uri cloudServiceSyncSwitch = CloudServiceHelper.getCloudServiceSyncSwitch(this.myContext);
            Cursor cursorQuery = (cloudServiceSyncSwitch == null || contentResolver == null) ? null : contentResolver.query(cloudServiceSyncSwitch, null, null, null, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        code = cursorQuery.getInt(cursorQuery.getColumnIndex("status") > 0 ? cursorQuery.getColumnIndex("status") : 0);
                    }
                } catch (Exception e) {
                    cursor = cursorQuery;
                    e = e;
                    try {
                        Logger.e("cloud sync status err:: " + e.getMessage());
                        IOUtils.closeQuietly(cursor);
                    } catch (Throwable th) {
                        th = th;
                        cursor2 = cursor;
                        IOUtils.closeQuietly(cursor2);
                        throw th;
                    }
                } catch (Throwable th2) {
                    cursor2 = cursorQuery;
                    th = th2;
                    IOUtils.closeQuietly(cursor2);
                    throw th;
                }
            }
            Logger.d("status= " + code);
            IOUtils.closeQuietly(cursorQuery);
        } catch (Exception e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
        setSwitchStatus(code);
        if (code == SyncStatus.SYNC_SWITCH_ON.getCode()) {
            Context context = this.myContext;
            if (context != null) {
                CommonPrefsUtils companion = CommonPrefsUtils.INSTANCE.getInstance(context);
                zAreEqual = Intrinsics.areEqual((Object) (companion != null ? Boolean.valueOf(companion.getSyncFromLogin()) : null), (Object) true);
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
                LiveDataBus.getInstance(CommonPrefsUtils.PREF_KEY_SYNC_FROM_LOGIN).postValue(null);
            }
            Context context2 = this.myContext;
            if (context2 != null) {
                CommonPrefsUtils companion2 = CommonPrefsUtils.INSTANCE.getInstance(context2);
                zAreEqual2 = Intrinsics.areEqual((Object) (companion2 != null ? Boolean.valueOf(companion2.getSyncFromCreate()) : null), (Object) true);
            }
            if (zAreEqual2) {
                LiveDataBus.getInstance(CommonPrefsUtils.PREF_KEY_SYNC_FROM_CREATE).postValue(null);
            }
        }
        return code;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void registerContentObserver(Context context) {
        if (this.mSyncStatusContentObserver == null) {
            this.mSyncStatusContentObserver = new SyncStatusContentObserver(context, null);
        }
        Uri cloudServiceSyncStatus = CloudServiceHelper.getCloudServiceSyncStatus(context);
        Logger.d("CloudServiceImpl registerContentObserver start");
        if (cloudServiceSyncStatus != null && context != null) {
            try {
                ContentResolver contentResolver = context.getContentResolver();
                if (contentResolver != null) {
                    SyncStatusContentObserver syncStatusContentObserver = this.mSyncStatusContentObserver;
                    Intrinsics.checkNotNull(syncStatusContentObserver);
                    contentResolver.registerContentObserver(cloudServiceSyncStatus, true, syncStatusContentObserver);
                }
            } catch (Exception e) {
                Logger.e("CloudServiceImpl registerContentObserver error :: " + e.getMessage());
            }
        }
        Logger.d("CloudServiceImpl registerContentObserver end");
    }

    /* JADX INFO: compiled from: CloudServiceImpl.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/zui/notes/sync/backup/CloudServiceImpl$SyncStatusContentObserver;", "Landroid/database/ContentObserver;", "mContext", "Landroid/content/Context;", "handler", "Landroid/os/Handler;", "(Lcom/zui/notes/sync/backup/CloudServiceImpl;Landroid/content/Context;Landroid/os/Handler;)V", "onChange", "", "selfChange", "", "lib_sync_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public final class SyncStatusContentObserver extends ContentObserver {
        private final Context mContext;

        public SyncStatusContentObserver(Context context, Handler handler) {
            super(handler);
            this.mContext = context;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            super.onChange(selfChange);
            Logger.d("onChange");
            CloudServiceImpl cloudServiceImpl = CloudServiceImpl.this;
            Context context = this.mContext;
            cloudServiceImpl.mSwitchStatus = cloudServiceImpl.getSyncStatus(context != null ? context.getContentResolver() : null);
            Logger.i("onChange: sync switch status = " + CloudServiceImpl.this.mSwitchStatus);
            CloudServiceImpl.this.sendStatusChangeBroadcast(this.mContext);
            if (CloudServiceImpl.this.mSwitchStatus != SyncStatus.SYNC_SWITCH_ON.getCode() || this.mContext == null) {
                return;
            }
            IDataSync iDataSyncInstance = DataSyncImpl.INSTANCE.instance(this.mContext, CloudServiceImpl.this.getDbRepository());
            if (iDataSyncInstance.isSync()) {
                return;
            }
            iDataSyncInstance.autoSync();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendStatusChangeBroadcast(Context context) {
        if (context == null) {
            Logger.e("Context is null, can't send status change broadcast");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.zui.notes.AUTO_SYNC_STATUS_CHAGNED");
        context.sendBroadcast(intent);
    }

    /* JADX INFO: compiled from: CloudServiceImpl.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0007R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/zui/notes/sync/backup/CloudServiceImpl$Companion;", "", "()V", "mInstance", "Lcom/zui/notes/sync/backup/ICloudService;", "instance", "dbRepository", "Lcom/zui/notes/data/repository/DbRepository;", "lib_sync_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ICloudService instance(DbRepository dbRepository) {
            Intrinsics.checkNotNullParameter(dbRepository, "dbRepository");
            if (CloudServiceImpl.mInstance == null) {
                synchronized (CloudServiceImpl.class) {
                    if (CloudServiceImpl.mInstance == null) {
                        Companion companion = CloudServiceImpl.INSTANCE;
                        CloudServiceImpl.mInstance = new CloudServiceImpl(dbRepository);
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
            ICloudService iCloudService = CloudServiceImpl.mInstance;
            Intrinsics.checkNotNull(iCloudService);
            return iCloudService;
        }
    }
}
