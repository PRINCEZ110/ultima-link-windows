package com.tencent.bugly.proguard;

import android.annotation.TargetApi;
import android.view.Choreographer;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
@TargetApi(16)
public final class aa implements Choreographer.FrameCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f6620a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f6621b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static long f6622c;

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        f6620a = System.currentTimeMillis();
        long j5 = f6621b;
        if (j5 == 0) {
            f6621b = j2;
            Choreographer.getInstance().postFrameCallback(this);
            return;
        }
        f6622c = j2;
        long j6 = (j2 - j5) / 1000000;
        long jConvert = TimeUnit.MILLISECONDS.convert(j2 - j5, TimeUnit.NANOSECONDS);
        long jRound = Math.round(16.6f);
        int i3 = jConvert > jRound ? (int) (jConvert / jRound) : 0;
        if (j6 >= z.f6870a) {
            w.a("currentFrameTimeNanos - lastFrameTimeNanos = " + j6, new Object[0]);
            w.a("Skipped " + i3 + " frames! ", new Object[0]);
        }
        f6621b = f6622c;
        Choreographer.getInstance().postFrameCallback(this);
    }
}
