package com.blankj.utilcode.util;

/* JADX INFO: loaded from: classes.dex */
public final class n extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3195a = 0;

    public /* synthetic */ n(Runnable runnable, String str) {
        super(runnable, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x001c, code lost:
    
        r1.m();
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r3 = this;
            int r0 = r3.f3195a
            switch(r0) {
                case 0: goto L32;
                case 1: goto L22;
                default: goto L5;
            }
        L5:
            java.lang.Class<okio.c> r0 = okio.c.class
            monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L5
            okio.c r1 = okio.c.h()     // Catch: java.lang.Throwable -> L10
            if (r1 != 0) goto L12
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            goto L5
        L10:
            r1 = move-exception
            goto L20
        L12:
            okio.c r2 = okio.c.f9630j     // Catch: java.lang.Throwable -> L10
            if (r1 != r2) goto L1b
            r1 = 0
            okio.c.f9630j = r1     // Catch: java.lang.Throwable -> L10
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            return
        L1b:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            r1.m()     // Catch: java.lang.InterruptedException -> L5
            goto L5
        L20:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L10
            throw r1     // Catch: java.lang.InterruptedException -> L5
        L22:
            r0 = 19
            android.os.Process.setThreadPriority(r0)
            monitor-enter(r3)
        L28:
            r3.wait()     // Catch: java.lang.Throwable -> L2c java.lang.InterruptedException -> L2e
            goto L28
        L2c:
            r0 = move-exception
            goto L30
        L2e:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2c
            return
        L30:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L2c
            throw r0
        L32:
            super.run()     // Catch: java.lang.Throwable -> L36
            goto L3e
        L36:
            r0 = move-exception
            java.lang.String r1 = "ThreadUtils"
            java.lang.String r2 = "Request threw uncaught throwable"
            android.util.Log.e(r1, r2, r0)
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.blankj.utilcode.util.n.run():void");
    }

    public /* synthetic */ n(String str) {
        super(str);
    }

    public /* synthetic */ n(ThreadGroup threadGroup, String str) {
        super(threadGroup, str);
    }
}
