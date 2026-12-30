package com.umeng.commonsdk.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f8108e = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f8109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f8110b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f8111c;
    private HandlerThread f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f8113g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f8112d = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Handler.Callback f8114h = new Handler.Callback() { // from class: com.umeng.commonsdk.utils.a.1
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            synchronized (a.this) {
                try {
                    if (a.this.f8112d) {
                        return true;
                    }
                    long jElapsedRealtime = a.this.f8111c - SystemClock.elapsedRealtime();
                    if (jElapsedRealtime <= 0) {
                        a.this.c();
                        if (a.this.f != null) {
                            a.this.f.quit();
                        }
                    } else if (jElapsedRealtime < a.this.f8110b) {
                        a.this.f8113g.sendMessageDelayed(a.this.f8113g.obtainMessage(1), jElapsedRealtime);
                    } else {
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        a.this.a(jElapsedRealtime);
                        long jElapsedRealtime3 = (jElapsedRealtime2 + a.this.f8110b) - SystemClock.elapsedRealtime();
                        while (jElapsedRealtime3 < 0) {
                            jElapsedRealtime3 += a.this.f8110b;
                        }
                        a.this.f8113g.sendMessageDelayed(a.this.f8113g.obtainMessage(1), jElapsedRealtime3);
                    }
                    return false;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    public a(long j2, long j5) {
        this.f8109a = j2;
        this.f8110b = j5;
        if (d()) {
            this.f8113g = new Handler(this.f8114h);
            return;
        }
        HandlerThread handlerThread = new HandlerThread("CountDownTimerThread");
        this.f = handlerThread;
        handlerThread.start();
        this.f8113g = new Handler(this.f.getLooper(), this.f8114h);
    }

    public abstract void a(long j2);

    public abstract void c();

    private boolean d() {
        return Looper.getMainLooper().getThread().equals(Thread.currentThread());
    }

    public final synchronized void a() {
        this.f8112d = true;
        this.f8113g.removeMessages(1);
    }

    public final synchronized a b() {
        this.f8112d = false;
        if (this.f8109a <= 0) {
            c();
            return this;
        }
        this.f8111c = SystemClock.elapsedRealtime() + this.f8109a;
        Handler handler = this.f8113g;
        handler.sendMessage(handler.obtainMessage(1));
        return this;
    }
}
