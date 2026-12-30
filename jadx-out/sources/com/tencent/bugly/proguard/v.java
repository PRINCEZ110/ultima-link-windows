package com.tencent.bugly.proguard;

import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static v f6839a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ScheduledExecutorService f6840b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ThreadPoolExecutor f6841c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ThreadPoolExecutor f6842d;

    public v() {
        this.f6840b = null;
        this.f6841c = null;
        this.f6842d = null;
        ThreadFactory threadFactory = new ThreadFactory(this) { // from class: com.tencent.bugly.proguard.v.1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                Thread thread = new Thread(runnable);
                thread.setName("BUGLY_THREAD");
                return thread;
            }
        };
        this.f6840b = Executors.newScheduledThreadPool(3, threadFactory);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.f6841c = new ThreadPoolExecutor(1, 1, 0L, timeUnit, new LinkedBlockingQueue(100), threadFactory);
        this.f6842d = new ThreadPoolExecutor(2, Integer.MAX_VALUE, 10L, timeUnit, new LinkedBlockingQueue(), threadFactory);
        ScheduledExecutorService scheduledExecutorService = this.f6840b;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            w.d("ScheduledExecutorService is not valiable!", new Object[0]);
        }
        ThreadPoolExecutor threadPoolExecutor = this.f6841c;
        if (threadPoolExecutor == null || threadPoolExecutor.isShutdown()) {
            w.d("QueueExecutorService is not valiable!", new Object[0]);
        }
        ThreadPoolExecutor threadPoolExecutor2 = this.f6842d;
        if (threadPoolExecutor2 == null || threadPoolExecutor2.isShutdown()) {
            w.d("ploadExecutorService is not valiable!", new Object[0]);
        }
    }

    public static synchronized v a() {
        try {
            if (f6839a == null) {
                f6839a = new v();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f6839a;
    }

    public final synchronized boolean b(Runnable runnable) {
        if (!c()) {
            w.d("async handler was closed , should not post task!", new Object[0]);
            return false;
        }
        if (runnable == null) {
            w.d("async task == null", new Object[0]);
            return false;
        }
        w.c("normal task %s", runnable.getClass().getName());
        try {
            this.f6840b.execute(runnable);
            return true;
        } catch (Throwable th) {
            if (com.tencent.bugly.b.f6351b) {
                th.printStackTrace();
            }
            return false;
        }
    }

    public final synchronized boolean c(Runnable runnable) {
        if (!c()) {
            if (com.tencent.bugly.b.f6351b) {
                Log.w(w.f6843a, "queue handler was closed , should not post task!");
            }
            return false;
        }
        if (runnable == null) {
            if (com.tencent.bugly.b.f6351b) {
                Log.w(w.f6843a, "queue task is null");
            }
            return false;
        }
        try {
            this.f6842d.submit(runnable);
            return true;
        } catch (Throwable th) {
            if (com.tencent.bugly.b.f6351b) {
                th.printStackTrace();
            }
            return false;
        }
    }

    public final synchronized boolean a(Runnable runnable) {
        if (!c()) {
            if (com.tencent.bugly.b.f6351b) {
                Log.w(w.f6843a, "queue handler was closed , should not post task!");
            }
            return false;
        }
        if (runnable == null) {
            if (com.tencent.bugly.b.f6351b) {
                Log.w(w.f6843a, "queue task is null");
            }
            return false;
        }
        try {
            this.f6841c.submit(runnable);
            return true;
        } catch (Throwable th) {
            if (com.tencent.bugly.b.f6351b) {
                th.printStackTrace();
            }
            return false;
        }
    }

    public final synchronized void b() {
        try {
            ScheduledExecutorService scheduledExecutorService = this.f6840b;
            if (scheduledExecutorService != null && !scheduledExecutorService.isShutdown()) {
                w.c("close async handler", new Object[0]);
                this.f6840b.shutdownNow();
            }
            ThreadPoolExecutor threadPoolExecutor = this.f6841c;
            if (threadPoolExecutor != null && !threadPoolExecutor.isShutdown()) {
                w.c("close async queue handler", new Object[0]);
                this.f6841c.shutdownNow();
            }
            ThreadPoolExecutor threadPoolExecutor2 = this.f6842d;
            if (threadPoolExecutor2 != null && !threadPoolExecutor2.isShutdown()) {
                w.c("close async upload handler", new Object[0]);
                this.f6842d.shutdownNow();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized boolean c() {
        ThreadPoolExecutor threadPoolExecutor;
        ThreadPoolExecutor threadPoolExecutor2;
        ScheduledExecutorService scheduledExecutorService = this.f6840b;
        return (scheduledExecutorService == null || scheduledExecutorService.isShutdown() || (threadPoolExecutor = this.f6841c) == null || threadPoolExecutor.isShutdown() || (threadPoolExecutor2 = this.f6842d) == null || threadPoolExecutor2.isShutdown()) ? false : true;
    }

    public final synchronized boolean a(Runnable runnable, long j2) {
        if (!c()) {
            w.d("async handler was closed , should not post task!", new Object[0]);
            return false;
        }
        if (runnable == null) {
            w.d("async task == null", new Object[0]);
            return false;
        }
        if (j2 <= 0) {
            j2 = 0;
        }
        w.c("delay %d task %s", Long.valueOf(j2), runnable.getClass().getName());
        try {
            this.f6840b.schedule(runnable, j2, TimeUnit.MILLISECONDS);
            return true;
        } catch (Throwable th) {
            if (com.tencent.bugly.b.f6351b) {
                th.printStackTrace();
            }
            return false;
        }
    }
}
