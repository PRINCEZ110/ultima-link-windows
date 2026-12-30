package t;

import a3.n;
import androidx.emoji2.text.u;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class j implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10190a = 16;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f10191b = new int[16];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f10192c = new int[16];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f10193d = new int[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f10194e = new float[16];
    public int[] f = new int[16];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f10195g = new int[16];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10196h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10197i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final d f10198j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final u f10199k;

    public j(d dVar, u uVar) {
        this.f10198j = dVar;
        this.f10199k = uVar;
        clear();
    }

    @Override // t.b
    public final float a(int i3) {
        int i6 = this.f10196h;
        int i7 = this.f10197i;
        for (int i8 = 0; i8 < i6; i8++) {
            if (i8 == i3) {
                return this.f10194e[i7];
            }
            i7 = this.f10195g[i7];
            if (i7 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // t.b
    public final float b(c cVar, boolean z4) {
        float fE = e(cVar.f10155a);
        c(cVar.f10155a, z4);
        j jVar = (j) cVar.f10158d;
        int i3 = jVar.f10196h;
        int i6 = 0;
        int i7 = 0;
        while (i6 < i3) {
            int i8 = jVar.f10193d[i7];
            if (i8 != -1) {
                j(((i[]) this.f10199k.f1628d)[i8], jVar.f10194e[i7] * fE, z4);
                i6++;
            }
            i7++;
        }
        return fE;
    }

    @Override // t.b
    public final float c(i iVar, boolean z4) {
        int[] iArr;
        int i3;
        int iN = n(iVar);
        if (iN == -1) {
            return 0.0f;
        }
        int i6 = iVar.f10180b;
        int i7 = i6 % 16;
        int[] iArr2 = this.f10191b;
        int i8 = iArr2[i7];
        if (i8 != -1) {
            if (this.f10193d[i8] == i6) {
                int[] iArr3 = this.f10192c;
                iArr2[i7] = iArr3[i8];
                iArr3[i8] = -1;
            } else {
                while (true) {
                    iArr = this.f10192c;
                    i3 = iArr[i8];
                    if (i3 == -1 || this.f10193d[i3] == i6) {
                        break;
                    }
                    i8 = i3;
                }
                if (i3 != -1 && this.f10193d[i3] == i6) {
                    iArr[i8] = iArr[i3];
                    iArr[i3] = -1;
                }
            }
        }
        float f = this.f10194e[iN];
        if (this.f10197i == iN) {
            this.f10197i = this.f10195g[iN];
        }
        this.f10193d[iN] = -1;
        int[] iArr4 = this.f;
        int i9 = iArr4[iN];
        if (i9 != -1) {
            int[] iArr5 = this.f10195g;
            iArr5[i9] = iArr5[iN];
        }
        int i10 = this.f10195g[iN];
        if (i10 != -1) {
            iArr4[i10] = iArr4[iN];
        }
        this.f10196h--;
        iVar.f10189l--;
        if (z4) {
            iVar.b(this.f10198j);
        }
        return f;
    }

    @Override // t.b
    public final void clear() {
        int i3 = this.f10196h;
        for (int i6 = 0; i6 < i3; i6++) {
            i iVarH = h(i6);
            if (iVarH != null) {
                iVarH.b(this.f10198j);
            }
        }
        for (int i7 = 0; i7 < this.f10190a; i7++) {
            this.f10193d[i7] = -1;
            this.f10192c[i7] = -1;
        }
        for (int i8 = 0; i8 < 16; i8++) {
            this.f10191b[i8] = -1;
        }
        this.f10196h = 0;
        this.f10197i = -1;
    }

    @Override // t.b
    public final void d(i iVar, float f) {
        if (f > -0.001f && f < 0.001f) {
            c(iVar, true);
            return;
        }
        int i3 = 0;
        if (this.f10196h == 0) {
            m(0, iVar, f);
            l(iVar, 0);
            this.f10197i = 0;
            return;
        }
        int iN = n(iVar);
        if (iN != -1) {
            this.f10194e[iN] = f;
            return;
        }
        int i6 = this.f10196h + 1;
        int i7 = this.f10190a;
        if (i6 >= i7) {
            int i8 = i7 * 2;
            this.f10193d = Arrays.copyOf(this.f10193d, i8);
            this.f10194e = Arrays.copyOf(this.f10194e, i8);
            this.f = Arrays.copyOf(this.f, i8);
            this.f10195g = Arrays.copyOf(this.f10195g, i8);
            this.f10192c = Arrays.copyOf(this.f10192c, i8);
            for (int i9 = this.f10190a; i9 < i8; i9++) {
                this.f10193d[i9] = -1;
                this.f10192c[i9] = -1;
            }
            this.f10190a = i8;
        }
        int i10 = this.f10196h;
        int i11 = this.f10197i;
        int i12 = -1;
        for (int i13 = 0; i13 < i10; i13++) {
            int i14 = this.f10193d[i11];
            int i15 = iVar.f10180b;
            if (i14 == i15) {
                this.f10194e[i11] = f;
                return;
            }
            if (i14 < i15) {
                i12 = i11;
            }
            i11 = this.f10195g[i11];
            if (i11 == -1) {
                break;
            }
        }
        while (true) {
            if (i3 >= this.f10190a) {
                i3 = -1;
                break;
            } else if (this.f10193d[i3] == -1) {
                break;
            } else {
                i3++;
            }
        }
        m(i3, iVar, f);
        if (i12 != -1) {
            this.f[i3] = i12;
            int[] iArr = this.f10195g;
            iArr[i3] = iArr[i12];
            iArr[i12] = i3;
        } else {
            this.f[i3] = -1;
            if (this.f10196h > 0) {
                this.f10195g[i3] = this.f10197i;
                this.f10197i = i3;
            } else {
                this.f10195g[i3] = -1;
            }
        }
        int i16 = this.f10195g[i3];
        if (i16 != -1) {
            this.f[i16] = i3;
        }
        l(iVar, i3);
    }

    @Override // t.b
    public final float e(i iVar) {
        int iN = n(iVar);
        if (iN != -1) {
            return this.f10194e[iN];
        }
        return 0.0f;
    }

    @Override // t.b
    public final int f() {
        return this.f10196h;
    }

    @Override // t.b
    public final boolean g(i iVar) {
        return n(iVar) != -1;
    }

    @Override // t.b
    public final i h(int i3) {
        int i6 = this.f10196h;
        if (i6 == 0) {
            return null;
        }
        int i7 = this.f10197i;
        for (int i8 = 0; i8 < i6; i8++) {
            if (i8 == i3 && i7 != -1) {
                return ((i[]) this.f10199k.f1628d)[this.f10193d[i7]];
            }
            i7 = this.f10195g[i7];
            if (i7 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // t.b
    public final void i(float f) {
        int i3 = this.f10196h;
        int i6 = this.f10197i;
        for (int i7 = 0; i7 < i3; i7++) {
            float[] fArr = this.f10194e;
            fArr[i6] = fArr[i6] / f;
            i6 = this.f10195g[i6];
            if (i6 == -1) {
                return;
            }
        }
    }

    @Override // t.b
    public final void j(i iVar, float f, boolean z4) {
        if (f <= -0.001f || f >= 0.001f) {
            int iN = n(iVar);
            if (iN == -1) {
                d(iVar, f);
                return;
            }
            float[] fArr = this.f10194e;
            float f3 = fArr[iN] + f;
            fArr[iN] = f3;
            if (f3 <= -0.001f || f3 >= 0.001f) {
                return;
            }
            fArr[iN] = 0.0f;
            c(iVar, z4);
        }
    }

    @Override // t.b
    public final void k() {
        int i3 = this.f10196h;
        int i6 = this.f10197i;
        for (int i7 = 0; i7 < i3; i7++) {
            float[] fArr = this.f10194e;
            fArr[i6] = fArr[i6] * (-1.0f);
            i6 = this.f10195g[i6];
            if (i6 == -1) {
                return;
            }
        }
    }

    public final void l(i iVar, int i3) {
        int[] iArr;
        int i6 = iVar.f10180b % 16;
        int[] iArr2 = this.f10191b;
        int i7 = iArr2[i6];
        if (i7 == -1) {
            iArr2[i6] = i3;
        } else {
            while (true) {
                iArr = this.f10192c;
                int i8 = iArr[i7];
                if (i8 == -1) {
                    break;
                } else {
                    i7 = i8;
                }
            }
            iArr[i7] = i3;
        }
        this.f10192c[i3] = -1;
    }

    public final void m(int i3, i iVar, float f) {
        this.f10193d[i3] = iVar.f10180b;
        this.f10194e[i3] = f;
        this.f[i3] = -1;
        this.f10195g[i3] = -1;
        iVar.a(this.f10198j);
        iVar.f10189l++;
        this.f10196h++;
    }

    public final int n(i iVar) {
        if (this.f10196h == 0) {
            return -1;
        }
        int i3 = iVar.f10180b;
        int i6 = this.f10191b[i3 % 16];
        if (i6 == -1) {
            return -1;
        }
        if (this.f10193d[i6] == i3) {
            return i6;
        }
        do {
            i6 = this.f10192c[i6];
            if (i6 == -1) {
                break;
            }
        } while (this.f10193d[i6] != i3);
        if (i6 != -1 && this.f10193d[i6] == i3) {
            return i6;
        }
        return -1;
    }

    public final String toString() {
        String strY;
        String strY2;
        String strY3 = hashCode() + " { ";
        int i3 = this.f10196h;
        for (int i6 = 0; i6 < i3; i6++) {
            i iVarH = h(i6);
            if (iVarH != null) {
                String str = strY3 + iVarH + " = " + a(i6) + " ";
                int iN = n(iVarH);
                String strY4 = n.y(str, "[p: ");
                int i7 = this.f[iN];
                u uVar = this.f10199k;
                if (i7 != -1) {
                    StringBuilder sbQ = n.q(strY4);
                    sbQ.append(((i[]) uVar.f1628d)[this.f10193d[this.f[iN]]]);
                    strY = sbQ.toString();
                } else {
                    strY = n.y(strY4, "none");
                }
                String strY5 = n.y(strY, ", n: ");
                if (this.f10195g[iN] != -1) {
                    StringBuilder sbQ2 = n.q(strY5);
                    sbQ2.append(((i[]) uVar.f1628d)[this.f10193d[this.f10195g[iN]]]);
                    strY2 = sbQ2.toString();
                } else {
                    strY2 = n.y(strY5, "none");
                }
                strY3 = n.y(strY2, "]");
            }
        }
        return n.y(strY3, " }");
    }
}
