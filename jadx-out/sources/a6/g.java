package a6;

import a3.n;
import androidx.appcompat.widget.d0;
import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import okhttp3.Protocol;
import okhttp3.a0;
import okhttp3.l;
import okhttp3.q;
import okhttp3.u;
import okhttp3.x;
import okhttp3.z;
import okio.m;
import okio.o;
import okio.r;
import okio.s;

/* JADX INFO: loaded from: classes.dex */
public final class g implements z5.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y5.e f210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final okio.f f211c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final okio.e f212d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f213e = 0;
    public long f = 262144;

    public g(u uVar, y5.e eVar, o oVar, m mVar) {
        this.f209a = uVar;
        this.f210b = eVar;
        this.f211c = oVar;
        this.f212d = mVar;
    }

    @Override // z5.b
    public final void a() {
        this.f212d.flush();
    }

    @Override // z5.b
    public final void b(x xVar) {
        Proxy.Type type = this.f210b.f11038c.f9464b.type();
        StringBuilder sb = new StringBuilder();
        sb.append(xVar.f9599b);
        sb.append(' ');
        q qVar = xVar.f9598a;
        if (qVar.f9538a.equals("https") || type != Proxy.Type.HTTP) {
            String str = qVar.f9544h;
            int iIndexOf = str.indexOf(47, qVar.f9538a.length() + 3);
            String strSubstring = str.substring(iIndexOf, w5.c.g(iIndexOf, str, str.length(), "?#"));
            String strE = qVar.e();
            if (strE != null) {
                strSubstring = strSubstring + '?' + strE;
            }
            sb.append(strSubstring);
        } else {
            sb.append(qVar);
        }
        sb.append(" HTTP/1.1");
        k(xVar.f9600c, sb.toString());
    }

    @Override // z5.b
    public final void c() {
        this.f212d.flush();
    }

    @Override // z5.b
    public final void cancel() {
        y5.e eVar = this.f210b;
        if (eVar != null) {
            w5.c.d(eVar.f11039d);
        }
    }

    @Override // z5.b
    public final long d(a0 a0Var) {
        if (!z5.d.b(a0Var)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(a0Var.b("Transfer-Encoding"))) {
            return -1L;
        }
        return z5.d.a(a0Var);
    }

    @Override // z5.b
    public final s e(a0 a0Var) {
        if (!z5.d.b(a0Var)) {
            return i(0L);
        }
        if ("chunked".equalsIgnoreCase(a0Var.b("Transfer-Encoding"))) {
            q qVar = a0Var.f9437a.f9598a;
            if (this.f213e == 4) {
                this.f213e = 5;
                return new c(this, qVar);
            }
            throw new IllegalStateException("state: " + this.f213e);
        }
        long jA = z5.d.a(a0Var);
        if (jA != -1) {
            return i(jA);
        }
        if (this.f213e == 4) {
            this.f213e = 5;
            this.f210b.h();
            return new f(this);
        }
        throw new IllegalStateException("state: " + this.f213e);
    }

    @Override // z5.b
    public final r f(x xVar, long j2) {
        no.nordicsemi.android.support.v18.scanner.b bVar = xVar.f9601d;
        if ("chunked".equalsIgnoreCase(xVar.f9600c.c("Transfer-Encoding"))) {
            if (this.f213e == 1) {
                this.f213e = 2;
                return new b(this);
            }
            throw new IllegalStateException("state: " + this.f213e);
        }
        if (j2 == -1) {
            throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
        }
        if (this.f213e == 1) {
            this.f213e = 2;
            return new e(this);
        }
        throw new IllegalStateException("state: " + this.f213e);
    }

    @Override // z5.b
    public final z g(boolean z4) {
        int i3 = this.f213e;
        if (i3 != 1 && i3 != 3) {
            throw new IllegalStateException("state: " + this.f213e);
        }
        try {
            String strC = this.f211c.C(this.f);
            this.f -= (long) strC.length();
            d0 d0VarE = d0.e(strC);
            int i6 = d0VarE.f754b;
            z zVar = new z();
            zVar.f9607b = (Protocol) d0VarE.f755c;
            zVar.f9608c = i6;
            zVar.f9609d = (String) d0VarE.f756d;
            zVar.f = j().e();
            if (z4 && i6 == 100) {
                return null;
            }
            if (i6 == 100) {
                this.f213e = 3;
                return zVar;
            }
            this.f213e = 4;
            return zVar;
        } catch (EOFException e7) {
            y5.e eVar = this.f210b;
            throw new IOException(n.h("unexpected end of stream on ", eVar != null ? eVar.f11038c.f9463a.f9428a.k() : "unknown"), e7);
        }
    }

    @Override // z5.b
    public final y5.e h() {
        return this.f210b;
    }

    public final d i(long j2) {
        if (this.f213e == 4) {
            this.f213e = 5;
            return new d(this, j2);
        }
        throw new IllegalStateException("state: " + this.f213e);
    }

    public final okhttp3.o j() {
        a2.c cVar = new a2.c(22);
        while (true) {
            String strC = this.f211c.C(this.f);
            this.f -= (long) strC.length();
            if (strC.length() == 0) {
                return new okhttp3.o(cVar);
            }
            l.f9521c.getClass();
            int iIndexOf = strC.indexOf(":", 1);
            if (iIndexOf != -1) {
                cVar.q(strC.substring(0, iIndexOf), strC.substring(iIndexOf + 1));
            } else if (strC.startsWith(":")) {
                cVar.q("", strC.substring(1));
            } else {
                cVar.q("", strC);
            }
        }
    }

    public final void k(okhttp3.o oVar, String str) {
        if (this.f213e != 0) {
            throw new IllegalStateException("state: " + this.f213e);
        }
        okio.e eVar = this.f212d;
        eVar.J(str).J("\r\n");
        int iF = oVar.f();
        for (int i3 = 0; i3 < iF; i3++) {
            eVar.J(oVar.d(i3)).J(": ").J(oVar.g(i3)).J("\r\n");
        }
        eVar.J("\r\n");
        this.f213e = 1;
    }
}
