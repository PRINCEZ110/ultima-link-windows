package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public androidx.emoji2.text.g f2143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2147e;

    public f0() {
        d();
    }

    public final void a() {
        this.f2145c = this.f2146d ? this.f2143a.g() : this.f2143a.k();
    }

    public final void b(View view, int i3) {
        if (this.f2146d) {
            int iB = this.f2143a.b(view);
            androidx.emoji2.text.g gVar = this.f2143a;
            this.f2145c = (Integer.MIN_VALUE == gVar.f1585a ? 0 : gVar.l() - gVar.f1585a) + iB;
        } else {
            this.f2145c = this.f2143a.e(view);
        }
        this.f2144b = i3;
    }

    public final void c(View view, int i3) {
        androidx.emoji2.text.g gVar = this.f2143a;
        int iL = Integer.MIN_VALUE == gVar.f1585a ? 0 : gVar.l() - gVar.f1585a;
        if (iL >= 0) {
            b(view, i3);
            return;
        }
        this.f2144b = i3;
        if (!this.f2146d) {
            int iE = this.f2143a.e(view);
            int iK = iE - this.f2143a.k();
            this.f2145c = iE;
            if (iK > 0) {
                int iG = (this.f2143a.g() - Math.min(0, (this.f2143a.g() - iL) - this.f2143a.b(view))) - (this.f2143a.c(view) + iE);
                if (iG < 0) {
                    this.f2145c -= Math.min(iK, -iG);
                    return;
                }
                return;
            }
            return;
        }
        int iG2 = (this.f2143a.g() - iL) - this.f2143a.b(view);
        this.f2145c = this.f2143a.g() - iG2;
        if (iG2 > 0) {
            int iC = this.f2145c - this.f2143a.c(view);
            int iK2 = this.f2143a.k();
            int iMin = iC - (Math.min(this.f2143a.e(view) - iK2, 0) + iK2);
            if (iMin < 0) {
                this.f2145c = Math.min(iG2, -iMin) + this.f2145c;
            }
        }
    }

    public final void d() {
        this.f2144b = -1;
        this.f2145c = Integer.MIN_VALUE;
        this.f2146d = false;
        this.f2147e = false;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnchorInfo{mPosition=");
        sb.append(this.f2144b);
        sb.append(", mCoordinate=");
        sb.append(this.f2145c);
        sb.append(", mLayoutFromEnd=");
        sb.append(this.f2146d);
        sb.append(", mValid=");
        return a3.n.n(sb, this.f2147e, '}');
    }
}
