package y5;

import androidx.emoji2.text.u;
import java.io.IOException;
import java.net.ProtocolException;
import okio.s;

/* JADX INFO: loaded from: classes.dex */
public final class c implements s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f11024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f11025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f11026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11028e;
    public final /* synthetic */ u f;

    public c(u uVar, s sVar, long j2) {
        this.f = uVar;
        if (sVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f11024a = sVar;
        this.f11025b = j2;
        if (j2 == 0) {
            d(null);
        }
    }

    public final void b() throws IOException {
        this.f11024a.close();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f11028e) {
            return;
        }
        this.f11028e = true;
        try {
            b();
            d(null);
        } catch (IOException e7) {
            throw d(e7);
        }
    }

    public final IOException d(IOException iOException) {
        if (this.f11027d) {
            return iOException;
        }
        this.f11027d = true;
        return this.f.a(true, false, iOException);
    }

    @Override // okio.s
    public final okio.u e() {
        return this.f11024a.e();
    }

    public final String toString() {
        return c.class.getSimpleName() + "(" + this.f11024a.toString() + ")";
    }

    @Override // okio.s
    public final long y(long j2, okio.d dVar) throws IOException {
        if (this.f11028e) {
            throw new IllegalStateException("closed");
        }
        try {
            long jY = this.f11024a.y(8192L, dVar);
            if (jY == -1) {
                d(null);
                return -1L;
            }
            long j5 = this.f11026c + jY;
            long j6 = this.f11025b;
            if (j6 == -1 || j5 <= j6) {
                this.f11026c = j5;
                if (j5 == j6) {
                    d(null);
                }
                return jY;
            }
            throw new ProtocolException("expected " + j6 + " bytes but received " + j5);
        } catch (IOException e7) {
            throw d(e7);
        }
    }
}
