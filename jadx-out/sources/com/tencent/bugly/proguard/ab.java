package com.tencent.bugly.proguard;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes.dex */
public final class ab {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static a f6623a = new a("loop");

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f6624a;

        public a(String str) {
            this.f6624a = null;
            HandlerThread handlerThread = new HandlerThread(a3.n.h("BuglyBlockThread_", str));
            handlerThread.start();
            this.f6624a = new Handler(handlerThread.getLooper());
        }

        public final Handler a() {
            return this.f6624a;
        }
    }

    public static Handler a() {
        return f6623a.a();
    }
}
