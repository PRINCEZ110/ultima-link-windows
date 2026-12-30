package okio;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class u {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final t f9670d = new t();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f9671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f9672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f9673c;

    public u a() {
        this.f9671a = false;
        return this;
    }

    public u b() {
        this.f9673c = 0L;
        return this;
    }

    public long c() {
        if (this.f9671a) {
            return this.f9672b;
        }
        throw new IllegalStateException("No deadline");
    }

    public u d(long j2) {
        this.f9671a = true;
        this.f9672b = j2;
        return this;
    }

    public boolean e() {
        return this.f9671a;
    }

    public void f() throws InterruptedIOException {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.f9671a && this.f9672b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public u g(long j2) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (j2 < 0) {
            throw new IllegalArgumentException("timeout < 0: " + j2);
        }
        if (timeUnit == null) {
            throw new IllegalArgumentException("unit == null");
        }
        this.f9673c = timeUnit.toNanos(j2);
        return this;
    }
}
