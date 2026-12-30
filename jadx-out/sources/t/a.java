package t;

import a3.n;
import androidx.emoji2.text.u;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f10147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f10148c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10146a = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10149d = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f10150e = new int[8];
    public int[] f = new int[8];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float[] f10151g = new float[8];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10152h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f10153i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f10154j = false;

    public a(c cVar, u uVar) {
        this.f10147b = cVar;
        this.f10148c = uVar;
    }

    @Override // t.b
    public final float a(int i3) {
        int i6 = this.f10152h;
        for (int i7 = 0; i6 != -1 && i7 < this.f10146a; i7++) {
            if (i7 == i3) {
                return this.f10151g[i6];
            }
            i6 = this.f[i6];
        }
        return 0.0f;
    }

    @Override // t.b
    public final float b(c cVar, boolean z4) {
        float fE = e(cVar.f10155a);
        c(cVar.f10155a, z4);
        b bVar = cVar.f10158d;
        int iF = bVar.f();
        for (int i3 = 0; i3 < iF; i3++) {
            i iVarH = bVar.h(i3);
            j(iVarH, bVar.e(iVarH) * fE, z4);
        }
        return fE;
    }

    @Override // t.b
    public final float c(i iVar, boolean z4) {
        int i3 = this.f10152h;
        if (i3 == -1) {
            return 0.0f;
        }
        int i6 = 0;
        int i7 = -1;
        while (i3 != -1 && i6 < this.f10146a) {
            if (this.f10150e[i3] == iVar.f10180b) {
                if (i3 == this.f10152h) {
                    this.f10152h = this.f[i3];
                } else {
                    int[] iArr = this.f;
                    iArr[i7] = iArr[i3];
                }
                if (z4) {
                    iVar.b(this.f10147b);
                }
                iVar.f10189l--;
                this.f10146a--;
                this.f10150e[i3] = -1;
                if (this.f10154j) {
                    this.f10153i = i3;
                }
                return this.f10151g[i3];
            }
            i6++;
            i7 = i3;
            i3 = this.f[i3];
        }
        return 0.0f;
    }

    @Override // t.b
    public final void clear() {
        int i3 = this.f10152h;
        for (int i6 = 0; i3 != -1 && i6 < this.f10146a; i6++) {
            i iVar = ((i[]) this.f10148c.f1628d)[this.f10150e[i3]];
            if (iVar != null) {
                iVar.b(this.f10147b);
            }
            i3 = this.f[i3];
        }
        this.f10152h = -1;
        this.f10153i = -1;
        this.f10154j = false;
        this.f10146a = 0;
    }

    @Override // t.b
    public final void d(i iVar, float f) {
        if (f == 0.0f) {
            c(iVar, true);
            return;
        }
        int i3 = this.f10152h;
        c cVar = this.f10147b;
        if (i3 == -1) {
            this.f10152h = 0;
            this.f10151g[0] = f;
            this.f10150e[0] = iVar.f10180b;
            this.f[0] = -1;
            iVar.f10189l++;
            iVar.a(cVar);
            this.f10146a++;
            if (this.f10154j) {
                return;
            }
            int i6 = this.f10153i + 1;
            this.f10153i = i6;
            int[] iArr = this.f10150e;
            if (i6 >= iArr.length) {
                this.f10154j = true;
                this.f10153i = iArr.length - 1;
                return;
            }
            return;
        }
        int i7 = -1;
        for (int i8 = 0; i3 != -1 && i8 < this.f10146a; i8++) {
            int i9 = this.f10150e[i3];
            int i10 = iVar.f10180b;
            if (i9 == i10) {
                this.f10151g[i3] = f;
                return;
            }
            if (i9 < i10) {
                i7 = i3;
            }
            i3 = this.f[i3];
        }
        int length = this.f10153i;
        int i11 = length + 1;
        if (this.f10154j) {
            int[] iArr2 = this.f10150e;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i11;
        }
        int[] iArr3 = this.f10150e;
        if (length >= iArr3.length && this.f10146a < iArr3.length) {
            int i12 = 0;
            while (true) {
                int[] iArr4 = this.f10150e;
                if (i12 >= iArr4.length) {
                    break;
                }
                if (iArr4[i12] == -1) {
                    length = i12;
                    break;
                }
                i12++;
            }
        }
        int[] iArr5 = this.f10150e;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i13 = this.f10149d * 2;
            this.f10149d = i13;
            this.f10154j = false;
            this.f10153i = length - 1;
            this.f10151g = Arrays.copyOf(this.f10151g, i13);
            this.f10150e = Arrays.copyOf(this.f10150e, this.f10149d);
            this.f = Arrays.copyOf(this.f, this.f10149d);
        }
        this.f10150e[length] = iVar.f10180b;
        this.f10151g[length] = f;
        if (i7 != -1) {
            int[] iArr6 = this.f;
            iArr6[length] = iArr6[i7];
            iArr6[i7] = length;
        } else {
            this.f[length] = this.f10152h;
            this.f10152h = length;
        }
        iVar.f10189l++;
        iVar.a(cVar);
        int i14 = this.f10146a + 1;
        this.f10146a = i14;
        if (!this.f10154j) {
            this.f10153i++;
        }
        int[] iArr7 = this.f10150e;
        if (i14 >= iArr7.length) {
            this.f10154j = true;
        }
        if (this.f10153i >= iArr7.length) {
            this.f10154j = true;
            this.f10153i = iArr7.length - 1;
        }
    }

    @Override // t.b
    public final float e(i iVar) {
        int i3 = this.f10152h;
        for (int i6 = 0; i3 != -1 && i6 < this.f10146a; i6++) {
            if (this.f10150e[i3] == iVar.f10180b) {
                return this.f10151g[i3];
            }
            i3 = this.f[i3];
        }
        return 0.0f;
    }

    @Override // t.b
    public final int f() {
        return this.f10146a;
    }

    @Override // t.b
    public final boolean g(i iVar) {
        int i3 = this.f10152h;
        if (i3 != -1) {
            for (int i6 = 0; i3 != -1 && i6 < this.f10146a; i6++) {
                if (this.f10150e[i3] == iVar.f10180b) {
                    return true;
                }
                i3 = this.f[i3];
            }
        }
        return false;
    }

    @Override // t.b
    public final i h(int i3) {
        int i6 = this.f10152h;
        for (int i7 = 0; i6 != -1 && i7 < this.f10146a; i7++) {
            if (i7 == i3) {
                return ((i[]) this.f10148c.f1628d)[this.f10150e[i6]];
            }
            i6 = this.f[i6];
        }
        return null;
    }

    @Override // t.b
    public final void i(float f) {
        int i3 = this.f10152h;
        for (int i6 = 0; i3 != -1 && i6 < this.f10146a; i6++) {
            float[] fArr = this.f10151g;
            fArr[i3] = fArr[i3] / f;
            i3 = this.f[i3];
        }
    }

    @Override // t.b
    public final void j(i iVar, float f, boolean z4) {
        if (f <= -0.001f || f >= 0.001f) {
            int i3 = this.f10152h;
            c cVar = this.f10147b;
            if (i3 == -1) {
                this.f10152h = 0;
                this.f10151g[0] = f;
                this.f10150e[0] = iVar.f10180b;
                this.f[0] = -1;
                iVar.f10189l++;
                iVar.a(cVar);
                this.f10146a++;
                if (this.f10154j) {
                    return;
                }
                int i6 = this.f10153i + 1;
                this.f10153i = i6;
                int[] iArr = this.f10150e;
                if (i6 >= iArr.length) {
                    this.f10154j = true;
                    this.f10153i = iArr.length - 1;
                    return;
                }
                return;
            }
            int i7 = -1;
            for (int i8 = 0; i3 != -1 && i8 < this.f10146a; i8++) {
                int i9 = this.f10150e[i3];
                int i10 = iVar.f10180b;
                if (i9 == i10) {
                    float[] fArr = this.f10151g;
                    float f3 = fArr[i3] + f;
                    if (f3 > -0.001f && f3 < 0.001f) {
                        f3 = 0.0f;
                    }
                    fArr[i3] = f3;
                    if (f3 == 0.0f) {
                        if (i3 == this.f10152h) {
                            this.f10152h = this.f[i3];
                        } else {
                            int[] iArr2 = this.f;
                            iArr2[i7] = iArr2[i3];
                        }
                        if (z4) {
                            iVar.b(cVar);
                        }
                        if (this.f10154j) {
                            this.f10153i = i3;
                        }
                        iVar.f10189l--;
                        this.f10146a--;
                        return;
                    }
                    return;
                }
                if (i9 < i10) {
                    i7 = i3;
                }
                i3 = this.f[i3];
            }
            int length = this.f10153i;
            int i11 = length + 1;
            if (this.f10154j) {
                int[] iArr3 = this.f10150e;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i11;
            }
            int[] iArr4 = this.f10150e;
            if (length >= iArr4.length && this.f10146a < iArr4.length) {
                int i12 = 0;
                while (true) {
                    int[] iArr5 = this.f10150e;
                    if (i12 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i12] == -1) {
                        length = i12;
                        break;
                    }
                    i12++;
                }
            }
            int[] iArr6 = this.f10150e;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i13 = this.f10149d * 2;
                this.f10149d = i13;
                this.f10154j = false;
                this.f10153i = length - 1;
                this.f10151g = Arrays.copyOf(this.f10151g, i13);
                this.f10150e = Arrays.copyOf(this.f10150e, this.f10149d);
                this.f = Arrays.copyOf(this.f, this.f10149d);
            }
            this.f10150e[length] = iVar.f10180b;
            this.f10151g[length] = f;
            if (i7 != -1) {
                int[] iArr7 = this.f;
                iArr7[length] = iArr7[i7];
                iArr7[i7] = length;
            } else {
                this.f[length] = this.f10152h;
                this.f10152h = length;
            }
            iVar.f10189l++;
            iVar.a(cVar);
            this.f10146a++;
            if (!this.f10154j) {
                this.f10153i++;
            }
            int i14 = this.f10153i;
            int[] iArr8 = this.f10150e;
            if (i14 >= iArr8.length) {
                this.f10154j = true;
                this.f10153i = iArr8.length - 1;
            }
        }
    }

    @Override // t.b
    public final void k() {
        int i3 = this.f10152h;
        for (int i6 = 0; i3 != -1 && i6 < this.f10146a; i6++) {
            float[] fArr = this.f10151g;
            fArr[i3] = fArr[i3] * (-1.0f);
            i3 = this.f[i3];
        }
    }

    public final String toString() {
        int i3 = this.f10152h;
        String string = "";
        for (int i6 = 0; i3 != -1 && i6 < this.f10146a; i6++) {
            StringBuilder sbQ = n.q(n.y(string, " -> "));
            sbQ.append(this.f10151g[i3]);
            sbQ.append(" : ");
            StringBuilder sbQ2 = n.q(sbQ.toString());
            sbQ2.append(((i[]) this.f10148c.f1628d)[this.f10150e[i3]]);
            string = sbQ2.toString();
            i3 = this.f[i3];
        }
        return string;
    }
}
