package com.zui.notes.main.converter.olddata;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class ThreadExecutor {
    private static final int CORE_POOL_SIZE;
    private static final int CPU_COUNT;
    private static final long KEEP_ALIVE = 10;
    private static final Handler MAIN_HANDLER;
    private static final int MAX_POOL_SIZE;
    private static final ThreadFactory S_THREAD_FACTORY;
    private static final ExecutorService THREAD_POOL_EXECUTOR;

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        CPU_COUNT = iAvailableProcessors;
        int i = iAvailableProcessors + 1;
        CORE_POOL_SIZE = i;
        int i2 = (iAvailableProcessors * 2) + 1;
        MAX_POOL_SIZE = i2;
        ThreadFactory threadFactory = new ThreadFactory() { // from class: com.zui.notes.main.converter.olddata.ThreadExecutor.1
            private final AtomicInteger mCount = new AtomicInteger(1);

            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "IOThread# " + this.mCount.getAndIncrement());
            }
        };
        S_THREAD_FACTORY = threadFactory;
        THREAD_POOL_EXECUTOR = new ThreadPoolExecutor(i, i2, KEEP_ALIVE, TimeUnit.SECONDS, new LinkedBlockingQueue(8), threadFactory);
        MAIN_HANDLER = new Handler(Looper.getMainLooper());
    }

    public static void execute(Runnable runnable) {
        THREAD_POOL_EXECUTOR.execute(runnable);
    }

    public static void runOnUiThread(Runnable runnable) {
        MAIN_HANDLER.post(runnable);
    }
}
