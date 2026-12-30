package com.blankj.utilcode.util;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes.dex */
final class ThreadUtils$UtilsThreadFactory extends AtomicLong implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AtomicInteger f3152a = new AtomicInteger(1);
    private static final long serialVersionUID = -9209200509960368598L;
    private final String namePrefix;
    private final int priority = 5;
    private final boolean isDaemon = false;

    public ThreadUtils$UtilsThreadFactory(String str) {
        this.namePrefix = str + "-pool-" + f3152a.getAndIncrement() + "-thread-";
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        n nVar = new n(runnable, this.namePrefix + getAndIncrement());
        nVar.setDaemon(this.isDaemon);
        nVar.setUncaughtExceptionHandler(new o());
        nVar.setPriority(this.priority);
        return nVar;
    }
}
