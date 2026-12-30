package com.umeng.analytics.pro;

import com.umeng.commonsdk.debug.UMRTLog;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class av {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f7035a = "UMExecutor";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile ScheduledThreadPoolExecutor f7036b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ThreadFactory f7037c = new ThreadFactory() { // from class: com.umeng.analytics.pro.av.1

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f7038a = new AtomicInteger(0);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ccg-" + this.f7038a.incrementAndGet());
        }
    };

    private static ScheduledThreadPoolExecutor a() {
        if (f7036b == null) {
            synchronized (av.class) {
                try {
                    if (f7036b == null) {
                        f7036b = new ScheduledThreadPoolExecutor(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors(), 4)), f7037c);
                        f7036b.setKeepAliveTime(3L, TimeUnit.SECONDS);
                        f7036b.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f7036b;
    }

    public static void a(Runnable runnable, long j2, TimeUnit timeUnit) {
        try {
            a().schedule(runnable, j2, timeUnit);
        } catch (Throwable th) {
            UMRTLog.e(UMRTLog.RTLOG_TAG, "schedule error:" + th.getMessage());
        }
    }
}
