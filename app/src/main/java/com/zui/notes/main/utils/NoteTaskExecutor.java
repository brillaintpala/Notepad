package com.zui.notes.main.utils;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.MessageQueue;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.arch.core.executor.TaskExecutor;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NoteTaskExecutor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\rH\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0017J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0011J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u000e\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u0016\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u000e\u0010\u001c\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u0013J\u000e\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u0013R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/zui/notes/main/utils/NoteTaskExecutor;", "Landroidx/arch/core/executor/TaskExecutor;", "()V", "mMainHandler", "Landroid/os/Handler;", "getMMainHandler", "()Landroid/os/Handler;", "mMainHandler$delegate", "Lkotlin/Lazy;", "sIOThreadExecutor", "Ljava/util/concurrent/Executor;", "createAsync", "looper", "Landroid/os/Looper;", "executeOnDiskIO", "", "runnable", "Ljava/lang/Runnable;", "getIdleHandler", "Landroid/os/MessageQueue$IdleHandler;", "doSomething", "isMainThread", "", "postAtFrontOfQueue", "postDelayed", "delayMillis", "", "postToMainThread", "postWhenQueueIdle", "handler", "removeCallbacks", "removeIdleHandler", "lib_utils_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class NoteTaskExecutor extends TaskExecutor {
    public static final NoteTaskExecutor INSTANCE = new NoteTaskExecutor();
    private static final Executor sIOThreadExecutor = new Executor() { // from class: com.zui.notes.main.utils.NoteTaskExecutor$$ExternalSyntheticLambda1
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            NoteTaskExecutor.m343sIOThreadExecutor$lambda0(runnable);
        }
    };

    /* JADX INFO: renamed from: mMainHandler$delegate, reason: from kotlin metadata */
    private static final Lazy mMainHandler = LazyKt.lazy(new Function0<Handler>() { // from class: com.zui.notes.main.utils.NoteTaskExecutor$mMainHandler$2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            NoteTaskExecutor noteTaskExecutor = NoteTaskExecutor.INSTANCE;
            Looper mainLooper = Looper.getMainLooper();
            Intrinsics.checkNotNullExpressionValue(mainLooper, "getMainLooper()");
            return noteTaskExecutor.createAsync(mainLooper);
        }
    });

    private NoteTaskExecutor() {
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    @Deprecated(message = "有问题 ，使用CoroutinesHelper")
    public void executeOnDiskIO(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        sIOThreadExecutor.execute(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: sIOThreadExecutor$lambda-0, reason: not valid java name */
    public static final void m343sIOThreadExecutor$lambda0(Runnable runnable) {
        ArchTaskExecutor.getInstance().executeOnDiskIO(runnable);
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    public void postToMainThread(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        getMMainHandler().post(runnable);
    }

    public final void postAtFrontOfQueue(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        getMMainHandler().postAtFrontOfQueue(runnable);
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    public boolean isMainThread() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    private final Handler getMMainHandler() {
        return (Handler) mMainHandler.getValue();
    }

    public final void removeCallbacks(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        getMMainHandler().removeCallbacks(runnable);
    }

    public final void postDelayed(Runnable runnable, long delayMillis) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        getMMainHandler().postDelayed(runnable, delayMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Handler createAsync(Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            Handler handlerCreateAsync = Handler.createAsync(looper);
            Intrinsics.checkNotNullExpressionValue(handlerCreateAsync, "createAsync(looper)");
            return handlerCreateAsync;
        }
        if (Build.VERSION.SDK_INT >= 16) {
            try {
                Object objNewInstance = Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, true);
                Intrinsics.checkNotNullExpressionValue(objNewInstance, "Handler::class.java.getD…tance(looper, null, true)");
                return (Handler) objNewInstance;
            } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            } catch (InvocationTargetException unused2) {
                return new Handler(looper);
            }
        }
        return new Handler(looper);
    }

    public final void postWhenQueueIdle(MessageQueue.IdleHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        getMMainHandler().getLooper().getQueue().addIdleHandler(handler);
    }

    public final MessageQueue.IdleHandler getIdleHandler(final Runnable doSomething) {
        Intrinsics.checkNotNullParameter(doSomething, "doSomething");
        return new MessageQueue.IdleHandler() { // from class: com.zui.notes.main.utils.NoteTaskExecutor$$ExternalSyntheticLambda0
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                return NoteTaskExecutor.m342getIdleHandler$lambda1(doSomething);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getIdleHandler$lambda-1, reason: not valid java name */
    public static final boolean m342getIdleHandler$lambda1(Runnable doSomething) {
        Intrinsics.checkNotNullParameter(doSomething, "$doSomething");
        doSomething.run();
        return false;
    }

    public final void removeIdleHandler(MessageQueue.IdleHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        getMMainHandler().getLooper().getQueue().removeIdleHandler(handler);
    }
}
