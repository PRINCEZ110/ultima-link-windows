package androidx.recyclerview.widget;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2073a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2074b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f2075c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2076d;

    public final void a(int i3, int i6) {
        if (i3 < 0) {
            throw new IllegalArgumentException("Layout positions must be non-negative");
        }
        if (i6 < 0) {
            throw new IllegalArgumentException("Pixel distance must be non-negative");
        }
        int i7 = this.f2076d;
        int i8 = i7 * 2;
        int[] iArr = this.f2075c;
        if (iArr == null) {
            int[] iArr2 = new int[4];
            this.f2075c = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i8 >= iArr.length) {
            int[] iArr3 = new int[i7 * 4];
            this.f2075c = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
        }
        int[] iArr4 = this.f2075c;
        iArr4[i8] = i3;
        iArr4[i8 + 1] = i6;
        this.f2076d++;
    }

    public final void b(RecyclerView recyclerView, boolean z4) {
        this.f2076d = 0;
        int[] iArr = this.f2075c;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        d1 d1Var = recyclerView.m;
        if (recyclerView.f2020l == null || d1Var == null || !d1Var.f2120i) {
            return;
        }
        if (z4) {
            if (!recyclerView.f2006d.h()) {
                d1Var.i(recyclerView.f2020l.getItemCount(), this);
            }
        } else if (!recyclerView.L()) {
            d1Var.h(this.f2073a, this.f2074b, recyclerView.f2012g0, this);
        }
        int i3 = this.f2076d;
        if (i3 > d1Var.f2121j) {
            d1Var.f2121j = i3;
            d1Var.f2122k = z4;
            recyclerView.f2002b.k();
        }
    }
}
