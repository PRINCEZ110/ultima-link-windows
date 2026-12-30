package com.blankj.utilcode.util;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        System.out.println(th);
    }
}
