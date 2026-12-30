package okio;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public final class m implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f9654a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f9655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f9656c;

    public m(r rVar) {
        this.f9655b = rVar;
    }

    @Override // okio.e
    public final e J(String str) {
        if (this.f9656c) {
            throw new IllegalStateException("closed");
        }
        this.f9654a.V(0, str.length(), str);
        b();
        return this;
    }

    @Override // okio.e
    public final e a(long j2) {
        if (this.f9656c) {
            throw new IllegalStateException("closed");
        }
        this.f9654a.S(j2);
        b();
        return this;
    }

    public final e b() {
        if (this.f9656c) {
            throw new IllegalStateException("closed");
        }
        d dVar = this.f9654a;
        long j2 = dVar.f9635b;
        if (j2 == 0) {
            j2 = 0;
        } else {
            p pVar = dVar.f9634a.f9666g;
            int i3 = pVar.f9663c;
            if (i3 < 8192 && pVar.f9665e) {
                j2 -= (long) (i3 - pVar.f9662b);
            }
        }
        if (j2 > 0) {
            this.f9655b.f(j2, dVar);
        }
        return this;
    }

    @Override // okio.r, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        r rVar = this.f9655b;
        if (this.f9656c) {
            return;
        }
        d dVar = this.f9654a;
        long j2 = dVar.f9635b;
        if (j2 > 0) {
            rVar.f(j2, dVar);
        }
        th = null;
        try {
            rVar.close();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        this.f9656c = true;
        if (th == null) {
            return;
        }
        Charset charset = v.f9674a;
        throw th;
    }

    @Override // okio.r
    public final u e() {
        return this.f9655b.e();
    }

    @Override // okio.r
    public final void f(long j2, d dVar) {
        if (this.f9656c) {
            throw new IllegalStateException("closed");
        }
        this.f9654a.f(j2, dVar);
        b();
    }

    @Override // okio.e, okio.r, java.io.Flushable
    public final void flush() {
        if (this.f9656c) {
            throw new IllegalStateException("closed");
        }
        d dVar = this.f9654a;
        long j2 = dVar.f9635b;
        r rVar = this.f9655b;
        if (j2 > 0) {
            rVar.f(j2, dVar);
        }
        rVar.flush();
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.f9656c;
    }

    public final String toString() {
        return "buffer(" + this.f9655b + ")";
    }

    @Override // okio.e
    public final e write(byte[] bArr) {
        if (this.f9656c) {
            throw new IllegalStateException("closed");
        }
        if (bArr == null) {
            throw new IllegalArgumentException("source == null");
        }
        this.f9654a.P(bArr.length, bArr);
        b();
        return this;
    }

    @Override // okio.e
    public final e writeByte(int i3) {
        if (this.f9656c) {
            throw new IllegalStateException("closed");
        }
        this.f9654a.R(i3);
        b();
        return this;
    }

    @Override // okio.e
    public final e writeInt(int i3) {
        if (this.f9656c) {
            throw new IllegalStateException("closed");
        }
        this.f9654a.T(i3);
        b();
        return this;
    }

    @Override // okio.e
    public final e writeShort(int i3) {
        if (this.f9656c) {
            throw new IllegalStateException("closed");
        }
        this.f9654a.U(i3);
        b();
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        if (!this.f9656c) {
            int iWrite = this.f9654a.write(byteBuffer);
            b();
            return iWrite;
        }
        throw new IllegalStateException("closed");
    }
}
