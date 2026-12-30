package okhttp3;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f9437a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Protocol f9438b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9439c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9440d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f9441e;
    public final o f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c0 f9442g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a0 f9443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a0 f9444i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a0 f9445j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f9446k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f9447l;
    public final androidx.emoji2.text.u m;

    public a0(z zVar) {
        this.f9437a = zVar.f9606a;
        this.f9438b = zVar.f9607b;
        this.f9439c = zVar.f9608c;
        this.f9440d = zVar.f9609d;
        this.f9441e = zVar.f9610e;
        a2.c cVar = zVar.f;
        cVar.getClass();
        this.f = new o(cVar);
        this.f9442g = zVar.f9611g;
        this.f9443h = zVar.f9612h;
        this.f9444i = zVar.f9613i;
        this.f9445j = zVar.f9614j;
        this.f9446k = zVar.f9615k;
        this.f9447l = zVar.f9616l;
        this.m = zVar.m;
    }

    public final String b(String str) {
        String strC = this.f.c(str);
        if (strC != null) {
            return strC;
        }
        return null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        c0 c0Var = this.f9442g;
        if (c0Var == null) {
            throw new IllegalStateException("response is not eligible for a body and must not be closed");
        }
        c0Var.close();
    }

    public final z d() {
        z zVar = new z();
        zVar.f9606a = this.f9437a;
        zVar.f9607b = this.f9438b;
        zVar.f9608c = this.f9439c;
        zVar.f9609d = this.f9440d;
        zVar.f9610e = this.f9441e;
        zVar.f = this.f.e();
        zVar.f9611g = this.f9442g;
        zVar.f9612h = this.f9443h;
        zVar.f9613i = this.f9444i;
        zVar.f9614j = this.f9445j;
        zVar.f9615k = this.f9446k;
        zVar.f9616l = this.f9447l;
        zVar.m = this.m;
        return zVar;
    }

    public final String toString() {
        return "Response{protocol=" + this.f9438b + ", code=" + this.f9439c + ", message=" + this.f9440d + ", url=" + this.f9437a.f9598a + '}';
    }
}
