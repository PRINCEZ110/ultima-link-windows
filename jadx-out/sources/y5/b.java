package y5;

import androidx.emoji2.text.u;
import java.io.IOException;
import java.net.ProtocolException;
import okio.r;

/* JADX INFO: loaded from: classes.dex */
public final class b implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f11019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f11021c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f11022d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f11023e;
    public final /* synthetic */ u f;

    public b(u uVar, r rVar, long j2) {
        this.f = uVar;
        if (rVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f11019a = rVar;
        this.f11021c = j2;
    }

    public final void b() {
        this.f11019a.close();
    }

    @Override // okio.r, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f11023e) {
            return;
        }
        this.f11023e = true;
        long j2 = this.f11021c;
        if (j2 != -1 && this.f11022d != j2) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            b();
            d(null);
        } catch (IOException e7) {
            throw d(e7);
        }
    }

    public final IOException d(IOException iOException) {
        if (this.f11020b) {
            return iOException;
        }
        this.f11020b = true;
        return this.f.a(false, true, iOException);
    }

    @Override // okio.r
    public final okio.u e() {
        return this.f11019a.e();
    }

    @Override // okio.r
    public final void f(long j2, okio.d dVar) throws IOException {
        if (this.f11023e) {
            throw new IllegalStateException("closed");
        }
        long j5 = this.f11021c;
        if (j5 == -1 || this.f11022d + j2 <= j5) {
            try {
                this.f11019a.f(j2, dVar);
                this.f11022d += j2;
                return;
            } catch (IOException e7) {
                throw d(e7);
            }
        }
        throw new ProtocolException("expected " + j5 + " bytes but received " + (this.f11022d + j2));
    }

    @Override // okio.r, java.io.Flushable
    public final void flush() throws IOException {
        try {
            m();
        } catch (IOException e7) {
            throw d(e7);
        }
    }

    public final void m() {
        this.f11019a.flush();
    }

    public final String toString() {
        return b.class.getSimpleName() + "(" + this.f11019a.toString() + ")";
    }
}
