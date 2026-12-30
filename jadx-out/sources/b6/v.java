package b6;

import java.io.IOException;
import java.util.ArrayDeque;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f2777a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2779c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final o f2780d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayDeque f2781e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t f2782g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final s f2783h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final u f2784i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final u f2785j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ErrorCode f2786k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public IOException f2787l;

    public v(int i3, o oVar, boolean z4, boolean z6, okhttp3.o oVar2) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.f2781e = arrayDeque;
        int i6 = 0;
        this.f2784i = new u(i6, this);
        this.f2785j = new u(i6, this);
        if (oVar == null) {
            throw new NullPointerException("connection == null");
        }
        this.f2779c = i3;
        this.f2780d = oVar;
        this.f2778b = oVar.f2744r.c();
        t tVar = new t(this, oVar.f2743q.c());
        this.f2782g = tVar;
        s sVar = new s(this);
        this.f2783h = sVar;
        tVar.f2774e = z6;
        sVar.f2768c = z4;
        if (oVar2 != null) {
            arrayDeque.add(oVar2);
        }
        if (g() && oVar2 != null) {
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
        }
        if (!g() && oVar2 == null) {
            throw new IllegalStateException("remotely-initiated streams should have headers");
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x001a  */
    public final void a() {
        boolean z4;
        boolean zH;
        synchronized (this) {
            try {
                t tVar = this.f2782g;
                if (tVar.f2774e || !tVar.f2773d) {
                    z4 = false;
                } else {
                    s sVar = this.f2783h;
                    if (sVar.f2768c || sVar.f2767b) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                }
                zH = h();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z4) {
            c(ErrorCode.CANCEL, null);
        } else {
            if (zH) {
                return;
            }
            this.f2780d.t(this.f2779c);
        }
    }

    public final void b() throws IOException {
        s sVar = this.f2783h;
        if (sVar.f2767b) {
            throw new IOException("stream closed");
        }
        if (sVar.f2768c) {
            throw new IOException("stream finished");
        }
        if (this.f2786k != null) {
            IOException iOException = this.f2787l;
            if (iOException == null) {
                throw new StreamResetException(this.f2786k);
            }
        }
    }

    public final void c(ErrorCode errorCode, IOException iOException) {
        if (d(errorCode, iOException)) {
            this.f2780d.f2746t.x(this.f2779c, errorCode);
        }
    }

    public final boolean d(ErrorCode errorCode, IOException iOException) {
        synchronized (this) {
            try {
                if (this.f2786k != null) {
                    return false;
                }
                if (this.f2782g.f2774e && this.f2783h.f2768c) {
                    return false;
                }
                this.f2786k = errorCode;
                this.f2787l = iOException;
                notifyAll();
                this.f2780d.t(this.f2779c);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(ErrorCode errorCode) {
        if (d(errorCode, null)) {
            this.f2780d.H(this.f2779c, errorCode);
        }
    }

    public final s f() {
        synchronized (this) {
            try {
                if (!this.f && !g()) {
                    throw new IllegalStateException("reply before requesting the sink");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f2783h;
    }

    public final boolean g() {
        return this.f2780d.f2729a == ((this.f2779c & 1) == 1);
    }

    public final synchronized boolean h() {
        try {
            if (this.f2786k != null) {
                return false;
            }
            t tVar = this.f2782g;
            if (tVar.f2774e || tVar.f2773d) {
                s sVar = this.f2783h;
                if ((sVar.f2768c || sVar.f2767b) && this.f) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void i(okhttp3.o oVar, boolean z4) {
        boolean zH;
        synchronized (this) {
            try {
                if (this.f && z4) {
                    this.f2782g.getClass();
                } else {
                    this.f = true;
                    this.f2781e.add(oVar);
                }
                if (z4) {
                    this.f2782g.f2774e = true;
                }
                zH = h();
                notifyAll();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (zH) {
            return;
        }
        this.f2780d.t(this.f2779c);
    }
}
