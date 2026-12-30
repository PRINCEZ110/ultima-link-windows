package t;

import androidx.constraintlayout.solver.SolverVariable$Type;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f10179a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10183e;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SolverVariable$Type f10186i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10180b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f10181c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10182d = 0;
    public boolean f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f10184g = new float[9];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f10185h = new float[9];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public c[] f10187j = new c[16];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10188k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10189l = 0;

    public i(SolverVariable$Type solverVariable$Type) {
        this.f10186i = solverVariable$Type;
    }

    public final void a(c cVar) {
        int i3 = 0;
        while (true) {
            int i6 = this.f10188k;
            if (i3 >= i6) {
                c[] cVarArr = this.f10187j;
                if (i6 >= cVarArr.length) {
                    this.f10187j = (c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
                }
                c[] cVarArr2 = this.f10187j;
                int i7 = this.f10188k;
                cVarArr2[i7] = cVar;
                this.f10188k = i7 + 1;
                return;
            }
            if (this.f10187j[i3] == cVar) {
                return;
            } else {
                i3++;
            }
        }
    }

    public final void b(c cVar) {
        int i3 = this.f10188k;
        int i6 = 0;
        while (i6 < i3) {
            if (this.f10187j[i6] == cVar) {
                while (i6 < i3 - 1) {
                    c[] cVarArr = this.f10187j;
                    int i7 = i6 + 1;
                    cVarArr[i6] = cVarArr[i7];
                    i6 = i7;
                }
                this.f10188k--;
                return;
            }
            i6++;
        }
    }

    public final void c() {
        this.f10186i = SolverVariable$Type.f1146d;
        this.f10182d = 0;
        this.f10180b = -1;
        this.f10181c = -1;
        this.f10183e = 0.0f;
        this.f = false;
        int i3 = this.f10188k;
        for (int i6 = 0; i6 < i3; i6++) {
            this.f10187j[i6] = null;
        }
        this.f10188k = 0;
        this.f10189l = 0;
        this.f10179a = false;
        Arrays.fill(this.f10185h, 0.0f);
    }

    public final void d(c cVar) {
        int i3 = this.f10188k;
        for (int i6 = 0; i6 < i3; i6++) {
            this.f10187j[i6].h(cVar, false);
        }
        this.f10188k = 0;
    }

    public final String toString() {
        return "" + this.f10180b;
    }
}
