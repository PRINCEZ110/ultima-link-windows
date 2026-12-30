package okhttp3;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class w implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f9594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public y5.i f9595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x f9596c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f9597d;

    public w(u uVar, x xVar) {
        this.f9594a = uVar;
        this.f9596c = xVar;
    }

    public static w c(u uVar, x xVar) {
        w wVar = new w(uVar, xVar);
        wVar.f9595b = new y5.i(uVar, wVar);
        return wVar;
    }

    public final void a(e eVar) {
        synchronized (this) {
            if (this.f9597d) {
                throw new IllegalStateException("Already Executed");
            }
            this.f9597d = true;
        }
        y5.i iVar = this.f9595b;
        iVar.getClass();
        iVar.f = c6.i.f2931a.k();
        iVar.f11067d.getClass();
        androidx.emoji2.text.u uVar = this.f9594a.f9570a;
        v vVar = new v(this, eVar);
        synchronized (uVar) {
            ((ArrayDeque) uVar.f1626b).add(vVar);
            v vVarD = uVar.d(this.f9596c.f9598a.f9541d);
            if (vVarD != null) {
                vVar.f9592c = vVarD.f9592c;
            }
        }
        uVar.i();
    }

    public final a0 b() {
        ArrayList arrayList = new ArrayList();
        u uVar = this.f9594a;
        arrayList.addAll(uVar.f9573d);
        arrayList.add(new z5.a(1, uVar));
        arrayList.add(new z5.a(0, uVar.f9576h));
        arrayList.add(new x5.a(0));
        arrayList.add(new x5.a(1));
        arrayList.addAll(uVar.f9574e);
        arrayList.add(new x5.a(2));
        y5.i iVar = this.f9595b;
        int i3 = uVar.f9588u;
        int i6 = uVar.f9589v;
        int i7 = uVar.f9590w;
        x xVar = this.f9596c;
        try {
            try {
                a0 a0VarA = new z5.e(arrayList, iVar, null, 0, xVar, this, i3, i6, i7).a(xVar);
                if (this.f9595b.d()) {
                    w5.c.c(a0VarA);
                    throw new IOException("Canceled");
                }
                this.f9595b.f(null);
                return a0VarA;
            } catch (IOException e7) {
                throw this.f9595b.f(e7);
            }
        } catch (Throwable th) {
            if (0 == 0) {
                this.f9595b.f(null);
            }
            throw th;
        }
    }

    public final Object clone() {
        return c(this.f9594a, this.f9596c);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f9595b.d() ? "canceled " : "");
        sb.append("call");
        sb.append(" to ");
        sb.append(this.f9596c.f9598a.k());
        return sb.toString();
    }
}
