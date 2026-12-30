package com.blankj.utilcode.util;

import android.util.Log;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class m extends ThreadPoolExecutor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f3193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ThreadUtils$LinkedBlockingQueue4Util f3194b;

    public m(int i3, int i6, long j2, TimeUnit timeUnit, ThreadUtils$LinkedBlockingQueue4Util threadUtils$LinkedBlockingQueue4Util, ThreadFactory threadFactory) {
        super(i3, i6, j2, timeUnit, threadUtils$LinkedBlockingQueue4Util, threadFactory);
        this.f3193a = new AtomicInteger();
        threadUtils$LinkedBlockingQueue4Util.mPool = this;
        this.f3194b = threadUtils$LinkedBlockingQueue4Util;
    }

    public static m a() {
        return new m(0, 128, 60L, TimeUnit.SECONDS, new ThreadUtils$LinkedBlockingQueue4Util(0), new ThreadUtils$UtilsThreadFactory("cached"));
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void afterExecute(Runnable runnable, Throwable th) {
        this.f3193a.decrementAndGet();
        super.afterExecute(runnable, th);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (isShutdown()) {
            return;
        }
        AtomicInteger atomicInteger = this.f3193a;
        atomicInteger.incrementAndGet();
        try {
            super.execute(runnable);
        } catch (RejectedExecutionException unused) {
            Log.e("ThreadUtils", "This will not happen!");
            this.f3194b.offer(runnable);
        } catch (Throwable unused2) {
            atomicInteger.decrementAndGet();
        }
    }
}
