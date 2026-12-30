package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements Runnable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ThreadLocal f2095e = new ThreadLocal();
    public static final q f = new q(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f2096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f2097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f2098c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f2099d;

    public static s1 c(RecyclerView recyclerView, int i3, long j2) {
        int iE = recyclerView.f2008e.E();
        for (int i6 = 0; i6 < iE; i6++) {
            s1 s1VarJ = RecyclerView.J(recyclerView.f2008e.D(i6));
            if (s1VarJ.mPosition == i3 && !s1VarJ.isInvalid()) {
                return null;
            }
        }
        j1 j1Var = recyclerView.f2002b;
        try {
            recyclerView.Q();
            s1 s1VarI = j1Var.i(i3, j2);
            if (s1VarI != null) {
                if (!s1VarI.isBound() || s1VarI.isInvalid()) {
                    j1Var.a(s1VarI, false);
                } else {
                    j1Var.f(s1VarI.itemView);
                }
            }
            return s1VarI;
        } finally {
            recyclerView.R(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i3, int i6) {
        if (recyclerView.f2029q && this.f2097b == 0) {
            this.f2097b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        a0 a0Var = recyclerView.f2010f0;
        a0Var.f2073a = i3;
        a0Var.f2074b = i6;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00cb  */
    public final void b(long j2) {
        b0 b0Var;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        b0 b0Var2;
        ArrayList arrayList = this.f2099d;
        ArrayList arrayList2 = this.f2096a;
        int size = arrayList2.size();
        int i3 = 0;
        for (int i6 = 0; i6 < size; i6++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i6);
            int windowVisibility = recyclerView3.getWindowVisibility();
            a0 a0Var = recyclerView3.f2010f0;
            if (windowVisibility == 0) {
                a0Var.b(recyclerView3, false);
                i3 += a0Var.f2076d;
            }
        }
        arrayList.ensureCapacity(i3);
        int i7 = 0;
        for (int i8 = 0; i8 < size; i8++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i8);
            if (recyclerView4.getWindowVisibility() == 0) {
                a0 a0Var2 = recyclerView4.f2010f0;
                int iAbs = Math.abs(a0Var2.f2074b) + Math.abs(a0Var2.f2073a);
                for (int i9 = 0; i9 < a0Var2.f2076d * 2; i9 += 2) {
                    if (i7 >= arrayList.size()) {
                        b0Var2 = new b0();
                        arrayList.add(b0Var2);
                    } else {
                        b0Var2 = (b0) arrayList.get(i7);
                    }
                    int[] iArr = a0Var2.f2075c;
                    int i10 = iArr[i9 + 1];
                    b0Var2.f2082a = i10 <= iAbs;
                    b0Var2.f2083b = iAbs;
                    b0Var2.f2084c = i10;
                    b0Var2.f2085d = recyclerView4;
                    b0Var2.f2086e = iArr[i9];
                    i7++;
                }
            }
        }
        Collections.sort(arrayList, f);
        for (int i11 = 0; i11 < arrayList.size() && (recyclerView = (b0Var = (b0) arrayList.get(i11)).f2085d) != null; i11++) {
            s1 s1VarC = c(recyclerView, b0Var.f2086e, b0Var.f2082a ? Long.MAX_VALUE : j2);
            if (s1VarC != null && s1VarC.mNestedRecyclerView != null && s1VarC.isBound() && !s1VarC.isInvalid() && (recyclerView2 = s1VarC.mNestedRecyclerView.get()) != null) {
                if (recyclerView2.B && recyclerView2.f2008e.E() != 0) {
                    j1 j1Var = recyclerView2.f2002b;
                    z0 z0Var = recyclerView2.K;
                    if (z0Var != null) {
                        z0Var.e();
                    }
                    d1 d1Var = recyclerView2.m;
                    if (d1Var != null) {
                        d1Var.e0(j1Var);
                        recyclerView2.m.f0(j1Var);
                    }
                    j1Var.f2200a.clear();
                    j1Var.d();
                }
                a0 a0Var3 = recyclerView2.f2010f0;
                a0Var3.b(recyclerView2, true);
                if (a0Var3.f2076d != 0) {
                    try {
                        int i12 = j0.l.f8841a;
                        j0.k.a("RV Nested Prefetch");
                        p1 p1Var = recyclerView2.f2012g0;
                        t0 t0Var = recyclerView2.f2020l;
                        p1Var.f2263d = 1;
                        p1Var.f2264e = t0Var.getItemCount();
                        p1Var.f2265g = false;
                        p1Var.f2266h = false;
                        p1Var.f2267i = false;
                        for (int i13 = 0; i13 < a0Var3.f2076d * 2; i13 += 2) {
                            c(recyclerView2, a0Var3.f2075c[i13], j2);
                        }
                        j0.k.b();
                    } catch (Throwable th) {
                        int i14 = j0.l.f8841a;
                        j0.k.b();
                        throw th;
                    }
                }
            }
            b0Var.f2082a = false;
            b0Var.f2083b = 0;
            b0Var.f2084c = 0;
            b0Var.f2085d = null;
            b0Var.f2086e = 0;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f2096a;
        try {
            int i3 = j0.l.f8841a;
            j0.k.a("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long jMax = 0;
                for (int i6 = 0; i6 < size; i6++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i6);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f2098c);
                }
            }
            this.f2097b = 0L;
        } finally {
            this.f2097b = 0L;
            int i7 = j0.l.f8841a;
            j0.k.b();
        }
    }
}
