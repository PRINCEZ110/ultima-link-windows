package y5;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.concurrent.TimeUnit;
import okhttp3.l;
import okhttp3.u;
import okhttp3.w;
import okhttp3.x;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f11064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f11065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w f11066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f11067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b6.u f11068e;
    public Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public x f11069g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d f11070h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f11071i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public androidx.emoji2.text.u f11072j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f11073k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f11074l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f11075n;

    public i(u uVar, w wVar) {
        b6.u uVar2 = new b6.u(2, this);
        this.f11068e = uVar2;
        this.f11064a = uVar;
        l lVar = l.f9521c;
        a2.b bVar = uVar.f9583p;
        lVar.getClass();
        this.f11065b = (f) bVar.f65b;
        this.f11066c = wVar;
        uVar.f.getClass();
        this.f11067d = l.f9520b;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        uVar2.g(0);
    }

    public final void a() {
        androidx.emoji2.text.u uVar;
        e eVar;
        synchronized (this.f11065b) {
            try {
                this.m = true;
                uVar = this.f11072j;
                d dVar = this.f11070h;
                if (dVar == null || (eVar = dVar.f11034g) == null) {
                    eVar = this.f11071i;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (uVar != null) {
            ((z5.b) uVar.f1628d).cancel();
        } else if (eVar != null) {
            w5.c.d(eVar.f11039d);
        }
    }

    public final void b() {
        synchronized (this.f11065b) {
            try {
                if (this.f11075n) {
                    throw new IllegalStateException();
                }
                this.f11072j = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final IOException c(androidx.emoji2.text.u uVar, boolean z4, boolean z6, IOException iOException) {
        boolean z7;
        synchronized (this.f11065b) {
            try {
                androidx.emoji2.text.u uVar2 = this.f11072j;
                if (uVar != uVar2) {
                    return iOException;
                }
                boolean z8 = true;
                if (z4) {
                    z7 = !this.f11073k;
                    this.f11073k = true;
                } else {
                    z7 = false;
                }
                if (z6) {
                    if (!this.f11074l) {
                        z7 = true;
                    }
                    this.f11074l = true;
                }
                if (this.f11073k && this.f11074l && z7) {
                    ((z5.b) uVar2.f1628d).h().m++;
                    this.f11072j = null;
                } else {
                    z8 = false;
                }
                return z8 ? e(iOException, false) : iOException;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean d() {
        boolean z4;
        synchronized (this.f11065b) {
            z4 = this.m;
        }
        return z4;
    }

    public final IOException e(IOException iOException, boolean z4) {
        e eVar;
        Socket socketG;
        boolean z6;
        synchronized (this.f11065b) {
            if (z4) {
                try {
                    if (this.f11072j != null) {
                        throw new IllegalStateException("cannot release connection while it is in use");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            eVar = this.f11071i;
            socketG = (eVar != null && this.f11072j == null && (z4 || this.f11075n)) ? g() : null;
            if (this.f11071i != null) {
                eVar = null;
            }
            z6 = this.f11075n && this.f11072j == null;
        }
        w5.c.d(socketG);
        if (eVar != null) {
            this.f11067d.getClass();
        }
        if (z6) {
            boolean z7 = iOException != null;
            if (this.f11068e.k()) {
                InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
                if (iOException != null) {
                    interruptedIOException.initCause(iOException);
                }
                iOException = interruptedIOException;
            }
            if (z7) {
                this.f11067d.getClass();
                return iOException;
            }
            this.f11067d.getClass();
        }
        return iOException;
    }

    public final IOException f(IOException iOException) {
        synchronized (this.f11065b) {
            this.f11075n = true;
        }
        return e(iOException, false);
    }

    public final Socket g() {
        int size = this.f11071i.f11049p.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            }
            if (((Reference) this.f11071i.f11049p.get(i3)).get() == this) {
                break;
            }
            i3++;
        }
        if (i3 == -1) {
            throw new IllegalStateException();
        }
        e eVar = this.f11071i;
        eVar.f11049p.remove(i3);
        this.f11071i = null;
        if (!eVar.f11049p.isEmpty()) {
            return null;
        }
        eVar.f11050q = System.nanoTime();
        f fVar = this.f11065b;
        fVar.getClass();
        if (eVar.f11045k || fVar.f11052a == 0) {
            fVar.f11055d.remove(eVar);
            return eVar.f11040e;
        }
        fVar.notifyAll();
        return null;
    }
}
