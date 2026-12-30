package n1;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public e0.f[] f9205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f9206b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f9207c;

    public l() {
        this.f9205a = null;
        this.f9207c = 0;
    }

    public e0.f[] getPathData() {
        return this.f9205a;
    }

    public String getPathName() {
        return this.f9206b;
    }

    public void setPathData(e0.f[] fVarArr) {
        e0.f[] fVarArr2 = this.f9205a;
        boolean z4 = false;
        if (fVarArr2 != null && fVarArr != null && fVarArr2.length == fVarArr.length) {
            int i3 = 0;
            while (true) {
                if (i3 >= fVarArr2.length) {
                    z4 = true;
                    break;
                }
                e0.f fVar = fVarArr2[i3];
                char c2 = fVar.f8378a;
                e0.f fVar2 = fVarArr[i3];
                if (c2 != fVar2.f8378a || fVar.f8379b.length != fVar2.f8379b.length) {
                    break;
                } else {
                    i3++;
                }
            }
        }
        if (!z4) {
            this.f9205a = u3.f.k(fVarArr);
            return;
        }
        e0.f[] fVarArr3 = this.f9205a;
        for (int i6 = 0; i6 < fVarArr.length; i6++) {
            fVarArr3[i6].f8378a = fVarArr[i6].f8378a;
            int i7 = 0;
            while (true) {
                float[] fArr = fVarArr[i6].f8379b;
                if (i7 < fArr.length) {
                    fVarArr3[i6].f8379b[i7] = fArr[i7];
                    i7++;
                }
            }
        }
    }

    public l(l lVar) {
        this.f9205a = null;
        this.f9207c = 0;
        this.f9206b = lVar.f9206b;
        this.f9205a = u3.f.k(lVar.f9205a);
    }
}
