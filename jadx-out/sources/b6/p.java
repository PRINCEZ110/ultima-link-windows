package b6;

import androidx.appcompat.widget.d0;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okhttp3.Protocol;
import okhttp3.a0;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class p implements z5.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List f2749g = w5.c.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final List f2750h = w5.c.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z5.e f2751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y5.e f2752b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f2753c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile v f2754d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Protocol f2755e;
    public volatile boolean f;

    public p(okhttp3.u uVar, y5.e eVar, z5.e eVar2, o oVar) {
        this.f2752b = eVar;
        this.f2751a = eVar2;
        this.f2753c = oVar;
        List list = uVar.f9571b;
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        this.f2755e = list.contains(protocol) ? protocol : Protocol.HTTP_2;
    }

    @Override // z5.b
    public final void a() {
        this.f2754d.f().close();
    }

    @Override // z5.b
    public final void b(okhttp3.x xVar) throws IOException {
        int i3;
        v vVar;
        boolean z4;
        if (this.f2754d != null) {
            return;
        }
        boolean z6 = xVar.f9601d != null;
        okhttp3.o oVar = xVar.f9600c;
        ArrayList arrayList = new ArrayList(oVar.f() + 4);
        arrayList.add(new a(a.f, xVar.f9599b));
        ByteString byteString = a.f2679g;
        okhttp3.q qVar = xVar.f9598a;
        String str = qVar.f9544h;
        int iIndexOf = str.indexOf(47, qVar.f9538a.length() + 3);
        String strSubstring = str.substring(iIndexOf, w5.c.g(iIndexOf, str, str.length(), "?#"));
        String strE = qVar.e();
        if (strE != null) {
            strSubstring = strSubstring + '?' + strE;
        }
        arrayList.add(new a(byteString, strSubstring));
        String strC = xVar.f9600c.c("Host");
        if (strC != null) {
            arrayList.add(new a(a.f2681i, strC));
        }
        arrayList.add(new a(a.f2680h, qVar.f9538a));
        int iF = oVar.f();
        for (int i6 = 0; i6 < iF; i6++) {
            String lowerCase = oVar.d(i6).toLowerCase(Locale.US);
            if (!f2749g.contains(lowerCase) || (lowerCase.equals("te") && oVar.g(i6).equals("trailers"))) {
                arrayList.add(new a(lowerCase, oVar.g(i6)));
            }
        }
        o oVar2 = this.f2753c;
        boolean z7 = !z6;
        synchronized (oVar2.f2746t) {
            synchronized (oVar2) {
                try {
                    if (oVar2.f > 1073741823) {
                        oVar2.x(ErrorCode.REFUSED_STREAM);
                    }
                    if (oVar2.f2734g) {
                        throw new ConnectionShutdownException();
                    }
                    i3 = oVar2.f;
                    oVar2.f = i3 + 2;
                    vVar = new v(i3, oVar2, z7, false, null);
                    z4 = !z6 || oVar2.f2742p == 0 || vVar.f2778b == 0;
                    if (vVar.h()) {
                        oVar2.f2731c.put(Integer.valueOf(i3), vVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            oVar2.f2746t.q(i3, arrayList, z7);
        }
        if (z4) {
            oVar2.f2746t.flush();
        }
        this.f2754d = vVar;
        if (this.f) {
            this.f2754d.e(ErrorCode.CANCEL);
            throw new IOException("Canceled");
        }
        u uVar = this.f2754d.f2784i;
        long j2 = this.f2751a.f11201h;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        uVar.g(j2);
        this.f2754d.f2785j.g(this.f2751a.f11202i);
    }

    @Override // z5.b
    public final void c() {
        this.f2753c.flush();
    }

    @Override // z5.b
    public final void cancel() {
        this.f = true;
        if (this.f2754d != null) {
            this.f2754d.e(ErrorCode.CANCEL);
        }
    }

    @Override // z5.b
    public final long d(a0 a0Var) {
        return z5.d.a(a0Var);
    }

    @Override // z5.b
    public final okio.s e(a0 a0Var) {
        return this.f2754d.f2782g;
    }

    @Override // z5.b
    public final okio.r f(okhttp3.x xVar, long j2) {
        return this.f2754d.f();
    }

    @Override // z5.b
    public final okhttp3.z g(boolean z4) throws IOException {
        okhttp3.o oVar;
        v vVar = this.f2754d;
        synchronized (vVar) {
            vVar.f2784i.i();
            while (vVar.f2781e.isEmpty() && vVar.f2786k == null) {
                try {
                    try {
                        vVar.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    vVar.f2784i.n();
                    throw th;
                }
            }
            vVar.f2784i.n();
            if (vVar.f2781e.isEmpty()) {
                IOException iOException = vVar.f2787l;
                if (iOException != null) {
                    throw iOException;
                }
                throw new StreamResetException(vVar.f2786k);
            }
            oVar = (okhttp3.o) vVar.f2781e.removeFirst();
        }
        Protocol protocol = this.f2755e;
        ArrayList arrayList = new ArrayList(20);
        int iF = oVar.f();
        d0 d0VarE = null;
        for (int i3 = 0; i3 < iF; i3++) {
            String strD = oVar.d(i3);
            String strG = oVar.g(i3);
            if (strD.equals(":status")) {
                d0VarE = d0.e("HTTP/1.1 " + strG);
            } else if (!f2750h.contains(strD)) {
                okhttp3.l.f9521c.getClass();
                arrayList.add(strD);
                arrayList.add(strG.trim());
            }
        }
        if (d0VarE == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        okhttp3.z zVar = new okhttp3.z();
        zVar.f9607b = protocol;
        zVar.f9608c = d0VarE.f754b;
        zVar.f9609d = (String) d0VarE.f756d;
        String[] strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
        a2.c cVar = new a2.c(22);
        Collections.addAll((ArrayList) cVar.f68b, strArr);
        zVar.f = cVar;
        if (z4) {
            okhttp3.l.f9521c.getClass();
            if (zVar.f9608c == 100) {
                return null;
            }
        }
        return zVar;
    }

    @Override // z5.b
    public final y5.e h() {
        return this.f2752b;
    }
}
