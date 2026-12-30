package b6;

import androidx.exifinterface.media.ExifInterface;
import java.io.Closeable;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.http2.ErrorCode;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Closeable {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final ThreadPoolExecutor f2728w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f2730b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2733e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2734g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ScheduledThreadPoolExecutor f2735h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ThreadPoolExecutor f2736i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final z f2737j;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f2742p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final androidx.appcompat.app.i f2743q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final androidx.appcompat.app.i f2744r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Socket f2745s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final w f2746t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final n f2747u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final LinkedHashSet f2748v;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f2731c = new LinkedHashMap();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f2738k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f2739l = 0;
    public long m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f2740n = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f2741o = 0;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SynchronousQueue synchronousQueue = new SynchronousQueue();
        byte[] bArr = w5.c.f10743a;
        f2728w = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new w5.b("OkHttp Http2Connection", true));
    }

    public o(a3.q qVar) {
        androidx.appcompat.app.i iVar = new androidx.appcompat.app.i();
        this.f2743q = iVar;
        androidx.appcompat.app.i iVar2 = new androidx.appcompat.app.i();
        this.f2744r = iVar2;
        this.f2748v = new LinkedHashSet();
        this.f2737j = z.f2801a;
        boolean z4 = qVar.f137a;
        this.f2729a = z4;
        this.f2730b = (l) qVar.f;
        boolean z6 = true;
        int i3 = z4 ? 1 : 2;
        this.f = i3;
        if (z4) {
            this.f = i3 + 2;
        }
        if (z4) {
            iVar.d(7, 16777216);
        }
        String str = (String) qVar.f139c;
        this.f2732d = str;
        byte[] bArr = w5.c.f10743a;
        Locale locale = Locale.US;
        this.f2735h = new ScheduledThreadPoolExecutor(1, new w5.b(a3.n.i("OkHttp ", str, " Writer"), false));
        this.f2736i = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new w5.b(a3.n.i("OkHttp ", str, " Push Observer"), z6));
        iVar2.d(7, ExifInterface.COLOR_SPACE_UNCALIBRATED);
        iVar2.d(5, 16384);
        this.f2742p = iVar2.c();
        this.f2745s = (Socket) qVar.f138b;
        this.f2746t = new w((okio.m) qVar.f141e, z4);
        this.f2747u = new n(this, new r((okio.o) qVar.f140d, z4));
    }

    public final void A(int i3, boolean z4, okio.d dVar, long j2) {
        long j5;
        int iMin;
        long j6;
        if (j2 == 0) {
            this.f2746t.d(z4, i3, dVar, 0);
            return;
        }
        while (j2 > 0) {
            synchronized (this) {
                while (true) {
                    try {
                        try {
                            j5 = this.f2742p;
                            if (j5 <= 0) {
                                if (!this.f2731c.containsKey(Integer.valueOf(i3))) {
                                    throw new IOException("stream closed");
                                }
                                wait();
                            }
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    throw th;
                }
                iMin = Math.min((int) Math.min(j2, j5), this.f2746t.f2792d);
                j6 = iMin;
                this.f2742p -= j6;
            }
            j2 -= j6;
            this.f2746t.d(z4 && j2 == 0, i3, dVar, iMin);
        }
    }

    public final void H(int i3, ErrorCode errorCode) {
        try {
            this.f2735h.execute(new f(this, new Object[]{this.f2732d, Integer.valueOf(i3)}, i3, errorCode));
        } catch (RejectedExecutionException unused) {
        }
    }

    public final void K(int i3, long j2) {
        try {
            this.f2735h.execute(new g(this, new Object[]{this.f2732d, Integer.valueOf(i3)}, i3, j2));
        } catch (RejectedExecutionException unused) {
        }
    }

    public final void b(ErrorCode errorCode, ErrorCode errorCode2, IOException iOException) {
        v[] vVarArr;
        try {
            x(errorCode);
        } catch (IOException unused) {
        }
        synchronized (this) {
            try {
                if (this.f2731c.isEmpty()) {
                    vVarArr = null;
                } else {
                    vVarArr = (v[]) this.f2731c.values().toArray(new v[this.f2731c.size()]);
                    this.f2731c.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (vVarArr != null) {
            for (v vVar : vVarArr) {
                try {
                    vVar.c(errorCode2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.f2746t.close();
        } catch (IOException unused3) {
        }
        try {
            this.f2745s.close();
        } catch (IOException unused4) {
        }
        this.f2735h.shutdown();
        this.f2736i.shutdown();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        b(ErrorCode.NO_ERROR, ErrorCode.CANCEL, null);
    }

    public final void d(IOException iOException) {
        ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
        b(errorCode, errorCode, iOException);
    }

    public final void flush() {
        this.f2746t.flush();
    }

    public final synchronized v m(int i3) {
        return (v) this.f2731c.get(Integer.valueOf(i3));
    }

    public final synchronized int n() {
        androidx.appcompat.app.i iVar;
        iVar = this.f2744r;
        return (iVar.f361a & 16) != 0 ? ((int[]) iVar.f362b)[4] : Integer.MAX_VALUE;
    }

    public final synchronized void q(w5.a aVar) {
        if (!this.f2734g) {
            this.f2736i.execute(aVar);
        }
    }

    public final synchronized v t(int i3) {
        v vVar;
        vVar = (v) this.f2731c.remove(Integer.valueOf(i3));
        notifyAll();
        return vVar;
    }

    public final void x(ErrorCode errorCode) {
        synchronized (this.f2746t) {
            synchronized (this) {
                if (this.f2734g) {
                    return;
                }
                this.f2734g = true;
                this.f2746t.n(this.f2733e, errorCode, w5.c.f10743a);
            }
        }
    }

    public final synchronized void z(long j2) {
        long j5 = this.f2741o + j2;
        this.f2741o = j5;
        if (j5 >= this.f2743q.c() / 2) {
            K(0, this.f2741o);
            this.f2741o = 0L;
        }
    }
}
