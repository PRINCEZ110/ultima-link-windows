package a6;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import okhttp3.q;

/* JADX INFO: loaded from: classes.dex */
public final class c extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final q f200d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f201e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f202g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(g gVar, q qVar) {
        super(gVar);
        this.f202g = gVar;
        this.f201e = -1L;
        this.f = true;
        this.f200d = qVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean zP;
        if (this.f195b) {
            return;
        }
        if (this.f) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            try {
                zP = w5.c.p(this, 100);
            } catch (IOException unused) {
                zP = false;
            }
            if (!zP) {
                this.f202g.f210b.h();
                b();
            }
        }
        this.f195b = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        if (r7.f == false) goto L28;
     */
    @Override // a6.a, okio.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long y(long r8, okio.d r10) throws java.io.IOException {
        /*
            r7 = this;
            a6.g r8 = r7.f202g
            okio.f r9 = r8.f211c
            boolean r0 = r7.f195b
            if (r0 != 0) goto Lb3
            boolean r0 = r7.f
            r1 = -1
            if (r0 != 0) goto Lf
            goto L66
        Lf:
            long r3 = r7.f201e
            r5 = 0
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 == 0) goto L1b
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L67
        L1b:
            java.lang.String r0 = "expected chunk size and optional extensions but was \""
            int r3 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r3 == 0) goto L24
            r9.u()
        L24:
            long r3 = r9.N()     // Catch: java.lang.NumberFormatException -> L47
            r7.f201e = r3     // Catch: java.lang.NumberFormatException -> L47
            java.lang.String r9 = r9.u()     // Catch: java.lang.NumberFormatException -> L47
            java.lang.String r9 = r9.trim()     // Catch: java.lang.NumberFormatException -> L47
            long r3 = r7.f201e     // Catch: java.lang.NumberFormatException -> L47
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 < 0) goto L8d
            boolean r3 = r9.isEmpty()     // Catch: java.lang.NumberFormatException -> L47
            if (r3 != 0) goto L49
            java.lang.String r3 = ";"
            boolean r3 = r9.startsWith(r3)     // Catch: java.lang.NumberFormatException -> L47
            if (r3 == 0) goto L8d
            goto L49
        L47:
            r8 = move-exception
            goto La9
        L49:
            long r3 = r7.f201e
            int r9 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r9 != 0) goto L62
            r9 = 0
            r7.f = r9
            okhttp3.o r9 = r8.j()
            okhttp3.u r0 = r8.f209a
            okhttp3.l r0 = r0.f9576h
            okhttp3.q r3 = r7.f200d
            z5.d.d(r0, r3, r9)
            r7.b()
        L62:
            boolean r9 = r7.f
            if (r9 != 0) goto L67
        L66:
            return r1
        L67:
            long r3 = r7.f201e
            r5 = 8192(0x2000, double:4.0474E-320)
            long r3 = java.lang.Math.min(r5, r3)
            long r9 = super.y(r3, r10)
            int r0 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r0 == 0) goto L7d
            long r0 = r7.f201e
            long r0 = r0 - r9
            r7.f201e = r0
            return r9
        L7d:
            y5.e r8 = r8.f210b
            r8.h()
            java.net.ProtocolException r8 = new java.net.ProtocolException
            java.lang.String r9 = "unexpected end of stream"
            r8.<init>(r9)
            r7.b()
            throw r8
        L8d:
            java.net.ProtocolException r8 = new java.net.ProtocolException     // Catch: java.lang.NumberFormatException -> L47
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> L47
            r10.<init>(r0)     // Catch: java.lang.NumberFormatException -> L47
            long r0 = r7.f201e     // Catch: java.lang.NumberFormatException -> L47
            r10.append(r0)     // Catch: java.lang.NumberFormatException -> L47
            r10.append(r9)     // Catch: java.lang.NumberFormatException -> L47
            java.lang.String r9 = "\""
            r10.append(r9)     // Catch: java.lang.NumberFormatException -> L47
            java.lang.String r9 = r10.toString()     // Catch: java.lang.NumberFormatException -> L47
            r8.<init>(r9)     // Catch: java.lang.NumberFormatException -> L47
            throw r8     // Catch: java.lang.NumberFormatException -> L47
        La9:
            java.net.ProtocolException r9 = new java.net.ProtocolException
            java.lang.String r8 = r8.getMessage()
            r9.<init>(r8)
            throw r9
        Lb3:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "closed"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: a6.c.y(long, okio.d):long");
    }
}
