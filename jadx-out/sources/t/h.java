package t;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class h extends c {
    public i[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public i[] f10176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10177h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f10178i;

    @Override // t.c
    public final i d(boolean[] zArr) {
        int i3 = -1;
        for (int i6 = 0; i6 < this.f10177h; i6++) {
            i[] iVarArr = this.f;
            i iVar = iVarArr[i6];
            if (!zArr[iVar.f10180b]) {
                g gVar = this.f10178i;
                gVar.f10174a = iVar;
                int i7 = 8;
                if (i3 != -1) {
                    i iVar2 = iVarArr[i3];
                    while (i7 >= 0) {
                        float f = iVar2.f10185h[i7];
                        float f3 = gVar.f10174a.f10185h[i7];
                        if (f3 != f) {
                            if (f3 >= f) {
                                break;
                            }
                            i3 = i6;
                            break;
                            break;
                        }
                        i7--;
                    }
                } else {
                    while (i7 >= 0) {
                        float f7 = gVar.f10174a.f10185h[i7];
                        if (f7 > 0.0f) {
                            break;
                        }
                        if (f7 < 0.0f) {
                            i3 = i6;
                            break;
                        }
                        i7--;
                    }
                }
            }
        }
        if (i3 == -1) {
            return null;
        }
        return this.f[i3];
    }

    @Override // t.c
    public final void h(c cVar, boolean z4) {
        i iVar = cVar.f10155a;
        if (iVar == null) {
            return;
        }
        float[] fArr = iVar.f10185h;
        b bVar = cVar.f10158d;
        int iF = bVar.f();
        for (int i3 = 0; i3 < iF; i3++) {
            i iVarH = bVar.h(i3);
            float fA = bVar.a(i3);
            g gVar = this.f10178i;
            gVar.f10174a = iVarH;
            if (iVarH.f10179a) {
                boolean z6 = true;
                for (int i6 = 0; i6 < 9; i6++) {
                    float[] fArr2 = gVar.f10174a.f10185h;
                    float f = (fArr[i6] * fA) + fArr2[i6];
                    fArr2[i6] = f;
                    if (Math.abs(f) < 1.0E-4f) {
                        gVar.f10174a.f10185h[i6] = 0.0f;
                    } else {
                        z6 = false;
                    }
                }
                if (z6) {
                    gVar.f10175b.j(gVar.f10174a);
                }
            } else {
                for (int i7 = 0; i7 < 9; i7++) {
                    float f3 = fArr[i7];
                    if (f3 != 0.0f) {
                        float f7 = f3 * fA;
                        if (Math.abs(f7) < 1.0E-4f) {
                            f7 = 0.0f;
                        }
                        gVar.f10174a.f10185h[i7] = f7;
                    } else {
                        gVar.f10174a.f10185h[i7] = 0.0f;
                    }
                }
                i(iVarH);
            }
            this.f10156b = (cVar.f10156b * fA) + this.f10156b;
        }
        j(iVar);
    }

    public final void i(i iVar) {
        int i3;
        int i6 = this.f10177h + 1;
        i[] iVarArr = this.f;
        if (i6 > iVarArr.length) {
            i[] iVarArr2 = (i[]) Arrays.copyOf(iVarArr, iVarArr.length * 2);
            this.f = iVarArr2;
            this.f10176g = (i[]) Arrays.copyOf(iVarArr2, iVarArr2.length * 2);
        }
        i[] iVarArr3 = this.f;
        int i7 = this.f10177h;
        iVarArr3[i7] = iVar;
        int i8 = i7 + 1;
        this.f10177h = i8;
        if (i8 > 1 && iVarArr3[i7].f10180b > iVar.f10180b) {
            int i9 = 0;
            while (true) {
                i3 = this.f10177h;
                if (i9 >= i3) {
                    break;
                }
                this.f10176g[i9] = this.f[i9];
                i9++;
            }
            Arrays.sort(this.f10176g, 0, i3, new androidx.viewpager2.widget.a(5));
            for (int i10 = 0; i10 < this.f10177h; i10++) {
                this.f[i10] = this.f10176g[i10];
            }
        }
        iVar.f10179a = true;
        iVar.a(this);
    }

    public final void j(i iVar) {
        int i3 = 0;
        while (i3 < this.f10177h) {
            if (this.f[i3] == iVar) {
                while (true) {
                    int i6 = this.f10177h;
                    if (i3 >= i6 - 1) {
                        this.f10177h = i6 - 1;
                        iVar.f10179a = false;
                        return;
                    } else {
                        i[] iVarArr = this.f;
                        int i7 = i3 + 1;
                        iVarArr[i3] = iVarArr[i7];
                        i3 = i7;
                    }
                }
            } else {
                i3++;
            }
        }
    }

    @Override // t.c
    public final String toString() {
        g gVar = this.f10178i;
        String str = " goal -> (" + this.f10156b + ") : ";
        for (int i3 = 0; i3 < this.f10177h; i3++) {
            gVar.f10174a = this.f[i3];
            str = str + gVar + " ";
        }
        return str;
    }
}
