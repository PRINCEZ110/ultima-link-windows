package androidx.emoji2.text;

import android.util.SparseArray;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1609a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f1610b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public t f1611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public t f1612d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1613e;
    public int f;

    public q(t tVar) {
        this.f1610b = tVar;
        this.f1611c = tVar;
    }

    public final int a(int i3) {
        SparseArray sparseArray = this.f1611c.f1622a;
        t tVar = sparseArray == null ? null : (t) sparseArray.get(i3);
        int i6 = 1;
        int i7 = 2;
        if (this.f1609a == 2) {
            if (tVar != null) {
                this.f1611c = tVar;
                this.f++;
            } else if (i3 == 65038) {
                b();
            } else if (i3 != 65039) {
                t tVar2 = this.f1611c;
                if (tVar2.f1623b != null) {
                    i7 = 3;
                    if (this.f != 1) {
                        this.f1612d = tVar2;
                        b();
                    } else if (c()) {
                        this.f1612d = this.f1611c;
                        b();
                    } else {
                        b();
                    }
                } else {
                    b();
                }
            }
            i6 = i7;
        } else if (tVar == null) {
            b();
        } else {
            this.f1609a = 2;
            this.f1611c = tVar;
            this.f = 1;
            i6 = i7;
        }
        this.f1613e = i3;
        return i6;
    }

    public final void b() {
        this.f1609a = 1;
        this.f1611c = this.f1610b;
        this.f = 0;
    }

    public final boolean c() {
        x0.a aVarB = this.f1611c.f1623b.b();
        int iA = aVarB.a(6);
        return !(iA == 0 || ((ByteBuffer) aVarB.f9094d).get(iA + aVarB.f9091a) == 0) || this.f1613e == 65039;
    }
}
