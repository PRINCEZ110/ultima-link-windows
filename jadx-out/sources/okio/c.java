package okio;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class c extends u {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final long f9628h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f9629i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static c f9630j;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9631e;
    public c f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f9632g;

    static {
        long millis = TimeUnit.SECONDS.toMillis(60L);
        f9628h = millis;
        f9629i = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public static c h() throws InterruptedException {
        c cVar = f9630j.f;
        if (cVar == null) {
            long jNanoTime = System.nanoTime();
            c.class.wait(f9628h);
            if (f9630j.f != null || System.nanoTime() - jNanoTime < f9629i) {
                return null;
            }
            return f9630j;
        }
        long jNanoTime2 = cVar.f9632g - System.nanoTime();
        if (jNanoTime2 > 0) {
            long j2 = jNanoTime2 / 1000000;
            c.class.wait(j2, (int) (jNanoTime2 - (1000000 * j2)));
            return null;
        }
        f9630j.f = cVar.f;
        cVar.f = null;
        return cVar;
    }

    public final void i() {
        c cVar;
        if (this.f9631e) {
            throw new IllegalStateException("Unbalanced enter/exit");
        }
        long j2 = this.f9673c;
        boolean z4 = this.f9671a;
        if (j2 != 0 || z4) {
            this.f9631e = true;
            synchronized (c.class) {
                try {
                    if (f9630j == null) {
                        f9630j = new c();
                        com.blankj.utilcode.util.n nVar = new com.blankj.utilcode.util.n("Okio Watchdog");
                        nVar.setDaemon(true);
                        nVar.start();
                    }
                    long jNanoTime = System.nanoTime();
                    if (j2 != 0 && z4) {
                        this.f9632g = Math.min(j2, c() - jNanoTime) + jNanoTime;
                    } else if (j2 != 0) {
                        this.f9632g = j2 + jNanoTime;
                    } else {
                        if (!z4) {
                            throw new AssertionError();
                        }
                        this.f9632g = c();
                    }
                    long j5 = this.f9632g - jNanoTime;
                    c cVar2 = f9630j;
                    while (true) {
                        cVar = cVar2.f;
                        if (cVar == null || j5 < cVar.f9632g - jNanoTime) {
                            break;
                            break;
                        }
                        cVar2 = cVar;
                    }
                    this.f = cVar;
                    cVar2.f = this;
                    if (cVar2 == f9630j) {
                        c.class.notify();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void j(boolean z4) throws IOException {
        if (k() && z4) {
            throw l(null);
        }
    }

    public final boolean k() {
        if (!this.f9631e) {
            return false;
        }
        this.f9631e = false;
        synchronized (c.class) {
            c cVar = f9630j;
            while (cVar != null) {
                c cVar2 = cVar.f;
                if (cVar2 == this) {
                    cVar.f = this.f;
                    this.f = null;
                    return false;
                }
                cVar = cVar2;
            }
            return true;
        }
    }

    public IOException l(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public void m() {
    }
}
